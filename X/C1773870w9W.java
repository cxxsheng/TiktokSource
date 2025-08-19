package X;

import android.animation.AnimatorSet;
import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creativex.litecam.camera.LiteCamVECameraController;
import com.bytedance.creativex.litecam.preview.view.PreviewViewHelper;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.tools.utils.UIUtils;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS560S0200000_35;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0w9W, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1773870w9W extends FrameLayout {
    public final InterfaceC1765840vwZ a;
    public final C1773880w9X b;
    public final Lazy c;
    public final Lazy d;
    public boolean e;

    public final InterfaceC1773890w9Y getGestureDispatcher() {
        return getTouchHelper();
    }

    public final boolean getIsExposureSeekBarShowing() {
        return getPreviewViewHelper().LJ;
    }

    private final PreviewViewHelper getPreviewViewHelper() {
        return (PreviewViewHelper) this.d.getValue();
    }

    private final C1773920w9b getTouchHelper() {
        return (C1773920w9b) this.c.getValue();
    }

    public final boolean getExposureCompensationEnable() {
        if (this.e && this.a.getCameraECInfo() != null && this.a.LIZIZ()) {
            return true;
        }
        return false;
    }

    public final void setExposureCompensationEnable(boolean z) {
        this.e = z;
    }

    public final void setExposureCompensation(int i) {
        this.a.setExposureCompensation(i);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        getTouchHelper().onTouchEvent(event);
        if (Boolean.TRUE != null) {
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(true, event, this);
                    return true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.cre.litecam.pre2.PreviewRootView", "com_bytedance_creativex_litecam_preview_PreviewRootView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return true;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setExposureSeekBarProgress(float f) {
        PreviewViewHelper previewViewHelper = getPreviewViewHelper();
        if (previewViewHelper.LJIIJ) {
            ((AnimatorSet) previewViewHelper.LJII.getValue()).end();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(previewViewHelper.LIZIZ, previewViewHelper.LJI);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(previewViewHelper.LIZIZ, previewViewHelper.LIZIZ());
            previewViewHelper.LIZIZ.addView(previewViewHelper.LIZIZ());
            previewViewHelper.LIZIZ.addView(previewViewHelper.LJI);
            previewViewHelper.LJ = true;
        } else {
            ((AnimatorSet) previewViewHelper.LJIIIZ.getValue()).end();
            ((AnimatorSet) previewViewHelper.LJIIIIZZ.getValue()).end();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(previewViewHelper.LIZIZ, previewViewHelper.LJI);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(previewViewHelper.LIZIZ, previewViewHelper.LIZIZ());
            previewViewHelper.LIZIZ.addView(previewViewHelper.LIZIZ());
            previewViewHelper.LIZIZ.addView(previewViewHelper.LJI);
            previewViewHelper.LJ = true;
        }
        previewViewHelper.LIZIZ().setProgress(f);
        float progress = previewViewHelper.LIZIZ().getProgress();
        C632030Oju cameraECInfo = previewViewHelper.LIZJ.getCameraECInfo();
        if (cameraECInfo != null) {
            int i = cameraECInfo.LIZJ;
            int i2 = cameraECInfo.LIZ;
            if (Math.abs(i) < Math.abs(i2)) {
                i2 = -i;
            } else if (Math.abs(i2) < Math.abs(i)) {
                i = -i2;
            }
            previewViewHelper.LIZJ.setExposureCompensation((int) ((progress * (i2 - i)) + i));
        }
        ((AnimatorSet) previewViewHelper.LJIIIIZZ.getValue()).start();
        ((AnimatorSet) previewViewHelper.LJIIIZ.getValue()).start();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0w9X] */
    public C1773870w9W(Context context, LiteCamVECameraController cameraController) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cameraController, "cameraController");
        this.a = cameraController;
        this.b = new Object() { // from class: X.0w9X
            public final int LIZ = R.drawable.__res_0x7f081fdc;
        };
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS560S0200000_35(context, this, 23));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS560S0200000_35(context, this, 22));
    }

    public final void LIZ(float f, float f2) {
        float fDip2Px;
        PreviewViewHelper previewViewHelper = getPreviewViewHelper();
        if (previewViewHelper.LJ) {
            ((AnimatorSet) previewViewHelper.LJIIIIZZ.getValue()).end();
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(previewViewHelper.LIZIZ, previewViewHelper.LIZIZ());
        if (f > UIUtils.getScreenWidth(previewViewHelper.LIZ) - UIUtils.dip2Px(previewViewHelper.LIZ, 64.0f)) {
            fDip2Px = f - UIUtils.dip2Px(previewViewHelper.LIZ, 51.5f);
        } else {
            fDip2Px = f + UIUtils.dip2Px(previewViewHelper.LIZ, 51.5f);
        }
        double d = 0;
        double seekBarTotalLength = (previewViewHelper.LIZIZ().getSeekBarTotalLength() * 0.5d) + d;
        double seekBarTotalLength2 = d - (previewViewHelper.LIZIZ().getSeekBarTotalLength() * 0.5d);
        double d2 = f2;
        if (d2 >= seekBarTotalLength && d2 <= seekBarTotalLength2) {
            float[] fArr = {fDip2Px, f2};
            previewViewHelper.LJ = true;
            C1099204Bn c1099204BnLIZIZ = previewViewHelper.LIZIZ();
            float f3 = fArr[0];
            float f4 = fArr[1];
            c1099204BnLIZIZ.f = f3;
            c1099204BnLIZIZ.g = f4;
            C1099204Bn c1099204BnLIZIZ2 = previewViewHelper.LIZIZ();
            c1099204BnLIZIZ2.k = false;
            c1099204BnLIZIZ2.h = 0.5f;
            c1099204BnLIZIZ2.invalidate();
            previewViewHelper.LIZIZ().setAlpha(1.0f);
            previewViewHelper.LIZJ.setExposureCompensation(0);
            previewViewHelper.LIZIZ.addView(previewViewHelper.LIZIZ());
        }
    }
}
