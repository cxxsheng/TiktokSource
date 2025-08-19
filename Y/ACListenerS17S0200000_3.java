package Y;

import X.AbstractC1140420ffp;
import X.AbstractC2247781Crd;
import X.C04SR;
import X.C05DV;
import X.C06N3;
import X.C06RF;
import X.C06SB;
import X.C06SQ;
import X.C06U7;
import X.C06UI;
import X.C06UJ;
import X.C078V;
import X.C078W;
import X.C07NN;
import X.C07OR;
import X.C07OY;
import X.C07RT;
import X.C0BU3;
import X.C0FTY;
import X.C0FX1;
import X.C0JCD;
import X.C0XNL;
import X.C1140410ffo;
import X.C1289670jYY;
import X.C1295704vQ;
import X.C1339000kq7;
import X.C13472058x;
import X.C1373505Ja;
import X.C1385980m3t;
import X.C1396130mKG;
import X.C1415705Zg;
import X.C1438100nPx;
import X.C1440650nU4;
import X.C1519305qO;
import X.C1577650r32;
import X.C1621630sBy;
import X.C1672106Zw;
import X.C1676306ac;
import X.C1684706by;
import X.C1699310uDG;
import X.C16Z7;
import X.C16Z9;
import X.C1734306jy;
import X.C1735606kB;
import X.C1740706l0;
import X.C1740806l1;
import X.C1740906l2;
import X.C1741006l3;
import X.C1741106l4;
import X.C1741206l5;
import X.C1741606l9;
import X.C1741706lA;
import X.C1741906lC;
import X.C1768906pY;
import X.C1777206qt;
import X.C1777306qu;
import X.C1777406qv;
import X.C1795406tp;
import X.C1798606uL;
import X.C1798806uN;
import X.C1806206vZ;
import X.C18452074l;
import X.C18495076c;
import X.C1866607Cr;
import X.C1877607Gx;
import X.C1878330ys0;
import X.C1878440ysB;
import X.C1904207Rd;
import X.C192340106l;
import X.C1957107eo;
import X.C20350914dM;
import X.C20835016Yf;
import X.C20835716Ym;
import X.C20836616Yv;
import X.C2190401AhH;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C289910BHu;
import X.C433360GsF;
import X.C492110JBm;
import X.C567070M5u;
import X.C806850VeC;
import X.C816940VuT;
import X.C839530Wpo;
import X.C913880ZmR;
import X.C937190aO2;
import X.InterfaceC1611690rvw;
import X.InterfaceC1641806Of;
import X.InterfaceC1642506Om;
import X.InterfaceC1642606On;
import X.InterfaceC1651806Sb;
import X.InterfaceC1652406Sh;
import X.InterfaceC1657406Uf;
import X.InterfaceC1658806Ut;
import X.InterfaceC1661006Vp;
import X.InterfaceC1684206bt;
import X.InterfaceC1735506kA;
import X.InterfaceC1768706pW;
import X.InterfaceC1877807Gz;
import X.InterfaceC1927207Zz;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.text.Spannable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.EditText;
import android.widget.PopupMenu;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.common.impl.sku.presenter.CarModelOptimizePresenter;
import com.bytedance.android.ec.common.impl.sku.presenter.CarModelPresenter;
import com.bytedance.android.ec.model.sku.CarAdaptComponent;
import com.bytedance.android.gamecp.business.download.FileCacheCleanDialog;
import com.bytedance.android.live.base.model.message.IAIBootMessage;
import com.bytedance.android.live.broadcast.alltoolbar.adapter.AllMoreItemViewHolder;
import com.bytedance.android.live.broadcast.dialog.LiveLocalLifeGrouponPermissionDialog;
import com.bytedance.android.live.broadcast.preview.base.IPreviewWidget;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.debug.mock.DebugLocalFragment;
import com.bytedance.android.live.browser.debug.mock.MappingConfigDetailFragment;
import com.bytedance.android.live.browser.debug.mock.MappingConfigFragment;
import com.bytedance.android.live.componentsmarket.impl.components.close.RoomCloseWidget;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.live.effect.beauty.LiveBeautifyFragmentNew;
import com.bytedance.android.live.effect.sticker.ui.aigc.AigcKeywordItemView;
import com.bytedance.android.live.effect.sticker.ui.aigc.HorizontalScrollItemSelector;
import com.bytedance.android.live.effect.template.BeautifyTemplate;
import com.bytedance.android.live.room.discovery.TopLeftActivityBannerWidget;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.platform.IMiddlewareHostAction;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.end.LiveEndTitleWidget;
import com.bytedance.android.livesdk.chatroom.liverecord.RecordEntranceDialog;
import com.bytedance.android.livesdk.chatroom.model.LiveEndingReplayInfo;
import com.bytedance.android.livesdk.chatroom.roommanage.admin.PrompterDialog;
import com.bytedance.android.livesdk.chatroom.ui.AudienceResolutionItemInfo;
import com.bytedance.android.livesdk.chatroom.ui.NewPanelAudienceResolutionPickerDialog;
import com.bytedance.android.livesdk.chatroom.ui.ReplayDetailSettingDialog;
import com.bytedance.android.livesdk.chatroom.ui.ResolutionItemView;
import com.bytedance.android.livesdk.chatroom.ui.SimpleInputDialogFragment;
import com.bytedance.android.livesdk.chatroom.ui.decoration.SetupPreviewStickerFragment;
import com.bytedance.android.livesdk.chatroom.ui.setting.ECReplaySettingItem;
import com.bytedance.android.livesdk.chatroom.viewmodule.TopRightBannerWidget;
import com.bytedance.android.livesdk.common.BottomSheetActionPickerDialog;
import com.bytedance.android.livesdk.end.EcomWindowRankGuideCardData;
import com.bytedance.android.livesdk.gift.model.IBannerInRoom;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.GiftMVIDetailView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.topview.GiftMVIDetailTopView;
import com.bytedance.android.livesdk.interactivity.api.anchorsetting.AnchorPublicScreenSettingDialog;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.PublicScreenStyleHelper;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.view.dialog.KtvInteractGroupDialog;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.Mob;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.message.model.RoomTicketMessage;
import com.bytedance.android.livesdk.player.extrarender.ExtraRenderController;
import com.bytedance.android.livesdk.player.extrarender.ExtraRenderShadowInteractView;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdk.utils.DouPlusUtil;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import com.bytedance.android.livesdk.widget.playertips.PlayerTipsTetris;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.business.ILiveDouPlusService;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.livesdkapi.util.url.UrlBuilder;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.uicomponent.toast.UIToastUtil;
import com.bytedance.bdp.app.miniapp.se.debug.settings.ShowHostSettingsActivity;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ott.sourceui.api.bean.CastSelectionItemData;
import com.bytedance.ott.sourceui.api.common.interfaces.OnCastClickListener;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.apibean.SongListInfo;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.view.PoiMallCardStyleNewInfoView;
import com.ss.android.ugc.aweme.brush.BrushPaintView;
import com.ss.android.ugc.aweme.brush.BrushPanelView;
import com.ss.android.ugc.aweme.bullet.views.BulletCommonTitleBar;
import com.ss.android.ugc.aweme.discover.model.LiveInnerShopInfo;
import com.ss.android.ugc.aweme.discover.model.LiveInnerWindowInfo;
import com.ss.android.ugc.aweme.discover.widget.SearchFlexLayout;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.model.poi.PoiMallCardStruct;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.model.MediaAlbum2;
import com.ss.android.ugc.aweme.im.sdk.debug.msgmock.msg.ImDebugFragment;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.DynamicAreaInfoResponse;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.live_ad.landing_page.RifleLiveAdLandingPageDialogFragment;
import com.ss.android.ugc.aweme.music.model.LunaAuthorStruct;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.model.MusicChartRankInfo;
import com.ss.android.ugc.aweme.music.model.MusicDiversion;
import com.ss.android.ugc.aweme.music.v2.header.LunaMusicDetailHeadMainMusicView;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.school.detail.ui.SchoolDetailFlexLayout;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchLandingPageOptimizeSecond;
import com.ss.android.ugc.aweme.search.common.result.viewholder.ECSearchLiveShopCardViewHolder;
import com.ss.android.ugc.aweme.search.entrance.sidebar.module.input.SearchAiFeedPauseEntrancePresenter;
import com.ss.android.ugc.aweme.shortvideo.LikeCollectionType;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.sticker.flash.detail.FlashMobDetailViewModel;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public class ACListenerS17S0200000_3 implements View.OnClickListener {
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
            case 52:
                onClick$52(this, view);
                break;
            case 53:
                onClick$53(this, view);
                break;
            case 54:
                onClick$54(this, view);
                break;
            case 55:
                onClick$55(this, view);
                break;
            case 56:
                onClick$56(this, view);
                break;
            case 57:
                onClick$57(this, view);
                break;
            case 58:
                onClick$58(this, view);
                break;
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                onClick$59(this, view);
                break;
            case 60:
                onClick$60(this, view);
                break;
            case 61:
                onClick$61(this, view);
                break;
            case BaseNotice.CREATOR /* 62 */:
                onClick$62(this, view);
                break;
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                onClick$63(this, view);
                break;
            case 64:
                onClick$64(this, view);
                break;
            case 65:
                onClick$65(this, view);
                break;
            case 66:
                onClick$66(this, view);
                break;
            case 67:
                onClick$67(this, view);
                break;
            case 68:
                onClick$68(this, view);
                break;
            case 69:
                onClick$69(this, view);
                break;
            case 70:
                onClick$70(this, view);
                break;
            case 71:
                onClick$71(this, view);
                break;
            case 72:
                onClick$72(this, view);
                break;
            case 73:
                onClick$73(this, view);
                break;
            case 74:
                onClick$74(this, view);
                break;
            case 75:
                onClick$75(this, view);
                break;
            case 76:
                onClick$76(this, view);
                break;
            case 77:
                onClick$77(this, view);
                break;
            case 78:
                onClick$78(this, view);
                break;
            case 79:
                onClick$79(this, view);
                break;
            case 80:
                onClick$80(this, view);
                break;
            case 81:
                onClick$81(this, view);
                break;
            case 82:
                onClick$82(this, view);
                break;
            case 83:
                onClick$83(this, view);
                break;
            case 84:
                onClick$84(this, view);
                break;
            case 85:
                onClick$85(this, view);
                break;
            case 86:
                onClick$86(this, view);
                break;
            case 87:
                onClick$87(this, view);
                break;
            case 88:
                onClick$88(this, view);
                break;
            case 89:
                onClick$89(this, view);
                break;
            case 90:
                onClick$90(this, view);
                break;
            case 91:
                onClick$91(this, view);
                break;
            case 92:
                onClick$92(this, view);
                break;
            case 93:
                onClick$93(this, view);
                break;
            case 94:
                onClick$94(this, view);
                break;
            case 95:
                onClick$95(this, view);
                break;
            case BalanceExecutionNormalHighType0.ID /* 96 */:
                onClick$96(this, view);
                break;
            case 97:
                onClick$97(this, view);
                break;
            case 98:
                onClick$98(this, view);
                break;
            case 99:
                onClick$99(this, view);
                break;
            case 100:
                onClick$100(this, view);
                break;
            case 101:
                onClick$101(this, view);
                break;
            case 102:
                onClick$102(this, view);
                break;
            case 103:
                onClick$103(this, view);
                break;
            case 104:
                onClick$104(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$0(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$1(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$1(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$10(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$10(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$10(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$100(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$98(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$98(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$101(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$99(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$99(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$102(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$100(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$100(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$103(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$101(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$101(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$104(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$102(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$102(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$11(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$11(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$11(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$12(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$12(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$12(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$13(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$13(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$13(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$14(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$14(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$14(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$15(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$15(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$15(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$16(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$16(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$16(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$17(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$17(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$17(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$18(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$18(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$18(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$19(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$19(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$19(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$2(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$2(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$20(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$20(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$20(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$21(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$21(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$21(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$22(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$22(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$22(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$23(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$23(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$23(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$24(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$24(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$24(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$25(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$25(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$25(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$26(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$26(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$26(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$27(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$27(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$27(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$28(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$28(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$28(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$29(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$29(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$29(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$3(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$3(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$30(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$30(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$30(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$31(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$31(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$31(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$32(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$32(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$32(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$33(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$33(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$33(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$34(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$34(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$34(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$35(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$35(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$35(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$36(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$36(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$36(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$37(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$37(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$37(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$38(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$38(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$38(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$39(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$39(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$39(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$4(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$4(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$40(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$40(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$40(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$41(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$41(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$41(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$42(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$42(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$42(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$43(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$43(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$43(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$44(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$44(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$44(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$45(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$45(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$45(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$47(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$46(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$46(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$48(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$47(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$47(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$49(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$48(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$48(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$5(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$5(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$50(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$49(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$49(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$51(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$50(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$50(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$52(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$51(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$51(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$53(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$52(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$52(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$54(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$53(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$53(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$55(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$54(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$54(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$56(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$55(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$55(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$57(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$56(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$56(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$58(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$57(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$57(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$59(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$58(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$58(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$6(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$6(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$60(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$59(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$59(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$61(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$60(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$60(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$62(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$61(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$61(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$63(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$62(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$62(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$64(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$63(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$63(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$65(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$64(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$64(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$66(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$65(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$65(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$67(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$66(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$66(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$68(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$67(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$67(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$69(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$68(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$68(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$7(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$7(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$70(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$69(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$69(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$71(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$70(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$70(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$72(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$71(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$71(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$73(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$72(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$72(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$74(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$73(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$73(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$75(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$74(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$74(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$76(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$75(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$75(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$77(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$76(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$76(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$78(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$77(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$77(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$79(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$78(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$78(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$8(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$8(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$8(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$80(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$79(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$79(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$81(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$80(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$80(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$82(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$81(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$81(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$83(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$82(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$82(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$84(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$83(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$83(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$85(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$84(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$84(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$86(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$85(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$85(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$87(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$86(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$86(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$88(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$87(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$87(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$89(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$88(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$88(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$9(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$9(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$9(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$90(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$89(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$89(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$91(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$90(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$90(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$92(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$91(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$91(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$93(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$92(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$92(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$94(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$93(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$93(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$95(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$94(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$94(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$96(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$95(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$95(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$98(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$96(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$96(aCListenerS17S0200000_3, view);
        }
    }

    public static final void onClick$99(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$97(aCListenerS17S0200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200000_3.class.getName());
            LIZ$97(aCListenerS17S0200000_3, view);
        }
    }

    public static void LIZ$1(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        String simpleName;
        Function1<? super String, Unit> function1 = ((CarModelOptimizePresenter) aCListenerS17S0200000_3.l0).c;
        if (function1 != null) {
            function1.invoke(((CarAdaptComponent) aCListenerS17S0200000_3.l1).getUrl());
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.e.com.im.sk.pre.CarModelOptimizePresenter$updateCarInfo$3", "com_bytedance_android_ec_common_impl_sku_presenter_CarModelOptimizePresenter$updateCarInfo$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$100(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        String simpleName;
        MediaAlbum2 mediaAlbum2 = ((C567070M5u) aCListenerS17S0200000_3.l0).e;
        if (mediaAlbum2 != null) {
            ((Function1) aCListenerS17S0200000_3.l1).invoke(mediaAlbum2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.mediaselectpage.cho1.men.MenuHolder2$1", "com_ss_android_ugc_aweme_im_business_mediaselectpage_choose_menu_MenuHolder2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$101(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        String simpleName;
        InterfaceC1641806Of interfaceC1641806Of = (InterfaceC1641806Of) aCListenerS17S0200000_3.l0;
        if (interfaceC1641806Of != null) {
            interfaceC1641806Of.LIZ();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.no.ViewReplyFriendsPushGuideController$show$button$1$1", "com_ss_android_ugc_aweme_im_sdk_notification_ViewReplyFriendsPushGuideController$show$button$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$102(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        String simpleName;
        InterfaceC1641806Of interfaceC1641806Of = (InterfaceC1641806Of) aCListenerS17S0200000_3.l0;
        if (interfaceC1641806Of != null) {
            interfaceC1641806Of.onClickClose();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.no.ViewReplyFriendsPushGuideController$show$rightIcon$1$1", "com_ss_android_ugc_aweme_im_sdk_notification_ViewReplyFriendsPushGuideController$show$rightIcon$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$12(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        FragmentActivity activity = ((MappingConfigFragment) aCListenerS17S0200000_3.l0).getActivity();
        String simpleName = null;
        if (activity != null) {
            Uri uri = (Uri) aCListenerS17S0200000_3.l1;
            MappingConfigDetailFragment.Companion.getClass();
            C1740706l0.LIZ(activity, uri, null);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.deb.moc.MappingConfigFragment$onViewCreated$2", "com_bytedance_android_live_browser_debug_mock_MappingConfigFragment$onViewCreated$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$16(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        String simpleName;
        FragmentActivity fragmentActivity = ((C1741706lA) aCListenerS17S0200000_3.l0).b;
        if (fragmentActivity != null) {
            String string = ((C1741906lC) aCListenerS17S0200000_3.l1).LIZIZ.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            C1741006l3.LIZ(fragmentActivity, string);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.deb.moc.HybridHistoryListAdapter$onBindViewHolder$6", "com_bytedance_android_live_browser_debug_mock_HybridHistoryListAdapter$onBindViewHolder$6_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$19(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        String simpleName;
        ((LiveBeautifyFragmentNew) aCListenerS17S0200000_3.l0).vV((BeautifyTemplate.BeautifyContentType) aCListenerS17S0200000_3.l1);
        ((LiveBeautifyFragmentNew) aCListenerS17S0200000_3.l0).changeView();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.ef.bea.LiveBeautifyFragmentNew$initTabMap$tabView$3$1", "com_bytedance_android_live_effect_beauty_LiveBeautifyFragmentNew$initTabMap$tabView$3$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        String simpleName;
        Function1<? super String, Unit> function1 = ((CarModelPresenter) aCListenerS17S0200000_3.l0).c;
        if (function1 != null) {
            function1.invoke(((CarAdaptComponent) aCListenerS17S0200000_3.l1).getUrl());
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.e.com.im.sk.pre.CarModelPresenter$updateCarInfo$2", "com_bytedance_android_ec_common_impl_sku_presenter_CarModelPresenter$updateCarInfo$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$21(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        String simpleName;
        Function1 function1 = (Function1) aCListenerS17S0200000_3.l0;
        if (function1 != null) {
            function1.invoke(((C1672106Zw) aCListenerS17S0200000_3.l1).b);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.kt.com.ka.v.secondleveltab.SecondLevelTabItemViewHolder$1", "com_bytedance_android_live_ktv_common_karaokestation_view_secondleveltab_SecondLevelTabItemViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$25(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        String simpleName;
        InterfaceC1768706pW interfaceC1768706pW = ((RecordEntranceDialog) aCListenerS17S0200000_3.l0).itemSelectedListener;
        if (interfaceC1768706pW != null) {
            C1768906pY c1768906pY = (C1768906pY) aCListenerS17S0200000_3.l1;
            Intrinsics.checkNotNull(view);
            interfaceC1768706pW.LIZ(c1768906pY, view);
        }
        ((RecordEntranceDialog) aCListenerS17S0200000_3.l0).dismiss();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.liverecord.RecordEntranceDialog$initView$1$1", "com_bytedance_android_livesdk_chatroom_liverecord_RecordEntranceDialog$initView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        String simpleName;
        Function1<? super String, Unit> function1 = ((CarModelPresenter) aCListenerS17S0200000_3.l0).c;
        if (function1 != null) {
            function1.invoke(((CarAdaptComponent) aCListenerS17S0200000_3.l1).getUrl());
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.e.com.im.sk.pre.CarModelPresenter$updateCarInfo$4$1", "com_bytedance_android_ec_common_impl_sku_presenter_CarModelPresenter$updateCarInfo$4$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$34(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        String simpleName;
        C078W c078wLJIIL;
        C078V c078v = (C078V) aCListenerS17S0200000_3.l0;
        if (c078v != null && (c078wLJIIL = c078v.LJIIL(((C1806206vZ) aCListenerS17S0200000_3.l1).a)) != null) {
            c078wLJIIL.onClick(view);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.to.loa.IMEntranceMoreDynamicLoader$MoreItemViewBinder$bindData$1", "com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_loader_IMEntranceMoreDynamicLoader$MoreItemViewBinder$bindData$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$35(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        String simpleName;
        InterfaceC1735506kA mItemSelectedListener = ((C1735606kB) aCListenerS17S0200000_3.l0).a.getMItemSelectedListener();
        if (mItemSelectedListener != null) {
            mItemSelectedListener.LIZ((C1734306jy) aCListenerS17S0200000_3.l1);
        }
        ((C1735606kB) aCListenerS17S0200000_3.l0).a.dismiss();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vs_.v.actionsheet.ReplayActionSheet$ActionSheetAdapter$onBindViewHolder$1", "com_bytedance_android_livesdk_chatroom_vs_base_view_actionsheet_ReplayActionSheet$ActionSheetAdapter$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$36(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        String simpleName = null;
        if (((PopupMenu.OnMenuItemClickListener) aCListenerS17S0200000_3.l0).onMenuItemClick(null)) {
            ((BottomSheetActionPickerDialog) aCListenerS17S0200000_3.l1).dismiss();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.com.BottomSheetActionPickerDialog$initViews$1$2", "com_bytedance_android_livesdk_common_BottomSheetActionPickerDialog$initViews$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$37(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        String simpleName;
        ((GiftMVIDetailView) aCListenerS17S0200000_3.l0).LJJIFFI(0);
        ((GiftMVIDetailView) aCListenerS17S0200000_3.l0).LJJ((Spannable) aCListenerS17S0200000_3.l1, "click");
        C1438100nPx c1438100nPx = ((GiftMVIDetailView) aCListenerS17S0200000_3.l0).LJIJJLI;
        if (c1438100nPx != null) {
            c1438100nPx.LIZLLL();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.di.v3.mvi.GiftMVIDetailView$showPopup$2$1", "com_bytedance_android_livesdk_gift_platform_business_dialog_v3_mviview_GiftMVIDetailView$showPopup$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$38(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        String simpleName;
        ((GiftMVIDetailView) aCListenerS17S0200000_3.l0).LJJIFFI(1);
        ((GiftMVIDetailView) aCListenerS17S0200000_3.l0).LJJ((Spannable) aCListenerS17S0200000_3.l1, "click");
        C1438100nPx c1438100nPx = ((GiftMVIDetailView) aCListenerS17S0200000_3.l0).LJIJJLI;
        if (c1438100nPx != null) {
            c1438100nPx.LIZLLL();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.di.v3.mvi.GiftMVIDetailView$createPopup$1$1", "com_bytedance_android_livesdk_gift_platform_business_dialog_v3_mviview_GiftMVIDetailView$createPopup$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$39(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        String simpleName;
        ((GiftMVIDetailView) aCListenerS17S0200000_3.l0).LJJIFFI(0);
        ((GiftMVIDetailView) aCListenerS17S0200000_3.l0).LJJ((Spannable) aCListenerS17S0200000_3.l1, "click");
        C1438100nPx c1438100nPx = ((GiftMVIDetailView) aCListenerS17S0200000_3.l0).LJIJJLI;
        if (c1438100nPx != null) {
            c1438100nPx.LIZLLL();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.di.v3.mvi.GiftMVIDetailView$showBgPopup$2$1", "com_bytedance_android_livesdk_gift_platform_business_dialog_v3_mviview_GiftMVIDetailView$showBgPopup$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        String simpleName;
        Function1<? super String, Unit> function1 = ((CarModelPresenter) aCListenerS17S0200000_3.l0).c;
        if (function1 != null) {
            function1.invoke(((CarAdaptComponent) aCListenerS17S0200000_3.l1).getUrl());
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.e.com.im.sk.pre.CarModelPresenter$updateCarInfo$5$1", "com_bytedance_android_ec_common_impl_sku_presenter_CarModelPresenter$updateCarInfo$5$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$40(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        String simpleName;
        ((GiftMVIDetailTopView) aCListenerS17S0200000_3.l0).LJJI(0);
        ((GiftMVIDetailTopView) aCListenerS17S0200000_3.l0).LJIL((Spannable) aCListenerS17S0200000_3.l1, "click");
        C1438100nPx c1438100nPx = ((GiftMVIDetailTopView) aCListenerS17S0200000_3.l0).LJIJJLI;
        if (c1438100nPx != null) {
            c1438100nPx.LIZLLL();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.di.v3.mvi.top.GiftMVIDetailTopView$showPopup$2$1", "com_bytedance_android_livesdk_gift_platform_business_dialog_v3_mviview_topview_GiftMVIDetailTopView$showPopup$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$41(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        String simpleName;
        ((GiftMVIDetailTopView) aCListenerS17S0200000_3.l0).LJJI(1);
        ((GiftMVIDetailTopView) aCListenerS17S0200000_3.l0).LJIL((Spannable) aCListenerS17S0200000_3.l1, "click");
        C1438100nPx c1438100nPx = ((GiftMVIDetailTopView) aCListenerS17S0200000_3.l0).LJIJJLI;
        if (c1438100nPx != null) {
            c1438100nPx.LIZLLL();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.di.v3.mvi.top.GiftMVIDetailTopView$createPopup$1$1", "com_bytedance_android_livesdk_gift_platform_business_dialog_v3_mviview_topview_GiftMVIDetailTopView$createPopup$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$42(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        String simpleName;
        ((GiftMVIDetailTopView) aCListenerS17S0200000_3.l0).LJJI(0);
        ((GiftMVIDetailTopView) aCListenerS17S0200000_3.l0).LJIL((Spannable) aCListenerS17S0200000_3.l1, "click");
        C1438100nPx c1438100nPx = ((GiftMVIDetailTopView) aCListenerS17S0200000_3.l0).LJIJJLI;
        if (c1438100nPx != null) {
            c1438100nPx.LIZLLL();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.di.v3.mvi.top.GiftMVIDetailTopView$showBgPopup$2$1", "com_bytedance_android_livesdk_gift_platform_business_dialog_v3_mviview_topview_GiftMVIDetailTopView$showBgPopup$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$46(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        String simpleName;
        InterfaceC1927207Zz outerClickListener;
        if (((ExtraRenderController) aCListenerS17S0200000_3.l0).LJFF.LJ && (outerClickListener = ((ExtraRenderShadowInteractView) aCListenerS17S0200000_3.l1).getOuterClickListener()) != null) {
            outerClickListener.LIZ(((ExtraRenderShadowInteractView) aCListenerS17S0200000_3.l1).d);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.pl.ext7.ExtraRenderShadowInteractView$2", "com_bytedance_android_livesdk_player_extrarender_ExtraRenderShadowInteractView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$48(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        String simpleName;
        InterfaceC1877807Gz interfaceC1877807Gz = ((C1877607Gx) aCListenerS17S0200000_3.l0).LIZIZ;
        if (interfaceC1877807Gz != null) {
            interfaceC1877807Gz.O4((RoomTicketMessage) aCListenerS17S0200000_3.l1);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.vsc.pai.abl.saleticket.TicketCardViewHolder$1", "com_bytedance_android_livesdk_vscore_impl_paidlive_ablity_saleticket_TicketCardViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$49(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        String simpleName;
        ((PlayerTipsTetris) aCListenerS17S0200000_3.l0).LJJJIL(8, ((C06N3) aCListenerS17S0200000_3.l1).LJ);
        Function0<Unit> function0 = ((C06N3) aCListenerS17S0200000_3.l1).LJI;
        if (function0 != null) {
            function0.invoke();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.w.playertips.PlayerTipsTetris$onChanged$1", "com_bytedance_android_livesdk_widget_playertips_PlayerTipsTetris$onChanged$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$50(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        String simpleName;
        ((PlayerTipsTetris) aCListenerS17S0200000_3.l0).LJJJIL(8, ((C06N3) aCListenerS17S0200000_3.l1).LJ);
        Function0<Unit> function0 = ((C06N3) aCListenerS17S0200000_3.l1).LJFF;
        if (function0 != null) {
            function0.invoke();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.w.playertips.PlayerTipsTetris$onChanged$2", "com_bytedance_android_livesdk_widget_playertips_PlayerTipsTetris$onChanged$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$52(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        String simpleName;
        C192340106l c192340106l = (C192340106l) aCListenerS17S0200000_3.l0;
        if (c192340106l.q && c192340106l.getIconRight().getVisibility() == 0) {
            ((Function0) aCListenerS17S0200000_3.l1).invoke();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.boo.an.BookAnchorSettingItem$toggleToContent$1", "com_bytedance_ies_ugc_aweme_book_anchor_BookAnchorSettingItem$toggleToContent$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$53(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        String simpleName;
        Function2<? super String, ? super Integer, Unit> function2 = ((C1878330ys0) aCListenerS17S0200000_3.l0).o;
        if (function2 != null) {
            function2.invoke("poi_ranks", Integer.valueOf(((C1878440ysB) aCListenerS17S0200000_3.l1).getTagIndex()));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.lo.hos.p.v.tem1.w.PoiHeadTagsTempoView$newTagView$3", "com_bytedance_locallife_host_poi_view_tempo_widget_PoiHeadTagsTempoView$newTagView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$54(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        String simpleName;
        Function2<? super String, ? super Integer, Unit> function2 = ((C1878330ys0) aCListenerS17S0200000_3.l0).o;
        if (function2 != null) {
            function2.invoke("honor_tags", Integer.valueOf(((C1878440ysB) aCListenerS17S0200000_3.l1).getTagIndex()));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.lo.hos.p.v.tem1.w.PoiHeadTagsTempoView$newTagView$5", "com_bytedance_locallife_host_poi_view_tempo_widget_PoiHeadTagsTempoView$newTagView$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$55(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View it) {
        C06UI c06ui = (C06UI) aCListenerS17S0200000_3.l0;
        Intrinsics.checkNotNullExpressionValue(it, "it");
        c06ui.LIZ(it, ((C0JCD) aCListenerS17S0200000_3.l1).getRecommendType());
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS17S0200000_3.toString() + ',' + it.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.v.OneRecommendGameView$show$1", "com_minigame_merge_miniapp_view_OneRecommendGameView$show$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$57(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        String simpleName;
        InterfaceC1651806Sb clickListener;
        aCListenerS17S0200000_3.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view) && (clickListener = ((PoiMallCardStyleNewInfoView) aCListenerS17S0200000_3.l0).getClickListener()) != null) {
            clickListener.c((PoiMallCardStruct) aCListenerS17S0200000_3.l1);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.fu.fee3.v.PoiMallCardStyleNewInfoView$bindView$1", "com_ss_android_ugc_aweme_bizmodule_fullfeed_feedCard_view_PoiMallCardStyleNewInfoView$bindView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$58(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        String simpleName;
        BrushPaintView brushPaintView = (BrushPaintView) ((BrushPanelView) aCListenerS17S0200000_3.l0).D1(R.id.cly);
        ((C1396130mKG) aCListenerS17S0200000_3.l1).LIZ.invoke(brushPaintView.getName(), brushPaintView.getData());
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bru.BrushPanelView$bindAction$1", "com_ss_android_ugc_aweme_brush_BrushPanelView$bindAction$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$59(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        String simpleName;
        BrushPaintView brushPaintView = (BrushPaintView) ((BrushPanelView) aCListenerS17S0200000_3.l0).D1(R.id.ceu);
        ((C1396130mKG) aCListenerS17S0200000_3.l1).LIZ.invoke(brushPaintView.getName(), brushPaintView.getData());
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bru.BrushPanelView$bindAction$2", "com_ss_android_ugc_aweme_brush_BrushPanelView$bindAction$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$60(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        String simpleName;
        BrushPaintView brushPaintView = (BrushPaintView) ((BrushPanelView) aCListenerS17S0200000_3.l0).D1(R.id.ci_);
        ((C1396130mKG) aCListenerS17S0200000_3.l1).LIZ.invoke(brushPaintView.getName(), brushPaintView.getData());
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bru.BrushPanelView$bindAction$3", "com_ss_android_ugc_aweme_brush_BrushPanelView$bindAction$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$61(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        String simpleName;
        BrushPaintView brushPaintView = (BrushPaintView) ((BrushPanelView) aCListenerS17S0200000_3.l0).D1(R.id.chr);
        ((C1396130mKG) aCListenerS17S0200000_3.l1).LIZ.invoke(brushPaintView.getName(), brushPaintView.getData());
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bru.BrushPanelView$bindAction$4", "com_ss_android_ugc_aweme_brush_BrushPanelView$bindAction$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$62(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        String simpleName;
        C20835016Yf c20835016Yf = (C20835016Yf) aCListenerS17S0200000_3.l0;
        if (c20835016Yf.q && c20835016Yf.getIconRight().getVisibility() == 0) {
            ((Function0) aCListenerS17S0200000_3.l1).invoke();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.an.ECCommonAnchorPublishSettingItem$toggleToContent$1", "com_ss_android_ugc_aweme_commerce_sdk_anchor_ECCommonAnchorPublishSettingItem$toggleToContent$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$63(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        String simpleName;
        C16Z7 c16z7 = (C16Z7) aCListenerS17S0200000_3.l0;
        if (c16z7.q && c16z7.getIconRight().getVisibility() == 0) {
            ((Function0) aCListenerS17S0200000_3.l1).invoke();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.an.ui.GeneralAnchorSettingItem$toggleToContent$1", "com_ss_android_ugc_aweme_commercialize_anchor_ui_GeneralAnchorSettingItem$toggleToContent$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$64(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        String simpleName;
        InterfaceC1642606On searchFlexItem = ((SearchFlexLayout) aCListenerS17S0200000_3.l0).getSearchFlexItem();
        Object tag = ((View) aCListenerS17S0200000_3.l1).getTag();
        Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type kotlin.Int");
        searchFlexItem.onClick(((Integer) tag).intValue());
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.w.SearchFlexLayout$addGridsAllChildView$imageView$1$1", "com_ss_android_ugc_aweme_discover_widget_SearchFlexLayout$addGridsAllChildView$imageView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$65(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        String simpleName;
        InterfaceC1642606On searchFlexItem = ((SearchFlexLayout) aCListenerS17S0200000_3.l0).getSearchFlexItem();
        Object tag = ((View) aCListenerS17S0200000_3.l1).getTag();
        Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type kotlin.Int");
        searchFlexItem.onClick(((Integer) tag).intValue());
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.w.SearchFlexLayout$changeToGridsStyle$childView$1$1", "com_ss_android_ugc_aweme_discover_widget_SearchFlexLayout$changeToGridsStyle$childView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$66(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        String simpleName;
        ((C2190401AhH) aCListenerS17S0200000_3.l0).v.LL((SongListInfo) aCListenerS17S0200000_3.l1);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.an.PublishPlaylistAdapter$PublishPlaylistViewHolder$bind$2", "com_ss_android_ugc_aweme_dsp_anchor_PublishPlaylistAdapter$PublishPlaylistViewHolder$bind$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$67(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        String simpleName;
        ((C2190401AhH) aCListenerS17S0200000_3.l0).v.S1((SongListInfo) aCListenerS17S0200000_3.l1);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.an.PublishPlaylistAdapter$PublishPlaylistViewHolder$bind$3$1", "com_ss_android_ugc_aweme_dsp_anchor_PublishPlaylistAdapter$PublishPlaylistViewHolder$bind$3$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$68(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        String simpleName;
        C20836616Yv c20836616Yv = (C20836616Yv) aCListenerS17S0200000_3.l0;
        if (c20836616Yv.q && c20836616Yv.getIconRight().getVisibility() == 0) {
            ((Function0) aCListenerS17S0200000_3.l1).invoke();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.en.mar9.pu.EnterpriseMarketingToolPublishSettingItem$toggleToContent$1", "com_ss_android_ugc_aweme_enterprise_marketingtools_publish_EnterpriseMarketingToolPublishSettingItem$toggleToContent$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$7(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        String strLIZ;
        C1866607Cr c1866607Cr = (C1866607Cr) aCListenerS17S0200000_3.l0;
        String simpleName = null;
        if (c1866607Cr != null) {
            strLIZ = c1866607Cr.LIZ();
        } else {
            strLIZ = null;
        }
        ((LiveLocalLifeGrouponPermissionDialog) aCListenerS17S0200000_3.l1).onOptionClick("talent", strLIZ);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ2 = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.di.LiveLocalLifeGrouponPermissionDialog$view$1$1$1", "com_bytedance_android_live_broadcast_dialog_LiveLocalLifeGrouponPermissionDialog$view$1$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$70(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        String simpleName;
        aCListenerS17S0200000_3.getClass();
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            ((AbstractC2247781Crd) aCListenerS17S0200000_3.l0).LJIIJJI((DynamicAreaInfoResponse) aCListenerS17S0200000_3.l1);
            ((AbstractC2247781Crd) aCListenerS17S0200000_3.l0).LJIIIIZZ();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fou.dyn28.BaseDynamicAreaView$setJumpAction$1", "com_ss_android_ugc_aweme_im_business_chat_foundation_dynamicarea_BaseDynamicAreaView$setJumpAction$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$71(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        String simpleName;
        C1798806uN c1798806uN;
        aCListenerS17S0200000_3.getClass();
        if (!C1373505Ja.LIZIZ(view, 1200) && (c1798806uN = ((C1798606uL) aCListenerS17S0200000_3.l0).c) != null) {
            ((C06U7) aCListenerS17S0200000_3.l1).LIZ(c1798806uN);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.con27.inp.ans.InputAnswerViewHolder$1", "com_ss_android_ugc_aweme_im_consult_input_answer_InputAnswerViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$72(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        AbstractC1140420ffp abstractC1140420ffp;
        InterfaceC1657406Uf interfaceC1657406Uf = ((C1140410ffo) aCListenerS17S0200000_3.l0).b;
        Object tag = ((View) aCListenerS17S0200000_3.l1).getTag();
        String simpleName = null;
        if (tag instanceof AbstractC1140420ffp) {
            abstractC1140420ffp = (AbstractC1140420ffp) tag;
        } else {
            abstractC1140420ffp = null;
        }
        interfaceC1657406Uf.LIZ(abstractC1140420ffp);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.dis6.di.op.IMPwdShareAdapter$onCreateViewHolder$1$1", "com_ss_android_ugc_aweme_im_group_impl_business_dispatch_dialog_opt_IMPwdShareAdapter$onCreateViewHolder$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$77(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        String simpleName;
        C06RF c06rf = ((LunaMusicDetailHeadMainMusicView) aCListenerS17S0200000_3.l0).c;
        if (c06rf != null) {
            Intrinsics.checkNotNull(view);
            LunaAuthorStruct lunaAuthorInfo = ((MusicDiversion) aCListenerS17S0200000_3.l1).getLunaAuthorInfo();
            if (lunaAuthorInfo == null) {
                lunaAuthorInfo = new LunaAuthorStruct();
            }
            c06rf.LJIIJ(view, lunaAuthorInfo);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.v2.he.LunaMusicDetailHeadMainMusicView$bindDiversionMusicAuthorInfo$1", "com_ss_android_ugc_aweme_music_v2_header_LunaMusicDetailHeadMainMusicView$bindDiversionMusicAuthorInfo$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$78(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        String simpleName;
        C06RF c06rf = ((LunaMusicDetailHeadMainMusicView) aCListenerS17S0200000_3.l0).c;
        if (c06rf != null) {
            Intrinsics.checkNotNull(view);
            c06rf.LJIIIZ(view, (Music) aCListenerS17S0200000_3.l1, true);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.v2.he.LunaMusicDetailHeadMainMusicView$bindDiversionMusicTitle$2", "com_ss_android_ugc_aweme_music_v2_header_LunaMusicDetailHeadMainMusicView$bindDiversionMusicTitle$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$79(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        String simpleName;
        C06RF c06rf = ((LunaMusicDetailHeadMainMusicView) aCListenerS17S0200000_3.l0).c;
        if (c06rf != null) {
            Intrinsics.checkNotNull(view);
            c06rf.LJIIL(view, (MusicChartRankInfo) aCListenerS17S0200000_3.l1);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.v2.he.LunaMusicDetailHeadMainMusicView$bindMusicRankInfo$1", "com_ss_android_ugc_aweme_music_v2_header_LunaMusicDetailHeadMainMusicView$bindMusicRankInfo$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$8(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        String strLIZ;
        LiveLocalLifeGrouponPermissionDialog liveLocalLifeGrouponPermissionDialog = (LiveLocalLifeGrouponPermissionDialog) aCListenerS17S0200000_3.l0;
        C1866607Cr c1866607Cr = (C1866607Cr) aCListenerS17S0200000_3.l1;
        String simpleName = null;
        if (c1866607Cr != null) {
            strLIZ = c1866607Cr.LIZ();
        } else {
            strLIZ = null;
        }
        liveLocalLifeGrouponPermissionDialog.onOptionClick("businessman", strLIZ);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ2 = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.di.LiveLocalLifeGrouponPermissionDialog$view$1$2$1", "com_bytedance_android_live_broadcast_dialog_LiveLocalLifeGrouponPermissionDialog$view$1$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$80(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        String simpleName;
        C06RF c06rf = ((LunaMusicDetailHeadMainMusicView) aCListenerS17S0200000_3.l0).c;
        if (c06rf != null) {
            Intrinsics.checkNotNull(view);
            c06rf.LJIIIZ(view, (Music) aCListenerS17S0200000_3.l1, false);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.v2.he.LunaMusicDetailHeadMainMusicView$bindUnifiedMusicTitle$1$1", "com_ss_android_ugc_aweme_music_v2_header_LunaMusicDetailHeadMainMusicView$bindUnifiedMusicTitle$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$81(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        String simpleName;
        C16Z9 c16z9 = (C16Z9) aCListenerS17S0200000_3.l0;
        if (c16z9.q && c16z9.getIconRight().getVisibility() == 0) {
            ((Function0) aCListenerS17S0200000_3.l1).invoke();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.an.goo.pu.EditGoodsAnchorSettingItem$toggleToContent$1", "com_ss_android_ugc_aweme_poi_anchor_goods_publish_EditGoodsAnchorSettingItem$toggleToContent$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$84(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        String simpleName;
        InterfaceC1642506Om searchFlexItem = ((SchoolDetailFlexLayout) aCListenerS17S0200000_3.l0).getSearchFlexItem();
        Object tag = ((View) aCListenerS17S0200000_3.l1).getTag();
        Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type kotlin.Int");
        searchFlexItem.onClick(((Integer) tag).intValue());
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sch.de.ui.SchoolDetailFlexLayout$addGridsAllChildView$imageView$1$1", "com_ss_android_ugc_aweme_school_detail_ui_SchoolDetailFlexLayout$addGridsAllChildView$imageView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$85(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        String simpleName;
        InterfaceC1642506Om searchFlexItem = ((SchoolDetailFlexLayout) aCListenerS17S0200000_3.l0).getSearchFlexItem();
        Object tag = ((View) aCListenerS17S0200000_3.l1).getTag();
        Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type kotlin.Int");
        searchFlexItem.onClick(((Integer) tag).intValue());
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sch.de.ui.SchoolDetailFlexLayout$changeToGridsStyle$childView$1$1", "com_ss_android_ugc_aweme_school_detail_ui_SchoolDetailFlexLayout$changeToGridsStyle$childView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$86(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        String jumpSchema;
        ECSearchLiveShopCardViewHolder eCSearchLiveShopCardViewHolder = (ECSearchLiveShopCardViewHolder) aCListenerS17S0200000_3.l0;
        LiveInnerShopInfo liveInnerShopInfo = (LiveInnerShopInfo) aCListenerS17S0200000_3.l1;
        String simpleName = null;
        if (liveInnerShopInfo != null) {
            jumpSchema = liveInnerShopInfo.getJumpSchema();
        } else {
            jumpSchema = null;
        }
        eCSearchLiveShopCardViewHolder.k2(jumpSchema);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.res.vie.ECSearchLiveShopCardViewHolder$bindFlagShipShopView$1", "com_ss_android_ugc_aweme_search_common_result_viewholder_ECSearchLiveShopCardViewHolder$bindFlagShipShopView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$87(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        String jumpSchema;
        ECSearchLiveShopCardViewHolder eCSearchLiveShopCardViewHolder = (ECSearchLiveShopCardViewHolder) aCListenerS17S0200000_3.l0;
        LiveInnerShopInfo liveInnerShopInfo = (LiveInnerShopInfo) aCListenerS17S0200000_3.l1;
        String simpleName = null;
        if (liveInnerShopInfo != null) {
            jumpSchema = liveInnerShopInfo.getJumpSchema();
        } else {
            jumpSchema = null;
        }
        eCSearchLiveShopCardViewHolder.k2(jumpSchema);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.res.vie.ECSearchLiveShopCardViewHolder$bindShakeDrillShopView$1", "com_ss_android_ugc_aweme_search_common_result_viewholder_ECSearchLiveShopCardViewHolder$bindShakeDrillShopView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$88(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        String jumpSchema;
        ECSearchLiveShopCardViewHolder eCSearchLiveShopCardViewHolder = (ECSearchLiveShopCardViewHolder) aCListenerS17S0200000_3.l0;
        LiveInnerWindowInfo liveInnerWindowInfo = (LiveInnerWindowInfo) aCListenerS17S0200000_3.l1;
        String simpleName = null;
        if (liveInnerWindowInfo != null) {
            jumpSchema = liveInnerWindowInfo.getJumpSchema();
        } else {
            jumpSchema = null;
        }
        eCSearchLiveShopCardViewHolder.k2(jumpSchema);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.res.vie.ECSearchLiveShopCardViewHolder$bindTalentWindowView$1", "com_ss_android_ugc_aweme_search_common_result_viewholder_ECSearchLiveShopCardViewHolder$bindTalentWindowView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$89(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick(((SearchAiFeedPauseEntrancePresenter) aCListenerS17S0200000_3.l0).LIZ)) {
            ((SearchAiFeedPauseEntrancePresenter) aCListenerS17S0200000_3.l0).LIZ((C20350914dM) aCListenerS17S0200000_3.l1, "click_input");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ent.si.mod.inp.SearchAiFeedPauseEntrancePresenter$initListener$1", "com_ss_android_ugc_aweme_search_entrance_sidebar_module_input_SearchAiFeedPauseEntrancePresenter$initListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$90(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) ((SearchAiFeedPauseEntrancePresenter) aCListenerS17S0200000_3.l0).LIZJ.getValue())) {
            ((SearchAiFeedPauseEntrancePresenter) aCListenerS17S0200000_3.l0).LIZ((C20350914dM) aCListenerS17S0200000_3.l1, "click_arrow");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ent.si.mod.inp.SearchAiFeedPauseEntrancePresenter$initListener$2", "com_ss_android_ugc_aweme_search_entrance_sidebar_module_input_SearchAiFeedPauseEntrancePresenter$initListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$91(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        String simpleName;
        C20835716Ym c20835716Ym = (C20835716Ym) aCListenerS17S0200000_3.l0;
        if (c20835716Ym.q && c20835716Ym.getIconRight().getVisibility() == 0) {
            ((Function0) aCListenerS17S0200000_3.l1).invoke();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.AnchorPublishSettingItem$toggleToContent$1", "com_ss_android_ugc_aweme_shortvideo_ui_AnchorPublishSettingItem$toggleToContent$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$92(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        String simpleName;
        C1339000kq7.LIZIZ(((C0BU3) aCListenerS17S0200000_3.l0).itemView.getContext(), (NewFaceStickerBean) aCListenerS17S0200000_3.l1, "click_collection_prop");
        C1289670jYY.LJ = Integer.valueOf(LikeCollectionType.COLLECTION_PROP.getType());
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.ext.pr.vie.EffectTemplateCollectionViewHolder$bindEffect$3", "com_ss_android_ugc_aweme_tools_external_profile_viewholder_EffectTemplateCollectionViewHolder$bindEffect$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$93(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        String simpleName;
        Context context = ((C0BU3) aCListenerS17S0200000_3.l0).itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C433360GsF.LIZ(context, (NewFaceStickerBean) aCListenerS17S0200000_3.l1, "collection_sticker_and_mv");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.ext.pr.vie.EffectTemplateCollectionViewHolder$bindEffect$4", "com_ss_android_ugc_aweme_tools_external_profile_viewholder_EffectTemplateCollectionViewHolder$bindEffect$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$94(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        String simpleName;
        InterfaceC1652406Sh interfaceC1652406Sh;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS17S0200000_3.l0) && (interfaceC1652406Sh = ((C1385980m3t) aCListenerS17S0200000_3.l1).b) != null) {
            interfaceC1652406Sh.LIZJ(0);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.to.ImStorySendMediaBaseScene$initViewInner$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_gamora_editor_toolbar_ImStorySendMediaBaseScene$initViewInner$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$95(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        String simpleName;
        InterfaceC1652406Sh interfaceC1652406Sh;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS17S0200000_3.l0) && (interfaceC1652406Sh = ((C1385980m3t) aCListenerS17S0200000_3.l1).b) != null) {
            interfaceC1652406Sh.LIZJ(0);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.to.ImStorySendMediaBaseScene$initViewInner$$inlined$setDebounceClickListener$2", "com_ss_android_ugc_gamora_editor_toolbar_ImStorySendMediaBaseScene$initViewInner$$inlined$setDebounceClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$97(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        String simpleName;
        InterfaceC1658806Ut titleWrap;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS17S0200000_3.l0) && (titleWrap = ((BulletCommonTitleBar) aCListenerS17S0200000_3.l1).getTitleWrap()) != null) {
            titleWrap.LJJII();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.vie3.BulletCommonTitleBar$initRightButton$$inlined$setDebounceClickListener$2", "com_ss_android_ugc_aweme_bullet_views_BulletCommonTitleBar$initRightButton$$inlined$setDebounceClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$98(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        String simpleName;
        Function1 function1;
        C0FTY c0fty = ((C0FX1) aCListenerS17S0200000_3.l0).d;
        if (c0fty != null && (function1 = (Function1) aCListenerS17S0200000_3.l1) != null) {
            function1.invoke(c0fty);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.mod.ses.vie.RecommendDataViewHolder$3", "com_ss_android_ugc_aweme_im_sdk_module_session_viewholder_RecommendDataViewHolder$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$0(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        String simpleName;
        String string = ((EditText) aCListenerS17S0200000_3.l0).getText().toString();
        if (!TextUtils.isEmpty(string)) {
            final C913880ZmR c913880ZmR = (C913880ZmR) aCListenerS17S0200000_3.l1;
            c913880ZmR.getClass();
            ImageLoader.LJIJI(string, Integer.parseInt(C913880ZmR.j.getText().toString()), Integer.parseInt(C913880ZmR.k.getText().toString()), new InterfaceC1611690rvw() { // from class: X.06rm
                @Override // X.InterfaceC1611690rvw
                public final void onFailed() {
                    ToastUtil.centerToast("image download failed ");
                }

                @Override // X.InterfaceC1611690rvw
                public final void onSuccess(Bitmap bitmap) {
                    if (bitmap != null) {
                        ToastUtil.centerToast("image download success");
                        C913880ZmR c913880ZmR2 = c913880ZmR;
                        c913880ZmR2.a = bitmap;
                        c913880ZmR2.e.setImageBitmap(bitmap);
                    }
                }
            });
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.ai.im.dev2.VisionDebugView$1", "com_bytedance_android_live_ai_impl_devtools_VisionDebugView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$10(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        String str;
        String simpleName;
        if (!((C1904207Rd) aCListenerS17S0200000_3.l0).l) {
            if (!StringsKt__StringsKt.isBlank(r1.f1254m)) {
                UIToastUtil.showTextToast$default(UIToastUtil.LIZ, C1621630sBy.LJI(), ((C1904207Rd) aCListenerS17S0200000_3.l0).f1254m, 0, true, false, 16, (Object) null);
            }
        } else {
            boolean z = !((C07RT) aCListenerS17S0200000_3.l1).e.isChecked();
            if (!((C1904207Rd) aCListenerS17S0200000_3.l0).LIZJ(z)) {
                ((C07RT) aCListenerS17S0200000_3.l1).e.setChecked(z);
            }
            ((C1904207Rd) aCListenerS17S0200000_3.l0).LIZLLL((C07RT) aCListenerS17S0200000_3.l1, z);
            C1904207Rd c1904207Rd = (C1904207Rd) aCListenerS17S0200000_3.l0;
            if (z) {
                str = "on";
            } else {
                str = "off";
            }
            c1904207Rd.LIZIZ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("click_status", str)));
            ((C1904207Rd) aCListenerS17S0200000_3.l0).LIZ();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.to.bin1.PreviewSwitchSettingItemBinder$onBindViewHolder$4", "com_bytedance_android_live_broadcast_toolbar_binding_PreviewSwitchSettingItemBinder$onBindViewHolder$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$11(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        String simpleName;
        EditText editText = (EditText) ((MappingConfigDetailFragment) aCListenerS17S0200000_3.l0)._$_findCachedViewById(R.id.qhv);
        if (editText != null) {
            MappingConfigDetailFragment mappingConfigDetailFragment = (MappingConfigDetailFragment) aCListenerS17S0200000_3.l0;
            Uri uri = (Uri) aCListenerS17S0200000_3.l1;
            try {
                Uri.parse(editText.getText().toString());
                Map<String, String> map = C1741206l5.LIZ;
                ((HashMap) map).put(C1740906l2.LIZ(uri), editText.getText().toString());
                PluginProperty<Map<String, String>> pluginProperty = LivePluginProperties.LIVE_GIFT_LYNX_MAPPING;
                pluginProperty.getClass();
                C289910BHu.LJ(pluginProperty, map);
                ToastUtil.systemToast(mappingConfigDetailFragment.getActivity(), "保存成功");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.deb.moc.MappingConfigDetailFragment$onViewCreated$2", "com_bytedance_android_live_browser_debug_mock_MappingConfigDetailFragment$onViewCreated$2__onClick$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(mappingConfigDetailFragment.getActivity(), "输入的正确的url,error:" + e.getMessage(), 0));
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200000_3.toString());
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
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.bro1.deb.moc.MappingConfigDetailFragment$onViewCreated$2", "com_bytedance_android_live_browser_debug_mock_MappingConfigDetailFragment$onViewCreated$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$13(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        String simpleName;
        FragmentActivity fragmentActivity = ((C1741706lA) aCListenerS17S0200000_3.l0).b;
        if (fragmentActivity != null) {
            C1741906lC c1741906lC = (C1741906lC) aCListenerS17S0200000_3.l1;
            C1740806l1 c1740806l1 = MappingConfigFragment.Companion;
            Uri originUri = c1741906lC.LIZIZ;
            c1740806l1.getClass();
            Intrinsics.checkNotNullParameter(originUri, "originUri");
            Bundle bundle = new Bundle();
            MappingConfigFragment mappingConfigFragment = new MappingConfigFragment();
            bundle.putParcelable("origin_uri", originUri);
            mappingConfigFragment.setArguments(bundle);
            LiveDialogFragment.Companion.getClass();
            C13472058x.LIZ(fragmentActivity, mappingConfigFragment);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.deb.moc.HybridHistoryListAdapter$onBindViewHolder$2", "com_bytedance_android_live_browser_debug_mock_HybridHistoryListAdapter$onBindViewHolder$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$14(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        String simpleName;
        FragmentActivity fragmentActivity = ((C1741706lA) aCListenerS17S0200000_3.l0).b;
        if (fragmentActivity != null) {
            C1741906lC c1741906lC = (C1741906lC) aCListenerS17S0200000_3.l1;
            C1741606l9 c1741606l9 = DebugLocalFragment.Companion;
            Uri originUri = c1741906lC.LIZIZ;
            c1741606l9.getClass();
            Intrinsics.checkNotNullParameter(originUri, "originUri");
            Bundle bundle = new Bundle();
            DebugLocalFragment debugLocalFragment = new DebugLocalFragment();
            bundle.putParcelable("ARG_ORIGIN_URI", originUri);
            debugLocalFragment.setArguments(bundle);
            LiveDialogFragment.Companion.getClass();
            C13472058x.LIZ(fragmentActivity, debugLocalFragment);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.deb.moc.HybridHistoryListAdapter$onBindViewHolder$3", "com_bytedance_android_live_browser_debug_mock_HybridHistoryListAdapter$onBindViewHolder$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$15(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        String simpleName;
        ILiveService liveService;
        aCListenerS17S0200000_3.getClass();
        C937190aO2.LIZIZ(C1741106l4.LIZ, "true");
        Uri uri = Uri.parse(((C1741906lC) aCListenerS17S0200000_3.l0).LIZIZ.toString());
        FragmentActivity fragmentActivity = ((C1741706lA) aCListenerS17S0200000_3.l1).b;
        if (fragmentActivity != null && (liveService = TTLiveService.getLiveService()) != null) {
            liveService.handleSchema(fragmentActivity, uri);
        }
        Map<String, String> mapLIZ = LivePluginProperties.LIVE_LYNX_PAGE_HISTORY_DEBUG.LIZ();
        Intrinsics.checkNotNull(uri);
        mapLIZ.put(C1740906l2.LIZ(uri), uri.toString());
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.deb.moc.HybridHistoryListAdapter$onBindViewHolder$4", "com_bytedance_android_live_browser_debug_mock_HybridHistoryListAdapter$onBindViewHolder$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$17(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        aCListenerS17S0200000_3.getClass();
        String simpleName = null;
        try {
            Uri uri = Uri.parse(((C06SQ) aCListenerS17S0200000_3.l0).LIZ);
            C1740706l0 c1740706l0 = MappingConfigDetailFragment.Companion;
            C1676306ac c1676306ac = (C1676306ac) aCListenerS17S0200000_3.l1;
            FragmentActivity fragmentActivity = c1676306ac.b;
            Uri uri2 = c1676306ac.c;
            c1740706l0.getClass();
            C1740706l0.LIZ(fragmentActivity, uri2, uri);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.deb.moc.MappingConfigAdapter$onBindViewHolder$1", "com_bytedance_android_live_browser_debug_mock_MappingConfigAdapter$onBindViewHolder$1__onClick$___twin___", "java/lang/Exception", ProfileManager.VERSION);
            C1740706l0 c1740706l02 = MappingConfigDetailFragment.Companion;
            C1676306ac c1676306ac2 = (C1676306ac) aCListenerS17S0200000_3.l1;
            FragmentActivity fragmentActivity2 = c1676306ac2.b;
            Uri uri3 = c1676306ac2.c;
            c1740706l02.getClass();
            C1740706l0.LIZ(fragmentActivity2, uri3, null);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200000_3.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.bro1.deb.moc.MappingConfigAdapter$onBindViewHolder$1", "com_bytedance_android_live_browser_debug_mock_MappingConfigAdapter$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$18(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        DataCenter dataCenter;
        aCListenerS17S0200000_3.getClass();
        C2359291HGy.LIZLLL().sendLog("livesdk_leave_icon_click", (Map) aCListenerS17S0200000_3.l0, IRoom.class, C274780Aj3.class);
        MiddlewareBaseLayerContext middlewareBaseLayerContext = (MiddlewareBaseLayerContext) ((RoomCloseWidget) aCListenerS17S0200000_3.l1).LJJIJIIJI();
        String simpleName = null;
        if (middlewareBaseLayerContext != null) {
            dataCenter = middlewareBaseLayerContext.getDataCenter();
        } else {
            dataCenter = null;
        }
        new ACListenerS41S0100000_3(dataCenter, 34).onClick(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.com47.im.com7.clo51.RoomCloseWidget$configCloseBtnClick$1", "com_bytedance_android_live_componentsmarket_impl_components_close_RoomCloseWidget$configCloseBtnClick$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$20(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        AigcKeywordItemView aigcKeywordItemView;
        HorizontalScrollItemSelector horizontalScrollItemSelector = (HorizontalScrollItemSelector) aCListenerS17S0200000_3.l0;
        int i = horizontalScrollItemSelector.d;
        String simpleName = null;
        if (i >= 0 && i < ((ArrayList) horizontalScrollItemSelector.c).size()) {
            if (((HorizontalScrollItemSelector) aCListenerS17S0200000_3.l0).d != ((AigcKeywordItemView) aCListenerS17S0200000_3.l1).getPosition()) {
                View childAt = ((HorizontalScrollItemSelector) aCListenerS17S0200000_3.l0).getContainerLinearLayout().getChildAt(((HorizontalScrollItemSelector) aCListenerS17S0200000_3.l0).d);
                if ((childAt instanceof AigcKeywordItemView) && (aigcKeywordItemView = (AigcKeywordItemView) childAt) != null) {
                    aigcKeywordItemView.setSelectStatus(false);
                }
                HorizontalScrollItemSelector horizontalScrollItemSelector2 = (HorizontalScrollItemSelector) aCListenerS17S0200000_3.l0;
                AigcKeywordItemView aigcKeywordItemView2 = (AigcKeywordItemView) aCListenerS17S0200000_3.l1;
                horizontalScrollItemSelector2.getClass();
                aigcKeywordItemView2.setSelectStatus(true);
                horizontalScrollItemSelector2.d = aigcKeywordItemView2.getPosition();
                InterfaceC1661006Vp interfaceC1661006Vp = horizontalScrollItemSelector2.e;
                if (interfaceC1661006Vp != null) {
                    interfaceC1661006Vp.LIZ();
                }
            }
        } else {
            HorizontalScrollItemSelector horizontalScrollItemSelector3 = (HorizontalScrollItemSelector) aCListenerS17S0200000_3.l0;
            AigcKeywordItemView aigcKeywordItemView3 = (AigcKeywordItemView) aCListenerS17S0200000_3.l1;
            horizontalScrollItemSelector3.getClass();
            aigcKeywordItemView3.setSelectStatus(true);
            horizontalScrollItemSelector3.d = aigcKeywordItemView3.getPosition();
            InterfaceC1661006Vp interfaceC1661006Vp2 = horizontalScrollItemSelector3.e;
            if (interfaceC1661006Vp2 != null) {
                interfaceC1661006Vp2.LIZ();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.ef.st.ui.aig.HorizontalScrollItemSelector$setKeywordList$keywordView$1$1", "com_bytedance_android_live_effect_sticker_ui_aigc_HorizontalScrollItemSelector$setKeywordList$keywordView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$22(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        String simpleName = null;
        InterfaceC1684206bt interfaceC1684206bt = (InterfaceC1684206bt) ((TopLeftActivityBannerWidget) aCListenerS17S0200000_3.l0).dataCenter.get("data_in_room_banner_manager", (String) null);
        if (interfaceC1684206bt != null) {
            Context context = ((TopLeftActivityBannerWidget) aCListenerS17S0200000_3.l0).context;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            interfaceC1684206bt.LIZIZ(context, (IBannerInRoom) aCListenerS17S0200000_3.l1);
        }
        ((TopLeftActivityBannerWidget) aCListenerS17S0200000_3.l0).Ig(String.valueOf(((IBannerInRoom) aCListenerS17S0200000_3.l1).getId()), "live_banner_click");
        UIUtils.setViewVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((TopLeftActivityBannerWidget) aCListenerS17S0200000_3.l0).contentView, R.id.eke), 8);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.r.dis.TopLeftActivityBannerWidget$loadStaticBanners$1$2", "com_bytedance_android_live_room_discovery_TopLeftActivityBannerWidget$loadStaticBanners$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$23(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        String simpleName;
        String str;
        Map<String, String> map;
        String cardJumpUrl = ((EcomWindowRankGuideCardData) aCListenerS17S0200000_3.l0).getCardJumpUrl();
        if (cardJumpUrl != null) {
            LiveEndTitleWidget liveEndTitleWidget = (LiveEndTitleWidget) aCListenerS17S0200000_3.l1;
            liveEndTitleWidget.Dh("click_store_entrance");
            Uri.Builder builderBuildUpon = Uri.parse(cardJumpUrl).buildUpon();
            ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
            if (filter == null || (map = filter.getMap()) == null || (str = map.get("enter_from_merge")) == null) {
                str = "";
            }
            Uri uriBuild = builderBuildUpon.appendQueryParameter("store_source_page", str).appendQueryParameter("store_group_type", "live").build();
            IMiddlewareHostAction iMiddlewareHostAction = (IMiddlewareHostAction) ServiceManager.getService(IMiddlewareHostAction.class);
            if (iMiddlewareHostAction != null) {
                iMiddlewareHostAction.handleSchema(liveEndTitleWidget.context, uriBuild.toString(), new Bundle());
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.end.LiveEndTitleWidget$bindEndInfoForWindowRank$7", "com_bytedance_android_livesdk_chatroom_end_LiveEndTitleWidget$bindEndInfoForWindowRank$7_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$24(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        String strRelease;
        String simpleName;
        aCListenerS17S0200000_3.getClass();
        MiddlewareLiveLogger.inst().sendLog("livesdk_finish_replay_entrance_click", Room.class, C274780Aj3.class);
        if (StringUtils.isEmpty(((LiveEndingReplayInfo) aCListenerS17S0200000_3.l0).getItemId())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sslocal://webcast_room?replay_id=");
            sb.append(((LiveEndingReplayInfo) aCListenerS17S0200000_3.l0).getEpisodeId());
            strRelease = StringBuilderCache.release(sb);
        } else {
            strRelease = String.format("snssdk1128://aweme/detail/%s", Arrays.copyOf(new Object[]{((LiveEndingReplayInfo) aCListenerS17S0200000_3.l0).getItemId()}, 1));
            Intrinsics.checkNotNullExpressionValue(strRelease, "format(...)");
        }
        ((IMiddlewareHostAction) ServiceManager.LJIIJ(IMiddlewareHostAction.class)).handleSchema(((LiveEndTitleWidget) aCListenerS17S0200000_3.l1).context, strRelease, new Bundle());
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS17S0200000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.end.LiveEndTitleWidget$renderReplayInfo$2", "com_bytedance_android_livesdk_chatroom_end_LiveEndTitleWidget$renderReplayInfo$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$26(Y.ACListenerS17S0200000_3 r4, android.view.View r5) {
        /*
            r4.getClass()
            X.06xd r0 = X.C06JH.LIZ()
            r3 = 1
            if (r0 == 0) goto L2b
            com.bytedance.android.livesdkapi.depend.model.live.episode.main.IMainEpisode r0 = r0.LIZ()
            if (r0 == 0) goto L2b
            boolean r0 = r0.isPaidReplay()
            if (r0 != r3) goto L2b
        L16:
            X.06xf r2 = X.C1704906fE.LIZJ()
            if (r2 == 0) goto L51
            java.lang.Object r0 = r4.l0
            com.bytedance.android.livesdk.chatroom.replay.element.ReplayOrientationControlWidget r0 = (com.bytedance.android.livesdk.chatroom.replay.element.ReplayOrientationControlWidget) r0
            com.bytedance.ies.sdk.widgets.DataCenter r1 = r0.dataCenter
            com.bytedance.android.livesdk.vscore_api.paid.PaidInteractEntry r0 = com.bytedance.android.livesdk.vscore_api.paid.PaidInteractEntry.CONTROL_ENTRY_LANDSCAPE
            boolean r0 = r2.LJIJ(r1, r0)
            if (r0 != 0) goto L51
            goto L80
        L2b:
            X.06xd r0 = X.C06JH.LIZ()
            if (r0 == 0) goto L3e
            com.bytedance.android.livesdkapi.depend.model.live.episode.main.IMainEpisode r0 = r0.LIZ()
            if (r0 == 0) goto L3e
            boolean r0 = r0.isPaidCameraReplay()
            if (r0 != r3) goto L3e
            goto L16
        L3e:
            X.06xd r0 = X.C06JH.LIZ()
            if (r0 == 0) goto L70
            com.bytedance.android.livesdkapi.depend.model.live.episode.main.IMainEpisode r0 = r0.LIZ()
            if (r0 == 0) goto L70
            boolean r0 = r0.isPrivilegeCameraReplay()
            if (r0 != r3) goto L70
            goto L16
        L51:
            java.lang.Object r0 = r4.l1
            com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext r0 = (com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext) r0
            if (r0 == 0) goto L70
            X.06ep r0 = r0.el1()
            if (r0 == 0) goto L70
            java.lang.Object r2 = r0.getValue()
            X.06jg r2 = (X.InterfaceC1732506jg) r2
            if (r2 == 0) goto L70
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            boolean r0 = r2.LIZJ(r0, r1, r3)
            if (r0 != r3) goto L70
            goto L80
        L70:
            java.lang.Object r2 = r4.l0
            com.bytedance.android.livesdk.chatroom.replay.element.ReplayOrientationControlWidget r2 = (com.bytedance.android.livesdk.chatroom.replay.element.ReplayOrientationControlWidget) r2
            android.view.View r1 = r2.contentView
            if (r1 == 0) goto L80
            X.06bG r0 = new X.06bG
            r0.<init>()
            t.TimonTransmit.android_view_View_post(r1, r0)
        L80:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> Lcf
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> Lcf
            if (r0 == 0) goto Ldb
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> Lcf
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> Lcf
            if (r0 == 0) goto Ldb
            java.lang.String r3 = defpackage.v2.LIZ()     // Catch: java.lang.Exception -> Lcf
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Lcf
            r2.<init>()     // Catch: java.lang.Exception -> Lcf
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> Lcf
            r2.append(r0)     // Catch: java.lang.Exception -> Lcf
            java.lang.String r0 = ",2,"
            r2.append(r0)     // Catch: java.lang.Exception -> Lcf
            java.lang.String r0 = r4.toString()     // Catch: java.lang.Exception -> Lcf
            r2.append(r0)     // Catch: java.lang.Exception -> Lcf
            r1 = 44
            r2.append(r1)     // Catch: java.lang.Exception -> Lcf
            if (r5 == 0) goto Lb2
            goto Lb4
        Lb2:
            r0 = 0
            goto Lbc
        Lb4:
            java.lang.Class r0 = r5.getClass()     // Catch: java.lang.Exception -> Lcf
            java.lang.String r0 = r0.getSimpleName()     // Catch: java.lang.Exception -> Lcf
        Lbc:
            r2.append(r0)     // Catch: java.lang.Exception -> Lcf
            r2.append(r1)     // Catch: java.lang.Exception -> Lcf
            r2.append(r3)     // Catch: java.lang.Exception -> Lcf
            java.lang.String r1 = r2.toString()     // Catch: java.lang.Exception -> Lcf
            X.0PsT<java.lang.String> r0 = X.C0XNL.LIZJ     // Catch: java.lang.Exception -> Lcf
            r0.LIZ(r1)     // Catch: java.lang.Exception -> Lcf
            return
        Lcf:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.li.ch.rep2.el.ReplayOrientationControlWidget$onLoad$1"
            java.lang.String r2 = "com_bytedance_android_livesdk_chatroom_replay_element_ReplayOrientationControlWidget$onLoad$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        Ldb:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS17S0200000_3.LIZ$26(Y.ACListenerS17S0200000_3, android.view.View):void");
    }

    public static void LIZ$27(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        FragmentManager supportFragmentManager;
        CharSequence text = ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aCListenerS17S0200000_3.l0, R.id._1___res_0x7f0ab79d)).getText();
        if (text == null) {
            text = "";
        }
        FragmentActivity fragmentActivityLIZIZ = C1295704vQ.LIZIZ(((View) aCListenerS17S0200000_3.l0).getContext());
        String simpleName = null;
        if (fragmentActivityLIZIZ != null && (supportFragmentManager = fragmentActivityLIZIZ.getSupportFragmentManager()) != null) {
            PrompterDialog prompterDialog = (PrompterDialog) aCListenerS17S0200000_3.l1;
            SimpleInputDialogFragment simpleInputDialogFragmentNewInstance = SimpleInputDialogFragment.newInstance("", text.toString(), ((PrompterDialog) aCListenerS17S0200000_3.l1).inputLimit, false, false);
            PrompterDialog prompterDialog2 = (PrompterDialog) aCListenerS17S0200000_3.l1;
            Bundle arguments = simpleInputDialogFragmentNewInstance.getArguments();
            if (arguments != null) {
                arguments.putBoolean("live.intent.extra.TOUCH_OUTSIDE_DISMISS", true);
            }
            simpleInputDialogFragmentNewInstance.setInputListener(prompterDialog2);
            simpleInputDialogFragmentNewInstance.show(supportFragmentManager, "admin_prompt");
            prompterDialog.inputDialog = simpleInputDialogFragmentNewInstance;
        } else {
            ALogger.e("PromptDialog", "null fragment manager when showing input dialog, ignore click");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.roommanage.admin.PrompterDialog$onViewCreated$3", "com_bytedance_android_livesdk_chatroom_roommanage_admin_PrompterDialog$onViewCreated$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$28(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        String simpleName;
        ViewPropertyAnimator duration = ((View) aCListenerS17S0200000_3.l0).animate().translationX(((View) aCListenerS17S0200000_3.l0).getWidth()).setDuration(300L);
        final SetupPreviewStickerFragment setupPreviewStickerFragment = (SetupPreviewStickerFragment) aCListenerS17S0200000_3.l1;
        duration.withEndAction(new Runnable() { // from class: X.06Ms
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                FragmentTransaction fragmentTransactionBeginTransaction = setupPreviewStickerFragment.getChildFragmentManager().beginTransaction();
                fragmentTransactionBeginTransaction.remove(setupPreviewStickerFragment);
                fragmentTransactionBeginTransaction.commit();
            }
        }).start();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.dec9.SetupPreviewStickerFragment$onViewCreated$3", "com_bytedance_android_livesdk_chatroom_ui_decoration_SetupPreviewStickerFragment$onViewCreated$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$29(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        String simpleName;
        String str = ((AudienceResolutionItemInfo) aCListenerS17S0200000_3.l0).LIZLLL;
        if (Intrinsics.areEqual(str, "disable")) {
            UIToastUtil uIToastUtil = UIToastUtil.LIZ;
            Context context = ((NewPanelAudienceResolutionPickerDialog.ResolutionItemView) aCListenerS17S0200000_3.l1).getContext();
            String string = ((NewPanelAudienceResolutionPickerDialog.ResolutionItemView) aCListenerS17S0200000_3.l1).getContext().getString(R.string.__res_0x7f119035);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            UIToastUtil.showTextToast$default(uIToastUtil, context, string, 0, false, false, 28, (Object) null);
        } else {
            AudienceResolutionItemInfo audienceResolutionItemInfo = (AudienceResolutionItemInfo) aCListenerS17S0200000_3.l0;
            String str2 = "selected";
            if (Intrinsics.areEqual(str, "selected")) {
                str2 = "unselected";
            }
            audienceResolutionItemInfo.getClass();
            audienceResolutionItemInfo.LIZLLL = str2;
            ((NewPanelAudienceResolutionPickerDialog.ResolutionItemView) aCListenerS17S0200000_3.l1).a.invoke(((AudienceResolutionItemInfo) aCListenerS17S0200000_3.l0).LIZ);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.NewPanelAudienceResolutionPickerDialog$ResolutionItemView$render$1", "com_bytedance_android_livesdk_chatroom_ui_NewPanelAudienceResolutionPickerDialog$ResolutionItemView$render$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$30(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        String simpleName;
        String str = ((AudienceResolutionItemInfo) aCListenerS17S0200000_3.l0).LIZLLL;
        if (Intrinsics.areEqual(str, "disable")) {
            if (((ResolutionItemView) aCListenerS17S0200000_3.l1).getToastAction() != null) {
                Function1<String, Unit> toastAction = ((ResolutionItemView) aCListenerS17S0200000_3.l1).getToastAction();
                if (toastAction != null) {
                    toastAction.invoke("设备不支持当前清晰度播放");
                }
            } else {
                UIToastUtil.showTextToast$default(UIToastUtil.LIZ, ((ResolutionItemView) aCListenerS17S0200000_3.l1).getContext(), "设备不支持当前清晰度播放", 0, false, false, 28, (Object) null);
            }
        } else {
            AudienceResolutionItemInfo audienceResolutionItemInfo = (AudienceResolutionItemInfo) aCListenerS17S0200000_3.l0;
            String str2 = "selected";
            if (Intrinsics.areEqual(str, "selected")) {
                str2 = "unselected";
            }
            audienceResolutionItemInfo.getClass();
            audienceResolutionItemInfo.LIZLLL = str2;
            ((ResolutionItemView) aCListenerS17S0200000_3.l1).getSelectedCallback().invoke(((AudienceResolutionItemInfo) aCListenerS17S0200000_3.l0).LIZ);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.ResolutionItemView$render$4", "com_bytedance_android_livesdk_chatroom_ui_ResolutionItemView$render$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$43(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        String simpleName;
        aCListenerS17S0200000_3.getClass();
        RxBus.LIZJ().LIZ(new C1415705Zg(((AnchorPublicScreenSettingDialog) aCListenerS17S0200000_3.l0).source));
        String str = ((AnchorPublicScreenSettingDialog) aCListenerS17S0200000_3.l0).source;
        if (Intrinsics.areEqual(str, "live_more_panel")) {
            PluginProperty<Boolean> pluginProperty = PublicScreenStyleHelper.LJIIIIZZ;
            Boolean bool = Boolean.FALSE;
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, bool);
        } else if (Intrinsics.areEqual(str, "live_take_page")) {
            PluginProperty<Boolean> pluginProperty2 = PublicScreenStyleHelper.LJII;
            Boolean bool2 = Boolean.FALSE;
            pluginProperty2.getClass();
            C289910BHu.LJ(pluginProperty2, bool2);
        }
        ((C18495076c) aCListenerS17S0200000_3.l1).k = false;
        ((AnchorPublicScreenSettingDialog) aCListenerS17S0200000_3.l0).dismiss();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.api.anc70.AnchorPublicScreenSettingDialog$heightAndTextSizeSettingItem$2$1$1", "com_bytedance_android_livesdk_interactivity_api_anchorsetting_AnchorPublicScreenSettingDialog$heightAndTextSizeSettingItem$2$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$44(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        String currentUserIdStr;
        String simpleName;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        String schema = ((IAIBootMessage) aCListenerS17S0200000_3.l0).getSchema();
        if (schema != null) {
            ((C1577650r32) aCListenerS17S0200000_3.l1).LIZJ(schema, "live_format_guidance");
        }
        HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("answer_type", "text"));
        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        if (iMiddlewareUserService == null || (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) == null || (currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr()) == null) {
            currentUserIdStr = "";
        }
        mapHashMapOf.put("user_id", currentUserIdStr);
        MiddlewareLiveLogger.inst().sendLog("livesdk_ai_qa_function_guidance_click", mapHashMapOf, IRoom.class, C274780Aj3.class);
        C1438100nPx c1438100nPx = ((C1577650r32) aCListenerS17S0200000_3.l1).f;
        if (c1438100nPx != null) {
            c1438100nPx.LIZLLL();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.com4.ai.AIEntranceManager$showAIGuideBubble$2", "com_bytedance_android_livesdk_interactivity_comment_ai_AIEntranceManager$showAIGuideBubble$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$45(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        String simpleName;
        IRoom iRoom = (IRoom) aCListenerS17S0200000_3.l0;
        if (iRoom != null && iRoom.getOwnerUserIdString() != null) {
            KtvInteractGroupDialog ktvInteractGroupDialog = (KtvInteractGroupDialog) aCListenerS17S0200000_3.l1;
            IKtvService iKtvService = (IKtvService) ServiceManager.LJIIJ(IKtvService.class);
            Context context = ktvInteractGroupDialog.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            iKtvService.createKtvGroup(context);
        }
        ((KtvInteractGroupDialog) aCListenerS17S0200000_3.l1).makeLog("create", "click");
        ((KtvInteractGroupDialog) aCListenerS17S0200000_3.l1).dismiss();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ktv1.v.di.KtvInteractGroupDialog$onCreate$1", "com_bytedance_android_livesdk_ktvimpl_ktvroom_view_dialog_KtvInteractGroupDialog$onCreate$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$47(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        String simpleName;
        ((C07OY) aCListenerS17S0200000_3.l0).a.LJIIIZ().invoke();
        Pair[] pairArr = new Pair[5];
        pairArr[0] = TuplesKt.to("vs_machine_id", String.valueOf(((VSCameraInfo) aCListenerS17S0200000_3.l1).cameraId));
        pairArr[1] = TuplesKt.to("vs_machine_type", C07OR.LIZ((VSCameraInfo) aCListenerS17S0200000_3.l1, ((C07OY) aCListenerS17S0200000_3.l0).l));
        String str = ((VSCameraInfo) aCListenerS17S0200000_3.l1).title;
        if (str == null) {
            str = "";
        }
        pairArr[2] = TuplesKt.to("vs_machine_title", str);
        pairArr[3] = TuplesKt.to("from_content_type", "live");
        pairArr[4] = TuplesKt.to("ticket_entrance", "live_machine_entrance");
        C07NN.LIZLLL(((C07OY) aCListenerS17S0200000_3.l0).l).yg(PaidSceneEnum.PAID_PRIVILEGE_CAMERA, MapsKt__MapsKt.hashMapOf(pairArr), true, null);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.vsc.com3.mul100.lin43.ui.MultiCameraListHolder$bind$c$2", "com_bytedance_android_livesdk_vscore_impl_component_multicamera_linkedroom_ui_MultiCameraListHolder$bind$c$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$5(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        String simpleName;
        FileCacheCleanDialog fileCacheCleanDialog = (FileCacheCleanDialog) aCListenerS17S0200000_3.l0;
        if (!fileCacheCleanDialog.isDeleteApk) {
            ProgressBar progressBar = fileCacheCleanDialog.progress;
            if (progressBar != null) {
                progressBar.setVisibility(0);
            }
            FileCacheCleanDialog fileCacheCleanDialog2 = (FileCacheCleanDialog) aCListenerS17S0200000_3.l0;
            fileCacheCleanDialog2.isDeleteApk = true;
            TextView textView = fileCacheCleanDialog2.apkDeleteBtn;
            if (textView != null) {
                textView.setText("");
            }
            ((FileCacheCleanDialog) aCListenerS17S0200000_3.l0).deleteApk();
            final FileCacheCleanDialog fileCacheCleanDialog3 = (FileCacheCleanDialog) aCListenerS17S0200000_3.l0;
            TextView textView2 = fileCacheCleanDialog3.apkDeleteBtn;
            if (textView2 != null) {
                final Ref.ObjectRef objectRef = (Ref.ObjectRef) aCListenerS17S0200000_3.l1;
                TimonTransmit.android_view_View_postDelayed(textView2, new Runnable() { // from class: X.06Rj
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        long jDoubleValue;
                        ProgressBar progressBar2 = fileCacheCleanDialog3.progress;
                        if (progressBar2 != null) {
                            progressBar2.setVisibility(8);
                        }
                        TextView textView3 = fileCacheCleanDialog3.apkDeleteBtn;
                        if (textView3 != null) {
                            textView3.setText(C826900WPd.LJIIJ(R.string.__res_0x7f11354b));
                        }
                        TextView textView4 = fileCacheCleanDialog3.apkDeleteBtn;
                        if (textView4 != null) {
                            textView4.setTextColor(C826900WPd.LIZJ(R.color.__res_0x7f060cd1));
                        }
                        TextView textView5 = fileCacheCleanDialog3.apkDeleteBtn;
                        if (textView5 != null) {
                            textView5.setBackground(C826900WPd.LJFF(R.drawable.__res_0x7f0821d3));
                        }
                        TextView textView6 = fileCacheCleanDialog3.deleteApkSize;
                        if (textView6 != null) {
                            textView6.setText("0MB");
                        }
                        FileCacheCleanDialog fileCacheCleanDialog4 = fileCacheCleanDialog3;
                        Double d = objectRef.element;
                        if (d != null) {
                            jDoubleValue = (long) (d.doubleValue() - fileCacheCleanDialog3.sumBytes);
                        } else {
                            jDoubleValue = 0;
                        }
                        fileCacheCleanDialog4.calculateSpace(jDoubleValue);
                    }
                }, 2000L);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.do.FileCacheCleanDialog$initView$4", "com_bytedance_android_gamecp_business_download_FileCacheCleanDialog$initView$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$51(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        String simpleName;
        String string = ((EditText) aCListenerS17S0200000_3.l0).getText().toString();
        if (string.length() == 0) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText((ShowHostSettingsActivity) aCListenerS17S0200000_3.l1, "搜索框不能为空！！！", 0));
        } else {
            ((ShowHostSettingsActivity) aCListenerS17S0200000_3.l1).W3(((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson(string));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.deb.set1.ShowHostSettingsActivity$initWidgets$1", "com_bytedance_bdp_app_miniapp_se_debug_settings_ShowHostSettingsActivity$initWidgets$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$56(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View it) {
        String simpleName;
        if (((ArrayList) ((C0JCD) aCListenerS17S0200000_3.l0).b).size() > 0) {
            C492110JBm c492110JBm = (C492110JBm) ((ArrayList) ((C0JCD) aCListenerS17S0200000_3.l0).b).get(0);
            C06UJ c06uj = (C06UJ) aCListenerS17S0200000_3.l1;
            Intrinsics.checkNotNullExpressionValue(it, "it");
            c06uj.LIZ(it, c492110JBm, ((C0JCD) aCListenerS17S0200000_3.l0).getRecommendType(), 0);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200000_3.toString());
                sb.append(',');
                if (it == null) {
                    simpleName = null;
                } else {
                    simpleName = it.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.v.OneRecommendGameView$show$2", "com_minigame_merge_miniapp_view_OneRecommendGameView$show$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$6(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        IPreviewWidget iPreviewWidget;
        aCListenerS17S0200000_3.getClass();
        RxBus.LIZJ().LIZ(new Object() { // from class: X.06SL
        });
        Object tag = ((View) aCListenerS17S0200000_3.l0).getTag();
        String simpleName = null;
        if ((tag instanceof IPreviewWidget) && (iPreviewWidget = (IPreviewWidget) tag) != null) {
            View view2 = (View) ((AllMoreItemViewHolder) aCListenerS17S0200000_3.l1).a.getValue();
            Intrinsics.checkNotNullExpressionValue(view2, "access$getMRootView(...)");
            iPreviewWidget.fc(view2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.alltoolbar.ada.AllMoreItemViewHolder$mClickListener$1", "com_bytedance_android_live_broadcast_alltoolbar_adapter_AllMoreItemViewHolder$mClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$69(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        String str;
        FlashMobDetailViewModel flashMobDetailViewModel;
        aCListenerS17S0200000_3.getClass();
        LoaderUtil loaderUtil = LoaderUtil.INSTANCE;
        FlashMobDetailViewModel flashMobDetailViewModel2 = (FlashMobDetailViewModel) aCListenerS17S0200000_3.l0;
        String simpleName = null;
        if (flashMobDetailViewModel2 != null) {
            str = flashMobDetailViewModel2.l;
        } else {
            str = null;
        }
        if (loaderUtil.isNotNullOrEmpty(str) && (flashMobDetailViewModel = (FlashMobDetailViewModel) aCListenerS17S0200000_3.l0) != null) {
            flashMobDetailViewModel.dl1((CompositeDisposable) aCListenerS17S0200000_3.l1);
        }
        FlashMobDetailViewModel flashMobDetailViewModel3 = (FlashMobDetailViewModel) aCListenerS17S0200000_3.l0;
        if (flashMobDetailViewModel3 != null) {
            flashMobDetailViewModel3.bl1((CompositeDisposable) aCListenerS17S0200000_3.l1, false, true);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fla1.FlashMobDetailLoadingView$setModel$3", "com_ss_android_ugc_aweme_flashmob_FlashMobDetailLoadingView$setModel$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$73(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        String simpleName;
        ImDebugFragment imDebugFragment = (ImDebugFragment) aCListenerS17S0200000_3.l0;
        if (imDebugFragment.curIndex != 1) {
            imDebugFragment.curIndex = 1;
            imDebugFragment.setContentView(1);
        } else {
            C06SB<T> c06sb = imDebugFragment.handleListener;
            if (c06sb != 0) {
                c06sb.LIZJ(imDebugFragment.message, ((C05DV) aCListenerS17S0200000_3.l1).d);
            }
            ((ImDebugFragment) aCListenerS17S0200000_3.l0).dismissAllowingStateLoss();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.deb.msg5.ms.ImDebugFragment$initView$3", "com_ss_android_ugc_aweme_im_sdk_debug_msgmock_msg_ImDebugFragment$initView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$74(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        String simpleName;
        ImDebugFragment imDebugFragment = (ImDebugFragment) aCListenerS17S0200000_3.l0;
        if (imDebugFragment.curIndex != 2) {
            imDebugFragment.curIndex = 2;
            imDebugFragment.setContentView(2);
        } else {
            C06SB<T> c06sb = imDebugFragment.handleListener;
            if (c06sb != 0) {
                c06sb.LIZIZ(imDebugFragment.message, ((C05DV) aCListenerS17S0200000_3.l1).d);
            }
            ((ImDebugFragment) aCListenerS17S0200000_3.l0).dismissAllowingStateLoss();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.deb.msg5.ms.ImDebugFragment$initView$5", "com_ss_android_ugc_aweme_im_sdk_debug_msgmock_msg_ImDebugFragment$initView$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$75(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        boolean z;
        String str;
        String simpleName;
        ((RifleLiveAdLandingPageDialogFragment) aCListenerS17S0200000_3.l0).logStarAtlasLandingPageClick();
        RifleLiveAdLandingPageDialogFragment rifleLiveAdLandingPageDialogFragment = (RifleLiveAdLandingPageDialogFragment) aCListenerS17S0200000_3.l0;
        if (rifleLiveAdLandingPageDialogFragment.currentBottomSheetBehaviorState == 3) {
            z = true;
        } else {
            z = false;
        }
        Uri.Builder builderBuildUpon = rifleLiveAdLandingPageDialogFragment.getOpenGameDetailSchema().buildUpon();
        String str2 = "0";
        if (!z) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        Uri.Builder builderAppendQueryParameter = builderBuildUpon.appendQueryParameter("is_fullscreen", str);
        if (!z) {
            str2 = ProfileManager.VERSION;
        }
        Uri uriBuild = builderAppendQueryParameter.appendQueryParameter("can_halfscreen", str2).build();
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null) {
            liveService.handleSchema((Context) aCListenerS17S0200000_3.l1, uriBuild);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.liv9.lan5.RifleLiveAdLandingPageDialogFragment$onCreateDialog$3", "com_ss_android_ugc_aweme_live_ad_landing_page_RifleLiveAdLandingPageDialogFragment$onCreateDialog$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$76(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS17S0200000_3.l0)) {
            Activity activity = ((C1699310uDG) aCListenerS17S0200000_3.l1).LIZ;
            C1440650nU4 c1440650nU4 = new C1440650nU4("sslocal://webcast_webview");
            c1440650nU4.LIZLLL("url", C1957107eo.LIZ);
            c1440650nU4.LIZLLL("type", "popup");
            c1440650nU4.LIZLLL("gravity", "bottom");
            c1440650nU4.LIZLLL("height_percent", "100");
            c1440650nU4.LIZLLL("open_animate", "0");
            SmartRouter.buildRoute(activity, c1440650nU4.LJ()).open();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mix1.re.de.viewpresenter.CompilationDetailHeaderPresenter$bindPaymentView$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_mix_refactor_detail_viewpresenter_CompilationDetailHeaderPresenter$bindPaymentView$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$82(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        String simpleName;
        aCListenerS17S0200000_3.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view) && !Intrinsics.areEqual(((C806850VeC) aCListenerS17S0200000_3.l0).LJIILIIL(), ((C816940VuT) aCListenerS17S0200000_3.l1).l)) {
            ((C816940VuT) aCListenerS17S0200000_3.l1).a.invoke(0, (C806850VeC) aCListenerS17S0200000_3.l0);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.w.EasySwitchAccountViewHolder$bindItemView$1", "com_ss_android_ugc_aweme_profile_ui_widget_EasySwitchAccountViewHolder$bindItemView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$83(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        String simpleName;
        OnCastClickListener clickListener;
        if (((CastSelectionItemData) aCListenerS17S0200000_3.l0).getClickListener() != null && (clickListener = ((CastSelectionItemData) aCListenerS17S0200000_3.l0).getClickListener()) != null) {
            clickListener.onClick(Boolean.valueOf(((C839530Wpo) aCListenerS17S0200000_3.l1).c.isChecked()));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro11.w.CastPlaySettingAdapter$ViewHolder$bind$3", "com_ss_android_ugc_aweme_projectscreen_api_widget_CastPlaySettingAdapter$ViewHolder$bind$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$96(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS17S0200000_3.l0)) {
            View view2 = (View) aCListenerS17S0200000_3.l0;
            if (SearchLandingPageOptimizeSecond.LIZ()) {
                InterfaceC1658806Ut titleWrap = ((BulletCommonTitleBar) aCListenerS17S0200000_3.l1).getTitleWrap();
                if (titleWrap != null) {
                    titleWrap.LJJI();
                }
            } else {
                InterfaceC1658806Ut titleWrap2 = ((BulletCommonTitleBar) aCListenerS17S0200000_3.l1).getTitleWrap();
                if (titleWrap2 != null) {
                    titleWrap2.LJJIIJZLJL(view2);
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.vie3.BulletCommonTitleBar$initRightButton$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_bullet_views_BulletCommonTitleBar$initRightButton$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$99(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        String simpleName;
        if (!((C1904207Rd) aCListenerS17S0200000_3.l0).l) {
            if (!StringsKt__StringsKt.isBlank(r1.f1254m)) {
                UIToastUtil.showTextToast$default(UIToastUtil.LIZ, C1621630sBy.LJI(), ((C1904207Rd) aCListenerS17S0200000_3.l0).f1254m, 0, true, false, 16, (Object) null);
            }
        } else {
            boolean z = !((C07RT) aCListenerS17S0200000_3.l1).e.isChecked();
            if (!((C1904207Rd) aCListenerS17S0200000_3.l0).LIZJ(z)) {
                ((C07RT) aCListenerS17S0200000_3.l1).e.setChecked(z);
            }
            ((C1904207Rd) aCListenerS17S0200000_3.l0).LIZLLL((C07RT) aCListenerS17S0200000_3.l1, z);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.ada.bin1.SwitchSettingItemBinder$onBindViewHolder$3", "com_bytedance_android_live_adapter_binding_SwitchSettingItemBinder$onBindViewHolder$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$31(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        boolean z;
        String str;
        String ownerUserIdString;
        String idStr;
        String ownerUserIdString2;
        String idStr2;
        Object obj;
        String simpleName;
        Function0<Boolean> function0 = ((ECReplaySettingItem) aCListenerS17S0200000_3.l0).p;
        if (function0 != null && function0.invoke().booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            UIToastUtil.showTextToast$default(UIToastUtil.LIZ, (Context) aCListenerS17S0200000_3.l1, R.string.__res_0x7f118f50, 0, true, false, 20, (Object) null);
        } else {
            ECReplaySettingItem eCReplaySettingItem = (ECReplaySettingItem) aCListenerS17S0200000_3.l0;
            ReplayDetailSettingDialog replayDetailSettingDialog = eCReplaySettingItem.f6366t;
            eCReplaySettingItem.o.dismissDialog();
            Boolean boolLIZ = LivePluginProperties.LIVE_GEN_PLAY_SHOW.LIZ();
            Boolean bool = Boolean.TRUE;
            String str2 = "on";
            if (Intrinsics.areEqual(boolLIZ, bool)) {
                HashMap map = new HashMap();
                Room room = eCReplaySettingItem.r;
                if (room != null) {
                    ownerUserIdString2 = room.getOwnerUserIdString();
                } else {
                    ownerUserIdString2 = null;
                }
                map.put("anchor_id", String.valueOf(ownerUserIdString2));
                Room room2 = eCReplaySettingItem.r;
                if (room2 != null) {
                    idStr2 = room2.getIdStr();
                } else {
                    idStr2 = null;
                }
                map.put("room_id", String.valueOf(idStr2));
                map.put("live_status_type", "live_on");
                if (LivePluginProperties.LIVE_GEN_PLAY_OPEN.LIZ().booleanValue()) {
                    obj = "on";
                } else {
                    obj = "off";
                }
                map.put("to_status", obj);
                map.put("_param_live_platform", "live");
                C2359291HGy.LIZLLL().sendLog("livesdk_live_record_status_show", map, Room.class);
            }
            if (Intrinsics.areEqual(LivePluginProperties.LIVE_REPLAY_PRODUCT_EXPOSIT_SHOW_SWITCH.LIZ(), bool)) {
                HashMap map2 = new HashMap();
                map2.put("request_page", "live_room");
                Room room3 = eCReplaySettingItem.r;
                if (room3 != null && room3.hasCommerceGoods) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                map2.put("is_ecom", str);
                Room room4 = eCReplaySettingItem.r;
                if (room4 != null) {
                    ownerUserIdString = room4.getOwnerUserIdString();
                } else {
                    ownerUserIdString = null;
                }
                map2.put("anchor_id", String.valueOf(ownerUserIdString));
                map2.put("live_status_type", "live_on");
                Room room5 = eCReplaySettingItem.r;
                if (room5 != null) {
                    idStr = room5.getIdStr();
                } else {
                    idStr = null;
                }
                map2.put("room_id", String.valueOf(idStr));
                if (!LivePluginProperties.LIVE_REPLAY_PRODUCT_EXPOSIT_SWITCH_ENABLE.LIZ().booleanValue()) {
                    str2 = "off";
                }
                map2.put("status", str2);
                map2.put("_param_live_platform", "live");
                C2359291HGy.LIZLLL().sendLog("livesdk_show_explain_replay_toggle_button", map2, Room.class);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(replayDetailSettingDialog);
            ((ECReplaySettingItem) aCListenerS17S0200000_3.l0).LIZ();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.set.ECReplaySettingItem$1", "com_bytedance_android_livesdk_chatroom_ui_setting_ECReplaySettingItem$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$32(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        String simpleName;
        Context context = ((TopRightBannerWidget) aCListenerS17S0200000_3.l0).context;
        IBannerInRoom iBannerInRoom = (IBannerInRoom) aCListenerS17S0200000_3.l1;
        int actionType = iBannerInRoom.getActionType();
        if (actionType != 2) {
            if (actionType != 3) {
                UrlBuilder urlBuilder = new UrlBuilder(iBannerInRoom.getSchemaUrl());
                urlBuilder.addParam(MiPushMessage.KEY_TITLE, iBannerInRoom.getTitle());
                Uri uri = Uri.parse(urlBuilder.build());
                if (uri != null) {
                    ((IMiddlewareHostAction) ServiceManager.LJIIJ(IMiddlewareHostAction.class)).handleSchema(context, uri.toString(), new Bundle());
                }
            } else {
                ((IBaseBrowserService) ServiceManager.getService(IBaseBrowserService.class)).buildFullScreenWebPage(context, iBannerInRoom.getSchemaUrl()).setTitle(iBannerInRoom.getTitle()).jump();
            }
        } else {
            UrlBuilder urlBuilder2 = new UrlBuilder(iBannerInRoom.getSchemaUrl());
            urlBuilder2.addParam("is_first_consume", String.valueOf(C1795406tp.LIZ(C1684706by.LIZ().getCurrentUser())));
            RxBus.LIZJ().LIZ(new C1519305qO(urlBuilder2.build()));
        }
        ((TopRightBannerWidget) aCListenerS17S0200000_3.l0).uh(String.valueOf(((IBannerInRoom) aCListenerS17S0200000_3.l1).getId()), "live_banner_click");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.TopRightBannerWidget$loadStaticBanners$1$1", "com_bytedance_android_livesdk_chatroom_viewmodule_TopRightBannerWidget$loadStaticBanners$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$33(Y.ACListenerS17S0200000_3 r14, android.view.View r15) {
        /*
            Method dump skipped, instructions count: 297
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS17S0200000_3.LIZ$33(Y.ACListenerS17S0200000_3, android.view.View):void");
    }

    public static void LIZ$9(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) {
        String str;
        String str2;
        String simpleName;
        if (!((C1904207Rd) aCListenerS17S0200000_3.l0).l) {
            if (!StringsKt__StringsKt.isBlank(r1.f1254m)) {
                UIToastUtil.showTextToast$default(UIToastUtil.LIZ, C1621630sBy.LJI(), ((C1904207Rd) aCListenerS17S0200000_3.l0).f1254m, 0, true, false, 16, (Object) null);
            }
        } else {
            boolean z = !((C07RT) aCListenerS17S0200000_3.l1).e.isChecked();
            if (!((C1904207Rd) aCListenerS17S0200000_3.l0).LIZJ(z)) {
                ((C07RT) aCListenerS17S0200000_3.l1).e.toggle();
            }
            View view2 = ((C07RT) aCListenerS17S0200000_3.l1).itemView;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(((C1904207Rd) aCListenerS17S0200000_3.l0).h);
            sb.append(((C1904207Rd) aCListenerS17S0200000_3.l0).i);
            sb.append("开关 ");
            if (((C07RT) aCListenerS17S0200000_3.l1).e.isChecked()) {
                str = "开启";
            } else {
                str = "关闭";
            }
            sb.append(str);
            view2.setContentDescription(StringBuilderCache.release(sb));
            ((C1904207Rd) aCListenerS17S0200000_3.l0).LIZLLL((C07RT) aCListenerS17S0200000_3.l1, z);
            C1904207Rd c1904207Rd = (C1904207Rd) aCListenerS17S0200000_3.l0;
            if (z) {
                str2 = "on";
            } else {
                str2 = "off";
            }
            c1904207Rd.LIZIZ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("click_status", str2)));
            ((C1904207Rd) aCListenerS17S0200000_3.l0).LIZ();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS17S0200000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.to.bin1.PreviewSwitchSettingItemBinder$onBindViewHolder$3", "com_bytedance_android_live_broadcast_toolbar_binding_PreviewSwitchSettingItemBinder$onBindViewHolder$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static final void onClick$97(ACListenerS17S0200000_3 aCListenerS17S0200000_3, View view) throws JSONException {
        String str;
        C1777306qu c1777306qu = (C1777306qu) aCListenerS17S0200000_3.l0;
        C1777406qv c1777406qv = (C1777406qv) aCListenerS17S0200000_3.l1;
        DataCenter dataCenter = c1777306qu.b;
        String strValueOf = String.valueOf(c1777406qv.LIZJ.getIdStr());
        HashMap<String, String> mapLIZ = C04SR.LIZ(dataCenter);
        mapLIZ.put("click_user_position", "anchor_recommend");
        mapLIZ.put("to_user_id", strValueOf);
        if (RoomContext.vo1() != null) {
            if (RoomContext.vo1().LJI().getValue().booleanValue()) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            mapLIZ.put("if_clear_mode", str);
        }
        C2359291HGy.LIZLLL().sendLog("livesdk_live_click_user", mapLIZ, Room.class);
        Room room = (Room) dataCenter.get("data_room", (String) null);
        if (DouPlusUtil.LIZJ(dataCenter) && room != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("anchor_id", room.author().getIdString());
                jSONObject.put("room_id", String.valueOf(room.getId()));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.off4.f.h.rec66", "lrec2avitcl", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("RecommendEventHelper", e);
            }
            C18452074l.LJFF(jSONObject);
            ILiveDouPlusService iLiveDouPlusService = (ILiveDouPlusService) ServiceManager.getService(ILiveDouPlusService.class);
            Mob.Extra extraObtain = Mob.Extra.obtain();
            extraObtain.putAdExtra(jSONObject);
            extraObtain.putAll(DouPlusUtil.LJ(dataCenter));
            iLiveDouPlusService.logEvent(true, "live_ad", "live_clickuser", extraObtain.map());
        }
        if (DouPlusUtil.LIZLLL(dataCenter) && room.author() != null) {
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("anchor_id", room.author().getIdString());
                jSONObject2.put("room_id", String.valueOf(room.getId()));
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.li.off4.f.h.rec66", "lrec2avitcl", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("RecommendEventHelper", e2);
            }
            C18452074l.LJFF(jSONObject2);
            ILiveDouPlusService iLiveDouPlusService2 = (ILiveDouPlusService) ServiceManager.getService(ILiveDouPlusService.class);
            Mob.Extra extraObtain2 = Mob.Extra.obtain();
            extraObtain2.putAdExtra(jSONObject2);
            extraObtain2.putAll(DouPlusUtil.LJFF(dataCenter));
            iLiveDouPlusService2.logEvent(true, "live_ad", "live_clickuser", extraObtain2.map());
        }
        RxBus.LIZJ().LIZ(new C1777206qt(c1777406qv));
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x0304 A[PHI: r3
      0x0304: PHI (r3v4 boolean) = (r3v3 boolean), (r3v5 boolean) binds: [B:64:0x02c0, B:66:0x02d2] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onClick$46(Y.ACListenerS17S0200000_3 r16, android.view.View r17) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 882
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS17S0200000_3.onClick$46(Y.ACListenerS17S0200000_3, android.view.View):void");
    }

    public ACListenerS17S0200000_3(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ACListenerS17S0200000_3(X.C1741706lA r2, X.C1741906lC r3, int r4) {
        /*
            r1 = this;
            r1.$t = r4
            switch(r4) {
                case 13: goto Le;
                case 14: goto Le;
                case 15: goto L5;
                case 16: goto Le;
                default: goto L5;
            }
        L5:
            r0 = r1
            r0.l0 = r3
            r0.l1 = r2
        La:
            r0.<init>()
            return
        Le:
            r0 = r1
            r0.l0 = r2
            r0.l1 = r3
            goto La
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS17S0200000_3.<init>(X.06lA, X.06lC, int):void");
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ACListenerS17S0200000_3(com.bytedance.android.live.broadcast.dialog.LiveLocalLifeGrouponPermissionDialog r2, X.C1866607Cr r3, int r4) {
        /*
            r1 = this;
            r1.$t = r4
            int r4 = 7 - r4
            if (r4 == 0) goto Lf
            r0 = r1
            r0.l0 = r2
            r0.l1 = r3
        Lb:
            r0.<init>()
            return
        Lf:
            r0 = r1
            r0.l0 = r3
            r0.l1 = r2
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS17S0200000_3.<init>(com.bytedance.android.live.broadcast.dialog.LiveLocalLifeGrouponPermissionDialog, X.07Cr, int):void");
    }
}
