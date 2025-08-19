package Y;

import X.AbstractC930990aE2;
import X.C08MK;
import X.C0M4N;
import X.C0Q7I;
import X.C0XNL;
import X.C0YXF;
import X.C1133404Or;
import X.C1442240nWd;
import X.C1456350ntO;
import X.C1457080nuZ;
import X.C1457430nv8;
import X.C1480900oWz;
import X.C1487900oiH;
import X.C1566205xx;
import X.C16027069e;
import X.C1621630sBy;
import X.C1684220tov;
import X.C1686790tt4;
import X.C1929207aJ;
import X.C1929307aK;
import X.C21629419e5;
import X.C2184631AVe;
import X.C2184731AVo;
import X.C2359291HGy;
import X.C264100AGn;
import X.C274780Aj3;
import X.C828130WTw;
import X.C913740ZmD;
import X.C913900ZmT;
import X.C913940ZmX;
import X.C915170ZoW;
import X.C915180ZoX;
import X.C915700ZpN;
import X.C916490Zqe;
import X.C916540Zqj;
import X.C917410Zs8;
import X.C920120ZwV;
import X.C920310Zwo;
import X.C921650Zyy;
import X.C922370a08;
import X.C925450a56;
import X.C925570a5I;
import X.C927180a7t;
import X.C929660aBt;
import X.C929670aBu;
import X.C930410aD6;
import X.C930660aDV;
import X.C930680aDX;
import X.C930690aDY;
import X.C930740aDd;
import X.C930750aDe;
import X.C930870aDq;
import X.C931860aFR;
import X.C941020aUD;
import X.C942210aW8;
import X.C942220aW9;
import X.C950560ajb;
import X.C956780atd;
import X.InterfaceC1162304Zu;
import X.InterfaceC1162704Zy;
import X.InterfaceC1480980oX7;
import X.InterfaceC1616790s4A;
import X.InterfaceC1666960tN5;
import X.InterfaceC1684230tow;
import X.InterfaceC1684290tp2;
import X.InterfaceC2238708j8;
import X.InterfaceC909370ZfA;
import X.InterfaceC913090ZlA;
import X.InterfaceC917280Zrv;
import X.InterfaceC921980ZzV;
import X.InterfaceC931010aE4;
import X.InterfaceC931920aFX;
import X.InterfaceC934300aJN;
import X.InterfaceC946280ach;
import X.InterfaceC957380aub;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.Editable;
import android.text.SpannableString;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.format.live.rips.interaction.cleanscreen.input.EmojiEditText;
import com.bytedance.android.format.live.rips.interaction.cleanscreen.input.FormatLiveInputUI;
import com.bytedance.android.format.live.rips.interaction.cleanscreen.input.FormatSoftInputDialog;
import com.bytedance.android.live.ai.impl.recognition.nlp.NlpRecognizeManager;
import com.bytedance.android.live.base.model.ModelUtilsKt;
import com.bytedance.android.live.base.model.feedback.FeedbackCard;
import com.bytedance.android.live.base.model.feedback.Option;
import com.bytedance.android.live.base.model.feedback.Question;
import com.bytedance.android.live.base.model.feedback.RoomCardStruct;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.broadcast.api.BroadcastUserApi;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.pivot.impl.common.FullExpandedView;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.utils.LiveBroadcastBaseClient;
import com.bytedance.android.live.broadcast.widget.PreviewMediaAlertWidget;
import com.bytedance.android.live.broadcastgame.opengame.service.AudienceMiniGameIntroCardService;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.core.monitor.trace.TraceMonitor;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.profile.NewLiveProfileDialogFragment;
import com.bytedance.android.live.profile.monitor.EventType;
import com.bytedance.android.live.profile.monitor.ProfileMonitor;
import com.bytedance.android.live.profile.p008enum.ProfileMode;
import com.bytedance.android.live.profile.ui.component.ProfileButtonAreaComponent;
import com.bytedance.android.live.profile.ui.component.ProfileCommonComponent;
import com.bytedance.android.live.room.ILiveSDKService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.announcement.highlight.AnnouncementHighlightAnchorWidget;
import com.bytedance.android.livesdk.announcement.highlight.AnnouncementHighlightAnchorWidgetOpt;
import com.bytedance.android.livesdk.feedback.api.IFeedbackApi;
import com.bytedance.android.livesdk.feedback.view.feedback.SmallCardPreviewFeedback;
import com.bytedance.android.livesdk.feedback.view.preview.SmallCardReplaceViewGroup;
import com.bytedance.android.livesdk.floatview.VideoFloatWindowView;
import com.bytedance.android.livesdk.interactivity.roomintro.v2.RoomIntroDataSource;
import com.bytedance.android.livesdk.interactivity.roomintro.view.RoomIntroDialogV2;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.log.model.LiveVSLog;
import com.bytedance.android.livesdk.utils.DoubleClickUtil;
import com.bytedance.android.livesdk.wrds.syncdata.highlight.HighlightItem;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.announcement.IAnnouncementService;
import com.bytedance.android.livesdkapi.announcement.OpenAnnounceBaseConfig;
import com.bytedance.android.livesdkapi.announcement.OpenAnnounceChooseConfig;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IThemeShowArea;
import com.bytedance.android.livesdkapi.depend.model.live.episode.AlbumItem;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeVideo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeVideoModelContainer;
import com.bytedance.android.livesdkapi.feedback.ILiveFeedbackService;
import com.bytedance.android.livesdkapi.model.InnerContextEntity;
import com.bytedance.android.livesdkapi.paidlive.IPaidLivePresenter;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ug.expore.widget.refactor.FloatGuideVideoPlayerManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.livesdk.preview.enter.EnterRoomManager;
import com.bytedance.livesdk.preview.merge.MergeDataContext;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.livesdk.profile.VSProgramListFragment;
import com.bytedance.livesdk.profile.view.VSProgramAdapter;
import com.bytedance.livesdk.profile.view.viewholder.VSLivePreviewViewHolder;
import com.bytedance.livesdk.profile.viewmodel.VSProgramViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.mime.MultipartTypedOutput;
import com.bytedance.retrofit2.mime.TypedFile;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.feed.experiments.LiveSearchAdFixOpt;
import com.ss.android.ugc.aweme.feed.feedtypeconfig.LiveFeedTypeConfigKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.PreviewEnterLiveEvent;
import com.ss.android.ugc.aweme.feed.viewholder.FormatLivePlayerViewHolder;
import com.ss.android.ugc.aweme.feed.widget.DetailPreviewStatusManager;
import com.ss.android.ugc.aweme.feed.widget.LivePreviewGuideWidget;
import com.ss.android.ugc.aweme.feed.widget.LivePreviewLabelWidget;
import com.ss.android.ugc.aweme.feed.widget.LiveVoipPreviewLandScapeWidget;
import com.ss.android.ugc.aweme.feed.widget.bottomguide.BottomGuideWidget;
import com.ss.android.ugc.aweme.feed.widget.bottomsearch.PreviewBottomUniversalSearchWidget;
import com.ss.android.ugc.aweme.feed.widget.enterguidearea.view.LiveExtraLandscapeAndCleanScreenGuideView;
import com.ss.android.ugc.aweme.feed.widget.entertip.LivePreviewGuideTipWidget;
import com.ss.android.ugc.aweme.feed.widget.interactwidget.PreviewInteractLikeWidget;
import com.ss.android.ugc.aweme.header.RelatedSearchAdCommentHeaderView;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.live.FansRedPacketLogUtils;
import com.ss.android.ugc.aweme.live.log.LiveLogParam;
import com.ss.android.ugc.aweme.live.log.LiveLogParamUtilKt;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.videocover.presenter.VideoSwitchModePresenter;
import com.ss.android.ugc.aweme.sticker.InteractStickerParams;
import com.ss.android.ugc.aweme.sticker.data.LiveNoticeStruct;
import com.ss.android.ugc.aweme.sticker.live.LiveInteractStickerView;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt;
import com.ss.android.ugc.aweme.xtab.newtab.util.LiveChannelLogger;
import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.LiveTabFeedCommonViewModel;
import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.RevisitAreaBizTag;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import defpackage.v2;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public class ACListenerS59S0100000_22 implements View.OnClickListener {
    public final int $t;
    public Object l0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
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
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                onClick$38(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                onClick$39(this, view);
                break;
            case 40:
                onClick$40(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                onClick$41(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                onClick$42(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                onClick$43(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                onClick$44(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                onClick$45(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                onClick$46(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                onClick$47(this, view);
                break;
            case 48:
                onClick$48(this, view);
                break;
            case 49:
                onClick$49(this, view);
                break;
            case 50:
                onClick$50(this, view);
                break;
        }
    }

    public ACListenerS59S0100000_22(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onClick$0(ACListenerS59S0100000_22 aCListenerS59S0100000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS59S0100000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS59S0100000_22.class.getName());
            LIZ$0(aCListenerS59S0100000_22, view);
        }
    }

    public static final void onClick$1(ACListenerS59S0100000_22 aCListenerS59S0100000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS59S0100000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS59S0100000_22.class.getName());
            LIZ$1(aCListenerS59S0100000_22, view);
        }
    }

    public static final void onClick$10(ACListenerS59S0100000_22 aCListenerS59S0100000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$10(aCListenerS59S0100000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS59S0100000_22.class.getName());
            LIZ$10(aCListenerS59S0100000_22, view);
        }
    }

    public static final void onClick$11(ACListenerS59S0100000_22 aCListenerS59S0100000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$11(aCListenerS59S0100000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS59S0100000_22.class.getName());
            LIZ$11(aCListenerS59S0100000_22, view);
        }
    }

    public static final void onClick$12(ACListenerS59S0100000_22 aCListenerS59S0100000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$12(aCListenerS59S0100000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS59S0100000_22.class.getName());
            LIZ$12(aCListenerS59S0100000_22, view);
        }
    }

    public static final void onClick$13(ACListenerS59S0100000_22 aCListenerS59S0100000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$13(aCListenerS59S0100000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS59S0100000_22.class.getName());
            LIZ$13(aCListenerS59S0100000_22, view);
        }
    }

    public static final void onClick$14(ACListenerS59S0100000_22 aCListenerS59S0100000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$14(aCListenerS59S0100000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS59S0100000_22.class.getName());
            LIZ$14(aCListenerS59S0100000_22, view);
        }
    }

    public static final void onClick$15(ACListenerS59S0100000_22 aCListenerS59S0100000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$15(aCListenerS59S0100000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS59S0100000_22.class.getName());
            LIZ$15(aCListenerS59S0100000_22, view);
        }
    }

    public static final void onClick$16(ACListenerS59S0100000_22 aCListenerS59S0100000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$16(aCListenerS59S0100000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS59S0100000_22.class.getName());
            LIZ$16(aCListenerS59S0100000_22, view);
        }
    }

    public static final void onClick$17(ACListenerS59S0100000_22 aCListenerS59S0100000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$17(aCListenerS59S0100000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS59S0100000_22.class.getName());
            LIZ$17(aCListenerS59S0100000_22, view);
        }
    }

    public static final void onClick$18(ACListenerS59S0100000_22 aCListenerS59S0100000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$18(aCListenerS59S0100000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS59S0100000_22.class.getName());
            LIZ$18(aCListenerS59S0100000_22, view);
        }
    }

    public static final void onClick$19(ACListenerS59S0100000_22 aCListenerS59S0100000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$19(aCListenerS59S0100000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS59S0100000_22.class.getName());
            LIZ$19(aCListenerS59S0100000_22, view);
        }
    }

    public static final void onClick$2(ACListenerS59S0100000_22 aCListenerS59S0100000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS59S0100000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS59S0100000_22.class.getName());
            LIZ$2(aCListenerS59S0100000_22, view);
        }
    }

    public static final void onClick$20(ACListenerS59S0100000_22 aCListenerS59S0100000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$20(aCListenerS59S0100000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS59S0100000_22.class.getName());
            LIZ$20(aCListenerS59S0100000_22, view);
        }
    }

    public static final void onClick$21(ACListenerS59S0100000_22 aCListenerS59S0100000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$21(aCListenerS59S0100000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS59S0100000_22.class.getName());
            LIZ$21(aCListenerS59S0100000_22, view);
        }
    }

    public static final void onClick$22(ACListenerS59S0100000_22 aCListenerS59S0100000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$22(aCListenerS59S0100000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS59S0100000_22.class.getName());
            LIZ$22(aCListenerS59S0100000_22, view);
        }
    }

    public static final void onClick$23(ACListenerS59S0100000_22 aCListenerS59S0100000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$23(aCListenerS59S0100000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS59S0100000_22.class.getName());
            LIZ$23(aCListenerS59S0100000_22, view);
        }
    }

    public static final void onClick$24(ACListenerS59S0100000_22 aCListenerS59S0100000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$24(aCListenerS59S0100000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS59S0100000_22.class.getName());
            LIZ$24(aCListenerS59S0100000_22, view);
        }
    }

    public static final void onClick$25(ACListenerS59S0100000_22 aCListenerS59S0100000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$25(aCListenerS59S0100000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS59S0100000_22.class.getName());
            LIZ$25(aCListenerS59S0100000_22, view);
        }
    }

    public static final void onClick$26(ACListenerS59S0100000_22 aCListenerS59S0100000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$26(aCListenerS59S0100000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS59S0100000_22.class.getName());
            LIZ$26(aCListenerS59S0100000_22, view);
        }
    }

    public static final void onClick$27(ACListenerS59S0100000_22 aCListenerS59S0100000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$27(aCListenerS59S0100000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS59S0100000_22.class.getName());
            LIZ$27(aCListenerS59S0100000_22, view);
        }
    }

    public static final void onClick$28(ACListenerS59S0100000_22 aCListenerS59S0100000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$28(aCListenerS59S0100000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS59S0100000_22.class.getName());
            LIZ$28(aCListenerS59S0100000_22, view);
        }
    }

    public static final void onClick$29(ACListenerS59S0100000_22 aCListenerS59S0100000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$29(aCListenerS59S0100000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS59S0100000_22.class.getName());
            LIZ$29(aCListenerS59S0100000_22, view);
        }
    }

    public static final void onClick$3(ACListenerS59S0100000_22 aCListenerS59S0100000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS59S0100000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS59S0100000_22.class.getName());
            LIZ$3(aCListenerS59S0100000_22, view);
        }
    }

    public static final void onClick$30(ACListenerS59S0100000_22 aCListenerS59S0100000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$30(aCListenerS59S0100000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS59S0100000_22.class.getName());
            LIZ$30(aCListenerS59S0100000_22, view);
        }
    }

    public static final void onClick$31(ACListenerS59S0100000_22 aCListenerS59S0100000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$31(aCListenerS59S0100000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS59S0100000_22.class.getName());
            LIZ$31(aCListenerS59S0100000_22, view);
        }
    }

    public static final void onClick$32(ACListenerS59S0100000_22 aCListenerS59S0100000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$32(aCListenerS59S0100000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS59S0100000_22.class.getName());
            LIZ$32(aCListenerS59S0100000_22, view);
        }
    }

    public static final void onClick$33(ACListenerS59S0100000_22 aCListenerS59S0100000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$33(aCListenerS59S0100000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS59S0100000_22.class.getName());
            LIZ$33(aCListenerS59S0100000_22, view);
        }
    }

    public static final void onClick$34(ACListenerS59S0100000_22 aCListenerS59S0100000_22, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$34(aCListenerS59S0100000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS59S0100000_22.class.getName());
            LIZ$34(aCListenerS59S0100000_22, view);
        }
    }

    public static final void onClick$35(ACListenerS59S0100000_22 aCListenerS59S0100000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$35(aCListenerS59S0100000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS59S0100000_22.class.getName());
            LIZ$35(aCListenerS59S0100000_22, view);
        }
    }

    public static final void onClick$36(ACListenerS59S0100000_22 aCListenerS59S0100000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$36(aCListenerS59S0100000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS59S0100000_22.class.getName());
            LIZ$36(aCListenerS59S0100000_22, view);
        }
    }

    public static final void onClick$37(ACListenerS59S0100000_22 aCListenerS59S0100000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$37(aCListenerS59S0100000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS59S0100000_22.class.getName());
            LIZ$37(aCListenerS59S0100000_22, view);
        }
    }

    public static final void onClick$38(ACListenerS59S0100000_22 aCListenerS59S0100000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$38(aCListenerS59S0100000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS59S0100000_22.class.getName());
            LIZ$38(aCListenerS59S0100000_22, view);
        }
    }

    public static final void onClick$39(ACListenerS59S0100000_22 aCListenerS59S0100000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$39(aCListenerS59S0100000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS59S0100000_22.class.getName());
            LIZ$39(aCListenerS59S0100000_22, view);
        }
    }

    public static final void onClick$4(ACListenerS59S0100000_22 aCListenerS59S0100000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS59S0100000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS59S0100000_22.class.getName());
            LIZ$4(aCListenerS59S0100000_22, view);
        }
    }

    public static final void onClick$40(ACListenerS59S0100000_22 aCListenerS59S0100000_22, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$40(aCListenerS59S0100000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS59S0100000_22.class.getName());
            LIZ$40(aCListenerS59S0100000_22, view);
        }
    }

    public static final void onClick$41(ACListenerS59S0100000_22 aCListenerS59S0100000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$41(aCListenerS59S0100000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS59S0100000_22.class.getName());
            LIZ$41(aCListenerS59S0100000_22, view);
        }
    }

    public static final void onClick$42(ACListenerS59S0100000_22 aCListenerS59S0100000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$42(aCListenerS59S0100000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS59S0100000_22.class.getName());
            LIZ$42(aCListenerS59S0100000_22, view);
        }
    }

    public static final void onClick$43(ACListenerS59S0100000_22 aCListenerS59S0100000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$43(aCListenerS59S0100000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS59S0100000_22.class.getName());
            LIZ$43(aCListenerS59S0100000_22, view);
        }
    }

    public static final void onClick$44(ACListenerS59S0100000_22 aCListenerS59S0100000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$44(aCListenerS59S0100000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS59S0100000_22.class.getName());
            LIZ$44(aCListenerS59S0100000_22, view);
        }
    }

    public static final void onClick$45(ACListenerS59S0100000_22 aCListenerS59S0100000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$45(aCListenerS59S0100000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS59S0100000_22.class.getName());
            LIZ$45(aCListenerS59S0100000_22, view);
        }
    }

    public static final void onClick$46(ACListenerS59S0100000_22 aCListenerS59S0100000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$46(aCListenerS59S0100000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS59S0100000_22.class.getName());
            LIZ$46(aCListenerS59S0100000_22, view);
        }
    }

    public static final void onClick$47(ACListenerS59S0100000_22 aCListenerS59S0100000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$47(aCListenerS59S0100000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS59S0100000_22.class.getName());
            LIZ$47(aCListenerS59S0100000_22, view);
        }
    }

    public static final void onClick$48(ACListenerS59S0100000_22 aCListenerS59S0100000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$48(aCListenerS59S0100000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS59S0100000_22.class.getName());
            LIZ$48(aCListenerS59S0100000_22, view);
        }
    }

    public static final void onClick$49(ACListenerS59S0100000_22 aCListenerS59S0100000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$49(aCListenerS59S0100000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS59S0100000_22.class.getName());
            LIZ$49(aCListenerS59S0100000_22, view);
        }
    }

    public static final void onClick$5(ACListenerS59S0100000_22 aCListenerS59S0100000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS59S0100000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS59S0100000_22.class.getName());
            LIZ$5(aCListenerS59S0100000_22, view);
        }
    }

    public static final void onClick$50(ACListenerS59S0100000_22 aCListenerS59S0100000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$50(aCListenerS59S0100000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS59S0100000_22.class.getName());
            LIZ$50(aCListenerS59S0100000_22, view);
        }
    }

    public static final void onClick$6(ACListenerS59S0100000_22 aCListenerS59S0100000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS59S0100000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS59S0100000_22.class.getName());
            LIZ$6(aCListenerS59S0100000_22, view);
        }
    }

    public static final void onClick$7(ACListenerS59S0100000_22 aCListenerS59S0100000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS59S0100000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS59S0100000_22.class.getName());
            LIZ$7(aCListenerS59S0100000_22, view);
        }
    }

    public static final void onClick$8(ACListenerS59S0100000_22 aCListenerS59S0100000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$8(aCListenerS59S0100000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS59S0100000_22.class.getName());
            LIZ$8(aCListenerS59S0100000_22, view);
        }
    }

    public static final void onClick$9(ACListenerS59S0100000_22 aCListenerS59S0100000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$9(aCListenerS59S0100000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS59S0100000_22.class.getName());
            LIZ$9(aCListenerS59S0100000_22, view);
        }
    }

    public static void LIZ$11(ACListenerS59S0100000_22 aCListenerS59S0100000_22, View view) {
        String simpleName = null;
        ((ProfileCommonComponent) aCListenerS59S0100000_22.l0).LIZ.LIZIZ().jb1("avatar", null);
        ProfileCommonComponent profileCommonComponent = (ProfileCommonComponent) aCListenerS59S0100000_22.l0;
        FragmentActivity activity = profileCommonComponent.LIZIZ.getActivity();
        if (activity != null) {
            profileCommonComponent.LIZ.LIZ().Zk1(activity);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS59S0100000_22.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.pr.ui.com3.ProfileCommonComponent$initAvatar$2", "com_bytedance_android_live_profile_ui_component_ProfileCommonComponent$initAvatar$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$12(ACListenerS59S0100000_22 aCListenerS59S0100000_22, View view) {
        String simpleName = null;
        ((ProfileCommonComponent) aCListenerS59S0100000_22.l0).LIZ.LIZIZ().jb1("user_name", null);
        ProfileCommonComponent profileCommonComponent = (ProfileCommonComponent) aCListenerS59S0100000_22.l0;
        FragmentActivity activity = profileCommonComponent.LIZIZ.getActivity();
        if (activity != null) {
            profileCommonComponent.LIZ.LIZ().Zk1(activity);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS59S0100000_22.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.pr.ui.com3.ProfileCommonComponent$initUserName$1", "com_bytedance_android_live_profile_ui_component_ProfileCommonComponent$initUserName$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$18(ACListenerS59S0100000_22 aCListenerS59S0100000_22, View view) {
        String simpleName;
        VideoFloatWindowView videoFloatWindowView = (VideoFloatWindowView) aCListenerS59S0100000_22.l0;
        C913940ZmX c913940ZmX = videoFloatWindowView.n;
        if (c913940ZmX != null) {
            c913940ZmX.LJIIJJI(false, videoFloatWindowView.h, videoFloatWindowView.getContainContext());
        }
        InterfaceC913090ZlA interfaceC913090ZlA = ((VideoFloatWindowView) aCListenerS59S0100000_22.l0).b;
        if (interfaceC913090ZlA != null) {
            interfaceC913090ZlA.onClose();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS59S0100000_22.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.flo2.VideoFloatWindowView$initView$1", "com_bytedance_android_livesdk_floatview_VideoFloatWindowView$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS59S0100000_22 aCListenerS59S0100000_22, View view) {
        String simpleName;
        InterfaceC1616790s4A<Integer> interfaceC1616790s4ABl1;
        aCListenerS59S0100000_22.getClass();
        C1456350ntO.LIZ("live_room");
        C1457080nuZ c1457080nuZ = ((FullExpandedView) aCListenerS59S0100000_22.l0).f5581t;
        if (c1457080nuZ != null && (interfaceC1616790s4ABl1 = c1457080nuZ.bl1()) != null) {
            interfaceC1616790s4ABl1.LIZ(1);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS59S0100000_22.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.bg.gam.fl.v.pivot.im.com.FullExpandedView$onShowFullPanel$8", "com_bytedance_android_live_broadcast_bgbroadcast_game_floatwindow_view_pivot_impl_common_FullExpandedView$onShowFullPanel$8_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$33(ACListenerS59S0100000_22 aCListenerS59S0100000_22, View view) {
        C920120ZwV c920120ZwV;
        InterfaceC2238708j8<C21629419e5> interfaceC2238708j8;
        VHPreviewContext vHPreviewContextEh = ((LiveVoipPreviewLandScapeWidget) aCListenerS59S0100000_22.l0).Eh();
        String simpleName = null;
        if ((vHPreviewContextEh instanceof C920120ZwV) && (c920120ZwV = (C920120ZwV) vHPreviewContextEh) != null && (interfaceC2238708j8 = c920120ZwV.L1) != null) {
            interfaceC2238708j8.onInternalEvent(new C08MK());
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS59S0100000_22.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.LiveVoipPreviewLandScapeWidget$checkShowLandscapeButton$3", "com_ss_android_ugc_aweme_feed_widget_LiveVoipPreviewLandScapeWidget$checkShowLandscapeButton$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$35(ACListenerS59S0100000_22 aCListenerS59S0100000_22, View view) {
        EnterRoomManager enterRoomManager;
        VHPreviewContext previewCont = ((C916490Zqe) aCListenerS59S0100000_22.l0).getPreviewCont();
        String simpleName = null;
        if (previewCont != null && (enterRoomManager = previewCont.q) != null) {
            EnterRoomManager.ExecuteManager executeManager = new EnterRoomManager.ExecuteManager(enterRoomManager);
            executeManager.LIZIZ(new InterfaceC921980ZzV() { // from class: X.0ZpX
                @Override // X.InterfaceC921980ZzV
                public final String tag() {
                    return "clean_screen_enter";
                }

                @Override // X.InterfaceC921980ZzV
                public final void LIZ(Bundle params) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    params.putBoolean("extra_preview_clean_screen_enter", true);
                }
            });
            executeManager.LIZ(null);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS59S0100000_22.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.ent17.v.LiveExtraCleanScreenGuideView$showCleanScreen$1", "com_ss_android_ugc_aweme_feed_widget_enterguidearea_view_LiveExtraCleanScreenGuideView$showCleanScreen$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$36(ACListenerS59S0100000_22 aCListenerS59S0100000_22, View view) {
        EnterRoomManager enterRoomManager;
        VHPreviewContext previewCont = ((LiveExtraLandscapeAndCleanScreenGuideView) aCListenerS59S0100000_22.l0).getPreviewCont();
        String simpleName = null;
        if (previewCont != null && (enterRoomManager = previewCont.q) != null) {
            EnterRoomManager.ExecuteManager executeManager = new EnterRoomManager.ExecuteManager(enterRoomManager);
            executeManager.LIZIZ(new InterfaceC921980ZzV() { // from class: X.0ZpZ
                @Override // X.InterfaceC921980ZzV
                public final String tag() {
                    return "landscape_enter";
                }

                @Override // X.InterfaceC921980ZzV
                public final void LIZ(Bundle params) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    params.putBoolean("extra_preview_lande_scape_enter", true);
                }
            });
            executeManager.LIZ(null);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS59S0100000_22.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.ent17.v.LiveExtraLandscapeAndCleanScreenGuideView$setup4landscape$1", "com_ss_android_ugc_aweme_feed_widget_enterguidearea_view_LiveExtraLandscapeAndCleanScreenGuideView$setup4landscape$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$37(ACListenerS59S0100000_22 aCListenerS59S0100000_22, View view) {
        EnterRoomManager enterRoomManager;
        VHPreviewContext previewCont = ((LiveExtraLandscapeAndCleanScreenGuideView) aCListenerS59S0100000_22.l0).getPreviewCont();
        String simpleName = null;
        if (previewCont != null && (enterRoomManager = previewCont.q) != null) {
            EnterRoomManager.ExecuteManager executeManager = new EnterRoomManager.ExecuteManager(enterRoomManager);
            executeManager.LIZIZ(new InterfaceC921980ZzV() { // from class: X.0ZpY
                @Override // X.InterfaceC921980ZzV
                public final String tag() {
                    return "clean_screen_enter";
                }

                @Override // X.InterfaceC921980ZzV
                public final void LIZ(Bundle params) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    params.putBoolean("extra_preview_clean_screen_enter", true);
                }
            });
            executeManager.LIZ(null);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS59S0100000_22.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.ent17.v.LiveExtraLandscapeAndCleanScreenGuideView$showCleanScreen$1", "com_ss_android_ugc_aweme_feed_widget_enterguidearea_view_LiveExtraLandscapeAndCleanScreenGuideView$showCleanScreen$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$38(ACListenerS59S0100000_22 aCListenerS59S0100000_22, View view) {
        EnterRoomManager enterRoomManager = ((LivePreviewGuideTipWidget) aCListenerS59S0100000_22.l0).Eh().q;
        enterRoomManager.getClass();
        EnterRoomManager.ExecuteManager executeManager = new EnterRoomManager.ExecuteManager(enterRoomManager);
        final LivePreviewGuideTipWidget livePreviewGuideTipWidget = (LivePreviewGuideTipWidget) aCListenerS59S0100000_22.l0;
        executeManager.LIZIZ(new InterfaceC921980ZzV() { // from class: X.0ZpW
            @Override // X.InterfaceC921980ZzV
            public final String tag() {
                livePreviewGuideTipWidget.getClass();
                return "LivePreviewGuideTipWidget";
            }

            @Override // X.InterfaceC921980ZzV
            public final void LIZ(Bundle params) {
                Intrinsics.checkNotNullParameter(params, "params");
                params.putBoolean("enter_room_from_button", true);
            }
        });
        String simpleName = null;
        executeManager.LIZ(null);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS59S0100000_22.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.ent84.LivePreviewGuideTipWidget$onLoad$4", "com_ss_android_ugc_aweme_feed_widget_entertip_LivePreviewGuideTipWidget$onLoad$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$0(ACListenerS59S0100000_22 aCListenerS59S0100000_22, View view) {
        String simpleName;
        aCListenerS59S0100000_22.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Execute Nlp model, text: ");
        sb.append(((C913900ZmT) aCListenerS59S0100000_22.l0).b);
        ToastUtil.centerToast(StringBuilderCache.release(sb));
        C913900ZmT c913900ZmT = (C913900ZmT) aCListenerS59S0100000_22.l0;
        C913740ZmD c913740ZmD = new C913740ZmD(c913900ZmT.b, c913900ZmT.a);
        NlpRecognizeManager nlpRecognizeManager = ((C913900ZmT) aCListenerS59S0100000_22.l0).c;
        if (nlpRecognizeManager != null) {
            synchronized (nlpRecognizeManager) {
                ((ArrayDeque) nlpRecognizeManager.LIZIZ).add(c913740ZmD);
                nlpRecognizeManager.LIZ();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS59S0100000_22.toString());
                sb2.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.ai.im.dev2.NlpConfigView$2", "com_bytedance_android_live_ai_impl_devtools_NlpConfigView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS59S0100000_22 aCListenerS59S0100000_22, View view) {
        aCListenerS59S0100000_22.getClass();
        if (!DoubleClickUtil.isDoubleClick(view.getId())) {
            FormatLiveInputUI formatLiveInputUI = (FormatLiveInputUI) aCListenerS59S0100000_22.l0;
            if (!formatLiveInputUI.isSendRequest) {
                formatLiveInputUI.isSendRequest = true;
                TextView textView = formatLiveInputUI.mInputTv;
                TextView textView2 = null;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mInputTv");
                    textView = null;
                }
                CharSequence text = textView.getText();
                if (text == null) {
                    text = "";
                }
                if (text.length() == 0) {
                    ((FormatLiveInputUI) aCListenerS59S0100000_22.l0).isSendRequest = false;
                } else if (StringsKt__StringsKt.trim(text).length() == 0) {
                    TextView textView3 = ((FormatLiveInputUI) aCListenerS59S0100000_22.l0).mInputTv;
                    if (textView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mInputTv");
                    } else {
                        textView2 = textView3;
                    }
                    textView2.setText(Editable.Factory.getInstance().newEditable(""));
                    ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f119771), 0);
                    ((FormatLiveInputUI) aCListenerS59S0100000_22.l0).isSendRequest = false;
                } else {
                    ((FormatLiveInputUI) aCListenerS59S0100000_22.l0).send(new SpannableString(text));
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS59S0100000_22.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.for.l.ri.int1.cleanscreen.inp.FormatLiveInputUI$onViewCreated$3", "com_bytedance_android_format_live_rips_interaction_cleanscreen_input_FormatLiveInputUI$onViewCreated$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$10(ACListenerS59S0100000_22 aCListenerS59S0100000_22, View view) {
        String simpleName = null;
        ((ProfileButtonAreaComponent) aCListenerS59S0100000_22.l0).LJI.LIZIZ().jb1("secondary_follow", null);
        ((ProfileButtonAreaComponent) aCListenerS59S0100000_22.l0).LJJ().Cb1(((ProfileButtonAreaComponent) aCListenerS59S0100000_22.l0).LJI.LIZLLL().getContext());
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS59S0100000_22.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.pr.ui.com3.ProfileButtonAreaComponent$bindUserData$4$2", "com_bytedance_android_live_profile_ui_component_ProfileButtonAreaComponent$bindUserData$4$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$13(ACListenerS59S0100000_22 aCListenerS59S0100000_22, View view) {
        String simpleName;
        aCListenerS59S0100000_22.getClass();
        if (C950560ajb.LIZ.getValue().booleanValue()) {
            ((IAnnouncementService) ServiceManager.LJIIJ(IAnnouncementService.class)).openAnnouncementChooseDialogOpt(new OpenAnnounceChooseConfig(((AnnouncementHighlightAnchorWidget) aCListenerS59S0100000_22.l0).context, OpenAnnounceBaseConfig.LIZLLL.getLiveSticker(), null, null, null, null, null, null, 204));
        } else {
            ((IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class)).openAnnouncementPushDialog(((AnnouncementHighlightAnchorWidget) aCListenerS59S0100000_22.l0).getContext(), Boolean.TRUE);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS59S0100000_22.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ann3.highlight.AnnouncementHighlightAnchorWidget$customDragView$1", "com_bytedance_android_livesdk_announcement_highlight_AnnouncementHighlightAnchorWidget$customDragView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$14(ACListenerS59S0100000_22 aCListenerS59S0100000_22, View view) {
        aCListenerS59S0100000_22.getClass();
        C264100AGn c264100AGn = null;
        ((IAnnouncementService) ServiceManager.LJIIJ(IAnnouncementService.class)).openAnnouncementChooseDialogOpt(new OpenAnnounceChooseConfig(((AnnouncementHighlightAnchorWidgetOpt) aCListenerS59S0100000_22.l0).context, OpenAnnounceBaseConfig.LIZLLL.getLiveSticker(), null, null, null, null, null, null, 204));
        HighlightItem highlightItem = ((AnnouncementHighlightAnchorWidgetOpt) aCListenerS59S0100000_22.l0).j;
        String simpleName = null;
        if (highlightItem != null) {
            c264100AGn = highlightItem.appointmentData;
        }
        C2359291HGy.LIZLLL().sendLog("livesdk_live_announce_card_click", C1487900oiH.LJ(c264100AGn, true, false), new Object[0]);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS59S0100000_22.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ann3.highlight.AnnouncementHighlightAnchorWidgetOpt$customDragView$1", "com_bytedance_android_livesdk_announcement_highlight_AnnouncementHighlightAnchorWidgetOpt$customDragView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS59S0100000_22 aCListenerS59S0100000_22, View view) {
        aCListenerS59S0100000_22.getClass();
        if (!DoubleClickUtil.isDoubleClick(view.getId())) {
            EmojiEditText emojiEditText = ((FormatSoftInputDialog) aCListenerS59S0100000_22.l0).etSoftInput;
            EmojiEditText emojiEditText2 = null;
            if (emojiEditText == null) {
                Intrinsics.throwUninitializedPropertyAccessException("etSoftInput");
                emojiEditText = null;
            }
            Editable text = emojiEditText.getText();
            Intrinsics.checkNotNull(text);
            if (text.length() != 0) {
                if (StringsKt__StringsKt.trim(text).length() == 0) {
                    EmojiEditText emojiEditText3 = ((FormatSoftInputDialog) aCListenerS59S0100000_22.l0).etSoftInput;
                    if (emojiEditText3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("etSoftInput");
                    } else {
                        emojiEditText2 = emojiEditText3;
                    }
                    emojiEditText2.setText(Editable.Factory.getInstance().newEditable(""));
                    ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f119771), 0);
                } else {
                    ((FormatSoftInputDialog) aCListenerS59S0100000_22.l0).send(new SpannableString(text));
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS59S0100000_22.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.for.l.ri.int1.cleanscreen.inp.FormatSoftInputDialog$registerListeners$3", "com_bytedance_android_format_live_rips_interaction_cleanscreen_input_FormatSoftInputDialog$registerListeners$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$20(ACListenerS59S0100000_22 aCListenerS59S0100000_22, View view) {
        VideoFloatWindowView videoFloatWindowView;
        C913940ZmX c913940ZmX;
        InnerContextEntity.InnerFloatExtra innerFloatExtra;
        InnerContextEntity innerContextEntity;
        InnerContextEntity innerContextEntity2;
        InnerContextEntity.InnerFloatExtra innerFloatExtra2;
        InnerContextEntity.UserCustomJump userCustomJump;
        Function0<Boolean> function0;
        InnerContextEntity innerContextEntity3;
        InnerContextEntity.InnerFloatExtra innerFloatExtra3;
        InnerContextEntity.InnerFloatExtra innerFloatExtra4;
        InnerContextEntity.UserCustomJump userCustomJump2;
        InnerContextEntity innerContextEntity4 = ((VideoFloatWindowView) aCListenerS59S0100000_22.l0).l;
        String simpleName = null;
        if ((innerContextEntity4 == null || (innerFloatExtra = innerContextEntity4.LJFF) == null || innerFloatExtra.getUserCustomJump() == null || (((innerContextEntity = ((VideoFloatWindowView) aCListenerS59S0100000_22.l0).l) != null && (innerFloatExtra4 = innerContextEntity.LJFF) != null && (userCustomJump2 = innerFloatExtra4.getUserCustomJump()) != null && !userCustomJump2.LIZ) || (innerContextEntity2 = ((VideoFloatWindowView) aCListenerS59S0100000_22.l0).l) == null || (innerFloatExtra2 = innerContextEntity2.LJFF) == null || (userCustomJump = innerFloatExtra2.getUserCustomJump()) == null || (function0 = userCustomJump.LIZIZ) == null || !function0.invoke().booleanValue() || ((innerContextEntity3 = ((VideoFloatWindowView) aCListenerS59S0100000_22.l0).l) != null && (innerFloatExtra3 = innerContextEntity3.LJFF) != null && innerFloatExtra3.getReportFloatRoomReturnFull()))) && (c913940ZmX = (videoFloatWindowView = (VideoFloatWindowView) aCListenerS59S0100000_22.l0).n) != null) {
            c913940ZmX.LJIIJ(videoFloatWindowView.h, videoFloatWindowView.getContainContext());
        }
        InterfaceC913090ZlA interfaceC913090ZlA = ((VideoFloatWindowView) aCListenerS59S0100000_22.l0).b;
        if (interfaceC913090ZlA != null) {
            interfaceC913090ZlA.onClick();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS59S0100000_22.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.flo2.VideoFloatWindowView$initView$4", "com_bytedance_android_livesdk_floatview_VideoFloatWindowView$initView$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$23(ACListenerS59S0100000_22 aCListenerS59S0100000_22, View view) {
        String simpleName;
        InterfaceC934300aJN interfaceC934300aJN = ((FloatGuideVideoPlayerManager) aCListenerS59S0100000_22.l0).LIZIZ.LIZJ;
        if (interfaceC934300aJN != null) {
            interfaceC934300aJN.LIZJ();
        }
        ((FloatGuideVideoPlayerManager) aCListenerS59S0100000_22.l0).LIZLLL();
        FloatGuideVideoPlayerManager floatGuideVideoPlayerManager = (FloatGuideVideoPlayerManager) aCListenerS59S0100000_22.l0;
        Bundle bundle = new Bundle();
        bundle.putBoolean("close_by_user", true);
        floatGuideVideoPlayerManager.LJ(bundle);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS59S0100000_22.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.ug.exp.w.re.FloatGuideVideoPlayerManager$closeAction$1", "com_bytedance_android_ug_expore_widget_refactor_FloatGuideVideoPlayerManager$closeAction$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$28(ACListenerS59S0100000_22 aCListenerS59S0100000_22, View view) {
        EnterRoomManager enterRoomManager = ((DetailPreviewStatusManager) aCListenerS59S0100000_22.l0).Eh().q;
        enterRoomManager.getClass();
        EnterRoomManager.ExecuteManager executeManager = new EnterRoomManager.ExecuteManager(enterRoomManager);
        final DetailPreviewStatusManager detailPreviewStatusManager = (DetailPreviewStatusManager) aCListenerS59S0100000_22.l0;
        executeManager.LIZIZ(new InterfaceC921980ZzV() { // from class: X.0Zpc
            @Override // X.InterfaceC921980ZzV
            public final String tag() {
                return "enterRoomTypeProcessor";
            }

            @Override // X.InterfaceC921980ZzV
            public final void LIZ(Bundle params) {
                Intrinsics.checkNotNullParameter(params, "params");
                Aweme aweme = detailPreviewStatusManager.p;
                if (aweme != null && aweme.isAd()) {
                    params.putInt("ad_room_enter_type", -1);
                }
            }
        });
        String simpleName = null;
        executeManager.LIZ(null);
        EventBusWrapper.post(new PreviewEnterLiveEvent(-1));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS59S0100000_22.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.DetailPreviewStatusManager$onLoad$1", "com_ss_android_ugc_aweme_feed_widget_DetailPreviewStatusManager$onLoad$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$29(Y.ACListenerS59S0100000_22 r5, android.view.View r6) {
        /*
            java.lang.Object r0 = r5.l0
            com.ss.android.ugc.aweme.feed.widget.LivePreviewActivitiesWidget r0 = (com.ss.android.ugc.aweme.feed.widget.LivePreviewActivitiesWidget) r0
            X.0a3C r0 = r0.v
            if (r0 == 0) goto L2a
            X.0a3B r0 = r0.LJFF()
            if (r0 == 0) goto L2a
            boolean r1 = r0.LJII()
            r0 = 1
            if (r1 != r0) goto L2a
        L15:
            r4 = 0
            if (r0 == 0) goto L2c
            java.lang.Object r0 = r5.l0
            com.ss.android.ugc.aweme.feed.widget.LivePreviewActivitiesWidget r0 = (com.ss.android.ugc.aweme.feed.widget.LivePreviewActivitiesWidget) r0
            X.0a3C r0 = r0.v
            if (r0 == 0) goto L41
            X.0a3B r0 = r0.LJFF()
            if (r0 == 0) goto L41
            r0.LJIILLIIL()
            goto L41
        L2a:
            r0 = 0
            goto L15
        L2c:
            java.lang.Object r0 = r5.l0
            com.ss.android.ugc.aweme.feed.widget.LivePreviewActivitiesWidget r0 = (com.ss.android.ugc.aweme.feed.widget.LivePreviewActivitiesWidget) r0
            com.bytedance.livesdk.preview.viewmodel.VHPreviewContext r0 = r0.Eh()
            com.bytedance.livesdk.preview.enter.EnterRoomManager r1 = r0.q
            r1.getClass()
            com.bytedance.livesdk.preview.enter.EnterRoomManager$ExecuteManager r0 = new com.bytedance.livesdk.preview.enter.EnterRoomManager$ExecuteManager
            r0.<init>(r1)
            r0.LIZ(r4)
        L41:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L8d
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L8d
            if (r0 == 0) goto L99
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L8d
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L8d
            if (r0 == 0) goto L99
            java.lang.String r3 = defpackage.v2.LIZ()     // Catch: java.lang.Exception -> L8d
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L8d
            r2.<init>()     // Catch: java.lang.Exception -> L8d
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L8d
            r2.append(r0)     // Catch: java.lang.Exception -> L8d
            java.lang.String r0 = ",2,"
            r2.append(r0)     // Catch: java.lang.Exception -> L8d
            java.lang.String r0 = r5.toString()     // Catch: java.lang.Exception -> L8d
            r2.append(r0)     // Catch: java.lang.Exception -> L8d
            r1 = 44
            r2.append(r1)     // Catch: java.lang.Exception -> L8d
            if (r6 == 0) goto L7a
            java.lang.Class r0 = r6.getClass()     // Catch: java.lang.Exception -> L8d
            java.lang.String r4 = r0.getSimpleName()     // Catch: java.lang.Exception -> L8d
        L7a:
            r2.append(r4)     // Catch: java.lang.Exception -> L8d
            r2.append(r1)     // Catch: java.lang.Exception -> L8d
            r2.append(r3)     // Catch: java.lang.Exception -> L8d
            java.lang.String r1 = r2.toString()     // Catch: java.lang.Exception -> L8d
            X.0PsT<java.lang.String> r0 = X.C0XNL.LIZJ     // Catch: java.lang.Exception -> L8d
            r0.LIZ(r1)     // Catch: java.lang.Exception -> L8d
            return
        L8d:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.f.w.LivePreviewActivitiesWidget$onBind$3"
            java.lang.String r2 = "com_ss_android_ugc_aweme_feed_widget_LivePreviewActivitiesWidget$onBind$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L99:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS59S0100000_22.LIZ$29(Y.ACListenerS59S0100000_22, android.view.View):void");
    }

    public static void LIZ$30(ACListenerS59S0100000_22 aCListenerS59S0100000_22, View view) {
        EnterRoomManager enterRoomManager = ((LivePreviewGuideWidget) aCListenerS59S0100000_22.l0).Eh().q;
        enterRoomManager.getClass();
        EnterRoomManager.ExecuteManager executeManager = new EnterRoomManager.ExecuteManager(enterRoomManager);
        final LivePreviewGuideWidget livePreviewGuideWidget = (LivePreviewGuideWidget) aCListenerS59S0100000_22.l0;
        executeManager.LIZIZ(new InterfaceC921980ZzV() { // from class: X.0Zpl
            @Override // X.InterfaceC921980ZzV
            public final String tag() {
                livePreviewGuideWidget.getClass();
                return "LivePreviewGuideWidget";
            }

            @Override // X.InterfaceC921980ZzV
            public final void LIZ(Bundle params) {
                Intrinsics.checkNotNullParameter(params, "params");
                params.putBoolean("enter_room_from_button", true);
            }
        });
        String simpleName = null;
        executeManager.LIZ(null);
        LivePreviewGuideWidget livePreviewGuideWidget2 = (LivePreviewGuideWidget) aCListenerS59S0100000_22.l0;
        Aweme aweme = livePreviewGuideWidget2.v;
        if (aweme != null && !LiveFeedTypeConfigKt.LIZJ.invoke(aweme).booleanValue() && !LiveFeedTypeConfigKt.LJ.invoke(aweme).booleanValue() && LiveFeedTypeConfigKt.LJI.invoke(aweme, livePreviewGuideWidget2.Eh().j).booleanValue() && ((Boolean) LiveSearchAdFixOpt.LIZ.getValue()).booleanValue()) {
            EventBusWrapper.post(new PreviewEnterLiveEvent(-1));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS59S0100000_22.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.LivePreviewGuideWidget$onBind$4", "com_ss_android_ugc_aweme_feed_widget_LivePreviewGuideWidget$onBind$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$31(ACListenerS59S0100000_22 aCListenerS59S0100000_22, View view) {
        EnterRoomManager enterRoomManager;
        aCListenerS59S0100000_22.getClass();
        LivePreviewLabelWidget livePreviewLabelWidget = (LivePreviewLabelWidget) aCListenerS59S0100000_22.l0;
        Aweme aweme = livePreviewLabelWidget.o;
        String str = livePreviewLabelWidget.Eh().j;
        if (aweme != null) {
            LiveLogParam liveLogParamLJFF = LiveLogParamUtilKt.LJFF(aweme);
            if (str != null) {
                liveLogParamLJFF.LIZ = str;
            }
            liveLogParamLJFF.LIZIZ = "live_cell";
            liveLogParamLJFF.LJ = "click";
            liveLogParamLJFF.LIZJ("follow_status", liveLogParamLJFF.LJ("is_fans"));
            C921650Zyy.LIZ.LIZIZ("livesdk_preview_joint_click", liveLogParamLJFF);
        }
        VHPreviewContext vHPreviewContextEh = ((LivePreviewLabelWidget) aCListenerS59S0100000_22.l0).Eh();
        String simpleName = null;
        if (vHPreviewContextEh != null && (enterRoomManager = vHPreviewContextEh.q) != null) {
            EnterRoomManager.ExecuteManager executeManager = new EnterRoomManager.ExecuteManager(enterRoomManager);
            executeManager.LIZIZ(new InterfaceC921980ZzV() { // from class: X.0Zpj
                @Override // X.InterfaceC921980ZzV
                public final String tag() {
                    return "UnionLivePreviewTag";
                }

                @Override // X.InterfaceC921980ZzV
                public final void LIZ(Bundle params) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    FragmentBundleDataDelegateKt.put(params, "live.intent.extra.OPEN_UNION_LIVE_PANEL", Boolean.TRUE);
                }
            });
            executeManager.LIZ(null);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS59S0100000_22.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.LivePreviewLabelWidget$bindAssistLabel$2", "com_ss_android_ugc_aweme_feed_widget_LivePreviewLabelWidget$bindAssistLabel$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$32(ACListenerS59S0100000_22 aCListenerS59S0100000_22, View view) {
        String simpleName = null;
        if (((LivePreviewLabelWidget) aCListenerS59S0100000_22.l0).xi()) {
            LivePreviewLabelWidget livePreviewLabelWidget = (LivePreviewLabelWidget) aCListenerS59S0100000_22.l0;
            livePreviewLabelWidget.getClass();
            C922370a08.LIZ("label click! start enter room");
            EnterRoomManager enterRoomManager = livePreviewLabelWidget.Eh().q;
            enterRoomManager.getClass();
            EnterRoomManager.ExecuteManager executeManager = new EnterRoomManager.ExecuteManager(enterRoomManager);
            executeManager.LIZIZ(new InterfaceC921980ZzV() { // from class: X.0Zzt
                @Override // X.InterfaceC921980ZzV
                public final String tag() {
                    return "fans_red_packet";
                }

                @Override // X.InterfaceC921980ZzV
                public final void LIZ(Bundle params) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    C922370a08.LIZ("label click! add params to bundle");
                    params.putBoolean("click_fans_red_packet_from_preview", true);
                    params.putString("click_fans_red_packet_from_preview_schema", FansRedPacketLogUtils.LIZIZ(FansRedPacketLogUtils.TeaSourceType.WINDOW_ICON));
                }
            });
            executeManager.LIZ(null);
        } else {
            ((LivePreviewLabelWidget) aCListenerS59S0100000_22.l0).zi();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS59S0100000_22.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.LivePreviewLabelWidget$bindLabel$3", "com_ss_android_ugc_aweme_feed_widget_LivePreviewLabelWidget$bindLabel$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS59S0100000_22 aCListenerS59S0100000_22, View view) {
        int state = ((C1457430nv8) aCListenerS59S0100000_22.l0).getState();
        String simpleName = null;
        String str = "open";
        if (state != 1) {
            if (state != 2) {
                if (state == 3 || state == 4) {
                    UtilityKotlinExtentionsKt.LJIJJ(((C1457430nv8) aCListenerS59S0100000_22.l0).LIZ(R.id.jb1));
                }
            } else {
                ((C1457430nv8) aCListenerS59S0100000_22.l0).setState(1);
                C1456350ntO.LJIIIZ("open", "msg_page");
            }
        } else {
            ((C1457430nv8) aCListenerS59S0100000_22.l0).setState(2);
            C1456350ntO.LJIIIZ("default", null);
        }
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        if (((C1457430nv8) aCListenerS59S0100000_22.l0).getState() != 1) {
            str = "close";
        }
        iLiveLoggerLIZLLL.sendLog("livesdk_floating_window_icon_click", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("after_click_status", str)), Room.class);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS59S0100000_22.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.bg.gam.wi.msg21.LiveGameMsgView$1", "com_bytedance_android_live_broadcast_bgbroadcast_game_window_msgwindow_LiveGameMsgView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$42(ACListenerS59S0100000_22 aCListenerS59S0100000_22, View view) {
        String simpleName;
        InterfaceC909370ZfA live;
        aCListenerS59S0100000_22.getClass();
        boolean z = !C1686790tt4.LIZ;
        C1686790tt4.LIZ = z;
        C0M4N c0m4n = ((C942220aW9) aCListenerS59S0100000_22.l0).i;
        if (c0m4n != null) {
            c0m4n.wM(new C0YXF(z));
        }
        IPaidLivePresenter iPaidLivePresenter = ((C942220aW9) aCListenerS59S0100000_22.l0).o;
        if (iPaidLivePresenter != null) {
            iPaidLivePresenter.LJ(!z);
        }
        C1684220tov c1684220tov = ((C942220aW9) aCListenerS59S0100000_22.l0).n;
        if (c1684220tov != null && (live = c1684220tov.getLive()) != null) {
            live.LJJIJLIJ(z);
        }
        ((C942220aW9) aCListenerS59S0100000_22.l0).s2();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS59S0100000_22.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.vi.cha1.car.pla5.l.LivePlayingFullSpanCardHolder$bindSwitchMuteClick$1", "com_ss_android_ugc_aweme_ml_video_channel_card_playable_live_LivePlayingFullSpanCardHolder$bindSwitchMuteClick$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$43(ACListenerS59S0100000_22 aCListenerS59S0100000_22, View view) {
        String simpleName;
        InterfaceC909370ZfA live;
        aCListenerS59S0100000_22.getClass();
        boolean z = !C1686790tt4.LIZ;
        C1686790tt4.LIZ = z;
        C0M4N c0m4n = ((C942210aW8) aCListenerS59S0100000_22.l0).i;
        if (c0m4n != null) {
            c0m4n.wM(new C0YXF(z));
        }
        C1684220tov c1684220tov = ((C942210aW8) aCListenerS59S0100000_22.l0).f2740m;
        if (c1684220tov != null && (live = c1684220tov.getLive()) != null) {
            live.LJJJLIIL(z);
        }
        ((C942210aW8) aCListenerS59S0100000_22.l0).s2();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS59S0100000_22.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.vi.cha1.car.pla5.l.LiveReplayFullSpanCardHolder$bindSwitchMuteClick$1", "com_ss_android_ugc_aweme_ml_video_channel_card_playable_live_LiveReplayFullSpanCardHolder$bindSwitchMuteClick$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$44(ACListenerS59S0100000_22 aCListenerS59S0100000_22, View view) {
        InterfaceC1684290tp2 interfaceC1684290tp2LJFF;
        String simpleName;
        InterfaceC1684290tp2 interfaceC1684290tp2LJFF2;
        InterfaceC1684290tp2 interfaceC1684290tp2LJFF3;
        InterfaceC1684230tow interfaceC1684230tow = ((VideoSwitchModePresenter) aCListenerS59S0100000_22.l0).a;
        if (interfaceC1684230tow != null && (interfaceC1684290tp2LJFF2 = interfaceC1684230tow.LJFF()) != null && interfaceC1684290tp2LJFF2.isFullScreen()) {
            InterfaceC1684230tow interfaceC1684230tow2 = ((VideoSwitchModePresenter) aCListenerS59S0100000_22.l0).a;
            if (interfaceC1684230tow2 != null && (interfaceC1684290tp2LJFF3 = interfaceC1684230tow2.LJFF()) != null) {
                interfaceC1684290tp2LJFF3.exitFullScreen();
            }
        } else {
            InterfaceC1684230tow interfaceC1684230tow3 = ((VideoSwitchModePresenter) aCListenerS59S0100000_22.l0).a;
            if (interfaceC1684230tow3 != null && (interfaceC1684290tp2LJFF = interfaceC1684230tow3.LJFF()) != null) {
                interfaceC1684290tp2LJFF.LJJLIIIJ();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS59S0100000_22.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.videocover.pre.VideoSwitchModePresenter$initView$1", "com_ss_android_ugc_aweme_profile_videocover_presenter_VideoSwitchModePresenter$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$45(ACListenerS59S0100000_22 aCListenerS59S0100000_22, View view) {
        String simpleName;
        InterfaceC1666960tN5 interfaceC1666960tN5;
        long roomId;
        long cameraId;
        InterfaceC946280ach extra;
        InterfaceC946280ach extra2;
        InteractStickerParams interactStickerParams = ((LiveInteractStickerView) aCListenerS59S0100000_22.l0).getInteractStickerParams();
        if (interactStickerParams != null && (interfaceC1666960tN5 = interactStickerParams.LJIILJJIL) != null) {
            LiveNoticeStruct liveNoticeStruct = ((LiveInteractStickerView) aCListenerS59S0100000_22.l0).getLiveNoticeStruct();
            long matchId = 0;
            if (liveNoticeStruct != null) {
                roomId = liveNoticeStruct.getRoomId();
            } else {
                roomId = 0;
            }
            LiveNoticeStruct liveNoticeStruct2 = ((LiveInteractStickerView) aCListenerS59S0100000_22.l0).getLiveNoticeStruct();
            if (liveNoticeStruct2 != null && (extra2 = liveNoticeStruct2.getExtra()) != null) {
                cameraId = extra2.getCameraId();
            } else {
                cameraId = 0;
            }
            LiveNoticeStruct liveNoticeStruct3 = ((LiveInteractStickerView) aCListenerS59S0100000_22.l0).getLiveNoticeStruct();
            if (liveNoticeStruct3 != null && (extra = liveNoticeStruct3.getExtra()) != null) {
                matchId = extra.getMatchId();
            }
            interfaceC1666960tN5.LIZ(roomId, cameraId, matchId);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS59S0100000_22.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.l.LiveInteractStickerView$changeToLivingV1$1$1", "com_ss_android_ugc_aweme_sticker_live_LiveInteractStickerView$changeToLivingV1$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$46(ACListenerS59S0100000_22 aCListenerS59S0100000_22, View view) {
        String simpleName;
        InterfaceC1666960tN5 interfaceC1666960tN5;
        long roomId;
        long cameraId;
        InterfaceC946280ach extra;
        InterfaceC946280ach extra2;
        InteractStickerParams interactStickerParams = ((LiveInteractStickerView) aCListenerS59S0100000_22.l0).getInteractStickerParams();
        if (interactStickerParams != null && (interfaceC1666960tN5 = interactStickerParams.LJIILJJIL) != null) {
            LiveNoticeStruct liveNoticeStruct = ((LiveInteractStickerView) aCListenerS59S0100000_22.l0).getLiveNoticeStruct();
            long matchId = 0;
            if (liveNoticeStruct != null) {
                roomId = liveNoticeStruct.getRoomId();
            } else {
                roomId = 0;
            }
            LiveNoticeStruct liveNoticeStruct2 = ((LiveInteractStickerView) aCListenerS59S0100000_22.l0).getLiveNoticeStruct();
            if (liveNoticeStruct2 != null && (extra2 = liveNoticeStruct2.getExtra()) != null) {
                cameraId = extra2.getCameraId();
            } else {
                cameraId = 0;
            }
            LiveNoticeStruct liveNoticeStruct3 = ((LiveInteractStickerView) aCListenerS59S0100000_22.l0).getLiveNoticeStruct();
            if (liveNoticeStruct3 != null && (extra = liveNoticeStruct3.getExtra()) != null) {
                matchId = extra.getMatchId();
            }
            interfaceC1666960tN5.LIZ(roomId, cameraId, matchId);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS59S0100000_22.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.l.LiveInteractStickerView$changeToLivingV2$1", "com_ss_android_ugc_aweme_sticker_live_LiveInteractStickerView$changeToLivingV2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$47(ACListenerS59S0100000_22 aCListenerS59S0100000_22, View view) {
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZ;
        MutableLiveData<RevisitAreaBizTag> mutableLiveData;
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZ2;
        MutableLiveData<Boolean> mutableLiveData2;
        Context context;
        String str;
        ILiveService liveService;
        InterfaceC931920aFX interfaceC931920aFX = ((C931860aFR) aCListenerS59S0100000_22.l0).b;
        String simpleName = null;
        if (interfaceC931920aFX != null && (context = interfaceC931920aFX.getContext()) != null && (str = ((C931860aFR) aCListenerS59S0100000_22.l0).n) != null && str.length() > 0 && (liveService = TTLiveService.getLiveService()) != null) {
            liveService.handleSchema(context, Uri.parse(str));
        }
        InterfaceC931920aFX interfaceC931920aFX2 = ((C931860aFR) aCListenerS59S0100000_22.l0).b;
        if (interfaceC931920aFX2 != null && (liveTabFeedCommonViewModelLIZ2 = interfaceC931920aFX2.LIZ()) != null && (mutableLiveData2 = liveTabFeedCommonViewModelLIZ2.f13754t) != null) {
            mutableLiveData2.setValue(Boolean.TRUE);
        }
        InterfaceC931920aFX interfaceC931920aFX3 = ((C931860aFR) aCListenerS59S0100000_22.l0).b;
        if (interfaceC931920aFX3 != null && (liveTabFeedCommonViewModelLIZ = interfaceC931920aFX3.LIZ()) != null && (mutableLiveData = liveTabFeedCommonViewModelLIZ.A) != null) {
            mutableLiveData.setValue(RevisitAreaBizTag.APPOINT);
        }
        LiveChannelLogger liveChannelLogger = LiveChannelLogger.LIZ;
        HashMap map = new HashMap();
        map.put("module_name", "my_program_live_cover");
        LiveChannelLogger.LJIIJJI("livesdk_tab_module_click", map);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS59S0100000_22.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xt.new10.v.LiveSkylightAppointView$2", "com_ss_android_ugc_aweme_xtab_newtab_view_LiveSkylightAppointView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$49(ACListenerS59S0100000_22 aCListenerS59S0100000_22, View view) {
        String simpleName;
        C915700ZpN c915700ZpN = (C915700ZpN) aCListenerS59S0100000_22.l0;
        Bundle bundle = new Bundle();
        bundle.putBoolean("pre_entry_like_event", true);
        c915700ZpN.LIZJ(bundle, "interact_like");
        int i = BottomGuideWidget.B;
        C916540Zqj.LIZJ(((C915700ZpN) aCListenerS59S0100000_22.l0).getMAweme(), ((C915700ZpN) aCListenerS59S0100000_22.l0).getMVhPreviewContext(), 2, MapsKt__MapsKt.hashMapOf(TuplesKt.to("click_type", "interact_like")));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS59S0100000_22.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.bottomguide.v.CommentBottomGuideView$bindViewData$1", "com_ss_android_ugc_aweme_feed_widget_bottomguide_view_CommentBottomGuideView$bindViewData$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$5(ACListenerS59S0100000_22 aCListenerS59S0100000_22, View view) {
        FragmentActivity activity;
        PreviewMediaAlertWidget previewMediaAlertWidget = (PreviewMediaAlertWidget) aCListenerS59S0100000_22.l0;
        String simpleName = null;
        if (previewMediaAlertWidget.q == null || previewMediaAlertWidget.s == null) {
            if (previewMediaAlertWidget.r == null) {
                ILiveSDKService iLiveSDKService = (ILiveSDKService) ServiceManager.LJIIJ(ILiveSDKService.class);
                Fragment fragment = ((PreviewMediaAlertWidget) aCListenerS59S0100000_22.l0).s;
                if (fragment != null) {
                    activity = fragment.getActivity();
                } else {
                    activity = null;
                }
                final PreviewMediaAlertWidget previewMediaAlertWidget2 = (PreviewMediaAlertWidget) aCListenerS59S0100000_22.l0;
                previewMediaAlertWidget.r = iLiveSDKService.createImagePicker(activity, previewMediaAlertWidget2.s, "cover", 16, 9, 640, 360, new InterfaceC1480980oX7() { // from class: X.0aan
                    @Override // X.InterfaceC1480980oX7
                    public final /* synthetic */ void onCustomEmojiPicked(String str, int i) {
                    }

                    @Override // X.InterfaceC1480980oX7
                    public final /* synthetic */ void onCustomPanelPicked(String str, String str2, String str3) {
                    }

                    @Override // X.InterfaceC1480980oX7
                    public final /* synthetic */ void onError(String str) {
                    }

                    @Override // X.InterfaceC1480980oX7
                    public final /* synthetic */ void onVipEmojiTemplatePicked(Drawable drawable, String str) {
                    }

                    @Override // X.InterfaceC1480980oX7
                    public final void onCanceled() {
                        previewMediaAlertWidget2.zh().Ql1().setValue(Boolean.FALSE);
                    }

                    @Override // X.InterfaceC1480980oX7
                    public final void onPicked(final String filePath, String str, IThemeShowArea iThemeShowArea, C0QAJ c0qaj, int i) throws Throwable {
                        Intrinsics.checkNotNullParameter(filePath, "filePath");
                        C0Q7I c0q7i = previewMediaAlertWidget2.r;
                        Intrinsics.checkNotNull(c0q7i);
                        ((C1480900oWz) c0q7i).LJIJJ();
                        previewMediaAlertWidget2.zh().Ql1().setValue(Boolean.FALSE);
                        File file = new File(filePath);
                        if (!file.exists()) {
                            PreviewMediaAlertWidget previewMediaAlertWidget3 = previewMediaAlertWidget2;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("avatar file don't exists in path ");
                            sb.append(filePath);
                            previewMediaAlertWidget3.Bh(new Exception(StringBuilderCache.release(sb)));
                            return;
                        }
                        System.currentTimeMillis();
                        MultipartTypedOutput multipartTypedOutput = new MultipartTypedOutput();
                        multipartTypedOutput.addPart("file", new TypedFile("multipart/form-data", file));
                        C1445410nbk.LIZJ().LIZ().getClass();
                        Single<C941030aUE<C945150aas>> singleUploadAvatar = ((BroadcastUserApi) LiveBroadcastBaseClient.LIZ(BroadcastUserApi.class)).uploadAvatar(multipartTypedOutput);
                        C1637570sbg c1637570sbg = RxUtil.LIZ;
                        SingleSource singleSourceCompose = singleUploadAvatar.compose(new C945080aal());
                        final PreviewMediaAlertWidget previewMediaAlertWidget4 = previewMediaAlertWidget2;
                        singleSourceCompose.subscribe(new SingleObserver<C941030aUE<C945150aas>>() { // from class: X.0aaZ
                            @Override // io.reactivex.SingleObserver
                            public final void onSubscribe(Disposable d) {
                                Intrinsics.checkNotNullParameter(d, "d");
                            }

                            @Override // io.reactivex.SingleObserver
                            public final void onError(Throwable e) {
                                Intrinsics.checkNotNullParameter(e, "e");
                                previewMediaAlertWidget4.Bh(e);
                            }

                            @Override // io.reactivex.SingleObserver
                            public final void onSuccess(C941030aUE<C945150aas> c941030aUE) {
                                C941030aUE<C945150aas> response = c941030aUE;
                                Intrinsics.checkNotNullParameter(response, "response");
                                C945150aas c945150aas = response.data;
                                if (c945150aas != null) {
                                    Intrinsics.checkNotNull(c945150aas);
                                    c945150aas.LIZJ = filePath;
                                    PreviewMediaAlertWidget previewMediaAlertWidget5 = previewMediaAlertWidget4;
                                    C945150aas c945150aas2 = response.data;
                                    Intrinsics.checkNotNull(c945150aas2);
                                    C945150aas avatarUri = c945150aas2;
                                    previewMediaAlertWidget5.getClass();
                                    Intrinsics.checkNotNullParameter(avatarUri, "avatarUri");
                                    ImageLoader.LJIJJLI((HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(previewMediaAlertWidget5.contentView, R.id.o3n), avatarUri.LIZJ);
                                    ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(previewMediaAlertWidget5.contentView, R.id.o3y)).setVisibility(8);
                                    ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(previewMediaAlertWidget5.contentView, R.id.o3x)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a0a2));
                                    C0Q7I c0q7i2 = previewMediaAlertWidget5.r;
                                    Intrinsics.checkNotNull(c0q7i2);
                                    ((C1480900oWz) c0q7i2).LIZIZ();
                                    StartLiveViewModel startLiveViewModelZh = previewMediaAlertWidget5.zh();
                                    ((InterfaceC1162304Zu) startLiveViewModelZh.m4.LIZ(startLiveViewModelZh, StartLiveViewModel.B4[86])).setValue(avatarUri);
                                    previewMediaAlertWidget5.q = null;
                                    previewMediaAlertWidget5.zh().Ql1().setValue(Boolean.FALSE);
                                }
                            }
                        });
                        previewMediaAlertWidget2.q = str;
                        ((IPerformanceManager) ServiceManager.LJIIJ(IPerformanceManager.class)).monitorPerformance("upload_cover");
                    }
                }, previewMediaAlertWidget2, null);
                C0Q7I c0q7i = ((PreviewMediaAlertWidget) aCListenerS59S0100000_22.l0).r;
                if (c0q7i != null) {
                    ((C1480900oWz) c0q7i).LJIL = "live_take_page";
                }
            }
            C0Q7I c0q7i2 = ((PreviewMediaAlertWidget) aCListenerS59S0100000_22.l0).r;
            if (c0q7i2 != null) {
                ((C1480900oWz) c0q7i2).LJIJ(-1, false, false);
            }
            ((PreviewMediaAlertWidget) aCListenerS59S0100000_22.l0).zh().Ql1().setValue(Boolean.TRUE);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS59S0100000_22.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.w.PreviewMediaAlertWidget$cover$1", "com_bytedance_android_live_broadcast_widget_PreviewMediaAlertWidget$cover$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$50(ACListenerS59S0100000_22 aCListenerS59S0100000_22, View view) {
        String simpleName;
        C915700ZpN c915700ZpN = (C915700ZpN) aCListenerS59S0100000_22.l0;
        Bundle bundle = new Bundle();
        bundle.putBoolean("pre_entry_open_chat", true);
        c915700ZpN.LIZJ(bundle, "interact_comment");
        int i = BottomGuideWidget.B;
        C916540Zqj.LIZJ(((C915700ZpN) aCListenerS59S0100000_22.l0).getMAweme(), ((C915700ZpN) aCListenerS59S0100000_22.l0).getMVhPreviewContext(), 2, MapsKt__MapsKt.hashMapOf(TuplesKt.to("click_type", "interact_comment")));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS59S0100000_22.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.bottomguide.v.CommentBottomGuideView$bindViewData$3", "com_ss_android_ugc_aweme_feed_widget_bottomguide_view_CommentBottomGuideView$bindViewData$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$6(ACListenerS59S0100000_22 aCListenerS59S0100000_22, View view) {
        C828130WTw value;
        int i;
        C1929207aJ c1929207aJLIZ;
        InterfaceC1162704Zy<C828130WTw> interfaceC1162704ZyLl1;
        InterfaceC1162704Zy<C828130WTw> interfaceC1162704ZyLl12;
        aCListenerS59S0100000_22.getClass();
        C1929207aJ.w.getClass();
        C1929207aJ c1929207aJLIZ2 = C1929307aK.LIZ();
        String simpleName = null;
        if (c1929207aJLIZ2 != null && (interfaceC1162704ZyLl12 = c1929207aJLIZ2.ll1()) != null) {
            value = interfaceC1162704ZyLl12.getValue();
        } else {
            value = null;
        }
        if (value != null) {
            i = value.LJIIJ;
        } else {
            i = 0;
        }
        int i2 = i + 1;
        if (value != null && (c1929207aJLIZ = C1929307aK.LIZ()) != null && (interfaceC1162704ZyLl1 = c1929207aJLIZ.ll1()) != null) {
            interfaceC1162704ZyLl1.setValue(C828130WTw.LIZ(value, null, null, null, i2, 3071));
        }
        AudienceMiniGameIntroCardService.LIZ((AudienceMiniGameIntroCardService) aCListenerS59S0100000_22.l0, true, false, 2);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS59S0100000_22.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.ope.se.AudienceMiniGameIntroCardService$createMineCardView$1$1", "com_bytedance_android_live_broadcastgame_opengame_service_AudienceMiniGameIntroCardService$createMineCardView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$7(ACListenerS59S0100000_22 aCListenerS59S0100000_22, View view) {
        ProfileMode profileMode;
        ProfileMonitor profileMonitor = ((NewLiveProfileDialogFragment) aCListenerS59S0100000_22.l0).profileMonitor;
        if (profileMonitor != null) {
            profileMonitor.LJI(EventType.ClickOutside);
        }
        String simpleName = null;
        if (((NewLiveProfileDialogFragment) aCListenerS59S0100000_22.l0).isProfileSpecialMode()) {
            NewLiveProfileDialogFragment newLiveProfileDialogFragment = (NewLiveProfileDialogFragment) aCListenerS59S0100000_22.l0;
            InterfaceC957380aub interfaceC957380aub = newLiveProfileDialogFragment.transitionManager;
            if (interfaceC957380aub != null) {
                C956780atd c956780atd = newLiveProfileDialogFragment.inputData;
                if (c956780atd == null || (profileMode = c956780atd.LJII) == null) {
                    profileMode = ProfileMode.NEVER;
                }
                interfaceC957380aub.LIZIZ(profileMode, newLiveProfileDialogFragment);
            }
        } else {
            ((NewLiveProfileDialogFragment) aCListenerS59S0100000_22.l0).getMNewProfileInfoViewModel().ol1();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS59S0100000_22.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.pr.NewLiveProfileDialogFragment$configExit$1", "com_bytedance_android_live_profile_NewLiveProfileDialogFragment$configExit$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$8(ACListenerS59S0100000_22 aCListenerS59S0100000_22, View view) {
        String simpleName = null;
        if (((ProfileButtonAreaComponent) aCListenerS59S0100000_22.l0).LJJI() && ((ProfileButtonAreaComponent) aCListenerS59S0100000_22.l0).LJI.LIZIZ().I().isFollowing()) {
            FragmentActivity activity = ((ProfileButtonAreaComponent) aCListenerS59S0100000_22.l0).LJI.LIZLLL().getActivity();
            if (activity != null) {
                ((ProfileButtonAreaComponent) aCListenerS59S0100000_22.l0).LJJ().w41(activity);
            }
            ((ProfileButtonAreaComponent) aCListenerS59S0100000_22.l0).LJI.LIZIZ().jb1("fans_group", null);
        } else {
            ((ProfileButtonAreaComponent) aCListenerS59S0100000_22.l0).LJJ().Cb1(((ProfileButtonAreaComponent) aCListenerS59S0100000_22.l0).LJI.LIZLLL().getContext());
            ((ProfileButtonAreaComponent) aCListenerS59S0100000_22.l0).LJI.LIZIZ().jb1("follow", null);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS59S0100000_22.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.pr.ui.com3.ProfileButtonAreaComponent$bindUserData$1$2", "com_bytedance_android_live_profile_ui_component_ProfileButtonAreaComponent$bindUserData$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$9(ACListenerS59S0100000_22 aCListenerS59S0100000_22, View view) {
        String simpleName = null;
        if (((ProfileButtonAreaComponent) aCListenerS59S0100000_22.l0).LJJI() && ((ProfileButtonAreaComponent) aCListenerS59S0100000_22.l0).LJI.LIZIZ().I().isFollowing()) {
            ((ProfileButtonAreaComponent) aCListenerS59S0100000_22.l0).LJI.LIZIZ().jb1("follow", null);
            ((ProfileButtonAreaComponent) aCListenerS59S0100000_22.l0).LJJ().Cb1(((ProfileButtonAreaComponent) aCListenerS59S0100000_22.l0).LJI.LIZLLL().getContext());
        } else {
            ((ProfileButtonAreaComponent) aCListenerS59S0100000_22.l0).LJI.LIZIZ().jb1("fans_group", null);
            FragmentActivity activity = ((ProfileButtonAreaComponent) aCListenerS59S0100000_22.l0).LJI.LIZLLL().getActivity();
            if (activity != null) {
                ((ProfileButtonAreaComponent) aCListenerS59S0100000_22.l0).LJJ().w41(activity);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS59S0100000_22.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.pr.ui.com3.ProfileButtonAreaComponent$bindUserData$2", "com_bytedance_android_live_profile_ui_component_ProfileButtonAreaComponent$bindUserData$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0179  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$15(Y.ACListenerS59S0100000_22 r18, android.view.View r19) {
        /*
            Method dump skipped, instructions count: 476
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS59S0100000_22.LIZ$15(Y.ACListenerS59S0100000_22, android.view.View):void");
    }

    public static void LIZ$16(ACListenerS59S0100000_22 aCListenerS59S0100000_22, View view) {
        String str;
        String str2;
        String string;
        String idString;
        String str3;
        String string2;
        String string3;
        String simpleName;
        String logInfo;
        Integer index;
        Long l;
        Room room;
        User owner;
        Room room2;
        SmallCardReplaceViewGroup smallCardReplaceViewGroup = ((SmallCardPreviewFeedback) aCListenerS59S0100000_22.l0).LIZJ;
        if (smallCardReplaceViewGroup != null) {
            smallCardReplaceViewGroup.LIZ();
        }
        ((SmallCardPreviewFeedback) aCListenerS59S0100000_22.l0).LIZIZ();
        SmallCardPreviewFeedback smallCardPreviewFeedback = (SmallCardPreviewFeedback) aCListenerS59S0100000_22.l0;
        smallCardPreviewFeedback.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C915170ZoW c915170ZoWLIZ = C915180ZoX.LIZ(smallCardPreviewFeedback.hashCode());
        String str4 = "";
        if (c915170ZoWLIZ == null || (str = c915170ZoWLIZ.c) == null) {
            str = "";
        }
        linkedHashMap.put("enter_from_merge", str);
        C915170ZoW c915170ZoWLIZ2 = C915180ZoX.LIZ(smallCardPreviewFeedback.hashCode());
        if (c915170ZoWLIZ2 == null || (str2 = c915170ZoWLIZ2.d) == null) {
            str2 = "";
        }
        linkedHashMap.put("enter_method", str2);
        FeedbackCard feedbackCard = smallCardPreviewFeedback.LJIIL;
        if (feedbackCard == null || (room2 = feedbackCard.room) == null || (string = Long.valueOf(room2.getId()).toString()) == null) {
            string = "";
        }
        linkedHashMap.put("room_id", string);
        FeedbackCard feedbackCard2 = smallCardPreviewFeedback.LJIIL;
        if (feedbackCard2 == null || (room = feedbackCard2.room) == null || (owner = room.getOwner()) == null || (idString = owner.getIdString()) == null) {
            idString = "";
        }
        linkedHashMap.put("anchor_id", idString);
        C915170ZoW c915170ZoWLIZ3 = C915180ZoX.LIZ(smallCardPreviewFeedback.hashCode());
        if (c915170ZoWLIZ3 == null || (str3 = c915170ZoWLIZ3.b) == null) {
            str3 = "";
        }
        linkedHashMap.put("request_id", str3);
        FeedbackCard feedbackCard3 = smallCardPreviewFeedback.LJIIL;
        if (feedbackCard3 == null || (l = feedbackCard3.feedbackId) == null || (string2 = l.toString()) == null) {
            string2 = "";
        }
        linkedHashMap.put("feedback_id", string2);
        FeedbackCard feedbackCard4 = smallCardPreviewFeedback.LJIIL;
        if (feedbackCard4 == null || (index = feedbackCard4.getIndex()) == null || (string3 = index.toString()) == null) {
            string3 = "";
        }
        linkedHashMap.put("draw_order", string3);
        linkedHashMap.put("flow_type", "internal_flow");
        FeedbackCard feedbackCard5 = smallCardPreviewFeedback.LJIIL;
        if (feedbackCard5 != null && (logInfo = feedbackCard5.getLogInfo()) != null) {
            str4 = logInfo;
        }
        linkedHashMap.put("question_text", str4);
        linkedHashMap.put("card_type", "small_card");
        linkedHashMap.put("question_type", "multiple");
        linkedHashMap.put("button_type", "change");
        C2359291HGy.LIZLLL().sendLog("livesdk_live_feedback_card_click", linkedHashMap, new Object[0]);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS59S0100000_22.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.fee2.v.fee2.SmallCardPreviewFeedback$onViewCreated$1", "com_bytedance_android_livesdk_feedback_view_feedback_SmallCardPreviewFeedback$onViewCreated$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$17(ACListenerS59S0100000_22 aCListenerS59S0100000_22, View view) {
        String strLJJIII;
        List<Option> list;
        Option option;
        String str;
        long jLongValue;
        String str2;
        String recentRoomIds;
        Long l;
        String idStr;
        SmallCardPreviewFeedback smallCardPreviewFeedback = (SmallCardPreviewFeedback) aCListenerS59S0100000_22.l0;
        FeedbackCard feedbackCard = smallCardPreviewFeedback.LJIIL;
        if (feedbackCard != null) {
            StringBuilder sb = StringBuilderCache.get();
            Question question = smallCardPreviewFeedback.LJIILIIL;
            String str3 = "";
            if (question == null || (str = question.questionKey) == null) {
                str = "";
            }
            sb.append(str);
            sb.append(GeckoXAdapter.INVALID_BUCKET_ID);
            String strRelease = StringBuilderCache.release(sb);
            List<RoomCardStruct> likedRooms = feedbackCard.getLikedRooms();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(likedRooms, 10));
            Iterator<T> it = likedRooms.iterator();
            while (it.hasNext()) {
                Room room = ((RoomCardStruct) it.next()).room;
                if (room == null || (idStr = room.getIdStr()) == null) {
                    idStr = "";
                }
                arrayList.add(idStr);
            }
            String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
            IFeedbackApi iFeedbackApi = (IFeedbackApi) LiveClient.get().getService(IFeedbackApi.class);
            FeedbackCard feedbackCard2 = smallCardPreviewFeedback.LJIIL;
            if (feedbackCard2 != null && (l = feedbackCard2.feedbackId) != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            C915170ZoW c915170ZoW = smallCardPreviewFeedback.LIZ;
            String str4 = c915170ZoW.b;
            if (str4 == null) {
                str2 = "";
            } else {
                str2 = str4;
            }
            String str5 = c915170ZoW.c;
            if (str5 == null) {
                str5 = "";
            }
            String str6 = c915170ZoW.d;
            if (str6 == null) {
                str6 = "";
            }
            if (str4 == null) {
                str4 = "";
            }
            ILiveFeedbackService iLiveFeedbackService = (ILiveFeedbackService) smallCardPreviewFeedback.LJIIZILJ.getValue();
            if (iLiveFeedbackService != null && (recentRoomIds = iLiveFeedbackService.getRecentRoomIds()) != null) {
                str3 = recentRoomIds;
            }
            smallCardPreviewFeedback.LJIILLIIL = iFeedbackApi.feedbackRequest(jLongValue, 0L, strRelease, str2, str5, str6, strJoinToString$default, str4, str3).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS109S0100000_22((Function1) AFLambdaS380S0000000_22.get$arr$(109), 95), new AConsumerS109S0100000_22((Function1) AFLambdaS380S0000000_22.get$arr$(110), 95));
        }
        ((SmallCardPreviewFeedback) aCListenerS59S0100000_22.l0).LIZIZ.invoke();
        Question question2 = ((SmallCardPreviewFeedback) aCListenerS59S0100000_22.l0).LJIILIIL;
        String simpleName = null;
        if (question2 == null || (list = question2.options) == null || !(!list.isEmpty()) || (option = list.get(0)) == null || (strLJJIII = option.toastText) == null) {
            strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a145);
        }
        ToastUtil.centerToast(strLJJIII);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS59S0100000_22.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.fee2.v.fee2.SmallCardPreviewFeedback$onViewCreated$2", "com_bytedance_android_livesdk_feedback_view_feedback_SmallCardPreviewFeedback$onViewCreated$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$19(ACListenerS59S0100000_22 aCListenerS59S0100000_22, View view) {
        ILivePlayerClient client;
        String simpleName;
        ILivePlayerClient client2;
        ((VideoFloatWindowView) aCListenerS59S0100000_22.l0).LJ(R.id.i_u_res_0x7f0a3f9e).setSelected(!((VideoFloatWindowView) aCListenerS59S0100000_22.l0).LJ(R.id.i_u_res_0x7f0a3f9e).isSelected());
        if (((VideoFloatWindowView) aCListenerS59S0100000_22.l0).LJ(R.id.i_u_res_0x7f0a3f9e).isSelected()) {
            LivePlayerView mLivePlayerView$livesdk_release = ((VideoFloatWindowView) aCListenerS59S0100000_22.l0).getMLivePlayerView$livesdk_release();
            if (mLivePlayerView$livesdk_release != null && (client2 = mLivePlayerView$livesdk_release.getClient()) != null) {
                client2.mute("VideoFloatWindowView.float_mute");
            }
        } else {
            LivePlayerView mLivePlayerView$livesdk_release2 = ((VideoFloatWindowView) aCListenerS59S0100000_22.l0).getMLivePlayerView$livesdk_release();
            if (mLivePlayerView$livesdk_release2 != null && (client = mLivePlayerView$livesdk_release2.getClient()) != null) {
                client.unmute("VideoFloatWindowView.float_mute");
            }
        }
        VideoFloatWindowView videoFloatWindowView = (VideoFloatWindowView) aCListenerS59S0100000_22.l0;
        InterfaceC913090ZlA interfaceC913090ZlA = videoFloatWindowView.b;
        if (interfaceC913090ZlA != null) {
            interfaceC913090ZlA.onMuteButtonClick(videoFloatWindowView.LJ(R.id.i_u_res_0x7f0a3f9e).isSelected());
        }
        VideoFloatWindowView videoFloatWindowView2 = (VideoFloatWindowView) aCListenerS59S0100000_22.l0;
        videoFloatWindowView2.u = Boolean.valueOf(videoFloatWindowView2.LJ(R.id.i_u_res_0x7f0a3f9e).isSelected());
        if (((VideoFloatWindowView) aCListenerS59S0100000_22.l0).LJ(R.id.i_u_res_0x7f0a3f9e).isSelected()) {
            C913940ZmX c913940ZmX = ((VideoFloatWindowView) aCListenerS59S0100000_22.l0).n;
            if (c913940ZmX != null) {
                c913940ZmX.LIZIZ = SystemClock.elapsedRealtime();
            }
            VideoFloatWindowView videoFloatWindowView3 = (VideoFloatWindowView) aCListenerS59S0100000_22.l0;
            C913940ZmX c913940ZmX2 = videoFloatWindowView3.n;
            if (c913940ZmX2 != null) {
                c913940ZmX2.LJIIIIZZ(((VideoFloatWindowView) aCListenerS59S0100000_22.l0).h, videoFloatWindowView3.getContainContext());
            }
        } else {
            VideoFloatWindowView videoFloatWindowView4 = (VideoFloatWindowView) aCListenerS59S0100000_22.l0;
            C913940ZmX c913940ZmX3 = videoFloatWindowView4.n;
            if (c913940ZmX3 != null) {
                c913940ZmX3.LJII(((VideoFloatWindowView) aCListenerS59S0100000_22.l0).h, videoFloatWindowView4.getContainContext());
            }
            VideoFloatWindowView videoFloatWindowView5 = (VideoFloatWindowView) aCListenerS59S0100000_22.l0;
            C913940ZmX c913940ZmX4 = videoFloatWindowView5.n;
            if (c913940ZmX4 != null) {
                videoFloatWindowView5.getContainContext();
                Room room = ((VideoFloatWindowView) aCListenerS59S0100000_22.l0).h;
                ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
                HashMap map = new HashMap();
                C913940ZmX.LIZLLL(map);
                C16027069e.LIZ(map);
                C16027069e.LIZIZ(map);
                c913940ZmX4.LIZJ(map, !C1133404Or.LIZ(room));
                C274780Aj3 c274780Aj3 = new C274780Aj3();
                c274780Aj3.LIZ = "live_view";
                c274780Aj3.LIZIZ = "live_detail";
                iLiveLoggerLIZLLL.sendLog("livesdk_mini_window_silent_close", map, c274780Aj3, new C941020aUD(c913940ZmX4.LJ, c913940ZmX4.LJFF, c913940ZmX4.LJII, c913940ZmX4.LJIIIIZZ), Room.class);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS59S0100000_22.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.flo2.VideoFloatWindowView$initView$2", "com_bytedance_android_livesdk_floatview_VideoFloatWindowView$initView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$21(Y.ACListenerS59S0100000_22 r11, android.view.View r12) {
        /*
            Method dump skipped, instructions count: 272
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS59S0100000_22.LIZ$21(Y.ACListenerS59S0100000_22, android.view.View):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$22(ACListenerS59S0100000_22 aCListenerS59S0100000_22, View view) {
        String string;
        String strLIZ;
        boolean z;
        String simpleName;
        PropertyOwner propertyOwner;
        C1442240nWd c1442240nWd;
        C920310Zwo c920310Zwo;
        C920310Zwo c920310Zwo2;
        C920310Zwo c920310Zwo3;
        Long lLIZLLL;
        aCListenerS59S0100000_22.getClass();
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        Pair[] pairArr = new Pair[5];
        RoomIntroDataSource roomIntroDataSource = ((RoomIntroDialogV2) aCListenerS59S0100000_22.l0).dataSource;
        String str = "";
        if (roomIntroDataSource == null || (c920310Zwo3 = roomIntroDataSource.LIZ) == null || (lLIZLLL = c920310Zwo3.LIZLLL()) == null || (string = lLIZLLL.toString()) == null) {
            string = "";
        }
        pairArr[0] = TuplesKt.to("room_id", string);
        RoomIntroDataSource roomIntroDataSource2 = ((RoomIntroDialogV2) aCListenerS59S0100000_22.l0).dataSource;
        if (roomIntroDataSource2 == null || (c920310Zwo2 = roomIntroDataSource2.LIZ) == null || (strLIZ = c920310Zwo2.LIZ()) == null) {
            strLIZ = "";
        }
        pairArr[1] = TuplesKt.to("anchor_id", strLIZ);
        RoomIntroDataSource roomIntroDataSource3 = ((RoomIntroDialogV2) aCListenerS59S0100000_22.l0).dataSource;
        if (roomIntroDataSource3 != null && (c920310Zwo = roomIntroDataSource3.LIZ) != null) {
            str = c920310Zwo.LIZ == null ? "live_start" : "live_room";
        }
        pairArr[2] = TuplesKt.to("request_page", str);
        String str2 = "0";
        pairArr[3] = TuplesKt.to("is_video", "0");
        RoomIntroDataSource roomIntroDataSource4 = ((RoomIntroDialogV2) aCListenerS59S0100000_22.l0).dataSource;
        if (roomIntroDataSource4 != null && (propertyOwner = roomIntroDataSource4.LJIL) != null && (c1442240nWd = (C1442240nWd) propertyOwner.c) != null && c1442240nWd.LIZ) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            str2 = ProfileManager.VERSION;
        }
        pairArr[4] = TuplesKt.to("has_poi", str2);
        iLiveLoggerLIZLLL.sendLog("livesdk_room_detail_revise_success", MapsKt__MapsKt.mapOf(pairArr), new Object[0]);
        ((RoomIntroDialogV2) aCListenerS59S0100000_22.l0).updateRoomIntro(true);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ2 = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS59S0100000_22.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ2);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.roo8.v.RoomIntroDialogV2$onViewCreated$1", "com_bytedance_android_livesdk_interactivity_roomintro_view_RoomIntroDialogV2$onViewCreated$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$24(ACListenerS59S0100000_22 aCListenerS59S0100000_22, View view) {
        List<AlbumItem> listLLLLJI;
        boolean z;
        aCListenerS59S0100000_22.getClass();
        int i = C930750aDe.LIZ;
        VSProgramListFragment vSProgramListFragment = (VSProgramListFragment) aCListenerS59S0100000_22.l0;
        long j = vSProgramListFragment.r;
        VSProgramAdapter vSProgramAdapter = vSProgramListFragment.n;
        String simpleName = null;
        if (vSProgramAdapter != null) {
            listLLLLJI = vSProgramAdapter.LLLLJI();
        } else {
            listLLLLJI = null;
        }
        if (C930750aDe.LIZLLL(j, listLLLLJI) >= 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            VSProgramListFragment vSProgramListFragment2 = (VSProgramListFragment) aCListenerS59S0100000_22.l0;
            vSProgramListFragment2.vV(vSProgramListFragment2.r);
        } else {
            InterfaceC931010aE4 interfaceC931010aE4 = ((VSProgramListFragment) aCListenerS59S0100000_22.l0).c;
            if (interfaceC931010aE4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mHostService");
                interfaceC931010aE4 = null;
            }
            interfaceC931010aE4.LJIIIIZZ();
            VSProgramListFragment vSProgramListFragment3 = (VSProgramListFragment) aCListenerS59S0100000_22.l0;
            VSProgramViewModel vSProgramViewModel = vSProgramListFragment3.f7910m;
            if (vSProgramViewModel != null) {
                long j2 = vSProgramListFragment3.r;
                if (vSProgramViewModel.w && !vSProgramViewModel.x) {
                    vSProgramViewModel.z = j2;
                    vSProgramViewModel.b.observe(vSProgramListFragment3, new AObjectS20S0100100_22(j2, vSProgramViewModel, 1));
                    vSProgramViewModel.loadMore();
                } else {
                    vSProgramViewModel.k.setValue(Boolean.FALSE);
                }
            }
        }
        InterfaceC931010aE4 interfaceC931010aE42 = ((VSProgramListFragment) aCListenerS59S0100000_22.l0).c;
        if (interfaceC931010aE42 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mHostService");
            interfaceC931010aE42 = null;
        }
        interfaceC931010aE42.LIZLLL();
        VSProgramListFragment vSProgramListFragment4 = (VSProgramListFragment) aCListenerS59S0100000_22.l0;
        String str = vSProgramListFragment4.s;
        String str2 = vSProgramListFragment4.o;
        String str3 = vSProgramListFragment4.v;
        HashMap map = new HashMap();
        map.put("enter_from", "others_homepage");
        map.put("enter_method", "click");
        if (str3 == null) {
            str3 = "";
        }
        map.put("previous_page", str3);
        if (str2 == null) {
            str2 = "";
        }
        map.put("to_user_id", str2);
        map.put("is_vs", ProfileManager.VERSION);
        map.put("tab_name", "vs_show");
        if (str == null) {
            str = "";
        }
        map.put("video_id", str);
        C925570a5I.LIZJ("click_profile_just_watched_tag", map);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS59S0100000_22.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.li.pr.VSProgramListFragment$setupEnterAwemeLocateBtn$1", "com_bytedance_livesdk_profile_VSProgramListFragment$setupEnterAwemeLocateBtn$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$25(ACListenerS59S0100000_22 aCListenerS59S0100000_22, View view) {
        IRoom iRoom;
        Room room;
        String idStr;
        Object obj;
        String str;
        long id;
        IRoom iRoom2;
        InterfaceC931010aE4 interfaceC931010aE4;
        Room room2;
        String idString;
        VSLivePreviewViewHolder vSLivePreviewViewHolder = (VSLivePreviewViewHolder) aCListenerS59S0100000_22.l0;
        AlbumItem albumItem = vSLivePreviewViewHolder.K;
        String simpleName = null;
        String str2 = "";
        if (albumItem != null) {
            Bundle bundle = new Bundle();
            bundle.putString("enter_from_merge", "others_homepage");
            bundle.putString("enter_method", "live_cell");
            bundle.putString("previous_page", vSLivePreviewViewHolder.c.p);
            bundle.putInt("live.intent.extra.vs.room.type", 2);
            bundle.putString("live.intent.extra.VS_FROM_OTHERS_HOMEPAGE_UID", vSLivePreviewViewHolder.c.n);
            Context context = vSLivePreviewViewHolder.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            IRoom iRoom3 = albumItem.room;
            if (iRoom3 != null) {
                id = iRoom3.getId();
            } else {
                id = 0;
            }
            C930690aDY c930690aDY = new C930690aDY(context, id);
            c930690aDY.LJI = bundle;
            AlbumItem albumItem2 = vSLivePreviewViewHolder.K;
            if (albumItem2 != null) {
                iRoom2 = albumItem2.room;
            } else {
                iRoom2 = null;
            }
            Bundle bundle2 = new Bundle();
            if (iRoom2 != null && (room2 = (Room) ModelUtilsKt.LIZ(Room.class, iRoom2)) != null && room2.isMergeVSRoom()) {
                LiveVSLog.p.getClass();
                LiveVSLog liveVSLogLIZIZ = C930870aDq.LIZIZ(room2);
                String str3 = vSLivePreviewViewHolder.c.n;
                if (str3 == null) {
                    str3 = "";
                }
                liveVSLogLIZIZ.j = str3;
                String str4 = vSLivePreviewViewHolder.c.p;
                if (str4 == null) {
                    str4 = "";
                }
                liveVSLogLIZIZ.k = str4;
                bundle2.putParcelable("live.intent.extra.VS_LOG_EXTRA", liveVSLogLIZIZ);
                bundle2.putString("previous_page", vSLivePreviewViewHolder.c.p);
                User owner = room2.getOwner();
                if (owner != null) {
                    idString = owner.getIdString();
                } else {
                    idString = null;
                }
                bundle2.putString("anchor_id", idString);
            }
            VSProgramViewModel vSProgramViewModel = vSLivePreviewViewHolder.c;
            if (vSProgramViewModel != null && (interfaceC931010aE4 = vSProgramViewModel.g) != null) {
                interfaceC931010aE4.LJI(c930690aDY, bundle2);
            }
        }
        AlbumItem albumItem3 = ((VSLivePreviewViewHolder) aCListenerS59S0100000_22.l0).K;
        if (albumItem3 != null && (iRoom = albumItem3.room) != null && (room = (Room) ModelUtilsKt.LIZ(Room.class, iRoom)) != null) {
            VSLivePreviewViewHolder vSLivePreviewViewHolder2 = (VSLivePreviewViewHolder) aCListenerS59S0100000_22.l0;
            String str5 = vSLivePreviewViewHolder2.c.n;
            boolean z = vSLivePreviewViewHolder2.G;
            boolean zO2 = vSLivePreviewViewHolder2.o2();
            boolean z2 = vSLivePreviewViewHolder2.E;
            String str6 = vSLivePreviewViewHolder2.c.p;
            HashMap map = new HashMap();
            map.put("enter_from_merge", "others_homepage");
            map.put("enter_method", "live_cell");
            map.put("room_id", String.valueOf(room.getId()));
            User owner2 = room.getOwner();
            String str7 = "0";
            if (owner2 == null || (idStr = owner2.getIdStr()) == null) {
                idStr = "0";
            }
            map.put("author_id", idStr);
            map.put("is_vs", ProfileManager.VERSION);
            map.put("vr_type", String.valueOf(room.getVRType()));
            if (str5 == null) {
                str5 = "";
            }
            map.put("vs_from_others_homepage_uid", str5);
            if (!z) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            map.put("vs_is_portraid_content", obj);
            map.put("vs_window_type", "cover_preview_card");
            if (zO2) {
                str = "premiere_ing";
            } else {
                str = "living";
            }
            map.put("vs_play_status", str);
            if (!z2) {
                str7 = ProfileManager.VERSION;
            }
            map.put("is_episode_end_page", str7);
            if (str6 != null) {
                str2 = str6;
            }
            map.put("previous_page", str2);
            map.putAll(C930410aD6.LIZ(room.episodeExtra));
            C925570a5I.LIZJ("livesdk_live_window_cover_click", map);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS59S0100000_22.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.li.pr.v.vie.VSLivePreviewViewHolder$setupView$6", "com_bytedance_livesdk_profile_view_viewholder_VSLivePreviewViewHolder$setupView$6_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$26(ACListenerS59S0100000_22 aCListenerS59S0100000_22, View view) {
        long id;
        int i;
        String str;
        Bundle bundle;
        EpisodeVideo episodeVideo;
        EpisodeVideoModelContainer episodeVideoModelContainer;
        C930660aDV c930660aDV = (C930660aDV) aCListenerS59S0100000_22.l0;
        AlbumItem albumItem = c930660aDV.p;
        String simpleName = null;
        if (albumItem != null) {
            Bundle bundle2 = new Bundle();
            bundle2.putString("enter_from_merge", "others_homepage");
            bundle2.putString("enter_method", "vs_tab");
            bundle2.putString("previous_page", c930660aDV.a.p);
            bundle2.putString("live.intent.extra.VS_FROM_OTHERS_HOMEPAGE_UID", c930660aDV.a.n);
            bundle2.putInt("live.intent.extra.EXTRA_VS_FROM_OTHERS_HOMEPAGE_ACCOUNT_TYPE", c930660aDV.a.f7915m);
            Context context = c930660aDV.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Episode episode = albumItem.episode;
            if (episode != null) {
                id = episode.getId();
            } else {
                id = 0;
            }
            C930690aDY c930690aDY = new C930690aDY(context, id);
            int i2 = C930750aDe.LIZ;
            int i3 = C930740aDd.LIZ[C930750aDe.LJFF(C930750aDe.LIZ(albumItem)).ordinal()];
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 3) {
                        i = -1;
                    } else {
                        i = 25;
                    }
                } else {
                    i = 15;
                }
            } else {
                i = 14;
            }
            c930690aDY.LIZJ = Integer.valueOf(i);
            Episode episode2 = albumItem.episode;
            if (episode2 != null && (episodeVideo = episode2.video) != null && (episodeVideoModelContainer = episodeVideo.playInfo) != null) {
                str = episodeVideoModelContainer.json;
            } else {
                str = null;
            }
            c930690aDY.LIZLLL = str;
            c930690aDY.LJI = bundle2;
            VSProgramViewModel vSProgramViewModel = c930660aDV.a;
            String str2 = vSProgramViewModel.r;
            if (str2 == null) {
                str2 = "";
            }
            c930690aDY.LJII = str2;
            c930690aDY.LJIIIIZZ = Integer.valueOf(vSProgramViewModel.bl1(c930660aDV.p));
            VSProgramViewModel vSProgramViewModel2 = c930660aDV.a;
            InterfaceC931010aE4 interfaceC931010aE4 = vSProgramViewModel2.g;
            if (interfaceC931010aE4 != null) {
                C930680aDX c930680aDX = vSProgramViewModel2.C;
                if (c930680aDX != null) {
                    bundle = new Bundle();
                    c930680aDX.LIZJ(bundle);
                } else {
                    bundle = null;
                }
                interfaceC931010aE4.LJI(c930690aDY, bundle);
            }
        }
        AbstractC930990aE2 abstractC930990aE2 = ((C930660aDV) aCListenerS59S0100000_22.l0).a.u;
        if (abstractC930990aE2 != null) {
            abstractC930990aE2.LIZJ();
        }
        ((C930660aDV) aCListenerS59S0100000_22.l0).o2();
        View view2 = ((C930660aDV) aCListenerS59S0100000_22.l0).l;
        if (view2 != null) {
            view2.clearAnimation();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS59S0100000_22.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.li.pr.v.vie.VSProgramItemViewHolder$bindData$2", "com_bytedance_livesdk_profile_view_viewholder_VSProgramItemViewHolder$bindData$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$27(ACListenerS59S0100000_22 aCListenerS59S0100000_22, View view) {
        String simpleName;
        String str;
        if (!DoubleClickUtil.isDoubleClick(((FormatLivePlayerViewHolder) aCListenerS59S0100000_22.l0).b.getId(), 1000L)) {
            FormatLivePlayerViewHolder formatLivePlayerViewHolder = (FormatLivePlayerViewHolder) aCListenerS59S0100000_22.l0;
            if (!formatLivePlayerViewHolder.x) {
                DmtToast dmtToast = formatLivePlayerViewHolder.y;
                if (dmtToast != null) {
                    dmtToast.cancel();
                }
                FormatLivePlayerViewHolder formatLivePlayerViewHolder2 = (FormatLivePlayerViewHolder) aCListenerS59S0100000_22.l0;
                formatLivePlayerViewHolder2.y = DmtToast.makeNeutralToast(formatLivePlayerViewHolder2.f, "暂时无法访问该AI分身", 1);
                DmtToast dmtToast2 = ((FormatLivePlayerViewHolder) aCListenerS59S0100000_22.l0).y;
                if (dmtToast2 != null) {
                    dmtToast2.show();
                }
                FormatLivePlayerViewHolder formatLivePlayerViewHolder3 = (FormatLivePlayerViewHolder) aCListenerS59S0100000_22.l0;
                formatLivePlayerViewHolder3.getClass();
                HashMap map = new HashMap();
                map.put("enter_from", "homepage_hot");
                map.put("enter_method", "live_cell");
                map.put("play_id", formatLivePlayerViewHolder3.n);
                map.put("format_owner_id", formatLivePlayerViewHolder3.p);
                map.put("request_id", formatLivePlayerViewHolder3.q);
                map.put("item_id", formatLivePlayerViewHolder3.r);
                if (formatLivePlayerViewHolder3.B) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                map.put("feed_live_init_when_bind", str);
                map.put("source", "feed");
                map.put(MiPushCommandMessage.KEY_REASON, "feed_video_unrendered");
                map.put("client_duration", GeckoXAdapter.INVALID_BUCKET_ID);
                map.put("enter_request_duration", GeckoXAdapter.INVALID_BUCKET_ID);
                map.put("play_detail_request_duration", GeckoXAdapter.INVALID_BUCKET_ID);
                map.put("total_duration", GeckoXAdapter.INVALID_BUCKET_ID);
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                JSONObject jSONObject3 = FormatExtensionKtKt.toJSONObject(map);
                String str2 = formatLivePlayerViewHolder3.p;
                String str3 = formatLivePlayerViewHolder3.f10124t;
                try {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ttlive_");
                    sb.append("format_live_tech_enter_room_fail");
                    String strRelease = StringBuilderCache.release(sb);
                    String name = LiveTracingMonitor.EventModule.FORMAT_LIVE.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    C929660aBt c929660aBtLIZ = C929670aBu.LIZ(strRelease, name);
                    c929660aBtLIZ.LIZLLL = jSONObject3.optString("logid");
                    c929660aBtLIZ.LJ = "webcast_client_format_live";
                    c929660aBtLIZ.LJIIIIZZ = AccountService.LIZLLL().userService().getCurUser().getUid();
                    c929660aBtLIZ.LJII = str2;
                    c929660aBtLIZ.LJI = str3;
                    c929660aBtLIZ.LJIIIZ = 0;
                    c929660aBtLIZ.LJIIJ = "";
                    TraceMonitor.LJI(c929660aBtLIZ.LIZ(), jSONObject, jSONObject2, jSONObject3);
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.vie.FormatLivePlayerViewHolder", "commonTrace", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                TrackerAttributionWrapper.mobClickHelperOnEventV3("format_live_tech_enter_room_fail", map, "com.ss.android.ugc.aweme.feed.viewholder.FormatLivePlayerViewHolder", "com.ss.android.ugc.aweme.feed.viewholder.FormatLivePlayerViewHolder", "mobEnterFail", "(Ljava/lang/String;)V", "0");
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS59S0100000_22.toString());
                sb2.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.vie.FormatLivePlayerViewHolder$bind$7", "com_ss_android_ugc_aweme_feed_viewholder_FormatLivePlayerViewHolder$bind$7_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$34(ACListenerS59S0100000_22 aCListenerS59S0100000_22, View view) throws JSONException {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        String strOptString;
        String str;
        String str2;
        Long lValueOf;
        Long lValueOf2;
        String str3;
        JSONObject jSONObject;
        PreviewBottomUniversalSearchWidget previewBottomUniversalSearchWidget = (PreviewBottomUniversalSearchWidget) aCListenerS59S0100000_22.l0;
        previewBottomUniversalSearchWidget.Ai("trending_words_click");
        String str4 = previewBottomUniversalSearchWidget.Eh().j;
        C925450a56 c925450a56 = previewBottomUniversalSearchWidget.A;
        if (c925450a56 == null || (jSONObject = c925450a56.LJ) == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)) == null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "{}";
        }
        JSONObject jSONObject2 = new JSONObject(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        jSONObject2.put("content_type", "live");
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(previewBottomUniversalSearchWidget.context, "aweme://search");
        smartRouteBuildRoute.withParam("enter_from", str4);
        if (C927180a7t.LIZ(previewBottomUniversalSearchWidget, previewBottomUniversalSearchWidget.w)) {
            strOptString = "ad_related_search_anchor_live";
        } else {
            strOptString = jSONObject2.optString("words_source", "related_search_anchor_live");
            if (strOptString == null) {
                strOptString = "related_search_anchor_live";
            }
        }
        smartRouteBuildRoute.withParam("search_from", strOptString);
        C925450a56 c925450a562 = previewBottomUniversalSearchWidget.A;
        String simpleName = null;
        if (c925450a562 != null) {
            str = c925450a562.LIZ;
        } else {
            str = null;
        }
        smartRouteBuildRoute.withParam("display_keyword", str);
        C925450a56 c925450a563 = previewBottomUniversalSearchWidget.A;
        if (c925450a563 != null) {
            str2 = c925450a563.LIZ;
        } else {
            str2 = null;
        }
        smartRouteBuildRoute.withParam("keyword", str2);
        Room room = previewBottomUniversalSearchWidget.v;
        if (room != null) {
            lValueOf = Long.valueOf(room.getRoomId());
        } else {
            lValueOf = null;
        }
        smartRouteBuildRoute.withParam("group_id", lValueOf);
        Room room2 = previewBottomUniversalSearchWidget.v;
        if (room2 != null) {
            lValueOf2 = Long.valueOf(room2.getRoomId());
        } else {
            lValueOf2 = null;
        }
        smartRouteBuildRoute.withParam("room_id", lValueOf2);
        smartRouteBuildRoute.withParam("enter_from_second", jSONObject2.optString("enter_group_type", "live_cell"));
        smartRouteBuildRoute.withParam("needBack2Origin", ProfileManager.VERSION);
        smartRouteBuildRoute.withParam("search_type", "general");
        smartRouteBuildRoute.withParam("video_info_extra", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
        JSONObject jSONObject3 = new JSONObject();
        C925450a56 c925450a564 = previewBottomUniversalSearchWidget.A;
        if (c925450a564 != null) {
            str3 = c925450a564.LJIIIZ;
        } else {
            str3 = null;
        }
        jSONObject3.put("qrec_for_search", str3);
        smartRouteBuildRoute.withParam("client_engine_extra", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3));
        smartRouteBuildRoute.open();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS59S0100000_22.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.bot7.PreviewBottomUniversalSearchWidget$onLoad$3", "com_ss_android_ugc_aweme_feed_widget_bottomsearch_PreviewBottomUniversalSearchWidget$onLoad$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$39(ACListenerS59S0100000_22 aCListenerS59S0100000_22, View view) {
        Boolean boolValueOf;
        Animatable animatable;
        AnimatedDrawable2 animatedDrawable2;
        aCListenerS59S0100000_22.getClass();
        String simpleName = null;
        if (!AccountProxyService.userService().isLogin()) {
            AccountProxyService.showLogin(((PreviewInteractLikeWidget) aCListenerS59S0100000_22.l0).context, "live_preview_like", "live_preview_like");
        } else {
            SmartImageView smartImageView = ((PreviewInteractLikeWidget) aCListenerS59S0100000_22.l0).r;
            if (smartImageView != null && smartImageView.getVisibility() != 8) {
                smartImageView.setVisibility(8);
            }
            SmartImageView smartImageView2 = ((PreviewInteractLikeWidget) aCListenerS59S0100000_22.l0).q;
            if (smartImageView2 != null && smartImageView2.getVisibility() != 0) {
                smartImageView2.setVisibility(0);
            }
            PreviewInteractLikeWidget previewInteractLikeWidget = (PreviewInteractLikeWidget) aCListenerS59S0100000_22.l0;
            SmartImageView smartImageView3 = previewInteractLikeWidget.q;
            if (smartImageView3 != null) {
                DraweeController controller = smartImageView3.getController();
                if (controller != null) {
                    animatable = controller.getAnimatable();
                } else {
                    animatable = null;
                }
                if (animatable instanceof AnimatedDrawable2) {
                    animatedDrawable2 = (AnimatedDrawable2) animatable;
                } else {
                    animatedDrawable2 = null;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("animation = ");
                sb.append(animatedDrawable2);
                ALogger.i("preview_wepp", StringBuilderCache.release(sb));
                C917410Zs8 c917410Zs8 = previewInteractLikeWidget.y;
                if (c917410Zs8 != null) {
                    if (animatedDrawable2 == null) {
                        c917410Zs8.LIZIZ = true;
                    } else {
                        try {
                            c917410Zs8.LIZ = -1;
                            if (animatedDrawable2.isRunning()) {
                                animatedDrawable2.stop();
                            }
                            animatedDrawable2.jumpToFrame(0);
                            animatedDrawable2.start();
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.interactwidget.PreviewInteractLikeWidgetKt$createFrescoPlayOnceControllerListener$1", "startFromBeginning", "java/lang/Exception", ProfileManager.VERSION);
                            ALogger.e("preview_digg", "startFromBeginning error: " + e.getMessage());
                        }
                    }
                }
            }
            MergeDataContext mergeContext = ((PreviewInteractLikeWidget) aCListenerS59S0100000_22.l0).getMergeContext();
            ((InterfaceC1162304Zu) mergeContext.v.LIZ(mergeContext, MergeDataContext.y[5])).setValue(Unit.INSTANCE);
            InterfaceC917280Zrv interfaceC917280Zrv = ((PreviewInteractLikeWidget) aCListenerS59S0100000_22.l0).getMergeContext().u;
            if (interfaceC917280Zrv != null) {
                boolValueOf = Boolean.valueOf(interfaceC917280Zrv.LIZ());
            } else {
                boolValueOf = null;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("preview digg button click, diggResult = ");
            sb2.append(boolValueOf);
            ALogger.i("preview_digg", StringBuilderCache.release(sb2));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb3 = new StringBuilder();
                sb3.append(System.currentTimeMillis());
                sb3.append(",2,");
                sb3.append(aCListenerS59S0100000_22.toString());
                sb3.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb3.append(simpleName);
                sb3.append(',');
                sb3.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb3.toString());
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.w.interactwidget.PreviewInteractLikeWidget$onBind$1", "com_ss_android_ugc_aweme_feed_widget_interactwidget_PreviewInteractLikeWidget$onBind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$41(ACListenerS59S0100000_22 aCListenerS59S0100000_22, View view) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        String simpleName;
        RelatedSearchAdCommentHeaderView relatedSearchAdCommentHeaderView = (RelatedSearchAdCommentHeaderView) aCListenerS59S0100000_22.l0;
        relatedSearchAdCommentHeaderView.getClass();
        relatedSearchAdCommentHeaderView.LJJIFFI("trending_words_click");
        Uri.Builder builderAppendQueryParameter = new Uri.Builder().scheme("aweme").authority("search").appendQueryParameter("keyword", relatedSearchAdCommentHeaderView.j).appendQueryParameter("search_from", relatedSearchAdCommentHeaderView.LJJ()).appendQueryParameter("enter_from", relatedSearchAdCommentHeaderView.LJIIIZ().getEventType()).appendQueryParameter("search_style", LiveAudienceAvatarConfig.DEFAULT).appendQueryParameter("tab_status", ProfileManager.VERSION);
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(relatedSearchAdCommentHeaderView.LIZLLL());
        if (awemeRawAdLIZIZ == null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("from_customer_id", String.valueOf(awemeRawAdLIZIZ.getCustomerId())), TuplesKt.to("from_video_id", awemeRawAdLIZIZ.getVideoId()), TuplesKt.to("from_cid", awemeRawAdLIZIZ.getCreativeIdStr()))));
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        }
        String string = builderAppendQueryParameter.appendQueryParameter("client_engine_extra", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString).build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(relatedSearchAdCommentHeaderView.a, string);
        smartRouteBuildRoute.withParam("group_id", relatedSearchAdCommentHeaderView.LIZLLL().getGroupId());
        smartRouteBuildRoute.withParam("needBack2Origin", ProfileManager.VERSION);
        smartRouteBuildRoute.withParam("show_loading_when_load_plugin", 1);
        smartRouteBuildRoute.open();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS59S0100000_22.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.he.RelatedSearchAdCommentHeaderView$displayView$2", "com_ss_android_ugc_aweme_header_RelatedSearchAdCommentHeaderView$displayView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$48(ACListenerS59S0100000_22 aCListenerS59S0100000_22, View view) {
        String aid;
        Long l;
        String str;
        String str2;
        Aweme aweme;
        Aweme aweme2;
        Aweme aweme3;
        C2184631AVe c2184631AVe = (C2184631AVe) aCListenerS59S0100000_22.l0;
        com.ss.android.ugc.aweme.profile.model.User user = c2184631AVe.h;
        String simpleName = null;
        if (user != null) {
            String uid = user.getUid();
            String str3 = "";
            if (uid == null) {
                uid = "";
            }
            String secUid = user.getSecUid();
            if (secUid != null) {
                str3 = secUid;
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            C2184731AVo c2184731AVoH2 = c2184631AVe.h2();
            if (c2184731AVoH2 != null && (aweme3 = c2184731AVoH2.g) != null) {
                aid = aweme3.getAid();
            } else {
                aid = null;
            }
            eventMapBuilderNewBuilder.appendParam("group_id", aid);
            C2184731AVo c2184731AVoH22 = c2184631AVe.h2();
            if (c2184731AVoH22 != null && (aweme2 = c2184731AVoH22.g) != null) {
                l = aweme2.authorUserId;
            } else {
                l = null;
            }
            eventMapBuilderNewBuilder.appendParam("to_user_id", l);
            eventMapBuilderNewBuilder.appendParam("gold_coins_enter_from", "comment_board");
            C2184731AVo c2184731AVoH23 = c2184631AVe.h2();
            if (c2184731AVoH23 != null) {
                str = c2184731AVoH23.h;
            } else {
                str = null;
            }
            eventMapBuilderNewBuilder.appendParam("enter_from", str);
            eventMapBuilderNewBuilder.appendParam("previous_page", "personal_homepage");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_personal_detail", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.incentive_social.sendgold.adapter.GoldInteractionDialogViewHolder", "com.ss.android.ugc.incentive_social.sendgold.adapter.GoldInteractionDialogViewHolder", "toProfile", "(Lcom/ss/android/ugc/aweme/profile/model/User;)V", "0");
            C2184731AVo c2184731AVoH24 = c2184631AVe.h2();
            if (c2184731AVoH24 != null && (aweme = c2184731AVoH24.g) != null) {
                aweme.getAid();
            }
            c2184631AVe.h2();
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(c2184631AVe.a, "//user/profile");
            C2184731AVo c2184731AVoH25 = c2184631AVe.h2();
            if (c2184731AVoH25 != null) {
                str2 = c2184731AVoH25.h;
            } else {
                str2 = null;
            }
            smartRouteBuildRoute.withParam("enter_from", str2);
            smartRouteBuildRoute.withParam("uid", uid);
            smartRouteBuildRoute.withParam("sec_user_id", str3);
            smartRouteBuildRoute.withParam("profile_enterprise_type", user.getCommerceUserLevel());
            smartRouteBuildRoute.open();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS59S0100000_22.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.inc1.sen7.ada.GoldInteractionDialogViewHolder$1", "com_ss_android_ugc_incentive_social_sendgold_adapter_GoldInteractionDialogViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$40(Y.ACListenerS59S0100000_22 r18, android.view.View r19) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 532
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS59S0100000_22.LIZ$40(Y.ACListenerS59S0100000_22, android.view.View):void");
    }
}
