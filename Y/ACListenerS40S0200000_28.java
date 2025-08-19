package Y;

import X.AnonymousClass1939;
import X.C06RF;
import X.C0LMC;
import X.C0VSS;
import X.C0XNL;
import X.C1002310c54;
import X.C1025120cfr;
import X.C1042103vc;
import X.C1298230jmM;
import X.C1298250jmO;
import X.C1298460jmj;
import X.C1305620jyH;
import X.C1308570k32;
import X.C1309110k3u;
import X.C1309120k3v;
import X.C1311300k7R;
import X.C1311310k7S;
import X.C1318760kJT;
import X.C1324520kSl;
import X.C1326160kVP;
import X.C1328760kZb;
import X.C1328770kZc;
import X.C1328840kZj;
import X.C1328860kZl;
import X.C1328880kZn;
import X.C1328930kZs;
import X.C1329160kaF;
import X.C1332480kfb;
import X.C1333150kgg;
import X.C1334550kiw;
import X.C1336170klY;
import X.C1338160kol;
import X.C1342200kvH;
import X.C1343040kwd;
import X.C1343050kwe;
import X.C1347550l3u;
import X.C1347880l4R;
import X.C1348220l4z;
import X.C1348750l5q;
import X.C1350140l85;
import X.C1350170l88;
import X.C1350210l8C;
import X.C1373505Ja;
import X.C14MQ;
import X.C1710270uUw;
import X.C1723450uqC;
import X.C1740710vI2;
import X.C1744080vNT;
import X.C1748690vUu;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C19287210Qx;
import X.C194733110m;
import X.C1972707hK;
import X.C1B0H;
import X.C20139813kP;
import X.C20140813kZ;
import X.C20174813q3;
import X.C207643167a;
import X.C20796316Ji;
import X.C2242281Cil;
import X.C2244551CmQ;
import X.C2249061Cth;
import X.C2271831DpK;
import X.C2352821Gwf;
import X.C236800p1;
import X.C838680WoR;
import X.C882420Ycn;
import X.InterfaceC1297890jlo;
import X.InterfaceC1309030k3m;
import X.InterfaceC1329120kaB;
import X.InterfaceC1334560kix;
import X.InterfaceC1350190l8A;
import X.InterfaceC2195308c8;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewStub;
import android.view.animation.DecelerateInterpolator;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import bolts.Task;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.livesdk.jsbridge.methods.draft.SerializeUtilKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.learning.feed.card.viewholder.base.LearningBaseNormalCardHolder;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.im.platform.PlatformAbility;
import com.im.platform.aweme.ug.IShareAbility;
import com.ixigua.videomanage.search.CreateVideoManageSearchActivity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.commerce_challenge_api.service.ICommerceChallengeService;
import com.ss.android.ugc.aweme.commercialize.ILegacyCommercializeService;
import com.ss.android.ugc.aweme.commercialize.depend.AdCardDependManager;
import com.ss.android.ugc.aweme.commercialize.utils.AdOpenUtilsService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.common.MobClick;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.param.FollowShotDetailParam;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.discover.model.CommerceChallengeBanner;
import com.ss.android.ugc.aweme.discover.model.CommerceChallengeTask;
import com.ss.android.ugc.aweme.discover.model.TaskDetailLiteStruct;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.favorites.exp.FavoritesOptBySocialExp;
import com.ss.android.ugc.aweme.favorites.ui.video.sub.FavoritePrivacyToggleDialog;
import com.ss.android.ugc.aweme.favorites.ui.video.sub.FavoritesSubFragmentVideoList;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.CardStruct;
import com.ss.android.ugc.aweme.feed.model.FavoritesFolderInfo;
import com.ss.android.ugc.aweme.feed.model.search.VisionSearch;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.bottomaction.BottomActionTracker;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomVisionSearchEntrancePresenter;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.utils.AwemeMaterialUtil;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.fund.redpacket.preview.RedPacketCoverPreviewActivity;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi;
import com.ss.android.ugc.aweme.im.business.favoriteawemedialog.MyFavoriteAwemeDialog;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.searchshare.SearchShareFragment;
import com.ss.android.ugc.aweme.im.sdk.searchshare.view.SearchShareHeadView;
import com.ss.android.ugc.aweme.im.service.security.LinkScene;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.listen.experiment.ListenAwemePlayerUIShootOptExperiment;
import com.ss.android.ugc.aweme.listen.v2.EntranceParam;
import com.ss.android.ugc.aweme.listen.v2.util.ListenAwemePanelKt;
import com.ss.android.ugc.aweme.listen.v2.viewmodel.ListenAwemeFragmentVM;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.movie.widget.half.HalfMovieHeaderInfoWidget;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.model.OriginalMaterial;
import com.ss.android.ugc.aweme.music.ui.EditOriginMusicTitleActivity;
import com.ss.android.ugc.aweme.music.v2.header.LunaMusicDetailHeadMainMusicView;
import com.ss.android.ugc.aweme.music.v2.presenter.MusicDetailHeadPresenter;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.model.SearchPOI;
import com.ss.android.ugc.aweme.poi.ui.feed.PoiFlippedRestaurantBottomWidget;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.HotListStruct;
import com.ss.android.ugc.aweme.profile.model.PublishLinkContent;
import com.ss.android.ugc.aweme.profile.model.PublishRemindInfo;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.ui.PunishInfoBottomSheetDialog;
import com.ss.android.ugc.aweme.quick.flashmob.FeedButtonFlashMob4ServerPresenter;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.BusinessComponentServiceUtils;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.common.Callback;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.flow.FlowConfig;
import com.ss.android.ugc.aweme.services.external.ui.PoiConfig;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.aweme.setting.services.SettingServiceImpl;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.teen.TeenHotSpot;
import com.ss.android.ugc.aweme.teen.albumfeed.ui.fragment.TeenAlbumFeedFragment;
import com.ss.android.ugc.aweme.teen.albumfeed.ui.view.TeenAlbumLandscapePlayControlWidgetView;
import com.ss.android.ugc.aweme.teen.albumfeed.viewmodel.TeenAlbumActivityVM;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.commonfeed.actionapi.TeenAwemeActionApi;
import com.ss.android.ugc.aweme.teen.commonfeed.api.mob.MobParams;
import com.ss.android.ugc.aweme.teen.commonfeed.feedwidget.TeenDiggWidget;
import com.ss.android.ugc.aweme.teen.commonfeed.feedwidget.TeenDiggWidget$getBaseVideoItemView$1;
import com.ss.android.ugc.aweme.teen.commonfeed.feedwidget.view.TeenLandscapePlayControlWidgetView;
import com.ss.android.ugc.aweme.teen.commonfeed.ui.widget.DiggAnimationView;
import com.ss.android.ugc.aweme.trends.pagedata.TrendsDetailActivityPageData;
import com.ss.android.ugc.aweme.trends.utils.TrendsDetailMobUtils;
import com.ss.android.ugc.aweme.trends.utils.TrendsDetailUtils;
import com.ss.android.ugc.aweme.trends.viewholder.TrendsDetailMaterialCardViewHolder;
import com.ss.android.ugc.aweme.util.MusicCoverUnavailableReason;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.aweme.BtnPropertyStruct;
import com.ss.ugc.aweme.EditorComposer;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import com.ss.ugc.aweme.GuideBtnStruct;
import com.ss.ugc.aweme.TrendsInfo;
import com.ss.ugc.aweme.TrendsMaterial;
import com.ss.ugc.aweme.creation.DataConfig;
import com.ss.ugc.aweme.creation.album.AlbumComposer;
import com.ss.ugc.aweme.creation.camera.CameraComposer;
import com.ss.ugc.aweme.poi.POIModel;
import defpackage.v2;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS22S2200000_24;
import kotlin.jvm.internal.ALambdaS501S0200000_28;
import kotlin.jvm.internal.ALambdaS563S0200000_38;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import om.ss.android.ugc.aweme.relatedsearch.ui.fragment.RelatedSearchLayout;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public class ACListenerS40S0200000_28 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;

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
        }
    }

    public static final void onClick$0(ACListenerS40S0200000_28 aCListenerS40S0200000_28, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS40S0200000_28, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS40S0200000_28.class.getName());
            LIZ$0(aCListenerS40S0200000_28, view);
        }
    }

    public static final void onClick$1(ACListenerS40S0200000_28 aCListenerS40S0200000_28, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS40S0200000_28, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS40S0200000_28.class.getName());
            LIZ$1(aCListenerS40S0200000_28, view);
        }
    }

    public static final void onClick$10(ACListenerS40S0200000_28 aCListenerS40S0200000_28, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$9(aCListenerS40S0200000_28, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS40S0200000_28.class.getName());
            LIZ$9(aCListenerS40S0200000_28, view);
        }
    }

    public static final void onClick$11(ACListenerS40S0200000_28 aCListenerS40S0200000_28, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$10(aCListenerS40S0200000_28, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS40S0200000_28.class.getName());
            LIZ$10(aCListenerS40S0200000_28, view);
        }
    }

    public static final void onClick$12(ACListenerS40S0200000_28 aCListenerS40S0200000_28, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$11(aCListenerS40S0200000_28, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS40S0200000_28.class.getName());
            LIZ$11(aCListenerS40S0200000_28, view);
        }
    }

    public static final void onClick$13(ACListenerS40S0200000_28 aCListenerS40S0200000_28, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$12(aCListenerS40S0200000_28, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS40S0200000_28.class.getName());
            LIZ$12(aCListenerS40S0200000_28, view);
        }
    }

    public static final void onClick$14(ACListenerS40S0200000_28 aCListenerS40S0200000_28, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$13(aCListenerS40S0200000_28, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS40S0200000_28.class.getName());
            LIZ$13(aCListenerS40S0200000_28, view);
        }
    }

    public static final void onClick$15(ACListenerS40S0200000_28 aCListenerS40S0200000_28, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$14(aCListenerS40S0200000_28, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS40S0200000_28.class.getName());
            LIZ$14(aCListenerS40S0200000_28, view);
        }
    }

    public static final void onClick$16(ACListenerS40S0200000_28 aCListenerS40S0200000_28, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$15(aCListenerS40S0200000_28, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS40S0200000_28.class.getName());
            LIZ$15(aCListenerS40S0200000_28, view);
        }
    }

    public static final void onClick$19(ACListenerS40S0200000_28 aCListenerS40S0200000_28, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$16(aCListenerS40S0200000_28, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS40S0200000_28.class.getName());
            LIZ$16(aCListenerS40S0200000_28, view);
        }
    }

    public static final void onClick$2(ACListenerS40S0200000_28 aCListenerS40S0200000_28, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS40S0200000_28, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS40S0200000_28.class.getName());
            LIZ$2(aCListenerS40S0200000_28, view);
        }
    }

    public static final void onClick$20(ACListenerS40S0200000_28 aCListenerS40S0200000_28, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$17(aCListenerS40S0200000_28, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS40S0200000_28.class.getName());
            LIZ$17(aCListenerS40S0200000_28, view);
        }
    }

    public static final void onClick$21(ACListenerS40S0200000_28 aCListenerS40S0200000_28, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$18(aCListenerS40S0200000_28, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS40S0200000_28.class.getName());
            LIZ$18(aCListenerS40S0200000_28, view);
        }
    }

    public static final void onClick$22(ACListenerS40S0200000_28 aCListenerS40S0200000_28, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$19(aCListenerS40S0200000_28, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS40S0200000_28.class.getName());
            LIZ$19(aCListenerS40S0200000_28, view);
        }
    }

    public static final void onClick$23(ACListenerS40S0200000_28 aCListenerS40S0200000_28, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$20(aCListenerS40S0200000_28, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS40S0200000_28.class.getName());
            LIZ$20(aCListenerS40S0200000_28, view);
        }
    }

    public static final void onClick$24(ACListenerS40S0200000_28 aCListenerS40S0200000_28, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$21(aCListenerS40S0200000_28, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS40S0200000_28.class.getName());
            LIZ$21(aCListenerS40S0200000_28, view);
        }
    }

    public static final void onClick$25(ACListenerS40S0200000_28 aCListenerS40S0200000_28, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$22(aCListenerS40S0200000_28, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS40S0200000_28.class.getName());
            LIZ$22(aCListenerS40S0200000_28, view);
        }
    }

    public static final void onClick$26(ACListenerS40S0200000_28 aCListenerS40S0200000_28, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$23(aCListenerS40S0200000_28, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS40S0200000_28.class.getName());
            LIZ$23(aCListenerS40S0200000_28, view);
        }
    }

    public static final void onClick$27(ACListenerS40S0200000_28 aCListenerS40S0200000_28, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$24(aCListenerS40S0200000_28, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS40S0200000_28.class.getName());
            LIZ$24(aCListenerS40S0200000_28, view);
        }
    }

    public static final void onClick$28(ACListenerS40S0200000_28 aCListenerS40S0200000_28, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$25(aCListenerS40S0200000_28, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS40S0200000_28.class.getName());
            LIZ$25(aCListenerS40S0200000_28, view);
        }
    }

    public static final void onClick$29(ACListenerS40S0200000_28 aCListenerS40S0200000_28, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$26(aCListenerS40S0200000_28, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS40S0200000_28.class.getName());
            LIZ$26(aCListenerS40S0200000_28, view);
        }
    }

    public static final void onClick$3(ACListenerS40S0200000_28 aCListenerS40S0200000_28, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS40S0200000_28, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS40S0200000_28.class.getName());
            LIZ$3(aCListenerS40S0200000_28, view);
        }
    }

    public static final void onClick$30(ACListenerS40S0200000_28 aCListenerS40S0200000_28, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$27(aCListenerS40S0200000_28, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS40S0200000_28.class.getName());
            LIZ$27(aCListenerS40S0200000_28, view);
        }
    }

    public static final void onClick$33(ACListenerS40S0200000_28 aCListenerS40S0200000_28, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$28(aCListenerS40S0200000_28, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS40S0200000_28.class.getName());
            LIZ$28(aCListenerS40S0200000_28, view);
        }
    }

    public static final void onClick$4(ACListenerS40S0200000_28 aCListenerS40S0200000_28, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS40S0200000_28, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS40S0200000_28.class.getName());
            LIZ$4(aCListenerS40S0200000_28, view);
        }
    }

    public static final void onClick$5(ACListenerS40S0200000_28 aCListenerS40S0200000_28, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS40S0200000_28, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS40S0200000_28.class.getName());
            LIZ$5(aCListenerS40S0200000_28, view);
        }
    }

    public static final void onClick$6(ACListenerS40S0200000_28 aCListenerS40S0200000_28, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS40S0200000_28, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS40S0200000_28.class.getName());
            LIZ$6(aCListenerS40S0200000_28, view);
        }
    }

    public static final void onClick$7(ACListenerS40S0200000_28 aCListenerS40S0200000_28, View view) {
        C1347880l4R c1347880l4R = (C1347880l4R) aCListenerS40S0200000_28.l0;
        View.OnClickListener onClickListener = (View.OnClickListener) aCListenerS40S0200000_28.l1;
        c1347880l4R.getClass();
        onClickListener.onClick(view);
        c1347880l4R.x.invoke();
    }

    public static final void onClick$8(ACListenerS40S0200000_28 aCListenerS40S0200000_28, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS40S0200000_28, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS40S0200000_28.class.getName());
            LIZ$7(aCListenerS40S0200000_28, view);
        }
    }

    public static final void onClick$9(ACListenerS40S0200000_28 aCListenerS40S0200000_28, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$8(aCListenerS40S0200000_28, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS40S0200000_28.class.getName());
            LIZ$8(aCListenerS40S0200000_28, view);
        }
    }

    public static final void onClick$31(ACListenerS40S0200000_28 aCListenerS40S0200000_28, View view) {
        C20796316Ji c20796316Ji = (C20796316Ji) aCListenerS40S0200000_28.l0;
        SearchPOI searchPOI = (SearchPOI) aCListenerS40S0200000_28.l1;
        c20796316Ji.getClass();
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", "poi_choose_page");
        C1002310c54.LIZJ("more_info_click", eventMapBuilder.builder());
        SmartRouter.buildRoute(c20796316Ji.getContext(), searchPOI.LJLJJI().LIZJ()).open();
    }

    public static final void onClick$32(ACListenerS40S0200000_28 aCListenerS40S0200000_28, View view) {
        C0LMC c0lmc = (C0LMC) aCListenerS40S0200000_28.l0;
        PoiStruct poiStruct = (PoiStruct) aCListenerS40S0200000_28.l1;
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(c0lmc.getContext(), "//poi/detail");
        C207643167a c207643167a = new C207643167a();
        c207643167a.LJII = poiStruct.poiId;
        c207643167a.LJJIJIIJI = "0";
        c207643167a.LJIIJ = poiStruct.poiName;
        c207643167a.LJJIIJZLJL = "click_feed_bar";
        c207643167a.LJIILIIL = "poi_page";
        c207643167a.LJ(poiStruct);
        smartRouteBuildRoute.withParam("poi_bundle", c207643167a.LJI());
        smartRouteBuildRoute.open();
    }

    public static final void onClick$17(ACListenerS40S0200000_28 aCListenerS40S0200000_28, View view) {
        C19287210Qx c19287210Qx = (C19287210Qx) aCListenerS40S0200000_28.l0;
        HotListStruct hotListStruct = (HotListStruct) aCListenerS40S0200000_28.l1;
        c19287210Qx.getClass();
        if (hotListStruct.getSchema() != null) {
            String schema = hotListStruct.getSchema();
            String strLJJIJL = c19287210Qx.LJJIJL();
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", strLJJIJL);
            eventMapBuilderNewBuilder.appendParam("enter_method", "official_account_entrance");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_hot_search_board", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.panda.PandaHeaderContainerA", "com.ss.android.ugc.aweme.profile.panda.PandaHeaderContainerA", "lambda$displayHotSpotRank$0", "(Lcom/ss/android/ugc/aweme/profile/model/HotListStruct;Landroid/view/View;)V", "0");
            ILegacyCommercializeService.CC.impl().LJIIIZ().startAdsAppActivity(c19287210Qx.LJJIJIIJI(), schema, null);
        }
    }

    public static void LIZ$1(ACListenerS40S0200000_28 aCListenerS40S0200000_28, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.LIZ((View) aCListenerS40S0200000_28.l0, 800L)) {
            Context context = ((View) aCListenerS40S0200000_28.l0).getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            if (!NetworkUtils.isNetworkAvailable(context)) {
                DmtToast.makeNeutralToast(((View) aCListenerS40S0200000_28.l0).getContext(), R.string.network_unavailable).show();
            } else {
                LearningBaseNormalCardHolder learningBaseNormalCardHolder = (LearningBaseNormalCardHolder) aCListenerS40S0200000_28.l1;
                Aweme aweme = learningBaseNormalCardHolder.c;
                if (aweme != null) {
                    Context context2 = learningBaseNormalCardHolder.itemView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    ((LearningBaseNormalCardHolder) aCListenerS40S0200000_28.l1).p2(new C14MQ(context2, ((LearningBaseNormalCardHolder) aCListenerS40S0200000_28.l1).h.getScene(), aweme, ((LearningBaseNormalCardHolder) aCListenerS40S0200000_28.l1).d, null, 480));
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS40S0200000_28.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.lea.f.car.vie.ba.LearningBaseNormalCardHolder$setActionListeners$$inlined$setDebounceAndNetCheckClickListener$default$1", "com_bytedance_ies_ugc_aweme_learning_feed_card_viewholder_base_LearningBaseNormalCardHolder$setActionListeners$$inlined$setDebounceAndNetCheckClickListener$default$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$10(ACListenerS40S0200000_28 aCListenerS40S0200000_28, View view) {
        String simpleName;
        SearchShareHeadView searchHeadListView = ((SearchShareFragment) aCListenerS40S0200000_28.l0).getSearchHeadListView();
        if (searchHeadListView != null) {
            searchHeadListView.LIZ();
        }
        SearchShareHeadView searchHeadListView2 = ((SearchShareFragment) aCListenerS40S0200000_28.l0).getSearchHeadListView();
        if (searchHeadListView2 != null) {
            searchHeadListView2.d.setText("");
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS212S0100000_28((FrameLayout) aCListenerS40S0200000_28.l1, 14));
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.start();
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(((SearchShareFragment) aCListenerS40S0200000_28.l0).getSearchHeight(), ((SearchShareFragment) aCListenerS40S0200000_28.l0).getINIT_HEIGHT());
        valueAnimatorOfInt.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfInt.addUpdateListener(new AUListenerS212S0100000_28((SearchShareFragment) aCListenerS40S0200000_28.l0, 15));
        valueAnimatorOfInt.setDuration(300L);
        SearchShareFragment searchShareFragment = (SearchShareFragment) aCListenerS40S0200000_28.l0;
        if (searchShareFragment.mCanDoAnim && searchShareFragment.getMHeight() != ((SearchShareFragment) aCListenerS40S0200000_28.l0).getINIT_HEIGHT()) {
            valueAnimatorOfInt.start();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS40S0200000_28.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.sea7.SearchShareFragment$initSearchView$1", "com_ss_android_ugc_aweme_im_sdk_searchshare_SearchShareFragment$initSearchView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$12(ACListenerS40S0200000_28 aCListenerS40S0200000_28, View view) {
        final Aweme aweme;
        Aweme aweme2;
        ListenAwemeFragmentVM listenAwemeFragmentVMU = ((C1348220l4z) aCListenerS40S0200000_28.l0).U();
        String simpleName = null;
        if (listenAwemeFragmentVMU != null) {
            TrackerAttributionWrapper.mobClickHelperOnEventV3("listen_video_follow_shoot_click", C20139813kP.LJIIIZ(listenAwemeFragmentVMU, null).builder(), "com.ss.android.ugc.aweme.listen.v2.mob.MobKt", "com.ss.android.ugc.aweme.listen.v2.mob.MobKt", "listenShootEntranceClickEvent", "(Lcom/ss/android/ugc/aweme/listen/v2/viewmodel/ListenAwemeFragmentVM;)V", ProfileManager.VERSION);
        }
        if (((Number) ListenAwemePlayerUIShootOptExperiment.LIZIZ.getValue()).intValue() == 2) {
            C1348220l4z c1348220l4z = (C1348220l4z) aCListenerS40S0200000_28.l0;
            C20140813kZ c20140813kZ = (C20140813kZ) aCListenerS40S0200000_28.l1;
            if (c20140813kZ != null) {
                aweme2 = c20140813kZ.getAweme();
            } else {
                aweme2 = null;
            }
            c1348220l4z.d0(aweme2);
        } else {
            final C1348220l4z c1348220l4z2 = (C1348220l4z) aCListenerS40S0200000_28.l0;
            C20140813kZ c20140813kZ2 = (C20140813kZ) aCListenerS40S0200000_28.l1;
            if (c20140813kZ2 != null) {
                aweme = c20140813kZ2.getAweme();
            } else {
                aweme = null;
            }
            c1348220l4z2.getClass();
            if (aweme != null) {
                C1347550l3u c1347550l3u = C1347550l3u.LIZ;
                FragmentActivity fragmentActivityT = c1348220l4z2.T();
                c1347550l3u.getClass();
                if (C1347550l3u.LIZLLL(fragmentActivityT, aweme, false) != MusicCoverUnavailableReason.ENABLE) {
                    c1348220l4z2.d0(aweme);
                } else {
                    IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).asyncService("ListenAweme", new SimpleServiceLoadCallback() { // from class: com.ss.android.ugc.aweme.listen.v2.presenter.action.ListenAwemeShootPresenter$navToRecordPage$1
                        @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                        public final void onLoad(AsyncAVService service, long j) {
                            Intrinsics.checkNotNullParameter(service, "service");
                            Creation creation = CreationDslKt.creation(new ALambdaS896S0100000_12(aweme, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR));
                            IComposerService iComposerServiceComposerService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).composerService();
                            FragmentActivity fragmentActivityT2 = c1348220l4z2.T();
                            Intrinsics.checkNotNull(fragmentActivityT2);
                            CameraComposer camera = creation.getCamera();
                            Intrinsics.checkNotNull(camera);
                            EditorComposer infiniEditor = creation.getInfiniEditor();
                            Intrinsics.checkNotNull(infiniEditor);
                            iComposerServiceComposerService.startCamera(fragmentActivityT2, camera, infiniEditor, creation.getPublish(), creation.getBizData(), (DataConfig) null, (FeatureConfig) null, (FlowConfig) null, (AlbumComposer) null, (Callback) null);
                        }
                    });
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS40S0200000_28.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lis1.v2.pre.act1.ListenAwemeShootPresenter$onBind$1", "com_ss_android_ugc_aweme_listen_v2_presenter_action_ListenAwemeShootPresenter$onBind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$13(ACListenerS40S0200000_28 aCListenerS40S0200000_28, View view) {
        String str;
        HalfMovieHeaderInfoWidget halfMovieHeaderInfoWidget = (HalfMovieHeaderInfoWidget) aCListenerS40S0200000_28.l0;
        User user = (User) aCListenerS40S0200000_28.l1;
        halfMovieHeaderInfoWidget.getClass();
        C2249061Cth.LIZLLL();
        C2249061Cth c2249061Cth = C2249061Cth.LJFF;
        C1B0H c1b0h = new C1B0H("aweme://user/profile/" + user.getUid());
        c1b0h.LIZIZ("sec_user_id", user.getSecUid());
        c1b0h.LIZIZ("enter_from", "prop_page");
        c2249061Cth.LJIIIZ(c1b0h.LIZJ());
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_method", "click_name");
        eventMapBuilderNewBuilder.appendParam("to_user_id", user.getUid());
        eventMapBuilderNewBuilder.appendParam("relation_tag", user.getFollowStatus());
        C1342200kvH c1342200kvH = halfMovieHeaderInfoWidget.f11363t;
        String simpleName = null;
        if (c1342200kvH == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentData");
            c1342200kvH = null;
        }
        int i = c1342200kvH.LIZ;
        if (1 <= i && i < 4) {
            str = "jianying_mv_page";
        } else {
            str = "mv_page";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        TrackerAttributionWrapper.LJFF("enter_personal_detail", eventMapBuilderNewBuilder.builder(), C1336170klY.LIZIZ(halfMovieHeaderInfoWidget.c.b, "enter_personal_detail"), "com.ss.android.ugc.aweme.movie.widget.half.HalfMovieHeaderInfoWidget", "com.ss.android.ugc.aweme.movie.widget.half.HalfMovieHeaderInfoWidget", "toAuthorProfile", "(Lcom/ss/android/ugc/aweme/profile/model/User;)V");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS40S0200000_28.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mov1.w.hal1.HalfMovieHeaderInfoWidget$updateAuthorUI$1$3", "com_ss_android_ugc_aweme_movie_widget_half_HalfMovieHeaderInfoWidget$updateAuthorUI$1$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$14(ACListenerS40S0200000_28 aCListenerS40S0200000_28, View view) {
        MusicDetailHeadPresenter musicDetailHeadPresenter;
        C06RF c06rf = ((LunaMusicDetailHeadMainMusicView) aCListenerS40S0200000_28.l0).c;
        String simpleName = null;
        if ((c06rf instanceof MusicDetailHeadPresenter) && (musicDetailHeadPresenter = (MusicDetailHeadPresenter) c06rf) != null) {
            Music music = (Music) aCListenerS40S0200000_28.l1;
            Intrinsics.checkNotNullParameter(music, "music");
            MobClick mobClickObtain = MobClick.obtain();
            mobClickObtain.setEventName("edit_title");
            mobClickObtain.setLabelName("song_cover");
            mobClickObtain.setValue(String.valueOf(music.getId()));
            MobClickHelper.onEvent(mobClickObtain);
            MobClick mobClickObtain2 = MobClick.obtain();
            mobClickObtain2.setEventName("original_title_click");
            mobClickObtain2.setLabelName("original_music");
            MobClickHelper.onEvent(mobClickObtain2);
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("music_id", music.getId());
            eventMapBuilderNewBuilder.appendParam("enter_from", "single_song");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("click_edit_sound_name", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.music.v2.presenter.MusicDetailHeadPresenter", "com.ss.android.ugc.aweme.music.v2.presenter.MusicDetailHeadPresenter", "onEditTileClick", "(Lcom/ss/android/ugc/aweme/music/model/Music;)V", "0");
            FragmentActivity fragmentActivity = musicDetailHeadPresenter.LIZ;
            Intent intent = new Intent(fragmentActivity, (Class<?>) EditOriginMusicTitleActivity.class);
            intent.putExtra("MUSIC_TITLE", String.valueOf(music.getId()));
            Fragment fragmentFindFragmentByTag = fragmentActivity.getSupportFragmentManager().findFragmentByTag("music_detail_fragment_tag");
            if (fragmentFindFragmentByTag != null) {
                fragmentFindFragmentByTag.startActivityForResult(intent, 0);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS40S0200000_28.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.v2.he.LunaMusicDetailHeadMainMusicView$bindMusicTitle$1$3", "com_ss_android_ugc_aweme_music_v2_header_LunaMusicDetailHeadMainMusicView$bindMusicTitle$1$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$17(ACListenerS40S0200000_28 aCListenerS40S0200000_28, View view) {
        String uid;
        String uid2;
        Context context;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS40S0200000_28.l0)) {
            if (!com.bytedance.common.utility.NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
                View view2 = (View) ((C194733110m) aCListenerS40S0200000_28.l1).LIZJ.getValue();
                if (view2 != null && (context = view2.getContext()) != null) {
                    DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, context, context.getString(R.string.__res_0x7f116154), null, null, 0, false, null, false, 252, null);
                }
            } else {
                C2244551CmQ c2244551CmQ = (C2244551CmQ) ((C194733110m) aCListenerS40S0200000_28.l1).LIZLLL.getValue();
                Object[] objArr = new Object[3];
                objArr[0] = 2;
                User userLIZJ = ((C194733110m) aCListenerS40S0200000_28.l1).LIZJ();
                if (userLIZJ != null) {
                    uid = userLIZJ.getUid();
                } else {
                    uid = null;
                }
                objArr[1] = uid;
                objArr[2] = 2;
                c2244551CmQ.sendRequest(objArr);
                User userLIZJ2 = ((C194733110m) aCListenerS40S0200000_28.l1).LIZJ();
                if (userLIZJ2 != null) {
                    uid2 = userLIZJ2.getUid();
                } else {
                    uid2 = null;
                }
                C2242281Cil.LJFF(1, "message_fans", uid2, ((C1324520kSl) ((C194733110m) aCListenerS40S0200000_28.l1).LIZ).LIZ.N, null, null, null, null, null, 496);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS40S0200000_28.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.soc.ut.NotificationRelationBtnHelper$initFollowReqBtn$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_socialnotice_utils_NotificationRelationBtnHelper$initFollowReqBtn$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$18(ACListenerS40S0200000_28 aCListenerS40S0200000_28, View view) {
        String simpleName;
        C1343040kwd c1343040kwd = (C1343040kwd) aCListenerS40S0200000_28.l0;
        TaskDetailLiteStruct taskDetailLiteStruct = (TaskDetailLiteStruct) aCListenerS40S0200000_28.l1;
        if (c1343040kwd.B == null) {
            c1343040kwd.B = ((ICommerceChallengeService) c1343040kwd.f3236O.getValue()).LJIIZILJ(c1343040kwd.a, c1343040kwd.A, taskDetailLiteStruct, C1329160kaF.LIZ(taskDetailLiteStruct), null, null);
        }
        InterfaceC1329120kaB interfaceC1329120kaB = c1343040kwd.B;
        if (interfaceC1329120kaB != null) {
            interfaceC1329120kaB.show();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS40S0200000_28.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.pro10.w.hal1.HalfStickerHeaderInfoWidget$showTaskLiteCard$1", "com_ss_android_ugc_aweme_sticker_prop_widget_half_HalfStickerHeaderInfoWidget$showTaskLiteCard$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$19(ACListenerS40S0200000_28 aCListenerS40S0200000_28, View view) {
        String simpleName;
        C1343050kwe c1343050kwe = (C1343050kwe) aCListenerS40S0200000_28.l0;
        TaskDetailLiteStruct taskInfo = (TaskDetailLiteStruct) aCListenerS40S0200000_28.l1;
        c1343050kwe.getClass();
        Intrinsics.checkNotNullParameter(taskInfo, "taskInfo");
        if (c1343050kwe.Q == null) {
            ICommerceChallengeService iCommerceChallengeService = (ICommerceChallengeService) c1343050kwe.S.getValue();
            FragmentActivity fragmentActivity = c1343050kwe.a;
            Object value = c1343050kwe.R.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            c1343050kwe.Q = iCommerceChallengeService.LJIIZILJ(fragmentActivity, (ViewStub) value, taskInfo, C1329160kaF.LIZ(taskInfo), null, null);
        }
        InterfaceC1329120kaB interfaceC1329120kaB = c1343050kwe.Q;
        if (interfaceC1329120kaB != null) {
            interfaceC1329120kaB.show();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS40S0200000_28.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.pro10.w.StickerHeaderInfoWidget$showTaskLiteCard$1", "com_ss_android_ugc_aweme_sticker_prop_widget_StickerHeaderInfoWidget$showTaskLiteCard$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS40S0200000_28 aCListenerS40S0200000_28, View view) {
        String simpleName;
        InterfaceC1350190l8A interfaceC1350190l8A = ((C1350140l85) aCListenerS40S0200000_28.l1).c;
        String string = ((C1350170l88) aCListenerS40S0200000_28.l0).a.getText().toString();
        C1350210l8C c1350210l8C = (C1350210l8C) interfaceC1350190l8A;
        c1350210l8C.getClass();
        C838680WoR.LIZ = string;
        c1350210l8C.LIZ.i.LIZ(string);
        c1350210l8C.LIZ.d.setText(string);
        EditText editText = c1350210l8C.LIZ.d;
        editText.setSelection(editText.length());
        CreateVideoManageSearchActivity createVideoManageSearchActivity = c1350210l8C.LIZ;
        createVideoManageSearchActivity.a = 2;
        UIUtils.setViewVisibility(createVideoManageSearchActivity.i, 4);
        UIUtils.setViewVisibility(createVideoManageSearchActivity.g, 0);
        C2352821Gwf c2352821Gwf = c1350210l8C.LIZ.h;
        c2352821Gwf.s = string;
        c2352821Gwf.C = 0;
        c2352821Gwf.q = true;
        c2352821Gwf.EV();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS40S0200000_28.toString());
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

    public static void LIZ$20(ACListenerS40S0200000_28 aCListenerS40S0200000_28, View view) {
        String simpleName;
        ((DmtStatusView) aCListenerS40S0200000_28.l0).showLoading();
        TeenAlbumFeedFragment teenAlbumFeedFragment = (TeenAlbumFeedFragment) aCListenerS40S0200000_28.l1;
        if (teenAlbumFeedFragment.y != null) {
            teenAlbumFeedFragment.RV().LIZLLL(((TeenAlbumFeedFragment) aCListenerS40S0200000_28.l1).y);
        } else {
            TeenAlbumActivityVM teenAlbumActivityVMOV = teenAlbumFeedFragment.OV();
            if (teenAlbumActivityVMOV != null) {
                teenAlbumActivityVMOV.Zk1();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS40S0200000_28.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.alb12.ui.fra.TeenAlbumFeedFragment$initStatusView$landscapeErrorStatusBuilder$1", "com_ss_android_ugc_aweme_teen_albumfeed_ui_fragment_TeenAlbumFeedFragment$initStatusView$landscapeErrorStatusBuilder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$21(ACListenerS40S0200000_28 aCListenerS40S0200000_28, View view) {
        String simpleName;
        ((DmtStatusView) aCListenerS40S0200000_28.l0).showLoading();
        TeenAlbumFeedFragment teenAlbumFeedFragment = (TeenAlbumFeedFragment) aCListenerS40S0200000_28.l1;
        if (teenAlbumFeedFragment.y != null) {
            teenAlbumFeedFragment.RV().LIZLLL(((TeenAlbumFeedFragment) aCListenerS40S0200000_28.l1).y);
        } else {
            TeenAlbumActivityVM teenAlbumActivityVMOV = teenAlbumFeedFragment.OV();
            if (teenAlbumActivityVMOV != null) {
                teenAlbumActivityVMOV.Zk1();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS40S0200000_28.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.alb12.ui.fra.TeenAlbumFeedFragment$initStatusView$portraitErrorStatusBuilder$1", "com_ss_android_ugc_aweme_teen_albumfeed_ui_fragment_TeenAlbumFeedFragment$initStatusView$portraitErrorStatusBuilder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$22(ACListenerS40S0200000_28 aCListenerS40S0200000_28, View view) {
        Integer numValueOf;
        aCListenerS40S0200000_28.getClass();
        Boolean boolLIZIZ = UiExtKt.LIZIZ(view);
        String simpleName = null;
        if (boolLIZIZ != null) {
            boolLIZIZ.booleanValue();
            InterfaceC1309030k3m interfaceC1309030k3m = ((TeenAlbumLandscapePlayControlWidgetView) aCListenerS40S0200000_28.l0).h;
            if (interfaceC1309030k3m != null) {
                numValueOf = Integer.valueOf(interfaceC1309030k3m.LIZJ());
            } else {
                numValueOf = null;
            }
            IntRange intRange = new IntRange(0, 1);
            if (numValueOf != null && intRange.contains(numValueOf.intValue())) {
                TeenAlbumActivityVM teenAlbumActivityVM = (TeenAlbumActivityVM) ((TeenAlbumLandscapePlayControlWidgetView) aCListenerS40S0200000_28.l0).f12897Y.getValue();
                if (teenAlbumActivityVM != null) {
                    teenAlbumActivityVM.h = false;
                }
                InterfaceC1309030k3m interfaceC1309030k3m2 = ((TeenAlbumLandscapePlayControlWidgetView) aCListenerS40S0200000_28.l0).h;
                if (interfaceC1309030k3m2 != null) {
                    interfaceC1309030k3m2.resume();
                }
            } else {
                InterfaceC1309030k3m interfaceC1309030k3m3 = ((TeenAlbumLandscapePlayControlWidgetView) aCListenerS40S0200000_28.l0).h;
                if (interfaceC1309030k3m3 != null) {
                    interfaceC1309030k3m3.LIZ();
                }
            }
            InterfaceC1309030k3m interfaceC1309030k3m4 = ((TeenAlbumLandscapePlayControlWidgetView) aCListenerS40S0200000_28.l0).h;
            if (interfaceC1309030k3m4 != null && interfaceC1309030k3m4.LIZJ() == 2) {
                ((TeenAlbumLandscapePlayControlWidgetView) aCListenerS40S0200000_28.l0).LJJIJIIJI((ImageView) aCListenerS40S0200000_28.l1, R.drawable.__res_0x7f085dce);
            } else {
                ((TeenAlbumLandscapePlayControlWidgetView) aCListenerS40S0200000_28.l0).LJJIJIIJI((ImageView) aCListenerS40S0200000_28.l1, R.drawable.__res_0x7f085dcf);
            }
            ((TeenAlbumLandscapePlayControlWidgetView) aCListenerS40S0200000_28.l0).LJIILIIL();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS40S0200000_28.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.alb12.ui.v.TeenAlbumLandscapePlayControlWidgetView$initPlayIcon$1$1", "com_ss_android_ugc_aweme_teen_albumfeed_ui_view_TeenAlbumLandscapePlayControlWidgetView$initPlayIcon$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$25(ACListenerS40S0200000_28 aCListenerS40S0200000_28, View view) {
        Integer numValueOf;
        InterfaceC1309030k3m interfaceC1309030k3m = ((TeenLandscapePlayControlWidgetView) aCListenerS40S0200000_28.l0).h;
        String simpleName = null;
        if (interfaceC1309030k3m != null) {
            numValueOf = Integer.valueOf(interfaceC1309030k3m.LIZJ());
        } else {
            numValueOf = null;
        }
        IntRange intRange = new IntRange(0, 1);
        if (numValueOf != null && intRange.contains(numValueOf.intValue())) {
            InterfaceC1309030k3m interfaceC1309030k3m2 = ((TeenLandscapePlayControlWidgetView) aCListenerS40S0200000_28.l0).h;
            if (interfaceC1309030k3m2 != null) {
                interfaceC1309030k3m2.resume();
            }
        } else {
            InterfaceC1309030k3m interfaceC1309030k3m3 = ((TeenLandscapePlayControlWidgetView) aCListenerS40S0200000_28.l0).h;
            if (interfaceC1309030k3m3 != null) {
                interfaceC1309030k3m3.LIZ();
            }
        }
        InterfaceC1309030k3m interfaceC1309030k3m4 = ((TeenLandscapePlayControlWidgetView) aCListenerS40S0200000_28.l0).h;
        if (interfaceC1309030k3m4 != null && interfaceC1309030k3m4.LIZJ() == 2) {
            ((TeenLandscapePlayControlWidgetView) aCListenerS40S0200000_28.l0).LJJIJIIJI((ImageView) aCListenerS40S0200000_28.l1, R.drawable.__res_0x7f085dce);
        } else {
            ((TeenLandscapePlayControlWidgetView) aCListenerS40S0200000_28.l0).LJJIJIIJI((ImageView) aCListenerS40S0200000_28.l1, R.drawable.__res_0x7f085dcf);
        }
        ((TeenLandscapePlayControlWidgetView) aCListenerS40S0200000_28.l0).LJIILIIL();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS40S0200000_28.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.com12.fee16.v.TeenLandscapePlayControlWidgetView$initPlayIcon$1$1", "com_ss_android_ugc_aweme_teen_commonfeed_feedwidget_view_TeenLandscapePlayControlWidgetView$initPlayIcon$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS40S0200000_28 aCListenerS40S0200000_28, View view) {
        String cid;
        HashMap map;
        String cid2;
        ((C1328840kZj) aCListenerS40S0200000_28.l0).LJIJI("banner_click");
        Context context = ((C1328840kZj) aCListenerS40S0200000_28.l0).LJIILLIIL;
        String simpleName = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContext");
            context = null;
        }
        if (!C1328770kZc.LIZ(context, ((CommerceChallengeBanner) aCListenerS40S0200000_28.l1).getOpenUrl(), false)) {
            Context context2 = ((C1328840kZj) aCListenerS40S0200000_28.l0).LJIILLIIL;
            if (context2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mContext");
                context2 = null;
            }
            String webUrl = ((CommerceChallengeBanner) aCListenerS40S0200000_28.l1).getWebUrl();
            Challenge challenge = ((C1328840kZj) aCListenerS40S0200000_28.l0).LJIJJ;
            if (challenge != null) {
                cid = challenge.getCid();
            } else {
                cid = null;
            }
            String strLIZIZ = C1328760kZb.LIZIZ(webUrl, "challenge_banner", cid);
            Challenge challenge2 = ((C1328840kZj) aCListenerS40S0200000_28.l0).LJIJJ;
            CommerceChallengeBanner commerceChallengeBanner = (CommerceChallengeBanner) aCListenerS40S0200000_28.l1;
            Intrinsics.checkNotNullParameter(context2, "context");
            if (commerceChallengeBanner != null) {
                map = new HashMap();
                map.put("enter_from", "non_ad");
                if (challenge2 != null) {
                    cid2 = challenge2.getCid();
                } else {
                    cid2 = null;
                }
                map.put("bundle_biz_id", cid2);
                map.put("compliance_data", commerceChallengeBanner.getComplianceData());
            } else {
                map = null;
            }
            AdOpenUtilsService.LIZ().LJJIJ(context2, strLIZIZ, "", map);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS40S0200000_28.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com15.del.CommerceHeaderDelegate$updateBanner$4", "com_ss_android_ugc_aweme_commerce_challenge_impl_delegate_CommerceHeaderDelegate$updateBanner$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$5(ACListenerS40S0200000_28 aCListenerS40S0200000_28, View view) {
        String simpleName;
        CardStruct cardStructLJIJJ;
        AnonymousClass1939 anonymousClass1939LIZ;
        aCListenerS40S0200000_28.getClass();
        Context context = (Context) aCListenerS40S0200000_28.l0;
        Aweme aweme = ((C1333150kgg) aCListenerS40S0200000_28.l1).getAweme();
        Intrinsics.checkNotNullParameter(context, "context");
        if (aweme != null && (cardStructLJIJJ = CommonAdDataBaseUtils.LJIJJ(aweme)) != null && (anonymousClass1939LIZ = AdCardDependManager.LIZIZ.LIZ()) != null) {
            JSONObject cardData = cardStructLJIJJ.getCardData();
            Intrinsics.checkNotNullExpressionValue(cardData, "getCardData(...)");
            anonymousClass1939LIZ.LJJIJ(context, aweme, cardData, new JSONObject());
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS40S0200000_28.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.vie3.car4.nat11.ImageAdCardNativeView$obtainContentView$1", "com_ss_android_ugc_aweme_commercialize_views_cards_native_card_ImageAdCardNativeView$obtainContentView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$6(ACListenerS40S0200000_28 aCListenerS40S0200000_28, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS40S0200000_28.l0)) {
            View view2 = (View) aCListenerS40S0200000_28.l0;
            if (FavoritesOptBySocialExp.LIZ()) {
                FavoritesSubFragmentVideoList favoritesSubFragmentVideoList = (FavoritesSubFragmentVideoList) aCListenerS40S0200000_28.l1;
                favoritesSubFragmentVideoList.getClass();
                if (FavoritesOptBySocialExp.LIZ()) {
                    if (!AccountProxyService.userService().isLogin()) {
                        AccountProxyService.showLogin(favoritesSubFragmentVideoList.getActivity(), "folder_page", "folder_page_share");
                    } else {
                        FavoritesFolderInfo favoritesFolderInfo = favoritesSubFragmentVideoList.Q;
                        if (favoritesFolderInfo != null && favoritesFolderInfo.canShareButPrivate()) {
                            ALambdaS859S0100000_28 aLambdaS859S0100000_28 = new ALambdaS859S0100000_28(favoritesSubFragmentVideoList, 226);
                            FragmentActivity activity = favoritesSubFragmentVideoList.getActivity();
                            if (activity != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new FavoritePrivacyToggleDialog(activity, true, favoritesSubFragmentVideoList.isPublic(), new ALambdaS563S0200000_38(favoritesSubFragmentVideoList, (FavoritesSubFragmentVideoList) aLambdaS859S0100000_28, (Function0<Unit>) 24), null));
                            }
                        } else {
                            FavoritesFolderInfo favoritesFolderInfo2 = favoritesSubFragmentVideoList.Q;
                            if (favoritesFolderInfo2 != null && favoritesFolderInfo2.canShare()) {
                                favoritesSubFragmentVideoList.hW();
                            } else {
                                DmtToast.makeNeutralToast(favoritesSubFragmentVideoList.getContext(), R.string.__res_0x7f116e1f).show();
                            }
                        }
                    }
                }
            } else {
                ((FavoritesSubFragmentVideoList) aCListenerS40S0200000_28.l1).nW(view2);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS40S0200000_28.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fav1.ui.vi.sub.FavoritesSubFragmentVideoList$initMenuView$lambda$27$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_favorites_ui_video_sub_FavoritesSubFragmentVideoList$initMenuView$lambda$27$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$8(ACListenerS40S0200000_28 aCListenerS40S0200000_28, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS40S0200000_28.l0)) {
            final RedPacketCoverPreviewActivity redPacketCoverPreviewActivity = (RedPacketCoverPreviewActivity) aCListenerS40S0200000_28.l1;
            final ALambdaS930S0100000_46 aLambdaS930S0100000_46 = new ALambdaS930S0100000_46(redPacketCoverPreviewActivity, 436);
            String str = redPacketCoverPreviewActivity.h;
            if (str != null && !StringsKt__StringsKt.isBlank(str)) {
                C1298230jmM c1298230jmM = new C1298230jmM(redPacketCoverPreviewActivity.h, "", "preview", new InterfaceC1297890jlo() { // from class: X.0k1h
                    @Override // X.InterfaceC1297890jlo
                    public final void LJ() {
                        redPacketCoverPreviewActivity._$_findCachedViewById(R.id._0zy_res_0x7f0aaf8e).setVisibility(8);
                    }

                    @Override // X.InterfaceC1297890jlo
                    public final void LIZ(boolean z) {
                        redPacketCoverPreviewActivity._$_findCachedViewById(R.id._0zy_res_0x7f0aaf8e).setVisibility(0);
                        aLambdaS930S0100000_46.invoke(Boolean.valueOf(z));
                    }
                });
                c1298230jmM.LJ = 1;
                C1298250jmO.LIZIZ(c1298230jmM);
            } else {
                aLambdaS930S0100000_46.invoke(Boolean.FALSE);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS40S0200000_28.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fun.red.pre2.RedPacketCoverPreviewActivity$onResume$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_fund_redpacket_preview_RedPacketCoverPreviewActivity$onResume$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static final void onClick$18(ACListenerS40S0200000_28 aCListenerS40S0200000_28, View view) {
        String communityGuidelinesSchema;
        PublishLinkContent publishLinkContent;
        C19287210Qx c19287210Qx = (C19287210Qx) aCListenerS40S0200000_28.l0;
        User user = (User) aCListenerS40S0200000_28.l1;
        c19287210Qx.getClass();
        if (C236800p1.LIZ) {
            PublishRemindInfo publishRemindInfo = user.publishRemindInfo;
            if (publishRemindInfo == null || (publishLinkContent = publishRemindInfo.punishContent) == null || (communityGuidelinesSchema = publishLinkContent.linkUrl) == null) {
                communityGuidelinesSchema = "";
            }
            if (TextUtils.isEmpty(communityGuidelinesSchema)) {
                communityGuidelinesSchema = SettingServiceImpl.LIZ().getCommunityGuidelinesSchema();
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("user_id", AccountProxyService.userService().getCurUserId());
            eventMapBuilderNewBuilder.appendParam("enter_from", c19287210Qx.LJJIJL());
            eventMapBuilderNewBuilder.appendParam("to_user_id", user.getUid());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("punish_pub_info_pop_rule_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.panda.PandaHeaderContainerA", "com.ss.android.ugc.aweme.profile.panda.PandaHeaderContainerA", "lambda$getPublishInfoClickAction$1", "(Lcom/ss/android/ugc/aweme/profile/model/User;Landroid/view/View;)V", "0");
            SmartRouter.buildRoute(view.getContext(), communityGuidelinesSchema).open();
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder2.appendParam("user_id", AccountProxyService.userService().getCurUserId());
        eventMapBuilderNewBuilder2.appendParam("enter_from", c19287210Qx.LJJIJL());
        eventMapBuilderNewBuilder2.appendParam("to_user_id", user.getUid());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("punish_pub_info_pop_show", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.profile.panda.PandaHeaderContainerA", "com.ss.android.ugc.aweme.profile.panda.PandaHeaderContainerA", "lambda$getPublishInfoClickAction$1", "(Lcom/ss/android/ugc/aweme/profile/model/User;Landroid/view/View;)V", "0");
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new PunishInfoBottomSheetDialog(ViewUtils.getActivity(c19287210Qx.k), user));
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$0(Y.ACListenerS40S0200000_28 r8, android.view.View r9) {
        /*
            Method dump skipped, instructions count: 271
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS40S0200000_28.LIZ$0(Y.ACListenerS40S0200000_28, android.view.View):void");
    }

    public static void LIZ$15(ACListenerS40S0200000_28 aCListenerS40S0200000_28, View view) {
        String str;
        String str2;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS40S0200000_28.l0)) {
            POIModel pOIModel = new POIModel(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0L, null, null, null, null, null, new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), null, null);
            PoiStruct poiStruct = ((PoiFlippedRestaurantBottomWidget) aCListenerS40S0200000_28.l1).d;
            if (poiStruct != null) {
                str = poiStruct.poiId;
            } else {
                str = null;
            }
            pOIModel.setSelectPoiId(str);
            PoiStruct poiStruct2 = ((PoiFlippedRestaurantBottomWidget) aCListenerS40S0200000_28.l1).d;
            if (poiStruct2 != null) {
                str2 = poiStruct2.poiName;
            } else {
                str2 = null;
            }
            pOIModel.setSelectPoiName(str2);
            RecordConfig.Builder builder = new RecordConfig.Builder();
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            String challengeId = ((PoiFlippedRestaurantBottomWidget) aCListenerS40S0200000_28.l1).getFeedParam().getChallengeId();
            builder.shootWay(((PoiFlippedRestaurantBottomWidget) aCListenerS40S0200000_28.l1).getEnterFrom());
            builder.creationId(string);
            builder.poiSticker(new PoiConfig(pOIModel, null, challengeId));
            builder.tagId(challengeId);
            ServiceManagerExt.loadPlugin("m.l.plugin.tools_plugin", null).then(new ALambdaS22S2200000_24((PoiFlippedRestaurantBottomWidget) aCListenerS40S0200000_28.l1, string, challengeId, builder, 3));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS40S0200000_28.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ui.f.PoiFlippedRestaurantBottomWidget$setupGotoRecord$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_poi_ui_feed_PoiFlippedRestaurantBottomWidget$setupGotoRecord$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$16(ACListenerS40S0200000_28 aCListenerS40S0200000_28, View view) {
        GuideBtnStruct guideBtnStruct;
        List<BtnPropertyStruct> list;
        BtnPropertyStruct btnPropertyStruct;
        String str;
        Boolean boolValueOf;
        String str2;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS40S0200000_28.l0)) {
            FeedButtonFlashMob4ServerPresenter feedButtonFlashMob4ServerPresenter = (FeedButtonFlashMob4ServerPresenter) aCListenerS40S0200000_28.l1;
            String str3 = feedButtonFlashMob4ServerPresenter.r;
            if (str3 != null) {
                Lazy lazy = BottomActionTracker.LIZ;
                BottomActionTracker.LIZIZ(str3, feedButtonFlashMob4ServerPresenter.LJJIZ().getAweme(), ((FeedButtonFlashMob4ServerPresenter) aCListenerS40S0200000_28.l1).LJJIZ().getEventType(), "btn", null, null, false, false, null);
            }
            int intValue = ABManager.getInstance().getIntValue(true, "flash_mob_feed_button_without_flash_jump", 31744, 0);
            if (intValue != 0) {
                if (intValue == 1) {
                    FeedButtonFlashMob4ServerPresenter feedButtonFlashMob4ServerPresenter2 = (FeedButtonFlashMob4ServerPresenter) aCListenerS40S0200000_28.l1;
                    feedButtonFlashMob4ServerPresenter2.getClass();
                    HashMap<String, Object> map = new HashMap<>();
                    String str4 = feedButtonFlashMob4ServerPresenter2.h;
                    if (str4 == null) {
                        str4 = "";
                    }
                    map.put("enter_from", str4);
                    map.put("shoot_way", "flash_mob_page");
                    Boolean bool = Boolean.TRUE;
                    map.put("flash_mob_detail_insert_aweme", bool);
                    map.put("is_meme_flash", bool);
                    InteractStickerStruct interactStickerStructLJJJJLL = feedButtonFlashMob4ServerPresenter2.LJJJJLL();
                    if (interactStickerStructLJJJJLL != null) {
                        FlashMobInfoStruct flashMobInfoStruct = interactStickerStructLJJJJLL.flashMobInfo;
                        if (flashMobInfoStruct != null) {
                            Aweme awemeLJJIJLIJ = feedButtonFlashMob4ServerPresenter2.LJJIJLIJ();
                            if (awemeLJJIJLIJ != null) {
                                str2 = awemeLJJIJLIJ.flashMobSpeakId;
                            } else {
                                str2 = null;
                            }
                            flashMobInfoStruct.setSpeakId(str2);
                        }
                        FlashMobInfoStruct flashMobInfoStruct2 = interactStickerStructLJJJJLL.flashMobInfo;
                        if (flashMobInfoStruct2 != null) {
                            Aweme awemeLJJIJLIJ2 = feedButtonFlashMob4ServerPresenter2.LJJIJLIJ();
                            if (awemeLJJIJLIJ2 != null) {
                                boolValueOf = Boolean.valueOf(awemeLJJIJLIJ2.isUseMusic);
                            } else {
                                boolValueOf = null;
                            }
                            flashMobInfoStruct2.setIsUseMusic(boolValueOf);
                        }
                        C1338160kol.LIZIZ.LJI(interactStickerStructLJJJJLL, feedButtonFlashMob4ServerPresenter2.LJJIJLIJ(), map);
                    }
                }
            } else {
                ((FeedButtonFlashMob4ServerPresenter) aCListenerS40S0200000_28.l1).LJJJJLL();
                Aweme awemeLJJIJLIJ3 = ((FeedButtonFlashMob4ServerPresenter) aCListenerS40S0200000_28.l1).LJJIJLIJ();
                if (awemeLJJIJLIJ3 != null && (guideBtnStruct = awemeLJJIJLIJ3.guideBtnDump) != null && (list = guideBtnStruct.buttons) != null && (btnPropertyStruct = (BtnPropertyStruct) CollectionsKt___CollectionsKt.getOrNull(list, 0)) != null && (str = btnPropertyStruct.btnSchema) != null) {
                    SmartRouter.buildRoute(UGFileUtilsKt.getContext(), str).open();
                }
            }
            FeedButtonFlashMob4ServerPresenter feedButtonFlashMob4ServerPresenter3 = (FeedButtonFlashMob4ServerPresenter) aCListenerS40S0200000_28.l1;
            feedButtonFlashMob4ServerPresenter3.v.LIZLLL(feedButtonFlashMob4ServerPresenter3.LJJIZ().getAweme());
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS40S0200000_28.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.q.fla1.FeedButtonFlashMob4ServerPresenter$onSyncBind$lambda$3$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_quick_flashmob_FeedButtonFlashMob4ServerPresenter$onSyncBind$lambda$3$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$28(ACListenerS40S0200000_28 aCListenerS40S0200000_28, View view) {
        Context context;
        EntranceParam entranceParam;
        FragmentManager supportFragmentManager;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick(((C1348750l5q) aCListenerS40S0200000_28.l0).getView())) {
            ListenAwemeFragmentVM listenAwemeFragmentVMU = ((C1348750l5q) aCListenerS40S0200000_28.l0).U();
            if (listenAwemeFragmentVMU != null) {
                C20139813kP.LJIIJJI(listenAwemeFragmentVMU);
            }
            Fragment fragment = ((C1348750l5q) aCListenerS40S0200000_28.l0).getFragment();
            if (fragment != null && (context = fragment.getContext()) != null) {
                C1042103vc c1042103vc = new C1042103vc(context);
                DuxBasicPanel.Builder builder = new DuxBasicPanel.Builder(0, false, false, null, null, false, false, false, null, false, null, null, false, false, null, false, false, null, false, 524287, null);
                builder.maxPanelHeight((int) (UIUtils.getScreenHeight(context) * 0.73d), true);
                builder.content(c1042103vc);
                builder.LJIJ = true;
                C20140813kZ c20140813kZ = (C20140813kZ) aCListenerS40S0200000_28.l1;
                C1348750l5q c1348750l5q = (C1348750l5q) aCListenerS40S0200000_28.l0;
                ListenAwemeFragmentVM listenAwemeFragmentVMU2 = c1348750l5q.U();
                if (listenAwemeFragmentVMU2 != null) {
                    entranceParam = listenAwemeFragmentVMU2.a;
                } else {
                    entranceParam = null;
                }
                DuxBasicPanel duxBasicPanelLIZJ = ListenAwemePanelKt.LIZJ(builder, context, ListenAwemePanelKt.LIZ(c20140813kZ, entranceParam), c1348750l5q.X(), c1348750l5q.Y(), (C20174813q3) c1348750l5q.d.getValue(), new ACListenerS65S0100000_28(c1348750l5q, 103));
                FragmentActivity fragmentActivityT = ((C1348750l5q) aCListenerS40S0200000_28.l0).T();
                if (fragmentActivityT != null && (supportFragmentManager = fragmentActivityT.getSupportFragmentManager()) != null) {
                    duxBasicPanelLIZJ.show(supportFragmentManager, "ListenAwemePlayListPresenter");
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS40S0200000_28.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lis1.v2.pre.pannelentrance.ListenAwemePlayListPresenter$onBind$1", "com_ss_android_ugc_aweme_listen_v2_presenter_pannelentrance_ListenAwemePlayListPresenter$onBind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS40S0200000_28 aCListenerS40S0200000_28, View view) {
        String cid;
        String name;
        CommerceChallengeTask commerceChallengeTask;
        Integer taskType;
        Integer taskType2;
        Integer taskType3;
        aCListenerS40S0200000_28.getClass();
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            Activity activity = ((C1328860kZl) aCListenerS40S0200000_28.l0).LIZIZ;
            if (activity != null) {
                CommerceChallengeTask commerceChallengeTask2 = (CommerceChallengeTask) aCListenerS40S0200000_28.l1;
                Integer taskType4 = commerceChallengeTask2.getTaskType();
                if ((taskType4 != null && taskType4.intValue() == 8) || (((taskType = commerceChallengeTask2.getTaskType()) != null && taskType.intValue() == 7) || (((taskType2 = commerceChallengeTask2.getTaskType()) != null && taskType2.intValue() == 9) || commerceChallengeTask2.getTaskButtonStruct() != null || ((taskType3 = commerceChallengeTask2.getTaskType()) != null && taskType3.intValue() == 10)))) {
                    SmartRouter.buildRoute(activity, commerceChallengeTask2.getSchema()).open();
                } else {
                    C1328930kZs c1328930kZsLIZ = C1328880kZn.LIZ(activity);
                    if (c1328930kZsLIZ != null && !c1328930kZsLIZ.LIZIZ()) {
                        c1328930kZsLIZ.show();
                    }
                }
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("task_id", ((CommerceChallengeTask) aCListenerS40S0200000_28.l1).getId());
            Challenge challenge = ((C1328860kZl) aCListenerS40S0200000_28.l0).LIZLLL;
            if (challenge != null) {
                cid = challenge.getCid();
            } else {
                cid = null;
            }
            eventMapBuilderNewBuilder.appendParam("tag_id", cid);
            Challenge challenge2 = ((C1328860kZl) aCListenerS40S0200000_28.l0).LIZLLL;
            if (challenge2 != null && (commerceChallengeTask = challenge2.getCommerceChallengeTask()) != null) {
                name = commerceChallengeTask.getName();
            } else {
                name = null;
            }
            eventMapBuilderNewBuilder.appendParam("task_name", name);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("click_task_cell", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.commerce_challenge_impl.delegate.CommerceNationalTaskContainerDelegate", "com.ss.android.ugc.aweme.commerce_challenge_impl.delegate.CommerceNationalTaskContainerDelegate$updateTaskNewDesc$2", "com_ss_android_ugc_aweme_commerce_challenge_impl_delegate_CommerceNationalTaskContainerDelegate$updateTaskNewDesc$2__onClick$___twin___", "(Landroid/view/View;)V", "0");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS40S0200000_28.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com15.del.CommerceNationalTaskContainerDelegate$updateTaskNewDesc$2", "com_ss_android_ugc_aweme_commerce_challenge_impl_delegate_CommerceNationalTaskContainerDelegate$updateTaskNewDesc$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$9(ACListenerS40S0200000_28 aCListenerS40S0200000_28, View view) {
        PanelApi panelApiLIZ;
        final ArrayList arrayList;
        int size;
        aCListenerS40S0200000_28.getClass();
        String simpleName = null;
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            Intrinsics.checkNotNull(view);
            if (C1748690vUu.LIZ(((MyFavoriteAwemeDialog) aCListenerS40S0200000_28.l0).getConversationId())) {
                final C1326160kVP viewModel = ((MyFavoriteAwemeDialog) aCListenerS40S0200000_28.l0).getViewModel();
                final String conversationId = ((MyFavoriteAwemeDialog) aCListenerS40S0200000_28.l0).getConversationId();
                Intrinsics.checkNotNull(conversationId);
                viewModel.getClass();
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                List<Aweme> value = viewModel.a.getValue();
                if (value != null) {
                    arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(value, 10));
                    for (Aweme aweme : value) {
                        IShareAbility share = PlatformAbility.LIZIZ.getShare();
                        Context contextLIZJ = C1740710vI2.LIZJ();
                        Intrinsics.checkNotNullExpressionValue(contextLIZJ, "app(...)");
                        String str = (String) ((LinkedHashMap) viewModel.b).get(aweme);
                        if (str == null) {
                            str = "";
                        }
                        arrayList.add(share.parseAweme(contextLIZJ, aweme, 1, "chat", str));
                    }
                } else {
                    arrayList = null;
                }
                C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                c1849320y7D.LJJIFFI("enter_from", "chat");
                c1849320y7D.LJJIFFI("enter_method", viewModel.c);
                if (arrayList != null) {
                    size = arrayList.size();
                } else {
                    size = 0;
                }
                c1849320y7D.LJIL(size, "item_cnt");
                C1866710yZG.LJFF("send_like_video", c1849320y7D.builder());
                if (arrayList != null) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        C1744080vNT.LJI(viewModel, it.next(), LinkScene.MY_FAVORITE);
                    }
                }
                C1723450uqC.LIZ().LJIIIIZZ(conversationId, new IRequestListener<Conversation>() { // from class: X.0uyQ
                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onFailure(IMError iMError) {
                    }

                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onSuccess(Conversation conversation) {
                        String shareId;
                        String shareId2;
                        Conversation conversation2 = conversation;
                        if (conversation2 != null) {
                            C1326160kVP c1326160kVP = viewModel;
                            String str2 = conversationId;
                            List<SharePackage> list = arrayList;
                            c1326160kVP.getClass();
                            if (list != null && !list.isEmpty()) {
                                SessionInfo sessionInfoLJJIJ = C1854550yFe.LJJIJ(str2);
                                if (sessionInfoLJJIJ != null) {
                                    shareId = sessionInfoLJJIJ.getShareId();
                                } else {
                                    shareId = null;
                                }
                                if (C1748690vUu.LIZ(shareId)) {
                                    Iterator<T> it2 = list.iterator();
                                    while (it2.hasNext()) {
                                        Bundle extras = ((SharePackage) it2.next()).getExtras();
                                        if (sessionInfoLJJIJ == null || (shareId2 = sessionInfoLJJIJ.getShareId()) == null) {
                                            shareId2 = "";
                                        }
                                        extras.putString("share_id", shareId2);
                                    }
                                }
                            }
                            C1754270vdu.LJFF().LJIIIIZZ(CollectionsKt__CollectionsJVMKt.listOf(C1748520vUd.LIZIZ(conversation2, "myFavoriteAweme")), arrayList).subscribe();
                        }
                    }
                });
            }
            if (((MyFavoriteAwemeDialog) aCListenerS40S0200000_28.l0).isSwitchInputView() && (panelApiLIZ = C1710270uUw.LIZ(((DmtTextView) aCListenerS40S0200000_28.l1).getContext())) != null) {
                panelApiLIZ.switchPanel(-2, "MyFavoriteAwemeDialog", false);
            }
            ((MyFavoriteAwemeDialog) aCListenerS40S0200000_28.l0).dismissAllowingStateLoss();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS40S0200000_28.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.favoriteawemedialog.MyFavoriteAwemeDialog$initView$lambda$4$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_business_favoriteawemedialog_MyFavoriteAwemeDialog$initView$lambda$4$$inlined$setNoDoubleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$23(ACListenerS40S0200000_28 aCListenerS40S0200000_28, View view) {
        Long lValueOf;
        HashMap<String, String> extraMob;
        String aid;
        String authorUid;
        String authorUid2;
        String requestId;
        String requestId2;
        Object obj;
        String hotId;
        String title;
        Integer numValueOf;
        String str;
        HashMap<String, String> mobParams;
        User author;
        TeenHotSpot teenHotSpot;
        TeenHotSpot teenHotSpot2;
        Aweme aweme;
        aCListenerS40S0200000_28.getClass();
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        String simpleName = null;
        if (!NetworkUtils.isNetworkAvailable(appContextManager.getApplicationContext())) {
            DmtToast.makeNeutralToast(appContextManager.getApplicationContext(), R.string.__res_0x7f11891f).show();
        } else if (C1308570k32.LIZIZ(((TeenDiggWidget$getBaseVideoItemView$1) aCListenerS40S0200000_28.l0).d)) {
            DmtToast.makeNeutralToast(((TeenDiggWidget) aCListenerS40S0200000_28.l1).a, C1308570k32.LIZ(((TeenDiggWidget$getBaseVideoItemView$1) aCListenerS40S0200000_28.l0).d)).show();
        } else if (!C1305620jyH.LIZIZ.hasLogin()) {
            ((TeenDiggWidget$getBaseVideoItemView$1) aCListenerS40S0200000_28.l0).LJIIZILJ("click_like");
        } else {
            TeenDiggWidget$getBaseVideoItemView$1 teenDiggWidget$getBaseVideoItemView$1 = (TeenDiggWidget$getBaseVideoItemView$1) aCListenerS40S0200000_28.l0;
            if (!teenDiggWidget$getBaseVideoItemView$1.n) {
                teenDiggWidget$getBaseVideoItemView$1.LJIILLIIL("click_like");
            } else {
                DiggAnimationView diggAnimationView = teenDiggWidget$getBaseVideoItemView$1.j;
                if (diggAnimationView != null) {
                    diggAnimationView.LIZJ();
                }
                int minorSubscribeStatus = 0;
                ((TeenDiggWidget$getBaseVideoItemView$1) aCListenerS40S0200000_28.l0).LJIILJJIL(0);
                Aweme aweme2 = ((TeenDiggWidget$getBaseVideoItemView$1) aCListenerS40S0200000_28.l0).d;
                if (aweme2 != null) {
                    aweme2.setUserDigg(0);
                }
                ((TeenDiggWidget$getBaseVideoItemView$1) aCListenerS40S0200000_28.l0).LJIJ(false);
                TeenDiggWidget$getBaseVideoItemView$1 teenDiggWidget$getBaseVideoItemView$12 = (TeenDiggWidget$getBaseVideoItemView$1) aCListenerS40S0200000_28.l0;
                InterfaceC1309030k3m interfaceC1309030k3m = teenDiggWidget$getBaseVideoItemView$12.h;
                if (interfaceC1309030k3m != null) {
                    lValueOf = Long.valueOf(interfaceC1309030k3m.getCurPosition());
                } else {
                    lValueOf = null;
                }
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                if (Intrinsics.areEqual(teenDiggWidget$getBaseVideoItemView$12.f, "homepage_hot") && (aweme = teenDiggWidget$getBaseVideoItemView$12.d) != null) {
                    Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
                    String str2 = aweme.teenBoostId;
                    String str3 = "";
                    if (str2 == null) {
                        str2 = "";
                    }
                    String str4 = aweme.teenForceInsertId;
                    if (str4 != null) {
                        str3 = str4;
                    }
                    eventMapBuilderNewBuilder.appendParam("boost_task_id", str2);
                    eventMapBuilderNewBuilder.appendParam("insert_task_id", str3);
                }
                C1298460jmj c1298460jmj = C1298460jmj.LIZ;
                MobParams mobParams2 = teenDiggWidget$getBaseVideoItemView$12.g;
                if (mobParams2 != null) {
                    extraMob = mobParams2.getExtraMob();
                } else {
                    extraMob = null;
                }
                eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) extraMob);
                eventMapBuilderNewBuilder.appendParam("enter_from", teenDiggWidget$getBaseVideoItemView$12.f);
                eventMapBuilderNewBuilder.appendParam("enter_method", "click_like");
                Aweme aweme3 = teenDiggWidget$getBaseVideoItemView$12.d;
                if (aweme3 != null) {
                    aid = aweme3.getAid();
                } else {
                    aid = null;
                }
                eventMapBuilderNewBuilder.appendParam("group_id", aid);
                Aweme aweme4 = teenDiggWidget$getBaseVideoItemView$12.d;
                if (aweme4 != null) {
                    authorUid = aweme4.getAuthorUid();
                } else {
                    authorUid = null;
                }
                eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
                Aweme aweme5 = teenDiggWidget$getBaseVideoItemView$12.d;
                if (aweme5 != null) {
                    authorUid2 = aweme5.getAuthorUid();
                } else {
                    authorUid2 = null;
                }
                eventMapBuilderNewBuilder.appendParam("to_user_id", authorUid2);
                Aweme aweme6 = teenDiggWidget$getBaseVideoItemView$12.d;
                if (aweme6 != null) {
                    requestId = aweme6.getRequestId();
                } else {
                    requestId = null;
                }
                eventMapBuilderNewBuilder.appendParam("impr_id", requestId);
                C882420Ycn c882420Ycn = C1972707hK.LIZ;
                Aweme aweme7 = teenDiggWidget$getBaseVideoItemView$12.d;
                if (aweme7 != null) {
                    requestId2 = aweme7.getRequestId();
                } else {
                    requestId2 = null;
                }
                eventMapBuilderNewBuilder.appendParam("log_pb", c882420Ycn.LJFF(requestId2));
                if (teenDiggWidget$getBaseVideoItemView$12.p.i) {
                    obj = ProfileManager.VERSION;
                } else {
                    obj = 0;
                }
                eventMapBuilderNewBuilder.appendParam("is_landscape", obj);
                Aweme aweme8 = teenDiggWidget$getBaseVideoItemView$12.d;
                if (aweme8 != null && (teenHotSpot2 = aweme8.teenHotSpot) != null) {
                    hotId = teenHotSpot2.getHotId();
                } else {
                    hotId = null;
                }
                eventMapBuilderNewBuilder.appendParam("trending_topic_id", hotId);
                Aweme aweme9 = teenDiggWidget$getBaseVideoItemView$12.d;
                if (aweme9 != null && (teenHotSpot = aweme9.teenHotSpot) != null) {
                    title = teenHotSpot.getTitle();
                } else {
                    title = null;
                }
                eventMapBuilderNewBuilder.appendParam("trending_topic_name", title);
                Aweme aweme10 = teenDiggWidget$getBaseVideoItemView$12.d;
                if (aweme10 != null && (author = aweme10.getAuthor()) != null) {
                    minorSubscribeStatus = author.getMinorSubscribeStatus();
                }
                eventMapBuilderNewBuilder.appendParam("if_follow", String.valueOf(minorSubscribeStatus));
                eventMapBuilderNewBuilder.appendParam("is_fullscreen", ProfileManager.VERSION);
                eventMapBuilderNewBuilder.appendParam("duration", lValueOf);
                Aweme aweme11 = teenDiggWidget$getBaseVideoItemView$12.d;
                if (aweme11 != null) {
                    numValueOf = Integer.valueOf(aweme11.getAwemeType());
                } else {
                    numValueOf = null;
                }
                eventMapBuilderNewBuilder.appendParam("aweme_type", numValueOf);
                Aweme aweme12 = teenDiggWidget$getBaseVideoItemView$12.d;
                if (aweme12 != null && (mobParams = aweme12.getMobParams()) != null) {
                    str = mobParams.get("inner_rank");
                } else {
                    str = null;
                }
                eventMapBuilderNewBuilder.appendParam("inner_rank", str);
                Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                c1298460jmj.onEvent("like_cancel", mapBuilder);
            }
            Function0<Unit> function0 = ((TeenDiggWidget) aCListenerS40S0200000_28.l1).k;
            if (function0 != null) {
                function0.invoke();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS40S0200000_28.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.com12.fee16.TeenDiggWidget$getBaseVideoItemView$1$initView$2", "com_ss_android_ugc_aweme_teen_commonfeed_feedwidget_TeenDiggWidget$getBaseVideoItemView$1$initView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$24(ACListenerS40S0200000_28 aCListenerS40S0200000_28, View view) {
        boolean z;
        String aid;
        String aid2;
        String requestId;
        String requestId2;
        String aid3;
        aCListenerS40S0200000_28.getClass();
        C1305620jyH c1305620jyH = C1305620jyH.LIZIZ;
        String simpleName = null;
        String str = "";
        if (!c1305620jyH.hasLogin()) {
            C1309110k3u c1309110k3u = (C1309110k3u) aCListenerS40S0200000_28.l0;
            c1309110k3u.getClass();
            Context context = c1309110k3u.l.a;
            String str2 = c1309110k3u.f;
            if (str2 == null) {
                str2 = "";
            }
            C0VSS c0vss = new C0VSS();
            Aweme aweme = c1309110k3u.d;
            if (aweme != null && (aid3 = aweme.getAid()) != null) {
                str = aid3;
            }
            c0vss.LIZ.putString("group_id", str);
            Aweme aweme2 = c1309110k3u.d;
            if (aweme2 != null) {
                requestId = aweme2.getRequestId();
            } else {
                requestId = null;
            }
            c0vss.LIZ.putString("impr_id", requestId);
            C882420Ycn c882420Ycn = C1972707hK.LIZ;
            Aweme aweme3 = c1309110k3u.d;
            if (aweme3 != null) {
                requestId2 = aweme3.getRequestId();
            } else {
                requestId2 = null;
            }
            c0vss.LIZ.putString("log_pb", c882420Ycn.LJFF(requestId2));
            c1305620jyH.showLogin(context, str2, "collect", c0vss.LIZ, new ALambdaS859S0100000_28(c1309110k3u, 715));
        } else if (C1308570k32.LIZIZ(((C1309110k3u) aCListenerS40S0200000_28.l0).d)) {
            DmtToast.makeNeutralToast(((C1309120k3v) aCListenerS40S0200000_28.l1).a, C1308570k32.LIZ(((C1309110k3u) aCListenerS40S0200000_28.l0).d)).show();
        } else if (!NoDoubleClickUtils.isDoubleClick(view)) {
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            if (!NetworkUtils.isNetworkAvailable(appContextManager.getApplicationContext())) {
                DmtToast.makeNeutralToast(appContextManager.getApplicationContext(), R.string.__res_0x7f11891f).show();
            } else {
                C1309110k3u c1309110k3u2 = (C1309110k3u) aCListenerS40S0200000_28.l0;
                c1309110k3u2.getClass();
                if (!NetworkUtils.isNetworkAvailable(appContextManager.getApplicationContext())) {
                    c1309110k3u2.LJIILLIIL(R.string.__res_0x7f11891f);
                } else {
                    Aweme aweme4 = c1309110k3u2.d;
                    if (aweme4 != null && aweme4.teenCollectStatus == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        LottieAnimationView lottieAnimationView = c1309110k3u2.j;
                        if (lottieAnimationView != null) {
                            lottieAnimationView.playAnimation();
                        }
                        if (c1309110k3u2.d != null) {
                            C1311310k7S c1311310k7SLIZJ = C1311300k7R.LIZJ();
                            c1311310k7SLIZJ.LIZLLL = 3;
                            c1311310k7SLIZJ.LJFF = 1;
                            Aweme aweme5 = c1309110k3u2.d;
                            if (aweme5 == null || (aid2 = aweme5.getAid()) == null) {
                                aid2 = "";
                            }
                            c1311310k7SLIZJ.LJI = aid2;
                            TeenAwemeActionApi.RetrofitApi retrofitApi = TeenAwemeActionApi.LIZ;
                            Aweme aweme6 = c1309110k3u2.d;
                            Intrinsics.checkNotNull(aweme6);
                            String aid4 = aweme6.getAid();
                            if (aid4 != null) {
                                str = aid4;
                            }
                            TeenAwemeActionApi.LIZ.collectAweme(str, 1).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS501S0200000_28(c1309110k3u2, c1311310k7SLIZJ, 87), 105), new AConsumerS115S0100000_28((Function1) new ALambdaS501S0200000_28(c1309110k3u2, c1311310k7SLIZJ, 88), 105));
                        }
                        c1309110k3u2.LJIILL("teen_favourite");
                        c1309110k3u2.LJIILIIL(true);
                    } else {
                        LottieAnimationView lottieAnimationView2 = c1309110k3u2.j;
                        if (lottieAnimationView2 != null) {
                            lottieAnimationView2.playAnimation();
                        }
                        if (c1309110k3u2.d != null) {
                            C1311310k7S c1311310k7SLIZJ2 = C1311300k7R.LIZJ();
                            c1311310k7SLIZJ2.LIZLLL = 4;
                            c1311310k7SLIZJ2.LJFF = 1;
                            Aweme aweme7 = c1309110k3u2.d;
                            if (aweme7 == null || (aid = aweme7.getAid()) == null) {
                                aid = "";
                            }
                            c1311310k7SLIZJ2.LJI = aid;
                            TeenAwemeActionApi.RetrofitApi retrofitApi2 = TeenAwemeActionApi.LIZ;
                            Aweme aweme8 = c1309110k3u2.d;
                            Intrinsics.checkNotNull(aweme8);
                            String aid5 = aweme8.getAid();
                            if (aid5 != null) {
                                str = aid5;
                            }
                            TeenAwemeActionApi.LIZ.collectAweme(str, 2).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS501S0200000_28(c1309110k3u2, c1311310k7SLIZJ2, 85), 105), new AConsumerS115S0100000_28((Function1) new ALambdaS501S0200000_28(c1309110k3u2, c1311310k7SLIZJ2, 86), 105));
                        }
                        c1309110k3u2.LJIILL("teen_favourite_cancel");
                        c1309110k3u2.LJIILIIL(false);
                    }
                }
                Function0<Unit> function0 = ((C1309120k3v) aCListenerS40S0200000_28.l1).j;
                if (function0 != null) {
                    function0.invoke();
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS40S0200000_28.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.com12.fee16.TeenCollectWidget$getBaseVideoItemView$1$initView$1", "com_ss_android_ugc_aweme_teen_commonfeed_feedwidget_TeenCollectWidget$getBaseVideoItemView$1$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$26(ACListenerS40S0200000_28 aCListenerS40S0200000_28, View view) {
        Integer numValueOf;
        List<OriginalMaterial> listLIZJ;
        Long lValueOf;
        boolean z;
        SmartRoute smartRouteBuildRoute;
        String simpleName;
        Music music;
        Long longOrNull;
        Music music2;
        String mid;
        List<TrendsMaterial> list;
        aCListenerS40S0200000_28.getClass();
        Lazy lazy = TrendsDetailMobUtils.LIZ;
        TrendsInfo trendsInfo = ((TrendsDetailMaterialCardViewHolder) aCListenerS40S0200000_28.l0).l2().getTrendsInfo();
        TrendsMaterial trendsMaterial = (TrendsMaterial) aCListenerS40S0200000_28.l1;
        TrendsDetailActivityPageData trendsDetailActivityPageDataL2 = ((TrendsDetailMaterialCardViewHolder) aCListenerS40S0200000_28.l0).l2();
        TrendsInfo trendsInfo2 = ((TrendsDetailMaterialCardViewHolder) aCListenerS40S0200000_28.l0).l2().getTrendsInfo();
        if (trendsInfo2 != null && (list = trendsInfo2.trendsMaterials) != null) {
            numValueOf = Integer.valueOf(list.indexOf((TrendsMaterial) aCListenerS40S0200000_28.l1) + 1);
        } else {
            numValueOf = null;
        }
        TrendsDetailMobUtils.LJIIJ("trends_page_mimic_entrance_click", trendsInfo, trendsMaterial, trendsDetailActivityPageDataL2, numValueOf, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("position", "banner")));
        TrendsDetailMaterialCardViewHolder trendsDetailMaterialCardViewHolder = (TrendsDetailMaterialCardViewHolder) aCListenerS40S0200000_28.l0;
        TrendsMaterial trendsMaterial2 = (TrendsMaterial) aCListenerS40S0200000_28.l1;
        Aweme aweme = trendsDetailMaterialCardViewHolder.l2().getAweme();
        if (aweme != null) {
            listLIZJ = TrendsDetailUtils.LIZJ(aweme);
        } else {
            listLIZJ = null;
        }
        Pair[] pairArr = new Pair[6];
        pairArr[0] = TuplesKt.to("enter_from", "trends_page");
        pairArr[1] = TuplesKt.to("enter_method", "click_trends_page_prop");
        TrendsInfo trendsInfo3 = trendsDetailMaterialCardViewHolder.l2().getTrendsInfo();
        if (trendsInfo3 != null) {
            lValueOf = Long.valueOf(trendsInfo3.musicId);
        } else {
            lValueOf = null;
        }
        pairArr[2] = TuplesKt.to("music_id", String.valueOf(lValueOf));
        pairArr[3] = TuplesKt.to("trends_type", TrendsDetailMobUtils.LJI(trendsDetailMaterialCardViewHolder.l2().getTrendsInfo()));
        Lazy lazy2 = AwemeMaterialUtil.LIZ;
        String strLIZ = AwemeMaterialUtil.LIZ(Integer.valueOf(trendsMaterial2.materialSource));
        if (strLIZ == null) {
            strLIZ = "";
        }
        pairArr[4] = TuplesKt.to("sucai_type", strLIZ);
        String strLIZ2 = AwemeMaterialUtil.LIZ(Integer.valueOf(trendsMaterial2.materialSource));
        if (strLIZ2 == null) {
            strLIZ2 = "";
        }
        pairArr[5] = TuplesKt.to("trends_page_sucai_type", strLIZ2);
        HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
        Pair[] pairArr2 = new Pair[5];
        pairArr2[0] = TuplesKt.to("trends_type", TrendsDetailMobUtils.LJI(trendsDetailMaterialCardViewHolder.l2().getTrendsInfo()));
        pairArr2[1] = TuplesKt.to("enter_from", "trends_page");
        pairArr2[2] = TuplesKt.to("enter_method", "click_trends_page_mv");
        String strLIZ3 = AwemeMaterialUtil.LIZ(Integer.valueOf(trendsMaterial2.materialSource));
        if (strLIZ3 == null) {
            strLIZ3 = "";
        }
        pairArr2[3] = TuplesKt.to("sucai_type", strLIZ3);
        String strLIZ4 = AwemeMaterialUtil.LIZ(Integer.valueOf(trendsMaterial2.materialSource));
        if (strLIZ4 == null) {
            strLIZ4 = "";
        }
        pairArr2[4] = TuplesKt.to("trends_page_sucai_type", strLIZ4);
        HashMap mapHashMapOf2 = MapsKt__MapsKt.hashMapOf(pairArr2);
        Pair[] pairArr3 = new Pair[1];
        String strLIZ5 = AwemeMaterialUtil.LIZ(Integer.valueOf(trendsMaterial2.materialSource));
        if (strLIZ5 == null) {
            strLIZ5 = "";
        }
        pairArr3[0] = TuplesKt.to("trends_page_sucai_type", strLIZ5);
        HashMap mapHashMapOf3 = MapsKt__MapsKt.hashMapOf(pairArr3);
        int i = trendsMaterial2.materialType;
        if (i == 2) {
            z = true;
        } else {
            z = false;
        }
        try {
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        if (i == 7) {
                            smartRouteBuildRoute = SmartRouter.buildRoute(trendsDetailMaterialCardViewHolder.itemView.getContext(), "//lv/detail");
                            smartRouteBuildRoute.withParam("template_id", trendsMaterial2.id);
                            smartRouteBuildRoute.withParam("enter_from", "trends_page");
                            smartRouteBuildRoute.withParam("enter_method", "click_trends_page_mv");
                            smartRouteBuildRoute.withParam("shoot_enter_mv_detail_method", "trends_page_banner");
                            smartRouteBuildRoute.withParam("mv_source", "trends_page");
                            smartRouteBuildRoute.withParam("track_params", SerializeUtilKt.toJson(mapHashMapOf2));
                        }
                        if (!ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ6 = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(aCListenerS40S0200000_28.toString());
                            sb.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ6);
                            C0XNL.LIZJ.LIZ(sb.toString());
                            return;
                        }
                        return;
                    }
                    smartRouteBuildRoute = SmartRouter.buildRoute(trendsDetailMaterialCardViewHolder.itemView.getContext(), "//movie/detail");
                    smartRouteBuildRoute.withParam("mv_id", trendsMaterial2.id);
                    smartRouteBuildRoute.withParam("type", trendsMaterial2.mvType);
                    smartRouteBuildRoute.withParam("enter_from", "trends_page");
                    smartRouteBuildRoute.withParam("enter_method", "click_trends_page_mv");
                    smartRouteBuildRoute.withParam("shoot_enter_mv_detail_method", "trends_page_banner");
                    smartRouteBuildRoute.withParam("mv_type", trendsMaterial2.mvType);
                    smartRouteBuildRoute.withParam("mv_loki_id", trendsMaterial2.id);
                    smartRouteBuildRoute.withParam("track_params", SerializeUtilKt.toJson(mapHashMapOf2));
                } else {
                    Context context = trendsDetailMaterialCardViewHolder.itemView.getContext();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("//stickers/detail/");
                    sb2.append(trendsMaterial2.id);
                    smartRouteBuildRoute = SmartRouter.buildRoute(context, StringBuilderCache.release(sb2));
                    smartRouteBuildRoute.withParam("extra_is_ai_creation_sticker", true);
                    smartRouteBuildRoute.withParam("track_params", SerializeUtilKt.toJson(mapHashMapOf));
                    smartRouteBuildRoute.withParam("activity_mob_json", SerializeUtilKt.toJson(mapHashMapOf3));
                    smartRouteBuildRoute.withParam("shoot_enter_prop_detail_method", "trends_page_banner");
                    smartRouteBuildRoute.withParam("prop_id", trendsMaterial2.id);
                    smartRouteBuildRoute.withParam("is_sticker_aigc", String.valueOf(ObjectExtKt.toInt(z)));
                }
            } else {
                Context context2 = trendsDetailMaterialCardViewHolder.itemView.getContext();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("//stickers/detail/");
                sb3.append(trendsMaterial2.id);
                smartRouteBuildRoute = SmartRouter.buildRoute(context2, StringBuilderCache.release(sb3));
                smartRouteBuildRoute.withParam("extra_is_ai_creation_sticker", false);
                smartRouteBuildRoute.withParam("track_params", SerializeUtilKt.toJson(mapHashMapOf));
                smartRouteBuildRoute.withParam("activity_mob_json", SerializeUtilKt.toJson(mapHashMapOf3));
                smartRouteBuildRoute.withParam("shoot_enter_prop_detail_method", "trends_page_banner");
                smartRouteBuildRoute.withParam("prop_id", trendsMaterial2.id);
                smartRouteBuildRoute.withParam("is_sticker_aigc", String.valueOf(ObjectExtKt.toInt(z)));
            }
            if (!ReplayContext.LJFF.LIZIZ) {
                return;
            } else {
                return;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tre.vie.TrendsDetailMaterialCardViewHolder$onBindClickJump$1", "com_ss_android_ugc_aweme_trends_viewholder_TrendsDetailMaterialCardViewHolder$onBindClickJump$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
            return;
        }
        if (C1332480kfb.LIZ.LJI() && listLIZJ != null && !listLIZJ.isEmpty()) {
            Iterator<OriginalMaterial> it = listLIZJ.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                OriginalMaterial next = it.next();
                Integer numLIZJ = next.LIZJ();
                int i2 = trendsMaterial2.materialType;
                if (numLIZJ != null && numLIZJ.intValue() == i2 && Intrinsics.areEqual(next.LIZIZ(), trendsMaterial2.id)) {
                    String awemeId = trendsDetailMaterialCardViewHolder.l2().getAwemeId();
                    if (awemeId == null) {
                        awemeId = "";
                    }
                    smartRouteBuildRoute.withParam("aweme_id", awemeId);
                    if (aweme != null) {
                        music = aweme.getMusic();
                    } else {
                        music = null;
                    }
                    smartRouteBuildRoute.withParam("music_model", (Serializable) music);
                    if (aweme != null && (music2 = aweme.getMusic()) != null && (mid = music2.getMid()) != null) {
                        longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(mid);
                    } else {
                        longOrNull = null;
                    }
                    smartRouteBuildRoute.withParam("music_id", longOrNull);
                }
            }
        }
        FollowShotDetailParam followShotDetailParamLIZ = C1336170klY.LIZ(trendsDetailMaterialCardViewHolder.l2());
        if (followShotDetailParamLIZ != null) {
            smartRouteBuildRoute.withParam("follow_shot_detail_param", followShotDetailParamLIZ);
        }
        smartRouteBuildRoute.open();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0271  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$27(Y.ACListenerS40S0200000_28 r15, android.view.View r16) {
        /*
            Method dump skipped, instructions count: 737
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS40S0200000_28.LIZ$27(Y.ACListenerS40S0200000_28, android.view.View):void");
    }

    public static void LIZ$7(ACListenerS40S0200000_28 aCListenerS40S0200000_28, View view) throws JSONException {
        InterfaceC2195308c8 feedUGView;
        String title;
        String aid;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS40S0200000_28.l0)) {
            FeedBottomVisionSearchEntrancePresenter feedBottomVisionSearchEntrancePresenter = (FeedBottomVisionSearchEntrancePresenter) aCListenerS40S0200000_28.l1;
            feedBottomVisionSearchEntrancePresenter.getClass();
            Task.call(new ACallableS415S0100000_28(feedBottomVisionSearchEntrancePresenter, 11), MobClickHelper.getExecutorService());
            if (SettingsManager.getInstance().getBooleanValue("live_enter_related_game_use_livekit", false)) {
                FeedBottomVisionSearchEntrancePresenter feedBottomVisionSearchEntrancePresenter2 = (FeedBottomVisionSearchEntrancePresenter) aCListenerS40S0200000_28.l1;
                feedBottomVisionSearchEntrancePresenter2.getClass();
                JSONObject jSONObject = new JSONObject();
                Aweme awemeLJJIJLIJ = feedBottomVisionSearchEntrancePresenter2.LJJIJLIJ();
                if (awemeLJJIJLIJ != null) {
                    aid = awemeLJJIJLIJ.getAid();
                } else {
                    aid = null;
                }
                jSONObject.put("video_id", aid);
                Context context = feedBottomVisionSearchEntrancePresenter2.getQContext().context();
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                Intrinsics.checkNotNullParameter(context, "context");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("sslocal://webcast_room_draw?enter_method=");
                sb.append("live_cell");
                sb.append("&enter_from_merge=");
                sb.append("visual_search_result");
                sb.append("&req_param=");
                sb.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                LiveOuterService.LLLLLLIL().getLive().handleSchema(context, Uri.parse(StringBuilderCache.release(sb)));
            } else {
                FeedBottomVisionSearchEntrancePresenter feedBottomVisionSearchEntrancePresenter3 = (FeedBottomVisionSearchEntrancePresenter) aCListenerS40S0200000_28.l1;
                long jLJFF = feedBottomVisionSearchEntrancePresenter3.LJJIZ().mFeedContext.feedPlayerContext().LJFF();
                C2271831DpK c2271831DpKLIZ = BusinessComponentServiceUtils.getBusinessBridgeService().LIZ();
                C1318760kJT c1318760kJTLJJIL = feedBottomVisionSearchEntrancePresenter3.LJJIL();
                Aweme aweme = feedBottomVisionSearchEntrancePresenter3.LJJIZ().getAweme();
                String eventType = feedBottomVisionSearchEntrancePresenter3.LJJIZ().getEventType();
                Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
                c2271831DpKLIZ.LIZJ(c1318760kJTLJJIL, jLJFF, aweme, eventType);
                Aweme aweme2 = feedBottomVisionSearchEntrancePresenter3.LJJIZ().getAweme();
                if (aweme2 != null) {
                    VisionSearch visionSearch = aweme2.getVisionSearch();
                    if (visionSearch == null || (title = visionSearch.getTitle()) == null) {
                        title = "";
                    }
                    QContext qContext = feedBottomVisionSearchEntrancePresenter3.getQContext();
                    C1025120cfr feedItemFragment = feedBottomVisionSearchEntrancePresenter3.LJJIZ().feedItemFragment;
                    Intrinsics.checkNotNullExpressionValue(feedItemFragment, "feedItemFragment");
                    QLiveData<C1334550kiw> qLiveData = ((FeedItemFragmentVM) qContext.vmOfFragment(FeedItemFragmentVM.class, feedItemFragment)).v1;
                    String json = GsonProtectorUtils.toJson(GsonProvider.CC.get().getGson(), aweme2);
                    Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                    String aid2 = aweme2.getAid();
                    String eventType2 = feedBottomVisionSearchEntrancePresenter3.LJJIZ().getEventType();
                    Intrinsics.checkNotNullExpressionValue(eventType2, "getEventType(...)");
                    qLiveData.postValue(new C1334550kiw(jLJFF, json, aid2, eventType2, title));
                }
                IFeedViewHolder currentViewHolderP = feedBottomVisionSearchEntrancePresenter3.LJJIZ().mFeedContext.getCurrentViewHolderP();
                if (currentViewHolderP != null && (feedUGView = currentViewHolderP.getFeedUGView()) != null) {
                    feedUGView.tryDismissInteractStickerPop();
                }
                View viewLJJIJIL = feedBottomVisionSearchEntrancePresenter3.getQuery().LJIIJ(R.id._4vh_res_0x7f0ac80c).LJJIJIL();
                Rect rect = new Rect();
                if (viewLJJIJIL != null) {
                    int[] iArr = new int[2];
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewLJJIJIL, iArr);
                    int i = iArr[0];
                    rect.left = i;
                    rect.right = i + viewLJJIJIL.getWidth();
                    int i2 = iArr[1];
                    rect.top = i2;
                    rect.bottom = i2 + viewLJJIJIL.getHeight();
                }
                RelatedSearchLayout relatedSearchLayout = feedBottomVisionSearchEntrancePresenter3.r;
                if (relatedSearchLayout != null) {
                    Context context2 = feedBottomVisionSearchEntrancePresenter3.getQContext().context();
                    InterfaceC1334560kix enterVisionSearchInterface = feedBottomVisionSearchEntrancePresenter3.s;
                    if (enterVisionSearchInterface == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("enterVisionSearchInterface");
                        enterVisionSearchInterface = null;
                    }
                    Intrinsics.checkNotNullParameter(context2, "context");
                    Intrinsics.checkNotNullParameter(enterVisionSearchInterface, "enterVisionSearchInterface");
                    if (relatedSearchLayout.a == null) {
                        View.inflate(context2, relatedSearchLayout.getLayoutId(), relatedSearchLayout);
                        relatedSearchLayout.a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(relatedSearchLayout, R.id._4vi_res_0x7f0ac80d);
                    }
                    relatedSearchLayout.setVisibility(0);
                    relatedSearchLayout.setAlpha(1.0f);
                    enterVisionSearchInterface.LIZ();
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS40S0200000_28.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.pre.FeedBottomVisionSearchEntrancePresenter$initEntranceWidgetInFeed$1", "com_ss_android_ugc_aweme_feed_quick_presenter_FeedBottomVisionSearchEntrancePresenter$initEntranceWidgetInFeed$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x019b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$11(Y.ACListenerS40S0200000_28 r16, android.view.View r17) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1350
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS40S0200000_28.LIZ$11(Y.ACListenerS40S0200000_28, android.view.View):void");
    }

    public ACListenerS40S0200000_28(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
