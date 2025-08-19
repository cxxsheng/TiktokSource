package X;

import com.bytedance.dux.window.bean.BreakPointClass;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.109f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C192412109f {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final C960320azL LIZ(BreakPointClass windowSize) {
        Intrinsics.checkNotNullParameter(windowSize, "windowSize");
        if (!Intrinsics.areEqual(windowSize, BreakPointClass.LIZJ) && !Intrinsics.areEqual(windowSize, BreakPointClass.LIZLLL) && !Intrinsics.areEqual(windowSize, BreakPointClass.LJ) && !Intrinsics.areEqual(windowSize, BreakPointClass.LJFF) && !Intrinsics.areEqual(windowSize, BreakPointClass.LJI) && !Intrinsics.areEqual(windowSize, BreakPointClass.LJII) && !Intrinsics.areEqual(windowSize, BreakPointClass.LJIIIIZZ) && !Intrinsics.areEqual(windowSize, BreakPointClass.LJIIIZ)) {
            if (Intrinsics.areEqual(windowSize, BreakPointClass.LJIIJ)) {
                return new C960320azL(17.0f, 0.25f);
            }
            if (Intrinsics.areEqual(windowSize, BreakPointClass.LJIIJJI)) {
                return new C960320azL(17.0f, 0.25f, 342);
            }
            return new C960320azL(16.0f, 0.33333334f);
        }
        return new C960320azL(16.0f, 0.33333334f);
    }
}
