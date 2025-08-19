package X;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.model.AdHintData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;

/* renamed from: X.0kQa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1323170kQa {
    public static final /* synthetic */ int LIZ = 0;

    public static View LIZJ(View view, Aweme aweme) {
        AdHintData adHintData;
        AwemeRawAd awemeRawAdLIZIZ;
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            adHintData = awemeRawAdLIZIZ.getAdHintData();
        } else {
            adHintData = null;
        }
        if (!C21629519e6.LJJLL(aweme) && adHintData == null) {
            return null;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ijz);
    }

    public static void LIZ(View view, AnimatorSet animatorSet) {
        if (view == null) {
            return;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationX", 0.0f, -UIUtils.getScreenWidth(view.getContext()));
        objectAnimatorOfFloat.setDuration(460L);
        objectAnimatorOfFloat.setInterpolator(new InterpolatorC836940Wld(0.4f, 0.0f, 0.2f, 1.0f));
        animatorSet.playTogether(objectAnimatorOfFloat);
    }

    public static void LIZIZ(View view, AnimatorSet animatorSet) {
        if (view == null) {
            return;
        }
        view.setVisibility(0);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationX", -UIUtils.getScreenWidth(view.getContext()), 0.0f);
        objectAnimatorOfFloat.setDuration(460L);
        objectAnimatorOfFloat.setInterpolator(new InterpolatorC836940Wld(0.4f, 0.0f, 0.2f, 1.0f));
        animatorSet.playTogether(objectAnimatorOfFloat);
    }
}
