package Y;

import X.AbstractC21647719h2;
import X.C0CZE;
import X.C0UKK;
import X.C0UKO;
import X.C1025390cgI;
import X.C1039703vE;
import X.C1101910efi;
import X.C1102220egD;
import X.C1102580egn;
import X.C1102740eh3;
import X.C1104270ejW;
import X.C1105550ela;
import X.C1105660ell;
import X.C1105700elp;
import X.C1105800elz;
import X.C1105810em0;
import X.C1107300eoP;
import X.C1107400eoZ;
import X.C1107600eot;
import X.C1108910er0;
import X.C1109170erQ;
import X.C1112560ewt;
import X.C1127960fLj;
import X.C1127970fLk;
import X.C1136610fZg;
import X.C1138880fdL;
import X.C1139240fdv;
import X.C1146540fph;
import X.C1148580fsz;
import X.C1148680ft9;
import X.C1148690ftA;
import X.C1148720ftD;
import X.C1149770fuu;
import X.C1975807hp;
import X.C202522146b;
import X.C20936016pX;
import X.C21337418Vl;
import X.C549160LYx;
import X.C779860Ubl;
import X.C832390WeI;
import X.InterfaceC1101640efH;
import X.InterfaceC1103330ei0;
import X.InterfaceC1107500eoj;
import X.InterfaceC1107760ep9;
import X.InterfaceC1109190erS;
import X.InterfaceC1109200erT;
import X.InterfaceC20867216eR;
import X.InterfaceC994480bsR;
import X.ViewOnClickListenerC1143500fkn;
import Y.AConsumerS112S0100000_25;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import cn.everphohto.template_base.adapter.VideoListAdapter;
import cn.everphoto.template_panel.fragment.CutSameMaterialFragment;
import cn.everphoto.template_panel.viewModel.CutSameMaterialViewModel;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.livesdk.gift.platform.business.config.DiamondConfig;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.view.DraweeView;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeCommand;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.widget.desktopguide.TabliveFollowDesktopGuideWidget;
import com.ss.android.ugc.aweme.goldbooster.entrance.IconFrame;
import com.ss.android.ugc.aweme.goldbooster.taskpage.MPFTaskPageComponent;
import com.ss.android.ugc.aweme.intelligentpopup.compensatescene.PageChangeScene;
import com.ss.android.ugc.aweme.lvideo.videotask.common.LVTVideoTaskDelegate;
import com.ss.android.ugc.aweme.lvideo.videotask.common.LVTVideoTaskDelegate$lynxReferDataObserver$1$1;
import com.ss.android.ugc.aweme.lvideo.videotask.common.LVTVideoTaskDelegate$lynxReferDataObserver$1$2;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.tab2.batch_manage.CollectBottomBatchManageTask;
import com.ss.android.ugc.aweme.profile.tab2.batch_manage.FavBottomBatchManageTask;
import com.ss.android.ugc.aweme.promotion.api.campaign.exps.SocialCampaignSettings;
import com.ss.android.ugc.aweme.promotion.campaign.manager.SocialCampaignManager;
import com.ss.android.ugc.aweme.promotion.campaign.task.AbsFollowTask;
import com.ss.android.ugc.aweme.promotion.campaign.task.AbsSocialCampaignTask;
import com.ss.android.ugc.aweme.service.IToolAB;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.android.ugc.aweme.task.commonmodule.commontemplate.countdowntimer.impl.CountDownTimerFloatView;
import com.ss.android.ugc.aweme.task.commontask.videotask.rule.LivePreviewRule;
import com.ss.android.ugc.aweme.task.commontask.videotask.rule.PageRule;
import com.ss.android.ugc.aweme.task.commontask.videotask.rule.PageRuleV2;
import com.ss.android.ugc.aweme.task.commontask.videotask.rule.VideoTimeRule;
import com.ss.android.ugc.aweme.task.utils.ThreadPoolUtils;
import com.ss.android.ugc.aweme.tool.impl.defaultimpl.ToolABDefaultImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.campaign.api.coin.common.type.CoinReplaceTaskStatus;
import com.ss.android.ugc.campaign.coin.manager.CoinChecker;
import com.ss.android.ugc.campaign.coin.newpendant.MutliScenceManager;
import com.ss.android.ugc.campaign.coin.task.CoinTaskManager;
import com.ss.android.ugc.campaign.coin.task.service.CoinShareManagerServiceImpl;
import com.ss.android.ugc.campaign.coin.task.share.CoinShareTaskManager;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import com.ss.android.ugc.cut_ui.MediaItem;
import com.ss.android.ugc.cut_ui.process.CutProcessInterface;
import com.ss.android.ugc.pendant.atom.impl.BasePageService;
import com.ss.android.ugc.pendant_base.playlet_video.PlayletVideoCountDownComponent;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS438S0000000_25;
import kotlin.jvm.internal.ALambdaS201S1100000_25;
import kotlin.jvm.internal.ALambdaS550S0200000_25;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import t.TimonTransmit;

/* loaded from: classes19.dex */
public class AObjectS163S0100000_25 implements Observer {
    public final int $t;
    public Object l0;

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
            case 30:
                onChanged$30(this, obj);
                break;
            case 31:
                onChanged$31(this, obj);
                break;
            case 32:
                onChanged$32(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                onChanged$33(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                onChanged$34(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                onChanged$35(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                onChanged$36(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                onChanged$37(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                onChanged$38(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                onChanged$39(this, obj);
                break;
            case 40:
                onChanged$40(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                onChanged$41(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                onChanged$42(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                onChanged$43(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                onChanged$44(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                onChanged$45(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                onChanged$46(this, obj);
                break;
        }
    }

    public AObjectS163S0100000_25(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onChanged$36(AObjectS163S0100000_25 aObjectS163S0100000_25, Object obj) {
        if (obj != null) {
            C1108910er0 c1108910er0 = (C1108910er0) aObjectS163S0100000_25.l0;
            c1108910er0.LJIIIZ(true, c1108910er0.g);
        }
    }

    public static final void onChanged$40(AObjectS163S0100000_25 aObjectS163S0100000_25, Object obj) {
        ((C1127960fLj) aObjectS163S0100000_25.l0).LJFF((CleanModeCommand) obj);
    }

    public static final void onChanged$41(AObjectS163S0100000_25 aObjectS163S0100000_25, Object obj) {
        ((C1127970fLk) aObjectS163S0100000_25.l0).LJFF((CleanModeCommand) obj);
    }

    public static final void onChanged$42(AObjectS163S0100000_25 aObjectS163S0100000_25, Object obj) {
        ((C1102580egn) aObjectS163S0100000_25.l0).LIZLLL((C1104270ejW) obj);
    }

    public static final void onChanged$44(AObjectS163S0100000_25 aObjectS163S0100000_25, Object obj) {
        ((C1146540fph) aObjectS163S0100000_25.l0).getClass();
        ((C1146540fph) aObjectS163S0100000_25.l0).LIZJ();
    }

    public static final void onChanged$45(AObjectS163S0100000_25 aObjectS163S0100000_25, Object obj) {
        if (obj != null) {
            C1146540fph c1146540fph = (C1146540fph) aObjectS163S0100000_25.l0;
            c1146540fph.getClass();
            c1146540fph.LIZJ();
        }
    }

    public static final void onChanged$46(AObjectS163S0100000_25 aObjectS163S0100000_25, Object obj) {
        ((C1146540fph) aObjectS163S0100000_25.l0).getClass();
        ((C1146540fph) aObjectS163S0100000_25.l0).LIZJ();
    }

    public static final void onChanged$8(AObjectS163S0100000_25 aObjectS163S0100000_25, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            ((C202522146b) aObjectS163S0100000_25.l0).onRenderPlayPreparedEvent();
        }
    }

    public static final void onChanged$11(AObjectS163S0100000_25 aObjectS163S0100000_25, Object obj) {
        ThreadPoolUtils threadPoolUtils = ThreadPoolUtils.INSTANCE;
        ALambdaS550S0200000_25 aLambdaS550S0200000_25 = new ALambdaS550S0200000_25((PageChangeScene) aObjectS163S0100000_25.l0, (C1025390cgI) obj, 32);
        threadPoolUtils.getClass();
        ThreadPoolUtils.LIZJ(aLambdaS550S0200000_25);
    }

    public static final void onChanged$13(AObjectS163S0100000_25 aObjectS163S0100000_25, Object obj) {
        Boolean bool = (Boolean) obj;
        CollectBottomBatchManageTask collectBottomBatchManageTask = (CollectBottomBatchManageTask) aObjectS163S0100000_25.l0;
        Intrinsics.checkNotNull(bool);
        C549160LYx.LIZ(collectBottomBatchManageTask, bool.booleanValue());
    }

    public static final void onChanged$14(AObjectS163S0100000_25 aObjectS163S0100000_25, Object obj) {
        Boolean bool = (Boolean) obj;
        FavBottomBatchManageTask favBottomBatchManageTask = (FavBottomBatchManageTask) aObjectS163S0100000_25.l0;
        Intrinsics.checkNotNull(bool);
        C549160LYx.LIZ(favBottomBatchManageTask, bool.booleanValue());
    }

    public static final void onChanged$17(AObjectS163S0100000_25 aObjectS163S0100000_25, Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            DialogShowingManager.OnGuideShowingListener onGuideShowingListener = (DialogShowingManager.OnGuideShowingListener) aObjectS163S0100000_25.l0;
            bool.booleanValue();
            if (bool.booleanValue()) {
                onGuideShowingListener.onGuideShow();
            } else {
                onGuideShowingListener.onGuideHide();
            }
        }
    }

    public static final void onChanged$19(AObjectS163S0100000_25 aObjectS163S0100000_25, Object obj) {
        ThreadPoolUtils threadPoolUtils = ThreadPoolUtils.INSTANCE;
        ALambdaS550S0200000_25 aLambdaS550S0200000_25 = new ALambdaS550S0200000_25((LivePreviewRule) aObjectS163S0100000_25.l0, (Long) obj, 57);
        threadPoolUtils.getClass();
        ThreadPoolUtils.LIZJ(aLambdaS550S0200000_25);
    }

    public static final void onChanged$20(AObjectS163S0100000_25 aObjectS163S0100000_25, Object obj) {
        ThreadPoolUtils threadPoolUtils = ThreadPoolUtils.INSTANCE;
        ALambdaS550S0200000_25 aLambdaS550S0200000_25 = new ALambdaS550S0200000_25((PageRule) aObjectS163S0100000_25.l0, (C1025390cgI) obj, 58);
        threadPoolUtils.getClass();
        ThreadPoolUtils.LIZJ(aLambdaS550S0200000_25);
    }

    public static final void onChanged$21(AObjectS163S0100000_25 aObjectS163S0100000_25, Object obj) {
        ThreadPoolUtils threadPoolUtils = ThreadPoolUtils.INSTANCE;
        ALambdaS550S0200000_25 aLambdaS550S0200000_25 = new ALambdaS550S0200000_25((PageRuleV2) aObjectS163S0100000_25.l0, (C1025390cgI) obj, 59);
        threadPoolUtils.getClass();
        ThreadPoolUtils.LIZJ(aLambdaS550S0200000_25);
    }

    public static final void onChanged$22(AObjectS163S0100000_25 aObjectS163S0100000_25, Object obj) {
        ThreadPoolUtils threadPoolUtils = ThreadPoolUtils.INSTANCE;
        ALambdaS201S1100000_25 aLambdaS201S1100000_25 = new ALambdaS201S1100000_25((PageRuleV2) aObjectS163S0100000_25.l0, (String) obj, 13);
        threadPoolUtils.getClass();
        ThreadPoolUtils.LIZJ(aLambdaS201S1100000_25);
    }

    public static final void onChanged$23(AObjectS163S0100000_25 aObjectS163S0100000_25, Object obj) {
        ThreadPoolUtils threadPoolUtils = ThreadPoolUtils.INSTANCE;
        ALambdaS550S0200000_25 aLambdaS550S0200000_25 = new ALambdaS550S0200000_25((VideoTimeRule) aObjectS163S0100000_25.l0, (Long) obj, 61);
        threadPoolUtils.getClass();
        ThreadPoolUtils.LIZJ(aLambdaS550S0200000_25);
    }

    public static final void onChanged$24(AObjectS163S0100000_25 aObjectS163S0100000_25, Object obj) {
        ThreadPoolUtils threadPoolUtils = ThreadPoolUtils.INSTANCE;
        ALambdaS550S0200000_25 aLambdaS550S0200000_25 = new ALambdaS550S0200000_25((C1101910efi) aObjectS163S0100000_25.l0, (C1102740eh3) obj, 60);
        threadPoolUtils.getClass();
        ThreadPoolUtils.LIZJ(aLambdaS550S0200000_25);
    }

    public static final void onChanged$25(AObjectS163S0100000_25 aObjectS163S0100000_25, Object obj) {
        C1102740eh3 c1102740eh3 = (C1102740eh3) obj;
        if (c1102740eh3 != null && c1102740eh3.LIZ) {
            ((InterfaceC1101640efH) aObjectS163S0100000_25.l0).LIZIZ("playing");
        } else {
            ((InterfaceC1101640efH) aObjectS163S0100000_25.l0).LIZJ("not playing");
        }
    }

    public static final void onChanged$28(AObjectS163S0100000_25 aObjectS163S0100000_25, Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            ((CoinChecker) aObjectS163S0100000_25.l0).i = bool.booleanValue();
            ((CoinChecker) aObjectS163S0100000_25.l0).LIZLLL();
        }
    }

    public static final void onChanged$29(AObjectS163S0100000_25 aObjectS163S0100000_25, Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            ((CoinChecker) aObjectS163S0100000_25.l0).l = bool.booleanValue();
            ((CoinChecker) aObjectS163S0100000_25.l0).LIZLLL();
        }
    }

    public static final void onChanged$30(AObjectS163S0100000_25 aObjectS163S0100000_25, Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            ((CoinChecker) aObjectS163S0100000_25.l0).h = bool.booleanValue();
            ((CoinChecker) aObjectS163S0100000_25.l0).LIZLLL();
        }
    }

    public static final void onChanged$39(AObjectS163S0100000_25 aObjectS163S0100000_25, Object obj) {
        if (obj != null) {
            C1102220egD.LIZ(BasePageService.s, "call in detail index change");
            ((BasePageService) aObjectS163S0100000_25.l0).LJFF();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$6(AObjectS163S0100000_25 aObjectS163S0100000_25, Object obj) {
        DuxPopupNotice duxPopupNotice;
        if (((C21337418Vl) obj).LIZ && (duxPopupNotice = (DuxPopupNotice) ((Ref.ObjectRef) aObjectS163S0100000_25.l0).element) != null) {
            duxPopupNotice.hide(DuxPopupNotice.HideReason.HIDE_MANUAL);
        }
    }

    public static final void onChanged$10(AObjectS163S0100000_25 aObjectS163S0100000_25, Object obj) {
        IToolAB iToolABLIZ;
        C21337418Vl c21337418Vl = (C21337418Vl) obj;
        FrameLayout frameLayout = ((MPFTaskPageComponent) aObjectS163S0100000_25.l0).d;
        if (frameLayout != null) {
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IToolAB.class, false);
            if (serviceFromMap != null) {
                iToolABLIZ = (IToolAB) serviceFromMap;
            } else {
                iToolABLIZ = ToolABDefaultImpl.LIZ();
            }
            iToolABLIZ.showPlusEntrance();
            C1975807hp.LIZ(c21337418Vl, frameLayout);
        }
    }

    public static final void onChanged$16(AObjectS163S0100000_25 aObjectS163S0100000_25, Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            WeakReference weakReference = (WeakReference) aObjectS163S0100000_25.l0;
            bool.booleanValue();
            DialogShowingManager.OnGuideShowingListener onGuideShowingListener = (DialogShowingManager.OnGuideShowingListener) weakReference.get();
            if (onGuideShowingListener != null) {
                if (bool.booleanValue()) {
                    onGuideShowingListener.onGuideShow();
                } else {
                    onGuideShowingListener.onGuideHide();
                }
            }
        }
    }

    public static final void onChanged$26(AObjectS163S0100000_25 aObjectS163S0100000_25, Object obj) {
        Boolean bool = (Boolean) obj;
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("longPressLiveDataObserverLocal ");
        sb.append(bool);
        campaignLogger.d("CoinChecker", StringBuilderCache.release(sb));
        if (bool != null) {
            ((CoinChecker) aObjectS163S0100000_25.l0).f = bool.booleanValue();
            ((CoinChecker) aObjectS163S0100000_25.l0).LIZLLL();
        }
    }

    public static final void onChanged$27(AObjectS163S0100000_25 aObjectS163S0100000_25, Object obj) {
        Boolean bool = (Boolean) obj;
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("skyLightObserver: ");
        sb.append(bool);
        campaignLogger.d("CoinChecker", StringBuilderCache.release(sb));
        if (bool != null) {
            ((CoinChecker) aObjectS163S0100000_25.l0).g = bool.booleanValue();
            ((CoinChecker) aObjectS163S0100000_25.l0).LIZLLL();
        }
    }

    public static final void onChanged$33(AObjectS163S0100000_25 aObjectS163S0100000_25, Object obj) {
        String str;
        C1025390cgI c1025390cgI = (C1025390cgI) obj;
        String str2 = null;
        if (c1025390cgI != null) {
            str = c1025390cgI.LIZ;
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual(str, "follow")) {
            if (c1025390cgI != null) {
                str2 = c1025390cgI.LIZ;
            }
            if (!Intrinsics.areEqual(str2, "recommend")) {
                return;
            }
        }
        ((CoinTaskManager) aObjectS163S0100000_25.l0).LJFF("switch_tab");
    }

    public static final void onChanged$37(AObjectS163S0100000_25 aObjectS163S0100000_25, Object obj) {
        String str = BasePageService.s;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("call in scroll manager, current position is: ");
        sb.append(((BasePageService) aObjectS163S0100000_25.l0).i);
        C1102220egD.LIZJ(str, StringBuilderCache.release(sb));
        BasePageService basePageService = (BasePageService) aObjectS163S0100000_25.l0;
        basePageService.i = (Integer) obj;
        basePageService.LJFF();
    }

    public static final void onChanged$38(AObjectS163S0100000_25 aObjectS163S0100000_25, Object obj) {
        String str = BasePageService.s;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("call in scroll manager top page selected：");
        sb.append(obj);
        C1102220egD.LIZJ(str, StringBuilderCache.release(sb));
        if (C1138880fdL.LIZIZ.LIZ()) {
            BasePageService basePageService = (BasePageService) aObjectS163S0100000_25.l0;
            if (basePageService.r) {
                basePageService.LJFF();
            }
        } else {
            ((BasePageService) aObjectS163S0100000_25.l0).LJFF();
        }
        ((BasePageService) aObjectS163S0100000_25.l0).r = true;
    }

    public static final void onChanged$43(AObjectS163S0100000_25 aObjectS163S0100000_25, Object obj) {
        String aid;
        Aweme currentAweme = ((PlayletVideoCountDownComponent) aObjectS163S0100000_25.l0).getCurrentAweme();
        String aid2 = null;
        if (currentAweme != null) {
            aid = currentAweme.getAid();
        } else {
            aid = null;
        }
        if (Intrinsics.areEqual(obj, aid)) {
            MutableLiveData<C1136610fZg> mutableLiveData = ((PlayletVideoCountDownComponent) aObjectS163S0100000_25.l0).LJLIL().a;
            Aweme currentAweme2 = ((PlayletVideoCountDownComponent) aObjectS163S0100000_25.l0).getCurrentAweme();
            if (currentAweme2 != null) {
                aid2 = currentAweme2.getAid();
            }
            mutableLiveData.setValue(new C1136610fZg(true, aid2));
        }
    }

    public static final void onChanged$7(AObjectS163S0100000_25 aObjectS163S0100000_25, Object obj) {
        String ownerUserIdString;
        FollowStatus followStatus = (FollowStatus) obj;
        String userId = followStatus.getUserId();
        Room room = ((TabliveFollowDesktopGuideWidget) aObjectS163S0100000_25.l0).o;
        if (room != null) {
            ownerUserIdString = room.getOwnerUserIdString();
        } else {
            ownerUserIdString = null;
        }
        if (Intrinsics.areEqual(userId, ownerUserIdString)) {
            TabliveFollowDesktopGuideWidget tabliveFollowDesktopGuideWidget = (TabliveFollowDesktopGuideWidget) aObjectS163S0100000_25.l0;
            boolean z = false;
            if (followStatus.getFollowStatus() == 1 || followStatus.getFollowStatus() == 2) {
                z = true;
            }
            tabliveFollowDesktopGuideWidget.p = Boolean.valueOf(z);
        }
    }

    public static final void onChanged$1(AObjectS163S0100000_25 aObjectS163S0100000_25, Object obj) {
        C1112560ewt c1112560ewtLIZIZ;
        Triple triple = (Triple) obj;
        CutSameMaterialFragment cutSameMaterialFragment = (CutSameMaterialFragment) aObjectS163S0100000_25.l0;
        int iIntValue = ((Number) triple.getFirst()).intValue();
        int iIntValue2 = ((Number) triple.getSecond()).intValue();
        Intent intent = (Intent) triple.getThird();
        cutSameMaterialFragment.getClass();
        if (iIntValue == 20012 && iIntValue2 == -1 && intent != null && (c1112560ewtLIZIZ = CutProcessInterface.LIZIZ(intent)) != null && (!c1112560ewtLIZIZ.LIZ.isEmpty())) {
            CutSameMaterialViewModel cutSameMaterialViewModelVV = cutSameMaterialFragment.vV();
            MediaItem mediaItem = c1112560ewtLIZIZ.LIZ.get(0);
            Intrinsics.checkNotNullExpressionValue(mediaItem, "get(...)");
            cutSameMaterialViewModelVV.getClass();
            cutSameMaterialViewModelVV.y.setValue(mediaItem);
        }
    }

    public static final void onChanged$18(AObjectS163S0100000_25 aObjectS163S0100000_25, Object obj) {
        Integer num = (Integer) obj;
        int i = ((CountDownTimerFloatView) aObjectS163S0100000_25.l0).A;
        if (num != null && i != num.intValue() && num.intValue() == 0) {
            InterfaceC1107760ep9 interfaceC1107760ep9 = ((CountDownTimerFloatView) aObjectS163S0100000_25.l0).C;
            if (interfaceC1107760ep9 != null) {
                interfaceC1107760ep9.LIZLLL();
            }
            CountDownTimerFloatView countDownTimerFloatView = (CountDownTimerFloatView) aObjectS163S0100000_25.l0;
            Intrinsics.checkNotNull(num);
            countDownTimerFloatView.setMPullLastState(num.intValue());
            CountDownTimerFloatView countDownTimerFloatView2 = (CountDownTimerFloatView) aObjectS163S0100000_25.l0;
            if (countDownTimerFloatView2.D) {
                countDownTimerFloatView2.LJJIFFI();
                ((CountDownTimerFloatView) aObjectS163S0100000_25.l0).D = false;
            }
            CountDownTimerFloatView countDownTimerFloatView3 = (CountDownTimerFloatView) aObjectS163S0100000_25.l0;
            if (countDownTimerFloatView3.B) {
                countDownTimerFloatView3.LJJII();
                ((CountDownTimerFloatView) aObjectS163S0100000_25.l0).B = false;
            }
        }
        CountDownTimerFloatView countDownTimerFloatView4 = (CountDownTimerFloatView) aObjectS163S0100000_25.l0;
        Intrinsics.checkNotNull(num);
        countDownTimerFloatView4.setMPullLastState(num.intValue());
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("current pull state is ");
        sb.append(((CountDownTimerFloatView) aObjectS163S0100000_25.l0).A);
        campaignLogger.d("CountDownTimerFloatView", StringBuilderCache.release(sb));
    }

    public static final void onChanged$2(AObjectS163S0100000_25 aObjectS163S0100000_25, Object obj) {
        MediaItem item = (MediaItem) obj;
        CutSameMaterialViewModel cutSameMaterialViewModelVV = ((CutSameMaterialFragment) aObjectS163S0100000_25.l0).vV();
        Intrinsics.checkNotNull(item);
        cutSameMaterialViewModelVV.getClass();
        Intrinsics.checkNotNullParameter(item, "item");
        Pair<Integer, MediaItem> pairLIZIZ = C1149770fuu.LIZIZ(cutSameMaterialViewModelVV.g, item);
        if (pairLIZIZ != null) {
            int iIntValue = pairLIZIZ.getFirst().intValue();
            VideoListAdapter videoListAdapter = cutSameMaterialViewModelVV.n;
            if (videoListAdapter != null) {
                videoListAdapter.LLLLJI(cutSameMaterialViewModelVV.g.get(iIntValue));
            }
            if (cutSameMaterialViewModelVV.f.get(iIntValue) == null) {
                cutSameMaterialViewModelVV.f.append(iIntValue, pairLIZIZ.getSecond());
            }
        }
    }

    public static final void onChanged$31(AObjectS163S0100000_25 aObjectS163S0100000_25, Object obj) {
        String str;
        ArrayList<String> arrayListLJIIJJI;
        CoinTaskManager coinTaskManager;
        C1025390cgI c1025390cgI = (C1025390cgI) obj;
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("currentPageLiveDataObserver pageInfo: ");
        sb.append(c1025390cgI);
        campaignLogger.d("MutliScenceManager", StringBuilderCache.release(sb));
        String str2 = null;
        if (c1025390cgI != null) {
            str = c1025390cgI.LIZ;
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual(str, "follow")) {
            if (c1025390cgI != null) {
                str2 = c1025390cgI.LIZ;
            }
            if (!Intrinsics.areEqual(str2, "recommend")) {
                return;
            }
        }
        C1107600eot c1107600eot = ((MutliScenceManager) aObjectS163S0100000_25.l0).LIZ.e;
        if (c1107600eot != null && (arrayListLJIIJJI = c1107600eot.LJIIJJI()) != null && arrayListLJIIJJI.contains("switch_tab") && (coinTaskManager = ((MutliScenceManager) aObjectS163S0100000_25.l0).LIZ.h) != null) {
            coinTaskManager.LJFF("switch_tab");
        }
    }

    public static final void onChanged$34(AObjectS163S0100000_25 aObjectS163S0100000_25, Object obj) {
        C1104270ejW c1104270ejW = (C1104270ejW) obj;
        if (CoinShareManagerServiceImpl.LJJIJLIJ().LIZJ() != null) {
            String str = null;
            if (c1104270ejW != null && c1104270ejW.LIZJ != null) {
                if (c1104270ejW != null) {
                    str = c1104270ejW.LIZJ;
                }
                if (!Intrinsics.areEqual(str, ((CoinShareTaskManager) aObjectS163S0100000_25.l0).f)) {
                    CoinShareTaskManager coinShareTaskManager = (CoinShareTaskManager) aObjectS163S0100000_25.l0;
                    coinShareTaskManager.f = c1104270ejW.LIZJ;
                    coinShareTaskManager.c++;
                    CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("scroll listen: count: ");
                    sb.append(((CoinShareTaskManager) aObjectS163S0100000_25.l0).c);
                    campaignLogger.d("CoinShareTaskManager", StringBuilderCache.release(sb));
                    CoinShareTaskManager coinShareTaskManager2 = (CoinShareTaskManager) aObjectS163S0100000_25.l0;
                    if (coinShareTaskManager2.c >= coinShareTaskManager2.b) {
                        if (CoinShareManagerServiceImpl.LJJIJLIJ().LJJI() == CoinReplaceTaskStatus.EXECUTING) {
                            CoinShareManagerServiceImpl.LJJIJLIJ().LJJIJIIJI(true);
                            return;
                        }
                        return;
                    }
                    CoinShareManagerServiceImpl.LJJIJLIJ().LJFF();
                }
            }
        }
    }

    public static final void onChanged$35(AObjectS163S0100000_25 aObjectS163S0100000_25, Object obj) {
        CleanModeCommand cleanModeCommand = (CleanModeCommand) obj;
        if (Intrinsics.areEqual(cleanModeCommand.LIZIZ, "familiar_pinch")) {
            ((C1107400eoZ) aObjectS163S0100000_25.l0).LIZ(Boolean.valueOf(cleanModeCommand.LIZ));
            ((C1107400eoZ) aObjectS163S0100000_25.l0).c = cleanModeCommand.LIZ;
        }
        if (Intrinsics.areEqual(cleanModeCommand.LIZIZ, "familiar_lp_speed") || Intrinsics.areEqual(cleanModeCommand.LIZIZ, "top_view")) {
            if (cleanModeCommand.LIZ) {
                ((C1107400eoZ) aObjectS163S0100000_25.l0).LIZ(Boolean.TRUE);
                return;
            }
            C1107400eoZ c1107400eoZ = (C1107400eoZ) aObjectS163S0100000_25.l0;
            if (c1107400eoZ.c) {
                return;
            }
            c1107400eoZ.LIZ(Boolean.FALSE);
        }
    }

    public static final void onChanged$9(AObjectS163S0100000_25 aObjectS163S0100000_25, Object obj) {
        IconFrame iconFrame;
        Boolean bool = (Boolean) obj;
        if (!C1139240fdv.LIZ() && (iconFrame = (IconFrame) ((ViewOnClickListenerC1143500fkn) aObjectS163S0100000_25.l0).LIZ(IconFrame.class)) != null) {
            Intrinsics.checkNotNull(bool);
            boolean zBooleanValue = bool.booleanValue();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("bottomDarkChange = isDark:");
            sb.append(zBooleanValue);
            sb.append(" isBottomDark:");
            sb.append(iconFrame.LJIIL);
            C779860Ubl.LIZJ("gold_entrance", StringBuilderCache.release(sb));
            if (zBooleanValue != iconFrame.LJIIL) {
                iconFrame.LJIIL = zBooleanValue;
                if (!TextUtils.isEmpty(null)) {
                    iconFrame.LJFF(zBooleanValue, iconFrame.LJIIJJI);
                }
            }
        }
    }

    public static final void onChanged$12(AObjectS163S0100000_25 aObjectS163S0100000_25, Object obj) {
        boolean z;
        String str;
        String str2 = (String) obj;
        if (str2 != null && !StringsKt__StringsKt.isBlank(str2)) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            C832390WeI c832390WeI = ((LVTVideoTaskDelegate) aObjectS163S0100000_25.l0).a.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("url empty, return, delegate = ");
            sb.append((LVTVideoTaskDelegate) aObjectS163S0100000_25.l0);
            c832390WeI.log(StringBuilderCache.release(sb), null);
            LVTVideoTaskDelegate lVTVideoTaskDelegate = (LVTVideoTaskDelegate) aObjectS163S0100000_25.l0;
            CoroutineScope coroutineScope = lVTVideoTaskDelegate.e;
            if (coroutineScope == null) {
                return;
            }
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new LVTVideoTaskDelegate$lynxReferDataObserver$1$1(lVTVideoTaskDelegate, null), 3, null);
            return;
        }
        C832390WeI c832390WeI2 = ((LVTVideoTaskDelegate) aObjectS163S0100000_25.l0).a.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("lynx page, url = ");
        C1039703vE.LIZ.getClass();
        Object obj2 = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(C0UKO.class));
        if (obj2 == null) {
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("inject not found: ");
            sb3.append(Reflection.getOrCreateKotlinClass(C0UKO.class).getQualifiedName());
            campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb3));
        }
        if (!(obj2 instanceof C0UKO)) {
            obj2 = null;
        }
        InterfaceC1103330ei0 interfaceC1103330ei0 = (InterfaceC1103330ei0) obj2;
        if (interfaceC1103330ei0 != null) {
            str = (String) interfaceC1103330ei0.getValue();
        } else {
            str = null;
        }
        sb2.append(str);
        sb2.append(", taskRefer=");
        sb2.append(str2);
        c832390WeI2.log(StringBuilderCache.release(sb2), null);
        boolean zAreEqual = Intrinsics.areEqual(str2, "video_hall");
        LVTVideoTaskDelegate lVTVideoTaskDelegate2 = (LVTVideoTaskDelegate) aObjectS163S0100000_25.l0;
        CoroutineScope coroutineScope2 = lVTVideoTaskDelegate2.e;
        if (coroutineScope2 == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(coroutineScope2, null, null, new LVTVideoTaskDelegate$lynxReferDataObserver$1$2(zAreEqual, lVTVideoTaskDelegate2, null), 3, null);
    }

    public static final void onChanged$32(AObjectS163S0100000_25 aObjectS163S0100000_25, Object obj) {
        String str;
        String str2;
        View view;
        C1107600eot c1107600eot;
        C0CZE c0czeLIZJ;
        C1104270ejW c1104270ejW = (C1104270ejW) obj;
        C1107300eoP c1107300eoP = (C1107300eoP) aObjectS163S0100000_25.l0;
        CopyOnWriteArraySet<String> copyOnWriteArraySet = c1107300eoP.LIZIZ;
        if (copyOnWriteArraySet == null) {
            c1107300eoP.LIZIZ = new CopyOnWriteArraySet<>();
            CampaignLogger.INSTANCE.i("CoinPendantStateManager", "init the set, ignore the first video");
            return;
        }
        if (c1104270ejW != null) {
            str = c1104270ejW.LIZ;
        } else {
            str = null;
        }
        if (copyOnWriteArraySet.contains(str)) {
            return;
        }
        if (c1104270ejW != null) {
            str2 = c1104270ejW.LIZ;
        } else {
            str2 = null;
        }
        copyOnWriteArraySet.add(str2);
        int size = copyOnWriteArraySet.size();
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("has skid ");
        sb.append(size);
        sb.append(" videos");
        campaignLogger.i("CoinPendantStateManager", StringBuilderCache.release(sb));
        C1039703vE.LIZ.getClass();
        Object obj2 = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(C0UKK.class));
        if (obj2 == null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("inject not found: ");
            sb2.append(Reflection.getOrCreateKotlinClass(C0UKK.class).getQualifiedName());
            campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb2));
        }
        if (!(obj2 instanceof C0UKK)) {
            obj2 = null;
        }
        InterfaceC1103330ei0 interfaceC1103330ei0 = (InterfaceC1103330ei0) obj2;
        if (interfaceC1103330ei0 != null && (c1107600eot = (C1107600eot) interfaceC1103330ei0.getValue()) != null && (c0czeLIZJ = c1107600eot.LIZJ()) != null && c0czeLIZJ.LIZ()) {
            return;
        }
        InterfaceC1107500eoj interfaceC1107500eojInvoke = c1107300eoP.LIZ.invoke();
        if (interfaceC1107500eojInvoke != null && interfaceC1107500eojInvoke.getCurrentViewState() == 0) {
            return;
        }
        Object objInvoke = c1107300eoP.LIZ.invoke();
        if ((objInvoke instanceof View) && (view = (View) objInvoke) != null && view.getVisibility() == 0) {
            return;
        }
        campaignLogger.d("CoinPendantStateManager", "current state is not expanded or the view is not visible, return");
    }

    public static final void onChanged$4(AObjectS163S0100000_25 aObjectS163S0100000_25, Object obj) {
        Integer num = (Integer) obj;
        C1109170erQ c1109170erQ = (C1109170erQ) aObjectS163S0100000_25.l0;
        c1109170erQ.g = num;
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        String str = c1109170erQ.j;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("call in scroll manager, current position is: ");
        sb.append(((C1109170erQ) aObjectS163S0100000_25.l0).g);
        campaignLogger.i(str, StringBuilderCache.release(sb));
        if (((C1109170erQ) aObjectS163S0100000_25.l0).LJIILJJIL()) {
            if (((C1109170erQ) aObjectS163S0100000_25.l0).LJI()) {
                ((C1109170erQ) aObjectS163S0100000_25.l0).LJIILIIL(new C1025390cgI("friend_moment"));
            } else {
                ((C1109170erQ) aObjectS163S0100000_25.l0).LJIILL();
            }
        } else {
            C1109170erQ c1109170erQ2 = (C1109170erQ) aObjectS163S0100000_25.l0;
            c1109170erQ2.getClass();
            c1109170erQ2.LJIILIIL(new C1025390cgI("others"));
        }
        Iterator<InterfaceC1109190erS> it = ((C1109170erQ) aObjectS163S0100000_25.l0).i.iterator();
        while (it.hasNext()) {
            InterfaceC1109190erS next = it.next();
            Intrinsics.checkNotNull(num);
            num.intValue();
            next.LIZJ();
        }
    }

    public static final void onChanged$5(AObjectS163S0100000_25 aObjectS163S0100000_25, Object obj) {
        Object objSl1;
        Integer num = (Integer) obj;
        AbstractC21647719h2 abstractC21647719h2 = ((C1109170erQ) aObjectS163S0100000_25.l0).d;
        if (abstractC21647719h2 != null && (objSl1 = abstractC21647719h2.Sl1(false)) != null) {
            C1109170erQ c1109170erQ = (C1109170erQ) aObjectS163S0100000_25.l0;
            if (objSl1 instanceof InterfaceC1109200erT) {
                CampaignLogger.INSTANCE.d(c1109170erQ.j, "feed recommend container and IFragmentProperty selected");
                c1109170erQ.h = "FeedRecommendFragment";
                c1109170erQ.LJIILLIIL(null);
            } else {
                CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                String str = c1109170erQ.j;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("call in scroll manager top page selected, current fragment is: ");
                sb.append(objSl1);
                campaignLogger.i(str, StringBuilderCache.release(sb));
                if (objSl1 instanceof InterfaceC994480bsR) {
                    InterfaceC994480bsR interfaceC994480bsR = (InterfaceC994480bsR) objSl1;
                    c1109170erQ.h = interfaceC994480bsR.f1();
                    c1109170erQ.LJIILLIIL(interfaceC994480bsR);
                } else {
                    c1109170erQ.h = "";
                    c1109170erQ.LJIILIIL(new C1025390cgI("others"));
                }
            }
        }
        Iterator<InterfaceC1109190erS> it = ((C1109170erQ) aObjectS163S0100000_25.l0).i.iterator();
        while (it.hasNext()) {
            InterfaceC1109190erS next = it.next();
            Intrinsics.checkNotNull(num);
            num.intValue();
            next.LIZIZ();
        }
    }

    public static final void onChanged$0(AObjectS163S0100000_25 aObjectS163S0100000_25, Object obj) {
        int iIntValue;
        int size;
        Integer num;
        long j;
        Long l = (Long) obj;
        CutSameMaterialViewModel cutSameMaterialViewModelVV = ((CutSameMaterialFragment) aObjectS163S0100000_25.l0).vV();
        Intrinsics.checkNotNull(l);
        long jLongValue = l.longValue();
        RecyclerView materialList = (RecyclerView) ((CutSameMaterialFragment) aObjectS163S0100000_25.l0)._$_findCachedViewById(R.id.ql3);
        cutSameMaterialViewModelVV.getClass();
        Intrinsics.checkNotNullParameter(materialList, "materialList");
        VideoListAdapter videoListAdapter = cutSameMaterialViewModelVV.n;
        if (videoListAdapter != null) {
            HashSet hashSet = new HashSet(videoListAdapter.d);
            videoListAdapter.d.clear();
            Iterator it = ((ArrayList) videoListAdapter.c).iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                MediaItem mediaItem = (MediaItem) next;
                if (i2 < ((ArrayList) videoListAdapter.c).size()) {
                    j = ((MediaItem) ((ArrayList) videoListAdapter.c).get(i2)).b - mediaItem.b;
                } else {
                    j = mediaItem.k;
                }
                long j2 = mediaItem.b;
                if (jLongValue < j2) {
                    break;
                }
                if (jLongValue < j2 + j) {
                    videoListAdapter.d.add(Integer.valueOf(i));
                    break;
                }
                i = i2;
            }
            Set mutableSet = CollectionsKt___CollectionsKt.toMutableSet(hashSet);
            mutableSet.removeAll(videoListAdapter.d);
            Set mutableSet2 = CollectionsKt___CollectionsKt.toMutableSet(videoListAdapter.d);
            mutableSet2.removeAll(hashSet);
            mutableSet.addAll(mutableSet2);
            if (!mutableSet.isEmpty()) {
                Integer num2 = (Integer) CollectionsKt___CollectionsKt.minOrNull((Iterable) mutableSet);
                if (num2 != null) {
                    iIntValue = num2.intValue();
                } else {
                    iIntValue = 0;
                }
                Integer num3 = (Integer) CollectionsKt___CollectionsKt.maxOrNull((Iterable) mutableSet);
                if (num3 != null) {
                    size = num3.intValue();
                } else {
                    size = ((ArrayList) videoListAdapter.c).size() - 1;
                }
                videoListAdapter.notifyItemRangeChanged(iIntValue, (size - iIntValue) + 1, 0);
                Set<Integer> set = videoListAdapter.d;
                if (set != null && (num = (Integer) CollectionsKt___CollectionsKt.maxOrNull((Iterable) set)) != null) {
                    int iIntValue2 = num.intValue();
                    if (!materialList.isPressed() && materialList.getScrollState() != 1 && materialList.getScrollState() != 2) {
                        VideoListAdapter videoListAdapter2 = cutSameMaterialViewModelVV.n;
                        Intrinsics.checkNotNull(videoListAdapter2);
                        materialList.smoothScrollToPosition(Math.min(videoListAdapter2.getItemCount(), iIntValue2));
                        VideoListAdapter videoListAdapter3 = cutSameMaterialViewModelVV.n;
                        if (videoListAdapter3 != null) {
                            Intrinsics.checkNotNull(videoListAdapter3);
                            videoListAdapter3.notifyItemChanged(Math.min(videoListAdapter3.getItemCount(), iIntValue2));
                        }
                    }
                }
            }
        }
    }

    public static final void onChanged$15(AObjectS163S0100000_25 aObjectS163S0100000_25, Object obj) {
        String str;
        String strLIZ;
        FollowStatus followStatus = (FollowStatus) obj;
        if (followStatus.isFollowSuccess() && !((AbsFollowTask) aObjectS163S0100000_25.l0).d) {
            String userId = followStatus.getUserId();
            int i = 0;
            if (userId != null && !StringsKt__StringsKt.isBlank(userId)) {
                if (followStatus.getFollowStatus() == 0) {
                    AbsFollowTask absFollowTask = (AbsFollowTask) aObjectS163S0100000_25.l0;
                    String string = absFollowTask.LJII().getString("to_un_follow_state_uids", "");
                    Intrinsics.checkNotNull(string);
                    if (!StringsKt__StringsKt.contains$default((CharSequence) string, (CharSequence) userId, false, 2, (Object) null)) {
                        Keva kevaLJII = absFollowTask.LJII();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(string);
                        sb.append(userId);
                        sb.append(',');
                        kevaLJII.storeString("to_un_follow_state_uids", StringBuilderCache.release(sb));
                        return;
                    }
                    return;
                }
                if (!ABManager.getInstance().getBooleanValue(true, "social_campaign_debug", 31744, false)) {
                    String string2 = ((AbsFollowTask) aObjectS163S0100000_25.l0).LJII().getString("to_un_follow_state_uids", "");
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    if (StringsKt__StringsKt.contains$default((CharSequence) string2, (CharSequence) userId, false, 2, (Object) null)) {
                        String str2 = ((AbsFollowTask) aObjectS163S0100000_25.l0).a.LIZIZ;
                        if (Intrinsics.areEqual(str2, "scan_follow")) {
                            C1105800elz c1105800elzLIZLLL = SocialCampaignSettings.LIZ().LIZLLL();
                            if (c1105800elzLIZLLL == null || (strLIZ = c1105800elzLIZLLL.LIZIZ()) == null) {
                                strLIZ = "扫一扫，加新朋友吧";
                            }
                        } else if (Intrinsics.areEqual(str2, "f2f_activity_follow")) {
                            strLIZ = SocialCampaignSettings.LIZIZ();
                        } else {
                            C1105810em0 c1105810em0LIZIZ = SocialCampaignSettings.LIZ().LIZIZ();
                            if (c1105810em0LIZIZ == null || (strLIZ = c1105810em0LIZIZ.LIZ()) == null) {
                                strLIZ = "重复关注朋友不能完成任务哦";
                            }
                        }
                        AbsSocialCampaignTask.Companion.LIZLLL(strLIZ);
                        return;
                    }
                }
                if (!((AbsFollowTask) aObjectS163S0100000_25.l0).LJI(userId)) {
                    C1105550ela.LIZ("AbsFollowTask.registerFollowStatusChanged: follow wrong user!");
                    return;
                }
                if (followStatus.getFollowStatus() == 4) {
                    i = 1;
                }
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                SocialCampaignManager socialCampaignManager = SocialCampaignManager.LIZ;
                String topic = ((AbsFollowTask) aObjectS163S0100000_25.l0).a.LIZIZ;
                Intrinsics.checkNotNullParameter(topic, "topic");
                eventMapBuilderNewBuilder.appendParam("enter_from", (String) ((LinkedHashMap) SocialCampaignManager.LIZJ).get(topic));
                eventMapBuilderNewBuilder.appendParam("task_name", ((AbsFollowTask) aObjectS163S0100000_25.l0).a.LIZIZ);
                eventMapBuilderNewBuilder.appendParam("uid", userId);
                eventMapBuilderNewBuilder.appendParam("is_private", i);
                if (followStatus.getFollowStatus() == 2) {
                    str = "mutual";
                } else {
                    str = "single";
                }
                eventMapBuilderNewBuilder.appendParam("follow_type", str);
                AbsFollowTask absFollowTask2 = (AbsFollowTask) aObjectS163S0100000_25.l0;
                Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
                absFollowTask2.LJ(eventMapBuilderNewBuilder);
                eventMapBuilderNewBuilder.appendParam("params_for_activity", "ug_activity");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("sf_task_follow", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.promotion.campaign.task.AbsFollowTask", "com.ss.android.ugc.aweme.promotion.campaign.task.AbsFollowTask$initObserver$1", "onChanged", "(Lcom/ss/android/ugc/aweme/profile/model/FollowStatus;)V", "0");
                AbsFollowTask absFollowTask3 = (AbsFollowTask) aObjectS163S0100000_25.l0;
                C1105660ell c1105660ell = new C1105660ell();
                C1105700elp c1105700elp = absFollowTask3.a;
                c1105660ell.LIZ = c1105700elp.LIZ;
                c1105660ell.LIZIZ = c1105700elp.LIZIZ;
                c1105660ell.LIZJ = c1105700elp.LIZJ;
                c1105660ell.LIZLLL = userId;
                c1105660ell.LJ = i;
                absFollowTask3.LJFF(c1105660ell);
                AbsSocialCampaignTask.Companion.LIZ(c1105660ell.LIZ(), new ALambdaS856S0100000_25((AbsFollowTask) aObjectS163S0100000_25.l0, 287), AFLambdaS438S0000000_25.get$arr$(12), ((AbsFollowTask) aObjectS163S0100000_25.l0).LJIIIIZZ(), true);
            }
        }
    }

    public static final void onChanged$3(AObjectS163S0100000_25 aObjectS163S0100000_25, Object obj) {
        C1148720ftD c1148720ftD = (C1148720ftD) obj;
        final C1148690ftA c1148690ftA = (C1148690ftA) aObjectS163S0100000_25.l0;
        c1148690ftA.getClass();
        if (c1148720ftD != null) {
            if (c1148720ftD.LIZ) {
                Animator animator = c1148690ftA.d;
                IImageModel iImageModel = null;
                if (animator != null && animator.isRunning()) {
                    animator.removeAllListeners();
                    animator.cancel();
                }
                ImageLoader.LJFF((HSImageView) c1148690ftA.LIZLLL(R.id.j0m), c1148720ftD.LIZLLL);
                ((TextView) c1148690ftA.LIZLLL(R.id.jzg)).setText(String.valueOf(c1148720ftD.LJFF));
                ImageView imageView = (ImageView) c1148690ftA.LIZLLL(R.id.d3u);
                DiamondConfig diamondConfig = c1148720ftD.LJ;
                if (diamondConfig != null) {
                    iImageModel = diamondConfig.LIZ;
                }
                ImageUtil.LJ(imageView, iImageModel, 0);
                c1148690ftA.setTranslationX(c1148690ftA.getWidth());
                View viewLIZLLL = c1148690ftA.LIZLLL(R.id.d_q_res_0x7f0a2034);
                if (viewLIZLLL != null) {
                    viewLIZLLL.setVisibility(0);
                }
                if (TextUtils.isEmpty(c1148720ftD.LIZJ)) {
                    ImageView imageView2 = (ImageView) c1148690ftA.LIZLLL(R.id.d_n_res_0x7f0a2031);
                    if (imageView2 != null) {
                        imageView2.setVisibility(8);
                    }
                } else {
                    DraweeView draweeView = (DraweeView) c1148690ftA.LIZLLL(R.id.d_n_res_0x7f0a2031);
                    if (draweeView != null) {
                        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(Uri.parse(c1148720ftD.LIZJ));
                        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
                        draweeView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
                    }
                    ImageView imageView3 = (ImageView) c1148690ftA.LIZLLL(R.id.d_n_res_0x7f0a2031);
                    if (imageView3 != null) {
                        imageView3.setVisibility(0);
                    }
                }
                ImageLoader.LJIIJ((HSImageView) c1148690ftA.LIZLLL(R.id.d_o_res_0x7f0a2032), c1148720ftD.LIZIZ);
                TimonTransmit.android_view_View_postDelayed(c1148690ftA, new Runnable() { // from class: X.0fe5
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1148690ftA c1148690ftA2 = c1148690ftA;
                        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(c1148690ftA2, "translationX", c1148690ftA2.getWidth(), 0.0f);
                        c1148690ftA2.d = objectAnimatorOfFloat;
                        if (objectAnimatorOfFloat != null) {
                            objectAnimatorOfFloat.setDuration(200L);
                            objectAnimatorOfFloat.setInterpolator(new PathInterpolator(0.4f, 0.8f, 0.74f, 1.0f));
                            objectAnimatorOfFloat.start();
                        }
                        Disposable disposable = c1148690ftA2.e;
                        if (disposable != null) {
                            disposable.dispose();
                        }
                        c1148690ftA2.e = Observable.timer(5000L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(c1148690ftA2, 6), 2), new AConsumerS112S0100000_25((Function1) AFLambdaS383S0000000_25.get$arr$(118), 2));
                        c1148690ftA2.g = System.currentTimeMillis();
                        c1148690ftA2.h = true;
                    }
                }, 100L);
                HashMap map = new HashMap();
                map.put("gift_id", String.valueOf(c1148720ftD.LJI));
                map.put("gift_price", String.valueOf(c1148720ftD.LJFF));
                C1148580fsz c1148580fsz = new C1148580fsz();
                new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
                C20936016pX c20936016pX = new C20936016pX();
                c20936016pX.LIZIZ(LogCommon.ROOM);
                c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
                ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
                RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
                ScopeManager.LIZ.getClass();
                Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
                if (objLJFF != null) {
                    ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("gift_guide_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
            }
            c1148690ftA.LJ("unmatched");
        }
    }
}
