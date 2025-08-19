package com.bytedance.android.live.platformplayer.layout;

import X.AbstractC1602990rhu;
import X.AbstractC212611182c;
import X.C03AN;
import X.C04LT;
import X.C04O6;
import X.C04RF;
import X.C04S9;
import X.C04YG;
import X.C06FP;
import X.C079R;
import X.C07NN;
import X.C07P7;
import X.C07PA;
import X.C07PH;
import X.C07U5;
import X.C0ABD;
import X.C0C7H;
import X.C0Q66;
import X.C0QBT;
import X.C0ZKL;
import X.C0ZKO;
import X.C0ZKR;
import X.C0ZKU;
import X.C0ZKW;
import X.C0ZKX;
import X.C0ZKY;
import X.C0ZL2;
import X.C0ZL3;
import X.C0ZL5;
import X.C0ZLC;
import X.C0ZLD;
import X.C0ZLJ;
import X.C0ZLM;
import X.C0ZLT;
import X.C0ZLU;
import X.C0ZLV;
import X.C0ZLW;
import X.C0ZLZ;
import X.C0ZM4;
import X.C0ZM7;
import X.C0ZMM;
import X.C0ZMN;
import X.C0ZMW;
import X.C0ZOV;
import X.C0ZP4;
import X.C0ZP7;
import X.C0ZP8;
import X.C0ZZ2;
import X.C0ZZQ;
import X.C1120104Jo;
import X.C1139804Rd;
import X.C1146204Tp;
import X.C1156104Xk;
import X.C1472405ip;
import X.C1486650ogG;
import X.C1503405np;
import X.C1606010rmm;
import X.C1619806Ft;
import X.C1621630sBy;
import X.C1634230sWI;
import X.C1756906nc;
import X.C183O;
import X.C1912007Ud;
import X.C1HOT;
import X.C21248617yr;
import X.C273090AgK;
import X.C274780Aj3;
import X.C286110B3e;
import X.C286290B3w;
import X.C289860BHp;
import X.C304610Bq4;
import X.C313670CBe;
import X.C631140OiT;
import X.C672110QHu;
import X.C776810USm;
import X.C855403Ft;
import X.C902120ZKl;
import X.C902140ZKn;
import X.C902180ZKr;
import X.C902200ZKt;
import X.C902230ZKw;
import X.C902250ZKy;
import X.C902290ZLc;
import X.C902400ZLn;
import X.C902410ZLo;
import X.C902420ZLp;
import X.C902770ZMy;
import X.C903150ZOk;
import X.C903220ZOr;
import X.C903270ZOw;
import X.C903530ZPw;
import X.C903750ZQs;
import X.C929640aBr;
import X.C936910aNa;
import X.CountDownTimerC913260ZlR;
import X.CountDownTimerC913270ZlS;
import X.CountDownTimerC913280ZlT;
import X.HandlerC1472305io;
import X.InterfaceC1128604Mv;
import X.InterfaceC1129404Nd;
import X.InterfaceC1162204Zt;
import X.InterfaceC1185304dc;
import X.InterfaceC1591810rPs;
import X.InterfaceC1616790s4A;
import X.InterfaceC1618680s7D;
import X.InterfaceC1702406ep;
import X.InterfaceC1784806s7;
import X.InterfaceC18559078o;
import X.InterfaceC1876707Go;
import X.InterfaceC1910407Tn;
import X.InterfaceC20897416jJ;
import X.InterfaceC21047317Hw;
import X.InterfaceC2294141EkD;
import X.InterfaceC2435609Zn;
import X.InterfaceC283580AxF;
import X.InterfaceC902090ZKi;
import X.InterfaceC902100ZKj;
import X.InterfaceC902130ZKm;
import X.InterfaceC902170ZKq;
import X.InterfaceC918970Zue;
import Y.AConsumerS109S0100000_22;
import Y.AObjectS126S0300000_22;
import Y.AObjectS142S0100000_2;
import Y.AObjectS143S0100000_3;
import Y.AObjectS146S0100000_6;
import Y.AObjectS160S0100000_22;
import Y.AObjectS281S0000000_2;
import Y.AObjectS502S0100000_22;
import Y.AObjectS67S0200000_6;
import Y.AObjectS78S0200000_22;
import Y.AUListenerS208S0200000_1;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.local.BuildConfig;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.commonui.LiveSettingKeys;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.LiveCompanyUtil;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.core.utils.ImageLoadListener;
import com.bytedance.android.live.core.utils.ImageLoadListenerAdapter;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.KotlinUtilsKt;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.ObservableCompat;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.utils.LiveSeiUtil;
import com.bytedance.android.live.matchroom.IPlayerPosition;
import com.bytedance.android.live.platformplayer.IPlayerWidgetContainerFragment;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.live.platformplayer.api.ILandSlideService;
import com.bytedance.android.live.platformplayer.api.ILivePlatformPlayer;
import com.bytedance.android.live.platformplayer.effect.VrEffectDownloader;
import com.bytedance.android.live.platformplayer.event.LiveBackgroundVideoQualityEvent;
import com.bytedance.android.live.platformplayer.event.LiveSwitchVideoQualityEvent;
import com.bytedance.android.live.platformplayer.layout.LayoutContextCollect;
import com.bytedance.android.live.platformplayer.layout.LivePlayerWidget;
import com.bytedance.android.live.platformplayer.service.ILivePlatformPlayerService;
import com.bytedance.android.live.platformplayer.subcamera.SubStreamState;
import com.bytedance.android.live.platformplayer.widget.IInteractPreloadManager;
import com.bytedance.android.live.platformplayer.widget.ILivePlayerWidget;
import com.bytedance.android.live.platformplayer.widget.SeiCallback;
import com.bytedance.android.live.player.api.IPlayerFeature;
import com.bytedance.android.live.player.api.LivePlayer;
import com.bytedance.android.live.revenue.core.scope.LivePlayScope;
import com.bytedance.android.live.strategy.api.IStrategyService;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.platform.IMiddlewareHostAction;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.LinkCrossRoomEvent;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.chatroom.multitask.LiveInnerIndependentManager;
import com.bytedance.android.livesdk.chatroom.room.LiveZygoteEventHub;
import com.bytedance.android.livesdk.chatroom.ui.CameraTransitionViewHolder;
import com.bytedance.android.livesdk.chatroom.ui.LiveResolutionChangeAnimHolder;
import com.bytedance.android.livesdk.chatroom.ui.VideoViewParams;
import com.bytedance.android.livesdk.chatroom.ui.background.BackgroundFrameBlur;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.chatroom.utils.VSMediaUIConfigHelper;
import com.bytedance.android.livesdk.chatroom.utils.VrUtils;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.utils.LiveBgPlayUtil;
import com.bytedance.android.livesdk.config.LIVE_BLUR_BG_OPT;
import com.bytedance.android.livesdk.config.LIVE_DETAIL_SURFACEVIEW;
import com.bytedance.android.livesdk.config.LIVE_PK_AUDIENCE_RESIZE_BY_STATE_CHANGE_ENABLE;
import com.bytedance.android.livesdk.config.LIVE_PLAYER_LAYOUT_OPT_V1;
import com.bytedance.android.livesdk.config.LIVE_PREVIEW_SMOOTH_USE_BITMAP;
import com.bytedance.android.livesdk.config.LIVE_VR_CAMERA_REPLACE;
import com.bytedance.android.livesdk.config.LIVE_WORMHOLE_CONFIG;
import com.bytedance.android.livesdk.config.LiveInitSettingKeys;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.log.filter.IMiddlewareRoomFilter;
import com.bytedance.android.livesdk.message.model.VrTransferMessage;
import com.bytedance.android.livesdk.model.LiveAudioBgConfig;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.player.layout.LivePlayerLayoutContextObserver;
import com.bytedance.android.livesdk.room.api.IRoomEngine;
import com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver;
import com.bytedance.android.livesdk.room.data.EndReason;
import com.bytedance.android.livesdk.room.data.RoomError;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdk.utils.landscape.LiveLandscapeSlideConfig;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneViewEntry;
import com.bytedance.android.livesdk.vscore_api.paidlive.PaidSceneState;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.TTLiveServiceMiddleware;
import com.bytedance.android.livesdkapi.depend.live.LiveRoomState;
import com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IStreamUrlExtra;
import com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomKt;
import com.bytedance.android.livesdkapi.depend.model.live.RoomOthersData;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.episode.CameraPaidInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IPaidLiveData;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.main.IMainVSCameraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.gamesticker.GameStickerScene;
import com.bytedance.android.livesdkapi.depend.model.live.pay.AsyncAuthData;
import com.bytedance.android.livesdkapi.depend.model.live.pay.PaidLiveData;
import com.bytedance.android.livesdkapi.depend.model.live.vr.VrInfo;
import com.bytedance.android.livesdkapi.depend.model.live.vr.VrSixdofTransferInfo;
import com.bytedance.android.livesdkapi.eventbus.ChangeCameraStreamEvent;
import com.bytedance.android.livesdkapi.model.ListenLiveStatus;
import com.bytedance.android.livesdkapi.model.PlayerInnerDrawerConfig;
import com.bytedance.android.livesdkapi.model.PlayerMainApplyConfig;
import com.bytedance.android.livesdkapi.model.PlayerMainRenderLayoutConfig;
import com.bytedance.android.livesdkapi.model.com.bytedance.android.livesdk.config.GameLivePlayerDisplayRatioConfig;
import com.bytedance.android.livesdkapi.paidlive.IPaidLiveTraceMonitor;
import com.bytedance.android.livesdkapi.room.handler.toolbar.NewToolbarButtonConstants;
import com.bytedance.android.livesdkapi.roomplayer.AbsLivePlayerView;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerExtraRenderController;
import com.bytedance.android.livesdkapi.roomplayer.IPaidLiveRefreshStreamListener;
import com.bytedance.android.livesdkapi.roomplayer.IPlayerLogger;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerScene;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.roomplayer.LiveRequest;
import com.bytedance.android.livesdkapi.roomplayer.VideoEffectInitConfigBuilder;
import com.bytedance.android.livesdkapi.service.IFloatWindowService;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.livesdkapi.service.IMiddlewareLiveService;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.livesdkapi.service.IUhdLoginService;
import com.bytedance.android.livesdkapi.service.IVrContextService;
import com.bytedance.android.livesdkapi.util.LiveBlurProcessorV2;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.android.livesdkapi.view.SurfaceRenderView;
import com.bytedance.android.livesdkapi.view.TextureRenderView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.facebook.cache.common.CacheKey;
import com.facebook.cache.common.SimpleCacheKey;
import com.facebook.common.references.CloseableReference;
import com.facebook.imagepipeline.bitmaps.PlatformBitmapFactory;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.request.Postprocessor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.miniapp_api.MicroConstants;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes16.dex */
public final class LivePlayerWidget extends LiveRecyclableWidget implements OnMessageListener, InterfaceC902170ZKq, Observer<KVData>, IRoomLifecycleObserver, ILivePlayerWidget {
    public final Lazy A;
    public final Lazy B;
    public final Lazy C;
    public boolean C1;
    public boolean C2;
    public IMessageManager C3;
    public ImageView D;
    public Bitmap E;
    public CameraTransitionViewHolder F;
    public final Lazy G;
    public boolean G2;
    public final AObjectS160S0100000_22 G3;
    public boolean H;
    public C0ZM4 H0;
    public boolean H1;
    public C1120104Jo H2;
    public final C1472405ip H3;
    public String I;

    /* renamed from: J, reason: collision with root package name */
    public final C902200ZKt f6031J;
    public final Lazy K;
    public long L;
    public C0ZOV L0;
    public final boolean L1;
    public ILivePlayerPosition M;
    public ValueAnimator N;

    /* renamed from: O, reason: collision with root package name */
    public IImageModel f6032O;
    public final Lazy P;
    public LivePlayScope P0;
    public boolean P1;
    public int P2;
    public final AObjectS160S0100000_22 P3;
    public boolean Q;
    public boolean R;
    public final Lazy S;
    public int T;
    public Pair<Integer, Integer> T1;
    public int T2;
    public final Lazy U;
    public final Lazy V;
    public final C0ZKR V0;
    public Pair<Integer, Integer> V1;
    public boolean V2;
    public final AObjectS160S0100000_22 V3;
    public final Lazy W;

    /* renamed from: X, reason: collision with root package name */
    public final C1912007Ud f6033X;

    /* renamed from: Y, reason: collision with root package name */
    public BackgroundFrameBlur f6034Y;
    public LiveResolutionChangeAnimHolder Z;
    public final C0ZKL a;
    public SeiCallback b;
    public final AObjectS502S0100000_22 b1;
    public boolean b2;
    public boolean b4;
    public IInteractPreloadManager c;
    public AbsLivePlayerView d;
    public HSImageView e;
    public View f;
    public ViewGroup g;
    public int g1;
    public final Lazy g2;
    public View h;
    public Function0<? extends IRoomEngine> i;
    public Function0<? extends IPlayerWidgetContainerFragment> j;
    public boolean k;
    public final Lazy k4;
    public String l;
    public final C902230ZKw l4;

    /* renamed from: m, reason: collision with root package name */
    public boolean f6035m;
    public final C0ZKO m4;
    public C0ZLZ n;
    public IPlayerPosition n4;
    public final Boolean o;
    public final HandlerC1472305io o3;
    public final AObjectS142S0100000_2 o4;
    public InterfaceC1128604Mv p;
    public boolean p1;
    public final Lazy p2;
    public final AObjectS142S0100000_2 p4;
    public final Boolean q;
    public final C0ZKY r;
    public final C0ZLW s;

    /* renamed from: t, reason: collision with root package name */
    public C0QBT f6036t;
    public final C902120ZKl u;
    public boolean u1;
    public final Lazy u2;
    public boolean v;
    public boolean v1;
    public boolean v2;
    public boolean w;
    public boolean x;
    public boolean x1;
    public boolean x2;
    public final String y;
    public boolean y1;
    public final Lazy y2;
    public Configuration z;

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final String businessTypeV2() {
        return "LivePlayerWidget";
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.android.logsdk.collect.data.IEnvData
    public final Map<String, Object> getEnvData() {
        return null;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.a212.a100";
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.android.logsdk.collect.data.ITrackData
    public final boolean isIgnored() {
        return false;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onOrientationChangeV2(int i) {
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomPrepareV2() {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.platformplayer.widget.ILivePlayerWidget
    public final boolean FI() {
        return this.H1;
    }

    public final C0ZKL Xh() {
        return this.a;
    }

    @Override // com.bytedance.android.live.platformplayer.widget.ILivePlayerWidget
    public final boolean getHasPkFinish() {
        return this.u1;
    }

    @Override // com.bytedance.android.live.platformplayer.widget.ILivePlayerWidget
    public final boolean getInKtvVideoMode() {
        return this.x1;
    }

    @Override // com.bytedance.android.live.platformplayer.widget.ILivePlayerWidget
    public final boolean getInPkMode() {
        return this.p1;
    }

    @Override // com.bytedance.android.live.platformplayer.widget.ILivePlayerWidget
    public final SeiCallback getInteractionFragment() {
        return this.b;
    }

    @Override // com.bytedance.android.live.platformplayer.widget.ILivePlayerWidget
    public final ILivePlayerPosition getPlayerPosition() {
        return this.H0;
    }

    @Override // com.bytedance.android.live.platformplayer.widget.ILivePlayerWidget
    public final IInteractPreloadManager getPreloadManager() {
        return this.c;
    }

    @Override // com.bytedance.android.live.platformplayer.widget.ILivePlayerWidget
    public final boolean isCustomizeAudioRoom() {
        return this.y1;
    }

    @Override // com.bytedance.android.live.platformplayer.widget.ILivePlayerWidget
    public final boolean isInteracting() {
        return this.H;
    }

    @Override // com.bytedance.android.live.platformplayer.widget.ILivePlayerWidget
    public final boolean isNestedOutside() {
        return this.k;
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x03eb  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x07b7  */
    /* JADX WARN: Removed duplicated region for block: B:423:0x0a04  */
    /* JADX WARN: Type inference failed for: r1v47, types: [X.0ZKV] */
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onLoad(java.lang.Object[] r23) {
        /*
            Method dump skipped, instructions count: 2662
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.platformplayer.layout.LivePlayerWidget.onLoad(java.lang.Object[]):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:191:0x0461, code lost:
    
        yi(r35, r11, r9, r10, r36);
     */
    /* JADX WARN: Code restructure failed: missing block: B:330:0x0783, code lost:
    
        if (r6.LJLI == false) goto L332;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00ee, code lost:
    
        yi(r35, new android.view.ViewGroup.MarginLayoutParams(-1, -1), r8, r9, r36);
     */
    /* JADX WARN: Removed duplicated region for block: B:254:0x05e4  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x0787  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x07a9  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x07ba  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x082e  */
    /* JADX WARN: Removed duplicated region for block: B:413:0x0933  */
    /* JADX WARN: Removed duplicated region for block: B:414:0x0935  */
    /* JADX WARN: Removed duplicated region for block: B:437:0x09a9  */
    /* JADX WARN: Removed duplicated region for block: B:450:0x0a01  */
    /* JADX WARN: Removed duplicated region for block: B:488:0x0ac2  */
    /* JADX WARN: Removed duplicated region for block: B:496:0x0adb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Vi(int r36, int r37, java.lang.String r38, java.lang.Integer r39) {
        /*
            Method dump skipped, instructions count: 2797
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.platformplayer.layout.LivePlayerWidget.Vi(int, int, java.lang.String, java.lang.Integer):void");
    }

    /* renamed from: com.bytedance.android.live.platformplayer.layout.LivePlayerWidget$onLoad$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Unit> {
        public AnonymousClass1(Object obj) {
            super(0, obj, LivePlayerWidget.class, "notifyVideoOrientationEventIfDiff", "notifyVideoOrientationEventIfDiff()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((LivePlayerWidget) this.receiver).Gi();
        }
    }

    public static int Uh() {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().heightPixels;
    }

    public final boolean Ch() {
        if (!this.a.LJIILL && !this.y1) {
            return false;
        }
        return true;
    }

    public final GameLivePlayerDisplayRatioConfig Nh() {
        return (GameLivePlayerDisplayRatioConfig) this.W.getValue();
    }

    public final boolean Oh() {
        ILivePlayerClient iLivePlayerClientSh = Sh();
        if (iLivePlayerClientSh == null || !iLivePlayerClientSh.enableEventHubLeakFix()) {
            return false;
        }
        return true;
    }

    public final C0ZKW Qh() {
        return (C0ZKW) this.p2.getValue();
    }

    public final C0ZKU Rh() {
        return (C0ZKU) this.g2.getValue();
    }

    public final PlayerInnerDrawerConfig Th() {
        return (PlayerInnerDrawerConfig) this.G.getValue();
    }

    @Override // com.bytedance.android.live.platformplayer.widget.ILivePlayerWidget
    public final void ed() {
        ((InterfaceC21047317Hw) C1486650ogG.LIZJ(InterfaceC20897416jJ.class)).markAddPkBackground(this.P0, false);
    }

    @Override // com.bytedance.android.live.platformplayer.widget.ILivePlayerWidget
    public final Function0<IPlayerWidgetContainerFragment> getGetFragment() {
        Function0 function0 = this.j;
        if (function0 != null) {
            return function0;
        }
        Intrinsics.throwUninitializedPropertyAccessException("getFragment");
        return null;
    }

    @Override // com.bytedance.android.live.platformplayer.widget.ILivePlayerWidget
    public final AbsLivePlayerView getPlayerView() {
        AbsLivePlayerView absLivePlayerView = this.d;
        if (absLivePlayerView != null) {
            return absLivePlayerView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("playerView");
        return null;
    }

    @Override // com.bytedance.android.live.platformplayer.widget.ILivePlayerWidget
    public final Function0<IRoomEngine> getRoomEngine() {
        Function0 function0 = this.i;
        if (function0 != null) {
            return function0;
        }
        Intrinsics.throwUninitializedPropertyAccessException("roomEngine");
        return null;
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomBackgroundV2() {
        ILivePlayerClient iLivePlayerClientSh = Sh();
        if (iLivePlayerClientSh != null) {
            iLivePlayerClientSh.onRoomBackgroundV2();
        }
    }

    @Override // com.bytedance.android.live.platformplayer.widget.ILivePlayerWidget
    public final void resetSizeAndPositionFromPkMode() {
        C0ZLW c0zlw = this.s;
        c0zlw.LJIIJJI = false;
        c0zlw.LJIIL = false;
        c0zlw.LJII();
    }

    public final boolean ti() {
        if (this.a.LJIILLIIL == LiveMode.THIRD_PARTY) {
            return true;
        }
        return false;
    }

    public static IUhdLoginService Kh() {
        Boolean value = new SSettingKey<Boolean>() { // from class: X.0Olu
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        if (value.booleanValue()) {
            return null;
        }
        return (IUhdLoginService) Wh(IUhdLoginService.class);
    }

    public final Room Xi() {
        Room roomLJJJ = this.a.LJJJ();
        if (roomLJJJ == null) {
            DataCenter dataCenter = this.dataCenter;
            if (dataCenter == null) {
                return null;
            }
            return (Room) dataCenter.get("data_room", (String) null);
        }
        return roomLJJJ;
    }

    public final C902420ZLp bi() {
        C902420ZLp vrEffectManagerVrEffectInfoCopy;
        ILivePlayerClient iLivePlayerClientSh = Sh();
        if (iLivePlayerClientSh == null || (vrEffectManagerVrEffectInfoCopy = iLivePlayerClientSh.getVrEffectManagerVrEffectInfoCopy()) == null) {
            return new C902420ZLp(0L, null, 0L, null, null, 2047);
        }
        return vrEffectManagerVrEffectInfoCopy;
    }

    @Override // com.bytedance.android.live.platformplayer.widget.ILivePlayerWidget
    public final void cancelNetworkToast() {
        C0ZKY c0zky = this.r;
        CountDownTimerC913260ZlR countDownTimerC913260ZlR = c0zky.LIZ;
        if (countDownTimerC913260ZlR != null) {
            countDownTimerC913260ZlR.cancel();
        }
        CountDownTimerC913270ZlS countDownTimerC913270ZlS = c0zky.LIZIZ;
        if (countDownTimerC913270ZlS != null) {
            countDownTimerC913270ZlS.cancel();
        }
        CountDownTimerC913280ZlT countDownTimerC913280ZlT = c0zky.LIZJ;
        if (countDownTimerC913280ZlT != null) {
            countDownTimerC913280ZlT.cancel();
        }
    }

    public final void ej() {
        C07NN.LIZJ(this.a.LJJJ()).kg(this.f6033X, this.a.LJJJ());
    }

    public final boolean ki() {
        Room roomXi = Xi();
        if (((roomXi != null && roomXi.isLiveTypeAudio()) || this.a.LJIILLIIL == LiveMode.AUDIO) && !Ch()) {
            return true;
        }
        return false;
    }

    public final boolean li() {
        if (FoldScreenUtils.LJFF() && FoldScreenUtils.LIZIZ(this.context, this.z) == 0) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.live.platformplayer.widget.ILivePlayerWidget
    public final void resetFirstSeiRecord() {
        if (!C04LT.LIZ.getValue().booleanValue()) {
            return;
        }
        this.f6035m = true;
    }

    public static boolean qi() {
        IFloatWindowService iFloatWindowService;
        IService iServiceWh = Wh(IFloatWindowService.class);
        Intrinsics.checkNotNull(iServiceWh);
        if (((IFloatWindowService) iServiceWh).isFloatWindowOpen(C1621630sBy.LJI()) || ((iFloatWindowService = (IFloatWindowService) ServiceManager.getService(IFloatWindowService.class)) != null && iFloatWindowService.isPipModeOpen())) {
            return true;
        }
        return false;
    }

    public final boolean Ci() {
        Room roomLJJJ;
        if (!this.a.LJJIJIIJIL().isEmpty()) {
            if (this.a.LJJIJLIJ() || ((roomLJJJ = this.a.LJJJ()) != null && roomLJJJ.isGameRoom() == 1)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void Eh() {
        boolean z;
        Pair<Integer, Integer> pairZh = Zh();
        int iIntValue = pairZh.getFirst().intValue();
        int iIntValue2 = pairZh.getSecond().intValue();
        if (iIntValue != 0 && iIntValue2 != 0 && C286110B3e.LIZ()) {
            C0ZKL c0zkl = this.a;
            if (iIntValue > iIntValue2) {
                z = true;
            } else {
                z = false;
            }
            c0zkl.LJIIJ = z;
            if (pi()) {
                gj();
            }
        }
    }

    public final void Gi() {
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter == null) {
            return;
        }
        C079R c079r = (C079R) dataCenter.get("cmd_video_orientation_changed");
        if (c079r != null) {
            boolean z = c079r.LIZ;
            C0ZKL c0zkl = this.a;
            if (z == c0zkl.LJIIJ && c079r.LIZIZ == c0zkl.LJJJJIZL) {
                return;
            }
        }
        C0ZKL c0zkl2 = this.a;
        dataCenter.lambda$put$1("cmd_video_orientation_changed", new C079R(c0zkl2.LJIIJ, c0zkl2.LJJJJIZL));
    }

    public final void Hi() {
        Observable<Pair<PaidSceneEnum, PaidSceneState>> observablePc;
        Observable<Pair<PaidSceneEnum, PaidSceneState>> observableObserveOn;
        InterfaceC918970Zue interfaceC918970Zue;
        C07PH c07phRg = C07NN.LIZLLL(this.dataCenter).Rg();
        if (c07phRg != null && (observablePc = c07phRg.Pc()) != null && (observableObserveOn = observablePc.observeOn(AndroidSchedulers.mainThread())) != null && (interfaceC918970Zue = (InterfaceC918970Zue) observableObserveOn.as(C1634230sWI.LJFF(this))) != null) {
            interfaceC918970Zue.LIZ(new AConsumerS109S0100000_22((Function1) new ALambdaS887S0100000_3(this, 96), 21));
        }
    }

    public final void Ii() {
        IMiddlewareLiveService liveService = TTLiveServiceMiddleware.getLiveService();
        if (liveService != null && liveService.shouldUseNewLivePlayerLayout()) {
            return;
        }
        Qh().LIZLLL(getPlayerView());
        getPlayerView().getRenderView().setScaleType(2);
        getPlayerView().getRenderView().setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
    }

    public final ILivePlayerClient Sh() {
        if (LivePlatformPlayerManager.getModularizationConfig().getEnableV1()) {
            return LivePlatformPlayerManager.curPlayer(this.a.LJJJI(), this.a.LJJLIIIIJ);
        }
        return getPlayerView().getClient();
    }

    public final void Yi() {
        ImageView imageView;
        if (this.a.LIZLLL()) {
            if (C04O6.LJFF()) {
                C04O6.LIZ++;
            }
            if (!this.a.LJJL && (imageView = this.D) != null) {
                TimonTransmit.android_view_View_post(imageView, new Runnable() { // from class: X.0ZKd
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.Ih();
                    }
                });
            }
        }
    }

    public final void dj() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.video_background)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
        }
        String str = this.y;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("set video background visible, roomId = ");
        sb.append(this.a.LJJJI());
        ALogger.d(str, StringBuilderCache.release(sb));
    }

    public final void fj() {
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtWb;
        CameraTransitionViewHolder cameraTransitionViewHolder = this.F;
        if (cameraTransitionViewHolder != null) {
            cameraTransitionViewHolder.LIZIZ();
        }
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        if (iRoomContextService != null && (roomDataContext = iRoomContextService.getRoomDataContext(null, 0L)) != null && (interfaceC1162204ZtWb = roomDataContext.wb()) != null) {
            interfaceC1162204ZtWb.setValue(Boolean.FALSE);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.android.logsdk.collect.data.ITrackData
    public final Map<String, Object> getPropertyParams() {
        C0ZKL c0zkl;
        Map<String, Object> propertyParams = super.getPropertyParams();
        if (propertyParams == null) {
            propertyParams = new HashMap<>();
        }
        if ((propertyParams instanceof HashMap) && (c0zkl = this.a) != null) {
            propertyParams.put("room_id", Long.valueOf(c0zkl.LJJJI()));
        }
        return propertyParams;
    }

    public final void ji() {
        DataCenter dataCenter = this.dataCenter;
        IMessageManager iMessageManager = null;
        if (dataCenter != null) {
            iMessageManager = (IMessageManager) dataCenter.get("data_message_manager", (String) null);
        }
        this.C3 = iMessageManager;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener("WebcastRoomBackgroundMessage", this);
        }
        IMessageManager iMessageManager2 = this.C3;
        if (iMessageManager2 != null) {
            iMessageManager2.addMessageListener("WebcastGameBackgroundImageMessage", this);
        }
        IMessageManager iMessageManager3 = this.C3;
        if (iMessageManager3 != null) {
            iMessageManager3.addMessageListener("WebcastVrTransferMessage", this);
        }
    }

    public final boolean oi() {
        C0ZP4 c0zp4;
        C903530ZPw c903530ZPwContext;
        ILivePlayerClient iLivePlayerClientSh = Sh();
        if (iLivePlayerClientSh != null && (c903530ZPwContext = iLivePlayerClientSh.context()) != null) {
            c0zp4 = c903530ZPwContext.LIZJ;
        } else {
            c0zp4 = null;
        }
        LivePlayerScene.LIZ.getClass();
        if (Intrinsics.areEqual(c0zp4, LivePlayerScene.LJIIZILJ)) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.live.platformplayer.widget.ILivePlayerWidget
    public final void showChangeResolutionAnim() {
        ViewGroup viewGroup;
        if (this.Z == null) {
            ViewGroup viewGroup2 = this.containerView;
            if (viewGroup2 != null) {
                viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.tk6);
            } else {
                viewGroup = null;
            }
            this.Z = new LiveResolutionChangeAnimHolder(viewGroup, this.dataCenter);
        }
        LiveResolutionChangeAnimHolder liveResolutionChangeAnimHolder = this.Z;
        if (liveResolutionChangeAnimHolder != null) {
            liveResolutionChangeAnimHolder.LIZIZ();
        }
    }

    public final boolean si() {
        C0ZP4 c0zp4;
        C903530ZPw c903530ZPwContext;
        LivePlayerView livePlayerView;
        C903750ZQs config;
        AbsLivePlayerView playerView = getPlayerView();
        C0ZP4 c0zp42 = null;
        if ((playerView instanceof LivePlayerView) && (livePlayerView = (LivePlayerView) playerView) != null && (config = livePlayerView.getConfig()) != null) {
            c0zp4 = config.LIZ;
        } else {
            c0zp4 = null;
        }
        ILivePlayerClient iLivePlayerClientSh = Sh();
        if (iLivePlayerClientSh != null && (c903530ZPwContext = iLivePlayerClientSh.context()) != null) {
            c0zp42 = c903530ZPwContext.LIZJ;
        }
        return Intrinsics.areEqual(c0zp4, c0zp42);
    }

    public final boolean ui() {
        ILivePlatformPlayer iLivePlatformPlayerCurRoomPlayer = LivePlatformPlayerManager.curRoomPlayer(this.a.LJJJI(), this.a.LJJLIIIIJ);
        LiveMode liveMode = this.a.LJIILLIIL;
        Boolean value = LIVE_PREVIEW_SMOOTH_USE_BITMAP.INSTANCE.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return iLivePlatformPlayerCurRoomPlayer.LJJLL(liveMode, value.booleanValue(), C04O6.LJFF(), C04O6.LIZ(), this.k);
    }

    public final void vi() {
        if (Th().getForceRemoveStaticFrame()) {
            if (Th().getForceRemoveStaticFrameV2()) {
                ImageView imageView = this.D;
                if (imageView != null) {
                    TimonTransmit.android_view_View_postDelayed(imageView, new Runnable() { // from class: X.0ZKb
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.Yi();
                        }
                    }, Th().getForceRemoveStaticFrameDelayTime());
                    return;
                }
                return;
            }
            ImageView imageView2 = this.D;
            if (imageView2 == null) {
                return;
            }
            TimonTransmit.android_view_View_postDelayed(imageView2, new Runnable() { // from class: X.04Qg
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.Ti();
                }
            }, Th().getForceRemoveStaticFrameDelayTime());
        }
    }

    public final void Fh() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        Drawable drawable = null;
        if (Ci()) {
            String str = this.y;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("configAfterSmooth set video background foreground gone, roomId = ");
            sb.append(this.a.LJJJI());
            ALogger.d(str, StringBuilderCache.release(sb));
            ViewGroup viewGroup = this.containerView;
            if (viewGroup != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.video_background)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setForeground(null);
                return;
            }
            return;
        }
        String str2 = this.y;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("configAfterSmooth set video background foreground visible, roomId = ");
        sb2.append(this.a.LJJJI());
        ALogger.d(str2, StringBuilderCache.release(sb2));
        ViewGroup viewGroup2 = this.containerView;
        if (viewGroup2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.video_background)) != null) {
            Context context = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getContext();
            if (context != null) {
                drawable = context.getDrawable(R.color.__res_0x7f062197);
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setForeground(drawable);
        }
    }

    public final void Ih() {
        Activity activity;
        Context context = this.context;
        if ((context instanceof Activity) && (activity = (Activity) context) != null) {
            try {
                LIVE_DETAIL_SURFACEVIEW live_detail_surfaceview = LIVE_DETAIL_SURFACEVIEW.INSTANCE;
                if (!live_detail_surfaceview.getValue().booleanValue() || (live_detail_surfaceview.getValue().booleanValue() && !this.k)) {
                    Method declaredMethod = Activity.class.getDeclaredMethod("convertFromTranslucent", new Class[0]);
                    declaredMethod.setAccessible(true);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, activity, new Object[0]);
                    activity.getWindow().setBackgroundDrawableResource(R.color.__res_0x7f06123a);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.pla7.lay.liv153", "con1acftra10", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
    }

    public final void Li() {
        AbsLivePlayerView playerView;
        ILivePlayerClient iLivePlayerClientSh;
        if (this.d == null || (playerView = getPlayerView()) == null) {
            return;
        }
        Pair<Integer, Integer> pairLJII = Rh().LJII();
        if (pairLJII == null) {
            pairLJII = TuplesKt.to(0, 0);
        }
        int iIntValue = pairLJII.getFirst().intValue();
        int iIntValue2 = pairLJII.getSecond().intValue();
        IMiddlewareLiveService liveService = TTLiveServiceMiddleware.getLiveService();
        if (liveService != null && liveService.shouldUseNewLivePlayerLayout()) {
            return;
        }
        Rh().LIZLLL(playerView);
        playerView.getRenderView().setScaleType(2);
        playerView.getRenderView().setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        if (iIntValue <= 0 || iIntValue2 <= 0 || (iLivePlayerClientSh = Sh()) == null) {
            return;
        }
        iLivePlayerClientSh.setVideoSize(TuplesKt.to(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2)));
    }

    public final void cj() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view;
        View view2;
        boolean z = true;
        this.C1 = true;
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        Map<String, Long> linkMap = DataCenterMiddlewareExKt.middlewareRoom(dataCenter).getLinkMap();
        if (linkMap == null || !linkMap.containsKey(ProfileManager.VERSION)) {
            z = false;
        }
        if (!this.a.LIZLLL() && !z && !this.H1) {
            Fragment fragmentInvoke = this.a.LJJIJL.invoke();
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
            if (fragmentInvoke != null && (view2 = fragmentInvoke.getView()) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.vbn);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            Fragment fragmentInvoke2 = this.a.LJJIJL.invoke();
            if (fragmentInvoke2 != null && (view = fragmentInvoke2.getView()) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vbo);
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
            }
        }
    }

    @Override // X.InterfaceC902170ZKq
    public final void f1() {
        Pair<Integer, Integer> videoSize;
        ILivePlayerClient client = getPlayerView().getClient();
        if (client == null || (videoSize = client.getVideoSize()) == null) {
            videoSize = TuplesKt.to(0, 0);
        }
        int iIntValue = videoSize.getFirst().intValue();
        int iIntValue2 = videoSize.getSecond().intValue();
        if (iIntValue != 0 && iIntValue2 != 0) {
            resizeVideoView(UIUtils.getScreenWidth(getContext()), "onPkStateChanged");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean pi() {
        /*
            r5 = this;
            java.lang.Class<com.bytedance.android.live.platformplayer.api.ILandSlideService> r0 = com.bytedance.android.live.platformplayer.api.ILandSlideService.class
            com.bytedance.android.live.base.IService r0 = Wh(r0)
            com.bytedance.android.live.platformplayer.api.ILandSlideService r0 = (com.bytedance.android.live.platformplayer.api.ILandSlideService) r0
            r4 = 0
            if (r0 == 0) goto L2d
            boolean r3 = r0.enableLand2Land()
        Lf:
            com.bytedance.ies.sdk.widgets.DataCenter r0 = r5.dataCenter
            boolean r0 = com.bytedance.android.livesdk.chatroom.utils.VrUtils.LIZLLL(r0)
            if (r0 != 0) goto L2b
            X.0ZKL r1 = r5.a
            boolean r0 = r1.LJIIJ
            if (r0 != 0) goto L2b
            int r0 = r1.LJII()
            boolean r0 = com.bytedance.android.livesdk.utils.OrientationUtils.LJ(r0)
            if (r0 == 0) goto L2b
            r2 = 1
        L28:
            if (r3 != 0) goto L2f
            return r2
        L2b:
            r2 = 0
            goto L28
        L2d:
            r3 = 0
            goto Lf
        L2f:
            java.lang.Class<com.bytedance.android.live.platformplayer.api.ILandSlideService> r0 = com.bytedance.android.live.platformplayer.api.ILandSlideService.class
            com.bytedance.android.live.base.IService r1 = Wh(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            com.bytedance.android.live.platformplayer.api.ILandSlideService r1 = (com.bytedance.android.live.platformplayer.api.ILandSlideService) r1
            X.0ZKL r0 = r5.a
            boolean r0 = r1.checkIsNotSupportLandFromDrawer(r0)
            if (r0 != 0) goto L44
            if (r2 == 0) goto L45
        L44:
            r4 = 1
        L45:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.platformplayer.layout.LivePlayerWidget.pi():boolean");
    }

    @Override // com.bytedance.android.live.platformplayer.widget.ILivePlayerWidget
    public final void stopRoomWithoutReleasePlayer() {
        InterfaceC2294141EkD interfaceC2294141EkD;
        wi("stopRoomWithoutReleasePlayer()");
        QmiHandler.removeCallbacksAndMessages2(this.o3, null);
        cancelNetworkToast();
        IRoomEngine iRoomEngineInvoke = getRoomEngine().invoke();
        if (iRoomEngineInvoke != null) {
            iRoomEngineInvoke.endRoomV2(EndReason.STOP_WITHOUT_RELEASE_PLAYER.INSTANCE);
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && (interfaceC2294141EkD = (InterfaceC2294141EkD) dataCenter.get("data_audience_backtrace_service")) != null) {
            interfaceC2294141EkD.release();
        }
        BackgroundFrameBlur backgroundFrameBlur = this.f6034Y;
        if (backgroundFrameBlur != null) {
            Disposable disposable = backgroundFrameBlur.LJFF;
            if (disposable != null) {
                disposable.dispose();
                backgroundFrameBlur.LIZLLL = true;
            }
            backgroundFrameBlur.LIZJ = false;
            backgroundFrameBlur.LJ = null;
            backgroundFrameBlur.LJFF = null;
        }
    }

    public final void uh() {
        if (!new SSettingKey<Boolean>() { // from class: X.0Om3
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue()) {
            return;
        }
        wi("adjustPlayViewForTalkRoom");
        int iMin = Math.min(UIUtils.getScreenWidth(C1621630sBy.LJI()), UIUtils.getScreenHeight(C1621630sBy.LJI()));
        int iLJJIJ = (int) (C1621630sBy.LJJIJ(C1621630sBy.LJIL() - C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070def)) / 6);
        int iLJIIJ = iMin - UtilityKotlinExtentionsKt.LJIIJ(iLJJIJ + 3);
        int i = (iLJJIJ * 6) + 15;
        int iLIZJ = C1621630sBy.LIZJ(i);
        int height = this.containerView.getHeight() - UtilityKotlinExtentionsKt.LJIIJ(i + 48);
        ViewGroup.LayoutParams layoutParams = getPlayerView().getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        layoutParams2.width = iLJIIJ;
        layoutParams2.height = iLIZJ;
        layoutParams2.gravity = 3;
        layoutParams2.leftMargin = 0;
        layoutParams2.topMargin = height;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(getPlayerView(), layoutParams2);
    }

    public final void wh() {
        boolean z;
        if (this.a.LJIILLIIL == LiveMode.AUDIO && C631140OiT.LIZ.getValue().mEnable) {
            if (!this.p1 && !this.x1 && !Ch() && !this.H1) {
                z = true;
            } else {
                z = false;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("audioBlackFrameOpt disableRender=");
            sb.append(z);
            sb.append(" old=");
            sb.append(this.P1);
            wi(StringBuilderCache.release(sb));
            if (this.P1 != z) {
                this.P1 = z;
                ILivePlayerClient iLivePlayerClientSh = Sh();
                if (iLivePlayerClientSh != null) {
                    iLivePlayerClientSh.disableVideoRender(this.P1);
                }
            }
        }
    }

    public final void Ri() {
        IRenderView renderView;
        boolean z;
        IRoomEventHub eventHub;
        MutableLiveData<Boolean> playing;
        ILivePlayerClient iLivePlayerClientCurPlayer = LivePlatformPlayerManager.curPlayer(this.a.LJJJI(), this.a.LJJLIIIIJ);
        if (iLivePlayerClientCurPlayer != null && (renderView = iLivePlayerClientCurPlayer.getRenderView()) != null) {
            boolean z2 = iLivePlayerClientCurPlayer.context().LJFF;
            if (!ui() && !z2) {
                Lg(renderView);
            }
            ViewGroup viewGroup = this.g;
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("loadSharedPlayer() player render view width : ");
            sb.append(getPlayerView().getRenderView().getWidth());
            sb.append(" , height : ");
            sb.append(getPlayerView().getRenderView().getHeight());
            wi(StringBuilderCache.release(sb));
            boolean zLJJLIIIJLJLI = LivePlatformPlayerManager.curRoomPlayer(this.a.LJJJI(), this.a.LJJLIIIIJ).LJJLIIIJLJLI();
            if (this.a.LIZLLL() && zLJJLIIIJLJLI) {
                z = false;
            } else {
                z = true;
            }
            iLivePlayerClientCurPlayer.setShouldDestroy(z);
            ILivePlayerClient iLivePlayerClientSh = Sh();
            if (iLivePlayerClientSh != null && (eventHub = iLivePlayerClientSh.getEventHub()) != null && (playing = eventHub.getPlaying()) != null) {
                playing.setValue(Boolean.TRUE);
            }
            Mi();
            if (!ui() && !z2) {
                Ti();
            }
            if (ki() && !this.H1) {
                renderView.setVisibility(8);
            }
            vi();
            if (this.a.LJJL && C902290ZLc.LJI() > 0) {
                TimonTransmit.android_view_View_postDelayed(getPlayerView(), new Runnable() { // from class: X.04Wv
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.Di(1);
                    }
                }, C902290ZLc.LJI());
            }
            lj(this, "realLoadShareViewNew", 0, 0, null, null, 30);
        }
    }

    public final void Ti() {
        ViewGroup viewGroup;
        ILivePlayerClient iLivePlayerClientSh;
        C903530ZPw c903530ZPwContext;
        if (this.a.LIZLLL()) {
            if (C04O6.LJFF()) {
                C04O6.LIZ++;
            }
            if (this.a.LJJL) {
                return;
            }
            if ((ui() && new SSettingKey<Boolean>() { // from class: X.04Xd
                {
                    Boolean bool = Boolean.FALSE;
                    Boolean bool2 = Boolean.TRUE;
                }
            }.getValue().booleanValue()) || (!ui() && (iLivePlayerClientSh = Sh()) != null && (c903530ZPwContext = iLivePlayerClientSh.context()) != null && c903530ZPwContext.LJFF)) {
                ImageView imageView = this.D;
                if (imageView != null) {
                    TimonTransmit.android_view_View_post(imageView, new Runnable() { // from class: X.04RJ
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ViewParent parent;
                            ViewGroup viewGroup2;
                            LivePlayerWidget livePlayerWidget = this.a;
                            if (livePlayerWidget.D != null) {
                                livePlayerWidget.Ih();
                            }
                            ImageView imageView2 = this.a.D;
                            if (imageView2 != null) {
                                parent = imageView2.getParent();
                            } else {
                                parent = null;
                            }
                            if ((parent instanceof ViewGroup) && (viewGroup2 = (ViewGroup) parent) != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, this.a.D);
                            }
                            ImageView imageView3 = this.a.D;
                            if (imageView3 != null) {
                                imageView3.setImageBitmap(null);
                            }
                            LivePlayerWidget livePlayerWidget2 = this.a;
                            livePlayerWidget2.D = null;
                            Bitmap bitmap = livePlayerWidget2.E;
                            if (bitmap != null) {
                                bitmap.recycle();
                            }
                            this.a.E = null;
                        }
                    });
                    return;
                }
                return;
            }
            ImageView imageView2 = this.D;
            if (imageView2 != null) {
                TimonTransmit.android_view_View_post(imageView2, new Runnable() { // from class: X.0ZKc
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.Ih();
                    }
                });
            }
            ImageView imageView3 = this.D;
            if (imageView3 == null) {
                return;
            }
            ViewParent parent = imageView3.getParent();
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, imageView3);
            }
            imageView3.setImageBitmap(null);
            this.D = null;
            Bitmap bitmap = this.E;
            if (bitmap != null) {
                bitmap.recycle();
            }
            this.E = null;
        }
    }

    public final void Ui() {
        Activity activity;
        wi("resetPlayerWidget");
        C0ZLZ c0zlz = this.n;
        if (c0zlz != null) {
            c0zlz.LIZ(false, true);
        }
        if (!C1156104Xk.LIZ.getValue().booleanValue()) {
            IRenderView renderView = getPlayerView().getRenderView();
            if ((!this.a.LJJIIZI()) && renderView != null) {
                renderView.reset();
            }
        }
        if (this.a.LJJIIZI()) {
            Bundle arguments = getGetFragment().invoke().getArguments();
            if (arguments != null) {
                arguments.remove("live.intent.extra.PULL_SHARE_URL");
            }
            this.a.LJIIL();
        }
        this.a.LJJI().LJJI.setValue(Boolean.TRUE);
        showBackground("reset player");
        Context context = this.context;
        if ((context instanceof Activity) && (activity = (Activity) context) != null && !activity.isFinishing() && !Th().getDisableGonePlayerViewWhenScrolled()) {
            getPlayerView().setVisibility(8);
        }
        this.a.LJLJJLL = false;
        fj();
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("action_switch_live_resolution", Boolean.FALSE);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void aj() {
        /*
            r5 = this;
            com.bytedance.android.livesdkapi.GlobalRoomCache r2 = com.bytedance.android.livesdkapi.GlobalRoomCache.INSTANCE
            X.0ZKL r0 = r5.a
            long r0 = r0.LJJJI()
            r2.getClass()
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = com.bytedance.android.livesdkapi.GlobalRoomCache.LIZ(r0)
            if (r0 == 0) goto L83
            com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl r0 = r0.getStreamUrl()
            if (r0 == 0) goto L83
            com.bytedance.android.livesdkapi.depend.model.live.ILiveCoreSDKData r0 = r0.getLiveCoreSDKData()
            if (r0 == 0) goto L83
            java.util.List r0 = r0.getQualityList()
            if (r0 == 0) goto L83
            java.util.Iterator r4 = r0.iterator()
        L27:
            boolean r0 = r4.hasNext()
            r3 = 0
            if (r0 == 0) goto L4a
            java.lang.Object r2 = r4.next()
            r0 = r2
            com.bytedance.android.livesdkapi.depend.model.live.IQuality r0 = (com.bytedance.android.livesdkapi.depend.model.live.IQuality) r0
            java.lang.String r1 = r0.getSdkKey()
            com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient r0 = r5.Sh()
            if (r0 == 0) goto L43
            java.lang.String r3 = r0.getCurrentResolution()
        L43:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r0 == 0) goto L27
            r3 = r2
        L4a:
            com.bytedance.android.livesdkapi.depend.model.live.IQuality r3 = (com.bytedance.android.livesdkapi.depend.model.live.IQuality) r3
            if (r3 == 0) goto L83
            int r4 = r3.getFps()
        L52:
            java.lang.Class<com.bytedance.android.live.feature.api.IFeatureService> r0 = com.bytedance.android.live.feature.api.IFeatureService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.live.feature.api.IFeatureService r0 = (com.bytedance.android.live.feature.api.IFeatureService) r0
            if (r0 == 0) goto L6d
            X.0ZkM r3 = r0.getFeatureManager()
            if (r3 == 0) goto L6d
            java.lang.Integer r2 = java.lang.Integer.valueOf(r4)
            com.bytedance.android.live.feature.api.FeatureType r1 = com.bytedance.android.live.feature.api.FeatureType.MONITOR
            java.lang.String r0 = "current_resolution_base_fps"
            r3.LJIILL(r0, r2, r1)
        L6d:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "ResolutionFPs:"
            r1.append(r0)
            r1.append(r4)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "LivePlayer"
            com.bytedance.android.live.core.log.ALogger.i(r0, r1)
            return
        L83:
            r4 = -1
            goto L52
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.platformplayer.layout.LivePlayerWidget.aj():void");
    }

    public final void bj() {
        boolean z;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        IRoom iRoom;
        if (LiveSettingKeys.LIVE_VS_FOLD_FIX_CONFIG.getValue().getEnable() && FoldScreenUtils.LJ()) {
            z = true;
        } else {
            z = false;
        }
        if (!z && OrientationUtils.LJ(this.a.LJII())) {
            DataCenter dataCenter = this.dataCenter;
            if (dataCenter != null && (iRoom = (IRoom) dataCenter.get("data_room", (String) null)) != null && iRoom.isD3Room()) {
                return;
            }
            ViewGroup viewGroup = this.containerView;
            if (viewGroup != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.video_background)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(8);
            }
            String str = this.y;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("set video background gone, roomId = ");
            sb.append(this.a.LJJJI());
            ALogger.d(str, StringBuilderCache.release(sb));
            oj(true);
            ViewGroup viewGroup2 = this.containerView;
            if (viewGroup2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.qkp)) != null) {
                UtilityKotlinExtentionsKt.LJJIFFI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, false);
                return;
            }
            return;
        }
        dj();
        oj(false);
        ViewGroup viewGroup3 = this.containerView;
        if (viewGroup3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id.qkp)) != null) {
            UtilityKotlinExtentionsKt.LJIJI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
    }

    public final String ci() {
        String str;
        int iAi = ai(false);
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str2 = "";
        if (iAi < 3) {
            if (((Number) ((C289860BHp) this.A.getValue()).LIZ()).intValue() >= 10) {
                return "";
            }
            Object objLIZ = ((C289860BHp) this.B.getValue()).LIZ();
            Intrinsics.checkNotNullExpressionValue(objLIZ, "getValue(...)");
            if (jCurrentTimeMillis - ((Number) objLIZ).longValue() <= 86400000) {
                return "";
            }
        }
        IStrategyService iStrategyService = (IStrategyService) ServiceManager.getService(IStrategyService.class);
        if (iStrategyService == null) {
            return "";
        }
        LiveData factor = iStrategyService.getFactor("vr_stream_downgrade_toast", "", false, false);
        if (factor != null && (str = (String) factor.getValue()) != null) {
            str2 = str;
        }
        if (iAi < 3 && str2.length() > 0 && !Intrinsics.areEqual(str2, "null")) {
            ((C289860BHp) this.B.getValue()).LIZIZ(Long.valueOf(jCurrentTimeMillis));
            C289860BHp c289860BHp = (C289860BHp) this.A.getValue();
            c289860BHp.LIZIZ(Integer.valueOf(((Number) c289860BHp.LIZ()).intValue() + 1));
        }
        return str2;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        IRoomEventHub eventHub;
        MutableLiveData<Boolean> playingHandlerRunning;
        IRoomEventHub eventHub2;
        MutableLiveData<Boolean> backgroundHandlerRunning;
        ILivePlayerExtraRenderController iLivePlayerExtraRenderControllerExtraRenderController;
        ILivePlayerExtraRenderController.EventHub eventHubLIZLLL;
        MutableLiveData<Boolean> mutableLiveDataLIZ;
        IRoomEventHub eventHub3;
        MutableLiveData<Boolean> reset;
        IRoomEventHub eventHub4;
        MutableLiveData<Boolean> backgroundStopIn4G;
        wi("onDestroy");
        LiveZygoteEventHub liveZygoteEventHubLJJI = this.a.LJJI();
        liveZygoteEventHubLJJI.LJJIII.removeObserver(this.V3);
        liveZygoteEventHubLJJI.LJJIJIL.removeObserver(this.P3);
        this.a.LJJJJ();
        ILivePlayerClient client = getPlayerView().getClient();
        if (client != null && (eventHub4 = client.getEventHub()) != null && (backgroundStopIn4G = eventHub4.getBackgroundStopIn4G()) != null) {
            backgroundStopIn4G.removeObserver(this.H3);
        }
        ILivePlayerClient client2 = getPlayerView().getClient();
        if (client2 != null && (eventHub3 = client2.getEventHub()) != null && (reset = eventHub3.getReset()) != null) {
            reset.removeObserver(this.G3);
        }
        ILivePlayerClient client3 = getPlayerView().getClient();
        if (client3 != null && (iLivePlayerExtraRenderControllerExtraRenderController = client3.extraRenderController()) != null && iLivePlayerExtraRenderControllerExtraRenderController.isGameRoom() && (eventHubLIZLLL = iLivePlayerExtraRenderControllerExtraRenderController.LIZLLL()) != null && (mutableLiveDataLIZ = eventHubLIZLLL.LIZ()) != null) {
            mutableLiveDataLIZ.removeObserver((androidx.lifecycle.Observer) this.y2.getValue());
        }
        ILivePlayerClient iLivePlayerClientSh = Sh();
        if (iLivePlayerClientSh != null && (eventHub2 = iLivePlayerClientSh.getEventHub()) != null && (backgroundHandlerRunning = eventHub2.getBackgroundHandlerRunning()) != null) {
            backgroundHandlerRunning.removeObserver(this.o4);
        }
        ILivePlayerClient iLivePlayerClientSh2 = Sh();
        if (iLivePlayerClientSh2 != null && (eventHub = iLivePlayerClientSh2.getEventHub()) != null && (playingHandlerRunning = eventHub.getPlayingHandlerRunning()) != null) {
            playingHandlerRunning.removeObserver(this.p4);
        }
        resetFirstSeiRecord();
        BackgroundFrameBlur backgroundFrameBlur = this.f6034Y;
        if (backgroundFrameBlur != null) {
            backgroundFrameBlur.LIZJ = false;
            backgroundFrameBlur.LIZLLL = false;
            backgroundFrameBlur.LJ = null;
            Disposable disposable = backgroundFrameBlur.LJFF;
            if (disposable != null) {
                disposable.dispose();
            }
            backgroundFrameBlur.LJFF = null;
        }
        this.f6034Y = null;
        this.Q = true;
        super.onDestroy();
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00f0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Bh() {
        /*
            Method dump skipped, instructions count: 285
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.platformplayer.layout.LivePlayerWidget.Bh():void");
    }

    public final void Mi() {
        Pair<Integer, Integer> pair;
        ILivePlayerClient iLivePlayerClientSh;
        LiveMode liveMode;
        DataCenter dataCenter;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LivePlayerWidget onPlaying, widget ");
        sb.append(hashCode());
        wi(StringBuilderCache.release(sb));
        resizeVideoView(C1621630sBy.LJJI(), "onPlayDisplayed");
        ILivePlayerClient iLivePlayerClientSh2 = Sh();
        boolean z = false;
        if (iLivePlayerClientSh2 == null || (pair = iLivePlayerClientSh2.getVideoSize()) == null) {
            pair = new Pair<>(0, 0);
        }
        int iIntValue = pair.getFirst().intValue();
        int iIntValue2 = pair.getSecond().intValue();
        if (iIntValue != 0 && iIntValue2 != 0 && this.b != null && (dataCenter = this.dataCenter) != null) {
            C0ZKL c0zkl = this.a;
            dataCenter.lambda$put$1("cmd_video_orientation_changed", new C079R(c0zkl.LJIIJ, c0zkl.LJJJJIZL));
        }
        this.a.LJJI().LJJI.setValue(Boolean.TRUE);
        cancelNetworkToast();
        if (!this.a.LJIIIZ) {
            if (!ki()) {
                hideBackground("first frame", false);
                ObservableCompat observableCompat = ObservableCompat.LIZ;
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                observableCompat.getClass();
                ((InterfaceC918970Zue) ObservableCompat.LIZJ(1000L, timeUnit).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJFF(this))).subscribe(new io.reactivex.Observer<Long>() { // from class: X.04RH
                    public Disposable a;
                    public int b = 2;

                    @Override // io.reactivex.Observer
                    public final void onComplete() {
                    }

                    @Override // io.reactivex.Observer
                    public final void onError(Throwable e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                    }

                    @Override // io.reactivex.Observer
                    public final void onSubscribe(Disposable d) {
                        Intrinsics.checkNotNullParameter(d, "d");
                        this.a = d;
                    }

                    @Override // io.reactivex.Observer
                    public final void onNext(Long l) {
                        IRoomEventHub eventHub;
                        MutableLiveData<Boolean> playing;
                        l.longValue();
                        this.b--;
                        ILivePlayerClient iLivePlayerClientSh3 = this.c.Sh();
                        if (iLivePlayerClientSh3 != null && (eventHub = iLivePlayerClientSh3.getEventHub()) != null && (playing = eventHub.getPlaying()) != null && Intrinsics.areEqual(playing.getValue(), Boolean.TRUE) && !this.c.Xh().LJIIIZ && (!this.c.ki() || this.c.H1)) {
                            this.c.hideBackground("check player status", true);
                        }
                        Disposable disposable = this.a;
                        if (disposable != null && !disposable.isDisposed() && this.b <= 0) {
                            disposable.dispose();
                        }
                    }
                });
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("hide parent background, widget ");
                sb2.append(hashCode());
                wi(StringBuilderCache.release(sb2));
                InterfaceC1128604Mv interfaceC1128604Mv = this.p;
                if (interfaceC1128604Mv != null) {
                    interfaceC1128604Mv.z0();
                }
            }
        } else {
            Zi("first frame but in illegal status", true);
            ILivePlayerClient iLivePlayerClientSh3 = Sh();
            if (iLivePlayerClientSh3 != null) {
                iLivePlayerClientSh3.mute("LivePlayerWidget.onPlaying");
            }
        }
        if (this.a.LJIILLIIL == LiveMode.AUDIO && C631140OiT.LIZ.getValue().mEnable) {
            C0ZKL c0zkl2 = this.a;
            if (!c0zkl2.LJJLIIIJ && !this.x1 && !c0zkl2.LJLI && !Ch() && !this.H1) {
                z = true;
            }
            this.P1 = z;
            ILivePlayerClient iLivePlayerClientSh4 = Sh();
            if (iLivePlayerClientSh4 != null) {
                iLivePlayerClientSh4.disableVideoRender(this.P1);
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("onPlaying disableRender=");
            sb3.append(this.P1);
            wi(StringBuilderCache.release(sb3));
        }
        ej();
        BackgroundFrameBlur backgroundFrameBlur = this.f6034Y;
        if (backgroundFrameBlur != null) {
            backgroundFrameBlur.LJ = Sh();
        }
        BackgroundFrameBlur backgroundFrameBlur2 = this.f6034Y;
        if (backgroundFrameBlur2 != null) {
            C0ZKL c0zkl3 = this.a;
            if (c0zkl3 != null) {
                liveMode = c0zkl3.LJIILLIIL;
            } else {
                liveMode = null;
            }
            backgroundFrameBlur2.LIZIZ(liveMode);
        }
        IUhdLoginService iUhdLoginServiceKh = Kh();
        if (iUhdLoginServiceKh != null) {
            iUhdLoginServiceKh.startTimer(hashCode());
        }
        if (Ch() && (iLivePlayerClientSh = Sh()) != null) {
            IPlayerFeature.LIZ.getClass();
            iLivePlayerClientSh.registerPlayerFeature(IPlayerFeature.Companion.LIZIZ("pc_customize_audio_room"));
        }
    }

    public final void Qi() {
        IRenderView renderView;
        IRoomEventHub eventHub;
        MutableLiveData<Boolean> playing;
        ILivePlayerClient iLivePlayerClientCurPlayer = LivePlatformPlayerManager.curPlayer(this.a.LJJJI(), this.a.LJJLIIIIJ);
        if (iLivePlayerClientCurPlayer != null && (renderView = iLivePlayerClientCurPlayer.getRenderView()) != null) {
            boolean z = iLivePlayerClientCurPlayer.context().LJFF;
            int width = renderView.getWidth();
            int height = renderView.getHeight();
            if (!ui() && !z) {
                Lg(renderView);
            }
            ViewGroup viewGroup = this.g;
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("loadSharedPlayer() player render view width : ");
            sb.append(getPlayerView().getRenderView().getWidth());
            sb.append(" , height : ");
            sb.append(getPlayerView().getRenderView().getHeight());
            wi(StringBuilderCache.release(sb));
            boolean z2 = false;
            if (this.a.LJIILLIIL != LiveMode.THIRD_PARTY && width < height) {
                getPlayerView().setScaleType(2);
            } else {
                getPlayerView().setScaleType(0);
            }
            boolean zLJJLIIIJLJLI = LivePlatformPlayerManager.curRoomPlayer(this.a.LJJJI(), this.a.LJJLIIIIJ).LJJLIIIJLJLI();
            if (!this.a.LIZLLL() || !zLJJLIIIJLJLI) {
                z2 = true;
            }
            iLivePlayerClientCurPlayer.setShouldDestroy(z2);
            ILivePlayerClient iLivePlayerClientSh = Sh();
            if (iLivePlayerClientSh != null && (eventHub = iLivePlayerClientSh.getEventHub()) != null && (playing = eventHub.getPlaying()) != null) {
                playing.setValue(Boolean.TRUE);
            }
            Mi();
            if (!ui() && !z) {
                Ti();
            }
            if (ki() && !this.H1) {
                renderView.setVisibility(8);
            }
            vi();
            if (this.a.LJJL && C902290ZLc.LJI() > 0) {
                TimonTransmit.android_view_View_postDelayed(getPlayerView(), new Runnable() { // from class: X.04Wu
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.Di(1);
                    }
                }, C902290ZLc.LJI());
            }
        }
    }

    public final Pair<Integer, Integer> Zh() {
        Pair<Integer, Integer> videoSize;
        C902410ZLo c902410ZLo;
        Pair<Integer, Integer> videoSize2;
        Pair<Integer, Integer> videoSizeOnCreateRenderView;
        C902410ZLo c902410ZLo2;
        if (oi()) {
            ILivePlayerClient iLivePlayerClientSh = Sh();
            if (iLivePlayerClientSh == null || (videoSize2 = iLivePlayerClientSh.getVideoSize()) == null) {
                videoSize2 = TuplesKt.to(0, 0);
            }
            int iIntValue = videoSize2.getFirst().intValue();
            int iIntValue2 = videoSize2.getSecond().intValue();
            if (iIntValue <= 0 || iIntValue2 <= 0) {
                DataCenter dataCenter = this.dataCenter;
                if (dataCenter != null) {
                    Object obj = dataCenter.get("data_video_size_pair");
                    if (obj == null) {
                        obj = TuplesKt.to(0, 0);
                    }
                    Pair pair = (Pair) obj;
                    if (pair != null) {
                        iIntValue = ((Number) pair.getFirst()).intValue();
                        iIntValue2 = ((Number) pair.getSecond()).intValue();
                    }
                }
                if (iIntValue <= 0 || iIntValue2 <= 0) {
                    ILivePlayerClient iLivePlayerClientSh2 = Sh();
                    if (iLivePlayerClientSh2 == null || (videoSizeOnCreateRenderView = iLivePlayerClientSh2.getVideoSizeOnCreateRenderView()) == null) {
                        videoSizeOnCreateRenderView = TuplesKt.to(0, 0);
                    }
                    if (videoSizeOnCreateRenderView.getFirst().intValue() != 0 && videoSizeOnCreateRenderView.getSecond().intValue() != 0) {
                        return videoSizeOnCreateRenderView;
                    }
                    return TuplesKt.to(0, 0);
                }
            }
            C0ZLZ c0zlz = this.n;
            if (c0zlz != null && (c902410ZLo2 = c0zlz.LJIIIIZZ) != null && ti() && c902410ZLo2.LIZ()) {
                iIntValue = c902410ZLo2.LIZJ;
                iIntValue2 = c902410ZLo2.LIZLLL;
            }
            DataCenter dataCenter2 = this.dataCenter;
            if (dataCenter2 != null) {
                dataCenter2.lambda$put$1("data_video_size_pair", TuplesKt.to(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2)));
            }
            return TuplesKt.to(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2));
        }
        ILivePlayerClient iLivePlayerClientSh3 = Sh();
        if (iLivePlayerClientSh3 != null && (videoSize = iLivePlayerClientSh3.getVideoSize()) != null) {
            int iIntValue3 = videoSize.getFirst().intValue();
            int iIntValue4 = videoSize.getSecond().intValue();
            if (iIntValue3 <= 0 || iIntValue4 <= 0) {
                DataCenter dataCenter3 = this.dataCenter;
                if (dataCenter3 != null) {
                    Object obj2 = dataCenter3.get("data_video_size_pair");
                    if (obj2 == null) {
                        obj2 = TuplesKt.to(0, 0);
                    }
                    Pair pair2 = (Pair) obj2;
                    if (pair2 != null) {
                        iIntValue3 = ((Number) pair2.getFirst()).intValue();
                        iIntValue4 = ((Number) pair2.getSecond()).intValue();
                    }
                }
                if (iIntValue3 <= 0 || iIntValue4 <= 0) {
                    return TuplesKt.to(0, 0);
                }
            }
            C0ZLZ c0zlz2 = this.n;
            if (c0zlz2 != null && (c902410ZLo = c0zlz2.LJIIIIZZ) != null && ti() && c902410ZLo.LIZ()) {
                iIntValue3 = c902410ZLo.LIZJ;
                iIntValue4 = c902410ZLo.LIZLLL;
            }
            DataCenter dataCenter4 = this.dataCenter;
            if (dataCenter4 != null) {
                dataCenter4.lambda$put$1("data_video_size_pair", TuplesKt.to(Integer.valueOf(iIntValue3), Integer.valueOf(iIntValue4)));
            }
            return TuplesKt.to(Integer.valueOf(iIntValue3), Integer.valueOf(iIntValue4));
        }
        return TuplesKt.to(0, 0);
    }

    public final void gj() {
        MutableLiveData<Boolean> mutableLiveData;
        Activity activity;
        DataCenter dataCenter;
        IService iServiceWh = Wh(ILandSlideService.class);
        Intrinsics.checkNotNull(iServiceWh);
        if (((ILandSlideService) iServiceWh).isSlideAble()) {
            IService iServiceWh2 = Wh(ILandSlideService.class);
            Intrinsics.checkNotNull(iServiceWh2);
            if (((ILandSlideService) iServiceWh2).getSelectedRoomId() != this.a.LJJJI()) {
                ALogger.i("LivePlayer", "switchScreenToPortrait fail , view pager is scrolling");
                return;
            }
        }
        if (LIVE_WORMHOLE_CONFIG.INSTANCE.getValue().LIZ) {
            IService iServiceWh3 = Wh(ILandSlideService.class);
            Intrinsics.checkNotNull(iServiceWh3);
            if (((ILandSlideService) iServiceWh3).getSelectedRoomId() != this.a.LJJJI()) {
                ALogger.i("LivePlayer", "switchScreenToPortrait fail , current live isInwormhole");
                return;
            }
        }
        if (this.b != null) {
            LiveTraceLogger liveTraceLoggerInst = LiveTraceLogger.inst();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onVideoSizeChanged cause to hide interaction; id");
            sb.append(this.a.LJJJI());
            String strRelease = StringBuilderCache.release(sb);
            liveTraceLoggerInst.getClass();
            AbstractC212611182c.LIZ("ttlive_room_exit", strRelease);
            RxBus.LIZJ().LIZ(new C1139804Rd(1));
        } else {
            if (LiveLandscapeSlideConfig.isSettingExtEnable() || ((dataCenter = this.dataCenter) != null && Intrinsics.areEqual(dataCenter.get("data_longer_video_within_live_type", (String) Boolean.FALSE), Boolean.TRUE))) {
                this.a.LJLIIIL = true;
            }
            Context context = this.context;
            if ((context instanceof Activity) && (activity = (Activity) context) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(activity, OrientationUtils.LIZJ(1, false));
            }
            this.a.LJIILLIIL(OrientationUtils.LIZJ(1, false));
            LiveRequest liveRequest = this.a.LJJJJI;
            if (liveRequest != null && (mutableLiveData = liveRequest.LJIJ) != null) {
                mutableLiveData.setValue(Boolean.TRUE);
            }
        }
        if (!this.x2 && !this.a.LJIIJ) {
            DataCenter dataCenter2 = this.dataCenter;
            if (dataCenter2 != null && Intrinsics.areEqual(dataCenter2.get("data_longer_video_within_live_type", (String) Boolean.FALSE), Boolean.TRUE)) {
                return;
            }
            this.x2 = true;
            ILandSlideService iLandSlideService = (ILandSlideService) Wh(ILandSlideService.class);
            if (iLandSlideService == null) {
                return;
            }
            iLandSlideService.showToast(this.a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onPause() {
        String currentResolution;
        IRoomEventHub eventHub;
        boolean zAreEqual;
        boolean z;
        boolean z2;
        Integer num;
        Integer num2;
        Integer num3;
        IMiddlewareHostAction iMiddlewareHostAction;
        IRoomContextService iRoomContextService;
        InterfaceC1591810rPs roomDataContext;
        MutableLiveData<Boolean> stopped;
        super.onPause();
        wi("onPause");
        C06FP.LIZ("LivePlayerWidget: onPause");
        ILivePlayerClient iLivePlayerClientSh = Sh();
        if (iLivePlayerClientSh == null || (currentResolution = iLivePlayerClientSh.getCurrentResolution()) == null) {
            currentResolution = "origin";
        }
        this.l = currentResolution;
        ILivePlayerClient iLivePlayerClientLJJIJ = this.a.LJJIJ();
        if (iLivePlayerClientLJJIJ != null) {
            eventHub = iLivePlayerClientLJJIJ.getEventHub();
        } else {
            eventHub = null;
        }
        boolean z3 = false;
        if (eventHub != null && (stopped = eventHub.getStopped()) != null) {
            zAreEqual = Intrinsics.areEqual(stopped.getValue(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        if (zAreEqual && (((iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class)) != null && (roomDataContext = iRoomContextService.getRoomDataContext(null, 0L)) != null && roomDataContext.x0()) || C0ZLD.LIZ.getValue().booleanValue())) {
            z = true;
        } else {
            z = false;
        }
        this.b2 = z;
        if (!Intrinsics.areEqual(this.a.LJJI().LIZJ.getValue(), Boolean.TRUE)) {
            LiveMode liveMode = this.a.LJIILLIIL;
            Intrinsics.checkNotNullParameter(liveMode, "liveMode");
            C0ZLV c0zlv = C0ZLV.LIZ;
            if (c0zlv.getValue().isTurnon() && c0zlv.getValue().getTimeoutDuration() > 0 && liveMode != LiveMode.AUDIO) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (c0zlv.getValue().getLinkWithTimingClosed()) {
                if (z2 && ((iMiddlewareHostAction = (IMiddlewareHostAction) ServiceManager.getService(IMiddlewareHostAction.class)) == null || !iMiddlewareHostAction.isInTimingClosed())) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            }
            if (z2 && !qi() && ((num3 = (Integer) C0C7H.LJIIJ().LIZIZ) == null || num3.intValue() != 2)) {
                Message messageObtainMessage = obtainMessage(38);
                Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "obtainMessage(...)");
                sendMessageDelayed(messageObtainMessage, c0zlv.getValue().getTimeoutDuration() * 60000);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("pause sendMessage BACKGROUND_TIMEOUT ");
                sb.append(c0zlv.getValue().getTimeoutDuration() * 60000);
                String info = StringBuilderCache.release(sb);
                Intrinsics.checkNotNullParameter(info, "info");
                AbstractC212611182c.LJIIJ("LiveBackgroundOpt", info);
            }
            if (new SSettingKey<Boolean>() { // from class: X.0OkV
                {
                    Boolean bool = Boolean.TRUE;
                }
            }.getValue().booleanValue()) {
                ILivePlayerClient iLivePlayerClientSh2 = Sh();
                if (iLivePlayerClientSh2 != null) {
                    if (C902400ZLn.LIZ(this.a.LJIILLIIL) && ((num2 = (Integer) C0C7H.LJIIJ().LIZIZ) == null || num2.intValue() != 2)) {
                        z3 = true;
                    }
                    iLivePlayerClientSh2.setEnableBackgroundStop(z3);
                }
            } else {
                ILivePlayerClient iLivePlayerClientSh3 = Sh();
                if (iLivePlayerClientSh3 != null) {
                    if (C902400ZLn.LIZ(this.a.LJIILLIIL) && !qi() && ((num = (Integer) C0C7H.LJIIJ().LIZIZ) == null || num.intValue() != 2)) {
                        z3 = true;
                    }
                    iLivePlayerClientSh3.setEnableBackgroundStop(z3);
                }
            }
            ILivePlayerClient iLivePlayerClientSh4 = Sh();
            if (iLivePlayerClientSh4 != null) {
                iLivePlayerClientSh4.onBackground();
            }
        }
        ILivePlayerClient iLivePlayerClientSh5 = Sh();
        if (iLivePlayerClientSh5 != null) {
            iLivePlayerClientSh5.unRegisterMuteAudioCheck(this.V0);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        CompositeDisposable compositeDisposable;
        C0ZP4 c0zp4;
        C903530ZPw c903530ZPwContext;
        C0ZP4 c0zp42;
        C903530ZPw c903530ZPwContext2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("player widget @");
        sb.append(hashCode());
        sb.append(" onUnload()");
        wi(StringBuilderCache.release(sb));
        this.R = false;
        LIVE_PLAYER_LAYOUT_OPT_V1 live_player_layout_opt_v1 = LIVE_PLAYER_LAYOUT_OPT_V1.INSTANCE;
        if (!live_player_layout_opt_v1.getValue().booleanValue()) {
            Rh().LIZJ();
            if (Rh().LIZIZ()) {
                ILivePlayerClient iLivePlayerClientSh = Sh();
                if (iLivePlayerClientSh != null && (c903530ZPwContext2 = iLivePlayerClientSh.context()) != null) {
                    c0zp42 = c903530ZPwContext2.LIZJ;
                } else {
                    c0zp42 = null;
                }
                LivePlayerScene.LIZ.getClass();
                if (Intrinsics.areEqual(c0zp42, LivePlayerScene.LIZIZ)) {
                    Li();
                } else {
                    Rh().LIZ(getPlayerView());
                }
            }
            Qh().LIZJ();
            if (Qh().LIZIZ()) {
                ILivePlayerClient iLivePlayerClientSh2 = Sh();
                if (iLivePlayerClientSh2 != null && (c903530ZPwContext = iLivePlayerClientSh2.context()) != null) {
                    c0zp4 = c903530ZPwContext.LIZJ;
                } else {
                    c0zp4 = null;
                }
                LivePlayerScene.LIZ.getClass();
                if (Intrinsics.areEqual(c0zp4, LivePlayerScene.LIZIZ)) {
                    Ii();
                } else {
                    Qh().LIZ(getPlayerView());
                }
            }
        }
        InterfaceC902090ZKi interfaceC902090ZKi = (InterfaceC902090ZKi) this.u2.getValue();
        if (interfaceC902090ZKi != null) {
            interfaceC902090ZKi.detach();
        }
        C0ZKY c0zky = this.r;
        CountDownTimerC913260ZlR countDownTimerC913260ZlR = c0zky.LIZ;
        if (countDownTimerC913260ZlR != null) {
            countDownTimerC913260ZlR.cancel();
        }
        CountDownTimerC913270ZlS countDownTimerC913270ZlS = c0zky.LIZIZ;
        if (countDownTimerC913270ZlS != null) {
            countDownTimerC913270ZlS.cancel();
        }
        CountDownTimerC913280ZlT countDownTimerC913280ZlT = c0zky.LIZJ;
        if (countDownTimerC913280ZlT != null) {
            countDownTimerC913280ZlT.cancel();
        }
        c0zky.LIZ = null;
        c0zky.LIZIZ = null;
        c0zky.LIZJ = null;
        LiveResolutionChangeAnimHolder liveResolutionChangeAnimHolder = this.Z;
        if (liveResolutionChangeAnimHolder != null) {
            liveResolutionChangeAnimHolder.LIZ();
        }
        QmiHandler.removeCallbacksAndMessages2(this.o3, null);
        IMessageManager iMessageManager = this.C3;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(this);
        }
        if (live_player_layout_opt_v1.getValue().booleanValue()) {
            C0ZOV c0zov = this.L0;
            if (c0zov != null) {
                c0zov.reset();
            }
            LivePlatformPlayerManager.INSTANCE.removeRoomPlayerPosition(this.a.LJJJI());
        }
        ILivePlayerClient iLivePlayerClientSh3 = Sh();
        if (iLivePlayerClientSh3 != null) {
            iLivePlayerClientSh3.unRegisterMuteAudioCheck(this.V0);
        }
        ILivePlayerClient iLivePlayerClientSh4 = Sh();
        if (iLivePlayerClientSh4 != null) {
            iLivePlayerClientSh4.removeMixedAudioHandler(this.b1);
        }
        getPlayerView().getRenderView().LJFF(this.m4);
        if (getPlayerView().getRenderView() instanceof SurfaceRenderView) {
            IRenderView renderView = getPlayerView().getRenderView();
            Intrinsics.checkNotNull(renderView, "null cannot be cast to non-null type com.bytedance.android.livesdkapi.view.SurfaceRenderView");
            ((SurfaceRenderView) renderView).LIZ(this.l4);
        }
        if (getPlayerView().getRenderView() instanceof TextureRenderView) {
            IRenderView renderView2 = getPlayerView().getRenderView();
            Intrinsics.checkNotNull(renderView2, "null cannot be cast to non-null type com.bytedance.android.livesdkapi.view.TextureRenderView");
            ((TextureRenderView) renderView2).LIZ(this.l4);
        }
        C0QBT c0qbt = this.f6036t;
        if (c0qbt != null && (compositeDisposable = c0qbt.LJFF) != null) {
            compositeDisposable.clear();
        }
        this.I = null;
        BackgroundFrameBlur backgroundFrameBlur = this.f6034Y;
        if (backgroundFrameBlur != null) {
            backgroundFrameBlur.LIZJ = false;
            backgroundFrameBlur.LIZLLL = false;
            backgroundFrameBlur.LJ = null;
            Disposable disposable = backgroundFrameBlur.LJFF;
            if (disposable != null) {
                disposable.dispose();
            }
            backgroundFrameBlur.LJFF = null;
        }
        this.f6034Y = null;
        this.H2 = null;
        this.C2 = false;
        this.G2 = false;
        ValueAnimator valueAnimator = this.N;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.N = null;
    }

    public final void xh() {
        ViewParent parent;
        ILivePlayerClient iLivePlayerClientSh;
        ILivePlayerClient iLivePlayerClientSh2;
        IRenderView renderView;
        View selfView;
        Room roomXi;
        Map<String, Long> map;
        ViewGroup viewGroup;
        Room roomXi2;
        Map<String, Long> map2;
        Map<String, Long> map3;
        Map<String, Long> map4;
        LivePlayerView livePlayerView;
        IPlayerLogger iPlayerLoggerLogger;
        IRenderView renderView2;
        AbsLivePlayerView playerView = getPlayerView();
        ILivePlayerClient iLivePlayerClientSh3 = Sh();
        if (iLivePlayerClientSh3 != null && (renderView2 = iLivePlayerClientSh3.getRenderView()) != null) {
            parent = renderView2.getParent();
        } else {
            parent = null;
        }
        if ((!Intrinsics.areEqual(playerView, parent) && si()) || (iLivePlayerClientSh = Sh()) == null || iLivePlayerClientSh.getRenderView() == null) {
            ILivePlayerClient iLivePlayerClientSh4 = Sh();
            if (iLivePlayerClientSh4 != null && (iPlayerLoggerLogger = iLivePlayerClientSh4.logger()) != null) {
                iPlayerLoggerLogger.logLifeCycle("bind render view on player prepared", null, true);
            }
            ILivePlayerClient iLivePlayerClientSh5 = Sh();
            if (iLivePlayerClientSh5 != null) {
                iLivePlayerClientSh5.bindRenderView(getPlayerView().getRenderView());
            }
            ILivePlayerClient iLivePlayerClientSh6 = Sh();
            if (iLivePlayerClientSh6 != null) {
                AbsLivePlayerView playerView2 = getPlayerView();
                if ((playerView2 instanceof LivePlayerView) && (livePlayerView = (LivePlayerView) playerView2) != null) {
                    livePlayerView.setClient(iLivePlayerClientSh6);
                }
            }
            C0ZZQ c0zzq = (C0ZZQ) LivePlayer.playerService().getConfig(C0ZZQ.class);
            if (c0zzq != null && c0zzq.LIZJ() && (iLivePlayerClientSh2 = Sh()) != null && (renderView = iLivePlayerClientSh2.getRenderView()) != null && (selfView = renderView.getSelfView()) != null) {
                IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
                if (iInteractService != null && iInteractService.getCurrentScene() == 9) {
                    return;
                }
                IInteractService iInteractService2 = (IInteractService) ServiceManager.getService(IInteractService.class);
                if (iInteractService2 != null && iInteractService2.getCurrentScene() == 5) {
                    return;
                }
                Room roomXi3 = Xi();
                if (roomXi3 != null && (map4 = roomXi3.linkMap) != null && map4.containsKey(GeckoXAdapter.DEFAULT_BUCKET_ID)) {
                    return;
                }
                Room roomXi4 = Xi();
                if (roomXi4 != null && (map3 = roomXi4.linkMap) != null && map3.containsKey("5")) {
                    return;
                }
                Room roomXi5 = Xi();
                if ((((roomXi5 != null && (map2 = roomXi5.linkMap) != null && map2.size() == 0) || ((roomXi = Xi()) != null && (map = roomXi.linkMap) != null && map.containsKey("0"))) && (roomXi2 = Xi()) != null && roomXi2.isLiveTypeAudio()) || Intrinsics.areEqual(selfView.getParent(), getPlayerView())) {
                    return;
                }
                ViewParent parent2 = selfView.getParent();
                if ((parent2 instanceof ViewGroup) && (viewGroup = (ViewGroup) parent2) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, selfView);
                }
                getPlayerView().addView(selfView);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:153:0x033e  */
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onResume() {
        /*
            Method dump skipped, instructions count: 867
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.platformplayer.layout.LivePlayerWidget.onResume():void");
    }

    @Override // com.bytedance.android.live.platformplayer.widget.ILivePlayerWidget
    public final void setHasPkFinish(boolean z) {
        this.u1 = z;
    }

    @Override // com.bytedance.android.live.platformplayer.widget.ILivePlayerWidget
    public final void setInteracting(boolean z) {
        this.H = z;
    }

    @Override // com.bytedance.android.live.platformplayer.widget.ILivePlayerWidget
    public final void setInteractionFragment(SeiCallback seiCallback) {
        this.b = seiCallback;
    }

    @Override // com.bytedance.android.live.platformplayer.widget.ILivePlayerWidget
    public final void setNestedOutside(boolean z) {
        this.k = z;
    }

    @Override // com.bytedance.android.live.platformplayer.widget.ILivePlayerWidget
    public final void setPreloadManager(IInteractPreloadManager iInteractPreloadManager) {
        this.c = iInteractPreloadManager;
    }

    @Override // com.bytedance.android.live.platformplayer.widget.ILivePlayerWidget
    public final void wK(boolean z) {
        this.v1 = z;
    }

    @Override // com.bytedance.android.live.platformplayer.widget.ILivePlayerWidget
    public final void setGetFragment(Function0<? extends IPlayerWidgetContainerFragment> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.j = function0;
    }

    @Override // com.bytedance.android.live.platformplayer.widget.ILivePlayerWidget
    public final void setInKtvVideoMode(boolean z) {
        this.x1 = z;
        wh();
    }

    @Override // com.bytedance.android.live.platformplayer.widget.ILivePlayerWidget
    public final void setInPkMode(boolean z) {
        this.p1 = z;
        wh();
    }

    @Override // com.bytedance.android.live.platformplayer.widget.ILivePlayerWidget
    public final void setPlayerView(AbsLivePlayerView absLivePlayerView) {
        Intrinsics.checkNotNullParameter(absLivePlayerView, "<set-?>");
        this.d = absLivePlayerView;
    }

    @Override // com.bytedance.android.live.platformplayer.widget.ILivePlayerWidget
    public final void setPreviewPlayerPosition(ILivePlayerPosition position) {
        Intrinsics.checkNotNullParameter(position, "position");
        this.M = position;
    }

    @Override // com.bytedance.android.live.platformplayer.widget.ILivePlayerWidget
    public final void setRoomEngine(Function0<? extends IRoomEngine> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.i = function0;
    }

    @Override // com.bytedance.android.live.platformplayer.widget.ILivePlayerWidget
    public final void LJJIII(LivePlayScope scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        if (scope instanceof LivePlayScope) {
            this.P0 = scope;
        }
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomPreloadV2(Room room) {
        Intrinsics.checkNotNullParameter(room, "room");
        ei(room);
    }

    @Override // com.bytedance.android.live.platformplayer.widget.ILivePlayerWidget
    public final void onScrollStateChange(boolean z) {
        this.a.LJJI().LJIILLIIL.setValue(Boolean.valueOf(z));
    }

    public static IService Wh(Class cls) {
        if (Intrinsics.areEqual(LiveInfraSettingKeys.LIVE_FIX_USE_GET_SERVICE.getValue(), Boolean.TRUE)) {
            return ServiceManager.getService(cls);
        }
        return ServiceManager.LJ(cls, true);
    }

    public final boolean Jh(Integer num) {
        if (num == null) {
            if (!OrientationUtils.LJIIJJI(this.a.LJII())) {
                return true;
            }
            return false;
        }
        if (!OrientationUtils.LJIILIIL(num.intValue())) {
            return true;
        }
        return false;
    }

    public final void wi(String str) {
        IPlayerLogger iPlayerLoggerLogger;
        ILivePlayerClient iLivePlayerClientSh = Sh();
        if (iLivePlayerClientSh != null && (iPlayerLoggerLogger = iLivePlayerClientSh.logger()) != null) {
            iPlayerLoggerLogger.logPlayerWidget(str, null);
        }
    }

    @Override // com.bytedance.android.live.platformplayer.widget.ILivePlayerWidget
    public final void onPrepare(C1120104Jo c1120104Jo) {
        if (this.a.LJJL) {
            getPlayerView().detachSurfaceViewNotCheck();
            this.H2 = c1120104Jo;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("detachSurfaceViewNotCheck roomId = ");
            sb.append(this.a.LJJJI());
            ALogger.d("LivePlayer", StringBuilderCache.release(sb));
        }
    }

    public final boolean zi(boolean z) {
        String str = this.I;
        if (str == null) {
            return false;
        }
        if ((!StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "\\\"ver\\\":6", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "\\\"ver\\\":19", false, 2, (Object) null)) || !Qh().LJFF(z, this.a.LJIILLIIL)) {
            return false;
        }
        return true;
    }

    public final void Ki(PaidSceneState paidSceneState) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view;
        View view2;
        if (paidSceneState != null) {
            if (!paidSceneState.isTempWatchEnd() && !paidSceneState.isDeliveryTipShow()) {
                if (paidSceneState.hasFullRight() && ki()) {
                    showBackground("remove paid float view for audio live");
                    cj();
                    return;
                }
                return;
            }
            if (ki()) {
                this.C1 = false;
                Fragment fragmentInvoke = this.a.LJJIJL.invoke();
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
                if (fragmentInvoke != null && (view2 = fragmentInvoke.getView()) != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.vbn);
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                }
                Fragment fragmentInvoke2 = this.a.LJJIJL.invoke();
                if (fragmentInvoke2 != null && (view = fragmentInvoke2.getView()) != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vbo);
                }
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                }
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
                }
            }
            hideBackground("paid temp watch end", false);
            fj();
            ViewGroup viewGroup = this.g;
            if (viewGroup == null) {
                return;
            }
            UtilityKotlinExtentionsKt.LJIJI(viewGroup);
        }
    }

    public final void Ni(boolean z) {
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1702406ep<InterfaceC1618680s7D> interfaceC1702406epOc;
        if (!z) {
            if (VrUtils.LJIILLIIL(this.dataCenter, false)) {
                IVrContextService iVrContextService = (IVrContextService) Wh(IVrContextService.class);
                if (iVrContextService != null) {
                    iVrContextService.dismissLandscapeControlDialog();
                }
                RxBus.LIZJ().LIZ(new C1139804Rd(1, 0));
            }
            IVrContextService iVrContextService2 = (IVrContextService) Wh(IVrContextService.class);
            if (iVrContextService2 != null) {
                iVrContextService2.exitVrMode();
            }
        }
        this.dataCenter.lambda$put$1("cmd_vr_stream_enable", Boolean.valueOf(z));
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        InterfaceC1618680s7D value = null;
        if (iRoomContextService != null && (roomDataContext = iRoomContextService.getRoomDataContext(null, 0L)) != null && (interfaceC1702406epOc = roomDataContext.oc()) != null) {
            value = interfaceC1702406epOc.getValue();
        }
        if ((value instanceof InterfaceC1618680s7D) && value != null) {
            value.H1(NewToolbarButtonConstants.ToolbarVR.LJ.getId());
        }
    }

    public final void Wi(boolean z) {
        DataCenter dataCenter;
        C0ZLZ c0zlz;
        C0ZLZ c0zlz2;
        C0ZLZ c0zlz3;
        Integer second;
        Integer first;
        if (new SSettingKey<Boolean>() { // from class: X.0ZLP
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue() && !z && (((c0zlz = this.n) == null || (first = c0zlz.LIZIZ().getFirst()) == null || first.intValue() != 0) && (((c0zlz2 = this.n) == null || (second = c0zlz2.LIZIZ().getSecond()) == null || second.intValue() != 0) && (c0zlz3 = this.n) != null))) {
            Pair<Integer, Integer> pairLIZIZ = c0zlz3.LIZIZ();
            ILivePlayerClient iLivePlayerClientSh = Sh();
            if (iLivePlayerClientSh != null) {
                iLivePlayerClientSh.setVideoSize(pairLIZIZ);
            }
        }
        resizeVideoView(C1621630sBy.LJJI(), "cropBySEI");
        if (this.b != null && (dataCenter = this.dataCenter) != null) {
            C0ZKL c0zkl = this.a;
            dataCenter.lambda$put$1("cmd_video_orientation_changed", new C079R(c0zkl.LJIIJ, c0zkl.LJJJJIZL));
        }
    }

    public final int ai(boolean z) {
        IStrategyService iStrategyService = (IStrategyService) ServiceManager.getService(IStrategyService.class);
        if (iStrategyService == null) {
            return 0;
        }
        LiveData factor = iStrategyService.getFactor("vr_stream_downgrade_level", (String) 0, false, true);
        if (z && new SSettingKey<Boolean>() { // from class: X.0Onj
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            if (factor == null) {
                return 0;
            }
            factor.observe(this, new C855403Ft(new ALambdaS887S0100000_3(this, 95)));
        } else if (factor == null) {
            return 0;
        }
        Integer num = (Integer) factor.getValue();
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public final void oj(boolean z) {
        String str;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        InterfaceC1591810rPs roomDataContext;
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        if ((iRoomContextService == null || (roomDataContext = iRoomContextService.getRoomDataContext(null, 0L)) == null || !Intrinsics.areEqual(roomDataContext.LLFZ(), Boolean.TRUE)) && new SettingKey<Boolean>() { // from class: X.080j
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue()) {
            ViewGroup viewGroup = this.containerView;
            if (viewGroup != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._4f7_res_0x7f0ac5a2)) != null) {
                UtilityKotlinExtentionsKt.LJJIFFI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, z);
            }
            String str2 = this.y;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("set video landscape background ");
            if (z) {
                str = "visible";
            } else {
                str = "gone";
            }
            sb.append(str);
            sb.append(", roomId = ");
            sb.append(this.a.LJJJI());
            ALogger.d(str2, StringBuilderCache.release(sb));
        }
    }

    @Override // com.bytedance.android.live.platformplayer.widget.ILivePlayerWidget
    public final void setCustomizeAudioRoom(boolean z) {
        Integer numValueOf;
        ILivePlayerClient currentClient;
        IRenderView renderView;
        View selfView;
        AbsLivePlayerView playerView;
        IRenderView renderView2;
        View selfView2;
        this.y1 = z;
        if (!C0ZLJ.LIZ.getValue().booleanValue()) {
            wh();
        }
        if (z) {
            ILivePlayerClient currentClient2 = LivePlatformPlayerManager.getCurrentClient();
            if (currentClient2 != null && (renderView2 = currentClient2.getRenderView()) != null && (selfView2 = renderView2.getSelfView()) != null) {
                numValueOf = Integer.valueOf(selfView2.getVisibility());
            } else {
                numValueOf = null;
            }
            if ((numValueOf == null || numValueOf.intValue() != 0) && (currentClient = LivePlatformPlayerManager.getCurrentClient()) != null && (renderView = currentClient.getRenderView()) != null && (selfView = renderView.getSelfView()) != null) {
                selfView.setVisibility(0);
            }
            AbsLivePlayerView playerView2 = getPlayerView();
            if ((playerView2 == null || playerView2.getScaleType() != 2) && (playerView = getPlayerView()) != null) {
                playerView.setScaleType(2);
            }
            hideBackground("pc_customize_audio_room", false);
        }
    }

    @Override // com.bytedance.android.live.platformplayer.widget.ILivePlayerWidget
    public final void switchQuality(LiveBackgroundVideoQualityEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.a.LIZIZ() != LiveRoomState.LIVE_STARTED) {
            return;
        }
        HashMap map = new HashMap();
        if (this.a.LJJJ() != null) {
            MiddlewareLiveLogger.inst().getFilter(IRoom.class).filter(map, this.a.LJJJ());
        } else {
            MiddlewareLiveLogger.inst().getFilter(IRoom.class).filter(map);
        }
        MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class).filter(map);
        ILivePlayerClient iLivePlayerClientSh = Sh();
        if (iLivePlayerClientSh != null) {
            String sdkKey = event.sdkKey;
            Intrinsics.checkNotNullExpressionValue(sdkKey, "sdkKey");
            String reason = event.reason;
            Intrinsics.checkNotNullExpressionValue(reason, "reason");
            iLivePlayerClientSh.switchResolution(sdkKey, reason, map);
        }
    }

    public final boolean Ai(boolean z) {
        String str;
        int iIndexOf$default;
        int iIndexOf$default2;
        Context context = this.context;
        if (context == null || (str = this.I) == null || (iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str, "app_data", 0, false, 6, (Object) null)) < 0 || (iIndexOf$default2 = StringsKt__StringsKt.indexOf$default((CharSequence) str, MicroConstants.Key.VERSION, iIndexOf$default, false, 4, (Object) null)) < 0) {
            return false;
        }
        int length = str.length();
        long jCharAt = 0;
        while (iIndexOf$default2 < length && !Character.isDigit(str.charAt(iIndexOf$default2))) {
            iIndexOf$default2++;
        }
        while (iIndexOf$default2 < length && Character.isDigit(str.charAt(iIndexOf$default2))) {
            jCharAt = (jCharAt * 10) + (str.charAt(iIndexOf$default2) - '0');
            iIndexOf$default2++;
        }
        Pair<Integer, Integer> pairZh = Zh();
        int iIntValue = pairZh.getFirst().intValue();
        int iIntValue2 = pairZh.getSecond().intValue();
        if (!z) {
            iIntValue = iIntValue2;
            iIntValue2 = iIntValue;
        }
        if (jCharAt != 2) {
            return false;
        }
        C0ZKU c0zkuRh = Rh();
        LiveMode liveMode = this.a.LJIILLIIL;
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        if (!c0zkuRh.LJI(context, str, liveMode, z, DataCenterMiddlewareExKt.safeRoom(dataCenter), TuplesKt.to(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2)))) {
            return false;
        }
        return true;
    }

    public final void Di(int i) {
        long jMax;
        C902180ZKr c902180ZKrLIZ;
        ViewPropertyAnimator viewPropertyAnimator;
        if (!this.G2 && this.a.LJJL) {
            ALogger.i("SmoothDoubleRender", "newSurfaceRendered() >>> attachSurfaceView");
            getPlayerView().attachSurfaceView();
            Context context = this.context;
            long jLongValue = 0;
            if (context != null && (viewPropertyAnimator = (c902180ZKrLIZ = C0ZL3.LIZ(context)).LIZ) != null) {
                jMax = Math.max(viewPropertyAnimator.getDuration() - (SystemClock.uptimeMillis() - c902180ZKrLIZ.LIZIZ), 0L);
            } else {
                jMax = 0;
            }
            Long lValueOf = Long.valueOf(jMax);
            if (lValueOf.longValue() > 0) {
                jLongValue = lValueOf.longValue();
            } else {
                List<String> list = C902290ZLc.LIZ;
                long jLIZLLL = C0ZLM.LIZ.getValue().LIZLLL();
                if (jLIZLLL >= 0) {
                    jLongValue = jLIZLLL;
                }
            }
            TimonTransmit.android_view_View_postDelayed(getPlayerView(), new Runnable() { // from class: X.04RG
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ALogger.i("SmoothDoubleRender", "newSurfaceRendered() >>> initBackground");
                    LivePlayerWidget livePlayerWidget = this.a;
                    if (!livePlayerWidget.C2 && livePlayerWidget.containerView != null) {
                        livePlayerWidget.hi(livePlayerWidget.Xh().LJIILLIIL, this.a.Xh().LJJIII());
                    }
                    ALogger.i("SmoothDoubleRender", "newSurfaceRendered() >>> convertActivityFromTranslucent");
                    this.a.Ih();
                    ALogger.i("SmoothDoubleRender", "newSurfaceRendered() >>> resetSmoothDoubleRenderSurface");
                    ILivePlayerClient iLivePlayerClientSh = this.a.Sh();
                    if (iLivePlayerClientSh != null) {
                        iLivePlayerClientSh.resetSmoothDoubleRenderSurface();
                    }
                    C1120104Jo c1120104Jo = this.a.H2;
                    if (c1120104Jo != null) {
                        c1120104Jo.LIZ(false);
                    }
                    C1120104Jo c1120104Jo2 = this.a.H2;
                    if (c1120104Jo2 != null) {
                        c1120104Jo2.LIZIZ(false);
                    }
                }
            }, jLongValue);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("newSurfaceRendered roomId = ");
            sb.append(this.a.LJJJI());
            sb.append(",forceRendered = ");
            sb.append(i);
            ALogger.i("LivePlayer", StringBuilderCache.release(sb));
            ILivePlayerClient iLivePlayerClientSh = Sh();
            if (iLivePlayerClientSh != null) {
                iLivePlayerClientSh.registerPlayerFeature(IPlayerFeature.LIZ.featureIntValue("smooth_enter_force_render", 1, i));
            }
            this.G2 = true;
            ALogger.i("SmoothDoubleRender", "newSurfaceRendered() >>> set isNewSurfaceRendered > TRUE");
        }
    }

    public final void Lg(IRenderView iRenderView) {
        View viewLIZJ;
        ViewGroup viewGroup;
        if (!LivePlatformPlayerManager.getModularizationConfig().getEnableV1()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("addRenderViewToCurPlayerView ");
            sb.append(iRenderView);
            wi(StringBuilderCache.release(sb));
            ViewParent parent = iRenderView.getParent();
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, iRenderView.getSelfView());
            }
            iRenderView.setLayoutParams(getPlayerView().getRenderView().getLayoutParams());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(getPlayerView(), getPlayerView().getRenderView().getSelfView());
            getPlayerView().addView(iRenderView.getSelfView());
            getPlayerView().setRenderView(iRenderView);
            InterfaceC902100ZKj liveStatusController = getPlayerView().getLiveStatusController();
            if (liveStatusController != null && (viewLIZJ = liveStatusController.LIZJ()) != null) {
                ViewGroup.LayoutParams layoutParams = viewLIZJ.getLayoutParams();
                layoutParams.width = iRenderView.getLayoutParams().width;
                layoutParams.height = iRenderView.getLayoutParams().height;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLIZJ, layoutParams);
            }
        }
    }

    @Override // com.bytedance.android.live.platformplayer.widget.ILivePlayerWidget
    public final void TP(boolean z) {
        Integer numValueOf;
        ILivePlayerClient currentClient;
        IRenderView renderView;
        View selfView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view;
        View view2;
        IRenderView renderView2;
        View selfView2;
        if (z == this.H1) {
            return;
        }
        this.H1 = z;
        wh();
        if (z) {
            ILivePlayerClient currentClient2 = LivePlatformPlayerManager.getCurrentClient();
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
            if (currentClient2 != null && (renderView2 = currentClient2.getRenderView()) != null && (selfView2 = renderView2.getSelfView()) != null) {
                numValueOf = Integer.valueOf(selfView2.getVisibility());
            } else {
                numValueOf = null;
            }
            if ((numValueOf == null || numValueOf.intValue() != 0) && (currentClient = LivePlatformPlayerManager.getCurrentClient()) != null && (renderView = currentClient.getRenderView()) != null && (selfView = renderView.getSelfView()) != null) {
                selfView.setVisibility(0);
            }
            hideBackground("show_player_in_audio_room", false);
            Fragment fragmentInvoke = this.a.LJJIJL.invoke();
            if (fragmentInvoke != null && (view2 = fragmentInvoke.getView()) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.vbn);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            Fragment fragmentInvoke2 = this.a.LJJIJL.invoke();
            if (fragmentInvoke2 != null && (view = fragmentInvoke2.getView()) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vbo);
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
                return;
            }
            return;
        }
        if (!this.C1) {
            return;
        }
        cj();
    }

    public final void ei(Room room) {
        VrInfo vrInfo;
        VrInfo vrInfo2;
        long materialId;
        String materialUrl;
        List<Integer> listLIZ;
        boolean z;
        VrEffectDownloader vrEffectDownloaderQ;
        Map<String, Long> linkMap;
        if (C0ZLU.LIZ.getValue().booleanValue()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleRoomForVr room.others?.vrInfo=");
        RoomOthersData roomOthersData = room.others;
        VideoEffectInitConfigBuilder videoEffectInitConfigBuilderLJ = null;
        if (roomOthersData != null) {
            vrInfo = roomOthersData.getVrInfo();
        } else {
            vrInfo = null;
        }
        sb.append(vrInfo);
        C0ZZ2.LIZJ("LiveVrEffect", StringBuilderCache.release(sb));
        RoomOthersData roomOthersData2 = room.others;
        if (roomOthersData2 != null && (vrInfo2 = roomOthersData2.getVrInfo()) != null) {
            DataCenter dataCenter = this.dataCenter;
            if (dataCenter != null) {
                dataCenter.observe("cmd_interact_state_change", this);
            }
            C902420ZLp c902420ZLpBi = bi();
            c902420ZLpBi.LIZ = vrInfo2.getVrTransferType();
            c902420ZLpBi.LIZIZ = vrInfo2.getStreamMapping();
            VrSixdofTransferInfo vrSixdofTransferInfo = vrInfo2.getVrSixdofTransferInfo();
            if (vrSixdofTransferInfo != null) {
                materialId = vrSixdofTransferInfo.getMaterialId();
            } else {
                materialId = 0;
            }
            c902420ZLpBi.LIZJ = materialId;
            VrSixdofTransferInfo vrSixdofTransferInfo2 = vrInfo2.getVrSixdofTransferInfo();
            if (vrSixdofTransferInfo2 == null || (materialUrl = vrSixdofTransferInfo2.getMaterialUrl()) == null) {
                materialUrl = "";
            }
            c902420ZLpBi.LIZLLL = materialUrl;
            VrSixdofTransferInfo vrSixdofTransferInfo3 = vrInfo2.getVrSixdofTransferInfo();
            if (vrSixdofTransferInfo3 != null) {
                listLIZ = C03AN.LIZ(vrSixdofTransferInfo3);
            } else {
                listLIZ = null;
            }
            c902420ZLpBi.LJIIIZ = listLIZ;
            String strValueOf = String.valueOf(room.getId());
            Intrinsics.checkNotNullParameter(strValueOf, "<set-?>");
            c902420ZLpBi.LJ = strValueOf;
            Room roomXi = Xi();
            if (roomXi != null && (linkMap = roomXi.getLinkMap()) != null && (linkMap.containsKey(String.valueOf(1)) || linkMap.containsKey(String.valueOf(7)))) {
                z = true;
            } else {
                z = false;
            }
            c902420ZLpBi.LJIIJ = Boolean.valueOf(z);
            ILivePlayerClient iLivePlayerClientSh = Sh();
            if (iLivePlayerClientSh != null) {
                ILivePlatformPlayerService iLivePlatformPlayerService = (ILivePlatformPlayerService) ServiceManager.getService(ILivePlatformPlayerService.class);
                if (iLivePlatformPlayerService != null && (vrEffectDownloaderQ = iLivePlatformPlayerService.q()) != null) {
                    videoEffectInitConfigBuilderLJ = vrEffectDownloaderQ.LJ(iLivePlayerClientSh);
                }
                c902420ZLpBi.LJFF = videoEffectInitConfigBuilderLJ;
            }
            if (!Oi(room, c902420ZLpBi, true)) {
                vh(c902420ZLpBi, false);
            }
        }
    }

    public final void mj(IRoom iRoom) {
        InterfaceC1591810rPs roomDataContext;
        Object obj;
        InterfaceC1784806s7 interfaceC1784806s7;
        InterfaceC1616790s4A<Object> interfaceC1616790s4ABE;
        InterfaceC1591810rPs roomDataContext2;
        InterfaceC1702406ep<ViewModel> interfaceC1702406epG5;
        IRoom value;
        IRoom iRoomMiddlewareRoom;
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        if (iRoomContextService != null) {
            roomDataContext = iRoomContextService.getRoomDataContext(null, 0L);
        } else {
            roomDataContext = null;
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && (iRoomMiddlewareRoom = DataCenterMiddlewareExKt.middlewareRoom(dataCenter)) != null) {
            nj(iRoom, iRoomMiddlewareRoom);
        }
        if (roomDataContext != null) {
            Room roomSa = roomDataContext.Sa();
            if (roomSa != null) {
                nj(iRoom, roomSa);
            }
            InterfaceC1162204Zt<IRoom> room = roomDataContext.getRoom();
            if (room != null && (value = room.getValue()) != null) {
                nj(iRoom, value);
            }
        }
        Room roomLJJJ = this.a.LJJJ();
        if (roomLJJJ != null) {
            nj(iRoom, roomLJJJ);
        }
        IBaseStreamUrl streamUrl = iRoom.getStreamUrl();
        if (streamUrl != null) {
            this.a.LJIJJLI(streamUrl);
        }
        IRoomContextService iRoomContextService2 = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        if (iRoomContextService2 != null && (roomDataContext2 = iRoomContextService2.getRoomDataContext(null, 0L)) != null && (interfaceC1702406epG5 = roomDataContext2.g5()) != null) {
            obj = (ViewModel) interfaceC1702406epG5.getValue();
        } else {
            obj = null;
        }
        if ((obj instanceof InterfaceC1784806s7) && (interfaceC1784806s7 = (InterfaceC1784806s7) obj) != null && (interfaceC1616790s4ABE = interfaceC1784806s7.bE()) != null) {
            interfaceC1616790s4ABE.LIZ(2);
        }
        InterfaceC1129404Nd interfaceC1129404NdLIZ = C1756906nc.LIZ();
        if (interfaceC1129404NdLIZ != null) {
            interfaceC1129404NdLIZ.LLLLLLIL(null);
        }
    }

    @Override // com.bytedance.android.live.platformplayer.widget.ILivePlayerWidget
    public final void pauseStream(String source) {
        boolean z;
        InterfaceC283580AxF liveInnerIndependentManage;
        DataCenter dataCenter;
        IMessageManager iMessageManager;
        InterfaceC283580AxF liveInnerIndependentManage2;
        LivePlayerView livePlayerView;
        ListenLiveStatus listenLiveStatus;
        Intrinsics.checkNotNullParameter(source, "source");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pauseStream, source:");
        sb.append(source);
        wi(StringBuilderCache.release(sb));
        DataCenter dataCenter2 = this.dataCenter;
        if (dataCenter2 != null && (listenLiveStatus = (ListenLiveStatus) dataCenter2.get("cmd_change_listen_live_status", (String) null)) != null && listenLiveStatus.isOpen()) {
            z = true;
        } else {
            z = false;
        }
        IFloatWindowService iFloatWindowService = (IFloatWindowService) Wh(IFloatWindowService.class);
        if (iFloatWindowService != null && iFloatWindowService.useSharePlayer() && !z) {
            AbsLivePlayerView playerView = getPlayerView();
            if ((playerView instanceof LivePlayerView) && (livePlayerView = (LivePlayerView) playerView) != null) {
                livePlayerView.stop();
            }
        } else {
            ILivePlayerClient iLivePlayerClientSh = Sh();
            if (iLivePlayerClientSh != null) {
                iLivePlayerClientSh.stop();
            }
        }
        post(new Runnable() { // from class: X.04RA
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                RxBus.LIZJ().LIZ(new LiveEvent(34));
            }
        });
        IMiddlewareLiveService liveService = TTLiveServiceMiddleware.getLiveService();
        if (liveService != null && (liveInnerIndependentManage = liveService.getLiveInnerIndependentManage()) != null) {
            LiveInnerIndependentManager liveInnerIndependentManager = (LiveInnerIndependentManager) liveInnerIndependentManage;
            if (liveInnerIndependentManager.LIZ()) {
                boolean zStartsWith$default = StringsKt__StringsJVMKt.startsWith$default(source, "IndependentTask", false, 2, null);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("isFromIndependentPause isIndependentTask:");
                sb2.append(zStartsWith$default);
                liveInnerIndependentManager.LIZLLL("LiveInnerIndependentTaskManager", StringBuilderCache.release(sb2));
                if (zStartsWith$default && (dataCenter = this.a.LJI) != null && (iMessageManager = (IMessageManager) dataCenter.get("data_message_manager", (String) null)) != null) {
                    iMessageManager.stopMessage(false);
                    IMiddlewareLiveService liveService2 = TTLiveServiceMiddleware.getLiveService();
                    if (liveService2 != null && (liveInnerIndependentManage2 = liveService2.getLiveInnerIndependentManage()) != null) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("pauseStream source: ");
                        sb3.append(source);
                        ((LiveInnerIndependentManager) liveInnerIndependentManage2).LIZLLL("LivePlayer", StringBuilderCache.release(sb3));
                    }
                    this.R = true;
                }
            }
        }
    }

    @Override // com.bytedance.android.live.platformplayer.widget.ILivePlayerWidget
    public final void setFirstSei(String sei) {
        String str;
        C903530ZPw c903530ZPwContext;
        Intrinsics.checkNotNullParameter(sei, "sei");
        C04LT c04lt = C04LT.LIZ;
        if (!c04lt.getValue().booleanValue()) {
            return;
        }
        if (C04S9.LIZ.getValue().booleanValue()) {
            ILivePlayerClient iLivePlayerClientSh = Sh();
            if (iLivePlayerClientSh != null && (c903530ZPwContext = iLivePlayerClientSh.context()) != null) {
                str = c903530ZPwContext.LJIIL;
            } else {
                str = null;
            }
            if (IsNotNullOrEmptyKt.isNotNullOrEmpty(str)) {
                sei = str;
            }
        }
        this.f6031J.getClass();
        if (c04lt.getValue().booleanValue() && sei != null && sei.length() != 0) {
            try {
                JSONObject rawSeiJsonObject = LiveSeiUtil.INSTANCE.getRawSeiJsonObject(sei);
                if (rawSeiJsonObject.has("app_data")) {
                    String string = JSONObjectProtectorUtils.getString(rawSeiJsonObject, "app_data");
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    JSONObject jSONObject = new JSONObject(new Regex("\\\\").replace(string, ""));
                    if (jSONObject.has(MicroConstants.Key.VERSION)) {
                        int iOptInt = jSONObject.optInt(MicroConstants.Key.VERSION);
                        Integer[] value = new SSettingKey<Integer[]>() { // from class: X.01jX
                            {
                                Integer[] numArr = {2, 6};
                                Integer[] numArr2 = {2, 6};
                            }
                        }.getValue();
                        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                        for (Integer num : value) {
                            if (num.intValue() == iOptInt) {
                                if (((Boolean) this.U.getValue()).booleanValue()) {
                                    C902200ZKt c902200ZKt = this.f6031J;
                                    String str2 = this.I;
                                    c902200ZKt.getClass();
                                    if (!C902200ZKt.LIZ(sei)) {
                                        sei = str2;
                                    }
                                    this.I = sei;
                                    if (this.f6035m) {
                                        DataCenter dataCenter = this.dataCenter;
                                        if (dataCenter != null) {
                                            dataCenter.lambda$put$1("data_first_frame_sei", sei);
                                        }
                                        ((InterfaceC21047317Hw) C1486650ogG.LIZJ(InterfaceC20897416jJ.class)).updateFirstFrameSei(this.I);
                                        this.f6035m = false;
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                        }
                    }
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ut.liv651", "chve", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.bytedance.android.live.platformplayer.widget.ILivePlayerWidget
    public final void showBackground(String reason) {
        ILivePlayerClient iLivePlayerClientSh;
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (this.a.LJJLIIIJILLIZJL) {
            return;
        }
        Room roomXi = Xi();
        if (((roomXi != null && roomXi.isLiveTypeAudio()) || this.a.LJIILLIIL == LiveMode.AUDIO) && this.a.LJLJLLL) {
            return;
        }
        if ((Ch() && this.a.LJLL) || this.H1) {
            return;
        }
        if (C1156104Xk.LIZ.getValue().booleanValue() && (iLivePlayerClientSh = Sh()) != null && iLivePlayerClientSh.getHasFirstFrameCacheForSurfaceView()) {
            return;
        }
        HSImageView hSImageView = this.e;
        if (hSImageView == null || hSImageView.getVisibility() != 0) {
            HSImageView hSImageView2 = this.e;
            if (hSImageView2 != null) {
                hSImageView2.setVisibility(0);
            }
            View view = this.f;
            if (view != null) {
                view.setVisibility(0);
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("show background, ");
        sb.append(reason);
        wi(StringBuilderCache.release(sb));
        Zi(reason, true);
    }

    @Override // com.bytedance.android.live.platformplayer.widget.ILivePlayerWidget
    public final void switchQuality(C902140ZKn event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.a.LIZIZ() != LiveRoomState.LIVE_STARTED) {
            return;
        }
        HashMap map = new HashMap();
        if (this.a.LJJJ() != null) {
            MiddlewareLiveLogger.inst().getFilter(IRoom.class).filter(map, this.a.LJJJ());
        } else {
            MiddlewareLiveLogger.inst().getFilter(IRoom.class).filter(map);
        }
        MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class).filter(map);
        ILivePlayerClient iLivePlayerClientSh = Sh();
        if (iLivePlayerClientSh != null) {
            iLivePlayerClientSh.switchResolution(event.LIZ, event.LIZIZ, map);
        }
    }

    /* JADX WARN: Type inference failed for: r0v54, types: [X.07Ud] */
    /* JADX WARN: Type inference failed for: r0v77, types: [X.0ZKw] */
    /* JADX WARN: Type inference failed for: r0v78, types: [X.0ZKO] */
    /* JADX WARN: Type inference failed for: r1v2, types: [X.0ZKR] */
    public LivePlayerWidget(C0ZKL session) {
        Intrinsics.checkNotNullParameter(session, "session");
        this.a = session;
        this.l = "";
        this.f6035m = true;
        this.o = C0Q66.LIZ.getValue();
        this.q = new SSettingKey<Boolean>() { // from class: X.0OoA
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue();
        this.r = new C0ZKY();
        this.s = new C0ZLW(this);
        this.u = new C902120ZKl(new ALambdaS853S0100000_22(this, 284));
        this.v = true;
        this.w = true;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("live_background[");
        sb.append(hashCode());
        sb.append(']');
        this.y = StringBuilderCache.release(sb);
        this.A = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(196));
        this.B = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(195));
        this.C = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(197));
        System.currentTimeMillis();
        this.G = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(42));
        this.f6031J = new C902200ZKt();
        this.K = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(37));
        this.P = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(394));
        this.Q = true;
        this.S = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(94));
        this.U = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(95));
        this.V = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 288));
        this.W = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(80));
        this.f6033X = new IPaidLiveRefreshStreamListener() { // from class: X.07Ud
            @Override // com.bytedance.android.livesdkapi.roomplayer.IPaidLiveRefreshStreamListener
            public final void requestStream4TempWatch(IRoom iRoom, List<? extends VSCameraInfo> list) {
                IPaidLiveRefreshStreamListener.DefaultImpls.requestStream4TempWatch(this, iRoom, list);
            }

            @Override // com.bytedance.android.livesdkapi.roomplayer.IPaidLiveRefreshStreamListener
            public final void LIZ(int i, String str) {
                String strName;
                String strName2;
                InterfaceC1910407Tn interfaceC1910407Tn;
                PaidSceneEnum sceneEnum;
                InterfaceC1910407Tn interfaceC1910407Tn2;
                PaidSceneViewEntry paidSceneViewEntryPv0;
                C929640aBr c929640aBr = C929640aBr.LIZIZ;
                Pair[] pairArr = new Pair[2];
                if (str == null) {
                    str = "";
                }
                pairArr[0] = TuplesKt.to("error_msg", str);
                pairArr[1] = TuplesKt.to("request_scene", String.valueOf(i));
                Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
                Map.Entry entryLIZIZ = KotlinUtilsKt.LIZIZ(C07NN.LIZLLL(this.LIZ.dataCenter).Bg());
                if (entryLIZIZ != null && (interfaceC1910407Tn2 = (InterfaceC1910407Tn) entryLIZIZ.getValue()) != null && (paidSceneViewEntryPv0 = interfaceC1910407Tn2.Pv0()) != null) {
                    strName = paidSceneViewEntryPv0.name();
                } else {
                    strName = null;
                }
                Map.Entry entryLIZIZ2 = KotlinUtilsKt.LIZIZ(C07NN.LIZLLL(this.LIZ.dataCenter).Bg());
                if (entryLIZIZ2 != null && (interfaceC1910407Tn = (InterfaceC1910407Tn) entryLIZIZ2.getValue()) != null && (sceneEnum = interfaceC1910407Tn.getSceneEnum()) != null) {
                    strName2 = sceneEnum.name();
                } else {
                    strName2 = null;
                }
                IPaidLiveTraceMonitor.DefaultImpls.trace$default(c929640aBr, IPaidLiveTraceMonitor.SERVICE.PAIDLIVE_REFRESH_STREAM_FAIL, null, mapMutableMapOf, strName, strName2, 2, null);
            }

            @Override // com.bytedance.android.livesdkapi.roomplayer.IPaidLiveRefreshStreamListener
            public final void requestStream4BuyTicket(IRoom iRoom, List<? extends VSCameraInfo> list) {
                Long lValueOf;
                String strName;
                InterfaceC1910407Tn interfaceC1910407Tn;
                PaidSceneEnum sceneEnum;
                InterfaceC1910407Tn interfaceC1910407Tn2;
                PaidSceneViewEntry paidSceneViewEntryPv0;
                Object next;
                Room roomLJJJ;
                if (iRoom == null) {
                    return;
                }
                String strName2 = null;
                Long lValueOf2 = null;
                strName2 = null;
                strName2 = null;
                if (iRoom.getStreamUrl() != null) {
                    LivePlayerWidget livePlayerWidget = this.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("LivePlayerWidget: refresh room stream for buy ticket, roomId=");
                    sb2.append(iRoom.getId());
                    sb2.append(", currentRoomId=");
                    Room roomLJJJ2 = livePlayerWidget.Xh().LJJJ();
                    if (roomLJJJ2 != null) {
                        lValueOf2 = Long.valueOf(roomLJJJ2.getId());
                    }
                    sb2.append(lValueOf2);
                    ALogger.i("PaidLiveTraceMonitorPaidRefreshStreamAbility", StringBuilderCache.release(sb2));
                    if (iRoom.getId() != 0 && (roomLJJJ = livePlayerWidget.Xh().LJJJ()) != null && iRoom.getId() == roomLJJJ.getId()) {
                        livePlayerWidget.ij(iRoom);
                        return;
                    }
                    return;
                }
                if (list != null && (!list.isEmpty())) {
                    LivePlayerWidget livePlayerWidget2 = this.LIZ;
                    Iterator<T> it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            VSCameraInfo vSCameraInfo = (VSCameraInfo) next;
                            C07P7 c07p7LIZJ = C07NN.LIZLLL(livePlayerWidget2.dataCenter).LIZJ();
                            if (c07p7LIZJ != null && vSCameraInfo.cameraId == c07p7LIZJ.LJJ(livePlayerWidget2.dataCenter)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    VSCameraInfo vSCameraInfo2 = (VSCameraInfo) next;
                    if (vSCameraInfo2 != null) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("refresh camera stream for buy ticket, cameraId=");
                        sb3.append(vSCameraInfo2.cameraId);
                        ALogger.i("PaidLiveTraceMonitorPaidRefreshStreamAbility", StringBuilderCache.release(sb3));
                        livePlayerWidget2.hj(vSCameraInfo2.streamUrl);
                        if (Unit.INSTANCE != null) {
                            return;
                        }
                    }
                }
                LivePlayerWidget livePlayerWidget3 = this.LIZ;
                C929640aBr c929640aBr = C929640aBr.LIZIZ;
                Pair[] pairArr = new Pair[4];
                pairArr[0] = TuplesKt.to("error_msg", "invalid url, empty data");
                pairArr[1] = TuplesKt.to("refresh_scene", ProfileManager.VERSION);
                String string = Long.valueOf(iRoom.getId()).toString();
                if (string == null) {
                    string = "";
                }
                pairArr[2] = TuplesKt.to("room_id", string);
                C07P7 c07p7LIZJ2 = C07NN.LIZLLL(livePlayerWidget3.dataCenter).LIZJ();
                if (c07p7LIZJ2 != null) {
                    lValueOf = Long.valueOf(c07p7LIZJ2.LJJ(livePlayerWidget3.dataCenter));
                } else {
                    lValueOf = null;
                }
                pairArr[3] = TuplesKt.to("camera_id", String.valueOf(lValueOf));
                Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
                Map.Entry entryLIZIZ = KotlinUtilsKt.LIZIZ(C07NN.LIZLLL(livePlayerWidget3.dataCenter).Bg());
                if (entryLIZIZ != null && (interfaceC1910407Tn2 = (InterfaceC1910407Tn) entryLIZIZ.getValue()) != null && (paidSceneViewEntryPv0 = interfaceC1910407Tn2.Pv0()) != null) {
                    strName = paidSceneViewEntryPv0.name();
                } else {
                    strName = null;
                }
                Map.Entry entryLIZIZ2 = KotlinUtilsKt.LIZIZ(C07NN.LIZLLL(livePlayerWidget3.dataCenter).Bg());
                if (entryLIZIZ2 != null && (interfaceC1910407Tn = (InterfaceC1910407Tn) entryLIZIZ2.getValue()) != null && (sceneEnum = interfaceC1910407Tn.getSceneEnum()) != null) {
                    strName2 = sceneEnum.name();
                }
                IPaidLiveTraceMonitor.DefaultImpls.trace$default(c929640aBr, IPaidLiveTraceMonitor.SERVICE.PAIDLIVE_REFRESH_STREAM_FAIL, null, mapMutableMapOf, strName, strName2, 2, null);
            }
        };
        final WeakReference weakReference = new WeakReference(this);
        this.V0 = new Function0<Pair<? extends Integer, ? extends String>>(weakReference) { // from class: X.0ZKR
            public final WeakReference<LivePlayerWidget> a;

            @Override // kotlin.jvm.functions.Function0
            public final Pair<? extends Integer, ? extends String> invoke() {
                C0ZP4 c0zp4;
                boolean z;
                boolean z2;
                boolean z3;
                C903530ZPw c903530ZPwContext;
                LivePlayerView livePlayerView;
                C903750ZQs config;
                LivePlayerWidget livePlayerWidget = this.a.get();
                int i = 0;
                if (livePlayerWidget != null) {
                    AbsLivePlayerView playerView = livePlayerWidget.getPlayerView();
                    C0ZP4 c0zp42 = null;
                    if ((playerView instanceof LivePlayerView) && (livePlayerView = (LivePlayerView) playerView) != null && (config = livePlayerView.getConfig()) != null) {
                        c0zp4 = config.LIZ;
                    } else {
                        c0zp4 = null;
                    }
                    ILivePlayerClient iLivePlayerClientSh = livePlayerWidget.Sh();
                    if (iLivePlayerClientSh != null && (c903530ZPwContext = iLivePlayerClientSh.context()) != null) {
                        c0zp42 = c903530ZPwContext.LIZJ;
                    }
                    boolean zAreEqual = Intrinsics.areEqual(c0zp4, c0zp42);
                    ILivePlayerClient iLivePlayerClientSh2 = livePlayerWidget.Sh();
                    if (iLivePlayerClientSh2 != null && iLivePlayerClientSh2.isMute()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ILivePlayerClient iLivePlayerClientSh3 = livePlayerWidget.Sh();
                    if (iLivePlayerClientSh3 != null && iLivePlayerClientSh3.isPlaying()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (livePlayerWidget.getGetFragment().invoke().isResumed() && livePlayerWidget.getGetFragment().invoke().isUserVisible()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (zAreEqual && z2 && z && z3 && !livePlayerWidget.v1) {
                        i = 1;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("sameScene:");
                    sb2.append(zAreEqual);
                    sb2.append(",isPlaying:");
                    sb2.append(z2);
                    sb2.append(",isMute:");
                    sb2.append(z);
                    sb2.append(",isWidgetValid:");
                    sb2.append(z3);
                    return new Pair<>(Integer.valueOf(i), StringBuilderCache.release(sb2));
                }
                return new Pair<>(0, "");
            }

            {
                Intrinsics.checkNotNullParameter(weakReference, "widget");
                this.a = weakReference;
            }
        };
        this.b1 = new AObjectS502S0100000_22(this, 0);
        this.g1 = -1;
        this.L1 = C0ZL5.LIZIZ();
        this.g2 = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(13));
        this.p2 = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 285));
        this.u2 = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 287));
        this.y2 = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 283));
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.05io
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final void LJI(Message msg) {
                InterfaceC1591810rPs roomDataContext;
                Room currentRoom;
                IMessageManager iMessageManager;
                Intrinsics.checkNotNullParameter(msg, "msg");
                super.handleMessage(msg);
                if (msg.what == 38 && (roomDataContext = ((IRoomContextService) ServiceManager.LJIIJ(IRoomContextService.class)).getRoomDataContext(null, 0L)) != null && (currentRoom = roomDataContext.getCurrentRoom()) != null) {
                    LivePlayerWidget livePlayerWidget = this.r;
                    if (currentRoom.getId() == livePlayerWidget.Xh().LJJJI() && !livePlayerWidget.getGetFragment().invoke().isResumed()) {
                        AbstractC212611182c.LJIIJ("LiveBackgroundOpt", "handlemessage endroom BACKGROUND_TIMEOUT");
                        DataCenter dataCenter = livePlayerWidget.Xh().LJI;
                        if (dataCenter != null && (iMessageManager = (IMessageManager) dataCenter.get("data_message_manager", (String) null)) != null) {
                            iMessageManager.stopMessage(false);
                        }
                        ILivePlatformPlayer.DefaultImpls.resetPlayer$default(LivePlatformPlayerManager.curRoomPlayer(livePlayerWidget.Xh().LJJJI(), livePlayerWidget.Xh().LJJLIIIIJ), false, false, null, 4, null);
                        livePlayerWidget.Xh().LJJJI = true;
                        MiddlewareLiveLogger middlewareLiveLoggerInst = MiddlewareLiveLogger.inst();
                        HashMap map = new HashMap();
                        map.put("network_type", MiddlewareLiveLogger.LIZ());
                        map.put("timeout", ProfileManager.VERSION);
                        map.putAll(C0C7G.LIZIZ(currentRoom));
                        middlewareLiveLoggerInst.sendLog("livesdk_backgroud_cut", map, IRoom.class, C274780Aj3.class);
                    }
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "LivePlayerWidget_<init>");
        this.o3 = (HandlerC1472305io) transmitHandler;
        this.G3 = new AObjectS160S0100000_22(this, 17);
        this.H3 = C1472405ip.a;
        this.P3 = new AObjectS160S0100000_22(this, 18);
        this.V3 = new AObjectS160S0100000_22(this, 16);
        this.k4 = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 166));
        this.l4 = new C0ZMM() { // from class: X.0ZKw
            @Override // X.C0ZMM
            public final void LIZ(int i, int i2, int i3, int i4) {
                VideoViewParams videoViewParams;
                InterfaceC1591810rPs roomDataContext;
                InterfaceC1162704Zy<Rect> interfaceC1162704ZyRb;
                IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
                if (iRoomContextService != null && (roomDataContext = iRoomContextService.getRoomDataContext(null, 0L)) != null && (interfaceC1162704ZyRb = roomDataContext.rb()) != null) {
                    interfaceC1162704ZyRb.setValue(new Rect(i, i2, i3, i4));
                }
                if (VSMediaUIConfigHelper.LIZJ(this.LIZ.dataCenter) && ((FoldScreenUtils.LJFF() || PadConfigUtils.LIZJ()) && !this.LIZ.Jh(null))) {
                    DataCenter dataCenter = this.LIZ.dataCenter;
                    if (dataCenter != null && (videoViewParams = (VideoViewParams) dataCenter.get("live_render_view_params", (String) null)) != null) {
                        final VideoViewParams videoViewParams2 = new VideoViewParams(videoViewParams.a, videoViewParams.b, videoViewParams.c + i2, this.LIZ.getPlayerView().getRenderView().getSelfView().getX());
                        if (!Intrinsics.areEqual(videoViewParams2, videoViewParams)) {
                            AbsLivePlayerView playerView = this.LIZ.getPlayerView();
                            final LivePlayerWidget livePlayerWidget = this.LIZ;
                            TimonTransmit.android_view_View_post(playerView, new Runnable() { // from class: X.06VD
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    if (livePlayerWidget.getLifecycle().getCurrentState() != Lifecycle.State.DESTROYED) {
                                        C06FP.LIZIZ("live-layoutReady", videoViewParams2);
                                        DataCenter dataCenter2 = livePlayerWidget.dataCenter;
                                        if (dataCenter2 != null) {
                                            dataCenter2.lambda$put$1("live_render_view_params", videoViewParams2);
                                        }
                                    }
                                }
                            });
                        }
                    } else {
                        return;
                    }
                }
                if (VSMediaUIConfigHelper.LIZJ(this.LIZ.dataCenter) && PadConfigUtils.LIZJ()) {
                    AbsLivePlayerView playerView2 = this.LIZ.getPlayerView();
                    final LivePlayerWidget livePlayerWidget2 = this.LIZ;
                    TimonTransmit.android_view_View_post(playerView2, new Runnable() { // from class: X.0ZLs
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            IRenderView renderView;
                            View selfView;
                            IRenderView renderView2;
                            View selfView2;
                            if (livePlayerWidget2.getLifecycle().getCurrentState() != Lifecycle.State.DESTROYED) {
                                LivePlayerWidget livePlayerWidget3 = livePlayerWidget2;
                                livePlayerWidget3.getClass();
                                if (!OrientationUtils.LJIIL()) {
                                    AbsLivePlayerView playerView3 = livePlayerWidget3.getPlayerView();
                                    if (playerView3 != null && (renderView2 = playerView3.getRenderView()) != null && (selfView2 = renderView2.getSelfView()) != null && LayoutParamExtensionsKt.LJII(selfView2) > 0) {
                                        return;
                                    }
                                } else {
                                    AbsLivePlayerView playerView4 = livePlayerWidget3.getPlayerView();
                                    if (playerView4 == null || (renderView = playerView4.getRenderView()) == null || (selfView = renderView.getSelfView()) == null || LayoutParamExtensionsKt.LJII(selfView) <= 0) {
                                        return;
                                    }
                                }
                                LivePlayerWidget livePlayerWidget4 = livePlayerWidget2;
                                livePlayerWidget4.resizeVideoView(UIUtils.getScreenWidth(livePlayerWidget4.getContext()), "pad size error");
                            }
                        }
                    });
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onLayoutReady isSeiCropVideoEnable ");
                sb2.append(this.LIZ.ti());
                sb2.append("; seiRaw ");
                sb2.append(this.LIZ.I);
                ALogger.d("VideoViewCropper", StringBuilderCache.release(sb2));
                if (C0ZLI.LIZ.getValue().booleanValue() && this.LIZ.ti() && !TextUtils.isEmpty(this.LIZ.I)) {
                    AbsLivePlayerView playerView3 = this.LIZ.getPlayerView();
                    final LivePlayerWidget livePlayerWidget3 = this.LIZ;
                    TimonTransmit.android_view_View_post(playerView3, new Runnable() { // from class: X.0ZKs
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C0ZLZ c0zlz;
                            String str = livePlayerWidget3.I;
                            if (!TextUtils.isEmpty(str) && (c0zlz = livePlayerWidget3.n) != null) {
                                c0zlz.LJFF(str, true);
                            }
                        }
                    });
                }
                LivePlayerWidget livePlayerWidget4 = this.LIZ;
                if (livePlayerWidget4.V2) {
                    livePlayerWidget4.V2 = false;
                    AbsLivePlayerView playerView4 = livePlayerWidget4.getPlayerView();
                    if (playerView4 != null) {
                        final LivePlayerWidget livePlayerWidget5 = this.LIZ;
                        TimonTransmit.android_view_View_post(playerView4, new Runnable() { // from class: X.0ZKx
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                LivePlayerWidget.lj(livePlayerWidget5, "onLayoutChanged", 0, 0, null, null, 30);
                            }
                        });
                    }
                }
            }
        };
        this.m4 = new C0ZMN() { // from class: X.0ZKO
            @Override // X.C0ZMN
            public final void LIZ(int i, int i2, int i3, int i4) {
                Object obj;
                FrameLayout.LayoutParams layoutParams;
                boolean z;
                String anchorId;
                int height;
                int y;
                int iIntValue;
                Integer num;
                if (this.a.getPlayerView().getRenderView().getSelfView() == null) {
                    return;
                }
                DataCenter dataCenter = this.a.dataCenter;
                IRenderView renderView = null;
                if (dataCenter != null) {
                    obj = dataCenter.get("live_render_view_params", (String) null);
                } else {
                    obj = null;
                }
                ViewGroup.LayoutParams layoutParams2 = this.a.getPlayerView().getRenderView().getLayoutParams();
                if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
                    int i5 = layoutParams.topMargin;
                    boolean z2 = true;
                    if (this.a.Jh(null) && (i > i2 || this.a.Xh().LJJLIIIJ || this.a.Xh().LJLI)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
                    Room roomLJJJ = this.a.Xh().LJJJ();
                    if (roomLJJJ != null) {
                        anchorId = roomLJJJ.getAnchorId();
                    } else {
                        anchorId = null;
                    }
                    boolean zAreEqual = Intrinsics.areEqual(currentUserIdStr, anchorId);
                    if (C1503405np.LIZIZ && C1503405np.LIZJ && C1503405np.LIZJ() && !zAreEqual && i > i2 && z && !LIVE_PLAYER_LAYOUT_OPT_V1.INSTANCE.getValue().booleanValue()) {
                        DataCenter dataCenter2 = this.a.dataCenter;
                        if (dataCenter2 != null && (num = (Integer) dataCenter2.get("interaction_layer_margin_top", (String) 0)) != null) {
                            iIntValue = num.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        i5 -= iIntValue;
                    }
                    VideoViewParams videoViewParams = new VideoViewParams(i, i2, i5, this.a.getPlayerView().getRenderView().getSelfView().getX());
                    if (!Intrinsics.areEqual(videoViewParams, obj)) {
                        C06FP.LIZIZ("live-onMeasureReady", videoViewParams);
                        DataCenter dataCenter3 = this.a.dataCenter;
                        if (dataCenter3 != null) {
                            dataCenter3.lambda$put$1("live_render_view_params", videoViewParams);
                        }
                        if (C0ZLL.LIZ.getValue().booleanValue() && !PadConfigUtils.LIZJ()) {
                            if (VrUtils.LIZLLL(this.a.dataCenter)) {
                                this.a.getClass();
                                height = LivePlayerWidget.Uh();
                            } else if (this.a.getPlayerView().getHeight() >= i2) {
                                height = this.a.getPlayerView().getHeight();
                            } else {
                                height = i2;
                            }
                            if (VrUtils.LIZLLL(this.a.dataCenter)) {
                                y = 0;
                            } else {
                                y = (int) this.a.getPlayerView().getRenderView().getSelfView().getY();
                            }
                            DataCenter dataCenter4 = this.a.dataCenter;
                            if (dataCenter4 != null) {
                                dataCenter4.lambda$put$1("data_video_size", TuplesKt.to(Integer.valueOf(height), Integer.valueOf(y)));
                            }
                            ((InterfaceC21047317Hw) C1486650ogG.LIZJ(InterfaceC20897416jJ.class)).updateVideoHeight(this.a.P0, height, y);
                        }
                        if (this.a.li()) {
                            ((InterfaceC21047317Hw) C1486650ogG.LIZJ(InterfaceC20897416jJ.class)).notifyPkRenderWidth(i);
                            DataCenter dataCenter5 = this.a.dataCenter;
                            if (dataCenter5 != null) {
                                dataCenter5.lambda$put$1("data_pk_renderview_width", Integer.valueOf(i));
                            }
                            DataCenter dataCenter6 = this.a.dataCenter;
                            if (dataCenter6 != null) {
                                dataCenter6.lambda$put$1("fold_container_width", Integer.valueOf(i));
                            }
                        }
                    }
                    if (C04M2.LIZ.getValue().booleanValue()) {
                        boolean zEquals = TextUtils.equals("video_head", this.a.Xh().LIZJ().LJ);
                        boolean zEquals2 = TextUtils.equals("live_cover", this.a.Xh().LIZJ().LJ);
                        boolean zEquals3 = TextUtils.equals("click", this.a.Xh().LIZJ().LJFF);
                        if (i3 <= 0 || i4 <= 0 || i3 <= i4) {
                            z2 = false;
                        }
                        ILivePlayerClient iLivePlayerClientSh = this.a.Sh();
                        if (iLivePlayerClientSh != null) {
                            renderView = iLivePlayerClientSh.getRenderView();
                        }
                        boolean z3 = renderView instanceof SurfaceView;
                        if ((zEquals || zEquals2) && z3 && zEquals3 && !z2) {
                            LivePlayerWidget livePlayerWidget = this.a;
                            if (i == livePlayerWidget.P2 && i2 == livePlayerWidget.T2) {
                                return;
                            }
                            livePlayerWidget.P2 = i;
                            livePlayerWidget.T2 = i2;
                            ILivePlayerClient iLivePlayerClientSh2 = livePlayerWidget.Sh();
                            if (iLivePlayerClientSh2 != null) {
                                iLivePlayerClientSh2.surfaceControlReparent(i, i2);
                            }
                        }
                    }
                }
            }
        };
        this.o4 = new AObjectS142S0100000_2(this, 10);
        this.p4 = new AObjectS142S0100000_2(this, 11);
    }

    @Override // com.bytedance.android.live.platformplayer.widget.ILivePlayerWidget
    public final void changeStream(ChangeCameraStreamEvent event) {
        boolean z;
        Room room;
        StreamUrl streamUrl;
        LivePlayerView livePlayerView;
        boolean z2;
        String strValueOf;
        IRoomEventHub eventHub;
        MutableLiveData<Boolean> playingHandlerRunning;
        IRoomEventHub eventHub2;
        MutableLiveData<Boolean> backgroundHandlerRunning;
        LivePlayerView livePlayerView2;
        IRoomEventHub eventHub3;
        MutableLiveData<Boolean> playComplete;
        LivePlayerView livePlayerView3;
        Intrinsics.checkNotNullParameter(event, "event");
        AbsLivePlayerView playerView = getPlayerView();
        LiveCoreSDKData.PullData pullData = null;
        if ((playerView instanceof LivePlayerView) && (livePlayerView3 = (LivePlayerView) playerView) != null) {
            livePlayerView3.disableDelayStopOrRelease();
        }
        ILivePlayerClient iLivePlayerClientSh = Sh();
        if (iLivePlayerClientSh != null) {
            iLivePlayerClientSh.stop();
        }
        boolean z3 = false;
        if (event.getCameraType() == 0) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changeStreamInternal(), change to sub camera: ");
        sb.append(z);
        ALogger.i("LivePlayer", StringBuilderCache.release(sb));
        ILivePlayerClient iLivePlayerClientSh2 = Sh();
        if (iLivePlayerClientSh2 != null && (eventHub3 = iLivePlayerClientSh2.getEventHub()) != null && (playComplete = eventHub3.getPlayComplete()) != null) {
            if (z) {
                playComplete.observe(this, this.a.LJJIJIL());
            } else {
                playComplete.removeObserver(this.a.LJJIJIL());
            }
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && (room = DataCenterExtensionsKt.room(dataCenter)) != null && (streamUrl = room.getStreamUrl()) != null) {
            if (!z) {
                LiveCoreSDKData.PullData pullData2 = streamUrl.getLiveCoreSDKData().getPullData();
                if (pullData2 == null) {
                    return;
                }
                String streamData = pullData2.getStreamData();
                Intrinsics.checkNotNullExpressionValue(streamData, "getStreamData(...)");
                this.a.LJIJJ(gi(streamData, event));
            } else {
                Map<String, LiveCoreSDKData.PullData> map = streamUrl.pullDatas;
                if (map != null && map.containsKey(String.valueOf(event.getStreamId()))) {
                    Map<String, LiveCoreSDKData.PullData> map2 = streamUrl.pullDatas;
                    if (map2 != null) {
                        pullData = map2.get(String.valueOf(event.getStreamId()));
                    }
                    if ((pullData instanceof LiveCoreSDKData.PullData) && pullData != null) {
                        String streamData2 = pullData.getStreamData();
                        Intrinsics.checkNotNullExpressionValue(streamData2, "getStreamData(...)");
                        this.a.LJIJJ(gi(streamData2, event));
                    } else {
                        return;
                    }
                }
            }
            Integer value = C1146204Tp.LIZ.getValue();
            if (event.getCameraScene() == 1 || this.T == 1) {
                IVrContextService iVrContextService = (IVrContextService) Wh(IVrContextService.class);
                if (iVrContextService != null) {
                    iVrContextService.openVrSensor(true);
                }
                VrUtils.LIZ.getClass();
                VrUtils.LJ = 0;
                this.T = 1;
                if (value != null && value.intValue() == 1) {
                    AbsLivePlayerView playerView2 = getPlayerView();
                    if ((playerView2 instanceof LivePlayerView) && (livePlayerView = (LivePlayerView) playerView2) != null) {
                        livePlayerView.recreateRenderView(z, z);
                    }
                }
                String strCi = ci();
                if (strCi.length() > 0 && !Intrinsics.areEqual(strCi, "null")) {
                    ToastUtil.centerToast(strCi);
                }
            }
            if (value != null && value.intValue() == 2) {
                AbsLivePlayerView playerView3 = getPlayerView();
                if ((playerView3 instanceof LivePlayerView) && (livePlayerView2 = (LivePlayerView) playerView3) != null) {
                    livePlayerView2.recreateRenderView(z, z);
                }
            }
            ILivePlayerClient iLivePlayerClientSh3 = Sh();
            if (iLivePlayerClientSh3 != null) {
                IPlayerFeature.LIZ.getClass();
                iLivePlayerClientSh3.registerPlayerFeature(IPlayerFeature.Companion.LIZIZ("multi_camera_switch"));
            }
            if (event.getCameraType() == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            C0ZKL c0zkl = this.a;
            c0zkl.LJJLIL = z2;
            if (z2) {
                strValueOf = String.valueOf(event.LIZ);
            } else {
                strValueOf = "";
            }
            Intrinsics.checkNotNullParameter(strValueOf, "<set-?>");
            c0zkl.LJJLJ = strValueOf;
            IRoomEngine iRoomEngineInvoke = getRoomEngine().invoke();
            if (iRoomEngineInvoke != null) {
                iRoomEngineInvoke.startPullStreamV2("change_camera_stream", false);
            }
            ILivePlayerClient iLivePlayerClientSh4 = Sh();
            if (iLivePlayerClientSh4 != null && (eventHub2 = iLivePlayerClientSh4.getEventHub()) != null && (backgroundHandlerRunning = eventHub2.getBackgroundHandlerRunning()) != null) {
                backgroundHandlerRunning.observeForever(this.o4);
            }
            ILivePlayerClient iLivePlayerClientSh5 = Sh();
            if (iLivePlayerClientSh5 != null && (eventHub = iLivePlayerClientSh5.getEventHub()) != null && (playingHandlerRunning = eventHub.getPlayingHandlerRunning()) != null) {
                playingHandlerRunning.observeForever(this.p4);
            }
            C0ZKX c0zkx = (C0ZKX) this.V.getValue();
            c0zkx.getClass();
            c0zkx.LJ = event.getStreamId();
            if (event.getCameraType() == 0) {
                z3 = true;
            }
            c0zkx.LJFF = z3;
            c0zkx.LIZ(new SubStreamState.SubStreamLoading(c0zkx.LJ, z3));
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        IRoom iRoom;
        IBaseStreamUrl streamUrl;
        ILivePlayerClient iLivePlayerClientSh;
        IRoomEventHub eventHub;
        MutableLiveData<Boolean> stopped;
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        IRoom iRoomMiddlewareRoom;
        LinkCrossRoomEvent linkCrossRoomEvent;
        AbsLivePlayerView playerView;
        IRenderView renderView;
        C304610Bq4 c304610Bq4;
        C672110QHu c672110QHu;
        ILivePlayerClient iLivePlayerClientSh2;
        IRenderView renderView2;
        IRenderView renderView3;
        KVData kvData = (KVData) obj;
        Intrinsics.checkNotNullParameter(kvData, "kvData");
        String key = kvData.getKey();
        if (key == null) {
            return;
        }
        switch (key.hashCode()) {
            case -1979299958:
                if (key.equals("data_pull_stream_change")) {
                    Object data = kvData.getData();
                    if ((data instanceof IRoom) && (iRoom = (IRoom) data) != null && iRoom.getRoomId() == this.a.LJJJI() && (streamUrl = iRoom.getStreamUrl()) != null) {
                        IBaseStreamUrl streamUrl2 = iRoom.getStreamUrl();
                        if (streamUrl2 != null) {
                            DataCenter dataCenter = this.dataCenter;
                            if (dataCenter != null && (iRoomMiddlewareRoom = DataCenterMiddlewareExKt.middlewareRoom(dataCenter)) != null) {
                                iRoomMiddlewareRoom.setBaseStreamUrl(streamUrl2);
                            }
                            IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
                            if (iRoomContextService != null && (roomDataContext = iRoomContextService.getRoomDataContext(null, 0L)) != null && (room = roomDataContext.getRoom()) != null && (value = room.getValue()) != null) {
                                value.setBaseStreamUrl(streamUrl2);
                            }
                            Room roomLJJJ = this.a.LJJJ();
                            if (roomLJJJ != null) {
                                roomLJJJ.setBaseStreamUrl(streamUrl2);
                            }
                            this.a.LJIJJLI(streamUrl2);
                        }
                        if (getGetFragment().invoke().isResumed()) {
                            ILivePlayerClient iLivePlayerClientSh3 = Sh();
                            if (iLivePlayerClientSh3 == null || (eventHub = iLivePlayerClientSh3.getEventHub()) == null || (stopped = eventHub.getStopped()) == null || !Intrinsics.areEqual(stopped.getValue(), Boolean.TRUE)) {
                                ILivePlayerClient iLivePlayerClientSh4 = Sh();
                                if (iLivePlayerClientSh4 != null && iLivePlayerClientSh4.isPlaying()) {
                                    String compoundStreamData = iRoom.getCompoundStreamData();
                                    if (compoundStreamData != null && (iLivePlayerClientSh = Sh()) != null) {
                                        iLivePlayerClientSh.switchStreamData(compoundStreamData);
                                        break;
                                    }
                                } else {
                                    Ah(streamUrl, "refresh_common_stream");
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            case -1540323875:
                if (key.equals("cmd_pk_state_change")) {
                    Object data2 = kvData.getData();
                    if ((data2 instanceof LinkCrossRoomEvent) && (linkCrossRoomEvent = (LinkCrossRoomEvent) data2) != null && linkCrossRoomEvent.LIZ == 0 && (playerView = getPlayerView()) != null && (renderView = playerView.getRenderView()) != null) {
                        renderView.setVisibility(0);
                        break;
                    }
                }
                break;
            case -1180299966:
                if (key.equals("cmd_interact_state_change")) {
                    Object data3 = kvData.getData();
                    if ((data3 instanceof C304610Bq4) && (c304610Bq4 = (C304610Bq4) data3) != null && c304610Bq4.LIZ == 4) {
                        vh(bi(), true);
                        break;
                    }
                }
                break;
            case -1091008631:
                if (key.equals("cmd_multi_state_change")) {
                    Object data4 = kvData.getData();
                    if ((data4 instanceof C672110QHu) && (c672110QHu = (C672110QHu) data4) != null && c672110QHu.LJ == 1) {
                        ILivePlayerClient iLivePlayerClientSh5 = Sh();
                        if ((iLivePlayerClientSh5 == null || (renderView3 = iLivePlayerClientSh5.getRenderView()) == null || renderView3.getVisibility() != 0) && (iLivePlayerClientSh2 = Sh()) != null && (renderView2 = iLivePlayerClientSh2.getRenderView()) != null) {
                            renderView2.setVisibility(0);
                            break;
                        }
                    }
                }
                break;
            case 698171775:
                if (key.equals("cmd_pc_landscape_close_dynamic_1v6")) {
                    resizeVideoView(C1621630sBy.LJJI(), "pcLandscapeCloseLinkmic");
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x012c  */
    @Override // com.bytedance.android.live.platformplayer.widget.ILivePlayerWidget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void resumeStream(boolean r6) {
        /*
            Method dump skipped, instructions count: 308
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.platformplayer.layout.LivePlayerWidget.resumeStream(boolean):void");
    }

    @Override // com.bytedance.android.live.platformplayer.widget.ILivePlayerWidget
    public final void switchQuality(LiveSwitchVideoQualityEvent event) {
        LivePlayerView livePlayerView;
        DataCenter dataCenter;
        DataCenter dataCenter2;
        DataCenter dataCenter3;
        DataCenter dataCenter4;
        Intrinsics.checkNotNullParameter(event, "event");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("switchQuality event.quality : ");
        sb.append(event.LIZ);
        wi(StringBuilderCache.release(sb));
        this.v = event.showToast;
        if (event.LIZ != null) {
            if (this.a.LIZIZ() != LiveRoomState.LIVE_STARTED) {
                return;
            }
            C0ZKL c0zkl = this.a;
            Intrinsics.checkNotNullExpressionValue(event.LIZ.getName(), "getName(...)");
            c0zkl.getClass();
            this.a.LJLJJLL = true;
            if (event.showSwitchHint && (dataCenter4 = this.dataCenter) != null) {
                dataCenter4.lambda$put$1("action_switch_live_resolution", Boolean.TRUE);
            }
            if (C0ZLC.LIZ.getValue().booleanValue() && (dataCenter3 = this.dataCenter) != null) {
                dataCenter3.lambda$put$1("action_switch_live_resolution_flag", Boolean.TRUE);
            }
            HashMap map = new HashMap();
            if (this.a.LJJJ() != null) {
                MiddlewareLiveLogger.inst().getFilter(IRoom.class).filter(map, this.a.LJJJ());
            } else {
                MiddlewareLiveLogger.inst().getFilter(IRoom.class).filter(map);
            }
            ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
            if (filter != null) {
                filter.filter(map);
            }
            ILivePlayerClient iLivePlayerClientSh = Sh();
            if (iLivePlayerClientSh != null) {
                String sdkKey = event.LIZ.getSdkKey();
                Intrinsics.checkNotNullExpressionValue(sdkKey, "getSdkKey(...)");
                String reason = event.reason;
                Intrinsics.checkNotNullExpressionValue(reason, "reason");
                iLivePlayerClientSh.switchResolution(sdkKey, reason, map);
                return;
            }
            return;
        }
        if (TextUtils.isEmpty(event.pullUrl)) {
            return;
        }
        C0ZKL c0zkl2 = this.a;
        String qualityName = event.qualityName;
        Intrinsics.checkNotNullExpressionValue(qualityName, "qualityName");
        c0zkl2.getClass();
        this.a.LJLJJLL = true;
        if (event.showSwitchHint && (dataCenter2 = this.dataCenter) != null) {
            dataCenter2.lambda$put$1("action_switch_live_resolution", Boolean.TRUE);
        }
        if (C0ZLC.LIZ.getValue().booleanValue() && (dataCenter = this.dataCenter) != null) {
            dataCenter.lambda$put$1("action_switch_live_resolution_flag", Boolean.TRUE);
        }
        AbsLivePlayerView playerView = getPlayerView();
        if ((playerView instanceof LivePlayerView) && (livePlayerView = (LivePlayerView) playerView) != null) {
            livePlayerView.disableDelayStopOrRelease();
        }
        ILivePlayerClient iLivePlayerClientSh2 = Sh();
        if (iLivePlayerClientSh2 != null) {
            iLivePlayerClientSh2.stop();
        }
        if (event.restStreamData) {
            C0ZKL c0zkl3 = this.a;
            c0zkl3.LJJJLZIJ = event.pullUrl;
            String defaultResolution = event.defaultResolution;
            Intrinsics.checkNotNullExpressionValue(defaultResolution, "defaultResolution");
            c0zkl3.LJJJZ = defaultResolution;
        } else {
            C0ZKL c0zkl4 = this.a;
            c0zkl4.LJJJLIIL = event.pullUrl;
            c0zkl4.LJJJLL = event.sdkParams;
        }
        IRoomEngine iRoomEngineInvoke = getRoomEngine().invoke();
        if (iRoomEngineInvoke != null) {
            iRoomEngineInvoke.startPullStreamV2("switch_quality", false);
        }
    }

    public final void Si(LifecycleOwner lifecycleOwner) {
        LifecycleOwner lifecycleOwner2;
        Object objCreateFailure;
        Object objCreateFailure2;
        ILivePlayerExtraRenderController iLivePlayerExtraRenderControllerExtraRenderController;
        ILivePlayerExtraRenderController.EventHub eventHubLIZLLL;
        MutableLiveData<Boolean> mutableLiveDataLIZ;
        LiveZygoteEventHub liveZygoteEventHubLJJI;
        MutableLiveData<String> mutableLiveData;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("registerPlayerEvent ");
        sb.append(lifecycleOwner);
        wi(StringBuilderCache.release(sb));
        C0ZKL c0zkl = this.a;
        if (c0zkl != null && (liveZygoteEventHubLJJI = c0zkl.LJJI()) != null && (mutableLiveData = liveZygoteEventHubLJJI.LJJIIZI) != null) {
            mutableLiveData.setValue("LPW.startPullObserved");
        }
        if (Oh()) {
            if (LiveBgPlayUtil.LIZ().LJ()) {
                wi("使用自定义lifecycleOwner");
                lifecycleOwner2 = (LifecycleOwner) this.k4.getValue();
            } else {
                lifecycleOwner2 = this;
            }
        } else {
            lifecycleOwner2 = lifecycleOwner;
        }
        ILivePlayerClient iLivePlayerClientSh = Sh();
        IRoomEventHub eventHub = null;
        if (iLivePlayerClientSh != null) {
            eventHub = iLivePlayerClientSh.getEventHub();
        }
        if ((eventHub instanceof IRoomEventHub) && eventHub != null) {
            Boolean value = eventHub.getPlayPrepared().getValue();
            Boolean bool = Boolean.TRUE;
            if (Intrinsics.areEqual(value, bool)) {
                xh();
            }
            eventHub.getPlayPrepared().observe(lifecycleOwner2, new AObjectS160S0100000_22(this, 9));
            eventHub.getFirstFrame().observe(lifecycleOwner2, new AObjectS160S0100000_22(this, 11));
            eventHub.getSwitchResolutionResult().observe(lifecycleOwner2, new AObjectS160S0100000_22(this, 12));
            if (Intrinsics.areEqual(eventHub.getPlaying().getValue(), bool)) {
                Mi();
                if (!this.b4) {
                    this.b4 = true;
                    if (Intrinsics.areEqual(C273090AgK.LIZ.getValue(), bool)) {
                        LiveCompanyUtil.INSTANCE.exitRoom("playing is true");
                    }
                }
            }
            eventHub.getPlaying().observe(lifecycleOwner2, new AObjectS146S0100000_6(this, 59));
            eventHub.getStopped().observe(lifecycleOwner2, new AObjectS160S0100000_22(this, 13));
            eventHub.getSeiUpdate().observe(lifecycleOwner2, new AObjectS78S0200000_22(this, eventHub, 0));
            eventHub.getBinarySeiUpdate().observe(lifecycleOwner2, new AObjectS143S0100000_3(this, 17));
            eventHub.getVideoSizeChanged().observe(lifecycleOwner2, new AObjectS160S0100000_22(this, 14));
            eventHub.getPlayerMediaError().observe(lifecycleOwner2, new AObjectS160S0100000_22(this, 15));
            eventHub.getPlayComplete().observe(lifecycleOwner2, new AObjectS160S0100000_22(this, 19));
            eventHub.getPlayResume().observe(lifecycleOwner2, new AObjectS160S0100000_22(this, 20));
            Ref.LongRef longRef = new Ref.LongRef();
            ArrayList arrayList = new ArrayList();
            eventHub.getStallStart().observe(lifecycleOwner2, new AObjectS67S0200000_6(longRef, this, 0));
            eventHub.getStallEnd().observe(lifecycleOwner2, new AObjectS126S0300000_22(longRef, this, arrayList, 0));
            eventHub.getVideoRenderStall().observe(lifecycleOwner2, new AObjectS281S0000000_2(0));
            eventHub.getAudioRenderStall().observe(lifecycleOwner2, new AObjectS281S0000000_2(1));
            try {
                eventHub.getVideoRenderStallNew().observe(lifecycleOwner2, new Observer() { // from class: X.04Qn
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        Long l = (Long) obj;
                        if (l != null) {
                            long jLongValue = l.longValue();
                            IPerformanceManager iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
                            if (iPerformanceManager != null) {
                                iPerformanceManager.onVideoRenderStall(Long.valueOf(jLongValue));
                            }
                        }
                    }
                });
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.pla7.lay.liv153", "regplae", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Exception occurred when observe videoRenderStallNew: ");
                sb2.append(thM1869exceptionOrNullimpl.getMessage());
                wi(StringBuilderCache.release(sb2));
            }
            try {
                eventHub.getAudioRenderStallNew().observe(lifecycleOwner2, new Observer() { // from class: X.04Qo
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        Long l = (Long) obj;
                        if (l != null) {
                            long jLongValue = l.longValue();
                            IPerformanceManager iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
                            if (iPerformanceManager != null) {
                                iPerformanceManager.onAudioStall(Long.valueOf(jLongValue));
                            }
                        }
                    }
                });
                objCreateFailure2 = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure2);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.a.l.pla7.lay.liv153", "regplae", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure2 = ResultKt.createFailure(th2);
                Result.m1866constructorimpl(objCreateFailure2);
            }
            Throwable thM1869exceptionOrNullimpl2 = Result.m1869exceptionOrNullimpl(objCreateFailure2);
            if (thM1869exceptionOrNullimpl2 != null) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("Exception occurred when observe audioRenderStallNew: ");
                sb3.append(thM1869exceptionOrNullimpl2.getMessage());
                wi(StringBuilderCache.release(sb3));
            }
            eventHub.isSeiCropping().observe(this, new AObjectS142S0100000_2(this, 9));
            eventHub.getReset().observeForever(this.G3);
            eventHub.getBackgroundStopIn4G().observeForever(this.H3);
            ILivePlayerClient iLivePlayerClientSh2 = Sh();
            if (iLivePlayerClientSh2 != null && (iLivePlayerExtraRenderControllerExtraRenderController = iLivePlayerClientSh2.extraRenderController()) != null && iLivePlayerExtraRenderControllerExtraRenderController.isGameRoom() && (eventHubLIZLLL = iLivePlayerExtraRenderControllerExtraRenderController.LIZLLL()) != null && (mutableLiveDataLIZ = eventHubLIZLLL.LIZ()) != null) {
                mutableLiveDataLIZ.observe(lifecycleOwner2, (androidx.lifecycle.Observer) this.y2.getValue());
            }
            eventHub.getLayoutEvent().observe(this, new C855403Ft(new ALambdaS906S0100000_22(this, 91)));
            eventHub.getVrEffectEvent().observe(lifecycleOwner, new C855403Ft(new ALambdaS906S0100000_22(this, 92)));
        }
    }

    public final void hj(IBaseStreamUrl iBaseStreamUrl) {
        CameraPaidInfo cameraPaidInfo;
        boolean z;
        long j;
        Long lValueOf;
        AsyncAuthData asyncAuthData;
        AsyncAuthData asyncAuthData2;
        String str;
        String strName;
        String strName2;
        InterfaceC1910407Tn interfaceC1910407Tn;
        PaidSceneEnum sceneEnum;
        InterfaceC1910407Tn interfaceC1910407Tn2;
        PaidSceneViewEntry paidSceneViewEntryPv0;
        IRoomEventHub eventHub;
        MutableLiveData<Boolean> stopped;
        IRoomEventHub eventHub2;
        MutableLiveData<Boolean> stopped2;
        ILivePlayerClient iLivePlayerClientSh;
        String strName3;
        String strName4;
        InterfaceC1910407Tn interfaceC1910407Tn3;
        PaidSceneEnum sceneEnum2;
        InterfaceC1910407Tn interfaceC1910407Tn4;
        PaidSceneViewEntry paidSceneViewEntryPv02;
        IRoomEventHub eventHub3;
        MutableLiveData<Boolean> stopped3;
        ILivePlayerClient iLivePlayerClientSh2;
        IRoomEventHub eventHub4;
        MutableLiveData<Boolean> stopped4;
        String strName5;
        InterfaceC1910407Tn interfaceC1910407Tn5;
        PaidSceneEnum sceneEnum3;
        InterfaceC1910407Tn interfaceC1910407Tn6;
        PaidSceneViewEntry paidSceneViewEntryPv03;
        String str2;
        String strName6;
        InterfaceC1910407Tn interfaceC1910407Tn7;
        PaidSceneEnum sceneEnum4;
        InterfaceC1910407Tn interfaceC1910407Tn8;
        PaidSceneViewEntry paidSceneViewEntryPv04;
        IMainVSCameraInfo iMainVSCameraInfo;
        VSCameraInfo vSCameraInfoLJIJ = C07NN.LIZLLL(this.dataCenter).LIZJ().LJIJ(this.dataCenter);
        C07P7 c07p7PaidLiveUtils = ((InterfaceC18559078o) ServiceManager.LJIIJ(InterfaceC18559078o.class)).paidLiveUtils();
        String strName7 = null;
        if (vSCameraInfoLJIJ != null && (iMainVSCameraInfo = (IMainVSCameraInfo) vSCameraInfoLJIJ.castToOrNull(IMainVSCameraInfo.class)) != null) {
            cameraPaidInfo = iMainVSCameraInfo.getCameraPaidInfo();
        } else {
            cameraPaidInfo = null;
        }
        if (!c07p7PaidLiveUtils.LJII(cameraPaidInfo, null)) {
            C929640aBr c929640aBr = C929640aBr.LIZIZ;
            Pair[] pairArr = new Pair[2];
            StringBuilder sb = StringBuilderCache.get();
            sb.append("camera ");
            if (vSCameraInfoLJIJ != null) {
                str2 = vSCameraInfoLJIJ.cameraIdStr;
            } else {
                str2 = null;
            }
            sb.append(str2);
            sb.append(" no need change stream");
            pairArr[0] = TuplesKt.to(MiPushCommandMessage.KEY_REASON, StringBuilderCache.release(sb));
            pairArr[1] = TuplesKt.to("refresh_scene", ProfileManager.VERSION);
            Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
            Map.Entry entryLIZIZ = KotlinUtilsKt.LIZIZ(C07NN.LIZLLL(this.dataCenter).Bg());
            if (entryLIZIZ != null && (interfaceC1910407Tn8 = (InterfaceC1910407Tn) entryLIZIZ.getValue()) != null && (paidSceneViewEntryPv04 = interfaceC1910407Tn8.Pv0()) != null) {
                strName6 = paidSceneViewEntryPv04.name();
            } else {
                strName6 = null;
            }
            Map.Entry entryLIZIZ2 = KotlinUtilsKt.LIZIZ(C07NN.LIZLLL(this.dataCenter).Bg());
            if (entryLIZIZ2 != null && (interfaceC1910407Tn7 = (InterfaceC1910407Tn) entryLIZIZ2.getValue()) != null && (sceneEnum4 = interfaceC1910407Tn7.getSceneEnum()) != null) {
                strName7 = sceneEnum4.name();
            }
            IPaidLiveTraceMonitor.DefaultImpls.trace$default(c929640aBr, IPaidLiveTraceMonitor.SERVICE.PAIDLIVE_REFRESH_STREAM_FAIL, null, mapMutableMapOf, strName6, strName7, 2, null);
            return;
        }
        if (!getGetFragment().invoke().isResumed() && (iLivePlayerClientSh2 = Sh()) != null && (eventHub4 = iLivePlayerClientSh2.getEventHub()) != null && (stopped4 = eventHub4.getStopped()) != null && Intrinsics.areEqual(stopped4.getValue(), Boolean.TRUE)) {
            ALogger.i("LivePlayer", "switchStreamDataForCamera, fragment is not resumed");
            C929640aBr c929640aBr2 = C929640aBr.LIZIZ;
            Map mapMutableMapOf2 = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(Scene.SCENE_SERVICE, "room-camera"), TuplesKt.to("refresh_scene", ProfileManager.VERSION), TuplesKt.to(MiPushCommandMessage.KEY_REASON, "fragment is not resumed"));
            Map.Entry entryLIZIZ3 = KotlinUtilsKt.LIZIZ(C07NN.LIZLLL(this.dataCenter).Bg());
            if (entryLIZIZ3 != null && (interfaceC1910407Tn6 = (InterfaceC1910407Tn) entryLIZIZ3.getValue()) != null && (paidSceneViewEntryPv03 = interfaceC1910407Tn6.Pv0()) != null) {
                strName5 = paidSceneViewEntryPv03.name();
            } else {
                strName5 = null;
            }
            Map.Entry entryLIZIZ4 = KotlinUtilsKt.LIZIZ(C07NN.LIZLLL(this.dataCenter).Bg());
            if (entryLIZIZ4 != null && (interfaceC1910407Tn5 = (InterfaceC1910407Tn) entryLIZIZ4.getValue()) != null && (sceneEnum3 = interfaceC1910407Tn5.getSceneEnum()) != null) {
                strName7 = sceneEnum3.name();
            }
            IPaidLiveTraceMonitor.DefaultImpls.trace$default(c929640aBr2, IPaidLiveTraceMonitor.SERVICE.PAIDLIVE_REFRESH_STREAM_SUCCESS, null, mapMutableMapOf2, strName5, strName7, 2, null);
            if (iBaseStreamUrl != null) {
                this.a.LJIJJLI(iBaseStreamUrl);
                return;
            }
            return;
        }
        IRoom iRoom = (IRoom) C21248617yr.LIZLLL(IRoom.class);
        iRoom.setBaseStreamUrl(iBaseStreamUrl);
        ILivePlayerClient iLivePlayerClientSh3 = Sh();
        if (iLivePlayerClientSh3 != null && iLivePlayerClientSh3.isPlaying()) {
            z = true;
        } else {
            z = false;
        }
        if (!z && ((iLivePlayerClientSh = Sh()) == null || (eventHub3 = iLivePlayerClientSh.getEventHub()) == null || (stopped3 = eventHub3.getStopped()) == null || !Intrinsics.areEqual(stopped3.getValue(), Boolean.TRUE))) {
            C929640aBr c929640aBr3 = C929640aBr.LIZIZ;
            Map mapMutableMapOf3 = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(Scene.SCENE_SERVICE, "room-camera"), TuplesKt.to("refresh_scene", ProfileManager.VERSION), TuplesKt.to("player_state", "not_playing"), TuplesKt.to("stream_data", iRoom.getCompoundStreamData()));
            Map.Entry entryLIZIZ5 = KotlinUtilsKt.LIZIZ(C07NN.LIZLLL(this.dataCenter).Bg());
            if (entryLIZIZ5 != null && (interfaceC1910407Tn4 = (InterfaceC1910407Tn) entryLIZIZ5.getValue()) != null && (paidSceneViewEntryPv02 = interfaceC1910407Tn4.Pv0()) != null) {
                strName3 = paidSceneViewEntryPv02.name();
            } else {
                strName3 = null;
            }
            Map.Entry entryLIZIZ6 = KotlinUtilsKt.LIZIZ(C07NN.LIZLLL(this.dataCenter).Bg());
            if (entryLIZIZ6 != null && (interfaceC1910407Tn3 = (InterfaceC1910407Tn) entryLIZIZ6.getValue()) != null && (sceneEnum2 = interfaceC1910407Tn3.getSceneEnum()) != null) {
                strName4 = sceneEnum2.name();
            } else {
                strName4 = null;
            }
            IPaidLiveTraceMonitor.DefaultImpls.trace$default(c929640aBr3, IPaidLiveTraceMonitor.SERVICE.PAIDLIVE_REFRESH_STREAM_SUCCESS, null, mapMutableMapOf3, strName3, strName4, 2, null);
            Ah(iBaseStreamUrl, "refresh_paid_stream");
            return;
        }
        ILivePlayerClient iLivePlayerClientSh4 = Sh();
        if (iLivePlayerClientSh4 == null || (eventHub2 = iLivePlayerClientSh4.getEventHub()) == null || (stopped2 = eventHub2.getStopped()) == null || !Intrinsics.areEqual(stopped2.getValue(), Boolean.TRUE)) {
            C07P7 c07p7PaidLiveUtils2 = ((InterfaceC18559078o) ServiceManager.LJIIJ(InterfaceC18559078o.class)).paidLiveUtils();
            ILivePlayerClient iLivePlayerClientSh5 = Sh();
            String compoundStreamData = iRoom.getCompoundStreamData();
            NextLiveData<Boolean> nextLiveData = this.a.LJJI().LJJIJIL;
            Pair[] pairArr2 = new Pair[6];
            String str3 = "0";
            pairArr2[0] = TuplesKt.to("is_preview", "0");
            pairArr2[1] = TuplesKt.to(MiPushCommandMessage.KEY_REASON, "buy_ticket");
            CameraPaidInfo cameraPaidInfoLJIIJJI = C07NN.LIZLLL(this.dataCenter).LIZJ().LJIIJJI(this.dataCenter);
            long j2 = 0;
            if (cameraPaidInfoLJIIJJI != null && (asyncAuthData2 = cameraPaidInfoLJIIJJI.g) != null) {
                j = asyncAuthData2.asyncAuthAB;
            } else {
                j = 0;
            }
            pairArr2[2] = TuplesKt.to("async_auth_ab", String.valueOf(j));
            CameraPaidInfo cameraPaidInfoLJIIJJI2 = C07NN.LIZLLL(this.dataCenter).LIZJ().LJIIJJI(this.dataCenter);
            if (cameraPaidInfoLJIIJJI2 != null && (asyncAuthData = cameraPaidInfoLJIIJJI2.g) != null) {
                j2 = asyncAuthData.needRefreshStream;
            }
            pairArr2[3] = TuplesKt.to("async_auth_operate", String.valueOf(j2));
            if (C07NN.LIZLLL(this.dataCenter).Hg(PaidSceneEnum.ALL)) {
                str3 = ProfileManager.VERSION;
            }
            pairArr2[4] = TuplesKt.to("view_right", str3);
            C07P7 c07p7LIZJ = C07NN.LIZLLL(this.dataCenter).LIZJ();
            if (c07p7LIZJ != null) {
                lValueOf = Long.valueOf(c07p7LIZJ.LJJ(this.dataCenter));
            } else {
                lValueOf = null;
            }
            pairArr2[5] = TuplesKt.to("current_camera_id", String.valueOf(lValueOf));
            c07p7PaidLiveUtils2.LIZIZ(iLivePlayerClientSh5, compoundStreamData, nextLiveData, MapsKt__MapsKt.mutableMapOf(pairArr2), null);
        }
        if (iBaseStreamUrl != null) {
            this.a.LJIJJLI(iBaseStreamUrl);
        }
        C929640aBr c929640aBr4 = C929640aBr.LIZIZ;
        Pair[] pairArr3 = new Pair[4];
        pairArr3[0] = TuplesKt.to(Scene.SCENE_SERVICE, "room-camera");
        pairArr3[1] = TuplesKt.to("refresh_scene", ProfileManager.VERSION);
        pairArr3[2] = TuplesKt.to("stream_data", iRoom.getCompoundStreamData());
        ILivePlayerClient iLivePlayerClientSh6 = Sh();
        if (iLivePlayerClientSh6 != null && (eventHub = iLivePlayerClientSh6.getEventHub()) != null && (stopped = eventHub.getStopped()) != null && Intrinsics.areEqual(stopped.getValue(), Boolean.TRUE)) {
            str = "stopped";
        } else {
            str = "playing";
        }
        pairArr3[3] = TuplesKt.to("player_state", str);
        Map mapMutableMapOf4 = MapsKt__MapsKt.mutableMapOf(pairArr3);
        Map.Entry entryLIZIZ7 = KotlinUtilsKt.LIZIZ(C07NN.LIZLLL(this.dataCenter).Bg());
        if (entryLIZIZ7 != null && (interfaceC1910407Tn2 = (InterfaceC1910407Tn) entryLIZIZ7.getValue()) != null && (paidSceneViewEntryPv0 = interfaceC1910407Tn2.Pv0()) != null) {
            strName = paidSceneViewEntryPv0.name();
        } else {
            strName = null;
        }
        Map.Entry entryLIZIZ8 = KotlinUtilsKt.LIZIZ(C07NN.LIZLLL(this.dataCenter).Bg());
        if (entryLIZIZ8 != null && (interfaceC1910407Tn = (InterfaceC1910407Tn) entryLIZIZ8.getValue()) != null && (sceneEnum = interfaceC1910407Tn.getSceneEnum()) != null) {
            strName2 = sceneEnum.name();
        } else {
            strName2 = null;
        }
        IPaidLiveTraceMonitor.DefaultImpls.trace$default(c929640aBr4, IPaidLiveTraceMonitor.SERVICE.PAIDLIVE_REFRESH_STREAM_SUCCESS, null, mapMutableMapOf4, strName, strName2, 2, null);
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        IMessage iMessage2;
        final InterfaceC1185304dc interfaceC1185304dc;
        VrTransferMessage vrTransferMessage;
        InterfaceC1162204Zt<Room> room;
        Room value;
        ILivePlatformPlayerService iLivePlatformPlayerService;
        VrEffectDownloader vrEffectDownloaderQ;
        Boolean boolValueOf;
        boolean z;
        ViewGroup viewGroup;
        long jLongValue;
        LiveMode streamType;
        LiveMode streamType2;
        if (iMessage instanceof InterfaceC2435609Zn) {
            iMessage2 = iMessage;
        } else {
            iMessage2 = null;
        }
        if (iMessage2 != null && Intrinsics.areEqual(iMessage.getMessageMethod(), "WebcastRoomBackgroundMessage")) {
            IImageModel roomBackground = ((InterfaceC2435609Zn) iMessage).getRoomBackground();
            Room roomLJJJ = this.a.LJJJ();
            if (roomLJJJ != null) {
                streamType = roomLJJJ.getStreamType();
            } else {
                streamType = null;
            }
            if (streamType == LiveMode.SCREEN_RECORD) {
                Room roomLJJJ2 = this.a.LJJJ();
                if (roomLJJJ2 != null) {
                    streamType2 = roomLJJJ2.getStreamType();
                } else {
                    streamType2 = null;
                }
                if (streamType2 == LiveMode.THIRD_PARTY) {
                    HSImageView hSImageView = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.containerView, R.id.video_background);
                    hSImageView.setForeground(hSImageView.getContext().getDrawable(R.color.__res_0x7f062197));
                    LiveImageUtils.LJIJ(hSImageView, roomBackground);
                    wi("update background");
                }
            }
        }
        if (iMessage instanceof InterfaceC1185304dc) {
            interfaceC1185304dc = (InterfaceC1185304dc) iMessage;
        } else {
            interfaceC1185304dc = null;
        }
        if (interfaceC1185304dc != null && Intrinsics.areEqual(iMessage.getMessageMethod(), "WebcastGameBackgroundImageMessage")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("changeBackground room id ");
            sb.append(this.a.LJJJI());
            sb.append(" check msg valid ");
            IImageModel image = interfaceC1185304dc.getImage();
            if (image != null) {
                boolValueOf = Boolean.valueOf(image.isValid());
            } else {
                boolValueOf = null;
            }
            sb.append(boolValueOf);
            ALogger.i("ServerBlur", StringBuilderCache.release(sb));
            IImageModel image2 = interfaceC1185304dc.getImage();
            if (image2 != null && image2.isValid()) {
                z = true;
            } else {
                z = false;
            }
            if (z && this.N == null && C0ZL2.LIZIZ.booleanValue() && this.f6032O != null && (viewGroup = this.containerView) != null) {
                final HSImageView hSImageView2 = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.video_background);
                final HSImageView hSImageView3 = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.containerView, R.id.zrs);
                if (hSImageView2 != null && hSImageView3 != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("changeBackground room id ");
                    sb2.append(this.a.LJJJI());
                    sb2.append("， changeMs:");
                    sb2.append(interfaceC1185304dc.LJ());
                    ALogger.i("ServerBlur", StringBuilderCache.release(sb2));
                    ViewGroup.LayoutParams layoutParams = hSImageView3.getLayoutParams();
                    layoutParams.width = hSImageView2.getWidth();
                    layoutParams.height = hSImageView2.getHeight();
                    Long lLJ = interfaceC1185304dc.LJ();
                    if (lLJ != null) {
                        jLongValue = lLJ.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    final long j = (long) (jLongValue * 0.5f);
                    hSImageView3.setVisibility(8);
                    ImageLoader.LJIIIIZZ(hSImageView3, this.f6032O, new ImageLoadListener() { // from class: X.0ZLu
                        @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                        public final /* synthetic */ void onFailed(IImageModel iImageModel, Exception exc) {
                            ImageLoadListener.CC.$default$onFailed(this, iImageModel, exc);
                        }

                        @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                        public final /* synthetic */ void onFinalImageSet(String str, ImageInfo imageInfo, Animatable animatable) {
                            ImageLoadListener.CC.$default$onFinalImageSet(this, str, imageInfo, animatable);
                        }

                        @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                        public final /* synthetic */ void onImageInfo(ImageInfo imageInfo, boolean z2) {
                            ImageLoadListener.CC.$default$onImageInfo(this, imageInfo, z2);
                        }

                        @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                        public final /* synthetic */ void onStarted(IImageModel iImageModel) {
                            ImageLoadListener.CC.$default$onStarted(iImageModel, this);
                        }

                        @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                        public final void onSuccess(IImageModel iImageModel, int i, int i2, boolean z2) {
                            hSImageView3.setVisibility(0);
                            hSImageView3.setAlpha(1.0f);
                            hSImageView2.setAlpha(0.0f);
                            HSImageView hSImageView4 = hSImageView2;
                            IImageModel image3 = interfaceC1185304dc.getImage();
                            final LivePlayerWidget livePlayerWidget = this;
                            final long j2 = j;
                            final InterfaceC1185304dc interfaceC1185304dc2 = interfaceC1185304dc;
                            final HSImageView hSImageView5 = hSImageView2;
                            final HSImageView hSImageView6 = hSImageView3;
                            ImageLoader.LJIIIIZZ(hSImageView4, image3, new ImageLoadListenerAdapter() { // from class: X.04db
                                @Override // com.bytedance.android.live.core.utils.ImageLoadListenerAdapter
                                public final void onLoadFailed(IImageModel iImageModel2, Exception exc) {
                                    super.onLoadFailed(iImageModel2, exc);
                                    hSImageView5.setVisibility(0);
                                    hSImageView6.setVisibility(8);
                                }

                                @Override // com.bytedance.android.live.core.utils.ImageLoadListenerAdapter
                                public final void onLoadSuccess(IImageModel iImageModel2, int i3, int i4, boolean z3) {
                                    super.onLoadSuccess(iImageModel2, i3, i4, z3);
                                    livePlayerWidget.N = ValueAnimator.ofFloat(1.0f, 0.0f);
                                    ValueAnimator valueAnimator = livePlayerWidget.N;
                                    if (valueAnimator != null) {
                                        valueAnimator.addUpdateListener(new AUListenerS208S0200000_1(hSImageView5, hSImageView6, 2));
                                    }
                                    ValueAnimator valueAnimator2 = livePlayerWidget.N;
                                    if (valueAnimator2 != null) {
                                        valueAnimator2.setDuration(j2);
                                    }
                                    ValueAnimator valueAnimator3 = livePlayerWidget.N;
                                    if (valueAnimator3 != null) {
                                        final HSImageView hSImageView7 = hSImageView5;
                                        final HSImageView hSImageView8 = hSImageView6;
                                        final LivePlayerWidget livePlayerWidget2 = livePlayerWidget;
                                        TimonTransmit.android_animation_Animator_addListener(valueAnimator3, new AnimatorListenerAdapter() { // from class: X.04Wk
                                            public DelegateAnimatorListener _d_p;

                                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                            public final void onAnimationEnd(Animator animation) {
                                                Intrinsics.checkNotNullParameter(animation, "animation");
                                                super.onAnimationEnd(animation);
                                                hSImageView7.setAlpha(1.0f);
                                                hSImageView7.setVisibility(0);
                                                hSImageView8.setAlpha(0.0f);
                                                hSImageView8.setVisibility(8);
                                                livePlayerWidget2.N = null;
                                                StringBuilder sb3 = StringBuilderCache.get();
                                                sb3.append("change background anim done room id ");
                                                sb3.append(livePlayerWidget2.Xh().LJJJI());
                                                ALogger.i("ServerBlur", StringBuilderCache.release(sb3));
                                            }
                                        });
                                    }
                                    livePlayerWidget.f6032O = interfaceC1185304dc2.getImage();
                                    ValueAnimator valueAnimator4 = livePlayerWidget.N;
                                    if (valueAnimator4 != null) {
                                        valueAnimator4.start();
                                    }
                                }
                            });
                        }
                    });
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("changeBackground error room id ");
                    sb3.append(this.a.LJJJI());
                    ALogger.i("ServerBlur", StringBuilderCache.release(sb3));
                }
            } else {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("changeBackground error room id ");
                sb4.append(this.a.LJJJI());
                ALogger.i("ServerBlur", StringBuilderCache.release(sb4));
            }
        }
        if ((iMessage instanceof VrTransferMessage) && (vrTransferMessage = (VrTransferMessage) iMessage) != null && Intrinsics.areEqual(((AbstractC1602990rhu) iMessage).getMessageMethod(), "WebcastVrTransferMessage")) {
            ILivePlayerClient iLivePlayerClientSh = Sh();
            if (iLivePlayerClientSh != null && (iLivePlatformPlayerService = (ILivePlatformPlayerService) ServiceManager.getService(ILivePlatformPlayerService.class)) != null && (vrEffectDownloaderQ = iLivePlatformPlayerService.q()) != null) {
                vrEffectDownloaderQ.LIZJ(iLivePlayerClientSh, String.valueOf(vrTransferMessage.materailId));
            }
            C902420ZLp c902420ZLpBi = bi();
            c902420ZLpBi.LIZJ = vrTransferMessage.materailId;
            String str = vrTransferMessage.materialUrl;
            if (str != null) {
                c902420ZLpBi.LIZLLL = str;
            }
            List<Integer> layerStatusList = vrTransferMessage.getLayerStatusList();
            if (layerStatusList != null) {
                c902420ZLpBi.LJIIIZ = layerStatusList;
            }
            Long l = vrTransferMessage.vrTransferType;
            if (l != null) {
                c902420ZLpBi.LIZ = l.longValue();
            }
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("LivePlayerWidget handleVrTransferMessage message:");
            sb5.append(vrTransferMessage);
            sb5.append(" vrEffectManagerVrEffectInfoOrNew:");
            sb5.append(c902420ZLpBi);
            C0ZZ2.LIZJ("LiveVrEffect", StringBuilderCache.release(sb5));
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
            if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null && Oi(value, c902420ZLpBi, false)) {
                return;
            }
            vh(c902420ZLpBi, false);
        }
    }

    public final void ij(IRoom iRoom) {
        PaidLiveData paidLiveData;
        IBaseStreamUrl streamUrl;
        boolean z;
        long jLongValue;
        Long lValueOf;
        String strName;
        String strName2;
        InterfaceC1910407Tn interfaceC1910407Tn;
        PaidSceneEnum sceneEnum;
        InterfaceC1910407Tn interfaceC1910407Tn2;
        PaidSceneViewEntry paidSceneViewEntryPv0;
        String compoundStreamData;
        Long lNeedRefreshStream;
        Long asyncAuthAB;
        String strName3;
        InterfaceC1910407Tn interfaceC1910407Tn3;
        PaidSceneEnum sceneEnum2;
        InterfaceC1910407Tn interfaceC1910407Tn4;
        PaidSceneViewEntry paidSceneViewEntryPv02;
        String compoundStreamData2;
        IRoomEventHub eventHub;
        MutableLiveData<Boolean> stopped;
        String strName4;
        InterfaceC1910407Tn interfaceC1910407Tn5;
        PaidSceneEnum sceneEnum3;
        InterfaceC1910407Tn interfaceC1910407Tn6;
        PaidSceneViewEntry paidSceneViewEntryPv03;
        String compoundStreamData3;
        ILivePlayerClient iLivePlayerClientSh;
        IRoomEventHub eventHub2;
        MutableLiveData<Boolean> stopped2;
        String strName5;
        InterfaceC1910407Tn interfaceC1910407Tn7;
        PaidSceneEnum sceneEnum4;
        InterfaceC1910407Tn interfaceC1910407Tn8;
        PaidSceneViewEntry paidSceneViewEntryPv04;
        String compoundStreamData4;
        Long lValueOf2;
        String strName6;
        InterfaceC1910407Tn interfaceC1910407Tn9;
        PaidSceneEnum sceneEnum5;
        InterfaceC1910407Tn interfaceC1910407Tn10;
        PaidSceneViewEntry paidSceneViewEntryPv05;
        C07P7 c07p7PaidLiveUtils = ((InterfaceC18559078o) ServiceManager.LJIIJ(InterfaceC18559078o.class)).paidLiveUtils();
        Room roomLJJJ = this.a.LJJJ();
        String compoundStreamData5 = null;
        if (roomLJJJ != null) {
            paidLiveData = roomLJJJ.getPaidLiveData();
        } else {
            paidLiveData = null;
        }
        if (!c07p7PaidLiveUtils.LJIL(paidLiveData, null)) {
            C929640aBr c929640aBr = C929640aBr.LIZIZ;
            Pair[] pairArr = new Pair[2];
            StringBuilder sb = StringBuilderCache.get();
            sb.append("room ");
            Room roomLJJJ2 = this.a.LJJJ();
            if (roomLJJJ2 != null) {
                lValueOf2 = Long.valueOf(roomLJJJ2.getId());
            } else {
                lValueOf2 = null;
            }
            sb.append(lValueOf2);
            sb.append(" no need change stream");
            pairArr[0] = TuplesKt.to(MiPushCommandMessage.KEY_REASON, StringBuilderCache.release(sb));
            pairArr[1] = TuplesKt.to("refresh_scene", ProfileManager.VERSION);
            Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
            Map.Entry entryLIZIZ = KotlinUtilsKt.LIZIZ(C07NN.LIZLLL(this.dataCenter).Bg());
            if (entryLIZIZ != null && (interfaceC1910407Tn10 = (InterfaceC1910407Tn) entryLIZIZ.getValue()) != null && (paidSceneViewEntryPv05 = interfaceC1910407Tn10.Pv0()) != null) {
                strName6 = paidSceneViewEntryPv05.name();
            } else {
                strName6 = null;
            }
            Map.Entry entryLIZIZ2 = KotlinUtilsKt.LIZIZ(C07NN.LIZLLL(this.dataCenter).Bg());
            if (entryLIZIZ2 != null && (interfaceC1910407Tn9 = (InterfaceC1910407Tn) entryLIZIZ2.getValue()) != null && (sceneEnum5 = interfaceC1910407Tn9.getSceneEnum()) != null) {
                compoundStreamData5 = sceneEnum5.name();
            }
            IPaidLiveTraceMonitor.DefaultImpls.trace$default(c929640aBr, IPaidLiveTraceMonitor.SERVICE.PAIDLIVE_REFRESH_STREAM_FAIL, null, mapMutableMapOf, strName6, compoundStreamData5, 2, null);
            return;
        }
        if (iRoom != null) {
            streamUrl = iRoom.getStreamUrl();
        } else {
            streamUrl = null;
        }
        String str = "";
        if (!getGetFragment().invoke().isResumed() && (iLivePlayerClientSh = Sh()) != null && (eventHub2 = iLivePlayerClientSh.getEventHub()) != null && (stopped2 = eventHub2.getStopped()) != null && Intrinsics.areEqual(stopped2.getValue(), Boolean.TRUE)) {
            ALogger.i("PaidLiveTraceMonitorPaidRefreshStreamAbility", "switchStreamDataForRoom, fragment is not resumed");
            C929640aBr c929640aBr2 = C929640aBr.LIZIZ;
            Pair[] pairArr2 = new Pair[4];
            pairArr2[0] = TuplesKt.to(Scene.SCENE_SERVICE, "room-background");
            pairArr2[1] = TuplesKt.to("refresh_scene", ProfileManager.VERSION);
            if (iRoom != null && (compoundStreamData4 = iRoom.getCompoundStreamData()) != null) {
                str = compoundStreamData4;
            }
            pairArr2[2] = TuplesKt.to("stream_data", str);
            pairArr2[3] = TuplesKt.to(MiPushCommandMessage.KEY_REASON, "fragment is not resumed, update room data");
            Map mapMutableMapOf2 = MapsKt__MapsKt.mutableMapOf(pairArr2);
            Map.Entry entryLIZIZ3 = KotlinUtilsKt.LIZIZ(C07NN.LIZLLL(this.dataCenter).Bg());
            if (entryLIZIZ3 != null && (interfaceC1910407Tn8 = (InterfaceC1910407Tn) entryLIZIZ3.getValue()) != null && (paidSceneViewEntryPv04 = interfaceC1910407Tn8.Pv0()) != null) {
                strName5 = paidSceneViewEntryPv04.name();
            } else {
                strName5 = null;
            }
            Map.Entry entryLIZIZ4 = KotlinUtilsKt.LIZIZ(C07NN.LIZLLL(this.dataCenter).Bg());
            if (entryLIZIZ4 != null && (interfaceC1910407Tn7 = (InterfaceC1910407Tn) entryLIZIZ4.getValue()) != null && (sceneEnum4 = interfaceC1910407Tn7.getSceneEnum()) != null) {
                compoundStreamData5 = sceneEnum4.name();
            }
            IPaidLiveTraceMonitor.DefaultImpls.trace$default(c929640aBr2, IPaidLiveTraceMonitor.SERVICE.PAIDLIVE_REFRESH_STREAM_SUCCESS, null, mapMutableMapOf2, strName5, compoundStreamData5, 2, null);
            if (iRoom != null) {
                mj(iRoom);
                return;
            }
            return;
        }
        ILivePlayerClient iLivePlayerClientSh2 = Sh();
        if (iLivePlayerClientSh2 != null && (eventHub = iLivePlayerClientSh2.getEventHub()) != null && (stopped = eventHub.getStopped()) != null && Intrinsics.areEqual(stopped.getValue(), Boolean.TRUE)) {
            if (iRoom != null) {
                mj(iRoom);
            }
            C929640aBr c929640aBr3 = C929640aBr.LIZIZ;
            Pair[] pairArr3 = new Pair[4];
            pairArr3[0] = TuplesKt.to(Scene.SCENE_SERVICE, "room-stopped");
            pairArr3[1] = TuplesKt.to("refresh_scene", ProfileManager.VERSION);
            if (iRoom != null && (compoundStreamData3 = iRoom.getCompoundStreamData()) != null) {
                str = compoundStreamData3;
            }
            pairArr3[2] = TuplesKt.to("stream_data", str);
            pairArr3[3] = TuplesKt.to(MiPushCommandMessage.KEY_REASON, "player is stopped, only update room data");
            Map mapMutableMapOf3 = MapsKt__MapsKt.mutableMapOf(pairArr3);
            Map.Entry entryLIZIZ5 = KotlinUtilsKt.LIZIZ(C07NN.LIZLLL(this.dataCenter).Bg());
            if (entryLIZIZ5 != null && (interfaceC1910407Tn6 = (InterfaceC1910407Tn) entryLIZIZ5.getValue()) != null && (paidSceneViewEntryPv03 = interfaceC1910407Tn6.Pv0()) != null) {
                strName4 = paidSceneViewEntryPv03.name();
            } else {
                strName4 = null;
            }
            Map.Entry entryLIZIZ6 = KotlinUtilsKt.LIZIZ(C07NN.LIZLLL(this.dataCenter).Bg());
            if (entryLIZIZ6 != null && (interfaceC1910407Tn5 = (InterfaceC1910407Tn) entryLIZIZ6.getValue()) != null && (sceneEnum3 = interfaceC1910407Tn5.getSceneEnum()) != null) {
                compoundStreamData5 = sceneEnum3.name();
            }
            IPaidLiveTraceMonitor.DefaultImpls.trace$default(c929640aBr3, IPaidLiveTraceMonitor.SERVICE.PAIDLIVE_REFRESH_STREAM_SUCCESS, null, mapMutableMapOf3, strName4, compoundStreamData5, 2, null);
            return;
        }
        ILivePlayerClient iLivePlayerClientSh3 = Sh();
        if (iLivePlayerClientSh3 != null && iLivePlayerClientSh3.isPlaying()) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            if (iRoom != null) {
                mj(iRoom);
            }
            C929640aBr c929640aBr4 = C929640aBr.LIZIZ;
            Pair[] pairArr4 = new Pair[4];
            pairArr4[0] = TuplesKt.to(Scene.SCENE_SERVICE, "room-not-playing");
            pairArr4[1] = TuplesKt.to("refresh_scene", ProfileManager.VERSION);
            pairArr4[2] = TuplesKt.to("player_state", "not_playing");
            if (iRoom != null && (compoundStreamData2 = iRoom.getCompoundStreamData()) != null) {
                str = compoundStreamData2;
            }
            pairArr4[3] = TuplesKt.to("stream_data", str);
            Map mapMutableMapOf4 = MapsKt__MapsKt.mutableMapOf(pairArr4);
            Map.Entry entryLIZIZ7 = KotlinUtilsKt.LIZIZ(C07NN.LIZLLL(this.dataCenter).Bg());
            if (entryLIZIZ7 != null && (interfaceC1910407Tn4 = (InterfaceC1910407Tn) entryLIZIZ7.getValue()) != null && (paidSceneViewEntryPv02 = interfaceC1910407Tn4.Pv0()) != null) {
                strName3 = paidSceneViewEntryPv02.name();
            } else {
                strName3 = null;
            }
            Map.Entry entryLIZIZ8 = KotlinUtilsKt.LIZIZ(C07NN.LIZLLL(this.dataCenter).Bg());
            if (entryLIZIZ8 != null && (interfaceC1910407Tn3 = (InterfaceC1910407Tn) entryLIZIZ8.getValue()) != null && (sceneEnum2 = interfaceC1910407Tn3.getSceneEnum()) != null) {
                compoundStreamData5 = sceneEnum2.name();
            }
            IPaidLiveTraceMonitor.DefaultImpls.trace$default(c929640aBr4, IPaidLiveTraceMonitor.SERVICE.PAIDLIVE_REFRESH_STREAM_SUCCESS, null, mapMutableMapOf4, strName3, compoundStreamData5, 2, null);
            Ah(streamUrl, "refresh_paid_stream");
            C07U5 c07u5Rg = C07NN.LIZLLL(this.dataCenter).rg(PaidSceneEnum.PAID_ROOM);
            if (c07u5Rg != null) {
                c07u5Rg.s = new Pair<>("start_pull", Long.valueOf(System.currentTimeMillis()));
                return;
            }
            return;
        }
        if (iRoom != null) {
            mj(iRoom);
        }
        C07P7 c07p7PaidLiveUtils2 = ((InterfaceC18559078o) ServiceManager.LJIIJ(InterfaceC18559078o.class)).paidLiveUtils();
        ILivePlayerClient iLivePlayerClientSh4 = Sh();
        if (iRoom != null) {
            compoundStreamData5 = iRoom.getCompoundStreamData();
        }
        NextLiveData<Boolean> nextLiveData = this.a.LJJI().LJJIJIL;
        Pair[] pairArr5 = new Pair[6];
        String str2 = "0";
        pairArr5[0] = TuplesKt.to("is_preview", "0");
        pairArr5[1] = TuplesKt.to(MiPushCommandMessage.KEY_REASON, "buy_ticket");
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        IPaidLiveData paidLiveData2 = DataCenterMiddlewareExKt.middlewareRoom(dataCenter).getPaidLiveData();
        long jLongValue2 = 0;
        if (paidLiveData2 != null && (asyncAuthAB = paidLiveData2.getAsyncAuthAB()) != null) {
            jLongValue = asyncAuthAB.longValue();
        } else {
            jLongValue = 0;
        }
        pairArr5[2] = TuplesKt.to("async_auth_ab", String.valueOf(jLongValue));
        DataCenter dataCenter2 = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter2, "dataCenter");
        IPaidLiveData paidLiveData3 = DataCenterMiddlewareExKt.middlewareRoom(dataCenter2).getPaidLiveData();
        if (paidLiveData3 != null && (lNeedRefreshStream = paidLiveData3.needRefreshStream()) != null) {
            jLongValue2 = lNeedRefreshStream.longValue();
        }
        pairArr5[3] = TuplesKt.to("async_auth_operate", String.valueOf(jLongValue2));
        if (C07NN.LIZLLL(this.dataCenter).Hg(PaidSceneEnum.ALL)) {
            str2 = ProfileManager.VERSION;
        }
        pairArr5[4] = TuplesKt.to("view_right", str2);
        C07P7 c07p7LIZJ = C07NN.LIZLLL(this.dataCenter).LIZJ();
        if (c07p7LIZJ != null) {
            lValueOf = Long.valueOf(c07p7LIZJ.LJJ(this.dataCenter));
        } else {
            lValueOf = null;
        }
        pairArr5[5] = TuplesKt.to("current_camera_id", String.valueOf(lValueOf));
        c07p7PaidLiveUtils2.LIZIZ(iLivePlayerClientSh4, compoundStreamData5, nextLiveData, MapsKt__MapsKt.mutableMapOf(pairArr5), null);
        C929640aBr c929640aBr5 = C929640aBr.LIZIZ;
        Pair[] pairArr6 = new Pair[4];
        pairArr6[0] = TuplesKt.to(Scene.SCENE_SERVICE, "room-playing");
        pairArr6[1] = TuplesKt.to("refresh_scene", ProfileManager.VERSION);
        pairArr6[2] = TuplesKt.to("player_state", "playing");
        if (iRoom != null && (compoundStreamData = iRoom.getCompoundStreamData()) != null) {
            str = compoundStreamData;
        }
        pairArr6[3] = TuplesKt.to("stream_data", str);
        Map mapMutableMapOf5 = MapsKt__MapsKt.mutableMapOf(pairArr6);
        Map.Entry entryLIZIZ9 = KotlinUtilsKt.LIZIZ(C07NN.LIZLLL(this.dataCenter).Bg());
        if (entryLIZIZ9 != null && (interfaceC1910407Tn2 = (InterfaceC1910407Tn) entryLIZIZ9.getValue()) != null && (paidSceneViewEntryPv0 = interfaceC1910407Tn2.Pv0()) != null) {
            strName = paidSceneViewEntryPv0.name();
        } else {
            strName = null;
        }
        Map.Entry entryLIZIZ10 = KotlinUtilsKt.LIZIZ(C07NN.LIZLLL(this.dataCenter).Bg());
        if (entryLIZIZ10 != null && (interfaceC1910407Tn = (InterfaceC1910407Tn) entryLIZIZ10.getValue()) != null && (sceneEnum = interfaceC1910407Tn.getSceneEnum()) != null) {
            strName2 = sceneEnum.name();
        } else {
            strName2 = null;
        }
        IPaidLiveTraceMonitor.DefaultImpls.trace$default(c929640aBr5, IPaidLiveTraceMonitor.SERVICE.PAIDLIVE_REFRESH_STREAM_SUCCESS, null, mapMutableMapOf5, strName, strName2, 2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:224:0x040b  */
    @Override // com.bytedance.ies.sdk.widgets.Widget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onConfigurationChanged(android.content.res.Configuration r18) {
        /*
            Method dump skipped, instructions count: 1236
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.platformplayer.layout.LivePlayerWidget.onConfigurationChanged(android.content.res.Configuration):void");
    }

    @Override // com.bytedance.android.live.platformplayer.widget.ILivePlayerWidget
    public final void changeCameraStream(VSCameraInfo vSCameraInfo, boolean z) {
        zh(vSCameraInfo, z);
    }

    public static String gi(String str, ChangeCameraStreamEvent changeCameraStreamEvent) {
        if (changeCameraStreamEvent.getCameraType() != 0 || changeCameraStreamEvent.getCameraScene() != 1 || !LIVE_VR_CAMERA_REPLACE.INSTANCE.getValue().booleanValue() || !StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "\\\"vr2d\\\":\\\"1\\\"", false, 2, (Object) null)) {
            return str;
        }
        return StringsKt__StringsJVMKt.replace$default(str, "\\\"ContentType\\\":1", "\\\"ContentType\\\":0", false, 4, (Object) null);
    }

    public static final void nj(IRoom iRoom, IRoom iRoom2) {
        C0ABD asyncAuthData;
        long jLongValue;
        Long keepAliveTime;
        iRoom2.setBaseStreamUrl(iRoom.getStreamUrl());
        IPaidLiveData paidLiveData = iRoom2.getPaidLiveData();
        if (paidLiveData != null && (asyncAuthData = paidLiveData.getAsyncAuthData()) != null) {
            IPaidLiveData paidLiveData2 = iRoom.getPaidLiveData();
            if (paidLiveData2 != null && (keepAliveTime = paidLiveData2.getKeepAliveTime()) != null) {
                jLongValue = keepAliveTime.longValue();
            } else {
                jLongValue = 0;
            }
            asyncAuthData.setKeepAliveTime(jLongValue);
        }
    }

    @Override // com.bytedance.android.live.platformplayer.widget.ILivePlayerWidget
    public final void resizeVideoView(int i, String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (new SettingKey<Boolean>() { // from class: X.080J
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue()) {
            Vi(getPlayerView().getWidth(), getPlayerView().getHeight(), reason, null);
        } else {
            Vi(i, -1, reason, null);
        }
    }

    @Override // com.bytedance.android.live.platformplayer.widget.ILivePlayerWidget
    public final void updatePlayerView(AbsLivePlayerView playerView, String from) {
        Intrinsics.checkNotNullParameter(playerView, "playerView");
        Intrinsics.checkNotNullParameter(from, "from");
        this.d = playerView;
        C0ZOV c0zov = this.L0;
        if (c0zov != null) {
            this.H0 = new C0ZM4(playerView.getRenderView());
            c0zov.reset();
            C0ZM4 c0zm4 = this.H0;
            Intrinsics.checkNotNull(c0zm4);
            c0zov.init(c0zm4);
            lj(this, from, 0, 0, null, null, 30);
        }
    }

    public static String Yh(StreamUrl streamUrl, String str) {
        boolean z;
        String streamData;
        LiveCoreSDKData.PullData pullData;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        LiveCoreSDKData liveCoreSDKData = streamUrl.getLiveCoreSDKData();
        if (liveCoreSDKData == null || (pullData = liveCoreSDKData.getPullData()) == null || (streamData = pullData.getStreamData()) == null) {
            streamData = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getStreamDataFromAllPullDatas, liveCoreSDKDataPullDataStreamData:");
        sb.append(streamData);
        sb.append(", pullDatas:");
        sb.append(streamUrl.pullDatas);
        C0ZZ2.LIZJ("LivePlayer", StringBuilderCache.release(sb));
        if (StringsKt__StringsKt.contains$default((CharSequence) streamData, (CharSequence) str, false, 2, (Object) null)) {
            return streamData;
        }
        return streamUrl.getMultiStreamDataFromPullDatas(str);
    }

    public final boolean Dh(int i, int i2) {
        ILandSlideService iLandSlideService = (ILandSlideService) Wh(ILandSlideService.class);
        if (iLandSlideService != null && iLandSlideService.isSlideAble()) {
            if (i == 0 || i2 == 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("checkSizeErrorInLandscape w:");
                sb.append(i);
                sb.append("，h:");
                sb.append(i2);
                sb.append("，room:");
                sb.append(this.a.LJJJI());
                ALogger.e("LivePlayerWidget", StringBuilderCache.release(sb));
                return true;
            }
            return false;
        }
        return false;
    }

    public final void Hh(boolean z, ILivePlayerExtraRenderController iLivePlayerExtraRenderController) {
        User owner;
        Context context = this.context;
        if (context == null) {
            return;
        }
        HSImageView hSImageView = new HSImageView(context);
        if (!z && !PadConfigUtils.LIZJ()) {
            Room roomLJJJ = this.a.LJJJ();
            if (roomLJJJ != null) {
                ImageModel cover = roomLJJJ.getCover();
                if (cover == null && ((owner = roomLJJJ.getOwner()) == null || (cover = owner.getAvatarLarge()) == null)) {
                    return;
                }
                hSImageView.setForeground(ContextCompat.getDrawable(context, R.color.__res_0x7f062195));
                ImageLoader.LJIIIZ(hSImageView, cover, new LiveBlurProcessorV2(5));
            } else {
                return;
            }
        } else {
            hSImageView.setForeground(ContextCompat.getDrawable(context, R.color.__res_0x7f062196));
        }
        iLivePlayerExtraRenderController.LJIIJ(hSImageView);
    }

    public final void jj(HSImageView hSImageView, int i) {
        Drawable drawable = null;
        if (Ci()) {
            String str = this.y;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateForeground set foreground gone, roomId = ");
            sb.append(this.a.LJJJI());
            ALogger.d(str, StringBuilderCache.release(sb));
            if (hSImageView != null) {
                hSImageView.setForeground(null);
                return;
            }
            return;
        }
        String str2 = this.y;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("updateForeground set foreground visible, roomId = ");
        sb2.append(this.a.LJJJI());
        ALogger.d(str2, StringBuilderCache.release(sb2));
        if (hSImageView != null) {
            Context context = hSImageView.getContext();
            if (context != null) {
                drawable = context.getDrawable(i);
            }
            hSImageView.setForeground(drawable);
        }
    }

    public final void vh(C902420ZLp c902420ZLp, boolean z) {
        ILivePlayerClient iLivePlayerClientSh;
        VrEffectDownloader vrEffectDownloaderQ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LivePlayerWidget applyVrEffectInfo info:");
        sb.append(c902420ZLp);
        sb.append(", disableConfigCover:");
        sb.append(z);
        C0ZZ2.LIZJ("LiveVrEffect", StringBuilderCache.release(sb));
        if (c902420ZLp.LIZ > 0 && (iLivePlayerClientSh = Sh()) != null) {
            ILivePlatformPlayerService iLivePlatformPlayerService = (ILivePlatformPlayerService) ServiceManager.getService(ILivePlatformPlayerService.class);
            if (iLivePlatformPlayerService != null && (vrEffectDownloaderQ = iLivePlatformPlayerService.q()) != null) {
                vrEffectDownloaderQ.LIZIZ(iLivePlayerClientSh, c902420ZLp);
            }
            iLivePlayerClientSh.applyVrEffect(c902420ZLp, z);
        }
    }

    public final void Kg(int i, int i2) {
        ILivePlayerClient iLivePlayerClientSh;
        InterfaceC902130ZKm interfaceC902130ZKmSharedDataManager;
        Object objLIZIZ;
        ImageView imageView;
        InterfaceC902130ZKm interfaceC902130ZKmSharedDataManager2;
        C903150ZOk c903150ZOk;
        C0ZP7 c0zp7LIZ;
        AbsLivePlayerView playerView;
        if (zi(Jh(null))) {
            if (this.q.booleanValue() && (playerView = getPlayerView()) != null) {
                TimonTransmit.android_view_View_post(playerView, new Runnable() { // from class: X.0ZKa
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.Ih();
                    }
                });
                return;
            }
            return;
        }
        lj(this, "addFrameViewNew", 0, 0, null, null, 30);
        this.D = new ImageView(this.context);
        C0ZM4 c0zm4 = this.H0;
        if (c0zm4 != null) {
            if (c0zm4.LJIILIIL == 6 && Nh() != null && Nh().getEnable() && Nh().getEnterRoomOptEnable() && (c903150ZOk = c0zm4.LJIILJJIL) != null && (c0zp7LIZ = C0ZM7.LIZ(c903150ZOk, i, i2)) != null) {
                i = c0zp7LIZ.LIZIZ;
                i2 = c0zp7LIZ.LIZJ;
            }
            if (this.k && (iLivePlayerClientSh = Sh()) != null && (interfaceC902130ZKmSharedDataManager = iLivePlayerClientSh.sharedDataManager()) != null && (objLIZIZ = interfaceC902130ZKmSharedDataManager.LIZIZ("disable_frame_view")) != null && (objLIZIZ instanceof Boolean)) {
                ILivePlayerClient iLivePlayerClientSh2 = Sh();
                if (iLivePlayerClientSh2 != null && (interfaceC902130ZKmSharedDataManager2 = iLivePlayerClientSh2.sharedDataManager()) != null) {
                    interfaceC902130ZKmSharedDataManager2.LIZJ("disable_frame_view");
                }
                if (((Boolean) objLIZIZ).booleanValue() && (imageView = this.D) != null) {
                    imageView.setVisibility(4);
                }
            }
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i, i2);
            layoutParams.gravity = c0zm4.LJIIL;
            layoutParams.rightMargin = c0zm4.LJII;
            layoutParams.bottomMargin = c0zm4.LJI;
            layoutParams.leftMargin = c0zm4.LJFF;
            layoutParams.topMargin = c0zm4.LJ;
            ImageView imageView2 = this.D;
            if (imageView2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView2, layoutParams);
            }
            ImageView imageView3 = this.D;
            if (imageView3 != null) {
                imageView3.setScaleType(ImageView.ScaleType.CENTER_CROP);
            }
            ImageView imageView4 = this.D;
            if (imageView4 != null) {
                imageView4.setImageBitmap(this.E);
            }
            getPlayerView().addView(this.D);
        }
    }

    public final void Pi(String str, boolean z) {
        IRenderView renderView;
        IRenderView renderView2;
        IRenderView renderView3;
        ILivePlayerClient currentClient = LivePlatformPlayerManager.getCurrentClient();
        if (currentClient != null) {
            AbsLivePlayerView playerView = getPlayerView();
            if ((playerView instanceof LivePlayerView) && playerView != null && (renderView3 = playerView.getRenderView()) != null) {
                renderView3.setVrStyle(10000);
            }
            if (Intrinsics.areEqual(getPlayerView().getRenderView(), currentClient.getRenderView()) && currentClient.isVrLive()) {
                boolean z2 = true;
                if (str != null && str.length() > 0) {
                    getPlayerView().getRenderView().setVrMode(currentClient.checkSeiRawForVrMode(str));
                }
                if (VrUtils.LJ()) {
                    AbsLivePlayerView playerView2 = getPlayerView();
                    if ((playerView2 instanceof LivePlayerView) && playerView2 != null && (renderView2 = playerView2.getRenderView()) != null) {
                        renderView2.setVrStyle(BuildConfig.VERSION_CODE);
                    }
                    IRenderView renderView4 = currentClient.getRenderView();
                    if (renderView4 != null) {
                        if (z) {
                            z2 = false;
                        }
                        renderView4.setCurrentLandscape(z2);
                        return;
                    }
                    return;
                }
                AbsLivePlayerView playerView3 = getPlayerView();
                if (!(playerView3 instanceof LivePlayerView) || playerView3 == null || (renderView = playerView3.getRenderView()) == null) {
                    return;
                }
                renderView.setVrStyle(10001);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.Pair<X.C903150ZOk, X.C0ZP7> Vh(int r7, int r8) {
        /*
            r6 = this;
            X.0ZKL r0 = r6.a
            com.bytedance.android.livesdkapi.depend.model.live.StreamUrl r0 = r0.LJJJJZ
            r5 = 0
            if (r0 == 0) goto Lfe
            com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData r0 = r0.getLiveCoreSDKData()
            if (r0 == 0) goto Lfe
            com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData$PullData r0 = r0.getPullData()
            if (r0 == 0) goto Lfe
            com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData$Display r3 = r0.getDisplay()
            if (r3 == 0) goto Lfe
            com.bytedance.android.livesdkapi.model.com.bytedance.android.livesdk.config.GameLivePlayerDisplayRatioConfig r0 = r6.Nh()
            r4 = 1
            if (r0 == 0) goto Lb8
            com.bytedance.android.livesdkapi.model.com.bytedance.android.livesdk.config.GameLivePlayerDisplayRatioConfig r0 = r6.Nh()
            boolean r0 = r0.getEnable()
            if (r0 == 0) goto Lb8
            com.bytedance.android.livesdkapi.model.com.bytedance.android.livesdk.config.GameLivePlayerDisplayRatioConfig r0 = r6.Nh()
            boolean r0 = r0.getSwitch()
            if (r0 != 0) goto L35
            return r5
        L35:
            X.0ZKL r0 = r6.a
            com.bytedance.android.livesdkapi.depend.model.live.LiveMode r0 = r0.LJIILLIIL
            int[] r1 = X.C1137404Qf.LIZ
            int r0 = r0.ordinal()
            r1 = r1[r0]
            if (r1 == r4) goto L9d
            r0 = 2
            if (r1 != r0) goto Lb7
            com.bytedance.android.livesdkapi.model.com.bytedance.android.livesdk.config.GameLivePlayerDisplayRatioConfig r0 = r6.Nh()
            java.util.List r1 = r0.getSupportRoomScene()
            if (r1 == 0) goto Lb7
            com.bytedance.android.livesdkapi.model.com.bytedance.android.livesdk.config.GameLivePlayerDisplayRatioConfig$DisplayRoomScene r0 = com.bytedance.android.livesdkapi.model.com.bytedance.android.livesdk.config.GameLivePlayerDisplayRatioConfig.DisplayRoomScene.SCENE_ROOM_THIRD
            int r0 = r0.getValue()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            boolean r0 = r1.contains(r0)
        L5e:
            if (r0 == 0) goto Lb7
            com.bytedance.android.livesdkapi.model.com.bytedance.android.livesdk.config.GameLivePlayerDisplayRatioConfig r0 = r6.Nh()
            if (r0 == 0) goto Lb6
            java.util.List r0 = r0.getSupportRatio()
            if (r0 == 0) goto Lb6
            java.util.Iterator r4 = r0.iterator()
        L70:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto Lb6
            java.lang.Object r2 = r4.next()
            com.bytedance.android.livesdkapi.model.com.bytedance.android.livesdk.config.GameLivePlayerDisplayRatioConfig$SupportRatio r2 = (com.bytedance.android.livesdkapi.model.com.bytedance.android.livesdk.config.GameLivePlayerDisplayRatioConfig.SupportRatio) r2
            int r1 = r2.getRatioWidth()
            int r0 = r3.scaleWidth
            if (r1 != r0) goto L70
            int r1 = r2.getRatioHeight()
            int r0 = r3.scaleHeight
            if (r1 != r0) goto L70
            int r0 = r3.scaleWidth
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            int r0 = r3.scaleHeight
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            kotlin.Pair r0 = X.C0ZM7.LIZJ(r7, r8, r1, r0)
            return r0
        L9d:
            com.bytedance.android.livesdkapi.model.com.bytedance.android.livesdk.config.GameLivePlayerDisplayRatioConfig r0 = r6.Nh()
            java.util.List r1 = r0.getSupportRoomScene()
            if (r1 == 0) goto Lb7
            com.bytedance.android.livesdkapi.model.com.bytedance.android.livesdk.config.GameLivePlayerDisplayRatioConfig$DisplayRoomScene r0 = com.bytedance.android.livesdkapi.model.com.bytedance.android.livesdk.config.GameLivePlayerDisplayRatioConfig.DisplayRoomScene.SCENE_ROOM_SCREEN_RECORD
            int r0 = r0.getValue()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            boolean r0 = r1.contains(r0)
            goto L5e
        Lb6:
            return r5
        Lb7:
            return r5
        Lb8:
            X.0ZKL r0 = r6.a
            com.bytedance.android.livesdkapi.depend.model.live.LiveMode r2 = r0.LJIILLIIL
            com.bytedance.android.livesdkapi.depend.model.live.LiveMode r0 = com.bytedance.android.livesdkapi.depend.model.live.LiveMode.SCREEN_RECORD
            if (r2 != r0) goto Ld7
            r1 = 1
        Lc1:
            com.bytedance.android.livesdkapi.depend.model.live.LiveMode r0 = com.bytedance.android.livesdkapi.depend.model.live.LiveMode.THIRD_PARTY
            if (r2 == r0) goto Lc6
            r4 = 0
        Lc6:
            if (r1 == 0) goto Ld9
            X.0ZLK r0 = X.C0ZLK.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto Ld9
            return r5
        Ld7:
            r1 = 0
            goto Lc1
        Ld9:
            if (r4 == 0) goto Lea
            X.0ZLE r0 = X.C0ZLE.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto Led
            return r5
        Lea:
            if (r1 != 0) goto Led
            return r5
        Led:
            int r0 = r3.scaleWidth
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            int r0 = r3.scaleHeight
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            kotlin.Pair r0 = X.C0ZM7.LIZJ(r7, r8, r1, r0)
            return r0
        Lfe:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.platformplayer.layout.LivePlayerWidget.Vh(int, int):kotlin.Pair");
    }

    public final void Zi(String str, boolean z) {
        boolean z2;
        Object obj;
        Object value = this.S.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        if (((Boolean) value).booleanValue()) {
            return;
        }
        IPlayerWidgetContainerFragment iPlayerWidgetContainerFragmentInvoke = getGetFragment().invoke();
        if (!iPlayerWidgetContainerFragmentInvoke.isUserVisible() && iPlayerWidgetContainerFragmentInvoke.isHide()) {
            z2 = false;
        } else {
            z2 = true;
        }
        String str2 = "show";
        if (z2) {
            Pair[] pairArr = new Pair[3];
            pairArr[0] = TuplesKt.to("event_name", "liveplay_background_status");
            pairArr[1] = TuplesKt.to("view_bg_reason", str);
            if (z) {
                obj = "show";
            } else {
                obj = "hide";
            }
            pairArr[2] = TuplesKt.to("view_status", obj);
            LiveTraceLogger.inst().LIZIZ("ttlive_room", MapsKt__MapsKt.mapOf(pairArr));
        }
        Pair[] pairArr2 = new Pair[3];
        if (!z) {
            str2 = "hide";
        }
        pairArr2[0] = TuplesKt.to("bg_status", str2);
        pairArr2[1] = TuplesKt.to("bg_reason", str);
        pairArr2[2] = TuplesKt.to("bg_illegal", String.valueOf(this.a.LJIIIZ));
        MiddlewareLiveLogger.inst().sendLog("liveplay_background_monitor", MapsKt__MapsKt.mapOf(pairArr2), new Object[0]);
    }

    public final void zh(VSCameraInfo vSCameraInfo, boolean z) {
        long j;
        IRoomEventHub eventHub;
        MutableLiveData<Boolean> playComplete;
        LivePlayerView livePlayerView;
        AbsLivePlayerView playerView = getPlayerView();
        if ((playerView instanceof LivePlayerView) && (livePlayerView = (LivePlayerView) playerView) != null) {
            livePlayerView.disableDelayStopOrRelease();
        }
        ILivePlayerClient iLivePlayerClientSh = Sh();
        if (iLivePlayerClientSh != null) {
            iLivePlayerClientSh.stop();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changeStreamInternal(), change to sub camera: ");
        sb.append(z);
        ALogger.i("LivePlayer", StringBuilderCache.release(sb));
        ILivePlayerClient iLivePlayerClientSh2 = Sh();
        if (iLivePlayerClientSh2 != null && (eventHub = iLivePlayerClientSh2.getEventHub()) != null && (playComplete = eventHub.getPlayComplete()) != null) {
            if (z) {
                C0ZKL c0zkl = this.a;
                c0zkl.LJLJJL = vSCameraInfo;
                playComplete.observe(this, c0zkl.LJJIJIL());
            } else {
                C0ZKL c0zkl2 = this.a;
                c0zkl2.LJLJJL = null;
                playComplete.removeObserver(c0zkl2.LJJIJIL());
            }
        }
        this.a.LJIL(vSCameraInfo);
        ILivePlayerClient iLivePlayerClientSh3 = Sh();
        if (iLivePlayerClientSh3 != null) {
            IPlayerFeature.LIZ.getClass();
            iLivePlayerClientSh3.registerPlayerFeature(IPlayerFeature.Companion.LIZIZ("multi_camera_switch"));
        }
        IRoomEngine iRoomEngineInvoke = getRoomEngine().invoke();
        if (iRoomEngineInvoke != null) {
            iRoomEngineInvoke.startPullStreamV2("change_camera_stream", false);
        }
        C07PA c07paLIZJ = C07NN.LIZJ(this.a.LJJJ());
        if (vSCameraInfo != null) {
            j = vSCameraInfo.cameraId;
        } else {
            j = 0;
        }
        c07paLIZJ.Ze(j);
        ej();
    }

    public final void Ah(IBaseStreamUrl iBaseStreamUrl, String str) {
        long jLongValue;
        Long lNeedRefreshStream;
        Long asyncAuthAB;
        LivePlayerView livePlayerView;
        if (iBaseStreamUrl == null) {
            return;
        }
        AbsLivePlayerView playerView = getPlayerView();
        if ((playerView instanceof LivePlayerView) && (livePlayerView = (LivePlayerView) playerView) != null) {
            livePlayerView.disableDelayStopOrRelease();
        }
        ILivePlayerClient iLivePlayerClientSh = Sh();
        if (iLivePlayerClientSh != null) {
            iLivePlayerClientSh.stop();
        }
        this.a.LJIJJLI(iBaseStreamUrl);
        ILivePlayerClient iLivePlayerClientSh2 = Sh();
        if (iLivePlayerClientSh2 != null) {
            IPlayerFeature.LIZ.getClass();
            iLivePlayerClientSh2.registerPlayerFeature(IPlayerFeature.Companion.LIZIZ(str));
        }
        IRoomEngine iRoomEngineInvoke = getRoomEngine().invoke();
        if (iRoomEngineInvoke != null) {
            iRoomEngineInvoke.startPullStreamV2(str, false);
        }
        if (Intrinsics.areEqual(str, "refresh_paid_stream")) {
            MiddlewareLiveLogger middlewareLiveLoggerInst = MiddlewareLiveLogger.inst();
            Pair[] pairArr = new Pair[7];
            String str2 = "0";
            pairArr[0] = TuplesKt.to("is_preview", "0");
            pairArr[1] = TuplesKt.to(MiPushCommandMessage.KEY_REASON, "buy_ticket");
            pairArr[2] = TuplesKt.to("refresh_action", "start_pull");
            DataCenter dataCenter = this.dataCenter;
            Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
            IPaidLiveData paidLiveData = DataCenterMiddlewareExKt.middlewareRoom(dataCenter).getPaidLiveData();
            long jLongValue2 = 0;
            if (paidLiveData != null && (asyncAuthAB = paidLiveData.getAsyncAuthAB()) != null) {
                jLongValue = asyncAuthAB.longValue();
            } else {
                jLongValue = 0;
            }
            pairArr[3] = TuplesKt.to("async_auth_ab", String.valueOf(jLongValue));
            DataCenter dataCenter2 = this.dataCenter;
            Intrinsics.checkNotNullExpressionValue(dataCenter2, "dataCenter");
            IPaidLiveData paidLiveData2 = DataCenterMiddlewareExKt.middlewareRoom(dataCenter2).getPaidLiveData();
            if (paidLiveData2 != null && (lNeedRefreshStream = paidLiveData2.needRefreshStream()) != null) {
                jLongValue2 = lNeedRefreshStream.longValue();
            }
            pairArr[4] = TuplesKt.to("async_auth_operate", String.valueOf(jLongValue2));
            if (C07NN.LIZLLL(this.dataCenter).Hg(PaidSceneEnum.PAID_ROOM)) {
                str2 = ProfileManager.VERSION;
            }
            pairArr[5] = TuplesKt.to("view_right", str2);
            pairArr[6] = TuplesKt.to("current_camera_id", String.valueOf(C07NN.LIZLLL(this.dataCenter).LIZJ().LJJ(this.dataCenter)));
            middlewareLiveLoggerInst.sendLog("livesdk_paidlive_switch_stream_data", MapsKt__MapsKt.mutableMapOf(pairArr), C274780Aj3.class, IRoom.class);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00dc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Jg(int r11, int r12) {
        /*
            Method dump skipped, instructions count: 263
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.platformplayer.layout.LivePlayerWidget.Jg(int, int):void");
    }

    @Override // com.bytedance.android.live.platformplayer.widget.ILivePlayerWidget
    public final void hideBackground(String reason, boolean z) {
        boolean z2;
        String str;
        String str2;
        String currentUserIdStr;
        String str3;
        LiveZygoteEventHub liveZygoteEventHubLJJI;
        MutableLiveData<String> mutableLiveData;
        Intrinsics.checkNotNullParameter(reason, "reason");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hide background, widget ");
        sb.append(hashCode());
        wi(StringBuilderCache.release(sb));
        C0ZKL c0zkl = this.a;
        if (c0zkl != null && (liveZygoteEventHubLJJI = c0zkl.LJJI()) != null && (mutableLiveData = liveZygoteEventHubLJJI.LJJIIZI) != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("LPW.hideBackground: ");
            sb2.append(reason);
            mutableLiveData.setValue(StringBuilderCache.release(sb2));
        }
        if (z) {
            HSImageView hSImageView = this.e;
            if (hSImageView != null && hSImageView.getVisibility() == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            IPlayerWidgetContainerFragment iPlayerWidgetContainerFragmentInvoke = getGetFragment().invoke();
            if (iPlayerWidgetContainerFragmentInvoke.isUserVisible() || !iPlayerWidgetContainerFragmentInvoke.isHide()) {
                Pair[] pairArr = new Pair[3];
                pairArr[0] = TuplesKt.to("event_name", "liveplay_background_status_check");
                pairArr[1] = TuplesKt.to("view_bg_reason", reason);
                if (z2) {
                    str = "show";
                } else {
                    str = "hide";
                }
                pairArr[2] = TuplesKt.to("view_bg_status", str);
                LiveTraceLogger.inst().LIZIZ("ttlive_room", MapsKt__MapsKt.mapOf(pairArr));
                if (z2) {
                    ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(IRoom.class);
                    String str4 = "";
                    if (!(filter instanceof IMiddlewareRoomFilter)) {
                        str2 = "";
                        currentUserIdStr = "";
                    } else {
                        IMiddlewareRoomFilter iMiddlewareRoomFilter = (IMiddlewareRoomFilter) filter;
                        if (!iMiddlewareRoomFilter.getMap().containsKey("room_id")) {
                            str3 = "";
                        } else {
                            str3 = iMiddlewareRoomFilter.getMap().get("room_id");
                        }
                        if (iMiddlewareRoomFilter.getMap().containsKey("anchor_id")) {
                            str4 = iMiddlewareRoomFilter.getMap().get("anchor_id");
                        }
                        currentUserIdStr = iMiddlewareRoomFilter.getCurrentUserIdStr();
                        str2 = str4;
                        str4 = str3;
                    }
                    HashMap map = new HashMap();
                    map.put(MiPushCommandMessage.KEY_REASON, reason);
                    map.put("bg_view_status", "show");
                    map.put("room_id", str4);
                    map.put("anchor_id", str2);
                    map.put("user_id", currentUserIdStr);
                    C936910aNa.LJII("ttlive_room_bg_view_status_check", 1, map);
                }
            }
        }
        HSImageView hSImageView2 = this.e;
        if (hSImageView2 != null && hSImageView2.getVisibility() != 8) {
            hSImageView2.setVisibility(8);
            View view = this.f;
            if (view != null) {
                view.setVisibility(8);
            }
        }
        HSImageView hSImageView3 = this.e;
        if (hSImageView3 == null || hSImageView3.getVisibility() != 8) {
            HSImageView hSImageView4 = this.e;
            if (hSImageView4 != null) {
                hSImageView4.setVisibility(8);
            }
            View view2 = this.f;
            if (view2 != null) {
                view2.setVisibility(8);
            }
        }
        Zi(reason, false);
        InterfaceC1128604Mv interfaceC1128604Mv = this.p;
        if (interfaceC1128604Mv != null) {
            interfaceC1128604Mv.z0();
        }
    }

    public final void hi(LiveMode liveMode, List<String> list) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        HSImageView hSImageView;
        Integer numValueOf;
        Integer numValueOf2;
        boolean z;
        Postprocessor liveBlurProcessorV2;
        String str;
        Object objLIZIZ;
        Drawable drawable;
        InterfaceC902130ZKm interfaceC902130ZKmSharedDataManager;
        ViewGroup.LayoutParams layoutParams;
        String currentUserIdStr;
        String anchorId;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        IStreamUrlExtra streamUrlExtraSafely;
        IStreamUrlExtra streamUrlExtraSafely2;
        Drawable drawable2;
        String str2 = this.y;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initBackground streamType=");
        sb.append(liveMode);
        sb.append(", bgUrls = ");
        sb.append(list);
        sb.append(", enterSmooth ");
        sb.append(this.a.LIZLLL());
        sb.append(", roomId = ");
        sb.append(this.a.LJJJI());
        sb.append(", audioBgUrls = ");
        sb.append(this.a.LJJII());
        sb.append(", isktv = ");
        sb.append(this.a.LJJIL());
        ALogger.d(str2, StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("initBackground streamType=");
        sb2.append(liveMode);
        sb2.append(", bgUrls = ");
        sb2.append(list);
        wi(StringBuilderCache.release(sb2));
        dj();
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.video_background);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        if (!this.a.LIZLLL() && !Ci()) {
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                Context context = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getContext();
                if (context != null) {
                    drawable2 = context.getDrawable(R.color.__res_0x7f062197);
                } else {
                    drawable2 = null;
                }
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setForeground(drawable2);
            }
            String str3 = this.y;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("configuerVideoBackground set video background foreground drawable, roomId = ");
            sb3.append(this.a.LJJJI());
            ALogger.d(str3, StringBuilderCache.release(sb3));
        } else {
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setForeground(null);
            }
            String str4 = this.y;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("configuerVideoBackground set video background foreground null, roomId = ");
            sb4.append(this.a.LJJJI());
            ALogger.d(str4, StringBuilderCache.release(sb4));
        }
        ViewGroup viewGroup2 = this.containerView;
        if (viewGroup2 != null) {
            hSImageView = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.video_background);
        } else {
            hSImageView = null;
        }
        float fLJJI = C1621630sBy.LJJI() / C1621630sBy.LJIL();
        Room currentRoom = C313670CBe.LJ().getCurrentRoom();
        if (currentRoom != null && (streamUrlExtraSafely2 = currentRoom.getStreamUrlExtraSafely()) != null) {
            numValueOf = Integer.valueOf(streamUrlExtraSafely2.getWidth());
        } else {
            numValueOf = null;
        }
        Room currentRoom2 = C313670CBe.LJ().getCurrentRoom();
        if (currentRoom2 != null && (streamUrlExtraSafely = currentRoom2.getStreamUrlExtraSafely()) != null) {
            numValueOf2 = Integer.valueOf(streamUrlExtraSafely.getHeight());
        } else {
            numValueOf2 = null;
        }
        if (numValueOf != null && numValueOf2 != null && numValueOf.intValue() > numValueOf2.intValue()) {
            z = true;
        } else {
            z = false;
        }
        if (ki()) {
            if (this.o.booleanValue() && this.a.LJJIL()) {
                IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
                if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null) {
                    currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr();
                } else {
                    currentUserIdStr = null;
                }
                Room roomLJJJ = this.a.LJJJ();
                if (roomLJJJ != null) {
                    anchorId = roomLJJJ.getAnchorId();
                } else {
                    anchorId = null;
                }
                if (Intrinsics.areEqual(currentUserIdStr, anchorId)) {
                    return;
                }
            }
            if (this.H1) {
                return;
            }
            if (!this.a.LIZLLL() && !this.a.LJLJLLL) {
                LIVE_BLUR_BG_OPT live_blur_bg_opt = LIVE_BLUR_BG_OPT.INSTANCE;
                if (live_blur_bg_opt.getValue().enable) {
                    if (this.a.LJJIL() && !this.a.LJJIJL() && (!this.a.LJJII().isEmpty()) && live_blur_bg_opt.getValue().ktv) {
                        ALogger.d(this.y, "initBackground KTV背景处理");
                        HSImageView hSImageView2 = this.e;
                        IImageModel iImageModel = (IImageModel) C21248617yr.LIZLLL(IImageModel.class);
                        iImageModel.setUri(null);
                        iImageModel.setUrls(this.a.LJJII());
                        ImageLoader.LJIIIZ(hSImageView2, iImageModel, new LiveBlurProcessorV2(5, fLJJI, null));
                    } else if (!this.a.LJJIL() && (!this.a.LJJII().isEmpty()) && live_blur_bg_opt.getValue().audio) {
                        ALogger.d(this.y, "initBackground 语音直播间直接使用audioBgUrls");
                        HSImageView hSImageView3 = this.e;
                        IImageModel iImageModel2 = (IImageModel) C21248617yr.LIZLLL(IImageModel.class);
                        iImageModel2.setUri(null);
                        iImageModel2.setUrls(this.a.LJJII());
                        ImageLoader.LJFF(hSImageView3, iImageModel2);
                    }
                } else {
                    ALogger.d(this.y, "initBackground 语音直播间直接使用奇偶默认背景");
                    LiveImageUtils.LJIIZILJ(this.e, LiveAudioBgConfig.getBackgroundByUserId(C902770ZMy.LIZ.getValue(), this.a.LJIILJJIL), R.drawable.__res_0x7f0860af);
                }
            }
            BackgroundFrameBlur backgroundFrameBlur = this.f6034Y;
            if (backgroundFrameBlur != null) {
                backgroundFrameBlur.LIZLLL();
            }
        } else if (!list.isEmpty()) {
            if (this.a.LIZLLL()) {
                String str5 = this.y;
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("setSmoothBackground, enterSmoothWithBg ");
                sb5.append(this.a.LJJIIZ());
                sb5.append(", roomId = ");
                sb5.append(this.a.LJJJI());
                ALogger.d(str5, StringBuilderCache.release(sb5));
                wi("setSmoothBackground");
                final HSImageView hSImageView4 = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.containerView, R.id.video_background);
                if (this.a.LJJIIJ() > 0 && this.a.LJJIIJZLJL() > 0 && (layoutParams = hSImageView4.getLayoutParams()) != null) {
                    layoutParams.width = this.a.LJJIIJZLJL();
                    layoutParams.height = this.a.LJJIIJ();
                }
                final List<String> listLJJIII = this.a.LJJIII();
                if (this.a.LJJIIZ()) {
                    String str6 = this.y;
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("load background without foreground and blur, url = ");
                    sb6.append(listLJJIII);
                    sb6.append(", roomId = ");
                    sb6.append(this.a.LJJJI());
                    ALogger.d(str6, StringBuilderCache.release(sb6));
                    BackgroundFrameBlur backgroundFrameBlur2 = this.f6034Y;
                    if (backgroundFrameBlur2 != null) {
                        backgroundFrameBlur2.LIZLLL();
                    }
                    IImageModel iImageModel3 = (IImageModel) C21248617yr.LIZLLL(IImageModel.class);
                    iImageModel3.setUri(null);
                    iImageModel3.setUrls(listLJJIII);
                    LiveImageUtils.LJIJ(hSImageView4, iImageModel3);
                    IImageModel iImageModel4 = (IImageModel) C21248617yr.LIZLLL(IImageModel.class);
                    iImageModel4.setUri(null);
                    iImageModel4.setUrls(listLJJIII);
                    this.f6032O = iImageModel4;
                } else {
                    String str7 = this.a.LIZJ().LIZJ;
                    if ((str7 != null && str7.equals("video_ktv")) || ((str = this.a.LIZJ().LIZJ) != null && str.equals("video_talk_room"))) {
                        BackgroundFrameBlur backgroundFrameBlur3 = this.f6034Y;
                        if (backgroundFrameBlur3 != null) {
                            backgroundFrameBlur3.LIZLLL();
                        }
                        hSImageView4.setBackgroundResource(R.drawable.__res_0x7f0860af);
                    } else {
                        ILivePlayerClient iLivePlayerClientSh = Sh();
                        if (iLivePlayerClientSh != null && (interfaceC902130ZKmSharedDataManager = iLivePlayerClientSh.sharedDataManager()) != null) {
                            objLIZIZ = interfaceC902130ZKmSharedDataManager.LIZIZ("smooth_enter_blur_background");
                        } else {
                            objLIZIZ = null;
                        }
                        if ((objLIZIZ instanceof TransitionDrawable) && (drawable = (Drawable) objLIZIZ) != null) {
                            Fh();
                            if (hSImageView4 != null) {
                                hSImageView4.setScaleType(ImageView.ScaleType.CENTER_CROP);
                            }
                            hSImageView4.setImageDrawable(drawable);
                            BackgroundFrameBlur backgroundFrameBlur4 = this.f6034Y;
                            if (backgroundFrameBlur4 != null) {
                                backgroundFrameBlur4.LJ = Sh();
                            }
                            BackgroundFrameBlur backgroundFrameBlur5 = this.f6034Y;
                            if (backgroundFrameBlur5 != null) {
                                backgroundFrameBlur5.LIZJ();
                            }
                        } else if ((C0ZL2.LIZ.LIZIZ || C0ZL2.LIZIZ.booleanValue()) && (!this.a.LJJIJIIJIL().isEmpty())) {
                            StringBuilder sb7 = StringBuilderCache.get();
                            sb7.append("server smoothEnter load background with foreground and blur, url = ");
                            sb7.append(this.a.LJJIJIIJIL());
                            sb7.append(", roomId = ");
                            sb7.append(this.a.LJJJI());
                            ALogger.d("ServerBlur", StringBuilderCache.release(sb7));
                            BackgroundFrameBlur backgroundFrameBlur6 = this.f6034Y;
                            if (backgroundFrameBlur6 != null) {
                                backgroundFrameBlur6.LIZLLL();
                            }
                            IImageModel iImageModel5 = (IImageModel) C21248617yr.LIZLLL(IImageModel.class);
                            iImageModel5.setUri(null);
                            iImageModel5.setUrls(this.a.LJJIJIIJIL());
                            this.f6032O = iImageModel5;
                            IImageModel iImageModel6 = (IImageModel) C21248617yr.LIZLLL(IImageModel.class);
                            iImageModel6.setUri(null);
                            iImageModel6.setUrls(this.a.LJJIJIIJIL());
                            ImageLoader.LJII(hSImageView4, iImageModel6, this.a.LJJIIJZLJL(), this.a.LJJIIJ(), new ImageLoadListenerAdapter() { // from class: X.0ZKS
                                @Override // com.bytedance.android.live.core.utils.ImageLoadListenerAdapter
                                public final void onLoadFailed(IImageModel iImageModel7, Exception exc) {
                                    String message;
                                    this.LIZ.Fh();
                                    hSImageView4.setBackgroundResource(R.drawable.__res_0x7f086a1f);
                                    StringBuilder sb8 = StringBuilderCache.get();
                                    sb8.append("server setSmoothBackground load video background fail, url = ");
                                    sb8.append(this.LIZ.Xh().LJJIJIIJIL());
                                    sb8.append(", error = ");
                                    if (exc != null) {
                                        message = exc.getMessage();
                                    } else {
                                        message = null;
                                    }
                                    sb8.append(message);
                                    sb8.append(", roomId = ");
                                    sb8.append(this.LIZ.Xh().LJJJI());
                                    ALogger.d("ServerBlur", StringBuilderCache.release(sb8));
                                }

                                @Override // com.bytedance.android.live.core.utils.ImageLoadListenerAdapter
                                public final void onLoadSuccess(IImageModel iImageModel7, int i, int i2, boolean z2) {
                                    this.LIZ.Fh();
                                    StringBuilder sb8 = StringBuilderCache.get();
                                    sb8.append("server setSmoothBackground load video background success, url = ");
                                    sb8.append(this.LIZ.Xh().LJJIJIIJIL());
                                    sb8.append(", roomId = ");
                                    sb8.append(this.LIZ.Xh().LJJJI());
                                    ALogger.d("ServerBlur", StringBuilderCache.release(sb8));
                                }
                            });
                        } else {
                            float fLJJIIJZLJL = this.a.LJJIIJZLJL() / this.a.LJJIIJ();
                            String str8 = this.y;
                            StringBuilder sb8 = StringBuilderCache.get();
                            sb8.append("load background with foreground and blur, url = ");
                            sb8.append(listLJJIII);
                            sb8.append(", roomId = ");
                            sb8.append(this.a.LJJJI());
                            ALogger.d(str8, StringBuilderCache.release(sb8));
                            BackgroundFrameBlur backgroundFrameBlur7 = this.f6034Y;
                            if (backgroundFrameBlur7 != null) {
                                backgroundFrameBlur7.LIZLLL();
                            }
                            IImageModel iImageModel7 = (IImageModel) C21248617yr.LIZLLL(IImageModel.class);
                            iImageModel7.setUri(null);
                            iImageModel7.setUrls(listLJJIII);
                            TransmitHandler transmitHandler = ImageLoader.LIZ;
                            C286290B3w c286290B3w = new C286290B3w(iImageModel7);
                            c286290B3w.LIZLLL = new LiveBlurProcessorV2(5, fLJJIIJZLJL, null);
                            int iLJJIIJZLJL = this.a.LJJIIJZLJL();
                            int iLJJIIJ = this.a.LJJIIJ();
                            c286290B3w.LIZIZ = iLJJIIJZLJL;
                            c286290B3w.LIZJ = iLJJIIJ;
                            c286290B3w.LJ = new ImageLoadListenerAdapter() { // from class: X.0ZKT
                                @Override // com.bytedance.android.live.core.utils.ImageLoadListenerAdapter
                                public final void onLoadFailed(IImageModel iImageModel8, Exception exc) {
                                    String message;
                                    this.LIZ.Fh();
                                    hSImageView4.setBackgroundResource(R.drawable.__res_0x7f086a1f);
                                    String str9 = this.LIZ.y;
                                    StringBuilder sb9 = StringBuilderCache.get();
                                    sb9.append("setSmoothBackground load video background fail, url = ");
                                    sb9.append(listLJJIII);
                                    sb9.append(", error = ");
                                    if (exc != null) {
                                        message = exc.getMessage();
                                    } else {
                                        message = null;
                                    }
                                    sb9.append(message);
                                    sb9.append(", roomId = ");
                                    sb9.append(this.LIZ.Xh().LJJJI());
                                    ALogger.d(str9, StringBuilderCache.release(sb9));
                                }

                                @Override // com.bytedance.android.live.core.utils.ImageLoadListenerAdapter
                                public final void onLoadSuccess(IImageModel iImageModel8, int i, int i2, boolean z2) {
                                    this.LIZ.Fh();
                                    String str9 = this.LIZ.y;
                                    StringBuilder sb9 = StringBuilderCache.get();
                                    sb9.append("setSmoothBackground load video background success, url = ");
                                    sb9.append(listLJJIII);
                                    sb9.append(", roomId = ");
                                    sb9.append(this.LIZ.Xh().LJJJI());
                                    ALogger.d(str9, StringBuilderCache.release(sb9));
                                }
                            };
                            c286290B3w.LIZ(hSImageView4);
                        }
                    }
                }
            } else {
                String str9 = this.y;
                StringBuilder sb9 = StringBuilderCache.get();
                sb9.append("initBackground set video background with blur, bgUrls = ");
                sb9.append(list);
                sb9.append(", roomId = ");
                sb9.append(this.a.LJJJI());
                ALogger.d(str9, StringBuilderCache.release(sb9));
                if ((C0ZL2.LIZ.LIZJ || C0ZL2.LIZIZ.booleanValue()) && (!this.a.LJJIJIIJIL().isEmpty())) {
                    StringBuilder sb10 = StringBuilderCache.get();
                    sb10.append("inner server blur image initBackground roomId = ");
                    sb10.append(this.a.LJJJI());
                    sb10.append("，serverBgUrls = ");
                    sb10.append(this.a.LJJIJIIJIL());
                    ALogger.i("ServerBlur", StringBuilderCache.release(sb10));
                    HSImageView hSImageView5 = this.e;
                    IImageModel iImageModel8 = (IImageModel) C21248617yr.LIZLLL(IImageModel.class);
                    iImageModel8.setUri(null);
                    iImageModel8.setUrls(this.a.LJJIJIIJIL());
                    ImageLoader.LJFF(hSImageView5, iImageModel8);
                    IImageModel iImageModel9 = (IImageModel) C21248617yr.LIZLLL(IImageModel.class);
                    iImageModel9.setUri(null);
                    iImageModel9.setUrls(this.a.LJJIJIIJIL());
                    ImageLoader.LJFF(hSImageView, iImageModel9);
                    IImageModel iImageModel10 = (IImageModel) C21248617yr.LIZLLL(IImageModel.class);
                    iImageModel10.setUri(null);
                    iImageModel10.setUrls(this.a.LJJIJIIJIL());
                    this.f6032O = iImageModel10;
                } else {
                    String str10 = this.y;
                    StringBuilder sb11 = StringBuilderCache.get();
                    sb11.append("initBackground set video background with blur, bgUrls = ");
                    sb11.append(list);
                    sb11.append(", roomId = ");
                    sb11.append(this.a.LJJJI());
                    ALogger.d(str10, StringBuilderCache.release(sb11));
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    C04RF c04rf = new SSettingKey<Integer>() { // from class: X.04RF
                        {
                            String[] strArr = {"0: 使用高斯模糊， 1: 去除高斯模糊， 2: 使用本地图片"};
                        }
                    };
                    Integer value = c04rf.getValue();
                    if (value != null && value.intValue() == 0) {
                        HSImageView hSImageView6 = this.e;
                        IImageModel iImageModel11 = (IImageModel) C21248617yr.LIZLLL(IImageModel.class);
                        iImageModel11.setUri(null);
                        iImageModel11.setUrls(list);
                        ImageLoader.LJIIIZ(hSImageView6, iImageModel11, new LiveBlurProcessorV2(2, fLJJI, null));
                        IImageModel iImageModel12 = (IImageModel) C21248617yr.LIZLLL(IImageModel.class);
                        iImageModel12.setUri(null);
                        iImageModel12.setUrls(list);
                        ImageLoader.LJIIIZ(hSImageView, iImageModel12, new LiveBlurProcessorV2(2, fLJJI, null));
                    } else {
                        Integer value2 = c04rf.getValue();
                        if (value2 != null && value2.intValue() == 1) {
                            if (z) {
                                liveBlurProcessorV2 = new LiveBlurProcessorV2(2, fLJJI, null);
                            } else {
                                liveBlurProcessorV2 = new Postprocessor() { // from class: X.0wDT
                                    @Override // com.facebook.imagepipeline.request.Postprocessor
                                    public final String getName() {
                                        return "scale_processor";
                                    }

                                    @Override // com.facebook.imagepipeline.request.Postprocessor
                                    public final CacheKey getPostprocessorCacheKey() {
                                        return new SimpleCacheKey("scale_bitmap_processor");
                                    }

                                    @Override // com.facebook.imagepipeline.request.Postprocessor
                                    public final CloseableReference<Bitmap> process(Bitmap bitmap, PlatformBitmapFactory platformBitmapFactory) {
                                        float f;
                                        int width = bitmap.getWidth();
                                        int height = bitmap.getHeight();
                                        if (width >= 100 && height >= 100) {
                                            if (width >= 200 && height >= 200) {
                                                f = 0.1f;
                                            } else {
                                                f = 0.3f;
                                            }
                                        } else {
                                            f = 0.6f;
                                        }
                                        int iRound = Math.round(width * f);
                                        int iRound2 = Math.round(height * f);
                                        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmap, iRound, iRound2, false);
                                        CloseableReference<Bitmap> closeableReferenceCreateBitmap = platformBitmapFactory.createBitmap(iRound, iRound2);
                                        new Canvas(closeableReferenceCreateBitmap.get()).drawBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, 0.0f, 0.0f, (Paint) null);
                                        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap.recycle();
                                        return closeableReferenceCreateBitmap;
                                    }
                                };
                            }
                            HSImageView hSImageView7 = this.e;
                            IImageModel iImageModel13 = (IImageModel) C21248617yr.LIZLLL(IImageModel.class);
                            iImageModel13.setUri(null);
                            iImageModel13.setUrls(list);
                            ImageLoader.LJIIIZ(hSImageView7, iImageModel13, liveBlurProcessorV2);
                            IImageModel iImageModel14 = (IImageModel) C21248617yr.LIZLLL(IImageModel.class);
                            iImageModel14.setUri(null);
                            iImageModel14.setUrls(list);
                            ImageLoader.LJIIIZ(hSImageView, iImageModel14, liveBlurProcessorV2);
                        } else {
                            Integer value3 = c04rf.getValue();
                            if (value3 != null && value3.intValue() == 2) {
                                StringBuilder sb12 = StringBuilderCache.get();
                                sb12.append("res://");
                                sb12.append(this.context.getPackageName());
                                sb12.append('/');
                                sb12.append(R.drawable.__res_0x7f086a1f);
                                String strRelease = StringBuilderCache.release(sb12);
                                ImageLoader.LJIIJ(this.e, strRelease);
                                ImageLoader.LJIIJ(hSImageView, strRelease);
                            }
                        }
                    }
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    ALogger.d(this.y, "initBackground use time: " + jCurrentTimeMillis2 + ", LIVE_BACKGROUND_REMOVE_BLUR = " + c04rf.getValue());
                }
                BackgroundFrameBlur backgroundFrameBlur8 = this.f6034Y;
                if (backgroundFrameBlur8 != null) {
                    backgroundFrameBlur8.LJ = Sh();
                }
                BackgroundFrameBlur backgroundFrameBlur9 = this.f6034Y;
                if (backgroundFrameBlur9 != null) {
                    backgroundFrameBlur9.LIZJ();
                }
            }
            C0ZKL c0zkl = this.a;
            c0zkl.LJLJLJ = true;
            c0zkl.LJLJL = list;
        } else {
            StringBuilder sb13 = StringBuilderCache.get();
            sb13.append("res://");
            sb13.append(this.context.getPackageName());
            sb13.append('/');
            sb13.append(R.drawable.__res_0x7f086a1f);
            String strRelease2 = StringBuilderCache.release(sb13);
            String str11 = this.y;
            StringBuilder sb14 = StringBuilderCache.get();
            sb14.append("initBackground set video background with blur, local url = ");
            sb14.append(strRelease2);
            sb14.append(", roomId = ");
            sb14.append(this.a.LJJJI());
            ALogger.d(str11, StringBuilderCache.release(sb14));
            LiveImageUtils.LJIILLIIL(this.e, strRelease2, new LiveBlurProcessorV2(5, fLJJI, null));
            LiveImageUtils.LJIILLIIL(hSImageView, strRelease2, new LiveBlurProcessorV2(5, fLJJI, null));
        }
        this.C2 = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x03de  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x045e  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0463  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0483  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x04be  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x04c2  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x04c7  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x04cc  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x04ce  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x04d0  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x04d2  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x04d5  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x04db  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x04de  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x04ea  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x020f  */
    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onRoomEnterV2(com.bytedance.android.livesdkapi.depend.model.live.Room r23, com.bytedance.android.livesdk.room.data.EnterExtra r24) {
        /*
            Method dump skipped, instructions count: 2039
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.platformplayer.layout.LivePlayerWidget.onRoomEnterV2(com.bytedance.android.livesdkapi.depend.model.live.Room, com.bytedance.android.livesdk.room.data.EnterExtra):void");
    }

    public final void xi(int i, int i2, String str) {
        Map<String, ?> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("event_name", "liveplay_resizeVideoView"), TuplesKt.to(MiPushCommandMessage.KEY_REASON, str), TuplesKt.to("orientation", Integer.valueOf(this.a.LJII())), TuplesKt.to("videoWidth", Integer.valueOf(i)), TuplesKt.to("videoHeight", Integer.valueOf(i2)));
        mapMutableMapOf.put("scaleType", Integer.valueOf(getPlayerView().getScaleType()));
        LiveTraceLogger.inst().LIZIZ("ttlive_room", mapMutableMapOf);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("update layout params! playerView scaleType : ");
        sb.append(getPlayerView().getScaleType());
        sb.append(", orientation : ");
        sb.append(this.a.LJII());
        sb.append(",  videoWidth : ");
        sb.append(i);
        sb.append(", videoHeight : ");
        sb.append(i2);
        sb.append(", reason : ");
        sb.append(str);
        wi(StringBuilderCache.release(sb));
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0174  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean Oi(com.bytedance.android.livesdkapi.depend.model.live.Room r19, X.C902420ZLp r20, boolean r21) {
        /*
            Method dump skipped, instructions count: 376
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.platformplayer.layout.LivePlayerWidget.Oi(com.bytedance.android.livesdkapi.depend.model.live.Room, X.0ZLp, boolean):boolean");
    }

    public final void th(int i, int i2, FrameLayout.LayoutParams layoutParams) {
        int i3;
        boolean z;
        float f;
        float f2;
        float fLJIILLIIL;
        float f3;
        float fLJIJ;
        C902410ZLo c902410ZLoLIZIZ;
        ViewGroup viewGroup = this.containerView;
        AbsLivePlayerView playerView = getPlayerView();
        if (viewGroup != null && viewGroup.getWidth() > 0 && viewGroup.getHeight() > 0 && (viewGroup.getHeight() * i) / viewGroup.getWidth() < i2) {
            i3 = 2;
        } else {
            i3 = 3;
        }
        playerView.setScaleType(i3);
        if (this.a.LJIILLIIL == LiveMode.THIRD_PARTY) {
            getPlayerView().setScaleType(2);
        }
        C0ZLW c0zlw = this.s;
        int i4 = this.g1;
        if (c0zlw.LJI != null) {
            try {
                JSONObject jSONObject = c0zlw.LJFF;
                if (jSONObject != null && jSONObject.has("app_data")) {
                    String string = JSONObjectProtectorUtils.getString(jSONObject, "app_data");
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    JSONObject jSONObject2 = new JSONObject(new Regex("\\\\").replace(string, ""));
                    JSONArray jSONArray = new JSONArray(jSONObject2.optString("grids"));
                    if (jSONArray.length() > 0) {
                        int iLIZJ = 0;
                        if (jSONArray.opt(0) != null) {
                            Object objOpt = jSONArray.opt(0);
                            Intrinsics.checkNotNull(objOpt, "null cannot be cast to non-null type org.json.JSONObject");
                            JSONObject jSONObject3 = (JSONObject) objOpt;
                            JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("canvas");
                            double dOptDouble = jSONObject3.optDouble("y");
                            float fOptDouble = (float) jSONObject3.optDouble("h");
                            int iOptInt = jSONObjectOptJSONObject.optInt("height");
                            int iOptInt2 = jSONObjectOptJSONObject.optInt("width");
                            if (jSONObject.has("live_crop") && (c902410ZLoLIZIZ = C902410ZLo.LIZIZ(JSONObjectProtectorUtils.getJSONObject(jSONObject, "live_crop"))) != null && !c0zlw.LIZJ(c902410ZLoLIZIZ) && c902410ZLoLIZIZ.LIZ()) {
                                double d = c902410ZLoLIZIZ.LIZIZ;
                                iOptInt = c902410ZLoLIZIZ.LJFF;
                                dOptDouble = d / iOptInt;
                                fOptDouble = c902410ZLoLIZIZ.LIZLLL / iOptInt;
                                iOptInt2 = c902410ZLoLIZIZ.LJ;
                            }
                            if (i4 == -1) {
                                C0ZKL c0zkl = c0zlw.LIZLLL;
                                if (c0zkl == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("session");
                                    c0zkl = null;
                                }
                                z = !OrientationUtils.LJIIJJI(c0zkl.LJII());
                            } else if (!OrientationUtils.LJIILIIL(i4)) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (PadConfigUtils.LIZJ()) {
                                if (!z) {
                                    fLJIILLIIL = C1621630sBy.LJIILLIIL();
                                } else {
                                    iLIZJ = C1621630sBy.LIZJ(c0zlw.LJIILJJIL);
                                    if (C1503405np.LIZIZ && C1503405np.LIZJ && C1503405np.LIZJ()) {
                                        iLIZJ += C1621630sBy.LJJII();
                                    }
                                    fLJIJ = C1621630sBy.LJIJ();
                                    f3 = ((iOptInt * 1.0f) * fLJIJ) / iOptInt2;
                                    layoutParams.width = (int) fLJIJ;
                                    layoutParams.height = (int) f3;
                                    layoutParams.gravity = 1;
                                    layoutParams.topMargin = (int) (iLIZJ - (f3 * dOptDouble));
                                    ((InterfaceC21047317Hw) C1486650ogG.LIZJ(InterfaceC20897416jJ.class)).updatePkLeftMargin(c0zlw.LJJ, (C1621630sBy.LJJI() - ((int) fLJIJ)) / 2);
                                }
                            } else if (PadConfigUtils.LIZJ()) {
                                if (!z) {
                                    f = c0zlw.LJIILIIL;
                                } else {
                                    f = c0zlw.LJIILJJIL;
                                }
                                iLIZJ = C1621630sBy.LIZJ(f);
                                if (z) {
                                    f2 = c0zlw.LJIILL;
                                } else {
                                    f2 = c0zlw.LJIILLIIL;
                                }
                                int iLJIL = (C1621630sBy.LJIL() - iLIZJ) - C1621630sBy.LIZJ(f2);
                                if (z && iLJIL < C1621630sBy.LIZJ(c0zlw.LJIJ)) {
                                    iLJIL += C1621630sBy.LIZJ(c0zlw.LJIIZILJ);
                                }
                                fLJIILLIIL = iLJIL;
                            } else {
                                return;
                            }
                            f3 = fLJIILLIIL / fOptDouble;
                            fLJIJ = (iOptInt2 * f3) / iOptInt;
                            layoutParams.width = (int) fLJIJ;
                            layoutParams.height = (int) f3;
                            layoutParams.gravity = 1;
                            layoutParams.topMargin = (int) (iLIZJ - (f3 * dOptDouble));
                            ((InterfaceC21047317Hw) C1486650ogG.LIZJ(InterfaceC20897416jJ.class)).updatePkLeftMargin(c0zlw.LJJ, (C1621630sBy.LJJI() - ((int) fLJIJ)) / 2);
                        }
                    }
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.pks", "adjpos6pkstr1pad", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
    }

    public final void Ig(final int i, final int i2, FrameLayout.LayoutParams layoutParams, final boolean z) {
        final ILivePlayerExtraRenderController iLivePlayerExtraRenderControllerExtraRenderController;
        ILivePlayerClient iLivePlayerClientSh = Sh();
        if (iLivePlayerClientSh != null && (iLivePlayerExtraRenderControllerExtraRenderController = iLivePlayerClientSh.extraRenderController()) != null && iLivePlayerExtraRenderControllerExtraRenderController.isGameRoom() && iLivePlayerExtraRenderControllerExtraRenderController != null) {
            if (Intrinsics.areEqual(iLivePlayerExtraRenderControllerExtraRenderController.LIZLLL().LIZ().getValue(), Boolean.FALSE)) {
                getPlayerView().setScaleType(0);
                layoutParams.leftMargin = 0;
                layoutParams.width = -1;
                layoutParams.height = -1;
                if (z) {
                    layoutParams.gravity = 1;
                    return;
                } else {
                    layoutParams.gravity = 17;
                    return;
                }
            }
            if (z) {
                iLivePlayerExtraRenderControllerExtraRenderController.LJIILIIL();
            } else {
                iLivePlayerExtraRenderControllerExtraRenderController.LJIIL();
            }
            TimonTransmit.android_view_View_post(getPlayerView(), new Runnable() { // from class: X.0ZLt
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    FrameLayout.LayoutParams layoutParams2;
                    int i3;
                    AbsLivePlayerView playerView = this.a.getPlayerView();
                    Pair pair = TuplesKt.to(Integer.valueOf(playerView.getHeight()), Integer.valueOf(playerView.getWidth()));
                    int iIntValue = ((Number) pair.getFirst()).intValue();
                    int iIntValue2 = ((Number) pair.getSecond()).intValue();
                    ViewGroup.LayoutParams layoutParams3 = this.a.getPlayerView().getRenderView().getLayoutParams();
                    if (layoutParams3 instanceof FrameLayout.LayoutParams) {
                        layoutParams2 = (FrameLayout.LayoutParams) layoutParams3;
                    } else {
                        layoutParams2 = null;
                    }
                    if (iIntValue > 0 && iIntValue2 > 0 && layoutParams2 != null) {
                        float f = i2 / i;
                        boolean z2 = z;
                        if (z2) {
                            i3 = layoutParams2.topMargin;
                        } else {
                            i3 = 0;
                        }
                        PlayerMainRenderLayoutConfig playerMainRenderLayoutConfig = new PlayerMainRenderLayoutConfig(iIntValue2, iIntValue, i3, z2, f, 1984);
                        this.a.getPlayerView().setScaleType(0);
                        PlayerMainApplyConfig playerMainApplyConfigLJII = iLivePlayerExtraRenderControllerExtraRenderController.LJII(playerMainRenderLayoutConfig);
                        if (playerMainApplyConfigLJII != null) {
                            LivePlayerWidget livePlayerWidget = this.a;
                            boolean z3 = z;
                            ILivePlayerExtraRenderController iLivePlayerExtraRenderController = iLivePlayerExtraRenderControllerExtraRenderController;
                            layoutParams2.width = playerMainApplyConfigLJII.getContainerVideoWidth();
                            layoutParams2.height = -1;
                            layoutParams2.leftMargin = playerMainApplyConfigLJII.getContainerLeftMargin();
                            layoutParams2.gravity = playerMainApplyConfigLJII.getContainerGravity();
                            if (playerMainApplyConfigLJII.getBgNeedUpdate()) {
                                livePlayerWidget.Hh(z3, iLivePlayerExtraRenderController);
                            }
                            iLivePlayerExtraRenderController.LJ(PlayerMainRenderLayoutConfig.LIZ(playerMainRenderLayoutConfig, playerMainApplyConfigLJII.getContainerLeftMargin(), playerMainApplyConfigLJII.getContainerVideoWidth(), playerMainApplyConfigLJII.getContainerVideoHeight(), playerMainApplyConfigLJII.LJFF), null);
                        }
                    }
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0073  */
    @Override // com.bytedance.android.live.platformplayer.widget.ILivePlayerWidget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void changeCameraStreamWithAnim(com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo r10, boolean r11, boolean r12, boolean r13) {
        /*
            r9 = this;
            com.bytedance.android.livesdk.chatroom.ui.CameraTransitionViewHolder r0 = r9.F
            if (r0 != 0) goto L3a
            android.view.ViewGroup r1 = r9.containerView
            r0 = 2131406969(0x7f0ab079, float:1.8434976E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            android.view.ViewStub r0 = (android.view.ViewStub) r0
            android.view.View r3 = r0.inflate()
            com.bytedance.android.livesdk.chatroom.ui.CameraTransitionViewHolder r2 = new com.bytedance.android.livesdk.chatroom.ui.CameraTransitionViewHolder
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            com.bytedance.ies.sdk.widgets.DataCenter r1 = r9.dataCenter
            java.lang.String r0 = "dataCenter"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r2.<init>(r3, r1)
            r9.F = r2
            com.bytedance.android.live.matchroom.MatchRoomLandScapeAnimUtil r0 = com.bytedance.android.live.matchroom.MatchRoomLandScapeAnimUtil.LIZ
            r0.getClass()
            boolean r0 = com.bytedance.android.live.matchroom.MatchRoomLandScapeAnimUtil.LIZIZ
            if (r0 == 0) goto L3a
            com.bytedance.android.live.matchroom.MatchRoomLandScapeAnimUtil r1 = com.bytedance.android.live.matchroom.MatchRoomLandScapeAnimUtil.LIZ
            java.lang.String r2 = "match_camera"
            r4 = 0
            r7 = 28
            r8 = 0
            r5 = r4
            r6 = r4
            com.bytedance.android.live.matchroom.MatchRoomLandScapeAnimUtil.addOtherContainer$default(r1, r2, r3, r4, r5, r6, r7, r8)
        L3a:
            com.bytedance.android.livesdk.chatroom.ui.CameraTransitionViewHolder r5 = r9.F
            if (r5 != 0) goto L3f
            return
        L3f:
            r4 = 0
            if (r11 == r12) goto Lc1
            r8 = 1
        L43:
            r3 = 0
            if (r8 != 0) goto L73
            boolean r0 = com.bytedance.android.livesdk.padutils.PadConfigUtils.LIZJ()
            r6 = 0
            if (r0 == 0) goto L8b
            java.lang.Class<com.bytedance.android.livesdk.chatroom.IRoomContextService> r0 = com.bytedance.android.livesdk.chatroom.IRoomContextService.class
            com.bytedance.android.live.base.IService r2 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.livesdk.chatroom.IRoomContextService r2 = (com.bytedance.android.livesdk.chatroom.IRoomContextService) r2
            if (r2 == 0) goto L69
            r0 = 0
            X.0rPs r0 = r2.getRoomDataContext(r6, r0)
            if (r0 == 0) goto L69
            X.04Zy r0 = r0.U9()
            if (r0 == 0) goto L69
            java.lang.Object r6 = r0.getValue()
        L69:
            com.bytedance.android.livesdk.chatroom.model.PadOrientation r0 = com.bytedance.android.livesdk.chatroom.model.PadOrientation.LANDSCAPE
            if (r6 == r0) goto L73
            boolean r0 = com.bytedance.android.livesdk.utils.OrientationUtils.LJIIL()
            if (r0 == 0) goto L8b
        L73:
            com.bytedance.android.livesdk.chatroom.ui.VideoViewParams r7 = new com.bytedance.android.livesdk.chatroom.ui.VideoViewParams
            r0 = -1
            r7.<init>(r0, r0, r4, r3)
        L79:
            if (r11 != 0) goto L7e
            if (r12 != 0) goto L7e
            r4 = 1
        L7e:
            r2 = r8 ^ 1
            kotlin.jvm.internal.ALambdaS83S0210000_22 r1 = new kotlin.jvm.internal.ALambdaS83S0210000_22
            r0 = 25
            r1.<init>(r9, r10, r13, r0)
            r5.LIZ(r7, r4, r2, r1)
            return
        L8b:
            com.bytedance.android.livesdk.chatroom.ui.VideoViewParams r7 = new com.bytedance.android.livesdk.chatroom.ui.VideoViewParams
            com.bytedance.android.livesdkapi.roomplayer.AbsLivePlayerView r0 = r9.getPlayerView()
            com.bytedance.android.livesdkapi.view.IRenderView r0 = r0.getRenderView()
            int r6 = r0.getWidth()
            com.bytedance.android.livesdkapi.roomplayer.AbsLivePlayerView r0 = r9.getPlayerView()
            com.bytedance.android.livesdkapi.view.IRenderView r0 = r0.getRenderView()
            int r2 = r0.getHeight()
            com.bytedance.android.livesdkapi.roomplayer.AbsLivePlayerView r0 = r9.getPlayerView()
            com.bytedance.android.livesdkapi.view.IRenderView r0 = r0.getRenderView()
            android.view.ViewGroup$LayoutParams r1 = r0.getLayoutParams()
            boolean r0 = r1 instanceof android.widget.FrameLayout.LayoutParams
            if (r0 == 0) goto Lbf
            android.widget.FrameLayout$LayoutParams r1 = (android.widget.FrameLayout.LayoutParams) r1
            if (r1 == 0) goto Lbf
            int r0 = r1.topMargin
        Lbb:
            r7.<init>(r6, r2, r0, r3)
            goto L79
        Lbf:
            r0 = 0
            goto Lbb
        Lc1:
            r8 = 0
            goto L43
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.platformplayer.layout.LivePlayerWidget.changeCameraStreamWithAnim(com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo, boolean, boolean, boolean):void");
    }

    public final void Lh(boolean z, String str, boolean z2, String str2, C902250ZKy c902250ZKy) {
        Context context;
        C0ZP4 c0zp4;
        int i;
        C903530ZPw c903530ZPwContext;
        if (this.d == null || (context = this.context) == null) {
            return;
        }
        ILivePlayerClient iLivePlayerClientSh = Sh();
        if (iLivePlayerClientSh != null && (c903530ZPwContext = iLivePlayerClientSh.context()) != null) {
            c0zp4 = c903530ZPwContext.LIZJ;
        } else {
            c0zp4 = null;
        }
        LivePlayerScene.LIZ.getClass();
        if (!Intrinsics.areEqual(c0zp4, LivePlayerScene.LIZIZ)) {
            return;
        }
        C0ZKW c0zkwQh = Qh();
        AbsLivePlayerView playerView = getPlayerView();
        C0ZKL c0zkl = this.a;
        c0zkwQh.LJII(new C0ZP8(z, playerView, c0zkl.LJIILLIIL, str, c902250ZKy, c0zkl.LJLIIL, c0zkl.LJLIL, c0zkl.LJLILLLLZI, c0zkl.LJLJI, z2, str2, context));
        if (z) {
            C776810USm c776810USmLJI = Qh().LJI();
            C0ZKL c0zkl2 = this.a;
            int i2 = 0;
            if (c776810USmLJI != null) {
                i = c776810USmLJI.LIZJ;
            } else {
                i = 0;
            }
            c0zkl2.LJJJJJ = i;
            if (c776810USmLJI != null) {
                i2 = c776810USmLJI.LIZJ + c776810USmLJI.LIZIZ;
            }
            c0zkl2.LJJJJIZL = i2;
            DataCenter dataCenter = this.dataCenter;
            if (dataCenter != null) {
                dataCenter.lambda$put$1("data_stream_to_avoid_bottom_position", Integer.valueOf(i2));
            }
            Gi();
        }
    }

    public static void Mh(LivePlayerWidget livePlayerWidget, boolean z, String str, boolean z2, String str2) {
        Context context;
        C0ZP4 c0zp4;
        int i;
        C903530ZPw c903530ZPwContext;
        if (livePlayerWidget.d != null && (context = livePlayerWidget.context) != null) {
            ILivePlayerClient iLivePlayerClientSh = livePlayerWidget.Sh();
            if (iLivePlayerClientSh != null && (c903530ZPwContext = iLivePlayerClientSh.context()) != null) {
                c0zp4 = c903530ZPwContext.LIZJ;
            } else {
                c0zp4 = null;
            }
            LivePlayerScene.LIZ.getClass();
            if (Intrinsics.areEqual(c0zp4, LivePlayerScene.LIZIZ)) {
                Pair<Integer, Integer> pairZh = livePlayerWidget.Zh();
                int iIntValue = pairZh.getFirst().intValue();
                int iIntValue2 = pairZh.getSecond().intValue();
                if (!z) {
                    i = iIntValue;
                } else {
                    i = iIntValue2;
                    iIntValue2 = iIntValue;
                }
                C0ZKU c0zkuRh = livePlayerWidget.Rh();
                AbsLivePlayerView playerView = livePlayerWidget.getPlayerView();
                C0ZKL c0zkl = livePlayerWidget.a;
                C0ZP8 c0zp8 = new C0ZP8(z, playerView, c0zkl.LJIILLIIL, str, null, c0zkl.LJLIIL, c0zkl.LJLIL, c0zkl.LJLILLLLZI, c0zkl.LJLJI, z2, str2, context);
                DataCenter dataCenter = livePlayerWidget.dataCenter;
                Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
                c0zkuRh.LJFF(c0zp8, DataCenterMiddlewareExKt.safeRoom(dataCenter), TuplesKt.to(Integer.valueOf(iIntValue2), Integer.valueOf(i)));
            }
        }
    }

    public static void yi(LivePlayerWidget livePlayerWidget, ViewGroup.MarginLayoutParams marginLayoutParams, int i, int i2, int i3) {
        int iLJIIJ;
        Integer num;
        Boolean bool;
        int iLIZ;
        Pair<C903150ZOk, C0ZP7> pairVh;
        C902410ZLo c902410ZLo;
        Activity activity;
        boolean zBooleanValue = true;
        int iIntValue = 0;
        if (Build.VERSION.SDK_INT >= 24) {
            Context context = livePlayerWidget.context;
            if ((context instanceof Activity) && (activity = (Activity) context) != null && activity.isInPictureInPictureMode()) {
                return;
            }
        }
        C0ZLZ c0zlz = livePlayerWidget.n;
        if (c0zlz != null && livePlayerWidget.ti() && (c902410ZLo = c0zlz.LJIIIIZZ) != null && c902410ZLo.LIZ() && c0zlz.LIZLLL()) {
            Float value = C0ZMW.LIZ.getValue();
            float fLJIL = C1621630sBy.LJIL();
            Intrinsics.checkNotNull(value);
            iLJIIJ = (int) (fLJIL * value.floatValue());
        } else {
            Boolean value2 = new SettingKey<Boolean>() { // from class: X.080O
                {
                    Boolean bool2 = Boolean.TRUE;
                }
            }.getValue();
            Boolean bool2 = Boolean.TRUE;
            if (Intrinsics.areEqual(value2, bool2)) {
                if (PadConfigUtils.LIZJ()) {
                    iLJIIJ = C1621630sBy.LIZJ(122.0f);
                } else {
                    Integer value3 = C1619806Ft.LIZ.getValue();
                    Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
                    iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(value3.intValue());
                }
                if (LiveInitSettingKeys.get_LIVE_PLAYER_LAYOUT_FIX_STATUSBAR()) {
                    if (C1606010rmm.LIZIZ.appContext().getTopSpaceHeight() == 0) {
                        iLIZ = C1503405np.LIZ(C1621630sBy.LJI());
                        iLJIIJ += iLIZ;
                    }
                } else if (C1503405np.LIZJ()) {
                    iLIZ = C1503405np.LIZ(C1621630sBy.LJI());
                    iLJIIJ += iLIZ;
                }
            } else {
                DataCenter dataCenter = livePlayerWidget.dataCenter;
                if (dataCenter != null && (bool = (Boolean) dataCenter.get("status_bar_is_visible", (String) bool2)) != null) {
                    zBooleanValue = bool.booleanValue();
                }
                DataCenter dataCenter2 = livePlayerWidget.dataCenter;
                if (dataCenter2 != null && (num = (Integer) dataCenter2.get("interaction_layer_margin_top", (String) 0)) != null) {
                    iIntValue = num.intValue();
                }
                Integer value4 = C1619806Ft.LIZ.getValue();
                Intrinsics.checkNotNullExpressionValue(value4, "getValue(...)");
                iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(value4.intValue());
                if (!zBooleanValue) {
                    iLJIIJ -= iIntValue;
                }
            }
        }
        marginLayoutParams.topMargin = iLJIIJ;
        C0ZKL c0zkl = livePlayerWidget.a;
        c0zkl.LJJJJJ = iLJIIJ;
        if (i2 != 0) {
            c0zkl.LJJJJIZL = ((i * i3) / i2) + iLJIIJ;
        }
        if (livePlayerWidget.Jh(null) && (pairVh = livePlayerWidget.Vh(i2, i)) != null) {
            livePlayerWidget.a.LJJJJIZL = ((pairVh.getFirst().LIZIZ * i3) / pairVh.getFirst().LIZ) + marginLayoutParams.topMargin;
        }
        DataCenter dataCenter3 = livePlayerWidget.dataCenter;
        if (dataCenter3 != null) {
            dataCenter3.lambda$put$1("data_stream_to_avoid_bottom_position", Integer.valueOf(livePlayerWidget.a.LJJJJIZL));
        }
        DataCenter dataCenter4 = livePlayerWidget.dataCenter;
        if (dataCenter4 != null) {
            dataCenter4.lambda$put$1("data_stream_to_avoid_top_position", Integer.valueOf(livePlayerWidget.a.LJJJJJ));
        }
        livePlayerWidget.wi("player view topMargin : " + iLJIIJ + ",  bottom : " + livePlayerWidget.a.LJJJJIZL);
        livePlayerWidget.Gi();
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomExitV2(long j, String userId, boolean z, Room room, RoomError error, EndReason reason) {
        boolean z2;
        Room room2;
        StreamUrl streamUrl;
        LivePlayerView livePlayerView;
        LivePlayerView livePlayerView2;
        SubStreamState subStreamState;
        IRoomEventHub eventHub;
        MutableLiveData<Boolean> playComplete;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.v2 = false;
        if (LIVE_PK_AUDIENCE_RESIZE_BY_STATE_CHANGE_ENABLE.INSTANCE.getValue().booleanValue()) {
            this.u1 = false;
            C0ZLW c0zlw = this.s;
            if (c0zlw != null) {
                c0zlw.LJIIJJI = false;
                c0zlw.LJIIL = false;
            }
        }
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.sz8)) != null) {
            UtilityKotlinExtentionsKt.LJIJI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
        if (room != null && room.isMergeVSRoom()) {
            z2 = true;
        } else {
            z2 = false;
        }
        VSCameraInfo vSCameraInfoLJIJJ = null;
        if (z2 && RoomKt.LIZ(room)) {
            this.a.LJLJJL = null;
            ILivePlayerClient iLivePlayerClientSh = Sh();
            if (iLivePlayerClientSh != null && (eventHub = iLivePlayerClientSh.getEventHub()) != null && (playComplete = eventHub.getPlayComplete()) != null) {
                playComplete.removeObserver(this.a.LJJIJIL());
            }
            C0ZKL c0zkl = this.a;
            InterfaceC1876707Go interfaceC1876707GoLJIIJJI = C1756906nc.LJIIJJI();
            if (interfaceC1876707GoLJIIJJI != null) {
                vSCameraInfoLJIJJ = interfaceC1876707GoLJIIJJI.LJIJJ(room);
            }
            c0zkl.LJIL(vSCameraInfoLJIJJ);
        }
        DataCenter dataCenter = this.dataCenter;
        if ((dataCenter != null && (subStreamState = (SubStreamState) dataCenter.get("cmd_current_sub_camera_state", (String) SubStreamState.SubStreamOut.INSTANCE)) != null && subStreamState.isSubStream()) || this.a.LJJLIL) {
            DataCenter dataCenter2 = this.dataCenter;
            if (dataCenter2 != null && (room2 = DataCenterExtensionsKt.room(dataCenter2)) != null && (streamUrl = room2.getStreamUrl()) != null) {
                LiveCoreSDKData.PullData pullData = streamUrl.getLiveCoreSDKData().getPullData();
                if (pullData == null) {
                    return;
                }
                String streamData = pullData.getStreamData();
                C0ZKL c0zkl2 = this.a;
                Intrinsics.checkNotNull(streamData);
                c0zkl2.LJIJJ(streamData);
                Integer value = C1146204Tp.LIZ.getValue();
                if (value != null) {
                    if (value.intValue() == 1 && this.T == 1) {
                        AbsLivePlayerView playerView = getPlayerView();
                        if ((playerView instanceof LivePlayerView) && (livePlayerView2 = (LivePlayerView) playerView) != null) {
                            livePlayerView2.resetRenderView();
                        }
                    } else if (value.intValue() == 2) {
                        AbsLivePlayerView playerView2 = getPlayerView();
                        if ((playerView2 instanceof LivePlayerView) && (livePlayerView = (LivePlayerView) playerView2) != null) {
                            livePlayerView.resetRenderView();
                        }
                    }
                }
            }
            C0ZKL c0zkl3 = this.a;
            c0zkl3.LJJLIL = false;
            c0zkl3.getClass();
            c0zkl3.LJJLJ = "";
        }
    }

    public static void lj(final LivePlayerWidget livePlayerWidget, String str, final int i, final int i2, String str2, Integer num, int i3) {
        ILivePlayerClient iLivePlayerClientSh;
        C903530ZPw c903530ZPwContext;
        if ((i3 & 2) != 0) {
            i = livePlayerWidget.getPlayerView().getWidth();
        }
        if ((i3 & 4) != 0) {
            i2 = livePlayerWidget.getPlayerView().getHeight();
        }
        if ((i3 & 8) != 0 && ((iLivePlayerClientSh = livePlayerWidget.Sh()) == null || (c903530ZPwContext = iLivePlayerClientSh.context()) == null || (str2 = c903530ZPwContext.LJIIL) == null)) {
            str2 = "";
        }
        final Integer num2 = null;
        if ((i3 & 16) != 0) {
            num = null;
        }
        livePlayerWidget.getClass();
        if (new SettingKey<Boolean>() { // from class: X.080r
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue()) {
            num2 = num;
        }
        C0ZOV c0zov = livePlayerWidget.L0;
        if (c0zov != null) {
            if (C0ZLT.LIZ.getValue().booleanValue() && (str2 == null || StringsKt__StringsKt.isBlank(str2))) {
                str2 = livePlayerWidget.I;
            }
            c0zov.onLayout(str2, LivePlayerLayoutContextObserver.LIZ(new LayoutContextCollect() { // from class: com.bytedance.android.live.platformplayer.layout.LivePlayerWidget$updatePlayerLayout$1
                public final Pair<Integer, Integer> LIZ;
                public final Function0<ExtraLayoutData> LIZIZ;

                @Override // com.bytedance.android.live.platformplayer.layout.LayoutContextCollect
                public final Function0<ExtraLayoutData> LIZLLL() {
                    return null;
                }

                @Override // com.bytedance.android.live.platformplayer.layout.LayoutContextCollect
                public void onPlayerEvent(LivePlayerEvent event) {
                    Intrinsics.checkNotNullParameter(event, "event");
                }

                @Override // com.bytedance.android.live.platformplayer.layout.LayoutContextCollect
                public final Function0<ExtraLayoutData> LIZ() {
                    return this.LIZIZ;
                }

                @Override // com.bytedance.android.live.platformplayer.layout.LayoutContextCollect
                public final int getScreenHeight() {
                    return i2;
                }

                @Override // com.bytedance.android.live.platformplayer.layout.LayoutContextCollect
                public final int getScreenWidth() {
                    return i;
                }

                @Override // com.bytedance.android.live.platformplayer.layout.LayoutContextCollect
                public final Context getActivityContext() {
                    return this.LIZJ.context;
                }

                @Override // com.bytedance.android.live.platformplayer.layout.LayoutContextCollect
                public final DataCenter getDataCenter() {
                    return this.LIZJ.dataCenter;
                }

                @Override // com.bytedance.android.live.platformplayer.layout.LayoutContextCollect
                public final ILivePlayerClient getLivePlayerClient() {
                    return this.LIZJ.Sh();
                }

                @Override // com.bytedance.android.live.platformplayer.layout.LayoutContextCollect
                public final int getMarginTop() {
                    return LayoutContextCollect.DefaultImpls.getMarginTop(this);
                }

                @Override // com.bytedance.android.live.platformplayer.layout.LayoutContextCollect
                public final ILivePlayerPosition getPreviewPlayerPosition() {
                    return this.LIZJ.M;
                }

                @Override // com.bytedance.android.live.platformplayer.layout.LayoutContextCollect
                public final Room getRoom() {
                    return this.LIZJ.Xi();
                }

                @Override // com.bytedance.android.live.platformplayer.layout.LayoutContextCollect
                public final LiveMode getStreamType() {
                    return this.LIZJ.Xh().LJIILLIIL;
                }

                @Override // com.bytedance.android.live.platformplayer.layout.LayoutContextCollect
                public final StreamUrl getStreamUrl() {
                    return this.LIZJ.Xh().LJJJJZ;
                }

                @Override // com.bytedance.android.live.platformplayer.layout.LayoutContextCollect
                public final int getVideoHeight() {
                    return this.LIZ.getSecond().intValue();
                }

                @Override // com.bytedance.android.live.platformplayer.layout.LayoutContextCollect
                public final int getVideoWidth() {
                    return this.LIZ.getFirst().intValue();
                }

                @Override // com.bytedance.android.live.platformplayer.layout.LayoutContextCollect
                public final boolean isPortrait() {
                    return this.LIZJ.Jh(num2);
                }

                @Override // com.bytedance.android.live.platformplayer.layout.LayoutContextCollect
                public final C903270ZOw LIZIZ() {
                    C1HOT gameStickerServiceV2;
                    C183O c183oLJFF;
                    this.LIZJ.getClass();
                    ILiveService liveService = TTLiveService.getLiveService();
                    if (liveService == null || (gameStickerServiceV2 = liveService.getGameStickerServiceV2()) == null || (c183oLJFF = gameStickerServiceV2.LJFF(GameStickerScene.ENTER)) == null) {
                        return null;
                    }
                    return c183oLJFF.h;
                }

                @Override // com.bytedance.android.live.platformplayer.layout.LayoutContextCollect
                public final C903220ZOr LIZJ() {
                    C1HOT gameStickerServiceV2;
                    C183O c183oLJFF;
                    this.LIZJ.getClass();
                    ILiveService liveService = TTLiveService.getLiveService();
                    if (liveService == null || (gameStickerServiceV2 = liveService.getGameStickerServiceV2()) == null || (c183oLJFF = gameStickerServiceV2.LJFF(GameStickerScene.ENTER)) == null) {
                        return null;
                    }
                    return c183oLJFF.al1();
                }

                @Override // com.bytedance.android.live.platformplayer.layout.LayoutContextCollect
                public final C0ZP4 getUseScene() {
                    C903530ZPw c903530ZPwContext2;
                    C0ZP4 c0zp4;
                    ILivePlayerClient iLivePlayerClientSh2 = this.LIZJ.Sh();
                    if (iLivePlayerClientSh2 == null || (c903530ZPwContext2 = iLivePlayerClientSh2.context()) == null || (c0zp4 = c903530ZPwContext2.LIZJ) == null) {
                        return C0ZP4.LIZIZ;
                    }
                    return c0zp4;
                }

                {
                    this.LIZ = this.LIZJ.Zh();
                    this.LIZIZ = new ALambdaS853S0100000_22(this.LIZJ, 289);
                }
            }), str);
        }
    }
}
