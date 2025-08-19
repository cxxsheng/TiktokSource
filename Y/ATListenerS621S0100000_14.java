package Y;

import X.C619990ODi;
import X.RunnableC620000ODj;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.livesdk.livecommerce.playback.widget.VideoPlaybackSeekBar;
import com.bytedance.android.shopping.store.home.presenter.ECShopAutoCollapsePresenter;
import com.bytedance.android.shopping.store.shopfeed.presenter.ECShopMomentFlowGuidePresenter;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public class ATListenerS621S0100000_14 implements View.OnTouchListener {
    public final int $t;
    public Object l0;

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        switch (this.$t) {
            case 0:
                return onTouch$0(this, view, motionEvent);
            case 1:
                return onTouch$1(this, view, motionEvent);
            case 2:
                return onTouch$2(this, view, motionEvent);
            case 3:
                return onTouch$3(this, view, motionEvent);
            case 4:
                return onTouch$4(this, view, motionEvent);
            default:
                return false;
        }
    }

    public ATListenerS621S0100000_14(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final boolean onTouch$0(ATListenerS621S0100000_14 aTListenerS621S0100000_14, View view, MotionEvent motionEvent) {
        ((ECShopAutoCollapsePresenter) aTListenerS621S0100000_14.l0).v = true;
        return false;
    }

    public static final boolean onTouch$1(ATListenerS621S0100000_14 aTListenerS621S0100000_14, View view, MotionEvent motionEvent) {
        ((ECShopAutoCollapsePresenter) aTListenerS621S0100000_14.l0).v = true;
        return false;
    }

    public static final boolean onTouch$2(ATListenerS621S0100000_14 aTListenerS621S0100000_14, View view, MotionEvent motionEvent) {
        ECShopMomentFlowGuidePresenter eCShopMomentFlowGuidePresenter = (ECShopMomentFlowGuidePresenter) aTListenerS621S0100000_14.l0;
        LottieAnimationView lottieAnimationView = eCShopMomentFlowGuidePresenter.e;
        if (lottieAnimationView != null) {
            lottieAnimationView.cancelAnimation();
        }
        FrameLayout frameLayout = eCShopMomentFlowGuidePresenter.d;
        if (frameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
        }
        FrameLayout frameLayout2 = eCShopMomentFlowGuidePresenter.d;
        if (frameLayout2 != null) {
            frameLayout2.setVisibility(8);
            return false;
        }
        return false;
    }

    public static final boolean onTouch$3(ATListenerS621S0100000_14 aTListenerS621S0100000_14, View view, MotionEvent motionEvent) {
        Rect rect = new Rect();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getHitRect((VideoPlaybackSeekBar) aTListenerS621S0100000_14.l0, rect);
        if (motionEvent.getAction() == 0 && (motionEvent.getX() < rect.left || motionEvent.getX() > rect.right)) {
            return false;
        }
        float fHeight = rect.top + (rect.height() / 2.0f);
        float x = motionEvent.getX() - rect.left;
        if (x < 0.0f) {
            x = 0.0f;
        } else if (x > rect.width()) {
            x = rect.width();
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent.getDownTime(), motionEvent.getEventTime(), motionEvent.getAction(), x, fHeight, motionEvent.getMetaState());
        VideoPlaybackSeekBar videoPlaybackSeekBar = (VideoPlaybackSeekBar) aTListenerS621S0100000_14.l0;
        Intrinsics.checkNotNull(motionEventObtain);
        return videoPlaybackSeekBar.onTouchEvent(motionEventObtain);
    }

    public static final boolean onTouch$4(ATListenerS621S0100000_14 aTListenerS621S0100000_14, View view, MotionEvent motionEvent) {
        int longPressTimeout;
        Integer num;
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    C619990ODi c619990ODi = (C619990ODi) aTListenerS621S0100000_14.l0;
                    QmiHandler.removeCallbacks2(c619990ODi.LIZLLL, c619990ODi.LJ);
                } else {
                    C619990ODi c619990ODi2 = (C619990ODi) aTListenerS621S0100000_14.l0;
                    float rawX = motionEvent.getRawX();
                    float rawY = motionEvent.getRawY();
                    float fAbs = Math.abs(rawX - c619990ODi2.LJII);
                    float fAbs2 = Math.abs(rawY - c619990ODi2.LJIIIIZZ);
                    if ((fAbs * fAbs) + (fAbs2 * fAbs2) > c619990ODi2.LJI.getScaledTouchSlop() * c619990ODi2.LJI.getScaledTouchSlop()) {
                        C619990ODi c619990ODi3 = (C619990ODi) aTListenerS621S0100000_14.l0;
                        QmiHandler.removeCallbacks2(c619990ODi3.LIZLLL, c619990ODi3.LJ);
                    }
                }
            } else {
                C619990ODi c619990ODi4 = (C619990ODi) aTListenerS621S0100000_14.l0;
                QmiHandler.removeCallbacks2(c619990ODi4.LIZLLL, c619990ODi4.LJ);
            }
        } else {
            C619990ODi c619990ODi5 = (C619990ODi) aTListenerS621S0100000_14.l0;
            QmiHandler.removeCallbacks2(c619990ODi5.LIZLLL, c619990ODi5.LJ);
            c619990ODi5.LJFF = false;
            TransmitHandler transmitHandler = c619990ODi5.LIZLLL;
            RunnableC620000ODj runnableC620000ODj = c619990ODi5.LJ;
            Object obj = c619990ODi5.LIZJ.get("long_click_effect_time");
            if ((obj instanceof Integer) && (num = (Integer) obj) != null) {
                longPressTimeout = num.intValue();
            } else {
                longPressTimeout = ViewConfiguration.getLongPressTimeout();
            }
            transmitHandler.postDelayed(runnableC620000ODj, longPressTimeout);
            ((C619990ODi) aTListenerS621S0100000_14.l0).LJII = motionEvent.getRawX();
            ((C619990ODi) aTListenerS621S0100000_14.l0).LJIIIIZZ = motionEvent.getRawY();
        }
        return ((C619990ODi) aTListenerS621S0100000_14.l0).LJFF;
    }
}
