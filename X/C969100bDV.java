package X;

import java.util.HashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bDV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C969100bDV<T> {
    public final Function1<String, T> LIZ;
    public final HashMap<String, T> LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C969100bDV(Function1<? super String, ? extends T> factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        this.LIZ = factory;
        this.LIZIZ = new HashMap<>();
    }

    public static Object LIZ(C969100bDV c969100bDV, String scene) {
        T t2;
        T tInvoke;
        synchronized (c969100bDV) {
            Intrinsics.checkNotNullParameter(scene, "scene");
            if (!c969100bDV.LIZIZ.containsKey(scene) && (tInvoke = c969100bDV.LIZ.invoke(scene)) != null) {
                c969100bDV.LIZIZ.put(scene, tInvoke);
            }
            t2 = c969100bDV.LIZIZ.get(scene);
        }
        return t2;
    }
}
