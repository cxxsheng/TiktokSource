package X;

import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* renamed from: X.0Ev3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C384140Ev3 {
    public static final C384140Ev3 LIZIZ = new C384140Ev3();
    public static final C384170Ev6 LIZJ = new Object() { // from class: X.0Ev6
    };
    public final HashMap<KClass<?>, InterfaceC384200Ev9> LIZ = new HashMap<>();

    public final <T extends InterfaceC384200Ev9> T LIZ(KClass<T> kClass) {
        Intrinsics.checkNotNullParameter(kClass, "kClass");
        T t2 = (T) this.LIZ.get(kClass);
        if (t2 == null) {
            return null;
        }
        return t2;
    }
}
