package Y;

import X.C1821670xOc;
import X.HandlerC791130Utw;
import android.animation.ValueAnimator;
import android.view.Window;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.android.xr.fusion.view.XrFeedShareSceneDispatcher;
import com.bytedance.android.xr.group.commonpreview.FeedShareMemberInfoDisplayView;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.playerkit.utils.VideoBrightHelper;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public class AUListenerS172S0300000_36 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.$t) {
            case 0:
                onAnimationUpdate$0(this, valueAnimator);
                break;
            case 1:
                onAnimationUpdate$1(this, valueAnimator);
                break;
        }
    }

    public static final void onAnimationUpdate$1(AUListenerS172S0300000_36 aUListenerS172S0300000_36, ValueAnimator valueAnimator) {
        ((VideoBrightHelper) aUListenerS172S0300000_36.l2).LJIIL((Window) aUListenerS172S0300000_36.l0, (WindowManager.LayoutParams) aUListenerS172S0300000_36.l1, ((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public static final void onAnimationUpdate$0(AUListenerS172S0300000_36 aUListenerS172S0300000_36, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        float animatedFraction = animation.getAnimatedFraction();
        int size = ((XrFeedShareSceneDispatcher) aUListenerS172S0300000_36.l0).d.size();
        for (int i = 0; i < size; i++) {
            ((XrFeedShareSceneDispatcher) aUListenerS172S0300000_36.l0).b.setAlpha(animatedFraction);
            FeedShareMemberInfoDisplayView feedShareMemberInfoDisplayView = (FeedShareMemberInfoDisplayView) aUListenerS172S0300000_36.l1;
            if (feedShareMemberInfoDisplayView != null) {
                feedShareMemberInfoDisplayView.setAlpha(1 - animatedFraction);
            }
        }
        if (animatedFraction == 1.0f) {
            FeedShareMemberInfoDisplayView feedShareMemberInfoDisplayView2 = (FeedShareMemberInfoDisplayView) aUListenerS172S0300000_36.l1;
            if (feedShareMemberInfoDisplayView2 != null) {
                XrFeedShareSceneDispatcher xrFeedShareSceneDispatcher = (XrFeedShareSceneDispatcher) aUListenerS172S0300000_36.l0;
                UIUtils.setViewVisibility(feedShareMemberInfoDisplayView2, 4);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(xrFeedShareSceneDispatcher.c, feedShareMemberInfoDisplayView2);
            }
            FeedShareMemberInfoDisplayView feedShareMemberInfoDisplayView3 = (FeedShareMemberInfoDisplayView) aUListenerS172S0300000_36.l1;
            if (feedShareMemberInfoDisplayView3 != null) {
                UIUtils.setViewVisibility(feedShareMemberInfoDisplayView3, 4);
            }
            C1821670xOc c1821670xOc = ((XrFeedShareSceneDispatcher.XrInteractDelegateHolder) aUListenerS172S0300000_36.l2).LIZJ;
            if (c1821670xOc != null) {
                HandlerC791130Utw handlerC791130Utw = c1821670xOc.j;
                if (handlerC791130Utw != null) {
                    QmiHandler.removeMessages2(handlerC791130Utw, 1002);
                }
                c1821670xOc.j = null;
                c1821670xOc.d = null;
            }
        }
    }

    public AUListenerS172S0300000_36(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
