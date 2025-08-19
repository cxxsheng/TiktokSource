package X;

import Y.ACListenerS30S1100000_3;
import Y.ACListenerS41S0100000_3;
import Y.ACListenerS554S0100000_30;
import Y.AConsumerS117S0100000_30;
import Y.AConsumerS140S0100000_53;
import Y.AConsumerS174S0000000_3;
import Y.AConsumerS281S0200000_30;
import Y.AConsumerS91S0100000_3;
import Y.ADListenerS714S0100000_30;
import Y.AObjectS123S0000000_30;
import Y.AObjectS143S0100000_3;
import Y.AObjectS321S0100000_30;
import Y.AObjectS38S0000000_30;
import Y.ARunnableS366S0100000_30;
import android.app.Activity;
import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.media.projection.MediaProjectionManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.broadcast.BroadcastService;
import com.bytedance.android.live.broadcast.api.IBroadcastDialogManager;
import com.bytedance.android.live.broadcast.api.model.AnchorVideoResolutionManager;
import com.bytedance.android.live.broadcast.api.model.PreviewDataTransferHolder;
import com.bytedance.android.live.broadcast.api.model.PreviewSourceParam;
import com.bytedance.android.live.broadcast.api.monitor.game.CoreLinkTrace;
import com.bytedance.android.live.broadcast.api.scope.BroadcastOnlyGlobalScope;
import com.bytedance.android.live.broadcast.bgbroadcast.BgBroadcastServiceImpl;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.message.MessageSource;
import com.bytedance.android.live.broadcast.bgbroadcast.game.projection.GameLiveErrorInterceptor;
import com.bytedance.android.live.broadcast.bgbroadcast.game.window.LiveGameMsgFloatWindow;
import com.bytedance.android.live.broadcast.dialog.LiveBroadcastEducationDialog;
import com.bytedance.android.live.broadcast.liveprocast.service.LiveProGameByteSinkManager;
import com.bytedance.android.live.broadcast.monitor.LiveBroadcastBaseMonitor;
import com.bytedance.android.live.broadcast.perftools.BroadcastKevaHelper;
import com.bytedance.android.live.broadcast.viewmodel.dialog.BroadcastDialogManager;
import com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.NetworkUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.gift.IGiftServiceExternal;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.pushstream.IPushStreamService;
import com.bytedance.android.live.pushstream.LiveStreamCallback$CC;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.depend.hashtag.LiveHashTag;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livesdk.announce.AnnouncementInfo;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.api.RoomRetrofitApi;
import com.bytedance.android.livesdk.chatroom.event.BroadcastPauseEvent;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.chatroom.ui.RoomCenterDialog;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.config.setting.NewBroadcastSharedConfig;
import com.bytedance.android.livesdk.floatwindow.LiveFloatWindow;
import com.bytedance.android.livesdk.floatwindow.LiveFloatWindowManager;
import com.bytedance.android.livesdk.gift.model.IGiftPage;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.room.service.ExternalFunctionInjectorService;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.utils.LiveBlurProcessor;
import com.bytedance.android.livesdk.utils.LiveNetworkBroadcastReceiver;
import com.bytedance.android.livesdk.utils.RoomMessageParams;
import com.bytedance.android.livesdk.widgetdescriptor.loadstrategy.LiveComponentStrategySwitch;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.announcement.IAnnouncementService;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.LiveHashTagUseInfo;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.ShortTermIndicatorConfig;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.apm.core.ActivityLifeObserver;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Predicate;
import io.reactivex.schedulers.Schedulers;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0nkK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public class C1450730nkK extends C04YA implements InterfaceC1453740npB, InterfaceC1452000nmN, InterfaceC1461670o1y, Observer<KVData>, InterfaceC631080OiN {
    public static final Cert v1 = TokenCert.with("bpea-bgbroadcastfragment_get_network_type");
    public static final /* synthetic */ int x1 = 0;
    public Disposable A;
    public int B;
    public int C;
    public Boolean D;
    public Boolean E;
    public Boolean F;
    public Boolean G;
    public final C1450920nkd H;
    public String H0;
    public final ServiceConnectionC1450290njc I;

    /* renamed from: J, reason: collision with root package name */
    public final C1450720nkJ f3347J;
    public AbstractBinderC1450780nkP K;
    public Runnable L;
    public C1450200njT L0;
    public Runnable M;
    public Room N;

    /* renamed from: O, reason: collision with root package name */
    public DataCenter f3348O;
    public Pair<RoomContext, Disposable> P;
    public Disposable P0;
    public C0QK2 Q;
    public RoomCenterDialog R;
    public RoomCenterDialog S;
    public InterfaceC1450950nkg T;
    public AbstractC1450820nkT U;
    public C07M4 V;
    public C0H23 V0;
    public AbstractC1450760nkN W;

    /* renamed from: X, reason: collision with root package name */
    public Intent f3349X;

    /* renamed from: Y, reason: collision with root package name */
    public LiveMode f3350Y;
    public C1451610nlk Z;
    public Disposable b1;
    public boolean c;
    public boolean d;
    public boolean e;
    public String f;
    public CharSequence g;
    public boolean g1;
    public CharSequence h;
    public CharSequence j;
    public long k;
    public InterfaceC1450980nkj l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC1450130njM f3351m;
    public final LiveNetworkBroadcastReceiver n = new LiveNetworkBroadcastReceiver();
    public InterfaceC1447900nfl o;
    public InterfaceC1447920nfn p;
    public int p1;
    public Disposable q;
    public C638140Otl r;
    public InterfaceC639450Ovs s;

    /* renamed from: t, reason: collision with root package name */
    public RoomCenterDialog f3352t;
    public Disposable u;
    public RoomCenterDialog u1;
    public GameLiveErrorInterceptor v;
    public Disposable w;
    public Boolean x;
    public Boolean y;
    public SurfaceView z;

    public static int zV(ActivityManager.RunningAppProcessInfo runningAppProcessInfo) {
        if (HeliosOptimize.shouldSkip(10000003, runningAppProcessInfo)) {
            return runningAppProcessInfo.importance;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(10000003, runningAppProcessInfo, objArr)) {
            return runningAppProcessInfo.importance;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "I");
        extraInfo.setHashTokenValue(1231178170);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(10000003, "android/app/ActivityManager$RunningAppProcessInfo", "importance", runningAppProcessInfo, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(10000003, "android/app/ActivityManager$RunningAppProcessInfo", "importance", runningAppProcessInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int i = runningAppProcessInfo.importance;
        heliosApiHook.postInvoke(10000003, "android/app/ActivityManager$RunningAppProcessInfo", "importance", runningAppProcessInfo, objArr, Integer.valueOf(i), extraInfo, true);
        return i;
    }

    @Override // X.InterfaceC1453740npB
    public final void LJJIIZI(int i) {
    }

    @Override // X.InterfaceC1453740npB
    public final boolean LJJJIL() {
        return false;
    }

    @Override // X.InterfaceC1453740npB
    public final void LJJJJIZL(int i) {
    }

    @Override // X.InterfaceC1453740npB
    public final C061O U8() {
        return null;
    }

    @Override // X.InterfaceC1453740npB
    public final InterfaceC639450Ovs getLiveStream() {
        return null;
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/broadcast/bgbroadcast/BgBroadcastFragment";
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "BgBroadcastFragment";
    }

    @Override // X.InterfaceC1453740npB
    public final C061U jd() {
        return null;
    }

    @Override // X.InterfaceC631080OiN
    public final void onAudioCaptureChanged(ArrayList<Bundle> arrayList) {
    }

    @Override // X.InterfaceC631080OiN
    public final void onFpsInfo(float f) {
    }

    @Override // X.InterfaceC631080OiN
    public final void onNetworkLow() {
    }

    @Override // X.InterfaceC631080OiN
    public final /* synthetic */ void onNetworkStatus(int i) {
        LiveStreamCallback$CC.$default$onNetworkStatus(this, i);
    }

    @Override // X.InterfaceC631080OiN
    public final void onReconnect() {
    }

    @Override // X.InterfaceC631080OiN
    public final void onReconnected() {
    }

    @Override // X.InterfaceC631080OiN
    public final void onStreamEnd(int i, C0QJA c0qja) {
    }

    @Override // X.InterfaceC631080OiN
    public final /* synthetic */ void onStreamEndWithReason(int i, C0QJA c0qja, int i2, String str, int i3) {
        LiveStreamCallback$CC.$default$onStreamEndWithReason(this, i, c0qja, i2, str, i3);
    }

    @Override // X.InterfaceC631080OiN
    public final void onStreamStart() {
    }

    @Override // X.InterfaceC631080OiN
    public final void onVideoCaptureChanged(ArrayList<Bundle> arrayList) {
    }

    @Override // X.InterfaceC631080OiN
    public final /* synthetic */ void reportBroadcastSilent(boolean z) {
        LiveStreamCallback$CC.$default$reportBroadcastSilent(this, z);
    }

    @Override // X.InterfaceC1453980npZ
    public final void t4(InterfaceC1439640nSR interfaceC1439640nSR) {
    }

    @Override // X.InterfaceC1453980npZ
    public final void yc(InterfaceC1439650nSS interfaceC1439650nSS) {
    }

    @Override // X.InterfaceC1453740npB
    public final InterfaceC316240CLb B3() {
        return this.r;
    }

    @Override // X.InterfaceC1453740npB
    public final DataCenter getDataCenter() {
        return this.f3348O;
    }

    @Override // X.InterfaceC1453740npB
    public final void EO() {
        this.M = new Runnable() { // from class: X.0B17
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C0CF8.LJJIFFI("live_video_client_error", new HashMap());
            }
        };
    }

    public final void RV() {
        AbstractBinderC1450780nkP abstractBinderC1450780nkP = this.K;
        if (abstractBinderC1450780nkP != null) {
            abstractBinderC1450780nkP.startBgActivity();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final /* bridge */ /* synthetic */ Activity getActivity() {
        return getActivity();
    }

    @Override // X.C04YA
    public final boolean isViewValid() {
        return !this.c;
    }

    @Override // X.InterfaceC1461670o1y
    public final void EG() {
        LiveBroadcastEducationDialog liveBroadcastEducationDialog;
        C07M4 c07m4 = this.V;
        if (c07m4 != null && (liveBroadcastEducationDialog = c07m4.LIZJ) != null) {
            liveBroadcastEducationDialog.dismiss();
            c07m4.LIZJ = null;
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0njT] */
    @Override // X.InterfaceC1453740npB
    public final AbstractC1554105w0 aq() {
        if (this.L0 == null) {
            this.L0 = new AbstractC1554105w0() { // from class: X.0njT
                @Override // X.AbstractC1554105w0
                public final void LIZ(C1481430oXq c1481430oXq) {
                    AbstractC1450820nkT abstractC1450820nkT = this.LIZ.U;
                    if (abstractC1450820nkT != null) {
                        abstractC1450820nkT.LJJJJLI(c1481430oXq);
                    }
                }
            };
        }
        return this.L0;
    }

    @Override // X.InterfaceC1461670o1y
    public final void cP() {
        if (!isViewValid()) {
            return;
        }
        PV(true);
    }

    public final void xV() {
        if (this.S == null) {
            this.S = RoomCenterDialog.newInstance(getActivity(), 1);
        }
    }

    public static boolean vV() {
        C0QIS c0qis = C0QIS.LIZ;
        if (c0qis.getValue().LIZIZ() && Build.VERSION.SDK_INT >= c0qis.getValue().LIZ()) {
            return true;
        }
        return false;
    }

    public final Boolean EV() {
        boolean z;
        if (C1414480mnr.LIZ.getValue().booleanValue() && this.x.booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override // X.InterfaceC1461670o1y
    public final void Pp() throws SecurityException {
        TV(8);
        SV("forceEndLive");
        ALogger.d("BgBroadcastFragment", "room close forceEndLive");
        OV(false);
    }

    @Override // X.InterfaceC1461670o1y
    public final void fr() {
        Context context = getContext();
        if (context != null) {
            C1478810oTc.LIZJ(context, context.getString(R.string.__res_0x7f11a468), 5000L);
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0nkd] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0nkJ] */
    public C1450730nkK() {
        Boolean bool = Boolean.FALSE;
        this.x = bool;
        this.y = bool;
        this.A = null;
        this.D = bool;
        this.E = bool;
        this.F = bool;
        this.G = bool;
        this.H = new LiveNetworkBroadcastReceiver.OnNetworkChangeListener() { // from class: X.0nkd
            @Override // com.bytedance.android.livesdk.utils.LiveNetworkBroadcastReceiver.OnNetworkChangeListener
            public final void onNetworkTypeChange(NetworkUtils.NetworkType networkType) {
                if (networkType != NetworkUtils.NetworkType.NONE) {
                    this.LIZ.f3348O.lambda$put$1("cmd_wgameinvite_refresh_status", new Object());
                }
            }
        };
        this.I = new ServiceConnectionC1450290njc(this);
        this.f3347J = new AbstractC1639400sed() { // from class: X.0nkJ
            @Override // X.AbstractC1639400sed
            public final void LIZIZ(List<IGiftPage> list) {
                C1450730nkK c1450730nkK = this.LIZ;
                Room room = c1450730nkK.N;
                if (room != null && LiveFlavorUtils.isDouyin) {
                    InterfaceC1447920nfn interfaceC1447920nfn = c1450730nkK.p;
                    room.getId();
                    interfaceC1447920nfn.LJFF();
                }
            }
        };
        this.K = null;
        this.L = null;
        this.M = null;
    }

    public static void KV() {
        HashMap map = new HashMap();
        map.put("action_name", "close_live_click");
        map.put("time_stamp", String.valueOf(SystemClock.elapsedRealtime()));
        C2359291HGy.LIZLLL().sendLog("livesdk_anchor_screenshot_events", map, new Object[0]);
    }

    public final boolean BV() {
        InterfaceC639450Ovs interfaceC639450Ovs = this.s;
        if (interfaceC639450Ovs != null && interfaceC639450Ovs.getLiveCore() != null) {
            CopyOnWriteArrayList<LiveProGameByteSinkManager> copyOnWriteArrayList = LiveProGameByteSinkManager.LJIIJ;
            if (C0PLU.LIZ() && this.s.getLiveCore().getBuilder().getVideoCaptureDevice() == 4) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean CV() {
        if (!C1437850nPY.LIZ.getValue().LIZ() || getArguments() == null || getArguments().getBundle(MiPushMessage.KEY_EXTRA) == null) {
            return false;
        }
        return getArguments().getBundle(MiPushMessage.KEY_EXTRA).getBoolean("extra_start_live_restart");
    }

    public final void MV() {
        String creationId;
        String source;
        DataCenter dataCenter = this.f3348O;
        if (dataCenter != null && this.N != null) {
            String id = null;
            LiveHashTag liveHashTag = (LiveHashTag) dataCenter.get("cmd_update_live_challenge", (String) null);
            if (liveHashTag != null) {
                id = liveHashTag.getId();
                source = liveHashTag.getSource();
                creationId = liveHashTag.getCreationId();
            } else {
                creationId = null;
                source = null;
            }
            C300680Bjj.LIZ(this.N.getOwnerUserIdString(), this.N.getId(), creationId, id, source, (LiveHashTagUseInfo) this.f3348O.get("data_hash_tag_use_info"));
        }
    }

    @Override // X.InterfaceC1453740npB
    public final RoomContext getDataContext() {
        if (this.P == null) {
            this.P = C183P.LIZ(new AObjectS38S0000000_30(2));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CreateRoomContext this=");
            sb.append(hashCode());
            sb.append(" context=");
            sb.append(this.P.getFirst().hashCode());
            ALogger.i("BgBroadcastFragment", StringBuilderCache.release(sb));
        }
        this.P.getFirst().yl1().setValue(this.f3348O);
        return this.P.getFirst();
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        if (EV().booleanValue()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SaveInstance BgBroadcastFragment:");
            sb.append(hashCode());
            sb.append(" onPause isSaveInstanceOptimize");
            ALogger.i("BgBroadcastFragment", StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("SaveInstance BgBroadcastFragment:");
        sb2.append(hashCode());
        sb2.append(" onPause");
        ALogger.i("BgBroadcastFragment", StringBuilderCache.release(sb2));
        AbstractC1450760nkN abstractC1450760nkN = this.W;
        if (abstractC1450760nkN != null) {
            abstractC1450760nkN.LJI();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        if (EV().booleanValue()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SaveInstance BgBroadcastFragment:");
            sb.append(hashCode());
            sb.append("onStop isSaveInstanceOptimize ");
            ALogger.i("BgBroadcastFragment", StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("SaveInstance BgBroadcastFragment:");
        sb2.append(hashCode());
        sb2.append("onStop ");
        ALogger.i("BgBroadcastFragment", StringBuilderCache.release(sb2));
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        if (EV().booleanValue()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SaveInstance BgBroadcastFragment:");
            sb.append(hashCode());
            sb.append(" onResume  isSaveInstanceOptimize");
            ALogger.i("BgBroadcastFragment", StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("SaveInstance BgBroadcastFragment:");
        sb2.append(hashCode());
        sb2.append(" onResume ");
        ALogger.i("BgBroadcastFragment", StringBuilderCache.release(sb2));
        getDataContext().Ko1(this.N, this.f3348O);
        AbstractC1450760nkN abstractC1450760nkN = this.W;
        if (abstractC1450760nkN != null) {
            abstractC1450760nkN.LJII();
        }
        this.f3348O.lambda$put$1("data_broadcast_full_render_view_size", new Pair(Integer.valueOf(C1621630sBy.LJJI()), Integer.valueOf((C1621630sBy.LJIL() - C1621630sBy.LJJII()) - 52)));
        if (this.H0 != null) {
            if (TTLiveService.getLiveService() != null) {
                TTLiveService.getLiveService().handleSchema(C1621630sBy.LJI(), Uri.parse(this.H0));
            }
            this.H0 = null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        if (EV().booleanValue()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SaveInstance BgBroadcastFragment:");
            sb.append(hashCode());
            sb.append(" onStart isSaveInstanceOptimize");
            ALogger.i("BgBroadcastFragment", StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("SaveInstance BgBroadcastFragment:");
        sb2.append(hashCode());
        sb2.append(" onStart ");
        ALogger.i("BgBroadcastFragment", StringBuilderCache.release(sb2));
        if (!LivePluginProperties.LIVE_GAME_QUIT_CLICKED.LIZ().booleanValue()) {
            GameLiveErrorInterceptor gameLiveErrorInterceptor = this.v;
            if (gameLiveErrorInterceptor != null && gameLiveErrorInterceptor.LIZJ()) {
                return;
            }
            C1448770nhA.LJII = SystemClock.uptimeMillis();
            C1448580ngr.LJIIIIZZ = SystemClock.uptimeMillis();
            FragmentActivity activity = getActivity();
            Intent intentWV = wV(getContext());
            ServiceConnectionC1450290njc serviceConnectionC1450290njc = this.I;
            if (serviceConnectionC1450290njc != null) {
                CallbackContextCarrier.captureAndSet(serviceConnectionC1450290njc);
            }
            if (!HeliosOptimize.shouldSkip(101401, activity)) {
                Object[] objArr = {intentWV, serviceConnectionC1450290njc, 1};
                if (!HeliosOptimize.shouldSkip(101401, activity, objArr)) {
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/content/Intent;Landroid/content/ServiceConnection;I)Z");
                    extraInfo.setHashTokenValue(229673301);
                    extraInfo.psm = 0;
                    Result resultPreInvoke = heliosApiHook.preInvoke(101401, "androidx/fragment/app/FragmentActivity", "bindService", activity, objArr, "boolean", extraInfo);
                    if (resultPreInvoke.isIntercept()) {
                        ((Boolean) resultPreInvoke.getReturnValue()).booleanValue();
                        return;
                    }
                }
            }
            activity.bindService(intentWV, serviceConnectionC1450290njc, 1);
        }
    }

    public final void uV() {
        String str;
        DataCenter dataCenter = this.f3348O;
        if (dataCenter != null && dataCenter.get("data_message_manager", (String) null) == null) {
            RoomMessageParams.Builder builder = new RoomMessageParams.Builder();
            builder.setRoomId(this.N.getId());
            builder.setAnchor(false);
            String ownerUserIdString = this.N.getOwnerUserIdString();
            builder.LIZIZ = ownerUserIdString;
            UserIdCompat.CC.toAwemeUserId(ownerUserIdString);
            builder.setSupportDispatchControl(LiveComponentStrategySwitch.enableAnchorStrategy());
            C1DHJ c1dhjLIZ = C1407680mct.LIZ(getContext(), builder.build());
            this.f3348O.lambda$put$1("data_message_manager", c1dhjLIZ);
            getDataContext().LJIIL().LIZLLL(c1dhjLIZ);
        }
        AbstractC1450760nkN abstractC1450760nkN = this.W;
        if (abstractC1450760nkN != null && (abstractC1450760nkN instanceof C1452010nmO)) {
            C1452010nmO c1452010nmO = (C1452010nmO) abstractC1450760nkN;
            c1452010nmO.f3358t = true;
            if (Build.VERSION.SDK_INT >= 30) {
                c1452010nmO.u.post(new ARunnableS366S0100000_30(c1452010nmO, 3));
            }
        }
        if (this.N != null) {
            HashMap map = new HashMap();
            map.put("anchor_id", this.N.getOwnerUserIdString());
            map.put("room_id", this.N.getIdStr());
            if (this.N.isMediaRoom()) {
                str = "media";
            } else {
                str = LiveAudienceAvatarConfig.DEFAULT;
            }
            map.put("room_layout", str);
            C2359291HGy.LIZLLL().sendLog("livesdk_live_screenshot", map, new Object[0]);
        }
        if (new SSettingKey<Boolean>() { // from class: X.0OoM
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue() && this.V0 == null) {
            C0H23 c0h23 = new C0H23(getContext());
            this.V0 = c0h23;
            c0h23.LIZIZ(new C0H24() { // from class: X.0nkO
                @Override // X.C0H24
                public final void onScreenOn() {
                }

                @Override // X.C0H24
                public final void LIZ() {
                    this.a.getClass();
                    if (C1450730nkK.vV() && !this.a.BV()) {
                        return;
                    }
                    BroadcastPauseEvent broadcastPauseEvent = new BroadcastPauseEvent();
                    broadcastPauseEvent.LIZ = 3;
                    this.a.f3348O.lambda$put$1("data_broadcast_pause_state", broadcastPauseEvent);
                    InterfaceC1450130njM interfaceC1450130njM = this.a.f3351m;
                    if (interfaceC1450130njM == null) {
                        return;
                    }
                    interfaceC1450130njM.onResume("anchor_resume");
                }

                @Override // X.C0H24
                public final void onScreenOff() {
                    this.a.getClass();
                    if (C1450730nkK.vV() && !this.a.BV()) {
                        if (((Integer) this.a.f3348O.get("cmd_broadcast_game_live_intercept_state", (String) 0)).intValue() == 0) {
                            RxBus.LIZJ().LIZ(new LiveEvent(75));
                            return;
                        }
                        return;
                    }
                    BroadcastPauseEvent broadcastPauseEvent = new BroadcastPauseEvent();
                    broadcastPauseEvent.LIZ = 1;
                    this.a.f3348O.lambda$put$1("data_broadcast_pause_state", broadcastPauseEvent);
                    InterfaceC1450130njM interfaceC1450130njM = this.a.f3351m;
                    if (interfaceC1450130njM == null) {
                        return;
                    }
                    interfaceC1450130njM.onPause("anchor_pause");
                }
            });
        }
        if (ServiceManager.getService(ILinkServiceExternal.class) != null) {
            ((ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class)).notifyRenderSizeChanged(C1621630sBy.LJJI(), (C1621630sBy.LJIL() - C1621630sBy.LJJII()) - 52);
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroy() {
        if (EV().booleanValue()) {
            super.onDestroy();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SaveInstance BgBroadcastFragment:");
            sb.append(hashCode());
            sb.append(" onDestroy isSaveInstanceOptimize");
            ALogger.i("BgBroadcastFragment", StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("SaveInstance BgBroadcastFragment:");
        sb2.append(hashCode());
        sb2.append(" onDestroy ");
        ALogger.i("BgBroadcastFragment", StringBuilderCache.release(sb2));
        CoreLinkTrace.LJIIIIZZ(LiveMode.SCREEN_RECORD, "game_broadcast_core_trace_bg_broadcast_fragment_destroy");
        C0QK2 c0qk2 = this.Q;
        if (c0qk2 != null) {
            c0qk2.hideInteractionFragment();
        }
        AbstractC1450820nkT abstractC1450820nkT = this.U;
        if (abstractC1450820nkT != null) {
            abstractC1450820nkT.detachView();
            this.U = null;
        }
        RoomCenterDialog roomCenterDialog = this.S;
        if (roomCenterDialog != null && roomCenterDialog.isShowing()) {
            this.S.dismiss();
        }
        this.S = null;
        RoomCenterDialog roomCenterDialog2 = this.R;
        if (roomCenterDialog2 != null && roomCenterDialog2.isShowing()) {
            this.R.dismiss();
        }
        this.R = null;
        AbstractC1450760nkN abstractC1450760nkN = this.W;
        if (abstractC1450760nkN != null) {
            abstractC1450760nkN.LJFF();
            this.W = null;
        }
        DataCenter dataCenter = this.f3348O;
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
        InterfaceC1450980nkj interfaceC1450980nkj = this.l;
        if (interfaceC1450980nkj != null) {
            interfaceC1450980nkj.onDestroy();
        }
        if (this.P != null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("DisposeRoomContext this=");
            sb3.append(hashCode());
            sb3.append(" context=");
            sb3.append(this.P.getFirst().hashCode());
            ALogger.i("BgBroadcastFragment", StringBuilderCache.release(sb3));
            this.P.getSecond().dispose();
            this.P = null;
        }
        Disposable disposable = this.q;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.P0;
        if (disposable2 != null && !disposable2.isDisposed()) {
            this.P0.dispose();
        }
        Disposable disposable3 = this.b1;
        if (disposable3 != null && !disposable3.isDisposed()) {
            this.b1.dispose();
        }
        this.n.unBind();
        this.n.removeChangeListener(this.H);
        if (this.f3351m != null) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("SaveInstance BgBroascastFragment hasShowEndPage:");
            sb4.append(this.y);
            ALogger.i("BgBroascastFragment", StringBuilderCache.release(sb4));
            if (!this.y.booleanValue() && C1414480mnr.LIZ.getValue().booleanValue()) {
                this.f3351m.LIZJ(new AObjectS123S0000000_30(0));
            } else {
                this.f3351m.onStop(1);
                this.f3351m.LIZ();
            }
        }
        if (this.K != null) {
            SV("onDestroy");
            this.K.onDestroy();
        }
        super.onDestroy();
        this.c = true;
        ((BroadcastDialogManager) ServiceManager.getService(IBroadcastDialogManager.class)).setBroadcastDialgoDispatcher(null);
        ((IPerformanceManager) ServiceManager.getService(IPerformanceManager.class)).onModuleStop("stream");
        Disposable disposable4 = this.u;
        if (disposable4 != null) {
            disposable4.dispose();
        }
        Disposable disposable5 = this.w;
        if (disposable5 != null) {
            disposable5.dispose();
        }
        Disposable disposable6 = this.A;
        if (disposable6 != null) {
            disposable6.dispose();
        }
        C1448120ng7.LJIIIZ(false, null);
        GameLiveErrorInterceptor gameLiveErrorInterceptor = this.v;
        if (gameLiveErrorInterceptor != null) {
            gameLiveErrorInterceptor.b.removeObserver("cmd_broadcast_game_live_recover_error", gameLiveErrorInterceptor);
            gameLiveErrorInterceptor.b.removeObserver("data_broadcast_pause_state", gameLiveErrorInterceptor);
            Disposable disposable7 = gameLiveErrorInterceptor.n;
            if (disposable7 != null) {
                disposable7.dispose();
            }
        }
        C0H23 c0h23 = this.V0;
        if (c0h23 != null) {
            c0h23.LIZ();
            this.V0 = null;
        }
        ActivityLifeObserver.getInstance().unregister(C1450960nkh.LIZ);
    }

    @Override // X.InterfaceC1453740npB
    public final void jf(RunnableC1453900npR runnableC1453900npR) {
        this.L = runnableC1453900npR;
    }

    public final void NV(Intent intent) {
        this.f3349X = intent;
        BgBroadcastServiceImpl.setProjectionIntentForRestart(intent);
    }

    @Override // X.InterfaceC1461670o1y
    public final void dN(CharSequence charSequence) {
        if (!isViewValid()) {
            return;
        }
        xV();
        this.S.updateMessage(charSequence);
    }

    @Override // X.InterfaceC1461670o1y
    public final void ds(CharSequence charSequence) {
        if (!isViewValid()) {
            return;
        }
        xV();
        this.S.updateTitle(charSequence);
    }

    @Override // X.InterfaceC631080OiN
    public final void onInfo(float f) {
        C0QK2 c0qk2;
        if (isViewValid() && (c0qk2 = this.Q) != null) {
            c0qk2.onLiveStreamPushKbps(f);
        }
    }

    public static Intent wV(Context context) {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(context, ((IHostApp) ServiceManager.getService(IHostApp.class)).getBgBroadcastServiceName()));
        return intent;
    }

    @Override // X.InterfaceC1461670o1y
    public final void il(CharSequence message) {
        C07M4 c07m4 = this.V;
        if (c07m4 != null) {
            Intrinsics.checkNotNullParameter(message, "message");
            LiveBroadcastEducationDialog liveBroadcastEducationDialog = c07m4.LIZJ;
            if (liveBroadcastEducationDialog != null) {
                liveBroadcastEducationDialog.updateTopButton(message);
            }
        }
    }

    public final void PV(final boolean z) {
        if (this.T == null) {
            this.T = this.p.LIZIZ(getContext(), this.U);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(this.S, new DialogInterface.OnDismissListener() { // from class: X.0nkY
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    C1450730nkK c1450730nkK = this.a;
                    if (z) {
                        c1450730nkK.Z.Zk1();
                    } else {
                        int i = C1450730nkK.x1;
                        c1450730nkK.getClass();
                    }
                }
            });
            this.U.LJJJJZI(this.T);
        }
        if (getActivity() != null) {
            this.T.show(getActivity().getSupportFragmentManager(), "IllegalReviewDialog");
        }
    }

    public final void SV(String str) {
        try {
            AbstractBinderC1450780nkP abstractBinderC1450780nkP = this.K;
            if (abstractBinderC1450780nkP != null) {
                abstractBinderC1450780nkP.stopService(str);
            }
            if (this.d) {
                getActivity().stopService(wV(getContext()));
                getActivity().unbindService(this.I);
                this.d = false;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.bro.bg.bgb", "stoser", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void pp(HashMap<String, String> map) {
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        C274780Aj3 c274780Aj3 = new C274780Aj3();
        c274780Aj3.LIZ = "live_take";
        c274780Aj3.LJFF = "click";
        c274780Aj3.LIZIZ = "live_take_detail";
        iLiveLoggerLIZLLL.sendLog("anchor_close_live_cancel", map, c274780Aj3);
        PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_GAME_QUIT_CLICKED;
        Boolean bool = Boolean.FALSE;
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, bool);
    }

    public final void AV(boolean z) throws SecurityException {
        AbstractBinderC1450780nkP abstractBinderC1450780nkP;
        PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_GAME_QUIT_CLICKED;
        Boolean bool = Boolean.TRUE;
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, bool);
        LiveFloatWindow liveFloatWindow = (LiveFloatWindow) LiveFloatWindowManager.get("control_view");
        if (liveFloatWindow != null && liveFloatWindow.isShowing()) {
            PluginProperty<Integer> pluginProperty2 = LivePluginProperties.LIVE_CTRL_WINDOW_X;
            Integer numValueOf = Integer.valueOf(liveFloatWindow.getFloatView().getX());
            pluginProperty2.getClass();
            C289910BHu.LJ(pluginProperty2, numValueOf);
            PluginProperty<Integer> pluginProperty3 = LivePluginProperties.LIVE_CTRL_WINDOW_Y;
            Integer numValueOf2 = Integer.valueOf(liveFloatWindow.getFloatView().getY());
            pluginProperty3.getClass();
            C289910BHu.LJ(pluginProperty3, numValueOf2);
        }
        TV(1);
        MV();
        OV(false);
        if (z && (abstractBinderC1450780nkP = this.K) != null) {
            abstractBinderC1450780nkP.startBgActivity();
        }
    }

    @Override // X.InterfaceC1461670o1y
    public final void Gn(boolean z) {
        if (isViewValid() && this.S != null) {
            xV();
            if (z) {
                this.S.setCancelable(false);
                this.S.setCenterButtonListener(new ACListenerS41S0100000_3(this, 16));
                this.S.setOnBackPressedListener(new InterfaceC1451010nkm() { // from class: X.0nkU
                    @Override // X.InterfaceC1451010nkm
                    public final void onBackPressed() {
                        C1478810oTc.LIZJ(this.LIZ.getContext(), C1621630sBy.LJJIII(R.string.__res_0x7f11a37b), 1L);
                    }
                });
                this.S.setOnDialogOutsideTouchListener(new InterfaceC1451020nkn() { // from class: X.0nkV
                    @Override // X.InterfaceC1451020nkn
                    public final void LIZ() {
                        C1478810oTc.LIZJ(this.LIZ.getContext(), C1621630sBy.LJJIII(R.string.__res_0x7f11a37b), 1L);
                    }
                });
                GlobalProxyLancet.com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnCancelListener(this.S, new DialogInterface.OnCancelListener() { // from class: X.0nkZ
                    @Override // android.content.DialogInterface.OnCancelListener
                    public final void onCancel(DialogInterface dialogInterface) {
                        this.a.Z.Zk1();
                    }
                });
                this.Z.Yk1(1, this, new AObjectS143S0100000_3(this, 2));
                return;
            }
            this.Z.al1(1);
            this.S.cancel();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void IV(android.content.Intent r5) {
        /*
            r4 = this;
            X.0nkP r0 = r4.K
            r3 = 0
            if (r0 == 0) goto L19
            X.0nkN r0 = r4.W
            if (r0 == 0) goto L19
            com.bytedance.android.livesdkapi.depend.model.live.LiveMode r1 = r4.f3350Y
            X.0nbz r0 = X.C1445580nc1.LIZ
            com.bytedance.android.livesdkapi.depend.model.live.LiveMode r0 = com.bytedance.android.livesdkapi.depend.model.live.LiveMode.SCREEN_RECORD
            if (r1 != r0) goto L52
            X.0nbz r0 = X.C1445580nc1.LIZ
            boolean r0 = r0.LIZIZ()
            if (r0 == 0) goto L52
        L19:
            X.0nkP r0 = r4.K
            if (r0 == 0) goto L48
            X.0nkN r0 = r4.W
            if (r0 == 0) goto L48
            com.bytedance.android.livesdkapi.depend.model.live.LiveMode r1 = r4.f3350Y
            X.0nbz r0 = X.C1445580nc1.LIZ
            com.bytedance.android.livesdkapi.depend.model.live.LiveMode r0 = com.bytedance.android.livesdkapi.depend.model.live.LiveMode.SCREEN_RECORD
            if (r1 != r0) goto L48
            X.0nbz r0 = X.C1445580nc1.LIZ
            boolean r0 = r0.LIZIZ()
            if (r0 == 0) goto L48
            java.lang.String r1 = "GameLinkOptimize"
            java.lang.String r0 = "onProjectReady:enableStreamerOptimize"
            com.bytedance.android.live.core.log.ALogger.i(r1, r0)
            X.0nkP r2 = r4.K
            X.0nkN r0 = r4.W
            boolean r1 = r0.LIZLLL()
            X.0njj r0 = new X.0njj
            r0.<init>()
            r2.setData(r5, r1, r0)
        L48:
            X.0nkP r1 = r4.K
            if (r1 == 0) goto L51
            android.view.SurfaceView r0 = r4.z
            r1.setSurfaceView(r0, r3)
        L51:
            return
        L52:
            X.0nkP r1 = r4.K
            X.0nkN r0 = r4.W
            boolean r0 = r0.LIZLLL()
            r1.setData(r5, r0)
            com.bytedance.android.live.broadcast.bgbroadcast.BgBroadcastServiceImpl.setProjectionIntent(r3)
            X.0nkP r1 = r4.K
            X.0nkN r0 = r4.W
            boolean r0 = r0.LIZLLL()
            r1.startStream(r0)
            r4.uV()
            goto L48
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1450730nkK.IV(android.content.Intent):void");
    }

    public void onEvent(C1450940nkf c1450940nkf) throws SecurityException {
        if (c1450940nkf == null || c1450940nkf.LIZIZ == 1) {
            return;
        }
        int i = c1450940nkf.LIZ;
        if (i == 2) {
            TV(111);
            OV(false);
            return;
        }
        if (i == 0) {
            if (this.f3348O == null) {
                return;
            }
            BroadcastPauseEvent broadcastPauseEvent = new BroadcastPauseEvent();
            broadcastPauseEvent.LIZ = 1;
            broadcastPauseEvent.setSource(c1450940nkf.LIZIZ);
            this.f3348O.lambda$put$1("data_broadcast_pause_state", broadcastPauseEvent);
            ((ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class)).notifyPauseStatus(broadcastPauseEvent.LIZ);
            return;
        }
        if (i != 1) {
            return;
        }
        InterfaceC1450980nkj interfaceC1450980nkj = this.l;
        if (interfaceC1450980nkj != null) {
            interfaceC1450980nkj.onDestroy();
        }
        if (this.f3348O == null) {
            return;
        }
        BroadcastPauseEvent broadcastPauseEvent2 = new BroadcastPauseEvent();
        broadcastPauseEvent2.setSource(c1450940nkf.LIZIZ);
        broadcastPauseEvent2.LIZ = 3;
        this.f3348O.lambda$put$1("data_broadcast_pause_state", broadcastPauseEvent2);
        ((ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class)).notifyPauseStatus(broadcastPauseEvent2.LIZ);
    }

    public final void GV(String str) {
        String str2;
        HashMap map = new HashMap();
        map.put("room_id", String.valueOf(this.N.getRoomId()));
        map.put("anchor_id", this.N.getAnchorId());
        if (getArguments() != null && getArguments().getBundle(MiPushMessage.KEY_EXTRA) != null) {
            Bundle bundle = getArguments().getBundle(MiPushMessage.KEY_EXTRA);
            if (bundle.getBoolean("extra_start_live_restart_is_cold", false)) {
                str2 = "cold";
            } else {
                str2 = "hot";
            }
            map.put("is_multi_process", String.valueOf(C1447280nel.LIZ.getValue().LIZIZ() ? 1 : 0));
            map.put("restart_type", str2);
            map.put("restart_duration", String.valueOf(System.currentTimeMillis() - bundle.getLong("extra_start_live_restart_initial_time")));
        }
        map.put("live_type", "game");
        map.put("result", str);
        C2359291HGy.LIZLLL().sendLog("livesdk_live_restart_success", map, new Object[0]);
    }

    public final void OV(boolean z) {
        C1452250nmm c1452250nmm;
        C1450930nke c1450930nke;
        GameLiveErrorInterceptor gameLiveErrorInterceptor = this.v;
        if ((gameLiveErrorInterceptor == null || !gameLiveErrorInterceptor.LIZJ() || z) && getActivity() != null && !getActivity().isFinishing()) {
            if (getActivity() != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(getActivity(), 1);
            }
            AbstractC1450760nkN abstractC1450760nkN = this.W;
            if (abstractC1450760nkN != null) {
                abstractC1450760nkN.LIZIZ();
            }
            if (!isViewValid()) {
                return;
            }
            if (z) {
                PluginProperty<Boolean> pluginProperty = LivePluginProperties.LJJIJLIJ;
                Boolean bool = Boolean.TRUE;
                pluginProperty.getClass();
                C289910BHu.LJ(pluginProperty, bool);
            }
            C0QK2 c0qk2 = this.Q;
            if (c0qk2 != null) {
                c0qk2.hideInteractionFragment();
            }
            ALogger.d("BgBroadcastFragment", "room close new LiveBroadcastEndFragment");
            Bundle bundle = new Bundle();
            bundle.putString("live_end_banned_url", this.f);
            bundle.putCharSequence("live_end_banned_title", this.g);
            bundle.putCharSequence("live_end_banned_reason", this.h);
            bundle.putCharSequence("live_end_banned_content", this.j);
            AbstractC1450760nkN abstractC1450760nkN2 = this.W;
            if ((abstractC1450760nkN2 instanceof C1452010nmO) && (c1452250nmm = ((C1452010nmO) abstractC1450760nkN2).q) != null && (c1450930nke = c1452250nmm.c) != null) {
                bundle.putLong("live_end_ui_float_time", c1450930nke.LIZLLL);
                bundle.putFloat("live_end_ui_float_time_percent", c1450930nke.LJ);
                bundle.putLong("live_end_ui_snapped_time", c1450930nke.LIZIZ);
                bundle.putFloat("live_end_ui_snapped_time_percent", c1450930nke.LIZJ);
            }
            C0QK2 c0qk22 = this.Q;
            if (c0qk22 != null) {
                this.y = Boolean.TRUE;
                c0qk22.e2(bundle, null, null, null, null, 0);
            }
            AbstractC1450760nkN abstractC1450760nkN3 = this.W;
            if (abstractC1450760nkN3 != null) {
                abstractC1450760nkN3.LJIIIZ();
            }
            SV("showEndPage");
            C1451550nle c1451550nle = C1456350ntO.LIZ;
            if (c1451550nle != null) {
                C1456350ntO.LJIIJ(c1451550nle, true);
            }
            if (C1456350ntO.LIZ == null) {
                C1456350ntO.LJIIJ(new C1451550nle("destroy", null, System.currentTimeMillis()), true);
            }
            C1456350ntO.LIZ = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void TV(int r16) throws java.lang.SecurityException {
        /*
            r15 = this;
            r1 = r15
            android.content.Context r7 = r1.getContext()
            java.lang.Long r0 = X.C1449240nhv.LIZIZ
            long r4 = r0.longValue()
            r2 = 0
            int r0 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            r4 = 1
            r6 = 0
            if (r0 < 0) goto Lac
            if (r7 == 0) goto Lac
            java.lang.Class<com.bytedance.android.livehostapi.foundation.IHostApp> r0 = com.bytedance.android.livehostapi.foundation.IHostApp.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
            com.bytedance.android.livehostapi.foundation.IHostApp r0 = (com.bytedance.android.livehostapi.foundation.IHostApp) r0
            java.lang.String r3 = r0.getBgBroadcastServiceName()
            java.lang.String r0 = "getBgBroadcastServiceName(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            if (r0 != 0) goto Le4
            java.lang.String r0 = "activity"
            java.lang.Object r11 = r7.getSystemService(r0)
            java.lang.String r0 = "null cannot be cast to non-null type android.app.ActivityManager"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r11, r0)
            android.app.ActivityManager r11 = (android.app.ActivityManager) r11
            r2 = 101302(0x18bb6, float:1.41954E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r11)
            r5 = 50
            if (r0 != 0) goto La1
            java.lang.Object[] r12 = new java.lang.Object[r4]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r5)
            r12[r6] = r0
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r11, r12)
            if (r0 != 0) goto La1
            com.bytedance.helios.statichook.api.HeliosApiHook r7 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r7.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r14 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(I)Ljava/util/List;"
            r14.<init>(r6, r0)
            r0 = -1073348648(0xffffffffc005ffd8, float:-2.0937405)
            r14.setHashTokenValue(r0)
            r14.psm = r6
            r8 = 101302(0x18bb6, float:1.41954E-40)
            java.lang.String r9 = "android/app/ActivityManager"
            java.lang.String r10 = "getRunningServices"
            java.lang.String r13 = "java.util.List"
            com.bytedance.helios.statichook.api.Result r2 = r7.preInvoke(r8, r9, r10, r11, r12, r13, r14)
            boolean r0 = r2.isIntercept()
            if (r0 == 0) goto La1
            java.lang.Object r0 = r2.getReturnValue()
            java.util.List r0 = (java.util.List) r0
        L7f:
            java.util.Iterator r7 = r0.iterator()
            r6 = 0
            r5 = 0
        L85:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto La6
            java.lang.Object r2 = r7.next()
            android.app.ActivityManager$RunningServiceInfo r2 = (android.app.ActivityManager.RunningServiceInfo) r2
            android.content.ComponentName r0 = r2.service
            java.lang.String r0 = r0.getClassName()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 == 0) goto L85
            boolean r5 = r2.foreground
            r6 = 1
            goto L85
        La1:
            java.util.List r0 = r11.getRunningServices(r5)
            goto L7f
        La6:
            if (r6 == 0) goto Le4
            if (r5 == 0) goto Le4
        Laa:
            X.C1449240nhv.LIZJ = r4
        Lac:
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r1.N
            boolean r0 = r0.isThirdParty
            r4 = r16
            if (r0 == 0) goto Lc2
            X.0njM r2 = r1.f3351m
            if (r2 == 0) goto Lc2
            r3 = 4
            java.lang.String r7 = ""
            r8 = 0
            r5 = 0
            r6 = r5
            r9 = r5
            r2.LIZLLL(r3, r4, r5, r6, r7, r8, r9)
        Lc2:
            X.0nkP r0 = r1.K
            if (r0 == 0) goto Lc9
            r0.stopStream(r4)
        Lc9:
            X.0nkT r0 = r1.U
            if (r0 == 0) goto Ld0
            r0.LJJJJZ()
        Ld0:
            X.0QK2 r0 = r1.Q
            if (r0 == 0) goto Ld7
            r0.stopLive()
        Ld7:
            X.0nji r1 = X.ComponentCallbacks2C1450350nji.a
            android.app.Application r0 = X.C442650HHg.LIZ()
            r0.unregisterComponentCallbacks(r1)
            X.C1448120ng7.LIZJ()
            return
        Le4:
            r4 = 0
            goto Laa
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1450730nkK.TV(int):void");
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) throws SecurityException {
        KVData kVData = (KVData) obj;
        if (kVData != null && !TextUtils.isEmpty(kVData.getKey()) && kVData.getData() != null) {
            String key = kVData.getKey();
            key.getClass();
            switch (key.hashCode()) {
                case -2135400523:
                    if (!key.equals("data_broadcast_pause_state")) {
                        return;
                    }
                    BroadcastPauseEvent broadcastPauseEvent = (BroadcastPauseEvent) kVData.getData();
                    if (broadcastPauseEvent != null) {
                        int i = broadcastPauseEvent.LIZ;
                        if (i == 1) {
                            C1450940nkf c1450940nkf = new C1450940nkf();
                            c1450940nkf.LIZ = 0;
                            c1450940nkf.LIZIZ = 1;
                            RxBus.LIZJ().LIZ(c1450940nkf);
                            this.F = Boolean.TRUE;
                            if (this.N != null) {
                                HashMap map = new HashMap();
                                map.put("live_mode", LiveMode.convertLiveModeToString(this.N.getStreamType()));
                                map.put("room_id", String.valueOf(this.N.getRoomId()));
                                C1487450ohY c1487450ohY = C1487450ohY.LIZ;
                                InterfaceC1448940nhR.LIZ.getClass();
                                c1487450ohY.LIZIZ("privacy_start_live", "privacy_live_broadcast_pause_manually", map, C1448920nhP.LIZIZ, C1451820nm5.LIZLLL);
                            }
                            InterfaceC1450980nkj interfaceC1450980nkj = this.l;
                            if (interfaceC1450980nkj != null) {
                                interfaceC1450980nkj.LIZ();
                            }
                        } else if (i == 3) {
                            this.F = Boolean.FALSE;
                            C1450940nkf c1450940nkf2 = new C1450940nkf();
                            c1450940nkf2.LIZ = 1;
                            c1450940nkf2.LIZIZ = 1;
                            RxBus.LIZJ().LIZ(c1450940nkf2);
                            InterfaceC1450980nkj interfaceC1450980nkj2 = this.l;
                            if (interfaceC1450980nkj2 != null) {
                                interfaceC1450980nkj2.onDestroy();
                            }
                            if (this.W instanceof C1452010nmO) {
                                BroadcastPauseEvent broadcastPauseEvent2 = new BroadcastPauseEvent();
                                broadcastPauseEvent2.LIZ = 3;
                                ((C1452010nmO) this.W).LJIJI(broadcastPauseEvent2);
                            }
                        } else if (i == 4) {
                            TV(111);
                            OV(false);
                        }
                    }
                    if (!(this.W instanceof C1452010nmO)) {
                        return;
                    }
                    ((C1452010nmO) this.W).LJIJI((BroadcastPauseEvent) kVData.getData());
                    return;
                case -1091008631:
                    if (!key.equals("cmd_multi_state_change")) {
                        return;
                    }
                    C672110QHu c672110QHu = (C672110QHu) kVData.getData();
                    if (c672110QHu != null && this.z != null && C05GZ.LIZ.getValue().booleanValue()) {
                        if (c672110QHu.LJ == 1) {
                            if (this.z.getVisibility() != 0) {
                                this.z.setVisibility(0);
                                break;
                            }
                        } else {
                            this.z.setVisibility(8);
                            break;
                        }
                    }
                    break;
                case 562756910:
                    if (!key.equals("cmd_show_illegal_dialog")) {
                        return;
                    }
                    PV(false);
                    this.U.LJJJLL();
                    return;
                case 1284529918:
                    if (!key.equals("key_live_broadcast_hot_restart_state")) {
                        return;
                    }
                    break;
                default:
                    return;
            }
            if (!C1437850nPY.LIZ.getValue().LIZ() || !(kVData.getData() instanceof Integer)) {
                return;
            }
            int iIntValue = ((Integer) kVData.getData()).intValue();
            if (iIntValue == 1) {
                InterfaceC1450130njM interfaceC1450130njM = this.f3351m;
                if (interfaceC1450130njM == null) {
                    return;
                }
                interfaceC1450130njM.LIZJ(new AObjectS321S0100000_30(this, 2));
                return;
            }
            if (iIntValue == 2) {
                HV(new HashMap<>(), this.E, Boolean.TRUE, 112);
            } else {
                if (iIntValue != 3 || !(getContext() instanceof Activity)) {
                    return;
                }
                ((Activity) getContext()).finish();
                C1447710nfS.LJ(getContext());
            }
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        boolean z;
        Room currentRoom;
        LiveMode liveMode;
        long id;
        if (bundle != null) {
            z = true;
        } else {
            z = false;
        }
        this.x = Boolean.valueOf(z);
        if (EV().booleanValue()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SaveInstance BgBroadcastFragment:");
            sb.append(hashCode());
            sb.append(",onCreate isSaveInstanceOptimize");
            ALogger.i("BgBroadcastFragment", StringBuilderCache.release(sb));
            super.onCreate(bundle);
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("SaveInstance BgBroadcastFragment:");
        sb2.append(hashCode());
        sb2.append(",onCreate");
        ALogger.i("BgBroadcastFragment", StringBuilderCache.release(sb2));
        LiveMode liveMode2 = LiveMode.SCREEN_RECORD;
        CoreLinkTrace.LJIIIIZZ(liveMode2, "game_broadcast_core_trace_bg_broadcast_fragment_create");
        ExternalFunctionInjectorService.setIsBroadcast(true);
        BroadcastService.Companion.getClass();
        C1454900nr3 c1454900nr3 = (C1454900nr3) BroadcastService.diComponent;
        c1454900nr3.getClass();
        C1454900nr3 c1454900nr32 = c1454900nr3.LIZ;
        this.o = c1454900nr32.LIZIZ.get();
        this.p = c1454900nr32.LJ.get();
        this.o.init();
        if (bundle != null) {
            this.p.LJ();
            bundle.remove("android:support:fragments");
            Bundle bundle2 = bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key");
            if (bundle2 != null) {
                bundle2.remove("android:support:fragments");
            }
        }
        super.onCreate(bundle);
        ILiveRoomService iLiveRoomService = (ILiveRoomService) ServiceManager.getService(IRoomService.class);
        if (iLiveRoomService != null) {
            currentRoom = iLiveRoomService.getCurrentRoom();
        } else {
            currentRoom = null;
        }
        this.N = currentRoom;
        if (Room.isValid(currentRoom) && this.N.isPullUrlValid()) {
            if (this.N.isScreenshot) {
                liveMode = liveMode2;
            } else {
                liveMode = LiveMode.THIRD_PARTY;
            }
            this.f3350Y = liveMode;
            if (NewBroadcastSharedConfig.LIZ()) {
                ScopeManager scopeManager = ScopeManager.LIZ;
                BroadcastOnlyGlobalScope.Companion companion = BroadcastOnlyGlobalScope.Companion;
                scopeManager.getClass();
                InterfaceC1450970nki interfaceC1450970nki = (InterfaceC1450970nki) ScopeManager.LJFF(companion, InterfaceC1450970nki.class);
                if (interfaceC1450970nki != null) {
                    interfaceC1450970nki.LIZ(this.f3350Y, "create_stream_fragment");
                }
            } else {
                LiveBroadcastBaseMonitor.LIZIZ(this.f3350Y, "create_stream_fragment", false);
            }
            DataCenter dataCenterCreate = DataCenter.create(ViewModelProviders.of(this), this);
            this.f3348O = dataCenterCreate;
            dataCenterCreate.observeForever("text_msg_widget_ready", this);
            dataCenterCreate.observeForever("data_current_room_ticket_count", this);
            dataCenterCreate.observeForever("data_broadcast_pause_state", this);
            if (C1437850nPY.LIZ.getValue().LIZ()) {
                this.f3348O.observe("key_live_broadcast_hot_restart_state", this);
            }
            this.f3348O.observe("cmd_show_illegal_dialog", this);
            this.f3348O.observe("cmd_multi_state_change", this);
            getDataContext().Ko1(this.N, this.f3348O);
            FragmentActivity activity = getActivity();
            if (activity != null) {
                ((HashSet) C0B4A.LIZ).add(activity.getClass());
            }
            this.l = this.p.LJIIIZ(this.f3348O);
            ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(LiveEvent.class).compose(RxUtil.LIZJ(this)).as(C1634230sWI.LIZLLL(this))).LIZ(new AConsumerS117S0100000_30(this, 68));
            ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(C1450940nkf.class).compose(RxUtil.LIZJ(this)).as(C1634230sWI.LIZLLL(this))).LIZ(new AConsumerS117S0100000_30(this, 69));
            ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(C964520b67.class).compose(RxUtil.LIZJ(this)).as(C1634230sWI.LIZLLL(this))).LIZ(new AConsumerS117S0100000_30(this, 70));
            C1458730nxE.LJI(Long.valueOf(this.N.getId()));
            ((InterfaceC1647906Qo) ((IUserService) ServiceManager.getService(IUserService.class)).user().currentUserStateChange().LJJI().LJIILJJIL(new Predicate() { // from class: X.0oeL
                @Override // io.reactivex.functions.Predicate
                public final boolean test(Object obj) {
                    int i = C1450730nkK.x1;
                    if (((C1485580oeX) obj).LIZ == IBaseUser.Status.Logout) {
                        return true;
                    }
                    return false;
                }
            }).LIZ(C1634230sWI.LIZLLL(this))).LIZ(new AConsumerS117S0100000_30(this, 71));
            this.Z = (C1451610nlk) ViewModelProviders.of(this).get(C1451610nlk.class);
            ((BroadcastDialogManager) ServiceManager.getService(IBroadcastDialogManager.class)).setBroadcastDialgoDispatcher(this.Z);
            this.n.bind(getContext(), v1);
            this.n.addChangeListener(this.H, v1);
            this.f3351m = ((IPushStreamService) ServiceManager.getService(IPushStreamService.class)).getStreamReporter(this.N, new InterfaceC1448240ngJ() { // from class: X.0nkQ
                @Override // X.InterfaceC1448240ngJ
                public final void pJ(int i, boolean z2, int i2, Throwable th) {
                    int i3 = C1450730nkK.x1;
                    if (z2) {
                        LiveMode liveMode3 = LiveMode.SCREEN_RECORD;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("code:");
                        sb3.append(i2);
                        CoreLinkTrace.LJIIJ("game_broadcast_core_trace_close_room_state", StringBuilderCache.release(sb3), liveMode3);
                    }
                    ALogger.e("BgBroadcastFragment", th);
                }
            });
            C1627510sLS c1627510sLSLJFF = C183P.LJFF(RoomContext.class);
            if (c1627510sLSLJFF instanceof RoomContext) {
                this.u = ((RoomContext) c1627510sLSLJFF).so1().onValueChanged().subscribe(new AConsumerS117S0100000_30(this, 25));
            }
            this.v = new GameLiveErrorInterceptor(this, this.f3348O);
            PluginProperty<Long> pluginProperty = LivePluginProperties.LIVE_LAST_START_LIVE_TIMESTAMP;
            Long lValueOf = Long.valueOf(System.currentTimeMillis());
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, lValueOf);
            if (C944830aaM.LIZ.getValue().booleanValue()) {
                Room room = this.N;
                if (room != null) {
                    id = room.getId();
                } else {
                    id = 0;
                }
                PluginProperty<Long> pluginProperty2 = LivePluginProperties.LIVE_LAST_START_LIVE_ROOM_ID;
                Long lValueOf2 = Long.valueOf(id);
                pluginProperty2.getClass();
                C289910BHu.LJ(pluginProperty2, lValueOf2);
                PluginProperty<Integer> pluginProperty3 = LivePluginProperties.LIVE_LAST_START_LIVE_PROCESS_ID;
                Integer numValueOf = Integer.valueOf(Process.myPid());
                pluginProperty3.getClass();
                C289910BHu.LJ(pluginProperty3, numValueOf);
                ComponentCallbacks2C1450350nji componentCallbacks2C1450350nji = ComponentCallbacks2C1450350nji.a;
                ComponentCallbacks2C1450350nji.b = this.N.getLiveRoomMode();
                C1448120ng7.LIZJ();
                Keva keva = BroadcastKevaHelper.LIZ;
                BroadcastKevaHelper.LIZJ("trim_level_key", String.valueOf(1));
                C442650HHg.LIZ().registerComponentCallbacks(componentCallbacks2C1450350nji);
            }
            LiveMode liveMode3 = this.f3350Y;
            if (liveMode3 != null) {
                liveMode2 = liveMode3;
            }
            C1448120ng7.LJIIIZ(true, liveMode2);
            ActivityLifeObserver.getInstance().register(C1450960nkh.LIZ);
            return;
        }
        if (getActivity() != null) {
            CoreLinkTrace.LJIIIZ(liveMode2, "game_broadcast_core_trace_bg_broadcast_fragment_error", -1, "room is invalid");
            getActivity().finish();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) throws SecurityException {
        boolean z;
        boolean z2;
        String secUid;
        ShortTermIndicatorConfig shortTermIndicatorConfig;
        Serializable serializable;
        AnnouncementInfo announcementInfo;
        Serializable serializable2;
        Parcelable parcelable;
        Serializable serializable3;
        Parcelable parcelable2;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            ((HashSet) C0B4A.LIZ).add(activity.getClass());
        }
        super.onActivityCreated(bundle);
        if (EV().booleanValue()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SaveInstance BgBroadcastFragment:");
            sb.append(hashCode());
            sb.append(",onActivityCreated isSaveInstanceOptimize");
            ALogger.i("BgBroadcastFragment", StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("SaveInstance BgBroadcastFragment:");
        sb2.append(hashCode());
        sb2.append(",onActivityCreated ");
        ALogger.i("BgBroadcastFragment", StringBuilderCache.release(sb2));
        getActivity().getWindow().setSoftInputMode(50);
        if (Room.isValid(this.N) && this.N.isPullUrlValid() && TTLiveService.getLiveService() != null) {
            PreviewDataTransferHolder previewDataTransferHolder = C1446050ncm.LIZ;
            if (previewDataTransferHolder != null) {
                PreviewSourceParam previewSourceParam = previewDataTransferHolder.getPreviewSourceParam();
                if (previewSourceParam != null) {
                    getDataContext().ro1().LIZLLL(previewSourceParam);
                }
                getDataContext().al1().setValue(previewDataTransferHolder.getPaidLiveCreateRights());
                RoomContext dataContext = getDataContext();
                C951570alE c951570alE = dataContext.t6;
                KProperty<?>[] kPropertyArr = MiddlewareRoomContext.z8;
                ((InterfaceC1162304Zu) c951570alE.LIZ(dataContext, kPropertyArr[195])).setValue(Boolean.valueOf(previewDataTransferHolder.getReplayRight()));
                RoomContext dataContext2 = getDataContext();
                ((InterfaceC1162304Zu) dataContext2.v6.LIZ(dataContext2, kPropertyArr[197])).setValue(Long.valueOf(previewDataTransferHolder.getOwnerIdOfSellTicket()));
            }
            AbstractC1450760nkN c1451990nmM = null;
            C1446050ncm.LIZ = null;
            if (getArguments() != null) {
                Bundle bundle2 = getArguments().getBundle(MiPushMessage.KEY_EXTRA);
                if (bundle2 == null) {
                    serializable = null;
                } else {
                    serializable = bundle2.getSerializable("data_live_scheduled_info");
                }
                this.f3348O.lambda$put$1("data_live_scheduled_info", serializable);
                if (bundle2 == null) {
                    announcementInfo = null;
                } else {
                    announcementInfo = (AnnouncementInfo) bundle2.getSerializable("data_live_announcement_info");
                }
                ((IAnnouncementService) ServiceManager.getService(IAnnouncementService.class)).setAnnouncementInfo(getContext(), announcementInfo);
                if (bundle2 == null) {
                    serializable2 = null;
                } else {
                    serializable2 = bundle2.getSerializable("data_live_broadcast_preview_info");
                }
                this.f3348O.lambda$put$1("data_live_broadcast_preview_info", serializable2);
                if (bundle2 == null) {
                    parcelable = null;
                } else {
                    parcelable = bundle2.getParcelable("data_hash_tag_use_info");
                }
                this.f3348O.lambda$put$1("data_hash_tag_use_info", parcelable);
                if (bundle2 == null) {
                    serializable3 = null;
                } else {
                    serializable3 = bundle2.getSerializable("cmd_update_live_challenge");
                }
                this.f3348O.lambda$put$1("cmd_update_live_challenge", serializable3);
                if (bundle2 == null) {
                    parcelable2 = null;
                } else {
                    parcelable2 = bundle2.getParcelable("data_welfare_permission_info");
                }
                this.f3348O.lambda$put$1("data_welfare_permission_info", parcelable2);
            }
            FragmentManager supportFragmentManager = getActivity().getSupportFragmentManager();
            Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag(C04QX.LLILZ);
            if (fragmentFindFragmentByTag != null) {
                try {
                    FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
                    fragmentTransactionBeginTransaction.remove(fragmentFindFragmentByTag);
                    fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.bro.bg.bgb", "oaccr", "java/lang/Exception", ProfileManager.VERSION);
                    LiveTraceLogger liveTraceLoggerInst = LiveTraceLogger.inst();
                    StackTraceElement[] stackTrace = e.getStackTrace();
                    liveTraceLoggerInst.getClass();
                    AbstractC212611182c.LJIILJJIL(stackTrace, 6);
                }
            }
            C1461640o1v c1461640o1vLJI = this.p.LJI(this.N.getId(), getContext(), this.o);
            this.U = c1461640o1vLJI;
            c1461640o1vLJI.attachView(this);
            this.V = new C07M4(getContext(), this.U);
            if (C631520Oj5.LIZ.getValue().booleanValue() && !CV() && !LivePluginProperties.LJJIJLIJ.LIZ().booleanValue()) {
                ALogger.i("BgBroadcastFragment", "ignore setProjectionIntent");
            } else {
                NV((Intent) getActivity().getIntent().getParcelableExtra("hotsoon.intent.extra.PROJECTION_INTENT"));
                PluginProperty<Boolean> pluginProperty = LivePluginProperties.LJJIJLIJ;
                Boolean bool = Boolean.FALSE;
                pluginProperty.getClass();
                C289910BHu.LJ(pluginProperty, bool);
            }
            Intent intent = this.f3349X;
            if (intent != null) {
                z = true;
            } else {
                z = false;
            }
            C1448770nhA.LJIILIIL = z;
            if (intent != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            C1448580ngr.LJIILJJIL = z2;
            this.k = getActivity().getIntent().getLongExtra("intent.extra.EXTRA_OBS_AUDIT_STATUS", 1L);
            LiveMode streamType = this.N.getStreamType();
            LiveMode liveMode = LiveMode.SCREEN_RECORD;
            if (streamType == liveMode) {
                c1451990nmM = new C1452010nmO(this.N, this);
            } else if (streamType == LiveMode.THIRD_PARTY) {
                if (this.k == 1) {
                    c1451990nmM = new C1451990nmM(this.N, this);
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("OBS 审核中，状态为：");
                    sb3.append(this.k);
                    ALogger.e("BgBroadcastFragment", StringBuilderCache.release(sb3));
                }
            } else if (streamType == LiveMode.MEDIA) {
                c1451990nmM = new C1451990nmM(this.N, this);
            }
            this.W = c1451990nmM;
            if (c1451990nmM == null) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("房间进入失败，类型不匹配:");
                sb4.append(this.N.getStreamType().name());
                ALogger.e("BgBroadcastFragment", StringBuilderCache.release(sb4));
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("stream type:");
                sb5.append(this.N.getStreamType().name());
                CoreLinkTrace.LJIIIZ(liveMode, "game_broadcast_core_trace_bg_broadcast_fragment_error", -1, StringBuilderCache.release(sb5));
                Pp();
                return;
            }
            if (c1451990nmM instanceof C1452010nmO) {
                C1452010nmO c1452010nmO = (C1452010nmO) c1451990nmM;
                GameLiveErrorInterceptor gameLiveErrorInterceptor = this.v;
                c1452010nmO.C = gameLiveErrorInterceptor;
                gameLiveErrorInterceptor.getClass();
                gameLiveErrorInterceptor.l = c1452010nmO;
            }
            this.W.LJ();
            if (!LivePluginProperties.LIVE_GAME_QUIT_CLICKED.LIZ().booleanValue()) {
                if (Build.VERSION.SDK_INT >= 26) {
                    getActivity().startForegroundService(wV(getContext()));
                } else {
                    getActivity().startService(wV(getContext()));
                }
                this.d = true;
            } else {
                ALogger.d("BgBroadcastFragment", "room close LIVE_GAME_QUIT_CLICKED is true");
                OV(false);
            }
            IGiftServiceExternal iGiftServiceExternal = (IGiftServiceExternal) ServiceManager.getService(IGiftServiceExternal.class);
            C1450720nkJ c1450720nkJ = this.f3347J;
            long id = this.N.getId();
            Room room = this.N;
            if (room != null && room.getOwner() != null) {
                secUid = this.N.getOwner().getSecUid();
            } else {
                secUid = "";
            }
            iGiftServiceExternal.syncGiftList(c1450720nkJ, id, 2, true, secUid);
            Room room2 = this.N;
            if (room2 != null && (shortTermIndicatorConfig = room2.getShortTermIndicatorConfig()) != null) {
                getDataContext().Om1().LIZ(new AObjectS321S0100000_30(shortTermIndicatorConfig, 1));
            }
            if (this.N.isScreenshot) {
                int i = Build.VERSION.SDK_INT;
                InterfaceC1447900nfl interfaceC1447900nfl = this.o;
                if (interfaceC1447900nfl != null) {
                    interfaceC1447900nfl.init();
                }
                if (this.f3349X == null && !C1448770nhA.LJIJ) {
                    C1448770nhA.LIZJ = SystemClock.uptimeMillis();
                    C1448580ngr.LIZLLL = SystemClock.uptimeMillis();
                    CoreLinkTrace.LJIIIIZZ(liveMode, "game_broadcast_core_trace_show_permission");
                    C1445880ncV.LIZLLL = SystemClock.elapsedRealtime() - C1445880ncV.LJFF;
                    C1445880ncV.LJFF = 0L;
                    HashMap map = new HashMap();
                    map.put("action_name", "system_alert_show");
                    map.put("is_resume_live", String.valueOf(C1445880ncV.LIZIZ));
                    map.put("first_part_duration", String.valueOf(C1445880ncV.LIZLLL));
                    map.put("time_stamp", String.valueOf(SystemClock.elapsedRealtime()));
                    C2359291HGy.LIZLLL().sendLog("livesdk_anchor_screenshot_events", map, new Object[0]);
                    MediaProjectionManager mediaProjectionManager = (MediaProjectionManager) getActivity().getSystemService("media_projection");
                    if (i >= 34) {
                        Intent intentLIZ = C1962907fk.LIZ(mediaProjectionManager);
                        if (C1446300ndB.LIZ.getValue().booleanValue()) {
                            intentLIZ.putExtra("need_mediaprojection", false);
                        }
                        startActivityForResult(intentLIZ, 1000);
                    } else {
                        Intent intentLIZ2 = C1962907fk.LIZ(mediaProjectionManager);
                        if (C1446300ndB.LIZ.getValue().booleanValue()) {
                            intentLIZ2.putExtra("need_mediaprojection", false);
                        }
                        startActivityForResult(intentLIZ2, 1000);
                    }
                } else if (CV()) {
                    ToastUtil.centerToast("重启成功");
                    GV("true");
                }
            }
            HashMap map2 = new HashMap();
            Room room3 = this.N;
            if (room3 != null) {
                map2.put("live_type", C0C7G.LIZ(room3.getStreamType()));
            }
            map2.put("live_page_road", String.valueOf(System.currentTimeMillis()));
            C2359291HGy.LIZLLL().sendLog("livesdk_performance_anchor_create_room_duration", map2, new Object[0]);
            return;
        }
        if (getActivity() != null) {
            CoreLinkTrace.LJIIIZ(LiveMode.SCREEN_RECORD, "game_broadcast_core_trace_bg_broadcast_fragment_error", -1, "room is invalid");
            getActivity().finish();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x03fc  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0246  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onEvent(com.bytedance.android.livesdk.chatroom.event.LiveEvent r19) throws android.content.res.Resources.NotFoundException, java.lang.SecurityException {
        /*
            Method dump skipped, instructions count: 1069
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1450730nkK.onEvent(com.bytedance.android.livesdk.chatroom.event.LiveEvent):void");
    }

    @Override // X.InterfaceC1461670o1y
    public final void Yp(CharSequence charSequence, String str) {
        C07M4 c07m4 = this.V;
        if (c07m4 != null) {
            c07m4.LIZ(str, charSequence, isActive());
        }
    }

    @Override // X.InterfaceC1461670o1y
    public final void bE(String str, boolean z) {
        if (!isViewValid()) {
            return;
        }
        xV();
        this.S.updateCenterButton(z, str);
    }

    @Override // X.InterfaceC1453740npB, X.InterfaceC1453980npZ
    public final void v4(FrameLayout frameLayout, FragmentManager fragmentManager) {
        AbstractC1450760nkN abstractC1450760nkN;
        if (isViewValid() && (abstractC1450760nkN = this.W) != null) {
            abstractC1450760nkN.LJIIIIZZ();
        }
    }

    public final void JV(final Intent intent, final String str) throws JSONException, SecurityException {
        if (C1449240nhv.LIZ && C1449240nhv.LIZIZ.longValue() > 0) {
            this.w = Observable.timer(C1449240nhv.LIZIZ.longValue(), TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS281S0200000_30(this, intent, 1));
            return;
        }
        final long jLongValue = new SSettingKey<Long>() { // from class: X.04UD
        }.getValue().longValue();
        if (jLongValue < 0) {
            IV(intent);
            return;
        }
        if (jLongValue == 0) {
            FV(jLongValue, str, false);
            IV(intent);
        } else if (!FV(jLongValue, str, false)) {
            this.w = Observable.timer(jLongValue, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: X.0nkc
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) throws JSONException, SecurityException {
                    C1450730nkK c1450730nkK = this.a;
                    String str2 = str;
                    long j = jLongValue;
                    Intent intent2 = intent;
                    int i = C1450730nkK.x1;
                    c1450730nkK.FV(j, str2, true);
                    c1450730nkK.IV(intent2);
                }
            });
        } else {
            IV(intent);
        }
    }

    @Override // X.InterfaceC1461670o1y
    public final void f8(String str, String str2) {
        C1456850nuC c1456850nuC = new C1456850nuC(getContext(), 1);
        c1456850nuC.LIZ.LIZJ = R.layout.__res_0x7f0d3a8f;
        c1456850nuC.LJII(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086aa4));
        C1456860nuD c1456860nuD = c1456850nuC.LIZ;
        c1456860nuD.LJFF = str;
        c1456860nuD.LJI = str2;
        c1456860nuD.LJIJI = false;
        c1456860nuD.LJIJJ = false;
        c1456850nuC.LJIIIIZZ(C1621630sBy.LJJIII(R.string.__res_0x7f11b8ef), new ACListenerS554S0100000_30(this, 10));
        c1456850nuC.LIZ.LJIIZILJ = new ADListenerS714S0100000_30(this, 0);
        this.R = c1456850nuC.LIZ();
        this.Z.Yk1(1, this, new AObjectS143S0100000_3(this, 1));
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws JSONException {
        String idStr;
        long j;
        String idStr2;
        long j2;
        super.onViewCreated(view, bundle);
        if (EV().booleanValue()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SaveInstance BgBroadcastFragment:");
            sb.append(hashCode());
            sb.append(" onViewCreated ,isSaveInstanceOptimize ");
            ALogger.i("BgBroadcastFragment", StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("SaveInstance BgBroadcastFragment:");
        sb2.append(hashCode());
        sb2.append(" onViewCreated  ");
        ALogger.i("BgBroadcastFragment", StringBuilderCache.release(sb2));
        if (Room.isValid(this.N) && this.N.isPullUrlValid()) {
            ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(Room.class);
            if (filter instanceof C921690Zz2) {
                filter.setData(this.N);
            }
            this.N.getStreamUrlExtraSafely();
            this.z = (SurfaceView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.zkf);
            HSImageView hSImageView = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.ao2);
            float screenWidth = UIUtils.getScreenWidth(getContext()) / UIUtils.getScreenHeight(getContext());
            ImageLoader.LJIIIZ(hSImageView, this.N.getOwner().getAvatarThumb(), new LiveBlurProcessor(5, screenWidth, null));
            HSImageView hSImageView2 = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.video_background);
            ImageModel imageModel = this.N.background;
            if (imageModel != null) {
                ImageLoader.LJFF(hSImageView2, imageModel);
            } else {
                hSImageView2.setForeground(new ColorDrawable(C1621630sBy.LJ(R.color.__res_0x7f061fd5)));
                ImageLoader.LJIIIZ(hSImageView2, this.N.getOwner().getAvatarThumb(), new LiveBlurProcessor(5, screenWidth, null));
            }
            Room room = this.N;
            if (room != null && (idStr2 = room.getIdStr()) != null) {
                JSONObject jSONObject = new JSONObject();
                BaseMonitor.LJIILJJIL(jSONObject, "room_id", idStr2);
                BaseMonitor.LJIILIIL(jSONObject, "continue_room", C1448770nhA.LJIILJJIL);
                BaseMonitor.LJIILIIL(jSONObject, "broadcast_times", C1448770nhA.LJIILL);
                long jUptimeMillis = SystemClock.uptimeMillis();
                C1448770nhA.LJI = jUptimeMillis;
                if (C1448770nhA.LJIILJJIL == 0) {
                    j2 = C1448770nhA.LIZLLL - C1448770nhA.LIZJ;
                    jUptimeMillis -= C1448770nhA.LIZIZ;
                } else {
                    j2 = C1448770nhA.LIZIZ;
                }
                C936910aNa.LJIIJ("ttlive_anchor_screenshot_track", 1000, jUptimeMillis - j2, jSONObject);
            }
            Room room2 = this.N;
            if (room2 != null && (idStr = room2.getIdStr()) != null) {
                JSONObject jSONObject2 = new JSONObject();
                BaseMonitor.LJIILJJIL(jSONObject2, "room_id", idStr);
                BaseMonitor.LJIILIIL(jSONObject2, "continue_room", C1448580ngr.LJIILL);
                BaseMonitor.LJIILIIL(jSONObject2, "broadcast_times", C1448580ngr.LJIILLIIL);
                long jUptimeMillis2 = SystemClock.uptimeMillis();
                C1448580ngr.LJII = jUptimeMillis2;
                if (C1448580ngr.LJIILL == 0) {
                    j = C1448580ngr.LJ - C1448580ngr.LIZLLL;
                    jUptimeMillis2 -= C1448580ngr.LIZJ;
                } else {
                    j = C1448580ngr.LIZJ;
                }
                LiveTracingMonitor.LJIIIIZZ("ttlive_anchor_gamelive_track", C1448580ngr.LIZ, 1000, jUptimeMillis2 - j, jSONObject2);
            }
            if (LiveFlavorUtils.isDouyin) {
                InterfaceC1447920nfn interfaceC1447920nfn = this.p;
                this.N.getId();
                interfaceC1447920nfn.LJFF();
            }
            ((IInteractGameService) ServiceManager.getService(IInteractGameService.class)).initGameContext(this, true);
            this.P0 = ((RoomRetrofitApi) LiveClient.get().getService(RoomRetrofitApi.class)).fetchAudioChatSwitch(this.N.getId()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS140S0100000_53(this, 10), new AConsumerS91S0100000_3(this, 2));
            ((IPerformanceManager) ServiceManager.getService(IPerformanceManager.class)).onModuleStart("stream", null);
            this.b1 = ((RoomRetrofitApi) LiveClient.get().getService(RoomRetrofitApi.class)).getAudienceGiftAuthInfo(this.N.getId(), this.N.getOwnerUserIdString()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS174S0000000_3(1), new AConsumerS174S0000000_3(0));
            return;
        }
        if (getActivity() != null) {
            getActivity().finish();
        }
    }

    @Override // X.InterfaceC1461670o1y
    public final void tP(CharSequence charSequence, CharSequence charSequence2, boolean z) {
        C0QK2 c0qk2;
        if (isViewValid() && (c0qk2 = this.Q) != null) {
            c0qk2.updateSmallIllegalDialog(z, charSequence, charSequence2);
        }
    }

    @Override // X.InterfaceC1461670o1y
    public final void C6(String str, CharSequence charSequence, boolean z) {
        if (!isViewValid()) {
            return;
        }
        xV();
        this.S.updateIllegalDialogTip(z, charSequence, new ACListenerS30S1100000_3(this, str, 0));
    }

    @Override // X.InterfaceC1461670o1y
    public final void SI(int i, String str, boolean z) {
        C1457430nv8 c1457430nv8;
        AbstractC1450760nkN abstractC1450760nkN = this.W;
        if (abstractC1450760nkN != null && (abstractC1450760nkN instanceof C1452010nmO)) {
            LiveGameMsgFloatWindow liveGameMsgFloatWindow = ((C1452010nmO) abstractC1450760nkN).D;
            if (liveGameMsgFloatWindow != null && (c1457430nv8 = liveGameMsgFloatWindow.i) != null) {
                c1457430nv8.LJI(i, str, z);
            }
            if (i == 2 || i == 3 || i == 4) {
                if (z && str != null && !str.isEmpty()) {
                    C1452940nnt.LIZJ(new C1456530ntg(MessageSource.LIVE_ILLEGAL, str, 0, new AObjectS38S0000000_30(3)));
                } else {
                    C1452940nnt.LIZIZ(MessageSource.LIVE_ILLEGAL);
                }
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        LiveMode liveMode = this.f3350Y;
        C1445560nbz c1445560nbz = C1445580nc1.LIZ;
        if (liveMode == LiveMode.SCREEN_RECORD && C1445580nc1.LIZ.LIZLLL()) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d37a0, viewGroup, false);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d379f, viewGroup, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean FV(long r14, java.lang.String r16, boolean r17) throws org.json.JSONException, java.lang.SecurityException {
        /*
            r13 = this;
            java.lang.Class<com.bytedance.android.livehostapi.foundation.IHostApp> r0 = com.bytedance.android.livehostapi.foundation.IHostApp.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.livehostapi.foundation.IHostApp r0 = (com.bytedance.android.livehostapi.foundation.IHostApp) r0
            java.lang.String r3 = r0.getBgBroadcastServiceName()
            android.content.Context r2 = r13.getContext()
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            r1 = 0
            if (r0 != 0) goto Ld8
            if (r2 == 0) goto Ld8
            java.lang.String r0 = "activity"
            java.lang.Object r9 = r2.getSystemService(r0)
            android.app.ActivityManager r9 = (android.app.ActivityManager) r9
            if (r9 != 0) goto L24
            return r1
        L24:
            r5 = 101302(0x18bb6, float:1.41954E-40)
            boolean r2 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r5, r9)
            r0 = 1
            r4 = 50
            if (r2 != 0) goto L8d
            java.lang.Object[] r10 = new java.lang.Object[r0]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            r10[r1] = r0
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r5, r9, r10)
            if (r0 != 0) goto L8d
            com.bytedance.helios.statichook.api.HeliosApiHook r5 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r5.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r12 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(I)Ljava/util/List;"
            r12.<init>(r1, r0)
            r0 = 1154489953(0x44d01e61, float:1664.9493)
            r12.setHashTokenValue(r0)
            r12.psm = r1
            r6 = 101302(0x18bb6, float:1.41954E-40)
            java.lang.String r7 = "android/app/ActivityManager"
            java.lang.String r8 = "getRunningServices"
            java.lang.String r11 = "java.util.List"
            com.bytedance.helios.statichook.api.Result r2 = r5.preInvoke(r6, r7, r8, r9, r10, r11, r12)
            boolean r0 = r2.isIntercept()
            if (r0 == 0) goto L8d
            java.lang.Object r0 = r2.getReturnValue()
            java.util.List r0 = (java.util.List) r0
        L6b:
            java.util.Iterator r6 = r0.iterator()
            r5 = 0
            r4 = 0
        L71:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L92
            java.lang.Object r2 = r6.next()
            android.app.ActivityManager$RunningServiceInfo r2 = (android.app.ActivityManager.RunningServiceInfo) r2
            android.content.ComponentName r0 = r2.service
            java.lang.String r0 = r0.getClassName()
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L71
            boolean r4 = r2.foreground
            r5 = 1
            goto L71
        L8d:
            java.util.List r0 = r9.getRunningServices(r4)
            goto L6b
        L92:
            r6 = r17
            if (r5 == 0) goto L9a
            if (r4 == 0) goto L9a
            if (r6 == 0) goto Ld0
        L9a:
            java.lang.String r0 = "fromSource"
            r7 = r16
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            if (r6 == 0) goto Ld5
            if (r5 == 0) goto Ld2
            if (r4 == 0) goto Ld2
            r3 = 1010(0x3f2, float:1.415E-42)
        La9:
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>()
            java.lang.String r0 = "from_source"
            com.bytedance.android.live.core.monitor.BaseMonitor.LJIILJJIL(r2, r0, r7)
            java.lang.String r0 = "wait_time"
            com.bytedance.android.live.core.monitor.BaseMonitor.LJIILIIL(r2, r0, r14)
            java.lang.String r0 = "is_running"
            com.bytedance.android.live.core.monitor.BaseMonitor.LJIILLIIL(r2, r0, r5)
            java.lang.String r0 = "is_foreground"
            com.bytedance.android.live.core.monitor.BaseMonitor.LJIILLIIL(r2, r0, r4)
            java.lang.String r0 = "has_delay"
            com.bytedance.android.live.core.monitor.BaseMonitor.LJIILLIIL(r2, r0, r6)
            java.lang.String r0 = "ttlive_anchor_screenshot_track"
            X.C936910aNa.LJIIIIZZ(r0, r3, r2)
            if (r5 == 0) goto Ld8
            if (r4 == 0) goto Ld8
        Ld0:
            r1 = 1
            return r1
        Ld2:
            r3 = 1009(0x3f1, float:1.414E-42)
            goto La9
        Ld5:
            r3 = 1008(0x3f0, float:1.413E-42)
            goto La9
        Ld8:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1450730nkK.FV(long, java.lang.String, boolean):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01ac  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onActivityResult(int r12, int r13, final android.content.Intent r14) throws org.json.JSONException, java.lang.SecurityException {
        /*
            Method dump skipped, instructions count: 692
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1450730nkK.onActivityResult(int, int, android.content.Intent):void");
    }

    public final void HV(HashMap<String, String> map, Boolean bool, Boolean bool2, int i) throws SecurityException {
        AbstractBinderC1450780nkP abstractBinderC1450780nkP;
        AnchorVideoResolutionManager.LIZ.getClass();
        map.put("resolution", AnchorVideoResolutionManager.LIZLLL());
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        C274780Aj3 c274780Aj3 = new C274780Aj3();
        c274780Aj3.LIZ = "live_take";
        c274780Aj3.LJFF = "click";
        c274780Aj3.LIZIZ = "live_take_detail";
        iLiveLoggerLIZLLL.sendLog("anchor_close_live_confirm", map, c274780Aj3);
        if (!bool2.booleanValue()) {
            PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_GAME_QUIT_CLICKED;
            Boolean bool3 = Boolean.TRUE;
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, bool3);
            TV(1);
            if (this.G.booleanValue()) {
                InterfaceC1450130njM streamReporter = ((IPushStreamService) ServiceManager.getService(IPushStreamService.class)).getStreamReporter(this.N, new C1450800nkR());
                streamReporter.onStart();
                streamReporter.onStop(8);
            }
            OV(true);
        } else {
            if (i == 112) {
                this.f3348O.lambda$put$1("cmd_stop_live_broadcast", 112);
            }
            C0QK2 c0qk2 = this.Q;
            if (c0qk2 != null) {
                c0qk2.e2(null, null, null, null, null, i);
            }
            C0QK2 c0qk22 = this.Q;
            if (c0qk22 != null) {
                c0qk22.hideInteractionFragment();
            }
        }
        LiveFloatWindow liveFloatWindow = (LiveFloatWindow) LiveFloatWindowManager.get("control_view");
        if (liveFloatWindow != null && liveFloatWindow.isShowing()) {
            PluginProperty<Integer> pluginProperty2 = LivePluginProperties.LIVE_CTRL_WINDOW_X;
            Integer numValueOf = Integer.valueOf(liveFloatWindow.getFloatView().getX());
            pluginProperty2.getClass();
            C289910BHu.LJ(pluginProperty2, numValueOf);
            PluginProperty<Integer> pluginProperty3 = LivePluginProperties.LIVE_CTRL_WINDOW_Y;
            Integer numValueOf2 = Integer.valueOf(liveFloatWindow.getFloatView().getY());
            pluginProperty3.getClass();
            C289910BHu.LJ(pluginProperty3, numValueOf2);
        }
        C1450890nka.LIZ("confirm_close_room", null);
        KV();
        MV();
        if (bool.booleanValue() && (abstractBinderC1450780nkP = this.K) != null) {
            abstractBinderC1450780nkP.startBgActivity();
        }
    }

    @Override // X.InterfaceC1461670o1y
    public final void Bd(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, String str, long j, long j2, Map<String, String> map) {
        C07M4 c07m4 = this.V;
        if (c07m4 != null) {
            c07m4.LIZIZ(charSequence, charSequence2, charSequence3, charSequence4, str, map);
        }
    }
}
