package Y;

import X.C029F;
import X.C029G;
import X.C029H;
import X.C0G0D;
import X.C0W41;
import X.C0XNL;
import X.C0Y50;
import X.C0Y51;
import X.C0Y5X;
import X.C0Y95;
import X.C0YA3;
import X.C0YBP;
import X.C0YER;
import X.C0YEU;
import X.C0YGE;
import X.C0YHY;
import X.C0YHZ;
import X.C0YJS;
import X.C0YJW;
import X.C0YJY;
import X.C0YNF;
import X.C0YR2;
import X.C0YS8;
import X.C0YS9;
import X.C0YSV;
import X.C0YUT;
import X.C0YVL;
import X.C0Z4V;
import X.C0Z8X;
import X.C0ZHL;
import X.C1039670d3K;
import X.C1073510dvu;
import X.C1176270gbe;
import X.C1178790gfi;
import X.C1184410gom;
import X.C1190750gz0;
import X.C1205140hMD;
import X.C1207240hPb;
import X.C1321460kNp;
import X.C1348220l4z;
import X.C1554270qRK;
import X.C1554520qRj;
import X.C1678580tfp;
import X.C1678590tfq;
import X.C193I;
import X.C19818112Zc;
import X.C19PT;
import X.C1B0H;
import X.C20139813kP;
import X.C20140813kZ;
import X.C21400218iD;
import X.C21403418ij;
import X.C2249061Cth;
import X.C2343831GiA;
import X.C615610NyW;
import X.C644350P9a;
import X.C8398039t;
import X.C860300XiD;
import X.C860590Xig;
import X.C861030XjO;
import X.C861140XjZ;
import X.C861570XkG;
import X.C861710XkU;
import X.C861730XkW;
import X.C862750XmA;
import X.C862860XmL;
import X.C863280Xn1;
import X.C863290Xn2;
import X.C863700Xnh;
import X.C863830Xnu;
import X.C864900Xpd;
import X.C864950Xpi;
import X.C865110Xpy;
import X.C865210Xq8;
import X.C865600Xql;
import X.C866430Xs6;
import X.C867640Xu3;
import X.C870250XyG;
import X.C870710Xz0;
import X.C870730Xz2;
import X.C870840XzD;
import X.C872690Y5g;
import X.C872770Y5o;
import X.C874440YBz;
import X.C875380YFp;
import X.C875450YFw;
import X.C875460YFx;
import X.C877210YMq;
import X.C877360YNf;
import X.C877370YNg;
import X.C877380YNh;
import X.C877400YNj;
import X.C878160YQh;
import X.C878550YRu;
import X.C879230YUk;
import X.C879300YUr;
import X.C879810YWq;
import X.C886420YjF;
import X.C886430YjG;
import X.C886870Yjy;
import X.C887790YlS;
import X.C897600Z3b;
import X.C897660Z3h;
import X.C897670Z3i;
import X.C898510Z6o;
import X.C930390aD4;
import X.C957403hx;
import X.InterfaceC1203780hK1;
import X.InterfaceC1205100hM9;
import X.InterfaceC19773912Ic;
import X.InterfaceC1992507kW;
import X.InterfaceC2348791GqA;
import X.InterfaceC862100Xl7;
import X.InterfaceC862900XmP;
import X.InterfaceC863310Xn4;
import X.InterfaceC865230XqA;
import X.InterfaceC867630Xu2;
import X.InterfaceC868510XvS;
import X.InterfaceC871420Y0j;
import X.InterfaceC873680Y9b;
import X.InterfaceC887880Ylb;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.livesdk.chatroom.room.preload.ILiveSplitEnterRoomUtils;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.download.api.ITTDownloader;
import com.ss.android.downloadad.api.download.AdDownloadEventConfig;
import com.ss.android.ugc.aweme.DetailFeedManager;
import com.ss.android.ugc.aweme.GameCenterServiceImpl;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.ad.download.AppDownloadServiceDelegate;
import com.ss.android.ugc.aweme.ad.feed.aigc.AdFeedAigcComponent;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.module.anchor.SearchWeakAnchorComponentModule;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.presenter.NearbyC2LiveCommonPresenter;
import com.ss.android.ugc.aweme.chapter.SearchChapterRepository;
import com.ss.android.ugc.aweme.chapter.SearchChapterView;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.commercialize.depend.CommercialFlowFeedDependImpl;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.commercialize.model.AdEventData;
import com.ss.android.ugc.aweme.commercialize.model.SearchAlbumParams;
import com.ss.android.ugc.aweme.commercialize.model.SearchShopInfo;
import com.ss.android.ugc.aweme.commercialize.search.CommercialFlowFeedDelegateV2;
import com.ss.android.ugc.aweme.commercialize.search.SearchAdMixStaggerVideoViewHolder;
import com.ss.android.ugc.aweme.commercialize.search.SearchAdStaggerButtonDelegate;
import com.ss.android.ugc.aweme.commercialize.search.depend.ICommercialFlowFeedDepend;
import com.ss.android.ugc.aweme.commercialize.service.AdRouterTaskFactoryServiceImpl;
import com.ss.android.ugc.aweme.commercialize.service.IAdRouterTaskFactoryService;
import com.ss.android.ugc.aweme.commercialize.service.ISendTrackService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.absettings.SearchAlbumJumpStyleAB;
import com.ss.android.ugc.aweme.discover.alading.video.hotspot.hot_comment.SearchHotSpotDiscussViewHolder;
import com.ss.android.ugc.aweme.discover.commodity.SearchBaseCommodityFragment;
import com.ss.android.ugc.aweme.discover.commodity.holder.optimize.mob.ISearchCommodityMobHelper;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.mixfeed.helper.SearchPhotoAlbumOptHelper;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.AccurateQuestionAnswerViewHolder;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchGameWeakCardViewHolder;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolderExperiment1;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMusicAladdinViewHolder;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.model.SearchCardStaggerModel;
import com.ss.android.ugc.aweme.discover.model.LiveForcastInfo;
import com.ss.android.ugc.aweme.discover.model.LiveReservationUser;
import com.ss.android.ugc.aweme.discover.model.MusicList;
import com.ss.android.ugc.aweme.discover.model.ProductInfo;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.SearchLiveStruct;
import com.ss.android.ugc.aweme.discover.model.SearchLiveUserStruct;
import com.ss.android.ugc.aweme.discover.model.SearchUser;
import com.ss.android.ugc.aweme.discover.model.commodity.aladdin.AladdinInfo;
import com.ss.android.ugc.aweme.discover.model.commodity.aladdin.AladdinLogData;
import com.ss.android.ugc.aweme.discover.model.commodity.aladdin.Display;
import com.ss.android.ugc.aweme.discover.ui.SearchFragment;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.SearchFeedBusinessFragment;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.MixItemInteractListener;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.card.popular.api.PopularRecommendEvent;
import com.ss.android.ugc.aweme.discover.ui.live.user.SearchLiveUserMob;
import com.ss.android.ugc.aweme.discover.ui.live.user.reserve.SearchLiveForcastHolder;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.experiment.MusicRankExperiment;
import com.ss.android.ugc.aweme.favorites.presenter.CollectActionPresenter;
import com.ss.android.ugc.aweme.feed.adapter.FeedRecallHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.model.PkgInfos;
import com.ss.android.ugc.aweme.feed.model.dongchedi.DCDVideoExtra;
import com.ss.android.ugc.aweme.feed.model.search.ShortAnswer;
import com.ss.android.ugc.aweme.feed.model.search.VideoAbstract;
import com.ss.android.ugc.aweme.feed.play.EventTrackingUtils;
import com.ss.android.ugc.aweme.feed.utils.INearbyVideoMobHelper;
import com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedLayout;
import com.ss.android.ugc.aweme.flowfeed.utils.h;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.listen.v2.viewmodel.ListenAwemeFragmentVM;
import com.ss.android.ugc.aweme.metrics.EnterMusicDetailEvent;
import com.ss.android.ugc.aweme.miniapp_api.model.Scene;
import com.ss.android.ugc.aweme.miniapp_api.model.params.ExtraParams;
import com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppService;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.service.IMusicAbilityService;
import com.ss.android.ugc.aweme.music.service.MusicAbilityServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.SearchAiViewModel;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.content.presenter.AiOriginalCollectPresenter;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.viewmore.presenter.AiViewMoreActionPresenter;
import com.ss.android.ugc.aweme.search.ai.specificbiz.mob.SearchAiViewMoreButtonClickEvent;
import com.ss.android.ugc.aweme.search.ai.specificbiz.utils.FeedModelOperationUtils;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import com.ss.android.ugc.aweme.search.common.SearchBtmProvider;
import com.ss.android.ugc.aweme.search.mob.ClickSearchMusicMobEvent;
import com.ss.android.ugc.aweme.search.mob.EnterMusicDetailFailedMobEvent;
import com.ss.android.ugc.aweme.search.mob.FeedEnterMobEvent;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.PhotoSearchMoreResultButtonClickEvent;
import com.ss.android.ugc.aweme.search.mob.SearchLivePlayMobEvent;
import com.ss.android.ugc.aweme.search.mob.SearchResultClickMobEvent;
import com.ss.android.ugc.aweme.search.model.HotSpotParam;
import com.ss.android.ugc.aweme.search.utils.SearchInternal;
import com.ss.android.ugc.aweme.settings.SearchDiggAccessibilityFixSettings;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.aweme.views.MaxLinesEllipsizeEndTextView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.aweme.DcmInfo;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS941S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes15.dex */
public class ACListenerS34S0200000_21 implements View.OnClickListener {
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
            case 51:
                onClick$51(this, view);
                break;
        }
    }

    public static final void onClick$47(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) {
        C1039670d3K.LJII((C644350P9a) aCListenerS34S0200000_21.l1, ((C0YVL) aCListenerS34S0200000_21.l0).a, null);
    }

    public static final void onClick$0(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS34S0200000_21, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS34S0200000_21.class.getName());
            LIZ$0(aCListenerS34S0200000_21, view);
        }
    }

    public static final void onClick$1(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS34S0200000_21, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS34S0200000_21.class.getName());
            LIZ$1(aCListenerS34S0200000_21, view);
        }
    }

    public static final void onClick$10(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$10(aCListenerS34S0200000_21, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS34S0200000_21.class.getName());
            LIZ$10(aCListenerS34S0200000_21, view);
        }
    }

    public static final void onClick$11(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$11(aCListenerS34S0200000_21, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS34S0200000_21.class.getName());
            LIZ$11(aCListenerS34S0200000_21, view);
        }
    }

    public static final void onClick$12(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$12(aCListenerS34S0200000_21, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS34S0200000_21.class.getName());
            LIZ$12(aCListenerS34S0200000_21, view);
        }
    }

    public static final void onClick$13(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$13(aCListenerS34S0200000_21, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS34S0200000_21.class.getName());
            LIZ$13(aCListenerS34S0200000_21, view);
        }
    }

    public static final void onClick$14(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$14(aCListenerS34S0200000_21, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS34S0200000_21.class.getName());
            LIZ$14(aCListenerS34S0200000_21, view);
        }
    }

    public static final void onClick$15(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$15(aCListenerS34S0200000_21, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS34S0200000_21.class.getName());
            LIZ$15(aCListenerS34S0200000_21, view);
        }
    }

    public static final void onClick$16(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$16(aCListenerS34S0200000_21, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS34S0200000_21.class.getName());
            LIZ$16(aCListenerS34S0200000_21, view);
        }
    }

    public static final void onClick$17(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$17(aCListenerS34S0200000_21, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS34S0200000_21.class.getName());
            LIZ$17(aCListenerS34S0200000_21, view);
        }
    }

    public static final void onClick$18(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$18(aCListenerS34S0200000_21, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS34S0200000_21.class.getName());
            LIZ$18(aCListenerS34S0200000_21, view);
        }
    }

    public static final void onClick$19(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$19(aCListenerS34S0200000_21, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS34S0200000_21.class.getName());
            LIZ$19(aCListenerS34S0200000_21, view);
        }
    }

    public static final void onClick$2(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS34S0200000_21, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS34S0200000_21.class.getName());
            LIZ$2(aCListenerS34S0200000_21, view);
        }
    }

    public static final void onClick$20(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$20(aCListenerS34S0200000_21, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS34S0200000_21.class.getName());
            LIZ$20(aCListenerS34S0200000_21, view);
        }
    }

    public static final void onClick$21(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$21(aCListenerS34S0200000_21, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS34S0200000_21.class.getName());
            LIZ$21(aCListenerS34S0200000_21, view);
        }
    }

    public static final void onClick$22(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$22(aCListenerS34S0200000_21, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS34S0200000_21.class.getName());
            LIZ$22(aCListenerS34S0200000_21, view);
        }
    }

    public static final void onClick$23(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$23(aCListenerS34S0200000_21, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS34S0200000_21.class.getName());
            LIZ$23(aCListenerS34S0200000_21, view);
        }
    }

    public static final void onClick$24(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$24(aCListenerS34S0200000_21, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS34S0200000_21.class.getName());
            LIZ$24(aCListenerS34S0200000_21, view);
        }
    }

    public static final void onClick$25(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$25(aCListenerS34S0200000_21, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS34S0200000_21.class.getName());
            LIZ$25(aCListenerS34S0200000_21, view);
        }
    }

    public static final void onClick$26(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$26(aCListenerS34S0200000_21, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS34S0200000_21.class.getName());
            LIZ$26(aCListenerS34S0200000_21, view);
        }
    }

    public static final void onClick$27(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$27(aCListenerS34S0200000_21, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS34S0200000_21.class.getName());
            LIZ$27(aCListenerS34S0200000_21, view);
        }
    }

    public static final void onClick$28(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$28(aCListenerS34S0200000_21, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS34S0200000_21.class.getName());
            LIZ$28(aCListenerS34S0200000_21, view);
        }
    }

    public static final void onClick$29(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$29(aCListenerS34S0200000_21, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS34S0200000_21.class.getName());
            LIZ$29(aCListenerS34S0200000_21, view);
        }
    }

    public static final void onClick$3(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS34S0200000_21, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS34S0200000_21.class.getName());
            LIZ$3(aCListenerS34S0200000_21, view);
        }
    }

    public static final void onClick$30(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$30(aCListenerS34S0200000_21, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS34S0200000_21.class.getName());
            LIZ$30(aCListenerS34S0200000_21, view);
        }
    }

    public static final void onClick$31(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$31(aCListenerS34S0200000_21, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS34S0200000_21.class.getName());
            LIZ$31(aCListenerS34S0200000_21, view);
        }
    }

    public static final void onClick$32(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$32(aCListenerS34S0200000_21, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS34S0200000_21.class.getName());
            LIZ$32(aCListenerS34S0200000_21, view);
        }
    }

    public static final void onClick$33(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$33(aCListenerS34S0200000_21, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS34S0200000_21.class.getName());
            LIZ$33(aCListenerS34S0200000_21, view);
        }
    }

    public static final void onClick$34(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$34(aCListenerS34S0200000_21, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS34S0200000_21.class.getName());
            LIZ$34(aCListenerS34S0200000_21, view);
        }
    }

    public static final void onClick$35(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$35(aCListenerS34S0200000_21, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS34S0200000_21.class.getName());
            LIZ$35(aCListenerS34S0200000_21, view);
        }
    }

    public static final void onClick$36(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$36(aCListenerS34S0200000_21, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS34S0200000_21.class.getName());
            LIZ$36(aCListenerS34S0200000_21, view);
        }
    }

    public static final void onClick$37(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$37(aCListenerS34S0200000_21, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS34S0200000_21.class.getName());
            LIZ$37(aCListenerS34S0200000_21, view);
        }
    }

    public static final void onClick$38(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$38(aCListenerS34S0200000_21, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS34S0200000_21.class.getName());
            LIZ$38(aCListenerS34S0200000_21, view);
        }
    }

    public static final void onClick$39(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$39(aCListenerS34S0200000_21, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS34S0200000_21.class.getName());
            LIZ$39(aCListenerS34S0200000_21, view);
        }
    }

    public static final void onClick$4(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS34S0200000_21, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS34S0200000_21.class.getName());
            LIZ$4(aCListenerS34S0200000_21, view);
        }
    }

    public static final void onClick$40(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$40(aCListenerS34S0200000_21, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS34S0200000_21.class.getName());
            LIZ$40(aCListenerS34S0200000_21, view);
        }
    }

    public static final void onClick$41(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$41(aCListenerS34S0200000_21, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS34S0200000_21.class.getName());
            LIZ$41(aCListenerS34S0200000_21, view);
        }
    }

    public static final void onClick$42(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$42(aCListenerS34S0200000_21, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS34S0200000_21.class.getName());
            LIZ$42(aCListenerS34S0200000_21, view);
        }
    }

    public static final void onClick$43(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$43(aCListenerS34S0200000_21, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS34S0200000_21.class.getName());
            LIZ$43(aCListenerS34S0200000_21, view);
        }
    }

    public static final void onClick$44(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$44(aCListenerS34S0200000_21, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS34S0200000_21.class.getName());
            LIZ$44(aCListenerS34S0200000_21, view);
        }
    }

    public static final void onClick$45(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$45(aCListenerS34S0200000_21, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS34S0200000_21.class.getName());
            LIZ$45(aCListenerS34S0200000_21, view);
        }
    }

    public static final void onClick$46(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$46(aCListenerS34S0200000_21, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS34S0200000_21.class.getName());
            LIZ$46(aCListenerS34S0200000_21, view);
        }
    }

    public static final void onClick$48(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$47(aCListenerS34S0200000_21, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS34S0200000_21.class.getName());
            LIZ$47(aCListenerS34S0200000_21, view);
        }
    }

    public static final void onClick$49(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$48(aCListenerS34S0200000_21, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS34S0200000_21.class.getName());
            LIZ$48(aCListenerS34S0200000_21, view);
        }
    }

    public static final void onClick$5(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS34S0200000_21, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS34S0200000_21.class.getName());
            LIZ$5(aCListenerS34S0200000_21, view);
        }
    }

    public static final void onClick$50(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$49(aCListenerS34S0200000_21, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS34S0200000_21.class.getName());
            LIZ$49(aCListenerS34S0200000_21, view);
        }
    }

    public static final void onClick$51(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$50(aCListenerS34S0200000_21, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS34S0200000_21.class.getName());
            LIZ$50(aCListenerS34S0200000_21, view);
        }
    }

    public static final void onClick$6(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS34S0200000_21, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS34S0200000_21.class.getName());
            LIZ$6(aCListenerS34S0200000_21, view);
        }
    }

    public static final void onClick$7(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS34S0200000_21, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS34S0200000_21.class.getName());
            LIZ$7(aCListenerS34S0200000_21, view);
        }
    }

    public static final void onClick$8(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$8(aCListenerS34S0200000_21, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS34S0200000_21.class.getName());
            LIZ$8(aCListenerS34S0200000_21, view);
        }
    }

    public static final void onClick$9(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$9(aCListenerS34S0200000_21, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS34S0200000_21.class.getName());
            LIZ$9(aCListenerS34S0200000_21, view);
        }
    }

    public static void LIZ$1(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) {
        String simpleName;
        aCListenerS34S0200000_21.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            InterfaceC865230XqA interfaceC865230XqA = (InterfaceC865230XqA) aCListenerS34S0200000_21.l0;
            Intrinsics.checkNotNull(view);
            C865210Xq8<?> c865210Xq8 = ((SearchWeakAnchorComponentModule.SearchWeakAnchorComponentPresenter) aCListenerS34S0200000_21.l1).a;
            Intrinsics.checkNotNull(c865210Xq8);
            interfaceC865230XqA.LIZLLL(view, c865210Xq8);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS34S0200000_21.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.mod.an.SearchWeakAnchorComponentModule$SearchWeakAnchorComponentPresenter$onBind$4$1", "com_ss_android_ugc_aweme_base_module_anchor_SearchWeakAnchorComponentModule$SearchWeakAnchorComponentPresenter$onBind$4$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$47(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) {
        String simpleName;
        MixItemInteractListener mixItemInteractListenerLJIJJLI = ((SearchCardParams) aCListenerS34S0200000_21.l0).a.LJIJJLI();
        if (mixItemInteractListenerLJIJJLI != null) {
            ((C864900Xpd) aCListenerS34S0200000_21.l1).getView();
            mixItemInteractListenerLJIJJLI.LJJIIZI(((SearchCardParams) aCListenerS34S0200000_21.l0).f8617m);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS34S0200000_21.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.mod.com4.CommentPresenter$onBindSafe$1", "com_ss_android_ugc_aweme_base_module_comment_CommentPresenter$onBindSafe$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$50(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) {
        User author;
        MixItemInteractListener mixItemInteractListenerLJIJJLI = ((SearchCardParams) aCListenerS34S0200000_21.l0).a.LJIJJLI();
        String simpleName = null;
        if (mixItemInteractListenerLJIJJLI != null) {
            View view2 = ((C861710XkU) aCListenerS34S0200000_21.l1).getView();
            Aweme aweme = ((SearchCardParams) aCListenerS34S0200000_21.l0).f8617m;
            if (aweme != null) {
                author = aweme.getAuthor();
            } else {
                author = null;
            }
            mixItemInteractListenerLJIJJLI.LJIILIIL(view, view2, aweme, author);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS34S0200000_21.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.mod.he.HeaderContentPresenter$bindListeners$1$1", "com_ss_android_ugc_aweme_base_module_header_HeaderContentPresenter$bindListeners$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$0(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) {
        AwemeRawAd awemeRawAdLIZIZ;
        Aweme aweme = (Aweme) aCListenerS34S0200000_21.l0;
        String simpleName = null;
        if (aweme != null) {
            AdFeedAigcComponent adFeedAigcComponent = (AdFeedAigcComponent) aCListenerS34S0200000_21.l1;
            Fragment fragment = adFeedAigcComponent.a.getFragment();
            Context context = adFeedAigcComponent.a.getContext();
            Intrinsics.checkNotNullParameter(context, "context");
            C19PT.LIZJ(context, fragment, aweme, true);
            IAdLogService iAdLogServiceLJI = AdLogService.LJI();
            Aweme aweme2 = adFeedAigcComponent.a.getAweme();
            if (aweme2 != null) {
                awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme2);
            } else {
                awemeRawAdLIZIZ = null;
            }
            C19818112Zc c19818112ZcOnAdEventWithRefer = iAdLogServiceLJI.onAdEventWithRefer("draw_ad", "otherclick", awemeRawAdLIZIZ, "compliance");
            c19818112ZcOnAdEventWithRefer.LIZLLL("compliance", "refer");
            c19818112ZcOnAdEventWithRefer.LIZJ("3", "data_type");
            c19818112ZcOnAdEventWithRefer.LJIIIZ();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS34S0200000_21.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.f.aig.AdFeedAigcComponent$bindFeeDeductionLayout$1", "com_ss_android_ugc_aweme_ad_feed_aigc_AdFeedAigcComponent$bindFeeDeductionLayout$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$10(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) {
        String simpleName;
        String string;
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ((Aweme) aCListenerS34S0200000_21.l0);
        if (awemeRawAdLIZIZ != null) {
            C875460YFx.LIZ(awemeRawAdLIZIZ);
        }
        C19818112Zc c19818112ZcOnAdEventWithRefer = C21400218iD.LIZIZ().onAdEventWithRefer("result_ad", "realtime_click", AwemeRawAdExtensions.LIZIZ((Aweme) aCListenerS34S0200000_21.l0), "bt_structure_button");
        c19818112ZcOnAdEventWithRefer.LIZJ(4, "button_type");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Aweme aweme = (Aweme) aCListenerS34S0200000_21.l0;
        String strLIZIZ = C879230YUk.LIZIZ(aweme);
        String str = "";
        if (strLIZIZ == null) {
            strLIZIZ = "";
        }
        linkedHashMap.put("anchor_id", strLIZIZ);
        Long lLIZJ = C879230YUk.LIZJ(aweme);
        if (lLIZJ != null && (string = lLIZJ.toString()) != null) {
            str = string;
        }
        linkedHashMap.put("room_id", str);
        c19818112ZcOnAdEventWithRefer.LIZ(linkedHashMap);
        c19818112ZcOnAdEventWithRefer.LJIIIZ();
        ICommercialFlowFeedDepend.DefaultImpls.executeSearchFormTask$default(C879300YUr.LIZIZ, ((CommercialFlowFeedDelegateV2) aCListenerS34S0200000_21.l1).LIZ, (Aweme) aCListenerS34S0200000_21.l0, "bt_structure_button", null, 8, null);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS34S0200000_21.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.sea.CommercialFlowFeedDelegateV2$bindNewStyleHead$2", "com_ss_android_ugc_aweme_commercialize_search_CommercialFlowFeedDelegateV2$bindNewStyleHead$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$11(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) {
        InterfaceC867630Xu2 interfaceC867630Xu2;
        User author;
        SearchAdMixStaggerVideoViewHolder searchAdMixStaggerVideoViewHolder = (SearchAdMixStaggerVideoViewHolder) aCListenerS34S0200000_21.l0;
        InterfaceC868510XvS interfaceC868510XvS = searchAdMixStaggerVideoViewHolder.b1;
        String simpleName = null;
        if ((interfaceC868510XvS instanceof InterfaceC867630Xu2) && (interfaceC867630Xu2 = (InterfaceC867630Xu2) interfaceC868510XvS) != null) {
            View view2 = (View) aCListenerS34S0200000_21.l1;
            Aweme aweme = searchAdMixStaggerVideoViewHolder.z;
            if (aweme != null) {
                author = aweme.getAuthor();
            } else {
                author = null;
            }
            C867640Xu3 c867640Xu3 = new C867640Xu3();
            SearchAdMixStaggerVideoViewHolder searchAdMixStaggerVideoViewHolder2 = (SearchAdMixStaggerVideoViewHolder) aCListenerS34S0200000_21.l0;
            c867640Xu3.LIZ = "button";
            c867640Xu3.LIZIZ = GsonUtil.toJson(searchAdMixStaggerVideoViewHolder2.g1.LIZJ());
            c867640Xu3.LIZJ = true;
            interfaceC867630Xu2.LIZ(view2, aweme, author, c867640Xu3);
        }
        ((SearchAdMixStaggerVideoViewHolder) aCListenerS34S0200000_21.l0).g1.LIZLLL("click_convert_area").post();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS34S0200000_21.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.sea.SearchAdMixStaggerVideoViewHolder$5", "com_ss_android_ugc_aweme_commercialize_search_SearchAdMixStaggerVideoViewHolder$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$12(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) {
        boolean z;
        InterfaceC867630Xu2 interfaceC867630Xu2;
        User author;
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(((SearchAdMixStaggerVideoViewHolder) aCListenerS34S0200000_21.l0).z);
        if (awemeRawAdLIZIZ != null && awemeRawAdLIZIZ.getAdStyleType() == 11) {
            z = true;
        } else {
            z = false;
        }
        String simpleName = null;
        if (z) {
            SearchAdMixStaggerVideoViewHolder searchAdMixStaggerVideoViewHolder = (SearchAdMixStaggerVideoViewHolder) aCListenerS34S0200000_21.l0;
            InterfaceC868510XvS interfaceC868510XvS = searchAdMixStaggerVideoViewHolder.b1;
            if ((interfaceC868510XvS instanceof InterfaceC867630Xu2) && (interfaceC867630Xu2 = (InterfaceC867630Xu2) interfaceC868510XvS) != null) {
                View view2 = (View) aCListenerS34S0200000_21.l1;
                Aweme aweme = searchAdMixStaggerVideoViewHolder.z;
                if (aweme != null) {
                    author = aweme.getAuthor();
                } else {
                    author = null;
                }
                C867640Xu3 c867640Xu3 = new C867640Xu3();
                SearchAdMixStaggerVideoViewHolder searchAdMixStaggerVideoViewHolder2 = (SearchAdMixStaggerVideoViewHolder) aCListenerS34S0200000_21.l0;
                c867640Xu3.LIZ = "blank";
                c867640Xu3.LIZIZ = GsonUtil.toJson(searchAdMixStaggerVideoViewHolder2.g1.LIZJ());
                interfaceC867630Xu2.LIZ(view2, aweme, author, c867640Xu3);
            }
        } else {
            ((SearchAdMixStaggerVideoViewHolder) aCListenerS34S0200000_21.l0).M2();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS34S0200000_21.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.sea.SearchAdMixStaggerVideoViewHolder$6", "com_ss_android_ugc_aweme_commercialize_search_SearchAdMixStaggerVideoViewHolder$6_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$18(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) throws JSONException {
        String simpleName;
        if (((SearchBaseCommodityFragment) aCListenerS34S0200000_21.l0).isViewValid() && (((DmtStatusView) aCListenerS34S0200000_21.l1).isShowingError() || ((DmtStatusView) aCListenerS34S0200000_21.l1).isShowingError2() || ((DmtStatusView) aCListenerS34S0200000_21.l1).isShowingError3() || ((DmtStatusView) aCListenerS34S0200000_21.l1).isShowingEmpty())) {
            SearchBaseCommodityFragment searchBaseCommodityFragment = (SearchBaseCommodityFragment) aCListenerS34S0200000_21.l0;
            searchBaseCommodityFragment.U = true;
            searchBaseCommodityFragment.AW(false, false);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS34S0200000_21.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.SearchBaseCommodityFragment$findViews$1$1", "com_ss_android_ugc_aweme_discover_commodity_SearchBaseCommodityFragment$findViews$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$19(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) {
        SearchAggregateCommodity searchAggregateCommodity;
        AladdinInfo aladdinInfo;
        Display display;
        String docId;
        AladdinInfo aladdinInfo2;
        AladdinLogData aladdinLogData;
        aCListenerS34S0200000_21.getClass();
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick(view) && (searchAggregateCommodity = ((C877360YNf) aCListenerS34S0200000_21.l0).p) != null && (aladdinInfo = searchAggregateCommodity.getAladdinInfo()) != null && (display = aladdinInfo.getDisplay()) != null) {
            View view2 = (View) aCListenerS34S0200000_21.l1;
            String str = ((C877360YNf) aCListenerS34S0200000_21.l0).LJJJIL().LJIIL;
            SearchAggregateCommodity searchAggregateCommodity2 = ((C877360YNf) aCListenerS34S0200000_21.l0).p;
            if (searchAggregateCommodity2 == null || (aladdinInfo2 = searchAggregateCommodity2.getAladdinInfo()) == null || (aladdinLogData = aladdinInfo2.getAladdinLogData()) == null || (docId = aladdinLogData.getDocId()) == null) {
                docId = "";
            }
            simpleName = null;
            C615610NyW.LIZIZ(view2, C0YJS.LIZ(null, str, null, docId, null, null, null, null, null, null, 2037), C0YNF.LIZLLL(((C877360YNf) aCListenerS34S0200000_21.l0).getContext()), "strong_banner", null, null, null, null, "c70749.d0", null, null, true);
            SmartRouter.buildRoute(((View) aCListenerS34S0200000_21.l1).getContext(), display.getLinkSchema()).open();
            ((C877360YNf) aCListenerS34S0200000_21.l0).C2("", null);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS34S0200000_21.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.hol.ban.SearchStrongBannerViewHolder$2", "com_ss_android_ugc_aweme_discover_commodity_holder_banner_SearchStrongBannerViewHolder$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$20(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) {
        String simpleName;
        SearchAggregateCommodity searchAggregateCommodity;
        AladdinInfo aladdinInfo;
        Display display;
        String docId;
        AladdinInfo aladdinInfo2;
        AladdinLogData aladdinLogData;
        aCListenerS34S0200000_21.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view) && (searchAggregateCommodity = ((C877370YNg) aCListenerS34S0200000_21.l0).p) != null && (aladdinInfo = searchAggregateCommodity.getAladdinInfo()) != null && (display = aladdinInfo.getDisplay()) != null) {
            View view2 = (View) aCListenerS34S0200000_21.l1;
            String str = ((C877370YNg) aCListenerS34S0200000_21.l0).LJJJIL().LJIIL;
            SearchAggregateCommodity searchAggregateCommodity2 = ((C877370YNg) aCListenerS34S0200000_21.l0).p;
            if (searchAggregateCommodity2 == null || (aladdinInfo2 = searchAggregateCommodity2.getAladdinInfo()) == null || (aladdinLogData = aladdinInfo2.getAladdinLogData()) == null || (docId = aladdinLogData.getDocId()) == null) {
                docId = "";
            }
            C615610NyW.LIZIZ(view2, C0YJS.LIZ(null, str, null, docId, null, null, null, null, null, null, 2037), C0YNF.LIZLLL(((C877370YNg) aCListenerS34S0200000_21.l0).getContext()), "weak_banner", null, null, null, null, "c66644.d0", null, null, true);
            SmartRouter.buildRoute(((View) aCListenerS34S0200000_21.l1).getContext(), display.getLinkSchema()).open();
            ((C877370YNg) aCListenerS34S0200000_21.l0).I.LIZLLL(display.getLinkSchema()).post();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS34S0200000_21.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.hol.ban.SearchWeakBannerViewHolder$1", "com_ss_android_ugc_aweme_discover_commodity_holder_banner_SearchWeakBannerViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$21(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) {
        String schema;
        aCListenerS34S0200000_21.getClass();
        String strLIZ = C1678580tfp.LIZ(((AwemeRawAd) aCListenerS34S0200000_21.l0).getMicroAppUrl(), C1178790gfi.LIZ(((C875450YFw) aCListenerS34S0200000_21.l1).z2().getContext()));
        C1554270qRK c1554270qRK = new C1554270qRK();
        SearchShopInfo shopInfo = ((AwemeRawAd) aCListenerS34S0200000_21.l0).getShopInfo();
        String simpleName = null;
        if (shopInfo != null) {
            schema = shopInfo.getSchema();
        } else {
            schema = null;
        }
        c1554270qRK.LJIJ(schema);
        c1554270qRK.LJIILLIIL(strLIZ);
        C0YGE c0ygeLIZLLL = CommercialFlowFeedDependImpl.LIZ().LIZLLL(c1554270qRK.LIZ, ((C875450YFw) aCListenerS34S0200000_21.l1).getContext());
        if (c0ygeLIZLLL != null) {
            c0ygeLIZLLL.execute();
        }
        ((C875450YFw) aCListenerS34S0200000_21.l1).A2(0, "click", "title_tag", false);
        ((C875450YFw) aCListenerS34S0200000_21.l1).D2(true);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ2 = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS34S0200000_21.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ2);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.hol.com1.l.SearchAdCommodityBrandLiveViewHolder$bindShopInfo$1$1", "com_ss_android_ugc_aweme_discover_commodity_holder_commercialize_live_SearchAdCommodityBrandLiveViewHolder$bindShopInfo$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$22(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) {
        String simpleName;
        C878160YQh c878160YQhLIZ;
        ISearchCommodityMobHelper.DefaultImpls.mobClick$default(((C0YJY) aCListenerS34S0200000_21.l0).C, null, null, null, 7, null);
        ISearchBusinessService.LIZ.getClass();
        ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
        if (iSearchBusinessServiceLIZIZ != null && (c878160YQhLIZ = iSearchBusinessServiceLIZIZ.LIZ()) != null) {
            c878160YQhLIZ.LIZ(((C0YJY) aCListenerS34S0200000_21.l0).LJJJIL());
        }
        ((SearchAggregateCommodity) aCListenerS34S0200000_21.l1).setButtonType("click_optimize_live");
        SearchAggregateCommodity searchAggregateCommodity = (SearchAggregateCommodity) aCListenerS34S0200000_21.l1;
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via(((C0YJY) aCListenerS34S0200000_21.l0).itemView);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        BcmParams bcmParams = new BcmParams();
        bcmParams.put("bst_group_type", "live");
        searchAggregateCommodity.setBtmSourceToken(btmSDK.createJumpSourceBtmToken("c0.d0", pageFinderVia, bcmParams));
        Function2<SearchAggregateCommodity, RecyclerView.ViewHolder, Unit> function2N2 = ((C0YJY) aCListenerS34S0200000_21.l0).N2();
        if (function2N2 != null) {
            function2N2.invoke((SearchAggregateCommodity) aCListenerS34S0200000_21.l1, (C0YJY) aCListenerS34S0200000_21.l0);
        }
        C0YJW c0yjw = ((C0YJY) aCListenerS34S0200000_21.l0).T;
        if (c0yjw != null) {
            c0yjw.LIZJ();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS34S0200000_21.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.hol.com1.SearchAdLiveCommoditySingleViewHolder$bind$1", "com_ss_android_ugc_aweme_discover_commodity_holder_commercialize_SearchAdLiveCommoditySingleViewHolder$bind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$24(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) {
        String simpleName;
        Function1<View, Unit> loadMoreFunction;
        SearchAggregateCommodity searchAggregateCommodity = (SearchAggregateCommodity) aCListenerS34S0200000_21.l0;
        if (searchAggregateCommodity != null && (loadMoreFunction = searchAggregateCommodity.getLoadMoreFunction()) != null) {
            Intrinsics.checkNotNull(view);
            loadMoreFunction.invoke(view);
        }
        C879810YWq c879810YWq = (C879810YWq) aCListenerS34S0200000_21.l1;
        c879810YWq.getClass();
        PhotoSearchMoreResultButtonClickEvent photoSearchMoreResultButtonClickEvent = new PhotoSearchMoreResultButtonClickEvent(c879810YWq.LJJJIL());
        c879810YWq.x2(photoSearchMoreResultButtonClickEvent);
        photoSearchMoreResultButtonClickEvent.post();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS34S0200000_21.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.hol.opt.PhotoSearchEmptyViewHolder$bind$1$1", "com_ss_android_ugc_aweme_discover_commodity_holder_optimize_PhotoSearchEmptyViewHolder$bind$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$25(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) {
        String simpleName;
        aCListenerS34S0200000_21.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            ((AccurateQuestionAnswerViewHolder) aCListenerS34S0200000_21.l0).i6 = ((MaxLinesEllipsizeEndTextView) aCListenerS34S0200000_21.l1).getMisLongDesc();
            if (((MaxLinesEllipsizeEndTextView) aCListenerS34S0200000_21.l1).getMisLongDesc()) {
                AccurateQuestionAnswerViewHolder accurateQuestionAnswerViewHolder = (AccurateQuestionAnswerViewHolder) aCListenerS34S0200000_21.l0;
                if (accurateQuestionAnswerViewHolder.R5) {
                    if (C863280Xn1.LIZ) {
                        accurateQuestionAnswerViewHolder.k6 = 1;
                    } else {
                        accurateQuestionAnswerViewHolder.j6 = 1;
                    }
                } else {
                    accurateQuestionAnswerViewHolder.j6 = 0;
                }
            }
            AccurateQuestionAnswerViewHolder accurateQuestionAnswerViewHolder2 = (AccurateQuestionAnswerViewHolder) aCListenerS34S0200000_21.l0;
            accurateQuestionAnswerViewHolder2.h6 = "textinfo";
            accurateQuestionAnswerViewHolder2.k4();
            ((AccurateQuestionAnswerViewHolder) aCListenerS34S0200000_21.l0).C5("click_text");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS34S0200000_21.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.vie.AccurateQuestionAnswerViewHolder$bindDescView$1$2", "com_ss_android_ugc_aweme_discover_mixfeed_viewholder_AccurateQuestionAnswerViewHolder$bindDescView$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [T, java.lang.String] */
    public static void LIZ$26(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) {
        String str;
        String simpleName;
        String strC2;
        final SearchGameWeakCardViewHolder searchGameWeakCardViewHolder = (SearchGameWeakCardViewHolder) aCListenerS34S0200000_21.l0;
        JSONObject jSONObject = (JSONObject) aCListenerS34S0200000_21.l1;
        Map<String, String> map = searchGameWeakCardViewHolder.u;
        int i = searchGameWeakCardViewHolder.w;
        if ((i == 0 || i == 7 || i == 6) && (str = (String) ((LinkedHashMap) map).get("monitor_info")) != null) {
            final JSONObject jSONObject2 = new JSONObject(str);
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            ?? OptString = jSONObject2.optString("monitor_url");
            objectRef.element = OptString;
            if (OptString != 0 && OptString.length() != 0) {
                ThreadPoolHelper.getIOExecutor().submit(new Runnable() { // from class: X.0aZn
                    public CallbackRunnable _d_p;

                    /* JADX WARN: Removed duplicated region for block: B:16:0x006b  */
                    /* JADX WARN: Type inference failed for: r0v14, types: [T, java.lang.String] */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void run() {
                        /*
                            r11 = this;
                            org.json.JSONObject r1 = r1
                            java.lang.String r0 = "should_append_identity"
                            boolean r0 = r1.optBoolean(r0)
                            java.lang.String r2 = "element"
                            r6 = 0
                            if (r0 == 0) goto L8a
                            kotlin.jvm.internal.Ref$ObjectRef<java.lang.String> r7 = r2
                            com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchGameWeakCardViewHolder r10 = r3
                            T r9 = r7.element
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, r2)
                            java.lang.String r9 = (java.lang.String) r9
                            r10.getClass()
                            java.lang.String r8 = com.ss.android.deviceregister.DeviceRegisterManager.getDeviceId()
                            java.lang.String r0 = "com.ss.android.deviceregister.base.Oaid"
                            java.lang.Class r4 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(r0)     // Catch: java.lang.Throwable -> L5a
                            if (r4 == 0) goto L6b
                            java.lang.String r3 = "instance"
                            r5 = 1
                            java.lang.Class[] r1 = new java.lang.Class[r5]     // Catch: java.lang.Throwable -> L5a
                            java.lang.Class<android.content.Context> r0 = android.content.Context.class
                            r1[r6] = r0     // Catch: java.lang.Throwable -> L5a
                            java.lang.reflect.Method r3 = r4.getMethod(r3, r1)     // Catch: java.lang.Throwable -> L5a
                            if (r3 == 0) goto L6b
                            java.lang.Object[] r1 = new java.lang.Object[r5]     // Catch: java.lang.Throwable -> L5a
                            android.content.Context r0 = r10.getContext()     // Catch: java.lang.Throwable -> L5a
                            r1[r6] = r0     // Catch: java.lang.Throwable -> L5a
                            r0 = 0
                            java.lang.Object r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(r3, r0, r1)     // Catch: java.lang.Throwable -> L5a
                            java.lang.String r1 = "getOaidId"
                            java.lang.Class[] r0 = new java.lang.Class[r6]     // Catch: java.lang.Throwable -> L5a
                            java.lang.reflect.Method r1 = r4.getMethod(r1, r0)     // Catch: java.lang.Throwable -> L5a
                            if (r1 == 0) goto L6b
                            java.lang.Object[] r0 = new java.lang.Object[r6]     // Catch: java.lang.Throwable -> L5a
                            java.lang.Object r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(r1, r3, r0)     // Catch: java.lang.Throwable -> L5a
                            boolean r0 = r3 instanceof java.lang.String     // Catch: java.lang.Throwable -> L5a
                            if (r0 == 0) goto L6b
                            java.lang.String r3 = (java.lang.String) r3     // Catch: java.lang.Throwable -> L5a
                            goto L6d
                        L5a:
                            r5 = move-exception
                            java.lang.String r4 = "c.s.a.u.aw.d.mix.vie.sea90"
                            java.lang.String r3 = "apdevi"
                            java.lang.String r1 = "java/lang/Throwable"
                            java.lang.String r0 = "1"
                            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r4, r3, r1, r0)
                            java.lang.String r0 = "Oaid.getOaidId"
                            com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere(r5, r0)
                        L6b:
                            java.lang.String r3 = "0"
                        L6d:
                            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                            r1.append(r9)
                            java.lang.String r0 = "?did="
                            r1.append(r0)
                            r1.append(r8)
                            java.lang.String r0 = "&oaid="
                            r1.append(r0)
                            r1.append(r3)
                            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                            r7.element = r0
                        L8a:
                            com.bytedance.ies.ugc.aweme.network.IRetrofitFactory r1 = com.bytedance.ies.ugc.aweme.network.RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(r6)
                            java.lang.String r0 = "https://search.amemv.com"
                            com.bytedance.ies.ugc.aweme.network.IBuilder r0 = r1.createBuilder(r0)
                            com.bytedance.ies.ugc.aweme.network.IBuilder r0 = r0.needInterceptor(r6)
                            com.bytedance.ies.ugc.aweme.network.IRetrofit r1 = r0.build()
                            java.lang.Class<com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchGameWeakCardViewHolder$GameMonitorApi> r0 = com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchGameWeakCardViewHolder.GameMonitorApi.class
                            java.lang.Object r1 = r1.create(r0)
                            com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchGameWeakCardViewHolder$GameMonitorApi r1 = (com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchGameWeakCardViewHolder.GameMonitorApi) r1
                            kotlin.jvm.internal.Ref$ObjectRef<java.lang.String> r0 = r2
                            T r0 = r0.element
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
                            java.lang.String r0 = (java.lang.String) r0
                            com.bytedance.retrofit2.Call r0 = r1.monitor(r0)
                            r0.execute()
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.RunnableC944480aZn.run():void");
                    }
                });
            }
        }
        if (searchGameWeakCardViewHolder.w == 0) {
            searchGameWeakCardViewHolder.G2("click_download_game");
            final ItemMobParam itemMobParamLJJJIL = searchGameWeakCardViewHolder.LJJJIL();
            Worker.postWorker(new Runnable() { // from class: X.0YMj
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    JSONObject jSONObject3 = new JSONObject();
                    SearchGameWeakCardViewHolder searchGameWeakCardViewHolder2 = searchGameWeakCardViewHolder;
                    ItemMobParam itemMobParam = itemMobParamLJJJIL;
                    jSONObject3.put("enter_from", "general_search");
                    jSONObject3.put("from_source", "search_aladdin");
                    jSONObject3.put("from_source_v2", "search_aladdin");
                    jSONObject3.put("page_name", "search_aladdin");
                    jSONObject3.put("product_type", "search_union");
                    jSONObject3.put("params_for_special", "game_platform");
                    jSONObject3.put("target_app_id", "2210");
                    jSONObject3.put("game_id", searchGameWeakCardViewHolder2.u.get("uni_game_id"));
                    jSONObject3.put("game_name", searchGameWeakCardViewHolder2.u.get("name"));
                    jSONObject3.put("status", searchGameWeakCardViewHolder2.z2());
                    jSONObject3.put("token_type", itemMobParam.LJJIIZI);
                    jSONObject3.put("search_id", itemMobParam.LJIIL);
                    jSONObject3.put("search_keyword", itemMobParam.LJFF);
                    jSONObject3.put("rank", String.valueOf(itemMobParam.LJIIZILJ));
                    TrackerAttributionWrapper.appLogNewUtilsOnEventV3("click_download", jSONObject3, "com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchGameWeakCardViewHolder", "com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchGameWeakCardViewHolder$sendEventForGameCenter$1", "run", "()V", "0");
                }
            });
        }
        if (searchGameWeakCardViewHolder.w == 6 && (strC2 = searchGameWeakCardViewHolder.C2()) != null && strC2.length() != 0) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(searchGameWeakCardViewHolder.i2(), new Intent("android.intent.action.VIEW", Uri.parse(searchGameWeakCardViewHolder.C2())));
        } else {
            GameCenterServiceImpl.LIZIZ().action(searchGameWeakCardViewHolder.i2(), jSONObject, SearchGameWeakCardViewHolder.x2());
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS34S0200000_21.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.vie.SearchGameWeakCardViewHolder$bind$2$1", "com_ss_android_ugc_aweme_discover_mixfeed_viewholder_SearchGameWeakCardViewHolder$bind$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$28(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) throws JSONException {
        String simpleName;
        Context context;
        aCListenerS34S0200000_21.getClass();
        if (SearchAlbumJumpStyleAB.LIZ() && (context = ((View) aCListenerS34S0200000_21.l0).getContext()) != null) {
            SearchMixVideoViewHolderExperiment1 searchMixVideoViewHolderExperiment1 = (SearchMixVideoViewHolderExperiment1) aCListenerS34S0200000_21.l1;
            SearchPhotoAlbumOptHelper searchPhotoAlbumOptHelper = searchMixVideoViewHolderExperiment1.A7;
            FollowFeedLayout followFeedLayout = searchMixVideoViewHolderExperiment1.K5;
            SearchPhotoAlbumOptHelper.LIZJ(searchPhotoAlbumOptHelper, followFeedLayout, followFeedLayout, searchMixVideoViewHolderExperiment1.b, context, searchMixVideoViewHolderExperiment1.LJJJIL(), 0, null, null, null, null, 1984);
            searchMixVideoViewHolderExperiment1.l6("click_photo", false);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS34S0200000_21.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.vie.SearchMixVideoViewHolderExperiment1$inflateStub$1$1", "com_ss_android_ugc_aweme_discover_mixfeed_viewholder_SearchMixVideoViewHolderExperiment1$inflateStub$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$29(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) {
        String str;
        String simpleName;
        AccurateQuestionAnswerViewHolder accurateQuestionAnswerViewHolder = (AccurateQuestionAnswerViewHolder) aCListenerS34S0200000_21.l0;
        accurateQuestionAnswerViewHolder.h6 = "textinfo";
        accurateQuestionAnswerViewHolder.k4();
        AccurateQuestionAnswerViewHolder accurateQuestionAnswerViewHolder2 = (AccurateQuestionAnswerViewHolder) aCListenerS34S0200000_21.l0;
        C863700Xnh c863700XnhLJ = ((C865110Xpy) aCListenerS34S0200000_21.l1).LJ();
        if (c863700XnhLJ != null && c863700XnhLJ.LIZIZ() == 1) {
            str = "click_tag";
        } else {
            str = "click_title";
        }
        accurateQuestionAnswerViewHolder2.C5(str);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS34S0200000_21.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.vie.AccurateQuestionAnswerViewHolder$bindQuestionText$2", "com_ss_android_ugc_aweme_discover_mixfeed_viewholder_AccurateQuestionAnswerViewHolder$bindQuestionText$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) {
        String simpleName;
        SearchChapterRepository repository;
        C870730Xz2 c870730Xz2LIZ;
        InterfaceC863310Xn4 interfaceC863310Xn4LIZ;
        aCListenerS34S0200000_21.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            ((C861030XjO) aCListenerS34S0200000_21.l0).c0();
            SearchChapterView searchChapterView = ((C861030XjO) aCListenerS34S0200000_21.l0).i;
            if (searchChapterView != null && (repository = searchChapterView.getRepository()) != null && (c870730Xz2LIZ = repository.LIZ()) != null && (interfaceC863310Xn4LIZ = ((InterfaceC862900XmP) aCListenerS34S0200000_21.l1).LIZ()) != null) {
                interfaceC863310Xn4LIZ.LIZIZ(c870730Xz2LIZ, "chapter_all");
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS34S0200000_21.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.mod.pl.w.fun1.SearchVideoChapterPresenter$bindVideoChapters$2$1", "com_ss_android_ugc_aweme_base_module_player_widget_function_SearchVideoChapterPresenter$bindVideoChapters$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$30(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) {
        String simpleName;
        aCListenerS34S0200000_21.getClass();
        FollowFeedLayout followFeedLayout = (FollowFeedLayout) aCListenerS34S0200000_21.l0;
        C865600Xql c865600Xql = (C865600Xql) aCListenerS34S0200000_21.l1;
        C1176270gbe.LIZ(c865600Xql.l5(), c865600Xql.Q5, followFeedLayout);
        C878160YQh.LIZ.LIZ(((C865600Xql) aCListenerS34S0200000_21.l1).LJJJIL());
        ((C865600Xql) aCListenerS34S0200000_21.l1).i4();
        ((C865600Xql) aCListenerS34S0200000_21.l1).y5("click_container");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS34S0200000_21.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.vie.SearchAladdinKyAlbumViewHolder$initView$3", "com_ss_android_ugc_aweme_discover_mixfeed_viewholder_SearchAladdinKyAlbumViewHolder$initView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$31(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) {
        String simpleName;
        SearchChapterRepository repository;
        C870730Xz2 c870730Xz2LIZ;
        InterfaceC863310Xn4 interfaceC863310Xn4LIZ;
        aCListenerS34S0200000_21.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            SearchMixVideoViewHolder searchMixVideoViewHolder = (SearchMixVideoViewHolder) aCListenerS34S0200000_21.l0;
            searchMixVideoViewHolder.M6 = true;
            searchMixVideoViewHolder.i4();
            SearchChapterView searchChapterView = ((SearchMixVideoViewHolder) aCListenerS34S0200000_21.l0).E6;
            if (searchChapterView != null && (repository = searchChapterView.getRepository()) != null && (c870730Xz2LIZ = repository.LIZ()) != null && (interfaceC863310Xn4LIZ = ((InterfaceC862900XmP) aCListenerS34S0200000_21.l1).LIZ()) != null) {
                interfaceC863310Xn4LIZ.LIZIZ(c870730Xz2LIZ, "chapter_all");
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS34S0200000_21.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.vie.SearchMixVideoViewHolder$bindVideoChapters$2$1", "com_ss_android_ugc_aweme_discover_mixfeed_viewholder_SearchMixVideoViewHolder$bindVideoChapters$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$33(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) {
        String str;
        String str2;
        Map<String, String> map;
        C875380YFp c875380YFp = (C875380YFp) aCListenerS34S0200000_21.l0;
        ItemMobParam itemMobParam = c875380YFp.c;
        Intrinsics.checkNotNull(itemMobParam);
        SearchResultClickMobEvent searchResultClickMobEventLIZIZ = C862750XmA.LIZIZ(itemMobParam);
        C8398039t c8398039t = InterfaceC1992507kW.LIZ;
        searchResultClickMobEventLIZIZ.LJ("token_type", "activity", c8398039t);
        ItemMobParam itemMobParam2 = c875380YFp.c;
        String simpleName = null;
        if (itemMobParam2 != null) {
            str = itemMobParam2.LJJIJ;
        } else {
            str = null;
        }
        searchResultClickMobEventLIZIZ.LJ("search_result_id", str, c8398039t);
        searchResultClickMobEventLIZIZ.LJ("is_aladdin", ProfileManager.VERSION, c8398039t);
        searchResultClickMobEventLIZIZ.LJ("token_type", "activity", c8398039t);
        LiveReservationUser liveReservationUser = c875380YFp.a;
        if (liveReservationUser != null && Long.valueOf(liveReservationUser.roomId) != null) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        searchResultClickMobEventLIZIZ.LJ("is_live", str2, c8398039t);
        searchResultClickMobEventLIZIZ.LJ("aladdin_button_type", "click_order", c8398039t);
        ItemMobParam itemMobParam3 = c875380YFp.c;
        if (itemMobParam3 != null) {
            map = itemMobParam3.LJJJIL;
        } else {
            map = null;
        }
        searchResultClickMobEventLIZIZ.appendExtraParams(map);
        searchResultClickMobEventLIZIZ.post();
        C2343831GiA c2343831GiA = (C2343831GiA) ((C875380YFp) aCListenerS34S0200000_21.l0).e.getValue();
        String reserveId = ((LiveReservationUser) aCListenerS34S0200000_21.l1).getReserveId();
        if (reserveId == null) {
            reserveId = "";
        }
        final C875380YFp c875380YFp2 = (C875380YFp) aCListenerS34S0200000_21.l0;
        final LiveReservationUser liveReservationUser2 = (LiveReservationUser) aCListenerS34S0200000_21.l1;
        c2343831GiA.LIZLLL(reserveId, 10006, new InterfaceC2348791GqA() { // from class: X.0YFo
            @Override // X.InterfaceC2348791GqA
            public final void onSuccess() {
                liveReservationUser2.setReserve(true);
                DmtToast.makeNeutralToast(c875380YFp2.itemView.getContext(), c875380YFp2.itemView.getContext().getString(R.string.__res_0x7f117911)).show();
                c875380YFp2.h2(liveReservationUser2);
            }

            @Override // X.InterfaceC2348791GqA
            public final void onError(String errorMsg) {
                Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                DmtToast.makeNeutralToast(c875380YFp2.itemView.getContext(), errorMsg).show();
            }
        });
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS34S0200000_21.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.vie.liv433.LiveReservationItemViewHolder$setReservationStatus$1", "com_ss_android_ugc_aweme_discover_mixfeed_viewholder_livereservation_LiveReservationItemViewHolder$setReservationStatus$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$35(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) {
        boolean z;
        C872770Y5o c872770Y5o;
        ItemMobParam itemMobParamLIZJ;
        String str;
        View view2;
        String string;
        String string2;
        C866430Xs6 c866430Xs6 = (C866430Xs6) aCListenerS34S0200000_21.l0;
        Aweme aweme = (Aweme) aCListenerS34S0200000_21.l1;
        c866430Xs6.getClass();
        if (aweme != null && !aweme.getSearchRecalled()) {
            z = true;
        } else {
            z = false;
        }
        String simpleName = null;
        if (z) {
            FeedRecallHelper feedRecallHelper = FeedRecallHelper.LIZ;
            String aid = aweme.getAid();
            feedRecallHelper.getClass();
            if (!FeedRecallHelper.LIZIZ(aid) && (c872770Y5o = c866430Xs6.p) != null) {
                SearchCardStaggerModel searchCardStaggerModel = c866430Xs6.i;
                if (searchCardStaggerModel != null) {
                    itemMobParamLIZJ = searchCardStaggerModel.LIZJ();
                } else {
                    itemMobParamLIZJ = null;
                }
                C0YR2.LIZJ = itemMobParamLIZJ;
                SearchCardStaggerModel searchCardStaggerModel2 = c866430Xs6.i;
                if (searchCardStaggerModel2 == null || (str = searchCardStaggerModel2.H1) == null) {
                    str = "";
                }
                c872770Y5o.LJI(System.currentTimeMillis() - 0, str);
                if (!SearchDiggAccessibilityFixSettings.LIZ() && (view2 = c866430Xs6.o) != null && c866430Xs6.getView().getContext() != null) {
                    if (c872770Y5o.LJIILIIL) {
                        Context context = c866430Xs6.getView().getContext();
                        if (context != null) {
                            string2 = context.getString(R.string.__res_0x7f1130e2);
                        } else {
                            string2 = null;
                        }
                        view2.setContentDescription(string2);
                    } else {
                        Context context2 = c866430Xs6.getView().getContext();
                        if (context2 != null) {
                            string = context2.getString(R.string.__res_0x7f1130e3);
                        } else {
                            string = null;
                        }
                        view2.setContentDescription(string);
                    }
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS34S0200000_21.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.vie.q.pre.SearchCardDiggPresenter$bindDiggHelper$1$1", "com_ss_android_ugc_aweme_discover_mixfeed_viewholder_quick_presenter_SearchCardDiggPresenter$bindDiggHelper$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$36(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) throws JSONException {
        String simpleName;
        if (((SearchFragment) aCListenerS34S0200000_21.l0).isViewValid() && (((DmtStatusView) aCListenerS34S0200000_21.l1).isShowingError() || ((DmtStatusView) aCListenerS34S0200000_21.l1).isShowingError2() || ((DmtStatusView) aCListenerS34S0200000_21.l1).isShowingError3() || ((DmtStatusView) aCListenerS34S0200000_21.l1).isShowingEmpty())) {
            SearchFragment searchFragment = (SearchFragment) aCListenerS34S0200000_21.l0;
            searchFragment.V = true;
            searchFragment.sW(false, false);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS34S0200000_21.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.SearchFragment$findViews$1$1", "com_ss_android_ugc_aweme_discover_ui_SearchFragment$findViews$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$37(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) throws JSONException {
        String simpleName;
        if (((SearchFeedBusinessFragment) aCListenerS34S0200000_21.l0).isViewValid() && (((DmtStatusView) aCListenerS34S0200000_21.l1).isShowingError() || ((DmtStatusView) aCListenerS34S0200000_21.l1).isShowingError2() || ((DmtStatusView) aCListenerS34S0200000_21.l1).isShowingError3() || ((DmtStatusView) aCListenerS34S0200000_21.l1).isShowingEmpty())) {
            SearchFeedBusinessFragment searchFeedBusinessFragment = (SearchFeedBusinessFragment) aCListenerS34S0200000_21.l0;
            searchFeedBusinessFragment.Q = true;
            searchFeedBusinessFragment.fW(false, false);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS34S0200000_21.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.SearchFeedBusinessFragment$findViews$1$1", "com_ss_android_ugc_aweme_discover_ui_feedcontainer_SearchFeedBusinessFragment$findViews$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$39(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) {
        String simpleName;
        SearchLiveUserMob searchLiveUserMob;
        String schema;
        ProductInfo productInfo = (ProductInfo) aCListenerS34S0200000_21.l0;
        if (productInfo != null && (schema = productInfo.getSchema()) != null) {
            SmartRouter.buildRoute(((C0YHZ) aCListenerS34S0200000_21.l1).itemView.getContext(), schema).open();
        }
        C0YHY c0yhy = ((C0YHZ) aCListenerS34S0200000_21.l1).i;
        if (c0yhy != null && (searchLiveUserMob = c0yhy.LIZ) != null) {
            searchLiveUserMob.LIZJ("click_goods").post();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS34S0200000_21.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.l.us.reserve.LiveForcastProductViewHolder$bind$1", "com_ss_android_ugc_aweme_discover_ui_live_user_reserve_LiveForcastProductViewHolder$bind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$40(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) {
        String simpleName;
        String schema;
        SearchLiveUserMob searchLiveUserMob = ((SearchLiveForcastHolder) aCListenerS34S0200000_21.l0).LJIIIIZZ;
        if (searchLiveUserMob != null) {
            searchLiveUserMob.LIZJ("click_live_info").post();
        }
        LiveForcastInfo liveForcastInfo = ((SearchLiveUserStruct) aCListenerS34S0200000_21.l1).getLiveForcastInfo();
        if (liveForcastInfo != null && (schema = liveForcastInfo.getSchema()) != null) {
            SmartRouter.buildRoute(((SearchLiveForcastHolder) aCListenerS34S0200000_21.l0).LIZ.getContext(), schema).open();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS34S0200000_21.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.l.us.reserve.SearchLiveForcastHolder$bindForcastInfo$1", "com_ss_android_ugc_aweme_discover_ui_live_user_reserve_SearchLiveForcastHolder$bindForcastInfo$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$41(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) {
        String simpleName;
        String schema;
        DCDVideoExtra dcdVideoExtra = ((Aweme) aCListenerS34S0200000_21.l0).getDcdVideoExtra();
        if (dcdVideoExtra != null && (schema = dcdVideoExtra.getSchema()) != null) {
            C0YA3 c0ya3 = (C0YA3) aCListenerS34S0200000_21.l1;
            ExtraParams.Builder builder = new ExtraParams.Builder();
            builder.enterFrom("general_search");
            builder.position("microapp");
            builder.scene(Scene.GLOBAL_SEARCH);
            ExtraParams extraParamsBuild = builder.build();
            IMiniAppService service = MiniAppServiceProxy.inst().getService();
            if (service != null) {
                Context context = c0ya3.LIZ.getContext();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("sslocal://microapp?app_id=tt3ed7486aa1fd80c3&start_page=");
                sb.append(Uri.encode(schema));
                service.openMiniApp(context, StringBuilderCache.release(sb), extraParamsBuild);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS34S0200000_21.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ada.CarVideoViewHolder$Specification$bind$1", "com_ss_android_ugc_aweme_feed_adapter_CarVideoViewHolder$Specification$bind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$42(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) {
        Aweme aweme;
        ListenAwemeFragmentVM listenAwemeFragmentVMU = ((C1348220l4z) aCListenerS34S0200000_21.l0).U();
        String simpleName = null;
        if (listenAwemeFragmentVMU != null) {
            TrackerAttributionWrapper.mobClickHelperOnEventV3("listen_video_view_music_click", C20139813kP.LJIIIZ(listenAwemeFragmentVMU, null).builder(), "com.ss.android.ugc.aweme.listen.v2.mob.MobKt", "com.ss.android.ugc.aweme.listen.v2.mob.MobKt", "listenMusicDetailEntranceClickEvent", "(Lcom/ss/android/ugc/aweme/listen/v2/viewmodel/ListenAwemeFragmentVM;)V", ProfileManager.VERSION);
        }
        C1348220l4z c1348220l4z = (C1348220l4z) aCListenerS34S0200000_21.l0;
        C20140813kZ c20140813kZ = (C20140813kZ) aCListenerS34S0200000_21.l1;
        if (c20140813kZ != null) {
            aweme = c20140813kZ.getAweme();
        } else {
            aweme = null;
        }
        c1348220l4z.d0(aweme);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS34S0200000_21.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lis1.v2.pre.act1.ListenAwemeShootPresenter$onBind$2", "com_ss_android_ugc_aweme_listen_v2_presenter_action_ListenAwemeShootPresenter$onBind$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$43(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) {
        String simpleName = null;
        if (!NoDoubleClickUtils.LIZ((View) aCListenerS34S0200000_21.l0, 800L)) {
            Context context = ((View) aCListenerS34S0200000_21.l0).getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            if (!NetworkUtils.isNetworkAvailable(context)) {
                DmtToast.makeNeutralToast(((View) aCListenerS34S0200000_21.l0).getContext(), R.string.network_unavailable).show();
            } else {
                final AiOriginalCollectPresenter aiOriginalCollectPresenter = (AiOriginalCollectPresenter) aCListenerS34S0200000_21.l1;
                aiOriginalCollectPresenter.getClass();
                Aweme aweme = aiOriginalCollectPresenter.g;
                if (aweme == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                    aweme = null;
                }
                C0ZHL c0zhl = aiOriginalCollectPresenter.i;
                if (c0zhl == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("moduleContext");
                    c0zhl = null;
                }
                C1190750gz0.LIZIZ("click_favorite_video", aweme, c0zhl.LIZ, new AccountProxyService.OnLoginCallback() { // from class: X.0eFR
                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                        AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                    }

                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final void onResultOK() {
                        String str;
                        AiOriginalCollectPresenter aiOriginalCollectPresenter2 = aiOriginalCollectPresenter;
                        CollectActionPresenter collectActionPresenter = aiOriginalCollectPresenter2.c;
                        Aweme aweme2 = aiOriginalCollectPresenter2.g;
                        LinearLayout linearLayout = null;
                        if (aweme2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                            aweme2 = null;
                        }
                        collectActionPresenter.aweme = aweme2;
                        Aweme aweme3 = aiOriginalCollectPresenter2.g;
                        if (aweme3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                            aweme3 = null;
                        }
                        int i = !aweme3.isCollected() ? 1 : 0;
                        CollectActionPresenter collectActionPresenter2 = aiOriginalCollectPresenter2.c;
                        Object[] objArr = new Object[4];
                        objArr[0] = 2;
                        Aweme aweme4 = aiOriginalCollectPresenter2.g;
                        if (aweme4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                            aweme4 = null;
                        }
                        objArr[1] = aweme4.getAid();
                        objArr[2] = Integer.valueOf(i);
                        C1085630eFS c1085630eFS = new C1085630eFS();
                        c1085630eFS.LIZIZ = true;
                        objArr[3] = c1085630eFS;
                        collectActionPresenter2.sendRequest(objArr);
                        if (i != 0) {
                            str = "favourite_video";
                        } else {
                            str = "cancel_favourite_video";
                        }
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        INearbyVideoMobHelper iNearbyVideoMobHelperLJIJJLI = C2401111IsM.LIZIZ.LJIJJLI();
                        Aweme aweme5 = aiOriginalCollectPresenter2.g;
                        if (aweme5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                            aweme5 = null;
                        }
                        iNearbyVideoMobHelperLJIJJLI.LIZIZ(aweme5, "ai_original_page", str, new ALambdaS941S0100000_4(eventMapBuilderNewBuilder, 85));
                        eventMapBuilderNewBuilder.appendParam("page_name", "ai_chat_original_page");
                        Aweme aweme6 = aiOriginalCollectPresenter2.g;
                        if (aweme6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                            aweme6 = null;
                        }
                        eventMapBuilderNewBuilder.appendParam("log_pb", aweme6.logPb);
                        eventMapBuilderNewBuilder.appendParam("enter_from", aiOriginalCollectPresenter2.a);
                        Aweme aweme7 = aiOriginalCollectPresenter2.g;
                        if (aweme7 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                            aweme7 = null;
                        }
                        eventMapBuilderNewBuilder.appendParam("group_id", aweme7.getAid());
                        Aweme aweme8 = aiOriginalCollectPresenter2.g;
                        if (aweme8 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                            aweme8 = null;
                        }
                        eventMapBuilderNewBuilder.appendParam("author_id", aweme8.getAuthorUid());
                        Aweme aweme9 = aiOriginalCollectPresenter2.g;
                        if (aweme9 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                            aweme9 = null;
                        }
                        eventMapBuilderNewBuilder.appendParam("aweme_type", aweme9.getAwemeType());
                        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                        LinearLayout linearLayout2 = aiOriginalCollectPresenter2.d;
                        if (linearLayout2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("collectContainer");
                        } else {
                            linearLayout = linearLayout2;
                        }
                        EventTrackingUtils.mergeBtmReportParams(mapBuilder, "a1128.b876950", linearLayout);
                        TrackerAttributionWrapper.LJFF(str, eventMapBuilderNewBuilder.builder(), new ArrayList(), "com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.content.presenter.AiOriginalCollectPresenter", "com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.content.presenter.AiOriginalCollectPresenter", "mobCollect", "(Z)V");
                    }
                });
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS34S0200000_21.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.bi.con4.pre.AiOriginalCollectPresenter$onInit$lambda$1$$inlined$setDebounceAndNetCheckClickListener$default$1", "com_ss_android_ugc_aweme_search_ai_specificbiz_bizmodule_content_presenter_AiOriginalCollectPresenter$onInit$lambda$1$$inlined$setDebounceAndNetCheckClickListener$default$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$48(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) throws JSONException {
        MixItemInteractListener mixItemInteractListenerLJIJJLI;
        User author;
        aCListenerS34S0200000_21.getClass();
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick(view) && (mixItemInteractListenerLJIJJLI = ((SearchCardParams) aCListenerS34S0200000_21.l0).a.LJIJJLI()) != null) {
            View viewRootView = ((C863830Xnu) aCListenerS34S0200000_21.l1).getQContext().getUiManager().rootView();
            Aweme aweme = ((SearchCardParams) aCListenerS34S0200000_21.l0).f8617m;
            if (aweme != null) {
                author = aweme.getAuthor();
            } else {
                author = null;
            }
            mixItemInteractListenerLJIJJLI.LIZ(viewRootView, aweme, author, null);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS34S0200000_21.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.mod.he.HeaderAvatarPresenter$bindListeners$1$1", "com_ss_android_ugc_aweme_base_module_header_HeaderAvatarPresenter$bindListeners$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$49(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) throws JSONException {
        MixItemInteractListener mixItemInteractListenerLJIJJLI;
        User author;
        aCListenerS34S0200000_21.getClass();
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick(view) && (mixItemInteractListenerLJIJJLI = ((SearchCardParams) aCListenerS34S0200000_21.l0).a.LJIJJLI()) != null) {
            View viewRootView = ((C863830Xnu) aCListenerS34S0200000_21.l1).getQContext().getUiManager().rootView();
            Aweme aweme = ((SearchCardParams) aCListenerS34S0200000_21.l0).f8617m;
            if (aweme != null) {
                author = aweme.getAuthor();
            } else {
                author = null;
            }
            mixItemInteractListenerLJIJJLI.LIZ(viewRootView, aweme, author, null);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS34S0200000_21.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.mod.he.HeaderAvatarPresenter$bindListeners$2$1", "com_ss_android_ugc_aweme_base_module_header_HeaderAvatarPresenter$bindListeners$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$6(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) {
        DcmInfo dcmInfo;
        User user;
        aCListenerS34S0200000_21.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C861730XkW c861730XkW = (C861730XkW) aCListenerS34S0200000_21.l1;
        EventTrackingUtils.mergeBtmReportParams(linkedHashMap, SearchBtmProvider.INSTANCE.getCardExposedCommentAvatarBtm(c861730XkW.getAweme()), c861730XkW.getView());
        Aweme aweme = c861730XkW.getAweme();
        String simpleName = null;
        if (aweme != null) {
            dcmInfo = aweme.getDcmInfo();
        } else {
            dcmInfo = null;
        }
        EventTrackingUtils.mergeSearchParamsFromDcm(linkedHashMap, dcmInfo, Boolean.TRUE);
        MixItemInteractListener mixItemInteractListenerLJIJJLI = ((SearchCardParams) aCListenerS34S0200000_21.l0).a.LJIJJLI();
        if (mixItemInteractListenerLJIJJLI != null) {
            Aweme aweme2 = ((C861730XkW) aCListenerS34S0200000_21.l1).getAweme();
            Comment comment = ((C861730XkW) aCListenerS34S0200000_21.l1).o;
            if (comment != null) {
                user = comment.getUser();
            } else {
                user = null;
            }
            mixItemInteractListenerLJIJJLI.LJJIJIIJI(aweme2, user, ((C861730XkW) aCListenerS34S0200000_21.l1).o, linkedHashMap);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS34S0200000_21.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.mod.sin35.SingleCommentHeaderContentPresenter$bindListeners$1$1", "com_ss_android_ugc_aweme_base_module_singlecomment_SingleCommentHeaderContentPresenter$bindListeners$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$7(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) {
        Aweme awemeLJJI;
        AwemeRawAd awemeRawAdLIZIZ;
        Object obj;
        IRoom liveRoom;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS34S0200000_21.l0)) {
            ((NearbyC2LiveCommonPresenter) aCListenerS34S0200000_21.l1).LJIJJ();
            Aweme awemeLJJI2 = ((NearbyC2LiveCommonPresenter) aCListenerS34S0200000_21.l1).LJJI();
            if (awemeLJJI2 != null && awemeLJJI2.isAd() && (awemeLJJI = ((NearbyC2LiveCommonPresenter) aCListenerS34S0200000_21.l1).LJJI()) != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLJJI)) != null) {
                ISendTrackService.LIZ.getClass();
                C930390aD4.LIZ().LIZ("click", awemeRawAdLIZIZ.getClickTrackUrlList(), awemeRawAdLIZIZ.getCreativeId(), awemeRawAdLIZIZ.getLogExtra());
                C19818112Zc c19818112ZcOnAdEventWithRefer = AdLogService.LJI().onAdEventWithRefer("draw_ad", "realtime_click", AwemeRawAdExtensions.LIZIZ(((NearbyC2LiveCommonPresenter) aCListenerS34S0200000_21.l1).LJJI()), "cover");
                Aweme awemeLJJI3 = ((NearbyC2LiveCommonPresenter) aCListenerS34S0200000_21.l1).LJJI();
                Object objValueOf = "";
                if (awemeLJJI3 == null || (obj = awemeLJJI3.authorUserId) == null) {
                    obj = "";
                }
                c19818112ZcOnAdEventWithRefer.LIZJ(obj, "anchor_id");
                Aweme awemeLJJI4 = ((NearbyC2LiveCommonPresenter) aCListenerS34S0200000_21.l1).LJJI();
                if (awemeLJJI4 != null && (liveRoom = awemeLJJI4.getLiveRoom()) != null) {
                    objValueOf = Long.valueOf(liveRoom.getId());
                }
                c19818112ZcOnAdEventWithRefer.LIZJ(objValueOf, "room_id");
                c19818112ZcOnAdEventWithRefer.LJIIIZ();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS34S0200000_21.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.c2.f.pre.NearbyC2LiveCommonPresenter$initView$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_bizmodule_c2feed_feed_presenter_NearbyC2LiveCommonPresenter$initView$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$8(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) {
        Aweme awemeLJJI;
        AwemeRawAd awemeRawAdLIZIZ;
        Object obj;
        IRoom liveRoom;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS34S0200000_21.l0)) {
            ((NearbyC2LiveCommonPresenter) aCListenerS34S0200000_21.l1).LJIJJ();
            Aweme awemeLJJI2 = ((NearbyC2LiveCommonPresenter) aCListenerS34S0200000_21.l1).LJJI();
            if (awemeLJJI2 != null && awemeLJJI2.isAd() && (awemeLJJI = ((NearbyC2LiveCommonPresenter) aCListenerS34S0200000_21.l1).LJJI()) != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLJJI)) != null) {
                ISendTrackService.LIZ.getClass();
                C930390aD4.LIZ().LIZ("click", awemeRawAdLIZIZ.getClickTrackUrlList(), awemeRawAdLIZIZ.getCreativeId(), awemeRawAdLIZIZ.getLogExtra());
                C19818112Zc c19818112ZcOnAdEventWithRefer = AdLogService.LJI().onAdEventWithRefer("draw_ad", "realtime_click", AwemeRawAdExtensions.LIZIZ(((NearbyC2LiveCommonPresenter) aCListenerS34S0200000_21.l1).LJJI()), MiPushMessage.KEY_TITLE);
                Aweme awemeLJJI3 = ((NearbyC2LiveCommonPresenter) aCListenerS34S0200000_21.l1).LJJI();
                Object objValueOf = "";
                if (awemeLJJI3 == null || (obj = awemeLJJI3.authorUserId) == null) {
                    obj = "";
                }
                c19818112ZcOnAdEventWithRefer.LIZJ(obj, "anchor_id");
                Aweme awemeLJJI4 = ((NearbyC2LiveCommonPresenter) aCListenerS34S0200000_21.l1).LJJI();
                if (awemeLJJI4 != null && (liveRoom = awemeLJJI4.getLiveRoom()) != null) {
                    objValueOf = Long.valueOf(liveRoom.getId());
                }
                c19818112ZcOnAdEventWithRefer.LIZJ(objValueOf, "room_id");
                c19818112ZcOnAdEventWithRefer.LJIIIZ();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS34S0200000_21.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.c2.f.pre.NearbyC2LiveCommonPresenter$initView$$inlined$setDebounceClickListener$2", "com_ss_android_ugc_aweme_bizmodule_c2feed_feed_presenter_NearbyC2LiveCommonPresenter$initView$$inlined$setDebounceClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$9(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) {
        InterfaceC873680Y9b interfaceC873680Y9b;
        Boolean boolValueOf;
        Function0<Unit> function0;
        InterfaceC862900XmP interfaceC862900XmP;
        IPlayerManager iPlayerManager;
        aCListenerS34S0200000_21.getClass();
        String simpleName = null;
        if (h.LIZ()) {
            C870730Xz2 c870730Xz2 = ((C870710Xz0) aCListenerS34S0200000_21.l0).c;
            if (c870730Xz2 != null && (iPlayerManager = c870730Xz2.LJ) != null && iPlayerManager.isPlaying()) {
                ((C870710Xz0) aCListenerS34S0200000_21.l0).h2();
            } else {
                C870730Xz2 c870730Xz22 = ((C870710Xz0) aCListenerS34S0200000_21.l0).c;
                if (c870730Xz22 != null && (interfaceC873680Y9b = c870730Xz22.LIZIZ) != null) {
                    interfaceC873680Y9b.LJJLIIIJLJLI();
                }
                View view2 = (View) aCListenerS34S0200000_21.l1;
                final C870710Xz0 c870710Xz0 = (C870710Xz0) aCListenerS34S0200000_21.l0;
                TimonTransmit.android_view_View_post(view2, new Runnable() { // from class: X.0Xn8
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        c870710Xz0.h2();
                    }
                });
            }
            C870730Xz2 c870730Xz23 = ((C870710Xz0) aCListenerS34S0200000_21.l0).c;
            if (c870730Xz23 != null && (interfaceC862900XmP = c870730Xz23.LJIIIIZZ) != null) {
                boolValueOf = Boolean.valueOf(interfaceC862900XmP.LIZJ());
            } else {
                boolValueOf = null;
            }
            if (C0G0D.LIZLLL(boolValueOf) && (function0 = ((C870710Xz0) aCListenerS34S0200000_21.l0).e) != null) {
                function0.invoke();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS34S0200000_21.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cha3.SearchChapterAdapter$SearchChapterViewHolder$1", "com_ss_android_ugc_aweme_chapter_SearchChapterAdapter$SearchChapterViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$13(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) throws JSONException {
        String doubleColumnButtonRefer;
        String doubleColumnButtonRefer2;
        long jLongValue;
        SearchAdStaggerButtonDelegate searchAdStaggerButtonDelegate = (SearchAdStaggerButtonDelegate) aCListenerS34S0200000_21.l0;
        Aweme aweme = (Aweme) aCListenerS34S0200000_21.l1;
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        searchAdStaggerButtonDelegate.getClass();
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ != null) {
            EventBusWrapper.post(new C870250XyG("click_convert_area"));
            if (awemeRawAdLIZIZ.getAdStyleType() == 11) {
                C879300YUr.LIZIZ.LJIIZILJ(context, aweme);
                C875460YFx.LIZ(awemeRawAdLIZIZ);
            } else if (C193I.LJII(awemeRawAdLIZIZ)) {
                JSONObject jSONObject = new JSONObject();
                String creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr();
                if (creativeIdStr != null) {
                    C21403418ij.LIZJ(creativeIdStr, jSONObject);
                }
                InterfaceC19773912Ic downloadDepend = AppDownloadServiceDelegate.LJIIL().getDownloadDepend();
                AdEventData adEventData = awemeRawAdLIZIZ.getAdEventData();
                if (adEventData == null || (doubleColumnButtonRefer2 = adEventData.getDoubleColumnButtonRefer()) == null) {
                    doubleColumnButtonRefer2 = "bt_structure_button";
                }
                AdDownloadEventConfig adDownloadEventConfigLJIILJJIL = downloadDepend.LJIILJJIL("result_ad", doubleColumnButtonRefer2, jSONObject, awemeRawAdLIZIZ);
                ITTDownloader iTTDownloaderLJIIJ = AppDownloadServiceDelegate.LJIIL().LJIIJ();
                String downloadUrl = awemeRawAdLIZIZ.getDownloadUrl();
                Long creativeId = awemeRawAdLIZIZ.getCreativeId();
                if (creativeId != null) {
                    jLongValue = creativeId.longValue();
                } else {
                    jLongValue = 0;
                }
                iTTDownloaderLJIIJ.action(downloadUrl, jLongValue, 2, adDownloadEventConfigLJIILJJIL, AppDownloadServiceDelegate.LJIIL().getDownloadDepend().LJIIZILJ(awemeRawAdLIZIZ), AppDownloadServiceDelegate.LJIIL().getDownloadDepend().createDownloadModel(context, awemeRawAdLIZIZ));
            } else {
                String creativeIdStr2 = awemeRawAdLIZIZ.getCreativeIdStr();
                AdEventData adEventData2 = awemeRawAdLIZIZ.getAdEventData();
                if (adEventData2 == null || (doubleColumnButtonRefer = adEventData2.getDoubleColumnButtonRefer()) == null) {
                    doubleColumnButtonRefer = "button";
                }
                C0YUT.LIZ(creativeIdStr2, doubleColumnButtonRefer, awemeRawAdLIZIZ.getLogExtra());
                C875460YFx.LIZ(awemeRawAdLIZIZ);
                SearchAlbumParams searchAlbumParams = awemeRawAdLIZIZ.searchAlbumParams;
                if (searchAlbumParams != null && searchAlbumParams.getSearchAlbumLandingStyle() == 1 && !CommonAdDataBaseUtils.LJJLIIIIJ(aweme)) {
                    Function0<Unit> function0 = searchAdStaggerButtonDelegate.LJFF;
                    if (function0 != null) {
                        function0.invoke();
                    }
                } else {
                    ICommercialFlowFeedDepend.DefaultImpls.executeSearchFormTask$default(C879300YUr.LIZIZ, context, aweme, "button", null, 8, null);
                }
            }
            C1678590tfq.LIZIZ(aweme, "click");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS34S0200000_21.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.sea.SearchAdStaggerButtonDelegate$bindButtonClickListener$1", "com_ss_android_ugc_aweme_commercialize_search_SearchAdStaggerButtonDelegate$bindButtonClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$14(Y.ACListenerS34S0200000_21 r12, android.view.View r13) {
        /*
            Method dump skipped, instructions count: 367
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS34S0200000_21.LIZ$14(Y.ACListenerS34S0200000_21, android.view.View):void");
    }

    public static void LIZ$15(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) {
        String str;
        String uid;
        String str2;
        String uid2;
        String secUid;
        User user;
        User user2;
        C872690Y5g c872690Y5g = (C872690Y5g) aCListenerS34S0200000_21.l0;
        MixStruct mixStruct = c872690Y5g.l;
        String simpleName = null;
        if (mixStruct != null) {
            View view2 = (View) aCListenerS34S0200000_21.l1;
            SearchResultClickMobEvent searchResultClickMobEventLIZIZ = C862750XmA.LIZIZ(c872690Y5g.LJJJIL());
            searchResultClickMobEventLIZIZ.LJZ(C0Y95.LIZ(c872690Y5g.f2500m));
            searchResultClickMobEventLIZIZ.LJLLJ("compilation");
            MixStruct mixStruct2 = c872690Y5g.l;
            if (mixStruct2 != null) {
                str = mixStruct2.mixId;
            } else {
                str = null;
            }
            searchResultClickMobEventLIZIZ.LJLLILLLL(str);
            searchResultClickMobEventLIZIZ.LJJIJIIJI(c872690Y5g.LJJJIL().LJII);
            searchResultClickMobEventLIZIZ.LJJLIIIJ(c872690Y5g.LJJJIL().LJIILJJIL);
            searchResultClickMobEventLIZIZ.LJJLIIIJL(c872690Y5g.LJJJIL().LJIILLIIL);
            searchResultClickMobEventLIZIZ.LJJLL(c872690Y5g.LJJJIL().LJIIL);
            searchResultClickMobEventLIZIZ.LJJZ(c872690Y5g.LJJJIL().LJFF);
            SearchUser searchUser = c872690Y5g.f2500m;
            if (searchUser != null && (user2 = searchUser.getUser()) != null) {
                uid = user2.getUid();
            } else {
                uid = null;
            }
            searchResultClickMobEventLIZIZ.LJLI(uid);
            searchResultClickMobEventLIZIZ.LJJLIIJ(Integer.valueOf(c872690Y5g.getAdapterPosition()));
            MixStruct mixStruct3 = c872690Y5g.l;
            if (mixStruct3 != null) {
                str2 = mixStruct3.mixName;
            } else {
                str2 = null;
            }
            searchResultClickMobEventLIZIZ.LJLJLJ(str2);
            searchResultClickMobEventLIZIZ.LJLLI(ProfileManager.VERSION);
            searchResultClickMobEventLIZIZ.LJJI("aladdin_button_type", "click_compilation");
            searchResultClickMobEventLIZIZ.post();
            String strLIZLLL = C1176270gbe.LIZLLL();
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(view2.getContext(), "aweme://mix/detail");
            smartRouteBuildRoute.withParam("mix_id", mixStruct.mixId);
            smartRouteBuildRoute.withParam("search_id", strLIZLLL);
            smartRouteBuildRoute.withParam("list_item_id", mixStruct.mixId);
            SearchUser searchUser2 = c872690Y5g.f2500m;
            if (searchUser2 != null && (user = searchUser2.getUser()) != null) {
                uid2 = user.getUid();
            } else {
                uid2 = null;
            }
            smartRouteBuildRoute.withParam("search_result_id", uid2);
            smartRouteBuildRoute.withParam("event_type", "general_search");
            smartRouteBuildRoute.withParam("enter_method", "general_search_aladdin");
            User user3 = mixStruct.author;
            if (user3 != null) {
                secUid = user3.getSecUid();
            } else {
                secUid = null;
            }
            smartRouteBuildRoute.withParam("sec_uid", secUid);
            smartRouteBuildRoute.open();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS34S0200000_21.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ala.CollectionCardViewHolder$1", "com_ss_android_ugc_aweme_discover_alading_CollectionCardViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$16(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) {
        String simpleName;
        if (!com.ss.android.common.util.NetworkUtils.isNetworkAvailable(((View) aCListenerS34S0200000_21.l0).getContext())) {
            DmtToast.makeNegativeToast(((View) aCListenerS34S0200000_21.l0).getContext(), R.string.network_unavailable).show();
        } else {
            if (((C878550YRu) aCListenerS34S0200000_21.l1).g != null) {
                IMusicAbilityService iMusicAbilityServiceLJ = MusicAbilityServiceImpl.LJ();
                Music music = ((C878550YRu) aCListenerS34S0200000_21.l1).g;
                Intrinsics.checkNotNull(music);
                if (iMusicAbilityServiceLJ.LIZ(music.convertToMusicModel(), ((View) aCListenerS34S0200000_21.l0).getContext(), true)) {
                    ClickSearchMusicMobEvent clickSearchMusicMobEvent = new ClickSearchMusicMobEvent();
                    Music music2 = ((C878550YRu) aCListenerS34S0200000_21.l1).g;
                    Intrinsics.checkNotNull(music2);
                    clickSearchMusicMobEvent.LJJIL(music2.getMid());
                    clickSearchMusicMobEvent.LJJI("client_order", Integer.toString(((C878550YRu) aCListenerS34S0200000_21.l1).getAdapterPosition() + 1));
                    clickSearchMusicMobEvent.post();
                } else {
                    EnterMusicDetailFailedMobEvent enterMusicDetailFailedMobEvent = new EnterMusicDetailFailedMobEvent();
                    enterMusicDetailFailedMobEvent.LJJIJIL("");
                    enterMusicDetailFailedMobEvent.LJJIFFI("");
                    Music music3 = ((C878550YRu) aCListenerS34S0200000_21.l1).g;
                    Intrinsics.checkNotNull(music3);
                    enterMusicDetailFailedMobEvent.LJJIL(music3.getMid());
                    enterMusicDetailFailedMobEvent.LJJIJIIJI("");
                    enterMusicDetailFailedMobEvent.post();
                }
            }
            Music music4 = ((C878550YRu) aCListenerS34S0200000_21.l1).g;
            if (music4 != null) {
                View view2 = (View) aCListenerS34S0200000_21.l0;
                C2249061Cth.LIZLLL();
                C2249061Cth c2249061Cth = C2249061Cth.LJFF;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("aweme://music/detail/");
                sb.append(music4.getMid());
                c2249061Cth.LJIIIZ(new C1B0H(StringBuilderCache.release(sb)).LIZJ());
                EnterMusicDetailEvent enterMusicDetailEvent = new EnterMusicDetailEvent();
                enterMusicDetailEvent.LJJL = music4.getMid();
                C0YSV.LIZJ(enterMusicDetailEvent, C1184410gom.LIZ(view2));
                String ownerId = music4.getOwnerId();
                Intrinsics.checkNotNull(view);
                C0YER.LIZ(view, ownerId);
            }
        }
        C878550YRu c878550YRu = (C878550YRu) aCListenerS34S0200000_21.l1;
        c878550YRu.a.LJFF(c878550YRu.getAdapterPosition(), ((C878550YRu) aCListenerS34S0200000_21.l1).g, "click_music");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS34S0200000_21.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ala.MusicCardViewHolder$3", "com_ss_android_ugc_aweme_discover_alading_MusicCardViewHolder$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$17(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) {
        String strLIZJ;
        String strLIZJ2;
        String strLJFF;
        String strLIZIZ;
        String aid;
        String strLJFF2;
        String strLJFF3;
        C1073510dvu c1073510dvuLJIIIZ;
        C1073510dvu c1073510dvuLJIIIZ2;
        C1073510dvu c1073510dvuLJIIIZ3;
        aCListenerS34S0200000_21.getClass();
        C1321460kNp.LIZJ = CollectionsKt__CollectionsJVMKt.listOf(((SearchHotSpotDiscussViewHolder) aCListenerS34S0200000_21.l0).n);
        String strLIZLLL = C1176270gbe.LIZLLL();
        HashMap<String, String> map = new HashMap<>();
        map.put("show_discuss_panel", "true");
        HotSpotParam hotSpotParam = new HotSpotParam();
        C887790YlS c887790YlS = ((SearchHotSpotDiscussViewHolder) aCListenerS34S0200000_21.l0).o;
        String simpleName = null;
        if (c887790YlS != null && (c1073510dvuLJIIIZ3 = c887790YlS.LJIIIZ()) != null) {
            strLIZJ = c1073510dvuLJIIIZ3.LIZJ();
        } else {
            strLIZJ = null;
        }
        hotSpotParam.setKeyword(strLIZJ);
        C887790YlS c887790YlS2 = ((SearchHotSpotDiscussViewHolder) aCListenerS34S0200000_21.l0).o;
        if (c887790YlS2 != null && (c1073510dvuLJIIIZ2 = c887790YlS2.LJIIIZ()) != null) {
            strLIZJ2 = c1073510dvuLJIIIZ2.LIZJ();
        } else {
            strLIZJ2 = null;
        }
        hotSpotParam.setRealSearchWord(strLIZJ2);
        hotSpotParam.setWordType(0);
        hotSpotParam.setEntryName("search_aladdin");
        hotSpotParam.setAd(false);
        hotSpotParam.setEnterFrom("general_search_aladdin");
        C887790YlS c887790YlS3 = ((SearchHotSpotDiscussViewHolder) aCListenerS34S0200000_21.l0).o;
        if (c887790YlS3 != null) {
            strLJFF = c887790YlS3.LJFF();
        } else {
            strLJFF = null;
        }
        hotSpotParam.setSearchResultId(strLJFF);
        C887790YlS c887790YlS4 = ((SearchHotSpotDiscussViewHolder) aCListenerS34S0200000_21.l0).o;
        if (c887790YlS4 != null && (c1073510dvuLJIIIZ = c887790YlS4.LJIIIZ()) != null) {
            strLIZIZ = c1073510dvuLJIIIZ.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        hotSpotParam.setSentenceId(strLIZIZ);
        hotSpotParam.setSearchId(strLIZLLL);
        hotSpotParam.setExtra(map);
        Context context = ((View) aCListenerS34S0200000_21.l1).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Intrinsics.checkNotNull(hotSpotParam);
        Aweme aweme = ((SearchHotSpotDiscussViewHolder) aCListenerS34S0200000_21.l0).n;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        SearchInternal.LJFF(context, hotSpotParam, aid);
        SearchResultClickMobEvent searchResultClickMobEventLIZIZ = C862750XmA.LIZIZ(((SearchHotSpotDiscussViewHolder) aCListenerS34S0200000_21.l0).LJJJIL());
        searchResultClickMobEventLIZIZ.LJZ("trending_topic");
        searchResultClickMobEventLIZIZ.LJLLJ("discussion");
        searchResultClickMobEventLIZIZ.LJLJLLL("normal_style");
        searchResultClickMobEventLIZIZ.LJJI("aladdin_button_type", "click_comment");
        C887790YlS c887790YlS5 = ((SearchHotSpotDiscussViewHolder) aCListenerS34S0200000_21.l0).o;
        if (c887790YlS5 != null) {
            strLJFF2 = c887790YlS5.LJFF();
        } else {
            strLJFF2 = null;
        }
        searchResultClickMobEventLIZIZ.LJLI(strLJFF2);
        searchResultClickMobEventLIZIZ.post();
        FeedEnterMobEvent feedEnterMobEvent = new FeedEnterMobEvent(((SearchHotSpotDiscussViewHolder) aCListenerS34S0200000_21.l0).LJJJIL());
        feedEnterMobEvent.LJJIJIIJI(((SearchHotSpotDiscussViewHolder) aCListenerS34S0200000_21.l0).LJJJIL().LJII);
        feedEnterMobEvent.LJJZ(((SearchHotSpotDiscussViewHolder) aCListenerS34S0200000_21.l0).LJJJIL().LJFF);
        feedEnterMobEvent.LJJLL(((SearchHotSpotDiscussViewHolder) aCListenerS34S0200000_21.l0).LJJJIL().LJIIL);
        C887790YlS c887790YlS6 = ((SearchHotSpotDiscussViewHolder) aCListenerS34S0200000_21.l0).o;
        if (c887790YlS6 != null) {
            strLJFF3 = c887790YlS6.LJFF();
        } else {
            strLJFF3 = null;
        }
        feedEnterMobEvent.LJLI(strLJFF3);
        feedEnterMobEvent.LJJLIIIJ(((SearchHotSpotDiscussViewHolder) aCListenerS34S0200000_21.l0).LJJJIL().LJIILJJIL);
        feedEnterMobEvent.LJJLIIIJL(((SearchHotSpotDiscussViewHolder) aCListenerS34S0200000_21.l0).LJJJIL().LJIILLIIL);
        feedEnterMobEvent.LJJLIIJ(Integer.valueOf(((SearchHotSpotDiscussViewHolder) aCListenerS34S0200000_21.l0).LJJJIL().LJIIZILJ));
        feedEnterMobEvent.LJZI(((SearchHotSpotDiscussViewHolder) aCListenerS34S0200000_21.l0).n);
        feedEnterMobEvent.post();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS34S0200000_21.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ala.vi.hot.hot_comment.SearchHotSpotDiscussViewHolder$1", "com_ss_android_ugc_aweme_discover_alading_video_hotspot_hot_comment_SearchHotSpotDiscussViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) throws JSONException {
        String simpleName;
        C861140XjZ c861140XjZ;
        QLiveData<C861570XkG> qLiveData;
        if (!NoDoubleClickUtils.LIZ((View) aCListenerS34S0200000_21.l0, 900L) && (c861140XjZ = (C861140XjZ) ((C0Y50) aCListenerS34S0200000_21.l1).getQContext().vmOfManager(C861140XjZ.class)) != null && (qLiveData = c861140XjZ.n) != null) {
            C861570XkG c861570XkG = new C861570XkG(null, 65535);
            c861570XkG.LIZ(SearchCardParams.EnterDetailMethod.VIDEO_AI_BOT_ABSTRACT_TAG);
            c861570XkG.LJIILIIL = 0;
            c861570XkG.LJII = true;
            C0Y51 c0y51 = ((C0Y50) aCListenerS34S0200000_21.l1).j;
            if (c0y51 != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("button_type", "click_ai_abstract_icon");
                jSONObject.put("enter_from", c0y51.LIZJ);
                jSONObject.put("impr_id", c0y51.LJFF);
                jSONObject.put("log_pb", c0y51.LJI);
                jSONObject.put("rank", c0y51.LJII);
                jSONObject.put("search_id", c0y51.LJIIIIZZ);
                jSONObject.put("search_keyword", c0y51.LJIIIZ);
                jSONObject.put("search_result_id", c0y51.LJIIJ);
                String str = c0y51.LJIIJJI;
                if (str != null) {
                    jSONObject.put("token_type", str);
                }
                ILiveSplitEnterRoomUtils.Utils utils = ILiveSplitEnterRoomUtils.Utils.INSTANCE;
                if (utils.isNotNullOrEmpty(c0y51.LJIIL)) {
                    jSONObject.put("dcm", c0y51.LJIIL);
                }
                if (utils.isNotNullOrEmpty(c0y51.LJIILIIL)) {
                    jSONObject.put("btm", c0y51.LJIILIIL);
                }
                TrackerAttributionWrapper.mobClickHelperOnEventV3("search_result_click", jSONObject, "com.ss.android.ugc.aweme.discover.helper.AiRefineTagEventHelper", "com.ss.android.ugc.aweme.discover.helper.AiRefineTagEventHelper", "clickEvent", "(Lcom/ss/android/ugc/aweme/discover/helper/AiRefineTagEventHelper$EventParam;)V", ProfileManager.VERSION);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("ai_chat_button_position", "video_icon");
                if (utils.isNotNullOrEmpty(c0y51.LJIIL)) {
                    jSONObject2.put("dcm", c0y51.LJIIL);
                }
                if (utils.isNotNullOrEmpty(c0y51.LJIILIIL)) {
                    jSONObject2.put("btm", c0y51.LJIILIIL);
                }
                jSONObject2.put("enter_from", c0y51.LIZJ);
                jSONObject2.put("group_id", c0y51.LJ);
                jSONObject2.put("is_inner", 0);
                jSONObject2.put("search_id", c0y51.LJIIIIZZ);
                jSONObject2.put("search_result_id", c0y51.LJIIJ);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("ai_chat_button_click", jSONObject2, "com.ss.android.ugc.aweme.discover.helper.AiRefineTagEventHelper", "com.ss.android.ugc.aweme.discover.helper.AiRefineTagEventHelper", "aiChatBtnClickEvent", "(Lcom/ss/android/ugc/aweme/discover/helper/AiRefineTagEventHelper$EventParam;)V", ProfileManager.VERSION);
            }
            qLiveData.setValue(c861570XkG);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS34S0200000_21.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.mod.pl.w.fun1.SearchAIRefineTagModulePresenter$initViews$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_base_module_player_widget_function_SearchAIRefineTagModulePresenter$initViews$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$23(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) {
        SearchAggregateCommodity searchAggregateCommodity;
        AladdinInfo aladdinInfo;
        Display display;
        String docId;
        AladdinInfo aladdinInfo2;
        AladdinLogData aladdinLogData;
        aCListenerS34S0200000_21.getClass();
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick(view) && (searchAggregateCommodity = ((C877380YNh) aCListenerS34S0200000_21.l0).p) != null && (aladdinInfo = searchAggregateCommodity.getAladdinInfo()) != null && (display = aladdinInfo.getDisplay()) != null) {
            View view2 = (View) aCListenerS34S0200000_21.l1;
            String str = ((C877380YNh) aCListenerS34S0200000_21.l0).LJJJIL().LJIIL;
            SearchAggregateCommodity searchAggregateCommodity2 = ((C877380YNh) aCListenerS34S0200000_21.l0).p;
            if (searchAggregateCommodity2 == null || (aladdinInfo2 = searchAggregateCommodity2.getAladdinInfo()) == null || (aladdinLogData = aladdinInfo2.getAladdinLogData()) == null || (docId = aladdinLogData.getDocId()) == null) {
                docId = "";
            }
            simpleName = null;
            C615610NyW.LIZIZ(view2, C0YJS.LIZ(null, str, null, docId, null, null, null, null, null, null, 2037), C0YNF.LIZLLL(((C877380YNh) aCListenerS34S0200000_21.l0).getContext()), "function_banner", null, null, null, null, "c6928.d0", null, null, true);
            SmartRouter.buildRoute(((View) aCListenerS34S0200000_21.l1).getContext(), display.getLinkSchema()).open();
            C877400YNj c877400YNj = ((C877380YNh) aCListenerS34S0200000_21.l0).A;
            String linkSchema = display.getLinkSchema();
            c877400YNj.getClass();
            SearchResultClickMobEvent searchResultClickMobEvent = new SearchResultClickMobEvent(null);
            c877400YNj.LIZJ(searchResultClickMobEvent, c877400YNj.LJJJIL());
            searchResultClickMobEvent.LJJI("aladdin_button_type", "click_card");
            searchResultClickMobEvent.LJJI("search_url", linkSchema);
            Intrinsics.checkNotNull(searchResultClickMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseSearchResultMobEvent");
            searchResultClickMobEvent.post();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS34S0200000_21.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.hol.func.SearchFunctionViewHolder$1", "com_ss_android_ugc_aweme_discover_commodity_holder_func_SearchFunctionViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$27(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) {
        String simpleName;
        aCListenerS34S0200000_21.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            SearchMixVideoViewHolder searchMixVideoViewHolder = (SearchMixVideoViewHolder) aCListenerS34S0200000_21.l0;
            ((MaxLinesEllipsizeEndTextView) aCListenerS34S0200000_21.l1).getMisLongDesc();
            searchMixVideoViewHolder.getClass();
            if (C0W41.LIZ(((SearchMixVideoViewHolder) aCListenerS34S0200000_21.l0).b)) {
                ((SearchMixVideoViewHolder) aCListenerS34S0200000_21.l0).M5(((MaxLinesEllipsizeEndTextView) aCListenerS34S0200000_21.l1).getMisLongDesc(), false);
                ((SearchMixVideoViewHolder) aCListenerS34S0200000_21.l0).l6("click_text", ((MaxLinesEllipsizeEndTextView) aCListenerS34S0200000_21.l1).getMisLongDesc());
            } else if (C870840XzD.LIZ(((SearchMixVideoViewHolder) aCListenerS34S0200000_21.l0).b)) {
                ((SearchMixVideoViewHolder) aCListenerS34S0200000_21.l0).N5(((MaxLinesEllipsizeEndTextView) aCListenerS34S0200000_21.l1).getMisLongDesc(), false);
                ((SearchMixVideoViewHolder) aCListenerS34S0200000_21.l0).l6("click_text", ((MaxLinesEllipsizeEndTextView) aCListenerS34S0200000_21.l1).getMisLongDesc());
            } else if (C860300XiD.LIZ(((SearchMixVideoViewHolder) aCListenerS34S0200000_21.l0).b)) {
                ((SearchMixVideoViewHolder) aCListenerS34S0200000_21.l0).O5(((MaxLinesEllipsizeEndTextView) aCListenerS34S0200000_21.l1).getMisLongDesc(), false);
                ((SearchMixVideoViewHolder) aCListenerS34S0200000_21.l0).l6("click_text", ((MaxLinesEllipsizeEndTextView) aCListenerS34S0200000_21.l1).getMisLongDesc());
            } else {
                ((SearchMixVideoViewHolder) aCListenerS34S0200000_21.l0).n6();
                SearchMixVideoViewHolder searchMixVideoViewHolder2 = (SearchMixVideoViewHolder) aCListenerS34S0200000_21.l0;
                if (!(searchMixVideoViewHolder2 instanceof C864950Xpi)) {
                    searchMixVideoViewHolder2.l6("click_text", ((MaxLinesEllipsizeEndTextView) aCListenerS34S0200000_21.l1).getMisLongDesc());
                }
                ((SearchMixVideoViewHolder) aCListenerS34S0200000_21.l0).C4("click_text");
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS34S0200000_21.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.vie.SearchMixVideoViewHolder$realBindDescView$2$7", "com_ss_android_ugc_aweme_discover_mixfeed_viewholder_SearchMixVideoViewHolder$realBindDescView$2$7_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$32(Y.ACListenerS34S0200000_21 r9, android.view.View r10) {
        /*
            Method dump skipped, instructions count: 331
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS34S0200000_21.LIZ$32(Y.ACListenerS34S0200000_21, android.view.View):void");
    }

    public static void LIZ$34(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) {
        String simpleName;
        MusicList musicList;
        int selectedTabPosition = ((DmtTabLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((SearchMusicAladdinViewHolder) aCListenerS34S0200000_21.l0).itemView, R.id.gkq)).getSelectedTabPosition();
        List list = (List) aCListenerS34S0200000_21.l1;
        if (list != null && (musicList = (MusicList) list.get(selectedTabPosition)) != null) {
            SearchMusicAladdinViewHolder searchMusicAladdinViewHolder = (SearchMusicAladdinViewHolder) aCListenerS34S0200000_21.l0;
            String moreUrl = musicList.getMoreUrl();
            if (moreUrl != null) {
                if (Intrinsics.areEqual(Uri.parse(moreUrl).getAuthority(), "webview")) {
                    C029F c029fLIZ = C029G.LIZ(moreUrl);
                    c029fLIZ.LIZ("uiAbTest", String.valueOf(MusicRankExperiment.LIZ()));
                    c029fLIZ.LIZ("previous_page", "general_search");
                    C029H.LIZ(C0Z8X.LIZ(searchMusicAladdinViewHolder.getContext()), c029fLIZ);
                    C2249061Cth.LIZLLL();
                    C2249061Cth.LJFF.LJIIIZ(c029fLIZ.LIZIZ().toString());
                    c029fLIZ.LIZIZ().toString();
                } else {
                    C0YS8 c0ys8LIZ = C0YS9.LIZ(moreUrl);
                    c0ys8LIZ.LIZ("uiAbTest", String.valueOf(MusicRankExperiment.LIZ()));
                    c0ys8LIZ.LIZ("previous_page", "general_search");
                    String string = c0ys8LIZ.LIZIZ().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    C2249061Cth.LIZLLL();
                    C2249061Cth.LJFF.LJIIIZ(string);
                }
            }
        }
        ((SearchMusicAladdinViewHolder) aCListenerS34S0200000_21.l0).s2().al1(((SearchMusicAladdinViewHolder) aCListenerS34S0200000_21.l0).LJJJIL(), "click_container");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS34S0200000_21.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.vie.SearchMusicAladdinViewHolder$bindTabLayout$7", "com_ss_android_ugc_aweme_discover_mixfeed_viewholder_SearchMusicAladdinViewHolder$bindTabLayout$7_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) {
        Aweme aweme;
        ShortAnswer shortAnswer;
        String answerText;
        int i;
        int i2;
        Integer numValueOf;
        String contentText;
        C861140XjZ c861140XjZ;
        QLiveData<C861570XkG> qLiveData;
        QContext qContext = ((C860590Xig) aCListenerS34S0200000_21.l0).getQContext();
        String simpleName = null;
        if (qContext != null && (c861140XjZ = (C861140XjZ) qContext.vmOfManager(C861140XjZ.class)) != null && (qLiveData = c861140XjZ.n) != null) {
            C861570XkG c861570XkG = new C861570XkG(null, 65535);
            c861570XkG.LIZ(SearchCardParams.EnterDetailMethod.TEXT_INFO);
            c861570XkG.LIZLLL = 2;
            qLiveData.postValue(c861570XkG);
        }
        C860590Xig c860590Xig = (C860590Xig) aCListenerS34S0200000_21.l0;
        SearchCardParams searchCardParams = (SearchCardParams) aCListenerS34S0200000_21.l1;
        c860590Xig.getClass();
        ItemMobParam itemMobParamLIZJ = searchCardParams.LIZJ();
        if (itemMobParamLIZJ != null && (aweme = searchCardParams.f8617m) != null) {
            VideoAbstract videoAbstract = aweme.videoAbstract;
            if (videoAbstract != null) {
                shortAnswer = videoAbstract.getShortAnswer();
            } else {
                shortAnswer = null;
            }
            SearchResultClickMobEvent searchResultClickMobEventLIZIZ = C862750XmA.LIZIZ(itemMobParamLIZJ);
            searchResultClickMobEventLIZIZ.LJJIFFI(aweme.getAuthorUid());
            searchResultClickMobEventLIZIZ.LJJI("button_type", "click_total_text");
            searchResultClickMobEventLIZIZ.LJJIJIL(aweme.getAid());
            searchResultClickMobEventLIZIZ.LJJLIIJ(Integer.valueOf(searchCardParams.p));
            String strLIZ = C863290Xn2.LIZ(aweme);
            C8398039t c8398039t = InterfaceC1992507kW.LIZ;
            searchResultClickMobEventLIZIZ.LJ("has_abstract", strLIZ, c8398039t);
            if (shortAnswer != null) {
                answerText = shortAnswer.getAnswerText();
            } else {
                answerText = null;
            }
            int i3 = 0;
            if (answerText != null && answerText.length() != 0) {
                i = 0;
            } else {
                i = 1;
            }
            searchResultClickMobEventLIZIZ.LJ("has_summary_answer", String.valueOf(i ^ 1), c8398039t);
            if (shortAnswer != null && (contentText = shortAnswer.getContentText()) != null && contentText.length() != 0) {
                i2 = 0;
            } else {
                i2 = 1;
            }
            searchResultClickMobEventLIZIZ.LJ("has_topic_sentence", String.valueOf(i2 ^ 1), c8398039t);
            if (shortAnswer != null) {
                i3 = 1;
            }
            searchResultClickMobEventLIZIZ.LJ("is_search_selected", String.valueOf(i3), c8398039t);
            VideoAbstract videoAbstract2 = aweme.videoAbstract;
            if (videoAbstract2 != null) {
                numValueOf = Integer.valueOf(videoAbstract2.getSectionsType());
            } else {
                numValueOf = null;
            }
            searchResultClickMobEventLIZIZ.LJ("has_part", String.valueOf(numValueOf), c8398039t);
            searchResultClickMobEventLIZIZ.appendExtraParams(C0YR2.LJ(aweme, "search_result_click", itemMobParamLIZJ.LJII, itemMobParamLIZJ));
            searchResultClickMobEventLIZIZ.post();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ2 = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS34S0200000_21.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ2);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.mod.pl.w.tag.SearchVideo2TextBtnPresenter$onBindSafe$1$1", "com_ss_android_ugc_aweme_base_module_player_widget_tag_SearchVideo2TextBtnPresenter$onBindSafe$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$44(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) {
        String strOptString;
        String strOptString2;
        String strOptString3;
        String strOptString4;
        String strOptString5;
        String strOptString6;
        FeedStructModel feedStructModel;
        C957403hx c957403hx;
        C1207240hPb c1207240hPb;
        C1207240hPb c1207240hPb2;
        JSONObject jSONObject;
        String strOptString7;
        JSONObject jSONObject2;
        String strOptString8;
        C0Z4V c0z4v;
        C1205140hMD c1205140hMD;
        InterfaceC1203780hK1 interfaceC1203780hK1LJ;
        AiCardClientDataHolder aiCardClientDataHolderLLLLLJIL;
        List<String> listLIZIZ;
        C898510Z6o c898510Z6oH;
        C897600Z3b config;
        C1205140hMD c1205140hMD2;
        InterfaceC1205100hM9 interfaceC1205100hM9LIZIZ;
        C1205140hMD c1205140hMD3;
        InterfaceC887880Ylb<Object, C898510Z6o> interfaceC887880YlbLJII;
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObjectOptJSONObject;
        AiViewMoreActionPresenter aiViewMoreActionPresenter = (AiViewMoreActionPresenter) aCListenerS34S0200000_21.l0;
        JSONObject jSONObject3 = ((C1207240hPb) aCListenerS34S0200000_21.l1).p;
        aiViewMoreActionPresenter.getClass();
        SearchAiViewMoreButtonClickEvent searchAiViewMoreButtonClickEvent = new SearchAiViewMoreButtonClickEvent();
        searchAiViewMoreButtonClickEvent.LJJIIZ(C897670Z3i.LIZIZ("a1128.b91781.c18461", (SearchAiViewModel) aiViewMoreActionPresenter.c.getValue()));
        String simpleName = null;
        if (jSONObject3 != null) {
            strOptString = jSONObject3.optString("enter_from");
        } else {
            strOptString = null;
        }
        searchAiViewMoreButtonClickEvent.LJJIJIIJI(strOptString);
        if (jSONObject3 != null) {
            strOptString2 = jSONObject3.optString("log_pb");
        } else {
            strOptString2 = null;
        }
        searchAiViewMoreButtonClickEvent.LJJLIIIJL(strOptString2);
        if (jSONObject3 != null) {
            strOptString3 = jSONObject3.optString("search_id");
        } else {
            strOptString3 = null;
        }
        searchAiViewMoreButtonClickEvent.LJJLL(strOptString3);
        if (jSONObject3 != null) {
            strOptString4 = jSONObject3.optString("search_keyword");
        } else {
            strOptString4 = null;
        }
        searchAiViewMoreButtonClickEvent.LJJZ(strOptString4);
        if (jSONObject3 != null) {
            strOptString5 = jSONObject3.optString("search_result_id");
        } else {
            strOptString5 = null;
        }
        searchAiViewMoreButtonClickEvent.LJLI(strOptString5);
        if (jSONObject3 != null && (jSONArrayOptJSONArray = jSONObject3.optJSONArray("sub_result")) != null && (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0)) != null) {
            searchAiViewMoreButtonClickEvent.LJJI("list_item_id", jSONObjectOptJSONObject.optString("list_item_id"));
            Intrinsics.checkNotNull(searchAiViewMoreButtonClickEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.ai.specificbiz.mob.SearchAiViewMoreButtonEvent");
            searchAiViewMoreButtonClickEvent.LJJI("list_result_type", jSONObjectOptJSONObject.optString("list_result_type"));
            Intrinsics.checkNotNull(searchAiViewMoreButtonClickEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.ai.specificbiz.mob.SearchAiViewMoreButtonEvent");
        }
        if (jSONObject3 != null) {
            strOptString6 = jSONObject3.optString("token_type");
        } else {
            strOptString6 = null;
        }
        searchAiViewMoreButtonClickEvent.LJJI("token_type", strOptString6);
        Intrinsics.checkNotNull(searchAiViewMoreButtonClickEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.ai.specificbiz.mob.SearchAiViewMoreButtonEvent");
        searchAiViewMoreButtonClickEvent.post();
        AiViewMoreActionPresenter aiViewMoreActionPresenter2 = (AiViewMoreActionPresenter) aCListenerS34S0200000_21.l0;
        C1207240hPb c1207240hPb3 = (C1207240hPb) aCListenerS34S0200000_21.l1;
        if (aiViewMoreActionPresenter2.hasBind() && (feedStructModel = c1207240hPb3.d) != null && ((((c957403hx = (C957403hx) c1207240hPb3.c) != null && (strOptString7 = c957403hx.getSearchId()) != null) || (((c1207240hPb = (C1207240hPb) aiViewMoreActionPresenter2.b) != null && (jSONObject2 = c1207240hPb.p) != null && (strOptString8 = jSONObject2.optString("search_id")) != null && (strOptString7 = C897660Z3h.LIZ(strOptString8)) != null) || ((c1207240hPb2 = (C1207240hPb) aiViewMoreActionPresenter2.b) != null && (jSONObject = c1207240hPb2.p) != null && (strOptString7 = jSONObject.optString("impr_id")) != null))) && (c0z4v = (C0Z4V) aiViewMoreActionPresenter2.d.getValue()) != null && (c1205140hMD = c0z4v.b) != null && (interfaceC1203780hK1LJ = c1205140hMD.LJ()) != null && (aiCardClientDataHolderLLLLLJIL = interfaceC1203780hK1LJ.LLLLLJIL(strOptString7, true)) != null)) {
            C957403hx c957403hx2 = (C957403hx) c1207240hPb3.c;
            if (c957403hx2 != null) {
                listLIZIZ = c957403hx2.LIZIZ();
            } else {
                listLIZIZ = null;
            }
            C0Z4V c0z4v2 = (C0Z4V) aiViewMoreActionPresenter2.d.getValue();
            if (c0z4v2 != null && (c1205140hMD3 = c0z4v2.b) != null && (interfaceC887880YlbLJII = c1205140hMD3.LJII()) != null) {
                c898510Z6oH = interfaceC887880YlbLJII.h();
            } else {
                c898510Z6oH = null;
            }
            C0Z4V c0z4v3 = (C0Z4V) aiViewMoreActionPresenter2.d.getValue();
            if (c0z4v3 != null && (c1205140hMD2 = c0z4v3.b) != null && (interfaceC1205100hM9LIZIZ = c1205140hMD2.LIZIZ()) != null) {
                config = interfaceC1205100hM9LIZIZ.getConfig();
            } else {
                config = null;
            }
            FeedModelOperationUtils.LIZJ(listLIZIZ, aiCardClientDataHolderLLLLLJIL, feedStructModel, c898510Z6oH, config, true);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS34S0200000_21.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.con.car.q.viewmore.pre.AiViewMoreActionPresenter$onBind$1", "com_ss_android_ugc_aweme_search_ai_specificbiz_container_card_quick_viewmore_presenter_AiViewMoreActionPresenter$onBind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$45(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) {
        String asString;
        String strLJFF;
        String strLJFF2;
        String strLJFF3;
        C887790YlS searchCardInfo;
        C887790YlS searchCardInfo2;
        C887790YlS searchCardInfo3;
        C887790YlS searchCardInfo4;
        C886870Yjy c886870YjyLJIILIIL;
        C886430YjG c886430YjGLIZ;
        JsonObject jsonObjectLIZIZ;
        JsonElement jsonElement;
        SearchMixFeed searchMixFeed = ((C886420YjF) aCListenerS34S0200000_21.l0).h;
        String simpleName = null;
        if (searchMixFeed != null && (searchCardInfo4 = searchMixFeed.getSearchCardInfo()) != null && (c886870YjyLJIILIIL = searchCardInfo4.LJIILIIL()) != null && (c886430YjGLIZ = c886870YjyLJIILIIL.LIZ()) != null && (jsonObjectLIZIZ = c886430YjGLIZ.LIZIZ()) != null && (jsonElement = jsonObjectLIZIZ.get("url")) != null) {
            asString = jsonElement.getAsString();
        } else {
            asString = null;
        }
        C886420YjF c886420YjF = (C886420YjF) aCListenerS34S0200000_21.l0;
        ItemMobParam itemMobParam = (ItemMobParam) aCListenerS34S0200000_21.l1;
        c886420YjF.getClass();
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("search_id", itemMobParam.LJIIL);
        SearchMixFeed searchMixFeed2 = c886420YjF.h;
        if (searchMixFeed2 != null && (searchCardInfo3 = searchMixFeed2.getSearchCardInfo()) != null) {
            strLJFF = searchCardInfo3.LJFF();
        } else {
            strLJFF = null;
        }
        jsonObject.addProperty("search_result_id", strLJFF);
        jsonObject.addProperty("search_type", itemMobParam.LIZLLL);
        jsonObject.addProperty("search_group_id", itemMobParam.LJJJJLL);
        String string = jsonObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String string2 = new Uri.Builder().scheme("aweme").authority("webview").path("/").appendQueryParameter("url", asString).appendQueryParameter("show_loading", ProfileManager.VERSION).appendQueryParameter("show_error", ProfileManager.VERSION).appendQueryParameter("ad_block", ProfileManager.VERSION).appendQueryParameter("bid", "search_synthesis").appendQueryParameter("hybrid_sdk_version", "bullet").appendQueryParameter("enable_stay_time_report", ProfileManager.VERSION).appendQueryParameter("packages", "search_synthesis").appendQueryParameter(MiPushMessage.KEY_TITLE, "").appendQueryParameter("track_duration_custom_params", string).build().toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(((C886420YjF) aCListenerS34S0200000_21.l0).getContext(), string2);
        Bundle bundle = new Bundle();
        ItemMobParam itemMobParam2 = (ItemMobParam) aCListenerS34S0200000_21.l1;
        C886420YjF c886420YjF2 = (C886420YjF) aCListenerS34S0200000_21.l0;
        bundle.putString("result_type", "toutiao_web");
        bundle.putString("enter_from", itemMobParam2.LJII);
        bundle.putString("search_id", itemMobParam2.LJIIL);
        bundle.putString("search_query", itemMobParam2.LJFF);
        SearchMixFeed searchMixFeed3 = c886420YjF2.h;
        if (searchMixFeed3 != null && (searchCardInfo2 = searchMixFeed3.getSearchCardInfo()) != null) {
            strLJFF2 = searchCardInfo2.LJFF();
        } else {
            strLJFF2 = null;
        }
        bundle.putString("search_result_id", strLJFF2);
        smartRouteBuildRoute.withParam("mob_params", bundle);
        smartRouteBuildRoute.open();
        InterfaceC871420Y0j interfaceC871420Y0j = ((C886420YjF) aCListenerS34S0200000_21.l0).i;
        if (interfaceC871420Y0j != null) {
            interfaceC871420Y0j.onEvent(PopularRecommendEvent.EXPAND_VIDEO, null);
        }
        C886420YjF c886420YjF3 = (C886420YjF) aCListenerS34S0200000_21.l0;
        ItemMobParam itemMobParamLJJJIL = c886420YjF3.LJJJIL();
        SearchResultClickMobEvent searchResultClickMobEvent = new SearchResultClickMobEvent(itemMobParamLJJJIL);
        searchResultClickMobEvent.LJLLI("0");
        searchResultClickMobEvent.LJZ("toutiao_web");
        searchResultClickMobEvent.LJJIJIIJI(itemMobParamLJJJIL.LJII);
        searchResultClickMobEvent.LJJLIIIJ(itemMobParamLJJJIL.LJIILJJIL);
        searchResultClickMobEvent.LJJLIIJ(Integer.valueOf(itemMobParamLJJJIL.LJIIZILJ));
        searchResultClickMobEvent.LJJLL(itemMobParamLJJJIL.LJIIL);
        SearchMixFeed searchMixFeed4 = c886420YjF3.h;
        if (searchMixFeed4 != null && (searchCardInfo = searchMixFeed4.getSearchCardInfo()) != null) {
            strLJFF3 = searchCardInfo.LJFF();
        } else {
            strLJFF3 = null;
        }
        searchResultClickMobEvent.LJLI(strLJFF3);
        searchResultClickMobEvent.LJJZ(itemMobParamLJJJIL.LJFF);
        searchResultClickMobEvent.post();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS34S0200000_21.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vie.SearchToutiaoWebViewHolder$bind$1", "com_ss_android_ugc_aweme_search_viewholder_SearchToutiaoWebViewHolder$bind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$46(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) {
        long jLongValue;
        String logExtra;
        String permissionUrl;
        PkgInfos pkgInfos;
        Long groupId;
        Long creativeId;
        aCListenerS34S0200000_21.getClass();
        IAdRouterTaskFactoryService iAdRouterTaskFactoryServiceLJIILIIL = AdRouterTaskFactoryServiceImpl.LJIILIIL();
        Context context = (Context) aCListenerS34S0200000_21.l0;
        C1554270qRK c1554270qRK = new C1554270qRK();
        c1554270qRK.LJ((Aweme) aCListenerS34S0200000_21.l1);
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ((Aweme) aCListenerS34S0200000_21.l1);
        long jLongValue2 = 0;
        if (awemeRawAdLIZIZ != null && (creativeId = awemeRawAdLIZIZ.getCreativeId()) != null) {
            jLongValue = creativeId.longValue();
        } else {
            jLongValue = 0;
        }
        c1554270qRK.LJI(jLongValue);
        c1554270qRK.LJIL("draw_ad");
        c1554270qRK.LJIJJLI("download_compliance");
        AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ((Aweme) aCListenerS34S0200000_21.l1);
        String simpleName = null;
        if (awemeRawAdLIZIZ2 != null) {
            logExtra = awemeRawAdLIZIZ2.getLogExtra();
        } else {
            logExtra = null;
        }
        c1554270qRK.LJIILL(logExtra);
        AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ((Aweme) aCListenerS34S0200000_21.l1);
        if (awemeRawAdLIZIZ3 != null && (groupId = awemeRawAdLIZIZ3.getGroupId()) != null) {
            jLongValue2 = groupId.longValue();
        }
        c1554270qRK.LJIILIIL(jLongValue2);
        AwemeRawAd awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ((Aweme) aCListenerS34S0200000_21.l1);
        if (awemeRawAdLIZIZ4 != null && (pkgInfos = awemeRawAdLIZIZ4.getPkgInfos()) != null) {
            permissionUrl = pkgInfos.getPermissionUrl();
        } else {
            permissionUrl = null;
        }
        c1554270qRK.LJJIFFI(permissionUrl);
        C1554520qRj c1554520qRj = c1554270qRK.LIZ;
        c1554520qRj.LJIIIIZZ.LIZ = true;
        iAdRouterTaskFactoryServiceLJIILIIL.LJIIJJI(c1554520qRj, context).execute();
        C19818112Zc c19818112ZcLJ = AdLogService.LJI().LJ("draw_ad", AwemeRawAdExtensions.LIZIZ((Aweme) aCListenerS34S0200000_21.l1), "otherclick", null);
        c19818112ZcLJ.LIZLLL("download_compliance", "refer");
        c19818112ZcLJ.LJIIIZ();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS34S0200000_21.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.w.FeedAdAppComplianceComponent$onBind$2", "com_ss_android_ugc_aweme_ad_widget_FeedAdAppComplianceComponent$onBind$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$5(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) {
        List<Comment> list;
        DcmInfo dcmInfo;
        ItemMobParam itemMobParam;
        Integer numValueOf;
        String aid;
        Integer numValueOf2;
        InterfaceC862100Xl7 interfaceC862100Xl7;
        User user;
        InterfaceC862100Xl7 interfaceC862100Xl72;
        aCListenerS34S0200000_21.getClass();
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick(view) && (list = ((SearchCardParams) aCListenerS34S0200000_21.l0).n) != null && !list.isEmpty()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            C862860XmL c862860XmL = (C862860XmL) aCListenerS34S0200000_21.l1;
            EventTrackingUtils.mergeBtmReportParams(linkedHashMap, SearchBtmProvider.INSTANCE.getCardExposedCommentAvatarBtm(c862860XmL.getAweme()), c862860XmL.getView());
            Aweme aweme = c862860XmL.getAweme();
            if (aweme != null) {
                dcmInfo = aweme.getDcmInfo();
            } else {
                dcmInfo = null;
            }
            EventTrackingUtils.mergeSearchParamsFromDcm(linkedHashMap, dcmInfo, Boolean.TRUE);
            C862860XmL c862860XmL2 = (C862860XmL) aCListenerS34S0200000_21.l1;
            c862860XmL2.getClass();
            SearchCardParams searchCardParams = c862860XmL2.h;
            if (searchCardParams == null || (itemMobParam = searchCardParams.LIZJ()) == null) {
                ItemMobParam.LJLIL.getClass();
                itemMobParam = new ItemMobParam();
            }
            linkedHashMap.put("is_aladdin", "0");
            linkedHashMap.put("log_pb", itemMobParam.LJIILLIIL);
            linkedHashMap.put("impr_id", itemMobParam.LJIILJJIL);
            SearchCardParams searchCardParams2 = c862860XmL2.h;
            if (searchCardParams2 != null && (interfaceC862100Xl72 = searchCardParams2.a) != null) {
                numValueOf = Integer.valueOf(interfaceC862100Xl72.getDisplayPosition());
            } else {
                numValueOf = null;
            }
            linkedHashMap.put("rank", String.valueOf(numValueOf));
            linkedHashMap.put("search_id", itemMobParam.LJIIL);
            linkedHashMap.put("search_keyword", itemMobParam.LJFF);
            Aweme aweme2 = c862860XmL2.getAweme();
            if (aweme2 == null || (aid = aweme2.getAid()) == null) {
                aid = "";
            }
            linkedHashMap.put("search_result_id", aid);
            linkedHashMap.put("token_type", "aweme_single_quality_comment");
            MixItemInteractListener mixItemInteractListenerLJIJJLI = ((SearchCardParams) aCListenerS34S0200000_21.l0).a.LJIJJLI();
            if (mixItemInteractListenerLJIJJLI != null) {
                Aweme aweme3 = ((C862860XmL) aCListenerS34S0200000_21.l1).getAweme();
                Comment comment = ((C862860XmL) aCListenerS34S0200000_21.l1).k;
                if (comment != null) {
                    user = comment.getUser();
                } else {
                    user = null;
                }
                mixItemInteractListenerLJIJJLI.LJJIJIIJI(aweme3, user, ((C862860XmL) aCListenerS34S0200000_21.l1).k, linkedHashMap);
            }
            C862860XmL c862860XmL3 = (C862860XmL) aCListenerS34S0200000_21.l1;
            SearchCardParams searchCardParams3 = c862860XmL3.h;
            if (searchCardParams3 != null && searchCardParams3.f8617m != null) {
                ItemMobParam itemMobParamLIZJ = searchCardParams3.LIZJ();
                if (itemMobParamLIZJ == null) {
                    ItemMobParam.LJLIL.getClass();
                    itemMobParamLIZJ = new ItemMobParam();
                }
                SearchResultClickMobEvent searchResultClickMobEvent = new SearchResultClickMobEvent(itemMobParamLIZJ);
                searchResultClickMobEvent.LJJI("button_type", "click_comment_author_head");
                searchResultClickMobEvent.LJJIJIIJI("general_search");
                searchResultClickMobEvent.LJJLIIIJ(itemMobParamLIZJ.LJIILJJIL);
                searchResultClickMobEvent.LJLLI("0");
                searchResultClickMobEvent.LJJLIIIJL(itemMobParamLIZJ.LJIILLIIL);
                SearchCardParams searchCardParams4 = c862860XmL3.h;
                if (searchCardParams4 != null && (interfaceC862100Xl7 = searchCardParams4.a) != null) {
                    numValueOf2 = Integer.valueOf(interfaceC862100Xl7.getDisplayPosition());
                } else {
                    numValueOf2 = null;
                }
                searchResultClickMobEvent.LJJLIIJ(numValueOf2);
                searchResultClickMobEvent.LJJLL(itemMobParamLIZJ.LJIIL);
                searchResultClickMobEvent.LJJZ(itemMobParamLIZJ.LJFF);
                searchResultClickMobEvent.LJLI((String) ((LinkedHashMap) itemMobParamLIZJ.LJJJIL).get("search_result_id"));
                searchResultClickMobEvent.LJZ("aweme_single_quality_comment");
                searchResultClickMobEvent.post();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS34S0200000_21.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.mod.sin35.SingleCommentHeaderAvatarPresenter$bindListeners$1$1", "com_ss_android_ugc_aweme_base_module_singlecomment_SingleCommentHeaderAvatarPresenter$bindListeners$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$38(ACListenerS34S0200000_21 aCListenerS34S0200000_21, View view) throws JSONException {
        String aid;
        String groupId;
        Aweme liveAweme;
        String str;
        Integer numValueOf;
        Long lValueOf;
        String groupId2;
        String str2;
        String ownerUserIdString;
        Long lValueOf2;
        String groupId3;
        Aweme liveAweme2;
        Aweme liveAweme3;
        Aweme liveAweme4;
        C0YBP c0ybp = ((C874440YBz) aCListenerS34S0200000_21.l0).q;
        if (c0ybp != null) {
            c0ybp.LLLIIIIL();
        }
        ItemMobParam itemMobParamLJJJIL = ((C874440YBz) aCListenerS34S0200000_21.l0).LJJJIL();
        Bundle bundle = new Bundle();
        SearchLiveStruct searchLiveStruct = ((C874440YBz) aCListenerS34S0200000_21.l0).h;
        String simpleName = null;
        if (searchLiveStruct != null && (liveAweme4 = searchLiveStruct.getLiveAweme()) != null) {
            aid = liveAweme4.getAid();
        } else {
            aid = null;
        }
        bundle.putString("id", aid);
        bundle.putString("video_from", "from_search_live");
        ((C874440YBz) aCListenerS34S0200000_21.l0).getClass();
        bundle.putInt("page_type", 9);
        if (TextUtils.equals(itemMobParamLJJJIL.LJII, "search_order_center_ecom_live_channel")) {
            bundle.putString("enter_from", "search_order_center_ecom_live_channel");
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("ecom_scene_id", ((C874440YBz) aCListenerS34S0200000_21.l0).LJJJIL().LJJJZ);
            bundle.putString("tracker_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } else {
            bundle.putString("enter_from", "search_result");
        }
        bundle.putString("search_id", itemMobParamLJJJIL.LJIIL);
        bundle.putString("search_keyword", itemMobParamLJJJIL.LJFF);
        bundle.putInt("search_result_level", 1);
        C0Y5X.LIZ.getClass();
        bundle.putString("search_type", C0YEU.LIZ(9));
        JSONObject jSONObject2 = new JSONObject();
        C874440YBz c874440YBz = (C874440YBz) aCListenerS34S0200000_21.l0;
        jSONObject2.put("search_id", c874440YBz.LJJJIL().LJIIL);
        SearchLiveStruct searchLiveStruct2 = c874440YBz.h;
        if (searchLiveStruct2 != null && (liveAweme3 = searchLiveStruct2.getLiveAweme()) != null) {
            groupId = liveAweme3.getGroupId();
        } else {
            groupId = null;
        }
        jSONObject2.put("search_result_id", groupId);
        bundle.putString("search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
        DetailFeedManager detailFeedManager = DetailFeedManager.LIZ;
        FragmentActivity fragmentActivityI2 = ((C874440YBz) aCListenerS34S0200000_21.l0).i2();
        View view2 = (View) aCListenerS34S0200000_21.l1;
        detailFeedManager.getClass();
        DetailFeedManager.LIZ().launchActivityUseScaleAnimForLive(fragmentActivityI2, bundle, view2);
        C874440YBz c874440YBz2 = (C874440YBz) aCListenerS34S0200000_21.l0;
        SearchLiveStruct searchLiveStruct3 = c874440YBz2.h;
        if (searchLiveStruct3 != null) {
            liveAweme = searchLiveStruct3.getLiveAweme();
        } else {
            liveAweme = null;
        }
        SearchResultClickMobEvent searchResultClickMobEventLIZIZ = C862750XmA.LIZIZ(c874440YBz2.LJJJIL());
        searchResultClickMobEventLIZIZ.LJJI("button_type", "click_info");
        if (liveAweme != null && liveAweme.isLive()) {
            str = "live_ing";
        } else {
            str = "live_video";
        }
        searchResultClickMobEventLIZIZ.LJZ(str);
        SearchLiveStruct searchLiveStruct4 = c874440YBz2.h;
        if (searchLiveStruct4 != null) {
            numValueOf = Integer.valueOf(searchLiveStruct4.rank);
        } else {
            numValueOf = null;
        }
        searchResultClickMobEventLIZIZ.LJJLIIJ(numValueOf);
        searchResultClickMobEventLIZIZ.LJLLI("0");
        Room room = c874440YBz2.i;
        if (room != null) {
            lValueOf = Long.valueOf(room.getId());
        } else {
            lValueOf = null;
        }
        searchResultClickMobEventLIZIZ.LJJLIIIJJIZ(String.valueOf(lValueOf));
        if (liveAweme != null) {
            groupId2 = liveAweme.getGroupId();
        } else {
            groupId2 = null;
        }
        searchResultClickMobEventLIZIZ.LJLI(groupId2);
        SearchLiveStruct searchLiveStruct5 = c874440YBz2.h;
        if (searchLiveStruct5 != null) {
            str2 = searchLiveStruct5.resultSource;
        } else {
            str2 = null;
        }
        searchResultClickMobEventLIZIZ.LJLZ(str2);
        searchResultClickMobEventLIZIZ.post();
        Room room2 = c874440YBz2.i;
        ItemMobParam itemMobParamLJJJIL2 = c874440YBz2.LJJJIL();
        int adapterPosition = c874440YBz2.getAdapterPosition();
        SearchLiveStruct searchLiveStruct6 = c874440YBz2.h;
        SearchLivePlayMobEvent searchLivePlayMobEvent = new SearchLivePlayMobEvent(liveAweme, itemMobParamLJJJIL2);
        searchLivePlayMobEvent.LJJIJIIJI(c874440YBz2.LJJJIL().LJII);
        searchLivePlayMobEvent.LJJLL(itemMobParamLJJJIL2.LJIIL);
        searchLivePlayMobEvent.LJJZ(itemMobParamLJJJIL2.LJFF);
        searchLivePlayMobEvent.LJLIIIL(itemMobParamLJJJIL2.LIZLLL);
        searchLivePlayMobEvent.LJJLIIIJL(itemMobParamLJJJIL2.LJIILLIIL);
        searchLivePlayMobEvent.LJJLIIIJ(itemMobParamLJJJIL2.LJFF);
        if (room2 != null) {
            ownerUserIdString = room2.getOwnerUserIdString();
        } else {
            ownerUserIdString = null;
        }
        searchLivePlayMobEvent.LJJJJIZL(String.valueOf(ownerUserIdString));
        if (room2 != null) {
            lValueOf2 = Long.valueOf(room2.getId());
        } else {
            lValueOf2 = null;
        }
        searchLivePlayMobEvent.LJJLIIIJJIZ(String.valueOf(lValueOf2));
        if (searchLiveStruct6 != null && (liveAweme2 = searchLiveStruct6.getLiveAweme()) != null) {
            groupId3 = liveAweme2.getGroupId();
        } else {
            groupId3 = null;
        }
        searchLivePlayMobEvent.LJLI(groupId3);
        searchLivePlayMobEvent.LJJLIIJ(Integer.valueOf(adapterPosition));
        searchLivePlayMobEvent.post();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS34S0200000_21.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.l.SearchLiveViewHolder$1", "com_ss_android_ugc_aweme_discover_ui_live_SearchLiveViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS34S0200000_21(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
