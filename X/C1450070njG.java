package X;

import X.C1637570sbg;
import X.C1906107Rw;
import X.C945080aal;
import X.InterfaceC1702306eo;
import Y.AConsumerS117S0100000_30;
import Y.AConsumerS140S0100000_53;
import Y.AConsumerS174S0000000_3;
import Y.AConsumerS91S0100000_3;
import Y.ADListenerS714S0100000_30;
import Y.AObjectS321S0100000_30;
import Y.AObjectS38S0000000_30;
import Y.ARunnableS145S0000000_3;
import Y.ARunnableS366S0100000_30;
import Y.ARunnableS40S0101000_30;
import android.app.ActivityManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Message;
import android.os.Process;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.commerce.DouPlusEntry;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.broadcast.BroadcastService;
import com.bytedance.android.live.broadcast.ToolbarSoundEffectBehavior;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.api.UpdateRoomInfoApi;
import com.bytedance.android.live.broadcast.api.model.PreviewDataTransferHolder;
import com.bytedance.android.live.broadcast.api.model.PreviewSourceParam;
import com.bytedance.android.live.broadcast.api.scope.BroadcastOnlyGlobalScope;
import com.bytedance.android.live.broadcast.dialog.LivePromptLocationDialog;
import com.bytedance.android.live.broadcast.floatview.BroadcastFloatWindowWidget;
import com.bytedance.android.live.broadcast.monitor.LiveBroadcastBaseMonitor;
import com.bytedance.android.live.broadcast.monitor.NewMonitorDepend;
import com.bytedance.android.live.broadcast.perftools.BroadcastKevaHelper;
import com.bytedance.android.live.broadcast.refactoring.ToolbarCameraMovementBehavior;
import com.bytedance.android.live.broadcast.utils.PauseCountdownHelper;
import com.bytedance.android.live.broadcast.utils.RoomEventReportHelper;
import com.bytedance.android.live.broadcast.widget.MagicGestureActivityAnchorWidget;
import com.bytedance.android.live.broadcast.widget.PixAutoWearPropWidget;
import com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.NewBroadcastMonitor;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.effect.LiveBeautifyDialogFragment;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.avadjust.LiveAVAdjustFragment;
import com.bytedance.android.live.effect.base.setting.LiveEffectSettings;
import com.bytedance.android.live.effect.beauty.LiveBeautyStayDialog;
import com.bytedance.android.live.effect.soundeffect.LiveSoundEffectHelper;
import com.bytedance.android.live.effect.template.BeautifyTemplate;
import com.bytedance.android.live.effect.view.EffectLiveBroadcastActivityProxy;
import com.bytedance.android.live.gift.IGiftServiceExternal;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.performance.api.IPerfToolsService;
import com.bytedance.android.live.pushstream.IPushStreamService;
import com.bytedance.android.live.room.IExternalFunctionInjector;
import com.bytedance.android.live.room.IMiddlewareRoomService;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.room.PermissionGrantStatus;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livehostapi.business.depend.hashtag.LiveHashTag;
import com.bytedance.android.livehostapi.foundation.depend.NewPluginType;
import com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_STREAM_ENABLE_SEI_SIGN;
import com.bytedance.android.livesdk.announce.AnnouncementInfo;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.api.RoomRetrofitApi;
import com.bytedance.android.livesdk.chatroom.event.CampaignStickerUpdateEvent;
import com.bytedance.android.livesdk.chatroom.interact.RadioStateCallback;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.config.LIVE_ANCHOR_STREAM_FORCE_CHANGE_PREVIEW_LAYOUT_PARAMS;
import com.bytedance.android.livesdk.config.LIVE_ANCHOR_VIDEO_MOCK_SIZE_CONFIG;
import com.bytedance.android.livesdk.config.LIVE_ENABLE_ADJUST_FULL_DISPLAY;
import com.bytedance.android.livesdk.config.LIVE_ENABLE_FIX_LIVE_END;
import com.bytedance.android.livesdk.config.PerformanceTestSettings;
import com.bytedance.android.livesdk.config.SOUND_EFFECT_FEATURE_ENABLE;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.config.setting.NewShellFragmentConfig;
import com.bytedance.android.livesdk.crash.LiveAnchorCrashObserver;
import com.bytedance.android.livesdk.interactivity.api.IPublicScreenService;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.lifecycle.ILifeCycleAware;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.message.model.InteractEffectInfoUpdateMessage;
import com.bytedance.android.livesdk.message.model.UpdateCampaignStickerMessage;
import com.bytedance.android.livesdk.model.LiveAudioBgConfig;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.utils.DouPlusUtil;
import com.bytedance.android.livesdk.utils.LiveBlurProcessor;
import com.bytedance.android.livesdk.utils.RoomMessageParams;
import com.bytedance.android.livesdk.utils.SettingKeyUtils;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneViewEntry;
import com.bytedance.android.livesdk.widgetdescriptor.loadstrategy.LiveComponentStrategySwitch;
import com.bytedance.android.livesdkapi.announcement.IAnnouncementService;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomSpecificSceneTypeInfo;
import com.bytedance.android.livesdkapi.depend.model.live.ShortTermIndicatorConfig;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.avframework.engine.IShortVideoPushManager;
import com.ss.avframework.livestreamv2.filter.IAudioFilterManager;
import com.ss.avframework.utils.AVLog;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS354S0000000_2;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.0njG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public class C1450070njG extends C04YA implements InterfaceC1453740npB, C061U, WeakHandler.IHandler, InterfaceC1448240ngJ, InterfaceC304790BqM, InterfaceC1450270nja, Observer<KVData> {
    public static final /* synthetic */ int T = 0;
    public C1450080njH A;
    public C1450640nkB B;
    public C1450660nkD C;
    public C1568405yJ D;
    public C1450740nkL E;
    public C304910BqY F;
    public C304780BqL G;
    public C1450090njI H;
    public C1450330njg I;

    /* renamed from: J, reason: collision with root package name */
    public C1450390njm f3339J;
    public LiveBeautyStayDialog K;
    public LiveAnchorCrashObserver L;
    public Surface M;
    public IShortVideoPushManager N;

    /* renamed from: O, reason: collision with root package name */
    public final C1450250njY f3340O;
    public C1433030nHm P;
    public final RunnableC275070AjW Q;
    public C1450160njP R;
    public C1434020nJN S;
    public InterfaceC1447900nfl c;
    public InterfaceC1450420njp d;
    public C0QCN e;
    public InterfaceC1447470nf4 f;
    public InterfaceC15942065x g;
    public Room h;
    public WidgetManager j;
    public C0QK2 k;
    public InterfaceC1450170njQ l;

    /* renamed from: m, reason: collision with root package name */
    public final WeakHandler f3341m;
    public DataCenter n;
    public ViewGroup o;
    public View p;
    public ViewGroup q;
    public HSImageView r;
    public long s;

    /* renamed from: t, reason: collision with root package name */
    public PixAutoWearPropWidget f3342t;
    public InterfaceC1450230njW u;
    public C0PMR v;
    public EffectLiveBroadcastActivityProxy w;
    public HSImageView x;
    public PauseCountdownHelper y;
    public boolean z;

    @Override // X.InterfaceC1453740npB
    public final InterfaceC316240CLb B3() {
        return null;
    }

    @Override // X.InterfaceC1453740npB
    public final void EO() {
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/live/broadcast/LiveBroadcastFragmentForStream";
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "LiveBroadcastFragmentForStream";
    }

    @Override // X.InterfaceC304790BqM
    public InterfaceC1450130njM gm(int i) {
        return null;
    }

    @Override // X.InterfaceC1453740npB
    public final C061U jd() {
        return this;
    }

    @Override // X.InterfaceC1453740npB
    public final void jf(RunnableC1453900npR runnableC1453900npR) {
    }

    @Override // X.C061U
    public final void reportLiveEndMonitor(String str, int i, String str2) {
    }

    @Override // X.InterfaceC1453980npZ
    public final void t4(InterfaceC1439640nSR interfaceC1439640nSR) {
    }

    @Override // X.InterfaceC1453740npB, X.InterfaceC1453980npZ
    public final void v4(FrameLayout frameLayout, FragmentManager fragmentManager) {
    }

    @Override // X.InterfaceC1453980npZ
    public final void yc(InterfaceC1439650nSS interfaceC1439650nSS) {
    }

    @Override // X.C061U
    public final ViewGroup TF() {
        return this.o;
    }

    @Override // X.InterfaceC1453740npB
    public final DataCenter getDataCenter() {
        return this.n;
    }

    /* JADX WARN: Type inference failed for: r0v92, types: [X.0nHm] */
    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        RoomSpecificSceneTypeInfo roomSpecificSceneTypeInfo;
        User owner;
        ImageModel avatarThumb;
        RoomContext roomContextVo1;
        super.onViewCreated(view, bundle);
        PluginProperty<Long> pluginProperty = LivePluginProperties.LIVE_BROADCAST_PAGE_START_TIME;
        Long lValueOf = Long.valueOf(System.currentTimeMillis());
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, lValueOf);
        WidgetManager widgetManagerOf = WidgetManager.of(this, getView());
        widgetManagerOf.setDataCenter(this.n);
        this.j = widgetManagerOf;
        this.r = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.oz5);
        this.q = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.ulv);
        Room currentRoom = ((ILiveRoomService) ServiceManager.getService(IRoomService.class)).getCurrentRoom();
        this.h = currentRoom;
        if (Room.isValid(currentRoom) && this.h.getStreamUrl() != null) {
            Room room = this.h;
            long id = room != null ? room.getId() : 0L;
            if (C944830aaM.LIZ.getValue().booleanValue()) {
                PluginProperty<Long> pluginProperty2 = LivePluginProperties.LIVE_LAST_START_LIVE_ROOM_ID;
                Long lValueOf2 = Long.valueOf(id);
                pluginProperty2.getClass();
                C289910BHu.LJ(pluginProperty2, lValueOf2);
                PluginProperty<Integer> pluginProperty3 = LivePluginProperties.LIVE_LAST_START_LIVE_PROCESS_ID;
                Integer numValueOf = Integer.valueOf(Process.myPid());
                pluginProperty3.getClass();
                C289910BHu.LJ(pluginProperty3, numValueOf);
                ComponentCallbacks2C1450350nji componentCallbacks2C1450350nji = ComponentCallbacks2C1450350nji.a;
                ComponentCallbacks2C1450350nji.b = this.h.getLiveRoomMode();
                C1448120ng7.LIZJ();
                Keva keva = BroadcastKevaHelper.LIZ;
                BroadcastKevaHelper.LIZJ("trim_level_key", String.valueOf(1));
                C442650HHg.LIZ().registerComponentCallbacks(componentCallbacks2C1450350nji);
            }
            if (rL() != null) {
                List<View> listXC = rL().xC();
                this.x = (HSImageView) listXC.get(0);
                this.o = (ViewGroup) listXC.get(1);
                this.q = (ViewGroup) listXC.get(1);
                this.p = listXC.get(2);
                rL().wC(this.h);
            }
            IPerfToolsService iPerfToolsService = C304760BqJ.LIZ;
            C1450080njH c1450080njH = this.A;
            ViewGroup viewGroup = this.o;
            c1450080njH.getClass();
            if (viewGroup != null && LIVE_ENABLE_FIX_LIVE_END.INSTANCE.getValue().booleanValue()) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewGroup.getLayoutParams();
                layoutParams.leftMargin = 1;
                layoutParams.rightMargin = 1;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, layoutParams);
            }
            LiveAnchorCrashObserver liveAnchorCrashObserver = this.L;
            if (liveAnchorCrashObserver != null) {
                liveAnchorCrashObserver.LIZ(this.h);
            }
            this.n.lambda$put$1("data_room", this.h);
            DataCenter dataCenter = this.n;
            Boolean bool = Boolean.TRUE;
            dataCenter.lambda$put$1("data_is_anchor", bool);
            RoomContext dataContext = getDataContext();
            dataContext.getRoom().setValue(this.h);
            C1450390njm c1450390njm = this.f3339J;
            Room room2 = this.h;
            c1450390njm.f3344t = room2;
            this.E = new C1450740nkL(this, room2, this.n, this.k, this.c, this.d);
            this.I = new C1450330njg(this, this.n, this.k, this.f3339J);
            this.F = new C304910BqY(this, this.n, this.f3339J);
            this.j.load(this.f3339J);
            this.j.load(this.E);
            this.j.load(this.A);
            this.j.load(this.F);
            this.j.load(this.G);
            this.j.load(this.I);
            C1450640nkB c1450640nkB = new C1450640nkB(this, this.n, this.h.getStreamUrlExtraSafely(), dataContext);
            this.B = c1450640nkB;
            C1450660nkD c1450660nkD = this.C;
            Room room3 = this.h;
            View view2 = this.p;
            HSImageView hSImageView = this.x;
            ViewGroup viewGroup2 = this.o;
            c1450660nkD.j = room3;
            c1450660nkD.k = view2;
            c1450660nkD.l = hSImageView;
            c1450660nkD.f3345m = viewGroup2;
            Fragment fragment = (Fragment) c1450660nkD.g;
            fragment.getClass();
            c1450660nkD.n = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(fragment.getView(), R.id.amg);
            c1450660nkD.o = c1450640nkB;
            c1450640nkB.LJII = c1450660nkD;
            c1450660nkD.b = true;
            IInteractGameService iInteractGameService = (IInteractGameService) ServiceManager.getService(IInteractGameService.class);
            Fragment fragment2 = (Fragment) c1450660nkD.g;
            fragment2.getClass();
            iInteractGameService.initGameContext(fragment2, true);
            ((IInteractGameService) ServiceManager.getService(IInteractGameService.class)).executeEnterRoomTask(true, c1450660nkD.j);
            c1450660nkD.q = ((RoomRetrofitApi) LiveClient.get().getService(RoomRetrofitApi.class)).getAudienceGiftAuthInfo(c1450660nkD.j.getId(), c1450660nkD.j.getOwnerUserIdString()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS174S0000000_3(2), new AConsumerS174S0000000_3(3));
            C1568405yJ c1568405yJ = this.D;
            Room room4 = this.h;
            c1568405yJ.a = room4;
            if (room4.welfareProjectInfo != null) {
                dataContext.Eo1().setValue(c1568405yJ.a.welfareProjectInfo);
            }
            C1783506ru c1783506ru = new C1783506ru();
            dataContext.qm1().setValue(c1783506ru);
            C1783606rv c1783606rv = C1783506ru.d;
            Map<String, String> map = c1568405yJ.a.anchorAbMap;
            c1783606rv.getClass();
            C1783606rv.LIZLLL(c1783506ru, map);
            this.D.getClass();
            PreviewDataTransferHolder previewDataTransferHolder = C1446050ncm.LIZ;
            if (previewDataTransferHolder != null) {
                PreviewSourceParam previewSourceParam = previewDataTransferHolder.getPreviewSourceParam();
                if (previewSourceParam != null) {
                    dataContext.ro1().LIZLLL(previewSourceParam);
                }
                dataContext.al1().setValue(previewDataTransferHolder.getPaidLiveCreateRights());
                C951570alE c951570alE = dataContext.t6;
                KProperty<?>[] kPropertyArr = MiddlewareRoomContext.z8;
                ((InterfaceC1162304Zu) c951570alE.LIZ(dataContext, kPropertyArr[195])).setValue(Boolean.valueOf(previewDataTransferHolder.getReplayRight()));
                ((InterfaceC1162304Zu) dataContext.v6.LIZ(dataContext, kPropertyArr[197])).setValue(Long.valueOf(previewDataTransferHolder.getOwnerIdOfSellTicket()));
                dataContext.Bm1().LIZLLL(previewDataTransferHolder.getPreviewParameters());
            }
            C1446050ncm.LIZ = null;
            C1450080njH c1450080njH2 = this.A;
            ViewGroup viewGroup3 = this.q;
            ViewGroup viewGroup4 = this.o;
            c1450080njH2.getClass();
            dataContext.il1().setValue(new WeakReference<>(viewGroup3));
            WeakReference weakReference = new WeakReference(viewGroup4);
            C951570alE c951570alE2 = dataContext.x5;
            KProperty<?>[] kPropertyArr2 = MiddlewareRoomContext.z8;
            ((InterfaceC1162304Zu) c951570alE2.LIZ(dataContext, kPropertyArr2[147])).setValue(weakReference);
            C1450090njI c1450090njI = this.H;
            Bundle arguments = getArguments();
            Room room5 = this.h;
            c1450090njI.getClass();
            if (arguments != null) {
                Bundle bundle2 = arguments.getBundle(MiPushMessage.KEY_EXTRA);
                DouPlusUtil.LJIIJ(bundle2 == null ? null : (DouPlusEntry) bundle2.getSerializable("data_dou_plus_promote_entry"), room5, c1450090njI.LIZIZ);
                c1450090njI.LIZIZ.lambda$put$1("data_live_scheduled_info", bundle2 == null ? null : bundle2.getSerializable("data_live_scheduled_info"));
                ((IAnnouncementService) ServiceManager.getService(IAnnouncementService.class)).setAnnouncementInfo(c1450090njI.LIZJ, bundle2 == null ? null : (AnnouncementInfo) bundle2.getSerializable("data_live_announcement_info"));
                c1450090njI.LIZIZ.lambda$put$1("data_live_broadcast_preview_info", bundle2 == null ? null : bundle2.getSerializable("data_live_broadcast_preview_info"));
                c1450090njI.LIZIZ.lambda$put$1("data_welfare_permission_info", bundle2 == null ? null : bundle2.getParcelable("data_welfare_permission_info"));
                c1450090njI.LIZIZ.lambda$put$1("data_anchor_welfare_id", Long.valueOf(bundle2 == null ? 0L : bundle2.getLong("data_anchor_welfare_id", 0L)));
                c1450090njI.LIZIZ.lambda$put$1("data_anchor_welfare_frequency", Long.valueOf(bundle2 != null ? bundle2.getLong("data_anchor_welfare_frequency", 15L) : 15L));
                c1450090njI.LIZIZ.lambda$put$1("data_hash_tag_use_info", bundle2 == null ? null : bundle2.getParcelable("data_hash_tag_use_info"));
                LiveHashTag liveHashTag = bundle2 != null ? (LiveHashTag) bundle2.getSerializable("cmd_update_live_challenge") : null;
                c1450090njI.LIZIZ.lambda$put$1("cmd_update_live_challenge", liveHashTag);
                if (liveHashTag != null && liveHashTag.getTaskId() != null && !liveHashTag.getTaskId().isEmpty()) {
                    ALogger.d("LiveBroadcastFragment", String.format("get task id [%s] from challenge, start put toast", liveHashTag.getTaskId()));
                    c1450090njI.LIZIZ.lambda$put$1("data_need_show_task_challenge_toast", Boolean.valueOf(!liveHashTag.challengeTaskOptional));
                    String str = liveHashTag.taskStickerId;
                    boolean z = (str == null || str.isEmpty()) ? false : true;
                    ALogger.d("LiveBroadcastFragment", String.format("get task sticker id [%s] from challenge", liveHashTag.taskStickerId));
                    c1450090njI.LIZIZ.lambda$put$1("data_need_show_task_sticker_toast", Boolean.valueOf(z && !liveHashTag.stickerTaskOptional));
                }
                c1450090njI.LIZIZ.lambda$put$1("from_promote_live", Boolean.valueOf(bundle2 != null && bundle2.getBoolean("from_promote_live")));
                c1450090njI.LIZIZ.lambda$put$1("data_commerce_task_id", bundle2 == null ? "" : bundle2.getString("data_commerce_task_id", ""));
                if (bundle2 != null) {
                    ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
                    Bundle bundle3 = bundle2.getBundle("source_params");
                    if (bundle3 != null) {
                        if (bundle3.containsKey("enter_from_merge")) {
                            filter.put("enter_from_merge", bundle3.getString("enter_from_merge", ""));
                        } else {
                            filter.getMap().remove("enter_from_merge");
                        }
                        if (bundle3.containsKey("enter_from")) {
                            String string = bundle3.getString("enter_from", "");
                            filter.put("enter_from", string);
                            c1450090njI.LIZ().tm1().setValue(string);
                        } else {
                            filter.getMap().remove("enter_from");
                        }
                        if (bundle3.containsKey("enter_method")) {
                            String string2 = bundle3.getString("enter_method", "");
                            filter.put("enter_method", string2);
                            filter.put("open_source", string2);
                            filter.put("source", string2);
                        } else {
                            filter.getMap().remove("enter_method");
                            filter.getMap().remove("open_source");
                            filter.getMap().remove("source");
                        }
                        if (filter instanceof C274770Aj2) {
                            if (bundle3.containsKey("shoot_way")) {
                                ((C274770Aj2) filter).LJI = bundle3.getString("shoot_way");
                            }
                            if (bundle3.containsKey("need_invite")) {
                                ((C274770Aj2) filter).LJII = bundle3.getBoolean("need_invite");
                            }
                            if (bundle3.containsKey("play_mode") && (roomContextVo1 = RoomContext.vo1()) != null) {
                                roomContextVo1.Jl1().setValue(bundle3.getIntegerArrayList("play_mode"));
                            }
                        }
                    } else {
                        ((C274770Aj2) filter).LJII = false;
                        RoomContext roomContextVo12 = RoomContext.vo1();
                        if (roomContextVo12 != null) {
                            roomContextVo12.Jl1().setValue(null);
                        }
                        Map<String, String> map2 = filter.getMap();
                        if (map2 != null) {
                            map2.remove("enter_from_merge");
                            map2.remove("enter_from");
                            map2.remove("enter_method");
                            map2.remove("open_source");
                            map2.remove("source");
                        }
                    }
                    Bundle bundle4 = bundle2.getBundle("source_params");
                    if (bundle4 != null) {
                        if (bundle4.containsKey("open_panel_type") && RoomContext.vo1() != null) {
                            RoomContext.vo1().im1().setValue(Integer.valueOf(bundle4.getInt("open_panel_type")));
                        }
                        if (bundle4.containsKey("ktv_type") && RoomContext.vo1() != null) {
                            RoomContext roomContextVo13 = RoomContext.vo1();
                            ((InterfaceC1162304Zu) roomContextVo13.x6.LIZ(roomContextVo13, kPropertyArr2[199])).setValue(Integer.valueOf(bundle4.getInt("ktv_type")));
                        }
                        if (bundle4.containsKey("platform_activity_id") && RoomContext.vo1() != null) {
                            RoomContext.vo1().vm1().setValue(bundle4.getString("platform_activity_id"));
                        }
                        if (bundle4.containsKey("open_panel_type") && bundle4.containsKey("platform_activity_id")) {
                            int i = bundle4.getInt("open_panel_type");
                            String string3 = bundle4.getString("platform_activity_id");
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("receive params : openPanelType = ");
                            sb.append(i);
                            sb.append(", platformActivityId = ");
                            sb.append(string3);
                            ALogger.d("receive_open_panel_for_schema_event", StringBuilderCache.release(sb));
                            if (string3 != null) {
                                C0CB7.LJJJJLL(i, string3);
                            }
                        }
                        if (bundle4.containsKey("ktv_order_label_name")) {
                            if (bundle4.containsKey("first_level_tab_ser")) {
                                if (RoomContext.vo1() != null) {
                                    RoomContext roomContextVo14 = RoomContext.vo1();
                                    ((InterfaceC1162304Zu) roomContextVo14.t7.LIZ(roomContextVo14, kPropertyArr2[244])).setValue(new Pair(Integer.valueOf(bundle4.getInt("first_level_tab_ser")), bundle4.getString("ktv_order_label_name")));
                                }
                            } else if (RoomContext.vo1() != null) {
                                RoomContext roomContextVo15 = RoomContext.vo1();
                                ((InterfaceC1162304Zu) roomContextVo15.s7.LIZ(roomContextVo15, kPropertyArr2[243])).setValue(bundle4.getString("ktv_order_label_name"));
                            }
                        }
                    }
                }
            }
            ILiveLogFilter filter2 = C2359291HGy.LIZLLL().getFilter(Room.class);
            if (filter2 instanceof C921690Zz2) {
                filter2.setData(this.h);
            }
            if (ServiceManager.getService(IInteractService.class) != null) {
                android.util.Pair<String, InterfaceC2359281HGx> pairProvideFunctionTypeLogInjector = ((IInteractService) ServiceManager.getService(IInteractService.class)).provideFunctionTypeLogInjector();
                if (pairProvideFunctionTypeLogInjector != null) {
                    C2359291HGy.LIZLLL().addSendLogFilter(pairProvideFunctionTypeLogInjector.first, (InterfaceC2359281HGx) pairProvideFunctionTypeLogInjector.second);
                }
                android.util.Pair<String, InterfaceC2359281HGx> pairProvidePlayModeLogInjector = ((IInteractService) ServiceManager.getService(IInteractService.class)).providePlayModeLogInjector();
                if (pairProvidePlayModeLogInjector != null) {
                    C2359291HGy.LIZLLL().addSendLogFilter(pairProvidePlayModeLogInjector.first, (InterfaceC2359281HGx) pairProvidePlayModeLogInjector.second);
                }
                android.util.Pair<String, InterfaceC2359281HGx> pairProvideChorusInfoLogInjector = ((IInteractService) ServiceManager.getService(IInteractService.class)).provideChorusInfoLogInjector();
                if (pairProvideChorusInfoLogInjector != null) {
                    C2359291HGy.LIZLLL().addSendLogFilter(pairProvideChorusInfoLogInjector.first, (InterfaceC2359281HGx) pairProvideChorusInfoLogInjector.second);
                }
                android.util.Pair<String, InterfaceC2359281HGx> pairProvideStageModeLogInjector = ((IKtvService) ServiceManager.getService(IKtvService.class)).provideStageModeLogInjector();
                if (pairProvideStageModeLogInjector != null) {
                    C2359291HGy.LIZLLL().addSendLogFilter(pairProvideStageModeLogInjector.first, (InterfaceC2359281HGx) pairProvideStageModeLogInjector.second);
                }
                android.util.Pair<String, InterfaceC2359281HGx> pairProvideKtvBizParamInjector = ((IKtvService) ServiceManager.getService(IKtvService.class)).provideKtvBizParamInjector();
                if (pairProvideKtvBizParamInjector != null) {
                    C2359291HGy.LIZLLL().addSendLogFilter(pairProvideKtvBizParamInjector.first, (InterfaceC2359281HGx) pairProvideKtvBizParamInjector.second);
                }
                android.util.Pair<String, InterfaceC2359281HGx> pairProvideFunctionType2LogInjector = ((IInteractService) ServiceManager.getService(IInteractService.class)).provideFunctionType2LogInjector();
                if (pairProvideFunctionType2LogInjector != null) {
                    C2359291HGy.LIZLLL().addSendLogFilter(pairProvideFunctionType2LogInjector.first, (InterfaceC2359281HGx) pairProvideFunctionType2LogInjector.second);
                }
                PluginProperty<Boolean> pluginProperty4 = LivePluginProperties.LIVE_BROADCAST_RESTART_POPUP_IS_SHOWING;
                pluginProperty4.getClass();
                C289910BHu.LJ(pluginProperty4, bool);
            }
            boolean z2 = C0Q66.LIZ.getValue().booleanValue() && this.h.linkMicScene == 9;
            if (this.h.isLiveTypeAudio() && !z2) {
                HSImageView hSImageView2 = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.vbn);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.vbo);
                hSImageView2.setVisibility(0);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                ImageLoader.LJIIIZ(hSImageView2, this.h.getOwner().getAvatarLarge(), new LiveBlurProcessor(5, UIUtils.getScreenWidth(getContext()) / UIUtils.getScreenHeight(getContext()), null));
            }
            C1450080njH c1450080njH3 = this.A;
            c1450080njH3.getClass();
            c1450080njH3.f = ((RoomRetrofitApi) LiveClient.get().getService(RoomRetrofitApi.class)).fetchAudioChatSwitch(c1450080njH3.e.getId()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS140S0100000_53(c1450080njH3, 11), new AConsumerS91S0100000_3(c1450080njH3, 9));
            wV();
            if (this.h.isLiveTypeAudio()) {
                if (z2) {
                    this.r.setVisibility(8);
                } else {
                    LiveImageUtils.LJIIZILJ(this.r, LiveAudioBgConfig.getBackgroundByUserId(C902770ZMy.LIZ.getValue(), this.h.getOwnerUserIdString()), R.drawable.__res_0x7f0860af);
                }
                InterfaceC1450420njp interfaceC1450420njp = this.d;
                if (interfaceC1450420njp != null) {
                    BroadcastFloatWindowWidget broadcastFloatWindowWidgetLIZ = interfaceC1450420njp.LIZ(this.h);
                    this.u = broadcastFloatWindowWidgetLIZ;
                    WidgetManager widgetManager = this.j;
                    broadcastFloatWindowWidgetLIZ.getClass();
                    widgetManager.load(broadcastFloatWindowWidgetLIZ);
                }
            } else {
                this.r.setVisibility(8);
            }
            String str2 = this.h.isMediaRoom() ? "media" : "";
            RoomMessageParams.Builder builder = new RoomMessageParams.Builder();
            Room room6 = this.h;
            builder.setRoomId(room6 == null ? 0L : room6.getId());
            builder.setAnchor(true);
            builder.setMedia(this.h.isMediaRoom());
            builder.setRoomTag(str2);
            Room room7 = this.h;
            builder.setWrdsManager(C1461740o25.LJFF(room7 == null ? 0L : room7.getId(), dataContext));
            String ownerUserIdString = this.h.getOwnerUserIdString();
            builder.LIZIZ = ownerUserIdString;
            UserIdCompat.CC.toAwemeUserId(ownerUserIdString);
            builder.setSupportDispatchControl(LiveComponentStrategySwitch.enableAnchorStrategy());
            C1DHJ c1dhjLIZ = C1407680mct.LIZ(getContext(), builder.build());
            this.n.lambda$put$1("data_message_manager", c1dhjLIZ);
            dataContext.LJIIL().LIZLLL(c1dhjLIZ);
            RoomEventReportHelper.LIZ = this.h.getRoomId();
            uV(false);
            this.f3342t = new PixAutoWearPropWidget();
            this.j.load(this.f3342t);
            if (LiveConfigSettingKeysCollection$LIVE_STREAM_ENABLE_SEI_SIGN.INSTANCE.getValue().booleanValue()) {
                C0PMR c0pmr = new C0PMR(vG());
                this.v = c0pmr;
                c0pmr.a = dataContext;
                this.j.load(this.v);
            }
            Room room8 = this.h;
            if (room8 != null && !room8.isLiveTypeAudio()) {
                this.j.load(new MagicGestureActivityAnchorWidget(vG()));
            }
            if (LIVE_ANCHOR_STREAM_FORCE_CHANGE_PREVIEW_LAYOUT_PARAMS.INSTANCE.getValue().booleanValue() && this.o != null) {
                Display display = ((DisplayManager) getActivity().getSystemService("display")).getDisplay(0);
                DisplayMetrics displayMetrics = new DisplayMetrics();
                display.getRealMetrics(displayMetrics);
                if (displayMetrics.heightPixels >= displayMetrics.widthPixels) {
                    FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
                    layoutParams2.leftMargin = 0;
                    layoutParams2.rightMargin = 0;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.o, layoutParams2);
                }
            }
            Room room9 = this.h;
            boolean z3 = (room9 == null || room9.getOwner() == null || this.h.getOwner().subscribe == null || this.h.getOwner().subscribe.getOpen() != 1) ? false : true;
            Room room10 = this.h;
            if (room10 != null && (room10.isPaidRoom() || z3)) {
                long roomId = this.h.getRoomId();
                int iHashCode = hashCode();
                FragmentActivity activity = getActivity();
                DataCenter dataCenter2 = this.n;
                C1640506Ns c1640506Ns = new C1640506Ns(getDataContext());
                AObjectS38S0000000_30 aObjectS38S0000000_30 = new AObjectS38S0000000_30(4);
                AObjectS38S0000000_30 aObjectS38S0000000_302 = new AObjectS38S0000000_30(4);
                PaidSceneViewEntry paidSceneViewEntry = PaidSceneViewEntry.ANCHOR;
                C07PC.LJ(roomId, iHashCode, activity, this, dataCenter2, c1640506Ns, aObjectS38S0000000_30, aObjectS38S0000000_302, paidSceneViewEntry);
                C07PC.LIZLLL(this.h.getRoomId(), hashCode(), paidSceneViewEntry);
            }
            if (LiveEffectSettings.LIVE_ANCHOR_PREVIEW_ENABLE_CAMPAIGN_EFFECT_INSERT.getValue().booleanValue()) {
                this.P = new OnMessageListener() { // from class: X.0nHm
                    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
                    public final void onMessage(IMessage iMessage) {
                        this.a.getClass();
                        if (LiveEffectSettings.LIVE_ANCHOR_PREVIEW_ENABLE_CAMPAIGN_EFFECT_INSERT.getValue().booleanValue() && (iMessage instanceof UpdateCampaignStickerMessage)) {
                            LiveEffectContextFactoryDelegate$Type liveEffectContextFactoryDelegate$Type = LiveEffectContextFactoryDelegate$Type.DEFAULT;
                            List<String> list = LiveEffectContext.LJII;
                            C1435400nLb.LIZ(liveEffectContextFactoryDelegate$Type).LIZIZ().LJIIJ().LJIILL(C1431860nFt.LIZJ, "campaign", 0, 0, "0", null, new InterfaceC1427840n9P() { // from class: X.0nHn
                                @Override // X.InterfaceC1427840n9P
                                public final void LIZ() {
                                }

                                @Override // X.InterfaceC1427840n9P
                                public final void LIZIZ(List<Effect> list2) {
                                    RxBus.LIZJ().LIZ(new CampaignStickerUpdateEvent());
                                }
                            });
                        } else {
                            if (!(iMessage instanceof InteractEffectInfoUpdateMessage)) {
                                return;
                            }
                            LiveEffectContextFactoryDelegate$Type liveEffectContextFactoryDelegate$Type2 = LiveEffectContextFactoryDelegate$Type.DEFAULT;
                            List<String> list2 = LiveEffectContext.LJII;
                            InteractEffectInfoUpdateMessage interactEffectInfoUpdateMessage = (InteractEffectInfoUpdateMessage) iMessage;
                            C1435400nLb.LIZ(liveEffectContextFactoryDelegate$Type2).LIZIZ().LJIIIIZZ().LIZJ(new C1433020nHl(String.valueOf(interactEffectInfoUpdateMessage.a), interactEffectInfoUpdateMessage.b, interactEffectInfoUpdateMessage.c, String.valueOf(interactEffectInfoUpdateMessage.d), String.valueOf(interactEffectInfoUpdateMessage.e), String.valueOf(interactEffectInfoUpdateMessage.f), interactEffectInfoUpdateMessage.g));
                        }
                    }
                };
                c1dhjLIZ.addMessageListener(MessageType.ANCHOR_UPDATE_CAMPAIGN_STICKER_MESSAGE.getIntType(), this.P);
                c1dhjLIZ.addMessageListener(MessageType.INTERACT_EFFECT_INFO_UPDATE_MESSAGE.getIntType(), this.P);
            }
            Room room11 = this.h;
            InterfaceC639450Ovs liveStream = vG();
            Intrinsics.checkNotNullParameter(liveStream, "liveStream");
            if (room11 == null || (roomSpecificSceneTypeInfo = room11.sceneTypeInfo) == null || !roomSpecificSceneTypeInfo.isLandscapeVertical() || (owner = room11.getOwner()) == null || (avatarThumb = owner.getAvatarThumb()) == null) {
                return;
            }
            Observable<Bitmap> observableLJIIJ = LiveImageUtils.LJIIJ(avatarThumb);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            observableLJIIJ.compose(new C945080aal()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS887S0100000_3(liveStream, 0), 17), new AConsumerS117S0100000_30((Function1) AFLambdaS355S0000000_3.get$arr$(0), 17));
            return;
        }
        C936910aNa.LJII("ttlive_start_live_room_null", 0, new HashMap());
        if (getActivity() != null) {
            getActivity().finish();
        }
    }

    @Override // X.C061U
    public final View.OnTouchListener Rg() {
        return this.C.w;
    }

    @Override // X.InterfaceC1453740npB
    public final InterfaceC639450Ovs getLiveStream() {
        return vG();
    }

    public final InterfaceC639450Ovs vG() {
        return this.k.vG();
    }

    @Override // X.C061U
    public final DialogInterface.OnKeyListener zb() {
        return this.C.v;
    }

    @Override // X.InterfaceC1453740npB
    public final boolean LJJJIL() {
        C1450330njg c1450330njg = this.I;
        if (c1450330njg != null) {
            return c1450330njg.e;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0njP] */
    @Override // X.InterfaceC1453740npB
    public final AbstractC1554105w0 aq() {
        if (this.R == null) {
            this.R = new AbstractC1554105w0() { // from class: X.0njP
                @Override // X.AbstractC1554105w0
                public final void LIZ(C1481430oXq c1481430oXq) {
                    C1461640o1v c1461640o1v = this.LIZ.E.f;
                    if (c1461640o1v != null) {
                        c1461640o1v.LJJJJLI(c1481430oXq);
                    }
                }
            };
        }
        return this.R;
    }

    @Override // X.C061U
    public final RadioStateCallback getRadioStateCallback() {
        InterfaceC1450230njW interfaceC1450230njW = this.u;
        if (interfaceC1450230njW != null) {
            return interfaceC1450230njW.getRadioStateCallback();
        }
        return null;
    }

    public final InterfaceC1450140njN rL() {
        InterfaceC1450170njQ interfaceC1450170njQ = this.l;
        if (interfaceC1450170njQ == null) {
            return null;
        }
        return interfaceC1450170njQ.rL();
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0nJN] */
    @Override // X.InterfaceC1453740npB
    public final C061O U8() {
        if (this.S == null && this.w != null) {
            this.S = new C061O() { // from class: X.0nJN
                @Override // X.C061O
                public final void LIZ(float f) {
                    final int i;
                    C1450070njG c1450070njG = this.LIZ;
                    c1450070njG.getClass();
                    if (f > 0.0f) {
                        i = 1;
                    } else {
                        i = 2;
                    }
                    if (c1450070njG.getContext() != null) {
                        LiveEffectContextFactoryDelegate$Type liveEffectContextFactoryDelegate$Type = C1433200nI3.LIZ;
                        C1436560nNT<Boolean> c1436560nNT = InterfaceC1432320nGd.LJJJJIZL;
                        LiveEffectContextFactoryDelegate$Type liveEffectContextFactoryDelegate$Type2 = C1433200nI3.LIZ;
                        if (c1436560nNT.LIZ(liveEffectContextFactoryDelegate$Type2).booleanValue()) {
                            List<String> list = LiveEffectContext.LJII;
                            if (C1435400nLb.LIZ(liveEffectContextFactoryDelegate$Type2).LIZIZ().LJIIJJI().LIZ()) {
                                if (c1450070njG.K == null) {
                                    c1450070njG.K = new LiveBeautyStayDialog(c1450070njG.getContext());
                                }
                                c1450070njG.K.setCallback(new Function0() { // from class: X.0nJO
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        if (i == 2) {
                                            LiveEffectContext.LJIIIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZIZ().LJI().LIZIZ("live_take_detail");
                                        } else {
                                            LiveEffectContext.LJIIIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZIZ().LJI().LIZJ("live_take_detail");
                                        }
                                        return Unit.INSTANCE;
                                    }
                                });
                                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(c1450070njG.K);
                                return;
                            }
                        }
                    }
                    if (i == 2) {
                        LiveEffectContextFactoryDelegate$Type liveEffectContextFactoryDelegate$Type3 = LiveEffectContextFactoryDelegate$Type.DEFAULT;
                        List<String> list2 = LiveEffectContext.LJII;
                        C1435400nLb.LIZ(liveEffectContextFactoryDelegate$Type3).LIZIZ().LJI().LIZIZ("live_take_detail");
                    } else {
                        LiveEffectContextFactoryDelegate$Type liveEffectContextFactoryDelegate$Type4 = LiveEffectContextFactoryDelegate$Type.DEFAULT;
                        List<String> list3 = LiveEffectContext.LJII;
                        C1435400nLb.LIZ(liveEffectContextFactoryDelegate$Type4).LIZIZ().LJI().LIZJ("live_take_detail");
                    }
                }
            };
        }
        return this.S;
    }

    @Override // X.InterfaceC1453740npB
    public final RoomContext getDataContext() {
        C1450090njI c1450090njI = this.H;
        if (c1450090njI != null) {
            return c1450090njI.LIZ();
        }
        return new C1450090njI(getContext(), this.n).LIZ();
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0AjW] */
    public C1450070njG() {
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "LiveBroadcastFragmentForStream_<init>_mWeakHandler");
        this.f3341m = weakHandler;
        this.z = false;
        this.M = null;
        this.N = null;
        LIVE_ANCHOR_VIDEO_MOCK_SIZE_CONFIG.INSTANCE.getValue();
        this.f3340O = new C1450250njY();
        this.Q = new Runnable() { // from class: X.0AjW
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (((IRoomService) ServiceManager.getService(IRoomService.class)).obtainPermissionGrantStatus() == PermissionGrantStatus.GRANT_SUCCESS) {
                    ((IMiddlewareRoomService) ServiceManager.getService(IRoomService.class)).setIsOnNeedMuteAudioFullPage(false);
                }
            }
        };
    }

    public final void hideInteractionFragment() {
        InterfaceC1452980nnx interfaceC1452980nnx;
        if (this.z) {
            return;
        }
        this.z = true;
        if (Boolean.valueOf(NewShellFragmentConfig.LIZ()).booleanValue()) {
            InterfaceC1452270nmo interfaceC1452270nmo = this.f3340O.LIZ;
            if (interfaceC1452270nmo != null && (interfaceC1452980nnx = (InterfaceC1452980nnx) interfaceC1452270nmo.LIZLLL(InterfaceC1452980nnx.class)) != null) {
                interfaceC1452980nnx.hideInteractionFragment();
            }
        } else {
            C0QK2 c0qk2 = this.k;
            if (c0qk2 != null) {
                c0qk2.hideInteractionFragment();
            }
        }
        if (rL() != null) {
            rL().LLIILII();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        C1450660nkD c1450660nkD;
        super.onStop();
        C1450330njg c1450330njg = this.I;
        if (c1450330njg != null && c1450330njg.e) {
            return;
        }
        if (new SSettingKey<Boolean>() { // from class: X.0Oo4
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue() && (c1450660nkD = this.C) != null) {
            c1450660nkD.x.clear();
        }
        AnimatedDrawable2.setFrameSchedulerFactory(null);
    }

    public void wV() {
        InterfaceC1450130njM streamReporter = ((IPushStreamService) ServiceManager.getService(IPushStreamService.class)).getStreamReporter(this.h, this);
        C1450390njm c1450390njm = this.f3339J;
        c1450390njm.f3343m = streamReporter;
        if (streamReporter != null) {
            streamReporter.onStart();
            LiveEffectContextFactoryDelegate$Type liveEffectContextFactoryDelegate$Type = LiveEffectContextFactoryDelegate$Type.DEFAULT;
            List<String> list = LiveEffectContext.LJII;
            C1435400nLb.LIZ(liveEffectContextFactoryDelegate$Type).LIZ().LLZLI(c1450390njm.C);
        }
    }

    @Override // X.InterfaceC304790BqM
    public HashMap<String, String> EE() {
        String idStr;
        C304780BqL c304780BqL = this.G;
        c304780BqL.getClass();
        HashMap<String, String> map = new HashMap<>();
        Room room = c304780BqL.f1424t;
        String str = "0";
        if (room == null) {
            idStr = "0";
        } else {
            idStr = room.getIdStr();
        }
        map.put("room_id", idStr);
        if (c304780BqL.Ig()) {
            str = ProfileManager.VERSION;
        }
        map.put("is_mini_window_close_live", str);
        int iIntValue = ((Integer) c304780BqL.b.get("data_link_state", (String) 0)).intValue();
        if (C270180Abd.LIZ(iIntValue, 8) || C270180Abd.LIZ(iIntValue, 32)) {
            map.put("interact_function", "chat_room");
        }
        return map;
    }

    @Override // X.InterfaceC304790BqM
    public CharSequence jU() {
        String strLJIILJJIL;
        String strValueOf;
        int iIndexOf;
        C304780BqL c304780BqL = this.G;
        int iJg = c304780BqL.Jg();
        if (iJg <= 0) {
            strLJIILJJIL = C1621630sBy.LJJIII(R.string.__res_0x7f11a04f);
        } else {
            strLJIILJJIL = C1621630sBy.LJIILJJIL(R.plurals.__res_0x7f10002d, iJg, Integer.valueOf(iJg));
        }
        C2442509au c2442509au = (C2442509au) c304780BqL.b.get("data_dou_plus_promote_message", (String) null);
        if (c2442509au != null && c2442509au.a == 1) {
            strLJIILJJIL = C1621630sBy.LJJIII(R.string.__res_0x7f119569);
        }
        if (!TextUtils.isEmpty(strLJIILJJIL) && iJg > 0 && (iIndexOf = strLJIILJJIL.indexOf((strValueOf = String.valueOf(iJg)))) != -1) {
            SpannableString spannableString = new SpannableString(strLJIILJJIL);
            spannableString.setSpan(new ForegroundColorSpan(-56832), iIndexOf, strValueOf.length() + iIndexOf, 34);
            return spannableString;
        }
        return strLJIILJJIL;
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        ViewOnLayoutChangeListenerC1450630nkA viewOnLayoutChangeListenerC1450630nkA;
        ViewGroup viewGroup;
        super.onDestroyView();
        LiveAnchorCrashObserver liveAnchorCrashObserver = this.L;
        if (liveAnchorCrashObserver != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(liveAnchorCrashObserver.hashCode());
            sb.append(":anchor exit");
            ALogger.i("LiveCrashTagRecorder", StringBuilderCache.release(sb));
            C636870Ori.LIZ(liveAnchorCrashObserver.hashCode());
            liveAnchorCrashObserver.LIZIZ.dispose();
            this.L = null;
        }
        this.C.b = false;
        C1450640nkB c1450640nkB = this.B;
        if (c1450640nkB != null && (viewOnLayoutChangeListenerC1450630nkA = c1450640nkB.LIZLLL) != null && (viewGroup = ((C1450070njG) c1450640nkB.LJ).o) != null) {
            viewGroup.removeOnLayoutChangeListener(viewOnLayoutChangeListenerC1450630nkA);
        }
        DataCenter dataCenter = this.n;
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onPause() throws JSONException {
        String str;
        ActivityManager activityManager;
        super.onPause();
        ALogger.e("create_duration", "broadcast onPause");
        this.C.a = false;
        C1450330njg c1450330njg = this.I;
        if (c1450330njg == null || !c1450330njg.e) {
            JSONObject jSONObject = new JSONObject();
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            if (C1448120ng7.LIZ == null) {
                Object systemService = C442650HHg.LIZ().getSystemService("activity");
                if (systemService instanceof ActivityManager) {
                    activityManager = (ActivityManager) systemService;
                } else {
                    activityManager = null;
                }
                C1448120ng7.LIZ = activityManager;
            }
            ActivityManager activityManager2 = C1448120ng7.LIZ;
            if (activityManager2 != null) {
                activityManager2.getMemoryInfo(memoryInfo);
            }
            long j = 1024;
            jSONObject.put("mem_device_available", String.valueOf((memoryInfo.availMem / j) / j));
            jSONObject.put("mem_device_threshold", String.valueOf((memoryInfo.threshold / j) / j));
            jSONObject.put("mem_device_total", String.valueOf((memoryInfo.totalMem / j) / j));
            if (memoryInfo.lowMemory) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            jSONObject.put("mem_device_low", str);
            jSONObject.put("pause_time", C1448120ng7.LIZIZ.format(Long.valueOf(System.currentTimeMillis())));
            BroadcastKevaHelper.LIZLLL("device_mem_key", jSONObject);
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public void onResume() {
        IAudioFilterManager iAudioFilterManager;
        super.onResume();
        ALogger.e("create_duration", "broadcast onResume");
        EffectLiveBroadcastActivityProxy effectLiveBroadcastActivityProxy = this.w;
        if (effectLiveBroadcastActivityProxy != null && (iAudioFilterManager = effectLiveBroadcastActivityProxy.e) != null && !effectLiveBroadcastActivityProxy.f) {
            List<String> list = LiveEffectContext.LJII;
            LiveSoundEffectHelper liveSoundEffectHelperLJII = C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZIZ().LJII();
            if (liveSoundEffectHelperLJII != null) {
                try {
                    liveSoundEffectHelperLJII.b = iAudioFilterManager;
                    liveSoundEffectHelperLJII.e = iAudioFilterManager.getAudioStrangeVoice();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.ef.sou3.liv252", "seauman", "java/lang/Exception", ProfileManager.VERSION);
                    ALogger.e("LiveSoundEffectHelper", "error when setAudioManager", e);
                }
                LiveSoundEffectHelper.LIZIZ(liveSoundEffectHelperLJII, null, 3);
                effectLiveBroadcastActivityProxy.f = true;
            }
        }
        if (((IRoomService) ServiceManager.getService(IRoomService.class)).obtainPermissionGrantStatus() != PermissionGrantStatus.GRANT_DONE) {
            TimonTransmit.android_view_View_postDelayed(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(requireActivity().getWindow()), this.Q, 1000L);
        } else {
            ((IMiddlewareRoomService) ServiceManager.getService(IRoomService.class)).setIsOnNeedMuteAudioFullPage(false);
        }
        getDataContext().Ko1(this.h, this.n);
        C1450660nkD c1450660nkD = this.C;
        c1450660nkD.a = true;
        c1450660nkD.x.add(RxBus.LIZJ().LIZIZ(C1450710nkI.class).subscribe(new AConsumerS117S0100000_30(c1450660nkD, 143)));
        while (!c1450660nkD.s.isEmpty()) {
            c1450660nkD.onChanged((KVData) ((LinkedList) c1450660nkD.s).poll());
        }
        if (LJJJIL()) {
            QmiHandler.removeCallbacksAndMessages2(this.f3341m, null);
        } else if (C04M4.LIZ.getValue().booleanValue()) {
            AnimatedDrawable2.setFrameSchedulerFactory(new C1891020zCT());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00a3  */
    @Override // X.InterfaceC304790BqM
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void op() {
        /*
            r11 = this;
            X.0PMR r0 = r11.v
            if (r0 == 0) goto L7
            r0.Ig()
        L7:
            X.0njm r4 = r11.f3339J
            r4.getClass()
            com.bytedance.android.livesdkapi.depend.model.live.LiveMode r1 = com.bytedance.android.livesdkapi.depend.model.live.LiveMode.VIDEO
            java.lang.String r0 = "start_push_stream"
            r2 = 0
            com.bytedance.android.live.broadcast.monitor.LiveBroadcastBaseMonitor.LIZIZ(r1, r0, r2)
            java.lang.String r0 = "ttlive_start_live_stream"
            X.0aa5 r1 = com.bytedance.android.live.core.monitor.NewBroadcastMonitor.LIZIZ(r0)
            r1.LJIILIIL(r2)
            java.lang.String r0 = "0"
            r1.LIZJ(r0)
            com.bytedance.android.live.core.monitor.LiveMonitor r0 = r1.LIZ()
            r0.LIZ()
            com.bytedance.android.livesdk.sharedpref.PluginProperty<java.lang.Long> r3 = com.bytedance.android.livesdk.sharedpref.LivePluginProperties.LIVE_BROADCAST_START_PUSH_TIME
            long r0 = java.lang.System.currentTimeMillis()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r3.getClass()
            X.C289910BHu.LJ(r3, r0)
            X.0BqM r0 = r4.j
            X.0njG r0 = (X.C1450070njG) r0
            X.0Ovs r7 = r0.vG()
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r4.f3344t
            com.bytedance.android.livesdkapi.depend.model.live.StreamUrl r0 = r0.getStreamUrl()
            java.util.List r1 = r0.getPushUrlList()
            r3 = 9200002(0x8c6182, float:1.2891949E-38)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7)
            if (r0 != 0) goto La3
            r0 = 1
            java.lang.Object[] r8 = new java.lang.Object[r0]
            r8[r2] = r1
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7, r8)
            if (r0 != 0) goto La3
            com.bytedance.helios.statichook.api.HeliosApiHook r3 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r3.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r10 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(Ljava/util/List;)V"
            r10.<init>(r2, r0)
            r0 = 1956484438(0x749d9556, float:9.988031E31)
            r10.setHashTokenValue(r0)
            r10.psm = r2
            r4 = 9200002(0x8c6182, float:1.2891949E-38)
            java.lang.String r5 = "com/bytedance/android/live/pushstream/ILiveStream"
            java.lang.String r6 = "start"
            java.lang.String r9 = "void"
            com.bytedance.helios.statichook.api.Result r0 = r3.preInvoke(r4, r5, r6, r7, r8, r9, r10)
            boolean r0 = r0.isIntercept()
            if (r0 == 0) goto La3
        L86:
            java.util.HashMap r4 = new java.util.HashMap
            r4.<init>()
            java.lang.String r1 = "sdk_api_name"
            java.lang.String r0 = "start_normal_streaming"
            r4.put(r1, r0)
            com.bytedance.android.live.core.monitor.BroadcastFullLink r3 = com.bytedance.android.live.core.monitor.BroadcastFullLink.INSTANCE
            com.bytedance.android.live.core.monitor.LiveTracingMonitor$EventModule r1 = com.bytedance.android.live.core.monitor.LiveTracingMonitor.EventModule.OPEN_LIVE
            org.json.JSONObject r0 = r3.asArgs(r4, r2)
            r3.callSdk(r1, r0)
            X.0njR r0 = X.C1450180njR.a
            r0.onBroadcastStarted()
            return
        La3:
            r7.start(r1)
            goto L86
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1450070njG.op():void");
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public void onDestroy() throws JSONException {
        String strValueOf;
        long id;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtVn1;
        InterfaceC639450Ovs pushLiveStream;
        PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_PREVIEW_ENABLE_AUTO_GL_RECYCLER_SP;
        Boolean bool = Boolean.FALSE;
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, bool);
        hideInteractionFragment();
        C1450660nkD c1450660nkD = this.C;
        if (c1450660nkD != null) {
            c1450660nkD.b = false;
            c1450660nkD.c = true;
            SettingKeyUtils.LIZJ();
            CompositeDisposable compositeDisposable = c1450660nkD.f3346t;
            if (compositeDisposable != null) {
                compositeDisposable.clear();
            }
            Disposable disposable = c1450660nkD.q;
            if (disposable != null && !disposable.isDisposed()) {
                c1450660nkD.q.dispose();
            }
            C0C58.LJIIL().LJIILJJIL();
            try {
                ((IGiftServiceExternal) ServiceManager.getService(IGiftServiceExternal.class)).clearAssets("effects");
            } catch (IllegalStateException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro.ref1.liv311", "odes", "java/lang/IllegalStateException", ProfileManager.VERSION);
            }
        }
        PauseCountdownHelper pauseCountdownHelper = this.y;
        if (pauseCountdownHelper != null) {
            pauseCountdownHelper.onDestroy();
        }
        QmiHandler.removeCallbacksAndMessages2(this.f3341m, null);
        ((ILiveRoomService) ServiceManager.getService(IRoomService.class)).setCurrentRoom(null);
        ((ILiveRoomService) ServiceManager.getService(IRoomService.class)).setStreamerRoom(null);
        Room room = this.h;
        if (room != null && room.getId() > 0) {
            strValueOf = String.valueOf(this.h.getId());
        } else {
            strValueOf = null;
        }
        ILifeCycleAware iLifeCycleAware = (ILifeCycleAware) ServiceManager.getService(ILifeCycleAware.class);
        if (iLifeCycleAware != null) {
            if (strValueOf == null) {
                strValueOf = "unknown";
            }
            iLifeCycleAware.onEndSession(strValueOf);
        }
        ((IPerformanceManager) ServiceManager.getService(IPerformanceManager.class)).onModuleStop("stream");
        super.onDestroy();
        C1450640nkB c1450640nkB = this.B;
        if (c1450640nkB != null) {
            c1450640nkB.LJFF();
            this.B.LJII = null;
        }
        ((IHostBusiness) ServiceManager.getService(IHostBusiness.class)).resetPoiMemoryPoiDetailData();
        C0QCN c0qcn = this.e;
        if (c0qcn != null) {
            c0qcn.getLiveEffectAbHelper().getClass();
            C645200PCh.LIZLLL = null;
        }
        C1450090njI c1450090njI = this.H;
        if (c1450090njI != null && c1450090njI.LIZ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("DisposeRoomContext this=");
            sb.append(c1450090njI.hashCode());
            sb.append(" context=");
            sb.append(c1450090njI.LIZ.getFirst().hashCode());
            ALogger.i("LiveBroadcastFragment", StringBuilderCache.release(sb));
            c1450090njI.LIZ.getSecond().dispose();
            c1450090njI.LIZ = null;
        }
        IPublicScreenService iPublicScreenService = (IPublicScreenService) ServiceManager.getService(IPublicScreenService.class);
        if (iPublicScreenService != null) {
            iPublicScreenService.destroyAll();
        }
        Room room2 = this.h;
        if (room2 != null) {
            id = room2.getId();
        } else {
            id = 0;
        }
        C931440aEl.LIZLLL(false);
        C1448120ng7.LJIIIZ(false, null);
        C07PC.LJIIIIZZ(id, hashCode(), PaidSceneViewEntry.ANCHOR);
        AVLog.setupLogIODevice(null);
        C1450180njR.a.onRelease();
        ALogger.i("AnchorStableMode", "exitWhenCloseRoom");
        IPushStreamService iPushStreamService = (IPushStreamService) ServiceManager.getService(IPushStreamService.class);
        if (iPushStreamService != null && (pushLiveStream = iPushStreamService.getPushLiveStream()) != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("face_extra_model_name", "");
            jSONObject.put("matting_model_name", "");
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            pushLiveStream.setRenderCacheString("GradedOptConfig", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        }
        ((IHostBusiness) ServiceManager.LJIIJ(IHostBusiness.class)).broadcastPerfDowngrade(true);
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1162204ZtVn1 = roomContextLIZLLL.vn1()) != null) {
            interfaceC1162204ZtVn1.setValue(Boolean.FALSE);
        }
        ILinkServiceExternal iLinkServiceExternal = (ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class);
        if (iLinkServiceExternal != null) {
            iLinkServiceExternal.updateStableMode(false);
        }
        ((IPerformanceManager) ServiceManager.LJIIJ(IPerformanceManager.class)).onModuleStop("live_stable_mode");
        PluginProperty<Long> pluginProperty2 = LivePluginProperties.LIVE_BROADCAST_STABLE_MODE_PUSH_TIMESTAMP;
        pluginProperty2.getClass();
        C289910BHu.LJ(pluginProperty2, 0L);
    }

    @Override // X.InterfaceC1453740npB
    public final void LJJIIZI(int i) {
        vV(i);
    }

    @Override // X.InterfaceC304790BqM
    public void I8(HashMap<String, String> map) {
        this.G.Lg(1, map);
    }

    @Override // X.InterfaceC304790BqM
    public void pp(HashMap<String, String> map) {
        this.G.Kg(map);
    }

    @Override // X.InterfaceC1453740npB
    public final void LJJJJIZL(int i) {
        InterfaceC1450130njM interfaceC1450130njM = this.f3339J.f3343m;
        if (interfaceC1450130njM != null) {
            interfaceC1450130njM.onStop(i);
        }
    }

    @Override // androidx.lifecycle.Observer
    public void onChanged(KVData kVData) {
        if (kVData != null) {
            String key = kVData.getKey();
            key.getClass();
            if (key.equals("data_hamlet_avatar_status")) {
                Object data = kVData.getData();
                if (data instanceof Boolean) {
                    boolean zBooleanValue = ((Boolean) data).booleanValue();
                    View view = getView();
                    if (view != null) {
                        if (zBooleanValue) {
                            view.setVisibility(8);
                        } else {
                            view.setVisibility(0);
                        }
                    }
                }
            }
        }
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        if (3 == message.what) {
            C1450330njg c1450330njg = this.I;
            Object obj = message.obj;
            c1450330njg.getClass();
            C1450220njV c1450220njV = new C1450220njV();
            if (obj instanceof ApiServerException) {
                c1450220njV.LIZ = ((ApiException) obj).getErrorCode();
            }
            int i = c1450220njV.LIZ;
            if (i == 30001 || i == 50002 || i == 30003) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("room close handleUpdateRoomStatusResult errorCode:");
                sb.append(c1450220njV.LIZ);
                ALogger.d("LiveBroadcastFragment", StringBuilderCache.release(sb));
                c1450330njg.Ig(1, false);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onConfigurationChanged: device_type: ");
        String str = Build.MODEL;
        sb.append(str);
        ALogger.w("LiveBroadcastFragment", StringBuilderCache.release(sb));
        this.C.p = configuration;
        C1450080njH c1450080njH = this.A;
        C1450640nkB c1450640nkB = this.B;
        c1450080njH.getClass();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onConfigurationChanged: device_type: ");
        sb2.append(str);
        ALogger.w("LiveBroadcastFragment", StringBuilderCache.release(sb2));
        int i = c1450080njH.d;
        if (i != configuration.screenWidthDp) {
            ALogger.w("LiveBroadcastFragment", String.format("onConfigurationChanged:start to adjustFullDisplay for screenWidthDp:%s", Integer.valueOf(i)));
            c1450080njH.d = configuration.screenWidthDp;
            c1450640nkB.LIZ();
            c1450640nkB.LJI(0);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        LiveMode liveMode;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            ((HashSet) C0B4A.LIZ).add(activity.getClass());
        }
        super.onActivityCreated(bundle);
        getActivity().getWindow().setSoftInputMode(50);
        FragmentManager supportFragmentManager = getActivity().getSupportFragmentManager();
        Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag(C04QX.LLILZ);
        if (fragmentFindFragmentByTag != null) {
            try {
                FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
                fragmentTransactionBeginTransaction.remove(fragmentFindFragmentByTag);
                fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro.liv712", "oaccr", "java/lang/Exception", ProfileManager.VERSION);
                LiveTraceLogger liveTraceLoggerInst = LiveTraceLogger.inst();
                StackTraceElement[] stackTrace = e.getStackTrace();
                liveTraceLoggerInst.getClass();
                AbstractC212611182c.LJIILJJIL(stackTrace, 6);
            }
        }
        C1450390njm c1450390njm = this.f3339J;
        c1450390njm.getClass();
        HashMap map = new HashMap();
        Room room = c1450390njm.f3344t;
        if (room != null) {
            if (room.isLiveTypeAudio()) {
                liveMode = LiveMode.AUDIO;
            } else {
                liveMode = LiveMode.VIDEO;
            }
            map.put("live_type", C0C7G.LIZ(liveMode));
        }
        map.put("live_page_load", String.valueOf(System.currentTimeMillis()));
        C2359291HGy.LIZLLL().sendLog("livesdk_performance_anchor_create_room_duration", map, new Object[0]);
        if (PerformanceTestSettings.TEST_DISABLE_INTERACTION.getValue().booleanValue()) {
            GlobalHandler.LIZIZ().postDelayed(new ARunnableS366S0100000_30(c1450390njm, 5), PageSessionHandleDelay.DEFAULT);
        }
    }

    public final void vV(int i) {
        String idStr;
        C1450030njC.o = System.currentTimeMillis();
        C1450330njg c1450330njg = this.I;
        RoomContext dataContext = getDataContext();
        Room room = this.h;
        c1450330njg.getClass();
        ((InterfaceC1162304Zu) dataContext.Q4.LIZ(dataContext, MiddlewareRoomContext.z8[111])).setValue(Boolean.TRUE);
        int currentScene = 0;
        ((IExternalFunctionInjector) ServiceManager.getService(IExternalFunctionInjector.class)).getLiveRoomController(room.getIdStr(), ((Integer) c1450330njg.dataCenter.get("room_controller_unique_key", (String) 0)).intValue()).onExitRoom();
        c1450330njg.e = true;
        c1450330njg.c.vh();
        int i2 = C1454590nqY.LIZ;
        try {
            IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
            if (iInteractService != null) {
                currentScene = iInteractService.getCurrentScene();
            }
            C1454590nqY.LIZ = currentScene;
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.pri.av.uni1.ut.pri35", "sto1livsceinendbro1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        EffectLiveBroadcastActivityProxy effectLiveBroadcastActivityProxy = this.w;
        if (effectLiveBroadcastActivityProxy != null) {
            LiveBeautifyDialogFragment liveBeautifyDialogFragment = effectLiveBroadcastActivityProxy.i;
            if (liveBeautifyDialogFragment != null) {
                liveBeautifyDialogFragment.dismiss();
            }
            LiveAVAdjustFragment liveAVAdjustFragment = effectLiveBroadcastActivityProxy.j;
            if (liveAVAdjustFragment != null) {
                liveAVAdjustFragment.dismiss();
            }
        }
        if (!isViewValid()) {
            return;
        }
        if (rL() != null) {
            rL().R7();
        }
        ILifeCycleAware iLifeCycleAware = (ILifeCycleAware) ServiceManager.getService(ILifeCycleAware.class);
        if (iLifeCycleAware != null) {
            Room room2 = this.h;
            if (room2 != null && room2.getIdStr() != null) {
                idStr = this.h.getIdStr();
            } else {
                idStr = "unknown";
            }
            iLifeCycleAware.onEndSession(idStr);
        }
        InterfaceC1450230njW interfaceC1450230njW = this.u;
        if (interfaceC1450230njW != null) {
            interfaceC1450230njW.A6();
        }
        DataCenter dataCenter = this.n;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("cmd_anchor_broadcast_end", new Object());
        }
        this.f3341m.post(new ARunnableS40S0101000_30(this, i, 0));
        C1448120ng7.LIZJ();
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        LiveMode liveMode;
        InterfaceC1452270nmo interfaceC1452270nmoLIZIZ;
        Bundle bundle2;
        if (Boolean.valueOf(NewShellFragmentConfig.LIZ()).booleanValue()) {
            C1450250njY c1450250njY = this.f3340O;
            Bundle arguments = getArguments();
            c1450250njY.getClass();
            long j = 0;
            if (arguments != null && (bundle2 = arguments.getBundle(MiPushMessage.KEY_EXTRA)) != null) {
                j = bundle2.getLong("extra_live_start_session_code", 0L);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("push-sessionCode = ");
            sb.append(j);
            ALogger.i("LiveBroadcastSession", StringBuilderCache.release(sb));
            ScopeManager scopeManager = ScopeManager.LIZ;
            BroadcastOnlyGlobalScope.Companion companion = BroadcastOnlyGlobalScope.Companion;
            scopeManager.getClass();
            InterfaceC1450020njB interfaceC1450020njB = (InterfaceC1450020njB) ScopeManager.LJFF(companion, InterfaceC1450020njB.class);
            if (interfaceC1450020njB != null) {
                interfaceC1452270nmoLIZIZ = interfaceC1450020njB.LIZIZ(j);
            } else {
                interfaceC1452270nmoLIZIZ = null;
            }
            c1450250njY.LIZ = interfaceC1452270nmoLIZIZ;
        }
        BroadcastService.Companion.getClass();
        C1454900nr3 c1454900nr3 = (C1454900nr3) BroadcastService.diComponent;
        c1454900nr3.getClass();
        C1454900nr3 c1454900nr32 = c1454900nr3.LIZ;
        this.c = c1454900nr32.LIZIZ.get();
        this.d = c1454900nr32.LJIIIZ.get();
        this.e = c1454900nr32.LJIIJ.get();
        this.f = c1454900nr32.LJII.get();
        Boolean bool = NewBroadcastMonitor.LIZ;
        NewBroadcastMonitor.LIZIZ = NewMonitorDepend.LIZ;
        this.s = System.currentTimeMillis();
        this.D = new C1568405yJ();
        this.A = new C1450080njH(this, this.f3341m);
        if (bundle != null) {
            bundle.remove("android:support:fragments");
            Bundle bundle3 = bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key");
            if (bundle3 != null) {
                bundle3.remove("android:support:fragments");
            }
        }
        super.onCreate(bundle);
        InterfaceC1450170njQ interfaceC1450170njQ = this.l;
        if (interfaceC1450170njQ != null) {
            this.n = interfaceC1450170njQ.getDataCenter();
        }
        this.H = new C1450090njI(getContext(), this.n);
        getDataContext().Ko1(this.h, this.n);
        this.y = new PauseCountdownHelper(this.n);
        NewPluginType.LiveResource.preload();
        if (rL() != null) {
            this.w = rL().D9();
        }
        Room currentRoom = ((ILiveRoomService) ServiceManager.getService(IRoomService.class)).getCurrentRoom();
        if (currentRoom == null) {
            liveMode = LiveMode.UNDEFINED;
        } else if (currentRoom.isLiveTypeAudio()) {
            liveMode = LiveMode.AUDIO;
        } else {
            liveMode = LiveMode.VIDEO;
        }
        LiveBroadcastBaseMonitor.LIZIZ(liveMode, "create_stream_fragment", false);
        this.G = new C304780BqL(this, this.n, this.d);
        this.f3339J = new C1450390njm(this.n, getDataContext(), getActivity(), this.f3341m, this.c, this.y, this.d, this, this.g, this);
        LiveAnchorCrashObserver liveAnchorCrashObserver = new LiveAnchorCrashObserver();
        this.L = liveAnchorCrashObserver;
        this.f3339J.y = liveAnchorCrashObserver;
        this.C = new C1450660nkD(this, this.n, this.s);
        C931440aEl.LIZIZ();
        C931440aEl.LIZLLL(true);
        LiveMode liveMode2 = LiveMode.VIDEO;
        if (C944830aaM.LIZ.getValue().booleanValue()) {
            if (getDataContext().Bm1() != null && getDataContext().Bm1() != null && getDataContext().Bm1().getValue() != null) {
                liveMode2 = getDataContext().Bm1().getValue().LIZ;
            }
            C1448120ng7.LJIIIZ(true, liveMode2);
        }
        PluginProperty<Long> pluginProperty = LivePluginProperties.LIVE_LAST_START_LIVE_TIMESTAMP;
        Long lValueOf = Long.valueOf(System.currentTimeMillis());
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, lValueOf);
        register(RxBus.LIZJ().LIZIZ(C1430690nE0.class).subscribe(new AConsumerS117S0100000_30(this, 153)));
        DataCenter dataCenter = this.n;
        if (dataCenter != null) {
            dataCenter.observeForever("data_hamlet_avatar_status", this);
        }
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0nk5] */
    public final void uV(boolean z) {
        String secUid;
        ShortTermIndicatorConfig shortTermIndicatorConfig;
        InterfaceC1449930nj2 interfaceC1449930nj2;
        InterfaceC1452980nnx interfaceC1452980nnx;
        this.n.lambda$put$1("data_room", this.h);
        final RoomContext dataContext = getDataContext();
        dataContext.getRoom().setValue(this.h);
        if (this.h.welfareProjectInfo != null) {
            dataContext.Eo1().setValue(this.h.welfareProjectInfo);
        }
        if (Boolean.valueOf(NewShellFragmentConfig.LIZ()).booleanValue()) {
            C1450250njY c1450250njY = this.f3340O;
            if (z) {
                InterfaceC1452270nmo interfaceC1452270nmo = c1450250njY.LIZ;
                if (interfaceC1452270nmo != null && (interfaceC1452980nnx = (InterfaceC1452980nnx) interfaceC1452270nmo.LIZLLL(InterfaceC1452980nnx.class)) != null) {
                    interfaceC1452980nnx.m0();
                }
            } else {
                InterfaceC1452270nmo interfaceC1452270nmo2 = c1450250njY.LIZ;
                if (interfaceC1452270nmo2 != null && (interfaceC1449930nj2 = (InterfaceC1449930nj2) interfaceC1452270nmo2.LIZLLL(InterfaceC1449930nj2.class)) != null) {
                    interfaceC1449930nj2.h4();
                }
            }
        } else {
            C0QK2 c0qk2 = this.k;
            if (c0qk2 != null) {
                c0qk2.m0();
            }
        }
        final C1450390njm c1450390njm = this.f3339J;
        c1450390njm.getClass();
        c1450390njm.n = new BroadcastReceiver(c1450390njm) { // from class: X.0nk5
            public final InterfaceC1450560nk3 LIZ;
            public AsyncContext _async_context;

            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context, Intent intent) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    LIZ(intent);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            {
                this.LIZ = c1450390njm;
            }

            /* JADX WARN: Removed duplicated region for block: B:32:0x00b7  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(android.content.Intent r14) {
                /*
                    r13 = this;
                    com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet.dealWithVolumeChangedActionReceive(r14)
                    com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet.dealWithLocationEnableChanged(r14)
                    com.bytedance.ies.ugc.appcontext.AppMonitor r0 = com.bytedance.ies.ugc.appcontext.AppMonitor.INSTANCE
                    boolean r0 = r0.isAppBackground()
                    if (r0 != 0) goto L27
                    if (r14 == 0) goto L27
                    java.util.List<java.lang.String> r1 = com.ss.android.ugc.aweme.lancet.JatoBoostLancet.ignoreActionList
                    java.lang.String r0 = r14.getAction()
                    boolean r0 = r1.contains(r0)
                    if (r0 != 0) goto L27
                    java.lang.String r0 = "onBroadcastReceiverReceive"
                    boolean r0 = com.ss.android.ugc.aweme.lancet.JatoBoostLancet.isEnable(r0)
                    if (r0 == 0) goto L27
                    com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper.onReceiverReceive()
                L27:
                    java.lang.String r1 = r14.getAction()
                    java.lang.String r0 = "android.intent.action.PHONE_STATE"
                    boolean r0 = r0.equals(r1)
                    if (r0 == 0) goto L4c
                    java.lang.String r0 = "state"
                    java.lang.String r6 = r14.getStringExtra(r0)
                    X.0nk3 r5 = r13.LIZ
                    X.0njm r5 = (X.C1450390njm) r5
                    boolean r0 = r5.e
                    if (r0 == 0) goto L4d
                    X.0njq r1 = r5.A
                    if (r1 == 0) goto L4c
                    boolean r0 = r5.d
                    if (r0 != 0) goto L4c
                    r1.LIZJ(r6)
                L4c:
                    return
                L4d:
                    java.lang.String r0 = android.telephony.TelephonyManager.EXTRA_STATE_IDLE
                    boolean r0 = r0.equals(r6)
                    java.lang.String r3 = "status_msg"
                    r4 = 0
                    java.lang.String r2 = "phone"
                    if (r0 == 0) goto Lbb
                    boolean r0 = r5.d
                    if (r0 != 0) goto Lbb
                    X.0BqM r0 = r5.j
                    X.0njG r0 = (X.C1450070njG) r0
                    X.0Ovs r9 = r0.vG()
                    r5 = 9200004(0x8c6184, float:1.2891951E-38)
                    boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r5, r9)
                    java.lang.String r1 = "live resume"
                    if (r0 != 0) goto Lb7
                    r0 = 1
                    java.lang.Object[] r10 = new java.lang.Object[r0]
                    r10[r4] = r1
                    boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r5, r9, r10)
                    if (r0 != 0) goto Lb7
                    com.bytedance.helios.statichook.api.HeliosApiHook r5 = new com.bytedance.helios.statichook.api.HeliosApiHook
                    r5.<init>()
                    com.bytedance.helios.statichook.api.ExtraInfo r12 = new com.bytedance.helios.statichook.api.ExtraInfo
                    java.lang.String r0 = "(Ljava/lang/String;)V"
                    r12.<init>(r4, r0)
                    r0 = 391129720(0x17502a78, float:6.726203E-25)
                    r12.setHashTokenValue(r0)
                    r12.psm = r4
                    r6 = 9200004(0x8c6184, float:1.2891951E-38)
                    java.lang.String r7 = "com/bytedance/android/live/pushstream/ILiveStream"
                    java.lang.String r8 = "resume"
                    java.lang.String r11 = "void"
                    com.bytedance.helios.statichook.api.Result r0 = r5.preInvoke(r6, r7, r8, r9, r10, r11, r12)
                    boolean r0 = r0.isIntercept()
                    if (r0 == 0) goto Lb7
                La3:
                    java.lang.String r0 = "ttlive_resume_live"
                    X.0aa5 r0 = com.bytedance.android.live.core.monitor.NewBroadcastMonitor.LIZIZ(r0)
                    r0.LIZJ(r2)
                    r0.LJIIIIZZ(r2, r3)
                    com.bytedance.android.live.core.monitor.LiveMonitor r0 = r0.LIZ()
                    r0.LIZ()
                    return
                Lb7:
                    r9.resume(r1)
                    goto La3
                Lbb:
                    java.lang.String r0 = android.telephony.TelephonyManager.EXTRA_STATE_OFFHOOK
                    boolean r0 = r0.equals(r6)
                    if (r0 == 0) goto L4c
                    boolean r0 = r5.d
                    if (r0 != 0) goto L4c
                    X.0BqM r0 = r5.j
                    X.0njG r0 = (X.C1450070njG) r0
                    X.0Ovs r1 = r0.vG()
                    java.lang.String r0 = "phone state change"
                    r1.pause(r0)
                    r5.r = r4
                    java.lang.String r0 = "ttlive_pause_live"
                    X.0aa5 r0 = com.bytedance.android.live.core.monitor.NewBroadcastMonitor.LIZIZ(r0)
                    r0.LIZJ(r2)
                    r0.LJIIIIZZ(r2, r3)
                    com.bytedance.android.live.core.monitor.LiveMonitor r0 = r0.LIZ()
                    r0.LIZ()
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1450580nk5.LIZ(android.content.Intent):void");
            }
        };
        C1450660nkD c1450660nkD = this.C;
        Room room = c1450660nkD.j;
        if (room != null && !room.isLiveTypeAudio()) {
            c1450660nkD.j.getId();
        }
        IGiftServiceExternal iGiftServiceExternal = (IGiftServiceExternal) ServiceManager.getService(IGiftServiceExternal.class);
        C1450670nkE c1450670nkE = c1450660nkD.u;
        long id = c1450660nkD.j.getId();
        Room room2 = c1450660nkD.j;
        if (room2 != null && room2.getOwner() != null) {
            secUid = c1450660nkD.j.getOwner().getSecUid();
        } else {
            secUid = "";
        }
        iGiftServiceExternal.syncGiftList(c1450670nkE, id, 2, true, secUid);
        Room room3 = c1450660nkD.j;
        if (room3 != null && (shortTermIndicatorConfig = room3.getShortTermIndicatorConfig()) != null) {
            ((C1450070njG) c1450660nkD.g).getDataContext().Om1().LIZ(new AObjectS321S0100000_30(shortTermIndicatorConfig, 3));
        }
        C06RT c06rtLIZJ = C1673506aA.LIZJ();
        final EffectLiveBroadcastActivityProxy effectLiveBroadcastActivityProxy = this.w;
        if (effectLiveBroadcastActivityProxy != null) {
            ToolbarButton toolbarButton = ToolbarButton.BEAUTY;
            final DataCenter dataCenter = this.n;
            c06rtLIZJ.LIZJ(new AbstractC1799506uU(dataCenter, dataContext, effectLiveBroadcastActivityProxy) { // from class: X.0nPU
                public final EffectLiveBroadcastActivityProxy b;
                public final DataCenter c;
                public final RoomContext d;

                @Override // X.AbstractC1799506uU
                public final int LJ() {
                    return R.id.red_dot;
                }

                @Override // X.AbstractC1799506uU, X.C078W
                public final boolean showRedDot() {
                    if (Boolean.TRUE.equals(((IBroadcastService) ServiceManager.getService(IBroadcastService.class)).getBroadcastDotManager().LIZIZ("room_toolbar_decoration", "BeautyPicker", new WeakReference<>(this)))) {
                        ((IBroadcastService) ServiceManager.getService(IBroadcastService.class)).getBroadcastDotManager().LIZLLL("room_toolbar_decoration", "BeautyPicker");
                        return true;
                    }
                    if (C06BI.LIZ.getValue().booleanValue()) {
                        return false;
                    }
                    return LivePluginProperties.LIVE_BEAUTIFY_ENTRY_DOT_SHOW.LIZ().booleanValue();
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LJFF(this, view);
                    } else {
                        OperateMonitor.onClick(view, C1437810nPU.class.getName());
                        LJFF(this, view);
                    }
                }

                public static void LJFF(C1437810nPU c1437810nPU, View view) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    c1437810nPU.getClass();
                    C1424990n4o.LIZ = "live_take_detail";
                    PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_BEAUTIFY_ENTRY_DOT_SHOW;
                    Boolean bool = Boolean.FALSE;
                    pluginProperty.getClass();
                    C289910BHu.LJ(pluginProperty, bool);
                    if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.red_dot)) != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(4);
                    }
                    String simpleName = null;
                    if (!C1903407Qv.LIZ(c1437810nPU.c, null)) {
                        c1437810nPU.b.LJIIIIZZ(C1434270nJm.LIZ(c1437810nPU.d.Yl1().getValue()), new AObjectS38S0000000_30(7));
                        RxBus.LIZJ().LIZ(C1587190rIQ.LIZ(true));
                        ((IPerformanceManager) ServiceManager.getService(IPerformanceManager.class)).monitorPerformance("beauty");
                        ((IBroadcastService) ServiceManager.getService(IBroadcastService.class)).getBroadcastDotManager().LIZJ("room_toolbar_decoration", "BeautyPicker");
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(c1437810nPU.toString());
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
                        CatcherTrace.reportThrowable(e, "c.b.a.l.bro.ref1.ToolbarBeautyBehavior", "com_bytedance_android_live_broadcast_refactoring_ToolbarBeautyBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }

                {
                    this.c = dataCenter;
                    this.d = dataContext;
                    this.b = effectLiveBroadcastActivityProxy;
                }
            }, toolbarButton);
            c06rtLIZJ.LIZJ(new ToolbarSoundEffectBehavior(this.w), ToolbarButton.SOUND_EFFECT);
            if (C629400Off.LIZ.getValue().intValue() != 0) {
                ToolbarButton toolbarButton2 = ToolbarButton.AV_ADJUST;
                final DataCenter dataCenter2 = this.n;
                final EffectLiveBroadcastActivityProxy effectLiveBroadcastActivityProxy2 = this.w;
                c06rtLIZJ.LIZJ(new AbstractC1799506uU(dataCenter2, dataContext, effectLiveBroadcastActivityProxy2) { // from class: X.0nPT
                    public final EffectLiveBroadcastActivityProxy b;
                    public final DataCenter c;
                    public final RoomContext d;

                    @Override // X.AbstractC1799506uU
                    public final int LJ() {
                        return R.id.red_dot;
                    }

                    @Override // X.AbstractC1799506uU, X.C078W
                    public final boolean showRedDot() {
                        if (Boolean.TRUE.equals(((IBroadcastService) ServiceManager.getService(IBroadcastService.class)).getBroadcastDotManager().LIZIZ("room_toolbar_decoration", "AvAdjustPicker", new WeakReference<>(this)))) {
                            ((IBroadcastService) ServiceManager.getService(IBroadcastService.class)).getBroadcastDotManager().LIZLLL("room_toolbar_decoration", "AvAdjustPicker");
                            return true;
                        }
                        if (C06BI.LIZ.getValue().booleanValue()) {
                            return false;
                        }
                        return LivePluginProperties.LJJII.LIZ().booleanValue();
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LJFF(this, view);
                        } else {
                            OperateMonitor.onClick(view, C1437800nPT.class.getName());
                            LJFF(this, view);
                        }
                    }

                    public static void LJFF(C1437800nPT c1437800nPT, View view) {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                        c1437800nPT.getClass();
                        PluginProperty<Boolean> pluginProperty = LivePluginProperties.LJJII;
                        Boolean bool = Boolean.FALSE;
                        pluginProperty.getClass();
                        C289910BHu.LJ(pluginProperty, bool);
                        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.red_dot)) != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(4);
                        }
                        String simpleName = null;
                        if (!C1903407Qv.LIZ(c1437800nPT.c, null)) {
                            EffectLiveBroadcastActivityProxy effectLiveBroadcastActivityProxy3 = c1437800nPT.b;
                            BeautifyTemplate template = C1434270nJm.LIZ(c1437800nPT.d.Yl1().getValue());
                            AObjectS38S0000000_30 aObjectS38S0000000_30 = new AObjectS38S0000000_30(6);
                            effectLiveBroadcastActivityProxy3.getClass();
                            Intrinsics.checkNotNullParameter(template, "template");
                            List<String> list = LiveEffectContext.LJII;
                            LiveEffectContextFactoryDelegate$Type liveEffectContextFactoryDelegate$Type = LiveEffectContextFactoryDelegate$Type.DEFAULT;
                            InterfaceC1433380nIL interfaceC1433380nILLJII = C1435400nLb.LIZ(liveEffectContextFactoryDelegate$Type).LJII();
                            HashMap<String, String> map = new HashMap<>();
                            map.put("event_page", "live_take_detail");
                            interfaceC1433380nILLJII.sendLog("livesdk_anchor_av_adjust_click", map);
                            LiveAVAdjustFragment liveAVAdjustFragmentLJIJI = C1435400nLb.LIZ(liveEffectContextFactoryDelegate$Type).LIZIZ().LJIJI(effectLiveBroadcastActivityProxy3.a, "live_take_detail");
                            effectLiveBroadcastActivityProxy3.j = liveAVAdjustFragmentLJIJI;
                            Intrinsics.checkNotNull(liveAVAdjustFragmentLJIJI, "null cannot be cast to non-null type com.bytedance.android.livesdk.LiveDialogFragment");
                            liveAVAdjustFragmentLJIJI.setOnDismissListener(new ADListenerS714S0100000_30(aObjectS38S0000000_30, 16));
                            RxBus.LIZJ().LIZ(C1587190rIQ.LIZ(true));
                            ((IBroadcastService) ServiceManager.getService(IBroadcastService.class)).getBroadcastDotManager().LIZJ("room_toolbar_decoration", "AvAdjustPicker");
                        }
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(c1437800nPT.toString());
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
                            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.ref1.ToolbarAvAdjustBehavior", "com_bytedance_android_live_broadcast_refactoring_ToolbarAvAdjustBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }

                    {
                        this.c = dataCenter2;
                        this.d = dataContext;
                        this.b = effectLiveBroadcastActivityProxy2;
                    }
                }, toolbarButton2);
            }
            if (C06GQ.LIZ.getValue().LIZ()) {
                ToolbarButton toolbarButton3 = ToolbarButton.LIVE_MULTI_CAMERA;
                final DataCenter dataCenter3 = this.n;
                c06rtLIZJ.LIZJ(new AbstractC1799506uU(dataCenter3, dataContext) { // from class: X.06uQ
                    public final DataCenter b;
                    public final RoomContext c;

                    @Override // X.AbstractC1799506uU
                    public final int LJ() {
                        return R.id.red_dot;
                    }

                    @Override // X.AbstractC1799506uU, X.C078W
                    public final boolean showRedDot() {
                        Boolean bool = Boolean.TRUE;
                        IService service = ServiceManager.getService(IBroadcastService.class);
                        Intrinsics.checkNotNull(service);
                        if (Intrinsics.areEqual(bool, ((IBroadcastService) service).getBroadcastDotManager().LIZIZ("room_toolbar_decoration", "director_multi", new WeakReference<>(this)))) {
                            IService service2 = ServiceManager.getService(IBroadcastService.class);
                            Intrinsics.checkNotNull(service2);
                            ((IBroadcastService) service2).getBroadcastDotManager().LIZLLL("room_toolbar_decoration", "director_multi");
                            return true;
                        }
                        if (C06BI.LIZ.getValue().booleanValue()) {
                            return false;
                        }
                        Boolean boolLIZ = LivePluginProperties.LJJIFFI.LIZ();
                        Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
                        return boolLIZ.booleanValue();
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LJFF(this, view);
                        } else {
                            OperateMonitor.onClick(view, C1799106uQ.class.getName());
                            LJFF(this, view);
                        }
                    }

                    {
                        Intrinsics.checkNotNullParameter(dataCenter3, "dataCenter");
                        Intrinsics.checkNotNullParameter(dataContext, "dataContext");
                        this.b = dataCenter3;
                        this.c = dataContext;
                    }

                    @Override // X.AbstractC1799506uU, X.C078W
                    public final void LLLLLLIL(View view, DataCenter dataCenter4) {
                        Intrinsics.checkNotNullParameter(view, "view");
                        Intrinsics.checkNotNullParameter(dataCenter4, "dataCenter");
                        super.LLLLLLIL(view, dataCenter4);
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.icon);
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                            Boolean bool = (Boolean) dataCenter4.get("data_multi_camera_stauts_visiable", (String) Boolean.FALSE);
                            if (bool != null && bool.booleanValue()) {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getContext().getDrawable(R.drawable.__res_0x7f086902));
                            } else {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getContext().getDrawable(R.drawable.__res_0x7f086901));
                            }
                        }
                        C2359291HGy.LIZLLL().sendLog("decorate_page_icon_show", MapsKt__MapsKt.mapOf(TuplesKt.to("room_id", String.valueOf(this.c.getRoom().getValue().getRoomId())), TuplesKt.to("icon_name", "director_multi")), new C274780Aj3());
                    }

                    public static void LJFF(C1799106uQ c1799106uQ, View v) {
                        Boolean boolValueOf;
                        C0PLW liveByteCastSinkService;
                        c1799106uQ.getClass();
                        Intrinsics.checkNotNullParameter(v, "v");
                        InterfaceC312150C5i interfaceC312150C5i = (InterfaceC312150C5i) ServiceManager.getService(InterfaceC312150C5i.class);
                        String currentScene = null;
                        if (interfaceC312150C5i != null) {
                            boolValueOf = Boolean.valueOf(interfaceC312150C5i.isConnected());
                        } else {
                            boolValueOf = null;
                        }
                        IBroadcastService iBroadcastService = (IBroadcastService) ServiceManager.getService(IBroadcastService.class);
                        if (iBroadcastService != null && (liveByteCastSinkService = iBroadcastService.getLiveByteCastSinkService()) != null) {
                            currentScene = liveByteCastSinkService.getCurrentScene();
                        }
                        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                            ToastUtil.centerToast("相机连接过程中暂不支持设置");
                        } else {
                            InterfaceC647480PLb interfaceC647480PLb = (InterfaceC647480PLb) ServiceManager.getService(InterfaceC647480PLb.class);
                            if (interfaceC647480PLb != null && interfaceC647480PLb.LLLF(UGCMonitor.TYPE_VIDEO) != null && Intrinsics.areEqual(currentScene, "douyin_camera")) {
                                ToastUtil.centerToast("已连接另一部设备的手机摄像头，暂不支持使用多机位直播");
                            } else {
                                PluginProperty<Boolean> pluginProperty = LivePluginProperties.LJJIFFI;
                                Boolean bool = Boolean.FALSE;
                                pluginProperty.getClass();
                                C289910BHu.LJ(pluginProperty, bool);
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(v, R.id.red_dot);
                                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(4);
                                }
                                IBroadcastService iBroadcastService2 = (IBroadcastService) ServiceManager.getService(IBroadcastService.class);
                                if (iBroadcastService2 != null) {
                                    iBroadcastService2.showMultiCameraConnectionPanel(v.getContext(), c1799106uQ.b, MapsKt__MapsKt.mapOf(TuplesKt.to("from_module", "decorate_page"), TuplesKt.to("from_control_page", "0")));
                                }
                                C2359291HGy.LIZLLL().sendLog("decorate_page_icon_click", MapsKt__MapsKt.mapOf(TuplesKt.to("room_id", String.valueOf(c1799106uQ.c.getRoom().getValue().getRoomId())), TuplesKt.to("icon_name", "director_multi")), new C274780Aj3());
                                IService service = ServiceManager.getService(IBroadcastService.class);
                                Intrinsics.checkNotNull(service);
                                ((IBroadcastService) service).getBroadcastDotManager().LIZJ("room_toolbar_decoration", "director_multi");
                            }
                        }
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + c1799106uQ.toString() + ',' + v.getClass().getSimpleName() + ',' + v2.LIZ());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.ref1.ToolbarLiveMultiCameraBehavior", "com_bytedance_android_live_broadcast_refactoring_ToolbarLiveMultiCameraBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                }, toolbarButton3);
            }
            if (LiveEffectSettings.LIVE_EFFECT_ENABLE_INDEPENDENT_CAMERA_MOVEMENT_PANEL.getValue().booleanValue()) {
                c06rtLIZJ.LIZJ(new ToolbarCameraMovementBehavior(this.n, dataContext, this.w), ToolbarButton.CAMERA_MOVEMENT);
            }
        }
        ToolbarButton toolbarButton4 = ToolbarButton.POI;
        final Room room4 = this.h;
        final FragmentActivity activity = getActivity();
        c06rtLIZJ.LIZJ(new C078W(room4, activity) { // from class: X.06QQ
            public final Room a;
            public final Context b;

            @Override // X.C078W
            public final /* synthetic */ void Fq(C1888507Lc c1888507Lc) {
                IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
            }

            @Override // X.C078W
            public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
                IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
            }

            @Override // X.C078W
            public final /* synthetic */ void j0(View view, DataCenter dataCenter4) {
                IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter4);
            }

            @Override // X.C078W
            public final /* synthetic */ void onDialogClose() {
                IToolbarManager$IToolbarBehavior$CC.$default$onDialogClose(this);
            }

            @Override // X.C078W
            public final /* synthetic */ void onHide(boolean z2) {
                IToolbarManager$IToolbarBehavior$CC.$default$onHide(this, z2);
            }

            @Override // X.C078W
            public final /* synthetic */ RedDot q() {
                return IToolbarManager$IToolbarBehavior$CC.$default$configRedDot(this);
            }

            @Override // X.C078W
            public final /* synthetic */ void qd(AbstractC1128204Mr abstractC1128204Mr) {
                IToolbarManager$IToolbarBehavior$CC.$default$onCommand(this, abstractC1128204Mr);
            }

            @Override // X.C078W
            public final /* synthetic */ void ry(ToolbarButton toolbarButton5) {
                IToolbarManager$IToolbarBehavior$CC.$default$setCurToolbarButton(this, toolbarButton5);
            }

            @Override // X.C078W
            public final /* synthetic */ void setAlpha(float f) {
                IToolbarManager$IToolbarBehavior$CC.$default$setAlpha(this, f);
            }

            @Override // X.C078W
            public final /* synthetic */ boolean showRedDot() {
                return IToolbarManager$IToolbarBehavior$CC.$default$showRedDot(this);
            }

            public final HashMap<String, String> LIZIZ() {
                String idString;
                long id2;
                IUser currentUser = ((IUserService) ServiceManager.getService(IUserService.class)).user().getCurrentUser();
                if (currentUser instanceof User) {
                    idString = ((User) currentUser).getIdString();
                } else {
                    idString = "";
                }
                Room room5 = this.a;
                if (room5 != null) {
                    id2 = room5.getId();
                } else {
                    id2 = 0;
                }
                HashMap<String, String> map = new HashMap<>();
                map.put("anchor_id", idString);
                map.put("room_id", String.valueOf(id2));
                map.put("event_page", "live_take_detail");
                return map;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, C06QQ.class.getName());
                    LIZ(this, view);
                }
            }

            {
                this.a = room4;
                this.b = activity;
            }

            @Override // X.C078W
            public final void LLLLLLIL(View view, DataCenter dataCenter4) {
                C2359291HGy.LIZLLL().sendLog("livesdk_poi_icon_show", LIZIZ(), new Object[0]);
            }

            public static void LIZ(C06QQ c06qq, View view) {
                final long id2;
                DialogInterface.OnDismissListener onDismissListener;
                Room room5 = c06qq.a;
                if (room5 != null) {
                    id2 = room5.getId();
                } else {
                    id2 = 0;
                }
                IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
                Context context = c06qq.b;
                String simpleName = null;
                final RoomContext roomContextWo1 = RoomContext.wo1(id2, null);
                if (!C06QV.LIZ.getValue().getAnchorMorePanelLocationEnable()) {
                    onDismissListener = null;
                } else {
                    onDismissListener = new DialogInterface.OnDismissListener() { // from class: com.bytedance.android.live.broadcast.refactoring.ToolbarPoiBehaviorUtil$getDismissListener$1
                        @Override // android.content.DialogInterface.OnDismissListener
                        public final void onDismiss(DialogInterface dialogInterface) {
                            long jLongValue;
                            RoomContext roomContext;
                            InterfaceC1702306eo<CompositeDisposable> interfaceC1702306eoOl1;
                            CompositeDisposable value;
                            String livePoiId;
                            IHostBusiness iHostBusiness2 = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
                            if (iHostBusiness2 != null && (livePoiId = iHostBusiness2.getLivePoiId()) != null && livePoiId.length() != 0) {
                                Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(livePoiId);
                                if (longOrNull != null) {
                                    jLongValue = longOrNull.longValue();
                                } else {
                                    return;
                                }
                            } else {
                                jLongValue = -1;
                            }
                            Observable<C1906107Rw> observableUpdateRoomInfo = ((UpdateRoomInfoApi) LiveClient.get().getService(UpdateRoomInfoApi.class)).updateRoomInfo(id2, jLongValue);
                            C1637570sbg c1637570sbg = RxUtil.LIZ;
                            Disposable disposableSubscribe = observableUpdateRoomInfo.compose(new C945080aal()).subscribe(new AConsumerS91S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(13), 10), new AConsumerS91S0100000_3((Function1) AFLambdaS354S0000000_2.get$arr$(13), 10));
                            if (disposableSubscribe != null && (roomContext = roomContextWo1) != null && (interfaceC1702306eoOl1 = roomContext.ol1()) != null && (value = interfaceC1702306eoOl1.getValue()) != null) {
                                value.add(disposableSubscribe);
                            }
                        }
                    };
                }
                iHostBusiness.showManagePoiDialog(context, true, id2, onDismissListener);
                C2359291HGy.LIZLLL().sendLog("livesdk_poi_icon_click", c06qq.LIZIZ(), new Object[0]);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(c06qq.toString());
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
                    CatcherTrace.reportThrowable(e, "c.b.a.l.bro.ref1.ToolbarPoiBehavior", "com_bytedance_android_live_broadcast_refactoring_ToolbarPoiBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }, toolbarButton4);
        if (LIVE_ENABLE_ADJUST_FULL_DISPLAY.INSTANCE.getValue().booleanValue()) {
            C1450640nkB c1450640nkB = this.B;
            c1450640nkB.LIZ();
            c1450640nkB.LJI(0);
        }
        final C1450080njH c1450080njH = this.A;
        Fragment fragment = (Fragment) c1450080njH.c;
        fragment.getClass();
        if (fragment.getActivity() != null && c1450080njH.isViewValid()) {
            Fragment fragment2 = (Fragment) c1450080njH.c;
            fragment2.getClass();
            if (C197309121o.LJ(fragment2.getActivity(), "android.permission.ACCESS_FINE_LOCATION") && LivePluginProperties.LIVE_PREVIEW_LOCATION_SHOW_STATE.LIZ().intValue() != 1 && !LivePluginProperties.LIVE_PREVIEW_LOCATION_CLOSED_ACTIVELY.LIZ().booleanValue() && !LivePluginProperties.LIVE_START_LIVE_HAS_PROMPTED_LOCATION.LIZ().booleanValue() && c1450080njH.e.getOwner().getSecret() != 1) {
                Fragment fragment3 = (Fragment) c1450080njH.c;
                fragment3.getClass();
                final LivePromptLocationDialog livePromptLocationDialog = new LivePromptLocationDialog(fragment3.getActivity(), c1450080njH.e);
                c1450080njH.b.postDelayed(new Runnable() { // from class: X.0njO
                    @Override // java.lang.Runnable
                    public final void run() {
                        C1450080njH c1450080njH2 = c1450080njH;
                        LivePromptLocationDialog livePromptLocationDialog2 = livePromptLocationDialog;
                        if (c1450080njH2.a) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(livePromptLocationDialog2);
                        }
                    }
                }, new SSettingKey<Integer>() { // from class: X.0njS
                }.getValue().intValue());
            }
        }
        C1450080njH c1450080njH2 = this.A;
        c1450080njH2.getClass();
        if (InterfaceC1432320nGd.LJJJ.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).booleanValue() && SOUND_EFFECT_FEATURE_ENABLE.INSTANCE.getValue().booleanValue()) {
            c1450080njH2.b.postDelayed(new ARunnableS145S0000000_3(0), 30000L);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d3bcd, viewGroup, false);
    }

    @Override // X.InterfaceC1448240ngJ
    public final void pJ(int i, boolean z, int i2, Throwable th) {
        C1450390njm c1450390njm = this.f3339J;
        if (c1450390njm != null) {
            c1450390njm.th(i, z, i2, th);
        }
    }
}
