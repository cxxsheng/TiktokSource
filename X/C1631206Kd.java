package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06Kd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1631206Kd implements ByteXGenericLifecycleObserver {
    public final HashMap<Class<? extends C1528505rs>, HashSet<InterfaceC1631406Kf>> a = new HashMap<>();

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        Intrinsics.checkNotNullParameter(this, "layerEventDispatcher");
        HashMap<C1631206Kd, Integer> map = C1630906Ka.LIZIZ;
        if (map.containsKey(this)) {
            Integer num = map.get(this);
            map.remove(this);
            HashMap<Integer, C1631206Kd> map2 = C1630906Ka.LIZ;
            Intrinsics.checkNotNull(num);
            map2.remove(num);
        }
        this.a.clear();
    }

    public final void LIZIZ(C1528505rs event) {
        Intrinsics.checkNotNullParameter(event, "event");
        HashSet<InterfaceC1631406Kf> hashSet = this.a.get(event.getClass());
        if (hashSet != null) {
            Iterator<InterfaceC1631406Kf> it = hashSet.iterator();
            while (it.hasNext()) {
                it.next().onEvent(event);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ(InterfaceC1631406Kf interfaceC1631406Kf) {
        HashSet<InterfaceC1631406Kf> hashSet;
        ArrayList arrayList = new ArrayList();
        if (interfaceC1631406Kf != null) {
            arrayList.add(new C1631306Ke(interfaceC1631406Kf.Cc(), interfaceC1631406Kf));
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C1631306Ke c1631306Ke = (C1631306Ke) it.next();
            for (Object obj : c1631306Ke.LIZ) {
                if (this.a.containsKey(obj)) {
                    HashSet<InterfaceC1631406Kf> hashSet2 = this.a.get(obj);
                    Intrinsics.checkNotNull(hashSet2);
                    hashSet = hashSet2;
                } else {
                    hashSet = new HashSet<>();
                    this.a.put(obj, hashSet);
                }
                hashSet.add(c1631306Ke.LIZIZ);
            }
        }
    }
}
