package X;

import android.graphics.Matrix;
import android.graphics.RectF;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.16w4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20976516w4 {
    public static final RectF LIZIZ(C170M c170m) {
        Intrinsics.checkNotNullParameter(c170m, "<this>");
        return new RectF(c170m.LJFF(), c170m.LJI(), c170m.LJFF() + c170m.LJ(), c170m.LJI() + c170m.LIZ());
    }

    public static final RectF LIZLLL(List<? extends RectF> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        float fCoerceAtMost = Float.MAX_VALUE;
        float fCoerceAtLeast = Float.MIN_VALUE;
        float fCoerceAtLeast2 = Float.MIN_VALUE;
        float fCoerceAtMost2 = Float.MAX_VALUE;
        for (RectF rectF : list) {
            fCoerceAtMost = RangesKt___RangesKt.coerceAtMost(fCoerceAtMost, rectF.left);
            fCoerceAtMost2 = RangesKt___RangesKt.coerceAtMost(fCoerceAtMost2, rectF.top);
            fCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(fCoerceAtLeast, rectF.right);
            fCoerceAtLeast2 = RangesKt___RangesKt.coerceAtLeast(fCoerceAtLeast2, rectF.bottom);
        }
        return new RectF(fCoerceAtMost, fCoerceAtMost2, fCoerceAtLeast, fCoerceAtLeast2);
    }

    public static final RectF LIZJ(List<C20954816sZ> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        int iCoerceAtMost = UserPublishActiveness.INVALID_VALUE;
        int iCoerceAtLeast = Integer.MIN_VALUE;
        int iCoerceAtLeast2 = Integer.MIN_VALUE;
        int iCoerceAtMost2 = UserPublishActiveness.INVALID_VALUE;
        for (C20954816sZ c20954816sZ : list) {
            iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(iCoerceAtMost, c20954816sZ.LIZIZ);
            iCoerceAtMost2 = RangesKt___RangesKt.coerceAtMost(iCoerceAtMost2, c20954816sZ.LIZJ);
            iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(iCoerceAtLeast, c20954816sZ.LIZIZ + c20954816sZ.LIZLLL);
            iCoerceAtLeast2 = RangesKt___RangesKt.coerceAtLeast(iCoerceAtLeast2, c20954816sZ.LIZJ + c20954816sZ.LJ);
        }
        return new RectF(iCoerceAtMost, iCoerceAtMost2, iCoerceAtLeast, iCoerceAtLeast2);
    }

    public static final RectF LJ(List<C20971516vG> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        int iCoerceAtMost = UserPublishActiveness.INVALID_VALUE;
        int iCoerceAtLeast = Integer.MIN_VALUE;
        int iCoerceAtLeast2 = Integer.MIN_VALUE;
        int iCoerceAtMost2 = UserPublishActiveness.INVALID_VALUE;
        for (C20971516vG c20971516vG : list) {
            iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(iCoerceAtMost, c20971516vG.LIZJ);
            iCoerceAtMost2 = RangesKt___RangesKt.coerceAtMost(iCoerceAtMost2, c20971516vG.LIZLLL);
            iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(iCoerceAtLeast, c20971516vG.LIZJ + c20971516vG.LJ);
            iCoerceAtLeast2 = RangesKt___RangesKt.coerceAtLeast(iCoerceAtLeast2, c20971516vG.LIZLLL + c20971516vG.LJFF);
        }
        return new RectF(iCoerceAtMost, iCoerceAtMost2, iCoerceAtLeast, iCoerceAtLeast2);
    }

    public static final Matrix LIZ(RectF from, RectF to) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to, "to");
        Matrix matrix = new Matrix();
        matrix.postTranslate(to.left - from.left, to.top - from.top);
        matrix.postScale(to.width() / from.width(), to.height() / from.height(), to.left, to.top);
        return matrix;
    }
}
