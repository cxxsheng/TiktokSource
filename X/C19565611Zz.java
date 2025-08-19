package X;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11Zz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19565611Zz {
    public static final C19567811aL LIZ = new C19567811aL();

    @JvmStatic
    public static final <T> T LIZ(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return (T) LIZIZ(clazz);
    }

    public static Object LIZIZ(Class clazz) {
        Object objCreate;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        C19567811aL c19567811aL = LIZ;
        c19567811aL.getClass();
        InterfaceC19567011aD<?> interfaceC19567011aD = c19567811aL.LIZ.get(clazz);
        if (interfaceC19567011aD != null) {
            objCreate = interfaceC19567011aD.create();
        } else {
            objCreate = null;
        }
        if (!clazz.isInstance(objCreate)) {
            return null;
        }
        return clazz.cast(objCreate);
    }

    @JvmStatic
    public static final <T> void LIZJ(Class<T> clazz, final T t2) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        C19567811aL c19567811aL = LIZ;
        c19567811aL.getClass();
        InterfaceC19567011aD<?> interfaceC19567011aD = new InterfaceC19567011aD<Object>() { // from class: X.11aC
            @Override // X.InterfaceC19567011aD
            public final Object create() {
                return t2;
            }
        };
        if (!c19567811aL.LIZ.containsKey(clazz)) {
            c19567811aL.LIZ.put(clazz, interfaceC19567011aD);
        }
    }
}
