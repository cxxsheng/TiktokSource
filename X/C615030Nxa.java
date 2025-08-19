package X;

import X.InterfaceC583340MnZ;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nxa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C615030Nxa<T extends InterfaceC583340MnZ> implements ByteXGenericLifecycleObserver {
    public final Class<T> a;
    public final T b;
    public final String c;
    public final LifecycleOwner d;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        C615040Nxb<? extends InterfaceC583340MnZ> c615040Nxb;
        Class<T> clazz = this.a;
        String key = this.c;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(key, "key");
        ConcurrentHashMap<Class<? extends InterfaceC583340MnZ>, Map<String, C615040Nxb<? extends InterfaceC583340MnZ>>> concurrentHashMap = C615020NxZ.LIZ;
        Map<String, C615040Nxb<? extends InterfaceC583340MnZ>> map = concurrentHashMap.get(clazz);
        if (map != null && (c615040Nxb = map.get(key)) != null) {
            C615030Nxa<T> c615030Nxa = c615040Nxb.LIZIZ;
            if (c615030Nxa != null) {
                c615030Nxa.d.getLifecycle().removeObserver(c615030Nxa);
            }
            Map<String, C615040Nxb<? extends InterfaceC583340MnZ>> map2 = concurrentHashMap.get(clazz);
            if (map2 != null) {
                map2.remove(key);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C615030Nxa(Class clazz, InterfaceC583340MnZ ability, String key, Fragment owner) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(ability, "ability");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.a = clazz;
        this.b = ability;
        this.c = key;
        this.d = owner;
    }
}
