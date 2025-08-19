package Y;

import X.AbstractC210098173l;
import X.AbstractC210237178u;
import X.AbstractC21044617Gv;
import X.AbstractC21232717wI;
import X.AbstractC212786188v;
import X.AnonymousClass1701;
import X.AnonymousClass1763;
import X.AnonymousClass1768;
import X.AnonymousClass1777;
import X.AnonymousClass1786;
import X.C05FN;
import X.C07Y1;
import X.C09B5;
import X.C0BAT;
import X.C0XNL;
import X.C1148580fsz;
import X.C1148680ft9;
import X.C1148780ftJ;
import X.C1456640ntr;
import X.C1486680ogJ;
import X.C1486800ogV;
import X.C1487900oiH;
import X.C15979067i;
import X.C1621630sBy;
import X.C1641610siC;
import X.C1641710siM;
import X.C173U;
import X.C175C;
import X.C175E;
import X.C175G;
import X.C176D;
import X.C176N;
import X.C176P;
import X.C176Z;
import X.C177T;
import X.C178Y;
import X.C179A;
import X.C179B;
import X.C17AI;
import X.C17AO;
import X.C17G4;
import X.C17GO;
import X.C17HX;
import X.C17IV;
import X.C17K4;
import X.C17K7;
import X.C17MJ;
import X.C17O3;
import X.C17O7;
import X.C17PT;
import X.C17Q7;
import X.C189C;
import X.C189F;
import X.C1933807b3;
import X.C20299114Oc;
import X.C20470314wc;
import X.C20868716eg;
import X.C20868816eh;
import X.C20877716g8;
import X.C20887816hl;
import X.C20901916k2;
import X.C20903916kM;
import X.C20905316ka;
import X.C20905616kd;
import X.C20926216nx;
import X.C20935716pU;
import X.C20935816pV;
import X.C20936016pX;
import X.C20948816rb;
import X.C20982116wy;
import X.C20982316x0;
import X.C20986716xi;
import X.C20986916xk;
import X.C210032170x;
import X.C210033170y;
import X.C210117174e;
import X.C210120174h;
import X.C210128174p;
import X.C210144175f;
import X.C210148175j;
import X.C210166176b;
import X.C210169176e;
import X.C210175176k;
import X.C210217178a;
import X.C210218178b;
import X.C210220178d;
import X.C210225178i;
import X.C210228178l;
import X.C210229178m;
import X.C210232178p;
import X.C210257179o;
import X.C21041417Fp;
import X.C21041517Fq;
import X.C21044317Gs;
import X.C21075617St;
import X.C21075717Su;
import X.C21142817hn;
import X.C21143417ht;
import X.C21143817hx;
import X.C21146617iP;
import X.C21147017iT;
import X.C21155417jp;
import X.C21158317kI;
import X.C21161517ko;
import X.C21164317lG;
import X.C21166017lX;
import X.C21179117ne;
import X.C21198317qk;
import X.C21232317wE;
import X.C21232817wJ;
import X.C212791189a;
import X.C212809189s;
import X.C212810189t;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C658270Pl8;
import X.C849740XEz;
import X.C914710Znm;
import X.InterfaceC1162204Zt;
import X.InterfaceC1456630ntq;
import X.InterfaceC1487320ohL;
import X.InterfaceC15980067j;
import X.InterfaceC1640520sgR;
import X.InterfaceC1645700son;
import X.InterfaceC1647280srL;
import X.InterfaceC20867216eR;
import X.InterfaceC20888916hw;
import X.InterfaceC20896516jA;
import X.InterfaceC20919816mv;
import X.InterfaceC20938116ps;
import X.InterfaceC20946916rI;
import X.InterfaceC20961816th;
import X.InterfaceC210086172z;
import X.InterfaceC210136174x;
import X.InterfaceC210147175i;
import X.InterfaceC21044417Gt;
import X.InterfaceC21191117pa;
import X.InterfaceC824070WEg;
import X.InterfaceC914730Zno;
import X.ViewOnClickListenerC210129174q;
import X.ViewOnClickListenerC21148017id;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.ToggleButton;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.broadcast.AnnouncementDataSource;
import com.bytedance.android.live.broadcast.bgbroadcast.game.link.ui.ScreenLiveAnchorLinkSettingFragment;
import com.bytedance.android.live.broadcast.bgbroadcast.game.link.ui.ScreenLiveLinkDialog;
import com.bytedance.android.live.broadcast.bgbroadcast.game.link.ui.ScreenLiveSearchPkFragment;
import com.bytedance.android.live.broadcast.dialog.AnnounceExpireDateSettingDialog;
import com.bytedance.android.live.broadcast.dialog.AnnounceRedPackageLinkDialog;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkUser;
import com.bytedance.android.live.recharge.CustomRechargeDialogFragment;
import com.bytedance.android.live.recharge.RechargeSecurityConfirmDialogFragment;
import com.bytedance.android.live.recharge.exchange.dialog.CashExchangeDialogNew;
import com.bytedance.android.live.recharge.exchange.saas.CashExchangeDialog;
import com.bytedance.android.live.recharge.platform.core.scope.RechargePanelScope;
import com.bytedance.android.live.recharge.view.BalanceExchangeView;
import com.bytedance.android.live.recharge.view.FastPayView;
import com.bytedance.android.live.recharge.widget.RechargeBottomWidget;
import com.bytedance.android.live.recharge.widget.RechargePanelWidgetComposite;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revlink.api.ILinkService;
import com.bytedance.android.live.revlink.impl.control.dialog.RevLinkDialog;
import com.bytedance.android.live.revlink.impl.model.BizType;
import com.bytedance.android.live.revlink.impl.multianchor.dialog.AnchorLinkTopViewConfirmationDialog;
import com.bytedance.android.live.revlink.impl.multianchor.dialog.SelectRelinkAnchorDialog;
import com.bytedance.android.live.revlink.impl.multianchor.dialog.fragment.AnchorInLinkSettingDialog;
import com.bytedance.android.live.revlink.impl.multianchor.dialog.fragment.AnchorInteractContainerFragment;
import com.bytedance.android.live.revlink.impl.multianchor.dialog.linkopt.MultiAnchorLinkUserInviteDialog;
import com.bytedance.android.live.revlink.impl.multianchor.dialog.linkopt.MultiAnchorPkLaunchDialogNew;
import com.bytedance.android.live.revlink.impl.multianchor.dialog.pk.MultiAnchorPersonalPkLaunchDialogV2;
import com.bytedance.android.live.revlink.impl.multianchor.dialog.pk.MultiAnchorRandomLinkMatchingDialog;
import com.bytedance.android.live.revlink.impl.multianchor.dialog.pk.MultiAnchorRecordLinkSimpleDialog;
import com.bytedance.android.live.revlink.impl.multianchor.dialog.pk.MultiAnchorTeamPkLaunchDialogV2;
import com.bytedance.android.live.revlink.impl.multianchor.dialog.pk.MultiAnchorTeamPkMatchingDialog;
import com.bytedance.android.live.revlink.impl.multianchor.dialog.pk.MultiAnchorTeamPkUserInviteDialog;
import com.bytedance.android.live.revlink.impl.pk.dialog.PkCancelMatchDialog;
import com.bytedance.android.live.revlink.impl.pk.dialog.PkFeedbackDialog;
import com.bytedance.android.live.revlink.impl.pk.dialog.PkFeedbackSwitchDialog;
import com.bytedance.android.live.revlink.impl.pk.dialog.PkMuteCheckDialogFragment;
import com.bytedance.android.live.revlink.impl.pk.dialog.PkRandomMatchDialogV2;
import com.bytedance.android.live.revlink.impl.pk.dialog.PkReserveSettleBeInviteDialog;
import com.bytedance.android.live.revlink.impl.pk.dialog.PkReserverSettleDialog;
import com.bytedance.android.live.revlink.impl.pk.dialog.fragment.AnchorReplyReserveDialog;
import com.bytedance.android.live.revlink.impl.pk.dialog.fragment.InteractPkRecordFragmentNew;
import com.bytedance.android.live.revlink.impl.pk.dialog.fragment.InteractPkRecordView;
import com.bytedance.android.live.revlink.impl.pk.dialog.fragment.InteractPkReserveView;
import com.bytedance.android.live.revlink.impl.pk.dialog.viewholder.PkReserveViewHolder$onBindViewHolder$3$1$1$1;
import com.bytedance.android.live.revlink.impl.pk.randompkcheck.RandomPKAttentionFragment;
import com.bytedance.android.live.revlink.impl.pk.randompkcheck.RandomPKCheckFragment;
import com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService;
import com.bytedance.android.live.revlink.impl.pk.ui.PkFeedbackView;
import com.bytedance.android.live.revlink.impl.pk.utils.AutoMatchSource;
import com.bytedance.android.live.revlink.impl.pk.utils.SearchSourceFlag;
import com.bytedance.android.live.revlink.impl.pk.vote.InteractVoteStartDialog;
import com.bytedance.android.live.revlink.impl.pk.vote.InteractVoteThemeSelectDialog;
import com.bytedance.android.live.revlink.impl.ui.GiftAnchorTicketWidget;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.announce.AnnouncementInfo;
import com.bytedance.android.livesdk.announcement.AnnouncementSettingVideoDialog;
import com.bytedance.android.livesdk.chatroom.ui.BannedTipsDialog;
import com.bytedance.android.livesdk.gift.platform.core.preview.view.UgcGiftPoolDialog;
import com.bytedance.android.livesdk.gift.platform.core.preview.view.UgcGiftSaleDialog;
import com.bytedance.android.livesdk.gift.platform.core.preview.viewmodel.PanelOperationState;
import com.bytedance.android.livesdk.gift.platform.core.preview.viewmodel.UgcGiftDialogViewModel;
import com.bytedance.android.livesdk.interactivity.medialink.dialog.MediaMultiLinkAnchorMicDialog;
import com.bytedance.android.livesdk.interactivity.medialink.ui.MediaMultiAnchorWindowV2;
import com.bytedance.android.livesdk.link.model.IBaseUserInfo;
import com.bytedance.android.livesdk.link.model.IBattleAttachedInfo;
import com.bytedance.android.livesdk.link.model.IBattleLinkerInviteMessageExtra;
import com.bytedance.android.livesdk.link.model.IBattleMatchInviteMessage;
import com.bytedance.android.livesdk.link.model.IBattleRecord;
import com.bytedance.android.livesdk.link.model.IBattleRival;
import com.bytedance.android.livesdk.link.model.IBattleRivalInviteButton;
import com.bytedance.android.livesdk.link.model.IBattleUserInfo;
import com.bytedance.android.livesdk.link.model.IFeedBackInfo;
import com.bytedance.android.livesdk.link.model.IReserveRecord;
import com.bytedance.android.livesdk.link.model.IRivalRankRecommendResponse;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdk.revenue.toolbar.RevToolbarButton;
import com.bytedance.android.livesdkapi.announcement.OpenAnnounceBaseConfig;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomBase;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerKickOutContent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.revenue.platform.api.serialize.Json;
import com.bytedance.tools.kcp.spongepreference.runtime.Preference;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ttm.player.MediaPlayer;
import com.xiaomi.camera.sdk.BuildConfig;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kotlin.reflect.KProperty;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes39.dex */
public class ACListenerS80S0100000_43 implements View.OnClickListener {
    public final int $t;
    public Object l0;

    public static final void onClick$0(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        AnchorLinkTopViewConfirmationDialog.onCreate$lambda$9((AnchorLinkTopViewConfirmationDialog) aCListenerS80S0100000_43.l0, view);
    }

    public static final void onClick$1(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        AnchorLinkTopViewConfirmationDialog.onCreate$lambda$10((AnchorLinkTopViewConfirmationDialog) aCListenerS80S0100000_43.l0, view);
    }

    public static final void onClick$107(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        RandomPKAttentionFragment.initSwitch$lambda$11((RandomPKAttentionFragment) aCListenerS80S0100000_43.l0, view);
    }

    public static final void onClick$108(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        ((RandomPKAttentionFragment) aCListenerS80S0100000_43.l0).dismiss();
    }

    public static final void onClick$109(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        ((RandomPKAttentionFragment) aCListenerS80S0100000_43.l0).onAgreeBtnClick();
    }

    public static final void onClick$110(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        ((RandomPKCheckFragment) aCListenerS80S0100000_43.l0).onHintToRuleClick();
    }

    public static final void onClick$111(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        ((RandomPKCheckFragment) aCListenerS80S0100000_43.l0).onCancelBtnClick();
    }

    public static final void onClick$112(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        ((RandomPKCheckFragment) aCListenerS80S0100000_43.l0).onConfirmeBtnClick();
    }

    public static final void onClick$113(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        CashExchangeDialogNew.setDialogUI$lambda$11((CashExchangeDialogNew) aCListenerS80S0100000_43.l0, view);
    }

    public static final void onClick$128(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        ((CustomRechargeDialogFragment) aCListenerS80S0100000_43.l0).dismiss();
    }

    public static final void onClick$129(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        CustomRechargeDialogFragment.setupSecurityProtocolView$lambda$4((CustomRechargeDialogFragment) aCListenerS80S0100000_43.l0, view);
    }

    public static final void onClick$130(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        CustomRechargeDialogFragment.setupProtocolView$lambda$6((CustomRechargeDialogFragment) aCListenerS80S0100000_43.l0, view);
    }

    public static final void onClick$131(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        CustomRechargeDialogFragment.setupFastPayView$lambda$15((CustomRechargeDialogFragment) aCListenerS80S0100000_43.l0, view);
    }

    public static final void onClick$132(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        RechargeSecurityConfirmDialogFragment.onViewCreated$lambda$2((RechargeSecurityConfirmDialogFragment) aCListenerS80S0100000_43.l0, view);
    }

    public static final void onClick$133(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        RechargeSecurityConfirmDialogFragment.onViewCreated$lambda$3((RechargeSecurityConfirmDialogFragment) aCListenerS80S0100000_43.l0, view);
    }

    public static final void onClick$134(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        RechargeSecurityConfirmDialogFragment.onViewCreated$lambda$4((RechargeSecurityConfirmDialogFragment) aCListenerS80S0100000_43.l0, view);
    }

    public static final void onClick$135(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        RechargeSecurityConfirmDialogFragment.onViewCreated$lambda$5((RechargeSecurityConfirmDialogFragment) aCListenerS80S0100000_43.l0, view);
    }

    public static final void onClick$136(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        RechargeSecurityConfirmDialogFragment.onViewCreated$lambda$6((RechargeSecurityConfirmDialogFragment) aCListenerS80S0100000_43.l0, view);
    }

    public static final void onClick$137(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        RechargeSecurityConfirmDialogFragment.onViewCreated$lambda$7((RechargeSecurityConfirmDialogFragment) aCListenerS80S0100000_43.l0, view);
    }

    public static final void onClick$138(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        CashExchangeDialog.bindData$lambda$2((CashExchangeDialog) aCListenerS80S0100000_43.l0, view);
    }

    public static final void onClick$142(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        PkFeedbackView.LIZLLL((PkFeedbackView) aCListenerS80S0100000_43.l0, view);
    }

    public static final void onClick$144(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        PkFeedbackView.LJ((PkFeedbackView) aCListenerS80S0100000_43.l0, view);
    }

    public static final void onClick$151(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        InteractVoteStartDialog.initView$lambda$8((InteractVoteStartDialog) aCListenerS80S0100000_43.l0, view);
    }

    public static final void onClick$152(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        InteractVoteStartDialog.onDurationSelectListener$lambda$2((InteractVoteStartDialog) aCListenerS80S0100000_43.l0, view);
    }

    public static final void onClick$153(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        InteractVoteStartDialog.initView$lambda$4((InteractVoteStartDialog) aCListenerS80S0100000_43.l0, view);
    }

    public static final void onClick$154(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        InteractVoteStartDialog.initView$lambda$5((InteractVoteStartDialog) aCListenerS80S0100000_43.l0, view);
    }

    public static final void onClick$155(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        InteractVoteStartDialog.initView$lambda$7((InteractVoteStartDialog) aCListenerS80S0100000_43.l0, view);
    }

    public static final void onClick$157(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        InteractVoteThemeSelectDialog.initView$lambda$2((InteractVoteThemeSelectDialog) aCListenerS80S0100000_43.l0, view);
    }

    public static final void onClick$158(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        ((InteractVoteThemeSelectDialog) aCListenerS80S0100000_43.l0).dismiss();
    }

    public static final void onClick$159(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        ((RevLinkDialog) aCListenerS80S0100000_43.l0).lambda$onCreateView$0(view);
    }

    public static final void onClick$160(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        ((RevLinkDialog) aCListenerS80S0100000_43.l0).lambda$getDefaultLeftButtonView$5(view);
    }

    public static final void onClick$2(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        ((AnchorLinkTopViewConfirmationDialog) aCListenerS80S0100000_43.l0).goOut();
    }

    public static final void onClick$25(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        ((AnchorInLinkSettingDialog) aCListenerS80S0100000_43.l0).dismiss();
    }

    public static final void onClick$3(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        ((SelectRelinkAnchorDialog) aCListenerS80S0100000_43.l0).dismiss();
    }

    public static final void onClick$31(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        MultiAnchorLinkUserInviteDialog.initViews$lambda$17((MultiAnchorLinkUserInviteDialog) aCListenerS80S0100000_43.l0, view);
    }

    public static final void onClick$32(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        MultiAnchorLinkUserInviteDialog.initViews$lambda$19((MultiAnchorLinkUserInviteDialog) aCListenerS80S0100000_43.l0, view);
    }

    public static final void onClick$33(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        ((MultiAnchorLinkUserInviteDialog) aCListenerS80S0100000_43.l0).finish();
    }

    public static final void onClick$34(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        ((MultiAnchorPkLaunchDialogNew) aCListenerS80S0100000_43.l0).dismiss();
    }

    public static final void onClick$35(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        MultiAnchorPkLaunchDialogNew.onViewCreated$lambda$6((MultiAnchorPkLaunchDialogNew) aCListenerS80S0100000_43.l0, view);
    }

    public static final void onClick$37(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) throws JSONException {
        PkFeedbackDialog.onViewCreated$lambda$5((PkFeedbackDialog) aCListenerS80S0100000_43.l0, view);
    }

    public static final void onClick$38(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        PkFeedbackDialog.onViewCreated$lambda$22((PkFeedbackDialog) aCListenerS80S0100000_43.l0, view);
    }

    public static final void onClick$39(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        PkRandomMatchDialogV2.initView$lambda$26((PkRandomMatchDialogV2) aCListenerS80S0100000_43.l0, view);
    }

    public static final void onClick$4(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        ((ScreenLiveLinkDialog) aCListenerS80S0100000_43.l0).lambda$getDefaultLeftButtonView$5(view);
    }

    public static final void onClick$40(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        PkFeedbackDialog.onViewCreated$lambda$23((PkFeedbackDialog) aCListenerS80S0100000_43.l0, view);
    }

    public static final void onClick$41(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) throws JSONException {
        PkFeedbackDialog.onViewCreated$lambda$24((PkFeedbackDialog) aCListenerS80S0100000_43.l0, view);
    }

    public static final void onClick$42(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        PkFeedbackDialog.onViewCreated$lambda$25((PkFeedbackDialog) aCListenerS80S0100000_43.l0, view);
    }

    public static final void onClick$43(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        PkFeedbackSwitchDialog.onViewCreated$lambda$9((PkFeedbackSwitchDialog) aCListenerS80S0100000_43.l0, view);
    }

    public static final void onClick$44(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        PkReserveSettleBeInviteDialog.onCreate$lambda$4$lambda$3((PkReserveSettleBeInviteDialog) aCListenerS80S0100000_43.l0, view);
    }

    public static final void onClick$46(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        PkReserveSettleBeInviteDialog.onCreate$lambda$6$lambda$5((PkReserveSettleBeInviteDialog) aCListenerS80S0100000_43.l0, view);
    }

    public static final void onClick$47(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        ((PkCancelMatchDialog) aCListenerS80S0100000_43.l0).dismiss();
    }

    public static final void onClick$48(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        PkCancelMatchDialog.initView$lambda$5((PkCancelMatchDialog) aCListenerS80S0100000_43.l0, view);
    }

    public static final void onClick$49(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        PkCancelMatchDialog.initView$lambda$6((PkCancelMatchDialog) aCListenerS80S0100000_43.l0, view);
    }

    public static final void onClick$5(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        ((ScreenLiveLinkDialog) aCListenerS80S0100000_43.l0).lambda$onCreateView$0(view);
    }

    public static final void onClick$50(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        ((PkFeedbackSwitchDialog) aCListenerS80S0100000_43.l0).submit();
    }

    public static final void onClick$51(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) throws JSONException {
        PkFeedbackDialog.onViewCreated$lambda$6((PkFeedbackDialog) aCListenerS80S0100000_43.l0, view);
    }

    public static final void onClick$52(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) throws JSONException {
        ((PkFeedbackDialog) aCListenerS80S0100000_43.l0).submit();
    }

    public static final void onClick$53(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        PkFeedbackSwitchDialog.onViewCreated$lambda$8((PkFeedbackSwitchDialog) aCListenerS80S0100000_43.l0, view);
    }

    public static final void onClick$54(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        ((PkReserverSettleDialog) aCListenerS80S0100000_43.l0).inviteBattleReserveSettle();
    }

    public static final void onClick$55(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        PkReserverSettleDialog.onCreate$lambda$8$lambda$7((PkReserverSettleDialog) aCListenerS80S0100000_43.l0, view);
    }

    public static final void onClick$56(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        PkMuteCheckDialogFragment.initView$lambda$5((PkMuteCheckDialogFragment) aCListenerS80S0100000_43.l0, view);
    }

    public static final void onClick$57(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        ((PkMuteCheckDialogFragment) aCListenerS80S0100000_43.l0).dismiss();
    }

    public static final void onClick$58(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) throws JSONException {
        PkFeedbackDialog.onViewCreated$lambda$19((PkFeedbackDialog) aCListenerS80S0100000_43.l0, view);
    }

    public static final void onClick$59(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        PkMuteCheckDialogFragment.initView$lambda$7((PkMuteCheckDialogFragment) aCListenerS80S0100000_43.l0, view);
    }

    public static final void onClick$60(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        PkFeedbackDialog.onViewCreated$lambda$20((PkFeedbackDialog) aCListenerS80S0100000_43.l0, view);
    }

    public static final void onClick$61(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) throws JSONException {
        PkFeedbackDialog.onViewCreated$lambda$21((PkFeedbackDialog) aCListenerS80S0100000_43.l0, view);
    }

    public static final void onClick$63(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        MultiAnchorTeamPkUserInviteDialog.initViews$lambda$13((MultiAnchorTeamPkUserInviteDialog) aCListenerS80S0100000_43.l0, view);
    }

    public static final void onClick$64(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        ((MultiAnchorPersonalPkLaunchDialogV2) aCListenerS80S0100000_43.l0).dismiss();
    }

    public static final void onClick$65(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        MultiAnchorTeamPkUserInviteDialog.initViews$lambda$15((MultiAnchorTeamPkUserInviteDialog) aCListenerS80S0100000_43.l0, view);
    }

    public static final void onClick$66(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        MultiAnchorPersonalPkLaunchDialogV2.onViewCreated$lambda$5((MultiAnchorPersonalPkLaunchDialogV2) aCListenerS80S0100000_43.l0, view);
    }

    public static final void onClick$67(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        ((MultiAnchorTeamPkMatchingDialog) aCListenerS80S0100000_43.l0).dismiss();
    }

    public static final void onClick$68(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        ((MultiAnchorRandomLinkMatchingDialog) aCListenerS80S0100000_43.l0).dismiss();
    }

    public static final void onClick$69(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        MultiAnchorTeamPkMatchingDialog.initView$lambda$8((MultiAnchorTeamPkMatchingDialog) aCListenerS80S0100000_43.l0, view);
    }

    public static final void onClick$70(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        MultiAnchorRecordLinkSimpleDialog.onViewCreated$lambda$2((MultiAnchorRecordLinkSimpleDialog) aCListenerS80S0100000_43.l0, view);
    }

    public static final void onClick$71(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        MultiAnchorRecordLinkSimpleDialog.onViewCreated$lambda$3((MultiAnchorRecordLinkSimpleDialog) aCListenerS80S0100000_43.l0, view);
    }

    public static final void onClick$72(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        ((MultiAnchorRecordLinkSimpleDialog) aCListenerS80S0100000_43.l0).dismiss();
    }

    public static final void onClick$73(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        ((MultiAnchorTeamPkLaunchDialogV2) aCListenerS80S0100000_43.l0).dismiss();
    }

    public static final void onClick$74(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        MultiAnchorTeamPkLaunchDialogV2.onViewCreated$lambda$6((MultiAnchorTeamPkLaunchDialogV2) aCListenerS80S0100000_43.l0, view);
    }

    public static final void onClick$79(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        AnchorReplyReserveDialog.onCreate$lambda$1((AnchorReplyReserveDialog) aCListenerS80S0100000_43.l0, view);
    }

    public static final void onClick$81(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        AnchorReplyReserveDialog.onCreate$lambda$2((AnchorReplyReserveDialog) aCListenerS80S0100000_43.l0, view);
    }

    public static final void onClick$82(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        AnchorReplyReserveDialog.onCreate$lambda$3((AnchorReplyReserveDialog) aCListenerS80S0100000_43.l0, view);
    }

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
            case 105:
                onClick$105(this, view);
                break;
            case 106:
                onClick$106(this, view);
                break;
            case 107:
                onClick$107(this, view);
                break;
            case 108:
                onClick$108(this, view);
                break;
            case 109:
                onClick$109(this, view);
                break;
            case 110:
                onClick$110(this, view);
                break;
            case 111:
                onClick$111(this, view);
                break;
            case 112:
                onClick$112(this, view);
                break;
            case 113:
                onClick$113(this, view);
                break;
            case 114:
                onClick$114(this, view);
                break;
            case 115:
                onClick$115(this, view);
                break;
            case 116:
                onClick$116(this, view);
                break;
            case 117:
                onClick$117(this, view);
                break;
            case 118:
                onClick$118(this, view);
                break;
            case 119:
                onClick$119(this, view);
                break;
            case 120:
                onClick$120(this, view);
                break;
            case BuildConfig.VERSION_CODE /* 121 */:
                onClick$121(this, view);
                break;
            case 122:
                onClick$122(this, view);
                break;
            case 123:
                onClick$123(this, view);
                break;
            case 124:
                onClick$124(this, view);
                break;
            case 125:
                onClick$125(this, view);
                break;
            case 126:
                onClick$126(this, view);
                break;
            case NitaOptAB.OPEN_ALL /* 127 */:
                onClick$127(this, view);
                break;
            case 128:
                onClick$128(this, view);
                break;
            case 129:
                onClick$129(this, view);
                break;
            case 130:
                onClick$130(this, view);
                break;
            case 131:
                onClick$131(this, view);
                break;
            case 132:
                onClick$132(this, view);
                break;
            case 133:
                onClick$133(this, view);
                break;
            case 134:
                onClick$134(this, view);
                break;
            case 135:
                onClick$135(this, view);
                break;
            case 136:
                onClick$136(this, view);
                break;
            case 137:
                onClick$137(this, view);
                break;
            case 138:
                onClick$138(this, view);
                break;
            case 139:
                onClick$139(this, view);
                break;
            case 140:
                onClick$140(this, view);
                break;
            case 141:
                onClick$141(this, view);
                break;
            case 142:
                onClick$142(this, view);
                break;
            case 143:
                onClick$143(this, view);
                break;
            case 144:
                onClick$144(this, view);
                break;
            case 145:
                onClick$145(this, view);
                break;
            case 146:
                onClick$146(this, view);
                break;
            case MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO /* 147 */:
                onClick$147(this, view);
                break;
            case 148:
                onClick$148(this, view);
                break;
            case 149:
                onClick$149(this, view);
                break;
            case 150:
                onClick$150(this, view);
                break;
            case 151:
                onClick$151(this, view);
                break;
            case 152:
                onClick$152(this, view);
                break;
            case 153:
                onClick$153(this, view);
                break;
            case 154:
                onClick$154(this, view);
                break;
            case 155:
                onClick$155(this, view);
                break;
            case 156:
                onClick$156(this, view);
                break;
            case 157:
                onClick$157(this, view);
                break;
            case 158:
                onClick$158(this, view);
                break;
            case 159:
                onClick$159(this, view);
                break;
            case BalanceExecutionNormalLow.ID /* 160 */:
                onClick$160(this, view);
                break;
        }
    }

    public static final void onClick$101(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        ((FastPayView) aCListenerS80S0100000_43.l0).LIZ();
    }

    public static final void onClick$102(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        ((FastPayView) aCListenerS80S0100000_43.l0).LIZ();
    }

    public static final void onClick$149(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        ((Function0) aCListenerS80S0100000_43.l0).invoke();
    }

    public static final void onClick$87(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        ((C179A) aCListenerS80S0100000_43.l0).uh();
    }

    public static final void onClick$98(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        ((BannedTipsDialog) aCListenerS80S0100000_43.l0).dismiss();
    }

    public ACListenerS80S0100000_43(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onClick$103(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        ((AnonymousClass1777) aCListenerS80S0100000_43.l0).c.le();
    }

    public static final void onClick$114(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        ((RechargePanelWidgetComposite) aCListenerS80S0100000_43.l0).a.j.onNext(Unit.INSTANCE);
    }

    public static final void onClick$116(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        ((C21164317lG) aCListenerS80S0100000_43.l0).wh(300L, false);
    }

    public static final void onClick$117(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        ((C21164317lG) aCListenerS80S0100000_43.l0).wh(300L, true);
    }

    public static final void onClick$118(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        C21164317lG c21164317lG = (C21164317lG) aCListenerS80S0100000_43.l0;
        c21164317lG.uh();
        c21164317lG.wh(300L, true);
    }

    public static final void onClick$119(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        C21164317lG c21164317lG = (C21164317lG) aCListenerS80S0100000_43.l0;
        c21164317lG.vh();
        c21164317lG.wh(300L, true);
    }

    public static final void onClick$120(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        ((C21164317lG) aCListenerS80S0100000_43.l0).a.j.onNext(Unit.INSTANCE);
    }

    public static final void onClick$121(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        ((RechargePanelWidgetComposite) aCListenerS80S0100000_43.l0).a.k.onNext(Unit.INSTANCE);
    }

    public static final void onClick$122(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        ((C21164317lG) aCListenerS80S0100000_43.l0).a.j.onNext(Unit.INSTANCE);
    }

    public static final void onClick$123(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        ((C21164317lG) aCListenerS80S0100000_43.l0).wh(300L, true);
    }

    public static final void onClick$124(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        ((C21164317lG) aCListenerS80S0100000_43.l0).th(true);
    }

    public static final void onClick$125(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        ((C21164317lG) aCListenerS80S0100000_43.l0).th(false);
    }

    public static final void onClick$146(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        Function0<Unit> function0 = ((C20905616kd) aCListenerS80S0100000_43.l0).LIZIZ;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public static final void onClick$147(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        Function0<Unit> function0 = ((C20905616kd) aCListenerS80S0100000_43.l0).LIZJ;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public static final void onClick$148(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        ((C175G) aCListenerS80S0100000_43.l0).setSelected(!r1.isSelected());
    }

    public static final void onClick$24(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        InterfaceC210136174x interfaceC210136174x = ((AnchorInteractContainerFragment) aCListenerS80S0100000_43.l0).c;
        if (interfaceC210136174x != null) {
            interfaceC210136174x.dismiss();
        }
    }

    public static final void onClick$26(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        ((C210169176e) aCListenerS80S0100000_43.l0).c.popTopFragment();
    }

    public static final void onClick$28(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        C210120174h c210120174h = (C210120174h) aCListenerS80S0100000_43.l0;
        c210120174h.GV(2L);
        c210120174h.FV("reject");
    }

    public static final void onClick$36(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        ViewOnClickListenerC210129174q viewOnClickListenerC210129174q = (ViewOnClickListenerC210129174q) aCListenerS80S0100000_43.l0;
        viewOnClickListenerC210129174q.c.popTopFragment();
        viewOnClickListenerC210129174q.HV(3);
    }

    public static final void onClick$45(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        ViewOnClickListenerC210129174q viewOnClickListenerC210129174q = (ViewOnClickListenerC210129174q) aCListenerS80S0100000_43.l0;
        viewOnClickListenerC210129174q.c.popTopFragment();
        viewOnClickListenerC210129174q.HV(3);
    }

    public static final void onClick$62(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        ((C179B) aCListenerS80S0100000_43.l0).b.LJ();
    }

    public static final void onClick$78(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        ((C176D) aCListenerS80S0100000_43.l0).c.popTopFragment();
    }

    public static final void onClick$80(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        ((C210218178b) aCListenerS80S0100000_43.l0).c.popTopFragment();
    }

    public static final void onClick$88(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        ((C210217178a) aCListenerS80S0100000_43.l0).c.popTopFragment();
    }

    public static final void onClick$91(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        ((C178Y) aCListenerS80S0100000_43.l0).c.popTopFragment();
    }

    public static final void onClick$94(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        UtilityKotlinExtentionsKt.LJIJI(((C178Y) aCListenerS80S0100000_43.l0)._$_findCachedViewById(R.id.pid));
    }

    public static final void onClick$95(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        UtilityKotlinExtentionsKt.LJIJI(((C210217178a) aCListenerS80S0100000_43.l0)._$_findCachedViewById(R.id.pid));
    }

    public static final void onClick$10(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS80S0100000_43, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS80S0100000_43.class.getName());
            LIZ$2(aCListenerS80S0100000_43, view);
        }
    }

    public static final void onClick$105(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        Function3<? super IRoom, ? super IBaseUser, ? super String, Unit> function3;
        C210225178i c210225178i = (C210225178i) aCListenerS80S0100000_43.l0;
        C210228178l c210228178l = c210225178i.a;
        if (c210228178l != null && (function3 = c210228178l.LJIIIIZZ) != null) {
            IRoom iRoom = c210228178l.LIZIZ;
            IBaseUser iBaseUser = c210228178l.LIZ;
            String str = c210228178l.LJI;
            if (str == null) {
                str = "";
            }
            function3.invoke(iRoom, iBaseUser, str);
        }
        c210225178i.h2(1);
    }

    public static final void onClick$12(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        Function1 function1 = (Function1) aCListenerS80S0100000_43.l0;
        if (C21075717Su.LIZ(new MutablePropertyReference0Impl() { // from class: com.bytedance.android.live.revenue.common.TimeUtilsKt$debounceClicks$1
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return C21075717Su.LIZ;
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                C21075717Su.LIZ = (C21075617St) obj;
            }
        }, C21075717Su.LIZIZ)) {
            Intrinsics.checkNotNull(view);
            function1.invoke(view);
        }
    }

    public static final void onClick$13(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        IReserveRecord iReserveRecord;
        Function2<? super IReserveRecord, ? super Function1<? super Integer, Unit>, Unit> function2;
        C210225178i c210225178i = (C210225178i) aCListenerS80S0100000_43.l0;
        C210228178l c210228178l = c210225178i.a;
        if (c210228178l != null && (iReserveRecord = c210228178l.LJIIJ) != null && (function2 = c210228178l.LJIIIZ) != null) {
            function2.invoke(iReserveRecord, new PkReserveViewHolder$onBindViewHolder$3$1$1$1(c210225178i));
        }
        c210225178i.h2(0);
    }

    public static final void onClick$14(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS80S0100000_43, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS80S0100000_43.class.getName());
            LIZ$3(aCListenerS80S0100000_43, view);
        }
    }

    public static final void onClick$145(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        ((CompoundButton) ((C210032170x) aCListenerS80S0100000_43.l0).LIZ(R.id.qp7)).setChecked(!((CompoundButton) r2.LIZ(R.id.qp7)).isChecked());
    }

    public static final void onClick$15(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS80S0100000_43, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS80S0100000_43.class.getName());
            LIZ$4(aCListenerS80S0100000_43, view);
        }
    }

    public static final void onClick$156(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        C210144175f c210144175f = (C210144175f) aCListenerS80S0100000_43.l0;
        InterfaceC210147175i interfaceC210147175i = c210144175f.LIZLLL;
        if (interfaceC210147175i != null) {
            long j = c210144175f.LIZ;
            String str = c210144175f.LIZIZ;
            if (str == null) {
                str = "";
            }
            interfaceC210147175i.onSelect(new C20299114Oc(j, str));
        }
    }

    public static final void onClick$16(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS80S0100000_43, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS80S0100000_43.class.getName());
            LIZ$5(aCListenerS80S0100000_43, view);
        }
    }

    public static final void onClick$17(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS80S0100000_43, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS80S0100000_43.class.getName());
            LIZ$6(aCListenerS80S0100000_43, view);
        }
    }

    public static final void onClick$18(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS80S0100000_43, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS80S0100000_43.class.getName());
            LIZ$7(aCListenerS80S0100000_43, view);
        }
    }

    public static final void onClick$19(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$8(aCListenerS80S0100000_43, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS80S0100000_43.class.getName());
            LIZ$8(aCListenerS80S0100000_43, view);
        }
    }

    public static final void onClick$8(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS80S0100000_43, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS80S0100000_43.class.getName());
            LIZ$0(aCListenerS80S0100000_43, view);
        }
    }

    public static final void onClick$9(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS80S0100000_43, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS80S0100000_43.class.getName());
            LIZ$1(aCListenerS80S0100000_43, view);
        }
    }

    public static final void onClick$90(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        C179A c179a = (C179A) aCListenerS80S0100000_43.l0;
        c179a.Jg();
        c179a.a.LJII();
        EditText editText = c179a.i;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSearchEt");
            editText = null;
        }
        editText.setText((CharSequence) null);
    }

    public static final void onClick$93(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        C179A c179a = (C179A) aCListenerS80S0100000_43.l0;
        InterfaceC210136174x interfaceC210136174x = c179a.b;
        if (interfaceC210136174x != null && interfaceC210136174x.getFragmentStackCount() == 1) {
            InterfaceC210136174x interfaceC210136174x2 = c179a.b;
            if (interfaceC210136174x2 != null) {
                interfaceC210136174x2.dismiss();
                return;
            }
            return;
        }
        InterfaceC210136174x interfaceC210136174x3 = c179a.b;
        if (interfaceC210136174x3 == null) {
            return;
        }
        interfaceC210136174x3.popTopFragment();
    }

    public static final void onClick$96(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        InteractPkRecordFragmentNew interactPkRecordFragmentNew = (InteractPkRecordFragmentNew) aCListenerS80S0100000_43.l0;
        if (interactPkRecordFragmentNew.l) {
            interactPkRecordFragmentNew.c.dismiss();
        } else {
            interactPkRecordFragmentNew.c.popTopFragment();
        }
    }

    public static final void onClick$100(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        int i;
        BalanceExchangeView balanceExchangeView = (BalanceExchangeView) aCListenerS80S0100000_43.l0;
        boolean zLIZ = C21158317kI.LIZ();
        ImageView imageView = balanceExchangeView.c;
        if (imageView != null) {
            if (zLIZ) {
                i = R.drawable.__res_0x7f08709b;
            } else {
                i = R.drawable.__res_0x7f08709a;
            }
            imageView.setImageResource(i);
        }
        boolean z = !zLIZ;
        C21158317kI.LIZ.setValue(Boolean.valueOf(z));
        InterfaceC21191117pa interfaceC21191117pa = balanceExchangeView.f;
        if (interfaceC21191117pa != null) {
            interfaceC21191117pa.LIZ(z);
        }
    }

    public static final void onClick$126(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        ToggleButton toggleButton;
        RechargeBottomWidget rechargeBottomWidget = (RechargeBottomWidget) aCListenerS80S0100000_43.l0;
        boolean z = true;
        if (!rechargeBottomWidget.a.A.c.booleanValue() && (toggleButton = rechargeBottomWidget.r) != null && toggleButton.isChecked()) {
            C21155417jp.LJIIJJI(0L, "livesdk_recharge_homepage_check_safe_agreement_click", false);
        }
        PropertyOwner<Boolean> propertyOwner = rechargeBottomWidget.a.A;
        ToggleButton toggleButton2 = rechargeBottomWidget.r;
        if (toggleButton2 == null || !toggleButton2.isChecked()) {
            z = false;
        }
        propertyOwner.LIZJ(Boolean.valueOf(z));
    }

    public static final void onClick$30(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        C210120174h c210120174h = (C210120174h) aCListenerS80S0100000_43.l0;
        IRoom iRoomLIZ = C20986716xi.LIZ();
        if (iRoomLIZ != null) {
            InterfaceC210136174x mDialog = c210120174h.c;
            Intrinsics.checkNotNullExpressionValue(mDialog, "mDialog");
            ViewOnClickListenerC210129174q viewOnClickListenerC210129174qLIZ = C210128174p.LIZ(mDialog, iRoomLIZ, c210120174h, null);
            viewOnClickListenerC210129174qLIZ.EV(c210120174h.g);
            c210120174h.c.goToFragment(viewOnClickListenerC210129174qLIZ);
        }
        AnonymousClass1768.LJJIIZ();
    }

    public static final void onClick$6(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        C17K4 c17k4 = (C17K4) aCListenerS80S0100000_43.l0;
        c17k4.getClass();
        Room currentRoom = ((ILiveRoomService) ServiceManager.getService(IRoomService.class)).getCurrentRoom();
        if (currentRoom != null && c17k4.getContext() != null && c17k4.f4422t == 3) {
            C0BAT view2 = c17k4.c;
            Intrinsics.checkNotNullParameter(view2, "view");
            ScreenLiveAnchorLinkSettingFragment screenLiveAnchorLinkSettingFragment = new ScreenLiveAnchorLinkSettingFragment();
            screenLiveAnchorLinkSettingFragment.f = currentRoom;
            screenLiveAnchorLinkSettingFragment.c = view2;
            c17k4.c.goToFragment(screenLiveAnchorLinkSettingFragment);
        }
    }

    public static final void onClick$83(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        C210117174e c210117174e = (C210117174e) aCListenerS80S0100000_43.l0;
        if (c210117174e.j != null) {
            InterfaceC210136174x mDialog = c210117174e.c;
            Intrinsics.checkNotNullExpressionValue(mDialog, "mDialog");
            ViewOnClickListenerC210129174q viewOnClickListenerC210129174qLIZ = C210128174p.LIZ(mDialog, c210117174e.j, c210117174e, null);
            c210117174e.l = viewOnClickListenerC210129174qLIZ;
            viewOnClickListenerC210129174qLIZ.EV(c210117174e.h);
            c210117174e.c.goToFragment(viewOnClickListenerC210129174qLIZ);
        }
        AnonymousClass1768.LJJIIZ();
    }

    public static final void onClick$85(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        String str;
        long fromRoomId;
        C210117174e c210117174e = (C210117174e) aCListenerS80S0100000_43.l0;
        c210117174e.GV("reject");
        AbstractC210098173l abstractC210098173l = (AbstractC210098173l) c210117174e.e;
        if (abstractC210098173l != null) {
            long jLIZIZ = C20986716xi.LIZIZ();
            IBattleMatchInviteMessage iBattleMatchInviteMessage = c210117174e.h;
            if (iBattleMatchInviteMessage != null) {
                str = iBattleMatchInviteMessage.get_fromUid();
            } else {
                str = null;
            }
            IBattleMatchInviteMessage iBattleMatchInviteMessage2 = c210117174e.h;
            if (iBattleMatchInviteMessage2 != null) {
                fromRoomId = iBattleMatchInviteMessage2.getFromRoomId();
            } else {
                fromRoomId = 0;
            }
            abstractC210098173l.LJ(0L, jLIZIZ, fromRoomId, str, "", "");
        }
    }

    public static final void onClick$97(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        IRoom iRoom;
        IBaseUser owner;
        GiftAnchorTicketWidget giftAnchorTicketWidget = (GiftAnchorTicketWidget) aCListenerS80S0100000_43.l0;
        IRoom iRoom2 = giftAnchorTicketWidget.b;
        if (iRoom2 != null && iRoom2.getOwner() != null && (iRoom = giftAnchorTicketWidget.b) != null && (owner = iRoom.getOwner()) != null) {
            InterfaceC20938116ps interfaceC20938116ps = (InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class);
            Context context = giftAnchorTicketWidget.context;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            interfaceC20938116ps.showLynxGuestContributionRankList(context, owner, iRoom, new HashMap());
        }
    }

    public static void LIZ$7(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        String simpleName;
        aCListenerS80S0100000_43.getClass();
        InterfaceC21044417Gt.X3.getClass();
        InterfaceC21044417Gt interfaceC21044417GtLIZ = C21044317Gs.LIZ();
        if (interfaceC21044417GtLIZ != null) {
            interfaceC21044417GtLIZ.O8(((MediaMultiLinkAnchorMicDialog) aCListenerS80S0100000_43.l0).getUid(), LinkerKickOutContent.KickOutSource.FromOrganizer);
        }
        ((MediaMultiLinkAnchorMicDialog) aCListenerS80S0100000_43.l0).dismiss();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS80S0100000_43.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.med2.di.MediaMultiLinkAnchorMicDialog$onCreate$5", "com_bytedance_android_livesdk_interactivity_medialink_dialog_MediaMultiLinkAnchorMicDialog$onCreate$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static final void onClick$11(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        final RechargeBottomWidget rechargeBottomWidget = (RechargeBottomWidget) aCListenerS80S0100000_43.l0;
        if (C21075717Su.LIZ(new MutablePropertyReference0Impl(rechargeBottomWidget) { // from class: com.bytedance.android.live.recharge.widget.RechargeBottomWidget$onInit$1$1
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((RechargeBottomWidget) this.receiver).o;
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((RechargeBottomWidget) this.receiver).o = (C21075617St) obj;
            }
        }, new C21075617St(500L))) {
            RechargePanelScope value = rechargeBottomWidget.a.el1().getValue();
            if (value != null) {
                ScopeManager.LIZ.getClass();
                C21179117ne c21179117ne = (C21179117ne) ScopeManager.LJFF(value, C21179117ne.class);
                if (c21179117ne != null) {
                    c21179117ne.f = System.currentTimeMillis();
                }
            }
            C21143417ht value2 = rechargeBottomWidget.a.gl1().getValue();
            if (value2 != null) {
                value2.LIZJ(C21143817hx.LJII);
            }
            rechargeBottomWidget.vh();
        }
    }

    public static final void onClick$115(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        ViewOnClickListenerC21148017id viewOnClickListenerC21148017id = (ViewOnClickListenerC21148017id) aCListenerS80S0100000_43.l0;
        viewOnClickListenerC21148017id.getClass();
        String strLIZIZ = ((C21147017iT) C21146617iP.LJJIIZI.getValue(null, C21146617iP.LIZ[29])).LIZIZ();
        if (strLIZIZ.length() > 0) {
            boolean zLIZ = C17Q7.LIZ();
            Context context = viewOnClickListenerC21148017id.context;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            Uri uri = Uri.parse(strLIZIZ);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            C17MJ c17mjLIZ = C21166017lX.LIZ(context, uri);
            if (c17mjLIZ != null) {
                ((C21142817hn) c17mjLIZ).Z41(new AObjectS44S0110000_43(viewOnClickListenerC21148017id, zLIZ, 4));
            }
        }
    }

    public static final void onClick$127(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        C175E c175e;
        C175C c175c = (C175C) aCListenerS80S0100000_43.l0;
        HSImageView hSImageView = c175c.h;
        TextView textView = null;
        if (hSImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imageChangeTeam");
            hSImageView = null;
        }
        if (!hSImageView.isSelected()) {
            TextView textView2 = c175c.i;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvChangeTeam");
                textView2 = null;
            }
            if (!textView2.isSelected() && (c175e = c175c.j) != null) {
                HSImageView hSImageView2 = c175c.h;
                if (hSImageView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("imageChangeTeam");
                    hSImageView2 = null;
                }
                hSImageView2.setSelected(true);
                TextView textView3 = c175c.i;
                if (textView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvChangeTeam");
                } else {
                    textView = textView3;
                }
                textView.setSelected(true);
                c175e.requestChangeMultiTeam();
            }
        }
    }

    public static final void onClick$139(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        NextLiveData<C21041517Fq> nextLiveDataCm0;
        C210033170y c210033170y = (C210033170y) aCListenerS80S0100000_43.l0;
        C20982316x0 c20982316x0LJI = C20901916k2.LJI();
        if (c20982316x0LJI != null) {
            c20982316x0LJI.LIZIZ(AutoMatchSource.Manual);
        }
        c210033170y.c.getClass();
        C20935716pU.LIZJ("end");
        c210033170y.c.getClass();
        C20935716pU.LIZ("pk_room");
        if (C20901916k2.LJJJ() != null) {
            C173U.LJFF();
        }
        C21041517Fq c21041517FqLIZ = C21041417Fp.LIZ(1, Boolean.FALSE, false, false, false, false, 0, false, false, null, 2044);
        InterfaceC20896516jA interfaceC20896516jALIZ = C20868716eg.LIZ();
        if (interfaceC20896516jALIZ != null && (nextLiveDataCm0 = interfaceC20896516jALIZ.cm0()) != null) {
            nextLiveDataCm0.setValue(c21041517FqLIZ);
        }
        InterfaceC20888916hw interfaceC20888916hwLIZ = C20868816eh.LIZ();
        if (interfaceC20888916hwLIZ != null) {
            interfaceC20888916hwLIZ.Lo(c21041517FqLIZ);
        }
        IPKLinkBizDataService iPKLinkBizDataServiceLJJJI = C20901916k2.LJJJI();
        if (iPKLinkBizDataServiceLJJJI != null) {
            iPKLinkBizDataServiceLJJJI.sS(false);
        }
    }

    public static final void onClick$140(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        NextLiveData<C21041517Fq> nextLiveDataCm0;
        C210032170x c210032170x = (C210032170x) aCListenerS80S0100000_43.l0;
        C21041517Fq c21041517FqLIZ = C21041417Fp.LIZ(1, Boolean.FALSE, false, false, false, false, 0, false, false, null, 2044);
        InterfaceC20896516jA interfaceC20896516jALIZ = C20868716eg.LIZ();
        if (interfaceC20896516jALIZ != null && (nextLiveDataCm0 = interfaceC20896516jALIZ.cm0()) != null) {
            nextLiveDataCm0.setValue(c21041517FqLIZ);
        }
        InterfaceC20888916hw interfaceC20888916hwLIZ = C20868816eh.LIZ();
        if (interfaceC20888916hwLIZ != null) {
            interfaceC20888916hwLIZ.Lo(c21041517FqLIZ);
        }
        C20901916k2.LJIIIZ();
        C20935716pU.LIZJ("end");
        C20935716pU.LIZ("pk_room");
        if (((CompoundButton) c210032170x.LIZ(R.id.qp7)).isChecked()) {
            AnonymousClass1768.LJJLIIJ.setValue(null, AnonymousClass1768.LIZ[66], 1);
        }
        IPKLinkBizDataService iPKLinkBizDataServiceLJJJI = C20901916k2.LJJJI();
        if (iPKLinkBizDataServiceLJJJI != null) {
            iPKLinkBizDataServiceLJJJI.sS(false);
        }
    }

    public static final void onClick$143(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        NextLiveData<C21041517Fq> nextLiveDataCm0;
        C20982316x0 c20982316x0LJI = C20901916k2.LJI();
        if (c20982316x0LJI != null) {
            c20982316x0LJI.LIZIZ(AutoMatchSource.Manual);
        }
        IPKLinkBizDataService iPKLinkBizDataServiceLJJJI = C20901916k2.LJJJI();
        if (iPKLinkBizDataServiceLJJJI != null) {
            iPKLinkBizDataServiceLJJJI.sS(false);
        }
        if (C20901916k2.LJJJ() != null) {
            C173U.LJFF();
        }
        C21041517Fq c21041517FqLIZ = C21041417Fp.LIZ(1, Boolean.FALSE, false, false, false, false, 0, false, false, null, 2044);
        InterfaceC20896516jA interfaceC20896516jALIZ = C20868716eg.LIZ();
        if (interfaceC20896516jALIZ != null && (nextLiveDataCm0 = interfaceC20896516jALIZ.cm0()) != null) {
            nextLiveDataCm0.setValue(c21041517FqLIZ);
        }
        InterfaceC20888916hw interfaceC20888916hwLIZ = C20868816eh.LIZ();
        if (interfaceC20888916hwLIZ != null) {
            interfaceC20888916hwLIZ.Lo(c21041517FqLIZ);
        }
        C20901916k2.LJIIIZ();
        C20935716pU.LIZJ("end");
        C20935716pU.LIZ("pk_room");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onClick$150(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        Context context;
        C17O7 c17o7 = (C17O7) aCListenerS80S0100000_43.l0;
        if (!C21161517ko.LIZIZ()) {
            C21198317qk.LIZ(R.string.__res_0x7f119a6f, 0);
            C17O3.LIZ("gift_entrance", false);
        } else {
            c17o7.getClass();
            String string = new C07Y1((String) C21146617iP.LJFF.getValue(null, C21146617iP.LIZ[4])).toString();
            if (!TextUtils.isEmpty(string) && (context = c17o7.LJFF) != null) {
                ((InterfaceC824070WEg) C1486800ogV.LIZ(InterfaceC824070WEg.class)).S(context, string);
            }
            C17O3.LIZ("gift_entrance", true);
        }
        Preference preference = C17GO.LIZIZ;
        KProperty<?>[] kPropertyArr = C17GO.LIZ;
        if (!((Boolean) preference.getValue(null, kPropertyArr[0])).booleanValue()) {
            preference.setValue(null, kPropertyArr[0], Boolean.TRUE);
            ((InterfaceC1640520sgR) C658270Pl8.LIZ(InterfaceC1640520sgR.class)).zt0().LIZJ(RevToolbarButton.Gift, new C1933807b3(false, false));
        }
    }

    public static final void onClick$21(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        C176N c176n = (C176N) aCListenerS80S0100000_43.l0;
        InterfaceC210136174x interfaceC210136174x = c176n.c;
        DataCenter dataCenter = c176n.u;
        TextView textView = c176n.p;
        Intrinsics.checkNotNull(textView);
        interfaceC210136174x.goToFragment(AnonymousClass1763.LIZ(interfaceC210136174x, dataCenter, textView.getText().toString(), c176n.f4372t, false, new AnonymousClass1786(SearchSourceFlag.MAIN_LINK, "link_banner")));
        HashMap map = new HashMap();
        map.put("source", "link_banner");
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
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_connection_tab_search_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0023, code lost:
    
        if (r1 == 1) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onClick$22(Y.ACListenerS80S0100000_43 r6, android.view.View r7) {
        /*
            java.lang.Object r3 = r6.l0
            com.bytedance.android.live.revlink.impl.multianchor.dialog.fragment.AnchorInteractContainerFragment r3 = (com.bytedance.android.live.revlink.impl.multianchor.dialog.fragment.AnchorInteractContainerFragment) r3
            X.174x r0 = r3.c
            if (r0 == 0) goto L48
            boolean r0 = r3.JV()
            java.lang.String r4 = ""
            r2 = 1
            if (r0 != 0) goto L25
            r0 = 2131405037(0x7f0aa8ed, float:1.8431058E38)
            android.view.View r0 = r3._$_findCachedViewById(r0)
            androidx.viewpager.widget.ViewPager r0 = (androidx.viewpager.widget.ViewPager) r0
            r5 = 0
            if (r0 == 0) goto L49
            int r1 = r0.getCurrentItem()
            kotlin.reflect.KProperty<java.lang.Object>[] r0 = X.C17AO.LIZ
            if (r1 != r2) goto L49
        L25:
            X.176P r0 = r3.p
            if (r0 == 0) goto L2f
            X.176O r0 = r0.vV()
            java.lang.String r4 = r0.k
        L2f:
            com.bytedance.android.live.revlink.impl.multianchor.dialog.fragment.AnchorInteractContainerFragment.IV(r2)
            X.174x r2 = r3.c
            com.bytedance.ies.sdk.widgets.DataCenter r3 = r3.o
            r5 = 0
            X.1786 r7 = new X.1786
            com.bytedance.android.live.revlink.impl.pk.utils.SearchSourceFlag r1 = com.bytedance.android.live.revlink.impl.pk.utils.SearchSourceFlag.UNDEFINE
            java.lang.String r0 = "pk_banner"
            r7.<init>(r1, r0)
            r6 = r5
            X.1761 r0 = X.AnonymousClass1763.LIZ(r2, r3, r4, r5, r6, r7)
            r2.goToFragment(r0)
        L48:
            return
        L49:
            X.176N r0 = r3.r
            if (r0 == 0) goto L52
            java.lang.String r0 = r0.o
            if (r0 == 0) goto L52
            r4 = r0
        L52:
            com.bytedance.android.live.revlink.impl.multianchor.dialog.fragment.AnchorInteractContainerFragment.IV(r5)
            X.174x r2 = r3.c
            com.bytedance.ies.sdk.widgets.DataCenter r3 = r3.o
            X.1786 r7 = new X.1786
            com.bytedance.android.live.revlink.impl.pk.utils.SearchSourceFlag r1 = com.bytedance.android.live.revlink.impl.pk.utils.SearchSourceFlag.MAIN_LINK
            java.lang.String r0 = "link_banner"
            r7.<init>(r1, r0)
            r6 = r5
            X.1761 r0 = X.AnonymousClass1763.LIZ(r2, r3, r4, r5, r6, r7)
            r2.goToFragment(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS80S0100000_43.onClick$22(Y.ACListenerS80S0100000_43, android.view.View):void");
    }

    public static final void onClick$27(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        C210169176e c210169176e = (C210169176e) aCListenerS80S0100000_43.l0;
        boolean z = true;
        if (((ViewPager) c210169176e._$_findCachedViewById(R.id.vpu)).getCurrentItem() != 1) {
            z = false;
        }
        if (z) {
            C210217178a c210217178a = c210169176e.h;
            if (c210217178a != null) {
                if (!c210217178a._$_findCachedViewById(R.id.pid).isShown()) {
                    UtilityKotlinExtentionsKt.LJIL(c210217178a._$_findCachedViewById(R.id.pid));
                    return;
                } else {
                    UtilityKotlinExtentionsKt.LJIJI(c210217178a._$_findCachedViewById(R.id.pid));
                    return;
                }
            }
            return;
        }
        C178Y c178y = c210169176e.j;
        if (c178y == null) {
            return;
        }
        if (!c178y._$_findCachedViewById(R.id.pid).isShown()) {
            UtilityKotlinExtentionsKt.LJIL(c178y._$_findCachedViewById(R.id.pid));
        } else {
            UtilityKotlinExtentionsKt.LJIJI(c178y._$_findCachedViewById(R.id.pid));
        }
    }

    public static final void onClick$7(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        C17K4 c17k4 = (C17K4) aCListenerS80S0100000_43.l0;
        c17k4.getClass();
        HashMap map = new HashMap();
        map.put("source", "game");
        InterfaceC1456630ntq.f2.getClass();
        map.put("anchor_connect_status", String.valueOf(C1456640ntr.LIZ().getLinkUserCenter().LLILZ()));
        map.put("channel_id", "");
        C2359291HGy.LIZLLL().sendLog("livesdk_connection_tab_search_click", map, Room.class, C274780Aj3.class);
        C0BAT view2 = c17k4.c;
        DataCenter dataCenter = c17k4.q;
        Intrinsics.checkNotNullParameter(view2, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        ScreenLiveSearchPkFragment screenLiveSearchPkFragment = new ScreenLiveSearchPkFragment(dataCenter);
        screenLiveSearchPkFragment.e = new C17K7(screenLiveSearchPkFragment);
        screenLiveSearchPkFragment.c = view2;
        view2.goToFragment(screenLiveSearchPkFragment);
    }

    public static final void onClick$99(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        String str;
        BalanceExchangeView balanceExchangeView = (BalanceExchangeView) aCListenerS80S0100000_43.l0;
        HashMap map = new HashMap();
        String str2 = balanceExchangeView.g;
        if (str2 != null) {
            map.put("request_page", str2);
        }
        String str3 = balanceExchangeView.h;
        if (str3 != null) {
            map.put("charge_reason", str3);
        }
        C1148780ftJ.LIZLLL("livesdk_deduction_explanation_popup_show", map, IRoom.class, C274780Aj3.class);
        if (C20470314wc.LIZ()) {
            str = (String) C21146617iP.LJIJI.getValue(null, C21146617iP.LIZ[17]);
        } else {
            str = (String) C21146617iP.LJIJ.getValue(null, C21146617iP.LIZ[16]);
        }
        InterfaceC824070WEg interfaceC824070WEg = (InterfaceC824070WEg) C1486800ogV.LIZ(InterfaceC824070WEg.class);
        Context context = balanceExchangeView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        interfaceC824070WEg.S(context, str);
    }

    public static void LIZ$0(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        AnnouncementDataSource announcementDataSource;
        C09B5<AnnouncementInfo> c09b5;
        AnnouncementInfo value;
        AnnouncementDataSource announcementDataSource2;
        C09B5<AnnouncementInfo> c09b52;
        AbstractC212786188v announceVM = ((AnnounceExpireDateSettingDialog) aCListenerS80S0100000_43.l0).getAnnounceVM();
        String simpleName = null;
        if (announceVM != null && (announcementDataSource = announceVM.h) != null && (c09b5 = announcementDataSource.b) != null) {
            AbstractC212786188v announceVM2 = ((AnnounceExpireDateSettingDialog) aCListenerS80S0100000_43.l0).getAnnounceVM();
            if (announceVM2 != null && (announcementDataSource2 = announceVM2.h) != null && (c09b52 = announcementDataSource2.b) != null && (value = c09b52.getValue()) != null) {
                AnnounceExpireDateSettingDialog announceExpireDateSettingDialog = (AnnounceExpireDateSettingDialog) aCListenerS80S0100000_43.l0;
                int curSelectYear = announceExpireDateSettingDialog.getCurSelectYear();
                int curSelectMonth = announceExpireDateSettingDialog.getCurSelectMonth();
                int curSelectDay = announceExpireDateSettingDialog.getCurSelectDay();
                Calendar calendar = Calendar.getInstance(TimeZone.getDefault());
                calendar.set(curSelectYear, curSelectMonth, curSelectDay, 23, 59, 59);
                value.expireTime = Long.valueOf(calendar.getTime().getTime() / 1000);
            } else {
                value = null;
            }
            c09b5.setValue(value);
        }
        ((AnnounceExpireDateSettingDialog) aCListenerS80S0100000_43.l0).dismiss();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS80S0100000_43.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.di.AnnounceExpireDateSettingDialog$afterOnViewCreated$1", "com_bytedance_android_live_broadcast_dialog_AnnounceExpireDateSettingDialog$afterOnViewCreated$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        Map map;
        int liveStartPage;
        String simpleName;
        C189C c189c;
        aCListenerS80S0100000_43.getClass();
        C212791189a config = ((AnnounceRedPackageLinkDialog) aCListenerS80S0100000_43.l0).getConfig();
        if (config == null || (map = config.LJ) == null) {
            map = new HashMap();
        }
        C212791189a config2 = ((AnnounceRedPackageLinkDialog) aCListenerS80S0100000_43.l0).getConfig();
        if (config2 != null) {
            liveStartPage = config2.LIZ;
        } else {
            liveStartPage = OpenAnnounceBaseConfig.LIZLLL.getLiveStartPage();
        }
        C189F.LJIIIZ(liveStartPage, map, true);
        C212791189a config3 = ((AnnounceRedPackageLinkDialog) aCListenerS80S0100000_43.l0).getConfig();
        if (config3 != null && (c189c = config3.LIZLLL) != null) {
            c189c.LIZ(C212809189s.LIZ);
        }
        ((AnnounceRedPackageLinkDialog) aCListenerS80S0100000_43.l0).dismiss();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS80S0100000_43.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.di.AnnounceRedPackageLinkDialog$onCreateView$2", "com_bytedance_android_live_broadcast_dialog_AnnounceRedPackageLinkDialog$onCreateView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        Map map;
        int liveStartPage;
        String simpleName;
        C189C c189c;
        aCListenerS80S0100000_43.getClass();
        C212791189a config = ((AnnounceRedPackageLinkDialog) aCListenerS80S0100000_43.l0).getConfig();
        if (config == null || (map = config.LJ) == null) {
            map = new HashMap();
        }
        C212791189a config2 = ((AnnounceRedPackageLinkDialog) aCListenerS80S0100000_43.l0).getConfig();
        if (config2 != null) {
            liveStartPage = config2.LIZ;
        } else {
            liveStartPage = OpenAnnounceBaseConfig.LIZLLL.getLiveStartPage();
        }
        C189F.LJIIIZ(liveStartPage, map, false);
        C212791189a config3 = ((AnnounceRedPackageLinkDialog) aCListenerS80S0100000_43.l0).getConfig();
        if (config3 != null && (c189c = config3.LIZLLL) != null) {
            c189c.LIZ(C212810189t.LIZ);
        }
        ((AnnounceRedPackageLinkDialog) aCListenerS80S0100000_43.l0).dismiss();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS80S0100000_43.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.di.AnnounceRedPackageLinkDialog$onCreateView$3", "com_bytedance_android_live_broadcast_dialog_AnnounceRedPackageLinkDialog$onCreateView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        String str;
        int iIntValue;
        String simpleName;
        List<Long> list;
        AnnouncementInfo announcementInfo = ((AnnouncementSettingVideoDialog) aCListenerS80S0100000_43.l0).announcementInfo;
        if (announcementInfo != null) {
            announcementInfo.selectedVideoItemIds = new ArrayList();
        }
        AnnouncementSettingVideoDialog announcementSettingVideoDialog = (AnnouncementSettingVideoDialog) aCListenerS80S0100000_43.l0;
        AnnouncementInfo announcementInfo2 = announcementSettingVideoDialog.announcementInfo;
        if (announcementInfo2 != null && (list = announcementInfo2.selectedVideoItemIds) != null) {
            list.addAll(announcementSettingVideoDialog.dialogSelectedVideoItemIds);
        }
        AnnouncementInfo announcementInfo3 = ((AnnouncementSettingVideoDialog) aCListenerS80S0100000_43.l0).announcementInfo;
        if (announcementInfo3 != null) {
            announcementInfo3.editContent = true;
        }
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        HashMap map = new HashMap();
        AnnouncementSettingVideoDialog announcementSettingVideoDialog2 = (AnnouncementSettingVideoDialog) aCListenerS80S0100000_43.l0;
        map.put("choose_video_cnt", String.valueOf(announcementSettingVideoDialog2.dialogSelectedVideoItemIds.size()));
        if (announcementSettingVideoDialog2.isPostLink) {
            str = "related_annoucement";
        } else {
            str = "create_annoucement";
        }
        map.put("enter_from", str);
        Integer num = ((AnnouncementSettingVideoDialog) aCListenerS80S0100000_43.l0).enterFromType;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        C1487900oiH.LIZ(iIntValue, map);
        iLiveLoggerLIZLLL.sendLog("livesdk_live_announce_setting_add_video_click", map, new Object[0]);
        ((AnnouncementSettingVideoDialog) aCListenerS80S0100000_43.l0).updateAnnounceInfoLinkVideos();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS80S0100000_43.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ann3.AnnouncementSettingVideoDialog$initViews$4", "com_bytedance_android_livesdk_announcement_AnnouncementSettingVideoDialog$initViews$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        Object obj;
        int itemCount;
        PropertyOwner propertyOwner;
        UgcGiftSaleDialog ugcGiftSaleDialog = (UgcGiftSaleDialog) aCListenerS80S0100000_43.l0;
        UgcGiftDialogViewModel ugcGiftDialogViewModel = ugcGiftSaleDialog.viewModel;
        String simpleName = null;
        if (ugcGiftDialogViewModel != null && (propertyOwner = ugcGiftDialogViewModel.e) != null) {
            obj = propertyOwner.c;
        } else {
            obj = null;
        }
        if (obj == PanelOperationState.Top) {
            ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11b1aa));
        } else {
            FragmentActivity activity = ugcGiftSaleDialog.getActivity();
            if (activity != null) {
                UgcGiftSaleDialog ugcGiftSaleDialog2 = (UgcGiftSaleDialog) aCListenerS80S0100000_43.l0;
                C21232817wJ c21232817wJ = UgcGiftPoolDialog.Companion;
                int sourceFrom = ugcGiftSaleDialog2.getSourceFrom();
                String clickFrom = ugcGiftSaleDialog2.getClickFrom();
                Function0<Unit> cameraAction = ugcGiftSaleDialog2.getCameraAction();
                ADListenerS723S0100000_43 aDListenerS723S0100000_43 = new ADListenerS723S0100000_43(ugcGiftSaleDialog2, 0);
                c21232817wJ.getClass();
                Intrinsics.checkNotNullParameter(clickFrom, "clickFrom");
                UgcGiftPoolDialog ugcGiftPoolDialog = new UgcGiftPoolDialog();
                ugcGiftPoolDialog.setSourceFrom(sourceFrom);
                ugcGiftPoolDialog.setClickFrom(clickFrom);
                ugcGiftPoolDialog.setCameraAction(cameraAction);
                ugcGiftPoolDialog.setDismissListener(aDListenerS723S0100000_43);
                FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                ugcGiftPoolDialog.show(supportFragmentManager, "InteractGiftPoolDialog");
            }
            C21232317wE.LIZ().LIZ();
            C1641710siM c1641710siM = C1641710siM.LIZ;
            AbstractC21232717wI<? extends RecyclerView.ViewHolder> giftAdapter = ((UgcGiftSaleDialog) aCListenerS80S0100000_43.l0).getGiftAdapter();
            if (giftAdapter != null) {
                itemCount = giftAdapter.getItemCount();
            } else {
                itemCount = 0;
            }
            int sourceFrom2 = ((UgcGiftSaleDialog) aCListenerS80S0100000_43.l0).getSourceFrom();
            String clickFrom2 = ((UgcGiftSaleDialog) aCListenerS80S0100000_43.l0).getClickFrom();
            c1641710siM.getClass();
            C1641710siM.LIZ(itemCount, sourceFrom2, clickFrom2, "add");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS80S0100000_43.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.co.pre2.v.UgcGiftSaleDialog$initView$1$12", "com_bytedance_android_livesdk_gift_platform_core_preview_view_UgcGiftSaleDialog$initView$1$12_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$5(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        aCListenerS80S0100000_43.getClass();
        view.setVisibility(8);
        View view2 = ((UgcGiftSaleDialog) aCListenerS80S0100000_43.l0).saveContainer;
        int itemCount = 0;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        View view3 = ((UgcGiftSaleDialog) aCListenerS80S0100000_43.l0).topRemindDot;
        if (view3 != null) {
            view3.setVisibility(8);
        }
        C17HX.LIZIZ.setValue(null, C17HX.LIZ[0], Boolean.FALSE);
        ((UgcGiftSaleDialog) aCListenerS80S0100000_43.l0).updatePanelState(PanelOperationState.Top);
        AbstractC21232717wI<? extends RecyclerView.ViewHolder> giftAdapter = ((UgcGiftSaleDialog) aCListenerS80S0100000_43.l0).getGiftAdapter();
        if (giftAdapter != null) {
            giftAdapter.LLLLLIL();
        }
        C1641710siM c1641710siM = C1641710siM.LIZ;
        AbstractC21232717wI<? extends RecyclerView.ViewHolder> giftAdapter2 = ((UgcGiftSaleDialog) aCListenerS80S0100000_43.l0).getGiftAdapter();
        if (giftAdapter2 != null) {
            itemCount = giftAdapter2.getItemCount();
        }
        int sourceFrom = ((UgcGiftSaleDialog) aCListenerS80S0100000_43.l0).getSourceFrom();
        String clickFrom = ((UgcGiftSaleDialog) aCListenerS80S0100000_43.l0).getClickFrom();
        c1641710siM.getClass();
        C1641710siM.LIZ(itemCount, sourceFrom, clickFrom, "top");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS80S0100000_43.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.co.pre2.v.UgcGiftSaleDialog$initView$1$13", "com_bytedance_android_livesdk_gift_platform_core_preview_view_UgcGiftSaleDialog$initView$1$13_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$6(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        aCListenerS80S0100000_43.getClass();
        view.setVisibility(8);
        View view2 = ((UgcGiftSaleDialog) aCListenerS80S0100000_43.l0).setTopContainer;
        int itemCount = 0;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        AbstractC21232717wI<? extends RecyclerView.ViewHolder> giftAdapter = ((UgcGiftSaleDialog) aCListenerS80S0100000_43.l0).getGiftAdapter();
        if (giftAdapter != null) {
            giftAdapter.LLLLL();
        }
        ((UgcGiftSaleDialog) aCListenerS80S0100000_43.l0).updatePanelState(PanelOperationState.Remove);
        C1641710siM c1641710siM = C1641710siM.LIZ;
        AbstractC21232717wI<? extends RecyclerView.ViewHolder> giftAdapter2 = ((UgcGiftSaleDialog) aCListenerS80S0100000_43.l0).getGiftAdapter();
        if (giftAdapter2 != null) {
            itemCount = giftAdapter2.getItemCount();
        }
        int sourceFrom = ((UgcGiftSaleDialog) aCListenerS80S0100000_43.l0).getSourceFrom();
        String clickFrom = ((UgcGiftSaleDialog) aCListenerS80S0100000_43.l0).getClickFrom();
        c1641710siM.getClass();
        C1641710siM.LIZ(itemCount, sourceFrom, clickFrom, "save");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS80S0100000_43.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.co.pre2.v.UgcGiftSaleDialog$initView$1$14", "com_bytedance_android_livesdk_gift_platform_core_preview_view_UgcGiftSaleDialog$initView$1$14_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$8(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        String simpleName;
        C17IV c17ivR5;
        String idStr;
        User user;
        if (((MediaMultiAnchorWindowV2) aCListenerS80S0100000_43.l0).getMIsAnchor()) {
            MediaMultiAnchorWindowV2 mediaMultiAnchorWindowV2 = (MediaMultiAnchorWindowV2) aCListenerS80S0100000_43.l0;
            boolean z = mediaMultiAnchorWindowV2.p;
            if (mediaMultiAnchorWindowV2.f) {
                InterfaceC21044417Gt.X3.getClass();
                InterfaceC21044417Gt interfaceC21044417GtLIZ = C21044317Gs.LIZ();
                if (interfaceC21044417GtLIZ != null && (c17ivR5 = interfaceC21044417GtLIZ.R5()) != null) {
                    AnchorLinkUser anchorLinkUser = mediaMultiAnchorWindowV2.b;
                    if (anchorLinkUser == null || (user = anchorLinkUser.getUser()) == null || (idStr = user.getIdStr()) == null) {
                        idStr = "0";
                    }
                    c17ivR5.LIZ(idStr, null, !z, new AbstractC21044617Gv() { // from class: X.17Gu
                    }, false);
                }
            }
        } else {
            ToastUtil.centerToast(C1621630sBy.LJJIIJ(R.string.__res_0x7f11a5ff, ((MediaMultiAnchorWindowV2) aCListenerS80S0100000_43.l0).C.getNickName()));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS80S0100000_43.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.med2.ui.MediaMultiAnchorWindowV2$9", "com_bytedance_android_livesdk_interactivity_medialink_ui_MediaMultiAnchorWindowV2$9_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static final void onClick$20(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        Map<String, String> map;
        C914710Znm c914710Znm = (C914710Znm) aCListenerS80S0100000_43.l0;
        int i = c914710Znm.c;
        if (i >= 0) {
            InterfaceC914730Zno interfaceC914730Zno = c914710Znm.e;
            if (interfaceC914730Zno != null) {
                interfaceC914730Zno.Nk(i, c914710Znm.b);
            }
            HashMap map2 = new HashMap();
            map2.put("show_type", C177T.LIZ());
            map2.put("flex_activity_id", c914710Znm.b);
            map2.put("room_status", "live");
            C20877716g8 c20877716g8 = C210166176b.s;
            int iOrdinal = IRivalRankRecommendResponse.LoadType.OnlyCommonPanel.ordinal();
            String str = c914710Znm.b;
            c20877716g8.getClass();
            C210175176k c210175176kLIZ = C20877716g8.LIZ(iOrdinal, str);
            if (c210175176kLIZ != null && (map = c210175176kLIZ.LJFF) != null) {
                map2.putAll(map);
            }
            C1148580fsz c1148580fsz = new C1148580fsz();
            new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map2);
            C20936016pX c20936016pX = new C20936016pX();
            c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
            c20936016pX.LIZIZ(LogCommon.ROOM);
            ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
            RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
            ScopeManager.LIZ.getClass();
            Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
            if (objLJFF != null) {
                ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_flexible_match_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
        }
    }

    public static final void onClick$23(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        String str;
        AnchorInteractContainerFragment anchorInteractContainerFragment = (AnchorInteractContainerFragment) aCListenerS80S0100000_43.l0;
        boolean z = false;
        if (anchorInteractContainerFragment.M) {
            ViewPager viewPager = (ViewPager) anchorInteractContainerFragment._$_findCachedViewById(R.id.zyd);
            if (viewPager != null) {
                int currentItem = viewPager.getCurrentItem();
                KProperty<Object>[] kPropertyArr = C17AO.LIZ;
                if (currentItem == 1) {
                    z = true;
                }
            }
            C176P c176p = anchorInteractContainerFragment.p;
            if (c176p != null) {
                HashMap map = new HashMap();
                map.put("pk_description", "routine");
                if (z) {
                    str = "pk_banner";
                } else {
                    str = "link_banner";
                }
                map.put("source", str);
                map.put("room_status", "live");
                map.put("anchor_connect_status", "0");
                C1148580fsz c1148580fsz = new C1148580fsz();
                new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
                C20936016pX c20936016pX = new C20936016pX();
                c20936016pX.LIZIZ(LogCommon.ROOM);
                ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
                RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
                ScopeManager.LIZ.getClass();
                Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
                if (objLJFF != null) {
                    ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_pk_record_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                    DataCenter dataCenter = anchorInteractContainerFragment.o;
                    if (dataCenter != null) {
                        InterfaceC210136174x interfaceC210136174x = anchorInteractContainerFragment.c;
                        int i = (int) c176p.vV().l;
                        C210169176e c210169176e = new C210169176e();
                        c210169176e.c = interfaceC210136174x;
                        c210169176e.g = dataCenter;
                        c210169176e.l = i;
                        c210169176e.f4391m = z;
                        interfaceC210136174x.goToFragment(c210169176e);
                        return;
                    }
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
            }
            return;
        }
        boolean z2 = anchorInteractContainerFragment.I;
        anchorInteractContainerFragment.I = false;
        View view2 = anchorInteractContainerFragment.f6090m;
        if (view2 != null) {
            view2.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086fee));
        }
        anchorInteractContainerFragment.HV(z2 ? 1 : 0, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00df  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onClick$75(Y.ACListenerS80S0100000_43 r3, android.view.View r4) {
        /*
            java.lang.Object r2 = r3.l0
            X.174f r2 = (X.ViewOnClickListenerC210118174f) r2
            X.174x r3 = r2.c
            java.lang.String r0 = "mDialog"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r1 = r2.z
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            com.bytedance.android.livesdk.link.model.ILinkerMessage r0 = r2.M
            X.174q r1 = X.C210128174p.LIZ(r3, r1, r2, r0)
            r2.K = r1
            X.174x r0 = r2.c
            r0.goToFragment(r1)
            X.AnonymousClass1768.LJJIIZ()
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            X.174x r0 = r2.c
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r4 = r0.getCurrentRoom()
            if (r4 == 0) goto L4d
            long r0 = r4.getId()
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "room_id"
            r3.put(r0, r1)
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r4.getOwner()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.String r1 = r0.getIdString()
            r1.toString()
            java.lang.String r0 = "anchor_id"
            r3.put(r0, r1)
        L4d:
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r2.f4353m
            if (r0 == 0) goto L60
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.String r1 = r0.getIdString()
            r1.toString()
            java.lang.String r0 = "inviter_id"
            r3.put(r0, r1)
        L60:
            com.bytedance.android.livesdk.link.model.IBattleLinkerInviteMessageExtra r0 = r2.I
            java.lang.String r1 = "invite_mode"
            if (r0 == 0) goto Ldf
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            com.bytedance.android.livesdk.link.model.IVoteSetting r0 = r0.getVoteSetting()
            if (r0 == 0) goto Ldf
            java.lang.String r0 = "vote"
            r3.put(r1, r0)
        L74:
            X.16kL r0 = r2.f4352O
            if (r0 == 0) goto Ldd
            int r1 = r0.LJFF()
        L7c:
            r0 = 0
            java.lang.String r1 = com.bytedance.android.live.link.constants.UserListInviteType.LIZ(r1, r0)
            java.lang.String r0 = "invitee_list"
            r3.put(r0, r1)
            com.bytedance.android.livesdk.link.model.IBattleLinkerInviteMessageExtra r0 = r2.I
            if (r0 == 0) goto La2
            com.bytedance.android.livesdk.link.model.IBattleConfigSetting r0 = r0.getBattleConfigSetting()
            if (r0 == 0) goto La2
            java.lang.String r2 = r0.getActivityId()
            if (r2 == 0) goto La2
            boolean r1 = com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt.isNotNullOrEmpty(r2)
            r0 = 1
            if (r1 != r0) goto La2
            java.lang.String r0 = "pk_activity_type"
            r3.put(r0, r2)
        La2:
            X.0fsz r4 = new X.0fsz
            r4.<init>()
            X.0ft9 r1 = new X.0ft9
            java.util.Map<java.lang.String, java.lang.String> r0 = r4.LIZ
            r1.<init>(r0)
            r1.LIZIZ(r3)
            X.16pX r0 = new X.16pX
            r0.<init>()
            X.C20903916kM.LIZIZ(r0)
            java.util.List<java.lang.Object> r1 = r4.LIZIZ
            java.util.List<java.lang.Object> r0 = r0.LIZ
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            r1.addAll(r0)
            com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope$Companion r2 = com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope.Companion
            java.lang.Class<X.16eR> r1 = X.InterfaceC20867216eR.class
            com.bytedance.android.scope.ScopeManager r0 = com.bytedance.android.scope.ScopeManager.LIZ
            r0.getClass()
            java.lang.Object r3 = com.bytedance.android.scope.ScopeManager.LJFF(r2, r1)
            if (r3 == 0) goto Le5
            X.16eR r3 = (X.InterfaceC20867216eR) r3
            java.util.Map<java.lang.String, java.lang.String> r2 = r4.LIZ
            java.util.List<java.lang.Object> r1 = r4.LIZIZ
            java.lang.String r0 = "livesdk_pk_disturb_settings_click"
            r3.LLIZLLLIL(r0, r1, r2)
            return
        Ldd:
            r1 = 0
            goto L7c
        Ldf:
            java.lang.String r0 = "routine_pk"
            r3.put(r1, r0)
            goto L74
        Le5:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS80S0100000_43.onClick$75(Y.ACListenerS80S0100000_43, android.view.View):void");
    }

    public static final void onClick$76(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        InteractPkRecordFragmentNew interactPkRecordFragmentNew = (InteractPkRecordFragmentNew) aCListenerS80S0100000_43.l0;
        InteractPkRecordView interactPkRecordView = interactPkRecordFragmentNew.v;
        if (interactPkRecordView != null && interactPkRecordView.getVisibility() == 0) {
            return;
        }
        InteractPkReserveView interactPkReserveView = interactPkRecordFragmentNew.w;
        ViewGroup viewGroup = null;
        if (interactPkReserveView != null) {
            interactPkReserveView.setVisibility(8);
            LinkedList<Object> linkedList = interactPkReserveView.e;
            if (linkedList == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recordList");
                linkedList = null;
            }
            linkedList.clear();
            C849740XEz c849740XEz = interactPkReserveView.a;
            if (c849740XEz == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                c849740XEz = null;
            }
            LinkedList<Object> linkedList2 = interactPkReserveView.e;
            if (linkedList2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recordList");
                linkedList2 = null;
            }
            c849740XEz.setItems(linkedList2);
            C849740XEz c849740XEz2 = interactPkReserveView.a;
            if (c849740XEz2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                c849740XEz2 = null;
            }
            c849740XEz2.notifyDataSetChanged();
            C210229178m c210229178m = interactPkReserveView.c;
            if (c210229178m == null) {
                Intrinsics.throwUninitializedPropertyAccessException("presenter");
                c210229178m = null;
            }
            Disposable disposable = c210229178m.LIZIZ;
            if (disposable != null) {
                disposable.dispose();
            }
            c210229178m.LIZLLL = "";
        }
        InteractPkRecordView interactPkRecordView2 = interactPkRecordFragmentNew.v;
        if (interactPkRecordView2 != null) {
            AbstractC210237178u abstractC210237178u = interactPkRecordView2.f6106m;
            if (abstractC210237178u != null) {
                abstractC210237178u.LJIILIIL(-1);
            }
            AbstractC210237178u abstractC210237178u2 = interactPkRecordView2.f6106m;
            if (abstractC210237178u2 != null) {
                abstractC210237178u2.LJIILIIL(0);
            }
            interactPkRecordView2.setVisibility(0);
            View view2 = interactPkRecordView2.c;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPreloadProgressIcon");
                view2 = null;
            }
            view2.setVisibility(0);
        }
        interactPkRecordFragmentNew.s = 0;
        ViewGroup viewGroup2 = interactPkRecordFragmentNew.n;
        if (viewGroup2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTopView");
            viewGroup2 = null;
        }
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.tv_title)).setTextColor(C1621630sBy.LJ(R.color.__res_0x7f062117));
        ViewGroup viewGroup3 = interactPkRecordFragmentNew.n;
        if (viewGroup3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTopView");
        } else {
            viewGroup = viewGroup3;
        }
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._3f5_res_0x7f0abf4d)).setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061ea4));
    }

    public static final void onClick$77(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        InteractPkRecordFragmentNew interactPkRecordFragmentNew = (InteractPkRecordFragmentNew) aCListenerS80S0100000_43.l0;
        if (interactPkRecordFragmentNew.s != 1) {
            InteractPkRecordView interactPkRecordView = interactPkRecordFragmentNew.v;
            ViewGroup viewGroup = null;
            if (interactPkRecordView != null) {
                AbstractC210237178u abstractC210237178u = interactPkRecordView.f6106m;
                if (abstractC210237178u != null) {
                    abstractC210237178u.LJIIL();
                }
                AbstractC210237178u abstractC210237178u2 = interactPkRecordView.f6106m;
                if (abstractC210237178u2 != null) {
                    abstractC210237178u2.LJIILIIL(-1);
                }
                LinkedList<Object> linkedList = interactPkRecordView.d;
                if (linkedList == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("recordList");
                    linkedList = null;
                }
                linkedList.clear();
                C849740XEz c849740XEz = interactPkRecordView.a;
                if (c849740XEz == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    c849740XEz = null;
                }
                LinkedList<Object> linkedList2 = interactPkRecordView.d;
                if (linkedList2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("recordList");
                    linkedList2 = null;
                }
                c849740XEz.setItems(linkedList2);
                C849740XEz c849740XEz2 = interactPkRecordView.a;
                if (c849740XEz2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    c849740XEz2 = null;
                }
                c849740XEz2.notifyDataSetChanged();
                interactPkRecordView.setVisibility(8);
            }
            InteractPkReserveView interactPkReserveView = interactPkRecordFragmentNew.w;
            if (interactPkReserveView != null) {
                interactPkReserveView.setVisibility(0);
                View view2 = interactPkReserveView.d;
                if (view2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mPreloadProgressIcon");
                    view2 = null;
                }
                view2.setVisibility(0);
                C210229178m c210229178m = interactPkReserveView.c;
                if (c210229178m == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("presenter");
                    c210229178m = null;
                }
                c210229178m.LIZ();
                InteractPkReserveView.E1(0, false);
            }
            interactPkRecordFragmentNew.s = 1;
            ViewGroup viewGroup2 = interactPkRecordFragmentNew.n;
            if (viewGroup2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTopView");
                viewGroup2 = null;
            }
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id._3f5_res_0x7f0abf4d)).setTextColor(C1621630sBy.LJ(R.color.__res_0x7f062117));
            ViewGroup viewGroup3 = interactPkRecordFragmentNew.n;
            if (viewGroup3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTopView");
            } else {
                viewGroup = viewGroup3;
            }
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.tv_title)).setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061ea4));
        }
    }

    public static final void onClick$84(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        C176P c176p = (C176P) aCListenerS80S0100000_43.l0;
        Context context = c176p.getContext();
        if (context != null) {
            InterfaceC824070WEg interfaceC824070WEg = (InterfaceC824070WEg) C1486800ogV.LIZ(InterfaceC824070WEg.class);
            C20887816hl c20887816hl = C20887816hl.LIZ;
            c20887816hl.getClass();
            interfaceC824070WEg.S(context, (String) C20887816hl.LIZLLL.getValue(c20887816hl, C20887816hl.LIZIZ[1]));
            if (c176p.vV().hl1() != null) {
                HashMap map = new HashMap();
                map.put("action_from", "banner");
                C1148580fsz c1148580fsz = new C1148580fsz();
                new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
                C20936016pX c20936016pX = new C20936016pX();
                c20936016pX.LIZIZ(LogCommon.ROOM);
                ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
                RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
                ScopeManager.LIZ.getClass();
                Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
                if (objLJFF != null) {
                    ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_pk_rule_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
            }
        }
    }

    public static final void onClick$86(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        IBaseUser owner;
        IRoom inviteRoom;
        String requestId;
        C210117174e c210117174e = (C210117174e) aCListenerS80S0100000_43.l0;
        c210117174e.GV("accept");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("if_strategy_invite", ProfileManager.VERSION);
        linkedHashMap.put("match_time", String.valueOf((int) ((System.currentTimeMillis() - c210117174e.f4350m) / 1000)));
        linkedHashMap.put("success_type", "1v1");
        C1148580fsz c1148580fsz = new C1148580fsz();
        C1148680ft9 c1148680ft9 = new C1148680ft9(c1148580fsz.LIZ);
        c1148680ft9.LIZ("from_room_status", "live");
        c1148680ft9.LIZ("anchor_type", "invitee");
        c1148680ft9.LIZ("is_rematch", "0");
        c1148680ft9.LIZ("match_type", "single");
        c1148680ft9.LIZ("connection_type", "random_pk");
        c1148680ft9.LIZ("connection_sub_type", "");
        c1148680ft9.LIZ("invite_mode", "routine_pk");
        c1148680ft9.LIZ("anchor_connect_status", "2");
        c1148680ft9.LIZ("room_status", "live");
        InterfaceC20919816mv interfaceC20919816mvLJFF = C20901916k2.LJFF();
        if (interfaceC20919816mvLJFF != null && (requestId = interfaceC20919816mvLJFF.getRequestId()) != null) {
            c1148680ft9.LIZ("request_id", requestId);
        }
        c1148680ft9.LIZIZ(linkedHashMap);
        C20948816rb.LJI(c1148680ft9, C20948816rb.LIZJ(c210117174e.h));
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_random_match_success", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            AbstractC210098173l abstractC210098173l = (AbstractC210098173l) c210117174e.e;
            if (abstractC210098173l != null) {
                long jLIZIZ = C20986716xi.LIZIZ();
                IBattleLinkerInviteMessageExtra iBattleLinkerInviteMessageExtra = c210117174e.g;
                if (iBattleLinkerInviteMessageExtra != null && (inviteRoom = iBattleLinkerInviteMessageExtra.getInviteRoom()) != null) {
                    owner = inviteRoom.getOwner();
                } else {
                    owner = null;
                }
                abstractC210098173l.LJI(1, 0L, jLIZIZ, owner);
            }
            InterfaceC210136174x interfaceC210136174x = c210117174e.c;
            if (interfaceC210136174x != null) {
                interfaceC210136174x.dismiss();
                return;
            }
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public static final void onClick$89(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        C210217178a c210217178a = (C210217178a) aCListenerS80S0100000_43.l0;
        if (!c210217178a._$_findCachedViewById(R.id.pid).isShown()) {
            UtilityKotlinExtentionsKt.LJIL(c210217178a._$_findCachedViewById(R.id.pid));
            C1148580fsz c1148580fsz = new C1148580fsz();
            C20936016pX c20936016pX = new C20936016pX();
            c20936016pX.LIZIZ(LogCommon.ROOM);
            ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
            RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
            ScopeManager.LIZ.getClass();
            Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
            if (objLJFF != null) {
                ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_all_pk_records_choice_panel_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
            }
        } else {
            UtilityKotlinExtentionsKt.LJIJI(c210217178a._$_findCachedViewById(R.id.pid));
        }
        C1148580fsz c1148580fsz2 = new C1148580fsz();
        C20936016pX c20936016pX2 = new C20936016pX();
        c20936016pX2.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz2.LIZIZ).addAll(c20936016pX2.LIZ);
        RevenueGlobalScope.Companion companion2 = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF2 = ScopeManager.LJFF(companion2, InterfaceC20867216eR.class);
        if (objLJFF2 != null) {
            ((InterfaceC20867216eR) objLJFF2).LLIZLLLIL("livesdk_all_pk_records_entry_click", c1148580fsz2.LIZIZ, c1148580fsz2.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public static final void onClick$92(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        C178Y c178y = (C178Y) aCListenerS80S0100000_43.l0;
        if (!c178y._$_findCachedViewById(R.id.pid).isShown()) {
            UtilityKotlinExtentionsKt.LJIL(c178y._$_findCachedViewById(R.id.pid));
            C1148580fsz c1148580fsz = new C1148580fsz();
            C20936016pX c20936016pX = new C20936016pX();
            c20936016pX.LIZIZ(LogCommon.ROOM);
            ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
            RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
            ScopeManager.LIZ.getClass();
            Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
            if (objLJFF != null) {
                ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_all_pk_records_choice_panel_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
            }
        } else {
            UtilityKotlinExtentionsKt.LJIJI(c178y._$_findCachedViewById(R.id.pid));
        }
        C1148580fsz c1148580fsz2 = new C1148580fsz();
        C20936016pX c20936016pX2 = new C20936016pX();
        c20936016pX2.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz2.LIZIZ).addAll(c20936016pX2.LIZ);
        RevenueGlobalScope.Companion companion2 = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF2 = ScopeManager.LJFF(companion2, InterfaceC20867216eR.class);
        if (objLJFF2 != null) {
            ((InterfaceC20867216eR) objLJFF2).LLIZLLLIL("livesdk_all_pk_records_entry_click", c1148580fsz2.LIZIZ, c1148580fsz2.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public static final void onClick$104(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) throws JSONException {
        long roomId;
        String string;
        String userId;
        String battleAttachedInfo;
        String userId2;
        IBattleRivalInviteButton inviteButton;
        Context context;
        IBattleRival iBattleRival;
        IBattleRivalInviteButton inviteButton2;
        IBattleRival iBattleRival2;
        String str;
        IRoom iRoom;
        IBaseUser owner;
        IBattleRival iBattleRival3;
        IRoom iRoom2;
        IBaseUser owner2;
        C17G4 roomContext;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        C176Z c176z = (C176Z) aCListenerS80S0100000_43.l0;
        c176z.getClass();
        AnonymousClass1701 anonymousClass1701 = AnonymousClass1701.LIZ;
        anonymousClass1701.getClass();
        C1641610siC c1641610siC = new C1641610siC((String) AnonymousClass1701.LJJIJL.getValue(anonymousClass1701, AnonymousClass1701.LIZIZ[34]));
        C1641610siC c1641610siCLIZLLL = c1641610siC.LIZLLL("url");
        JSONObject jSONObject = new JSONObject();
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1487320ohL interfaceC1487320ohL = (InterfaceC1487320ohL) C1486680ogJ.LIZJ(C15979067i.LIZ(), InterfaceC1487320ohL.class);
        if (interfaceC1487320ohL != null && (roomContext = interfaceC1487320ohL.getRoomContext()) != null && (room = roomContext.getRoom()) != null && (value = room.getValue()) != null) {
            roomId = value.getRoomId();
        } else {
            roomId = 0;
        }
        jSONObject.put("room_id", String.valueOf(roomId));
        IRoom iRoom3 = c176z.G;
        String str2 = "";
        if (iRoom3 == null || (string = Long.valueOf(iRoom3.getRoomId()).toString()) == null) {
            string = "";
        }
        jSONObject.put("to_room_id", string);
        C210148175j c210148175j = c176z.P;
        Long lValueOf = null;
        if (c210148175j != null && (iRoom2 = c210148175j.LIZIZ) != null && (owner2 = iRoom2.getOwner()) != null) {
            userId = owner2.getUserId();
        } else {
            userId = null;
        }
        jSONObject.put("to_user_id", userId);
        jSONObject.put("client_attached_info", "");
        C210148175j c210148175j2 = c176z.P;
        if (c210148175j2 != null && (iBattleRival3 = c210148175j2.LIZ) != null) {
            battleAttachedInfo = iBattleRival3.getBattleAttachedInfo();
        } else {
            battleAttachedInfo = null;
        }
        jSONObject.put("battle_attached_info", battleAttachedInfo);
        C210148175j c210148175j3 = c176z.P;
        if (c210148175j3 != null && (iRoom = c210148175j3.LIZIZ) != null && (owner = iRoom.getOwner()) != null) {
            userId2 = owner.getUserId();
        } else {
            userId2 = null;
        }
        jSONObject.put("to_open_id", userId2);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        c1641610siCLIZLLL.LIZIZ("user_info", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        JSONObject jSONObject2 = new JSONObject();
        C210148175j c210148175j4 = c176z.P;
        if (c210148175j4 != null && (str = c210148175j4.LJII) != null) {
            str2 = str;
        }
        jSONObject2.put("request_id", str2);
        C210148175j c210148175j5 = c176z.P;
        if (c210148175j5 != null && (iBattleRival2 = c210148175j5.LIZ) != null) {
            inviteButton = iBattleRival2.getInviteButton();
        } else {
            inviteButton = null;
        }
        if (inviteButton != null) {
            C210148175j c210148175j6 = c176z.P;
            if (c210148175j6 != null && (iBattleRival = c210148175j6.LIZ) != null && (inviteButton2 = iBattleRival.getInviteButton()) != null) {
                lValueOf = Long.valueOf(inviteButton2.getType());
            }
            jSONObject2.put("right_user_status", String.valueOf(lValueOf));
        } else {
            jSONObject2.put("right_user_status", "2");
        }
        c1641610siCLIZLLL.LIZIZ("log", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
        View view2 = c176z.itemView;
        if (view2 != null && (context = view2.getContext()) != null) {
            ((InterfaceC210086172z) C1486800ogV.LIZ(C17AI.class)).W7(context, c1641610siC.LIZJ(), null);
        }
        c176z.i2("livesdk_pk_invite_entrance_click");
    }

    public static final void onClick$106(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        IFeedBackInfo iFeedBackInfo;
        String string;
        String idString;
        String string2;
        String battleId;
        String str;
        IBattleRecord iBattleRecord;
        IBattleRecord iBattleRecord2;
        IBattleRecord iBattleRecord3;
        IBattleUserInfo battleUserInfo;
        IBaseUserInfo userInfo;
        String userId;
        IBattleRecord iBattleRecord4;
        IBattleRecord iBattleRecord5;
        IRoomBase iRoomBaseSF0;
        IBaseUser owner;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        JSONObject jSONObject;
        Function1<? super Boolean, Unit> function1;
        C210220178d c210220178d = (C210220178d) aCListenerS80S0100000_43.l0;
        c210220178d.getClass();
        AnonymousClass1701 anonymousClass1701 = AnonymousClass1701.LIZ;
        anonymousClass1701.getClass();
        C1641610siC c1641610siC = new C1641610siC((String) AnonymousClass1701.LJJIJIIJIL.getValue(anonymousClass1701, AnonymousClass1701.LIZIZ[32]));
        C1641610siC c1641610siCLIZLLL = c1641610siC.LIZLLL("url");
        C210232178p c210232178p = c210220178d.c;
        if (c210232178p != null && (function1 = c210232178p.LJIIJ) != null) {
            function1.invoke(Boolean.TRUE);
        }
        C210232178p c210232178p2 = c210220178d.c;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        if (c210232178p2 != null) {
            iFeedBackInfo = c210232178p2.LJII;
        } else {
            iFeedBackInfo = null;
        }
        String json = GsonProtectorUtils.toJson(Json.getGson(), iFeedBackInfo);
        Intrinsics.checkNotNullExpressionValue(json, "gson.toJson(obj)");
        c1641610siCLIZLLL.LIZIZ("feed_back_info", json);
        C210232178p c210232178p3 = c210220178d.c;
        if (c210232178p3 != null && (jSONObject = c210232178p3.LJIIIZ) != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        }
        c1641610siCLIZLLL.LIZIZ("user_info", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        C17AI c17ai = (C17AI) C1486800ogV.LIZ(C17AI.class);
        Context context = c210220178d.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        c17ai.W7(context, c1641610siC.LIZJ(), c210220178d.y);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C17G4 c17g4 = c210220178d.f;
        String str2 = "";
        if (c17g4 == null || (room = c17g4.getRoom()) == null || (value = room.getValue()) == null || (string = Long.valueOf(value.getRoomId()).toString()) == null) {
            string = "";
        }
        linkedHashMap.put("room_id", string);
        C17G4 c17g42 = c210220178d.f;
        if (c17g42 == null || (iRoomBaseSF0 = c17g42.sF0()) == null || (owner = iRoomBaseSF0.getOwner()) == null || (idString = owner.getIdString()) == null) {
            idString = "";
        }
        linkedHashMap.put("anchor_id", idString);
        C210232178p c210232178p4 = c210220178d.c;
        if (c210232178p4 == null || (iBattleRecord5 = c210232178p4.LIZIZ) == null || (string2 = Long.valueOf(iBattleRecord5.getChannelId()).toString()) == null) {
            string2 = "";
        }
        linkedHashMap.put("channel_id", string2);
        C210232178p c210232178p5 = c210220178d.c;
        if (c210232178p5 == null || (iBattleRecord4 = c210232178p5.LIZIZ) == null || (battleId = iBattleRecord4.getBattleId()) == null) {
            battleId = "";
        }
        linkedHashMap.put("pk_id", battleId);
        C210232178p c210232178p6 = c210220178d.c;
        if (c210232178p6 != null && (iBattleRecord3 = c210232178p6.LIZIZ) != null && (battleUserInfo = iBattleRecord3.getBattleUserInfo()) != null && (userInfo = battleUserInfo.getUserInfo()) != null && (userId = userInfo.getUserId()) != null) {
            str2 = userId;
        }
        linkedHashMap.put("feedback_anchor_id", str2);
        C210232178p c210232178p7 = c210220178d.c;
        if (c210232178p7 != null && (iBattleRecord2 = c210232178p7.LIZIZ) != null && iBattleRecord2.getBattleResultType() == 1) {
            str = "win";
        } else {
            C210232178p c210232178p8 = c210220178d.c;
            if (c210232178p8 != null && (iBattleRecord = c210232178p8.LIZIZ) != null && iBattleRecord.getBattleResultType() == 2) {
                str = "loss";
            } else {
                str = "draw";
            }
        }
        linkedHashMap.put("pk_result", str);
        linkedHashMap.put("request_page", "pk_record");
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_pk_record_nps_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public static final void onClick$141(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        String inviteMode;
        String idString;
        String theme;
        C20982116wy c20982116wyLIZIZ;
        C20982116wy c20982116wyLIZIZ2;
        C210032170x c210032170x = (C210032170x) aCListenerS80S0100000_43.l0;
        IPKLinkBizDataService iPKLinkBizDataServiceLJJJI = C20901916k2.LJJJI();
        if (iPKLinkBizDataServiceLJJJI != null) {
            iPKLinkBizDataServiceLJJJI.sS(true);
        }
        InterfaceC20946916rI interfaceC20946916rILJJIL = C20901916k2.LJJIL();
        long id = 0;
        if (interfaceC20946916rILJJIL != null && (c20982116wyLIZIZ2 = interfaceC20946916rILJJIL.LIZIZ()) != null) {
            c20982116wyLIZIZ2.LIZJ = 0L;
        }
        InterfaceC20946916rI interfaceC20946916rILJJIL2 = C20901916k2.LJJIL();
        if (interfaceC20946916rILJJIL2 != null && (c20982116wyLIZIZ = interfaceC20946916rILJJIL2.LIZIZ()) != null) {
            c20982116wyLIZIZ.LIZIZ = System.currentTimeMillis();
        }
        C20982316x0 c20982316x0LJI = C20901916k2.LJI();
        if (c20982316x0LJI != null) {
            IRoom iRoom = c210032170x.b;
            if (iRoom != null) {
                id = iRoom.getId();
            }
            c20982316x0LJI.LJ(id, false, false, 0, 0, "", "", null);
        }
        c210032170x.LIZ(R.id.k30).setVisibility(8);
        c210032170x.LIZ(R.id.qk__res_0x7f0a6e1f).setVisibility(0);
        C05FN.LIZ((SimpleDraweeView) c210032170x.LIZ(R.id.awb), "https://lf3-webcastcdn-tos.douyinstatic.com/obj/live-android/dy_pk_rematch_loading.webp");
        C20901916k2.LJIIIZ();
        C20935716pU.LIZJ("reinvite");
        Integer numValueOf = null;
        if (((CompoundButton) c210032170x.LIZ(R.id.qp7)).isChecked()) {
            AnonymousClass1768.LJJLIIJ.setValue(null, AnonymousClass1768.LIZ[66], 2);
        }
        C20926216nx c20926216nxLJIIJJI = C20901916k2.LJIIJJI();
        if (c20926216nxLJIIJJI != null) {
            c20926216nxLJIIJJI.LIZLLL = "pk_banner";
        }
        HashMap map = new HashMap();
        map.put("is_oncemore", "0");
        map.put("connection_type", "random_pk");
        map.put("pk_description", "routine");
        InterfaceC1647280srL pkService = ((ILinkService) C1486800ogV.LIZ(ILinkService.class)).getPkService();
        if (pkService == null || (inviteMode = pkService.getInviteMode()) == null || inviteMode.length() == 0) {
            inviteMode = "routine_pk";
        }
        map.put("invite_mode", inviteMode);
        InterfaceC1647280srL pkService2 = ((ILinkService) C1486800ogV.LIZ(ILinkService.class)).getPkService();
        if (pkService2 != null && (theme = pkService2.getTheme()) != null && theme.length() != 0) {
            map.put("theme", theme);
        }
        map.put("pk_activity_type", "");
        IPKLinkBizDataService iPKLinkBizDataServiceLJJJI2 = C20901916k2.LJJJI();
        if (iPKLinkBizDataServiceLJJJI2 != null) {
            IBaseUser currentUser = ((C17PT) C658270Pl8.LIZ(C17PT.class)).getCurrentUser();
            if (currentUser != null) {
                idString = currentUser.getIdString();
            } else {
                idString = null;
            }
            String strA30 = iPKLinkBizDataServiceLJJJI2.A30(null, idString);
            if (strA30 != null && strA30.length() != 0) {
                map.put("transform_reason", strA30);
            }
        }
        map.put("source", "restart");
        map.put("connection_sub_type", "");
        map.put("anchor_connect_status", "0");
        map.put("room_status", "live");
        map.put("is_rematch", ProfileManager.VERSION);
        if (C20901916k2.LJJJJZI() != null) {
            numValueOf = Integer.valueOf(C20905316ka.LIZIZ());
        }
        map.put("audience_connect_cnt", String.valueOf(numValueOf));
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
        C20936016pX c20936016pX = new C20936016pX();
        C210257179o c210257179oQR = ((InterfaceC1645700son) C658270Pl8.LIZ(InterfaceC1645700son.class)).QR();
        new C20935816pV(c210257179oQR).LIZIZ(300);
        ((ArrayList) c20936016pX.LIZ).add(c210257179oQR.LIZ);
        C20903916kM.LIZIZ(c20936016pX);
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("random_match", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public static final void onClick$29(ACListenerS80S0100000_43 aCListenerS80S0100000_43, View view) {
        String requestId;
        String secUid;
        IRoom inviteRoom;
        IBattleLinkerInviteMessageExtra battleExtra;
        IRoom inviteRoom2;
        IBaseUser owner;
        C210120174h c210120174h = (C210120174h) aCListenerS80S0100000_43.l0;
        c210120174h.FV("accept");
        IBattleMatchInviteMessage iBattleMatchInviteMessage = c210120174h.g;
        if (iBattleMatchInviteMessage != null) {
            long jLIZIZ = C20986716xi.LIZIZ();
            long fromRoomId = iBattleMatchInviteMessage.getFromRoomId();
            int inviteType = iBattleMatchInviteMessage.getInviteType();
            int matchType = iBattleMatchInviteMessage.getMatchType();
            String str = iBattleMatchInviteMessage.get_fromUid();
            IBattleLinkerInviteMessageExtra battleExtra2 = iBattleMatchInviteMessage.getBattleExtra();
            String battleAttachedInfo = null;
            if (battleExtra2 != null && (inviteRoom2 = battleExtra2.getInviteRoom()) != null && (owner = inviteRoom2.getOwner()) != null) {
                secUid = owner.getSecUid();
            } else {
                secUid = null;
            }
            IBattleMatchInviteMessage iBattleMatchInviteMessage2 = c210120174h.g;
            if (iBattleMatchInviteMessage2 != null && (battleExtra = iBattleMatchInviteMessage2.getBattleExtra()) != null) {
                inviteRoom = battleExtra.getInviteRoom();
            } else {
                inviteRoom = null;
            }
            int iOrdinal = BizType.AnchorLink.ordinal();
            IBattleMatchInviteMessage iBattleMatchInviteMessage3 = c210120174h.g;
            if (iBattleMatchInviteMessage3 != null) {
                battleAttachedInfo = iBattleMatchInviteMessage3.getBattleAttachedInfo();
            }
            String clientInfo = iBattleMatchInviteMessage.getClientInfo();
            if (clientInfo == null) {
                clientInfo = "";
            }
            C20986916xk c20986916xk = new C20986916xk(7, jLIZIZ, fromRoomId, inviteType, matchType, str, secUid, inviteRoom, iOrdinal, null, 0, null, 0L, 0, null, 0, null, null, null, battleAttachedInfo, 0, 0, 0L, null, clientInfo, null, null, null, 519568896);
            InterfaceC20961816th interfaceC20961816th = c210120174h.f4359m;
            if (interfaceC20961816th != null) {
                interfaceC20961816th.LJIIIIZZ(c20986916xk, null);
            }
        }
        IBattleAttachedInfo iBattleAttachedInfoLIZJ = C20948816rb.LIZJ(c210120174h.g);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("if_strategy_invite", ProfileManager.VERSION);
        linkedHashMap.put("match_time", String.valueOf((int) ((System.currentTimeMillis() - c210120174h.o) / 1000)));
        linkedHashMap.put("success_type", "1v1");
        C1148580fsz c1148580fsz = new C1148580fsz();
        C1148680ft9 c1148680ft9 = new C1148680ft9(c1148580fsz.LIZ);
        c1148680ft9.LIZ("from_room_status", "live");
        c1148680ft9.LIZ("anchor_type", "invitee");
        c1148680ft9.LIZ("is_rematch", "0");
        c1148680ft9.LIZ("match_type", "single_link");
        c1148680ft9.LIZ("connection_sub_type", "");
        c1148680ft9.LIZ("invite_mode", "routine_pk");
        c1148680ft9.LIZ("anchor_connect_status", "2");
        c1148680ft9.LIZ("room_status", "live");
        InterfaceC20919816mv interfaceC20919816mvLJFF = C20901916k2.LJFF();
        if (interfaceC20919816mvLJFF != null && (requestId = interfaceC20919816mvLJFF.getRequestId()) != null) {
            c1148680ft9.LIZ("request_id", requestId);
        }
        c1148680ft9.LIZIZ(linkedHashMap);
        C20948816rb.LJI(c1148680ft9, iBattleAttachedInfoLIZJ);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_random_match_success", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            InterfaceC210136174x interfaceC210136174x = c210120174h.c;
            if (interfaceC210136174x != null) {
                interfaceC210136174x.dismiss();
                return;
            }
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }
}
