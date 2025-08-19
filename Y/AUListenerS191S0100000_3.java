package Y;

import X.C06V1;
import X.C073T;
import X.C07HR;
import X.C0CN2;
import X.C1637570sbg;
import X.C1681506bS;
import X.C1695806dl;
import X.C1773606qJ;
import X.C18397072i;
import X.C18496076d;
import X.C1HO6;
import X.C2312561FXf;
import X.C945080aal;
import X.InterfaceC18398072j;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.room.navi.userinfo_p.widget.LiveRoomUserInfoPlatformWidget;
import com.bytedance.android.live.room.navi.userinfo_p.widget.NewLiveRoomUserInfoPlatformWidget;
import com.bytedance.android.livesdk.chatroom.progressbar.VSRoomPlayTipsWidget;
import com.bytedance.android.livesdk.chatroom.progressbar.ui.PlayerSeekBar;
import com.bytedance.android.livesdk.chatroom.replay.element.ReplayBaseGestureWidget;
import com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku.ReplayDanmakuInputWidget;
import com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku.send.presenter.SendDanmuMsgPresenter;
import com.bytedance.android.livesdk.chatroom.replay.player.ReplayPlayPauseView;
import com.bytedance.android.livesdk.chatroom.replay.player.seekbar.ReplaySeekBar;
import com.bytedance.android.livesdk.chatroom.replay.player.seekbar.thumbprogress.ThumbProcessViewHolder;
import com.bytedance.android.livesdk.chatroom.replay.player.tips.ReplayPlayTipsWidget;
import com.bytedance.android.livesdk.chatroom.view.PlayPauseView;
import com.bytedance.android.livesdk.chatroom.widget.landscape.LandscapeQuickShotObserveWidget;
import com.bytedance.android.livesdk.vscore_impl.component.tabs.LiveTabsWidget;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.PaidRoomTempWatchEndView;
import com.bytedance.android.livesdk.widget.LiveThumbProcessViewHolder;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.live_ad.landing_page.RifleLiveAdLandingPageDialogFragment;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public class AUListenerS191S0100000_3 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public Object l0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.$t) {
            case 0:
                onAnimationUpdate$0(this, valueAnimator);
                break;
            case 1:
                onAnimationUpdate$1(this, valueAnimator);
                break;
            case 2:
                onAnimationUpdate$2(this, valueAnimator);
                break;
            case 3:
                onAnimationUpdate$3(this, valueAnimator);
                break;
            case 4:
                onAnimationUpdate$4(this, valueAnimator);
                break;
            case 5:
                onAnimationUpdate$5(this, valueAnimator);
                break;
            case 6:
                onAnimationUpdate$6(this, valueAnimator);
                break;
            case 7:
                onAnimationUpdate$7(this, valueAnimator);
                break;
            case 8:
                onAnimationUpdate$8(this, valueAnimator);
                break;
            case 9:
                onAnimationUpdate$9(this, valueAnimator);
                break;
            case 10:
                onAnimationUpdate$10(this, valueAnimator);
                break;
            case 11:
                onAnimationUpdate$11(this, valueAnimator);
                break;
            case 12:
                onAnimationUpdate$12(this, valueAnimator);
                break;
            case 13:
                onAnimationUpdate$13(this, valueAnimator);
                break;
            case 14:
                onAnimationUpdate$14(this, valueAnimator);
                break;
            case 15:
                onAnimationUpdate$15(this, valueAnimator);
                break;
            case 16:
                onAnimationUpdate$16(this, valueAnimator);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                onAnimationUpdate$17(this, valueAnimator);
                break;
            case 18:
                onAnimationUpdate$18(this, valueAnimator);
                break;
            case 19:
                onAnimationUpdate$19(this, valueAnimator);
                break;
            case 20:
                onAnimationUpdate$20(this, valueAnimator);
                break;
            case 21:
                onAnimationUpdate$21(this, valueAnimator);
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                onAnimationUpdate$22(this, valueAnimator);
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                onAnimationUpdate$23(this, valueAnimator);
                break;
            case 24:
                onAnimationUpdate$24(this, valueAnimator);
                break;
            case MotionEventCompat.AXIS_TILT /* 25 */:
                onAnimationUpdate$25(this, valueAnimator);
                break;
            case 26:
                onAnimationUpdate$26(this, valueAnimator);
                break;
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                onAnimationUpdate$27(this, valueAnimator);
                break;
            case 28:
                onAnimationUpdate$28(this, valueAnimator);
                break;
            case 29:
                onAnimationUpdate$29(this, valueAnimator);
                break;
            case 30:
                onAnimationUpdate$30(this, valueAnimator);
                break;
            case 31:
                onAnimationUpdate$31(this, valueAnimator);
                break;
            case 32:
                onAnimationUpdate$32(this, valueAnimator);
                break;
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                onAnimationUpdate$33(this, valueAnimator);
                break;
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                onAnimationUpdate$34(this, valueAnimator);
                break;
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                onAnimationUpdate$35(this, valueAnimator);
                break;
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                onAnimationUpdate$36(this, valueAnimator);
                break;
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                onAnimationUpdate$37(this, valueAnimator);
                break;
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                onAnimationUpdate$38(this, valueAnimator);
                break;
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                onAnimationUpdate$39(this, valueAnimator);
                break;
            case 40:
                onAnimationUpdate$40(this, valueAnimator);
                break;
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                onAnimationUpdate$41(this, valueAnimator);
                break;
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                onAnimationUpdate$42(this, valueAnimator);
                break;
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                onAnimationUpdate$43(this, valueAnimator);
                break;
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                onAnimationUpdate$44(this, valueAnimator);
                break;
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                onAnimationUpdate$45(this, valueAnimator);
                break;
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                onAnimationUpdate$46(this, valueAnimator);
                break;
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                onAnimationUpdate$47(this, valueAnimator);
                break;
            case 48:
                onAnimationUpdate$48(this, valueAnimator);
                break;
            case 49:
                onAnimationUpdate$49(this, valueAnimator);
                break;
            case 50:
                onAnimationUpdate$50(this, valueAnimator);
                break;
            case 51:
                onAnimationUpdate$51(this, valueAnimator);
                break;
            case 52:
                onAnimationUpdate$52(this, valueAnimator);
                break;
            case 53:
                onAnimationUpdate$53(this, valueAnimator);
                break;
            case 54:
                onAnimationUpdate$54(this, valueAnimator);
                break;
            case 55:
                onAnimationUpdate$55(this, valueAnimator);
                break;
            case 56:
                onAnimationUpdate$56(this, valueAnimator);
                break;
            case 57:
                onAnimationUpdate$57(this, valueAnimator);
                break;
            case 58:
                onAnimationUpdate$58(this, valueAnimator);
                break;
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                onAnimationUpdate$59(this, valueAnimator);
                break;
            case 60:
                onAnimationUpdate$60(this, valueAnimator);
                break;
            case 61:
                onAnimationUpdate$61(this, valueAnimator);
                break;
            case BaseNotice.CREATOR /* 62 */:
                onAnimationUpdate$62(this, valueAnimator);
                break;
        }
    }

    public AUListenerS191S0100000_3(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onAnimationUpdate$13(AUListenerS191S0100000_3 aUListenerS191S0100000_3, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        ReplayBaseGestureWidget replayBaseGestureWidget = (ReplayBaseGestureWidget) aUListenerS191S0100000_3.l0;
        float fFloatValue = ((Float) animatedValue).floatValue();
        View view = replayBaseGestureWidget.b;
        if (view != null) {
            view.setAlpha(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$14(AUListenerS191S0100000_3 aUListenerS191S0100000_3, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        ReplayBaseGestureWidget replayBaseGestureWidget = (ReplayBaseGestureWidget) aUListenerS191S0100000_3.l0;
        float fFloatValue = ((Float) animatedValue).floatValue();
        View view = replayBaseGestureWidget.a;
        if (view != null) {
            view.setAlpha(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$21(AUListenerS191S0100000_3 aUListenerS191S0100000_3, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ReplayPlayPauseView replayPlayPauseView = (ReplayPlayPauseView) aUListenerS191S0100000_3.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        replayPlayPauseView.setProgress(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$22(AUListenerS191S0100000_3 aUListenerS191S0100000_3, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ReplayPlayPauseView replayPlayPauseView = (ReplayPlayPauseView) aUListenerS191S0100000_3.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        replayPlayPauseView.setProgress(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$30(AUListenerS191S0100000_3 aUListenerS191S0100000_3, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ViewGroup viewGroup = ((ReplayPlayTipsWidget) aUListenerS191S0100000_3.l0).containerView;
        if (viewGroup != null) {
            viewGroup.setTranslationY(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$31(AUListenerS191S0100000_3 aUListenerS191S0100000_3, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        PlayPauseView playPauseView = (PlayPauseView) aUListenerS191S0100000_3.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        playPauseView.setProgress(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$32(AUListenerS191S0100000_3 aUListenerS191S0100000_3, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        PlayPauseView playPauseView = (PlayPauseView) aUListenerS191S0100000_3.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        playPauseView.setProgress(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$35(AUListenerS191S0100000_3 aUListenerS191S0100000_3, ValueAnimator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        Object animatedValue = animator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        RelativeLayout relativeLayout = ((LiveTabsWidget) aUListenerS191S0100000_3.l0).b;
        if (relativeLayout != null) {
            relativeLayout.setBackgroundColor(iIntValue);
        }
    }

    public static final void onAnimationUpdate$40(AUListenerS191S0100000_3 aUListenerS191S0100000_3, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Drawable drawable = (Drawable) aUListenerS191S0100000_3.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        drawable.setAlpha(((Integer) animatedValue).intValue());
    }

    public static final void onAnimationUpdate$42(AUListenerS191S0100000_3 aUListenerS191S0100000_3, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Drawable drawable = (Drawable) aUListenerS191S0100000_3.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        drawable.setAlpha(((Integer) animatedValue).intValue());
    }

    public static final void onAnimationUpdate$47(AUListenerS191S0100000_3 aUListenerS191S0100000_3, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Drawable drawable = (Drawable) aUListenerS191S0100000_3.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        drawable.setAlpha(((Integer) animatedValue).intValue());
    }

    public static final void onAnimationUpdate$48(AUListenerS191S0100000_3 aUListenerS191S0100000_3, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View view = ((C2312561FXf) aUListenerS191S0100000_3.l0).e;
        if (view != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            view.setAlpha(((Float) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$49(AUListenerS191S0100000_3 aUListenerS191S0100000_3, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View view = (View) aUListenerS191S0100000_3.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        view.setRotation(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$50(AUListenerS191S0100000_3 aUListenerS191S0100000_3, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        ((C0CN2) aUListenerS191S0100000_3.l0).setAlpha(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$51(AUListenerS191S0100000_3 aUListenerS191S0100000_3, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        ((C1695806dl) aUListenerS191S0100000_3.l0).scrollTo(0, ((Integer) animatedValue).intValue());
    }

    public static final void onAnimationUpdate$52(AUListenerS191S0100000_3 aUListenerS191S0100000_3, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Drawable drawable = (Drawable) aUListenerS191S0100000_3.l0;
        if (drawable != null) {
            Object animatedValue = animation.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            drawable.setAlpha(((Integer) animatedValue).intValue());
        }
    }

    public static final void onAnimationUpdate$53(AUListenerS191S0100000_3 aUListenerS191S0100000_3, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Drawable drawable = (Drawable) aUListenerS191S0100000_3.l0;
        if (drawable != null) {
            Object animatedValue = animation.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            drawable.setAlpha(((Integer) animatedValue).intValue());
        }
    }

    public static final void onAnimationUpdate$8(AUListenerS191S0100000_3 aUListenerS191S0100000_3, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ViewGroup viewGroup = ((VSRoomPlayTipsWidget) aUListenerS191S0100000_3.l0).containerView;
        if (viewGroup != null) {
            viewGroup.setTranslationY(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$0(AUListenerS191S0100000_3 aUListenerS191S0100000_3, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        C18397072i c18397072i = (C18397072i) aUListenerS191S0100000_3.l0;
        float fFloatValue = ((Float) animatedValue).floatValue();
        InterfaceC18398072j interfaceC18398072j = c18397072i.LIZJ;
        if (interfaceC18398072j != null) {
            interfaceC18398072j.LIZIZ(1.0f - fFloatValue);
        }
    }

    public static final void onAnimationUpdate$1(AUListenerS191S0100000_3 aUListenerS191S0100000_3, ValueAnimator it) {
        C18496076d view;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        C18397072i c18397072i = (C18397072i) aUListenerS191S0100000_3.l0;
        float fFloatValue = ((Float) animatedValue).floatValue();
        InterfaceC18398072j interfaceC18398072j = c18397072i.LIZJ;
        if (interfaceC18398072j != null && (view = interfaceC18398072j.getView()) != null) {
            view.setAlpha(1.0f - fFloatValue);
        }
    }

    public static final void onAnimationUpdate$10(AUListenerS191S0100000_3 aUListenerS191S0100000_3, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        PlayerSeekBar playerSeekBar = (PlayerSeekBar) aUListenerS191S0100000_3.l0;
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        playerSeekBar.setMThumbRadius(((Float) animatedValue).floatValue());
        ((PlayerSeekBar) aUListenerS191S0100000_3.l0).invalidate();
    }

    public static final void onAnimationUpdate$11(AUListenerS191S0100000_3 aUListenerS191S0100000_3, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        PlayerSeekBar playerSeekBar = (PlayerSeekBar) aUListenerS191S0100000_3.l0;
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        playerSeekBar.n = ((Float) animatedValue).floatValue();
        ((PlayerSeekBar) aUListenerS191S0100000_3.l0).invalidate();
    }

    public static final void onAnimationUpdate$12(AUListenerS191S0100000_3 aUListenerS191S0100000_3, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        PlayerSeekBar playerSeekBar = (PlayerSeekBar) aUListenerS191S0100000_3.l0;
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        playerSeekBar.setMStrokeWidth(((Float) animatedValue).floatValue());
        ((PlayerSeekBar) aUListenerS191S0100000_3.l0).invalidate();
    }

    public static final void onAnimationUpdate$15(AUListenerS191S0100000_3 aUListenerS191S0100000_3, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue("x");
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        Object animatedValue2 = animation.getAnimatedValue("y");
        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Int");
        ((C073T) aUListenerS191S0100000_3.l0).LIZJ(iIntValue, ((Integer) animatedValue2).intValue());
    }

    public static final void onAnimationUpdate$16(AUListenerS191S0100000_3 aUListenerS191S0100000_3, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        C073T c073t = (C073T) aUListenerS191S0100000_3.l0;
        if (!c073t.LJIJJ) {
            WindowManager.LayoutParams layoutParams = c073t.LIZLLL;
            layoutParams.x = iIntValue;
            c073t.LJI = iIntValue;
            WindowManager windowManager = c073t.LIZJ;
            if (windowManager != null) {
                windowManager.updateViewLayout(c073t.LIZIZ, layoutParams);
            }
        }
    }

    public static final void onAnimationUpdate$17(AUListenerS191S0100000_3 aUListenerS191S0100000_3, ValueAnimator anim) {
        Intrinsics.checkNotNullParameter(anim, "anim");
        C07HR c07hr = ((ReplayDanmakuInputWidget) aUListenerS191S0100000_3.l0).l;
        if (c07hr != null) {
            Object animatedValue = anim.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            c07hr.LIZJ = ((Integer) animatedValue).intValue();
            c07hr.invalidateSelf();
        }
    }

    public static final void onAnimationUpdate$18(AUListenerS191S0100000_3 aUListenerS191S0100000_3, ValueAnimator anim) {
        Intrinsics.checkNotNullParameter(anim, "anim");
        C07HR c07hr = ((ReplayDanmakuInputWidget) aUListenerS191S0100000_3.l0).l;
        if (c07hr != null) {
            Object animatedValue = anim.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            c07hr.LIZJ = ((Integer) animatedValue).intValue();
            c07hr.invalidateSelf();
        }
    }

    public static final void onAnimationUpdate$19(AUListenerS191S0100000_3 aUListenerS191S0100000_3, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View viewLJIIJ = ((SendDanmuMsgPresenter) aUListenerS191S0100000_3.l0).LJIIJ();
        SendDanmuMsgPresenter sendDanmuMsgPresenter = (SendDanmuMsgPresenter) aUListenerS191S0100000_3.l0;
        ViewGroup.LayoutParams layoutParams = viewLJIIJ.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        layoutParams2.rightMargin = (int) (it.getAnimatedFraction() * sendDanmuMsgPresenter.q);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLJIIJ, layoutParams2);
        viewLJIIJ.requestLayout();
    }

    public static final void onAnimationUpdate$2(AUListenerS191S0100000_3 aUListenerS191S0100000_3, ValueAnimator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        for (View view : (View[]) aUListenerS191S0100000_3.l0) {
            Object animatedValue = animator.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            view.setAlpha(((Float) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$20(AUListenerS191S0100000_3 aUListenerS191S0100000_3, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View viewLJIIJ = ((SendDanmuMsgPresenter) aUListenerS191S0100000_3.l0).LJIIJ();
        SendDanmuMsgPresenter sendDanmuMsgPresenter = (SendDanmuMsgPresenter) aUListenerS191S0100000_3.l0;
        ViewGroup.LayoutParams layoutParams = viewLJIIJ.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        layoutParams2.rightMargin = sendDanmuMsgPresenter.q - ((int) (it.getAnimatedFraction() * sendDanmuMsgPresenter.q));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLJIIJ, layoutParams2);
        viewLJIIJ.requestLayout();
    }

    public static final void onAnimationUpdate$23(AUListenerS191S0100000_3 aUListenerS191S0100000_3, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        ReplaySeekBar replaySeekBar = (ReplaySeekBar) aUListenerS191S0100000_3.l0;
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        replaySeekBar.P0 = ((Float) animatedValue).floatValue();
        ((ReplaySeekBar) aUListenerS191S0100000_3.l0).invalidate();
    }

    public static final void onAnimationUpdate$24(AUListenerS191S0100000_3 aUListenerS191S0100000_3, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        ReplaySeekBar replaySeekBar = (ReplaySeekBar) aUListenerS191S0100000_3.l0;
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        replaySeekBar.setMThumbRadius(((Float) animatedValue).floatValue());
        ((ReplaySeekBar) aUListenerS191S0100000_3.l0).invalidate();
    }

    public static final void onAnimationUpdate$25(AUListenerS191S0100000_3 aUListenerS191S0100000_3, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        ReplaySeekBar replaySeekBar = (ReplaySeekBar) aUListenerS191S0100000_3.l0;
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        replaySeekBar.l = ((Float) animatedValue).floatValue();
        ((ReplaySeekBar) aUListenerS191S0100000_3.l0).invalidate();
    }

    public static final void onAnimationUpdate$26(AUListenerS191S0100000_3 aUListenerS191S0100000_3, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        ReplaySeekBar replaySeekBar = (ReplaySeekBar) aUListenerS191S0100000_3.l0;
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        replaySeekBar.setMStrokeWidth(((Float) animatedValue).floatValue());
        ((ReplaySeekBar) aUListenerS191S0100000_3.l0).invalidate();
    }

    public static final void onAnimationUpdate$27(AUListenerS191S0100000_3 aUListenerS191S0100000_3, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ReplaySeekBar replaySeekBarLJ = ((ThumbProcessViewHolder) aUListenerS191S0100000_3.l0).LJ();
        if (replaySeekBarLJ != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            replaySeekBarLJ.setAlpha(((Float) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$29(AUListenerS191S0100000_3 aUListenerS191S0100000_3, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ReplaySeekBar replaySeekBarLJ = ((ThumbProcessViewHolder) aUListenerS191S0100000_3.l0).LJ();
        if (replaySeekBarLJ != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            replaySeekBarLJ.setAlpha(((Float) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$3(AUListenerS191S0100000_3 aUListenerS191S0100000_3, ValueAnimator it) {
        ViewGroup.LayoutParams layoutParams;
        Integer num;
        Intrinsics.checkNotNullParameter(it, "it");
        TextView textView = ((C06V1) aUListenerS191S0100000_3.l0).c;
        if (textView != null && (layoutParams = textView.getLayoutParams()) != null) {
            Object animatedValue = it.getAnimatedValue();
            if ((animatedValue instanceof Integer) && (num = (Integer) animatedValue) != null) {
                layoutParams.width = num.intValue();
            } else {
                return;
            }
        }
        TextView textView2 = ((C06V1) aUListenerS191S0100000_3.l0).c;
        if (textView2 != null) {
            textView2.requestLayout();
        }
    }

    public static final void onAnimationUpdate$33(AUListenerS191S0100000_3 aUListenerS191S0100000_3, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View view = ((LandscapeQuickShotObserveWidget) aUListenerS191S0100000_3.l0).contentView;
        if (view != null) {
            view.setAlpha(1 - it.getAnimatedFraction());
        }
        if (it.getAnimatedFraction() == 1.0f) {
            ((LandscapeQuickShotObserveWidget) aUListenerS191S0100000_3.l0).Jg();
        }
    }

    public static final void onAnimationUpdate$36(AUListenerS191S0100000_3 aUListenerS191S0100000_3, ValueAnimator it) {
        View mFlPaidLiveWatchEndTipContainer;
        Intrinsics.checkNotNullParameter(it, "it");
        PaidRoomTempWatchEndView paidRoomTempWatchEndView = (PaidRoomTempWatchEndView) aUListenerS191S0100000_3.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        paidRoomTempWatchEndView.setAlpha(((Float) animatedValue).floatValue());
        if (((PaidRoomTempWatchEndView) aUListenerS191S0100000_3.l0).getAlpha() > 0.3d && (mFlPaidLiveWatchEndTipContainer = ((PaidRoomTempWatchEndView) aUListenerS191S0100000_3.l0).getMFlPaidLiveWatchEndTipContainer()) != null) {
            mFlPaidLiveWatchEndTipContainer.setVisibility(0);
        }
    }

    public static final void onAnimationUpdate$37(AUListenerS191S0100000_3 aUListenerS191S0100000_3, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        PlayerSeekBar playerSeekBarLIZIZ = ((LiveThumbProcessViewHolder) aUListenerS191S0100000_3.l0).LIZIZ();
        if (playerSeekBarLIZIZ != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            playerSeekBarLIZIZ.setAlpha(((Float) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$39(AUListenerS191S0100000_3 aUListenerS191S0100000_3, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        PlayerSeekBar playerSeekBarLIZIZ = ((LiveThumbProcessViewHolder) aUListenerS191S0100000_3.l0).LIZIZ();
        if (playerSeekBarLIZIZ != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            playerSeekBarLIZIZ.setAlpha(((Float) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$4(AUListenerS191S0100000_3 aUListenerS191S0100000_3, ValueAnimator it) {
        ViewGroup.LayoutParams layoutParams;
        Integer num;
        Intrinsics.checkNotNullParameter(it, "it");
        TextView textView = ((C06V1) aUListenerS191S0100000_3.l0).c;
        if (textView != null && (layoutParams = textView.getLayoutParams()) != null) {
            Object animatedValue = it.getAnimatedValue();
            if ((animatedValue instanceof Integer) && (num = (Integer) animatedValue) != null) {
                layoutParams.width = num.intValue();
            } else {
                return;
            }
        }
        TextView textView2 = ((C06V1) aUListenerS191S0100000_3.l0).c;
        if (textView2 != null) {
            textView2.requestLayout();
        }
    }

    public static final void onAnimationUpdate$41(AUListenerS191S0100000_3 aUListenerS191S0100000_3, ValueAnimator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        Window window = ((Activity) aUListenerS191S0100000_3.l0).getWindow();
        if (window != null) {
            Object animatedValue = animator.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            window.setStatusBarColor(((Integer) animatedValue).intValue());
        }
    }

    public static final void onAnimationUpdate$43(AUListenerS191S0100000_3 aUListenerS191S0100000_3, ValueAnimator it) {
        Integer num;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Integer) && (num = (Integer) animatedValue) != null && num.intValue() >= 0 && num.intValue() <= 255) {
            ((View) aUListenerS191S0100000_3.l0).getBackground().mutate().setAlpha(num.intValue());
        }
    }

    public static final void onAnimationUpdate$44(AUListenerS191S0100000_3 aUListenerS191S0100000_3, ValueAnimator animator) {
        Window window;
        Intrinsics.checkNotNullParameter(animator, "animator");
        FragmentActivity activity = ((RifleLiveAdLandingPageDialogFragment) aUListenerS191S0100000_3.l0).getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            Object animatedValue = animator.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            window.setStatusBarColor(((Integer) animatedValue).intValue());
        }
    }

    public static final void onAnimationUpdate$45(AUListenerS191S0100000_3 aUListenerS191S0100000_3, ValueAnimator animation) {
        int iIntValue;
        Drawable background;
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        if (animatedValue != null) {
            RelativeLayout relativeLayout = (RelativeLayout) aUListenerS191S0100000_3.l0;
            if ((animatedValue instanceof Integer) && (iIntValue = ((Integer) animatedValue).intValue()) >= 0 && iIntValue < 256 && (background = relativeLayout.getBackground()) != null) {
                background.setAlpha(iIntValue);
            }
        }
    }

    public static final void onAnimationUpdate$46(AUListenerS191S0100000_3 aUListenerS191S0100000_3, ValueAnimator animation) {
        int iIntValue;
        Drawable background;
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        if (animatedValue != null) {
            RelativeLayout relativeLayout = (RelativeLayout) aUListenerS191S0100000_3.l0;
            if ((animatedValue instanceof Integer) && (iIntValue = ((Integer) animatedValue).intValue()) >= 0 && iIntValue < 256 && (background = relativeLayout.getBackground()) != null) {
                background.setAlpha(iIntValue);
            }
        }
    }

    public static final void onAnimationUpdate$5(AUListenerS191S0100000_3 aUListenerS191S0100000_3, ValueAnimator it) {
        ViewGroup.LayoutParams layoutParams;
        Integer num;
        Intrinsics.checkNotNullParameter(it, "it");
        TextView textView = ((C06V1) aUListenerS191S0100000_3.l0).c;
        if (textView != null && (layoutParams = textView.getLayoutParams()) != null) {
            Object animatedValue = it.getAnimatedValue();
            if ((animatedValue instanceof Integer) && (num = (Integer) animatedValue) != null) {
                layoutParams.width = num.intValue();
            } else {
                return;
            }
        }
        TextView textView2 = ((C06V1) aUListenerS191S0100000_3.l0).c;
        if (textView2 != null) {
            textView2.requestLayout();
        }
    }

    public static final void onAnimationUpdate$55(AUListenerS191S0100000_3 aUListenerS191S0100000_3, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View view = ((C1681506bS) aUListenerS191S0100000_3.l0).LIZIZ;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        view.setAlpha(((Float) animatedValue).floatValue());
        ((C1681506bS) aUListenerS191S0100000_3.l0).LIZIZ.requestLayout();
    }

    public static final void onAnimationUpdate$56(AUListenerS191S0100000_3 aUListenerS191S0100000_3, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ViewGroup.LayoutParams layoutParams = ((C1681506bS) aUListenerS191S0100000_3.l0).LIZ.getLayoutParams();
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        layoutParams.width = ((Integer) animatedValue).intValue();
        ((C1681506bS) aUListenerS191S0100000_3.l0).LIZ.requestLayout();
    }

    public static final void onAnimationUpdate$57(AUListenerS191S0100000_3 aUListenerS191S0100000_3, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View view = ((C1681506bS) aUListenerS191S0100000_3.l0).LIZIZ;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        view.setAlpha(((Float) animatedValue).floatValue());
        ((C1681506bS) aUListenerS191S0100000_3.l0).LIZIZ.requestLayout();
    }

    public static final void onAnimationUpdate$59(AUListenerS191S0100000_3 aUListenerS191S0100000_3, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ViewGroup.LayoutParams layoutParams = ((C1681506bS) aUListenerS191S0100000_3.l0).LIZ.getLayoutParams();
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        layoutParams.width = ((Integer) animatedValue).intValue();
        ((C1681506bS) aUListenerS191S0100000_3.l0).LIZ.requestLayout();
    }

    public static final void onAnimationUpdate$6(AUListenerS191S0100000_3 aUListenerS191S0100000_3, ValueAnimator valueAnimator) {
        ViewGroup.LayoutParams layoutParams;
        if (valueAnimator != null) {
            View view = ((LiveRoomUserInfoPlatformWidget) aUListenerS191S0100000_3.l0).contentView;
            if (view != null && (layoutParams = view.getLayoutParams()) != null) {
                Object animatedValue = valueAnimator.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                layoutParams.width = ((Integer) animatedValue).intValue();
            }
            View view2 = ((LiveRoomUserInfoPlatformWidget) aUListenerS191S0100000_3.l0).contentView;
            if (view2 != null) {
                view2.requestLayout();
            }
        }
    }

    public static final void onAnimationUpdate$62(AUListenerS191S0100000_3 aUListenerS191S0100000_3, ValueAnimator valueAnimator) {
        C1HO6 c1ho6 = (C1HO6) ((AConsumerS138S0100000_51) aUListenerS191S0100000_3.l0).l0;
        int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        DataCenter dataCenter = c1ho6.b;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("data_backtrack_progress_changed", new C1773606qJ(iIntValue));
        }
    }

    public static final void onAnimationUpdate$7(AUListenerS191S0100000_3 aUListenerS191S0100000_3, ValueAnimator valueAnimator) {
        ViewGroup.LayoutParams layoutParams;
        if (valueAnimator != null) {
            View view = ((NewLiveRoomUserInfoPlatformWidget) aUListenerS191S0100000_3.l0).contentView;
            if (view != null && (layoutParams = view.getLayoutParams()) != null) {
                Object animatedValue = valueAnimator.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                layoutParams.width = ((Integer) animatedValue).intValue();
            }
            View view2 = ((NewLiveRoomUserInfoPlatformWidget) aUListenerS191S0100000_3.l0).contentView;
            if (view2 != null) {
                view2.requestLayout();
            }
        }
    }

    public static final void onAnimationUpdate$9(AUListenerS191S0100000_3 aUListenerS191S0100000_3, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        PlayerSeekBar playerSeekBar = (PlayerSeekBar) aUListenerS191S0100000_3.l0;
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        playerSeekBar.b1 = ((Float) animatedValue).floatValue();
        ((PlayerSeekBar) aUListenerS191S0100000_3.l0).invalidate();
    }

    public static final void onAnimationUpdate$28(AUListenerS191S0100000_3 aUListenerS191S0100000_3, ValueAnimator it) {
        View viewLJFF;
        Intrinsics.checkNotNullParameter(it, "it");
        TextView textViewLJI = ((ThumbProcessViewHolder) aUListenerS191S0100000_3.l0).LJI();
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        textViewLJI.setAlpha(((Float) animatedValue).floatValue());
        View viewLJFF2 = ((ThumbProcessViewHolder) aUListenerS191S0100000_3.l0).LJFF();
        if (viewLJFF2 != null && viewLJFF2.getVisibility() == 0 && (viewLJFF = ((ThumbProcessViewHolder) aUListenerS191S0100000_3.l0).LJFF()) != null) {
            Object animatedValue2 = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
            viewLJFF.setAlpha(((Float) animatedValue2).floatValue());
        }
    }

    public static final void onAnimationUpdate$34(AUListenerS191S0100000_3 aUListenerS191S0100000_3, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View view = ((LandscapeQuickShotObserveWidget) aUListenerS191S0100000_3.l0).d;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnShareView");
            view = null;
        }
        view.setAlpha(it.getAnimatedFraction());
        LandscapeQuickShotObserveWidget landscapeQuickShotObserveWidget = (LandscapeQuickShotObserveWidget) aUListenerS191S0100000_3.l0;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(landscapeQuickShotObserveWidget.contentView, new ACListenerS41S0100000_3(landscapeQuickShotObserveWidget, 169));
        LandscapeQuickShotObserveWidget landscapeQuickShotObserveWidget2 = (LandscapeQuickShotObserveWidget) aUListenerS191S0100000_3.l0;
        landscapeQuickShotObserveWidget2.getClass();
        Observable<Long> observableTimer = Observable.timer(PageSessionHandleDelay.DEFAULT, TimeUnit.MILLISECONDS);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        observableTimer.compose(new C945080aal()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(landscapeQuickShotObserveWidget2, 722), 471), new AConsumerS91S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(451), 471));
    }

    public static final void onAnimationUpdate$38(AUListenerS191S0100000_3 aUListenerS191S0100000_3, ValueAnimator it) {
        View view;
        Intrinsics.checkNotNullParameter(it, "it");
        TextView textViewLIZLLL = ((LiveThumbProcessViewHolder) aUListenerS191S0100000_3.l0).LIZLLL();
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        textViewLIZLLL.setAlpha(((Float) animatedValue).floatValue());
        View view2 = (View) ((LiveThumbProcessViewHolder) aUListenerS191S0100000_3.l0).LJIIIIZZ.getValue();
        if (view2 != null && view2.getVisibility() == 0 && (view = (View) ((LiveThumbProcessViewHolder) aUListenerS191S0100000_3.l0).LJIIIIZZ.getValue()) != null) {
            Object animatedValue2 = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
            view.setAlpha(((Float) animatedValue2).floatValue());
        }
    }

    public static final void onAnimationUpdate$60(AUListenerS191S0100000_3 aUListenerS191S0100000_3, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        ((C1681506bS) aUListenerS191S0100000_3.l0).LJ.setClipBounds(new Rect(-((int) ((Float) animatedValue).floatValue()), 0, ((C1681506bS) aUListenerS191S0100000_3.l0).LJ.getWidth(), ((C1681506bS) aUListenerS191S0100000_3.l0).LJ.getHeight()));
        ((C1681506bS) aUListenerS191S0100000_3.l0).LJ.requestLayout();
    }

    public static final void onAnimationUpdate$61(AUListenerS191S0100000_3 aUListenerS191S0100000_3, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        ((C1681506bS) aUListenerS191S0100000_3.l0).LJFF.setClipBounds(new Rect(-((int) ((Float) animatedValue).floatValue()), 0, ((C1681506bS) aUListenerS191S0100000_3.l0).LJFF.getWidth(), ((C1681506bS) aUListenerS191S0100000_3.l0).LJFF.getHeight()));
        ((C1681506bS) aUListenerS191S0100000_3.l0).LJFF.requestLayout();
    }

    public static final void onAnimationUpdate$54(AUListenerS191S0100000_3 aUListenerS191S0100000_3, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ImageView imageView = ((C1681506bS) aUListenerS191S0100000_3.l0).LIZJ;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        imageView.setAlpha(((Float) animatedValue).floatValue());
        HSImageView hSImageView = ((C1681506bS) aUListenerS191S0100000_3.l0).LJI;
        Object animatedValue2 = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
        hSImageView.setAlpha(((Float) animatedValue2).floatValue());
        TextView textView = ((C1681506bS) aUListenerS191S0100000_3.l0).LJ;
        Object animatedValue3 = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue3, "null cannot be cast to non-null type kotlin.Float");
        textView.setAlpha(((Float) animatedValue3).floatValue() * 0.9f);
        TextView textView2 = ((C1681506bS) aUListenerS191S0100000_3.l0).LJFF;
        Object animatedValue4 = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue4, "null cannot be cast to non-null type kotlin.Float");
        textView2.setAlpha(((Float) animatedValue4).floatValue() * 0.7f);
        ImageView imageView2 = ((C1681506bS) aUListenerS191S0100000_3.l0).LJIIIIZZ;
        Object animatedValue5 = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue5, "null cannot be cast to non-null type kotlin.Float");
        imageView2.setAlpha(((Float) animatedValue5).floatValue());
        ((C1681506bS) aUListenerS191S0100000_3.l0).LIZJ.requestLayout();
        ((C1681506bS) aUListenerS191S0100000_3.l0).LJI.requestLayout();
        ((C1681506bS) aUListenerS191S0100000_3.l0).LJ.requestLayout();
        ((C1681506bS) aUListenerS191S0100000_3.l0).LJFF.requestLayout();
        ((C1681506bS) aUListenerS191S0100000_3.l0).LJIIIIZZ.requestLayout();
    }

    public static final void onAnimationUpdate$58(AUListenerS191S0100000_3 aUListenerS191S0100000_3, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ImageView imageView = ((C1681506bS) aUListenerS191S0100000_3.l0).LIZJ;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        imageView.setAlpha(((Float) animatedValue).floatValue());
        HSImageView hSImageView = ((C1681506bS) aUListenerS191S0100000_3.l0).LJI;
        Object animatedValue2 = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
        hSImageView.setAlpha(((Float) animatedValue2).floatValue());
        TextView textView = ((C1681506bS) aUListenerS191S0100000_3.l0).LJ;
        Object animatedValue3 = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue3, "null cannot be cast to non-null type kotlin.Float");
        textView.setAlpha(((Float) animatedValue3).floatValue() * 0.9f);
        TextView textView2 = ((C1681506bS) aUListenerS191S0100000_3.l0).LJFF;
        Object animatedValue4 = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue4, "null cannot be cast to non-null type kotlin.Float");
        textView2.setAlpha(((Float) animatedValue4).floatValue() * 0.7f);
        ImageView imageView2 = ((C1681506bS) aUListenerS191S0100000_3.l0).LJIIIIZZ;
        Object animatedValue5 = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue5, "null cannot be cast to non-null type kotlin.Float");
        imageView2.setAlpha(((Float) animatedValue5).floatValue());
        ((C1681506bS) aUListenerS191S0100000_3.l0).LIZJ.requestLayout();
        ((C1681506bS) aUListenerS191S0100000_3.l0).LJI.requestLayout();
        ((C1681506bS) aUListenerS191S0100000_3.l0).LJ.requestLayout();
        ((C1681506bS) aUListenerS191S0100000_3.l0).LJFF.requestLayout();
        ((C1681506bS) aUListenerS191S0100000_3.l0).LJIIIIZZ.requestLayout();
    }
}
