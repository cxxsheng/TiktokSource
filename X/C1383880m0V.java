package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.SettingsManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.tools.utils.UIUtils;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0m0V, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1383880m0V extends AbstractC1383890m0W {
    public int LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public int LJ;
    public int LJI;
    public int LJII;
    public int LJIIIZ;
    public int LJIIJ;
    public int LJIIJJI;
    public float LJIIL;
    public int LJIILL;
    public int LJIILLIIL;
    public final int LIZ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 58, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public Rect LJFF = new Rect();
    public Rect LJIIIIZZ = new Rect();
    public Rect LJIILIIL = new Rect();
    public boolean LJIILJJIL = true;

    @Override // com.bytedance.alligator.tools.now.camera.api.CameraLayoutCalculator
    public final int LIZ() {
        return this.LIZLLL;
    }

    @Override // com.bytedance.alligator.tools.now.camera.api.CameraLayoutCalculator
    public final int LIZIZ() {
        return this.LIZJ;
    }

    @Override // com.bytedance.alligator.tools.now.camera.api.CameraLayoutCalculator
    public final int LIZJ() {
        return this.LJI;
    }

    @Override // com.bytedance.alligator.tools.now.camera.api.CameraLayoutCalculator
    public final Rect LIZLLL() {
        return this.LJFF;
    }

    @Override // com.bytedance.alligator.tools.now.camera.api.CameraLayoutCalculator
    public final int LJFF() {
        return this.LJII;
    }

    @Override // com.bytedance.alligator.tools.now.camera.api.CameraLayoutCalculator
    public final int LJI() {
        return this.LJ;
    }

    @Override // com.bytedance.alligator.tools.now.camera.api.CameraLayoutCalculator
    public final Rect LJII() {
        return this.LJIIIIZZ;
    }

    @Override // com.bytedance.alligator.tools.now.camera.api.CameraLayoutCalculator
    public final boolean LJIIIIZZ() {
        return this.LJIILJJIL;
    }

    @Override // com.bytedance.alligator.tools.now.camera.api.CameraLayoutCalculator
    public final int LJIIIZ() {
        return this.LJIIJ;
    }

    @Override // com.bytedance.alligator.tools.now.camera.api.CameraLayoutCalculator
    public final Rect LJIIJJI() {
        return this.LJIILIIL;
    }

    @Override // com.bytedance.alligator.tools.now.camera.api.CameraLayoutCalculator
    public final float LJIIL() {
        return this.LJIIL;
    }

    @Override // com.bytedance.alligator.tools.now.camera.api.CameraLayoutCalculator
    public final int LJIILIIL() {
        return this.LJIIIZ;
    }

    @Override // com.bytedance.alligator.tools.now.camera.api.CameraLayoutCalculator
    public final int getAudioRecordCancelBtnBottomMargin() {
        return this.LJIILLIIL;
    }

    @Override // com.bytedance.alligator.tools.now.camera.api.CameraLayoutCalculator
    public final int getAudioRecordCancelTipBottomMargin() {
        return this.LJIILL;
    }

    @Override // com.bytedance.alligator.tools.now.camera.api.CameraLayoutCalculator
    public final int getRecordButtonBottomMargin() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.alligator.tools.now.camera.api.CameraLayoutCalculator
    public final int getTabHostBottomMargin() {
        return this.LJIIJJI;
    }

    public static Pair LJIILJJIL(float f, float f2, float f3) {
        float f4 = f3 * f;
        if (f2 >= f4) {
            return TuplesKt.to(Float.valueOf(f), Float.valueOf(f4));
        }
        return TuplesKt.to(Float.valueOf(f2 / f3), Float.valueOf(f2));
    }

    @Override // com.bytedance.alligator.tools.now.camera.api.CameraLayoutCalculator
    public final void LJIIJ(int i, int i2, Context context) throws Resources.NotFoundException {
        boolean z;
        float f;
        Intrinsics.checkNotNullParameter(context, "context");
        int i3 = C14HE.LJIIL;
        C920003bv.LIZ.getClass();
        float f2 = i;
        if (Math.min(f2, TypedValue.applyDimension(1, 480, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) / (i2 - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, C14HE.LJIIJ(context), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) >= 0.5625f) {
            z = true;
        } else {
            z = false;
        }
        this.LJIILJJIL = z;
        if (z) {
            this.LIZIZ = (int) UIUtils.dip2Px(context, 72.0f);
            this.LJ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        } else {
            this.LIZIZ = (int) UIUtils.dip2Px(context, 95.0f);
            this.LJ = this.LIZ - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        float fDip2Px = UIUtils.dip2Px(context, 44.0f) + C706770RhA.LJIILIIL(context);
        float fDip2Px2 = (i2 - this.LIZIZ) - UIUtils.dip2Px(context, 76.0f);
        boolean zLJIILJJIL = C1795780wir.LIZ().LJIIIIZZ().LJIILJJIL();
        float f3 = 16;
        float fRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        float f4 = fDip2Px + fRoundToInt;
        float f5 = fDip2Px2 - fRoundToInt;
        float f6 = 2;
        float f7 = (f4 + f5) / f6;
        float f8 = f5 - f4;
        Pair pairLJIILJJIL = LJIILJJIL(f2, f8, 1.3333334f);
        int iFloatValue = (int) ((Number) pairLJIILJJIL.getFirst()).floatValue();
        float fFloatValue = ((int) ((Number) pairLJIILJJIL.getSecond()).floatValue()) / 2;
        float f9 = f7 - fFloatValue;
        float f10 = fFloatValue + f7;
        int iMax = Math.max(0, (i - iFloatValue) / 2);
        Rect rect = new Rect();
        rect.left = iMax;
        rect.right = iMax + iFloatValue;
        rect.top = (int) f9;
        rect.bottom = (int) f10;
        float f11 = i2;
        this.LIZJ = (int) (f11 - Math.min(f10 - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), fDip2Px2 - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
        this.LJI = rect.top;
        this.LJII = i2 - rect.bottom;
        if (zLJIILJJIL) {
            int iDip2Px = this.LIZIZ + ((int) (UIUtils.dip2Px(context, 76.0f) + UIUtils.dip2Px(context, 10.0f)));
            this.LJIIJJI = iDip2Px;
            this.LIZJ = iDip2Px + ((int) (UIUtils.dip2Px(context, 54.0f) + UIUtils.dip2Px(context, 12.0f)));
        }
        this.LJFF = rect;
        Pair pairLJIILJJIL2 = LJIILJJIL(f2, f8, 1.0f);
        int iFloatValue2 = (int) ((Number) pairLJIILJJIL2.getFirst()).floatValue();
        float fFloatValue2 = ((int) ((Number) pairLJIILJJIL2.getSecond()).floatValue()) / 2;
        float f12 = f7 - fFloatValue2;
        float f13 = f7 + fFloatValue2;
        int iMax2 = Math.max(0, (i - iFloatValue2) / 2);
        Rect rect2 = new Rect();
        rect2.left = iMax2;
        rect2.right = iMax2 + iFloatValue2;
        rect2.top = (int) f12;
        rect2.bottom = (int) f13;
        this.LIZLLL = (int) (f11 - Math.min(f13 - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), fDip2Px2 - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
        this.LJIIIZ = rect2.top;
        this.LJIIJ = i2 - rect2.bottom;
        this.LJIIIIZZ = rect2;
        if (C1795780wir.LIZ().LJIIIIZZ().LJIJJ()) {
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.__res_0x7f0708c0);
            this.LJIILLIIL = this.LIZIZ + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 46, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + dimensionPixelSize;
            this.LJIILL = this.LIZIZ + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 110, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + dimensionPixelSize;
        }
        Rect primaryCameraPosition = this.LJFF;
        Intrinsics.checkNotNullParameter(primaryCameraPosition, "primaryCameraPosition");
        float fWidth = primaryCameraPosition.width() * SettingsManager.getInstance().getFloatValue("now_small_image_scale", 0.4f);
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        Rect rect3 = new Rect();
        rect3.left = iRoundToInt;
        rect3.right = MathKt__MathJVMKt.roundToInt(1.04f * fWidth) + iRoundToInt;
        rect3.top = iRoundToInt;
        rect3.bottom = iRoundToInt + MathKt__MathJVMKt.roundToInt(((fWidth / 3.0f) * 4) + (fWidth * f6 * 0.02f));
        this.LJIILIIL = rect3;
        int iWidth = this.LJFF.width();
        if (FamiliarFeedService.INSTANCE.getFamiliar24StoryService().LJJ()) {
            f = 0.0f;
        } else {
            f = iWidth * 0.09f;
        }
        this.LJIIL = f;
    }
}
