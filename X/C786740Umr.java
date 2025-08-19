package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Umr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C786740Umr {
    public static AbstractC786750Ums LIZ(int i, String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        switch (i) {
            case 0:
                return C786790Umw.LIZJ;
            case 1:
                return C786760Umt.LIZJ;
            case 2:
                return C786780Umv.LIZJ;
            case 3:
                return C786770Umu.LIZJ;
            case 4:
                return new C785960Ulb(Boolean.parseBoolean(args[0]));
            case 5:
                return new C785930UlY(Boolean.parseBoolean(args[0]));
            case 6:
                return new C786700Umn(Boolean.parseBoolean(args[0]));
            case 7:
                return new C785950Ula(Boolean.parseBoolean(args[0]));
            case 8:
                return new C785940UlZ(Boolean.parseBoolean(args[0]));
            case 9:
                return new C786800Umx(Integer.parseInt(args[0]));
            default:
                return null;
        }
    }
}
