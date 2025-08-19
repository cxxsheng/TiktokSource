package X;

import Y.ACListenerS53S0100000_16;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.graphics.RectF;
import android.util.Property;
import android.view.View;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RNW, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RNW extends C1FXB {
    public final boolean LJIIIZ;
    public boolean LJIIJ;
    public LinearLayout LJIIJJI;
    public boolean LJIIL;

    @Override // X.C1FXB
    public final View LIZLLL() {
        LinearLayout linearLayoutLIZJ = LIZJ();
        if (this.LJIIIZ && this.LIZJ && !this.LJIIL) {
            LinearLayout linearLayoutLIZ = LIZ(R.drawable.__res_0x7f08061a, R.string.__res_0x7f1120f6);
            this.LJIIJJI = linearLayoutLIZ;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(linearLayoutLIZ, 0);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "getChildAt(...)");
            C738060SqX c738060SqX = new C738060SqX();
            if (!c738060SqX.LIZ.getBoolean("read_text_guide_shown", false)) {
                c738060SqX.LIZ.storeBoolean("read_text_guide_shown", true);
                AnimatorSet animatorSet = new AnimatorSet();
                ObjectAnimator duration = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, (Property<View, Float>) View.ROTATION, 0.0f, 57.6f, -57.6f, 36.0f, -21.6f, 0.0f).setDuration(1000L);
                Intrinsics.checkNotNullExpressionValue(duration, "setDuration(...)");
                duration.setInterpolator(new TimeInterpolator() { // from class: X.0RNX
                    @Override // android.animation.TimeInterpolator
                    public final float getInterpolation(float f) {
                        float f2;
                        if ((0.0f <= f && f <= 0.18f) || (0.18f <= f && f <= 0.36f)) {
                            return f * 1.11f;
                        }
                        if (0.36f <= f && f <= 0.56f) {
                            f2 = 0.04f;
                        } else {
                            if (0.56f > f || f > 0.8f) {
                                return f;
                            }
                            f *= 0.833f;
                            f2 = 0.1336f;
                        }
                        return f + f2;
                    }
                });
                animatorSet.play(duration).after(duration.clone()).after(1500L);
                animatorSet.start();
            }
            LinearLayout linearLayout = this.LJIIJJI;
            if (linearLayout != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new AbstractViewOnClickListenerC693200R0x() { // from class: X.0QQE
                    @Override // X.AbstractViewOnClickListenerC693200R0x
                    public final void LIZ(View view) {
                        this.d.LJ(true);
                        C0QQD c0qqd = this.d.LIZIZ;
                        if (c0qqd != null) {
                            c0qqd.LIZIZ();
                        }
                    }
                });
            }
            linearLayoutLIZJ.addView(this.LJIIJJI);
            linearLayoutLIZJ.addView(LIZIZ());
        }
        LinearLayout linearLayoutLIZ2 = LIZ(R.drawable.__res_0x7f08061b, R.string.__res_0x7f1120cb);
        LinearLayout linearLayoutLIZ3 = LIZ(R.drawable.__res_0x7f080615, R.string.__res_0x7f1120f3);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayoutLIZ2, new ACListenerS53S0100000_16(this, 162));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayoutLIZ3, new ACListenerS53S0100000_16(this, 163));
        if (this.LIZJ) {
            linearLayoutLIZJ.addView(linearLayoutLIZ2);
        }
        if (this.LIZJ && this.LJIIJ) {
            linearLayoutLIZJ.addView(LIZIZ());
        }
        if (this.LJIIJ) {
            linearLayoutLIZJ.addView(linearLayoutLIZ3);
        }
        if (this.LJII) {
            LinearLayout linearLayoutLIZ4 = LIZ(R.drawable.__res_0x7f083328, R.string.__res_0x7f11230c);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayoutLIZ4, new ACListenerS53S0100000_16(this, 164));
            linearLayoutLIZJ.addView(linearLayoutLIZ4);
        }
        return linearLayoutLIZJ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0RNW(C744010T0i contentView, C0T10 c0t10, boolean z, boolean z2) {
        super(contentView, c0t10);
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        this.LJIIIZ = z;
        this.LJIIJ = z2;
    }

    @Override // X.C1FXB
    public final void LJFF(RectF helpBoxRect, int i, int i2, float f, C742340SxR extra) {
        Intrinsics.checkNotNullParameter(helpBoxRect, "helpBoxRect");
        Intrinsics.checkNotNullParameter(extra, "extra");
        super.LJFF(helpBoxRect, i, i2, f, extra);
    }
}
