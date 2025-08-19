package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.1ANw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2182731ANw implements C0RVH {
    public static final /* synthetic */ int g = 0;
    public final Effect a;
    public View b;
    public FrameLayout c;
    public View d;
    public boolean e;
    public final RunnableC2182741ANx f;

    @Override // X.C0RVH
    public final boolean isShowing() {
        return this.e;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.1ANx] */
    public C2182731ANw(Effect mEffect) {
        Intrinsics.checkNotNullParameter(mEffect, "mEffect");
        this.a = mEffect;
        this.f = new Runnable() { // from class: X.1ANx
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
                alphaAnimation.setDuration(300L);
                final C2182731ANw c2182731ANw = this.a;
                alphaAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: X.1ANy
                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationRepeat(Animation animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationStart(Animation animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationEnd(Animation animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        c2182731ANw.hide(true);
                    }
                });
                View view = this.a.d;
                if (view != null) {
                    view.startAnimation(alphaAnimation);
                }
            }
        };
    }

    @Override // X.C0RVH
    public final void hide(boolean z) {
        View view = this.d;
        if (view != null) {
            TimonTransmit.android_view_View_removeCallbacks(view, this.f);
        }
        FrameLayout frameLayout = this.c;
        if (frameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(frameLayout, this.b);
        }
        this.e = false;
    }

    @Override // X.C0RVH
    public final void LIZ(FrameLayout frameLayout) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        TextView textView;
        if (frameLayout == null) {
            return;
        }
        this.c = frameLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(frameLayout.getContext()), R.layout.__res_0x7f0d210d, frameLayout, false);
        this.b = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        FrameLayout frameLayout2 = this.c;
        if (frameLayout2 != null) {
            frameLayout2.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        }
        View view = this.b;
        SimpleDraweeView simpleDraweeView = null;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iuq);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.d = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view2 = this.b;
        if (view2 != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.y41)) != null) {
            String hint = this.a.getHint();
            if (hint == null) {
                hint = "";
            }
            textView.setText(hint);
        }
        View view3 = this.b;
        if (view3 != null) {
            simpleDraweeView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.y42);
        }
        C702360Ra3.LIZJ(simpleDraweeView, 8);
        View view4 = this.d;
        if (view4 != null) {
            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
            alphaAnimation.setDuration(300L);
            view4.startAnimation(alphaAnimation);
        }
        View view5 = this.d;
        if (view5 != null) {
            TimonTransmit.android_view_View_postDelayed(view5, this.f, 5000L);
        }
        this.e = true;
    }
}
