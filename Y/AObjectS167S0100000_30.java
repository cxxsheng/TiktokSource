package Y;

import X.AbstractC1444290nZw;
import X.AbstractC1472880oK3;
import X.AbstractC1473000oKF;
import X.AbstractC1473030oKI;
import X.AbstractC1473040oKJ;
import X.AbstractC1473190oKY;
import X.AbstractC1478190oSc;
import X.C08V8;
import X.C0A66;
import X.C0C7G;
import X.C0CHE;
import X.C1263404qD;
import X.C1302904wa;
import X.C1358850lM8;
import X.C1420370mxM;
import X.C1420870myA;
import X.C1424180n3V;
import X.C1430760nE7;
import X.C1439550nSI;
import X.C1439560nSJ;
import X.C1440660nU5;
import X.C1441520nVT;
import X.C1443310nYM;
import X.C1444350na2;
import X.C1444370na4;
import X.C1444450naC;
import X.C1445280nbX;
import X.C1445300nbZ;
import X.C1445310nba;
import X.C1445340nbd;
import X.C1445390nbi;
import X.C1445410nbk;
import X.C1445710ncE;
import X.C1445720ncF;
import X.C1445810ncO;
import X.C1445830ncQ;
import X.C1448600ngt;
import X.C1449110nhi;
import X.C1451610nlk;
import X.C1451910nmE;
import X.C1452010nmO;
import X.C1461930o2O;
import X.C1462200o2p;
import X.C1462430o3C;
import X.C1462500o3J;
import X.C1463060o4D;
import X.C1463070o4E;
import X.C1463150o4M;
import X.C1463160o4N;
import X.C1463200o4R;
import X.C1463260o4X;
import X.C1463270o4Y;
import X.C1463340o4f;
import X.C1463350o4g;
import X.C1463380o4j;
import X.C1465310o7q;
import X.C1465830o8g;
import X.C1468080oCJ;
import X.C1468090oCK;
import X.C1468990oDm;
import X.C1469180oE5;
import X.C1471540oHt;
import X.C1472930oK8;
import X.C1472940oK9;
import X.C1472950oKA;
import X.C1472960oKB;
import X.C1472970oKC;
import X.C1473010oKG;
import X.C1473050oKK;
import X.C1473060oKL;
import X.C1473070oKM;
import X.C1473080oKN;
import X.C1473090oKO;
import X.C1473100oKP;
import X.C1473110oKQ;
import X.C1473160oKV;
import X.C1473170oKW;
import X.C1473200oKZ;
import X.C1473210oKa;
import X.C1473220oKb;
import X.C1473240oKd;
import X.C1473250oKe;
import X.C1473270oKg;
import X.C1473370oKq;
import X.C1473780oLV;
import X.C1480580oWT;
import X.C1488010oiS;
import X.C1488020oiT;
import X.C1488080oiZ;
import X.C1566205xx;
import X.C1621630sBy;
import X.C182W;
import X.C183P;
import X.C1872707Fa;
import X.C1929207aJ;
import X.C1929307aK;
import X.C2359291HGy;
import X.C260910A4g;
import X.C262390A9y;
import X.C280670AsY;
import X.C302980BnR;
import X.C303170Bnk;
import X.C309360Bxj;
import X.C637580Osr;
import X.C678860QdF;
import X.C849740XEz;
import X.C936910aNa;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1162704Zy;
import X.InterfaceC1443860nZF;
import X.InterfaceC1444460naD;
import X.InterfaceC1445080nbD;
import X.InterfaceC1485280oe3;
import X.InterfaceC1488050oiW;
import X.InterfaceC1621510sBm;
import X.InterfaceC1818706xa;
import X.ViewOnClickListenerC945140aar;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ImageSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.broadcast.LiveCameraResManager;
import com.bytedance.android.live.broadcast.api.BroadcastRoomApi;
import com.bytedance.android.live.broadcast.api.model.CategoryNode;
import com.bytedance.android.live.broadcast.api.model.CategoryScene;
import com.bytedance.android.live.broadcast.api.model.IResolutionInfoService;
import com.bytedance.android.live.broadcast.api.model.PermissionResult;
import com.bytedance.android.live.broadcast.api.model.ScheduledSettingInfo;
import com.bytedance.android.live.broadcast.api.monitor.game.CoreLinkTrace;
import com.bytedance.android.live.broadcast.bgbroadcast.game.audiofocus.AccessibilityController;
import com.bytedance.android.live.broadcast.bgbroadcast.game.headset.HeadsetController;
import com.bytedance.android.live.broadcast.bgbroadcast.game.volume.VolumeController;
import com.bytedance.android.live.broadcast.category.ui.PreviewCategoryDialog;
import com.bytedance.android.live.broadcast.category.ui.PreviewCategorySelectFragment;
import com.bytedance.android.live.broadcast.category.viewmodel.PreviewCategoryViewModel;
import com.bytedance.android.live.broadcast.category.viewmodel.PreviewCategoryWidget;
import com.bytedance.android.live.broadcast.category.viewmodel.PreviewGameCategoryWidget;
import com.bytedance.android.live.broadcast.category.viewmodel.PreviewLiveTagWidget;
import com.bytedance.android.live.broadcast.dialog.ForenoticeEntryDialog;
import com.bytedance.android.live.broadcast.preview.AnchorVideoResolutionImpl;
import com.bytedance.android.live.broadcast.preview.PreviewWidgetContext;
import com.bytedance.android.live.broadcast.preview.StartLiveAuthorizeService;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.preview.base.PreviewDataContext;
import com.bytedance.android.live.broadcast.preview.v2.mediacore.VideoAudioEffectCoreManager;
import com.bytedance.android.live.broadcast.preview.v2.scene.StartLiveScene;
import com.bytedance.android.live.broadcast.viewmodel.PreviewBWProbeContext;
import com.bytedance.android.live.broadcast.widget.ForenoticeEntryWidget;
import com.bytedance.android.live.broadcast.widget.PreviewAnnouncementWidget;
import com.bytedance.android.live.broadcast.widget.PreviewAudioRoomLayoutWidget;
import com.bytedance.android.live.broadcast.widget.PreviewCoverPickerWidget;
import com.bytedance.android.live.broadcast.widget.PreviewSelectTitleWidget;
import com.bytedance.android.live.broadcast.widget.StartLiveWidgetBase;
import com.bytedance.android.live.broadcastgame.AudienceInteractPlayBehavior;
import com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService;
import com.bytedance.android.live.broadcastgame.api.model.response.MiniAppEntrancePermissionResponse;
import com.bytedance.android.live.broadcastgame.api.openplatform.OpenPlatformMonitorUtils;
import com.bytedance.android.live.broadcastgame.openplatform.feature_panel.adapter.OpenFeatureTabPageAdapter;
import com.bytedance.android.live.broadcastgame.openplatform.feature_panel.view.in_live.LiveOpenFeatureChooseFragment;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.effect.sticker.ui.gestureV3.LiveGestureMagicDialogFragmentVCD;
import com.bytedance.android.live.effect.view.EffectLiveBroadcastActivityProxy;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.link.data.RevPkResult;
import com.bytedance.android.live.link.data.RevPkState;
import com.bytedance.android.live.liveinteract.linksecurity.LinkSecurityMonitor;
import com.bytedance.android.live.openplatform.api.model.shelf.MicroAppLabel;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfMicroAppInfo;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.live.openplatform.impl.base.perf.PerformanceScene;
import com.bytedance.android.live.openplatform.impl.base.view.OpenPlatformTitleBar;
import com.bytedance.android.live.openplatform.impl.miniappanchor.applog.AnchorMiniAppAppLogContextService;
import com.bytedance.android.live.openplatform.impl.miniappanchor.choose.model.MiniAppBanner;
import com.bytedance.android.live.openplatform.impl.miniappanchor.choose.model.MiniAppEntranceCell;
import com.bytedance.android.live.openplatform.impl.miniappanchor.choose.page.list.MiniAppChooseListFragment;
import com.bytedance.android.live.openplatform.impl.miniappanchor.choose.page.list.MiniAppChooseListViewModel;
import com.bytedance.android.live.openplatform.impl.miniappanchor.choose.page.list.banner.SimpleCarouselViewPager;
import com.bytedance.android.live.openplatform.impl.miniappanchor.choose.page.list.repository.MiniAppListRepository;
import com.bytedance.android.live.openplatform.impl.miniappanchor.choose.page.search.MiniAppChooseSearchFragment;
import com.bytedance.android.live.openplatform.impl.miniappanchor.choose.page.search.MiniAppChooseSearchViewModel;
import com.bytedance.android.live.openplatform.impl.miniappanchor.choose.page.search.respository.MiniAppChooseSearchRepository;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.display.view.BaseAnchorShelfDisplayDialog;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.view.ShelfManagementActivity;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.view.preview.PreviewShelfManagementActivityV2;
import com.bytedance.android.live.openplatform.impl.miniappaudience.shelf.view.AudienceShelfDisplayDialog;
import com.bytedance.android.live.openplatform.impl.miniappcommon.shelf.view.CommonShelfDisplayDialog;
import com.bytedance.android.live.openplatform.impl.minigameanchor.panel.MiniGameFeaturePanelDialog;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.announce.AnnouncementInfo;
import com.bytedance.android.livesdk.announcement.AnnouncementEntryWidget;
import com.bytedance.android.livesdk.announcement.AnnouncementSettingDialog;
import com.bytedance.android.livesdk.announcement.AnnouncementSettingDialog2;
import com.bytedance.android.livesdk.announcement.AnnouncementViewModel;
import com.bytedance.android.livesdk.announcement.entities.AnnouncementRandomContent;
import com.bytedance.android.livesdk.calendar.CalendarManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.ui.LiveDoubleColorBallAnimationView;
import com.bytedance.android.livesdk.chatroom.ui.LiveSwitchButton;
import com.bytedance.android.livesdk.chatroom.ui.RoomCenterDialog;
import com.bytedance.android.livesdk.chatroom.ui.livesticker.utils.LiveStickerTtfUtil;
import com.bytedance.android.livesdk.chatroom.viewmodule.AudienceStickerWrapperWidget;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdk.widget.LivePagerSlidingTabStrip;
import com.bytedance.android.livesdkapi.arch.CommonRoomContext;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomDecoration;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;
import com.bytedance.android.livesdkapi.toolbar.ToolbarBehaviorData;
import com.bytedance.android.uicomponent.modaldialog.CommonAlertDialog;
import com.bytedance.android.uicomponent.toast.UIToastUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS503S0200000_30;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import t.TimonTransmit;

/* loaded from: classes25.dex */
public class AObjectS167S0100000_30 implements Observer {
    public final int $t;
    public Object l0;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) throws JSONException, Resources.NotFoundException {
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
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                onChanged$47(this, obj);
                break;
            case 48:
                onChanged$48(this, obj);
                break;
            case 49:
                onChanged$49(this, obj);
                break;
            case 50:
                onChanged$50(this, obj);
                break;
            case 51:
                onChanged$51(this, obj);
                break;
            case 52:
                onChanged$52(this, obj);
                break;
            case 53:
                onChanged$53(this, obj);
                break;
            case 54:
                onChanged$54(this, obj);
                break;
            case 55:
                onChanged$55(this, obj);
                break;
            case 56:
                onChanged$56(this, obj);
                break;
            case 57:
                onChanged$57(this, obj);
                break;
            case 58:
                onChanged$58(this, obj);
                break;
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                onChanged$59(this, obj);
                break;
            case 60:
                onChanged$60(this, obj);
                break;
            case 61:
                onChanged$61(this, obj);
                break;
            case BaseNotice.CREATOR /* 62 */:
                onChanged$62(this, obj);
                break;
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                onChanged$63(this, obj);
                break;
            case 64:
                onChanged$64(this, obj);
                break;
            case 65:
                onChanged$65(this, obj);
                break;
            case 66:
                onChanged$66(this, obj);
                break;
            case 67:
                onChanged$67(this, obj);
                break;
            case 68:
                onChanged$68(this, obj);
                break;
            case 69:
                onChanged$69(this, obj);
                break;
            case 70:
                onChanged$70(this, obj);
                break;
            case 71:
                onChanged$71(this, obj);
                break;
            case 72:
                onChanged$72(this, obj);
                break;
            case 73:
                onChanged$73(this, obj);
                break;
            case 74:
                onChanged$74(this, obj);
                break;
            case 75:
                onChanged$75(this, obj);
                break;
            case 76:
                onChanged$76(this, obj);
                break;
            case 77:
                onChanged$77(this, obj);
                break;
            case 78:
                onChanged$78(this, obj);
                break;
            case 79:
                onChanged$79(this, obj);
                break;
            case 80:
                onChanged$80(this, obj);
                break;
            case 81:
                onChanged$81(this, obj);
                break;
            case 82:
                onChanged$82(this, obj);
                break;
            case 83:
                onChanged$83(this, obj);
                break;
            case 84:
                onChanged$84(this, obj);
                break;
            case 85:
                onChanged$85(this, obj);
                break;
            case 86:
                onChanged$86(this, obj);
                break;
        }
    }

    public static final void onChanged$19(AObjectS167S0100000_30 aObjectS167S0100000_30, Object obj) {
        ((ForenoticeEntryDialog) aObjectS167S0100000_30.l0).dismissAllowingStateLoss();
    }

    public static final void onChanged$38(AObjectS167S0100000_30 aObjectS167S0100000_30, Object obj) {
        ((LiveOpenFeatureChooseFragment) aObjectS167S0100000_30.l0).dismissAllowingStateLoss();
    }

    public static final void onChanged$6(AObjectS167S0100000_30 aObjectS167S0100000_30, Object obj) {
        ((PreviewCategorySelectFragment) aObjectS167S0100000_30.l0).onNotifyDataChanged();
    }

    public AObjectS167S0100000_30(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onChanged$11(AObjectS167S0100000_30 aObjectS167S0100000_30, Object obj) {
        ((PreviewGameCategoryWidget) aObjectS167S0100000_30.l0).Hh((Integer) obj);
    }

    public static final void onChanged$12(AObjectS167S0100000_30 aObjectS167S0100000_30, Object obj) {
        ((PreviewLiveTagWidget) aObjectS167S0100000_30.l0).Eh((CategoryNode) obj);
    }

    public static final void onChanged$17(AObjectS167S0100000_30 aObjectS167S0100000_30, Object obj) {
        C1445390nbi c1445390nbi = (C1445390nbi) aObjectS167S0100000_30.l0;
        DialogFragment dialogFragment = c1445390nbi.b;
        if (dialogFragment != null) {
            dialogFragment.dismiss();
        }
        c1445390nbi.b = null;
    }

    public static final void onChanged$18(AObjectS167S0100000_30 aObjectS167S0100000_30, Object obj) {
        ((ForenoticeEntryDialog) aObjectS167S0100000_30.l0).onDataChanged((Boolean) obj);
    }

    public static final void onChanged$2(AObjectS167S0100000_30 aObjectS167S0100000_30, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(((C1452010nmO) aObjectS167S0100000_30.l0).e);
    }

    public static final void onChanged$30(AObjectS167S0100000_30 aObjectS167S0100000_30, Object obj) {
        ((StartLiveWidgetBase) aObjectS167S0100000_30.l0).onRequestRecordPermissionEvent((Intent) obj);
    }

    public static final void onChanged$34(AObjectS167S0100000_30 aObjectS167S0100000_30, Object obj) {
        ((C1443310nYM) aObjectS167S0100000_30.l0).LIZ.invoke();
    }

    public static final void onChanged$35(AObjectS167S0100000_30 aObjectS167S0100000_30, Object obj) {
        C1451910nmE c1451910nmE = (C1451910nmE) aObjectS167S0100000_30.l0;
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(c1451910nmE.f);
        c1451910nmE.LIZLLL(false);
    }

    public static final void onChanged$4(AObjectS167S0100000_30 aObjectS167S0100000_30, Object obj) {
        C1452010nmO c1452010nmO = (C1452010nmO) aObjectS167S0100000_30.l0;
        c1452010nmO.LJIIJJI();
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(c1452010nmO.e);
    }

    public static final void onChanged$40(AObjectS167S0100000_30 aObjectS167S0100000_30, Object obj) {
        ((C1463060o4D) aObjectS167S0100000_30.l0).xV((List) obj);
    }

    public static final void onChanged$48(AObjectS167S0100000_30 aObjectS167S0100000_30, Object obj) {
        ((C1463070o4E) aObjectS167S0100000_30.l0).wV((List) obj);
    }

    public static final void onChanged$5(AObjectS167S0100000_30 aObjectS167S0100000_30, Object obj) {
        ((PreviewCategorySelectFragment) aObjectS167S0100000_30.l0).onCategoryFetched((HashMap) obj);
    }

    public static final void onChanged$60(AObjectS167S0100000_30 aObjectS167S0100000_30, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            ((PreviewShelfManagementActivityV2) aObjectS167S0100000_30.l0).c4();
        }
    }

    public static final void onChanged$61(AObjectS167S0100000_30 aObjectS167S0100000_30, Object obj) {
        List<ShelfCardInfo> list = (List) obj;
        if (list != null) {
            ((AudienceShelfDisplayDialog) aObjectS167S0100000_30.l0).notifyVisibleCardInfoListChange(list);
        }
    }

    public static final void onChanged$65(AObjectS167S0100000_30 aObjectS167S0100000_30, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            ((CommonShelfDisplayDialog) aObjectS167S0100000_30.l0).dismissAllowingStateLoss();
        }
    }

    public static final void onChanged$7(AObjectS167S0100000_30 aObjectS167S0100000_30, Object obj) {
        ((PreviewCategoryWidget) aObjectS167S0100000_30.l0).Dh((HashMap) obj);
    }

    public static final void onChanged$75(AObjectS167S0100000_30 aObjectS167S0100000_30, Object obj) {
        ((AnnouncementSettingDialog) aObjectS167S0100000_30.l0).refreshSubmitBtnStatus(Intrinsics.areEqual(obj, Boolean.TRUE));
    }

    public static final void onChanged$8(AObjectS167S0100000_30 aObjectS167S0100000_30, Object obj) {
        ((PreviewCategoryWidget) aObjectS167S0100000_30.l0).zh((CategoryScene) obj);
    }

    public static final void onChanged$9(AObjectS167S0100000_30 aObjectS167S0100000_30, Object obj) {
        ((PreviewGameCategoryWidget) aObjectS167S0100000_30.l0).Eh((CategoryNode) obj);
    }

    public static final void onChanged$1(AObjectS167S0100000_30 aObjectS167S0100000_30, Object obj) {
        HeadsetController headsetController = (HeadsetController) aObjectS167S0100000_30.l0;
        RoomCenterDialog roomCenterDialog = headsetController.LJFF;
        if (roomCenterDialog != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(roomCenterDialog);
            C1451610nlk c1451610nlk = headsetController.LIZJ;
            c1451610nlk.getClass();
            c1451610nlk.f.add(roomCenterDialog);
        }
    }

    public static final void onChanged$16(AObjectS167S0100000_30 aObjectS167S0100000_30, Object obj) {
        ((C1445340nbd) ((C1445390nbi) aObjectS167S0100000_30.l0).d.getValue()).LIZ((HashMap) obj, null);
    }

    public static final void onChanged$26(AObjectS167S0100000_30 aObjectS167S0100000_30, Object obj) {
        ((PreviewAnnouncementWidget) aObjectS167S0100000_30.l0).getClass();
        ALogger.i("PreviewLiveNoticeWidget", "PreviewAnnouncementWidget observe announce info changed");
        ((PreviewAnnouncementWidget) aObjectS167S0100000_30.l0).Ch((AnnouncementInfo) obj);
    }

    public static final void onChanged$27(AObjectS167S0100000_30 aObjectS167S0100000_30, Object obj) {
        IVoiceLiveTheme iVoiceLiveTheme = (IVoiceLiveTheme) obj;
        if (iVoiceLiveTheme != null) {
            PreviewAudioRoomLayoutWidget previewAudioRoomLayoutWidget = (PreviewAudioRoomLayoutWidget) aObjectS167S0100000_30.l0;
            InterfaceC1443860nZF interfaceC1443860nZF = previewAudioRoomLayoutWidget.u;
            if (interfaceC1443860nZF != null) {
                interfaceC1443860nZF.LLFF(iVoiceLiveTheme);
            }
            previewAudioRoomLayoutWidget.y = iVoiceLiveTheme;
        }
    }

    public static final void onChanged$28(AObjectS167S0100000_30 aObjectS167S0100000_30, Object obj) {
        ViewOnClickListenerC945140aar viewOnClickListenerC945140aar;
        Integer num = (Integer) obj;
        if (num != null) {
            PreviewCoverPickerWidget previewCoverPickerWidget = (PreviewCoverPickerWidget) aObjectS167S0100000_30.l0;
            if (num.intValue() == 1 && (viewOnClickListenerC945140aar = previewCoverPickerWidget.r) != null) {
                viewOnClickListenerC945140aar.LJII();
            }
        }
    }

    public static final void onChanged$3(AObjectS167S0100000_30 aObjectS167S0100000_30, Object obj) {
        VolumeController volumeController = (VolumeController) aObjectS167S0100000_30.l0;
        RoomCenterDialog roomCenterDialog = volumeController.LIZLLL;
        if (roomCenterDialog != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(roomCenterDialog);
            C1451610nlk c1451610nlk = volumeController.LIZJ;
            c1451610nlk.getClass();
            c1451610nlk.f.add(roomCenterDialog);
        }
    }

    public static final void onChanged$37(AObjectS167S0100000_30 aObjectS167S0100000_30, Object obj) {
        if (C637580Osr.LIZ()) {
            ((LiveOpenFeatureChooseFragment) aObjectS167S0100000_30.l0).openSearchFragmentV3();
        } else {
            ((LiveOpenFeatureChooseFragment) aObjectS167S0100000_30.l0).openSearchFragment();
        }
    }

    public static final void onChanged$44(AObjectS167S0100000_30 aObjectS167S0100000_30, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            ((C1463270o4Y) aObjectS167S0100000_30.l0).BV(true);
        } else {
            ((C1463270o4Y) aObjectS167S0100000_30.l0).BV(false);
        }
    }

    public static final void onChanged$49(AObjectS167S0100000_30 aObjectS167S0100000_30, Object obj) {
        ((LinkSecurityMonitor) aObjectS167S0100000_30.l0).getClass();
        DataCenter dataCenter = C309360Bxj.LJIIJ().getDataCenter();
        if (dataCenter != null) {
            dataCenter.removeObserver(aObjectS167S0100000_30);
        }
        ((LinkSecurityMonitor) aObjectS167S0100000_30.l0).LJI();
    }

    public static final void onChanged$62(AObjectS167S0100000_30 aObjectS167S0100000_30, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.TRUE) && !((AudienceShelfDisplayDialog) aObjectS167S0100000_30.l0).isFirstIn) {
            ToastUtil.centerToast("主播已更新内容");
        }
    }

    public static final void onChanged$63(AObjectS167S0100000_30 aObjectS167S0100000_30, Object obj) {
        ((AudienceShelfDisplayDialog) aObjectS167S0100000_30.l0).getShelfDisplayAdapter().setItems((List) obj);
        ((AudienceShelfDisplayDialog) aObjectS167S0100000_30.l0).getShelfDisplayAdapter().notifyDataSetChanged();
    }

    public static final void onChanged$67(AObjectS167S0100000_30 aObjectS167S0100000_30, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            ((MiniGameFeaturePanelDialog) aObjectS167S0100000_30.l0).dismissAllowingStateLoss();
            ToastUtil.centerToast(R.string.__res_0x7f11a8c6);
        } else {
            ToastUtil.centerToast(R.string.__res_0x7f11a8d2);
        }
    }

    public static final void onChanged$69(AObjectS167S0100000_30 aObjectS167S0100000_30, Object obj) {
        ALogger.d("announcement", "announce entry widget observe announce info changed");
        ((AnnouncementEntryWidget) aObjectS167S0100000_30.l0).uh((AnnouncementInfo) obj);
    }

    public static final void onChanged$14(AObjectS167S0100000_30 aObjectS167S0100000_30, Object obj) {
        HashMap map = (HashMap) obj;
        C1445310nba c1445310nba = (C1445310nba) ((C1445300nbZ) aObjectS167S0100000_30.l0).d.getValue();
        if (map != null) {
            List list = (List) map.get(c1445310nba.LIZJ);
            if (list != null) {
                list.isEmpty();
                return;
            }
            return;
        }
        c1445310nba.getClass();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$20(AObjectS167S0100000_30 aObjectS167S0100000_30, Object obj) throws JSONException {
        C1430760nE7 c1430760nE7 = (C1430760nE7) obj;
        if (c1430760nE7 != null) {
            StartLiveAuthorizeService startLiveAuthorizeService = (StartLiveAuthorizeService) aObjectS167S0100000_30.l0;
            T t2 = c1430760nE7.data;
            if (t2 != 0 && ((C1449110nhi) t2).LJ()) {
                T data = c1430760nE7.data;
                Intrinsics.checkNotNullExpressionValue(data, "data");
                startLiveAuthorizeService.LIZLLL((C1449110nhi) data);
            } else {
                startLiveAuthorizeService.LIZ();
            }
            C936910aNa.LJIIIIZZ("ttlive_create_room_route_all", 60, null);
        }
    }

    public static final void onChanged$29(AObjectS167S0100000_30 aObjectS167S0100000_30, Object obj) {
        Integer num = (Integer) obj;
        if (num != null && num.intValue() == 1) {
            ((PreviewSelectTitleWidget) aObjectS167S0100000_30.l0).vh().cm1().setValue(String.valueOf(((AppCompatEditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((PreviewSelectTitleWidget) aObjectS167S0100000_30.l0).contentView, R.id._1b9_res_0x7f0ab219)).getText()));
        }
    }

    public static final void onChanged$33(AObjectS167S0100000_30 aObjectS167S0100000_30, Object obj) {
        ScheduledSettingInfo value;
        InterfaceC1162204Zt<PermissionResult> interfaceC1162204ZtOl1;
        PermissionResult value2;
        C1443310nYM c1443310nYM = (C1443310nYM) aObjectS167S0100000_30.l0;
        c1443310nYM.getClass();
        if (Intrinsics.areEqual(obj, Boolean.TRUE) && (value = c1443310nYM.LIZ().e.getValue()) != null) {
            PreviewWidgetContext.H.getClass();
            PreviewWidgetContext previewWidgetContextLIZ = C303170Bnk.LIZ();
            if (previewWidgetContextLIZ != null && (interfaceC1162204ZtOl1 = previewWidgetContextLIZ.ol1()) != null && (value2 = interfaceC1162204ZtOl1.getValue()) != null) {
                value2.broadcastConfig = value;
            }
        }
    }

    public static final void onChanged$41(AObjectS167S0100000_30 aObjectS167S0100000_30, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            C1463270o4Y c1463270o4Y = (C1463270o4Y) aObjectS167S0100000_30.l0;
            if (c1463270o4Y.isAdded()) {
                LinearLayout linearLayout = c1463270o4Y.n;
                if (linearLayout != null) {
                    UtilityKotlinExtentionsKt.LJIJJLI(linearLayout, false);
                }
                RecyclerView recyclerView = c1463270o4Y.p;
                if (recyclerView != null) {
                    UtilityKotlinExtentionsKt.LJIJJLI(recyclerView, false);
                }
                c1463270o4Y.zV();
            }
        }
    }

    public static final void onChanged$43(AObjectS167S0100000_30 aObjectS167S0100000_30, Object obj) {
        List<?> list = (List) obj;
        if (list != null) {
            C1463270o4Y c1463270o4Y = (C1463270o4Y) aObjectS167S0100000_30.l0;
            if (c1463270o4Y.isAdded()) {
                loop0: while (true) {
                    int i = 0;
                    for (Object obj2 : list) {
                        if (obj2 instanceof C1462500o3J) {
                            ((C1462500o3J) obj2).E = i % 5;
                            i++;
                        }
                    }
                }
                RecyclerView recyclerView = c1463270o4Y.p;
                if (recyclerView != null) {
                    UtilityKotlinExtentionsKt.LJIJJLI(recyclerView, true);
                }
                C849740XEz c849740XEz = c1463270o4Y.h;
                if (c849740XEz != null) {
                    c849740XEz.a = list;
                    c849740XEz.notifyDataSetChanged();
                }
            }
        }
    }

    public static final void onChanged$56(AObjectS167S0100000_30 aObjectS167S0100000_30, Object obj) {
        List<? extends Object> list = (List) obj;
        ((BaseAnchorShelfDisplayDialog) aObjectS167S0100000_30.l0).getShelfDisplayAdapter().setItems(list);
        ((BaseAnchorShelfDisplayDialog) aObjectS167S0100000_30.l0).getShelfDisplayAdapter().notifyDataSetChanged();
        C1473780oLV<Object> c1473780oLV = ((BaseAnchorShelfDisplayDialog) aObjectS167S0100000_30.l0).scrollReporter;
        if (c1473780oLV != null) {
            Intrinsics.checkNotNull(list);
            c1473780oLV.LIZLLL(list);
        }
    }

    public static final void onChanged$66(AObjectS167S0100000_30 aObjectS167S0100000_30, Object obj) {
        C1468080oCJ c1468080oCJ = (C1468080oCJ) obj;
        if (c1468080oCJ.LIZ() && IsNotNullOrEmptyKt.isNotNullOrEmpty(c1468080oCJ.LIZIZ())) {
            View view_$_findCachedViewById = ((MiniGameFeaturePanelDialog) aObjectS167S0100000_30.l0)._$_findCachedViewById(R.id.p8h);
            if (view_$_findCachedViewById != null) {
                view_$_findCachedViewById.setVisibility(0);
                return;
            }
            return;
        }
        View view_$_findCachedViewById2 = ((MiniGameFeaturePanelDialog) aObjectS167S0100000_30.l0)._$_findCachedViewById(R.id.p8h);
        if (view_$_findCachedViewById2 == null) {
            return;
        }
        view_$_findCachedViewById2.setVisibility(8);
    }

    public static final void onChanged$71(AObjectS167S0100000_30 aObjectS167S0100000_30, Object obj) {
        ALogger.d("announcement", "announce setting dialog observe announce info changed");
        UtilityKotlinExtentionsKt.LJIL(((AnnouncementSettingDialog) aObjectS167S0100000_30.l0)._$_findCachedViewById(R.id.qcn));
        ((AnnouncementSettingDialog) aObjectS167S0100000_30.l0).renderAnnouncementInfo((AnnouncementInfo) obj);
        AnnouncementViewModel announcementViewModel = ((AnnouncementSettingDialog) aObjectS167S0100000_30.l0).viewModel;
        if (announcementViewModel != null) {
            announcementViewModel.Zk1();
        }
    }

    public static final void onChanged$73(AObjectS167S0100000_30 aObjectS167S0100000_30, Object obj) {
        String strLIZIZ;
        C182W c182w = (C182W) obj;
        if (c182w != null) {
            TextView textView = (TextView) ((AnnouncementSettingDialog) aObjectS167S0100000_30.l0)._$_findCachedViewById(R.id.qda);
            if (c182w.LIZJ.length() > 0) {
                strLIZIZ = c182w.LIZJ;
            } else {
                strLIZIZ = c182w.LIZIZ();
            }
            textView.setText(strLIZIZ);
        }
    }

    public static final void onChanged$74(AObjectS167S0100000_30 aObjectS167S0100000_30, Object obj) {
        String content;
        AnnouncementRandomContent announcementRandomContent = (AnnouncementRandomContent) obj;
        TextView textView = (TextView) ((AnnouncementSettingDialog) aObjectS167S0100000_30.l0)._$_findCachedViewById(R.id.qb_);
        if (announcementRandomContent == null || (content = announcementRandomContent.getContent()) == null) {
            content = "";
        }
        textView.setText(content);
        ((AnnouncementSettingDialog) aObjectS167S0100000_30.l0)._$_findCachedViewById(R.id.qb__res_0x7f0a6cb4).requestFocus();
    }

    public static final void onChanged$77(AObjectS167S0100000_30 aObjectS167S0100000_30, Object obj) {
        TextView textView;
        String strLIZIZ;
        C182W c182w = (C182W) obj;
        if (c182w != null && (textView = (TextView) ((AnnouncementSettingDialog2) aObjectS167S0100000_30.l0)._$_findCachedViewById(R.id.qda)) != null) {
            if (c182w.LIZJ.length() > 0) {
                strLIZIZ = c182w.LIZJ;
            } else {
                strLIZIZ = c182w.LIZIZ();
            }
            textView.setText(strLIZIZ);
        }
    }

    public static final void onChanged$78(AObjectS167S0100000_30 aObjectS167S0100000_30, Object obj) {
        String content;
        AnnouncementRandomContent announcementRandomContent = (AnnouncementRandomContent) obj;
        TextView textView = (TextView) ((AnnouncementSettingDialog2) aObjectS167S0100000_30.l0)._$_findCachedViewById(R.id.qb_);
        if (textView != null) {
            if (announcementRandomContent == null || (content = announcementRandomContent.getContent()) == null) {
                content = "";
            }
            textView.setText(content);
        }
        View view_$_findCachedViewById = ((AnnouncementSettingDialog2) aObjectS167S0100000_30.l0)._$_findCachedViewById(R.id.qb__res_0x7f0a6cb4);
        if (view_$_findCachedViewById != null) {
            view_$_findCachedViewById.requestFocus();
        }
    }

    public static final void onChanged$80(AObjectS167S0100000_30 aObjectS167S0100000_30, Object obj) {
        String str;
        C1488010oiS c1488010oiS = (C1488010oiS) obj;
        String logTag = ((AnnouncementSettingDialog2) aObjectS167S0100000_30.l0).getLogTag();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("switch tip toast change :");
        if (c1488010oiS == null || (str = c1488010oiS.LIZ) == null) {
            str = "";
        }
        sb.append(str);
        ALogger.d(logTag, StringBuilderCache.release(sb));
    }

    public static final void onChanged$83(AObjectS167S0100000_30 aObjectS167S0100000_30, Object obj) {
        ALogger.d("announcement", "announce setting dialog observe announce info changed");
        UtilityKotlinExtentionsKt.LJIL(((AnnouncementSettingDialog2) aObjectS167S0100000_30.l0)._$_findCachedViewById(R.id.qcn));
        ((AnnouncementSettingDialog2) aObjectS167S0100000_30.l0).renderAnnouncementInfo((AnnouncementInfo) obj);
        AnnouncementViewModel announcementViewModel = ((AnnouncementSettingDialog2) aObjectS167S0100000_30.l0).viewModel;
        if (announcementViewModel != null) {
            announcementViewModel.Zk1();
        }
    }

    public static final void onChanged$85(AObjectS167S0100000_30 aObjectS167S0100000_30, Object obj) {
        Long lValueOf;
        RoomDecoration roomDecoration;
        C262390A9y textFontConfig;
        AudienceStickerWrapperWidget audienceStickerWrapperWidget = (AudienceStickerWrapperWidget) aObjectS167S0100000_30.l0;
        C1480580oWT c1480580oWT = audienceStickerWrapperWidget.l;
        if (c1480580oWT != null) {
            RoomDecoration roomDecoration2 = c1480580oWT.LIZ;
            C262390A9y textFontConfig2 = null;
            if (roomDecoration2 != null && (textFontConfig = roomDecoration2.getTextFontConfig()) != null) {
                lValueOf = Long.valueOf(textFontConfig.b);
            } else {
                lValueOf = null;
            }
            if (LiveStickerTtfUtil.LIZ(lValueOf)) {
                C1480580oWT c1480580oWT2 = audienceStickerWrapperWidget.l;
                if (c1480580oWT2 != null) {
                    audienceStickerWrapperWidget.Jg(c1480580oWT2.LIZ, c1480580oWT2.LIZIZ);
                }
                audienceStickerWrapperWidget.l = null;
                return;
            }
            C1480580oWT c1480580oWT3 = audienceStickerWrapperWidget.l;
            if (c1480580oWT3 != null && (roomDecoration = c1480580oWT3.LIZ) != null) {
                textFontConfig2 = roomDecoration.getTextFontConfig();
            }
            LiveStickerTtfUtil.LIZIZ(textFontConfig2);
        }
    }

    public static final void onChanged$0(AObjectS167S0100000_30 aObjectS167S0100000_30, Object obj) {
        AccessibilityController accessibilityController = (AccessibilityController) aObjectS167S0100000_30.l0;
        RoomCenterDialog roomCenterDialog = accessibilityController.LJ;
        if (roomCenterDialog != null) {
            accessibilityController.LJIIIIZZ = true;
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(roomCenterDialog);
            C1451610nlk c1451610nlk = accessibilityController.LIZJ;
            c1451610nlk.getClass();
            c1451610nlk.f.add(roomCenterDialog);
            HashMap map = new HashMap();
            map.put("anchor_id", accessibilityController.LIZLLL.getOwnerUserIdString());
            map.put("room_id", accessibilityController.LIZLLL.getIdStr());
            C2359291HGy.LIZLLL().sendLog("livesdk_microphone_accessibility_popups_show", map, new Object[0]);
            CoreLinkTrace.LJIIIIZZ(LiveMode.SCREEN_RECORD, "game_broadcast_core_trace_on_mic_audio_interrupted");
            AccessibilityController.LIZ("mic_audio_interrupted");
        }
    }

    public static final void onChanged$10(AObjectS167S0100000_30 aObjectS167S0100000_30, Object obj) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        String str = (String) obj;
        PreviewGameCategoryWidget previewGameCategoryWidget = (PreviewGameCategoryWidget) aObjectS167S0100000_30.l0;
        previewGameCategoryWidget.getClass();
        if (!TextUtils.isEmpty(str)) {
            View view = previewGameCategoryWidget.contentView;
            if (view != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c8i);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            if (textView != null) {
                textView.setText(str);
            }
            StartLiveViewModel startLiveViewModelBh = previewGameCategoryWidget.Bh();
            InterfaceC1162304Zu interfaceC1162304Zu = (InterfaceC1162304Zu) startLiveViewModelBh.Z.LIZ(startLiveViewModelBh, StartLiveViewModel.B4[46]);
            Intrinsics.checkNotNull(str);
            interfaceC1162304Zu.setValue(str);
        }
        PreviewCategoryDialog previewCategoryDialog = previewGameCategoryWidget.q;
        if (previewCategoryDialog != null) {
            previewCategoryDialog.dismiss();
        }
        previewGameCategoryWidget.q = null;
    }

    public static final void onChanged$23(AObjectS167S0100000_30 aObjectS167S0100000_30, Object obj) {
        LiveMode liveMode;
        InterfaceC1162704Zy<C1445810ncO> interfaceC1162704ZyIl1;
        AnchorVideoResolutionImpl anchorVideoResolutionImpl;
        String str = (String) obj;
        Object objLIZIZ = C1566205xx.LIZ.LIZIZ(IResolutionInfoService.class);
        Integer numValueOf = null;
        if ((objLIZIZ instanceof AnchorVideoResolutionImpl) && (anchorVideoResolutionImpl = (AnchorVideoResolutionImpl) objLIZIZ) != null) {
            liveMode = anchorVideoResolutionImpl.d;
        } else {
            liveMode = null;
        }
        LiveMode liveMode2 = LiveMode.SCREEN_RECORD;
        if (liveMode == liveMode2 && ((PreviewBWProbeContext) aObjectS167S0100000_30.l0).j == liveMode2) {
            PreviewDataContext.c.getClass();
            StartLiveViewModel startLiveViewModel = (StartLiveViewModel) C302980BnR.LIZ(StartLiveViewModel.class);
            if (startLiveViewModel != null && (interfaceC1162704ZyIl1 = startLiveViewModel.Il1()) != null) {
                PreviewBWProbeContext previewBWProbeContext = (PreviewBWProbeContext) aObjectS167S0100000_30.l0;
                C1445810ncO value = interfaceC1162704ZyIl1.getValue();
                if (value != null) {
                    value.LIZJ = !Intrinsics.areEqual(str, previewBWProbeContext.r) ? 1 : 0;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("observe cur resolution change ");
                sb.append(str);
                sb.append(" , is user select ");
                C1445810ncO value2 = interfaceC1162704ZyIl1.getValue();
                if (value2 != null) {
                    numValueOf = Integer.valueOf(value2.LIZJ);
                }
                sb.append(numValueOf);
                previewBWProbeContext.el1(StringBuilderCache.release(sb));
            }
        }
    }

    public static final void onChanged$25(AObjectS167S0100000_30 aObjectS167S0100000_30, Object obj) {
        ScheduledSettingInfo scheduledSettingInfo;
        ScheduledSettingInfo scheduledSettingInfo2;
        ForenoticeEntryWidget forenoticeEntryWidget = (ForenoticeEntryWidget) aObjectS167S0100000_30.l0;
        forenoticeEntryWidget.getClass();
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            LiveSwitchButton liveSwitchButton = forenoticeEntryWidget.q;
            if (liveSwitchButton != null && (scheduledSettingInfo2 = forenoticeEntryWidget.s) != null) {
                scheduledSettingInfo2.setMasterSwitch(liveSwitchButton.isChecked());
            }
            LiveSwitchButton liveSwitchButton2 = forenoticeEntryWidget.u;
            if (liveSwitchButton2 != null && (scheduledSettingInfo = forenoticeEntryWidget.s) != null) {
                scheduledSettingInfo.setPushSwitch(liveSwitchButton2.isChecked() ? 1 : 0);
            }
            if (forenoticeEntryWidget.v) {
                forenoticeEntryWidget.Jg();
                if (forenoticeEntryWidget.x) {
                    forenoticeEntryWidget.Kg();
                }
            }
            if (forenoticeEntryWidget.w) {
                forenoticeEntryWidget.Kg();
                if (forenoticeEntryWidget.y) {
                    forenoticeEntryWidget.Jg();
                }
            }
        } else {
            ToastUtil.systemToast(forenoticeEntryWidget.context, R.string.__res_0x7f119465);
            LiveSwitchButton liveSwitchButton3 = forenoticeEntryWidget.q;
            if (liveSwitchButton3 != null) {
                liveSwitchButton3.toggle();
            }
        }
        forenoticeEntryWidget.v = false;
        forenoticeEntryWidget.w = false;
        forenoticeEntryWidget.x = false;
        forenoticeEntryWidget.y = false;
    }

    public static final void onChanged$31(AObjectS167S0100000_30 aObjectS167S0100000_30, Object obj) {
        RevPkResult revPkResultDc;
        EffectLiveBroadcastActivityProxy effectLiveBroadcastActivityProxy;
        LiveGestureMagicDialogFragmentVCD liveGestureMagicDialogFragmentVCD;
        if (obj == RevPkState.PENAL) {
            if (((ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class)).getPkServiceExternal() != null) {
                revPkResultDc = ((ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class)).getPkServiceExternal().Dc();
            } else {
                revPkResultDc = null;
            }
            if (revPkResultDc == RevPkResult.RIGHT_WON && (effectLiveBroadcastActivityProxy = ((C1439550nSI) aObjectS167S0100000_30.l0).g) != null) {
                if (effectLiveBroadcastActivityProxy.l.LJ()) {
                    effectLiveBroadcastActivityProxy.l.LIZIZ(false);
                }
                EffectLiveBroadcastActivityProxy effectLiveBroadcastActivityProxy2 = ((C1439550nSI) aObjectS167S0100000_30.l0).g;
                LiveGestureMagicDialogFragmentVCD liveGestureMagicDialogFragmentVCD2 = effectLiveBroadcastActivityProxy2.k;
                if (liveGestureMagicDialogFragmentVCD2 != null && liveGestureMagicDialogFragmentVCD2.isShowing() && (liveGestureMagicDialogFragmentVCD = effectLiveBroadcastActivityProxy2.k) != null) {
                    liveGestureMagicDialogFragmentVCD.dismissAllowingStateLoss();
                }
            }
        }
    }

    public static final void onChanged$32(AObjectS167S0100000_30 aObjectS167S0100000_30, Object obj) {
        RevPkResult revPkResultDc;
        EffectLiveBroadcastActivityProxy effectLiveBroadcastActivityProxy;
        LiveGestureMagicDialogFragmentVCD liveGestureMagicDialogFragmentVCD;
        if (obj == RevPkState.PENAL) {
            if (((ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class)).getPkServiceExternal() != null) {
                revPkResultDc = ((ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class)).getPkServiceExternal().Dc();
            } else {
                revPkResultDc = null;
            }
            if (revPkResultDc == RevPkResult.RIGHT_WON && (effectLiveBroadcastActivityProxy = ((C1439560nSJ) aObjectS167S0100000_30.l0).g) != null) {
                if (effectLiveBroadcastActivityProxy.l.LJ()) {
                    effectLiveBroadcastActivityProxy.l.LIZIZ(false);
                }
                EffectLiveBroadcastActivityProxy effectLiveBroadcastActivityProxy2 = ((C1439560nSJ) aObjectS167S0100000_30.l0).g;
                LiveGestureMagicDialogFragmentVCD liveGestureMagicDialogFragmentVCD2 = effectLiveBroadcastActivityProxy2.k;
                if (liveGestureMagicDialogFragmentVCD2 != null && liveGestureMagicDialogFragmentVCD2.isShowing() && (liveGestureMagicDialogFragmentVCD = effectLiveBroadcastActivityProxy2.k) != null) {
                    liveGestureMagicDialogFragmentVCD.dismissAllowingStateLoss();
                }
            }
        }
    }

    public static final void onChanged$42(AObjectS167S0100000_30 aObjectS167S0100000_30, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            C1463270o4Y c1463270o4Y = (C1463270o4Y) aObjectS167S0100000_30.l0;
            if (c1463270o4Y.isAdded()) {
                LivePagerSlidingTabStrip livePagerSlidingTabStrip = c1463270o4Y.o;
                if (livePagerSlidingTabStrip != null) {
                    UtilityKotlinExtentionsKt.LJIJJLI(livePagerSlidingTabStrip, false);
                }
                ViewPager viewPager = c1463270o4Y.q;
                if (viewPager != null) {
                    UtilityKotlinExtentionsKt.LJIJJLI(viewPager, false);
                }
                RecyclerView recyclerView = c1463270o4Y.p;
                if (recyclerView != null) {
                    UtilityKotlinExtentionsKt.LJIJJLI(recyclerView, true);
                }
                C1463160o4N c1463160o4N = c1463270o4Y.d;
                if (c1463160o4N != null) {
                    c1463160o4N.LJJI(CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList());
                }
                c1463270o4Y.EV(60, 80, c1463270o4Y.w);
                LinearLayout linearLayout = c1463270o4Y.n;
                if (linearLayout != null) {
                    UtilityKotlinExtentionsKt.LJIJJLI(linearLayout, true);
                }
                TextView textView = c1463270o4Y.u;
                if (textView != null) {
                    UtilityKotlinExtentionsKt.LJIJJLI(textView, false);
                }
                TextView textView2 = c1463270o4Y.v;
                if (textView2 != null) {
                    UtilityKotlinExtentionsKt.LJIJJLI(textView2, false);
                }
                TextView textView3 = c1463270o4Y.w;
                if (textView3 != null) {
                    UtilityKotlinExtentionsKt.LJIJJLI(textView3, true);
                }
                HSImageView hSImageView = c1463270o4Y.r;
                if (hSImageView != null) {
                    UtilityKotlinExtentionsKt.LJIJJLI(hSImageView, false);
                }
                TextView textView4 = c1463270o4Y.w;
                if (textView4 != null) {
                    textView4.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a8ef));
                }
            }
        }
    }

    public static final void onChanged$46(AObjectS167S0100000_30 aObjectS167S0100000_30, Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            C1463270o4Y c1463270o4Y = (C1463270o4Y) aObjectS167S0100000_30.l0;
            bool.booleanValue();
            if (c1463270o4Y.isAdded()) {
                RecyclerView recyclerView = c1463270o4Y.p;
                if (recyclerView != null) {
                    UtilityKotlinExtentionsKt.LJIJJLI(recyclerView, false);
                }
                LivePagerSlidingTabStrip livePagerSlidingTabStrip = c1463270o4Y.o;
                if (livePagerSlidingTabStrip != null) {
                    UtilityKotlinExtentionsKt.LJIJJLI(livePagerSlidingTabStrip, false);
                }
                ViewPager viewPager = c1463270o4Y.q;
                if (viewPager != null) {
                    UtilityKotlinExtentionsKt.LJIJJLI(viewPager, false);
                }
                c1463270o4Y.zV();
                C1463160o4N c1463160o4N = c1463270o4Y.d;
                if (c1463160o4N != null) {
                    c1463160o4N.LJJI(CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList());
                }
                c1463270o4Y.EV(100, 0, c1463270o4Y.r);
                LinearLayout linearLayout = c1463270o4Y.n;
                if (linearLayout != null) {
                    UtilityKotlinExtentionsKt.LJIJJLI(linearLayout, true);
                }
                HSImageView hSImageView = c1463270o4Y.r;
                if (hSImageView != null) {
                    hSImageView.setImageResource(R.drawable.__res_0x7f086781);
                }
                HSImageView hSImageView2 = c1463270o4Y.r;
                if (hSImageView2 != null) {
                    UtilityKotlinExtentionsKt.LJIJJLI(hSImageView2, true);
                }
                TextView textView = c1463270o4Y.w;
                if (textView != null) {
                    UtilityKotlinExtentionsKt.LJIJJLI(textView, true);
                }
                TextView textView2 = c1463270o4Y.w;
                if (textView2 != null) {
                    textView2.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a8ef));
                }
                TextView textView3 = c1463270o4Y.u;
                if (textView3 != null) {
                    UtilityKotlinExtentionsKt.LJIJJLI(textView3, false);
                }
                TextView textView4 = c1463270o4Y.v;
                if (textView4 != null) {
                    UtilityKotlinExtentionsKt.LJIJJLI(textView4, false);
                }
            }
        }
    }

    public static final void onChanged$54(AObjectS167S0100000_30 aObjectS167S0100000_30, Object obj) {
        int size;
        MiniAppChooseSearchRepository miniAppChooseSearchRepository;
        LinkedList<String> linkedList;
        LinkedList data = (LinkedList) obj;
        C1358850lM8 c1358850lM8 = (C1358850lM8) ((MiniAppChooseSearchFragment) aObjectS167S0100000_30.l0).f.getValue();
        Intrinsics.checkNotNull(data);
        c1358850lM8.getClass();
        Intrinsics.checkNotNullParameter(data, "data");
        c1358850lM8.a = data;
        c1358850lM8.notifyDataSetChanged();
        MiniAppChooseSearchViewModel miniAppChooseSearchViewModel = ((MiniAppChooseSearchFragment) aObjectS167S0100000_30.l0).e;
        if (miniAppChooseSearchViewModel != null && (miniAppChooseSearchRepository = miniAppChooseSearchViewModel.c) != null && (linkedList = miniAppChooseSearchRepository.b.LIZ) != null) {
            size = linkedList.size();
        } else {
            size = 0;
        }
        if (((MiniAppChooseSearchFragment) aObjectS167S0100000_30.l0)._$_findCachedViewById(R.id.w9__res_0x7f0a97d8).getVisibility() == 0 && size >= 1) {
            ((MiniAppChooseSearchFragment) aObjectS167S0100000_30.l0)._$_findCachedViewById(R.id.dux).setVisibility(0);
        } else {
            ((MiniAppChooseSearchFragment) aObjectS167S0100000_30.l0)._$_findCachedViewById(R.id.dux).setVisibility(8);
        }
    }

    public static final void onChanged$58(AObjectS167S0100000_30 aObjectS167S0100000_30, Object obj) {
        String str;
        C260910A4g c260910A4g = (C260910A4g) obj;
        if (c260910A4g != null && c260910A4g.LIZ()) {
            OpenPlatformTitleBar openPlatformTitleBar = (OpenPlatformTitleBar) ((BaseAnchorShelfDisplayDialog) aObjectS167S0100000_30.l0)._$_findCachedViewById(R.id.title_bar);
            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a917);
            Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
            openPlatformTitleBar.setSecondRightTvText(strLJJIII);
            ((OpenPlatformTitleBar) ((BaseAnchorShelfDisplayDialog) aObjectS167S0100000_30.l0)._$_findCachedViewById(R.id.title_bar)).setSecondRightTvVisibility(true);
            OpenPlatformContext openPlatformContextLIZ = ((BaseAnchorShelfDisplayDialog) aObjectS167S0100000_30.l0).getMiniAppAnchorService().LIZ();
            if (openPlatformContextLIZ != null) {
                AnchorMiniAppAppLogContextService anchorMiniAppAppLogContextService = (AnchorMiniAppAppLogContextService) openPlatformContextLIZ.LIZIZ(AnchorMiniAppAppLogContextService.class);
                ShelfMicroAppInfo value = ((BaseAnchorShelfDisplayDialog) aObjectS167S0100000_30.l0).getShelfDisplayViewModel().b.getValue();
                if (value == null || (str = value.a) == null) {
                    str = "";
                }
                anchorMiniAppAppLogContextService.reportCouponEntranceShow(str, "shelf_show_page");
            }
            ((OpenPlatformTitleBar) ((BaseAnchorShelfDisplayDialog) aObjectS167S0100000_30.l0)._$_findCachedViewById(R.id.title_bar)).setOnSecondRightTvClickListener(new ACListenerS67S0100000_30((BaseAnchorShelfDisplayDialog) aObjectS167S0100000_30.l0, 32));
        }
    }

    public static final void onChanged$68(AObjectS167S0100000_30 aObjectS167S0100000_30, Object obj) {
        C1468090oCK c1468090oCK = (C1468090oCK) obj;
        if (c1468090oCK != null) {
            MiniGameFeaturePanelDialog miniGameFeaturePanelDialog = (MiniGameFeaturePanelDialog) aObjectS167S0100000_30.l0;
            TextView textView = (TextView) miniGameFeaturePanelDialog._$_findCachedViewById(R.id.x_h_res_0x7f0a9eb1);
            if (textView != null) {
                textView.setText(miniGameFeaturePanelDialog.getCountString(c1468090oCK.LIZJ()));
            }
            TextView textView2 = (TextView) miniGameFeaturePanelDialog._$_findCachedViewById(R.id.dvo);
            if (textView2 != null) {
                textView2.setText(miniGameFeaturePanelDialog.getCountString(c1468090oCK.LIZ()));
            }
            TextView textView3 = (TextView) miniGameFeaturePanelDialog._$_findCachedViewById(R.id.th_);
            if (textView3 != null) {
                textView3.setText(miniGameFeaturePanelDialog.getCountString(c1468090oCK.LIZIZ()));
            }
        }
    }

    public static final void onChanged$70(AObjectS167S0100000_30 aObjectS167S0100000_30, Object obj) {
        C1488080oiZ c1488080oiZ = (C1488080oiZ) obj;
        if (c1488080oiZ != null) {
            if (c1488080oiZ.LIZ) {
                ((LiveDoubleColorBallAnimationView) ((AnnouncementEntryWidget) aObjectS167S0100000_30.l0).f6225m.getValue()).setVisibility(0);
                ((View) ((AnnouncementEntryWidget) aObjectS167S0100000_30.l0).n.getValue()).setVisibility(8);
            } else {
                ((View) ((AnnouncementEntryWidget) aObjectS167S0100000_30.l0).n.getValue()).setVisibility(0);
                ((LiveDoubleColorBallAnimationView) ((AnnouncementEntryWidget) aObjectS167S0100000_30.l0).f6225m.getValue()).setVisibility(8);
            }
            if (c1488080oiZ.LIZJ) {
                ((View) ((AnnouncementEntryWidget) aObjectS167S0100000_30.l0).o.getValue()).setVisibility(0);
                ((View) ((AnnouncementEntryWidget) aObjectS167S0100000_30.l0).n.getValue()).setVisibility(8);
            } else {
                ((View) ((AnnouncementEntryWidget) aObjectS167S0100000_30.l0).o.getValue()).setVisibility(8);
            }
        }
    }

    public static final void onChanged$72(AObjectS167S0100000_30 aObjectS167S0100000_30, Object obj) {
        C1488080oiZ c1488080oiZ = (C1488080oiZ) obj;
        if (c1488080oiZ != null) {
            if (c1488080oiZ.LIZ) {
                UtilityKotlinExtentionsKt.LJIL(((AnnouncementSettingDialog) aObjectS167S0100000_30.l0)._$_findCachedViewById(R.id.qb7));
                ((LiveDoubleColorBallAnimationView) ((AnnouncementSettingDialog) aObjectS167S0100000_30.l0)._$_findCachedViewById(R.id.qb7)).startAnimate();
            } else {
                UtilityKotlinExtentionsKt.LJIJI(((AnnouncementSettingDialog) aObjectS167S0100000_30.l0)._$_findCachedViewById(R.id.qb7));
                ((LiveDoubleColorBallAnimationView) ((AnnouncementSettingDialog) aObjectS167S0100000_30.l0)._$_findCachedViewById(R.id.qb7)).stopAnimate();
            }
            if (c1488080oiZ.LIZIZ) {
                ((AnnouncementSettingDialog) aObjectS167S0100000_30.l0).dismiss();
            }
            if (c1488080oiZ.LIZJ) {
                UtilityKotlinExtentionsKt.LJIJJ(((AnnouncementSettingDialog) aObjectS167S0100000_30.l0)._$_findCachedViewById(R.id.qcn));
                UtilityKotlinExtentionsKt.LJIL(((AnnouncementSettingDialog) aObjectS167S0100000_30.l0)._$_findCachedViewById(R.id.qds));
            } else {
                UtilityKotlinExtentionsKt.LJIL(((AnnouncementSettingDialog) aObjectS167S0100000_30.l0)._$_findCachedViewById(R.id.qcn));
                UtilityKotlinExtentionsKt.LJIJI(((AnnouncementSettingDialog) aObjectS167S0100000_30.l0)._$_findCachedViewById(R.id.qds));
            }
        }
    }

    public static final void onChanged$76(AObjectS167S0100000_30 aObjectS167S0100000_30, Object obj) {
        C1488010oiS c1488010oiS = (C1488010oiS) obj;
        if (((AnnouncementSettingDialog) aObjectS167S0100000_30.l0).getContext() != null && c1488010oiS != null) {
            if (c1488010oiS.LIZIZ) {
                C1263404qD c1263404qD = new C1263404qD();
                c1263404qD.LIZIZ = "取消";
                C1263404qD c1263404qD2 = new C1263404qD();
                final AnnouncementSettingDialog announcementSettingDialog = (AnnouncementSettingDialog) aObjectS167S0100000_30.l0;
                c1263404qD2.LIZIZ = "确认";
                c1263404qD2.LIZJ = new InterfaceC1818706xa() { // from class: X.0oiU
                    @Override // X.InterfaceC1818706xa
                    public final void LIZ(CommonAlertDialog commonAlertDialog) {
                        AnnouncementViewModel announcementViewModel = announcementSettingDialog.viewModel;
                        if (announcementViewModel != null) {
                            AnnouncementViewModel.dl1(announcementViewModel, 1, false, false, null, 30);
                        }
                    }
                };
                Context context = announcementSettingDialog.getContext();
                Intrinsics.checkNotNull(context);
                C1872707Fa c1872707Fa = new C1872707Fa(context);
                c1872707Fa.LIZJ = c1488010oiS.LIZ;
                c1872707Fa.LJFF = CollectionsKt__CollectionsKt.listOf((Object[]) new C1263404qD[]{c1263404qD, c1263404qD2});
                c1872707Fa.LIZ();
                return;
            }
            ToastUtil.centerToast(c1488010oiS.LIZ);
        }
    }

    public static final void onChanged$81(AObjectS167S0100000_30 aObjectS167S0100000_30, Object obj) {
        boolean zAreEqual;
        NextLiveData<AnnouncementInfo> nextLiveData;
        AnnouncementInfo value;
        AnnouncementViewModel announcementViewModel = ((AnnouncementSettingDialog2) aObjectS167S0100000_30.l0).viewModel;
        if (announcementViewModel != null && (nextLiveData = announcementViewModel.f6226m) != null && (value = nextLiveData.getValue()) != null) {
            zAreEqual = Intrinsics.areEqual(value.switchStatus, Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            InterfaceC1488050oiW closeCallback = ((AnnouncementSettingDialog2) aObjectS167S0100000_30.l0).getCloseCallback();
            if (closeCallback != null) {
                closeCallback.LIZIZ();
            }
            String logTag = ((AnnouncementSettingDialog2) aObjectS167S0100000_30.l0).getLogTag();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("announce switch state change success: announceSwitch:");
            sb.append(zAreEqual);
            ALogger.d(logTag, StringBuilderCache.release(sb));
            return;
        }
        String logTag2 = ((AnnouncementSettingDialog2) aObjectS167S0100000_30.l0).getLogTag();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("announce switch state change failed announceSwitch:");
        sb2.append(zAreEqual);
        ALogger.w(logTag2, StringBuilderCache.release(sb2));
    }

    public static final void onChanged$21(AObjectS167S0100000_30 aObjectS167S0100000_30, Object obj) {
        LiveDialog liveDialog;
        StartLiveScene startLiveScene;
        VideoAudioEffectCoreManager videoAudioEffectCoreManager;
        LiveDialog liveDialog2;
        Boolean bool = (Boolean) obj;
        if (bool != null && bool.booleanValue()) {
            HashMap map = new HashMap();
            map.put("status", ProfileManager.VERSION);
            C2359291HGy.LIZLLL().sendLog("livesdk_live_resources_loading", map, new Object[0]);
            LiveDialog liveDialog3 = ((C1445720ncF) aObjectS167S0100000_30.l0).r;
            if (liveDialog3 != null && liveDialog3.isShowing() && (liveDialog2 = ((C1445720ncF) aObjectS167S0100000_30.l0).r) != null) {
                liveDialog2.dismiss();
            }
            InterfaceC1445080nbD interfaceC1445080nbD = ((C1445720ncF) aObjectS167S0100000_30.l0).f;
            if ((interfaceC1445080nbD instanceof StartLiveScene) && (startLiveScene = (StartLiveScene) interfaceC1445080nbD) != null && (videoAudioEffectCoreManager = startLiveScene.g) != null) {
                videoAudioEffectCoreManager.LJI();
                return;
            }
            return;
        }
        if (((C1445720ncF) aObjectS167S0100000_30.l0).f3337t > 10) {
            C1445280nbX.LIZ(5);
            if (((C1445720ncF) aObjectS167S0100000_30.l0).isViewValid) {
                ToastUtil.centerToast(R.string.__res_0x7f11a4d7);
            }
            LiveDialog liveDialog4 = ((C1445720ncF) aObjectS167S0100000_30.l0).r;
            if (liveDialog4 == null || !liveDialog4.isShowing() || (liveDialog = ((C1445720ncF) aObjectS167S0100000_30.l0).r) == null) {
                return;
            }
            liveDialog.dismiss();
            return;
        }
        LiveCameraResManager.INST.loadResources();
        ((C1445720ncF) aObjectS167S0100000_30.l0).f3337t++;
    }

    public static final void onChanged$36(AObjectS167S0100000_30 aObjectS167S0100000_30, Object obj) {
        InterfaceC1162704Zy<C0CHE> interfaceC1162704ZyIl1;
        KVData kVData = (KVData) obj;
        ToolbarBehaviorData toolbarBehaviorData = (ToolbarBehaviorData) kVData.getData();
        if (Intrinsics.areEqual(kVData.getKey(), "cmd_specific_behavior_un_loaded") && toolbarBehaviorData != null && toolbarBehaviorData.LIZLLL == 6 && !toolbarBehaviorData.LIZIZ) {
            C1465310o7q.LJFF("MagicBoxBehaviorV2", "receive unload icon event");
            AudienceInteractPlayBehavior audienceInteractPlayBehavior = (AudienceInteractPlayBehavior) aObjectS167S0100000_30.l0;
            C1465830o8g c1465830o8g = audienceInteractPlayBehavior.d;
            if (c1465830o8g != null) {
                c1465830o8g.LJIIZILJ = 2;
                AudienceInteractPlayBehavior.LIZIZ();
                C1465310o7q.LJFF("MagicBoxBehaviorV2", "clear resource");
                audienceInteractPlayBehavior.LJ(c1465830o8g);
                audienceInteractPlayBehavior.b.lambda$put$1("revenue_interact", Boolean.FALSE);
                Function1<? super C1465830o8g, Unit> function1 = audienceInteractPlayBehavior.h;
                if (function1 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sonicPluginMessageReceiver");
                    function1 = null;
                }
                function1.invoke(c1465830o8g);
                ((IInteractGameService) ServiceManager.LJIIJ(IInteractGameService.class)).clearCache();
                OpenPlatformMonitorUtils.LIZ.LJII(audienceInteractPlayBehavior.LIZJ(c1465830o8g), audienceInteractPlayBehavior.LIZLLL());
                C1929207aJ.w.getClass();
                C1929207aJ c1929207aJLIZ = C1929307aK.LIZ();
                if (c1929207aJLIZ != null && (interfaceC1162704ZyIl1 = c1929207aJLIZ.il1()) != null) {
                    interfaceC1162704ZyIl1.setValue(null);
                }
                AbstractC1478190oSc abstractC1478190oSc = audienceInteractPlayBehavior.f;
                if (abstractC1478190oSc != null) {
                    abstractC1478190oSc.LJFF();
                }
            }
            ((AudienceInteractPlayBehavior) aObjectS167S0100000_30.l0).d = null;
        }
    }

    public static final void onChanged$47(AObjectS167S0100000_30 aObjectS167S0100000_30, Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            C1463270o4Y c1463270o4Y = (C1463270o4Y) aObjectS167S0100000_30.l0;
            bool.booleanValue();
            if (c1463270o4Y.isAdded()) {
                c1463270o4Y.BV(false);
                RecyclerView recyclerView = c1463270o4Y.p;
                if (recyclerView != null) {
                    UtilityKotlinExtentionsKt.LJIJJLI(recyclerView, false);
                }
                LivePagerSlidingTabStrip livePagerSlidingTabStrip = c1463270o4Y.o;
                if (livePagerSlidingTabStrip != null) {
                    UtilityKotlinExtentionsKt.LJIJJLI(livePagerSlidingTabStrip, false);
                }
                ViewPager viewPager = c1463270o4Y.q;
                if (viewPager != null) {
                    UtilityKotlinExtentionsKt.LJIJJLI(viewPager, false);
                }
                c1463270o4Y.zV();
                C1463160o4N c1463160o4N = c1463270o4Y.d;
                if (c1463160o4N != null) {
                    c1463160o4N.LJJI(CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList());
                }
                c1463270o4Y.EV(70, 0, c1463270o4Y.r);
                c1463270o4Y.EV(10, 0, c1463270o4Y.w);
                c1463270o4Y.EV(30, 0, c1463270o4Y.v);
                c1463270o4Y.FV(120, c1463270o4Y.r);
                c1463270o4Y.FV(0, c1463270o4Y.v);
                TextView textView = c1463270o4Y.u;
                if (textView != null) {
                    textView.setAlpha(0.5f);
                }
                TextView textView2 = c1463270o4Y.v;
                if (textView2 != null) {
                    textView2.requestLayout();
                }
                LinearLayout linearLayout = c1463270o4Y.n;
                if (linearLayout != null) {
                    UtilityKotlinExtentionsKt.LJIJJLI(linearLayout, true);
                }
                HSImageView hSImageView = c1463270o4Y.r;
                if (hSImageView != null) {
                    UtilityKotlinExtentionsKt.LJIJJLI(hSImageView, true);
                }
                HSImageView hSImageView2 = c1463270o4Y.r;
                if (hSImageView2 != null) {
                    hSImageView2.setImageResource(R.drawable.__res_0x7f086f96);
                }
                TextView textView3 = c1463270o4Y.u;
                if (textView3 != null) {
                    UtilityKotlinExtentionsKt.LJIJJLI(textView3, true);
                }
                TextView textView4 = c1463270o4Y.u;
                if (textView4 != null) {
                    textView4.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a8f2));
                }
                TextView textView5 = c1463270o4Y.v;
                if (textView5 != null) {
                    UtilityKotlinExtentionsKt.LJIJJLI(textView5, true);
                }
                TextView textView6 = c1463270o4Y.v;
                if (textView6 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView6, new ACListenerS43S0100000_6(c1463270o4Y, 96));
                }
            }
        }
    }

    public static final void onChanged$50(AObjectS167S0100000_30 aObjectS167S0100000_30, Object obj) {
        AbstractC1473000oKF abstractC1473000oKF = (AbstractC1473000oKF) obj;
        if (abstractC1473000oKF instanceof C1473060oKL) {
            ((MiniAppChooseListFragment) aObjectS167S0100000_30.l0).vV(true);
            ((AbstractC1472880oK3) ((MiniAppChooseListFragment) aObjectS167S0100000_30.l0)._$_findCachedViewById(R.id.error_view)).D1();
            return;
        }
        if (abstractC1473000oKF instanceof C1473070oKM) {
            C1473370oKq.LIZIZ(PerformanceScene.CHOOSE_PAGE_LIST).LJIIL(null, "list_request_data_end");
            C1469180oE5 c1469180oE5LIZ = C1468990oDm.LIZ(((MiniAppChooseListFragment) aObjectS167S0100000_30.l0).f);
            if (c1469180oE5LIZ != null) {
                C1469180oE5.LIZIZ(c1469180oE5LIZ, "success", null, "list", 6);
            }
            ((MiniAppChooseListFragment) aObjectS167S0100000_30.l0).vV(false);
            return;
        }
        if (abstractC1473000oKF instanceof C1473050oKK) {
            C1469180oE5 c1469180oE5LIZ2 = C1468990oDm.LIZ(((MiniAppChooseListFragment) aObjectS167S0100000_30.l0).f);
            if (c1469180oE5LIZ2 != null) {
                c1469180oE5LIZ2.c = false;
            }
            C1469180oE5 c1469180oE5LIZ3 = C1468990oDm.LIZ(((MiniAppChooseListFragment) aObjectS167S0100000_30.l0).f);
            if (c1469180oE5LIZ3 != null) {
                C1469180oE5.LIZIZ(c1469180oE5LIZ3, "fail", "empty", "list", 4);
            }
            ((MiniAppChooseListFragment) aObjectS167S0100000_30.l0).vV(false);
            AbstractC1472880oK3 abstractC1472880oK3 = (AbstractC1472880oK3) ((MiniAppChooseListFragment) aObjectS167S0100000_30.l0)._$_findCachedViewById(R.id.error_view);
            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a65b);
            Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
            abstractC1472880oK3.E1(strLJJIII);
            return;
        }
        if (abstractC1473000oKF instanceof C1473010oKG) {
            C1469180oE5 c1469180oE5LIZ4 = C1468990oDm.LIZ(((MiniAppChooseListFragment) aObjectS167S0100000_30.l0).f);
            if (c1469180oE5LIZ4 != null) {
                c1469180oE5LIZ4.c = false;
            }
            C1469180oE5 c1469180oE5LIZ5 = C1468990oDm.LIZ(((MiniAppChooseListFragment) aObjectS167S0100000_30.l0).f);
            if (c1469180oE5LIZ5 != null) {
                C1469180oE5.LIZIZ(c1469180oE5LIZ5, "fail", String.valueOf(((C1473010oKG) abstractC1473000oKF).LIZ), "list", 4);
            }
            ((MiniAppChooseListFragment) aObjectS167S0100000_30.l0).vV(false);
            ((CoordinatorLayout) ((MiniAppChooseListFragment) aObjectS167S0100000_30.l0)._$_findCachedViewById(R.id.wy1)).setVisibility(8);
            ((AbstractC1472880oK3) ((MiniAppChooseListFragment) aObjectS167S0100000_30.l0)._$_findCachedViewById(R.id.error_view)).I1(new ACListenerS67S0100000_30((MiniAppChooseListFragment) aObjectS167S0100000_30.l0, 25));
            return;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final void onChanged$53(AObjectS167S0100000_30 aObjectS167S0100000_30, Object obj) {
        String str;
        Class<Room> cls;
        AbstractC1473030oKI abstractC1473030oKI = (AbstractC1473030oKI) obj;
        if (abstractC1473030oKI instanceof C1472940oK9) {
            ((MiniAppChooseListFragment) aObjectS167S0100000_30.l0)._$_findCachedViewById(R.id.bo8).setVisibility(0);
            C1472940oK9 c1472940oK9 = (C1472940oK9) abstractC1473030oKI;
            if (c1472940oK9.LIZ.size() == 1) {
                ((SimpleCarouselViewPager) ((MiniAppChooseListFragment) aObjectS167S0100000_30.l0)._$_findCachedViewById(R.id.bo7)).setEnableAutoCarousel(false);
                ((SimpleCarouselViewPager) ((MiniAppChooseListFragment) aObjectS167S0100000_30.l0)._$_findCachedViewById(R.id.bo7)).setEnableInfiniteCarousel(false);
            } else {
                ((SimpleCarouselViewPager) ((MiniAppChooseListFragment) aObjectS167S0100000_30.l0)._$_findCachedViewById(R.id.bo7)).setEnableAutoCarousel(true);
                ((SimpleCarouselViewPager) ((MiniAppChooseListFragment) aObjectS167S0100000_30.l0)._$_findCachedViewById(R.id.bo7)).setEnableInfiniteCarousel(true);
            }
            C678860QdF c678860QdF = ((MiniAppChooseListFragment) aObjectS167S0100000_30.l0).f6024m;
            if (c678860QdF != null) {
                List<MiniAppBanner> newBannerList = c1472940oK9.LIZ;
                Intrinsics.checkNotNullParameter(newBannerList, "newBannerList");
                c678860QdF.c = new ArrayList(newBannerList);
                c678860QdF.notifyDataSetChanged();
            }
            if (C1468990oDm.LIZ(((MiniAppChooseListFragment) aObjectS167S0100000_30.l0).f) != null) {
                boolean zLIZLLL = C1468990oDm.LIZLLL(((MiniAppChooseListFragment) aObjectS167S0100000_30.l0).f);
                ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
                Pair[] pairArr = new Pair[2];
                pairArr[0] = TuplesKt.to("_param_for_special", "micro_app");
                if (zLIZLLL) {
                    str = "in_live";
                } else {
                    str = "before_live";
                }
                pairArr[1] = TuplesKt.to("live_status", str);
                Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
                Object[] objArr = new Object[1];
                if (zLIZLLL) {
                    cls = Room.class;
                } else {
                    cls = null;
                }
                objArr[0] = cls;
                iLiveLoggerLIZLLL.sendLogWithPrefixCheck("mp_live_bind_landing_page_banner_show", false, mapMutableMapOf, objArr);
                return;
            }
            return;
        }
        if (!(abstractC1473030oKI instanceof C1473080oKN) && !Intrinsics.areEqual(abstractC1473030oKI, C1473090oKO.LIZ)) {
            throw new NoWhenBranchMatchedException();
        }
        ((MiniAppChooseListFragment) aObjectS167S0100000_30.l0)._$_findCachedViewById(R.id.bo8).setVisibility(8);
        C678860QdF c678860QdF2 = ((MiniAppChooseListFragment) aObjectS167S0100000_30.l0).f6024m;
        if (c678860QdF2 == null) {
            return;
        }
        List newBannerList2 = CollectionsKt__CollectionsKt.emptyList();
        Intrinsics.checkNotNullParameter(newBannerList2, "newBannerList");
        c678860QdF2.c = new ArrayList(newBannerList2);
        c678860QdF2.notifyDataSetChanged();
    }

    public static final void onChanged$57(AObjectS167S0100000_30 aObjectS167S0100000_30, Object obj) {
        String str;
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
        ShelfInfo value;
        ShelfMicroAppInfo shelfMicroAppInfo;
        String str2;
        List<String> urls;
        ShelfMicroAppInfo shelfMicroAppInfo2 = (ShelfMicroAppInfo) obj;
        if (shelfMicroAppInfo2 != null) {
            OpenPlatformTitleBar openPlatformTitleBar = (OpenPlatformTitleBar) ((BaseAnchorShelfDisplayDialog) aObjectS167S0100000_30.l0)._$_findCachedViewById(R.id.title_bar);
            ImageModel imageModel = shelfMicroAppInfo2.c;
            String str3 = "";
            if (imageModel == null || (urls = imageModel.getUrls()) == null || (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urls)) == null) {
                str = "";
            }
            openPlatformTitleBar.setLeftNetIconUrl(str);
            ((OpenPlatformTitleBar) ((BaseAnchorShelfDisplayDialog) aObjectS167S0100000_30.l0)._$_findCachedViewById(R.id.title_bar)).setLeftNetIconVisibility(true);
            OpenPlatformTitleBar openPlatformTitleBar2 = (OpenPlatformTitleBar) ((BaseAnchorShelfDisplayDialog) aObjectS167S0100000_30.l0)._$_findCachedViewById(R.id.title_bar);
            String str4 = shelfMicroAppInfo2.b;
            if (str4 == null) {
                str4 = "";
            }
            openPlatformTitleBar2.setLeftTvText(str4);
            ((OpenPlatformTitleBar) ((BaseAnchorShelfDisplayDialog) aObjectS167S0100000_30.l0)._$_findCachedViewById(R.id.title_bar)).setLeftTvVisibility(true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(((BaseAnchorShelfDisplayDialog) aObjectS167S0100000_30.l0).getTopView(), new ACListenerS42S0200000_30((BaseAnchorShelfDisplayDialog) aObjectS167S0100000_30.l0, shelfMicroAppInfo2, 11));
            OpenPlatformContext openPlatformContextLIZ = ((BaseAnchorShelfDisplayDialog) aObjectS167S0100000_30.l0).getMiniAppAnchorService().LIZ();
            if (openPlatformContextLIZ != null) {
                AnchorMiniAppAppLogContextService anchorMiniAppAppLogContextService = (AnchorMiniAppAppLogContextService) openPlatformContextLIZ.LIZIZ(AnchorMiniAppAppLogContextService.class);
                C1462200o2p.o.getClass();
                C1462200o2p c1462200o2pLIZ = C1461930o2O.LIZ();
                if (c1462200o2pLIZ != null && (interfaceC1162704ZyZk1 = c1462200o2pLIZ.Zk1()) != null && (value = interfaceC1162704ZyZk1.getValue()) != null && (shelfMicroAppInfo = value.a) != null && (str2 = shelfMicroAppInfo.a) != null) {
                    str3 = str2;
                }
                anchorMiniAppAppLogContextService.reportMpShow(str3, "shelf_show_page");
            }
        }
    }

    public static final void onChanged$59(AObjectS167S0100000_30 aObjectS167S0100000_30, Object obj) {
        String strRelease;
        int i;
        boolean z;
        ((CompoundButton) ((ShelfManagementActivity) aObjectS167S0100000_30.l0)._$_findCachedViewById(R.id.xn1)).setChecked(((ShelfManagementActivity) aObjectS167S0100000_30.l0).Y3().dl1());
        int iBl1 = ((ShelfManagementActivity) aObjectS167S0100000_30.l0).Y3().bl1();
        TextView textView = (TextView) ((ShelfManagementActivity) aObjectS167S0100000_30.l0)._$_findCachedViewById(R.id.bqw);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C1621630sBy.LJJIII(R.string.__res_0x7f11a896));
        if (iBl1 > 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append('(');
            sb2.append(iBl1);
            sb2.append(')');
            strRelease = StringBuilderCache.release(sb2);
        } else {
            strRelease = "";
        }
        sb.append(strRelease);
        textView.setText(StringBuilderCache.release(sb));
        View view_$_findCachedViewById = ((ShelfManagementActivity) aObjectS167S0100000_30.l0)._$_findCachedViewById(R.id.bqw);
        if (iBl1 > 0) {
            i = R.drawable.__res_0x7f086fbb;
        } else {
            i = R.drawable.__res_0x7f086fc5;
        }
        view_$_findCachedViewById.setBackgroundResource(i);
        TextView textView2 = (TextView) ((ShelfManagementActivity) aObjectS167S0100000_30.l0)._$_findCachedViewById(R.id.bqw);
        if (iBl1 > 0) {
            z = true;
        } else {
            z = false;
        }
        textView2.setEnabled(z);
    }

    public static final void onChanged$64(AObjectS167S0100000_30 aObjectS167S0100000_30, Object obj) {
        String str;
        List<String> urls;
        ShelfMicroAppInfo shelfMicroAppInfo = (ShelfMicroAppInfo) obj;
        if (shelfMicroAppInfo != null) {
            HSImageView hSImageView = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((AudienceShelfDisplayDialog) aObjectS167S0100000_30.l0).getTopView(), R.id.ran);
            ImageModel imageModel = shelfMicroAppInfo.c;
            if (imageModel != null && (urls = imageModel.getUrls()) != null) {
                str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urls);
            } else {
                str = null;
            }
            ImageLoader.LJIIJ(hSImageView, str);
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((AudienceShelfDisplayDialog) aObjectS167S0100000_30.l0).getTopView(), R.id.rao)).setText(shelfMicroAppInfo.b);
            List<MicroAppLabel> list = shelfMicroAppInfo.f;
            if (list != null && !list.isEmpty()) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((AudienceShelfDisplayDialog) aObjectS167S0100000_30.l0).getTopView(), R.id.k7k);
                AudienceShelfDisplayDialog audienceShelfDisplayDialog = (AudienceShelfDisplayDialog) aObjectS167S0100000_30.l0;
                C1471540oHt c1471540oHt = audienceShelfDisplayDialog.labelListAdapter;
                List<MicroAppLabel> list2 = shelfMicroAppInfo.f;
                Intrinsics.checkNotNull(list2);
                c1471540oHt.getClass();
                Intrinsics.checkNotNullParameter(list2, "<set-?>");
                c1471540oHt.a = list2;
                audienceShelfDisplayDialog.labelListAdapter.notifyDataSetChanged();
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                return;
            }
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("主播已关闭");
        sb.append((Object) ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((AudienceShelfDisplayDialog) aObjectS167S0100000_30.l0).getTopView(), R.id.rao)).getText());
        sb.append("功能");
        ToastUtil.centerToast(StringBuilderCache.release(sb));
    }

    public static final void onChanged$79(AObjectS167S0100000_30 aObjectS167S0100000_30, Object obj) {
        String str;
        C1488010oiS c1488010oiS = (C1488010oiS) obj;
        if (((AnnouncementSettingDialog2) aObjectS167S0100000_30.l0).getContext() != null && c1488010oiS != null) {
            if (c1488010oiS.LIZIZ) {
                C1263404qD c1263404qD = new C1263404qD();
                c1263404qD.LIZIZ = "取消";
                C1263404qD c1263404qD2 = new C1263404qD();
                final AnnouncementSettingDialog2 announcementSettingDialog2 = (AnnouncementSettingDialog2) aObjectS167S0100000_30.l0;
                c1263404qD2.LIZIZ = c1488010oiS.LIZJ;
                c1263404qD2.LIZJ = new InterfaceC1818706xa() { // from class: X.0oiR
                    @Override // X.InterfaceC1818706xa
                    public final void LIZ(CommonAlertDialog commonAlertDialog) {
                        String str2;
                        if (C1488020oiT.LIZ.getValue().booleanValue()) {
                            AnnouncementViewModel announcementViewModel = announcementSettingDialog2.viewModel;
                            if (announcementViewModel == null || (str2 = announcementViewModel.e) == null) {
                                str2 = "";
                            }
                            C1487900oiH.LIZIZ(str2);
                            announcementSettingDialog2.linkCalendar();
                            return;
                        }
                        AnnouncementViewModel announcementViewModel2 = announcementSettingDialog2.viewModel;
                        if (announcementViewModel2 == null) {
                            return;
                        }
                        AnnouncementViewModel.dl1(announcementViewModel2, 1, false, false, null, 30);
                    }
                };
                Context context = announcementSettingDialog2.getContext();
                Intrinsics.checkNotNull(context);
                C1872707Fa c1872707Fa = new C1872707Fa(context);
                c1872707Fa.LIZIZ = c1488010oiS.LIZLLL;
                c1872707Fa.LIZJ = c1488010oiS.LIZ;
                c1872707Fa.LJFF = CollectionsKt__CollectionsKt.listOf((Object[]) new C1263404qD[]{c1263404qD, c1263404qD2});
                c1872707Fa.LJIIJ = c1488010oiS.LJ;
                c1872707Fa.LIZ();
                if (C1488020oiT.LIZ.getValue().booleanValue()) {
                    AnnouncementViewModel announcementViewModel = ((AnnouncementSettingDialog2) aObjectS167S0100000_30.l0).viewModel;
                    if (announcementViewModel == null || (str = announcementViewModel.e) == null) {
                        str = "";
                    }
                    String currentUserIdStr = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr();
                    HashMap map = new HashMap();
                    map.put("anchor_id", currentUserIdStr);
                    map.put("enter_from", str);
                    C2359291HGy.LIZLLL().sendLog("calendar_dialog_show", map, new Object[0]);
                    return;
                }
                return;
            }
            UIToastUtil.showTextToast$default(UIToastUtil.LIZ, ((AnnouncementSettingDialog2) aObjectS167S0100000_30.l0).getContext(), c1488010oiS.LIZ, 0, false, false, 28, (Object) null);
        }
    }

    public static final void onChanged$86(AObjectS167S0100000_30 aObjectS167S0100000_30, Object obj) {
        LiveDialog liveDialog;
        Boolean bool = (Boolean) obj;
        if (bool != null && bool.booleanValue()) {
            HashMap map = new HashMap();
            map.put("status", ProfileManager.VERSION);
            C2359291HGy.LIZLLL().sendLog("livesdk_live_resources_loading", map, new Object[0]);
            LiveDialog liveDialog2 = ((C1445710ncE) aObjectS167S0100000_30.l0).f3336J;
            if (liveDialog2 != null && liveDialog2.isShowing()) {
                LiveDialog liveDialog3 = ((C1445710ncE) aObjectS167S0100000_30.l0).f3336J;
                if (liveDialog3 != null) {
                    liveDialog3.dismiss();
                }
                ((C1445710ncE) aObjectS167S0100000_30.l0).zh("live_take_page");
            }
            ((C1445710ncE) aObjectS167S0100000_30.l0).L = false;
            return;
        }
        if (((C1445710ncE) aObjectS167S0100000_30.l0).I > 10) {
            C1445280nbX.LIZ(5);
            if (((C1445710ncE) aObjectS167S0100000_30.l0).isViewValid) {
                ToastUtil.centerToast(R.string.__res_0x7f11a4d7);
            }
            LiveDialog liveDialog4 = ((C1445710ncE) aObjectS167S0100000_30.l0).f3336J;
            if (liveDialog4 != null && liveDialog4.isShowing() && (liveDialog = ((C1445710ncE) aObjectS167S0100000_30.l0).f3336J) != null) {
                liveDialog.dismiss();
            }
            ((C1445710ncE) aObjectS167S0100000_30.l0).Hh();
            ((C1445710ncE) aObjectS167S0100000_30.l0).L = false;
            HashMap map2 = new HashMap();
            map2.put("step", "resource_load_fail");
            C2359291HGy.LIZLLL().sendLog("livesdk_fast_start_live_progress", map2, new Object[0]);
            return;
        }
        LiveCameraResManager.INST.loadResources();
        ((C1445710ncE) aObjectS167S0100000_30.l0).I++;
    }

    public static final void onChanged$13(AObjectS167S0100000_30 aObjectS167S0100000_30, Object obj) {
        CategoryNode categoryNode;
        long jLongValue;
        InterfaceC1162204Zt<Room> room;
        Room value;
        CategoryNode categoryNode2 = (CategoryNode) obj;
        C1445300nbZ c1445300nbZ = (C1445300nbZ) aObjectS167S0100000_30.l0;
        if (categoryNode2 == null) {
            c1445300nbZ.getClass();
            return;
        }
        if (!Intrinsics.areEqual(((PreviewCategoryViewModel) c1445300nbZ.c.getValue()).cl1().getValue(), Boolean.TRUE)) {
            return;
        }
        List list = (List) ((LiveData) ((PreviewCategoryViewModel) c1445300nbZ.c.getValue()).k.getValue()).getValue();
        String currentUserIdStr = null;
        if (list != null && (!list.isEmpty())) {
            categoryNode = (CategoryNode) list.get(0);
        } else {
            categoryNode = null;
        }
        long roomId = 0;
        if (categoryNode != null) {
            Long categoryId = categoryNode.categoryId;
            Intrinsics.checkNotNullExpressionValue(categoryId, "categoryId");
            jLongValue = categoryId.longValue();
        } else {
            jLongValue = 0;
        }
        CommonRoomContext commonRoomContext = (CommonRoomContext) C183P.LJ(RoomContext.class, RoomContext.class);
        if (commonRoomContext != null && (room = commonRoomContext.getRoom()) != null && (value = room.getValue()) != null) {
            roomId = value.getRoomId();
        }
        C1445410nbk.LIZJ().LIZ().getClass();
        BroadcastRoomApi broadcastRoomApiLIZ = C1420870myA.LIZ();
        Long categoryId2 = categoryNode2.categoryId;
        Intrinsics.checkNotNullExpressionValue(categoryId2, "categoryId");
        broadcastRoomApiLIZ.modifyCategory(3L, roomId, jLongValue, categoryId2.longValue()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(34), 77), new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(35), 77));
        DialogFragment dialogFragment = c1445300nbZ.b;
        if (dialogFragment != null) {
            dialogFragment.dismiss();
        }
        c1445300nbZ.b = null;
        ((C1445310nba) c1445300nbZ.d.getValue()).LIZLLL(categoryNode2);
        HashMap map = new HashMap();
        InterfaceC1485280oe3 interfaceC1485280oe3User = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user();
        if (interfaceC1485280oe3User != null) {
            currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr();
        }
        map.put("anchor_id", String.valueOf(currentUserIdStr));
        map.put("request_page", "live_end");
        map.put(MiPushMessage.KEY_CONTENT, categoryNode2.title);
        map.put("live_type", "video_live");
        C2359291HGy.LIZLLL().sendLog("livesdk_room_content_select_click", map, new Object[0]);
        String challengeIdStr = categoryNode2.challengeIdStr;
        Intrinsics.checkNotNullExpressionValue(challengeIdStr, "challengeIdStr");
        if (challengeIdStr.length() <= 0) {
            return;
        }
        HashMap map2 = new HashMap();
        map2.put("anchor_id", String.valueOf(currentUserIdStr));
        map2.put("room_id", "");
        map2.put("entrance_type", "live_take");
        map2.put("tag_id", categoryNode2.challengeId.toString());
        map2.put("tag_source", MiPushMessage.KEY_CONTENT);
        map2.put("is_auto", ProfileManager.VERSION);
        map2.put("creation_id", UUID.randomUUID().toString());
        C2359291HGy.LIZLLL().sendLog("livesdk_challenge_list_click", map2, new Object[0]);
    }

    public static final void onChanged$15(AObjectS167S0100000_30 aObjectS167S0100000_30, Object obj) {
        CategoryNode categoryNode;
        long jLongValue;
        long id;
        CategoryNode categoryNode2;
        long jLongValue2;
        String currentUserIdStr;
        LiveData liveData;
        CategoryNode categoryNode3 = (CategoryNode) obj;
        C1445390nbi c1445390nbi = (C1445390nbi) aObjectS167S0100000_30.l0;
        if (categoryNode3 == null) {
            c1445390nbi.getClass();
            return;
        }
        if (!Intrinsics.areEqual(c1445390nbi.Ig().cl1().getValue(), Boolean.TRUE)) {
            return;
        }
        List<CategoryNode> value = c1445390nbi.Ig().Zk1().getValue();
        LiveMode liveMode = null;
        if (value != null && (!value.isEmpty())) {
            categoryNode = value.get(0);
        } else {
            categoryNode = null;
        }
        long id2 = 0;
        if (categoryNode != null) {
            Long challengeId = categoryNode.challengeId;
            Intrinsics.checkNotNullExpressionValue(challengeId, "challengeId");
            jLongValue = challengeId.longValue();
        } else {
            jLongValue = 0;
        }
        Room room = (Room) c1445390nbi.dataCenter.get("data_room", (String) null);
        if (room != null) {
            id = room.getId();
        } else {
            id = 0;
        }
        C1445410nbk.LIZJ().LIZ().getClass();
        BroadcastRoomApi broadcastRoomApiLIZ = C1420870myA.LIZ();
        Long challengeId2 = categoryNode3.challengeId;
        Intrinsics.checkNotNullExpressionValue(challengeId2, "challengeId");
        broadcastRoomApiLIZ.updateRoomHashTag(id, jLongValue, challengeId2.longValue(), categoryNode3.title).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS503S0200000_30(c1445390nbi, categoryNode3, 2), 78), new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(38), 78));
        Context context = c1445390nbi.context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        String strLIZ = new C1448600ngt(context).LIZ(categoryNode3);
        C1445830ncQ c1445830ncQ = new C1445830ncQ();
        c1445830ncQ.LJ(categoryNode3.categoryId);
        c1445830ncQ.LJI(categoryNode3.title);
        c1445830ncQ.LJFF(strLIZ);
        c1445830ncQ.LJII(categoryNode3.unChooseMsg);
        DataCenter dataCenter = c1445390nbi.dataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("cmd_update_live_game_category", c1445830ncQ);
        }
        List<CategoryNode> value2 = c1445390nbi.Ig().Zk1().getValue();
        if (value2 != null && (!value2.isEmpty())) {
            categoryNode2 = value2.get(0);
        } else {
            categoryNode2 = null;
        }
        if (categoryNode2 != null) {
            Long categoryId = categoryNode2.categoryId;
            Intrinsics.checkNotNullExpressionValue(categoryId, "categoryId");
            jLongValue2 = categoryId.longValue();
        } else {
            jLongValue2 = 0;
        }
        Room room2 = (Room) c1445390nbi.dataCenter.get("data_room", (String) null);
        if (room2 != null) {
            id2 = room2.getId();
        }
        C1445410nbk.LIZJ().LIZ().getClass();
        BroadcastRoomApi broadcastRoomApiLIZ2 = C1420870myA.LIZ();
        Long categoryId2 = categoryNode3.categoryId;
        Intrinsics.checkNotNullExpressionValue(categoryId2, "categoryId");
        broadcastRoomApiLIZ2.modifyCategory(2L, id2, jLongValue2, categoryId2.longValue()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(36), 78), new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(37), 78));
        ((C1445340nbd) c1445390nbi.d.getValue()).LJFF(categoryNode3);
        HashMap map = new HashMap();
        InterfaceC1485280oe3 interfaceC1485280oe3User = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user();
        if (interfaceC1485280oe3User != null) {
            currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr();
        } else {
            currentUserIdStr = null;
        }
        map.put("anchor_id", String.valueOf(currentUserIdStr));
        map.put("request_page", "live_room");
        map.put(MiPushMessage.KEY_CONTENT, String.valueOf(categoryNode3.title));
        PreviewCategoryViewModel previewCategoryViewModelIg = c1445390nbi.Ig();
        if (previewCategoryViewModelIg != null && (liveData = (LiveData) previewCategoryViewModelIg.f5595m.getValue()) != null) {
            liveMode = (LiveMode) liveData.getValue();
        }
        map.put("live_type", C0C7G.LIZ(liveMode));
        C2359291HGy.LIZLLL().sendLog("livesdk_room_content_select_click", map, new Object[0]);
    }

    public static final void onChanged$22(AObjectS167S0100000_30 aObjectS167S0100000_30, Object obj) {
        int iIntValue;
        AbstractC1444290nZw abstractC1444290nZwLIZLLL;
        C280670AsY c280670AsY;
        C1444370na4 c1444370na4;
        Integer num = (Integer) obj;
        C1444450naC c1444450naC = (C1444450naC) aObjectS167S0100000_30.l0;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        c1444450naC.getClass();
        if (C1441520nVT.LJIIIZ(false, true)) {
            PreviewWidgetContext previewWidgetContextLIZLLL = c1444450naC.a.e.LIZLLL();
            ((InterfaceC1162304Zu) previewWidgetContextLIZLLL.A.LIZ(previewWidgetContextLIZLLL, PreviewWidgetContext.I[24])).setValue(Integer.valueOf(iIntValue));
        }
        if (iIntValue != 0) {
            if (iIntValue == 2) {
                View viewFindViewById = c1444450naC.a.findViewById(R.id.ukh);
                if (viewFindViewById != null) {
                    viewFindViewById.setVisibility(8);
                }
                View viewFindViewById2 = c1444450naC.a.findViewById(R.id.a9p);
                if (viewFindViewById2 != null) {
                    viewFindViewById2.setVisibility(8);
                }
                View viewFindViewById3 = c1444450naC.a.findViewById(R.id.y0__res_0x7f0aa314);
                if (viewFindViewById3 != null) {
                    viewFindViewById3.setVisibility(8);
                }
                View viewFindViewById4 = c1444450naC.a.findViewById(R.id.lug);
                if (viewFindViewById4 != null) {
                    viewFindViewById4.setVisibility(8);
                }
                c1444450naC.b = true;
                View viewFindViewById5 = c1444450naC.a.findViewById(R.id.yyr);
                if (viewFindViewById5 != null) {
                    viewFindViewById5.setVisibility(4);
                }
                View viewFindViewById6 = c1444450naC.a.findViewById(R.id.xo4);
                if (viewFindViewById6 != null) {
                    viewFindViewById6.setVisibility(4);
                }
                View viewFindViewById7 = c1444450naC.a.findViewById(R.id.dyn);
                if (viewFindViewById7 != null) {
                    viewFindViewById7.setVisibility(4);
                }
                View viewFindViewById8 = c1444450naC.a.findViewById(R.id.fke);
                if (viewFindViewById8 != null) {
                    viewFindViewById8.setVisibility(4);
                }
                View viewFindViewById9 = c1444450naC.a.findViewById(R.id._0tv_res_0x7f0aae96);
                if (viewFindViewById9 != null) {
                    viewFindViewById9.setVisibility(8);
                }
                View viewFindViewById10 = c1444450naC.a.findViewById(R.id._1b__res_0x7f0ab21c);
                if (viewFindViewById10 != null) {
                    viewFindViewById10.setVisibility(8);
                    return;
                }
                return;
            }
            return;
        }
        StartLiveScene startLiveScene = c1444450naC.a;
        if (startLiveScene != null && (c280670AsY = startLiveScene.j) != null && (c1444370na4 = (C1444370na4) c280670AsY.getAbility(C1444370na4.class)) != null) {
            abstractC1444290nZwLIZLLL = c1444370na4.getValue();
        } else {
            abstractC1444290nZwLIZLLL = null;
        }
        if (!(abstractC1444290nZwLIZLLL instanceof C1444350na2) || !C1440660nU5.LIZ.getValue().booleanValue()) {
            View viewFindViewById11 = c1444450naC.a.findViewById(R.id.ukh);
            if (viewFindViewById11 != null) {
                viewFindViewById11.setVisibility(0);
            }
            View viewFindViewById12 = c1444450naC.a.findViewById(R.id.a9p);
            if (viewFindViewById12 != null) {
                viewFindViewById12.setVisibility(0);
            }
            InterfaceC1444460naD interfaceC1444460naD = (InterfaceC1444460naD) c1444450naC.a.getAbility(InterfaceC1444460naD.class);
            if (interfaceC1444460naD != null) {
                interfaceC1444460naD.T50();
            }
            View viewFindViewById13 = c1444450naC.a.findViewById(R.id.xo4);
            if (viewFindViewById13 != null) {
                viewFindViewById13.setVisibility(0);
            }
            View viewFindViewById14 = c1444450naC.a.findViewById(R.id.fke);
            if (viewFindViewById14 != null) {
                viewFindViewById14.setVisibility(0);
            }
            View viewFindViewById15 = c1444450naC.a.findViewById(R.id._0tv_res_0x7f0aae96);
            if (viewFindViewById15 != null) {
                viewFindViewById15.setVisibility(0);
            }
            View viewFindViewById16 = c1444450naC.a.findViewById(R.id._1b__res_0x7f0ab21c);
            if (viewFindViewById16 != null) {
                viewFindViewById16.setVisibility(0);
            }
        }
        c1444450naC.b = false;
        View viewFindViewById17 = c1444450naC.a.findViewById(R.id.yyr);
        if (viewFindViewById17 != null) {
            viewFindViewById17.setVisibility(0);
        }
        View viewFindViewById18 = c1444450naC.a.findViewById(R.id.dyn);
        if (viewFindViewById18 == null) {
            return;
        }
        viewFindViewById18.setVisibility(0);
    }

    public static final void onChanged$39(AObjectS167S0100000_30 aObjectS167S0100000_30, Object obj) {
        OpenFeatureTabPageAdapter openFeatureTabPageAdapter;
        ArrayList<C1463200o4R> arrayList;
        C1463150o4M c1463150o4M = (C1463150o4M) obj;
        if (c1463150o4M != null) {
            C1463260o4X c1463260o4X = (C1463260o4X) aObjectS167S0100000_30.l0;
            int currentItem = 0;
            if (c1463150o4M.LIZJ.isEmpty()) {
                c1463260o4X.xV(false);
            } else {
                c1463260o4X.xV(true);
            }
            if (c1463260o4X.isAdded()) {
                c1463260o4X.f3375m.clear();
                Iterator<T> it = c1463150o4M.LIZLLL.iterator();
                int i = 0;
                while (it.hasNext()) {
                    it.next();
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    if (!c1463260o4X.f3375m.containsKey(Integer.valueOf(i))) {
                        c1463260o4X.f3375m.put(Integer.valueOf(i), new C1463340o4f(-1, -1));
                    }
                    i = i2;
                }
                UtilityKotlinExtentionsKt.LJIJJLI(c1463260o4X._$_findCachedViewById(R.id.ib__res_0x7f0a39e2), true);
                UtilityKotlinExtentionsKt.LJIJJLI(c1463260o4X._$_findCachedViewById(R.id.ich), true);
                UtilityKotlinExtentionsKt.LJIJJLI(c1463260o4X._$_findCachedViewById(R.id.hvb), false);
                if (c1463150o4M.LIZLLL.size() == 1) {
                    ((LivePagerSlidingTabStrip) c1463260o4X._$_findCachedViewById(R.id.ib__res_0x7f0a39e2)).setTextColorResource(R.color.__res_0x7f062149);
                    ((LivePagerSlidingTabStrip) c1463260o4X._$_findCachedViewById(R.id.ib__res_0x7f0a39e2)).setIndicatorColorResource(R.color.transparent);
                } else {
                    ((LivePagerSlidingTabStrip) c1463260o4X._$_findCachedViewById(R.id.ib__res_0x7f0a39e2)).setTextColorResource(R.color.__res_0x7f062143);
                    ((LivePagerSlidingTabStrip) c1463260o4X._$_findCachedViewById(R.id.ib__res_0x7f0a39e2)).setIndicatorColorResource(R.color.__res_0x7f062145);
                }
                OpenFeatureTabPageAdapter openFeatureTabPageAdapter2 = c1463260o4X.e;
                if (openFeatureTabPageAdapter2 != null) {
                    openFeatureTabPageAdapter2.LJJ(c1463150o4M.LIZJ, c1463150o4M.LIZLLL);
                }
                if (C1424180n3V.LIZ.getValue().LIZIZ()) {
                    try {
                        if (c1463150o4M.LIZLLL.size() > 1 && c1463260o4X.k) {
                            c1463260o4X.k = false;
                            OpenFeatureTabPageAdapter openFeatureTabPageAdapter3 = c1463260o4X.e;
                            if (openFeatureTabPageAdapter3 != null) {
                                openFeatureTabPageAdapter3.LJJI(c1463150o4M.LIZLLL, c1463260o4X.f, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("selected_group_id", Long.valueOf(c1463150o4M.LJ))));
                            }
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.o.fea1.v.in_.liv253", "olitabdrec1", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
                if (!c1463150o4M.LJFF && (openFeatureTabPageAdapter = c1463260o4X.e) != null && (arrayList = openFeatureTabPageAdapter.f) != null) {
                    ViewPager viewPager = c1463260o4X.f;
                    if (viewPager != null) {
                        currentItem = viewPager.getCurrentItem();
                    }
                    C1463200o4R c1463200o4R = arrayList.get(currentItem);
                    if (c1463200o4R != null) {
                        C1462430o3C.LIZLLL(c1463200o4R.LIZIZ);
                    }
                }
            }
        }
    }

    public static final void onChanged$45(AObjectS167S0100000_30 aObjectS167S0100000_30, Object obj) {
        Object next;
        final C1463150o4M c1463150o4M = (C1463150o4M) obj;
        if (c1463150o4M != null) {
            final C1463270o4Y c1463270o4Y = (C1463270o4Y) aObjectS167S0100000_30.l0;
            if (c1463150o4M.LIZJ.isEmpty()) {
                c1463270o4Y.AV(false);
            } else {
                c1463270o4Y.AV(true);
            }
            if (c1463270o4Y.isAdded()) {
                c1463270o4Y.B.clear();
                Iterator<T> it = c1463150o4M.LIZLLL.iterator();
                int i = 0;
                while (it.hasNext()) {
                    it.next();
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    if (!c1463270o4Y.B.containsKey(Integer.valueOf(i))) {
                        c1463270o4Y.B.put(Integer.valueOf(i), new C1463350o4g(-1, -1));
                    }
                    i = i2;
                }
                LivePagerSlidingTabStrip livePagerSlidingTabStrip = c1463270o4Y.o;
                if (livePagerSlidingTabStrip != null) {
                    UtilityKotlinExtentionsKt.LJIJJLI(livePagerSlidingTabStrip, true);
                }
                ViewPager viewPager = c1463270o4Y.q;
                if (viewPager != null) {
                    UtilityKotlinExtentionsKt.LJIJJLI(viewPager, true);
                }
                LinearLayout linearLayout = c1463270o4Y.n;
                if (linearLayout != null) {
                    UtilityKotlinExtentionsKt.LJIJJLI(linearLayout, false);
                }
                if (c1463150o4M.LIZLLL.size() == 1) {
                    LivePagerSlidingTabStrip livePagerSlidingTabStrip2 = c1463270o4Y.o;
                    if (livePagerSlidingTabStrip2 != null) {
                        livePagerSlidingTabStrip2.setTextColorResource(R.color.__res_0x7f06214b);
                    }
                } else {
                    LivePagerSlidingTabStrip livePagerSlidingTabStrip3 = c1463270o4Y.o;
                    if (livePagerSlidingTabStrip3 != null) {
                        livePagerSlidingTabStrip3.setTextColorResource(R.color.__res_0x7f062144);
                    }
                }
                C1463160o4N c1463160o4N = c1463270o4Y.d;
                if (c1463160o4N != null) {
                    c1463160o4N.LJJI(c1463150o4M.LIZJ, c1463150o4M.LIZLLL);
                }
                if (C1424180n3V.LIZ.getValue().LIZIZ()) {
                    try {
                        if (c1463150o4M.LIZLLL.size() > 1 && c1463270o4Y.k) {
                            if (c1463150o4M.LJFF) {
                                Iterator<T> it2 = c1463150o4M.LIZJ.iterator();
                                loop1: while (true) {
                                    if (it2.hasNext()) {
                                        next = it2.next();
                                        List<C1462500o3J> list = ((C1463380o4j) next).LIZIZ;
                                        if (!(list instanceof Collection) || !list.isEmpty()) {
                                            Iterator<T> it3 = list.iterator();
                                            while (it3.hasNext()) {
                                                if (((C1462500o3J) it3.next()).y) {
                                                    break loop1;
                                                }
                                            }
                                        }
                                    } else {
                                        next = null;
                                        break;
                                    }
                                }
                                C1463380o4j c1463380o4j = (C1463380o4j) next;
                                if (c1463380o4j != null) {
                                    long j = c1463380o4j.LIZ;
                                    C1463160o4N c1463160o4N2 = c1463270o4Y.d;
                                    if (c1463160o4N2 != null) {
                                        c1463160o4N2.LJJIFFI(c1463150o4M.LIZLLL, c1463270o4Y.e, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("selected_group_id", Long.valueOf(j))));
                                    }
                                }
                            } else {
                                c1463270o4Y.k = false;
                                C1463160o4N c1463160o4N3 = c1463270o4Y.d;
                                if (c1463160o4N3 != null) {
                                    c1463160o4N3.LJJIFFI(c1463150o4M.LIZLLL, c1463270o4Y.e, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("selected_group_id", Long.valueOf(c1463150o4M.LJ))));
                                }
                            }
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.o.fea1.v.in_.v3.liv209", "olitabdrec1", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
                ViewPager viewPager2 = c1463270o4Y.e;
                if (viewPager2 != null) {
                    TimonTransmit.android_view_View_post(viewPager2, new Runnable() { // from class: X.0o4e
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            int currentItem;
                            ViewPager viewPager3 = c1463270o4Y.e;
                            if (viewPager3 != null && (currentItem = viewPager3.getCurrentItem()) >= 0 && currentItem < c1463150o4M.LIZLLL.size()) {
                                c1463270o4Y.uV(c1463150o4M.LIZLLL.get(currentItem), currentItem);
                            }
                            c1463270o4Y.wV(c1463150o4M.LJFF);
                        }
                    });
                }
            }
        }
    }

    public static final void onChanged$51(AObjectS167S0100000_30 aObjectS167S0100000_30, Object obj) throws Resources.NotFoundException {
        Resources resources;
        MiniAppListRepository miniAppListRepository;
        Result<C1472930oK8> result;
        C0A66 c0a66LIZ;
        String str;
        InterfaceC1162704Zy<MiniAppEntrancePermissionResponse> interfaceC1162704ZyAl1;
        MiniAppEntrancePermissionResponse value;
        int i;
        AbstractC1473040oKJ abstractC1473040oKJ = (AbstractC1473040oKJ) obj;
        if (abstractC1473040oKJ instanceof C1472950oKA) {
            ((MiniAppChooseListFragment) aObjectS167S0100000_30.l0)._$_findCachedViewById(R.id.ici).setVisibility(8);
            ((MiniAppChooseListFragment) aObjectS167S0100000_30.l0)._$_findCachedViewById(R.id.vjy).setVisibility(0);
            C1472950oKA c1472950oKA = (C1472950oKA) abstractC1473040oKJ;
            ((TextView) ((MiniAppChooseListFragment) aObjectS167S0100000_30.l0)._$_findCachedViewById(R.id.vjz)).setText(c1472950oKA.LIZIZ.a);
            C1473270oKg c1473270oKg = (C1473270oKg) ((MiniAppChooseListFragment) aObjectS167S0100000_30.l0).h.getValue();
            List<MiniAppEntranceCell> data = c1472950oKA.LIZ;
            c1473270oKg.getClass();
            Intrinsics.checkNotNullParameter(data, "data");
            c1473270oKg.a = data;
            c1473270oKg.notifyDataSetChanged();
            C1473780oLV<MiniAppEntranceCell> c1473780oLV = ((MiniAppChooseListFragment) aObjectS167S0100000_30.l0).j;
            if (c1473780oLV != null) {
                c1473780oLV.LIZLLL(c1472950oKA.LIZ);
            }
            View view_$_findCachedViewById = ((MiniAppChooseListFragment) aObjectS167S0100000_30.l0)._$_findCachedViewById(R.id.vj0);
            final MiniAppChooseListFragment miniAppChooseListFragment = (MiniAppChooseListFragment) aObjectS167S0100000_30.l0;
            TimonTransmit.android_view_View_post(view_$_findCachedViewById, new Runnable() { // from class: X.0n9z
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1469180oE5 c1469180oE5LIZ = C1468990oDm.LIZ(miniAppChooseListFragment.f);
                    if (c1469180oE5LIZ != null) {
                        c1469180oE5LIZ.LIZLLL(true);
                    }
                }
            });
            return;
        }
        boolean z = abstractC1473040oKJ instanceof C1473100oKP;
        if (!z && !Intrinsics.areEqual(abstractC1473040oKJ, C1473110oKQ.LIZ)) {
            throw new NoWhenBranchMatchedException();
        }
        ((MiniAppChooseListFragment) aObjectS167S0100000_30.l0)._$_findCachedViewById(R.id.vjy).setVisibility(8);
        String str2 = "";
        ((TextView) ((MiniAppChooseListFragment) aObjectS167S0100000_30.l0)._$_findCachedViewById(R.id.vjz)).setText("");
        C1473270oKg c1473270oKg2 = (C1473270oKg) ((MiniAppChooseListFragment) aObjectS167S0100000_30.l0).h.getValue();
        List<MiniAppEntranceCell> data2 = CollectionsKt__CollectionsKt.emptyList();
        c1473270oKg2.getClass();
        Intrinsics.checkNotNullParameter(data2, "data");
        c1473270oKg2.a = data2;
        c1473270oKg2.notifyDataSetChanged();
        if (!z) {
            return;
        }
        C1462200o2p.o.getClass();
        C1462200o2p c1462200o2pLIZ = C1461930o2O.LIZ();
        String string = null;
        if (c1462200o2pLIZ != null && (interfaceC1162704ZyAl1 = c1462200o2pLIZ.al1()) != null && (value = interfaceC1162704ZyAl1.getValue()) != null && (i = value.permitStatus) != 0 && i != 1) {
            ((MiniAppChooseListFragment) aObjectS167S0100000_30.l0)._$_findCachedViewById(R.id.ici).setVisibility(8);
            return;
        }
        MiniAppChooseListFragment miniAppChooseListFragment2 = (MiniAppChooseListFragment) aObjectS167S0100000_30.l0;
        MiniAppChooseListViewModel miniAppChooseListViewModel = miniAppChooseListFragment2.g;
        if (miniAppChooseListViewModel != null && (miniAppListRepository = miniAppChooseListViewModel.c) != null && (result = miniAppListRepository.b.LIZ) != null && (c0a66LIZ = C1472970oKC.LIZ(5L, result.m1875unboximpl())) != null && (str = c0a66LIZ.d) != null) {
            str2 = str;
        }
        if (TextUtils.isEmpty(str2)) {
            miniAppChooseListFragment2._$_findCachedViewById(R.id.ici).setVisibility(8);
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        SpannableStringBuilder spannableStringBuilderAppend = spannableStringBuilder.append((CharSequence) str2);
        Context context = miniAppChooseListFragment2.getContext();
        if (context != null && (resources = context.getResources()) != null) {
            string = resources.getString(R.string.__res_0x7f11a65c);
        }
        spannableStringBuilderAppend.append((CharSequence) string).append((CharSequence) ".");
        final Drawable drawableLJIIJJI = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086f19);
        drawableLJIIJJI.setBounds(0, 0, C1621630sBy.LIZJ(6.0f), C1621630sBy.LIZJ(6.0f));
        Intrinsics.checkNotNull(drawableLJIIJJI);
        spannableStringBuilder.setSpan(new ImageSpan(drawableLJIIJJI) { // from class: X.08b3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(drawableLJIIJJI);
                Intrinsics.checkNotNullParameter(drawableLJIIJJI, "drawable");
            }

            @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
            public final void draw(Canvas canvas, CharSequence charSequence, int i2, int i3, float f, int i4, int i5, int i6, Paint paint) {
                Intrinsics.checkNotNullParameter(canvas, "canvas");
                Intrinsics.checkNotNullParameter(paint, "paint");
                Drawable drawable = getDrawable();
                Intrinsics.checkNotNullExpressionValue(drawable, "getDrawable(...)");
                Paint.FontMetricsInt fontMetricsInt = paint.getFontMetricsInt();
                Intrinsics.checkNotNullExpressionValue(fontMetricsInt, "getFontMetricsInt(...)");
                int i7 = ((((fontMetricsInt.descent + i5) + i5) + fontMetricsInt.ascent) / 2) - (drawable.getBounds().bottom / 2);
                canvas.save();
                canvas.translate(f, i7);
                drawable.draw(canvas);
                canvas.restore();
            }
        }, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 18);
        spannableStringBuilder.setSpan(new C08V8(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55"), new ALambdaS861S0100000_30(miniAppChooseListFragment2, 583)), spannableStringBuilder.length() - 5, spannableStringBuilder.length(), 18);
        miniAppChooseListFragment2._$_findCachedViewById(R.id.ici).setVisibility(0);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(miniAppChooseListFragment2._$_findCachedViewById(R.id.ici), R.id.icj);
        if (textView != null) {
            textView.setMovementMethod(LinkMovementMethod.getInstance());
        }
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(miniAppChooseListFragment2._$_findCachedViewById(R.id.ici), R.id.icj);
        if (textView2 == null) {
            return;
        }
        textView2.setText(spannableStringBuilder);
    }

    public static final void onChanged$52(AObjectS167S0100000_30 aObjectS167S0100000_30, Object obj) {
        AbstractC1473040oKJ abstractC1473040oKJ = (AbstractC1473040oKJ) obj;
        if (abstractC1473040oKJ instanceof C1472950oKA) {
            ((AbstractC1472880oK3) ((MiniAppChooseListFragment) aObjectS167S0100000_30.l0)._$_findCachedViewById(R.id.error_view)).D1();
            ViewGroup.LayoutParams layoutParams = ((MiniAppChooseListFragment) aObjectS167S0100000_30.l0)._$_findCachedViewById(R.id.a05).getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type com.google.android.material.appbar.AppBarLayout.LayoutParams");
            ((AppBarLayout.LayoutParams) layoutParams).setScrollFlags(1);
            ((MiniAppChooseListFragment) aObjectS167S0100000_30.l0)._$_findCachedViewById(R.id.vlm).setVisibility(0);
            ((MiniAppChooseListFragment) aObjectS167S0100000_30.l0)._$_findCachedViewById(R.id.vl0).setVisibility(0);
            C1472950oKA c1472950oKA = (C1472950oKA) abstractC1473040oKJ;
            ((TextView) ((MiniAppChooseListFragment) aObjectS167S0100000_30.l0)._$_findCachedViewById(R.id.vlm)).setText(c1472950oKA.LIZIZ.a);
            C1473250oKe c1473250oKe = (C1473250oKe) ((MiniAppChooseListFragment) aObjectS167S0100000_30.l0).k.getValue();
            List<MiniAppEntranceCell> data = c1472950oKA.LIZ;
            c1473250oKe.getClass();
            Intrinsics.checkNotNullParameter(data, "data");
            c1473250oKe.a = data;
            c1473250oKe.notifyDataSetChanged();
            C1473780oLV<MiniAppEntranceCell> c1473780oLV = ((MiniAppChooseListFragment) aObjectS167S0100000_30.l0).l;
            if (c1473780oLV != null) {
                c1473780oLV.LIZLLL(c1472950oKA.LIZ);
                return;
            }
            return;
        }
        boolean z = abstractC1473040oKJ instanceof C1473100oKP;
        if (!z && !Intrinsics.areEqual(abstractC1473040oKJ, C1473110oKQ.LIZ)) {
            throw new NoWhenBranchMatchedException();
        }
        ViewGroup.LayoutParams layoutParams2 = ((MiniAppChooseListFragment) aObjectS167S0100000_30.l0)._$_findCachedViewById(R.id.a05).getLayoutParams();
        Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type com.google.android.material.appbar.AppBarLayout.LayoutParams");
        ((AppBarLayout.LayoutParams) layoutParams2).setScrollFlags(0);
        ((TextView) ((MiniAppChooseListFragment) aObjectS167S0100000_30.l0)._$_findCachedViewById(R.id.vlm)).setText("");
        C1473250oKe c1473250oKe2 = (C1473250oKe) ((MiniAppChooseListFragment) aObjectS167S0100000_30.l0).k.getValue();
        List<MiniAppEntranceCell> data2 = CollectionsKt__CollectionsKt.emptyList();
        c1473250oKe2.getClass();
        Intrinsics.checkNotNullParameter(data2, "data");
        c1473250oKe2.a = data2;
        c1473250oKe2.notifyDataSetChanged();
        if (!z) {
            return;
        }
        AbstractC1472880oK3 abstractC1472880oK3 = (AbstractC1472880oK3) ((MiniAppChooseListFragment) aObjectS167S0100000_30.l0)._$_findCachedViewById(R.id.error_view);
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a65b);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        abstractC1472880oK3.getClass();
        C1472960oKB c1472960oKB = new C1472960oKB();
        c1472960oKB.LIZJ = true;
        c1472960oKB.LIZLLL = strLJJIII;
        abstractC1472880oK3.H1(c1472960oKB.LIZ());
    }

    public static final void onChanged$55(AObjectS167S0100000_30 aObjectS167S0100000_30, Object obj) {
        Object obj2;
        C1473170oKW c1473170oKW = (C1473170oKW) obj;
        if (c1473170oKW.LIZIZ) {
            obj2 = null;
        } else {
            c1473170oKW.LIZIZ = true;
            obj2 = c1473170oKW.LIZ;
        }
        AbstractC1473190oKY abstractC1473190oKY = (AbstractC1473190oKY) obj2;
        if (abstractC1473190oKY != null) {
            if (abstractC1473190oKY instanceof C1473220oKb) {
                ((LiveDoubleColorBallAnimationView) ((MiniAppChooseSearchFragment) aObjectS167S0100000_30.l0)._$_findCachedViewById(R.id.loading_view)).setVisibility(0);
                ((AbstractC1472880oK3) ((MiniAppChooseSearchFragment) aObjectS167S0100000_30.l0)._$_findCachedViewById(R.id.error_view)).D1();
                ((MiniAppChooseSearchFragment) aObjectS167S0100000_30.l0)._$_findCachedViewById(R.id.w9__res_0x7f0a97d8).setVisibility(8);
                ((MiniAppChooseSearchFragment) aObjectS167S0100000_30.l0)._$_findCachedViewById(R.id.dux).setVisibility(8);
                C1302904wa.LIZ(((MiniAppChooseSearchFragment) aObjectS167S0100000_30.l0).getContext(), ((MiniAppChooseSearchFragment) aObjectS167S0100000_30.l0)._$_findCachedViewById(R.id.w8e));
                return;
            }
            if (abstractC1473190oKY instanceof C1473160oKV) {
                ((MiniAppChooseSearchFragment) aObjectS167S0100000_30.l0).hideLoading();
                ((MiniAppChooseSearchFragment) aObjectS167S0100000_30.l0)._$_findCachedViewById(R.id.xfe).setVisibility(0);
                C1473240oKd c1473240oKd = (C1473240oKd) ((MiniAppChooseSearchFragment) aObjectS167S0100000_30.l0).g.getValue();
                C1473160oKV c1473160oKV = (C1473160oKV) abstractC1473190oKY;
                List<MiniAppEntranceCell> data = c1473160oKV.LIZ;
                c1473240oKd.getClass();
                Intrinsics.checkNotNullParameter(data, "data");
                c1473240oKd.a = data;
                c1473240oKd.notifyDataSetChanged();
                C1473780oLV<MiniAppEntranceCell> c1473780oLV = ((MiniAppChooseSearchFragment) aObjectS167S0100000_30.l0).h;
                if (c1473780oLV == null) {
                    return;
                }
                c1473780oLV.LIZLLL(c1473160oKV.LIZ);
                return;
            }
            if (abstractC1473190oKY instanceof C1473200oKZ) {
                ((MiniAppChooseSearchFragment) aObjectS167S0100000_30.l0).hideLoading();
                ((MiniAppChooseSearchFragment) aObjectS167S0100000_30.l0)._$_findCachedViewById(R.id.xfe).setVisibility(8);
                AbstractC1472880oK3 abstractC1472880oK3 = (AbstractC1472880oK3) ((MiniAppChooseSearchFragment) aObjectS167S0100000_30.l0)._$_findCachedViewById(R.id.error_view);
                String string = ((MiniAppChooseSearchFragment) aObjectS167S0100000_30.l0).getString(R.string.__res_0x7f11a66a);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                abstractC1472880oK3.E1(string);
                return;
            }
            if (abstractC1473190oKY instanceof C1473210oKa) {
                ((MiniAppChooseSearchFragment) aObjectS167S0100000_30.l0).hideLoading();
                ((MiniAppChooseSearchFragment) aObjectS167S0100000_30.l0)._$_findCachedViewById(R.id.xfe).setVisibility(8);
                ((AbstractC1472880oK3) ((MiniAppChooseSearchFragment) aObjectS167S0100000_30.l0)._$_findCachedViewById(R.id.error_view)).I1(new ACListenerS40S0100000_2((MiniAppChooseSearchFragment) aObjectS167S0100000_30.l0, 455));
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    public static final void onChanged$82(AObjectS167S0100000_30 aObjectS167S0100000_30, Object obj) {
        Boolean bool;
        CalendarManager calendarManager;
        NextLiveData<AnnouncementInfo> nextLiveData;
        AnnouncementInfo value;
        NextLiveData<AnnouncementInfo> nextLiveData2;
        AnnouncementInfo value2;
        Boolean bool2 = (Boolean) obj;
        String logTag = ((AnnouncementSettingDialog2) aObjectS167S0100000_30.l0).getLogTag();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("announceSwitch switch to ");
        sb.append(bool2);
        ALogger.d(logTag, StringBuilderCache.release(sb));
        if (bool2 == null) {
            ALogger.w(((AnnouncementSettingDialog2) aObjectS167S0100000_30.l0).getLogTag(), "enableSwitchUICheckState null,skip set to switch");
            return;
        }
        LiveSwitchButton liveSwitchButton = (LiveSwitchButton) ((AnnouncementSettingDialog2) aObjectS167S0100000_30.l0)._$_findCachedViewById(R.id.qb9);
        if (liveSwitchButton != null) {
            liveSwitchButton.setChecked(bool2.booleanValue());
        }
        AnnouncementViewModel announcementViewModel = ((AnnouncementSettingDialog2) aObjectS167S0100000_30.l0).viewModel;
        Boolean bool3 = null;
        if (announcementViewModel != null && (nextLiveData2 = announcementViewModel.f6226m) != null && (value2 = nextLiveData2.getValue()) != null) {
            bool = value2.switchStatus;
        } else {
            bool = null;
        }
        AnnouncementViewModel announcementViewModel2 = ((AnnouncementSettingDialog2) aObjectS167S0100000_30.l0).viewModel;
        if (announcementViewModel2 != null && (nextLiveData = announcementViewModel2.f6226m) != null && (value = nextLiveData.getValue()) != null) {
            bool3 = value.switchCanOpen;
        }
        if (!bool2.booleanValue() && Intrinsics.areEqual(bool, Boolean.TRUE)) {
            AnnouncementViewModel announcementViewModel3 = ((AnnouncementSettingDialog2) aObjectS167S0100000_30.l0).viewModel;
            if (announcementViewModel3 != null) {
                announcementViewModel3.el1(false);
            }
            ALogger.w(((AnnouncementSettingDialog2) aObjectS167S0100000_30.l0).getLogTag(), "announceSwitch switch from true to false,report to server");
            if (C1488020oiT.LIZ.getValue().booleanValue()) {
                AnnouncementSettingDialog2 announcementSettingDialog2 = (AnnouncementSettingDialog2) aObjectS167S0100000_30.l0;
                if (announcementSettingDialog2.viewModel != null && (calendarManager = announcementSettingDialog2.getCalendarManager()) != null) {
                    calendarManager.LJII("announced_broadcast_event", "");
                }
            }
        }
        if (bool2.booleanValue() && Intrinsics.areEqual(bool3, Boolean.TRUE) && Intrinsics.areEqual(bool, Boolean.FALSE)) {
            AnnouncementViewModel announcementViewModel4 = ((AnnouncementSettingDialog2) aObjectS167S0100000_30.l0).viewModel;
            if (announcementViewModel4 != null) {
                announcementViewModel4.el1(true);
            }
            ALogger.w(((AnnouncementSettingDialog2) aObjectS167S0100000_30.l0).getLogTag(), "announceSwitch switch from false to true and can open,report to server");
        }
        View view_$_findCachedViewById = ((AnnouncementSettingDialog2) aObjectS167S0100000_30.l0)._$_findCachedViewById(R.id.qbx);
        if (view_$_findCachedViewById != null) {
            UtilityKotlinExtentionsKt.LJJIFFI(view_$_findCachedViewById, bool2.booleanValue());
        }
        View view_$_findCachedViewById2 = ((AnnouncementSettingDialog2) aObjectS167S0100000_30.l0)._$_findCachedViewById(R.id._08z_res_0x7f0ab0f7);
        if (view_$_findCachedViewById2 != null) {
            UtilityKotlinExtentionsKt.LJJII(view_$_findCachedViewById2, bool2.booleanValue());
        }
        TextView textView = (TextView) ((AnnouncementSettingDialog2) aObjectS167S0100000_30.l0)._$_findCachedViewById(R.id.qdl);
        if (textView != null) {
            textView.setEnabled(bool2.booleanValue());
        }
        TextView textView2 = (TextView) ((AnnouncementSettingDialog2) aObjectS167S0100000_30.l0)._$_findCachedViewById(R.id.qdq);
        if (textView2 != null) {
            textView2.setEnabled(bool2.booleanValue());
        }
        View view_$_findCachedViewById3 = ((AnnouncementSettingDialog2) aObjectS167S0100000_30.l0)._$_findCachedViewById(R.id.pcs);
        if (view_$_findCachedViewById3 == null) {
            return;
        }
        UtilityKotlinExtentionsKt.LJJIFFI(view_$_findCachedViewById3, !bool2.booleanValue());
    }

    public static final void onChanged$84(AObjectS167S0100000_30 aObjectS167S0100000_30, Object obj) {
        boolean zBooleanValue;
        AnnouncementInfo value;
        NextLiveData<C182W> nextLiveData;
        NextLiveData<AnnouncementInfo> nextLiveData2;
        NextLiveData<Boolean> nextLiveData3;
        Boolean value2;
        C1488080oiZ c1488080oiZ = (C1488080oiZ) obj;
        if (c1488080oiZ != null) {
            if (c1488080oiZ.LIZ) {
                View view_$_findCachedViewById = ((AnnouncementSettingDialog2) aObjectS167S0100000_30.l0)._$_findCachedViewById(R.id.qb7);
                if (view_$_findCachedViewById != null) {
                    UtilityKotlinExtentionsKt.LJIL(view_$_findCachedViewById);
                }
                LiveDoubleColorBallAnimationView liveDoubleColorBallAnimationView = (LiveDoubleColorBallAnimationView) ((AnnouncementSettingDialog2) aObjectS167S0100000_30.l0)._$_findCachedViewById(R.id.qb7);
                if (liveDoubleColorBallAnimationView != null) {
                    liveDoubleColorBallAnimationView.startAnimate();
                }
                AnnouncementSettingDialog2 announcementSettingDialog2 = (AnnouncementSettingDialog2) aObjectS167S0100000_30.l0;
                if (!announcementSettingDialog2.hasRenderAnnouncementAnim) {
                    View view_$_findCachedViewById2 = announcementSettingDialog2._$_findCachedViewById(R.id.qcn);
                    if (view_$_findCachedViewById2 != null) {
                        UtilityKotlinExtentionsKt.LJIJJ(view_$_findCachedViewById2);
                        return;
                    }
                    return;
                }
            } else {
                View view_$_findCachedViewById3 = ((AnnouncementSettingDialog2) aObjectS167S0100000_30.l0)._$_findCachedViewById(R.id.qb7);
                if (view_$_findCachedViewById3 != null) {
                    UtilityKotlinExtentionsKt.LJIJI(view_$_findCachedViewById3);
                }
                LiveDoubleColorBallAnimationView liveDoubleColorBallAnimationView2 = (LiveDoubleColorBallAnimationView) ((AnnouncementSettingDialog2) aObjectS167S0100000_30.l0)._$_findCachedViewById(R.id.qb7);
                if (liveDoubleColorBallAnimationView2 != null) {
                    liveDoubleColorBallAnimationView2.stopAnimate();
                }
                AnnouncementSettingDialog2 announcementSettingDialog22 = (AnnouncementSettingDialog2) aObjectS167S0100000_30.l0;
                if (!announcementSettingDialog22.hasRenderAnnouncementAnim) {
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    final AnnouncementSettingDialog2 announcementSettingDialog23 = (AnnouncementSettingDialog2) aObjectS167S0100000_30.l0;
                    valueAnimatorOfFloat.setDuration(300L);
                    valueAnimatorOfFloat.addUpdateListener(new AUListenerS214S0100000_30(announcementSettingDialog23, 10));
                    TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0oiY
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationRepeat(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationCancel(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            View view_$_findCachedViewById4 = announcementSettingDialog23._$_findCachedViewById(R.id.qcn);
                            if (view_$_findCachedViewById4 != null) {
                                UtilityKotlinExtentionsKt.LJIL(view_$_findCachedViewById4);
                            }
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            View view_$_findCachedViewById4 = announcementSettingDialog23._$_findCachedViewById(R.id.qcn);
                            if (view_$_findCachedViewById4 != null) {
                                UtilityKotlinExtentionsKt.LJIL(view_$_findCachedViewById4);
                            }
                            announcementSettingDialog23.hasRenderAnnouncementAnim = true;
                        }
                    });
                    valueAnimatorOfFloat.start();
                    return;
                }
                View view_$_findCachedViewById4 = announcementSettingDialog22._$_findCachedViewById(R.id.qcn);
                if (view_$_findCachedViewById4 != null) {
                    UtilityKotlinExtentionsKt.LJIL(view_$_findCachedViewById4);
                }
            }
            if (c1488080oiZ.LIZIZ) {
                AnnouncementViewModel announcementViewModel = ((AnnouncementSettingDialog2) aObjectS167S0100000_30.l0).viewModel;
                if (announcementViewModel != null && (nextLiveData3 = announcementViewModel.u) != null && (value2 = nextLiveData3.getValue()) != null) {
                    zBooleanValue = value2.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                InterfaceC1488050oiW closeCallback = ((AnnouncementSettingDialog2) aObjectS167S0100000_30.l0).getCloseCallback();
                if (closeCallback != null) {
                    AnnouncementViewModel announcementViewModel2 = ((AnnouncementSettingDialog2) aObjectS167S0100000_30.l0).viewModel;
                    C182W value3 = null;
                    if (announcementViewModel2 != null && (nextLiveData2 = announcementViewModel2.f6226m) != null) {
                        value = nextLiveData2.getValue();
                    } else {
                        value = null;
                    }
                    AnnouncementViewModel announcementViewModel3 = ((AnnouncementSettingDialog2) aObjectS167S0100000_30.l0).viewModel;
                    if (announcementViewModel3 != null && (nextLiveData = announcementViewModel3.o) != null) {
                        value3 = nextLiveData.getValue();
                    }
                    closeCallback.LIZ(zBooleanValue, value, value3);
                }
                ((AnnouncementSettingDialog2) aObjectS167S0100000_30.l0).dismiss();
            }
            if (c1488080oiZ.LIZJ) {
                View view_$_findCachedViewById5 = ((AnnouncementSettingDialog2) aObjectS167S0100000_30.l0)._$_findCachedViewById(R.id.qcn);
                if (view_$_findCachedViewById5 != null) {
                    UtilityKotlinExtentionsKt.LJIJJ(view_$_findCachedViewById5);
                }
                View view_$_findCachedViewById6 = ((AnnouncementSettingDialog2) aObjectS167S0100000_30.l0)._$_findCachedViewById(R.id.qds);
                if (view_$_findCachedViewById6 == null) {
                    return;
                }
                UtilityKotlinExtentionsKt.LJIL(view_$_findCachedViewById6);
                return;
            }
            View view_$_findCachedViewById7 = ((AnnouncementSettingDialog2) aObjectS167S0100000_30.l0)._$_findCachedViewById(R.id.qcn);
            if (view_$_findCachedViewById7 != null) {
                UtilityKotlinExtentionsKt.LJIL(view_$_findCachedViewById7);
            }
            View view_$_findCachedViewById8 = ((AnnouncementSettingDialog2) aObjectS167S0100000_30.l0)._$_findCachedViewById(R.id.qds);
            if (view_$_findCachedViewById8 == null) {
                return;
            }
            UtilityKotlinExtentionsKt.LJIJI(view_$_findCachedViewById8);
        }
    }

    public static final void onChanged$24(AObjectS167S0100000_30 aObjectS167S0100000_30, Object obj) {
        boolean z;
        boolean z2;
        final ForenoticeEntryWidget forenoticeEntryWidget = (ForenoticeEntryWidget) aObjectS167S0100000_30.l0;
        forenoticeEntryWidget.getClass();
        Boolean bool = Boolean.TRUE;
        String scheduledTimeWords = null;
        if (Intrinsics.areEqual(obj, bool)) {
            ScheduledSettingInfo value = forenoticeEntryWidget.b.e.getValue();
            forenoticeEntryWidget.s = value;
            if (value == null) {
                forenoticeEntryWidget.th();
                return;
            }
            if (TextUtils.isEmpty(value.getScheduledTimeWords())) {
                View view = forenoticeEntryWidget.g;
                if (view != null) {
                    view.setVisibility(0);
                }
                View view2 = forenoticeEntryWidget.j;
                if (view2 != null) {
                    view2.setVisibility(8);
                }
                View view3 = forenoticeEntryWidget.f5672t;
                if (view3 != null) {
                    view3.setVisibility(8);
                }
                TextView textView = forenoticeEntryWidget.h;
                if (textView != null) {
                    textView.setTextColor(UtilityKotlinExtentionsKt.LJIILIIL(forenoticeEntryWidget.Ig().LIZ()));
                }
                TextView textView2 = forenoticeEntryWidget.i;
                if (textView2 == null) {
                    return;
                }
                textView2.setTextColor(UtilityKotlinExtentionsKt.LJIILIIL(forenoticeEntryWidget.Ig().LJIIIZ()));
                return;
            }
            View view4 = forenoticeEntryWidget.g;
            if (view4 != null) {
                view4.setVisibility(8);
            }
            View view5 = forenoticeEntryWidget.j;
            if (view5 != null) {
                view5.setVisibility(0);
            }
            ScheduledSettingInfo scheduledSettingInfo = forenoticeEntryWidget.s;
            if (scheduledSettingInfo != null && scheduledSettingInfo.getNoticeSwitchDisplay() == 1) {
                View view6 = forenoticeEntryWidget.f5672t;
                if (view6 != null) {
                    view6.setVisibility(0);
                }
            } else {
                View view7 = forenoticeEntryWidget.f5672t;
                if (view7 != null) {
                    view7.setVisibility(8);
                }
            }
            TextView textView3 = forenoticeEntryWidget.l;
            if (textView3 != null) {
                textView3.setTextColor(UtilityKotlinExtentionsKt.LJIILIIL(forenoticeEntryWidget.Ig().LIZ()));
            }
            TextView textView4 = forenoticeEntryWidget.n;
            if (textView4 != null) {
                textView4.setTextColor(UtilityKotlinExtentionsKt.LJIILIIL(forenoticeEntryWidget.Ig().LIZ()));
            }
            TextView textView5 = forenoticeEntryWidget.o;
            if (textView5 != null) {
                textView5.setTextColor(UtilityKotlinExtentionsKt.LJIILIIL(forenoticeEntryWidget.Ig().LJIIIZ()));
            }
            View view8 = forenoticeEntryWidget.p;
            if (view8 != null) {
                view8.setBackgroundColor(UtilityKotlinExtentionsKt.LJIILIIL(forenoticeEntryWidget.Ig().LJIIIZ()));
            }
            TextView textView6 = forenoticeEntryWidget.r;
            if (textView6 != null) {
                textView6.setTextColor(UtilityKotlinExtentionsKt.LJIILIIL(forenoticeEntryWidget.Ig().LIZ()));
            }
            TextView textView7 = forenoticeEntryWidget.f5671m;
            if (textView7 != null) {
                textView7.setTextColor(UtilityKotlinExtentionsKt.LJIILIIL(forenoticeEntryWidget.Ig().LJIILJJIL()));
            }
            LiveSwitchButton liveSwitchButton = forenoticeEntryWidget.q;
            if (liveSwitchButton != null) {
                liveSwitchButton.setSwitchBackgroundColor(UtilityKotlinExtentionsKt.LJIILIIL(forenoticeEntryWidget.Ig().LIZLLL()));
                ScheduledSettingInfo scheduledSettingInfo2 = forenoticeEntryWidget.s;
                if (scheduledSettingInfo2 != null && scheduledSettingInfo2.getMasterSwitch()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                liveSwitchButton.setChecked(z2);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(liveSwitchButton, new ACListenerS16S0200000_2(forenoticeEntryWidget, liveSwitchButton, 67));
                liveSwitchButton.setOnCheckedChangeListener(new InterfaceC1621510sBm() { // from class: X.0ngz
                    @Override // X.InterfaceC1621510sBm
                    public final void onCheckedChanged(LiveSwitchButton liveSwitchButton2, boolean z3) {
                        ScheduledSettingInfo value2 = forenoticeEntryWidget.b.e.getValue();
                        Intrinsics.checkNotNull(value2);
                        ScheduledSettingInfo scheduledSettingInfo3 = value2;
                        scheduledSettingInfo3.setMasterSwitch(z3);
                        InterfaceC1443390nYU interfaceC1443390nYU = forenoticeEntryWidget.c;
                        if (interfaceC1443390nYU != null) {
                            interfaceC1443390nYU.LIZ(scheduledSettingInfo3);
                        }
                    }
                });
            }
            LiveSwitchButton liveSwitchButton2 = forenoticeEntryWidget.u;
            if (liveSwitchButton2 != null) {
                liveSwitchButton2.setSwitchBackgroundColor(UtilityKotlinExtentionsKt.LJIILIIL(forenoticeEntryWidget.Ig().LIZLLL()));
                forenoticeEntryWidget.Ig().LJIIJJI();
                liveSwitchButton2.setCheckedButtonColor(UtilityKotlinExtentionsKt.LJIILIIL(R.color.__res_0x7f061f48));
                forenoticeEntryWidget.Ig().LIZIZ();
                liveSwitchButton2.setUncheckButtonColor(UtilityKotlinExtentionsKt.LJIILIIL(R.color.__res_0x7f061f47));
                ScheduledSettingInfo scheduledSettingInfo3 = forenoticeEntryWidget.s;
                if (scheduledSettingInfo3 != null && scheduledSettingInfo3.getPushSwitch() == 1) {
                    z = true;
                } else {
                    z = false;
                }
                liveSwitchButton2.setChecked(z);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(liveSwitchButton2, new ACListenerS16S0200000_2(forenoticeEntryWidget, liveSwitchButton2, 68));
            }
            StringBuffer stringBuffer = new StringBuffer(forenoticeEntryWidget.context.getResources().getString(R.string.__res_0x7f119754));
            if (Intrinsics.areEqual(LivePluginProperties.SHOW_LIVE_FORNOTICE_DECORATION.LIZ(), bool)) {
                stringBuffer.append(forenoticeEntryWidget.context.getResources().getString(R.string.__res_0x7f119753));
            }
            ScheduledSettingInfo scheduledSettingInfo4 = forenoticeEntryWidget.s;
            if (scheduledSettingInfo4 != null && scheduledSettingInfo4.getProfileSwitch() && C1420370mxM.LIZ.getValue().booleanValue()) {
                stringBuffer.append(forenoticeEntryWidget.context.getResources().getString(R.string.__res_0x7f119755));
            }
            TextView textView8 = forenoticeEntryWidget.o;
            if (textView8 != null) {
                textView8.setText(stringBuffer.toString());
            }
            TextView textView9 = forenoticeEntryWidget.n;
            if (textView9 == null) {
                return;
            }
            ScheduledSettingInfo scheduledSettingInfo5 = forenoticeEntryWidget.s;
            if (scheduledSettingInfo5 != null) {
                scheduledTimeWords = scheduledSettingInfo5.getScheduledTimeWords();
            }
            textView9.setText(scheduledTimeWords);
            return;
        }
        forenoticeEntryWidget.s = null;
        forenoticeEntryWidget.th();
    }
}
