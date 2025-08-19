package Y;

import X.AbstractC18572079b;
import X.AnimationAnimationListenerC1829806zN;
import X.AnonymousClass0731;
import X.C06UO;
import X.C070S;
import X.C07SR;
import X.C07SV;
import X.C0C5J;
import X.C0Q7A;
import X.C1574305zG;
import X.C1609610rsa;
import X.C1609660rsf;
import X.C1621630sBy;
import X.C1633706Lc;
import X.C1639130seC;
import X.C1673506aA;
import X.C1706706fW;
import X.C1713006gX;
import X.C1738106ka;
import X.C1797406u9;
import X.C1819606xj;
import X.C1819706xk;
import X.C1862007Ax;
import X.C1907407Sj;
import X.C1961107fS;
import X.C1963107fm;
import X.C1963307fo;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C289910BHu;
import X.SurfaceHolderCallbackC849240XDb;
import X.ViewOnClickListenerC1960807fP;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.DigHoleScreenUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.bl.PlatformMessageHelper;
import com.bytedance.android.livesdk.chatroom.broadcast.interact.AnchorPortraitInteractionFragment;
import com.bytedance.android.livesdk.chatroom.interact.AbsAudienceInteractionFragment;
import com.bytedance.android.livesdk.chatroom.interact.AudienceLandscapeInteractionFragment;
import com.bytedance.android.livesdk.chatroom.interact.AudiencePortraitInteractionFragment;
import com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment;
import com.bytedance.android.livesdk.chatroom.ui.LiveProfileSettingDialog;
import com.bytedance.android.livesdk.chatroom.viewmodule.FollowGuideWidget;
import com.bytedance.android.livesdk.chatroom.viewmodule.GameQuizWidget;
import com.bytedance.android.livesdk.chatroom.viewmodule.record.RecordDragContainer;
import com.bytedance.android.livesdk.chatroom.viewmodule.record.RecordDragParentView;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.bubble.BubbleController;
import com.bytedance.android.livesdk.chatroom.widget.CountDownView;
import com.bytedance.android.livesdk.chatroom.widget.GameQuizTipDialog;
import com.bytedance.android.livesdk.config.LIVE_FANS_GROUP_GUIDE_SHARE;
import com.bytedance.android.livesdk.pluggableinterface.IShareGuideService;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.skin.SkinHelper;
import com.bytedance.android.livesdkapi.depend.live.ILiveRecordService;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.ies.utility.SharedPrefHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ugc.live.barrage.controller.ScrollBarrageController;
import com.ss.ugc.live.barrage.view.BarrageLayout;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public class ARunnableS342S0100000_3 implements Runnable {
    public final int $t;
    public Object l0;

    public static final void run$10(ARunnableS342S0100000_3 aRunnableS342S0100000_3) {
        ((AnchorPortraitInteractionFragment) aRunnableS342S0100000_3.l0).showCountDownView();
    }

    public static final void run$11(ARunnableS342S0100000_3 aRunnableS342S0100000_3) {
        ((AnchorPortraitInteractionFragment) aRunnableS342S0100000_3.l0).lambda$initRevenueWidgets$7();
    }

    public static final void run$12(ARunnableS342S0100000_3 aRunnableS342S0100000_3) {
        ((AnchorPortraitInteractionFragment) aRunnableS342S0100000_3.l0).lambda$initRevenueWidgets$8();
    }

    public static final void run$13(ARunnableS342S0100000_3 aRunnableS342S0100000_3) {
        ((AnchorPortraitInteractionFragment) aRunnableS342S0100000_3.l0).lambda$initRevenueWidgets$9();
    }

    public static final void run$14(ARunnableS342S0100000_3 aRunnableS342S0100000_3) {
        ((AbsAudienceInteractionFragment) aRunnableS342S0100000_3.l0).lambda$computeVideoBottom$10();
    }

    public static final void run$15(ARunnableS342S0100000_3 aRunnableS342S0100000_3) {
        ((AudiencePortraitInteractionFragment) aRunnableS342S0100000_3.l0).lambda$autoDismissTips$3();
    }

    public static final void run$16(ARunnableS342S0100000_3 aRunnableS342S0100000_3) {
        ((AudienceLandscapeInteractionFragment) aRunnableS342S0100000_3.l0).lambda$checkNullOrCreateChangeManager$16();
    }

    public static final void run$17(ARunnableS342S0100000_3 aRunnableS342S0100000_3) {
        ((AudienceLandscapeInteractionFragment) aRunnableS342S0100000_3.l0).lambda$prepareLandscapeWidget$12();
    }

    public static final void run$18(ARunnableS342S0100000_3 aRunnableS342S0100000_3) {
        ((AudienceLandscapeInteractionFragment) aRunnableS342S0100000_3.l0).lambda$loadChildImmediatelyP1Widget$14();
    }

    public static final void run$20(ARunnableS342S0100000_3 aRunnableS342S0100000_3) {
        ((AbsInteractionFragment) aRunnableS342S0100000_3.l0).lambda$loadEndWidget$22();
    }

    public static final void run$21(ARunnableS342S0100000_3 aRunnableS342S0100000_3) {
        ((AbsInteractionFragment) aRunnableS342S0100000_3.l0).lambda$hideWidget$96();
    }

    public static final void run$22(ARunnableS342S0100000_3 aRunnableS342S0100000_3) {
        ((LiveProfileSettingDialog) aRunnableS342S0100000_3.l0).lambda$onViewCreated$1();
    }

    public static final void run$23(ARunnableS342S0100000_3 aRunnableS342S0100000_3) {
        ((AbsInteractionFragment) aRunnableS342S0100000_3.l0).lambda$reloadWidget$98();
    }

    public static final void run$24(ARunnableS342S0100000_3 aRunnableS342S0100000_3) {
        ((AbsInteractionFragment) aRunnableS342S0100000_3.l0).lambda$interactionWidgetLoad$17();
    }

    public static final void run$25(ARunnableS342S0100000_3 aRunnableS342S0100000_3) {
        ((AbsInteractionFragment) aRunnableS342S0100000_3.l0).lambda$new$66();
    }

    public static final void run$26(ARunnableS342S0100000_3 aRunnableS342S0100000_3) {
        ((AbsInteractionFragment) aRunnableS342S0100000_3.l0).lambda$loadRevenueWidgets$15();
    }

    public static final void run$27(ARunnableS342S0100000_3 aRunnableS342S0100000_3) {
        ((AbsInteractionFragment) aRunnableS342S0100000_3.l0).lambda$interactionWidgetLoad$18();
    }

    public static final void run$28(ARunnableS342S0100000_3 aRunnableS342S0100000_3) {
        ((AbsInteractionFragment) aRunnableS342S0100000_3.l0).lambda$reloadWidget$97();
    }

    public static final void run$3(ARunnableS342S0100000_3 aRunnableS342S0100000_3) {
        ((AnchorPortraitInteractionFragment) aRunnableS342S0100000_3.l0).lambda$initRevenueWidgets$10();
    }

    public static final void run$4(ARunnableS342S0100000_3 aRunnableS342S0100000_3) {
        ((AnchorPortraitInteractionFragment) aRunnableS342S0100000_3.l0).lambda$initRevenueWidgets$11();
    }

    public static final void run$41(ARunnableS342S0100000_3 aRunnableS342S0100000_3) {
        ((GameQuizTipDialog) aRunnableS342S0100000_3.l0).lambda$onCreate$1();
    }

    public static final void run$5(ARunnableS342S0100000_3 aRunnableS342S0100000_3) {
        ((AnchorPortraitInteractionFragment) aRunnableS342S0100000_3.l0).lambda$initRevenueWidgets$12();
    }

    public static final void run$6(ARunnableS342S0100000_3 aRunnableS342S0100000_3) {
        ((AnchorPortraitInteractionFragment) aRunnableS342S0100000_3.l0).lambda$initRevenueWidgets$13();
    }

    public static final void run$7(ARunnableS342S0100000_3 aRunnableS342S0100000_3) {
        ((AnchorPortraitInteractionFragment) aRunnableS342S0100000_3.l0).sendLiveStartActionAfterBroadcast();
    }

    public static final void run$8(ARunnableS342S0100000_3 aRunnableS342S0100000_3) {
        ((AnchorPortraitInteractionFragment) aRunnableS342S0100000_3.l0).lambda$initTips$27();
    }

    public static final void run$9(ARunnableS342S0100000_3 aRunnableS342S0100000_3) {
        ((AnchorPortraitInteractionFragment) aRunnableS342S0100000_3.l0).lambda$initTips$26();
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
            case 5:
                run$5(this);
                break;
            case 6:
                run$6(this);
                break;
            case 7:
                run$7(this);
                break;
            case 8:
                run$8(this);
                break;
            case 9:
                run$9(this);
                break;
            case 10:
                run$10(this);
                break;
            case 11:
                run$11(this);
                break;
            case 12:
                run$12(this);
                break;
            case 13:
                run$13(this);
                break;
            case 14:
                run$14(this);
                break;
            case 15:
                run$15(this);
                break;
            case 16:
                run$16(this);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                run$17(this);
                break;
            case 18:
                run$18(this);
                break;
            case 19:
                run$19(this);
                break;
            case 20:
                run$20(this);
                break;
            case 21:
                run$21(this);
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                run$22(this);
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                run$23(this);
                break;
            case 24:
                run$24(this);
                break;
            case MotionEventCompat.AXIS_TILT /* 25 */:
                run$25(this);
                break;
            case 26:
                run$26(this);
                break;
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                run$27(this);
                break;
            case 28:
                run$28(this);
                break;
            case 29:
                run$29(this);
                break;
            case 30:
                run$30(this);
                break;
            case 31:
                run$31(this);
                break;
            case 32:
                run$32(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                run$33(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                run$34(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                run$35(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                run$36(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                run$37(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                run$38(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                run$39(this);
                break;
            case 40:
                run$40(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                run$41(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                run$42(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                run$43(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                run$44(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$34(ARunnableS342S0100000_3 aRunnableS342S0100000_3) {
        ((ViewOnClickListenerC1960807fP) aRunnableS342S0100000_3.l0).vh();
    }

    public static final void run$32(ARunnableS342S0100000_3 aRunnableS342S0100000_3) {
        LiveAccessibilityHelper.LJIILIIL(((ViewOnClickListenerC1960807fP) aRunnableS342S0100000_3.l0).x);
    }

    public static final void run$36(ARunnableS342S0100000_3 aRunnableS342S0100000_3) {
        BubbleController bubbleController = ((C1862007Ax) aRunnableS342S0100000_3.l0).Z;
        if (bubbleController != null) {
            bubbleController.LIZJ();
        }
    }

    public static final void run$39(ARunnableS342S0100000_3 aRunnableS342S0100000_3) {
        ((AbstractC18572079b) aRunnableS342S0100000_3.l0).i.setVisibility(0);
    }

    public static final void run$40(ARunnableS342S0100000_3 aRunnableS342S0100000_3) {
        ((AbstractC18572079b) aRunnableS342S0100000_3.l0).i.setVisibility(8);
    }

    public static final void run$42(ARunnableS342S0100000_3 aRunnableS342S0100000_3) {
        CountDownView countDownView = (CountDownView) aRunnableS342S0100000_3.l0;
        ViewGroup viewGroup = (ViewGroup) countDownView.getParent();
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, countDownView);
        }
    }

    public static final void run$43(ARunnableS342S0100000_3 aRunnableS342S0100000_3) {
        ((AnimationAnimationListenerC1829806zN) aRunnableS342S0100000_3.l0).a.LIZJ.setVisibility(8);
    }

    public static final void run$0(ARunnableS342S0100000_3 aRunnableS342S0100000_3) {
        C0Q7A c0q7a = (C0Q7A) aRunnableS342S0100000_3.l0;
        ViewGroup viewGroup = c0q7a.containerView;
        if (viewGroup != null) {
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = -1;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c0q7a.containerView, layoutParams);
        }
    }

    public static final void run$29(ARunnableS342S0100000_3 aRunnableS342S0100000_3) {
        GameQuizWidget gameQuizWidget = (GameQuizWidget) aRunnableS342S0100000_3.l0;
        if (gameQuizWidget.isViewValid()) {
            gameQuizWidget.Ig();
            PluginProperty<Boolean> pluginProperty = LivePluginProperties.GAME_QUIZ_ANCHOR_TIP_SHOW;
            Boolean bool = Boolean.TRUE;
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, bool);
        }
    }

    public static final void run$31(ARunnableS342S0100000_3 aRunnableS342S0100000_3) {
        FollowGuideWidget followGuideWidget = (FollowGuideWidget) aRunnableS342S0100000_3.l0;
        if (followGuideWidget.f != null && followGuideWidget.isViewValid()) {
            followGuideWidget.f.dismiss();
        } else {
            PlatformMessageHelper.INSTANCE.onMessageFinish();
        }
    }

    public static final void run$33(ARunnableS342S0100000_3 aRunnableS342S0100000_3) {
        ViewOnClickListenerC1960807fP viewOnClickListenerC1960807fP = (ViewOnClickListenerC1960807fP) aRunnableS342S0100000_3.l0;
        if (!viewOnClickListenerC1960807fP.f1277m && viewOnClickListenerC1960807fP.isViewValid()) {
            viewOnClickListenerC1960807fP.vh();
        }
    }

    public static final void run$37(ARunnableS342S0100000_3 aRunnableS342S0100000_3) {
        C1819606xj c1819606xj = (C1819606xj) aRunnableS342S0100000_3.l0;
        c1819606xj.u.setVisibility(0);
        c1819606xj.u.invalidate();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1819606xj.h, R.id.icon);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
    }

    public static final void run$1(ARunnableS342S0100000_3 aRunnableS342S0100000_3) {
        DataCenter dataCenter;
        C0Q7A c0q7a = (C0Q7A) aRunnableS342S0100000_3.l0;
        c0q7a.getClass();
        if (C06UO.LIZ(c0q7a) && (dataCenter = c0q7a.dataCenter) != null) {
            IRoom iRoom = (IRoom) dataCenter.get("data_room", (String) null);
            if (iRoom != null) {
                c0q7a.LLL(iRoom);
                return;
            }
            return;
        }
        C1633706Lc.LIZIZ("RadioWidget tryUpdateRoomAfterP1Load failed, reason is widget not valid");
    }

    public static final void run$2(ARunnableS342S0100000_3 aRunnableS342S0100000_3) {
        DataCenter dataCenter;
        C0C5J c0c5j = (C0C5J) aRunnableS342S0100000_3.l0;
        c0c5j.getClass();
        if (C06UO.LIZ(c0c5j) && (dataCenter = c0c5j.dataCenter) != null) {
            IRoom iRoom = (IRoom) dataCenter.get("data_room", (String) null);
            if (iRoom != null) {
                c0c5j.LLL(iRoom);
                return;
            }
            return;
        }
        C1633706Lc.LIZIZ("LinkMultiControlWidget tryUpdateRoomAfterP1Load failed, reason is widget not valid");
    }

    public static final void run$30(ARunnableS342S0100000_3 aRunnableS342S0100000_3) {
        C1574305zG c1574305zG = (C1574305zG) aRunnableS342S0100000_3.l0;
        c1574305zG.getClass();
        IPerformanceManager iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
        HashMap map = new HashMap();
        map.put("stage", "anchor_first_ui_load_perf");
        map.put("step", "first_frame_did_finish_load");
        DataCenter dataCenter = c1574305zG.dataCenter;
        if (dataCenter != null) {
            map.put("start_live_page_mode", dataCenter.get("cmd_anchor_start_live_page_mode", "take_page"));
        }
        if (iPerformanceManager != null) {
            map.put("fps", String.valueOf(iPerformanceManager.getFps()));
            map.put("mem_pss_total", String.valueOf(iPerformanceManager.getPssTotal()));
            map.put("cpu_rate", String.valueOf(iPerformanceManager.getCpuRate()));
            map.put("gpu_usage", String.valueOf(iPerformanceManager.getGpuUsed()));
        }
        C2359291HGy.LIZLLL().sendLog("livesdk_anchor_perf_monitor", map, new Object[0]);
    }

    public static final void run$44(ARunnableS342S0100000_3 aRunnableS342S0100000_3) {
        ObjectAnimator objectAnimatorOfFloat;
        final C070S c070s = (C070S) aRunnableS342S0100000_3.l0;
        if (c070s.isViewValid() && !c070s.P) {
            c070s.P = true;
            c070s.h.setVisibility(0);
            float x = c070s.g.getX() + c070s.g.getWidth();
            if (C1639130seC.LIZ(c070s.getContext())) {
                objectAnimatorOfFloat = ObjectAnimator.ofFloat(c070s.h, "translationX", x, c070s.g.getX());
            } else {
                objectAnimatorOfFloat = ObjectAnimator.ofFloat(c070s.h, "translationX", c070s.g.getX(), x);
            }
            TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.070U
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    c070s.h.setVisibility(8);
                }
            });
            objectAnimatorOfFloat.setDuration(1000L);
            objectAnimatorOfFloat.start();
        }
    }

    public static final void run$38(ARunnableS342S0100000_3 aRunnableS342S0100000_3) {
        C1819606xj c1819606xj = ((C1819706xk) aRunnableS342S0100000_3.l0).LIZ;
        if (c1819606xj.f1228t) {
            if (c1819606xj.A) {
                if (SkinHelper.shouldChangeSkin(c1819606xj.a, 12)) {
                    SkinHelper.renderView(12, c1819606xj.a, c1819606xj.h);
                } else {
                    return;
                }
            }
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(c1819606xj.h, "scaleX", 1.0f, 0.0f, 1.0f);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(c1819606xj.h, "scaleY", 1.0f, 0.0f, 1.0f);
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(c1819606xj.h, "alpha", 1.0f, 0.0f, 1.0f);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3);
            animatorSet.setDuration(400L);
            animatorSet.start();
            View view = c1819606xj.h;
            if (view != null) {
                TimonTransmit.android_view_View_postDelayed(view, new ARunnableS342S0100000_3(c1819606xj, 37), 200L);
            }
            SharedPrefHelper sharedPrefHelper = c1819606xj.s;
            if (sharedPrefHelper != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("key_live_vs_share_icon_reverse_data");
                sb.append(c1819606xj.a.getRoomId());
                sharedPrefHelper.LJIIIZ(Long.valueOf(System.currentTimeMillis()), StringBuilderCache.release(sb));
                sharedPrefHelper.LIZ();
            }
        }
    }

    public static final void run$19(ARunnableS342S0100000_3 aRunnableS342S0100000_3) {
        int iLJIL;
        int iVh;
        int iLJIL2;
        int i;
        final C07SR c07sr = (C07SR) aRunnableS342S0100000_3.l0;
        ViewGroup viewGroup = c07sr.containerView;
        if (viewGroup == null) {
            C1706706fW.LIZ().i("ttlive_barrage", "initBarrageController failed due to container is null");
            return;
        }
        if (viewGroup.getHeight() > 0) {
            iLJIL = c07sr.containerView.getHeight();
        } else {
            iLJIL = C1621630sBy.LJIL();
        }
        c07sr.k = iLJIL;
        if (c07sr.isScreenPortrait()) {
            c07sr.l = (int) ((C1621630sBy.LJJI() / Math.max(CameraPositionSearchWaitTime.DEFAULT, 1)) * 1000.0f);
        } else {
            c07sr.l = (int) ((C1621630sBy.LJJI() / Math.max(c07sr.h.LIZ(), 1)) * 1000.0f);
        }
        BarrageLayout barrageLayout = (BarrageLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c07sr.contentView, R.id.wyx);
        BarrageLayout barrageLayout2 = (BarrageLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c07sr.contentView, R.id.b0__res_0x7f0a1137);
        if (c07sr.Kg()) {
            SurfaceHolderCallbackC849240XDb surfaceHolderCallbackC849240XDb = new SurfaceHolderCallbackC849240XDb(c07sr.context);
            c07sr.b = surfaceHolderCallbackC849240XDb;
            surfaceHolderCallbackC849240XDb.setAlpha(0.3f);
            c07sr.containerView.addView((View) c07sr.b);
            barrageLayout.setVisibility(8);
            SurfaceHolderCallbackC849240XDb surfaceHolderCallbackC849240XDb2 = new SurfaceHolderCallbackC849240XDb(c07sr.context);
            c07sr.d = surfaceHolderCallbackC849240XDb2;
            surfaceHolderCallbackC849240XDb2.setAlpha(0.3f);
            c07sr.containerView.addView((View) c07sr.d);
            barrageLayout2.setVisibility(8);
        } else {
            barrageLayout.setVisibility(0);
            c07sr.b = barrageLayout;
            barrageLayout2.setVisibility(0);
            c07sr.d = barrageLayout2;
        }
        int i2 = c07sr.j.LIZ.LIZ;
        C1738106ka c1738106ka = c07sr.r;
        if ((c1738106ka == null || !c1738106ka.LJIIL()) && c07sr.isScreenPortrait()) {
            C07SV c07sv = c07sr.j;
            if (c07sr.containerView.getHeight() > 0) {
                iLJIL2 = c07sr.containerView.getHeight();
            } else {
                iLJIL2 = C1621630sBy.LJIL();
            }
            c07sv.LIZIZ(iLJIL2, true, false);
            iVh = i2 * 3;
        } else {
            iVh = c07sr.vh(c07sr.j);
        }
        C1609660rsf c1609660rsf = new C1609660rsf(i2, iVh, c07sr.l);
        C1907407Sj c1907407Sj = new C1907407Sj(c07sr, C1621630sBy.LIZIZ(250.0f), C1621630sBy.LIZIZ(18.0f));
        if (c07sr.b instanceof View) {
            c07sr.c = new ScrollBarrageController((View) c07sr.b, c1609660rsf, c1907407Sj);
            c07sr.Ah(true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(((View) c07sr.b).getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.07Sl
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(((View) c07sr.b).getViewTreeObserver(), this);
                }
            });
        }
        if (c07sr.d instanceof View) {
            c07sr.e = new C1609610rsa((View) c07sr.d, c1609660rsf, c1907407Sj);
            c07sr.Ah(true);
        }
        ScrollBarrageController scrollBarrageController = c07sr.c;
        scrollBarrageController.LJIIIZ = c07sr.v;
        scrollBarrageController.LJI = false;
        c07sr.e.LJI = false;
        c07sr.b.LIZIZ(scrollBarrageController);
        c07sr.b.setEnableTouch(true);
        View view = c07sr.contentView;
        if (AnonymousClass0731.LJII.LIZ().booleanValue()) {
            i = 4;
        } else {
            i = 0;
        }
        view.setVisibility(i);
        c07sr.d.LIZIZ(c07sr.e);
        c07sr.d.setEnableTouch(true);
        c07sr.Ah(c07sr.Jg(!r5.LIZ().booleanValue()));
        if (!c07sr.f) {
            c07sr.Ah(false);
        }
        if (DigHoleScreenUtil.LIZIZ(c07sr.getContext(), c07sr.isScreenPortrait(), false)) {
            Object obj = c07sr.b;
            if (obj instanceof View) {
                UIUtils.updateLayoutMargin((View) obj, -UIUtils.getStatusBarHeight(c07sr.getContext()), -3, -3, -3);
            }
            Object obj2 = c07sr.d;
            if (obj2 instanceof View) {
                UIUtils.updateLayoutMargin((View) obj2, -UIUtils.getStatusBarHeight(c07sr.getContext()), -3, -3, -3);
            }
        }
        if (!AnonymousClass0731.LJIIJJI.LIZ().booleanValue()) {
            return;
        }
        ScrollBarrageController scrollBarrageController2 = c07sr.c;
        scrollBarrageController2.LJIILIIL = false;
        scrollBarrageController2.LJJIJ.invalidate();
    }

    public static final void run$35(ARunnableS342S0100000_3 aRunnableS342S0100000_3) {
        Room room;
        C1961107fS c1961107fS = (C1961107fS) aRunnableS342S0100000_3.l0;
        if (c1961107fS.a.isViewValid()) {
            C2359291HGy.LIZLLL().sendLog("livesdk_live_record", Room.class, new C274780Aj3());
            C1713006gX.LIZLLL().LJ().LIZIZ(ILiveRecordService.RecordStatus.RECORDING);
            ViewOnClickListenerC1960807fP viewOnClickListenerC1960807fP = c1961107fS.a;
            viewOnClickListenerC1960807fP.f1277m = true;
            viewOnClickListenerC1960807fP.F = System.currentTimeMillis();
            ViewOnClickListenerC1960807fP viewOnClickListenerC1960807fP2 = c1961107fS.a;
            viewOnClickListenerC1960807fP2.getClass();
            boolean z = LiveFlavorUtils.isDouyin;
            if (z && !viewOnClickListenerC1960807fP2.G) {
                C1673506aA.LJFF().LIZLLL(ToolbarButton.RECORD_LANDSCAPE, new C1797406u9(false));
            }
            if (!viewOnClickListenerC1960807fP2.G) {
                C1673506aA.LIZLLL().LJIIIZ(ExtendedToolbarButton.LIZ(ToolbarButton.RECORD_LANDSCAPE), "");
                C1673506aA.LIZLLL().LJIIIZ(ExtendedToolbarButton.LIZ(ToolbarButton.SWITCH_SCREEN_ORIENTATION), "");
                C1673506aA.LIZLLL().LJIIIZ(ExtendedToolbarButton.LIZ(ToolbarButton.RECORD_COMBINE), "");
            }
            viewOnClickListenerC1960807fP2.contentView.setVisibility(0);
            if (!viewOnClickListenerC1960807fP2.isScreenPortrait()) {
                UIUtils.setViewVisibility(viewOnClickListenerC1960807fP2.z, 8);
            }
            viewOnClickListenerC1960807fP2.E.setVisibility(8);
            viewOnClickListenerC1960807fP2.H.setBackgroundResource(0);
            viewOnClickListenerC1960807fP2.x.setVisibility(8);
            viewOnClickListenerC1960807fP2.b.setVisibility(8);
            viewOnClickListenerC1960807fP2.c.setVisibility(8);
            viewOnClickListenerC1960807fP2.a.setVisibility(8);
            View view = viewOnClickListenerC1960807fP2.D;
            if (view != null) {
                view.setVisibility(8);
            }
            if (!z) {
                viewOnClickListenerC1960807fP2.y = true;
            }
            C1963107fm c1963107fm = viewOnClickListenerC1960807fP2.K;
            c1963107fm.LIZIZ();
            UtilityKotlinExtentionsKt.LJIL(c1963107fm.LIZIZ);
            c1963107fm.LIZJ(((ViewOnClickListenerC1960807fP) c1963107fm.LIZ).u);
            c1963107fm.LIZJ.setDragParentView(c1963107fm.LIZIZ);
            if (((LiveRecyclableWidget) c1963107fm.LIZ).isScreenPortrait()) {
                c1963107fm.LIZIZ.LIZ(c1963107fm.LIZJ);
            } else {
                RecordDragParentView recordDragParentView = c1963107fm.LIZIZ;
                RecordDragContainer dragView = c1963107fm.LIZJ;
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                layoutParams.gravity = 80;
                layoutParams.leftMargin = (((Widget) c1963107fm.LIZ).contentView.getWidth() / 2) - UtilityKotlinExtentionsKt.LJIIJ(20);
                recordDragParentView.getClass();
                Intrinsics.checkNotNullParameter(dragView, "dragView");
                recordDragParentView.addView(dragView, layoutParams);
                recordDragParentView.a = dragView;
            }
            C1963307fo.LIZ(c1963107fm.LJIILIIL);
            C1963307fo.LIZ(c1963107fm.LJIILJJIL);
            WeakHandler weakHandler = viewOnClickListenerC1960807fP2.f;
            weakHandler.sendMessageDelayed(weakHandler.obtainMessage(2, Long.valueOf(SystemClock.uptimeMillis())), 10L);
            final ViewOnClickListenerC1960807fP viewOnClickListenerC1960807fP3 = c1961107fS.a;
            if (viewOnClickListenerC1960807fP3.f1278t == null) {
                DataCenter dataCenter = viewOnClickListenerC1960807fP3.dataCenter;
                if (dataCenter != null) {
                    room = (Room) dataCenter.get("data_room");
                } else {
                    room = null;
                }
                viewOnClickListenerC1960807fP3.f1278t = room;
            }
            IShareGuideService iShareGuideService = (IShareGuideService) C1713006gX.LIZLLL().LIZIZ().LIZ(IShareGuideService.class);
            if (LIVE_FANS_GROUP_GUIDE_SHARE.INSTANCE.getValue().booleanValue() && viewOnClickListenerC1960807fP3.f1278t.getOwner() != null && (viewOnClickListenerC1960807fP3.context instanceof LifecycleOwner) && iShareGuideService != null) {
                iShareGuideService.fetchSortedFansGroupFromServer(viewOnClickListenerC1960807fP3.f1278t.getOwner().getIdStr(), viewOnClickListenerC1960807fP3.f1278t.getId(), (LifecycleOwner) viewOnClickListenerC1960807fP3.context);
            }
            if (viewOnClickListenerC1960807fP3.o) {
                TimonTransmit.android_view_View_postDelayed(viewOnClickListenerC1960807fP3.containerView, new Runnable() { // from class: X.07ff
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        viewOnClickListenerC1960807fP3.xh(true);
                    }
                }, viewOnClickListenerC1960807fP3.q);
            }
            ((IPerformanceManager) ServiceManager.getService(IPerformanceManager.class)).onModuleStart("streamer_record", null);
        }
    }

    public ARunnableS342S0100000_3(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
