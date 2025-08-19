package com.bytedance.android.livesdk.lifecycle;

import android.os.Looper;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.lifecycle.ILiveLifecycle;
import com.bytedance.android.livesdkapi.lifecycle.ILiveLifecycleForSaas;
import com.bytedance.android.livesdkapi.lifecycle.ILiveLifecycleInterceptor;
import com.bytedance.android.livesdkapi.lifecycle.ILiveLifecycleObserver;
import com.bytedance.common.utility.Logger;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public class LifeCycleService implements ILiveLifecycle, IService, ILifeCycleAware {
    public final List<ILiveLifecycleObserver> mObservers = new LinkedList();

    @Override // com.bytedance.android.livesdkapi.lifecycle.ILiveLifecycleForSaas
    public final /* synthetic */ void addInterceptor(ILiveLifecycleInterceptor iLiveLifecycleInterceptor) {
        ILiveLifecycleForSaas.CC.$default$addInterceptor(this, null);
    }

    @Override // com.bytedance.android.livesdkapi.lifecycle.ILiveLifecycleForSaas
    public final /* synthetic */ void removeInterceptor(ILiveLifecycleInterceptor iLiveLifecycleInterceptor) {
        ILiveLifecycleForSaas.CC.$default$removeInterceptor(this, null);
    }

    public LifeCycleService() {
        ServiceManager.registerService(ILifeCycleAware.class, this);
    }

    private final void checkMainThread() {
        if (!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) && Logger.debug()) {
            throw new IllegalThreadStateException("Must call in main thread");
        }
    }

    @Override // com.bytedance.android.livesdkapi.lifecycle.ILiveLifecycle
    public void removeObserver(ILiveLifecycleObserver observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        checkMainThread();
        removeInCollection(this.mObservers, observer);
    }

    private final <T> List<String> dumpClassNames(Collection<? extends T> collection) {
        Iterator<? extends T> it = collection.iterator();
        ArrayList arrayList = new ArrayList(collection.size());
        while (it.hasNext()) {
            arrayList.add(it.next().getClass().getName());
        }
        return arrayList;
    }

    @Override // com.bytedance.android.livesdkapi.lifecycle.ILiveLifecycle
    public void addObserver(ILiveLifecycleObserver observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        checkMainThread();
        this.mObservers.add(observer);
        if (Logger.debug() && this.mObservers.size() > 10) {
            List<String> listDumpClassNames = dumpClassNames(this.mObservers);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("too many observers:");
            sb.append(TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, listDumpClassNames));
            Logger.alertErrorInfo(StringBuilderCache.release(sb));
        }
    }

    @Override // com.bytedance.android.livesdk.lifecycle.ILifeCycleAware
    public void onEndSession(String roomId) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Iterator it = new ArrayList(this.mObservers).iterator();
        while (it.hasNext()) {
            ((ILiveLifecycleObserver) it.next()).onLifecycleEvent(ILiveLifecycleObserver.Event.EndSession, roomId, MapsKt__MapsKt.emptyMap());
        }
    }

    @Override // com.bytedance.android.livesdk.lifecycle.ILifeCycleAware
    public void onInteractionFragmentDestroy(String roomId) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Iterator it = new ArrayList(this.mObservers).iterator();
        while (it.hasNext()) {
            ((ILiveLifecycleObserver) it.next()).onLifecycleEvent(ILiveLifecycleObserver.Event.InteractionFragmentDestroy, roomId, MapsKt__MapsKt.emptyMap());
        }
    }

    @Override // com.bytedance.android.livesdk.lifecycle.ILifeCycleAware
    public void onShowLiveEnd(String roomId) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Iterator it = new ArrayList(this.mObservers).iterator();
        while (it.hasNext()) {
            ((ILiveLifecycleObserver) it.next()).onLifecycleEvent(ILiveLifecycleObserver.Event.ShowLiveEnd, roomId, MapsKt__MapsKt.emptyMap());
        }
    }

    private final <T> int removeInCollection(Collection<T> collection, T t2) {
        Iterator<T> it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (it.next() == t2) {
                it.remove();
                i++;
            }
        }
        return i;
    }

    @Override // com.bytedance.android.livesdk.lifecycle.ILifeCycleAware
    public void onEnterLiveRoomSuccess(String anchorId, String roomId) {
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Iterator it = new ArrayList(this.mObservers).iterator();
        while (it.hasNext()) {
            ((ILiveLifecycleObserver) it.next()).onLifecycleEvent(ILiveLifecycleObserver.Event.EnterLiveRoomSuccess, roomId, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("roomOwnerId", anchorId)));
        }
    }

    @Override // com.bytedance.android.livesdk.lifecycle.ILifeCycleAware
    public void onEndSession(String roomId, HashMap<String, String> map) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Iterator it = new ArrayList(this.mObservers).iterator();
        while (it.hasNext()) {
            ((ILiveLifecycleObserver) it.next()).onLifecycleEvent(ILiveLifecycleObserver.Event.EndSession, roomId, map);
        }
    }
}
