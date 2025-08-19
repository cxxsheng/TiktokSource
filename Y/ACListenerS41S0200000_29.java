package Y;

import X.AbstractC2192671Akw;
import X.AbstractC2194381Anh;
import X.C0GDR;
import X.C0LKR;
import X.C0QY6;
import X.C0S3X;
import X.C0T36;
import X.C0XNL;
import X.C1081320e8V;
import X.C1086980eHd;
import X.C1354650lFM;
import X.C1360650lP2;
import X.C1361910lR4;
import X.C1362010lRE;
import X.C1362020lRF;
import X.C1362030lRG;
import X.C1362040lRH;
import X.C1362100lRN;
import X.C1363400lTT;
import X.C1363680lTv;
import X.C1363710lTy;
import X.C1366600lYd;
import X.C1366640lYh;
import X.C1366810lYy;
import X.C1371290lgC;
import X.C1371350lgI;
import X.C1371380lgL;
import X.C1371430lgQ;
import X.C1371690lgq;
import X.C1372310lhq;
import X.C1373810lkG;
import X.C1374850llw;
import X.C1375450lmu;
import X.C1377430lq6;
import X.C1377470lqA;
import X.C1377570lqK;
import X.C1381760lx5;
import X.C1381780lx7;
import X.C1384590m1e;
import X.C1389190m94;
import X.C1389290m9E;
import X.C1398880mOh;
import X.C1406910mbe;
import X.C1432030nGA;
import X.C1432050nGC;
import X.C1471105ic;
import X.C1699020uCn;
import X.C1699660uDp;
import X.C16ET;
import X.C1773190w8Q;
import X.C1839570xrU;
import X.C1849460y7R;
import X.C19405810pJ;
import X.C1D2Z;
import X.C1DRD;
import X.C2032507qy;
import X.C21621719cq;
import X.C2189291AfU;
import X.C2193351Am2;
import X.C2194521Anv;
import X.C2194531Anw;
import X.C2253581D2j;
import X.C2253641D2p;
import X.C2260271DSc;
import X.C2277641Dyh;
import X.C2317371Fga;
import X.C679360Qe3;
import X.C739390Ssg;
import X.C817760Vvn;
import X.InterfaceC1360630lP0;
import X.InterfaceC1360980lPZ;
import X.InterfaceC1362000lRD;
import X.InterfaceC1363420lTV;
import X.InterfaceC1366660lYj;
import X.InterfaceC1370990lfi;
import X.InterfaceC1371310lgE;
import X.InterfaceC1372180lhd;
import X.InterfaceC1372250lhk;
import X.InterfaceC2166308Ty;
import X.InterfaceC2193541AmL;
import X.InterfaceC428000Gjb;
import Y.AContinuationS677S0100000_29;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.util.TypedValue;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.format.live.preview.background.FormatLivePreviewBgEditDialog;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.xr.widget.MayaAsyncImageView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.AbsOpenResultCallback;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.minigame.merge.miniapp.business.gamegift.FloatBallEvent;
import com.minigame.merge.miniapp.business.gamegift.FloatBallLayout;
import com.minigame.merge.miniapp.business.gamegift.FloatBallShowHelper;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.beauty.ComposerBeauty;
import com.ss.android.ugc.aweme.closefriends.moment3.utils.MomentDeleteUtils;
import com.ss.android.ugc.aweme.closefriends.notes.NotesDataCenter;
import com.ss.android.ugc.aweme.closefriends.notes.NotesInfo;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.custom.CustomPlayerViewModel;
import com.ss.android.ugc.aweme.custom.MDCustomActivity;
import com.ss.android.ugc.aweme.dsp.common.arch.page.Page;
import com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaCommonParams;
import com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil;
import com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaPlayParams;
import com.ss.android.ugc.aweme.dsp.luna.BaseGuideUseLunaNewStyleDialog;
import com.ss.android.ugc.aweme.dsp.luna.DirectlyGuideState;
import com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource;
import com.ss.android.ugc.aweme.dsp.playpage.singlepage.CommonSinglePlayerActivity;
import com.ss.android.ugc.aweme.editSticker.text.BaseTextStickerInputLayoutV3;
import com.ss.android.ugc.aweme.editSticker.text.view.ColorCircleView;
import com.ss.android.ugc.aweme.editSticker.text.view.ColorSelectLayout;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.face2face.bottomdialog.Face2FaceBottomDialogFragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MaskLayerOption;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.ContactSelectFragment;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.SearchHeadListViewV2;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.model.SearchAnimateType;
import com.ss.android.ugc.aweme.im.service.model.SearchParams;
import com.ss.android.ugc.aweme.im.service.service.IExternalConversationService;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.memories.component.bottom.MemoriesBottomUIScene;
import com.ss.android.ugc.aweme.memories.data.MemoriesDataCenter;
import com.ss.android.ugc.aweme.memories.utils.MemoriesPlayerMob;
import com.ss.android.ugc.aweme.minigame.merge.views.LiveWindowEvent;
import com.ss.android.ugc.aweme.minigame.merge.views.LiveWindowHelper;
import com.ss.android.ugc.aweme.minigame.merge.views.LiveWindowLayout;
import com.ss.android.ugc.aweme.miniluna.DspType;
import com.ss.android.ugc.aweme.miniluna.idl.media.TrackPlayable;
import com.ss.android.ugc.aweme.miniluna.playpage.base.MDLunaBasePlayerFragment;
import com.ss.android.ugc.aweme.mix.api.CompilationFlow;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.musicdsp.MDAweme;
import com.ss.android.ugc.aweme.musicdsp.MDMediaStruct;
import com.ss.android.ugc.aweme.player.player.PageContext;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.api.back.SearchBackData;
import com.ss.android.ugc.aweme.search.back.SearchBackServiceImpl;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesPublishService;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesService;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.Memento;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.MemoriesPublishSettingsKt;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.PlaceholderAweme;
import com.ss.android.ugc.aweme.share.ShareDependService;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.net.NetUtils;
import com.ss.android.ugc.aweme.shortvideo.payment.PaymentInfoSettingActivity;
import com.ss.android.ugc.aweme.shortvideo.payment.TrialTimeType;
import com.ss.android.ugc.aweme.shortvideo.payment.experiment.PaymentFreeEnable;
import com.ss.android.ugc.aweme.shortvideo.payment.experiment.PreviewTimeConfigStyle;
import com.ss.android.ugc.aweme.shortvideo.payment.model.AuthorSettingData;
import com.ss.android.ugc.aweme.shortvideo.payment.model.PaidVideoConfigSetting;
import com.ss.android.ugc.aweme.shortvideo.payment.model.PaymentSettingEnterParam;
import com.ss.android.ugc.aweme.shortvideo.payment.presenter.BottomBtnPresenter;
import com.ss.android.ugc.aweme.shortvideo.subtitle.UtteranceWithWords;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.tools.beauty.env.BeautyContext;
import com.ss.android.ugc.aweme.tools.infini.aienhance.panel.AiEnhancePanelScene;
import com.ss.android.ugc.aweme.tools.infini.aienhance.view.KSAdjustBar;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.config.ToolThemeVideoSupportTemplate;
import com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.NewInfiniSubtitleScene;
import com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.editor.SubtitleEditLayout;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.ugc.tools.view.style.StyleRecyclerView;
import com.ss.android.ugc.tools.view.widget.CukaieToast;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.aweme.creative.ChargeContentModel;
import com.vivo.push.BuildConfig;
import defpackage.MemoriesBottomUIModule;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS154S1100000_29;
import kotlin.jvm.internal.ALambdaS33S2100000_9;
import kotlin.jvm.internal.ALambdaS526S0200000_1;
import kotlin.jvm.internal.ALambdaS529S0200000_4;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.LongRange;
import t.TimonTransmit;

/* loaded from: classes24.dex */
public class ACListenerS41S0200000_29 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
            case 2:
                onClick$2(this, view);
                break;
            case 3:
                onClick$3(this, view);
                break;
            case 4:
                onClick$4(this, view);
                break;
            case 5:
                onClick$5(this, view);
                break;
            case 6:
                onClick$6(this, view);
                break;
            case 7:
                onClick$7(this, view);
                break;
            case 8:
                onClick$8(this, view);
                break;
            case 9:
                onClick$9(this, view);
                break;
            case 10:
                onClick$10(this, view);
                break;
            case 11:
                onClick$11(this, view);
                break;
            case 12:
                onClick$12(this, view);
                break;
            case 13:
                onClick$13(this, view);
                break;
            case 14:
                onClick$14(this, view);
                break;
            case 15:
                onClick$15(this, view);
                break;
            case 16:
                onClick$16(this, view);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                onClick$17(this, view);
                break;
            case 18:
                onClick$18(this, view);
                break;
            case 19:
                onClick$19(this, view);
                break;
            case 20:
                onClick$20(this, view);
                break;
            case 21:
                onClick$21(this, view);
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                onClick$22(this, view);
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                onClick$23(this, view);
                break;
            case 24:
                onClick$24(this, view);
                break;
            case MotionEventCompat.AXIS_TILT /* 25 */:
                onClick$25(this, view);
                break;
            case 26:
                onClick$26(this, view);
                break;
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                onClick$27(this, view);
                break;
            case 28:
                onClick$28(this, view);
                break;
            case 29:
                onClick$29(this, view);
                break;
            case 30:
                onClick$30(this, view);
                break;
            case 31:
                onClick$31(this, view);
                break;
            case 32:
                onClick$32(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                onClick$33(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                onClick$34(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                onClick$35(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                onClick$36(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                onClick$37(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS41S0200000_29 aCListenerS41S0200000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS41S0200000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS41S0200000_29.class.getName());
            LIZ$0(aCListenerS41S0200000_29, view);
        }
    }

    public static final void onClick$1(ACListenerS41S0200000_29 aCListenerS41S0200000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS41S0200000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS41S0200000_29.class.getName());
            LIZ$1(aCListenerS41S0200000_29, view);
        }
    }

    public static final void onClick$10(ACListenerS41S0200000_29 aCListenerS41S0200000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$10(aCListenerS41S0200000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS41S0200000_29.class.getName());
            LIZ$10(aCListenerS41S0200000_29, view);
        }
    }

    public static final void onClick$14(ACListenerS41S0200000_29 aCListenerS41S0200000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$11(aCListenerS41S0200000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS41S0200000_29.class.getName());
            LIZ$11(aCListenerS41S0200000_29, view);
        }
    }

    public static final void onClick$15(ACListenerS41S0200000_29 aCListenerS41S0200000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$12(aCListenerS41S0200000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS41S0200000_29.class.getName());
            LIZ$12(aCListenerS41S0200000_29, view);
        }
    }

    public static final void onClick$17(ACListenerS41S0200000_29 aCListenerS41S0200000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$13(aCListenerS41S0200000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS41S0200000_29.class.getName());
            LIZ$13(aCListenerS41S0200000_29, view);
        }
    }

    public static final void onClick$18(ACListenerS41S0200000_29 aCListenerS41S0200000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$14(aCListenerS41S0200000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS41S0200000_29.class.getName());
            LIZ$14(aCListenerS41S0200000_29, view);
        }
    }

    public static final void onClick$19(ACListenerS41S0200000_29 aCListenerS41S0200000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$15(aCListenerS41S0200000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS41S0200000_29.class.getName());
            LIZ$15(aCListenerS41S0200000_29, view);
        }
    }

    public static final void onClick$2(ACListenerS41S0200000_29 aCListenerS41S0200000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS41S0200000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS41S0200000_29.class.getName());
            LIZ$2(aCListenerS41S0200000_29, view);
        }
    }

    public static final void onClick$20(ACListenerS41S0200000_29 aCListenerS41S0200000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$16(aCListenerS41S0200000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS41S0200000_29.class.getName());
            LIZ$16(aCListenerS41S0200000_29, view);
        }
    }

    public static final void onClick$21(ACListenerS41S0200000_29 aCListenerS41S0200000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$17(aCListenerS41S0200000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS41S0200000_29.class.getName());
            LIZ$17(aCListenerS41S0200000_29, view);
        }
    }

    public static final void onClick$22(ACListenerS41S0200000_29 aCListenerS41S0200000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$18(aCListenerS41S0200000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS41S0200000_29.class.getName());
            LIZ$18(aCListenerS41S0200000_29, view);
        }
    }

    public static final void onClick$23(ACListenerS41S0200000_29 aCListenerS41S0200000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$19(aCListenerS41S0200000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS41S0200000_29.class.getName());
            LIZ$19(aCListenerS41S0200000_29, view);
        }
    }

    public static final void onClick$24(ACListenerS41S0200000_29 aCListenerS41S0200000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$20(aCListenerS41S0200000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS41S0200000_29.class.getName());
            LIZ$20(aCListenerS41S0200000_29, view);
        }
    }

    public static final void onClick$25(ACListenerS41S0200000_29 aCListenerS41S0200000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$21(aCListenerS41S0200000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS41S0200000_29.class.getName());
            LIZ$21(aCListenerS41S0200000_29, view);
        }
    }

    public static final void onClick$26(ACListenerS41S0200000_29 aCListenerS41S0200000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$22(aCListenerS41S0200000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS41S0200000_29.class.getName());
            LIZ$22(aCListenerS41S0200000_29, view);
        }
    }

    public static final void onClick$27(ACListenerS41S0200000_29 aCListenerS41S0200000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$23(aCListenerS41S0200000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS41S0200000_29.class.getName());
            LIZ$23(aCListenerS41S0200000_29, view);
        }
    }

    public static final void onClick$28(ACListenerS41S0200000_29 aCListenerS41S0200000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$24(aCListenerS41S0200000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS41S0200000_29.class.getName());
            LIZ$24(aCListenerS41S0200000_29, view);
        }
    }

    public static final void onClick$29(ACListenerS41S0200000_29 aCListenerS41S0200000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$25(aCListenerS41S0200000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS41S0200000_29.class.getName());
            LIZ$25(aCListenerS41S0200000_29, view);
        }
    }

    public static final void onClick$3(ACListenerS41S0200000_29 aCListenerS41S0200000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS41S0200000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS41S0200000_29.class.getName());
            LIZ$3(aCListenerS41S0200000_29, view);
        }
    }

    public static final void onClick$30(ACListenerS41S0200000_29 aCListenerS41S0200000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$26(aCListenerS41S0200000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS41S0200000_29.class.getName());
            LIZ$26(aCListenerS41S0200000_29, view);
        }
    }

    public static final void onClick$31(ACListenerS41S0200000_29 aCListenerS41S0200000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$27(aCListenerS41S0200000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS41S0200000_29.class.getName());
            LIZ$27(aCListenerS41S0200000_29, view);
        }
    }

    public static final void onClick$32(ACListenerS41S0200000_29 aCListenerS41S0200000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$28(aCListenerS41S0200000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS41S0200000_29.class.getName());
            LIZ$28(aCListenerS41S0200000_29, view);
        }
    }

    public static final void onClick$33(ACListenerS41S0200000_29 aCListenerS41S0200000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$29(aCListenerS41S0200000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS41S0200000_29.class.getName());
            LIZ$29(aCListenerS41S0200000_29, view);
        }
    }

    public static final void onClick$34(ACListenerS41S0200000_29 aCListenerS41S0200000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$30(aCListenerS41S0200000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS41S0200000_29.class.getName());
            LIZ$30(aCListenerS41S0200000_29, view);
        }
    }

    public static final void onClick$35(ACListenerS41S0200000_29 aCListenerS41S0200000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$31(aCListenerS41S0200000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS41S0200000_29.class.getName());
            LIZ$31(aCListenerS41S0200000_29, view);
        }
    }

    public static final void onClick$36(ACListenerS41S0200000_29 aCListenerS41S0200000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$32(aCListenerS41S0200000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS41S0200000_29.class.getName());
            LIZ$32(aCListenerS41S0200000_29, view);
        }
    }

    public static final void onClick$4(ACListenerS41S0200000_29 aCListenerS41S0200000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS41S0200000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS41S0200000_29.class.getName());
            LIZ$4(aCListenerS41S0200000_29, view);
        }
    }

    public static final void onClick$5(ACListenerS41S0200000_29 aCListenerS41S0200000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS41S0200000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS41S0200000_29.class.getName());
            LIZ$5(aCListenerS41S0200000_29, view);
        }
    }

    public static final void onClick$6(ACListenerS41S0200000_29 aCListenerS41S0200000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS41S0200000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS41S0200000_29.class.getName());
            LIZ$6(aCListenerS41S0200000_29, view);
        }
    }

    public static final void onClick$7(ACListenerS41S0200000_29 aCListenerS41S0200000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS41S0200000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS41S0200000_29.class.getName());
            LIZ$7(aCListenerS41S0200000_29, view);
        }
    }

    public static final void onClick$8(ACListenerS41S0200000_29 aCListenerS41S0200000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$8(aCListenerS41S0200000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS41S0200000_29.class.getName());
            LIZ$8(aCListenerS41S0200000_29, view);
        }
    }

    public static final void onClick$9(ACListenerS41S0200000_29 aCListenerS41S0200000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$9(aCListenerS41S0200000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS41S0200000_29.class.getName());
            LIZ$9(aCListenerS41S0200000_29, view);
        }
    }

    public static final void onClick$11(ACListenerS41S0200000_29 aCListenerS41S0200000_29, View view) {
        ColorSelectLayout colorSelectLayout = (ColorSelectLayout) aCListenerS41S0200000_29.l0;
        ColorCircleView colorCircleView = (ColorCircleView) aCListenerS41S0200000_29.l1;
        colorSelectLayout.LIZIZ();
        colorSelectLayout.LIZJ(view, false);
        ((ColorCircleView) view).g = true;
        view.setSelected(true);
        InterfaceC1372180lhd interfaceC1372180lhd = colorSelectLayout.f;
        if (interfaceC1372180lhd != null) {
            interfaceC1372180lhd.LIZ(((Integer) view.getTag()).intValue());
        }
        colorSelectLayout.i.LIZ(colorCircleView);
    }

    public static final void onClick$12(ACListenerS41S0200000_29 aCListenerS41S0200000_29, View view) {
        ColorSelectLayout colorSelectLayout = (ColorSelectLayout) aCListenerS41S0200000_29.l0;
        ColorCircleView colorCircleView = (ColorCircleView) aCListenerS41S0200000_29.l1;
        colorSelectLayout.LIZIZ();
        colorSelectLayout.LIZJ(view, false);
        ((ColorCircleView) view).g = true;
        view.setSelected(true);
        InterfaceC1372180lhd interfaceC1372180lhd = colorSelectLayout.f;
        if (interfaceC1372180lhd != null) {
            interfaceC1372180lhd.LIZ(((Integer) view.getTag()).intValue());
        }
        colorSelectLayout.i.LIZ(colorCircleView);
    }

    public static final void onClick$16(ACListenerS41S0200000_29 aCListenerS41S0200000_29, View view) {
        C19405810pJ c19405810pJ = (C19405810pJ) aCListenerS41S0200000_29.l0;
        User user = (User) aCListenerS41S0200000_29.l1;
        c19405810pJ.getClass();
        IExternalConversationService conversationService = IMProxy.get().getConversationService();
        Context context = c19405810pJ.itemView.getContext();
        C0LKR c0lkr = new C0LKR(ChatRoomEnterType.TypeFriend.getIntValue());
        c0lkr.LIZIZ = user.getUid();
        c0lkr.LJI = c19405810pJ.r;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("previous_page", c19405810pJ.q);
        c0lkr.LIZIZ(eventMapBuilderNewBuilder.builder());
        conversationService.LJIILL(context, c0lkr.LIZ(), null);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$0(Y.ACListenerS41S0200000_29 r5, android.view.View r6) {
        /*
            java.lang.Object r0 = r5.l0
            android.view.View r0 = (android.view.View) r0
            boolean r0 = com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils.isDoubleClick(r0)
            r4 = 0
            if (r0 != 0) goto Lb4
            java.lang.Object r0 = r5.l1
            MemoriesBottomUIModule r0 = (defpackage.MemoriesBottomUIModule) r0
            kotlin.Lazy r0 = r0.b
            java.lang.Object r0 = r0.getValue()
            X.0tB6 r0 = (X.InterfaceC1659530tB6) r0
            com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext r0 = r0.feedDataContext()
            com.ss.android.ugc.aweme.feed.model.Aweme r2 = r0.getCurrentItem()
            java.lang.Object r0 = r5.l1
            MemoriesBottomUIModule r0 = (defpackage.MemoriesBottomUIModule) r0
            kotlin.Lazy r0 = r0.b
            java.lang.Object r1 = r0.getValue()
            X.0tB6 r1 = (X.InterfaceC1659530tB6) r1
            if (r2 == 0) goto L44
            java.lang.String r0 = r2.getAid()
        L31:
            com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder r3 = r1.getViewHolderByAwemeId(r0)
            if (r3 == 0) goto L89
            boolean r0 = r2 instanceof com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LocalThemeVideoMemoryAweme
            if (r0 == 0) goto L46
            android.app.Application r1 = X.C2317371Fga.LIZ
            r0 = 2131856152(0x7f118b18, float:1.9346028E38)
            com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory.LIZIZ(r0, r1)
            goto Lb4
        L44:
            r0 = r4
            goto L31
        L46:
            boolean r0 = r2 instanceof com.ss.android.ugc.aweme.services.social.memories.sharememories.model.PlaceholderAweme
            if (r0 == 0) goto L5e
            r0 = r2
            com.ss.android.ugc.aweme.services.social.memories.sharememories.model.PlaceholderAweme r0 = (com.ss.android.ugc.aweme.services.social.memories.sharememories.model.PlaceholderAweme) r0
            com.ss.android.ugc.aweme.services.social.memories.sharememories.model.PlaceholderAweme$StatusType r1 = r0.getType()
            com.ss.android.ugc.aweme.services.social.memories.sharememories.model.PlaceholderAweme$StatusType r0 = com.ss.android.ugc.aweme.services.social.memories.sharememories.model.PlaceholderAweme.StatusType.REQUEST_PERMISSION
            if (r1 != r0) goto L5e
            android.app.Application r1 = X.C2317371Fga.LIZ
            r0 = 2131845881(0x7f1162f9, float:1.9325195E38)
            com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory.LIZIZ(r0, r1)
            goto Lb4
        L5e:
            java.lang.Object r0 = r5.l1
            MemoriesBottomUIModule r0 = (defpackage.MemoriesBottomUIModule) r0
            r0.getClass()
            if (r2 == 0) goto L89
            boolean r0 = r2 instanceof com.ss.android.ugc.aweme.services.social.memories.sharememories.model.PlaceholderAweme
            if (r0 != 0) goto L89
            boolean r0 = com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy()
            if (r0 == 0) goto L89
            boolean r0 = X.C21621719cq.LJIILL(r2)
            if (r0 != 0) goto L92
            boolean r0 = r2.isPaidLiveVideo()
            if (r0 != 0) goto L89
            boolean r0 = r2.isCanPlay()
            if (r0 != 0) goto L92
            boolean r0 = r2.isCollected()
            if (r0 != 0) goto L92
        L89:
            android.app.Application r1 = X.C2317371Fga.LIZ
            r0 = 2131827758(0x7f111c2e, float:1.9288438E38)
            com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory.LIZIZ(r0, r1)
            goto Lb4
        L92:
            X.0t0p r2 = new X.0t0p
            r2.<init>()
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r3.getVideoItemParams()
            java.lang.String r0 = r0.LJJIZ()
            r2.LIZ(r0)
            java.lang.String r0 = "click_share_button"
            r2.LIZIZ = r0
            X.0t0o r1 = new X.0t0o
            r1.<init>(r2)
            com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM r0 = r3.getFeedVM()
            com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData<X.0t0o> r0 = r0.F5
            r0.postValue(r1)
        Lb4:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> Lfe
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> Lfe
            if (r0 == 0) goto Lfe
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> Lfe
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> Lfe
            if (r0 == 0) goto Lfe
            java.lang.String r3 = defpackage.v2.LIZ()     // Catch: java.lang.Exception -> Lfe
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Exception -> Lfe
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> Lfe
            r2.append(r0)     // Catch: java.lang.Exception -> Lfe
            java.lang.String r0 = ",2,"
            r2.append(r0)     // Catch: java.lang.Exception -> Lfe
            java.lang.String r0 = r5.toString()     // Catch: java.lang.Exception -> Lfe
            r2.append(r0)     // Catch: java.lang.Exception -> Lfe
            r1 = 44
            r2.append(r1)     // Catch: java.lang.Exception -> Lfe
            if (r6 == 0) goto Lec
            java.lang.Class r0 = r6.getClass()     // Catch: java.lang.Exception -> Lfe
            java.lang.String r4 = r0.getSimpleName()     // Catch: java.lang.Exception -> Lfe
        Lec:
            r2.append(r4)     // Catch: java.lang.Exception -> Lfe
            r2.append(r1)     // Catch: java.lang.Exception -> Lfe
            r2.append(r3)     // Catch: java.lang.Exception -> Lfe
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r2)     // Catch: java.lang.Exception -> Lfe
            X.0PsT<java.lang.String> r0 = X.C0XNL.LIZJ     // Catch: java.lang.Exception -> Lfe
            r0.LIZ(r1)     // Catch: java.lang.Exception -> Lfe
        Lfe:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS41S0200000_29.LIZ$0(Y.ACListenerS41S0200000_29, android.view.View):void");
    }

    public static void LIZ$10(ACListenerS41S0200000_29 aCListenerS41S0200000_29, View view) {
        String simpleName;
        ((BaseTextStickerInputLayoutV3) aCListenerS41S0200000_29.l0).LJIJ();
        C1360650lP2 c1360650lP2 = (C1360650lP2) aCListenerS41S0200000_29.l1;
        int i = c1360650lP2.LIZIZ;
        if (i == 2) {
            c1360650lP2.LIZIZ = 1;
        } else if (i == 1) {
            c1360650lP2.LIZIZ = 3;
        } else if (i == 3) {
            c1360650lP2.LIZIZ = 2;
        }
        c1360650lP2.LIZIZ();
        ((C1360650lP2) aCListenerS41S0200000_29.l1).LIZJ();
        InterfaceC1360630lP0 interfaceC1360630lP0 = ((C1360650lP2) aCListenerS41S0200000_29.l1).LIZJ;
        if (interfaceC1360630lP0 != null) {
            interfaceC1360630lP0.LIZ();
        }
        ((C1360650lP2) aCListenerS41S0200000_29.l1).LIZLLL = true;
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS41S0200000_29.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.edi1.tex.BaseTextStickerInputLayoutV3$Align$initView$1", "com_ss_android_ugc_aweme_editSticker_text_BaseTextStickerInputLayoutV3$Align$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$11(ACListenerS41S0200000_29 aCListenerS41S0200000_29, View view) {
        String simpleName;
        aCListenerS41S0200000_29.getClass();
        if (C679360Qe3.LIZ != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "face_to_face");
            eventMapBuilderNewBuilder.appendParam("activity_name", C679360Qe3.LIZ.LJJLIIJ());
            eventMapBuilderNewBuilder.appendParam("event_type", "click_to_use");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("click_activity_info", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.face2face.bottomdialog.Face2FaceBottomDialogFragment", "com.ss.android.ugc.aweme.face2face.bottomdialog.Face2FaceBottomDialogFragment$1", "com_ss_android_ugc_aweme_face2face_bottomdialog_Face2FaceBottomDialogFragment$1__onClick$___twin___", "(Landroid/view/View;)V", "0");
            EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder2.appendParam("enter_from", "face_to_face");
            eventMapBuilderNewBuilder2.appendParam("finish_type", C1381780lx7.LIZ((User) aCListenerS41S0200000_29.l0));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("douyidou_activity_finish_click", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.face2face.bottomdialog.Face2FaceBottomDialogFragment", "com.ss.android.ugc.aweme.face2face.bottomdialog.Face2FaceBottomDialogFragment$1", "com_ss_android_ugc_aweme_face2face_bottomdialog_Face2FaceBottomDialogFragment$1__onClick$___twin___", "(Landroid/view/View;)V", "0");
            C1381760lx5.LIZJ(((Face2FaceBottomDialogFragment) aCListenerS41S0200000_29.l1).getContext(), ((Face2FaceBottomDialogFragment) aCListenerS41S0200000_29.l1).mBtnJumpSchema);
            if (SettingsManager.getInstance().getBooleanValue("f2f_reward_dialog_dismiss_after_click_btn", true)) {
                ((Face2FaceBottomDialogFragment) aCListenerS41S0200000_29.l1).dismissAllowingStateLoss();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS41S0200000_29.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fac1.bot13.Face2FaceBottomDialogFragment$1", "com_ss_android_ugc_aweme_face2face_bottomdialog_Face2FaceBottomDialogFragment$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$12(ACListenerS41S0200000_29 aCListenerS41S0200000_29, View view) {
        String simpleName;
        C2253581D2j c2253581D2j = (C2253581D2j) aCListenerS41S0200000_29.l0;
        Aweme aweme = c2253581D2j.a;
        if (aweme != null) {
            LinearLayout linearLayout = (LinearLayout) aCListenerS41S0200000_29.l1;
            C2253641D2p c2253641D2p = C2253641D2p.LIZIZ;
            c2253641D2p.LJJLIIIJLLLLLLLZ(aweme, "friends_like_anchor_click", c2253581D2j.f4684m, c2253581D2j.n);
            c2253641D2p.LJJLIIIJLLLLLLLZ(aweme, "social_content_anchor_click", c2253581D2j.f4684m, c2253581D2j.n);
            C1D2Z c1d2z = c2253581D2j.i;
            if (c1d2z != null) {
                Context context = linearLayout.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                c1d2z.LIZLLL(context, aweme);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS41S0200000_29.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.rec2.ui.FamiliarRecommendTagView$initRecommendLayout$1$1", "com_ss_android_ugc_aweme_feed_recommend_ui_FamiliarRecommendTagView$initRecommendLayout$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$13(ACListenerS41S0200000_29 aCListenerS41S0200000_29, View view) {
        final C1377430lq6 c1377430lq6 = (C1377430lq6) aCListenerS41S0200000_29.l0;
        Intrinsics.checkNotNull(view);
        String schema = ((C1377570lqK) aCListenerS41S0200000_29.l1).LIZLLL;
        c1377430lq6.getClass();
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(schema, "schema");
        c1377430lq6.Yk1();
        C1377470lqA c1377470lqA = c1377430lq6.j;
        if (c1377470lqA != null) {
            c1377430lq6.f.setValue(Boolean.FALSE);
            C16ET c16etLIZ = C1849460y7R.LIZ(schema);
            C1849460y7R.LIZIZ(c16etLIZ, "online_board");
            C1849460y7R.LIZLLL(c16etLIZ, c1377470lqA.LIZIZ, c1377470lqA.LIZJ);
            String str = c1377470lqA.LIZ;
            Intrinsics.checkNotNullParameter(c16etLIZ, "<this>");
            c16etLIZ.LJ("conversation_key", str);
            c16etLIZ.LIZJ.putExtra("transparent", true);
            c16etLIZ.LJI = new AbsOpenResultCallback() { // from class: X.0lqB
                @Override // com.bytedance.router.AbsOpenResultCallback, com.bytedance.router.OpenResultCallback
                public final void onActionResult(Object obj) {
                    if (obj instanceof Task) {
                        ((Task) obj).continueWith(new AContinuationS677S0100000_29(c1377430lq6, 2));
                    }
                }
            };
            c16etLIZ.LIZIZ();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS41S0200000_29.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.sky3.pa.AudioCallViewHolder$bindEvent$1", "com_ss_android_ugc_aweme_im_sdk_chat_skylightinteractive_panel_AudioCallViewHolder$bindEvent$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$14(ACListenerS41S0200000_29 aCListenerS41S0200000_29, View view) {
        C1377430lq6 c1377430lq6 = (C1377430lq6) aCListenerS41S0200000_29.l0;
        Intrinsics.checkNotNull(view);
        String schema = ((C1377570lqK) aCListenerS41S0200000_29.l1).LIZLLL;
        c1377430lq6.getClass();
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(schema, "schema");
        c1377430lq6.Yk1();
        C1377470lqA c1377470lqA = c1377430lq6.j;
        if (c1377470lqA != null) {
            C16ET c16etLIZ = C1849460y7R.LIZ(schema);
            C1849460y7R.LIZIZ(c16etLIZ, "online_board");
            C1849460y7R.LIZLLL(c16etLIZ, c1377470lqA.LIZIZ, c1377470lqA.LIZJ);
            String str = c1377470lqA.LIZ;
            Intrinsics.checkNotNullParameter(c16etLIZ, "<this>");
            c16etLIZ.LJ("conversation_key", str);
            c16etLIZ.LIZIZ();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS41S0200000_29.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.sky3.pa.CameraViewHolder$bindEvent$1", "com_ss_android_ugc_aweme_im_sdk_chat_skylightinteractive_panel_CameraViewHolder$bindEvent$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$18(ACListenerS41S0200000_29 aCListenerS41S0200000_29, View view) {
        String simpleName;
        int width;
        if (((LiveWindowLayout) aCListenerS41S0200000_29.l0).q) {
            Function1<LiveWindowEvent, Unit> function1 = ((LiveWindowHelper) aCListenerS41S0200000_29.l1).LIZJ;
            if (function1 != null) {
                function1.invoke(LiveWindowEvent.CLICK_BACK_ARROW);
            }
            final LiveWindowLayout liveWindowLayout = (LiveWindowLayout) aCListenerS41S0200000_29.l0;
            if (liveWindowLayout.e == LiveWindowLayout.LiveWindowStatus.RIGHT) {
                Object parent = liveWindowLayout.getParent();
                Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
                width = ((View) parent).getWidth();
            } else {
                width = -liveWindowLayout.getWidth();
            }
            final ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(liveWindowLayout, "x", width);
            objectAnimatorOfFloat.setDuration(270L);
            TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.07sb
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "LiveWindowLayout$detachToEdgeWithAnim$1_onAnimationEnd");
                    final LiveWindowLayout liveWindowLayout2 = liveWindowLayout;
                    final ObjectAnimator objectAnimator = objectAnimatorOfFloat;
                    transmitHandler.postDelayed(new Runnable() { // from class: X.0lSv
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            int iLIZ;
                            FrameLayout frameLayout = liveWindowLayout2.b;
                            if (frameLayout == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("arrowBackContainer");
                                frameLayout = null;
                            }
                            frameLayout.setVisibility(8);
                            LiveWindowLayout liveWindowLayout3 = liveWindowLayout2;
                            if (liveWindowLayout3.e == LiveWindowLayout.LiveWindowStatus.RIGHT) {
                                Object parent2 = liveWindowLayout3.getParent();
                                Intrinsics.checkNotNull(parent2, "null cannot be cast to non-null type android.view.View");
                                iLIZ = (((View) parent2).getWidth() - liveWindowLayout2.getWidth()) - C0ZPA.LIZ(liveWindowLayout2.j);
                            } else {
                                iLIZ = C0ZPA.LIZ(liveWindowLayout3.j);
                            }
                            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(liveWindowLayout2, "x", iLIZ);
                            final LiveWindowLayout liveWindowLayout4 = liveWindowLayout2;
                            final ObjectAnimator objectAnimator2 = objectAnimator;
                            objectAnimatorOfFloat2.setDuration(300L);
                            TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat2, new Animator.AnimatorListener() { // from class: X.0lSx
                                public DelegateAnimatorListener _d_p;

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationCancel(Animator animation2) {
                                    Intrinsics.checkNotNullParameter(animation2, "animation");
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationRepeat(Animator animation2) {
                                    Intrinsics.checkNotNullParameter(animation2, "animation");
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationStart(Animator animation2) {
                                    Intrinsics.checkNotNullParameter(animation2, "animation");
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationEnd(Animator animation2) {
                                    Intrinsics.checkNotNullParameter(animation2, "animation");
                                    liveWindowLayout4.q = false;
                                    LiveWindowLayout liveWindowLayout5 = liveWindowLayout4;
                                    ObjectAnimator objectAnimator3 = objectAnimator2;
                                    Intrinsics.checkNotNull(objectAnimator3);
                                    liveWindowLayout5.LIZ(objectAnimator3);
                                    liveWindowLayout4.requestLayout();
                                }
                            });
                            objectAnimatorOfFloat2.start();
                        }
                    }, 30L);
                }
            });
            Intrinsics.checkNotNull(objectAnimatorOfFloat);
            synchronized (liveWindowLayout.v) {
                if (liveWindowLayout.f11264t == null) {
                    liveWindowLayout.f11264t = objectAnimatorOfFloat;
                    objectAnimatorOfFloat.start();
                } else {
                    liveWindowLayout.u = objectAnimatorOfFloat;
                }
            }
        } else {
            Function1<LiveWindowEvent, Unit> function12 = ((LiveWindowHelper) aCListenerS41S0200000_29.l1).LIZJ;
            if (function12 != null) {
                function12.invoke(LiveWindowEvent.CLICK_ICON);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS41S0200000_29.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mi.me.vie3.LiveWindowHelper$2", "com_ss_android_ugc_aweme_minigame_merge_views_LiveWindowHelper$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS41S0200000_29 aCListenerS41S0200000_29, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS41S0200000_29.l0)) {
            C1371690lgq c1371690lgq = ((FormatLivePreviewBgEditDialog) aCListenerS41S0200000_29.l1).adapter;
            if (c1371690lgq != null) {
                c1371690lgq.e = 4;
                c1371690lgq.f = true;
                ((ArrayList) c1371690lgq.g).clear();
                ((ArrayList) c1371690lgq.g).addAll(c1371690lgq.c);
                C2277641Dyh c2277641DyhLLLLIL = c1371690lgq.LLLLIL();
                ((ArrayList) c1371690lgq.c).clear();
                if (c2277641DyhLLLLIL != null) {
                    ((ArrayList) c1371690lgq.c).add(c2277641DyhLLLLIL);
                    c1371690lgq.e = 5;
                    if (c1371690lgq.d == 0) {
                        c1371690lgq.notifyItemRangeChanged(1, 4);
                    } else {
                        c1371690lgq.d = 0;
                        c1371690lgq.notifyDataSetChanged();
                    }
                } else {
                    c1371690lgq.d = -1;
                    c1371690lgq.notifyDataSetChanged();
                }
            }
            ((FormatLivePreviewBgEditDialog) aCListenerS41S0200000_29.l1).fetchDataFromNetwork();
            ((FormatLivePreviewBgEditDialog) aCListenerS41S0200000_29.l1).mobClickEvent("click_recreate");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS41S0200000_29.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.for.l.pre2.bac2.FormatLivePreviewBgEditDialog$initViews$$inlined$setDebounceClickListener$2", "com_bytedance_android_format_live_preview_background_FormatLivePreviewBgEditDialog$initViews$$inlined$setDebounceClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$21(ACListenerS41S0200000_29 aCListenerS41S0200000_29, View view) {
        String simpleName;
        List<Aweme> listEmptyList;
        CompilationFlow compilationFlowLIZ;
        aCListenerS41S0200000_29.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            C1398880mOh c1398880mOh = (C1398880mOh) aCListenerS41S0200000_29.l0;
            FragmentActivity fragmentActivity = c1398880mOh.LIZ;
            MixStruct mixStruct = (MixStruct) aCListenerS41S0200000_29.l1;
            C1699660uDp c1699660uDpLE = c1398880mOh.LIZLLL.lE();
            if (c1699660uDpLE == null || (compilationFlowLIZ = c1699660uDpLE.LIZ()) == null || (listEmptyList = compilationFlowLIZ.nl1()) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            C1699020uCn.LIZ(fragmentActivity, mixStruct, listEmptyList, ((C1398880mOh) aCListenerS41S0200000_29.l0).LIZJ.LJI(), ((C1398880mOh) aCListenerS41S0200000_29.l0).LIZJ.r9().LIZLLL, null, null, null, null, ((C1398880mOh) aCListenerS41S0200000_29.l0).LIZJ.r9().LJIIJ, null, null, 3552);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS41S0200000_29.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mix1.re.de.viewpresenter.CompilationDetailSharePresenter$bindMixInfo$1$1", "com_ss_android_ugc_aweme_mix_refactor_detail_viewpresenter_CompilationDetailSharePresenter$bindMixInfo$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$22(ACListenerS41S0200000_29 aCListenerS41S0200000_29, View view) {
        String backUrl;
        SearchBackData searchBackData = ((SearchBackServiceImpl) aCListenerS41S0200000_29.l0).LIZ;
        String simpleName = null;
        if (searchBackData != null && (backUrl = searchBackData.getBackUrl()) != null && backUrl.length() != 0) {
            ((SearchBackServiceImpl) aCListenerS41S0200000_29.l0).LIZIZ((Activity) aCListenerS41S0200000_29.l1, backUrl);
            C1361910lR4.LIZ("search_return_button", "click", ((SearchBackServiceImpl) aCListenerS41S0200000_29.l0).LIZIZ);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS41S0200000_29.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.bac4.SearchBackServiceImpl$addListener$1", "com_ss_android_ugc_aweme_search_back_SearchBackServiceImpl$addListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$23(ACListenerS41S0200000_29 aCListenerS41S0200000_29, View view) {
        String simpleName;
        String str;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS41S0200000_29.l0)) {
            PaymentInfoSettingActivity paymentInfoSettingActivity = (PaymentInfoSettingActivity) aCListenerS41S0200000_29.l1;
            PaymentSettingEnterParam paymentSettingEnterParam = paymentInfoSettingActivity.e;
            if (paymentSettingEnterParam != null && paymentSettingEnterParam.s) {
                str = "keep_close";
            } else {
                str = "to_close";
            }
            CreativeMonitorExperiment.LJII("paidvideo_edit_page_button_click", new ALambdaS154S1100000_29(paymentInfoSettingActivity, str, 11));
            ChargeContentModel chargeContentModel = new ChargeContentModel(0L, "", "", null, null, null, null, new LinkedHashMap(), null, null, null, null, null, new ArrayList(), null);
            chargeContentModel.setProductTitle("");
            Intent intent = new Intent();
            Bundle bundle = new Bundle();
            bundle.putParcelable("payment_setting", chargeContentModel);
            intent.putExtras(bundle);
            ((PaymentInfoSettingActivity) aCListenerS41S0200000_29.l1).setResult(-1, intent);
            ((PaymentInfoSettingActivity) aCListenerS41S0200000_29.l1).finish();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS41S0200000_29.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.pay.PaymentInfoSettingActivity$bindCloseButton$lambda$14$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_shortvideo_payment_PaymentInfoSettingActivity$bindCloseButton$lambda$14$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$24(ACListenerS41S0200000_29 aCListenerS41S0200000_29, View view) {
        String simpleName;
        String str;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS41S0200000_29.l0)) {
            PaymentInfoSettingActivity paymentInfoSettingActivity = (PaymentInfoSettingActivity) aCListenerS41S0200000_29.l1;
            if (!paymentInfoSettingActivity.c) {
                PaymentSettingEnterParam paymentSettingEnterParam = paymentInfoSettingActivity.e;
                if (paymentSettingEnterParam != null && (str = paymentSettingEnterParam.n) != null) {
                    C1389290m9E c1389290m9E = new C1389290m9E(paymentInfoSettingActivity, str);
                    C1DRD c1drd = new C1DRD();
                    C2260271DSc c2260271DSc = c1drd.LIZ;
                    c2260271DSc.LJIIL = 2;
                    c2260271DSc.LIZ = "已阅读并同意 付费内容功能使用协议";
                    c1drd.LIZ.LIZIZ = C739390Ssg.LIZJ(R.string.__res_0x7f11668b);
                    c1drd.LIZIZ(paymentInfoSettingActivity.getString(R.string.__res_0x7f116688), new ACListenerS553S0100000_29(paymentInfoSettingActivity, 9));
                    c1drd.LIZ(paymentInfoSettingActivity.getString(R.string.__res_0x7f116689), new DialogInterface.OnClickListener() { // from class: X.0m93
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i) {
                        }
                    });
                    InterfaceC428000Gjb interfaceC428000GjbLIZ = CreativeStyleDialogFactory.LIZ(paymentInfoSettingActivity, 1817, c1drd);
                    TextView textViewLIZ = interfaceC428000GjbLIZ.LIZ();
                    if (textViewLIZ != null) {
                        SpannableString spannableString = new SpannableString("已阅读并同意 付费内容功能使用协议");
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, c1389290m9E, 7, 17, 18);
                        textViewLIZ.setText(spannableString);
                        textViewLIZ.setMovementMethod(LinkMovementMethod.getInstance());
                        textViewLIZ.setHighlightColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textViewLIZ.getContext(), R.color.transparent));
                    }
                    interfaceC428000GjbLIZ.show();
                }
            } else {
                CreativeMonitorExperiment.LJII("paidvideo_edit_page_button_click", new ALambdaS154S1100000_29(paymentInfoSettingActivity, "open", 11));
                paymentInfoSettingActivity.B4();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS41S0200000_29.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.pay.PaymentInfoSettingActivity$bindOpenView$lambda$54$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_shortvideo_payment_PaymentInfoSettingActivity$bindOpenView$lambda$54$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$27(ACListenerS41S0200000_29 aCListenerS41S0200000_29, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS41S0200000_29.l0) && !((BottomBtnPresenter) aCListenerS41S0200000_29.l1).LLJJL().l) {
            BottomBtnPresenter bottomBtnPresenter = (BottomBtnPresenter) aCListenerS41S0200000_29.l1;
            bottomBtnPresenter.getClass();
            CreativeMonitorExperiment.LJII("paidvideo_edit_sub_page_click", new ALambdaS154S1100000_29(bottomBtnPresenter, "close_try", 12));
            BottomBtnPresenter bottomBtnPresenter2 = (BottomBtnPresenter) aCListenerS41S0200000_29.l1;
            FragmentActivity fragmentActivityActivity = bottomBtnPresenter2.getQContext().activity();
            C1DRD c1drd = new C1DRD();
            c1drd.LIZ.LIZIZ = C739390Ssg.LIZJ(R.string.__res_0x7f116670);
            c1drd.LIZ.LIZ = C739390Ssg.LIZJ(R.string.__res_0x7f11666f);
            c1drd.LIZIZ(C739390Ssg.LIZJ(R.string.__res_0x7f11666e), new ACListenerS553S0100000_29(bottomBtnPresenter2, 7));
            c1drd.LIZ(C739390Ssg.LIZJ(R.string.__res_0x7f11666d), new ACListenerS553S0100000_29(bottomBtnPresenter2, 8));
            CreativeStyleDialogFactory.LIZ(fragmentActivityActivity, 1817, c1drd).show();
            CreativeMonitorExperiment.LJII("close_trytime_toast_show", new ALambdaS913S0100000_29(bottomBtnPresenter2, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS41S0200000_29.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.pay.pre.BottomBtnPresenter$onBind$$inlined$setDebounceClickListener$2", "com_ss_android_ugc_aweme_shortvideo_payment_presenter_BottomBtnPresenter$onBind$$inlined$setDebounceClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$28(ACListenerS41S0200000_29 aCListenerS41S0200000_29, View view) {
        String simpleName;
        if (!((ComposerBeauty) aCListenerS41S0200000_29.l0).getEnable()) {
            BeautyContext beautyContext = BeautyContext.INSTANCE;
            InterfaceC1366660lYj beautyToast = beautyContext.getBeautyToast();
            if (beautyToast != null) {
                Context context = ((C1366640lYh) aCListenerS41S0200000_29.l1).a.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                Context context2 = ((C1366640lYh) aCListenerS41S0200000_29.l1).a.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                beautyToast.LIZ(context, beautyContext.getShowBeautyToast(context2));
            }
        } else {
            C1366640lYh c1366640lYh = (C1366640lYh) aCListenerS41S0200000_29.l1;
            Function2<? super ComposerBeauty, ? super Integer, Unit> function2 = c1366640lYh.l;
            if (function2 != null) {
                function2.invoke((ComposerBeauty) aCListenerS41S0200000_29.l0, Integer.valueOf(c1366640lYh.getLayoutPosition()));
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS41S0200000_29.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.bea.ada.BeautyListModeViewHolder$bind$1$2", "com_ss_android_ugc_aweme_tools_beauty_adapter_BeautyListModeViewHolder$bind$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$29(ACListenerS41S0200000_29 aCListenerS41S0200000_29, View view) {
        String simpleName;
        if (!((ComposerBeauty) aCListenerS41S0200000_29.l0).getEnable()) {
            BeautyContext beautyContext = BeautyContext.INSTANCE;
            InterfaceC1366660lYj beautyToast = beautyContext.getBeautyToast();
            if (beautyToast != null) {
                Context context = ((C1366600lYd) aCListenerS41S0200000_29.l1).a.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                Context context2 = ((C1366600lYd) aCListenerS41S0200000_29.l1).a.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                beautyToast.LIZ(context, beautyContext.getShowBeautyToast(context2));
            }
        } else {
            C1366600lYd c1366600lYd = (C1366600lYd) aCListenerS41S0200000_29.l1;
            Function2<? super ComposerBeauty, ? super Integer, Unit> function2 = c1366600lYd.h;
            if (function2 != null) {
                function2.invoke((ComposerBeauty) aCListenerS41S0200000_29.l0, Integer.valueOf(c1366600lYd.getLayoutPosition()));
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS41S0200000_29.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.bea.ada.BeautyListViewHolder$bind$1$1$3", "com_ss_android_ugc_aweme_tools_beauty_adapter_BeautyListViewHolder$bind$1$1$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS41S0200000_29 aCListenerS41S0200000_29, View view) {
        C1432030nGA c1432030nGA = (C1432030nGA) aCListenerS41S0200000_29.l0;
        long j = c1432030nGA.d;
        String simpleName = null;
        if (j != 0) {
            c1432030nGA.d = 0L;
            int iIndexOf = ((ArrayList) c1432030nGA.f).indexOf(Long.valueOf(j));
            if (iIndexOf >= 0) {
                ((C1432030nGA) aCListenerS41S0200000_29.l0).notifyItemChanged(iIndexOf, 1);
            }
            View view2 = ((C1432050nGC) aCListenerS41S0200000_29.l1).b;
            if (view2 != null) {
                view2.setVisibility(0);
            }
            InterfaceC1360980lPZ interfaceC1360980lPZ = ((C1432030nGA) aCListenerS41S0200000_29.l0).g;
            if (interfaceC1360980lPZ != null) {
                interfaceC1360980lPZ.LIZ(null, null);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS41S0200000_29.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.ef.bea.st.LiveStickerListAdapter$onBindViewHolder$1", "com_bytedance_android_live_effect_beauty_sticker_LiveStickerListAdapter$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$30(ACListenerS41S0200000_29 aCListenerS41S0200000_29, View view) {
        String simpleName = null;
        if (!com.im.infra.utils.NoDoubleClickUtils.isDoubleClick((View) aCListenerS41S0200000_29.l0) && !((Boolean) ((AiEnhancePanelScene) aCListenerS41S0200000_29.l1).getUiStates().get(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.aienhance.panel.AiEnhancePanelScene$onViewCreated$5$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1373810lkG) obj).LIZ);
            }
        }).getValue()).booleanValue()) {
            KSAdjustBar kSAdjustBar = ((AiEnhancePanelScene) aCListenerS41S0200000_29.l1).c;
            if (kSAdjustBar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adjustBar");
                kSAdjustBar = null;
            }
            kSAdjustBar.setCurValue(0);
            ((AiEnhancePanelScene) aCListenerS41S0200000_29.l1).d.LIZLLL(0);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS41S0200000_29.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.aie3.pa.AiEnhancePanelScene$onViewCreated$$inlined$setDebounceClickListener$2", "com_ss_android_ugc_aweme_tools_infini_aienhance_panel_AiEnhancePanelScene$onViewCreated$$inlined$setDebounceClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$32(ACListenerS41S0200000_29 aCListenerS41S0200000_29, View view) {
        Fragment fragmentFindFragmentById;
        String mediaType;
        MDMediaStruct mDMediaStruct;
        Music music;
        MDMediaStruct mDMediaStruct2;
        MDAweme aweme;
        MDMediaStruct mDMediaStruct3;
        Context context = (Context) aCListenerS41S0200000_29.l0;
        String simpleName = null;
        if ((context instanceof MDCustomActivity) && (fragmentFindFragmentById = ((FragmentActivity) context).getSupportFragmentManager().findFragmentById(R.id.pr2)) != null) {
            C2194521Anv c2194521Anv = ((C1384590m1e) aCListenerS41S0200000_29.l1).f;
            if (c2194521Anv != null && (mDMediaStruct3 = c2194521Anv.LIZ) != null) {
                mediaType = mDMediaStruct3.getMediaType();
            } else {
                mediaType = null;
            }
            boolean zAreEqual = Intrinsics.areEqual(mediaType, "2");
            MutableLiveData<MusicModel> mutableLiveData = ((CustomPlayerViewModel) ViewModelProviders.of(fragmentFindFragmentById).get(CustomPlayerViewModel.class)).w;
            if (zAreEqual) {
                C2194521Anv c2194521Anv2 = ((C1384590m1e) aCListenerS41S0200000_29.l1).f;
                if (c2194521Anv2 != null && (mDMediaStruct2 = c2194521Anv2.LIZ) != null && (aweme = mDMediaStruct2.getAweme()) != null) {
                    music = aweme.getMusic();
                    if (music == null) {
                    }
                    mutableLiveData.setValue(music.convertToMusicModel());
                }
                music = new Music();
                mutableLiveData.setValue(music.convertToMusicModel());
            } else {
                C2194521Anv c2194521Anv3 = ((C1384590m1e) aCListenerS41S0200000_29.l1).f;
                if (c2194521Anv3 != null && (mDMediaStruct = c2194521Anv3.LIZ) != null) {
                    music = mDMediaStruct.getMusic();
                    if (music == null) {
                    }
                    mutableLiveData.setValue(music.convertToMusicModel());
                }
                music = new Music();
                mutableLiveData.setValue(music.convertToMusicModel());
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS41S0200000_29.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.pla9.pla140.MDPlayerView$2", "com_ss_android_ugc_aweme_dsp_playpage_playerview_MDPlayerView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS41S0200000_29 aCListenerS41S0200000_29, View view) {
        String displayName;
        InterfaceC1362000lRD interfaceC1362000lRD = ((C1362030lRG) aCListenerS41S0200000_29.l0).b;
        C1362020lRF c1362020lRF = (C1362020lRF) aCListenerS41S0200000_29.l1;
        interfaceC1362000lRD.LIZ(c1362020lRF.b, c1362020lRF.d);
        ((C1362020lRF) aCListenerS41S0200000_29.l1).b.setImportantForAccessibility(1);
        MayaAsyncImageView mayaAsyncImageView = ((C1362020lRF) aCListenerS41S0200000_29.l1).b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((C1362030lRG) aCListenerS41S0200000_29.l0).c.getResources().getString(R.string.__res_0x7f11b9d3));
        Emoji emoji = ((C1362020lRF) aCListenerS41S0200000_29.l1).d;
        String simpleName = null;
        if (emoji != null) {
            displayName = emoji.getDisplayName();
        } else {
            displayName = null;
        }
        sb.append(displayName);
        sb.append(((C1362030lRG) aCListenerS41S0200000_29.l0).c.getResources().getString(R.string.__res_0x7f11b9d0));
        mayaAsyncImageView.setContentDescription(StringBuilderCache.release(sb));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS41S0200000_29.toString());
                sb2.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.bu.cha.v.XrEmojiAdapter$XrEmojiViewHolder$bindData$1", "com_bytedance_android_xr_business_chat_view_XrEmojiAdapter$XrEmojiViewHolder$bindData$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$5(ACListenerS41S0200000_29 aCListenerS41S0200000_29, View view) {
        String displayName;
        InterfaceC1362000lRD interfaceC1362000lRD = ((C1362040lRH) aCListenerS41S0200000_29.l0).b;
        C1362010lRE c1362010lRE = (C1362010lRE) aCListenerS41S0200000_29.l1;
        interfaceC1362000lRD.LIZ(c1362010lRE.b, c1362010lRE.c);
        ((C1362010lRE) aCListenerS41S0200000_29.l1).b.setImportantForAccessibility(1);
        MayaAsyncImageView mayaAsyncImageView = ((C1362010lRE) aCListenerS41S0200000_29.l1).b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((C1362040lRH) aCListenerS41S0200000_29.l0).c.getResources().getString(R.string.__res_0x7f11b9d3));
        Emoji emoji = ((C1362010lRE) aCListenerS41S0200000_29.l1).c;
        String simpleName = null;
        if (emoji != null) {
            displayName = emoji.getDisplayName();
        } else {
            displayName = null;
        }
        sb.append(displayName);
        sb.append(((C1362040lRH) aCListenerS41S0200000_29.l0).c.getResources().getString(R.string.__res_0x7f11b9d0));
        mayaAsyncImageView.setContentDescription(StringBuilderCache.release(sb));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS41S0200000_29.toString());
                sb2.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.bu.cha.v.XrEmojiAdapterNew$XrEmojiViewHolderNew$bindData$1", "com_bytedance_android_xr_business_chat_view_XrEmojiAdapterNew$XrEmojiViewHolderNew$bindData$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$6(ACListenerS41S0200000_29 aCListenerS41S0200000_29, View view) {
        String simpleName;
        int width;
        if (((FloatBallLayout) aCListenerS41S0200000_29.l0).o) {
            Function1<FloatBallEvent, Unit> function1 = ((FloatBallShowHelper) aCListenerS41S0200000_29.l1).LIZJ;
            if (function1 != null) {
                function1.invoke(FloatBallEvent.CLICK_BACK_ARROW);
            }
            final FloatBallLayout floatBallLayout = (FloatBallLayout) aCListenerS41S0200000_29.l0;
            if (floatBallLayout.f8292m == FloatBallLayout.FloatBallStatus.RIGHT) {
                Object parent = floatBallLayout.getParent();
                Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
                width = ((View) parent).getWidth();
            } else {
                width = -floatBallLayout.getWidth();
            }
            final ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(floatBallLayout, "x", width);
            objectAnimatorOfFloat.setDuration(270L);
            TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.07sZ
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "FloatBallLayout$detachToEdgeWithAnim$1_onAnimationEnd");
                    final FloatBallLayout floatBallLayout2 = floatBallLayout;
                    final ObjectAnimator objectAnimator = objectAnimatorOfFloat;
                    transmitHandler.postDelayed(new Runnable() { // from class: X.0lWS
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            int iDp2px;
                            ImageView imageView = floatBallLayout2.j;
                            View view2 = null;
                            if (imageView == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("giftWidgetIcon");
                                imageView = null;
                            }
                            imageView.setVisibility(0);
                            ImageView imageView2 = floatBallLayout2.i;
                            if (imageView2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("closeBtnIcon");
                                imageView2 = null;
                            }
                            imageView2.setVisibility(0);
                            TextView textView = floatBallLayout2.g;
                            if (textView == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("tipTextView");
                                textView = null;
                            }
                            textView.setVisibility(0);
                            View view3 = floatBallLayout2.h;
                            if (view3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("tipTextViewBackground");
                                view3 = null;
                            }
                            view3.setVisibility(0);
                            ImageView imageView3 = floatBallLayout2.k;
                            if (imageView3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("arrowBackIcon");
                                imageView3 = null;
                            }
                            imageView3.setVisibility(8);
                            View view4 = floatBallLayout2.c;
                            if (view4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("bgView");
                            } else {
                                view2 = view4;
                            }
                            view2.setBackgroundResource(R.drawable.__res_0x7f0845c1);
                            FloatBallLayout floatBallLayout3 = floatBallLayout2;
                            if (floatBallLayout3.f8292m == FloatBallLayout.FloatBallStatus.RIGHT) {
                                Object parent2 = floatBallLayout3.getParent();
                                Intrinsics.checkNotNull(parent2, "null cannot be cast to non-null type android.view.View");
                                iDp2px = ((View) parent2).getWidth() - floatBallLayout2.getWidth();
                            } else {
                                iDp2px = DuxUnitExtensionKt.dp2px(8);
                            }
                            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(floatBallLayout2, "x", iDp2px);
                            final FloatBallLayout floatBallLayout4 = floatBallLayout2;
                            final ObjectAnimator objectAnimator2 = objectAnimator;
                            objectAnimatorOfFloat2.setDuration(300L);
                            TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat2, new Animator.AnimatorListener() { // from class: X.0lWU
                                public DelegateAnimatorListener _d_p;

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationCancel(Animator animation2) {
                                    Intrinsics.checkNotNullParameter(animation2, "animation");
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationRepeat(Animator animation2) {
                                    Intrinsics.checkNotNullParameter(animation2, "animation");
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationStart(Animator animation2) {
                                    Intrinsics.checkNotNullParameter(animation2, "animation");
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationEnd(Animator animation2) {
                                    Intrinsics.checkNotNullParameter(animation2, "animation");
                                    floatBallLayout4.o = false;
                                    FloatBallLayout floatBallLayout5 = floatBallLayout4;
                                    ObjectAnimator detachAnim = objectAnimator2;
                                    Intrinsics.checkNotNullExpressionValue(detachAnim, "detachAnim");
                                    floatBallLayout5.LIZIZ(detachAnim);
                                }
                            });
                            objectAnimatorOfFloat2.start();
                        }
                    }, 30L);
                }
            });
            floatBallLayout.LJFF(objectAnimatorOfFloat);
        } else {
            Function1<FloatBallEvent, Unit> function12 = ((FloatBallShowHelper) aCListenerS41S0200000_29.l1).LIZJ;
            if (function12 != null) {
                function12.invoke(FloatBallEvent.CLICK_ICON);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS41S0200000_29.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.bu.gam26.FloatBallShowHelper$4", "com_minigame_merge_miniapp_business_gamegift_FloatBallShowHelper$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$8(ACListenerS41S0200000_29 aCListenerS41S0200000_29, View view) {
        DirectlyGuideState directlyGuideState;
        String simpleName;
        String str;
        BaseGuideUseLunaNewStyleDialog baseGuideUseLunaNewStyleDialog = (BaseGuideUseLunaNewStyleDialog) aCListenerS41S0200000_29.l0;
        DirectlyGuideState directlyGuideState2 = baseGuideUseLunaNewStyleDialog.getDirectlyGuideState();
        int[] iArr = C1362100lRN.LIZ;
        int i = iArr[directlyGuideState2.ordinal()];
        if (i != 1 && i != 2) {
            if (i != 3) {
                directlyGuideState = DirectlyGuideState.ENABLE;
            } else {
                directlyGuideState = DirectlyGuideState.UNUSED;
            }
        } else {
            directlyGuideState = DirectlyGuideState.DISABLE_AND_UNCHECKED;
        }
        baseGuideUseLunaNewStyleDialog.setDirectlyGuideState(directlyGuideState);
        ((Function0) aCListenerS41S0200000_29.l1).invoke();
        LinearLayout llDirectlyGuideRadioButton = ((BaseGuideUseLunaNewStyleDialog) aCListenerS41S0200000_29.l0).getLlDirectlyGuideRadioButton();
        if (llDirectlyGuideRadioButton != null) {
            int i2 = iArr[((BaseGuideUseLunaNewStyleDialog) aCListenerS41S0200000_29.l0).getDirectlyGuideState().ordinal()];
            if (i2 != 1 && i2 != 2) {
                str = "单选按钮未选中";
            } else {
                str = "单选按钮已选中";
            }
            llDirectlyGuideRadioButton.setContentDescription(str);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS41S0200000_29.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.lun.BaseGuideUseLunaNewStyleDialog$initRadioButton$1", "com_ss_android_ugc_aweme_dsp_luna_BaseGuideUseLunaNewStyleDialog$initRadioButton$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$9(ACListenerS41S0200000_29 aCListenerS41S0200000_29, View view) {
        MiniLunaCommonParams miniLunaCommonParamsLIZ;
        CommonSinglePlayerActivity commonSinglePlayerActivity = (CommonSinglePlayerActivity) aCListenerS41S0200000_29.l0;
        Page page = (Page) aCListenerS41S0200000_29.l1;
        commonSinglePlayerActivity.getClass();
        PageContext pageContext = commonSinglePlayerActivity.c;
        String simpleName = null;
        if (pageContext != null) {
            miniLunaCommonParamsLIZ = C2189291AfU.LIZ(pageContext, DspType.MINI);
        } else {
            miniLunaCommonParamsLIZ = null;
        }
        MiniLunaLoggerUtil.LJJIIJ(miniLunaCommonParamsLIZ, commonSinglePlayerActivity.h4(page));
        if (!AccountProxyService.userService().isLogin()) {
            final CommonSinglePlayerActivity commonSinglePlayerActivity2 = (CommonSinglePlayerActivity) aCListenerS41S0200000_29.l0;
            AccountProxyService.showLogin(commonSinglePlayerActivity2, "", "", null, new AccountProxyService.OnLoginCallback() { // from class: X.0lSM
                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                    AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                }

                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultOK() {
                    commonSinglePlayerActivity2.j4();
                }
            });
        } else {
            ((CommonSinglePlayerActivity) aCListenerS41S0200000_29.l0).j4();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS41S0200000_29.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.pla9.singlepage.CommonSinglePlayerActivity$configVipCenter$1$1", "com_ss_android_ugc_aweme_dsp_playpage_singlepage_CommonSinglePlayerActivity$configVipCenter$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static final void onClick$13(ACListenerS41S0200000_29 aCListenerS41S0200000_29, View view) {
        C0GDR c0gdr;
        C1371290lgC c1371290lgC = (C1371290lgC) aCListenerS41S0200000_29.l0;
        C1371430lgQ c1371430lgQ = (C1371430lgQ) aCListenerS41S0200000_29.l1;
        if (c1371290lgC.i) {
            if (c1371430lgQ.getFontData() != null) {
                c1371290lgC.d = c1371430lgQ.getFontData().LJ;
            }
            C1371380lgL c1371380lgL = c1371430lgQ.f;
            if (c1371380lgL != null) {
                if (!c1371380lgL.LJIILJJIL && !c1371380lgL.LIZJ()) {
                    if (c1371430lgQ.f.LJIIL == 3) {
                        c1371430lgQ.LIZIZ();
                    } else if (!NetUtils.LIZJ(c1371430lgQ.getContext())) {
                        Context context = c1371430lgQ.getContext();
                        CukaieToast.LJ.getClass();
                        C1773190w8Q.LIZ(R.string.__res_0x7f112222, 1, context).LIZ();
                    } else {
                        C0T36 c0t36LJIIIIZZ = C0T36.LJIIIIZZ();
                        Context context2 = c1371430lgQ.getContext();
                        C1371380lgL c1371380lgL2 = c1371430lgQ.f;
                        if (context2 != null) {
                            if (c0t36LJIIIIZZ.LJIIJ && (c0gdr = c0t36LJIIIIZZ.LJIIIIZZ) != null) {
                                c0gdr.LJJJLZIJ(c1371380lgL2.LJIILIIL, new C1371350lgI(c0t36LJIIIIZZ, c1371430lgQ, c1371380lgL2));
                            }
                        } else {
                            c0t36LJIIIIZZ.getClass();
                        }
                        c1371430lgQ.f.LJIIL = 3;
                        c1371430lgQ.LIZIZ();
                    }
                } else {
                    C1371380lgL fontData = c1371430lgQ.getFontData();
                    InterfaceC1371310lgE interfaceC1371310lgE = c1371290lgC.b;
                    if (interfaceC1371310lgE != null) {
                        interfaceC1371310lgE.LIZ(fontData);
                    }
                    c1371290lgC.LJFF();
                }
            }
            InterfaceC1370990lfi interfaceC1370990lfi = c1371290lgC.h;
            if (interfaceC1370990lfi != null) {
                interfaceC1370990lfi.LIZ(c1371430lgQ.getFontData());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onClick$37(ACListenerS41S0200000_29 aCListenerS41S0200000_29, View view) {
        AppMonitor appMonitor;
        Activity currentActivity;
        C1363710lTy c1363710lTy = (C1363710lTy) aCListenerS41S0200000_29.l0;
        MaskLayerOption maskLayerOption = (MaskLayerOption) aCListenerS41S0200000_29.l1;
        c1363710lTy.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            int iLIZJ = maskLayerOption.LIZJ();
            Aweme aweme = null;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            Object[] objArr3 = 0;
            if (iLIZJ != 1) {
                if (iLIZJ != 2) {
                    if (iLIZJ != 3) {
                        if (iLIZJ != 5) {
                            if (iLIZJ != 6) {
                                if (iLIZJ == 7 && (currentActivity = (appMonitor = AppMonitor.INSTANCE).getCurrentActivity()) != null && !currentActivity.isFinishing()) {
                                    ShareDependService.LIZ.getClass();
                                    C1081320e8V.LIZ().LJJL(appMonitor.getCurrentActivity(), null, 0, "long_press_mask_layer", "");
                                }
                            } else {
                                for (Context baseContext = c1363710lTy.a; baseContext != null && !(baseContext instanceof Activity) && (baseContext instanceof ContextWrapper); baseContext = ((ContextWrapper) baseContext).getBaseContext()) {
                                }
                            }
                        } else {
                            EventBusWrapper.post(new C2032507qy(aweme, objArr3 == true ? 1 : 0, objArr2 == true ? 1 : 0, objArr == true ? 1 : 0, BuildConfig.VERSION_CODE));
                        }
                    } else {
                        ShareProxyService.extService().LJIIJ(null, null, "long_press").execute(c1363710lTy.a, null);
                    }
                    InterfaceC2166308Ty interfaceC2166308Ty = c1363710lTy.c;
                    if (interfaceC2166308Ty != null) {
                        interfaceC2166308Ty.LIZ();
                        return;
                    }
                    return;
                }
                EventMapBuilder.newBuilder().appendParam("enter_from", (String) null);
                throw null;
            }
            C1086980eHd.LIZ = "long_press_download";
            throw null;
        }
    }

    public static void LIZ$1(ACListenerS41S0200000_29 aCListenerS41S0200000_29, View view) {
        String simpleName;
        List listEmptyList;
        Memento mementoLIZIZ;
        List listEmptyList2;
        IMemoriesService iMemoriesServiceMemoriesService;
        IMemoriesPublishService iMemoriesPublishServicePublishService;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS41S0200000_29.l0)) {
            Aweme currentItem = ((MemoriesBottomUIModule) aCListenerS41S0200000_29.l1).a.getFeedContext().feedDataContext().getCurrentItem();
            if ((currentItem instanceof PlaceholderAweme) && ((PlaceholderAweme) currentItem).getType() == PlaceholderAweme.StatusType.REQUEST_PERMISSION) {
                CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f1162f9, C2317371Fga.LIZ);
            } else if (currentItem != null && C21621719cq.LJIJI(currentItem)) {
                MemoriesPlayerMob.MemoriesSubPage memoriesSubPage = MemoriesPlayerMob.MemoriesSubPage.PLAYER;
                String strLIZJ = MemoriesDataCenter.LIZJ();
                Intrinsics.checkNotNull(strLIZJ);
                Memento mementoLIZIZ2 = MemoriesDataCenter.LIZIZ(currentItem);
                if (mementoLIZIZ2 == null || (listEmptyList2 = CollectionsKt__CollectionsJVMKt.listOf(mementoLIZIZ2)) == null) {
                    listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                }
                MemoriesPlayerMob.LJIIIZ(memoriesSubPage, strLIZJ, listEmptyList2, ((MemoriesBottomUIModule) aCListenerS41S0200000_29.l1).LJIIZILJ().getLaunchConfig(), true);
                IExternalService orNull = IExternalService.Companion.getOrNull();
                if (orNull != null && (iMemoriesServiceMemoriesService = orNull.memoriesService()) != null && (iMemoriesPublishServicePublishService = iMemoriesServiceMemoriesService.publishService()) != null) {
                    iMemoriesPublishServicePublishService.toPublishMemories(((MemoriesBottomUIModule) aCListenerS41S0200000_29.l1).a.getActivity(), currentItem, MemoriesPublishSettingsKt.settings(AFLambdaS387S0000000_29.get$arr$(0)));
                }
            } else {
                MemoriesPlayerMob.MemoriesSubPage memoriesSubPage2 = MemoriesPlayerMob.MemoriesSubPage.PLAYER;
                if (currentItem == null || (mementoLIZIZ = MemoriesDataCenter.LIZIZ(currentItem)) == null || (listEmptyList = CollectionsKt__CollectionsJVMKt.listOf(mementoLIZIZ)) == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                MemoriesPlayerMob.LJIIIZ(memoriesSubPage2, "", listEmptyList, ((MemoriesBottomUIModule) aCListenerS41S0200000_29.l1).LJIIZILJ().getLaunchConfig(), false);
                CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f1157ab, C2317371Fga.LIZ);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS41S0200000_29.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(StringBuilderCache.release(sb));
            }
        } catch (Exception unused) {
        }
    }

    public static void LIZ$15(ACListenerS41S0200000_29 aCListenerS41S0200000_29, View view) {
        boolean z;
        SearchAnimateType searchAnimateType;
        LinearLayout linearLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        SearchHeadListViewV2 searchHeadListViewV2;
        EditText editText;
        SearchParams searchParams = ((ContactSelectFragment) aCListenerS41S0200000_29.l0).j;
        if (searchParams != null && searchParams.LJFF && (searchHeadListViewV2 = (SearchHeadListViewV2) aCListenerS41S0200000_29.l1) != null && (editText = searchHeadListViewV2.d) != null) {
            editText.setText("");
        }
        SearchHeadListViewV2 searchHeadListViewV22 = (SearchHeadListViewV2) aCListenerS41S0200000_29.l1;
        if (searchHeadListViewV22 != null) {
            searchHeadListViewV22.LIZ();
        }
        ContactSelectFragment contactSelectFragment = (ContactSelectFragment) aCListenerS41S0200000_29.l0;
        SearchParams searchParams2 = contactSelectFragment.j;
        if (searchParams2 != null && searchParams2.LJIIJJI) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            contactSelectFragment.IV();
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS213S0100000_29((ContactSelectFragment) aCListenerS41S0200000_29.l0, 86));
            valueAnimatorOfFloat.setDuration(300L);
            valueAnimatorOfFloat.start();
        }
        ContactSelectFragment contactSelectFragment2 = (ContactSelectFragment) aCListenerS41S0200000_29.l0;
        SearchParams searchParams3 = contactSelectFragment2.j;
        String simpleName = null;
        if (searchParams3 != null) {
            searchAnimateType = searchParams3.LJII;
        } else {
            searchAnimateType = null;
        }
        if (searchAnimateType == SearchAnimateType.IN_PANEL && contactSelectFragment2.y != null) {
            AnimatorSet animatorSet = new AnimatorSet();
            View view2 = ((ContactSelectFragment) aCListenerS41S0200000_29.l0).y;
            Intrinsics.checkNotNull(view2);
            int height = view2.getHeight();
            View view3 = ((ContactSelectFragment) aCListenerS41S0200000_29.l0).y;
            Intrinsics.checkNotNull(view3);
            int paddingTop = height - view3.getPaddingTop();
            View view4 = ((ContactSelectFragment) aCListenerS41S0200000_29.l0).s;
            if (view4 != null) {
                linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.m9q);
            } else {
                linearLayout = null;
            }
            View view5 = ((ContactSelectFragment) aCListenerS41S0200000_29.l0).y;
            if (view5 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.vz6);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            View view6 = ((ContactSelectFragment) aCListenerS41S0200000_29.l0).y;
            if (view6 != null) {
                view6.setVisibility(0);
            }
            View view7 = ((ContactSelectFragment) aCListenerS41S0200000_29.l0).y;
            if (view7 != null) {
                view7.setTranslationY(-paddingTop);
            }
            if (linearLayout != null) {
                IMViewExtKt.setTopMargin(linearLayout, 0);
                linearLayout.setTranslationY(-paddingTop);
            }
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(-paddingTop, 0.0f);
            valueAnimatorOfFloat2.setInterpolator(new DecelerateInterpolator());
            valueAnimatorOfFloat2.addUpdateListener(new AUListenerS224S0200000_29(linearLayout, (ContactSelectFragment) aCListenerS41S0200000_29.l0, 6));
            ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
            valueAnimatorOfFloat3.addUpdateListener(new AUListenerS213S0100000_29((ContactSelectFragment) aCListenerS41S0200000_29.l0, 87));
            valueAnimatorOfFloat3.setDuration(300L);
            ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat4.addUpdateListener(new AUListenerS189S0100000_1(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 186));
            valueAnimatorOfFloat4.setDuration(300L);
            animatorSet.playTogether(valueAnimatorOfFloat2, valueAnimatorOfFloat3, valueAnimatorOfFloat4);
            animatorSet.start();
        } else if (contactSelectFragment2.UV()) {
            ContactSelectFragment contactSelectFragment3 = (ContactSelectFragment) aCListenerS41S0200000_29.l0;
            C1839570xrU c1839570xrU = contactSelectFragment3.q;
            if (!c1839570xrU.LIZJ && contactSelectFragment3.f10822J != contactSelectFragment3.K && c1839570xrU.LJII) {
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(contactSelectFragment3.getSearchHeight(), ((ContactSelectFragment) aCListenerS41S0200000_29.l0).K);
                valueAnimatorOfInt.setInterpolator(new DecelerateInterpolator());
                valueAnimatorOfInt.addUpdateListener(new AUListenerS213S0100000_29((ContactSelectFragment) aCListenerS41S0200000_29.l0, 88));
                valueAnimatorOfInt.setDuration(300L);
                valueAnimatorOfInt.start();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS41S0200000_29.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.rel.new24.ContactSelectFragment$initSearchView$5", "com_ss_android_ugc_aweme_im_sdk_relations_newpanel_ContactSelectFragment$initSearchView$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$16(ACListenerS41S0200000_29 aCListenerS41S0200000_29, View view) {
        String simpleName;
        List<EffectCategoryResponse> list;
        C1366810lYy c1366810lYy = (C1366810lYy) aCListenerS41S0200000_29.l1;
        int i = c1366810lYy.LJI;
        C1374850llw c1374850llw = (C1374850llw) aCListenerS41S0200000_29.l0;
        if (i != c1374850llw.LIZLLL) {
            c1366810lYy.LIZIZ.smoothSelectTab(c1374850llw, true);
        }
        C1366810lYy c1366810lYy2 = (C1366810lYy) aCListenerS41S0200000_29.l1;
        C1374850llw c1374850llw2 = (C1374850llw) aCListenerS41S0200000_29.l0;
        c1366810lYy2.LIZ(c1374850llw2, c1374850llw2.LIZLLL);
        ((C1366810lYy) aCListenerS41S0200000_29.l1).LJIIIZ.vibrate(6L);
        C1366810lYy c1366810lYy3 = (C1366810lYy) aCListenerS41S0200000_29.l1;
        c1366810lYy3.LJIIIIZZ = false;
        C1354650lFM c1354650lFMLIZJ = C1375450lmu.LIZJ(c1366810lYy3.LIZ);
        if (c1354650lFMLIZJ.i == null) {
            c1354650lFMLIZJ.i = new MutableLiveData<>();
        }
        c1354650lFMLIZJ.i.setValue(Integer.valueOf(((C1374850llw) aCListenerS41S0200000_29.l0).LIZLLL));
        C1366810lYy c1366810lYy4 = (C1366810lYy) aCListenerS41S0200000_29.l1;
        int i2 = ((C1374850llw) aCListenerS41S0200000_29.l0).LIZLLL;
        if (c1366810lYy4.LJI != i2 && i2 >= 0 && (list = c1366810lYy4.LJIIJ) != null && i2 < list.size()) {
            VideoPublishEditModel model = C1375450lmu.LIZJ(c1366810lYy4.LIZ).g;
            String categoryName = c1366810lYy4.LJIIJJI;
            String tabId = c1366810lYy4.LJIIJ.get(i2).getId();
            Intrinsics.checkNotNullParameter(model, "model");
            Intrinsics.checkNotNullParameter(categoryName, "categoryName");
            Intrinsics.checkNotNullParameter(tabId, "tabId");
            CreativeMonitorExperiment.LJII("click_infosticker_tab", new ALambdaS33S2100000_9(model, categoryName, tabId, 4));
        }
        C1366810lYy c1366810lYy5 = (C1366810lYy) aCListenerS41S0200000_29.l1;
        int i3 = ((C1374850llw) aCListenerS41S0200000_29.l0).LIZLLL;
        if (c1366810lYy5.LJI != i3) {
            c1366810lYy5.LJI = i3;
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS41S0200000_29.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.inf2.cat.InfoStickerCategoryView$5", "com_ss_android_ugc_aweme_infoSticker_category_InfoStickerCategoryView$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$17(ACListenerS41S0200000_29 aCListenerS41S0200000_29, View view) {
        String simpleName;
        List listEmptyList;
        Memento mementoLIZIZ;
        List listEmptyList2;
        IMemoriesService iMemoriesServiceMemoriesService;
        IMemoriesPublishService iMemoriesPublishServicePublishService;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS41S0200000_29.l0)) {
            Aweme awemeInvoke = ((MemoriesBottomUIScene) aCListenerS41S0200000_29.l1).getUiActions().LIZIZ.invoke(((MemoriesBottomUIScene) aCListenerS41S0200000_29.l1).getUiActions().LIZJ.invoke());
            if ((awemeInvoke instanceof PlaceholderAweme) && ((PlaceholderAweme) awemeInvoke).getType() == PlaceholderAweme.StatusType.REQUEST_PERMISSION) {
                CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f1162f9, C2317371Fga.LIZ);
            } else if (awemeInvoke != null && C21621719cq.LJIJI(awemeInvoke)) {
                String uuid = ((MemoriesBottomUIScene) aCListenerS41S0200000_29.l1).getUiActions().LIZJ.invoke().getData().getUuid();
                if (ToolThemeVideoSupportTemplate.LIZ() && !((MemoriesBottomUIScene) aCListenerS41S0200000_29.l1).getUiActions().LJII.invoke(uuid).booleanValue()) {
                    CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f1157a8, C2317371Fga.LIZ);
                } else {
                    MemoriesPlayerMob.MemoriesSubPage memoriesSubPage = MemoriesPlayerMob.MemoriesSubPage.PLAYER;
                    String strLIZJ = MemoriesDataCenter.LIZJ();
                    Intrinsics.checkNotNull(strLIZJ);
                    Memento mementoLIZIZ2 = MemoriesDataCenter.LIZIZ(awemeInvoke);
                    if (mementoLIZIZ2 == null || (listEmptyList2 = CollectionsKt__CollectionsJVMKt.listOf(mementoLIZIZ2)) == null) {
                        listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                    }
                    MemoriesPlayerMob.LJIIIZ(memoriesSubPage, strLIZJ, listEmptyList2, MemoriesDataCenter.LJII, true);
                    IExternalService orNull = IExternalService.Companion.getOrNull();
                    if (orNull != null && (iMemoriesServiceMemoriesService = orNull.memoriesService()) != null && (iMemoriesPublishServicePublishService = iMemoriesServiceMemoriesService.publishService()) != null) {
                        Activity activityRequireActivity = ((MemoriesBottomUIScene) aCListenerS41S0200000_29.l1).requireActivity();
                        Intrinsics.checkNotNullExpressionValue(activityRequireActivity, "requireActivity(...)");
                        iMemoriesPublishServicePublishService.toPublishMemories(activityRequireActivity, awemeInvoke, MemoriesPublishSettingsKt.settings(new ALambdaS154S1100000_29((MemoriesBottomUIScene) aCListenerS41S0200000_29.l1, uuid, 7)));
                    }
                }
            } else {
                MemoriesPlayerMob.MemoriesSubPage memoriesSubPage2 = MemoriesPlayerMob.MemoriesSubPage.PLAYER;
                if (awemeInvoke == null || (mementoLIZIZ = MemoriesDataCenter.LIZIZ(awemeInvoke)) == null || (listEmptyList = CollectionsKt__CollectionsJVMKt.listOf(mementoLIZIZ)) == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                MemoriesPlayerMob.LJIIIZ(memoriesSubPage2, "", listEmptyList, MemoriesDataCenter.LJII, false);
                CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f1157ab, C2317371Fga.LIZ);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS41S0200000_29.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mem1.com3.bot.MemoriesBottomUIScene$onViewCreated$lambda$6$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_memories_component_bottom_MemoriesBottomUIScene$onViewCreated$lambda$6$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$19(ACListenerS41S0200000_29 aCListenerS41S0200000_29, View view) {
        TrackPlayable trackPlayable;
        MiniLunaCommonParams miniLunaCommonParamsLIZ;
        String playableId;
        String strLJ;
        String groupPaymentLevel;
        String requestId;
        PageContext pageContextLJIILIIL;
        aCListenerS41S0200000_29.getClass();
        String simpleName = null;
        String str = "";
        if (!AccountProxyService.userService().isLogin()) {
            Context context = ((C2193351Am2) aCListenerS41S0200000_29.l0).getContext();
            final C2193351Am2 c2193351Am2 = (C2193351Am2) aCListenerS41S0200000_29.l0;
            AccountProxyService.showLogin(context, "", "", null, new AccountProxyService.OnLoginCallback() { // from class: X.0lTt
                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                    AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                }

                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultOK() {
                    c2193351Am2.LIZIZ();
                }
            });
        } else {
            ((C2193351Am2) aCListenerS41S0200000_29.l0).LIZIZ();
        }
        IPlayable lunaOriginData = ((MDLunaDataSource) aCListenerS41S0200000_29.l1).getLunaOriginData();
        if (lunaOriginData instanceof TrackPlayable) {
            trackPlayable = (TrackPlayable) lunaOriginData;
        } else {
            trackPlayable = null;
        }
        InterfaceC2193541AmL interfaceC2193541AmL = ((C2193351Am2) aCListenerS41S0200000_29.l0).a;
        if (interfaceC2193541AmL != null && (pageContextLJIILIIL = interfaceC2193541AmL.LJIILIIL()) != null) {
            miniLunaCommonParamsLIZ = C2189291AfU.LIZ(pageContextLJIILIIL, DspType.MINI);
        } else {
            miniLunaCommonParamsLIZ = null;
        }
        Pair[] pairArr = new Pair[6];
        if (trackPlayable == null || (playableId = trackPlayable.getPlayableId()) == null) {
            playableId = "";
        }
        pairArr[0] = TuplesKt.to("group_id", playableId);
        if (trackPlayable == null) {
            strLJ = "";
        } else {
            strLJ = C2194531Anw.LJ(trackPlayable);
        }
        pairArr[1] = TuplesKt.to("group_type", strLJ);
        if (trackPlayable == null || (groupPaymentLevel = trackPlayable.getGroupPaymentLevel()) == null) {
            groupPaymentLevel = "";
        }
        pairArr[2] = TuplesKt.to("group_payment_level", groupPaymentLevel);
        Object tag = ((C2193351Am2) aCListenerS41S0200000_29.l0).u.getTag();
        if (!(tag instanceof String) || tag == null) {
            tag = "";
        }
        pairArr[3] = TuplesKt.to("purchase_id", tag);
        if (trackPlayable != null && (requestId = trackPlayable.getRequestId()) != null) {
            str = requestId;
        }
        pairArr[4] = TuplesKt.to("request_id", str);
        pairArr[5] = TuplesKt.to("type", "VIP");
        MiniLunaLoggerUtil.LJJIIJ(miniLunaCommonParamsLIZ, MapsKt__MapsKt.hashMapOf(pairArr));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS41S0200000_29.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min7.MDLunaPlayerView$setPlayIcon$1", "com_ss_android_ugc_aweme_minilunaplayer_MDLunaPlayerView$setPlayIcon$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$20(ACListenerS41S0200000_29 aCListenerS41S0200000_29, View view) {
        PageContext pageContextLJIILIIL;
        MiniLunaPlayParams miniLunaPlayParams;
        MDLunaDataSource mDLunaDataSource;
        String playableId;
        String strLJ;
        int iLJIIZILJ;
        MDLunaDataSource mDLunaDataSource2;
        MDLunaBasePlayerFragment mDLunaBasePlayerFragment;
        AbstractC2192671Akw abstractC2192671AkwNV;
        MutableLiveData<C1363680lTv> mutableLiveData;
        AbstractC2194381Anh abstractC2194381AnhLJLLLL;
        MDLunaDataSource mDLunaDataSource3;
        IPlayable lunaOriginData;
        String requestId;
        MDLunaDataSource mDLunaDataSource4;
        IPlayable lunaOriginData2;
        IPlayable lunaOriginData3;
        AbstractC2194381Anh abstractC2194381AnhLJLLLL2;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS41S0200000_29.l0)) {
            C2193351Am2 c2193351Am2 = (C2193351Am2) aCListenerS41S0200000_29.l1;
            c2193351Am2.getClass();
            InterfaceC2193541AmL interfaceC2193541AmL = c2193351Am2.a;
            if (interfaceC2193541AmL != null) {
                pageContextLJIILIIL = interfaceC2193541AmL.LJIILIIL();
            } else {
                pageContextLJIILIIL = null;
            }
            MiniLunaCommonParams commonParams = C2189291AfU.LIZ(pageContextLJIILIIL, DspType.MINI);
            InterfaceC2193541AmL interfaceC2193541AmL2 = c2193351Am2.a;
            if (interfaceC2193541AmL2 == null || (abstractC2194381AnhLJLLLL2 = interfaceC2193541AmL2.LJLLLL()) == null || (miniLunaPlayParams = abstractC2194381AnhLJLLLL2.LJIIJJI()) == null) {
                miniLunaPlayParams = new MiniLunaPlayParams(null, "", "", "", "", "", "", false, null, null, null, null, null, null, null);
            }
            Pair[] pairArr = new Pair[7];
            pairArr[0] = TuplesKt.to("type", UGCMonitor.EVENT_COMMENT);
            pairArr[1] = TuplesKt.to("sub_type", "regular_comment_icon");
            pairArr[2] = TuplesKt.to("status", "success");
            C2194521Anv c2194521Anv = c2193351Am2.d;
            if (c2194521Anv instanceof MDLunaDataSource) {
                mDLunaDataSource = (MDLunaDataSource) c2194521Anv;
            } else {
                mDLunaDataSource = null;
            }
            String str = "";
            if (mDLunaDataSource == null || (lunaOriginData3 = mDLunaDataSource.getLunaOriginData()) == null || (playableId = lunaOriginData3.getPlayableId()) == null) {
                playableId = "";
            }
            pairArr[3] = TuplesKt.to("group_id", playableId);
            C2194521Anv c2194521Anv2 = c2193351Am2.d;
            if (!(c2194521Anv2 instanceof MDLunaDataSource) || (mDLunaDataSource4 = (MDLunaDataSource) c2194521Anv2) == null || (lunaOriginData2 = mDLunaDataSource4.getLunaOriginData()) == null) {
                strLJ = "";
            } else {
                strLJ = C2194531Anw.LJ(lunaOriginData2);
            }
            pairArr[4] = TuplesKt.to("group_type", strLJ);
            C2194521Anv c2194521Anv3 = c2193351Am2.d;
            if ((c2194521Anv3 instanceof MDLunaDataSource) && (mDLunaDataSource3 = (MDLunaDataSource) c2194521Anv3) != null && (lunaOriginData = mDLunaDataSource3.getLunaOriginData()) != null && (requestId = lunaOriginData.getRequestId()) != null) {
                str = requestId;
            }
            pairArr[5] = TuplesKt.to("request_id", str);
            InterfaceC2193541AmL interfaceC2193541AmL3 = c2193351Am2.a;
            if (interfaceC2193541AmL3 != null && (abstractC2194381AnhLJLLLL = interfaceC2193541AmL3.LJLLLL()) != null) {
                iLJIIZILJ = abstractC2194381AnhLJLLLL.LJIIZILJ();
            } else {
                iLJIIZILJ = -1;
            }
            pairArr[6] = TuplesKt.to("risk_result", String.valueOf(iLJIIZILJ));
            HashMap<? extends String, ? extends String> eventParams = MapsKt__MapsKt.hashMapOf(pairArr);
            Intrinsics.checkNotNullParameter(commonParams, "commonParams");
            Intrinsics.checkNotNullParameter(eventParams, "eventParams");
            EventMapBuilder eventMapBuilder = new EventMapBuilder();
            MiniLunaLoggerUtil.LIZ(eventMapBuilder, commonParams);
            MiniLunaLoggerUtil.LJFF(eventMapBuilder, miniLunaPlayParams);
            eventMapBuilder.appendParam(eventParams);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("view_click", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil", "logCommentClick", "(Lcom/ss/android/ugc/aweme/dsp/common/utils/MiniLunaCommonParams;Lcom/ss/android/ugc/aweme/dsp/common/utils/MiniLunaPlayParams;Ljava/util/HashMap;)V", "0");
            C2194521Anv c2194521Anv4 = c2193351Am2.d;
            if ((c2194521Anv4 instanceof MDLunaDataSource) && (mDLunaDataSource2 = (MDLunaDataSource) c2194521Anv4) != null) {
                InterfaceC2193541AmL interfaceC2193541AmL4 = c2193351Am2.a;
                if ((interfaceC2193541AmL4 instanceof MDLunaBasePlayerFragment) && (mDLunaBasePlayerFragment = (MDLunaBasePlayerFragment) interfaceC2193541AmL4) != null && (abstractC2192671AkwNV = mDLunaBasePlayerFragment.NV()) != null && (mutableLiveData = abstractC2192671AkwNV.w) != null) {
                    mutableLiveData.postValue(new C1363680lTv(mDLunaDataSource2));
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS41S0200000_29.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min7.MDLunaPlayerView$_init_$lambda$4$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_minilunaplayer_MDLunaPlayerView$_init_$lambda$4$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$25(ACListenerS41S0200000_29 aCListenerS41S0200000_29, View view) {
        String productTitle;
        AuthorSettingData authorSettingData;
        PaidVideoConfigSetting paidVideoConfig;
        Integer payMode;
        PaidVideoConfigSetting paidVideoConfig2;
        PaidVideoConfigSetting paidVideoConfig3;
        PaidVideoConfigSetting paidVideoConfig4;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS41S0200000_29.l0)) {
            PaymentInfoSettingActivity paymentInfoSettingActivity = (PaymentInfoSettingActivity) aCListenerS41S0200000_29.l1;
            paymentInfoSettingActivity.o = true;
            AuthorSettingData authorSettingData2 = paymentInfoSettingActivity.f12489m;
            if (authorSettingData2 == null || (paidVideoConfig4 = authorSettingData2.getPaidVideoConfig()) == null || (productTitle = paidVideoConfig4.getProductTitle()) == null || productTitle.length() == 0) {
                productTitle = null;
            }
            paymentInfoSettingActivity.j4().c.postValue(productTitle);
            AuthorSettingData authorSettingData3 = paymentInfoSettingActivity.f12489m;
            if (authorSettingData3 != null && (paidVideoConfig3 = authorSettingData3.getPaidVideoConfig()) != null) {
                Long lValueOf = Long.valueOf(paidVideoConfig3.getPrice());
                if (lValueOf.longValue() > 0) {
                    long jLongValue = lValueOf.longValue();
                    paymentInfoSettingActivity.j4().f = jLongValue;
                    paymentInfoSettingActivity.j4().e.postValue(C1471105ic.LIZIZ(Long.valueOf(jLongValue)));
                }
            }
            AuthorSettingData authorSettingData4 = paymentInfoSettingActivity.f12489m;
            if (authorSettingData4 != null && (paidVideoConfig2 = authorSettingData4.getPaidVideoConfig()) != null) {
                long trialTime = paidVideoConfig2.getTrialTime();
                LongRange longRangeZk1 = paymentInfoSettingActivity.j4().Zk1();
                long first = longRangeZk1.getFirst();
                if (trialTime <= longRangeZk1.getLast() && first <= trialTime) {
                    paymentInfoSettingActivity.j4().p.setValue(Integer.valueOf((int) paidVideoConfig2.getTrialTime()));
                    paymentInfoSettingActivity.j4().x = paidVideoConfig2.getTrialStartTime();
                    paymentInfoSettingActivity.j4().y = paidVideoConfig2.getTrialStartTime() + paidVideoConfig2.getTrialTime();
                    paymentInfoSettingActivity.j4().o = (int) paidVideoConfig2.getTrialTime();
                    paymentInfoSettingActivity.j4().z = paidVideoConfig2.getTrialStartTime();
                    paymentInfoSettingActivity.j4().A = paidVideoConfig2.getTrialStartTime() + paidVideoConfig2.getTrialTime();
                    paymentInfoSettingActivity.j4().g.postValue(C0QY6.LIZ(paymentInfoSettingActivity.j4().o));
                } else {
                    CreativeStyleToastFactory.LIZLLL(paymentInfoSettingActivity, "当前视频时长无法使用历史试看配置，请手动填写", CreativeStyleToastFactory.ToastScene.PUBLISH);
                }
            }
            if (PaymentFreeEnable.LIZ() && (authorSettingData = paymentInfoSettingActivity.f12489m) != null && (paidVideoConfig = authorSettingData.getPaidVideoConfig()) != null && (payMode = paidVideoConfig.getPayMode()) != null) {
                int iIntValue = payMode.intValue();
                if (iIntValue == paymentInfoSettingActivity.p) {
                    paymentInfoSettingActivity.j4().a.postValue(paymentInfoSettingActivity.h4());
                    paymentInfoSettingActivity.j4().b.postValue(0);
                } else if (iIntValue == paymentInfoSettingActivity.q) {
                    PaymentSettingEnterParam paymentSettingEnterParam = paymentInfoSettingActivity.e;
                    if (paymentSettingEnterParam != null && paymentSettingEnterParam.z) {
                        paymentInfoSettingActivity.j4().a.postValue(paymentInfoSettingActivity.k4());
                        paymentInfoSettingActivity.j4().b.postValue(2);
                    } else {
                        CreativeStyleToastFactory.LIZLLL(paymentInfoSettingActivity, "付费模式填充失败，请手动选择", CreativeStyleToastFactory.ToastScene.PUBLISH);
                    }
                } else if (iIntValue == paymentInfoSettingActivity.r) {
                    paymentInfoSettingActivity.j4().a.postValue(paymentInfoSettingActivity.l4());
                    paymentInfoSettingActivity.j4().b.postValue(1);
                }
            }
            ((PaymentInfoSettingActivity) aCListenerS41S0200000_29.l1).r4("click_here_to_fill_btn");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS41S0200000_29.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.pay.PaymentInfoSettingActivity$bindRecoverHistoryConfig$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_shortvideo_payment_PaymentInfoSettingActivity$bindRecoverHistoryConfig$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$31(ACListenerS41S0200000_29 aCListenerS41S0200000_29, View view) {
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS41S0200000_29.l0)) {
            final NewInfiniSubtitleScene newInfiniSubtitleScene = (NewInfiniSubtitleScene) aCListenerS41S0200000_29.l1;
            newInfiniSubtitleScene.getUiActions().LJJJJLL.invoke("click_batch_edit");
            newInfiniSubtitleScene.getUiActions().LJJIIJZLJL.invoke();
            newInfiniSubtitleScene.getUiActions().LJJIIJ.invoke();
            SubtitleEditLayout subtitleEditLayout = newInfiniSubtitleScene.V0;
            if (subtitleEditLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("editAllSubtitleLayoutContainer");
                subtitleEditLayout = null;
            }
            subtitleEditLayout.setData(newInfiniSubtitleScene.getUiActions().LJJIL.invoke());
            SubtitleEditLayout subtitleEditLayout2 = newInfiniSubtitleScene.V0;
            if (subtitleEditLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("editAllSubtitleLayoutContainer");
                subtitleEditLayout2 = null;
            }
            Activity activityRequireActivity = newInfiniSubtitleScene.requireActivity();
            Intrinsics.checkNotNullExpressionValue(activityRequireActivity, "requireActivity(...)");
            subtitleEditLayout2.setKeyBoardListener(C0S3X.LIZ(activityRequireActivity));
            final SubtitleEditLayout subtitleEditLayout3 = newInfiniSubtitleScene.V0;
            if (subtitleEditLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("editAllSubtitleLayoutContainer");
                subtitleEditLayout3 = null;
            }
            subtitleEditLayout3.k = false;
            subtitleEditLayout3.setVisibility(0);
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(subtitleEditLayout3, "translationY", subtitleEditLayout3.getHeight(), 0.0f);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(objectAnimatorOfFloat);
            animatorSet.setDuration(300L);
            animatorSet.start();
            C1363400lTT c1363400lTT = subtitleEditLayout3.i;
            if (c1363400lTT != null) {
                c1363400lTT.LIZIZ(new InterfaceC1363420lTV() { // from class: X.0lhi
                    @Override // X.InterfaceC1363420lTV
                    public final void keyBoardModify(int i) {
                    }

                    @Override // X.InterfaceC1363420lTV
                    public final void keyBoardHide(int i) {
                        SubtitleEditLayout subtitleEditLayout4 = subtitleEditLayout3;
                        if (subtitleEditLayout4.j != null) {
                            StyleRecyclerView styleRecyclerView = subtitleEditLayout4.f;
                            if (styleRecyclerView == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("subtitleRv");
                                styleRecyclerView = null;
                            }
                            C05TW c05tw = subtitleEditLayout3.j;
                            Intrinsics.checkNotNull(c05tw);
                            styleRecyclerView.removeItemDecoration(c05tw);
                            subtitleEditLayout3.j = null;
                        }
                    }

                    /* JADX WARN: Type inference failed for: r0v1, types: [X.05TW] */
                    @Override // X.InterfaceC1363420lTV
                    public final void keyBoardShow(int i) {
                        SubtitleEditLayout subtitleEditLayout4 = subtitleEditLayout3;
                        if (subtitleEditLayout4.j == null) {
                            subtitleEditLayout4.j = new RecyclerView.ItemDecoration(i) { // from class: X.05TW
                                public final int a = 0;
                                public final int b;

                                {
                                    this.b = i;
                                }

                                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                                public final void getItemOffsets(Rect outRect, View view2, RecyclerView parent, RecyclerView.State state) {
                                    RecyclerView.LayoutManager layoutManager;
                                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                                    Intrinsics.checkNotNullParameter(view2, "view");
                                    Intrinsics.checkNotNullParameter(parent, "parent");
                                    Intrinsics.checkNotNullParameter(state, "state");
                                    int childAdapterPosition = parent.getChildAdapterPosition(view2);
                                    if (childAdapterPosition == 0) {
                                        outRect.top = this.a;
                                    }
                                    RecyclerView.LayoutManager layoutManager2 = parent.getLayoutManager();
                                    if (layoutManager2 != null && Integer.valueOf(layoutManager2.getItemCount() - 1) != null && (layoutManager = parent.getLayoutManager()) != null && childAdapterPosition == layoutManager.getItemCount() - 1) {
                                        outRect.bottom = this.b;
                                    }
                                }
                            };
                            StyleRecyclerView styleRecyclerView = subtitleEditLayout3.f;
                            C1372310lhq c1372310lhq = null;
                            if (styleRecyclerView == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("subtitleRv");
                                styleRecyclerView = null;
                            }
                            C05TW c05tw = subtitleEditLayout3.j;
                            Intrinsics.checkNotNull(c05tw);
                            styleRecyclerView.addItemDecoration(c05tw);
                            StyleRecyclerView styleRecyclerView2 = subtitleEditLayout3.f;
                            if (styleRecyclerView2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("subtitleRv");
                                styleRecyclerView2 = null;
                            }
                            RecyclerView.LayoutManager layoutManager = styleRecyclerView2.getLayoutManager();
                            Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
                            C1372310lhq c1372310lhq2 = subtitleEditLayout3.g;
                            if (c1372310lhq2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("subtitleAdapter");
                            } else {
                                c1372310lhq = c1372310lhq2;
                            }
                            linearLayoutManager.scrollToPositionWithOffset(c1372310lhq.a, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 100, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                        }
                    }
                });
            }
            int iIntValue = newInfiniSubtitleScene.getUiActions().LJJJJLI.invoke().intValue();
            SubtitleEditLayout subtitleEditLayout4 = newInfiniSubtitleScene.V0;
            if (subtitleEditLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("editAllSubtitleLayoutContainer");
                subtitleEditLayout4 = null;
            }
            C1372310lhq c1372310lhq = subtitleEditLayout4.g;
            if (c1372310lhq == null) {
                Intrinsics.throwUninitializedPropertyAccessException("subtitleAdapter");
                c1372310lhq = null;
            }
            c1372310lhq.LLLLJI(iIntValue);
            SubtitleEditLayout subtitleEditLayout5 = newInfiniSubtitleScene.V0;
            if (subtitleEditLayout5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("editAllSubtitleLayoutContainer");
                subtitleEditLayout5 = null;
            }
            subtitleEditLayout5.setListener(new InterfaceC1372250lhk() { // from class: X.0lhP
                @Override // X.InterfaceC1372250lhk
                public final void pause() {
                    newInfiniSubtitleScene.getUiActions().LJJIIJ.invoke();
                }

                @Override // X.InterfaceC1372250lhk
                public final void onCancel() {
                    newInfiniSubtitleScene.getUiActions().LJJIIZ.invoke();
                    C1372070lhS c1372070lhS = newInfiniSubtitleScene.q;
                    C1372070lhS c1372070lhS2 = null;
                    if (c1372070lhS == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("subtitleContentAdapter");
                        c1372070lhS = null;
                    }
                    c1372070lhS.LLLLJI(newInfiniSubtitleScene.getUiActions().LJJIZ.invoke());
                    C1372070lhS c1372070lhS3 = newInfiniSubtitleScene.q;
                    if (c1372070lhS3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("subtitleContentAdapter");
                    } else {
                        c1372070lhS2 = c1372070lhS3;
                    }
                    c1372070lhS2.notifyDataSetChanged();
                    if (newInfiniSubtitleScene.getUiActions().LJJJJI.invoke().booleanValue()) {
                        newInfiniSubtitleScene.LLLLLZ(false);
                        newInfiniSubtitleScene.getUiActions().LJJJJJL.invoke();
                    }
                }

                @Override // X.InterfaceC1372250lhk
                public final void LIZ(UtteranceWithWords line) {
                    Intrinsics.checkNotNullParameter(line, "line");
                    newInfiniSubtitleScene.getUiActions().LJJIJIL.invoke(line);
                }

                @Override // X.InterfaceC1372250lhk
                public final void LJ(ArrayList<UtteranceWithWords> dumpList) {
                    Intrinsics.checkNotNullParameter(dumpList, "dumpList");
                    newInfiniSubtitleScene.getUiActions().LJIILL.invoke(dumpList);
                    newInfiniSubtitleScene.getUiActions().LJJIIZ.invoke();
                }

                @Override // X.InterfaceC1372250lhk
                public final void LIZJ(UtteranceWithWords line) {
                    Intrinsics.checkNotNullParameter(line, "line");
                    newInfiniSubtitleScene.getUiActions().LJJIJLIJ.invoke(line);
                    C1372070lhS c1372070lhS = newInfiniSubtitleScene.q;
                    if (c1372070lhS == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("subtitleContentAdapter");
                        c1372070lhS = null;
                    }
                    c1372070lhS.notifyDataSetChanged();
                }

                @Override // X.InterfaceC1372250lhk
                public final void LIZLLL(int i) {
                    Function2<Boolean, Boolean, Unit> function2 = newInfiniSubtitleScene.getUiActions().LJJJJZ;
                    SubtitleEditLayout subtitleEditLayout6 = newInfiniSubtitleScene.V0;
                    C1372070lhS c1372070lhS = null;
                    if (subtitleEditLayout6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("editAllSubtitleLayoutContainer");
                        subtitleEditLayout6 = null;
                    }
                    function2.invoke(Boolean.valueOf(subtitleEditLayout6.k), Boolean.TRUE);
                    C1372070lhS c1372070lhS2 = newInfiniSubtitleScene.q;
                    if (c1372070lhS2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("subtitleContentAdapter");
                        c1372070lhS2 = null;
                    }
                    c1372070lhS2.LLLLJI(newInfiniSubtitleScene.getUiActions().LJJIZ.invoke());
                    C1372070lhS c1372070lhS3 = newInfiniSubtitleScene.q;
                    if (c1372070lhS3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("subtitleContentAdapter");
                    } else {
                        c1372070lhS = c1372070lhS3;
                    }
                    c1372070lhS.notifyDataSetChanged();
                    UtteranceWithWords utteranceWithWords = (UtteranceWithWords) CollectionsKt___CollectionsKt.getOrNull(newInfiniSubtitleScene.getUiStates().getState().LJIIIIZZ, i);
                    if (utteranceWithWords != null) {
                        NewInfiniSubtitleScene newInfiniSubtitleScene2 = newInfiniSubtitleScene;
                        int iIndexOf = newInfiniSubtitleScene2.getUiStates().getState().LJII.indexOf(utteranceWithWords);
                        if (utteranceWithWords.getText().length() == 0) {
                            newInfiniSubtitleScene2.getUiActions().LJJIJIIJI.invoke(utteranceWithWords);
                        }
                        if (iIndexOf != -1) {
                            newInfiniSubtitleScene2.H0 = iIndexOf;
                            if (!newInfiniSubtitleScene2.getUiActions().LJJJJIZL.invoke().booleanValue()) {
                                newInfiniSubtitleScene2.getUiActions().LJJI.invoke(Integer.valueOf(newInfiniSubtitleScene2.H0));
                                newInfiniSubtitleScene2.LLLIILIL();
                            }
                        }
                    }
                    newInfiniSubtitleScene.getUiActions().LJJIIZ.invoke();
                    if (newInfiniSubtitleScene.getUiActions().LJJJJI.invoke().booleanValue()) {
                        newInfiniSubtitleScene.LLLLLZ(false);
                        newInfiniSubtitleScene.getUiActions().LJJJJJL.invoke();
                    }
                }

                @Override // X.InterfaceC1372250lhk
                public final void LJFF(long j, long j2) {
                    newInfiniSubtitleScene.getUiActions().LJJIII.invoke(Long.valueOf(j), Long.valueOf(j2));
                }

                @Override // X.InterfaceC1372250lhk
                public final void LIZIZ(UtteranceWithWords preItem, UtteranceWithWords currentItem) {
                    Intrinsics.checkNotNullParameter(preItem, "preItem");
                    Intrinsics.checkNotNullParameter(currentItem, "currentItem");
                    newInfiniSubtitleScene.getUiActions().LJJIJL.invoke(preItem, currentItem);
                    C1372070lhS c1372070lhS = newInfiniSubtitleScene.q;
                    if (c1372070lhS == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("subtitleContentAdapter");
                        c1372070lhS = null;
                    }
                    c1372070lhS.notifyDataSetChanged();
                }
            });
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS41S0200000_29.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.sub9.ui.v2.NewInfiniSubtitleScene$initView$$inlined$setDebounceClickListener$6", "com_ss_android_ugc_aweme_tools_infini_subtitle_ui_v2_NewInfiniSubtitleScene$initView$$inlined$setDebounceClickListener$6_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$7(ACListenerS41S0200000_29 aCListenerS41S0200000_29, View view) {
        String fakeId;
        String itemId;
        String itemId2;
        String publishId;
        String publishId2;
        aCListenerS41S0200000_29.getClass();
        DuxTextView duxTextView = (DuxTextView) aCListenerS41S0200000_29.l0;
        DuxImageView duxImageView = (DuxImageView) aCListenerS41S0200000_29.l1;
        String simpleName = null;
        if (duxTextView != null && duxImageView != null) {
            AFLambdaS327S0000000_29 aFLambdaS327S0000000_29 = AFLambdaS327S0000000_29.get$arr$(214);
            ALambdaS526S0200000_1 aLambdaS526S0200000_1 = new ALambdaS526S0200000_1(duxTextView, duxImageView, 20);
            ALambdaS529S0200000_4 aLambdaS529S0200000_4 = new ALambdaS529S0200000_4(duxTextView, duxImageView, 19);
            NotesInfo notesInfo = C1406910mbe.LIZIZ;
            if (notesInfo != null) {
                fakeId = notesInfo.getFakeId();
            } else {
                fakeId = null;
            }
            if (StringExtKt.isNotNullOrEmpty(fakeId)) {
                NotesInfo notesInfo2 = C1406910mbe.LIZIZ;
                if (notesInfo2 != null) {
                    publishId = notesInfo2.getPublishId();
                } else {
                    publishId = null;
                }
                if (MomentDeleteUtils.LIZJ(NotesDataCenter.LJFF(publishId))) {
                    DuxToast.showText(duxTextView.getContext(), R.string.__res_0x7f112e33);
                } else {
                    aLambdaS526S0200000_1.invoke();
                    NotesInfo notesInfo3 = C1406910mbe.LIZIZ;
                    if (notesInfo3 != null) {
                        publishId2 = notesInfo3.getPublishId();
                    } else {
                        publishId2 = null;
                    }
                    MomentDeleteUtils.LIZ(NotesDataCenter.LJFF(publishId2), new ALambdaS860S0100000_29(aFLambdaS327S0000000_29, (Function0<Unit>) 195));
                    C1406910mbe.LIZJ();
                }
            } else if (!NetworkUtils.isNetworkAvailable(duxImageView.getContext())) {
                DuxToast.showText(duxTextView.getContext(), R.string.__res_0x7f112e32);
            } else {
                NotesInfo notesInfo4 = C1406910mbe.LIZIZ;
                if (notesInfo4 != null) {
                    itemId = notesInfo4.getItemId();
                } else {
                    itemId = null;
                }
                if (StringExtKt.isNotNullOrEmpty(itemId)) {
                    aLambdaS526S0200000_1.invoke();
                    NotesInfo notesInfo5 = C1406910mbe.LIZIZ;
                    if (notesInfo5 == null || (itemId2 = notesInfo5.getItemId()) == null) {
                        itemId2 = "";
                    }
                    MomentDeleteUtils.LIZIZ(new ALambdaS913S0100000_29(aFLambdaS327S0000000_29, (Function0<Unit>) 269), itemId2, new ALambdaS860S0100000_29(aLambdaS529S0200000_4, (Function0<Unit>) 196));
                    C1406910mbe.LIZJ();
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS41S0200000_29.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.not8.pa.NotesQuickActionPanel$getContentView$1$4$1", "com_ss_android_ugc_aweme_closefriends_notes_panel_NotesQuickActionPanel$getContentView$1$4$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$26(ACListenerS41S0200000_29 aCListenerS41S0200000_29, View view) {
        String simpleName;
        int iIntValue;
        long jLongValue;
        long jLongValue2;
        long jLongValue3;
        long jLongValue4;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS41S0200000_29.l0) && !((BottomBtnPresenter) aCListenerS41S0200000_29.l1).LLJJL().l) {
            Integer value = ((BottomBtnPresenter) aCListenerS41S0200000_29.l1).LLJL().p.getValue();
            if (value != null && value.intValue() > 0) {
                if (((BottomBtnPresenter) aCListenerS41S0200000_29.l1).LLJLIL()) {
                    C1389190m94 c1389190m94LLJL = ((BottomBtnPresenter) aCListenerS41S0200000_29.l1).LLJL();
                    Integer value2 = ((BottomBtnPresenter) aCListenerS41S0200000_29.l1).LLJL().p.getValue();
                    if (value2 != null) {
                        iIntValue = value2.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    c1389190m94LLJL.o = iIntValue;
                    C1389190m94 c1389190m94LLJL2 = ((BottomBtnPresenter) aCListenerS41S0200000_29.l1).LLJL();
                    Long value3 = ((BottomBtnPresenter) aCListenerS41S0200000_29.l1).LLJJL().g.getValue();
                    if (value3 != null) {
                        jLongValue = value3.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    c1389190m94LLJL2.z = jLongValue;
                    C1389190m94 c1389190m94LLJL3 = ((BottomBtnPresenter) aCListenerS41S0200000_29.l1).LLJL();
                    Long value4 = ((BottomBtnPresenter) aCListenerS41S0200000_29.l1).LLJJL().h.getValue();
                    if (value4 != null) {
                        jLongValue2 = value4.longValue();
                    } else {
                        jLongValue2 = 0;
                    }
                    c1389190m94LLJL3.A = jLongValue2;
                    if (PreviewTimeConfigStyle.LIZ()) {
                        if (((BottomBtnPresenter) aCListenerS41S0200000_29.l1).LLJL().z >= 0 && ((BottomBtnPresenter) aCListenerS41S0200000_29.l1).LLJL().A >= 0) {
                            ((BottomBtnPresenter) aCListenerS41S0200000_29.l1).LLJL().g.postValue(C0QY6.LIZ((int) (((BottomBtnPresenter) aCListenerS41S0200000_29.l1).LLJL().A - ((BottomBtnPresenter) aCListenerS41S0200000_29.l1).LLJL().z)));
                        }
                    } else if (((BottomBtnPresenter) aCListenerS41S0200000_29.l1).LLJL().o > 0) {
                        ((BottomBtnPresenter) aCListenerS41S0200000_29.l1).LLJL().g.postValue(C0QY6.LIZ(((BottomBtnPresenter) aCListenerS41S0200000_29.l1).LLJL().o));
                    }
                    C1389190m94 c1389190m94LLJL4 = ((BottomBtnPresenter) aCListenerS41S0200000_29.l1).LLJL();
                    Long value5 = ((BottomBtnPresenter) aCListenerS41S0200000_29.l1).LLJJL().g.getValue();
                    if (value5 != null) {
                        jLongValue3 = value5.longValue();
                    } else {
                        jLongValue3 = 0;
                    }
                    c1389190m94LLJL4.x = jLongValue3;
                    C1389190m94 c1389190m94LLJL5 = ((BottomBtnPresenter) aCListenerS41S0200000_29.l1).LLJL();
                    Long value6 = ((BottomBtnPresenter) aCListenerS41S0200000_29.l1).LLJJL().h.getValue();
                    if (value6 != null) {
                        jLongValue4 = value6.longValue();
                    } else {
                        jLongValue4 = 0;
                    }
                    c1389190m94LLJL5.y = jLongValue4;
                    if (((BottomBtnPresenter) aCListenerS41S0200000_29.l1).LLJL().r == TrialTimeType.CLOSE) {
                        ((BottomBtnPresenter) aCListenerS41S0200000_29.l1).LLJL().al1(TrialTimeType.RECOMMEND);
                    }
                    ((BottomBtnPresenter) aCListenerS41S0200000_29.l1).LLJJL().f3312m.postValue(0L);
                } else {
                    ((BottomBtnPresenter) aCListenerS41S0200000_29.l1).LLJJL().f3312m.postValue(0L);
                }
                BottomBtnPresenter bottomBtnPresenter = (BottomBtnPresenter) aCListenerS41S0200000_29.l1;
                bottomBtnPresenter.getClass();
                CreativeMonitorExperiment.LJII("paidvideo_edit_sub_page_click", new ALambdaS154S1100000_29(bottomBtnPresenter, "finish", 12));
                if (PreviewTimeConfigStyle.LIZ()) {
                    BottomBtnPresenter bottomBtnPresenter2 = (BottomBtnPresenter) aCListenerS41S0200000_29.l1;
                    bottomBtnPresenter2.getClass();
                    CreativeMonitorExperiment.LJII("click_confirm_save_button", new ALambdaS913S0100000_29(bottomBtnPresenter2, MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID));
                }
            } else {
                CreativeStyleToastFactory.LIZLLL(((BottomBtnPresenter) aCListenerS41S0200000_29.l1).getQContext().context(), C817760Vvn.LJFF(R.string.__res_0x7f116660), CreativeStyleToastFactory.ToastScene.PUBLISH);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS41S0200000_29.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.pay.pre.BottomBtnPresenter$onBind$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_shortvideo_payment_presenter_BottomBtnPresenter$onBind$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS41S0200000_29(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
