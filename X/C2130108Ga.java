package X;

import Y.ACListenerS40S0100000_2;
import Y.AUListenerS0S0203000_4;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatButton;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08Ga, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2130108Ga extends AbstractC1314280kCF {
    public Animator b;

    public C2130108Ga() {
        super(R.id._318_res_0x7f0ac2cd);
    }

    @Override // X.AbstractC1314280kCF
    public final void LIZJ() {
        Animator animator = this.b;
        if (animator != null) {
            animator.cancel();
        }
    }

    @Override // X.AbstractC1314280kCF
    public final void LJFF(View view) {
        Drawable background;
        GradientDrawable gradientDrawable;
        Intrinsics.checkNotNullParameter(view, "view");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._316_res_0x7f0ac2cb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 1733));
        AppCompatButton appCompatButton = (AppCompatButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._317_res_0x7f0ac2cc);
        ValueAnimator valueAnimatorOfFloat = ObjectAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setStartDelay(2000L);
        valueAnimatorOfFloat.setDuration(300L);
        if (appCompatButton != null) {
            background = appCompatButton.getBackground();
        } else {
            background = null;
        }
        if (background instanceof GradientDrawable) {
            gradientDrawable = (GradientDrawable) background;
            if (gradientDrawable != null) {
                gradientDrawable.mutate();
            }
        } else {
            gradientDrawable = null;
        }
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS0S0203000_4(gradientDrawable, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#573A3A3A"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55"), appCompatButton, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80FFFFFF"), 0));
        this.b = valueAnimatorOfFloat;
    }

    @Override // X.AbstractC1314280kCF
    public final void LIZIZ(Context context, LayoutInflater inflater, ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.LIZIZ(context, inflater, parent);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0a81, parent, true);
    }
}
