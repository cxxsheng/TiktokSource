package X;

import com.bytedance.dux.window.bean.BreakPointClass;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.109g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C192413109g {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final C960330azM LIZ(BreakPointClass windowSize) {
        Intrinsics.checkNotNullParameter(windowSize, "windowSize");
        if (!Intrinsics.areEqual(windowSize, BreakPointClass.LIZJ) && !Intrinsics.areEqual(windowSize, BreakPointClass.LIZLLL) && !Intrinsics.areEqual(windowSize, BreakPointClass.LJ) && !Intrinsics.areEqual(windowSize, BreakPointClass.LJFF) && !Intrinsics.areEqual(windowSize, BreakPointClass.LJI) && !Intrinsics.areEqual(windowSize, BreakPointClass.LJII) && !Intrinsics.areEqual(windowSize, BreakPointClass.LJIIIIZZ) && !Intrinsics.areEqual(windowSize, BreakPointClass.LJIIIZ)) {
            if (Intrinsics.areEqual(windowSize, BreakPointClass.LJIIJ)) {
                return new C960330azM(17.0f, 0.25f);
            }
            if (Intrinsics.areEqual(windowSize, BreakPointClass.LJIIJJI)) {
                return new C960330azM(17.0f, 0.25f, 326);
            }
            return new C960330azM(16.0f, 0.33333334f);
        }
        return new C960330azM(16.0f, 0.33333334f);
    }
}
