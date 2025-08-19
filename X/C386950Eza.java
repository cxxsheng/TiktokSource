package X;

import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0Eza, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final /* synthetic */ class C386950Eza {
    public static int LIZ(float f, InterfaceC371120Ea3 interfaceC371120Ea3) {
        float fLJJLIIIJJIZ = interfaceC371120Ea3.LJJLIIIJJIZ(f);
        if (Float.isInfinite(fLJJLIIIJJIZ)) {
            return UserPublishActiveness.INVALID_VALUE;
        }
        return MathKt__MathJVMKt.roundToInt(fLJJLIIIJJIZ);
    }

    public static float LIZIZ(InterfaceC371120Ea3 interfaceC371120Ea3, long j) {
        if (C392090FIu.LIZ(C0FIR.LIZIZ(j), 4294967296L)) {
            return interfaceC371120Ea3.LJJLIIIJJIZ(interfaceC371120Ea3.LJJJIL(j));
        }
        "Only Sp can convert to Px".toString();
        throw new IllegalStateException("Only Sp can convert to Px");
    }

    public static long LIZJ(InterfaceC371120Ea3 interfaceC371120Ea3, long j) {
        int i = C386930EzY.LIZJ;
        if (j != C386930EzY.LIZIZ) {
            return C386410Eyi.LIZ(interfaceC371120Ea3.LJJLIIIJJIZ(C386930EzY.LIZIZ(j)), interfaceC371120Ea3.LJJLIIIJJIZ(C386930EzY.LIZ(j)));
        }
        int i2 = C387000Ezf.LIZLLL;
        return C387000Ezf.LIZJ;
    }
}
