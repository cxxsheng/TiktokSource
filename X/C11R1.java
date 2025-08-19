package X;

import com.bytedance.android.gamecp.base.core.service.depend.ProgressData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11R1, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11R1 {
    public static C11R2 LIZIZ(int i) {
        C11R2 c11r2 = new C11R2();
        if (i != 12 && i != 13) {
            c11r2.LIZ = Integer.valueOf(i);
            return c11r2;
        }
        c11r2.LIZ = 3;
        return c11r2;
    }

    public static C11R2 LIZ(int i, ProgressData progressData) {
        Intrinsics.checkNotNullParameter(progressData, "progressData");
        C11R2 c11r2 = new C11R2();
        c11r2.LIZ = Integer.valueOf(i);
        c11r2.LIZLLL = progressData;
        c11r2.LIZIZ = Integer.valueOf(C11U6.LJI(progressData));
        return c11r2;
    }
}
