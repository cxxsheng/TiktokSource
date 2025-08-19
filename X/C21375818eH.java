package X;

import Y.AUListenerS189S0100000_1;
import Y.AUListenerS227S0100000_44;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeSplashInfo;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* renamed from: X.18eH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21375818eH {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final String LIZIZ(Aweme aweme) {
        AwemeSplashInfo splashInfo;
        AwemeSplashInfo.ClickArea clickArea;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (CommonAdDataBaseUtils.LJLJJLL(aweme) && CommonAdDataBaseUtils.LJJZZI(aweme) && !SplashAdServices.LIZIZ().LIZ(aweme)) {
            return CommonAdDataBaseUtils.LJIIJ(aweme);
        }
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ != null && (splashInfo = awemeRawAdLIZIZ.getSplashInfo()) != null && (clickArea = splashInfo.getClickArea()) != null) {
            return clickArea.getBackgroundColor();
        }
        return null;
    }

    @JvmStatic
    public static final String LIZ(Aweme aweme, String str) {
        Integer numValueOf;
        AwemeSplashInfo splashInfo;
        AwemeSplashInfo.ClickArea clickArea;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        String bgColorAlpha = null;
        if (awemeRawAdLIZIZ != null && (splashInfo = awemeRawAdLIZIZ.getSplashInfo()) != null && (clickArea = splashInfo.getClickArea()) != null) {
            bgColorAlpha = clickArea.getBgColorAlpha();
        }
        SplashAdLogger splashAdLogger = SplashAdLogger.SHOW;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getBgColorWithAlpha, button,alpha bg ");
        sb.append(bgColorAlpha);
        splashAdLogger.d("Button", StringBuilderCache.release(sb));
        if (bgColorAlpha != null && bgColorAlpha.length() == 2 && str != null && (numValueOf = Integer.valueOf(str.length())) != null) {
            if (numValueOf.intValue() == 7) {
                return StringsKt__StringsKt.replaceRange((CharSequence) str, 1, 1, (CharSequence) bgColorAlpha).toString();
            }
            if (numValueOf.intValue() == 6) {
                return StringsKt__StringsKt.replaceRange((CharSequence) str, 0, 0, (CharSequence) bgColorAlpha).toString();
            }
            if (numValueOf.intValue() == 9) {
                return StringsKt__StringsKt.replaceRange((CharSequence) str, 1, 3, (CharSequence) bgColorAlpha).toString();
            }
            if (numValueOf.intValue() != 8) {
                return str;
            }
            return StringsKt__StringsKt.replaceRange((CharSequence) str, 0, 2, (CharSequence) bgColorAlpha).toString();
        }
        return str;
    }

    @JvmStatic
    public static final void LIZJ(final ViewGroup clickBar, Aweme aweme) {
        Intrinsics.checkNotNullParameter(clickBar, "clickBar");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (CommonAdDataBaseUtils.LJLJJLL(aweme)) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(clickBar, R.id.a07);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(clickBar, R.id.ys6);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(clickBar, R.id.bpb);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(clickBar, R.id.iv5);
            int iLIZIZ = (int) C2198208cb.LIZIZ(clickBar.getContext(), 34.0f);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setPadding(iLIZIZ, 0, 0, 0);
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.setDuration(500L);
            valueAnimatorOfFloat.setInterpolator(PathInterpolatorCompat.create(0.0f, 0.0f, 0.4f, 1.0f));
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, 75));
            ALambdaS885S0100000_1 aLambdaS885S0100000_1 = new ALambdaS885S0100000_1(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, 29);
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.05f);
            valueAnimatorOfFloat2.setDuration(200L);
            valueAnimatorOfFloat2.setInterpolator(PathInterpolatorCompat.create(0.0f, 0.0f, 0.4f, 1.0f));
            valueAnimatorOfFloat2.addUpdateListener(new AUListenerS227S0100000_44((Function1) aLambdaS885S0100000_1, 0));
            ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(1.05f, 1.0f);
            valueAnimatorOfFloat3.setDuration(300L);
            valueAnimatorOfFloat3.setInterpolator(PathInterpolatorCompat.create(0.3f, 0.0f, 0.4f, 1.0f));
            valueAnimatorOfFloat3.addUpdateListener(new AUListenerS227S0100000_44((Function1) aLambdaS885S0100000_1, 0));
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.play(valueAnimatorOfFloat2).before(valueAnimatorOfFloat3).with(valueAnimatorOfFloat);
            TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.05DE
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(clickBar, R.id.ys6);
                    if (imageView != null) {
                        ViewGroup viewGroup = clickBar;
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(R.drawable.__res_0x7f08343d);
                        lightenImageRequestBuilderLoad.with(viewGroup.getContext());
                        lightenImageRequestBuilderLoad.autoPlayAnimations(true);
                        lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
                        lightenImageRequestBuilderLoad.intoImageView(imageView);
                        lightenImageRequestBuilderLoad.display();
                    }
                }
            });
            animatorSet.start();
        }
    }
}
