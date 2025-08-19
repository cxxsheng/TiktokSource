package Y;

import X.AbstractC293640BWd;
import X.C02IB;
import X.C04O3;
import X.C06OJ;
import X.C0ARH;
import X.C0B1Q;
import X.C0B2A;
import X.C0B2D;
import X.C0B2H;
import X.C0B36;
import X.C0BSU;
import X.C0BUS;
import X.C0BYY;
import X.C0BZ8;
import X.C0BZF;
import X.C0BZG;
import X.C0BZM;
import X.C0C07;
import X.C0C57;
import X.C0C5B;
import X.C0C5J;
import X.C0C7H;
import X.C0CAV;
import X.C0CB6;
import X.C0CB7;
import X.C0CB8;
import X.C0CB9;
import X.C0CBA;
import X.C0CBF;
import X.C0CBG;
import X.C0CBH;
import X.C0CBI;
import X.C0CCC;
import X.C0CFT;
import X.C0PP1;
import X.C0Q4F;
import X.C0Q6W;
import X.C0Q7A;
import X.C0XF0;
import X.C1295704vQ;
import X.C12M5;
import X.C1407960mdL;
import X.C1414805Yx;
import X.C1430760nE7;
import X.C1438100nPx;
import X.C1444670naY;
import X.C1445270nbW;
import X.C1472505iq;
import X.C1483580obJ;
import X.C1571505yo;
import X.C1610840ruZ;
import X.C1621630sBy;
import X.C1634230sWI;
import X.C1674706aM;
import X.C187O;
import X.C2359291HGy;
import X.C267220ASn;
import X.C271440Adf;
import X.C271670Ae2;
import X.C271790AeE;
import X.C271800AeF;
import X.C273850AhY;
import X.C274750Aj0;
import X.C274780Aj3;
import X.C275910Aks;
import X.C275920Akt;
import X.C275930Aku;
import X.C275940Akv;
import X.C276200AlL;
import X.C276210AlM;
import X.C276240AlP;
import X.C277830Any;
import X.C277840Anz;
import X.C277870Ao2;
import X.C278470Ap0;
import X.C278660ApJ;
import X.C278750ApS;
import X.C278780ApV;
import X.C279020Apt;
import X.C279570Aqm;
import X.C279780Ar7;
import X.C283190Awc;
import X.C285720B1r;
import X.C286130B3g;
import X.C288390BBy;
import X.C289910BHu;
import X.C293240BUp;
import X.C293270BUs;
import X.C293290BUu;
import X.C293410BVg;
import X.C293670BWg;
import X.C294400BZb;
import X.C294890BaO;
import X.C294900BaP;
import X.C294920BaR;
import X.C295190Bas;
import X.C297250BeC;
import X.C304610Bq4;
import X.C304780BqL;
import X.C305220Br3;
import X.C309430Bxq;
import X.C309570By4;
import X.C309840ByV;
import X.C310170Bz2;
import X.C310290BzE;
import X.C310470BzW;
import X.C310650Bzo;
import X.C311320C2d;
import X.C311330C2e;
import X.C312210C5o;
import X.C312290C5w;
import X.C312800C7v;
import X.C312870C8c;
import X.C314120CCx;
import X.C314470CEg;
import X.C314780CFl;
import X.C315070CGo;
import X.C316200CKx;
import X.C442650HHg;
import X.C849740XEz;
import X.C930870aDq;
import X.C936910aNa;
import X.InterfaceC1162204Zt;
import X.InterfaceC1419010mvA;
import X.InterfaceC1450420njp;
import X.InterfaceC1485280oe3;
import X.InterfaceC1591810rPs;
import X.InterfaceC18487075u;
import X.InterfaceC272500AfN;
import X.InterfaceC275220Ajl;
import X.InterfaceC278760ApT;
import X.InterfaceC278990Apq;
import X.InterfaceC279210AqC;
import X.InterfaceC279930ArM;
import X.InterfaceC309940Byf;
import X.ViewOnClickListenerC1419305aG;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.PagerAdapter;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.feed.FeedExtra;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.broadcast.preview.PreviewWidgetContext;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.preview.container.PreviewVisibilityServiceWidget;
import com.bytedance.android.live.broadcast.widget.PreviewCustomerServiceWidget;
import com.bytedance.android.live.broadcast.widget.PreviewTaskWidget;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.core.utils.ExceptionUtils;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.ScreenUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.link.IMultiLinkServiceExternal;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.android.live.liveinteract.component.api.multilink.dynamic.MultiLinkInfoType;
import com.bytedance.android.live.liveinteract.digitavatar.DigitAvatarCameraPositionController;
import com.bytedance.android.live.liveinteract.digitavatar.videoavatar.VideoShowMode;
import com.bytedance.android.live.liveinteract.interact.audience.InteractAudienceGuestWidget;
import com.bytedance.android.live.liveinteract.interact.audience.InteractAudienceGuestWindow;
import com.bytedance.android.live.liveinteract.interact.audience.fragment.InteractAudienceSettingFragment;
import com.bytedance.android.live.liveinteract.interact.audience.fragment.v2.InteractAudienceInviteListFragmentV2;
import com.bytedance.android.live.liveinteract.plantform.model.PlayerInfoListData;
import com.bytedance.android.live.liveinteract.plantform.model.PrepareApplyListData;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.plantform.widgt.voicelink.MultiLinkVoiceGuestContainerWidget;
import com.bytedance.android.live.liveinteract.radio.api.IRadioService;
import com.bytedance.android.live.liveinteract.videotalk.MultiLinkVideoTalkRoomAnchorWidget;
import com.bytedance.android.live.liveinteract.videotalk.MultiLinkVideoTalkRoomGuestWidget;
import com.bytedance.android.live.liveinteract.videotalk.dialog.InteractBeautyPreviewDialog;
import com.bytedance.android.live.liveinteract.videotalk.selfdiscipline.SelfDisciplineContext;
import com.bytedance.android.live.livepkaudience.widget.LinkPkInteractAudienceGuestWidget;
import com.bytedance.android.live.multilink.impl.InteractService;
import com.bytedance.android.live.multilink.voicechat.impl.widget.MultiLinkVoiceChatRoomAnchorWidget;
import com.bytedance.android.live.multilink.voicechat.impl.widget.MultiLinkVoiceChatRoomGuestWidget;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.recharge.IRechargeServiceExternal;
import com.bytedance.android.live.room.IMicRoomService;
import com.bytedance.android.live.room.IMiddlewareMicRoomService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livesdk.behavior.LiveUserBehaviorComponent;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.backroom.LiveBackRoomStackManager;
import com.bytedance.android.livesdk.chatroom.event.ClearScreenEvent;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.chatroom.interact.model.AnchorLinkmicUserSettings;
import com.bytedance.android.livesdk.chatroom.interact.model.ILinkmicSetting;
import com.bytedance.android.livesdk.chatroom.model.interact.IAudienceSetting;
import com.bytedance.android.livesdk.chatroom.utils.LiveMultiTabHandler;
import com.bytedance.android.livesdk.config.VS_ROOM_DRAWER_CONFIG;
import com.bytedance.android.livesdk.config.VideoTalkRoomLinkTypeUtils;
import com.bytedance.android.livesdk.config.link.VideoRoomPreApplyLinkUtils;
import com.bytedance.android.livesdk.config.link.VideoTalkIntegrationUtils;
import com.bytedance.android.livesdk.dislike.LongPressGuideHelper;
import com.bytedance.android.livesdk.interactivity.api.quickcomment.event.BackRoomViewState;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.ktvapi.KtvSingerChangedEvent;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.switchmode.KtvSingModeProcessor;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.switchmode.KtvSingModeWidget;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.switchmode.KtvVideoModeSettingDialog;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.widget.KtvRoomAnchorWidget;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.widget.KtvRoomGuestWidget;
import com.bytedance.android.livesdk.ktvimpl.realtimechorus.anchor.RealTimeChorusAnchorWidget;
import com.bytedance.android.livesdk.ktvimpl.realtimechorus.guest.RealTimeChorusGuestWidget;
import com.bytedance.android.livesdk.live.listprovider.DouyinXTabListProvider;
import com.bytedance.android.livesdk.log.Mob;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.log.model.LiveAdLog;
import com.bytedance.android.livesdk.log.model.LiveShareLog;
import com.bytedance.android.livesdk.log.model.LiveVSLog;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.utils.TimeUtil;
import com.bytedance.android.livesdk.utils.ntp.LiveNtpUtil;
import com.bytedance.android.livesdk.widget.LiveVerticalViewPager;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.OfficialChannelInfo;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.linker.BlockTouchUpdateEvent;
import com.bytedance.android.livesdkapi.eventbus.VSCameraChangeEvent;
import com.bytedance.android.livesdkapi.eventbus.VSJumpCameraEventKt;
import com.bytedance.android.livesdkapi.feed.ArgumentsBuilder;
import com.bytedance.android.livesdkapi.feed.ILoadMore;
import com.bytedance.android.livesdkapi.feed.LoadMoreTrigger;
import com.bytedance.android.livesdkapi.util.KotlinTypeUtilsKt;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.ttm.player.MediaPlayer;
import com.xiaomi.camera.sdk.BuildConfig;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public class AConsumerS94S0100000_6 implements Consumer {
    public final int $t;
    public Object l0;

    public static final /* synthetic */ void accept$1(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$100(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$104(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$105(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$106(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$107(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$108(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$109(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$11(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$110(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$111(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$112(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$113(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$114(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$115(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$116(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$117(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$118(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$119(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$120(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$121(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$122(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$123(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$124(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$125(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$126(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$127(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$128(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$129(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$130(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$131(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$132(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$133(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$134(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$135(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$136(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$137(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$138(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$139(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$14(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$140(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$141(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$142(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$145(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$146(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$149(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$15(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$153(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$154(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$155(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$156(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$157(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$158(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$159(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$16(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$160(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$161(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$162(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$163(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$164(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$165(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$166(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$167(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$168(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$169(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$17(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$170(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$172(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$173(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$176(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$179(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$18(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$180(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$181(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$182(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$183(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$185(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$186(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$187(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$188(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$189(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$19(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$190(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$191(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$192(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$193(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$194(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$195(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$196(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$197(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$198(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$199(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$2(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$20(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$200(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$201(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$202(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$203(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$204(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$205(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$206(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$207(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$208(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$209(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$210(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$211(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$212(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$213(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$214(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$215(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$216(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$217(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$218(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$219(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$220(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$221(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$222(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$223(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$224(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$225(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$226(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$227(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$228(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$229(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$23(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$231(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$232(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$233(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$234(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$235(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$236(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$237(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$238(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$239(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$24(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$240(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$241(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$242(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$243(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$244(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$247(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$248(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$249(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$25(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final void accept$250(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        InteractService.lambda$preloadDynamicContainer$2((Context) aConsumerS94S0100000_6.l0, (Long) obj);
    }

    public static final /* synthetic */ void accept$26(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$27(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$272(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$276(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$28(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$289(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$29(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$290(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$291(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$292(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$293(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$294(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$295(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$296(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$297(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$298(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$299(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$3(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$30(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$303(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$308(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$309(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$31(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$310(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$312(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$315(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$317(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$32(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$322(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$326(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$327(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$328(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$329(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$33(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$330(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$331(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$332(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$333(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$335(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$336(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$337(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$339(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$34(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$342(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$343(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$344(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$345(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$346(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$347(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$348(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$35(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$350(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$352(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$353(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$36(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$363(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$364(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$37(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$38(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$382(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$39(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$392(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$394(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$398(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$399(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$4(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$40(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$400(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$401(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$402(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$408(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$409(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$41(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$410(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$411(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$413(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$414(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$415(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$42(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$44(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$45(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$46(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$47(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$48(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$5(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$50(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$51(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$53(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$54(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$55(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$56(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$57(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$58(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$59(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$6(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$60(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$61(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$62(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$63(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$64(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$68(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$69(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$7(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$70(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$75(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$76(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$8(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final void accept$82(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((InteractAudienceSettingFragment) aConsumerS94S0100000_6.l0).onPaidLinkConfigChange((C294900BaP) obj);
    }

    public static final /* synthetic */ void accept$83(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$86(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$87(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$88(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$89(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$9(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$90(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$91(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$92(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$93(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$94(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$95(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$96(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$97(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$98(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$99(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) throws JSONException, Resources.NotFoundException {
        switch (this.$t) {
            case 0:
                accept$0(this, obj);
                break;
            case 1:
                accept$1(this, obj);
                break;
            case 2:
                accept$2(this, obj);
                break;
            case 3:
                accept$3(this, obj);
                break;
            case 4:
                accept$4(this, obj);
                break;
            case 5:
                accept$5(this, obj);
                break;
            case 6:
                accept$6(this, obj);
                break;
            case 7:
                accept$7(this, obj);
                break;
            case 8:
                accept$8(this, obj);
                break;
            case 9:
                accept$9(this, obj);
                break;
            case 10:
                accept$10(this, obj);
                break;
            case 11:
                accept$11(this, obj);
                break;
            case 12:
                accept$12(this, obj);
                break;
            case 13:
                accept$13(this, obj);
                break;
            case 14:
                accept$14(this, obj);
                break;
            case 15:
                accept$15(this, obj);
                break;
            case 16:
                accept$16(this, obj);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                accept$17(this, obj);
                break;
            case 18:
                accept$18(this, obj);
                break;
            case 19:
                accept$19(this, obj);
                break;
            case 20:
                accept$20(this, obj);
                break;
            case 21:
                accept$21(this, obj);
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                accept$22(this, obj);
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                accept$23(this, obj);
                break;
            case 24:
                accept$24(this, obj);
                break;
            case MotionEventCompat.AXIS_TILT /* 25 */:
                accept$25(this, obj);
                break;
            case 26:
                accept$26(this, obj);
                break;
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                accept$27(this, obj);
                break;
            case 28:
                accept$28(this, obj);
                break;
            case 29:
                accept$29(this, obj);
                break;
            case 30:
                accept$30(this, obj);
                break;
            case 31:
                accept$31(this, obj);
                break;
            case 32:
                accept$32(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                accept$33(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                accept$34(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                accept$35(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                accept$36(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                accept$37(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                accept$38(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                accept$39(this, obj);
                break;
            case 40:
                accept$40(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                accept$41(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                accept$42(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                accept$43(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                accept$44(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                accept$45(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                accept$46(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                accept$47(this, obj);
                break;
            case 48:
                accept$48(this, obj);
                break;
            case 49:
                accept$49(this, obj);
                break;
            case 50:
                accept$50(this, obj);
                break;
            case 51:
                accept$51(this, obj);
                break;
            case 52:
                accept$52(this, obj);
                break;
            case 53:
                accept$53(this, obj);
                break;
            case 54:
                accept$54(this, obj);
                break;
            case 55:
                accept$55(this, obj);
                break;
            case 56:
                accept$56(this, obj);
                break;
            case 57:
                accept$57(this, obj);
                break;
            case 58:
                accept$58(this, obj);
                break;
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                accept$59(this, obj);
                break;
            case 60:
                accept$60(this, obj);
                break;
            case 61:
                accept$61(this, obj);
                break;
            case BaseNotice.CREATOR /* 62 */:
                accept$62(this, obj);
                break;
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                accept$63(this, obj);
                break;
            case 64:
                accept$64(this, obj);
                break;
            case 65:
                accept$65(this, obj);
                break;
            case 66:
                accept$66(this, obj);
                break;
            case 67:
                accept$67(this, obj);
                break;
            case 68:
                accept$68(this, obj);
                break;
            case 69:
                accept$69(this, obj);
                break;
            case 70:
                accept$70(this, obj);
                break;
            case 71:
                accept$71(this, obj);
                break;
            case 72:
                accept$72(this, obj);
                break;
            case 73:
                accept$73(this, obj);
                break;
            case 74:
                accept$74(this, obj);
                break;
            case 75:
                accept$75(this, obj);
                break;
            case 76:
                accept$76(this, obj);
                break;
            case 77:
                accept$77(this, obj);
                break;
            case 78:
                accept$78(this, obj);
                break;
            case 79:
                accept$79(this, obj);
                break;
            case 80:
                accept$80(this, obj);
                break;
            case 81:
                accept$81(this, obj);
                break;
            case 82:
                accept$82(this, obj);
                break;
            case 83:
                accept$83(this, obj);
                break;
            case 84:
                accept$84(this, obj);
                break;
            case 85:
                accept$85(this, obj);
                break;
            case 86:
                accept$86(this, obj);
                break;
            case 87:
                accept$87(this, obj);
                break;
            case 88:
                accept$88(this, obj);
                break;
            case 89:
                accept$89(this, obj);
                break;
            case 90:
                accept$90(this, obj);
                break;
            case 91:
                accept$91(this, obj);
                break;
            case 92:
                accept$92(this, obj);
                break;
            case 93:
                accept$93(this, obj);
                break;
            case 94:
                accept$94(this, obj);
                break;
            case 95:
                accept$95(this, obj);
                break;
            case BalanceExecutionNormalHighType0.ID /* 96 */:
                accept$96(this, obj);
                break;
            case 97:
                accept$97(this, obj);
                break;
            case 98:
                accept$98(this, obj);
                break;
            case 99:
                accept$99(this, obj);
                break;
            case 100:
                accept$100(this, obj);
                break;
            case 101:
                accept$101(this, obj);
                break;
            case 102:
                accept$102(this, obj);
                break;
            case 103:
                accept$103(this, obj);
                break;
            case 104:
                accept$104(this, obj);
                break;
            case 105:
                accept$105(this, obj);
                break;
            case 106:
                accept$106(this, obj);
                break;
            case 107:
                accept$107(this, obj);
                break;
            case 108:
                accept$108(this, obj);
                break;
            case 109:
                accept$109(this, obj);
                break;
            case 110:
                accept$110(this, obj);
                break;
            case 111:
                accept$111(this, obj);
                break;
            case 112:
                accept$112(this, obj);
                break;
            case 113:
                accept$113(this, obj);
                break;
            case 114:
                accept$114(this, obj);
                break;
            case 115:
                accept$115(this, obj);
                break;
            case 116:
                accept$116(this, obj);
                break;
            case 117:
                accept$117(this, obj);
                break;
            case 118:
                accept$118(this, obj);
                break;
            case 119:
                accept$119(this, obj);
                break;
            case 120:
                accept$120(this, obj);
                break;
            case BuildConfig.VERSION_CODE /* 121 */:
                accept$121(this, obj);
                break;
            case 122:
                accept$122(this, obj);
                break;
            case 123:
                accept$123(this, obj);
                break;
            case 124:
                accept$124(this, obj);
                break;
            case 125:
                accept$125(this, obj);
                break;
            case 126:
                accept$126(this, obj);
                break;
            case NitaOptAB.OPEN_ALL /* 127 */:
                accept$127(this, obj);
                break;
            case 128:
                accept$128(this, obj);
                break;
            case 129:
                accept$129(this, obj);
                break;
            case 130:
                accept$130(this, obj);
                break;
            case 131:
                accept$131(this, obj);
                break;
            case 132:
                accept$132(this, obj);
                break;
            case 133:
                accept$133(this, obj);
                break;
            case 134:
                accept$134(this, obj);
                break;
            case 135:
                accept$135(this, obj);
                break;
            case 136:
                accept$136(this, obj);
                break;
            case 137:
                accept$137(this, obj);
                break;
            case 138:
                accept$138(this, obj);
                break;
            case 139:
                accept$139(this, obj);
                break;
            case 140:
                accept$140(this, obj);
                break;
            case 141:
                accept$141(this, obj);
                break;
            case 142:
                accept$142(this, obj);
                break;
            case 143:
                accept$143(this, obj);
                break;
            case 144:
                accept$144(this, obj);
                break;
            case 145:
                accept$145(this, obj);
                break;
            case 146:
                accept$146(this, obj);
                break;
            case MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO /* 147 */:
                accept$147(this, obj);
                break;
            case 148:
                accept$148(this, obj);
                break;
            case 149:
                accept$149(this, obj);
                break;
            case 150:
                accept$150(this, obj);
                break;
            case 151:
                accept$151(this, obj);
                break;
            case 152:
                accept$152(this, obj);
                break;
            case 153:
                accept$153(this, obj);
                break;
            case 154:
                accept$154(this, obj);
                break;
            case 155:
                accept$155(this, obj);
                break;
            case 156:
                accept$156(this, obj);
                break;
            case 157:
                accept$157(this, obj);
                break;
            case 158:
                accept$158(this, obj);
                break;
            case 159:
                accept$159(this, obj);
                break;
            case BalanceExecutionNormalLow.ID /* 160 */:
                accept$160(this, obj);
                break;
            case 161:
                accept$161(this, obj);
                break;
            case 162:
                accept$162(this, obj);
                break;
            case 163:
                accept$163(this, obj);
                break;
            case 164:
                accept$164(this, obj);
                break;
            case 165:
                accept$165(this, obj);
                break;
            case 166:
                accept$166(this, obj);
                break;
            case 167:
                accept$167(this, obj);
                break;
            case 168:
                accept$168(this, obj);
                break;
            case 169:
                accept$169(this, obj);
                break;
            case 170:
                accept$170(this, obj);
                break;
            case 171:
                accept$171(this, obj);
                break;
            case 172:
                accept$172(this, obj);
                break;
            case 173:
                accept$173(this, obj);
                break;
            case 174:
                accept$174(this, obj);
                break;
            case 175:
                accept$175(this, obj);
                break;
            case 176:
                accept$176(this, obj);
                break;
            case 177:
                accept$177(this, obj);
                break;
            case 178:
                accept$178(this, obj);
                break;
            case 179:
                accept$179(this, obj);
                break;
            case 180:
                accept$180(this, obj);
                break;
            case 181:
                accept$181(this, obj);
                break;
            case 182:
                accept$182(this, obj);
                break;
            case 183:
                accept$183(this, obj);
                break;
            case 184:
                accept$184(this, obj);
                break;
            case 185:
                accept$185(this, obj);
                break;
            case 186:
                accept$186(this, obj);
                break;
            case 187:
                accept$187(this, obj);
                break;
            case 188:
                accept$188(this, obj);
                break;
            case 189:
                accept$189(this, obj);
                break;
            case com.bytedance.vcloud.vctrace.BuildConfig.VERSION_CODE /* 190 */:
                accept$190(this, obj);
                break;
            case 191:
                accept$191(this, obj);
                break;
            case 192:
                accept$192(this, obj);
                break;
            case 193:
                accept$193(this, obj);
                break;
            case 194:
                accept$194(this, obj);
                break;
            case 195:
                accept$195(this, obj);
                break;
            case 196:
                accept$196(this, obj);
                break;
            case 197:
                accept$197(this, obj);
                break;
            case 198:
                accept$198(this, obj);
                break;
            case 199:
                accept$199(this, obj);
                break;
            case CameraPositionSearchWaitTime.DEFAULT /* 200 */:
                accept$200(this, obj);
                break;
            case 201:
                accept$201(this, obj);
                break;
            case 202:
                accept$202(this, obj);
                break;
            case 203:
                accept$203(this, obj);
                break;
            case 204:
                accept$204(this, obj);
                break;
            case 205:
                accept$205(this, obj);
                break;
            case 206:
                accept$206(this, obj);
                break;
            case 207:
                accept$207(this, obj);
                break;
            case 208:
                accept$208(this, obj);
                break;
            case 209:
                accept$209(this, obj);
                break;
            case 210:
                accept$210(this, obj);
                break;
            case 211:
                accept$211(this, obj);
                break;
            case 212:
                accept$212(this, obj);
                break;
            case 213:
                accept$213(this, obj);
                break;
            case 214:
                accept$214(this, obj);
                break;
            case 215:
                accept$215(this, obj);
                break;
            case 216:
                accept$216(this, obj);
                break;
            case 217:
                accept$217(this, obj);
                break;
            case 218:
                accept$218(this, obj);
                break;
            case 219:
                accept$219(this, obj);
                break;
            case 220:
                accept$220(this, obj);
                break;
            case 221:
                accept$221(this, obj);
                break;
            case 222:
                accept$222(this, obj);
                break;
            case 223:
                accept$223(this, obj);
                break;
            case 224:
                accept$224(this, obj);
                break;
            case 225:
                accept$225(this, obj);
                break;
            case 226:
                accept$226(this, obj);
                break;
            case 227:
                accept$227(this, obj);
                break;
            case 228:
                accept$228(this, obj);
                break;
            case 229:
                accept$229(this, obj);
                break;
            case 230:
                accept$230(this, obj);
                break;
            case 231:
                accept$231(this, obj);
                break;
            case 232:
                accept$232(this, obj);
                break;
            case 233:
                accept$233(this, obj);
                break;
            case 234:
                accept$234(this, obj);
                break;
            case 235:
                accept$235(this, obj);
                break;
            case 236:
                accept$236(this, obj);
                break;
            case 237:
                accept$237(this, obj);
                break;
            case 238:
                accept$238(this, obj);
                break;
            case 239:
                accept$239(this, obj);
                break;
            case ReportExperiment.MASK_REPORT /* 240 */:
                accept$240(this, obj);
                break;
            case 241:
                accept$241(this, obj);
                break;
            case 242:
                accept$242(this, obj);
                break;
            case 243:
                accept$243(this, obj);
                break;
            case 244:
                accept$244(this, obj);
                break;
            case 245:
                accept$245(this, obj);
                break;
            case 246:
                accept$246(this, obj);
                break;
            case 247:
                accept$247(this, obj);
                break;
            case 248:
                accept$248(this, obj);
                break;
            case 249:
                accept$249(this, obj);
                break;
            case 250:
                accept$250(this, obj);
                break;
            case 251:
                accept$251(this, obj);
                break;
            case 252:
                accept$252(this, obj);
                break;
            case 253:
                accept$253(this, obj);
                break;
            case 254:
                accept$254(this, obj);
                break;
            case 255:
                accept$255(this, obj);
                break;
            case 256:
                accept$256(this, obj);
                break;
            case 257:
                accept$257(this, obj);
                break;
            case 258:
                accept$258(this, obj);
                break;
            case 259:
                accept$259(this, obj);
                break;
            case 260:
                accept$260(this, obj);
                break;
            case 261:
                accept$261(this, obj);
                break;
            case 262:
                accept$262(this, obj);
                break;
            case 263:
                accept$263(this, obj);
                break;
            case 264:
                accept$264(this, obj);
                break;
            case 265:
                accept$265(this, obj);
                break;
            case 266:
                accept$266(this, obj);
                break;
            case 267:
                accept$267(this, obj);
                break;
            case 268:
                accept$268(this, obj);
                break;
            case 269:
                accept$269(this, obj);
                break;
            case 270:
                accept$270(this, obj);
                break;
            case 271:
                accept$271(this, obj);
                break;
            case 272:
                accept$272(this, obj);
                break;
            case 273:
                accept$273(this, obj);
                break;
            case 274:
                accept$274(this, obj);
                break;
            case 275:
                accept$275(this, obj);
                break;
            case 276:
                accept$276(this, obj);
                break;
            case 277:
                accept$277(this, obj);
                break;
            case 278:
                accept$278(this, obj);
                break;
            case 279:
                accept$279(this, obj);
                break;
            case 280:
                accept$280(this, obj);
                break;
            case 281:
                accept$281(this, obj);
                break;
            case 282:
                accept$282(this, obj);
                break;
            case 283:
                accept$283(this, obj);
                break;
            case 284:
                accept$284(this, obj);
                break;
            case 285:
                accept$285(this, obj);
                break;
            case 286:
                accept$286(this, obj);
                break;
            case 287:
                accept$287(this, obj);
                break;
            case 288:
                accept$288(this, obj);
                break;
            case 289:
                accept$289(this, obj);
                break;
            case 290:
                accept$290(this, obj);
                break;
            case 291:
                accept$291(this, obj);
                break;
            case 292:
                accept$292(this, obj);
                break;
            case 293:
                accept$293(this, obj);
                break;
            case 294:
                accept$294(this, obj);
                break;
            case 295:
                accept$295(this, obj);
                break;
            case 296:
                accept$296(this, obj);
                break;
            case 297:
                accept$297(this, obj);
                break;
            case 298:
                accept$298(this, obj);
                break;
            case 299:
                accept$299(this, obj);
                break;
            case 300:
                accept$300(this, obj);
                break;
            case 301:
                accept$301(this, obj);
                break;
            case 302:
                accept$302(this, obj);
                break;
            case 303:
                accept$303(this, obj);
                break;
            case 304:
                accept$304(this, obj);
                break;
            case 305:
                accept$305(this, obj);
                break;
            case 306:
                accept$306(this, obj);
                break;
            case 307:
                accept$307(this, obj);
                break;
            case 308:
                accept$308(this, obj);
                break;
            case 309:
                accept$309(this, obj);
                break;
            case 310:
                accept$310(this, obj);
                break;
            case 311:
                accept$311(this, obj);
                break;
            case 312:
                accept$312(this, obj);
                break;
            case 313:
                accept$313(this, obj);
                break;
            case 314:
                accept$314(this, obj);
                break;
            case 315:
                accept$315(this, obj);
                break;
            case 316:
                accept$316(this, obj);
                break;
            case 317:
                accept$317(this, obj);
                break;
            case 318:
                accept$318(this, obj);
                break;
            case 319:
                accept$319(this, obj);
                break;
            case 320:
                accept$320(this, obj);
                break;
            case 321:
                accept$321(this, obj);
                break;
            case 322:
                accept$322(this, obj);
                break;
            case 323:
                accept$323(this, obj);
                break;
            case 324:
                accept$324(this, obj);
                break;
            case 325:
                accept$325(this, obj);
                break;
            case 326:
                accept$326(this, obj);
                break;
            case 327:
                accept$327(this, obj);
                break;
            case 328:
                accept$328(this, obj);
                break;
            case 329:
                accept$329(this, obj);
                break;
            case 330:
                accept$330(this, obj);
                break;
            case 331:
                accept$331(this, obj);
                break;
            case 332:
                accept$332(this, obj);
                break;
            case 333:
                accept$333(this, obj);
                break;
            case 334:
                accept$334(this, obj);
                break;
            case 335:
                accept$335(this, obj);
                break;
            case 336:
                accept$336(this, obj);
                break;
            case 337:
                accept$337(this, obj);
                break;
            case 338:
                accept$338(this, obj);
                break;
            case 339:
                accept$339(this, obj);
                break;
            case 340:
                accept$340(this, obj);
                break;
            case 341:
                accept$341(this, obj);
                break;
            case 342:
                accept$342(this, obj);
                break;
            case 343:
                accept$343(this, obj);
                break;
            case 344:
                accept$344(this, obj);
                break;
            case 345:
                accept$345(this, obj);
                break;
            case 346:
                accept$346(this, obj);
                break;
            case 347:
                accept$347(this, obj);
                break;
            case 348:
                accept$348(this, obj);
                break;
            case 349:
                accept$349(this, obj);
                break;
            case 350:
                accept$350(this, obj);
                break;
            case 351:
                accept$351(this, obj);
                break;
            case 352:
                accept$352(this, obj);
                break;
            case 353:
                accept$353(this, obj);
                break;
            case 354:
                accept$354(this, obj);
                break;
            case 355:
                accept$355(this, obj);
                break;
            case 356:
                accept$356(this, obj);
                break;
            case 357:
                accept$357(this, obj);
                break;
            case 358:
                accept$358(this, obj);
                break;
            case 359:
                accept$359(this, obj);
                break;
            case 360:
                accept$360(this, obj);
                break;
            case 361:
                accept$361(this, obj);
                break;
            case 362:
                accept$362(this, obj);
                break;
            case 363:
                accept$363(this, obj);
                break;
            case 364:
                accept$364(this, obj);
                break;
            case 365:
                accept$365(this, obj);
                break;
            case 366:
                accept$366(this, obj);
                break;
            case 367:
                accept$367(this, obj);
                break;
            case 368:
                accept$368(this, obj);
                break;
            case 369:
                accept$369(this, obj);
                break;
            case 370:
                accept$370(this, obj);
                break;
            case 371:
                accept$371(this, obj);
                break;
            case 372:
                accept$372(this, obj);
                break;
            case 373:
                accept$373(this, obj);
                break;
            case 374:
                accept$374(this, obj);
                break;
            case 375:
                accept$375(this, obj);
                break;
            case 376:
                accept$376(this, obj);
                break;
            case 377:
                accept$377(this, obj);
                break;
            case 378:
                accept$378(this, obj);
                break;
            case 379:
                accept$379(this, obj);
                break;
            case 380:
                accept$380(this, obj);
                break;
            case 381:
                accept$381(this, obj);
                break;
            case 382:
                accept$382(this, obj);
                break;
            case 383:
                accept$383(this, obj);
                break;
            case 384:
                accept$384(this, obj);
                break;
            case 385:
                accept$385(this, obj);
                break;
            case 386:
                accept$386(this, obj);
                break;
            case 387:
                accept$387(this, obj);
                break;
            case 388:
                accept$388(this, obj);
                break;
            case 389:
                accept$389(this, obj);
                break;
            case 390:
                accept$390(this, obj);
                break;
            case 391:
                accept$391(this, obj);
                break;
            case 392:
                accept$392(this, obj);
                break;
            case 393:
                accept$393(this, obj);
                break;
            case 394:
                accept$394(this, obj);
                break;
            case 395:
                accept$395(this, obj);
                break;
            case 396:
                accept$396(this, obj);
                break;
            case 397:
                accept$397(this, obj);
                break;
            case 398:
                accept$398(this, obj);
                break;
            case 399:
                accept$399(this, obj);
                break;
            case 400:
                accept$400(this, obj);
                break;
            case 401:
                accept$401(this, obj);
                break;
            case 402:
                accept$402(this, obj);
                break;
            case 403:
                accept$403(this, obj);
                break;
            case 404:
                accept$404(this, obj);
                break;
            case 405:
                accept$405(this, obj);
                break;
            case 406:
                accept$406(this, obj);
                break;
            case 407:
                accept$407(this, obj);
                break;
            case 408:
                accept$408(this, obj);
                break;
            case 409:
                accept$409(this, obj);
                break;
            case 410:
                accept$410(this, obj);
                break;
            case 411:
                accept$411(this, obj);
                break;
            case 412:
                accept$412(this, obj);
                break;
            case 413:
                accept$413(this, obj);
                break;
            case 414:
                accept$414(this, obj);
                break;
            case 415:
                accept$415(this, obj);
                break;
            case 416:
                accept$416(this, obj);
                break;
            case 417:
                accept$417(this, obj);
                break;
            case 418:
                accept$418(this, obj);
                break;
            case 419:
                accept$419(this, obj);
                break;
            case 420:
                accept$420(this, obj);
                break;
            case 421:
                accept$421(this, obj);
                break;
            case 422:
                accept$422(this, obj);
                break;
            case 423:
                accept$423(this, obj);
                break;
            case 424:
                accept$424(this, obj);
                break;
            case 425:
                accept$425(this, obj);
                break;
            case 426:
                accept$426(this, obj);
                break;
            case 427:
                accept$427(this, obj);
                break;
            case 428:
                accept$428(this, obj);
                break;
            case 429:
                accept$429(this, obj);
                break;
            case 430:
                accept$430(this, obj);
                break;
            case 431:
                accept$431(this, obj);
                break;
            case 432:
                accept$432(this, obj);
                break;
            case 433:
                accept$433(this, obj);
                break;
            case 434:
                accept$434(this, obj);
                break;
            case 435:
                accept$435(this, obj);
                break;
            case 436:
                accept$436(this, obj);
                break;
        }
    }

    public static final void accept$271(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((MultiLinkVoiceChatRoomAnchorWidget) aConsumerS94S0100000_6.l0).Kj();
    }

    public static final void accept$286(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((C0CBH) aConsumerS94S0100000_6.l0).e = true;
    }

    public static final void accept$288(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((C0CB8) aConsumerS94S0100000_6.l0).h = true;
    }

    public static final void accept$301(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((CompositeDisposable) aConsumerS94S0100000_6.l0).clear();
    }

    public static final void accept$383(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((C0CBF) aConsumerS94S0100000_6.l0).d = true;
    }

    public static final void accept$393(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((C0CB9) aConsumerS94S0100000_6.l0).g = true;
    }

    public static final void accept$407(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((InterfaceC279930ArM) aConsumerS94S0100000_6.l0).onFailed();
    }

    public static final void accept$418(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((CompositeDisposable) aConsumerS94S0100000_6.l0).clear();
    }

    public static final void accept$423(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final void accept$424(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((Function1) aConsumerS94S0100000_6.l0).invoke(obj);
    }

    public static final void accept$434(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((C0CBG) aConsumerS94S0100000_6.l0).d = true;
    }

    public static final void accept$435(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((C0CBA) aConsumerS94S0100000_6.l0).g = true;
    }

    public AConsumerS94S0100000_6(Function1 function, int i) {
        this.$t = i;
        Intrinsics.checkNotNullParameter(function, "function");
        this.l0 = function;
    }

    public static final void accept$143(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        C0CBI anchorRtcManager = ((C312870C8c) aConsumerS94S0100000_6.l0).getAnchorRtcManager();
        if (anchorRtcManager != null) {
            anchorRtcManager.LIZLLL();
        }
    }

    public static final void accept$147(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        C0CBI c0cbiLJLJLJ = ((C0CB6) aConsumerS94S0100000_6.l0).LJLJLJ();
        if (c0cbiLJLJLJ != null) {
            c0cbiLJLJLJ.LIZLLL();
        }
    }

    public static final void accept$245(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((LinkPkInteractAudienceGuestWidget) aConsumerS94S0100000_6.l0).gd("leave_background_time_out");
    }

    public static final void accept$246(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((LinkPkInteractAudienceGuestWidget) aConsumerS94S0100000_6.l0).gd("leave_background_time_out");
    }

    public static final void accept$259(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((C0C57) aConsumerS94S0100000_6.l0).onEvent((C0BYY) obj);
    }

    public static final void accept$263(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        KtvSingerChangedEvent event = (KtvSingerChangedEvent) obj;
        Intrinsics.checkNotNullParameter(event, "event");
        ((MultiLinkVoiceChatRoomAnchorWidget) aConsumerS94S0100000_6.l0).Ij(event);
    }

    public static final void accept$265(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        LiveEvent event = (LiveEvent) obj;
        Intrinsics.checkNotNullParameter(event, "event");
        ((MultiLinkVoiceChatRoomAnchorWidget) aConsumerS94S0100000_6.l0).onEvent(event);
    }

    public static final void accept$266(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        C1483580obJ event = (C1483580obJ) obj;
        Intrinsics.checkNotNullParameter(event, "event");
        ((MultiLinkVoiceChatRoomAnchorWidget) aConsumerS94S0100000_6.l0).onEvent(event);
    }

    public static final void accept$267(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        C312210C5o event = (C312210C5o) obj;
        Intrinsics.checkNotNullParameter(event, "event");
        ((MultiLinkVoiceChatRoomAnchorWidget) aConsumerS94S0100000_6.l0).onEvent(event);
    }

    public static final void accept$268(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((MultiLinkVoiceChatRoomAnchorWidget) aConsumerS94S0100000_6.l0).onEvent((C0CCC) obj);
    }

    public static final void accept$269(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        C02IB event = (C02IB) obj;
        Intrinsics.checkNotNullParameter(event, "event");
        ((MultiLinkVoiceChatRoomAnchorWidget) aConsumerS94S0100000_6.l0).onEvent(event);
    }

    public static final void accept$273(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        C312210C5o event = (C312210C5o) obj;
        Intrinsics.checkNotNullParameter(event, "event");
        ((MultiLinkVoiceChatRoomGuestWidget) aConsumerS94S0100000_6.l0).onEvent(event);
    }

    public static final void accept$274(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        C314120CCx event = (C314120CCx) obj;
        Intrinsics.checkNotNullParameter(event, "event");
        ((MultiLinkVoiceChatRoomGuestWidget) aConsumerS94S0100000_6.l0).onEvent(event);
    }

    public static final void accept$275(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((MultiLinkVoiceChatRoomGuestWidget) aConsumerS94S0100000_6.l0).onEvent((C0CCC) obj);
    }

    public static final void accept$279(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((MultiLinkVoiceChatRoomGuestWidget) aConsumerS94S0100000_6.l0).onEvent((C04O3) obj);
    }

    public static final void accept$281(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        KtvSingerChangedEvent event = (KtvSingerChangedEvent) obj;
        Intrinsics.checkNotNullParameter(event, "event");
        ((MultiLinkVoiceChatRoomGuestWidget) aConsumerS94S0100000_6.l0).Pl(event);
    }

    public static final void accept$283(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        C314470CEg event = (C314470CEg) obj;
        Intrinsics.checkNotNullParameter(event, "event");
        ((MultiLinkVoiceChatRoomGuestWidget) aConsumerS94S0100000_6.l0).onEvent(event);
    }

    public static final void accept$284(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        LiveEvent event = (LiveEvent) obj;
        Intrinsics.checkNotNullParameter(event, "event");
        ((MultiLinkVoiceChatRoomGuestWidget) aConsumerS94S0100000_6.l0).onEvent(event);
    }

    public static final void accept$285(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        C1483580obJ event = (C1483580obJ) obj;
        Intrinsics.checkNotNullParameter(event, "event");
        ((MultiLinkVoiceChatRoomGuestWidget) aConsumerS94S0100000_6.l0).onEvent(event);
    }

    public static final void accept$287(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((C0CBH) aConsumerS94S0100000_6.l0).getClass();
        obj.getClass();
    }

    public static final void accept$304(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        C271440Adf c271440Adf = (C271440Adf) aConsumerS94S0100000_6.l0;
        int i = C271440Adf.J5;
        LiveVerticalViewPager liveVerticalViewPager = c271440Adf.v2;
        if (liveVerticalViewPager != null) {
            liveVerticalViewPager.requestDisallowInterceptTouchEvent(true);
        }
    }

    public static final void accept$334(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ExceptionUtils.handleException(((C286130B3g) aConsumerS94S0100000_6.l0).itemView.getContext(), (Throwable) obj);
    }

    public static final void accept$354(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        C02IB event = (C02IB) obj;
        Intrinsics.checkNotNullParameter(event, "event");
        ((KtvRoomAnchorWidget) aConsumerS94S0100000_6.l0).onEvent(event);
    }

    public static final void accept$357(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        KtvSingerChangedEvent event = (KtvSingerChangedEvent) obj;
        Intrinsics.checkNotNullParameter(event, "event");
        ((KtvRoomAnchorWidget) aConsumerS94S0100000_6.l0).tj(event);
    }

    public static final void accept$359(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        LiveEvent event = (LiveEvent) obj;
        Intrinsics.checkNotNullParameter(event, "event");
        ((KtvRoomAnchorWidget) aConsumerS94S0100000_6.l0).onEvent(event);
    }

    public static final void accept$360(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        C1483580obJ event = (C1483580obJ) obj;
        Intrinsics.checkNotNullParameter(event, "event");
        ((KtvRoomAnchorWidget) aConsumerS94S0100000_6.l0).onEvent(event);
    }

    public static final void accept$361(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        C312210C5o event = (C312210C5o) obj;
        Intrinsics.checkNotNullParameter(event, "event");
        ((KtvRoomAnchorWidget) aConsumerS94S0100000_6.l0).onEvent(event);
    }

    public static final void accept$362(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((KtvRoomAnchorWidget) aConsumerS94S0100000_6.l0).onEvent((C0CCC) obj);
    }

    public static final void accept$365(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        C314120CCx event = (C314120CCx) obj;
        Intrinsics.checkNotNullParameter(event, "event");
        ((KtvRoomGuestWidget) aConsumerS94S0100000_6.l0).onEvent(event);
    }

    public static final void accept$366(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((KtvRoomGuestWidget) aConsumerS94S0100000_6.l0).onEvent((C0CCC) obj);
    }

    public static final void accept$368(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        KtvSingerChangedEvent event = (KtvSingerChangedEvent) obj;
        Intrinsics.checkNotNullParameter(event, "event");
        ((KtvRoomGuestWidget) aConsumerS94S0100000_6.l0).Dl(event);
    }

    public static final void accept$370(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        C314470CEg event = (C314470CEg) obj;
        Intrinsics.checkNotNullParameter(event, "event");
        ((KtvRoomGuestWidget) aConsumerS94S0100000_6.l0).onEvent(event);
    }

    public static final void accept$371(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        LiveEvent event = (LiveEvent) obj;
        Intrinsics.checkNotNullParameter(event, "event");
        ((KtvRoomGuestWidget) aConsumerS94S0100000_6.l0).onEvent(event);
    }

    public static final void accept$372(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        C1483580obJ event = (C1483580obJ) obj;
        Intrinsics.checkNotNullParameter(event, "event");
        ((KtvRoomGuestWidget) aConsumerS94S0100000_6.l0).onEvent(event);
    }

    public static final void accept$373(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        C312210C5o event = (C312210C5o) obj;
        Intrinsics.checkNotNullParameter(event, "event");
        ((KtvRoomGuestWidget) aConsumerS94S0100000_6.l0).onEvent(event);
    }

    public static final void accept$375(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        KtvSingerChangedEvent event = (KtvSingerChangedEvent) obj;
        Intrinsics.checkNotNullParameter(event, "event");
        ((RealTimeChorusAnchorWidget) aConsumerS94S0100000_6.l0).xj(event);
    }

    public static final void accept$377(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        LiveEvent event = (LiveEvent) obj;
        Intrinsics.checkNotNullParameter(event, "event");
        ((RealTimeChorusAnchorWidget) aConsumerS94S0100000_6.l0).onEvent(event);
    }

    public static final void accept$378(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        C1483580obJ event = (C1483580obJ) obj;
        Intrinsics.checkNotNullParameter(event, "event");
        ((RealTimeChorusAnchorWidget) aConsumerS94S0100000_6.l0).onEvent(event);
    }

    public static final void accept$379(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((RealTimeChorusAnchorWidget) aConsumerS94S0100000_6.l0).onEvent((C0CCC) obj);
    }

    public static final void accept$380(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        C02IB event = (C02IB) obj;
        Intrinsics.checkNotNullParameter(event, "event");
        ((RealTimeChorusAnchorWidget) aConsumerS94S0100000_6.l0).onEvent(event);
    }

    public static final void accept$384(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((C0CBF) aConsumerS94S0100000_6.l0).getClass();
    }

    public static final void accept$387(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        C314470CEg event = (C314470CEg) obj;
        Intrinsics.checkNotNullParameter(event, "event");
        ((RealTimeChorusGuestWidget) aConsumerS94S0100000_6.l0).onEvent(event);
    }

    public static final void accept$388(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        LiveEvent event = (LiveEvent) obj;
        Intrinsics.checkNotNullParameter(event, "event");
        ((RealTimeChorusGuestWidget) aConsumerS94S0100000_6.l0).onEvent(event);
    }

    public static final void accept$389(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        C1483580obJ event = (C1483580obJ) obj;
        Intrinsics.checkNotNullParameter(event, "event");
        ((RealTimeChorusGuestWidget) aConsumerS94S0100000_6.l0).onEvent(event);
    }

    public static final void accept$390(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        C314120CCx event = (C314120CCx) obj;
        Intrinsics.checkNotNullParameter(event, "event");
        ((RealTimeChorusGuestWidget) aConsumerS94S0100000_6.l0).onEvent(event);
    }

    public static final void accept$391(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((RealTimeChorusGuestWidget) aConsumerS94S0100000_6.l0).onEvent((C0CCC) obj);
    }

    public static final void accept$395(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((C276200AlL) aConsumerS94S0100000_6.l0).d.setValue(new HashMap());
    }

    public static final void accept$397(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((C276200AlL) aConsumerS94S0100000_6.l0).d.setValue(new HashMap());
    }

    public static final void accept$422(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ExceptionUtils.handleException(((C0B2H) aConsumerS94S0100000_6.l0).itemView.getContext(), (Throwable) obj);
    }

    public static final void accept$433(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((C0CBG) aConsumerS94S0100000_6.l0).getClass();
    }

    public static final void accept$66(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((InteractAudienceGuestWidget) aConsumerS94S0100000_6.l0).gd("leave_background_time_out");
    }

    public static final void accept$67(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((InteractAudienceGuestWidget) aConsumerS94S0100000_6.l0).gd("leave_background_time_out");
    }

    public static final void accept$72(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((C0BZ8) aConsumerS94S0100000_6.l0).n.lambda$put$1("data_interact_number_dot_show", "");
    }

    public static final void accept$77(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((C293240BUp) aConsumerS94S0100000_6.l0).f.lambda$put$1("data_interact_number_dot_show", "");
    }

    public static final void accept$85(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((C0BZM) ((C0BZG) aConsumerS94S0100000_6.l0).LIZIZ).CV();
    }

    public AConsumerS94S0100000_6(CompositeDisposable compositeDisposable, int i) {
        this.$t = i;
        if (301 - i != 0) {
            this.l0 = compositeDisposable;
        } else {
            this.l0 = compositeDisposable;
        }
    }

    public static final void accept$0(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        C294400BZb c294400BZb = (C294400BZb) aConsumerS94S0100000_6.l0;
        c294400BZb.getClass();
        SimpleDateFormat simpleDateFormat = C1472505iq.LIZ;
        C1472505iq.LIZIZ(c294400BZb.getContext(), (C12M5) obj, R.string.__res_0x7f119be0, "video_live_link");
    }

    public static final void accept$101(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        Throwable th = (Throwable) obj;
        ALogger.e("VideoAudioPermissionSwitchDialog", "updateSetting openGuestLinkAutoSilence", th);
        ExceptionUtils.handleException(((C0B1Q) aConsumerS94S0100000_6.l0).getContext(), th);
    }

    public static final void accept$102(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        Throwable th = (Throwable) obj;
        ALogger.e("VideoAudioPermissionSwitchDialog", "updateSetting switch_camera", th);
        ExceptionUtils.handleException(((C0B1Q) aConsumerS94S0100000_6.l0).getContext(), th);
    }

    public static final void accept$103(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        Throwable th = (Throwable) obj;
        ALogger.e("VideoAudioPermissionSwitchDialog", "updateSetting default_camera_control", th);
        ExceptionUtils.handleException(((C0B1Q) aConsumerS94S0100000_6.l0).getContext(), th);
    }

    public static final void accept$12(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        C304780BqL c304780BqL = (C304780BqL) aConsumerS94S0100000_6.l0;
        InterfaceC1450420njp interfaceC1450420njp = c304780BqL.r;
        if (interfaceC1450420njp != null) {
            interfaceC1450420njp.broadcastFloatWindowManager().LJ(c304780BqL.getContext());
        }
    }

    public static final void accept$13(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        C304780BqL c304780BqL = (C304780BqL) aConsumerS94S0100000_6.l0;
        c304780BqL.getClass();
        if (obj instanceof LiveEvent) {
            c304780BqL.onEvent((LiveEvent) obj);
        }
    }

    public static final void accept$171(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        C316200CKx c316200CKx = (C316200CKx) aConsumerS94S0100000_6.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("chorus state change isOpen ");
        sb.append(obj);
        c316200CKx.LJJZ(StringBuilderCache.release(sb));
    }

    public static final void accept$174(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        int i;
        if (((Boolean) obj).booleanValue()) {
            i = 4;
        } else {
            i = 3;
        }
        C0CBI anchorRtcManager = ((MultiLinkVideoTalkRoomAnchorWidget) aConsumerS94S0100000_6.l0).getAnchorRtcManager();
        if (anchorRtcManager != null) {
            anchorRtcManager.LJJIJL(i, "currentUserSingerChanged");
        }
    }

    public static final void accept$175(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        Boolean bool = (Boolean) obj;
        MultiLinkVideoTalkRoomAnchorWidget multiLinkVideoTalkRoomAnchorWidget = (MultiLinkVideoTalkRoomAnchorWidget) aConsumerS94S0100000_6.l0;
        Intrinsics.checkNotNull(bool);
        multiLinkVideoTalkRoomAnchorWidget.Dj(bool.booleanValue());
    }

    public static final void accept$177(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        int i;
        if (((Boolean) obj).booleanValue()) {
            i = 4;
        } else {
            i = 3;
        }
        C0CBI c0cbiLLZ = ((MultiLinkVideoTalkRoomGuestWidget) aConsumerS94S0100000_6.l0).LLZ();
        if (c0cbiLLZ != null) {
            c0cbiLLZ.LJJIJL(i, "currentUserSingerChanged");
        }
    }

    public static final void accept$178(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        Boolean bool = (Boolean) obj;
        MultiLinkVideoTalkRoomGuestWidget multiLinkVideoTalkRoomGuestWidget = (MultiLinkVideoTalkRoomGuestWidget) aConsumerS94S0100000_6.l0;
        Intrinsics.checkNotNull(bool);
        multiLinkVideoTalkRoomGuestWidget.vm(bool.booleanValue());
    }

    public static final void accept$184(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        InteractBeautyPreviewDialog interactBeautyPreviewDialog = (InteractBeautyPreviewDialog) aConsumerS94S0100000_6.l0;
        if (!interactBeautyPreviewDialog.temp2AudioShowMode && interactBeautyPreviewDialog.isSelfOnline && obj != VideoShowMode.VIDEO) {
            interactBeautyPreviewDialog.dismissAllowingStateLoss();
        }
    }

    public static final void accept$254(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        C0C5J c0c5j = (C0C5J) aConsumerS94S0100000_6.l0;
        if (c0c5j.F) {
            c0c5j.F = false;
            C0C57 c0c57 = c0c5j.i;
            if (c0c57 != null && !c0c5j.l) {
                c0c57.LJJLIIIJ();
            }
        }
    }

    public static final void accept$256(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((C0C57) aConsumerS94S0100000_6.l0).getClass();
        C0C7H.LJIIJ().LJIILL(0);
        C0C57.LL("none", "");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void accept$257(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        C0C57 c0c57 = (C0C57) aConsumerS94S0100000_6.l0;
        c0c57.getClass();
        VideoRoomPreApplyLinkUtils.INSTANCE.updatePrepareApplyListData((PrepareApplyListData) ((C1430760nE7) obj).data);
        ((C0C5B) c0c57.getViewInterface()).a11(false);
        c0c57.A = false;
    }

    public static final void accept$261(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        int i;
        if (((Boolean) obj).booleanValue()) {
            i = 4;
        } else {
            i = 3;
        }
        C0CBI c0cbi = ((MultiLinkVoiceChatRoomAnchorWidget) aConsumerS94S0100000_6.l0).K;
        if (c0cbi != null) {
            c0cbi.LJJIJL(i, "currentUserSingerChanged");
        }
    }

    public static final void accept$264(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        Boolean bool = (Boolean) obj;
        C0CBI c0cbiRtcManger = ((MultiLinkVoiceChatRoomAnchorWidget) aConsumerS94S0100000_6.l0).rtcManger();
        if (c0cbiRtcManger != null) {
            Intrinsics.checkNotNull(bool);
            c0cbiRtcManger.LJIJJLI(bool.booleanValue());
        }
    }

    public static final void accept$270(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        Boolean bool = (Boolean) obj;
        MultiLinkVoiceChatRoomAnchorWidget multiLinkVoiceChatRoomAnchorWidget = (MultiLinkVoiceChatRoomAnchorWidget) aConsumerS94S0100000_6.l0;
        Intrinsics.checkNotNull(bool);
        multiLinkVoiceChatRoomAnchorWidget.vj(bool.booleanValue());
    }

    public static final void accept$278(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        int i;
        if (((Boolean) obj).booleanValue()) {
            i = 4;
        } else {
            i = 3;
        }
        C0CBI c0cbiLLZ = ((MultiLinkVoiceChatRoomGuestWidget) aConsumerS94S0100000_6.l0).LLZ();
        if (c0cbiLLZ != null) {
            c0cbiLLZ.LJJIJL(i, "currentUserSingerChanged");
        }
    }

    public static final void accept$280(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        Boolean bool = (Boolean) obj;
        MultiLinkVoiceChatRoomGuestWidget multiLinkVoiceChatRoomGuestWidget = (MultiLinkVoiceChatRoomGuestWidget) aConsumerS94S0100000_6.l0;
        Intrinsics.checkNotNull(bool);
        multiLinkVoiceChatRoomGuestWidget.Cl(bool.booleanValue());
    }

    public static final void accept$282(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        Boolean bool = (Boolean) obj;
        C0CBI c0cbiRtcManger = ((MultiLinkVoiceChatRoomGuestWidget) aConsumerS94S0100000_6.l0).rtcManger();
        if (c0cbiRtcManger != null) {
            Intrinsics.checkNotNull(bool);
            c0cbiRtcManger.LJIJJLI(bool.booleanValue());
        }
    }

    public static final void accept$307(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        C271440Adf c271440Adf = (C271440Adf) aConsumerS94S0100000_6.l0;
        int i = C271440Adf.J5;
        c271440Adf.getClass();
        if (obj != null) {
            C277830Any.LJII("onRecommendLoadRetryEvent is called.");
            c271440Adf.wW(LoadMoreTrigger.RECOMMEND_LOAD_RETRY_TRIGGER.getSource(), false);
        }
    }

    public static final void accept$316(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        C0B2A c0b2a;
        C271440Adf c271440Adf = (C271440Adf) aConsumerS94S0100000_6.l0;
        ClearScreenEvent clearScreenEvent = (ClearScreenEvent) obj;
        if (c271440Adf.x2 != null && (c0b2a = c271440Adf.H2) != null) {
            c0b2a.LJIIIZ(clearScreenEvent.cleared);
        }
        LiveUserBehaviorComponent liveUserBehaviorComponent = c271440Adf.b1;
        if (liveUserBehaviorComponent != null) {
            liveUserBehaviorComponent.onClearScreen(clearScreenEvent.cleared);
        }
    }

    public static final void accept$323(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        C0B2A c0b2a;
        C271440Adf c271440Adf = (C271440Adf) aConsumerS94S0100000_6.l0;
        int i = C271440Adf.J5;
        c271440Adf.getClass();
        obj.getClass();
        if (c271440Adf.x2 != null && (c0b2a = c271440Adf.H2) != null) {
            c0b2a.LJIIIZ(false);
        }
    }

    public static final void accept$340(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((AbstractC293640BWd) ((C293670BWg) aConsumerS94S0100000_6.l0).LIZJ).AV(((Long) obj).intValue());
    }

    public static final void accept$341(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ALogger.stacktrace(6, ((C293670BWg) aConsumerS94S0100000_6.l0).LIZIZ, ((Throwable) obj).getStackTrace());
    }

    public static final void accept$356(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        Boolean bool = (Boolean) obj;
        KtvRoomAnchorWidget ktvRoomAnchorWidget = (KtvRoomAnchorWidget) aConsumerS94S0100000_6.l0;
        Intrinsics.checkNotNull(bool);
        ktvRoomAnchorWidget.jj(bool.booleanValue());
    }

    public static final void accept$358(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        Boolean bool = (Boolean) obj;
        C0CBI c0cbiRtcManger = ((KtvRoomAnchorWidget) aConsumerS94S0100000_6.l0).rtcManger();
        Intrinsics.checkNotNull(bool);
        c0cbiRtcManger.LJIJJLI(bool.booleanValue());
    }

    public static final void accept$367(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        Boolean bool = (Boolean) obj;
        KtvRoomGuestWidget ktvRoomGuestWidget = (KtvRoomGuestWidget) aConsumerS94S0100000_6.l0;
        Intrinsics.checkNotNull(bool);
        ktvRoomGuestWidget.tl(bool.booleanValue());
    }

    public static final void accept$369(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((KtvRoomGuestWidget) aConsumerS94S0100000_6.l0).rtcManger().LJIJJLI(((Boolean) obj).booleanValue());
    }

    public static final void accept$374(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        Boolean bool = (Boolean) obj;
        RealTimeChorusAnchorWidget realTimeChorusAnchorWidget = (RealTimeChorusAnchorWidget) aConsumerS94S0100000_6.l0;
        Intrinsics.checkNotNull(bool);
        realTimeChorusAnchorWidget.oj(bool.booleanValue());
    }

    public static final void accept$376(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        Boolean bool = (Boolean) obj;
        C0CBI c0cbiRtcManger = ((RealTimeChorusAnchorWidget) aConsumerS94S0100000_6.l0).rtcManger();
        if (c0cbiRtcManger != null) {
            Intrinsics.checkNotNull(bool);
            c0cbiRtcManger.LJIJJLI(bool.booleanValue());
        }
    }

    public static final void accept$385(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        Boolean bool = (Boolean) obj;
        RealTimeChorusGuestWidget realTimeChorusGuestWidget = (RealTimeChorusGuestWidget) aConsumerS94S0100000_6.l0;
        Intrinsics.checkNotNull(bool);
        realTimeChorusGuestWidget.xl(bool.booleanValue());
    }

    public static final void accept$386(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        C0CBI c0cbiRtcManger = ((RealTimeChorusGuestWidget) aConsumerS94S0100000_6.l0).rtcManger();
        if (c0cbiRtcManger != null) {
            c0cbiRtcManger.LJIJJLI(zBooleanValue);
        }
    }

    public static final void accept$403(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        Handler handler = (Handler) aConsumerS94S0100000_6.l0;
        ExtraResponse extraResponse = (ExtraResponse) obj;
        if (handler != null) {
            Message messageObtainMessage = handler.obtainMessage(26);
            messageObtainMessage.obj = extraResponse.LIZJ;
            handler.sendMessage(messageObtainMessage);
        }
    }

    public static final void accept$404(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        Handler handler = (Handler) aConsumerS94S0100000_6.l0;
        if (handler != null) {
            Message messageObtainMessage = handler.obtainMessage(26);
            messageObtainMessage.obj = obj;
            handler.sendMessage(messageObtainMessage);
        }
    }

    public static final void accept$405(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        Handler handler = (Handler) aConsumerS94S0100000_6.l0;
        if (handler != null) {
            Message messageObtainMessage = handler.obtainMessage(25);
            messageObtainMessage.obj = obj;
            handler.sendMessage(messageObtainMessage);
        }
    }

    public static final void accept$412(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        Throwable it = (Throwable) obj;
        SingleEmitter singleEmitter = (SingleEmitter) aConsumerS94S0100000_6.l0;
        Intrinsics.checkExpressionValueIsNotNull(it, "it");
        if (singleEmitter != null && !singleEmitter.isDisposed()) {
            singleEmitter.tryOnError(it);
        }
    }

    public static final void accept$420(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        C305220Br3 c305220Br3 = (C305220Br3) aConsumerS94S0100000_6.l0;
        c305220Br3.d.LIZJ();
        c305220Br3.d.setVisibility(0);
        ALogger.e("ActivityFeedFragment", (Throwable) obj);
    }

    public static final void accept$421(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        C0B2H c0b2h = (C0B2H) aConsumerS94S0100000_6.l0;
        c0b2h.getClass();
        if (((Boolean) obj).booleanValue() && c0b2h.a) {
            c0b2h.m2(c0b2h.p, new HashMap());
        }
    }

    public static final void accept$43(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        Integer numLJI = C309430Bxq.LJI();
        if (numLJI != null && numLJI.intValue() == 7 && obj != null) {
            ((DigitAvatarCameraPositionController) aConsumerS94S0100000_6.l0).LIZIZ();
        }
    }

    public static final void accept$431(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        C278750ApS c278750ApS = (C278750ApS) aConsumerS94S0100000_6.l0;
        C278780ApV c278780ApV = (C278780ApV) obj;
        c278750ApS.LIZ = false;
        InterfaceC278760ApT interfaceC278760ApT = c278750ApS.LIZIZ;
        if (interfaceC278760ApT != null) {
            interfaceC278760ApT.LIZIZ(c278780ApV);
            c278750ApS.LIZIZ = null;
        }
    }

    public static final void accept$432(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        C278750ApS c278750ApS = (C278750ApS) aConsumerS94S0100000_6.l0;
        Throwable th = (Throwable) obj;
        c278750ApS.LIZ = false;
        InterfaceC278760ApT interfaceC278760ApT = c278750ApS.LIZIZ;
        if (interfaceC278760ApT != null) {
            interfaceC278760ApT.LIZ(th);
            c278750ApS.LIZIZ = null;
        }
    }

    public static final void accept$436(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        Handler handler = (Handler) aConsumerS94S0100000_6.l0;
        if (handler != null) {
            Message messageObtainMessage = handler.obtainMessage(32);
            messageObtainMessage.obj = obj;
            handler.sendMessage(messageObtainMessage);
        }
    }

    public static final void accept$81(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        ((C0BSU) aConsumerS94S0100000_6.l0).w.setVisibility(8);
        ALogger.d("ttlive_link", "updatePaymentModeSetting");
    }

    public AConsumerS94S0100000_6(C0BZG c0bzg, int i) {
        this.$t = i;
        if (84 - i != 0) {
            this.l0 = c0bzg;
        } else {
            this.l0 = c0bzg;
        }
    }

    public static final void accept$152(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        C0Q7A c0q7a = (C0Q7A) aConsumerS94S0100000_6.l0;
        c0q7a.getClass();
        if (((Boolean) obj).booleanValue()) {
            if (UIUtils.isViewVisible(c0q7a.j)) {
                c0q7a.f = true;
                C310470BzW.LIZ(c0q7a.F, false);
                return;
            }
            return;
        }
        if (!UIUtils.isViewVisible(c0q7a.j) && c0q7a.f) {
            C310470BzW.LIZ(c0q7a.F, true);
        }
        c0q7a.f = false;
    }

    public static final void accept$21(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        Collection collection = ((C288390BBy) obj).LIZIZ;
        if (collection != null) {
            ((PreviewTaskWidget) aConsumerS94S0100000_6.l0).getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("fetch");
            sb.append(": ");
            sb.append(CollectionsKt___CollectionsKt.joinToString$default(collection, null, "[", "]", 0, null, null, 57, null));
            ALogger.d("PreviewTaskWidget", StringBuilderCache.release(sb));
        }
    }

    public static final void accept$258(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        C0C57 c0c57 = (C0C57) aConsumerS94S0100000_6.l0;
        ((C0C5B) c0c57.getViewInterface()).a11(true);
        VideoRoomPreApplyLinkUtils.INSTANCE.updatePrepareApplyListData(null);
        ALogger.d("preLoadPreApplyListData", ((Throwable) obj).toString());
        c0c57.A = false;
    }

    public static final void accept$262(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        MultiLinkVoiceChatRoomAnchorWidget multiLinkVoiceChatRoomAnchorWidget = (MultiLinkVoiceChatRoomAnchorWidget) aConsumerS94S0100000_6.l0;
        if (multiLinkVoiceChatRoomAnchorWidget.isViewValid) {
            Disposable disposable = multiLinkVoiceChatRoomAnchorWidget.g1;
            Intrinsics.checkNotNull(disposable);
            if (!disposable.isDisposed()) {
                C310290BzE c310290BzE = ((MultiLinkVoiceChatRoomAnchorWidget) aConsumerS94S0100000_6.l0).P0;
                Intrinsics.checkNotNull(c310290BzE);
                int iLIZJ = ((MultiLinkVoiceChatRoomAnchorWidget) aConsumerS94S0100000_6.l0).Ch().LIZJ();
                c310290BzE.getClass();
                C310290BzE.LJJIII(iLIZJ);
            }
        }
    }

    public static final void accept$302(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        C271440Adf c271440Adf = (C271440Adf) aConsumerS94S0100000_6.l0;
        Boolean bool = (Boolean) obj;
        int i = C271440Adf.J5;
        c271440Adf.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("liveLandSlideContext is data ready ");
        sb.append(bool);
        String msg = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(msg, "msg");
        C279780Ar7.LIZJ(msg, "LiveLandScapeSlideExtUtil");
        if (bool.booleanValue()) {
            c271440Adf.BW();
        }
    }

    public static final void accept$313(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        C271440Adf c271440Adf = (C271440Adf) aConsumerS94S0100000_6.l0;
        C275920Akt c275920Akt = (C275920Akt) obj;
        int i = C271440Adf.J5;
        c271440Adf.getClass();
        if (C275930Aku.LIZ.getValue().booleanValue()) {
            boolean zLIZJ = LongPressGuideHelper.LIZJ(c275920Akt.LIZ, c271440Adf.y2, c275920Akt.LIZIZ, null, c275920Akt.LIZJ);
            Function1<? super Boolean, Unit> function1 = c275920Akt.LIZLLL;
            if (function1 != null) {
                function1.invoke(Boolean.valueOf(zLIZJ));
            }
        }
    }

    public static final void accept$314(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        C271440Adf c271440Adf = (C271440Adf) aConsumerS94S0100000_6.l0;
        C273850AhY c273850AhY = (C273850AhY) obj;
        int i = C271440Adf.J5;
        if (c273850AhY != null) {
            c271440Adf.getClass();
            if (c273850AhY.LIZ) {
                Bundle bundle = new Bundle();
                bundle.putBoolean("is_click_more_live_to_live_tab_save", true);
                c271440Adf.G6(c271440Adf.getArguments(), bundle);
            }
        }
        LiveMultiTabHandler.LJIIZILJ(c273850AhY, c271440Adf.getArguments());
    }

    public static final void accept$324(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        long j;
        C271440Adf c271440Adf = (C271440Adf) aConsumerS94S0100000_6.l0;
        if (c271440Adf.H2 != null) {
            if (c271440Adf.getArguments() != null) {
                j = c271440Adf.getArguments().getLong("live.intent.extra.ROOM_ID");
            } else {
                j = 0;
            }
            c271440Adf.H2.LIZLLL(j);
        }
    }

    public static final void accept$325(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        C271440Adf c271440Adf = (C271440Adf) aConsumerS94S0100000_6.l0;
        C275940Akv c275940Akv = (C275940Akv) obj;
        int i = C271440Adf.J5;
        if (c271440Adf.getActivity() != null && c275940Akv != null && c275940Akv.LIZ != null) {
            c271440Adf.getActivity().finish();
            if (ServiceManager.getService(IRechargeServiceExternal.class) != null) {
                ((C1407960mdL) ((IRechargeServiceExternal) ServiceManager.getService(IRechargeServiceExternal.class)).getCJExternalService()).LIZ();
            }
            c275940Akv.LIZ.invoke();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void accept$338(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        C293410BVg c293410BVg = (C293410BVg) aConsumerS94S0100000_6.l0;
        C1430760nE7 c1430760nE7 = (C1430760nE7) obj;
        if (c1430760nE7 != null) {
            c293410BVg.getClass();
            T t2 = c1430760nE7.data;
            if (t2 != 0) {
                AnchorLinkmicUserSettings anchorLinkmicUserSettings = ((C0ARH) t2).LIZ;
                PluginProperty<Boolean> pluginProperty = LivePluginProperties.MEDIA_ANCHOR_LINK_IS_TURN_ON;
                Boolean boolValueOf = Boolean.valueOf(anchorLinkmicUserSettings.isTurnOn);
                pluginProperty.getClass();
                C289910BHu.LJ(pluginProperty, boolValueOf);
            }
        }
        c293410BVg.f.setChecked(LivePluginProperties.MEDIA_ANCHOR_LINK_IS_TURN_ON.LIZ().booleanValue());
    }

    public static final void accept$351(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        KtvVideoModeSettingDialog ktvVideoModeSettingDialog = (KtvVideoModeSettingDialog) aConsumerS94S0100000_6.l0;
        Boolean bool = Boolean.TRUE;
        ktvVideoModeSettingDialog.selfIsSinger = Intrinsics.areEqual(obj, bool);
        if (Intrinsics.areEqual(obj, bool)) {
            ALogger.w("ttlive_link_video", "restoreSurfaceView when become singer");
            ((KtvVideoModeSettingDialog) aConsumerS94S0100000_6.l0).restoreSurfaceView();
        }
    }

    public static final void accept$355(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        KtvRoomAnchorWidget ktvRoomAnchorWidget = (KtvRoomAnchorWidget) aConsumerS94S0100000_6.l0;
        if (ktvRoomAnchorWidget.isViewValid) {
            Disposable disposable = ktvRoomAnchorWidget.H0;
            Intrinsics.checkNotNull(disposable);
            if (!disposable.isDisposed()) {
                KtvRoomAnchorWidget ktvRoomAnchorWidget2 = (KtvRoomAnchorWidget) aConsumerS94S0100000_6.l0;
                if (ktvRoomAnchorWidget2.f6769X != null) {
                    C310290BzE.LJJIII(ktvRoomAnchorWidget2.Ch().LIZJ());
                }
            }
        }
    }

    public static final void accept$381(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        RealTimeChorusAnchorWidget realTimeChorusAnchorWidget = (RealTimeChorusAnchorWidget) aConsumerS94S0100000_6.l0;
        if (realTimeChorusAnchorWidget.isViewValid) {
            Disposable disposable = realTimeChorusAnchorWidget.H0;
            Intrinsics.checkNotNull(disposable);
            if (!disposable.isDisposed()) {
                RealTimeChorusAnchorWidget realTimeChorusAnchorWidget2 = (RealTimeChorusAnchorWidget) aConsumerS94S0100000_6.l0;
                if (realTimeChorusAnchorWidget2.f6800X != null) {
                    C310290BzE.LJJIII(realTimeChorusAnchorWidget2.Ch().LIZJ());
                }
            }
        }
    }

    public static final void accept$396(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        C276200AlL c276200AlL = (C276200AlL) aConsumerS94S0100000_6.l0;
        C288390BBy c288390BBy = (C288390BBy) obj;
        c276200AlL.getClass();
        if (!Lists.isEmpty(c288390BBy.LIZIZ)) {
            HashMap map = new HashMap();
            for (T t2 : c288390BBy.LIZIZ) {
                map.put(String.valueOf(t2.LIZ), t2);
            }
            c276200AlL.d.setValue(map);
        }
    }

    public static final void accept$406(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        C276210AlM c276210AlM;
        InterfaceC279930ArM interfaceC279930ArM = (InterfaceC279930ArM) aConsumerS94S0100000_6.l0;
        C288390BBy c288390BBy = (C288390BBy) obj;
        if (!Lists.isEmpty(c288390BBy.LIZIZ) && (c276210AlM = (C276210AlM) c288390BBy.LIZIZ.get(0)) != null) {
            interfaceC279930ArM.onSuccess(c276210AlM.LIZIZ);
        } else {
            interfaceC279930ArM.onFailed();
        }
    }

    public static final void accept$425(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        C271790AeE c271790AeE = (C271790AeE) aConsumerS94S0100000_6.l0;
        Boolean bool = (Boolean) obj;
        c271790AeE.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("liveLandSlideContext is data ready ");
        sb.append(bool);
        String msg = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(msg, "msg");
        C279780Ar7.LIZJ(msg, "LiveLandScapeSlideExtUtil");
        if (bool.booleanValue()) {
            ((InterfaceC272500AfN) c271790AeE.c.LIZ(InterfaceC272500AfN.class)).IR0();
        }
    }

    public static final void accept$428(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        boolean z;
        C279570Aqm c279570Aqm = (C279570Aqm) aConsumerS94S0100000_6.l0;
        Throwable e = (Throwable) obj;
        c279570Aqm.getClass();
        C277840Anz c277840Anz = C277830Any.LIZ;
        Intrinsics.checkNotNullParameter(e, "e");
        ALogger.e("InnerFeedEmptyRecommendGuideUtil", "RandomAccess loadMoreForRecommend common load error", e);
        FeedExtra feedExtra = c279570Aqm.x;
        ILoadMore.ILoadMoreCallback iLoadMoreCallback = c279570Aqm.H;
        if (iLoadMoreCallback != null) {
            if (C277830Any.LIZIZ(c279570Aqm.I)) {
                if (c279570Aqm.w && feedExtra != null) {
                    z = feedExtra.hasMore;
                } else {
                    z = true;
                }
            } else if (feedExtra != null) {
                z = feedExtra.hasMore;
            } else {
                z = c279570Aqm.w;
            }
            iLoadMoreCallback.onError(e, z);
        }
        c279570Aqm.D = false;
    }

    public static final void accept$430(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        boolean z;
        C279570Aqm c279570Aqm = (C279570Aqm) aConsumerS94S0100000_6.l0;
        Throwable th = (Throwable) obj;
        c279570Aqm.getClass();
        if (th != null) {
            ALogger.e("TopListRequest", th);
        }
        c279570Aqm.D = false;
        c279570Aqm.f1366m = false;
        FeedExtra feedExtra = c279570Aqm.x;
        ILoadMore.ILoadMoreCallback iLoadMoreCallback = c279570Aqm.H;
        if (iLoadMoreCallback != null) {
            if (C277830Any.LIZIZ(c279570Aqm.I)) {
                if (c279570Aqm.w && feedExtra != null) {
                    z = feedExtra.hasMore;
                } else {
                    z = true;
                }
            } else if (feedExtra != null) {
                z = feedExtra.hasMore;
            } else {
                z = c279570Aqm.w;
            }
            iLoadMoreCallback.onError(th, z);
        }
    }

    public static final void accept$52(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        VideoShowMode videoShowMode = (VideoShowMode) obj;
        C314780CFl c314780CFl = (C314780CFl) aConsumerS94S0100000_6.l0;
        Intrinsics.checkNotNull(videoShowMode);
        C311320C2d.q.getClass();
        C311320C2d c311320C2dLIZ = C310650Bzo.LIZ();
        boolean z = false;
        if (c311320C2dLIZ != null) {
            boolean z2 = c311320C2dLIZ.o;
            c311320C2dLIZ.o = false;
            if (z2) {
                z = true;
            }
        }
        VideoShowMode videoShowMode2 = c314780CFl.LIZIZ;
        if (videoShowMode2 != videoShowMode) {
            c314780CFl.LIZLLL(videoShowMode2);
            c314780CFl.LIZIZ = videoShowMode;
            C314780CFl.LJFF(c314780CFl, videoShowMode, z, null, null, 8);
        }
    }

    public static final void accept$65(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        View view;
        C309570By4 c309570By4;
        View view2;
        LiveEvent liveEvent = (LiveEvent) obj;
        if (liveEvent != null) {
            InteractAudienceGuestWidget interactAudienceGuestWidget = (InteractAudienceGuestWidget) aConsumerS94S0100000_6.l0;
            int action = liveEvent.getAction();
            if (action != 30) {
                if (action == 31 && (c309570By4 = interactAudienceGuestWidget.D) != null && (view2 = c309570By4.d) != null) {
                    view2.setVisibility(8);
                    return;
                }
                return;
            }
            C309570By4 c309570By42 = interactAudienceGuestWidget.D;
            if (c309570By42 == null || (view = c309570By42.d) == null) {
                return;
            }
            view.setVisibility(0);
        }
    }

    public static final void accept$73(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) throws Resources.NotFoundException {
        DATA data;
        C0BZ8 c0bz8 = (C0BZ8) aConsumerS94S0100000_6.l0;
        ExtraResponse extraResponse = (ExtraResponse) obj;
        c0bz8.getClass();
        if (extraResponse != null && (data = extraResponse.LIZJ) != 0 && CollectionUtils.isEmpty(((PlayerInfoListData) data).getPlayerInfo())) {
            c0bz8.h.getClass();
            c0bz8.f.setCurrentItem(1);
        }
    }

    public static final void accept$74(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) throws JSONException {
        int itemCount;
        C0BZF c0bzf = (C0BZF) aConsumerS94S0100000_6.l0;
        c0bzf.getClass();
        JSONObject jSONObject = new JSONObject();
        C849740XEz c849740XEz = c0bzf.g;
        if (c849740XEz == null) {
            itemCount = 0;
        } else {
            itemCount = c849740XEz.getItemCount();
        }
        jSONObject.put("audience", String.valueOf(itemCount));
        C295190Bas.LJIIIIZZ("invite", jSONObject, c0bzf.l);
    }

    public static final void accept$79(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        C0BSU c0bsu = (C0BSU) aConsumerS94S0100000_6.l0;
        c0bsu.getClass();
        int i = ((C304610Bq4) obj).LIZ;
        if (i == 14) {
            c0bsu.j.setChecked(true);
            c0bsu.g.setVisibility(0);
        } else {
            if (i != 15) {
                return;
            }
            c0bsu.j.setChecked(false);
            c0bsu.g.setVisibility(4);
        }
    }

    public static final void accept$84(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        DATA data;
        C0BZG c0bzg = (C0BZG) aConsumerS94S0100000_6.l0;
        ExtraResponse extraResponse = (ExtraResponse) obj;
        c0bzg.getClass();
        if (extraResponse != null && (data = extraResponse.LIZJ) != 0 && ((PlayerInfoListData) data).getPlayerInfo() != null) {
            ((C0BZM) c0bzg.LIZIZ).EV(ModelXCastToKt.castToRealModelList(((PlayerInfoListData) extraResponse.LIZJ).getPlayerInfo()));
        }
    }

    public AConsumerS94S0100000_6(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void accept$144(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        C0CAV c0cavLJ;
        int iIntValue = ((Number) obj).intValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CurrentStrategyId onValueChanged ");
        sb.append(iIntValue);
        sb.append("isEnable : ");
        sb.append(C0PP1.LJ(iIntValue));
        ALogger.d("SpatialAudio_audio_talk_context", StringBuilderCache.release(sb));
        C0CBI anchorRtcManager = ((C312870C8c) aConsumerS94S0100000_6.l0).getAnchorRtcManager();
        if (anchorRtcManager != null) {
            anchorRtcManager.LIZJ(C0PP1.LJ(iIntValue));
        }
        if (C0PP1.LJ(iIntValue) && (c0cavLJ = C309840ByV.LJ()) != null) {
            c0cavLJ.h(Boolean.TRUE);
        }
    }

    public static final void accept$148(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        C0CAV c0cavQi;
        int iIntValue = ((Number) obj).intValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CurrentStrategyId onValueChanged ");
        sb.append(iIntValue);
        sb.append("isEnable : ");
        sb.append(C0PP1.LJ(iIntValue));
        ALogger.d("SpatialAudio_audio_talk_context", StringBuilderCache.release(sb));
        C0CBI c0cbiLJLJLJ = ((C0CB6) aConsumerS94S0100000_6.l0).LJLJLJ();
        if (c0cbiLJLJLJ != null) {
            c0cbiLJLJLJ.LIZJ(C0PP1.LJ(iIntValue));
        }
        if (C0PP1.LJ(iIntValue) && (c0cavQi = ((C0CB6) aConsumerS94S0100000_6.l0).qi()) != null) {
            c0cavQi.h(Boolean.TRUE);
        }
    }

    public static final void accept$151(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        C312290C5w switchSceneEvent = (C312290C5w) obj;
        Intrinsics.checkNotNullParameter(switchSceneEvent, "switchSceneEvent");
        MultiLinkVoiceGuestContainerWidget multiLinkVoiceGuestContainerWidget = (MultiLinkVoiceGuestContainerWidget) aConsumerS94S0100000_6.l0;
        int i = multiLinkVoiceGuestContainerWidget.e;
        int i2 = switchSceneEvent.LIZ;
        if (i == i2 && multiLinkVoiceGuestContainerWidget.f == switchSceneEvent.LIZIZ) {
            return;
        }
        multiLinkVoiceGuestContainerWidget.e = i2;
        multiLinkVoiceGuestContainerWidget.f = switchSceneEvent.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("call onVoiceChatRoomSubSceneChange, scene = ");
        sb.append(switchSceneEvent.LIZ);
        sb.append(", uiLayout = ");
        sb.append(switchSceneEvent.LIZIZ);
        C0Q4F.LJ("voiceGuestContainerWidget", StringBuilderCache.release(sb));
        multiLinkVoiceGuestContainerWidget.Jg(switchSceneEvent.LIZ, switchSceneEvent.LIZIZ, "default");
    }

    public static final void accept$22(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        PreviewCustomerServiceWidget previewCustomerServiceWidget = (PreviewCustomerServiceWidget) aConsumerS94S0100000_6.l0;
        previewCustomerServiceWidget.getCompositeDisposable().add(((InterfaceC1419010mvA) Single.timer(5L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJFF(previewCustomerServiceWidget))).LIZ(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(previewCustomerServiceWidget, 46), 17)));
        View viewInflate = LayoutInflater.from(previewCustomerServiceWidget.context).inflate(R.layout.__res_0x7f0d387c, (ViewGroup) null);
        C1438100nPx c1438100nPx = new C1438100nPx(previewCustomerServiceWidget.context);
        c1438100nPx.d = viewInflate;
        c1438100nPx.e = 0;
        c1438100nPx.f6901m = 5L;
        c1438100nPx.n = true;
        c1438100nPx.l = true;
        c1438100nPx.LIZ();
        previewCustomerServiceWidget.p = c1438100nPx;
        c1438100nPx.LJIIIIZZ(previewCustomerServiceWidget.containerView, 2, 4, C1621630sBy.LIZJ(8.0f), C1621630sBy.LIZJ(0.0f));
    }

    public static final void accept$230(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pk update_setting ");
        sb.append(((Ref.ObjectRef) aConsumerS94S0100000_6.l0).element);
        ALogger.i("ttlive_pk", StringBuilderCache.release(sb));
        PluginProperty<Boolean> pluginProperty = C0C07.LLJJIJIL;
        Boolean bool = Boolean.FALSE;
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, bool);
        RxBus.LIZJ().LIZ(new C283190Awc(false));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C297250BeC.LJIIL(linkedHashMap);
        C297250BeC.LJIIJ(linkedHashMap);
        C297250BeC.LJIILL(linkedHashMap);
        C297250BeC.LJIILIIL(Integer.valueOf(C267220ASn.LIZ()), linkedHashMap);
        linkedHashMap.put("request_page", "no_apply_popup");
        C2359291HGy.LIZLLL().sendLog("livesdk_anchor_audience_auto_link_open_success", linkedHashMap, Room.class);
    }

    public static final void accept$251(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        C0C57 c0c57 = (C0C57) aConsumerS94S0100000_6.l0;
        Integer num = (Integer) obj;
        InterfaceC1591810rPs interfaceC1591810rPs = c0c57.v;
        if (interfaceC1591810rPs != null && interfaceC1591810rPs.getLiveStream() != null && c0c57.g && num.intValue() == 0) {
            if ((c0c57.i == LiveMode.AUDIO && c0c57.LJLJLJ()) || (c0c57.i == LiveMode.VIDEO && c0c57.LJLJL())) {
                c0c57.v.getLiveStream().getValue().LJLJL();
                c0c57.q = -1;
            }
        }
    }

    public static final void accept$252(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        C0C5J c0c5j = (C0C5J) aConsumerS94S0100000_6.l0;
        C314120CCx c314120CCx = (C314120CCx) obj;
        if (c0c5j.n == 0 && ((IMultiLinkServiceExternal) ServiceManager.getService(IMultiLinkServiceExternal.class)).getControlServiceExternal().LIZJ() == 0) {
            Iterator<String> it = c314120CCx.LIZ.iterator();
            while (it.hasNext()) {
                if (it.next().equals("30000001")) {
                    TalkRoomLogUtils talkRoomLogUtils = TalkRoomLogUtils.LIZ;
                    TalkRoomLogUtils.LLIILII(String.valueOf(c0c5j.j.getId()), c314120CCx.LIZIZ);
                }
            }
        }
    }

    public static final void accept$260(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        C0CFT c0cftLJJJJZ;
        int iIntValue = ((Number) obj).intValue();
        int currentScene = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene();
        C0CBI c0cbi = ((MultiLinkVoiceChatRoomAnchorWidget) aConsumerS94S0100000_6.l0).K;
        if (c0cbi != null) {
            c0cbi.LJJII(currentScene, "ktvPlayModeChanged");
        }
        if (iIntValue == 0) {
            C0CBI c0cbi2 = ((MultiLinkVoiceChatRoomAnchorWidget) aConsumerS94S0100000_6.l0).K;
            if (c0cbi2 != null) {
                c0cftLJJJJZ = c0cbi2.LJJJJZ();
            } else {
                c0cftLJJJJZ = null;
            }
            Intrinsics.checkNotNull(c0cftLJJJJZ);
            MultiLinkInfoType type = MultiLinkInfoType.KTV_COMPONENT;
            c0cftLJJJJZ.getClass();
            Intrinsics.checkNotNullParameter(type, "type");
            c0cftLJJJJZ.LIZ.remove(type);
            C0CBI c0cbi3 = ((MultiLinkVoiceChatRoomAnchorWidget) aConsumerS94S0100000_6.l0).K;
            if (c0cbi3 != null) {
                c0cbi3.LJIIL();
            }
        }
    }

    public static final void accept$277(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        C0CFT c0cftLJJJJZ;
        int iIntValue = ((Number) obj).intValue();
        int currentScene = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene();
        C0CBI c0cbiLLZ = ((MultiLinkVoiceChatRoomGuestWidget) aConsumerS94S0100000_6.l0).LLZ();
        if (c0cbiLLZ != null) {
            c0cbiLLZ.LJJII(currentScene, "ktvPlayModeChanged");
        }
        if (iIntValue == 0) {
            C0CBI c0cbiLLZ2 = ((MultiLinkVoiceChatRoomGuestWidget) aConsumerS94S0100000_6.l0).LLZ();
            if (c0cbiLLZ2 != null) {
                c0cftLJJJJZ = c0cbiLLZ2.LJJJJZ();
            } else {
                c0cftLJJJJZ = null;
            }
            Intrinsics.checkNotNull(c0cftLJJJJZ);
            MultiLinkInfoType type = MultiLinkInfoType.KTV_COMPONENT;
            c0cftLJJJJZ.getClass();
            Intrinsics.checkNotNullParameter(type, "type");
            c0cftLJJJJZ.LIZ.remove(type);
            C0CBI c0cbiLLZ3 = ((MultiLinkVoiceChatRoomGuestWidget) aConsumerS94S0100000_6.l0).LLZ();
            if (c0cbiLLZ3 != null) {
                c0cbiLLZ3.LJIIL();
            }
        }
    }

    public static final void accept$300(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        C271440Adf c271440Adf = (C271440Adf) aConsumerS94S0100000_6.l0;
        C275910Aks c275910Aks = (C275910Aks) obj;
        int i = C271440Adf.J5;
        if (c271440Adf.getActivity() != null && c275910Aks != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onCloseLiveRoomEvent. source=");
            sb.append(c275910Aks.LIZ);
            ALogger.i("LiveRoomFragment", StringBuilderCache.release(sb));
            Function1<Context, Unit> function1 = c275910Aks.LIZIZ;
            if (function1 != null) {
                function1.invoke(c271440Adf.getActivity());
            }
            c271440Adf.getActivity().finish();
            Function1<Context, Unit> function12 = c275910Aks.LIZJ;
            if (function12 != null) {
                function12.invoke(c271440Adf.getActivity());
            }
            if (ServiceManager.getService(IRechargeServiceExternal.class) != null) {
                ((C1407960mdL) ((IRechargeServiceExternal) ServiceManager.getService(IRechargeServiceExternal.class)).getCJExternalService()).LIZ();
            }
            C187O.LIZJ().LIZIZ();
        }
    }

    public static final void accept$306(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        int height;
        C271440Adf c271440Adf = (C271440Adf) aConsumerS94S0100000_6.l0;
        BlockTouchUpdateEvent blockTouchUpdateEvent = (BlockTouchUpdateEvent) obj;
        int i = C271440Adf.J5;
        c271440Adf.getClass();
        if (C06OJ.LIZ.getValue().booleanValue() && blockTouchUpdateEvent != null && c271440Adf.v2 != null) {
            if (blockTouchUpdateEvent.isBlock()) {
                if (c271440Adf.v2.getHeight() <= 0) {
                    height = ScreenUtils.getPortraitHeight();
                } else {
                    height = c271440Adf.v2.getHeight();
                }
                float f = height;
                c271440Adf.v2.setBlockTouchArea((int) (blockTouchUpdateEvent.getTop() * f), (int) (blockTouchUpdateEvent.getBottom() * f));
                return;
            }
            c271440Adf.v2.setBlockTouchArea(0, 0);
        }
    }

    public static final void accept$318(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) throws JSONException {
        int i;
        InterfaceC278990Apq interfaceC278990Apq = (InterfaceC278990Apq) aConsumerS94S0100000_6.l0;
        Throwable th = (Throwable) obj;
        C279020Apt.LIZ = false;
        JSONObject jSONObject = new JSONObject();
        if (NetworkUtils.isNetworkAvailable(C442650HHg.LIZ())) {
            i = R.string.__res_0x7f119642;
        } else {
            i = R.string.__res_0x7f11a110;
        }
        ToastUtil.centerToast(i);
        if (interfaceC278990Apq != null) {
            interfaceC278990Apq.onFailed(InterfaceC279210AqC.LIZIZ);
        }
        BaseMonitor.LJIILJJIL(jSONObject, "error_msg", th.toString());
        C936910aNa.LJIIIIZZ("ttlive_feed_enter_all", 1, jSONObject);
        C936910aNa.LJIIIIZZ("ttlive_feed_enter_error", 1, jSONObject);
        ALogger.e("NewFeedStyleEntranceUtils", th);
    }

    public static final void accept$349(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        String str;
        KtvSingModeWidget ktvSingModeWidget = (KtvSingModeWidget) aConsumerS94S0100000_6.l0;
        boolean zAreEqual = Intrinsics.areEqual(obj, Boolean.TRUE);
        ktvSingModeWidget.getClass();
        StringBuilder sb = StringBuilderCache.get();
        if (zAreEqual) {
            str = "start sing, singMode=";
        } else {
            str = "stop sing, singMode=";
        }
        sb.append(str);
        sb.append(ktvSingModeWidget.f);
        ALogger.i("KtvDigitAvatar", StringBuilderCache.release(sb));
        KtvSingModeProcessor ktvSingModeProcessor = ktvSingModeWidget.e;
        if (ktvSingModeProcessor != null && ktvSingModeProcessor.LIZIZ != zAreEqual) {
            ktvSingModeProcessor.LIZIZ = zAreEqual;
            if (zAreEqual) {
                KtvSingModeProcessor.LIZ(ktvSingModeProcessor.LIZ, KtvSingModeProcessor.SingModeStartType.BeSinger);
            } else {
                KtvSingModeProcessor.LIZIZ(ktvSingModeProcessor.LIZ, C315070CGo.LJ, null);
            }
        }
    }

    public static final void accept$419(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        C305220Br3 c305220Br3 = (C305220Br3) aConsumerS94S0100000_6.l0;
        List<?> list = (List) obj;
        c305220Br3.getClass();
        if (Lists.isEmpty(list)) {
            c305220Br3.d.LIZJ();
            c305220Br3.d.setVisibility(0);
            ALogger.e("ActivityFeedFragment", "feed list is empty !");
            return;
        }
        if (c305220Br3.e == null) {
            C310170Bz2 c310170Bz2 = new C310170Bz2();
            c305220Br3.e = c310170Bz2;
            c310170Bz2.LLLLJI(Room.class, new C0XF0<Room, ViewOnClickListenerC1419305aG>() { // from class: X.0B3O
                @Override // X.C0XF0
                public final RecyclerView.ViewHolder LIZLLL(LayoutInflater layoutInflater, ViewGroup viewGroup) {
                    return new ViewOnClickListenerC1419305aG(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d3c83, viewGroup, false), viewGroup);
                }

                @Override // X.C0XF0
                public final void LIZIZ(RecyclerView.ViewHolder viewHolder, Room room) {
                    int i;
                    int i2;
                    int i3;
                    String city;
                    String idStr;
                    String str;
                    ViewOnClickListenerC1419305aG viewOnClickListenerC1419305aG = (ViewOnClickListenerC1419305aG) viewHolder;
                    Room room2 = room;
                    viewOnClickListenerC1419305aG.b = room2;
                    if (room2 != null) {
                        User owner = room2.getOwner();
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewOnClickListenerC1419305aG.itemView, viewOnClickListenerC1419305aG);
                        ImageModel cover = room2.getCover();
                        if (cover != null) {
                            i = cover.width;
                            i2 = cover.height;
                        } else {
                            i = 0;
                            i2 = 0;
                        }
                        if (viewOnClickListenerC1419305aG.a <= 0) {
                            viewOnClickListenerC1419305aG.a = ((int) (viewOnClickListenerC1419305aG.c.getMeasuredWidth() - (UIUtils.dip2Px(viewOnClickListenerC1419305aG.itemView.getContext(), 1.5f) * 4.0f))) / 2;
                        }
                        if (i > 0 && i2 > 0) {
                            i3 = (viewOnClickListenerC1419305aG.a * i2) / i;
                        } else {
                            i3 = viewOnClickListenerC1419305aG.a;
                        }
                        ViewGroup.LayoutParams layoutParams = viewOnClickListenerC1419305aG.d.getLayoutParams();
                        int i4 = layoutParams.width;
                        int i5 = viewOnClickListenerC1419305aG.a;
                        if (i4 != i5 || layoutParams.height != i3) {
                            layoutParams.width = i5;
                            layoutParams.height = i3;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewOnClickListenerC1419305aG.d, layoutParams);
                        }
                        if (cover != null && !Lists.isEmpty(cover.getUrls())) {
                            TransmitHandler transmitHandler = ImageLoader.LIZ;
                            C286290B3w c286290B3w = new C286290B3w(cover);
                            c286290B3w.LJI = true;
                            c286290B3w.LJFF = false;
                            c286290B3w.LIZ(viewOnClickListenerC1419305aG.d);
                        } else {
                            viewOnClickListenerC1419305aG.d.setImageResource(R.drawable.__res_0x7f0866a6);
                        }
                        if (owner == null) {
                            city = null;
                        } else {
                            city = owner.getCity();
                        }
                        if (StringUtils.isEmpty(city)) {
                            viewOnClickListenerC1419305aG.e.setVisibility(8);
                        } else {
                            viewOnClickListenerC1419305aG.e.setText(city);
                            viewOnClickListenerC1419305aG.e.setVisibility(0);
                        }
                        if (TextUtils.isEmpty(room2.getTitle())) {
                            if (owner != null) {
                                viewOnClickListenerC1419305aG.f.setText(owner.getNickName());
                            } else {
                                viewOnClickListenerC1419305aG.f.setText((CharSequence) null);
                            }
                        } else {
                            viewOnClickListenerC1419305aG.f.setText(C1878570ysO.LIZ("#%s", room2.getTitle()));
                        }
                        viewOnClickListenerC1419305aG.g.setVisibility(0);
                        viewOnClickListenerC1419305aG.g.setText(C946830ada.LIZLLL(room2));
                        if (room2.getOwner() == null) {
                            idStr = "0";
                        } else {
                            idStr = room2.getOwner().getIdStr();
                        }
                        HashMap map = new HashMap();
                        map.put("enter_from_merge", "official_room");
                        map.put("enter_method", "live_cell");
                        map.put("log_pb", room2.getLog_pb());
                        map.put("anchor_id", String.valueOf(idStr));
                        map.put("request_id", room2.getRequestId());
                        map.put("room_id", String.valueOf(room2.getId()));
                        map.put("action_type", "click");
                        map.put("live_type", C0C7G.LIZ(room2.getStreamType()));
                        map.putAll(C0C7G.LIZIZ(room2));
                        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
                        if ((filter instanceof C274770Aj2) && (str = ((C274770Aj2) filter).LJIIIIZZ) != null) {
                            map.put("distribute_source", str);
                        }
                        C2359291HGy.LIZLLL().sendLog("livesdk_live_show", map, LiveShareLog.class, C1777606qx.class);
                    }
                }
            });
        }
        c305220Br3.e.setItems(list);
        c305220Br3.c.setAdapter(c305220Br3.e);
        c305220Br3.c.setVisibility(0);
        c305220Br3.d.setVisibility(8);
    }

    public static final void accept$71(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        C309570By4 c309570By4 = (C309570By4) aConsumerS94S0100000_6.l0;
        if (c309570By4.A) {
            Iterator it = ((ArrayList) c309570By4.f).iterator();
            while (it.hasNext()) {
                InteractAudienceGuestWindow interactAudienceGuestWindow = (InteractAudienceGuestWindow) it.next();
                if (interactAudienceGuestWindow.p == 0 || (interactAudienceGuestWindow.a.LJI() && !C0C7H.LJIIJ().LJIIL())) {
                    TextView textView = interactAudienceGuestWindow.e;
                    if (textView != null) {
                        textView.setText("");
                    }
                    TextView textView2 = interactAudienceGuestWindow.e;
                    if (textView2 != null) {
                        textView2.setVisibility(8);
                    }
                } else {
                    long j = interactAudienceGuestWindow.q - 1;
                    interactAudienceGuestWindow.q = j;
                    if (j >= 0) {
                        interactAudienceGuestWindow.LIZIZ(null, true);
                        TextView textView3 = interactAudienceGuestWindow.e;
                        if (textView3 != null) {
                            textView3.setText(TimeUtil.LIZ(interactAudienceGuestWindow.q));
                        }
                        TextView textView4 = interactAudienceGuestWindow.e;
                        if (textView4 != null) {
                            textView4.setVisibility(0);
                        }
                        interactAudienceGuestWindow.a.LJII(interactAudienceGuestWindow.q);
                    }
                }
            }
        }
    }

    public static final void accept$80(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        String strLJJIII;
        int i;
        C0BSU c0bsu = (C0BSU) aConsumerS94S0100000_6.l0;
        c0bsu.getClass();
        if (C294920BaR.LJ()) {
            if (C294890BaO.LJII()) {
                TextView textView = c0bsu.G;
                if (C294890BaO.LJIIIIZZ()) {
                    i = R.string.__res_0x7f11a97f;
                } else {
                    i = R.string.__res_0x7f11a97e;
                }
                textView.setText(C1621630sBy.LJJIII(i));
                return;
            }
            c0bsu.F.setVisibility(8);
            return;
        }
        if (C294890BaO.LJII()) {
            if (C294890BaO.LJIIIIZZ()) {
                strLJJIII = C294890BaO.LIZJ();
                c0bsu.x.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119adf));
            } else {
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119f3d);
            }
            c0bsu.s.setText(strLJJIII);
            c0bsu.D.setText(C294890BaO.LIZIZ());
            return;
        }
        c0bsu.q.setVisibility(8);
        c0bsu.B.setVisibility(8);
    }

    public static final void accept$10(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        IUser currentUser;
        String strWl1;
        InterfaceC1162204Zt<LiveMode> interfaceC1162204ZtGl1;
        String userId;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        View view;
        if (((PreviewVisibilityServiceWidget) aConsumerS94S0100000_6.l0).Jg().tl1().getValue().booleanValue() && (view = ((PreviewVisibilityServiceWidget) aConsumerS94S0100000_6.l0).w) != null && view.getVisibility() == 4) {
            return;
        }
        LiveMode value = ((PreviewVisibilityServiceWidget) aConsumerS94S0100000_6.l0).Jg().gl1().getValue();
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        LiveMode value2 = null;
        if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null) {
            currentUser = interfaceC1485280oe3User.getCurrentUser();
        } else {
            currentUser = null;
        }
        Pair[] pairArr = new Pair[7];
        pairArr[0] = TuplesKt.to("shoot_way", C1445270nbW.LIZIZ(value));
        StartLiveViewModel startLiveViewModelAh = ((PreviewVisibilityServiceWidget) aConsumerS94S0100000_6.l0).Ah();
        String str = "";
        if (startLiveViewModelAh == null) {
            strWl1 = "";
        } else {
            strWl1 = startLiveViewModelAh.wl1();
        }
        pairArr[1] = TuplesKt.to("live_take_page_type", strWl1);
        pairArr[2] = TuplesKt.to("event_page", "live_take_page");
        pairArr[3] = TuplesKt.to("module_name", "live_basic_information");
        pairArr[4] = TuplesKt.to("element_name", "position");
        if (currentUser != null && (userId = currentUser.getUserId()) != null) {
            str = userId;
        }
        pairArr[5] = TuplesKt.to("anchor_id", str);
        PreviewWidgetContext previewWidgetContextJg = ((PreviewVisibilityServiceWidget) aConsumerS94S0100000_6.l0).Jg();
        if (previewWidgetContextJg != null && (interfaceC1162204ZtGl1 = previewWidgetContextJg.gl1()) != null) {
            value2 = interfaceC1162204ZtGl1.getValue();
        }
        pairArr[6] = TuplesKt.to("live_type", C1444670naY.LIZJ(value2));
        C2359291HGy.LIZLLL().sendLogAsync("livesdk_live_take_audience_click", MapsKt__MapsKt.hashMapOf(pairArr), new Object[0]);
        PreviewVisibilityServiceWidget previewVisibilityServiceWidget = (PreviewVisibilityServiceWidget) aConsumerS94S0100000_6.l0;
        previewVisibilityServiceWidget.s = false;
        previewVisibilityServiceWidget.Dh(new ALambdaS861S0100000_30(previewVisibilityServiceWidget, 169));
    }

    public static final void accept$305(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        C271440Adf c271440Adf = (C271440Adf) aConsumerS94S0100000_6.l0;
        int i = C271440Adf.J5;
        String uidStrFromBundle = UserIdCompat.CC.readUidStrFromBundle(c271440Adf.getArguments(), "im_enter_linker_uid", GeckoXAdapter.INVALID_BUCKET_ID);
        String string = "";
        if (c271440Adf.getArguments() != null) {
            string = c271440Adf.getArguments().getString("im_enter_linker_nickName", "");
        }
        if (UserIdCompat.CC.isValidUid(uidStrFromBundle)) {
            IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
            if (iInteractService != null && iInteractService.getLinkUserInfoCenter() != null && iInteractService.getLinkUserInfoCenter().getOnlineUserList() != null) {
                for (T t2 : iInteractService.getLinkUserInfoCenter().getOnlineUserList()) {
                    if (t2.getUser() != null && String.valueOf(uidStrFromBundle).equals(t2.getUser().getIdString())) {
                        return;
                    }
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(string);
            sb.append("连线已结束");
            ToastUtil.centerToast(StringBuilderCache.release(sb));
            IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
            if (iHostBusiness == null) {
                return;
            }
            iHostBusiness.onIMLiveRoomStatusChange(uidStrFromBundle, 1);
        }
    }

    public static final void accept$416(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        int i;
        C277870Ao2 c277870Ao2 = (C277870Ao2) aConsumerS94S0100000_6.l0;
        C1414805Yx c1414805Yx = (C1414805Yx) obj;
        if (c1414805Yx != null) {
            if (c277870Ao2.LIZ != null && (i = c1414805Yx.LIZ) >= 0 && i < ((PagerAdapter) c277870Ao2.LJFF).getCount()) {
                c277870Ao2.LIZLLL();
                C277840Anz c277840Anz = C277830Any.LIZ;
                if (c277840Anz.LJI() == 3) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onRecommendSwipeEvent is called event.isSlideUp = ");
                    sb.append(c1414805Yx.LIZIZ);
                    sb.append(", position = ");
                    sb.append(c1414805Yx.LIZ);
                    C277870Ao2.LJIIIZ(StringBuilderCache.release(sb));
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("removeFollowData is called mOnTouchPosition = ");
                    sb2.append(c277870Ao2.LJIIJJI);
                    C277870Ao2.LJIIIZ(StringBuilderCache.release(sb2));
                    List<Room> listLJJIIJ = c277870Ao2.LIZIZ.LJJIIJ();
                    for (int i2 = c277870Ao2.LJIIJJI; i2 >= 0; i2--) {
                        c277870Ao2.LIZIZ.LJJIZ(listLJJIIJ.get(i2).getId());
                    }
                    c277870Ao2.LJIIJJI = -1;
                    c277870Ao2.LJIILL(0, 3, c1414805Yx.LIZIZ);
                    c277870Ao2.LIZ.setCurrentItemWithDefaultVelocity(0);
                    C277830Any.LJIIIZ(c1414805Yx.LIZIZ);
                } else if (c277840Anz.LJI() == 4) {
                    int i3 = c1414805Yx.LIZ;
                    int currentItem = c277870Ao2.LIZ.getCurrentItem();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("onRecommendSwipeEvent is called is bottom and up event.isSlideUp = ");
                    sb3.append(c1414805Yx.LIZIZ);
                    sb3.append(" , position = ");
                    sb3.append(i3);
                    sb3.append(", currentItem = ");
                    sb3.append(currentItem);
                    C277870Ao2.LJIIIZ(StringBuilderCache.release(sb3));
                    if (i3 >= 0 && i3 < ((PagerAdapter) c277870Ao2.LJFF).getCount() && Math.abs(currentItem - i3) == 1) {
                        if (!(c277870Ao2.LIZIZ instanceof DouyinXTabListProvider)) {
                            c277870Ao2.LJIILL(i3, 4, c1414805Yx.LIZIZ);
                        }
                        c277870Ao2.LIZ.setCurrentItemWithDefaultVelocity(i3);
                        C277830Any.LJIIIZ(c1414805Yx.LIZIZ);
                    }
                }
                c277870Ao2.LJIIJJI(null);
                return;
            }
            return;
        }
        c277870Ao2.getClass();
    }

    public static final void accept$427(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        C279570Aqm c279570Aqm = (C279570Aqm) aConsumerS94S0100000_6.l0;
        android.util.Pair pair = (android.util.Pair) obj;
        c279570Aqm.getClass();
        C277830Any.LJII("RandomAccess loadMoreForRecommend common load response");
        if (pair == null) {
            C277830Any.LJII("RandomAccess loadMoreForRecommend common load pair is null");
            c279570Aqm.D = false;
            c279570Aqm.LJJJJLL(0, c279570Aqm.x);
            return;
        }
        c279570Aqm.x = (FeedExtra) pair.second;
        Object obj2 = pair.first;
        if (obj2 != null && !((List) obj2).isEmpty()) {
            if (c279570Aqm.M != null && !c279570Aqm.f1365O) {
                int iLJII = c279570Aqm.N + 1 + c279570Aqm.LJII();
                c279570Aqm.LJJJJJ(iLJII, pair);
                if (!c279570Aqm.L.isEmpty()) {
                    c279570Aqm.M.fl1().setValue(Boolean.TRUE);
                    c279570Aqm.M.el1().setValue(Boolean.FALSE);
                } else {
                    c279570Aqm.M.el1().setValue(Boolean.TRUE);
                }
                c279570Aqm.LJJJJLL(((List) pair.first).size(), c279570Aqm.x);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("insert index: ");
                sb.append(iLJII);
                sb.append(" | done:");
                sb.append(((ArrayList) c279570Aqm.e).size());
                sb.append(" | internal: ");
                sb.append(c279570Aqm.L.size());
                c279570Aqm.LJJJJIZL(StringBuilderCache.release(sb));
                return;
            }
            c279570Aqm.LJJJJJ(-1, pair);
            c279570Aqm.LJJJJLL(((List) pair.first).size(), c279570Aqm.x);
            return;
        }
        C277830Any.LJII("RandomAccess loadMoreForRecommend common load response.data empty");
        c279570Aqm.D = false;
        c279570Aqm.LJJJJLL(0, c279570Aqm.x);
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00f6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void accept$49(Y.AConsumerS94S0100000_6 r5, java.lang.Object r6) {
        /*
            Method dump skipped, instructions count: 254
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AConsumerS94S0100000_6.accept$49(Y.AConsumerS94S0100000_6, java.lang.Object):void");
    }

    public static final void accept$78(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        C0BUS c0bus;
        InteractAudienceInviteListFragmentV2 interactAudienceInviteListFragmentV2;
        C293240BUp c293240BUp = (C293240BUp) aConsumerS94S0100000_6.l0;
        c293240BUp.getClass();
        int i = ((C304610Bq4) obj).LIZ;
        if (i == 14) {
            FragmentTransaction fragmentTransactionBeginTransaction = c293240BUp.getChildFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.show(c293240BUp.p);
            fragmentTransactionBeginTransaction.hide(c293240BUp.o);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            c293240BUp.p.CV();
            c293240BUp.k.setVisibility(0);
            return;
        }
        if (i == 15) {
            if (!c293240BUp.j) {
                C0BUS c0bus2 = c293240BUp.c;
                if (c0bus2 == null) {
                    return;
                }
                c0bus2.dismiss();
                return;
            }
            FragmentTransaction fragmentTransactionBeginTransaction2 = c293240BUp.getChildFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction2.show(c293240BUp.o);
            fragmentTransactionBeginTransaction2.hide(c293240BUp.p);
            fragmentTransactionBeginTransaction2.commitAllowingStateLoss();
            C293270BUs c293270BUs = c293240BUp.p;
            c293270BUs.getClass();
            ALogger.i("InteractAudienceListFragmentV2", "interact audience unloadListFragment");
            C293290BUu c293290BUu = c293270BUs.j;
            if (c293290BUu != null && (interactAudienceInviteListFragmentV2 = c293270BUs.k) != null) {
                FragmentTransaction fragmentTransactionBeginTransaction3 = c293270BUs.getChildFragmentManager().beginTransaction();
                fragmentTransactionBeginTransaction3.remove(c293290BUu);
                fragmentTransactionBeginTransaction3.remove(interactAudienceInviteListFragmentV2);
                fragmentTransactionBeginTransaction3.commitAllowingStateLoss();
                c293270BUs.j = null;
                c293270BUs.k = null;
            }
            c293240BUp.k.setVisibility(4);
            return;
        }
        if (i != 19 || (c0bus = c293240BUp.c) == null) {
            return;
        }
        c0bus.dismiss();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void accept$311(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        int i;
        int i2;
        int i3;
        C271800AeF c271800AeF = (C271800AeF) aConsumerS94S0100000_6.l0;
        C276240AlP c276240AlP = (C276240AlP) obj;
        if (((C271670Ae2) c271800AeF.a).LIZJ != null && c276240AlP != null) {
            Boolean boolValueOf = Boolean.valueOf(c276240AlP.LIZ);
            int i4 = c276240AlP.LIZIZ;
            HashMap map = new HashMap();
            int currentItem = ((C271670Ae2) c271800AeF.a).LJ.getCurrentItem();
            if (((C271670Ae2) c271800AeF.a).LIZJ.LJJIFFI() != null) {
                i = ((C271670Ae2) c271800AeF.a).LIZJ.LJJIFFI().hasMore;
            } else {
                i = 0;
            }
            Long lValueOf = 0L;
            if (i4 == 1) {
                if (currentItem > 0 && ((C271670Ae2) c271800AeF.a).LIZJ.LJJIIJ().size() > currentItem - 1) {
                    lValueOf = Long.valueOf(((C271670Ae2) c271800AeF.a).LIZJ.LJJIIJ().get(i3).getId());
                }
            } else if (i4 == 2 && currentItem >= 0 && ((C271670Ae2) c271800AeF.a).LIZJ.LJJIIJ().size() > (i2 = currentItem + 1)) {
                lValueOf = Long.valueOf(((C271670Ae2) c271800AeF.a).LIZJ.LJJIIJ().get(i2).getId());
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(i);
            sb.append("");
            map.put("has_more", StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(i4);
            sb2.append("");
            map.put("draw_action", StringBuilderCache.release(sb2));
            map.put("to_room_id", lValueOf.toString());
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(c276240AlP.LIZJ);
            sb3.append("");
            map.put("click_position", StringBuilderCache.release(sb3));
            if (boolValueOf.booleanValue()) {
                C2359291HGy.LIZLLL().sendLog("livesdk_live_draw_action", map, C274780Aj3.class, Room.class);
                return;
            }
            map.putAll(C277830Any.LIZ(i4));
            C2359291HGy.LIZLLL().sendLog("livesdk_live_draw_move_action", map, C274780Aj3.class, Room.class);
            if (i4 != 2) {
                return;
            }
            C277830Any.LIZIZ = 0;
        }
    }

    public static final void accept$319(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        C271440Adf c271440Adf = (C271440Adf) aConsumerS94S0100000_6.l0;
        VSCameraChangeEvent vSCameraChangeEvent = (VSCameraChangeEvent) obj;
        int i = C271440Adf.J5;
        c271440Adf.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VSCameraChangeEvent: ");
        sb.append(vSCameraChangeEvent.toString());
        sb.append(", enable_camera_jump_back:");
        VS_ROOM_DRAWER_CONFIG vs_room_drawer_config = VS_ROOM_DRAWER_CONFIG.INSTANCE;
        sb.append(vs_room_drawer_config.getValue().getEnableCameraJumpBack());
        ALogger.i("LiveRoomFragment", StringBuilderCache.release(sb));
        if (!vs_room_drawer_config.getValue().getEnableCameraJumpBack()) {
            ALogger.e("LiveRoomFragment", "camera jump back not enable");
            return;
        }
        if (TextUtils.equals(vSCameraChangeEvent.getTo().getBackSource(), "jump_source_room_back")) {
            ALogger.e("LiveRoomFragment", "camera jump back from backController");
            return;
        }
        if (!vSCameraChangeEvent.getTo().getShouldPushBackStack()) {
            Lazy lazy = LiveBackRoomStackManager.LIZ;
            Bundle bundleLIZIZ = LiveBackRoomStackManager.LIZLLL(c271440Adf.getActivity()).LIZIZ();
            if (bundleLIZIZ == null) {
                return;
            }
            long j = bundleLIZIZ.getLong("live.intent.extra.ITEM_ID", 0L);
            RoomContext roomContextVo1 = RoomContext.vo1();
            if (roomContextVo1 == null || j != roomContextVo1.getRoom().getValue().getId()) {
                return;
            }
            ALogger.i("LiveRoomFragment", "clear back stack");
            C0B2A c0b2a = c271440Adf.H2;
            if (c0b2a != null) {
                ObjectAnimator objectAnimator = c0b2a.LJI;
                if (objectAnimator != null) {
                    objectAnimator.cancel();
                }
                c271440Adf.H2.LJIIIZ(true);
            }
            LiveBackRoomStackManager.LIZ(c271440Adf.getActivity());
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putAll(c271440Adf.getArguments());
        InterfaceC275220Ajl currentFragment = c271440Adf.getCurrentFragment();
        if (currentFragment == null || currentFragment.getFragment() == null) {
            return;
        }
        int i2 = bundle.getInt("live.intent.extra.ITEM_TYPE", 1);
        if (i2 != 1 && i2 != 15 && i2 != 14) {
            return;
        }
        VSJumpCameraEventKt.applyCameraEvent(bundle, vSCameraChangeEvent.getTo());
        bundle.putString("extra_live_new_room_back_source", vSCameraChangeEvent.getTo().getBackSource());
        Bundle bundle2 = new Bundle();
        VSJumpCameraEventKt.applyCameraEvent(bundle2, vSCameraChangeEvent.getFrom());
        c271440Adf.G6(bundle, bundle2);
        c271440Adf.x5.postDelayed(new ARunnableS344S0100000_6(c271440Adf, 10), 500L);
    }

    public static final void accept$320(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        InterfaceC18487075u interfaceC18487075u;
        LiveVSLog liveVSLog;
        String str;
        C0B2A c0b2a = (C0B2A) aConsumerS94S0100000_6.l0;
        C1571505yo c1571505yo = (C1571505yo) obj;
        if (c1571505yo == null) {
            c0b2a.getClass();
            return;
        }
        if (c0b2a.LJIIIIZZ == null) {
            c0b2a.LJIIIIZZ = 0L;
        }
        c0b2a.LJIIJJI = c1571505yo.LIZ;
        c0b2a.LJIIL = c1571505yo.LIZIZ;
        if (c0b2a.LJIIJ) {
            c0b2a.LJIIJ = false;
            c0b2a.LJIIIIZZ.longValue();
            if (c0b2a.LJIIIZ != null && (interfaceC18487075u = c1571505yo.LIZ) != null && interfaceC18487075u.author() != null) {
                InterfaceC18487075u interfaceC18487075u2 = c1571505yo.LIZ;
                if (interfaceC18487075u2 instanceof Room) {
                    int iLJ = ArgumentsBuilder.LJ((Room) interfaceC18487075u2);
                    if (iLJ == 1) {
                        int i = c0b2a.LJIIIZ.getInt("live.intent.extra.ITEM_TYPE", 1);
                        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
                        Mob.Extra extraObtain = Mob.Extra.obtain();
                        extraObtain.put("room_id", String.valueOf(c1571505yo.LIZ.getId()));
                        extraObtain.put("anchor_id", c1571505yo.LIZ.author().getIdString());
                        Lazy lazy = LiveBackRoomStackManager.LIZ;
                        extraObtain.put("layer_level", String.valueOf(LiveBackRoomStackManager.LIZLLL(C1295704vQ.LIZ(c0b2a.LJII)).size()));
                        extraObtain.put("orientation", String.valueOf(c0b2a.LJIIIZ.getInt("orientation", 0)));
                        if (i != 15 && i != 16 && i != 14) {
                            extraObtain.put("to_room_type", "normal_room");
                        } else {
                            extraObtain.put("to_vs_episode_id", String.valueOf(c0b2a.LJIIIZ.getLong("live.intent.extra.VS_EPISODE_ID", 0L)));
                            extraObtain.put("to_vs_ep_group_id", c0b2a.LJIIIZ.getString("live.intent.extra.EPISODE_GROUP_ID"));
                            extraObtain.put("to_room_type", "vs_room");
                            extraObtain.put("to_vs_episode_stage", C0B2A.LIZIZ(i));
                        }
                        extraObtain.put("to_room_id", String.valueOf(c0b2a.LJIIIZ.getLong("live.intent.extra.ROOM_ID", 0L)));
                        extraObtain.put("to_anchor_id", UserIdCompat.CC.readUidStrFromBundle(c0b2a.LJIIIZ, "anchor_id"));
                        InterfaceC18487075u interfaceC18487075u3 = c1571505yo.LIZ;
                        if (interfaceC18487075u3 instanceof Room) {
                            Room room = (Room) interfaceC18487075u3;
                            if (room.isMergeVSRoom()) {
                                LiveVSLog.p.getClass();
                                extraObtain.putAll(C930870aDq.LIZIZ(room).LIZ());
                            }
                        }
                        if (c0b2a.LJIIIZ.containsKey("live.intent.extra.VS_LOG_EXTRA") && (liveVSLog = (LiveVSLog) c0b2a.LJIIIZ.getParcelable("live.intent.extra.VS_LOG_EXTRA")) != null) {
                            extraObtain.put("to_vs_episode_id", liveVSLog.c);
                            extraObtain.put("to_vs_ep_group_id", liveVSLog.a);
                            if (liveVSLog.g == 2) {
                                str = "vs_premiere";
                            } else {
                                str = "vs_live";
                            }
                            extraObtain.put("to_room_type", str);
                        }
                        extraObtain.put(filter, "enter_from_merge", "enter_method", "action_type");
                        C2359291HGy.LIZLLL().sendLog("livesdk_return_show", extraObtain.map(), Room.class, new C274780Aj3(), LiveAdLog.inst());
                    } else if (iLJ == 14 || iLJ == 15) {
                        c0b2a.LJFF("vs_livesdk_return_show", c1571505yo.LIZIZ);
                    }
                } else if (interfaceC18487075u2 instanceof Episode) {
                    c0b2a.LJFF("vs_video_return_show", c1571505yo.LIZIZ);
                }
            }
        }
        if (C0B2D.LIZ.getValue().booleanValue() || RoomContext.vo1() == null) {
            return;
        }
        C1674706aM.LIZ(null, RoomContext.vo1()).We1().setValue(new BackRoomViewState(c0b2a.LJIILJJIL, c0b2a.LJIILIIL));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void accept$321(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        int i;
        int i2;
        int i3;
        C271440Adf c271440Adf = (C271440Adf) aConsumerS94S0100000_6.l0;
        C276240AlP c276240AlP = (C276240AlP) obj;
        if (c271440Adf.P2 != null && c276240AlP != null) {
            Boolean boolValueOf = Boolean.valueOf(c276240AlP.LIZ);
            int i4 = c276240AlP.LIZIZ;
            HashMap map = new HashMap();
            int currentItem = c271440Adf.v2.getCurrentItem();
            if (c271440Adf.P2.LJJIFFI() != null) {
                i = c271440Adf.P2.LJJIFFI().hasMore;
            } else {
                i = 0;
            }
            Long lValueOf = 0L;
            if (i4 == 1) {
                if (currentItem > 0 && c271440Adf.P2.LJJIIJ().size() > currentItem - 1) {
                    lValueOf = Long.valueOf(c271440Adf.P2.LJJIIJ().get(i3).getId());
                }
            } else if (i4 == 2 && currentItem >= 0 && c271440Adf.P2.LJJIIJ().size() > (i2 = currentItem + 1)) {
                lValueOf = Long.valueOf(c271440Adf.P2.LJJIIJ().get(i2).getId());
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(i);
            sb.append("");
            map.put("has_more", StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(i4);
            sb2.append("");
            map.put("draw_action", StringBuilderCache.release(sb2));
            map.put("to_room_id", lValueOf.toString());
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(c276240AlP.LIZJ);
            sb3.append("");
            map.put("click_position", StringBuilderCache.release(sb3));
            if (boolValueOf.booleanValue()) {
                C2359291HGy.LIZLLL().sendLog("livesdk_live_draw_action", map, C274780Aj3.class, Room.class);
                return;
            }
            map.putAll(C277830Any.LIZ(i4));
            C2359291HGy.LIZLLL().sendLog("livesdk_live_draw_move_action", map, C274780Aj3.class, Room.class);
            if (i4 != 2) {
                return;
            }
            C277830Any.LIZIZ = 0;
        }
    }

    public static final void accept$417(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        C285720B1r c285720B1r;
        Room room;
        Bundle bundleLIZJ;
        int iHashCode;
        String string;
        C278470Ap0 c278470Ap0 = (C278470Ap0) obj;
        if (c278470Ap0 != null && (c285720B1r = c278470Ap0.LIZ) != null) {
            if (c285720B1r.LIZLLL == null) {
                c285720B1r.LIZLLL = new Bundle();
            }
            c285720B1r.LIZLLL.putInt("back_source", 1);
            Activity activityLIZ = C1295704vQ.LIZ(((C1610840ruZ) aConsumerS94S0100000_6.l0).getContext());
            DataCenter dataCenter = ((C1610840ruZ) aConsumerS94S0100000_6.l0).dataCenter;
            Bundle bundle = c285720B1r.LIZLLL;
            int i = bundle.getInt("back_source", 0);
            if ((i == 1 || i == 3 || i == 5 || i == 6 || i == 7 || i == 8) && dataCenter != null && (room = (Room) dataCenter.get("data_room")) != null) {
                Bundle bundle2 = (Bundle) dataCenter.get("data_room_back_extra");
                if (Logger.debug()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("next:");
                    if (bundle2 != null) {
                        string = bundle2.toString();
                    } else {
                        string = "null";
                    }
                    sb.append(string);
                    Logger.d("BackToRoomDataUtils", StringBuilderCache.release(sb));
                }
                IMiddlewareMicRoomService iMiddlewareMicRoomService = (IMiddlewareMicRoomService) ServiceManager.getService(IMicRoomService.class);
                if (iMiddlewareMicRoomService != null && iMiddlewareMicRoomService.isMicRoom(room)) {
                    bundleLIZJ = ArgumentsBuilder.LIZJ(room);
                    OfficialChannelInfo officialChannelInfo = room.officialChannelInfo;
                    if (officialChannelInfo == null) {
                        bundleLIZJ = null;
                    } else {
                        User user = officialChannelInfo.channelUser;
                        if (user != null) {
                            bundleLIZJ.putString("anchor_id", user.getIdStr());
                            bundleLIZJ.putParcelable("pre_room_user_avatar", user.getAvatarThumb());
                        }
                        bundleLIZJ.putBoolean("from_mic_room", true);
                        bundleLIZJ.putBoolean("can_go_back", true);
                        bundleLIZJ.putLong("show_time", (room.officialChannelInfo.endTimeStamp - (LiveNtpUtil.currentTimeMillis() / 1000)) - 60);
                    }
                } else {
                    bundleLIZJ = ArgumentsBuilder.LIZJ(room);
                    User owner = room.getOwner();
                    if (owner != null) {
                        bundleLIZJ.putString("anchor_id", owner.getIdStr());
                        bundleLIZJ.putParcelable("pre_room_user_avatar", owner.getAvatarThumb());
                    }
                    bundleLIZJ.putBoolean("can_go_back", true);
                }
                int orientation = room.getOrientation();
                if (bundleLIZJ != null) {
                    bundleLIZJ.putInt("orientation", orientation);
                    if (bundle2 != null) {
                        bundleLIZJ.putBundle("log_extra", bundle2);
                    }
                    if (bundle.containsKey("enter_from_merge") && bundle.containsKey("challenge_page")) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(bundle.getString("enter_from_merge", ""));
                        sb2.append("_");
                        sb2.append(bundle.getString("challenge_page"));
                        bundleLIZJ.putString("live.intent.extra.CREATE_PRE_ROOM_BUNDLE_SCENE", StringBuilderCache.release(sb2));
                        bundleLIZJ.putLong("live.intent.extra.PRE_ROOM_ID", ((Long) dataCenter.get("data_room_id", (String) 0L)).longValue());
                    }
                    bundle.putBundle("live.intent.extra.BACK_PRE_ROOM_EXTRA", bundleLIZJ);
                    if (TTLiveService.getLiveService() != null) {
                        C0B36 liveOntologyRecord = TTLiveService.getLiveService().getLiveOntologyRecord();
                        long j = bundleLIZJ.getLong("live.intent.extra.ROOM_ID");
                        if (activityLIZ != null) {
                            iHashCode = activityLIZ.hashCode();
                        } else {
                            iHashCode = -1;
                        }
                        liveOntologyRecord.LJFF(iHashCode, j);
                    }
                }
            }
            C285720B1r c285720B1r2 = new C285720B1r(c285720B1r.LIZ, "live_detail", c285720B1r.LIZLLL);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("sourceJumpToOtherLiveRoomNotifyW_");
            sb3.append(c285720B1r.LIZIZ);
            c285720B1r2.LJIIIIZZ = StringBuilderCache.release(sb3);
            RxBus.LIZJ().LIZ(c285720B1r2);
        }
    }

    public static final void accept$426(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) {
        T t2;
        String string;
        String string2;
        int i;
        boolean z;
        C278660ApJ c278660ApJ = (C278660ApJ) aConsumerS94S0100000_6.l0;
        C1430760nE7 c1430760nE7 = (C1430760nE7) obj;
        c278660ApJ.getClass();
        if (c1430760nE7 != null && (t2 = c1430760nE7.data) != 0) {
            Map map = (Map) t2;
            ArrayList arrayList = new ArrayList();
            Bundle bundle = c278660ApJ.j;
            if (bundle != null) {
                string2 = bundle.getString("live.intent.extra.REQUEST_ID");
                string = c278660ApJ.j.getString("live.intent.extra.LOG_PB");
                if (TextUtils.isEmpty(string2)) {
                    string2 = c278660ApJ.j.getString("request_id");
                }
                if (TextUtils.isEmpty(string)) {
                    string = c278660ApJ.j.getString("log_pb");
                }
            } else {
                string = "";
                string2 = "";
            }
            Iterator it = ((ArrayList) c278660ApJ.c).iterator();
            while (true) {
                if (it.hasNext()) {
                    Object next = it.next();
                    if (next == null || !map.containsKey(String.valueOf(next))) {
                        break;
                    } else {
                        arrayList.add(ModelXCastToKt.toModel((FlexModel) map.get(String.valueOf(next))));
                    }
                } else {
                    z = false;
                    break;
                }
            }
            z = true;
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Room room = (Room) it2.next();
                room.setLog_pb(string);
                room.setRequestId(string2);
            }
            if (!z) {
                ArrayList arrayList2 = new ArrayList(arrayList);
                c278660ApJ.h = arrayList2;
                List<Boolean> list = c278660ApJ.e;
                ((ArrayList) c278660ApJ.i).clear();
                if (Lists.isEmpty(arrayList2)) {
                    return;
                }
                for (i = 0; i < arrayList2.size(); i++) {
                    Room room2 = (Room) arrayList2.get(i);
                    Bundle bundleLIZJ = ArgumentsBuilder.LIZJ(room2);
                    ArrayList arrayList3 = (ArrayList) list;
                    if (arrayList3.size() == arrayList2.size()) {
                        bundleLIZJ.putBoolean("live.intent.extra.IS_PSEUDO_LIVING", ((Boolean) arrayList3.get(i)).booleanValue());
                    }
                    if (((HashMap) c278660ApJ.d).containsKey(Long.valueOf(room2.getId()))) {
                        bundleLIZJ.putInt("live.intent.extra.ITEM_TYPE", ((Integer) ((HashMap) c278660ApJ.d).get(Long.valueOf(room2.getId()))).intValue());
                    }
                    if (C274750Aj0.LIZ.getValue().booleanValue() && room2.isLiveTypeAudio() && room2.voiceLiveTheme != null) {
                        bundleLIZJ.putAll(((IRadioService) ServiceManager.getService(IRadioService.class)).convertVoiceLT2Bundle(room2.voiceLiveTheme));
                        c278660ApJ.f1363t.LIZIZ(room2.voiceLiveTheme, bundleLIZJ);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("get room");
                        sb.append(room2.voiceLiveTheme);
                        ALogger.i("radio_bg_optim", StringBuilderCache.release(sb));
                    }
                    ((ArrayList) c278660ApJ.i).add(bundleLIZJ);
                }
                return;
            }
            c278660ApJ.l = new HashMap(map);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void accept$429(Y.AConsumerS94S0100000_6 r11, java.lang.Object r12) {
        /*
            Method dump skipped, instructions count: 401
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AConsumerS94S0100000_6.accept$429(Y.AConsumerS94S0100000_6, java.lang.Object):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:75:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void accept$150(Y.AConsumerS94S0100000_6 r16, java.lang.Object r17) {
        /*
            Method dump skipped, instructions count: 540
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AConsumerS94S0100000_6.accept$150(Y.AConsumerS94S0100000_6, java.lang.Object):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x0189  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void accept$255(Y.AConsumerS94S0100000_6 r22, java.lang.Object r23) {
        /*
            Method dump skipped, instructions count: 772
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AConsumerS94S0100000_6.accept$255(Y.AConsumerS94S0100000_6, java.lang.Object):void");
    }

    public static final void accept$253(AConsumerS94S0100000_6 aConsumerS94S0100000_6, Object obj) throws JSONException {
        IKtvService iKtvService;
        IKtvService iKtvService2;
        C0C57 c0c57 = (C0C57) aConsumerS94S0100000_6.l0;
        IAudienceSetting iAudienceSetting = (IAudienceSetting) obj;
        c0c57.getClass();
        if (iAudienceSetting != null) {
            C0CB7.LJJIJIIJIL(iAudienceSetting.toString(), c0c57.g);
            PluginProperty<Boolean> pluginProperty = C0C07.LLFII;
            Boolean boolValueOf = Boolean.valueOf(iAudienceSetting.isAudioChatOnlyAcceptFollowerApply());
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, boolValueOf);
            PluginProperty<Boolean> pluginProperty2 = C0C07.LLFFF;
            Boolean boolValueOf2 = Boolean.valueOf(iAudienceSetting.isAudioChatAcceptNeedVerified());
            pluginProperty2.getClass();
            C289910BHu.LJ(pluginProperty2, boolValueOf2);
            ((C0C5B) c0c57.getViewInterface()).Ps0("data_voice_talk_apply_need_verify", iAudienceSetting.isAudioChatAcceptNeedVerified());
            PluginProperty<Boolean> pluginProperty3 = C0C07.LLJJ;
            Boolean boolValueOf3 = Boolean.valueOf(iAudienceSetting.isVideoTalkOnlyAcceptFollower());
            pluginProperty3.getClass();
            C289910BHu.LJ(pluginProperty3, boolValueOf3);
            PluginProperty<Boolean> pluginProperty4 = C0C07.LLJJIJIL;
            Boolean boolValueOf4 = Boolean.valueOf(iAudienceSetting.isAcceptNeedVerified());
            pluginProperty4.getClass();
            C289910BHu.LJ(pluginProperty4, boolValueOf4);
            ((C0C5B) c0c57.getViewInterface()).Ps0("data_video_talk_apply_need_verify", iAudienceSetting.isAcceptNeedVerified());
            c0c57.LJJJZ("fetchSetting", iAudienceSetting.getSettings());
            StringBuilder sb = StringBuilderCache.get();
            sb.append("call updateLinkSettingByWRDS, audienceSetting = ");
            sb.append(iAudienceSetting);
            String strRelease = StringBuilderCache.release(sb);
            ALogger.e("ttlive_link", strRelease);
            if (((Boolean) C0Q6W.G0.getValue(null, C0Q6W.LIZ[316])).booleanValue() && C309430Bxq.LJJI()) {
                TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
                TalkRoomBusinessFullLinkMonitor.LJJJJLL(strRelease, "from wrds");
            }
            if (iAudienceSetting.getSettings() != null) {
                ServiceManager.getService(IInteractService.class);
                IInteractService.linkMicSettings.postValue(KotlinTypeUtilsKt.LIZ(iAudienceSetting.getSettings()));
                ((IKtvService) ServiceManager.getService(IKtvService.class)).handleSettingUpdate(KotlinTypeUtilsKt.LIZ(iAudienceSetting.getSettings()));
            }
            DataCenter dataCenter = c0c57.mDataCenter;
            if (dataCenter != null) {
                dataCenter.lambda$put$1("cmd_open_paid_link_setting_panel_after_fetch_audience_setting", Boolean.TRUE);
            }
            for (ILinkmicSetting iLinkmicSetting : iAudienceSetting.getSettings()) {
                int key = iLinkmicSetting.getKey();
                if (key != 28) {
                    if (key != 29) {
                        if (key != 33) {
                            if (key != 34) {
                                if (key != 61) {
                                    if (key != 62) {
                                        if (key != 72) {
                                            if (key != 73) {
                                                if (key != 76) {
                                                    if (key != 77) {
                                                        switch (key) {
                                                            case 10:
                                                                PluginProperty<Boolean> pluginProperty5 = C0C07.LLJJ;
                                                                Boolean boolValueOf5 = Boolean.valueOf(iLinkmicSetting.isOpen());
                                                                pluginProperty5.getClass();
                                                                C289910BHu.LJ(pluginProperty5, boolValueOf5);
                                                                break;
                                                            case 11:
                                                                PluginProperty<Boolean> pluginProperty6 = C0C07.LLJJJ;
                                                                Boolean boolValueOf6 = Boolean.valueOf(iLinkmicSetting.isOpen());
                                                                pluginProperty6.getClass();
                                                                C289910BHu.LJ(pluginProperty6, boolValueOf6);
                                                                ((C0C5B) c0c57.getViewInterface()).Ps0("data_big_party_support_send_gift_to_linker", iLinkmicSetting.isOpen());
                                                                break;
                                                            case 12:
                                                                PluginProperty<Boolean> pluginProperty7 = C0C07.LLJILJIL;
                                                                Boolean boolValueOf7 = Boolean.valueOf(iLinkmicSetting.isOpen());
                                                                pluginProperty7.getClass();
                                                                C289910BHu.LJ(pluginProperty7, boolValueOf7);
                                                                break;
                                                            case 13:
                                                                ((C0C5B) c0c57.getViewInterface()).Ps0("data_intimate_chat_support_send_gift_to_linker", iLinkmicSetting.isOpen());
                                                                break;
                                                            case 14:
                                                                PluginProperty<Boolean> pluginProperty8 = C0C07.LJLJJLL;
                                                                Boolean boolValueOf8 = Boolean.valueOf(iLinkmicSetting.isOpen());
                                                                pluginProperty8.getClass();
                                                                C289910BHu.LJ(pluginProperty8, boolValueOf8);
                                                                break;
                                                            default:
                                                                switch (key) {
                                                                    case 18:
                                                                        ((C0C5B) c0c57.getViewInterface()).Ps0("data_audio_chat_support_send_gift_to_linker", iLinkmicSetting.isOpen());
                                                                        break;
                                                                    case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                                                                        PluginProperty<Integer> pluginProperty9 = C0C07.LJLJJL;
                                                                        Integer numValueOf = Integer.valueOf(iLinkmicSetting.getValue());
                                                                        pluginProperty9.getClass();
                                                                        C289910BHu.LJ(pluginProperty9, numValueOf);
                                                                        break;
                                                                    case 40:
                                                                        PluginProperty<Boolean> pluginProperty10 = C0C07.LLJJIJIIJIL;
                                                                        Boolean boolValueOf9 = Boolean.valueOf(iLinkmicSetting.isOpen());
                                                                        pluginProperty10.getClass();
                                                                        C289910BHu.LJ(pluginProperty10, boolValueOf9);
                                                                        break;
                                                                    case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                                                                        PluginProperty<Boolean> pluginProperty11 = C0C07.LJLLILLLL;
                                                                        Boolean boolValueOf10 = Boolean.valueOf(iLinkmicSetting.isOpen());
                                                                        pluginProperty11.getClass();
                                                                        C289910BHu.LJ(pluginProperty11, boolValueOf10);
                                                                        ((C0C5B) c0c57.getViewInterface()).Ps0("data_voice_chat_pre_online_on", iLinkmicSetting.isOpen());
                                                                        break;
                                                                    case 69:
                                                                        C0C57.LJLIIIL(iLinkmicSetting);
                                                                        break;
                                                                    case 82:
                                                                        PluginProperty<Boolean> pluginProperty12 = C0C07.LLJJI;
                                                                        Boolean boolValueOf11 = Boolean.valueOf(iLinkmicSetting.isOpen());
                                                                        pluginProperty12.getClass();
                                                                        C289910BHu.LJ(pluginProperty12, boolValueOf11);
                                                                        break;
                                                                    case 90:
                                                                        c0c57.LJJLJ(iLinkmicSetting);
                                                                        break;
                                                                    case 94:
                                                                        c0c57.LJJLIIIJILLIZJL(iLinkmicSetting);
                                                                        break;
                                                                    case 105:
                                                                        PluginProperty<Boolean> pluginProperty13 = C0C07.LJFF;
                                                                        Boolean boolValueOf12 = Boolean.valueOf(iLinkmicSetting.isOpen());
                                                                        pluginProperty13.getClass();
                                                                        C289910BHu.LJ(pluginProperty13, boolValueOf12);
                                                                        break;
                                                                    case 107:
                                                                        C0C57.LJJLIIJ(iLinkmicSetting);
                                                                        break;
                                                                    case 109:
                                                                        PluginProperty<Boolean> pluginProperty14 = C0C07.LJLLJ;
                                                                        Boolean boolValueOf13 = Boolean.valueOf(iLinkmicSetting.isOpen());
                                                                        pluginProperty14.getClass();
                                                                        C289910BHu.LJ(pluginProperty14, boolValueOf13);
                                                                        break;
                                                                    case 113:
                                                                        PluginProperty<Boolean> pluginProperty15 = C0C07.LLJLIL;
                                                                        Boolean boolValueOf14 = Boolean.valueOf(iLinkmicSetting.isOpen());
                                                                        pluginProperty15.getClass();
                                                                        C289910BHu.LJ(pluginProperty15, boolValueOf14);
                                                                        break;
                                                                    default:
                                                                        switch (key) {
                                                                            case MotionEventCompat.AXIS_GAS /* 22 */:
                                                                                PluginProperty<Boolean> pluginProperty16 = C0C07.LJIJI;
                                                                                Boolean boolValueOf15 = Boolean.valueOf(iLinkmicSetting.isOpen());
                                                                                pluginProperty16.getClass();
                                                                                C289910BHu.LJ(pluginProperty16, boolValueOf15);
                                                                                break;
                                                                            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                                                                                PluginProperty<Boolean> pluginProperty17 = C0C07.LJIJJ;
                                                                                Boolean boolValueOf16 = Boolean.valueOf(iLinkmicSetting.isOpen());
                                                                                pluginProperty17.getClass();
                                                                                C289910BHu.LJ(pluginProperty17, boolValueOf16);
                                                                                break;
                                                                            case 24:
                                                                                PluginProperty<Boolean> pluginProperty18 = C0C07.LLJJJIL;
                                                                                Boolean boolValueOf17 = Boolean.valueOf(iLinkmicSetting.isOpen());
                                                                                pluginProperty18.getClass();
                                                                                C289910BHu.LJ(pluginProperty18, boolValueOf17);
                                                                                c0c57.LLFII(iLinkmicSetting.isOpen());
                                                                                break;
                                                                            case MotionEventCompat.AXIS_TILT /* 25 */:
                                                                                ((C0C5B) c0c57.getViewInterface()).Ps0("data_support_send_gift_to_official_channel_host", iLinkmicSetting.isOpen());
                                                                                break;
                                                                            default:
                                                                                switch (key) {
                                                                                    case 52:
                                                                                        PluginProperty<Boolean> pluginProperty19 = LiveInfraPluginProperties.LIVE_BIG_PARTY_AUDIENCE_DEFAULT_OPEN_VIDEO;
                                                                                        Boolean boolValueOf18 = Boolean.valueOf(iLinkmicSetting.isOpen());
                                                                                        pluginProperty19.getClass();
                                                                                        C289910BHu.LJ(pluginProperty19, boolValueOf18);
                                                                                        InterfaceC309940Byf.o2.getClass();
                                                                                        if (C312800C7v.LIZ() == null || !VideoTalkRoomLinkTypeUtils.checkSetting()) {
                                                                                            break;
                                                                                        } else {
                                                                                            C312800C7v.LIZ().pd();
                                                                                            break;
                                                                                        }
                                                                                        break;
                                                                                    case 53:
                                                                                        if (C0Q6W.LJJLIIIJJI()) {
                                                                                            break;
                                                                                        } else {
                                                                                            PluginProperty<Boolean> pluginProperty20 = C0C07.LJZL;
                                                                                            Boolean boolValueOf19 = Boolean.valueOf(iLinkmicSetting.isOpen());
                                                                                            pluginProperty20.getClass();
                                                                                            C289910BHu.LJ(pluginProperty20, boolValueOf19);
                                                                                            if (!c0c57.LJLJJLL() || (iKtvService2 = (IKtvService) ServiceManager.getService(IKtvService.class)) == null) {
                                                                                                break;
                                                                                            } else {
                                                                                                iKtvService2.enableAtmosphere(iLinkmicSetting.isOpen());
                                                                                                break;
                                                                                            }
                                                                                        }
                                                                                        break;
                                                                                    case 54:
                                                                                        if (C0Q6W.LJJLIIIJJI()) {
                                                                                            break;
                                                                                        } else {
                                                                                            PluginProperty<Boolean> pluginProperty21 = C0C07.LLD;
                                                                                            Boolean boolValueOf20 = Boolean.valueOf(iLinkmicSetting.isOpen());
                                                                                            pluginProperty21.getClass();
                                                                                            C289910BHu.LJ(pluginProperty21, boolValueOf20);
                                                                                            if (!c0c57.LJLJJLL() || (iKtvService = (IKtvService) ServiceManager.getService(IKtvService.class)) == null) {
                                                                                                break;
                                                                                            } else {
                                                                                                iKtvService.enablePreviewSong(iLinkmicSetting.isOpen());
                                                                                                break;
                                                                                            }
                                                                                        }
                                                                                    case 55:
                                                                                        if (C0Q6W.LJJLIIIJJI()) {
                                                                                            break;
                                                                                        } else {
                                                                                            PluginProperty<Boolean> pluginProperty22 = C0C07.LLIIII;
                                                                                            Boolean boolValueOf21 = Boolean.valueOf(iLinkmicSetting.isOpen());
                                                                                            pluginProperty22.getClass();
                                                                                            C289910BHu.LJ(pluginProperty22, boolValueOf21);
                                                                                            if (c0c57.LJLJJLL()) {
                                                                                                C311320C2d.q.getClass();
                                                                                                if (C310650Bzo.LIZ() != null) {
                                                                                                    C310650Bzo.LIZ().Zk1();
                                                                                                    break;
                                                                                                } else {
                                                                                                    break;
                                                                                                }
                                                                                            } else {
                                                                                                break;
                                                                                            }
                                                                                        }
                                                                                }
                                                                        }
                                                                }
                                                        }
                                                    } else {
                                                        PluginProperty<Boolean> pluginProperty23 = C0C07.LLF;
                                                        Boolean boolValueOf22 = Boolean.valueOf(iLinkmicSetting.isOpen());
                                                        pluginProperty23.getClass();
                                                        C289910BHu.LJ(pluginProperty23, boolValueOf22);
                                                    }
                                                } else {
                                                    SelfDisciplineContext.i.getClass();
                                                    C311330C2e.LJIIIZ(iLinkmicSetting);
                                                }
                                            } else {
                                                C0C57.LJLIIL(iLinkmicSetting);
                                            }
                                        } else {
                                            C0C57.LJJLIIIJLLLLLLLZ(iLinkmicSetting, "AudApi");
                                        }
                                    } else {
                                        c0c57.LLFZ(iLinkmicSetting.isOpen());
                                    }
                                } else {
                                    VideoTalkIntegrationUtils.INSTANCE.updateAnchorEnableIntegrationLink(c0c57.f, c0c57.mDataCenter, iLinkmicSetting.getValue());
                                }
                            } else {
                                PluginProperty<Boolean> pluginProperty24 = C0C07.LLIIIILZ;
                                Boolean boolValueOf23 = Boolean.valueOf(iLinkmicSetting.isOpen());
                                pluginProperty24.getClass();
                                C289910BHu.LJ(pluginProperty24, boolValueOf23);
                                C311320C2d.q.getClass();
                                if (C310650Bzo.LIZ() != null) {
                                    C310650Bzo.LIZ().Zk1();
                                }
                            }
                        } else {
                            PluginProperty<Boolean> pluginProperty25 = LiveInfraPluginProperties.LINK_MIC_SUPPORT_CAMERA;
                            Boolean boolValueOf24 = Boolean.valueOf(iLinkmicSetting.isOpen());
                            pluginProperty25.getClass();
                            C289910BHu.LJ(pluginProperty25, boolValueOf24);
                            C311320C2d.q.getClass();
                            if (C310650Bzo.LIZ() != null) {
                                C310650Bzo.LIZ().al1();
                            }
                        }
                    } else {
                        PluginProperty<Boolean> pluginProperty26 = C0C07.LLILIL;
                        Boolean boolValueOf25 = Boolean.valueOf(iLinkmicSetting.isOpen());
                        pluginProperty26.getClass();
                        C289910BHu.LJ(pluginProperty26, boolValueOf25);
                    }
                } else {
                    PluginProperty<Boolean> pluginProperty27 = C0C07.LLILL;
                    Boolean boolValueOf26 = Boolean.valueOf(iLinkmicSetting.isOpen());
                    pluginProperty27.getClass();
                    C289910BHu.LJ(pluginProperty27, boolValueOf26);
                }
            }
        }
    }
}
