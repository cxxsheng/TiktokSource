package X;

import com.bytedance.keva.Keva;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1D52, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1D52 {
    public static boolean LIZJ(InterfaceC2254221D4v interfaceC2254221D4v) {
        if ((interfaceC2254221D4v.getConfig().LIZ() & 4) == 4 && interfaceC2254221D4v.LJIILJJIL()) {
            return true;
        }
        return false;
    }

    public static boolean LIZLLL(InterfaceC2254221D4v interfaceC2254221D4v) {
        if ((interfaceC2254221D4v.getConfig().LIZ() & 8) == 8 && interfaceC2254221D4v.LJIILJJIL()) {
            return true;
        }
        return false;
    }

    public static boolean LJ(InterfaceC2254221D4v interfaceC2254221D4v) {
        if ((interfaceC2254221D4v.getConfig().LIZ() & 2) == 2 && interfaceC2254221D4v.LJIILJJIL()) {
            return true;
        }
        return false;
    }

    public static boolean LJFF(InterfaceC2254221D4v interfaceC2254221D4v) {
        if ((interfaceC2254221D4v.getConfig().LIZ() & 1) == 1 && interfaceC2254221D4v.LJIILJJIL()) {
            return true;
        }
        return false;
    }

    public static String[] LIZIZ(Keva keva, String key) {
        Intrinsics.checkNotNullParameter(keva, "keva");
        Intrinsics.checkNotNullParameter(key, "key");
        return C1024920cfX.LIZIZ(keva, key);
    }

    public static void LIZ(InterfaceC2254221D4v interfaceC2254221D4v, String key, Object obj, Keva keva) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(keva, "keva");
        C1024920cfX.LIZ(interfaceC2254221D4v, key, obj, false, keva);
    }
}
