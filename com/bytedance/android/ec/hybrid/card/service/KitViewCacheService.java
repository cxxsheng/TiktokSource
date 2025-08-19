package com.bytedance.android.ec.hybrid.card.service;

import X.C593410N9c;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.ec.hybrid.ECHybridExtensionsKt;
import com.bytedance.android.ec.hybrid.card.api.ECKitViewCacheParams;
import com.bytedance.android.ec.hybrid.card.service.KitViewCacheService;
import com.bytedance.lynx.hybrid.base.IKitView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class KitViewCacheService implements IKitViewCacheService {
    public final C593410N9c LIZ = new C593410N9c();
    public final ConcurrentHashMap<String, C593410N9c> LIZIZ = new ConcurrentHashMap<>();
    public final Map<String, CopyOnWriteArraySet<Integer>> LIZJ = new LinkedHashMap();
    public final Object LIZLLL = new Object();

    @Override // com.bytedance.android.ec.hybrid.card.service.IKitViewCacheService
    public final ECKitViewCacheParams LIZ(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        return this.LIZ.LIZ(schema);
    }

    @Override // com.bytedance.android.ec.hybrid.card.service.IKitViewCacheService
    public final CopyOnWriteArraySet<Integer> LIZLLL(String pageName) {
        CopyOnWriteArraySet<Integer> copyOnWriteArraySet;
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        synchronized (this.LIZLLL) {
            copyOnWriteArraySet = (CopyOnWriteArraySet) ((LinkedHashMap) this.LIZJ).get(pageName);
        }
        return copyOnWriteArraySet;
    }

    public final void LJ(String str) {
        C593410N9c c593410N9cRemove = this.LIZIZ.remove(str);
        if (c593410N9cRemove != null) {
            Iterator<Map.Entry<String, CopyOnWriteArrayList<ECKitViewCacheParams>>> it = c593410N9cRemove.LIZ.entrySet().iterator();
            while (it.hasNext()) {
                Iterator<T> it2 = it.next().getValue().iterator();
                while (it2.hasNext()) {
                    IKitView.DefaultImpls.destroy$default(((ECKitViewCacheParams) it2.next()).LIZ, false, 1, null);
                }
            }
            c593410N9cRemove.LIZ.clear();
        }
    }

    public void saveKitView(String schema, ECKitViewCacheParams cache) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(cache, "cache");
        this.LIZ.LIZIZ(schema, cache);
    }

    @Override // com.bytedance.android.ec.hybrid.card.service.IKitViewCacheService
    public final void LIZIZ(Context context, String pageName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        LJ(LJFF(context, pageName));
    }

    public static String LJFF(Context context, String str) {
        Integer numValueOf;
        Activity activityFindActivity = ECHybridExtensionsKt.findActivity(context);
        if (activityFindActivity != null) {
            numValueOf = Integer.valueOf(activityFindActivity.hashCode());
        } else {
            numValueOf = null;
        }
        String strValueOf = String.valueOf(numValueOf);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strValueOf);
        sb.append('_');
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.android.ec.hybrid.card.service.IKitViewCacheService
    public final ECKitViewCacheParams LIZJ(Context context, String pageName, String schema) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(schema, "schema");
        C593410N9c c593410N9c = this.LIZIZ.get(LJFF(context, pageName));
        if (c593410N9c != null) {
            return c593410N9c.LIZ(schema);
        }
        return null;
    }

    @Override // com.bytedance.android.ec.hybrid.card.service.IKitViewCacheService
    public void saveKitView(Context context, String pageName, String schema, ECKitViewCacheParams cache) {
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(cache, "cache");
        final String strLJFF = LJFF(context, pageName);
        C593410N9c c593410N9c = this.LIZIZ.get(strLJFF);
        if (c593410N9c == null) {
            c593410N9c = new C593410N9c();
            this.LIZIZ.put(strLJFF, c593410N9c);
            ComponentCallbacks2 componentCallbacks2FindActivity = ECHybridExtensionsKt.findActivity(context);
            if ((componentCallbacks2FindActivity instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) componentCallbacks2FindActivity) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
                lifecycle.addObserver(new ByteXGenericLifecycleObserver(this, strLJFF) { // from class: X.0N9d
                    public final String a;
                    public final /* synthetic */ KitViewCacheService b;

                    @Override // androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                        if (event == Lifecycle.Event.ON_DESTROY) {
                            clear();
                        }
                    }

                    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                    public final void clear() {
                        this.b.LJ(this.a);
                    }

                    {
                        Intrinsics.checkNotNullParameter(strLJFF, "holderKey");
                        this.b = this;
                        this.a = strLJFF;
                    }
                });
            }
        }
        c593410N9c.LIZIZ(schema, cache);
        synchronized (this.LIZLLL) {
            if (this.LIZJ.containsKey(pageName)) {
                CopyOnWriteArraySet copyOnWriteArraySet = (CopyOnWriteArraySet) ((LinkedHashMap) this.LIZJ).get(pageName);
                if (copyOnWriteArraySet != null) {
                    copyOnWriteArraySet.add(Integer.valueOf(cache.LJIIL));
                }
            } else {
                Map<String, CopyOnWriteArraySet<Integer>> map = this.LIZJ;
                CopyOnWriteArraySet<Integer> copyOnWriteArraySet2 = new CopyOnWriteArraySet<>();
                copyOnWriteArraySet2.add(Integer.valueOf(cache.LJIIL));
                map.put(pageName, copyOnWriteArraySet2);
            }
        }
    }
}
