package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.ec.hybrid.list.util.ECDensityUtil;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04Ex, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1108004Ex {
    public static C1108004Ex LIZJ;
    public final Context LIZ;
    public float LIZIZ;

    public C1108004Ex(Context context) {
        this.LIZ = context;
        ECDensityUtil.INSTANCE.getClass();
        this.LIZIZ = ECDensityUtil.LJFF(context);
    }

    public final int LIZIZ(int i) {
        ECDensityUtil eCDensityUtil = ECDensityUtil.INSTANCE;
        Integer numValueOf = Integer.valueOf(i);
        Context context = this.LIZ;
        eCDensityUtil.getClass();
        return ECDensityUtil.LIZJ(numValueOf, context, true);
    }

    public final void LIZ(ViewGroup.MarginLayoutParams layoutParams, float[] margin) {
        Intrinsics.checkNotNullParameter(layoutParams, "layoutParams");
        Intrinsics.checkNotNullParameter(margin, "margin");
        if (margin.length != 4) {
            return;
        }
        float f = margin[0];
        if (f != 0.0f) {
            layoutParams.leftMargin = Math.round(f * this.LIZIZ);
        }
        float f2 = margin[1];
        if (f2 != 0.0f) {
            layoutParams.topMargin = Math.round(f2 * this.LIZIZ);
        }
        float f3 = margin[2];
        if (f3 != 0.0f) {
            layoutParams.rightMargin = Math.round(f3 * this.LIZIZ);
        }
        float f4 = margin[3];
        if (f4 != 0.0f) {
            layoutParams.bottomMargin = Math.round(f4 * this.LIZIZ);
        }
    }

    public final Pair<Integer, Integer> LIZJ(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int iRound = Math.round(size * this.LIZIZ);
        int iRound2 = Math.round(size2 * this.LIZIZ);
        ECDensityUtil eCDensityUtil = ECDensityUtil.INSTANCE;
        Context context = this.LIZ;
        eCDensityUtil.getClass();
        int iLJ = ECDensityUtil.LJ(context);
        int iLJ2 = ECDensityUtil.LJ(this.LIZ);
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.min(iRound, iLJ), mode);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(Math.min(iRound2, iLJ2), mode2);
        if (iMakeMeasureSpec > 0 && iMakeMeasureSpec2 > 0) {
            return TuplesKt.to(Integer.valueOf(iMakeMeasureSpec), Integer.valueOf(iMakeMeasureSpec2));
        }
        return TuplesKt.to(Integer.valueOf(i), Integer.valueOf(i2));
    }
}
