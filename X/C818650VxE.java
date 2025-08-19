package X;

import X.InterfaceC956240asl;
import com.bytedance.android.livesdk.dslservice.util.DSLMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import defpackage.DuxComposeApiImplAndroid;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS70S1000000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.0VxE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C818650VxE<T extends InterfaceC956240asl> {
    public final DSLMonitor LIZ;
    public final ConcurrentHashMap<C2323751Fqs, ArrayList<WeakReference<T>>> LIZIZ;

    public C818650VxE(DSLMonitor monitor) {
        Intrinsics.checkNotNullParameter(monitor, "monitor");
        this.LIZ = monitor;
        this.LIZIZ = new ConcurrentHashMap<>();
    }

    public final void LIZJ(Function1<? super T, Unit> function) {
        Intrinsics.checkNotNullParameter(function, "function");
        Iterator<Map.Entry<C2323751Fqs, ArrayList<WeakReference<T>>>> it = this.LIZIZ.entrySet().iterator();
        while (it.hasNext()) {
            Iterator<T> it2 = it.next().getValue().iterator();
            while (it2.hasNext()) {
                DuxComposeApiImplAndroid duxComposeApiImplAndroid = (Object) ((Reference) it2.next()).get();
                if (duxComposeApiImplAndroid != null) {
                    Intrinsics.checkNotNull(duxComposeApiImplAndroid);
                    function.invoke(duxComposeApiImplAndroid);
                }
            }
        }
    }

    public final void LIZ(C2323751Fqs key, AbstractC2323761Fqt component) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(component, "component");
        WeakReference<T> weakReference = new WeakReference<>(component);
        if (this.LIZIZ.get(key) == null) {
            this.LIZIZ.put(key, new ArrayList<>());
        }
        ArrayList<WeakReference<T>> arrayList = this.LIZIZ.get(key);
        if (arrayList != null) {
            arrayList.add(weakReference);
        }
    }

    public final void LIZIZ(C2323751Fqs key, T t2) {
        Intrinsics.checkNotNullParameter(key, "key");
        ArrayList<WeakReference<T>> arrayList = this.LIZIZ.get(key);
        WeakReference<T> weakReference = null;
        if (arrayList != null) {
            Iterator<WeakReference<T>> it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                WeakReference<T> next = it.next();
                if (Intrinsics.areEqual(next.get(), t2)) {
                    weakReference = next;
                    break;
                }
            }
        }
        ArrayList<WeakReference<T>> arrayList2 = this.LIZIZ.get(key);
        if (arrayList2 != null) {
            TypeIntrinsics.asMutableCollection(arrayList2).remove(weakReference);
        }
    }

    public final void LIZLLL(C2323751Fqs key, Function1<? super T, Unit> function) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(function, "function");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refreshTemplate ");
        sb.append(key.LIZ);
        sb.append(' ');
        ArrayList<WeakReference<T>> arrayList = this.LIZIZ.get(key);
        if (arrayList != null) {
            numValueOf = Integer.valueOf(arrayList.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        this.LIZ.LIZLLL(new ALambdaS70S1000000_19(StringBuilderCache.release(sb), 21));
        ArrayList<WeakReference<T>> arrayList2 = this.LIZIZ.get(key);
        if (arrayList2 != null) {
            Iterator<WeakReference<T>> it = arrayList2.iterator();
            while (it.hasNext()) {
                T t2 = it.next().get();
                if (t2 != null) {
                    Intrinsics.checkNotNull(t2);
                    function.invoke(t2);
                }
            }
        }
    }
}
