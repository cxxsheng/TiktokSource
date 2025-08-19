package X;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSWatermark;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSWatermarkIcon;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.livesdk.view.LiveImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0a0k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C922750a0k extends LiveImageView {
    public final Integer a;
    public final List<VSWatermarkIcon> b;
    public final boolean c;
    public final int d;
    public RelativeLayout.LayoutParams e;
    public int f;
    public int g;
    public int h;
    public float i;
    public float j;
    public float k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f2701m;

    @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    @Override // com.bytedance.livesdk.view.LiveImageView, com.facebook.drawee.view.SimpleDraweeView, com.facebook.drawee.view.GenericDraweeView, com.facebook.drawee.view.DraweeView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.li.pr.v.VSWatermarkView", "com_bytedance_livesdk_profile_view_VSWatermarkView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C922750a0k(Context context, VSWatermark vsWatermark, int i) {
        Integer numValueOf;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(vsWatermark, "vsWatermark");
        Long l = vsWatermark.position;
        if (l != null) {
            numValueOf = Integer.valueOf((int) l.longValue());
        } else {
            numValueOf = null;
        }
        this.a = numValueOf;
        this.b = vsWatermark.vsWatermarkIcon;
        this.c = false;
        this.d = i;
    }

    public final void LJIIL(int i, int i2, boolean z, boolean z2) {
        RelativeLayout.LayoutParams layoutParams = null;
        if (z) {
            RelativeLayout.LayoutParams layoutParams2 = this.e;
            if (layoutParams2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("imageParams");
                layoutParams2 = null;
            }
            layoutParams2.addRule(11);
            RelativeLayout.LayoutParams layoutParams3 = this.e;
            if (layoutParams3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("imageParams");
                layoutParams3 = null;
            }
            layoutParams3.rightMargin = i;
        } else {
            RelativeLayout.LayoutParams layoutParams4 = this.e;
            if (layoutParams4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("imageParams");
                layoutParams4 = null;
            }
            layoutParams4.addRule(9);
            RelativeLayout.LayoutParams layoutParams5 = this.e;
            if (layoutParams5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("imageParams");
                layoutParams5 = null;
            }
            layoutParams5.leftMargin = i;
        }
        if (z2) {
            RelativeLayout.LayoutParams layoutParams6 = this.e;
            if (layoutParams6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("imageParams");
                layoutParams6 = null;
            }
            layoutParams6.addRule(10);
            RelativeLayout.LayoutParams layoutParams7 = this.e;
            if (layoutParams7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("imageParams");
            } else {
                layoutParams = layoutParams7;
            }
            layoutParams.topMargin = i2;
            return;
        }
        RelativeLayout.LayoutParams layoutParams8 = this.e;
        if (layoutParams8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imageParams");
            layoutParams8 = null;
        }
        layoutParams8.addRule(12);
        RelativeLayout.LayoutParams layoutParams9 = this.e;
        if (layoutParams9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imageParams");
        } else {
            layoutParams = layoutParams9;
        }
        layoutParams.bottomMargin = i2;
    }

    public final void LJI(int i, int i2, int i3, int i4, int i5) {
        RelativeLayout.LayoutParams layoutParams = this.e;
        RelativeLayout.LayoutParams layoutParams2 = null;
        if (layoutParams == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imageParams");
            layoutParams = null;
        }
        layoutParams.width = i;
        RelativeLayout.LayoutParams layoutParams3 = this.e;
        if (layoutParams3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imageParams");
            layoutParams3 = null;
        }
        layoutParams3.height = i2;
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 != 3) {
                    if (i3 == 4) {
                        LJIIL(i4, i5, true, false);
                    }
                } else {
                    LJIIL(i4, i5, false, false);
                }
            } else {
                LJIIL(i4, i5, true, true);
            }
        } else {
            LJIIL(i4, i5, false, true);
        }
        RelativeLayout.LayoutParams layoutParams4 = this.e;
        if (layoutParams4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imageParams");
        } else {
            layoutParams2 = layoutParams4;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams2);
    }
}
