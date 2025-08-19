package X;

import Y.AObjectS166S0100000_29;
import Y.AUListenerS213S0100000_29;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.animation.LinearInterpolator;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.tools.ContextExtKt;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.audio.wave.ui.IAudioControlView;
import com.ss.android.ugc.aweme.views.RoundedFrameLayout;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mP5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1399120mP5 implements IAudioControlView {
    public final RoundedFrameLayout a;
    public final DuxImageView b;
    public final C1399130mP6 c;
    public Animator d;
    public boolean e;

    @Override // com.ss.android.ugc.aweme.closefriends.audio.wave.ui.IAudioControlView
    public final void onErrorState() {
        IAudioControlView.DefaultImpls.onErrorState(this);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.audio.wave.ui.IAudioControlView
    public final void onRenderFirstFrame() {
        IAudioControlView.DefaultImpls.onRenderFirstFrame(this);
        this.e = true;
        onPlayingState();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.audio.wave.ui.IAudioControlView
    public final void onNonPlayingState() {
        IAudioControlView.DefaultImpls.onNonPlayingState(this);
        Animator animator = this.d;
        if (animator != null) {
            animator.cancel();
        }
        DuxImageView duxImageView = this.b;
        if (duxImageView != null) {
            duxImageView.setRotation(0.0f);
        }
        LIZ(ContextCompat.getDrawable(UGFileUtilsKt.getContext(), R.drawable.__res_0x7f084900));
    }

    @Override // com.ss.android.ugc.aweme.closefriends.audio.wave.ui.IAudioControlView
    public final void onPlayingState() {
        IAudioControlView.DefaultImpls.onPlayingState(this);
        if (!this.e) {
            return;
        }
        Animator animator = this.d;
        if (animator != null) {
            animator.cancel();
        }
        DuxImageView duxImageView = this.b;
        if (duxImageView != null) {
            duxImageView.setRotation(0.0f);
        }
        LIZ(ContextCompat.getDrawable(UGFileUtilsKt.getContext(), R.drawable.__res_0x7f0848ff));
    }

    @Override // com.ss.android.ugc.aweme.closefriends.audio.wave.ui.IAudioControlView
    public final void onBufferingState() {
        IAudioControlView.DefaultImpls.onBufferingState(this);
        LIZ(ContextCompat.getDrawable(UGFileUtilsKt.getContext(), R.drawable.__res_0x7f0848fe));
        if (this.d == null) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 360.0f);
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS213S0100000_29(this, 44));
            valueAnimatorOfFloat.setDuration(800L);
            valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
            valueAnimatorOfFloat.setRepeatCount(-1);
            valueAnimatorOfFloat.setRepeatMode(1);
            this.d = valueAnimatorOfFloat;
        }
        Animator animator = this.d;
        if (animator != null) {
            animator.start();
        }
    }

    public final void LIZ(Drawable drawable) {
        Context context;
        if (drawable != null) {
            DrawableCompat.wrap(drawable);
            Drawable drawableMutate = drawable.mutate();
            Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
            DuxImageView duxImageView = this.b;
            if (duxImageView == null || (context = duxImageView.getContext()) == null) {
                context = UGFileUtilsKt.getContext();
            }
            DrawableCompat.setTint(drawableMutate, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextPrimary));
            drawableMutate.setBounds(0, 0, 16, 16);
            DuxImageView duxImageView2 = this.b;
            if (duxImageView2 != null) {
                duxImageView2.setImageDrawable(drawableMutate);
            }
        }
    }

    public C1399120mP5(Context context, View view) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.a7v);
        RoundedFrameLayout roundedFrameLayout = (RoundedFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n_m_res_0x7f0a5f8a);
        this.a = roundedFrameLayout;
        if (roundedFrameLayout != null) {
            roundedFrameLayout.setRadius(DimensUtilKt.LIZIZ(16));
        }
        Activity activityLIZ = ContextExtKt.LIZ(context);
        if ((activityLIZ instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activityLIZ) != null) {
            this.c = C1398540mO9.LIZIZ(fragmentActivity);
            C1399130mP6 c1399130mP6LIZIZ = C1398540mO9.LIZIZ(fragmentActivity);
            if (c1399130mP6LIZIZ != null) {
                c1399130mP6LIZIZ.d.observe(fragmentActivity, new AObjectS166S0100000_29(this, 89));
            }
        }
    }
}
