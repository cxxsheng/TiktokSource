package Y;

import X.AnonymousClass0731;
import X.C060J;
import X.C069Q;
import X.C06UM;
import X.C06UW;
import X.C075J;
import X.C07PJ;
import X.C07U1;
import X.C07UW;
import X.C07WQ;
import X.C1528505rs;
import X.C1553905vy;
import X.C1572805z1;
import X.C1593070rRu;
import X.C1621630sBy;
import X.C1625306Hw;
import X.C1630906Ka;
import X.C1631206Kd;
import X.C1637570sbg;
import X.C1813006wf;
import X.C1813306wi;
import X.C1883507Je;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C945080aal;
import X.InterfaceC1562005xH;
import Y.AConsumerS91S0100000_3;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.Observer;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.multicamera.CameraInfo;
import com.bytedance.android.live.multicamera.MultiCameraInfoList;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.live.platformplayer.subcamera.SubStreamState;
import com.bytedance.android.livesdk.chatroom.broadcast.interact.AnchorPortraitInteractionFragment;
import com.bytedance.android.livesdk.chatroom.event.VrLandscapeEnterImmersedMode;
import com.bytedance.android.livesdk.chatroom.replay.element.ReplayLoadingWidget;
import com.bytedance.android.livesdk.chatroom.replay.element.ReplayPlayerViewLockGuideWidget;
import com.bytedance.android.livesdk.chatroom.tetris.vr.VrModeAudienceTetris;
import com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment;
import com.bytedance.android.livesdk.chatroom.utils.VrUtils;
import com.bytedance.android.livesdk.chatroom.viewmodel.IAnimationScheduler;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.ToolbarMultiCameraBehavior;
import com.bytedance.android.livesdk.chatroom.vs_base.util.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.chatroom.widget.degrade.LiveAnchorPerformanceStrategyTask;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.vscore_impl.component.multicamera.linkedroom.MultiCameraLinkedRoomContext;
import com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PrivilegeClarityScene;
import com.bytedance.android.livesdk.vscore_impl.paidlive.scene.replay.PaidReplayPrivilegeClarityScene;
import com.bytedance.android.livesdkapi.depend.model.live.IToolbarComponentData;
import com.bytedance.android.livesdkapi.depend.model.live.LiveToolbarData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VideoResolutionItem;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.uicomponent.popover.PopLayout;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.locallife.pdp.container.GoodsDetailBizContainerFragment;
import com.bytedance.locallife.pdp.container.view.DmtLoadingDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.fresco.animation.drawable.BaseAnimationListener;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS416S0000000_3;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public class AObserverS237S0100000_3 implements Observer {
    public final int $t;
    public Object l0;

    public static final void onChanged$1(AObserverS237S0100000_3 aObserverS237S0100000_3, Object obj) {
        ((AnchorPortraitInteractionFragment) aObserverS237S0100000_3.l0).continueAudienceLinkAfterEnter((KVData) obj);
    }

    public static final void onChanged$10(AObserverS237S0100000_3 aObserverS237S0100000_3, Object obj) {
        ((AbsInteractionFragment) aObserverS237S0100000_3.l0).lambda$observeRoomEvent$2(obj);
    }

    public static final void onChanged$11(AObserverS237S0100000_3 aObserverS237S0100000_3, Object obj) {
        ((AbsInteractionFragment) aObserverS237S0100000_3.l0).lambda$observeRoomEvent$3((Boolean) obj);
    }

    public static final void onChanged$12(AObserverS237S0100000_3 aObserverS237S0100000_3, Object obj) {
        ((AbsInteractionFragment) aObserverS237S0100000_3.l0).lambda$observeRoomEvent$4((Boolean) obj);
    }

    public static final void onChanged$2(AObserverS237S0100000_3 aObserverS237S0100000_3, Object obj) {
        ((AnchorPortraitInteractionFragment) aObserverS237S0100000_3.l0).lambda$observePlatformHeight$1((KVData) obj);
    }

    public static final void onChanged$3(AObserverS237S0100000_3 aObserverS237S0100000_3, Object obj) {
        ((AnchorPortraitInteractionFragment) aObserverS237S0100000_3.l0).startZoom((KVData) obj);
    }

    public static final void onChanged$4(AObserverS237S0100000_3 aObserverS237S0100000_3, Object obj) {
        ((AnchorPortraitInteractionFragment) aObserverS237S0100000_3.l0).handleReverseCamera((KVData) obj);
    }

    public static final void onChanged$9(AObserverS237S0100000_3 aObserverS237S0100000_3, Object obj) {
        ((AbsInteractionFragment) aObserverS237S0100000_3.l0).lambda$interactionWidgetLoad$16((Boolean) obj);
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
            case 3:
                onChanged$3(this, obj);
                break;
            case 4:
                onChanged$4(this, obj);
                break;
            case 5:
                onChanged$5(this, obj);
                break;
            case 6:
                onChanged$6(this, obj);
                break;
            case 7:
                onChanged$7(this, obj);
                break;
            case 8:
                onChanged$8(this, obj);
                break;
            case 9:
                onChanged$9(this, obj);
                break;
            case 10:
                onChanged$10(this, obj);
                break;
            case 11:
                onChanged$11(this, obj);
                break;
            case 12:
                onChanged$12(this, obj);
                break;
            case 13:
                onChanged$13(this, obj);
                break;
            case 14:
                onChanged$14(this, obj);
                break;
            case 15:
                onChanged$15(this, obj);
                break;
            case 16:
                onChanged$16(this, obj);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                onChanged$17(this, obj);
                break;
            case 18:
                onChanged$18(this, obj);
                break;
            case 19:
                onChanged$19(this, obj);
                break;
            case 20:
                onChanged$20(this, obj);
                break;
            case 21:
                onChanged$21(this, obj);
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                onChanged$22(this, obj);
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                onChanged$23(this, obj);
                break;
            case 24:
                onChanged$24(this, obj);
                break;
            case MotionEventCompat.AXIS_TILT /* 25 */:
                onChanged$25(this, obj);
                break;
            case 26:
                onChanged$26(this, obj);
                break;
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                onChanged$27(this, obj);
                break;
            case 28:
                onChanged$28(this, obj);
                break;
            case 29:
                onChanged$29(this, obj);
                break;
        }
    }

    public static final void onChanged$16(AObserverS237S0100000_3 aObserverS237S0100000_3, Object obj) {
        ((C07PJ) aObserverS237S0100000_3.l0).Kg();
    }

    public static final void onChanged$5(AObserverS237S0100000_3 aObserverS237S0100000_3, Object obj) {
        ((ReplayLoadingWidget) aObserverS237S0100000_3.l0).wh();
    }

    public AObserverS237S0100000_3(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onChanged$19(AObserverS237S0100000_3 aObserverS237S0100000_3, Object obj) {
        C06UW c06uw = ((C06UM) aObserverS237S0100000_3.l0).LIZIZ;
        if (c06uw != null) {
            c06uw.LIZJ(null, "P0_widget_loaded");
        }
    }

    public static final void onChanged$20(AObserverS237S0100000_3 aObserverS237S0100000_3, Object obj) {
        C06UW c06uw = ((C06UM) aObserverS237S0100000_3.l0).LIZIZ;
        if (c06uw != null) {
            c06uw.LIZJ(null, "P1_widget_loaded");
        }
    }

    public static final void onChanged$21(AObserverS237S0100000_3 aObserverS237S0100000_3, Object obj) {
        C06UW c06uw = ((C06UM) aObserverS237S0100000_3.l0).LIZIZ;
        if (c06uw != null) {
            c06uw.LIZJ(null, "P2_widget_loaded");
        }
    }

    public static final void onChanged$22(AObserverS237S0100000_3 aObserverS237S0100000_3, Object obj) {
        C06UW c06uw = ((C06UM) aObserverS237S0100000_3.l0).LIZIZ;
        if (c06uw != null) {
            c06uw.LIZJ(null, "all_widget_loaded");
        }
    }

    public static final void onChanged$23(AObserverS237S0100000_3 aObserverS237S0100000_3, Object obj) {
        C06UW c06uw = ((C06UM) aObserverS237S0100000_3.l0).LIZIZ;
        if (c06uw != null) {
            c06uw.LIZJ(null, "P0_widget_loaded_v2");
        }
    }

    public static final void onChanged$24(AObserverS237S0100000_3 aObserverS237S0100000_3, Object obj) {
        C06UW c06uw = ((C06UM) aObserverS237S0100000_3.l0).LIZIZ;
        if (c06uw != null) {
            c06uw.LIZJ(null, "P1_widget_loaded_v2");
        }
    }

    public static final void onChanged$25(AObserverS237S0100000_3 aObserverS237S0100000_3, Object obj) {
        C06UW c06uw = ((C06UM) aObserverS237S0100000_3.l0).LIZIZ;
        if (c06uw != null) {
            c06uw.LIZJ(null, "P2_widget_loaded_v2");
        }
    }

    public static final void onChanged$26(AObserverS237S0100000_3 aObserverS237S0100000_3, Object obj) {
        C06UW c06uw = ((C06UM) aObserverS237S0100000_3.l0).LIZIZ;
        if (c06uw != null) {
            c06uw.LIZJ(null, "all_widget_loaded_v2");
        }
    }

    public static final void onChanged$6(AObserverS237S0100000_3 aObserverS237S0100000_3, Object obj) {
        ALogger.d("ReplayLoading", "observer updateLoadingPosition");
        ((ReplayLoadingWidget) aObserverS237S0100000_3.l0).xh();
    }

    public static final void onChanged$14(AObserverS237S0100000_3 aObserverS237S0100000_3, Object obj) {
        if (((LiveAnchorPerformanceStrategyTask) aObserverS237S0100000_3.l0).LJI) {
            C069Q.LIZ((System.currentTimeMillis() - ((LiveAnchorPerformanceStrategyTask) aObserverS237S0100000_3.l0).LJIIIZ) / 1000, false);
        }
    }

    public static final void onChanged$28(AObserverS237S0100000_3 aObserverS237S0100000_3, Object obj) {
        InterfaceC1562005xH interfaceC1562005xHLJIIIIZZ = C1572805z1.LJIIIIZZ(((C1553905vy) aObserverS237S0100000_3.l0).getComponentContext());
        if (interfaceC1562005xHLJIIIIZZ != null) {
            interfaceC1562005xHLJIIIIZZ.aW();
        }
    }

    public static final void onChanged$8(AObserverS237S0100000_3 aObserverS237S0100000_3, Object obj) {
        ((KVData) obj).getData();
        ((VrModeAudienceTetris) aObserverS237S0100000_3.l0).getDataCenter();
        RxBus.LIZJ().LIZ(new VrLandscapeEnterImmersedMode(VrUtils.LJIILL()));
    }

    public static final void onChanged$0(AObserverS237S0100000_3 aObserverS237S0100000_3, Object obj) {
        Integer numValueOf;
        C1625306Hw c1625306Hw = (C1625306Hw) aObserverS237S0100000_3.l0;
        c1625306Hw.contentView.setVisibility(8);
        DataCenter dataCenter = c1625306Hw.dataCenter;
        if (dataCenter != null) {
            numValueOf = Integer.valueOf(dataCenter.hashCode());
        } else {
            numValueOf = null;
        }
        C1631206Kd c1631206KdLIZ = C1630906Ka.LIZ(numValueOf);
        if (c1631206KdLIZ != null) {
            c1631206KdLIZ.LIZIZ(new C1528505rs() { // from class: X.06Ge
            });
        }
    }

    public static final void onChanged$15(AObserverS237S0100000_3 aObserverS237S0100000_3, Object obj) {
        ((Boolean) obj).booleanValue();
        if (C1883507Je.LIZIZ(((MultiCameraLinkedRoomContext) aObserverS237S0100000_3.l0).b) != ((MultiCameraLinkedRoomContext) aObserverS237S0100000_3.l0).cl1().getValue().intValue()) {
            ((MultiCameraLinkedRoomContext) aObserverS237S0100000_3.l0).cl1().setValue(Integer.valueOf(C1883507Je.LIZIZ(((MultiCameraLinkedRoomContext) aObserverS237S0100000_3.l0).b)));
        }
    }

    public static final void onChanged$17(AObserverS237S0100000_3 aObserverS237S0100000_3, Object obj) {
        String currentResolution;
        String strLIZJ;
        C07UW c07uwLJJJJZ;
        ILivePlayerClient currentClient = LivePlatformPlayerManager.getCurrentClient();
        if (currentClient != null && (currentResolution = currentClient.getCurrentResolution()) != null) {
            C075J c075jLJLIL = ((PrivilegeClarityScene) aObserverS237S0100000_3.l0).LJLIL();
            if (c075jLJLIL != null) {
                strLIZJ = c075jLJLIL.LIZJ();
            } else {
                strLIZJ = null;
            }
            if (!Intrinsics.areEqual(currentResolution, strLIZJ) && ((PrivilegeClarityScene) aObserverS237S0100000_3.l0).g.LIZIZ().isTempWatching() && (c07uwLJJJJZ = ((PrivilegeClarityScene) aObserverS237S0100000_3.l0).LJJJJZ()) != null) {
                c07uwLJJJJZ.mx0();
            }
        }
    }

    public static final void onChanged$27(AObserverS237S0100000_3 aObserverS237S0100000_3, Object obj) {
        Context context;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        GoodsDetailBizContainerFragment goodsDetailBizContainerFragment = (GoodsDetailBizContainerFragment) aObserverS237S0100000_3.l0;
        if (goodsDetailBizContainerFragment.C1 == null && (context = goodsDetailBizContainerFragment.getContext()) != null) {
            goodsDetailBizContainerFragment.C1 = new DmtLoadingDialog(context);
        }
        DmtLoadingDialog dmtLoadingDialog = goodsDetailBizContainerFragment.C1;
        if (dmtLoadingDialog != null) {
            if (zBooleanValue) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(dmtLoadingDialog);
            } else {
                dmtLoadingDialog.dismiss();
            }
        }
    }

    public static final void onChanged$29(AObserverS237S0100000_3 aObserverS237S0100000_3, Object obj) {
        C1593070rRu c1593070rRu = (C1593070rRu) aObserverS237S0100000_3.l0;
        c1593070rRu.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KeyboardData offsetY=");
        sb.append(((C060J) obj).LIZ);
        ALogger.i("EnterAnimWidget", StringBuilderCache.release(sb));
        ViewGroup viewGroup = c1593070rRu.containerView;
        if (viewGroup != null) {
            viewGroup.setTranslationY(r3.LIZ);
        }
    }

    public static final void onChanged$18(AObserverS237S0100000_3 aObserverS237S0100000_3, Object obj) {
        VideoResolutionItem videoResolutionItem;
        C07UW c07uwLJJJJZ;
        KVData kVData = (KVData) obj;
        if (((PaidReplayPrivilegeClarityScene) aObserverS237S0100000_3.l0).g.LIZIZ().isTempWatching()) {
            String strMa = null;
            if (kVData != null && (videoResolutionItem = (VideoResolutionItem) kVData.getData()) != null) {
                String key = videoResolutionItem.getKey();
                C07U1 c07u1LLF = ((PaidReplayPrivilegeClarityScene) aObserverS237S0100000_3.l0).LLF();
                if (c07u1LLF != null) {
                    strMa = c07u1LLF.Ma();
                }
                if (!Intrinsics.areEqual(key, strMa) && (c07uwLJJJJZ = ((PaidReplayPrivilegeClarityScene) aObserverS237S0100000_3.l0).LJJJJZ()) != null) {
                    c07uwLJJJJZ.mx0();
                }
            }
        }
    }

    public static final void onChanged$7(AObserverS237S0100000_3 aObserverS237S0100000_3, Object obj) {
        ALogger.w(((ReplayPlayerViewLockGuideWidget) aObserverS237S0100000_3.l0).f, "receive tryShow pop message");
        final ReplayPlayerViewLockGuideWidget replayPlayerViewLockGuideWidget = (ReplayPlayerViewLockGuideWidget) aObserverS237S0100000_3.l0;
        if (replayPlayerViewLockGuideWidget.c) {
            ALogger.e(replayPlayerViewLockGuideWidget.f, "is showing ,skip");
            return;
        }
        if (!AnonymousClass0731.LJIILIIL.LIZ().booleanValue()) {
            return;
        }
        replayPlayerViewLockGuideWidget.c = true;
        Disposable disposable = replayPlayerViewLockGuideWidget.e;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = replayPlayerViewLockGuideWidget.d;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(replayPlayerViewLockGuideWidget.contentView, "alpha", 0.0f, 1.0f);
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: com.bytedance.android.livesdk.chatroom.replay.element.ReplayPlayerViewLockGuideWidget$tryShowView$alphaAnimator$1$1
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                View contentView = replayPlayerViewLockGuideWidget.contentView;
                Intrinsics.checkNotNullExpressionValue(contentView, "contentView");
                UtilityKotlinExtentionsKt.LJIIIZ(contentView);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                View view = replayPlayerViewLockGuideWidget.contentView;
                if (view != null) {
                    UtilityKotlinExtentionsKt.LJIIIZ(view);
                }
                ReplayPlayerViewLockGuideWidget replayPlayerViewLockGuideWidget2 = replayPlayerViewLockGuideWidget;
                replayPlayerViewLockGuideWidget2.getClass();
                String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11b31b);
                PopLayout popLayoutJg = replayPlayerViewLockGuideWidget2.Jg();
                popLayoutJg.s = UtilityKotlinExtentionsKt.LIZIZ(30);
                popLayoutJg.f7319t = 1;
                replayPlayerViewLockGuideWidget2.Jg().setGravity(17);
                Object value = replayPlayerViewLockGuideWidget2.b.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                ((TextView) value).setText(strLJJIII);
                PopLayout popLayoutJg2 = replayPlayerViewLockGuideWidget2.Jg();
                TimonTransmit.android_view_View_post(popLayoutJg2, new C07WQ(popLayoutJg2, true, new AnimatorSet()));
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                Observable<Long> observableTimer = Observable.timer(4000L, timeUnit);
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                replayPlayerViewLockGuideWidget2.d = observableTimer.compose(new C945080aal()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(replayPlayerViewLockGuideWidget2, 280), 157));
                replayPlayerViewLockGuideWidget.e = Observable.timer(5000L, timeUnit).compose(new C945080aal()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(replayPlayerViewLockGuideWidget, 281), 157));
            }
        });
        objectAnimatorOfFloat.setDuration(300L);
        objectAnimatorOfFloat.start();
    }

    public static final void onChanged$13(AObserverS237S0100000_3 aObserverS237S0100000_3, Object obj) {
        IAnimationScheduler iAnimationSchedulerLIZ;
        List<IToolbarComponentData> toolbarDataList;
        Object next;
        String extraData;
        MultiCameraInfoList multiCameraInfoList;
        List<CameraInfo> camerasInfo;
        CameraInfo cameraInfo;
        final String animationUrl;
        HSImageView hSImageView;
        Object data = ((KVData) obj).getData();
        String str = "0";
        if (data instanceof SubStreamState.SubStreamShowing) {
            final ToolbarMultiCameraBehavior toolbarMultiCameraBehavior = (ToolbarMultiCameraBehavior) aObserverS237S0100000_3.l0;
            LiveToolbarData liveToolbarData = DataCenterExtensionsKt.room(toolbarMultiCameraBehavior.a).toolbarData;
            String idString = null;
            if (liveToolbarData != null && (toolbarDataList = liveToolbarData.getToolbarDataList()) != null) {
                Iterator<T> it = toolbarDataList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (((IToolbarComponentData) next).getId() == 42) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                IToolbarComponentData iToolbarComponentData = (IToolbarComponentData) next;
                if (iToolbarComponentData != null && (extraData = iToolbarComponentData.getExtraData()) != null && (multiCameraInfoList = (MultiCameraInfoList) GsonProtectorUtils.fromJson(new Gson(), extraData, MultiCameraInfoList.class)) != null && (camerasInfo = multiCameraInfoList.getCamerasInfo()) != null && (cameraInfo = (CameraInfo) CollectionsKt___CollectionsKt.firstOrNull((List) camerasInfo)) != null && (animationUrl = cameraInfo.getAnimationUrl()) != null && (hSImageView = toolbarMultiCameraBehavior.e) != null) {
                    TimonTransmit.android_view_View_post(hSImageView, new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.ToolbarMultiCameraBehavior$setSubCameraIcon$1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            Object objValueOf;
                            Animatable animatable;
                            final ToolbarMultiCameraBehavior toolbarMultiCameraBehavior2 = toolbarMultiCameraBehavior;
                            toolbarMultiCameraBehavior2.getClass();
                            IAnimationScheduler.LLJILJIL.getClass();
                            AbstractDraweeController abstractDraweeControllerBuild = null;
                            if (IAnimationScheduler.Companion.LIZIZ()) {
                                try {
                                    if (C1813306wi.LIZ.getValue().booleanValue()) {
                                        ALogger.i(toolbarMultiCameraBehavior2.b, "register group purchase by delay");
                                        Handler handlerLIZIZ = GlobalHandler.LIZIZ();
                                        Runnable runnable = new Runnable() { // from class: X.06wT
                                            public CallbackRunnable _d_p;

                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                IAnimationScheduler.Companion companion = IAnimationScheduler.LLJILJIL;
                                                DataCenter dataCenter = toolbarMultiCameraBehavior2.a;
                                                companion.getClass();
                                                IAnimationScheduler iAnimationSchedulerLIZ2 = IAnimationScheduler.Companion.LIZ(dataCenter);
                                                if (iAnimationSchedulerLIZ2 != null) {
                                                    iAnimationSchedulerLIZ2.Yj(toolbarMultiCameraBehavior2.h);
                                                }
                                            }
                                        };
                                        Long value = C1813006wf.LIZ.getValue();
                                        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                                        objValueOf = Boolean.valueOf(handlerLIZIZ.postDelayed(runnable, value.longValue()));
                                    } else {
                                        ALogger.i(toolbarMultiCameraBehavior2.b, "register group purchase by no delay");
                                        IAnimationScheduler iAnimationSchedulerLIZ2 = IAnimationScheduler.Companion.LIZ(toolbarMultiCameraBehavior2.a);
                                        if (iAnimationSchedulerLIZ2 != null) {
                                            iAnimationSchedulerLIZ2.Yj(toolbarMultiCameraBehavior2.h);
                                            objValueOf = Unit.INSTANCE;
                                        } else {
                                            objValueOf = null;
                                        }
                                    }
                                    Result.m1866constructorimpl(objValueOf);
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.b.a.li.ch.vie2.too.too48", "regani", "java/lang/Throwable", ProfileManager.VERSION);
                                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                                }
                            }
                            final ToolbarMultiCameraBehavior toolbarMultiCameraBehavior3 = toolbarMultiCameraBehavior;
                            DraweeController draweeController = toolbarMultiCameraBehavior3.f;
                            if (draweeController == null) {
                                String str2 = animationUrl;
                                HSImageView hSImageView2 = toolbarMultiCameraBehavior3.e;
                                final ALambdaS834S0100000_3 aLambdaS834S0100000_3 = new ALambdaS834S0100000_3(toolbarMultiCameraBehavior3, 294);
                                final ALambdaS834S0100000_3 aLambdaS834S0100000_32 = new ALambdaS834S0100000_3(toolbarMultiCameraBehavior, 295);
                                AFLambdaS416S0000000_3.get$arr$(13);
                                if (hSImageView2 != null && !TextUtils.isEmpty(str2)) {
                                    PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(str2);
                                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new BaseControllerListener<Object>() { // from class: X.06wU
                                        @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                                        public final void onFinalImageSet(String str3, Object obj2, Animatable animatable2) {
                                            HSImageView hSImageView3;
                                            ToolbarMultiCameraBehavior toolbarMultiCameraBehavior4 = toolbarMultiCameraBehavior3;
                                            toolbarMultiCameraBehavior4.i = true;
                                            if (toolbarMultiCameraBehavior4.j && (hSImageView3 = toolbarMultiCameraBehavior4.d) != null) {
                                                hSImageView3.setVisibility(8);
                                            }
                                            if (animatable2 instanceof AnimatedDrawable2) {
                                                final Function0<Unit> function0 = aLambdaS834S0100000_3;
                                                final Function0<Unit> function02 = aLambdaS834S0100000_32;
                                                ((AnimatedDrawable2) animatable2).setAnimationListener(new BaseAnimationListener() { // from class: X.06wh
                                                    @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                                                    public final void onAnimationFrame(AnimatedDrawable2 animatedDrawable2, int i) {
                                                    }

                                                    @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                                                    public final void onAnimationStart(AnimatedDrawable2 animatedDrawable2) {
                                                        function0.invoke();
                                                    }

                                                    @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                                                    public final void onAnimationStop(AnimatedDrawable2 animatedDrawable2) {
                                                        function02.invoke();
                                                    }
                                                });
                                            }
                                        }
                                    });
                                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
                                    abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
                                    hSImageView2.setController(abstractDraweeControllerBuild);
                                }
                                draweeController = abstractDraweeControllerBuild;
                            }
                            toolbarMultiCameraBehavior3.f = draweeController;
                            DraweeController draweeController2 = toolbarMultiCameraBehavior.f;
                            if (draweeController2 != null && (animatable = draweeController2.getAnimatable()) != null) {
                                animatable.start();
                            }
                        }
                    });
                }
            }
            ((ToolbarMultiCameraBehavior) aObserverS237S0100000_3.l0).l = System.currentTimeMillis();
            if (((ToolbarMultiCameraBehavior) aObserverS237S0100000_3.l0).LIZJ()) {
                ToolbarMultiCameraBehavior toolbarMultiCameraBehavior2 = (ToolbarMultiCameraBehavior) aObserverS237S0100000_3.l0;
                String strValueOf = String.valueOf(VrUtils.LJIIIZ(toolbarMultiCameraBehavior2.a));
                ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
                Pair[] pairArr = new Pair[6];
                User owner = DataCenterExtensionsKt.room(toolbarMultiCameraBehavior2.a).getOwner();
                if (owner != null) {
                    idString = owner.getIdString();
                }
                pairArr[0] = TuplesKt.to("anchor_id", idString);
                pairArr[1] = TuplesKt.to("room_id", DataCenterExtensionsKt.room(toolbarMultiCameraBehavior2.a).getIdStr());
                pairArr[2] = TuplesKt.to("vr_type", VrUtils.LJIIJ());
                pairArr[3] = TuplesKt.to("is_vr_machine", ProfileManager.VERSION);
                pairArr[4] = TuplesKt.to("is_original_vr", "0");
                pairArr[5] = TuplesKt.to("screen_direction", strValueOf);
                iLiveLoggerLIZLLL.sendLog("livesdk_live_vr_label_show", MapsKt__MapsKt.mapOf(pairArr), Room.class, C274780Aj3.class);
                return;
            }
            return;
        }
        if (!(data instanceof SubStreamState.SubStreamOut)) {
            return;
        }
        ToolbarMultiCameraBehavior toolbarMultiCameraBehavior3 = (ToolbarMultiCameraBehavior) aObserverS237S0100000_3.l0;
        toolbarMultiCameraBehavior3.getClass();
        IAnimationScheduler.LLJILJIL.getClass();
        if (IAnimationScheduler.Companion.LIZIZ() && (iAnimationSchedulerLIZ = IAnimationScheduler.Companion.LIZ(toolbarMultiCameraBehavior3.a)) != null) {
            iAnimationSchedulerLIZ.F11(toolbarMultiCameraBehavior3.h);
        }
        ((ToolbarMultiCameraBehavior) aObserverS237S0100000_3.l0).LIZIZ();
        if (!((ToolbarMultiCameraBehavior) aObserverS237S0100000_3.l0).LIZJ()) {
            return;
        }
        boolean zLIZJ = ((ToolbarMultiCameraBehavior) aObserverS237S0100000_3.l0).LIZJ();
        ILiveLogger iLiveLoggerLIZLLL2 = C2359291HGy.LIZLLL();
        Pair[] pairArr2 = new Pair[2];
        pairArr2[0] = TuplesKt.to("entrance_action_type", "show");
        if (zLIZJ) {
            str = ProfileManager.VERSION;
        }
        pairArr2[1] = TuplesKt.to("is_vr_multicamera", str);
        iLiveLoggerLIZLLL2.sendLog("livesdk_live_multicamera_entrance", MapsKt__MapsKt.mapOf(pairArr2), Room.class, C274780Aj3.class);
    }
}
