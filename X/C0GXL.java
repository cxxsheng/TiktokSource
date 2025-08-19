package X;

import android.app.Activity;
import android.content.res.Resources;
import android.graphics.Outline;
import android.graphics.drawable.GradientDrawable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0GXL, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GXL {
    public final Activity LIZ;
    public final int LIZIZ;
    public int LIZJ;
    public final float LIZLLL;
    public final float LJ;
    public final float LJFF;
    public final float LJI;
    public final float LJII;
    public final float LJIIIIZZ;
    public final float LJIIIZ;
    public final C0GXV LJIIJ;
    public final C0GXV LJIIJJI;
    public final C0GXP LJIIL;
    public final C0GXP LJIILIIL;
    public final C0GXP LJIILJJIL;
    public C421270GXa LJIILL;

    public final C0GXV LIZJ() {
        if (this.LIZJ > 0) {
            float f = (((this.LIZIZ - r1) - this.LIZLLL) - this.LJFF) - this.LJI;
            C0GXV c0gxv = this.LJIIJ;
            return C0GXV.LIZ(C0GXT.LIZ(c0gxv.LIZ, new C0GXY(1.3333334f * f, f), null, 2), c0gxv.LIZIZ, c0gxv.LIZJ);
        }
        return this.LJIIJ;
    }

    public final GradientDrawable LIZ(float f) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(f);
        gradientDrawable.setStroke(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 0.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LIZ, R.color.__res_0x7f0624d3));
        gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LIZ, R.color.__res_0x7f060351));
        return gradientDrawable;
    }

    public final C0GXV LIZIZ(float f) {
        Pair pair;
        float f2 = this.LJ * f;
        if (f <= 1.7777778f && f >= 0.5625f) {
            pair = TuplesKt.to(this.LJIIL, this.LJIILIIL);
        } else {
            pair = TuplesKt.to(this.LJIILIIL, this.LJIILJJIL);
        }
        C0GXP c0gxp = (C0GXP) pair.getFirst();
        C0GXP c0gxp2 = (C0GXP) pair.getSecond();
        if (f2 > this.LJII) {
            if (this.LIZJ > 0) {
                float f3 = (((this.LIZIZ - r2) - this.LIZLLL) - this.LJIIIIZZ) - this.LJIIIZ;
                C0GXV c0gxv = this.LJIIJJI;
                C0GXT c0gxt = new C0GXT(new C0GXY(1.3333334f * f3, f3), c0gxp2);
                C0GXQ c0gxqLIZ = C0GXQ.LIZ(this.LJIIJJI.LIZIZ, c0gxp);
                C0GXQ c0gxqLIZ2 = C0GXQ.LIZ(this.LJIIJJI.LIZJ, c0gxp2);
                c0gxv.getClass();
                return C0GXV.LIZ(c0gxt, c0gxqLIZ, c0gxqLIZ2);
            }
            return C0GXV.LIZ(C0GXT.LIZ(this.LJIIJJI.LIZ, null, c0gxp, 1), C0GXQ.LIZ(this.LJIIJJI.LIZIZ, c0gxp), C0GXQ.LIZ(this.LJIIJJI.LIZJ, c0gxp2));
        }
        C0GXV c0gxvLIZJ = LIZJ();
        return C0GXV.LIZ(C0GXT.LIZ(c0gxvLIZJ.LIZ, null, c0gxp2, 1), C0GXQ.LIZ(c0gxvLIZJ.LIZIZ, c0gxp), C0GXQ.LIZ(c0gxvLIZJ.LIZJ, c0gxp2));
    }

    /* JADX WARN: Type inference failed for: r12v1, types: [X.08L9] */
    /* JADX WARN: Type inference failed for: r13v3, types: [X.08L9] */
    /* JADX WARN: Type inference failed for: r14v1, types: [X.08L9] */
    public C0GXL(Activity activity, int i, int i2) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
        this.LIZIZ = i;
        Resources resources = activity.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        float dimension = resources.getDimension(R.dimen.__res_0x7f0700f3);
        this.LIZLLL = resources.getDimension(R.dimen.__res_0x7f0700f4);
        float dimension2 = resources.getDimension(R.dimen.__res_0x7f0700f1);
        float dimension3 = resources.getDimension(R.dimen.__res_0x7f0700ef);
        float dimension4 = resources.getDimension(R.dimen.__res_0x7f0700f2);
        this.LJFF = dimension4;
        float dimension5 = resources.getDimension(R.dimen.__res_0x7f0700f0);
        this.LJI = dimension5;
        float f = i - dimension;
        float f2 = (f - dimension2) - dimension3;
        this.LJ = f2;
        float f3 = f2 * 1.3333334f;
        float fCoerceAtMost = RangesKt___RangesKt.coerceAtMost(i2 - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 72, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), f3);
        this.LJII = fCoerceAtMost;
        float f4 = fCoerceAtMost / 1.3333334f;
        float f5 = (f - f4) / (dimension2 + dimension3);
        float f6 = dimension2 * f5;
        float f7 = dimension3 * f5;
        float f8 = dimension4 * f5;
        this.LJIIIIZZ = f8;
        float f9 = f5 * dimension5;
        this.LJIIIZ = f9;
        float f10 = 20;
        GradientDrawable gradientDrawableLIZ = LIZ(TypedValue.applyDimension(1, f10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        final float fApplyDimension = TypedValue.applyDimension(1, f10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        C0GXP c0gxp = new C0GXP(gradientDrawableLIZ, new ViewOutlineProvider() { // from class: X.08L9
            @Override // android.view.ViewOutlineProvider
            public final void getOutline(View view, Outline outline) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(outline, "outline");
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), fApplyDimension);
            }
        }, TypedValue.applyDimension(1, (float) 20.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.LJIIL = c0gxp;
        float f11 = 16;
        GradientDrawable gradientDrawableLIZ2 = LIZ(TypedValue.applyDimension(1, f11, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        final float fApplyDimension2 = TypedValue.applyDimension(1, f11, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        C0GXP c0gxp2 = new C0GXP(gradientDrawableLIZ2, new ViewOutlineProvider() { // from class: X.08L9
            @Override // android.view.ViewOutlineProvider
            public final void getOutline(View view, Outline outline) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(outline, "outline");
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), fApplyDimension2);
            }
        }, TypedValue.applyDimension(1, (float) 16.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.LJIILIIL = c0gxp2;
        float f12 = 12;
        GradientDrawable gradientDrawableLIZ3 = LIZ(TypedValue.applyDimension(1, f12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        final float fApplyDimension3 = TypedValue.applyDimension(1, f12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        this.LJIILJJIL = new C0GXP(gradientDrawableLIZ3, new ViewOutlineProvider() { // from class: X.08L9
            @Override // android.view.ViewOutlineProvider
            public final void getOutline(View view, Outline outline) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(outline, "outline");
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), fApplyDimension3);
            }
        }, TypedValue.applyDimension(1, (float) 12.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.LJIIJ = new C0GXV(new C0GXT(new C0GXY(f3, f2), c0gxp), new C0GXQ(dimension2, dimension3, c0gxp), new C0GXQ(dimension4, dimension5, c0gxp2));
        this.LJIIJJI = new C0GXV(new C0GXT(new C0GXY(fCoerceAtMost, f4), c0gxp), new C0GXQ(f6, f7, c0gxp), new C0GXQ(f8, f9, c0gxp2));
        this.LJIILL = new C421270GXa(new C0GXY(TypedValue.applyDimension(1, 64, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), 0.0f), new C0GXY(activity.getResources().getDimension(R.dimen.__res_0x7f0700f6), 0.0f));
    }
}
