package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.live.core.tetris.layout.IViewPool;
import com.bytedance.android.live.core.tetris.layout.LiveAsyncLayoutInflater;
import com.bytedance.android.live.core.tetris.layout.ViewState;
import com.bytedance.android.live.core.tetris.layout.ViewWrapper;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0asD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C955900asD implements IViewPool, ByteXGenericLifecycleObserver {
    public final AppCompatActivity a;
    public final HashMap<Integer, HashSet<ViewWrapper>> b;
    public final LiveAsyncLayoutInflater c;
    public final Map<Class<? extends View>, ViewGroup> d;
    public boolean e;
    public final int f;
    public InterfaceC955940asH g;
    public final C955910asE h;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            release();
        }
    }

    @Override // com.bytedance.android.live.core.tetris.layout.IViewPool
    public final int getOffScreenCache() {
        return this.f;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void release() {
        this.b.clear();
        InterfaceC955940asH interfaceC955940asH = this.g;
        if (interfaceC955940asH != null) {
            interfaceC955940asH.LIZ(this.a);
        }
        this.g = null;
    }

    @Override // com.bytedance.android.live.core.tetris.layout.IViewPool
    public final int getCacheCount(int i) {
        HashSet<ViewWrapper> hashSet = this.b.get(Integer.valueOf(i));
        if (hashSet == null) {
            return 0;
        }
        return hashSet.size();
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0asE] */
    public C955900asD(AppCompatActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = activity;
        this.b = new HashMap<>();
        this.c = new LiveAsyncLayoutInflater(activity);
        this.d = new LinkedHashMap();
        this.f = 1;
        this.h = new LiveAsyncLayoutInflater.OnInflateFinishedListener() { // from class: X.0asE
            @Override // com.bytedance.android.live.core.tetris.layout.LiveAsyncLayoutInflater.OnInflateFinishedListener
            public final void onInflateFinished(View view, int i, ViewGroup viewGroup) {
                HashSet<ViewWrapper> hashSet;
                Intrinsics.checkNotNullParameter(view, "view");
                C955900asD c955900asD = this.LIZ;
                ViewWrapper viewWrapper = new ViewWrapper(view, ViewState.CREATED);
                if (c955900asD.b.get(Integer.valueOf(i)) != null) {
                    HashSet<ViewWrapper> hashSet2 = c955900asD.b.get(Integer.valueOf(i));
                    Intrinsics.checkNotNull(hashSet2);
                    hashSet = hashSet2;
                } else {
                    hashSet = new HashSet<>();
                    c955900asD.b.put(Integer.valueOf(i), hashSet);
                }
                hashSet.add(viewWrapper);
            }
        };
    }

    @Override // com.bytedance.android.live.core.tetris.layout.IViewPool
    public final boolean LIZ(int i) {
        HashSet<ViewWrapper> hashSet = this.b.get(Integer.valueOf(i));
        if (hashSet == null) {
            return false;
        }
        Iterator<ViewWrapper> it = hashSet.iterator();
        while (it.hasNext()) {
            ViewWrapper next = it.next();
            if (next.getViewState() == ViewState.CREATED) {
                if (next == null) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.android.live.core.tetris.layout.IViewPool
    public final View LIZIZ(int i) {
        ViewWrapper next;
        HashSet<ViewWrapper> hashSet = this.b.get(Integer.valueOf(i));
        if (hashSet == null) {
            return null;
        }
        Iterator<ViewWrapper> it = hashSet.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next.getViewState() == ViewState.CREATED) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        ViewWrapper viewWrapper = next;
        if (viewWrapper != null) {
            if (LiveInfraSettingKeys.LIVE_FIX_VIEWPOOL_LEAK.getValue().booleanValue()) {
                hashSet.remove(viewWrapper);
                viewWrapper.setViewState(ViewState.USING);
            } else {
                viewWrapper.setViewState(ViewState.USING);
                hashSet.remove(viewWrapper);
            }
        }
        if (viewWrapper == null) {
            return null;
        }
        return viewWrapper.getView();
    }

    @Override // com.bytedance.android.live.core.tetris.layout.IViewPool
    public final void preInflateWithParentClass(int i, Class<? extends View> cls) throws IllegalAccessException, InterruptedException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        ViewGroup viewGroup;
        if (cls == null) {
            viewGroup = null;
        } else if (this.d.containsKey(cls)) {
            viewGroup = (ViewGroup) ((LinkedHashMap) this.d).get(cls);
        } else {
            View viewNewInstance = cls.getDeclaredConstructor(Context.class).newInstance(this.a);
            Map<Class<? extends View>, ViewGroup> map = this.d;
            Intrinsics.checkNotNull(viewNewInstance, "null cannot be cast to non-null type android.view.ViewGroup");
            viewGroup = (ViewGroup) viewNewInstance;
            map.put(cls, viewGroup);
        }
        this.c.inflate(i, viewGroup, this.h);
    }

    @Override // com.bytedance.android.live.core.tetris.layout.IViewPool
    public final View inflate(int i, ViewGroup viewGroup, boolean z) throws Throwable {
        if (LIZ(i)) {
            View viewLIZIZ = LIZIZ(i);
            if (z && viewGroup != null) {
                viewGroup.addView(viewLIZIZ);
            }
            if (viewLIZIZ == null) {
                viewLIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), i, viewGroup, z);
            }
            Intrinsics.checkNotNull(viewLIZIZ);
            return viewLIZIZ;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), i, viewGroup, z);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
