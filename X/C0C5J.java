package X;

import Y.ACListenerS201S0000000_6;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS4S0300000_2;
import Y.ACListenerS535S0100000_6;
import Y.ACListenerS62S0101000_6;
import Y.AConsumerS272S0200000_6;
import Y.AConsumerS3S0100100_6;
import Y.AConsumerS5S1100100_6;
import Y.AConsumerS6S0000100_6;
import Y.AConsumerS94S0100000_6;
import Y.ADListenerS697S0100000_3;
import Y.AObjectS146S0100000_6;
import Y.AObjectS16S0000000_6;
import Y.AObjectS486S0100000_3;
import Y.ARunnableS342S0100000_3;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.live.api.KtExtFunsKt;
import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.core.utils.ExceptionUtils;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.link.IMultiLinkServiceExternal;
import com.bytedance.android.live.liveinteract.animation.universalwidget.MultiLinkUniversalAnimWidget;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.fulllink.InteractLinkFullLinkMonitor;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.ToolbarVideoInteractBehavior;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.LinkDialog;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.playmode.PlayModeConfig;
import com.bytedance.android.live.liveinteract.interact.audience.InteractAudienceAnchorWidget;
import com.bytedance.android.live.liveinteract.interact.audience.InteractAudienceGuestWidget;
import com.bytedance.android.live.liveinteract.interactivesong.impl.InteractiveSongWidget;
import com.bytedance.android.live.liveinteract.linkpanel.api.LinkAnchorApi;
import com.bytedance.android.live.liveinteract.linkpanel.util.LinkPanelUtilKt;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.core.LinkUserInfoCenterV2;
import com.bytedance.android.live.liveinteract.plantform.dynamicframe.MultiLinkDynamicWidget;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser;
import com.bytedance.android.live.liveinteract.plantform.model.WaitingUserList;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.playmode.IncompatibleTag;
import com.bytedance.android.live.liveinteract.playmode.SceneType;
import com.bytedance.android.live.liveinteract.revenue.battle.GuestBattleWidget;
import com.bytedance.android.live.liveinteract.revenue.fight.dynamic.DynamicTeamFightWidget;
import com.bytedance.android.live.liveinteract.revenue.game.LinkMicGameWidget;
import com.bytedance.android.live.liveinteract.revenue.guestlink.GuestLinkWidget;
import com.bytedance.android.live.liveinteract.revenue.linkroomfight.core.LinkRoomFightContext;
import com.bytedance.android.live.liveinteract.utils.MultiSceneEnterRoomStatisticsUtils;
import com.bytedance.android.live.liveinteract.videotalk.ui.SmoothLeaveRoomManager;
import com.bytedance.android.live.liveinteract.voicechat.dialog.VoiceChatRoomConfirmDialog;
import com.bytedance.android.live.liveinteract.voicechat.dialog.VoiceInteractSceneDialog;
import com.bytedance.android.live.liveinteract.voicechat.match.viewmodel.ChatMatchViewModel;
import com.bytedance.android.live.liveinteract.voicechat.match.widget.ChatMatchWidget;
import com.bytedance.android.live.liveinteract.voicechat.toolbar.ToolbarAudioInteractBehavior;
import com.bytedance.android.live.liveinteract.voicechat.toolbar.ToolbarInteractSceneBehavior;
import com.bytedance.android.live.liveinteract.voicechat.toolbar.ToolbarMultiSceneGamePlayBehavior;
import com.bytedance.android.live.liveinteract.widget.widget.LinkFollowGuideDialog;
import com.bytedance.android.live.multilink.impl.MultiLinkSeiIndicator;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.pk.audience.IMultiPkAudienceLinkOutService;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.live.room.IMiddlewareMicRoomService;
import com.bytedance.android.live.ui.BaseLiveBackground;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.depend.NewPluginType;
import com.bytedance.android.livesdk.chatroom.event.BroadcastPauseEvent;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkMicPlayMode;
import com.bytedance.android.livesdk.chatroom.ui.BannedTipsDialog;
import com.bytedance.android.livesdk.chatroom.ui.framework.IComponentAbilityKt;
import com.bytedance.android.livesdk.chatroom.ui.framework.LoadState;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.closeroom.CloseRoomInterceptList;
import com.bytedance.android.livesdk.config.MultiLinkGiftImproveConfig;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.config.link.PkLinkABUtils;
import com.bytedance.android.livesdk.config.link.VideoRoomPreApplyLinkUtils;
import com.bytedance.android.livesdk.config.link.VideoTalkAudienceUtils;
import com.bytedance.android.livesdk.config.link.VideoTalkIntegrationUtils;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.link.model.ILinkerDetail;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.message.linker.ILinkmicInfoWithRtcInfoData;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.utils.BusinessTaskChain;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.linker.IBanUser;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerClientUIInfoChangeContent;
import com.bytedance.android.livesdkapi.depend.player.ILivePlatformPlayerProxy;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.roomplayer.SwitchResolutionResult;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.facebook.cache.common.CacheKey;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.imagepipeline.cache.CountingMemoryCache;
import com.facebook.imagepipeline.image.CloseableImage;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ttm.player.MediaPlayer;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.BehaviorSubject;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS111S0101000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0C5J, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0C5J extends C061L implements C0C5B, Observer<KVData>, C0C3E {
    public Disposable A;
    public C268430AXe C;
    public String D;
    public Disposable N;
    public LinkUserInfoCenterV2 a;
    public InteractAudienceAnchorWidget b;
    public InteractAudienceGuestWidget c;
    public C0C5W d;
    public C0C5S e;
    public C0C5Q f;
    public C0C5K g;
    public C302950BnO h;
    public C0C57 i;
    public IRoom j;
    public LiveMode k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public C0C5X f1436m;
    public int n;
    public final boolean o;
    public final ViewGroup p;
    public C0BV6 q;
    public LinkDialog r;
    public VoiceInteractSceneDialog s;
    public Disposable z;

    /* renamed from: t, reason: collision with root package name */
    public final ToolbarAudioInteractBehavior f1437t = ((C18555078k) ((IInteractService) ServiceManager.getService(IInteractService.class)).getMultiLinkToolbarService()).LIZ;
    public final ToolbarVideoInteractBehavior u = ((C18555078k) ((IInteractService) ServiceManager.getService(IInteractService.class)).getMultiLinkToolbarService()).LIZIZ;
    public final ToolbarInteractSceneBehavior v = new ToolbarInteractSceneBehavior(this);
    public final C297480BeZ w = new C297480BeZ();
    public final ToolbarMultiSceneGamePlayBehavior x = new ToolbarMultiSceneGamePlayBehavior();
    public final C309330Bxg y = new C309330Bxg();
    public CompositeDisposable B = new CompositeDisposable();
    public boolean E = false;
    public boolean F = true;
    public boolean G = false;
    public C0C5L H = null;
    public final CompositeDisposable I = new CompositeDisposable();

    /* renamed from: J, reason: collision with root package name */
    public final MultiLinkSeiIndicator f1434J = new MultiLinkSeiIndicator();
    public final BehaviorSubject<Boolean> K = BehaviorSubject.createDefault(Boolean.FALSE);
    public final C312130C5g L = new InterfaceC312250C5s() { // from class: X.0C5g
    };
    public final AObjectS146S0100000_6 M = new AObjectS146S0100000_6(this, 55);

    /* renamed from: O, reason: collision with root package name */
    public C0Q3B f1435O = null;
    public boolean P = false;
    public final C312140C5h Q = new InterfaceC2270621DnN() { // from class: X.0C5h
        @Override // X.InterfaceC2270621DnN
        public final void onCancel(String str) {
        }

        @Override // X.InterfaceC2270621DnN
        public final void onSuccess(String str) {
        }
    };

    @Override // X.C061L
    public final void Ig() {
        this.P = true;
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d426c;
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.IWidget
    public final /* synthetic */ String getLogTag() {
        return getClass().getName();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.a100.a151";
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.IWidget
    public final /* synthetic */ void logThrowable(Throwable th) {
        ALogger.stacktrace(6, getLogTag(), th.getStackTrace());
    }

    @Override // X.C061L, X.C0C8F, com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C061L, X.InterfaceC1562005xH
    public final void yo() {
    }

    @Override // X.C0C5B, X.C0C3E
    public final int LIZJ() {
        return this.n;
    }

    @Override // X.C0C3E
    public final BehaviorSubject<Boolean> Ng() {
        return this.K;
    }

    @Override // X.C061L, X.InterfaceC1525205rL
    public final CloseRoomInterceptList config() {
        return CloseRoomInterceptList.LINKING_REMAIN;
    }

    @Override // com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, X.InterfaceC1429805bx
    public final Lifecycle getLifecycleCompat() {
        return this.lifecycleRegistry;
    }

    @Override // X.C0C3E
    public final ILinkUserInfoCenter getLinkUserInfoCenter() {
        return this.a;
    }

    @Override // X.C0C3E
    public final View LJJIJIIJIL() {
        return this.f1436m.LJJIJIIJIL();
    }

    @Override // X.C0C8F
    public final int getScene() {
        return C309430Bxq.LJ();
    }

    @Override // X.C0C3E
    public final void handleInteractClick() throws JSONException {
        Xg(false);
    }

    @Override // X.C0C3E
    public final void initAndTurnOnVoiceChatRoom() {
        C0C57 c0c57 = this.i;
        if (c0c57 != null) {
            c0c57.LJLILLLLZI();
        }
    }

    @Override // X.C0C3E
    public final BaseLiveBackground m() {
        return this.f1436m.m();
    }

    @Override // X.C0C3E
    public final boolean ph() {
        if (this.d != null) {
            return true;
        }
        return false;
    }

    @Override // X.C0C3E
    public final boolean Qg() {
        return C270180Abd.LIZ(this.n, 8);
    }

    public final boolean Rh() {
        if (this.l && this.j.isLiveTypeAudio()) {
            return true;
        }
        return false;
    }

    @Override // X.C0C3E
    public final Widget Zg() {
        return this.f1436m.n(9, "default");
    }

    @Override // X.C0C3E
    public final boolean dh() {
        if (this.n == 2) {
            return true;
        }
        return false;
    }

    @Override // X.C0C3E
    public final void initAndTurnOnChorusKTV() {
        C0C57 c0c57 = this.i;
        if (c0c57 != null) {
            c0c57.LJJJJLI(true, 5, false, true, "", false);
        }
    }

    @Override // X.C0C3E
    public final void initAndTurnOnKTV() {
        C0C57 c0c57 = this.i;
        if (c0c57 != null) {
            c0c57.LJJJJLI(true, 1, false, false, "", false);
        }
    }

    @Override // X.C0C3E
    public final void kh() {
        ((IPerformanceManager) ServiceManager.getService(IPerformanceManager.class)).onModuleStop("link_mic");
    }

    @Override // X.C0C3E
    public final boolean oh() {
        return C270180Abd.LIZ(this.n, 32);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onPause() {
        super.onPause();
        this.f1434J.LJIIIIZZ = true;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        super.onResume();
        this.f1434J.LJIIIIZZ = false;
    }

    @Override // X.C0C3E
    public final void sh() {
        if (C0C8B.LIZ() != null) {
            C0C8B.LIZ().close();
        }
    }

    public final boolean Qh() {
        if (this.l && ((Boolean) C0Q6W.G.getValue(null, C0Q6W.LIZ[264])).booleanValue()) {
            return true;
        }
        return false;
    }

    @Override // X.C0C3E
    public final void Ug() {
        if (this.i != null) {
            if (!this.l && C0Q6W.LJJLL()) {
                this.i.LJJLIIIJ();
            } else {
                this.i.LJJLIIIIJ();
            }
        }
    }

    @Override // X.C061L, X.InterfaceC1562005xH
    public final void aW() {
        this.E = true;
        C0C57 c0c57 = this.i;
        if (c0c57 != null) {
            c0c57.LJLLILLLL(this.j.getRoomId());
            this.E = false;
        }
    }

    @Override // X.C0C3E
    public final void pkInviteUnloadWidget() {
        if (C270180Abd.LIZ(this.n, 32)) {
            this.G = true;
            this.f1436m.LLILLIZIL(this.f.getWidget());
            this.f = null;
        }
    }

    @Override // X.C0C5B
    public final void wj0() {
        if (isViewValid() && C270180Abd.LIZ(this.n, 32) && !this.l) {
            x(32);
        }
    }

    public static void Ch() {
        HashMap map = new HashMap();
        map.put("action_type", "show");
        map.put("live_type", "video_live");
        map.put("function_type", "live");
        map.put("source", "bottom");
        TalkRoomLogUtils.LJLJLJ(map);
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_function_icon", map, IRoom.class, C274780Aj3.class);
    }

    @Override // X.C0C3E
    public final void Mg() {
        if (C270180Abd.LIZ(this.n, 2)) {
            this.u.LJI(1.0f, R.drawable.__res_0x7f0869de, R.drawable.__res_0x7f0869de);
            return;
        }
        this.u.LJI(1.0f, R.drawable.__res_0x7f0868b9, R.drawable.__res_0x7f0868b9);
        if (!Rh()) {
            return;
        }
        this.v.setAlpha(1.0f);
    }

    public final void Oh() {
        C1673506aA.LJFF().LIZ(ToolbarButton.PK.extended());
        if (C309360Bxj.LIZLLL()) {
            ALogger.i("CrossLink.unLoadMultiSceneGamePlayToolbar", "mRoomBattleBehavior unload");
            C1673506aA.LJFF().LJJIIJZLJL(ToolbarButton.INTERACTION_ROOM_BATTLE.extended(), this.y);
        } else {
            ALogger.i("CrossLink.unLoadMultiSceneGamePlayToolbar", "mMultiSceneGamePlayBehavior unload");
            C1673506aA.LJFF().LJJIIJZLJL(ToolbarButton.MULTI_SCENE_GAME_PLAY.extended(), this.x);
        }
    }

    @Override // X.C0C3E
    public final boolean Rg() {
        C268430AXe c268430AXe = this.C;
        if (c268430AXe == null || c268430AXe.d == null || !((IMiddlewareMicRoomService) ServiceManager.getService(IMiddlewareMicRoomService.class)).isMicRoom(this.j) || !this.C.d.getValue().booleanValue() || this.l) {
            return false;
        }
        return true;
    }

    @Override // X.C0C3E
    public final void multiAnchorLoadVideoTalk() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("multiAnchorLoadVideoTalk ");
        sb.append(this.n);
        ALogger.i("ttlive_link", StringBuilderCache.release(sb));
        if (!C270180Abd.LIZ(this.n, 32)) {
            this.dataCenter.lambda$put$1("pk_invite_fail_load_video_talk_widget", Boolean.TRUE);
            this.i.LJLLILLLL(this.j.getRoomId());
        }
    }

    @Override // X.C0C3E
    public final void multiAnchorUnloadVideoTalk() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("multiAnchorUnloadVideoTalk ");
        sb.append(this.n);
        ALogger.i("ttlive_link", StringBuilderCache.release(sb));
        if (C270180Abd.LIZ(this.n, 32)) {
            x(32);
        }
    }

    @Override // X.C0C3E
    public final void pkInviteFailLoadWidget() {
        if (this.G) {
            this.G = false;
            this.n = C270180Abd.LIZIZ(this.n, 32);
            this.dataCenter.lambda$put$1("pk_invite_fail_load_video_talk_widget", Boolean.TRUE);
            this.i.LJLLILLLL(this.j.getRoomId());
        }
    }

    public final void th() {
        Pair pairLIZ = C183P.LIZ(new AObjectS16S0000000_6(3));
        C306480Bt5 c306480Bt5 = (C306480Bt5) pairLIZ.getFirst();
        C183Q.LIZ("multi_revenue_data_context", c306480Bt5);
        this.A = (Disposable) pairLIZ.getSecond();
        enableSubWidgetManager();
        final WidgetManager widgetManager = this.subWidgetManager;
        ((InterfaceC1702506eq) c306480Bt5.f.LIZ(c306480Bt5, C306480Bt5.i[4])).LIZLLL(new C0C5O(widgetManager) { // from class: X.0Buk
            public static final /* synthetic */ int LJI = 0;
            public WidgetManager LIZ;
            public final ConcurrentHashMap<Integer, InterfaceC307520Bul> LIZIZ = new ConcurrentHashMap<>();
            public final ConcurrentHashMap<Integer, C307440Bud> LIZJ = new ConcurrentHashMap<>();
            public final ConcurrentHashMap<Integer, C307440Bud> LIZLLL = new ConcurrentHashMap<>();
            public final ConcurrentHashMap<Integer, C307440Bud> LJ = new ConcurrentHashMap<>();
            public Widget LJFF;

            @Override // X.C0C5O
            public final void clear() {
                this.LIZIZ.clear();
                this.LJ.clear();
                this.LIZJ.clear();
                this.LIZLLL.clear();
                this.LIZ = null;
                this.LJFF = null;
            }

            @Override // X.C0C5O
            public final void LIZJ(DataCenter dataCenter) {
                Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                dataCenter.lambda$put$1("data_multi_lick_dynamic_widget_start", Boolean.TRUE);
            }

            @Override // X.C0C5O
            public final boolean LIZLLL(Widget sceneWidget) {
                WidgetManager widgetManager2;
                List<Widget> list;
                Intrinsics.checkNotNullParameter(sceneWidget, "sceneWidget");
                Widget widget = this.LJFF;
                if (widget == null || (widgetManager2 = sceneWidget.subWidgetManager) == null || (list = widgetManager2.widgets) == null) {
                    return false;
                }
                return list.contains(widget);
            }

            @Override // X.C0C5O
            public final void LJI(DataCenter dataCenter) {
                if (C307590Bus.LIZ.getValue().booleanValue() && dataCenter != null) {
                    dataCenter.lambda$put$1("data_multi_lick_dynamic_widget_start", Boolean.FALSE);
                }
            }

            {
                List<Widget> list;
                this.LIZ = widgetManager;
                WidgetManager widgetManager2 = this.LIZ;
                if (widgetManager2 != null && (list = widgetManager2.widgets) != null) {
                    for (LifecycleOwner lifecycleOwner : list) {
                        if (lifecycleOwner instanceof InterfaceC307520Bul) {
                            LJIIIIZZ((InterfaceC307520Bul) lifecycleOwner);
                        }
                    }
                }
                List list2 = CollectionsKt___CollectionsKt.toList(((LinkedHashMap) C307400BuZ.LIZ).values());
                if (list2 != null) {
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        LJIIIIZZ((InterfaceC307520Bul) it.next());
                    }
                }
            }

            @Override // X.C0C5O
            public final boolean LIZ(int i) {
                Pair<Boolean, String> pairIsSupportSceneChange;
                Iterator<Map.Entry<Integer, InterfaceC307520Bul>> it = this.LIZIZ.entrySet().iterator();
                while (it.hasNext()) {
                    InterfaceC307520Bul value = it.next().getValue();
                    if (value.isOpen() && (pairIsSupportSceneChange = value.isSupportSceneChange(i)) != null && !pairIsSupportSceneChange.getFirst().booleanValue()) {
                        ToastUtil.centerToast(pairIsSupportSceneChange.getSecond());
                        return false;
                    }
                }
                return true;
            }

            @Override // X.InterfaceC307920BvP
            public final void LJFF(InterfaceC307520Bul playMode) {
                Intrinsics.checkNotNullParameter(playMode, "playMode");
                int i = playMode.getPlayModeInfo().LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("unregisterPlayModeWidget ");
                sb.append(i);
                C307550Buo.LIZ(StringBuilderCache.release(sb));
                if (this.LJ.containsKey(Integer.valueOf(i))) {
                    this.LJ.remove(Integer.valueOf(i));
                }
                if (this.LIZJ.containsKey(Integer.valueOf(i))) {
                    this.LIZJ.remove(Integer.valueOf(i));
                }
                if (this.LIZLLL.containsKey(Integer.valueOf(i))) {
                    this.LIZLLL.remove(Integer.valueOf(i));
                }
                if (this.LIZIZ.containsKey(Integer.valueOf(i))) {
                    this.LIZIZ.remove(Integer.valueOf(i));
                }
            }

            @Override // X.C0C5O
            public final boolean LJIILJJIL(int i) {
                Pair<Boolean, String> pairIsSupportUiLayoutChang;
                Iterator<Map.Entry<Integer, InterfaceC307520Bul>> it = this.LIZIZ.entrySet().iterator();
                while (it.hasNext()) {
                    InterfaceC307520Bul value = it.next().getValue();
                    if (value.isOpen() && (pairIsSupportUiLayoutChang = value.isSupportUiLayoutChang(i)) != null && !pairIsSupportUiLayoutChang.getFirst().booleanValue()) {
                        ToastUtil.centerToast(pairIsSupportUiLayoutChang.getSecond());
                        return false;
                    }
                }
                return true;
            }

            @Override // X.C0C5O
            public final void LJIILL(Widget sceneWidget) {
                Widget preloadDynamicWidget;
                Intrinsics.checkNotNullParameter(sceneWidget, "sceneWidget");
                if (C307580Bur.LIZ.getValue().booleanValue()) {
                    return;
                }
                IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
                if (iInteractService != null) {
                    preloadDynamicWidget = iInteractService.getPreloadDynamicWidget();
                } else {
                    preloadDynamicWidget = null;
                }
                if (preloadDynamicWidget != null) {
                    IInteractService iInteractService2 = (IInteractService) ServiceManager.getService(IInteractService.class);
                    if (iInteractService2 != null) {
                        iInteractService2.removePreloadDynamicWidget();
                    }
                    ALogger.i("MultiLinkDynamicWidget-AdvanceLoad", "PlayModeService unloadDynamicWidget from IInteractService");
                } else {
                    ALogger.d("MultiLinkDynamicWidget-AdvanceLoad", "PlayModeService unloadDynamicWidget from subWidgetManager");
                    WidgetManager widgetManager2 = sceneWidget.subWidgetManager;
                    if (widgetManager2 != null) {
                        widgetManager2.unload(this.LJFF);
                    }
                }
                this.LJFF = null;
            }

            @Override // X.InterfaceC307920BvP
            public final void LJIIIIZZ(InterfaceC307520Bul playMode) {
                Intrinsics.checkNotNullParameter(playMode, "playMode");
                int i = playMode.getPlayModeInfo().LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("registerPlayMode: ");
                sb.append(i);
                C307550Buo.LIZ(StringBuilderCache.release(sb));
                this.LIZIZ.put(Integer.valueOf(i), playMode);
                C307440Bud c307440BudLIZ = C307480Buh.LIZ(IncompatibleTag.SCENE, playMode.getPlayModeInfo(), playMode.getIncompatibleSourceList());
                C307440Bud c307440BudLIZ2 = C307480Buh.LIZ(IncompatibleTag.UI_LAYOUT, playMode.getPlayModeInfo(), playMode.getIncompatibleSourceList());
                C307440Bud c307440BudLIZ3 = C307480Buh.LIZ(IncompatibleTag.PLAY_MODE, playMode.getPlayModeInfo(), playMode.getIncompatibleSourceList());
                if (c307440BudLIZ3 != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("registerPlayMode: ");
                    sb2.append(i);
                    sb2.append(" playModeChecker rule : ");
                    sb2.append(c307440BudLIZ3.LIZJ());
                    C307550Buo.LIZ(StringBuilderCache.release(sb2));
                    for (Map.Entry<Integer, C307440Bud> entry : this.LJ.entrySet()) {
                        HashMap<Integer, String> map = entry.getValue().LIZJ;
                        if (map.containsKey(Integer.valueOf(i)) && !c307440BudLIZ3.LIZJ.containsKey(entry.getKey())) {
                            c307440BudLIZ3.LIZ(new Pair<>(entry.getKey(), null));
                        }
                        if (!map.containsKey(Integer.valueOf(i)) && c307440BudLIZ3.LIZJ.containsKey(entry.getKey())) {
                            entry.getValue().LIZ(new Pair<>(Integer.valueOf(i), null));
                        }
                    }
                    this.LJ.put(Integer.valueOf(i), c307440BudLIZ3);
                }
                if (c307440BudLIZ != null) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("registerPlayMode: ");
                    sb3.append(i);
                    sb3.append(" sceneChecker rule : ");
                    sb3.append(c307440BudLIZ.LIZJ());
                    C307550Buo.LIZ(StringBuilderCache.release(sb3));
                    this.LIZJ.put(Integer.valueOf(i), c307440BudLIZ);
                }
                if (c307440BudLIZ2 != null) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("registerPlayMode: ");
                    sb4.append(i);
                    sb4.append(" uiLayoutChecker rule : ");
                    sb4.append(c307440BudLIZ2.LIZJ());
                    C307550Buo.LIZ(StringBuilderCache.release(sb4));
                    this.LIZLLL.put(Integer.valueOf(i), c307440BudLIZ2);
                }
            }

            @Override // X.InterfaceC307920BvP
            public final void g(int i, int i2) {
                C0QGB.LJJJI.getClass();
                C0QGB c0qgbLIZ = C0QGC.LIZ();
                if (c0qgbLIZ != null) {
                    c0qgbLIZ.g(i, i2);
                }
            }

            @Override // X.InterfaceC307920BvP
            public final boolean LJIILIIL(int i, HashMap<String, Object> map) {
                InterfaceC307520Bul interfaceC307520Bul;
                InterfaceC307520Bul interfaceC307520Bul2 = this.LIZIZ.get(Integer.valueOf(i));
                if (interfaceC307520Bul2 == null || !interfaceC307520Bul2.isOpen() || (interfaceC307520Bul = this.LIZIZ.get(Integer.valueOf(i))) == null) {
                    return false;
                }
                interfaceC307520Bul.tryStopPlayMode(map);
                return true;
            }

            @Override // X.C0C5O
            public final void LJII(Widget sceneWidget, SceneType sceneType) {
                Widget widgetCreatePlayModeWidget;
                Intrinsics.checkNotNullParameter(sceneWidget, "sceneWidget");
                Intrinsics.checkNotNullParameter(sceneType, "sceneType");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("loadPlayModes, sceneType = ");
                sb.append(sceneType);
                ALogger.d("PlayModeService", StringBuilderCache.release(sb));
                sceneWidget.enableSubWidgetManager();
                for (PlayModeConfig playModeConfig : PlayModeConfig.values()) {
                    if (playModeConfig.isEnable(sceneType) && (widgetCreatePlayModeWidget = playModeConfig.createPlayModeWidget(sceneType)) != null) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("loadPlayMode, playModeConfig = ");
                        sb2.append(playModeConfig);
                        sb2.append(", playModeWidget = ");
                        sb2.append(widgetCreatePlayModeWidget.getClass().getSimpleName());
                        ALogger.d("PlayModeService", StringBuilderCache.release(sb2));
                        sceneWidget.subWidgetManager.load(widgetCreatePlayModeWidget);
                    }
                }
            }

            @Override // X.InterfaceC307920BvP
            public final C307460Buf LJIIL(int i, HashMap<String, Object> map) {
                InterfaceC307520Bul interfaceC307520Bul = this.LIZIZ.get(Integer.valueOf(i));
                if (interfaceC307520Bul == null) {
                    IncompatibleTag incompatibleTag = IncompatibleTag.PLAY_MODE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("unloadedPlayMode_");
                    sb.append(i);
                    return new C307460Buf(incompatibleTag, i, false, StringBuilderCache.release(sb), 16);
                }
                interfaceC307520Bul.beforeOpen();
                C307460Buf c307460BufLJIIJ = LJIIJ(i, map);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("tryStartPlayMode checkResult ");
                sb2.append(C307500Buj.LIZ(c307460BufLJIIJ));
                C307550Buo.LIZ(StringBuilderCache.release(sb2));
                if (c307460BufLJIIJ.LIZJ) {
                    InterfaceC307520Bul interfaceC307520Bul2 = this.LIZIZ.get(Integer.valueOf(i));
                    if (interfaceC307520Bul2 != null) {
                        interfaceC307520Bul2.tryStartPlayMode(map);
                    }
                } else {
                    String str = c307460BufLJIIJ.LJ;
                    if (str != null && str.length() != 0) {
                        ToastUtil.centerToast(c307460BufLJIIJ.LJ);
                        return c307460BufLJIIJ;
                    }
                }
                return c307460BufLJIIJ;
            }

            @Override // X.InterfaceC307920BvP
            public final C307460Buf LJIIJ(int i, HashMap<String, Object> map) {
                C307440Bud c307440Bud;
                InterfaceC307520Bul value;
                ArrayList<Integer> overlayWhiteList;
                C307440Bud c307440Bud2 = this.LIZJ.get(Integer.valueOf(i));
                if (c307440Bud2 != null) {
                    int currentScene = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene();
                    ConcurrentHashMap<Integer, InterfaceC307520Bul> loadedPlayModes = this.LIZIZ;
                    Intrinsics.checkNotNullParameter(loadedPlayModes, "loadedPlayModes");
                    C307460Buf c307460BufLIZIZ = c307440Bud2.LIZIZ(CollectionsKt__CollectionsKt.arrayListOf(Integer.valueOf(currentScene)), loadedPlayModes);
                    if (!c307460BufLIZIZ.LIZJ) {
                        return c307460BufLIZIZ;
                    }
                }
                C307440Bud c307440Bud3 = this.LIZLLL.get(Integer.valueOf(i));
                if (c307440Bud3 != null) {
                    int currentUiLayout = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentUiLayout();
                    ConcurrentHashMap<Integer, InterfaceC307520Bul> loadedPlayModes2 = this.LIZIZ;
                    Intrinsics.checkNotNullParameter(loadedPlayModes2, "loadedPlayModes");
                    C307460Buf c307460BufLIZIZ2 = c307440Bud3.LIZIZ(CollectionsKt__CollectionsKt.arrayListOf(Integer.valueOf(currentUiLayout)), loadedPlayModes2);
                    if (!c307460BufLIZIZ2.LIZJ) {
                        return c307460BufLIZIZ2;
                    }
                }
                if (this.LJ.containsKey(Integer.valueOf(i)) && (c307440Bud = this.LJ.get(Integer.valueOf(i))) != null) {
                    InterfaceC307520Bul interfaceC307520Bul = this.LIZIZ.get(Integer.valueOf(i));
                    if (interfaceC307520Bul != null && (overlayWhiteList = interfaceC307520Bul.getOverlayWhiteList()) != null && !overlayWhiteList.isEmpty()) {
                        Iterator<Integer> it = overlayWhiteList.iterator();
                        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                        while (it.hasNext()) {
                            Integer next = it.next();
                            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                            int iIntValue = next.intValue();
                            if (c307440Bud.LIZJ.containsKey(Integer.valueOf(iIntValue))) {
                                c307440Bud.LIZJ.remove(Integer.valueOf(iIntValue));
                            }
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("playModeOpenCheck : ");
                        sb.append(i);
                        sb.append(" after  filter white list rule : ");
                        sb.append(c307440Bud.LIZJ());
                        C307550Buo.LIZ(StringBuilderCache.release(sb));
                    }
                    ArrayList arrayList = new ArrayList();
                    for (Map.Entry<Integer, InterfaceC307520Bul> entry : this.LIZIZ.entrySet()) {
                        if (entry != null && (value = entry.getValue()) != null && value.isOpen()) {
                            arrayList.add(entry.getKey());
                        }
                    }
                    C307460Buf c307460BufLIZIZ3 = c307440Bud.LIZIZ(arrayList, this.LIZIZ);
                    if (!c307460BufLIZIZ3.LIZJ) {
                        return c307460BufLIZIZ3;
                    }
                }
                InterfaceC307520Bul interfaceC307520Bul2 = this.LIZIZ.get(Integer.valueOf(i));
                if (interfaceC307520Bul2 == null) {
                    IncompatibleTag incompatibleTag = IncompatibleTag.PLAY_MODE;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("unloadedPlayMode_");
                    sb2.append(i);
                    return new C307460Buf(incompatibleTag, i, false, StringBuilderCache.release(sb2), 16);
                }
                C307460Buf c307460BufIsCanOpen = interfaceC307520Bul2.isCanOpen(map);
                if (!c307460BufIsCanOpen.LIZJ) {
                    return c307460BufIsCanOpen;
                }
                return new C307460Buf(IncompatibleTag.PLAY_MODE, i, true, (String) null, 24);
            }

            @Override // X.InterfaceC307920BvP
            public final void LJ(boolean z, int i, HashMap map) {
                String str;
                C307420Bub playModeInfo;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("notifyPlayModeStatus ");
                InterfaceC307520Bul interfaceC307520Bul = this.LIZIZ.get(Integer.valueOf(i));
                if (interfaceC307520Bul != null && (playModeInfo = interfaceC307520Bul.getPlayModeInfo()) != null) {
                    str = playModeInfo.LIZIZ;
                } else {
                    str = null;
                }
                sb.append(str);
                sb.append(" playMode: ");
                sb.append(i);
                sb.append(" isOpen: ");
                sb.append(z);
                C307550Buo.LIZ(StringBuilderCache.release(sb));
                if (z) {
                    C307460Buf c307460BufLJIIJ = LJIIJ(i, map);
                    if (!c307460BufLJIIJ.LIZJ) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("notifyPlayModeStatus checkResult ");
                        sb2.append(C307500Buj.LIZ(c307460BufLJIIJ));
                        C307550Buo.LIZ(StringBuilderCache.release(sb2));
                    }
                }
            }

            @Override // X.InterfaceC307920BvP
            public final MultiLinkUniversalAnimWidget LJIIJJI(Widget sceneWidget, SceneType sceneType, ViewGroup rootView) {
                Intrinsics.checkNotNullParameter(sceneWidget, "sceneWidget");
                Intrinsics.checkNotNullParameter(sceneType, "sceneType");
                Intrinsics.checkNotNullParameter(rootView, "rootView");
                if (!((MultiLinkGiftImproveConfig) C0Q6Y.LIZLLL.getValue(null, C0Q6Y.LIZ[2])).getEnable()) {
                    ALogger.i("PlayModeService", "loadRenderAnimWidget, not enable");
                    return null;
                }
                Widget.WidgetCallback widgetCallback = sceneWidget.widgetCallback;
                if (widgetCallback != null && widgetCallback.getWidgetManager() != null) {
                    sceneWidget.enableSubWidgetManager();
                    MultiLinkUniversalAnimWidget multiLinkUniversalAnimWidget = new MultiLinkUniversalAnimWidget(rootView, sceneType);
                    WidgetManager widgetManager2 = sceneWidget.subWidgetManager;
                    if (widgetManager2 != null) {
                        widgetManager2.load(multiLinkUniversalAnimWidget);
                    }
                    return multiLinkUniversalAnimWidget;
                }
                ALogger.e("PlayModeService", "widgetCallback not ready");
                return null;
            }

            @Override // X.C0C5O
            public final void LIZIZ(Widget sceneWidget, SceneType sceneType, ViewGroup rootView) {
                long jLJFF;
                Widget multiLinkDynamicWidget;
                Widget preloadDynamicWidget;
                Intrinsics.checkNotNullParameter(sceneWidget, "sceneWidget");
                Intrinsics.checkNotNullParameter(sceneType, "sceneType");
                Intrinsics.checkNotNullParameter(rootView, "rootView");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("PlayModeService loadDynamicWidget sceneWidget ");
                sb.append(sceneWidget);
                sb.append(" sceneType ");
                sb.append(sceneType);
                ALogger.i("MultiLinkDynamicWidget-AdvanceLoad", StringBuilderCache.release(sb));
                if (C668340Q3h.LIZ && !C307580Bur.LIZ.getValue().booleanValue()) {
                    IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
                    if (iInteractService != null && (preloadDynamicWidget = iInteractService.getPreloadDynamicWidget()) != null) {
                        this.LJFF = preloadDynamicWidget;
                        ALogger.i("MultiLinkDynamicWidget-AdvanceLoad", "PlayModeService loadDynamicWidget 已经预加载了 DynamicWidget");
                        return;
                    }
                    MultiSceneEnterRoomStatisticsUtils multiSceneEnterRoomStatisticsUtilsLIZIZ = C0Q38.LIZIZ();
                    if (multiSceneEnterRoomStatisticsUtilsLIZIZ != null) {
                        jLJFF = multiSceneEnterRoomStatisticsUtilsLIZIZ.LJFF();
                    } else {
                        jLJFF = 0;
                    }
                    C0Q38.LIZ = jLJFF;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("talk room widget start: ");
                    sb2.append(System.currentTimeMillis() - C0Q38.LIZ);
                    ALogger.e("MultiLinkDynamicWidget-Time", StringBuilderCache.release(sb2));
                    sceneWidget.enableSubWidgetManager();
                    if (C307600But.LIZ.getValue().booleanValue()) {
                        multiLinkDynamicWidget = new C667960Q1v(rootView, null);
                    } else {
                        multiLinkDynamicWidget = new MultiLinkDynamicWidget(rootView);
                    }
                    this.LJFF = multiLinkDynamicWidget;
                    WidgetManager widgetManager2 = sceneWidget.subWidgetManager;
                    if (widgetManager2 != null) {
                        widgetManager2.load(multiLinkDynamicWidget);
                    }
                }
            }

            /* JADX WARN: Type inference failed for: r1v0, types: [T, java.util.ArrayList] */
            /* JADX WARN: Type inference failed for: r4v2, types: [T, java.util.ArrayList] */
            /* JADX WARN: Type inference failed for: r4v3, types: [T, java.util.ArrayList] */
            /* JADX WARN: Type inference failed for: r4v4, types: [T, java.util.ArrayList] */
            /* JADX WARN: Type inference failed for: r4v5, types: [T, java.util.ArrayList] */
            /* JADX WARN: Type inference failed for: r4v6, types: [T, java.util.ArrayList] */
            /* JADX WARN: Type inference failed for: r4v7, types: [T, java.util.ArrayList] */
            /* JADX WARN: Type inference failed for: r4v8, types: [T, java.util.ArrayList] */
            @Override // X.C0C5O
            public final void LJIIIZ(Widget sceneWidget, SceneType sceneType, final InterfaceC307540Bun interfaceC307540Bun, boolean z) {
                C307970BvU c307970BvULJLZ;
                List<Widget> list;
                Intrinsics.checkNotNullParameter(sceneWidget, "sceneWidget");
                Intrinsics.checkNotNullParameter(sceneType, "sceneType");
                if (!z) {
                    LJII(sceneWidget, sceneType);
                }
                if (interfaceC307540Bun != null) {
                    Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    ?? arrayList = new ArrayList();
                    arrayList.add(new InterfaceC307560Bup() { // from class: X.0Boh
                        @Override // X.InterfaceC307560Bup
                        public final InterfaceC307570Buq LIZJ(SceneType sceneType2) {
                            Intrinsics.checkNotNullParameter(sceneType2, "sceneType");
                            return null;
                        }

                        @Override // X.InterfaceC307560Bup
                        public final Widget LIZ(SceneType sceneType2) {
                            Intrinsics.checkNotNullParameter(sceneType2, "sceneType");
                            C0AT0.LIZ("StarWishPlugin", "createWidget");
                            return new C300020Bif();
                        }

                        @Override // X.InterfaceC307560Bup
                        public final boolean LIZIZ(SceneType sceneType2) {
                            Intrinsics.checkNotNullParameter(sceneType2, "sceneType");
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("isEnable sceneType ：");
                            sb.append(sceneType2);
                            C0AT0.LIZ("StarWishPlugin", StringBuilderCache.release(sb));
                            return true;
                        }
                    });
                    arrayList.add(new AbstractC303770Boi() { // from class: X.0Bot
                        @Override // X.InterfaceC307560Bup
                        public final Widget LIZ(SceneType sceneType2) {
                            Intrinsics.checkNotNullParameter(sceneType2, "sceneType");
                            return new GuestBattleWidget(sceneType2);
                        }

                        @Override // X.InterfaceC307560Bup
                        public final InterfaceC307570Buq LIZJ(SceneType sceneType2) {
                            Intrinsics.checkNotNullParameter(sceneType2, "sceneType");
                            return new InterfaceC307570Buq() { // from class: X.0Bou
                                @Override // X.InterfaceC307570Buq
                                public final void LIZ() {
                                }

                                @Override // X.InterfaceC307570Buq
                                public final void LIZIZ(HashMap<String, String> stateMapping) {
                                    Intrinsics.checkNotNullParameter(stateMapping, "stateMapping");
                                    stateMapping.put("is_guestbattle_showing", "guest_battle_is_showing");
                                }
                            };
                        }

                        @Override // X.InterfaceC307560Bup
                        public final boolean LIZIZ(SceneType sceneType2) {
                            Intrinsics.checkNotNullParameter(sceneType2, "sceneType");
                            int i = C303860Bor.LIZ[sceneType2.ordinal()];
                            if (i != 1) {
                                if (i == 2) {
                                    return true;
                                }
                                return false;
                            }
                            return ((Boolean) C0Q6W.h0.getValue(null, C0Q6W.LIZ[291])).booleanValue();
                        }
                    });
                    arrayList.add(new AbstractC303770Boi() { // from class: X.0Bop
                        @Override // X.InterfaceC307560Bup
                        public final Widget LIZ(SceneType sceneType2) {
                            Intrinsics.checkNotNullParameter(sceneType2, "sceneType");
                            return new C308520BwN();
                        }

                        @Override // X.InterfaceC307560Bup
                        public final InterfaceC307570Buq LIZJ(SceneType sceneType2) {
                            Intrinsics.checkNotNullParameter(sceneType2, "sceneType");
                            return new InterfaceC307570Buq() { // from class: X.0Boq
                                @Override // X.InterfaceC307570Buq
                                public final void LIZ() {
                                }

                                @Override // X.InterfaceC307570Buq
                                public final void LIZIZ(HashMap<String, String> stateMapping) {
                                    Intrinsics.checkNotNullParameter(stateMapping, "stateMapping");
                                }
                            };
                        }

                        @Override // X.InterfaceC307560Bup
                        public final boolean LIZIZ(SceneType sceneType2) {
                            Intrinsics.checkNotNullParameter(sceneType2, "sceneType");
                            int i = C303830Boo.LIZ[sceneType2.ordinal()];
                            if (i == 1 || i == 2) {
                                return true;
                            }
                            return false;
                        }
                    });
                    arrayList.add(new AbstractC303770Boi() { // from class: X.0Bok
                        @Override // X.InterfaceC307560Bup
                        public final Widget LIZ(SceneType sceneType2) {
                            Intrinsics.checkNotNullParameter(sceneType2, "sceneType");
                            return new DynamicTeamFightWidget(sceneType2);
                        }

                        @Override // X.InterfaceC307560Bup
                        public final InterfaceC307570Buq LIZJ(SceneType sceneType2) {
                            Intrinsics.checkNotNullParameter(sceneType2, "sceneType");
                            return new InterfaceC307570Buq() { // from class: X.0Bol
                                @Override // X.InterfaceC307570Buq
                                public final void LIZ() {
                                }

                                @Override // X.InterfaceC307570Buq
                                public final void LIZIZ(HashMap<String, String> stateMapping) {
                                    Intrinsics.checkNotNullParameter(stateMapping, "stateMapping");
                                }
                            };
                        }

                        @Override // X.InterfaceC307560Bup
                        public final boolean LIZIZ(SceneType sceneType2) {
                            Intrinsics.checkNotNullParameter(sceneType2, "sceneType");
                            int i = C303780Boj.LIZ[sceneType2.ordinal()];
                            if (i == 1 || i == 2) {
                                return true;
                            }
                            return false;
                        }
                    });
                    arrayList.add(new AbstractC303770Boi() { // from class: X.0Bon
                        @Override // X.InterfaceC307560Bup
                        public final Widget LIZ(SceneType sceneType2) {
                            Intrinsics.checkNotNullParameter(sceneType2, "sceneType");
                            return new LinkMicGameWidget();
                        }

                        @Override // X.InterfaceC307560Bup
                        public final InterfaceC307570Buq LIZJ(SceneType sceneType2) {
                            Intrinsics.checkNotNullParameter(sceneType2, "sceneType");
                            return new InterfaceC307570Buq() { // from class: X.0Bov
                                @Override // X.InterfaceC307570Buq
                                public final void LIZ() {
                                }

                                @Override // X.InterfaceC307570Buq
                                public final void LIZIZ(HashMap<String, String> stateMapping) {
                                    Intrinsics.checkNotNullParameter(stateMapping, "stateMapping");
                                    stateMapping.put("is_danmu_game_on", "danmu_game_is_on");
                                    stateMapping.put("linkmic_game_state", "linkmic_game_state");
                                    stateMapping.put("is_xplay_mixing", "is_xplay_mixing");
                                    stateMapping.put("is_mic_seat_fold", "is_mic_seat_fold");
                                }
                            };
                        }

                        @Override // X.InterfaceC307560Bup
                        public final boolean LIZIZ(SceneType sceneType2) {
                            Intrinsics.checkNotNullParameter(sceneType2, "sceneType");
                            int i = C303810Bom.LIZ[sceneType2.ordinal()];
                            if (i == 1 || i == 2) {
                                return true;
                            }
                            return false;
                        }
                    });
                    arrayList.add(new AbstractC303770Boi() { // from class: X.0Bof
                        @Override // X.InterfaceC307560Bup
                        public final Widget LIZ(SceneType sceneType2) {
                            Intrinsics.checkNotNullParameter(sceneType2, "sceneType");
                            return new GuestLinkWidget();
                        }

                        @Override // X.InterfaceC307560Bup
                        public final InterfaceC307570Buq LIZJ(SceneType sceneType2) {
                            Intrinsics.checkNotNullParameter(sceneType2, "sceneType");
                            return new InterfaceC307570Buq() { // from class: X.0Bog
                                @Override // X.InterfaceC307570Buq
                                public final void LIZ() {
                                }

                                @Override // X.InterfaceC307570Buq
                                public final void LIZIZ(HashMap<String, String> stateMapping) {
                                    Intrinsics.checkNotNullParameter(stateMapping, "stateMapping");
                                }
                            };
                        }

                        @Override // X.InterfaceC307560Bup
                        public final boolean LIZIZ(SceneType sceneType2) {
                            Intrinsics.checkNotNullParameter(sceneType2, "sceneType");
                            int i = C303730Boe.LIZ[sceneType2.ordinal()];
                            if (i == 1 || i == 2) {
                                return true;
                            }
                            return false;
                        }
                    });
                    if (C307670Bv0.LIZ.getValue().booleanValue()) {
                        arrayList.add(new AbstractC303770Boi() { // from class: X.0Box
                            @Override // X.InterfaceC307560Bup
                            public final boolean LIZIZ(SceneType sceneType2) {
                                Intrinsics.checkNotNullParameter(sceneType2, "sceneType");
                                return true;
                            }

                            @Override // X.InterfaceC307560Bup
                            public final Widget LIZ(SceneType sceneType2) {
                                Intrinsics.checkNotNullParameter(sceneType2, "sceneType");
                                return new InteractiveSongWidget();
                            }

                            @Override // X.InterfaceC307560Bup
                            public final InterfaceC307570Buq LIZJ(SceneType sceneType2) {
                                Intrinsics.checkNotNullParameter(sceneType2, "sceneType");
                                return new InterfaceC307570Buq() { // from class: X.0Bow
                                    @Override // X.InterfaceC307570Buq
                                    public final void LIZ() {
                                    }

                                    @Override // X.InterfaceC307570Buq
                                    public final void LIZIZ(HashMap<String, String> stateMapping) {
                                        Intrinsics.checkNotNullParameter(stateMapping, "stateMapping");
                                    }
                                };
                            }
                        });
                    }
                    objectRef.element = arrayList;
                    WidgetManager widgetManager2 = sceneWidget.subWidgetManager;
                    if (widgetManager2 != null && (list = widgetManager2.widgets) != null) {
                        for (Object obj : list) {
                            if (obj instanceof C300020Bif) {
                                Iterable iterable = (Iterable) objectRef.element;
                                ?? arrayList2 = new ArrayList();
                                for (Object obj2 : iterable) {
                                    if (!(obj2 instanceof C303760Boh)) {
                                        arrayList2.add(obj2);
                                    }
                                }
                                objectRef.element = arrayList2;
                            } else if (obj instanceof GuestBattleWidget) {
                                Iterable iterable2 = (Iterable) objectRef.element;
                                ?? arrayList3 = new ArrayList();
                                for (Object obj3 : iterable2) {
                                    if (!(obj3 instanceof C303880Bot)) {
                                        arrayList3.add(obj3);
                                    }
                                }
                                objectRef.element = arrayList3;
                            } else if (obj instanceof C308520BwN) {
                                Iterable iterable3 = (Iterable) objectRef.element;
                                ?? arrayList4 = new ArrayList();
                                for (Object obj4 : iterable3) {
                                    if (!(obj4 instanceof C303840Bop)) {
                                        arrayList4.add(obj4);
                                    }
                                }
                                objectRef.element = arrayList4;
                            } else if (obj instanceof DynamicTeamFightWidget) {
                                Iterable iterable4 = (Iterable) objectRef.element;
                                ?? arrayList5 = new ArrayList();
                                for (Object obj5 : iterable4) {
                                    if (!(obj5 instanceof C303790Bok)) {
                                        arrayList5.add(obj5);
                                    }
                                }
                                objectRef.element = arrayList5;
                            } else if (obj instanceof LinkMicGameWidget) {
                                Iterable iterable5 = (Iterable) objectRef.element;
                                ?? arrayList6 = new ArrayList();
                                for (Object obj6 : iterable5) {
                                    if (!(obj6 instanceof C303820Bon)) {
                                        arrayList6.add(obj6);
                                    }
                                }
                                objectRef.element = arrayList6;
                            } else if (obj instanceof GuestLinkWidget) {
                                Iterable iterable6 = (Iterable) objectRef.element;
                                ?? arrayList7 = new ArrayList();
                                for (Object obj7 : iterable6) {
                                    if (!(obj7 instanceof C303740Bof)) {
                                        arrayList7.add(obj7);
                                    }
                                }
                                objectRef.element = arrayList7;
                            } else if (obj instanceof InteractiveSongWidget) {
                                Iterable iterable7 = (Iterable) objectRef.element;
                                ?? arrayList8 = new ArrayList();
                                for (Object obj8 : iterable7) {
                                    if (!(obj8 instanceof C303920Box)) {
                                        arrayList8.add(obj8);
                                    }
                                }
                                objectRef.element = arrayList8;
                            }
                        }
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("loadPlayModePlugins, loadPlayModePlugins: ");
                    sb.append(z);
                    sb.append(", plugins: ");
                    sb.append(objectRef.element);
                    sb.append("， plugins#size: ");
                    sb.append(((List) objectRef.element).size());
                    ALogger.d("PlayModeService", StringBuilderCache.release(sb));
                    for (InterfaceC307560Bup interfaceC307560Bup : (Iterable) objectRef.element) {
                        if (interfaceC307560Bup.LIZIZ(sceneType)) {
                            Widget widgetLIZ = interfaceC307560Bup.LIZ(sceneType);
                            Intrinsics.checkNotNull(widgetLIZ, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.chatroom.chatroom.playmode.AbsPlayModeWidget");
                            AbstractC307930BvQ abstractC307930BvQ = (AbstractC307930BvQ) widgetLIZ;
                            InterfaceC307540Bun store = abstractC307930BvQ.getStore();
                            if (store != null) {
                                Intrinsics.checkNotNull(interfaceC307540Bun, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.decouplekit.InteractStore");
                                AbstractC307990BvW abstractC307990BvW = (AbstractC307990BvW) interfaceC307540Bun;
                                String name = abstractC307930BvQ.getClass().getName();
                                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                                if (abstractC307990BvW.LJI == null) {
                                    abstractC307990BvW.LJI = new HashMap();
                                }
                                store.LJLLLLLL(abstractC307990BvW);
                                Map<String, InterfaceC307540Bun> map = abstractC307990BvW.LJI;
                                Intrinsics.checkNotNull(map);
                                ((HashMap) map).put(name, store);
                                InterfaceC307570Buq interfaceC307570BuqLIZJ = interfaceC307560Bup.LIZJ(sceneType);
                                if (interfaceC307570BuqLIZJ != null) {
                                    interfaceC307570BuqLIZJ.LIZ();
                                    HashMap<String, String> map2 = new HashMap<>();
                                    interfaceC307570BuqLIZJ.LIZIZ(map2);
                                    for (String str : map2.keySet()) {
                                        Intrinsics.checkNotNullExpressionValue(str, "next(...)");
                                        final String str2 = str;
                                        final String str3 = map2.get(str2);
                                        if (str3 != null && str3.length() > 0 && (c307970BvULJLZ = store.LJLZ()) != null) {
                                            c307970BvULJLZ.LIZIZ(str3, new Observer() { // from class: X.0Bum
                                                @Override // androidx.lifecycle.Observer
                                                public final void onChanged(Object obj9) {
                                                    Object data;
                                                    KVData kVData = (KVData) obj9;
                                                    StringBuilder sb2 = StringBuilderCache.get();
                                                    sb2.append("childStore state changed sync to parent childKey=");
                                                    sb2.append(str3);
                                                    sb2.append(", parentkey=");
                                                    sb2.append(str2);
                                                    ALogger.i("PlayModeService", StringBuilderCache.release(sb2));
                                                    AbstractC307990BvW abstractC307990BvW2 = (AbstractC307990BvW) interfaceC307540Bun;
                                                    String str4 = str2;
                                                    if (kVData != null) {
                                                        data = kVData.getData();
                                                    } else {
                                                        data = null;
                                                    }
                                                    abstractC307990BvW2.LJZ(data, str4);
                                                }
                                            });
                                        }
                                    }
                                }
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("loadPlayModePlugin, playModePlugin = ");
                                sb2.append(interfaceC307560Bup);
                                sb2.append(", playModeWidget = ");
                                sb2.append(abstractC307930BvQ.getClass().getSimpleName());
                                ALogger.d("PlayModeService", StringBuilderCache.release(sb2));
                                sceneWidget.subWidgetManager.load(abstractC307930BvQ);
                            } else {
                                return;
                            }
                        }
                    }
                }
            }
        });
    }

    public final C0C73 vh() {
        if (getRoomContext() != null && C309360Bxj.LJFF().LJIILLIIL() != null) {
            return C309360Bxj.LJFF().LJIILLIIL().getValue();
        }
        return null;
    }

    public final boolean xh() {
        C0C62 c0c62LJFF = C309360Bxj.LJFF();
        if (c0c62LJFF.LJJ() == null || c0c62LJFF.LJJ().getValue() == null || c0c62LJFF.LJJ().getValue().LJJIII().LIZIZ != 29) {
            return false;
        }
        return true;
    }

    public final void zh() {
        SceneType sceneType;
        C306480Bt5.h.getClass();
        C0C5O c0c5oLJ = C306470Bt4.LJ();
        if (c0c5oLJ != null && this.p != null) {
            C0Q4F.LJ("LinkMultiControlWidget", "loadDynamicWidget");
            if (this.j.isLiveTypeAudio()) {
                sceneType = SceneType.SCENE_AUDIO_TALKROOM;
            } else {
                sceneType = SceneType.SCENE_VIDEO_TALKROOM;
            }
            c0c5oLJ.LIZIZ(this, sceneType, this.p);
        }
    }

    public final void Ah() {
        C1673506aA.LJFF().LJ(ToolbarButton.PK.extended());
        C1673506aA.LJFF().LJ(ToolbarButton.TEAM_FIGHT.extended());
        if (C309360Bxj.LIZLLL()) {
            ALogger.i("CrossLink.loadMultiSceneGamePlayToolbar", "mRoomBattleBehavior load");
            C078V c078vLJFF = C1673506aA.LJFF();
            ToolbarButton toolbarButton = ToolbarButton.INTERACTION_ROOM_BATTLE;
            c078vLJFF.LIZIZ(toolbarButton.extended(), this.y);
            C1673506aA.LJFF().LIZ(toolbarButton.extended());
            return;
        }
        ALogger.i("CrossLink.loadMultiSceneGamePlayToolbar", "mMultiSceneGamePlayBehavior load");
        C078V c078vLJFF2 = C1673506aA.LJFF();
        ToolbarButton toolbarButton2 = ToolbarButton.MULTI_SCENE_GAME_PLAY;
        c078vLJFF2.LIZIZ(toolbarButton2.extended(), this.x);
        C1673506aA.LJFF().LIZ(toolbarButton2.extended());
        this.x.qd(new C078Z(0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Jh() {
        if (this.l || !VideoRoomPreApplyLinkUtils.INSTANCE.labGroupOne(this.j)) {
            return;
        }
        if (((Integer) C0C7H.LJIIJ().LIZIZ).intValue() == 2) {
            this.dataCenter.lambda$put$1("data_audience_pre_linkmic_waiting", Boolean.FALSE);
            return;
        }
        if (!((Boolean) this.dataCenter.get("data_audience_pre_linkmic_waiting", (String) Boolean.FALSE)).booleanValue()) {
            return;
        }
        C0C7H.LJIIJ().LJIILL(1);
        ToolbarVideoInteractBehavior toolbarVideoInteractBehavior = this.u;
        if (toolbarVideoInteractBehavior == null) {
            return;
        }
        toolbarVideoInteractBehavior.LJIIJJI();
    }

    public final boolean Kg() {
        int currentScene;
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null) {
            currentScene = iInteractService.getCurrentScene();
        } else {
            currentScene = 0;
        }
        if (C270180Abd.LIZ(this.n, 2) || currentScene == 4) {
            return false;
        }
        VideoRoomPreApplyLinkUtils videoRoomPreApplyLinkUtils = VideoRoomPreApplyLinkUtils.INSTANCE;
        if (!videoRoomPreApplyLinkUtils.labGroupOne(this.j) || iInteractService == null) {
            return false;
        }
        LiveMode liveMode = this.k;
        if ((liveMode != LiveMode.VIDEO && liveMode != LiveMode.THIRD_PARTY) || oh() || !videoRoomPreApplyLinkUtils.videoRoomCanPreApplyEntrance(this.dataCenter, this.j, this.l)) {
            return false;
        }
        return true;
    }

    @Override // X.C0C5B
    public final void Ys() {
        C0C58.LJIIL().LJIILIIL(Boolean.FALSE);
        if (C270180Abd.LIZ(this.n, 2)) {
            x(2);
        }
        if (C270180Abd.LIZ(this.n, 8)) {
            x(8);
            C1673506aA.LJFF().LIZIZ(ToolbarButton.INTERACTION_SCENE.extended(), this.v);
        }
        if (C270180Abd.LIZ(this.n, 32)) {
            x(32);
        }
        if (!this.l && !C0Q6W.LJJIIJZLJL()) {
            C1673506aA.LJFF().LJ(ToolbarButton.INTERACTION.extended());
        }
    }

    @Override // X.C0C5B
    public final void BN() {
        if (this.n == 2) {
            ToolbarVideoInteractBehavior toolbarVideoInteractBehavior = this.u;
            toolbarVideoInteractBehavior.getClass();
            if (C0C7H.LJIIJ().LJIIJJI()) {
                String str = (String) C0Q6W.s3.getValue(null, C0Q6W.LIZ[457]);
                if (!StringUtils.isEmpty(str)) {
                    LottieAnimationView lottieAnimationView = toolbarVideoInteractBehavior.k;
                    if (lottieAnimationView != null) {
                        lottieAnimationView.setVisibility(8);
                    }
                    HSImageView hSImageView = toolbarVideoInteractBehavior.l;
                    if (hSImageView != null) {
                        hSImageView.setVisibility(0);
                    }
                    PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(str);
                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(toolbarVideoInteractBehavior.LIZLLL());
                    AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
                    HSImageView hSImageView2 = toolbarVideoInteractBehavior.l;
                    if (hSImageView2 != null) {
                        hSImageView2.setController(abstractDraweeControllerBuild);
                    }
                    ImageView imageView = toolbarVideoInteractBehavior.f5836m;
                    if (imageView != null) {
                        imageView.setBackgroundResource(R.drawable.__res_0x7f086565);
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("function_type", "audience");
                    linkedHashMap.put("live_type", "video_live");
                    MiddlewareLiveLogger.inst().sendLog("livesdk_audience_call_up_show", linkedHashMap, C274780Aj3.class);
                }
            }
        }
    }

    public final void Bh() {
        if (C309430Bxq.LJJIIZI()) {
            Oh();
            C078V c078vLJFF = C1673506aA.LJFF();
            ToolbarButton toolbarButton = ToolbarButton.PK;
            c078vLJFF.LIZ(toolbarButton.extended());
            C1673506aA.LJFF().LJI(toolbarButton.extended());
            C1673506aA.LJFF().LJ(ToolbarButton.TEAM_FIGHT.extended());
            C1673506aA.LJFF().LJ(ToolbarButton.MULTI_SCENE_GAME_PLAY.extended());
            return;
        }
        if ((((IInteractService) ServiceManager.getService(IInteractService.class)).dynamicFromAudience() || C302690Bmy.LJII(this.dataCenter)) && !C302690Bmy.LIZLLL(this.dataCenter)) {
            Oh();
            Hh(Boolean.valueOf(C07P4.LJFF(this.dataCenter)).booleanValue());
            return;
        }
        if (C302690Bmy.LJFF(this.dataCenter)) {
            Ah();
            return;
        }
        if (!Qh()) {
            return;
        }
        C078V c078vLJFF2 = C1673506aA.LJFF();
        ToolbarButton toolbarButton2 = ToolbarButton.TEAM_FIGHT;
        c078vLJFF2.LIZIZ(toolbarButton2.extended(), this.w);
        C1673506aA.LJFF().LIZ(toolbarButton2.extended());
        C1673506aA.LJFF().LJ(ToolbarButton.PK.extended());
        this.f.uc(this.w);
    }

    @Override // X.C0C3E
    public final void qh() {
        int iIntValue;
        if (!this.isViewValid) {
            return;
        }
        if (C309360Bxj.LIZJ()) {
            Context context = this.context;
            Intrinsics.checkNotNullParameter(context, "context");
            int iLJ = C309430Bxq.LJ();
            Integer numLJI = C309430Bxq.LJI();
            int i = 0;
            if (numLJI != null) {
                iIntValue = numLJI.intValue();
            } else {
                iIntValue = 0;
            }
            if (LiveInfraPluginProperties.LIZJ.LIZ().booleanValue() && C309360Bxj.LIZJ()) {
                i = 1;
            }
            C300210Biy c300210Biy = C300210Biy.LIZ;
            C07Y1 c07y1 = new C07Y1(c300210Biy.getValue().LIZIZ());
            c07y1.LIZIZ("url", c300210Biy.getValue().LIZJ());
            C07Y1 c07y1LIZLLL = c07y1.LIZLLL("url");
            c07y1LIZLLL.LIZIZ("show_radio_linkmic_yellow_dot", String.valueOf(i));
            c07y1LIZLLL.LIZIZ(Scene.SCENE_SERVICE, String.valueOf(iLJ));
            c07y1LIZLLL.LIZIZ("ui_layout", String.valueOf(iIntValue));
            ((IBaseLiveActionHandler) ServiceManager.LJIIJ(IBaseLiveActionHandler.class)).handle(context, c07y1.LIZJ());
            return;
        }
        VoiceInteractSceneDialog voiceInteractSceneDialog = this.s;
        if (voiceInteractSceneDialog != null && voiceInteractSceneDialog.isShowing()) {
            return;
        }
        VoiceInteractSceneDialog voiceInteractSceneDialog2 = new VoiceInteractSceneDialog(this.n, this.context, getRoomContext(), this.dataCenter, this.I);
        this.s = voiceInteractSceneDialog2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(voiceInteractSceneDialog2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0C8F, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        long jLJFF;
        ILivePlatformPlayerProxy iLivePlatformPlayerProxyCurRoomPlayer;
        ILivePlayerClient iLivePlayerClientPlayer;
        IRoomEventHub eventHub;
        MutableLiveData<SwitchResolutionResult> switchResolutionResult;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LinkMultiControlWidget#onCreate#");
        sb.append(hashCode());
        C0Q4F.LJ(StringBuilderCache.release(sb), "");
        super.onCreate();
        C1633706Lc.LIZJ(this);
        MultiLinkSeiIndicator multiLinkSeiIndicator = this.f1434J;
        multiLinkSeiIndicator.getClass();
        if (multiLinkSeiIndicator.LIZ.isEnableLog() && (iLivePlatformPlayerProxyCurRoomPlayer = C662830PsU.a.curRoomPlayer()) != null && (iLivePlayerClientPlayer = iLivePlatformPlayerProxyCurRoomPlayer.player()) != null && (eventHub = iLivePlayerClientPlayer.getEventHub()) != null && (switchResolutionResult = eventHub.getSwitchResolutionResult()) != null) {
            switchResolutionResult.observe(this, new C0C5P(new ALambdaS890S0100000_6(multiLinkSeiIndicator, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR)));
        }
        C670840QCx c670840QCx = C668690Q4q.LIZ;
        if (C0C3B.LIZ.getValue().LJII()) {
            Intrinsics.checkNotNull(Schedulers.io().scheduleDirect(new Runnable() { // from class: X.0C5V
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C670840QCx c670840QCx2 = C668690Q4q.LIZ;
                    if (c670840QCx2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("newLayoutConfigManager");
                        c670840QCx2 = null;
                    }
                    c670840QCx2.LIZIZ();
                }
            }));
        } else {
            C670840QCx c670840QCx2 = C668690Q4q.LIZ;
            if (c670840QCx2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("newLayoutConfigManager");
                c670840QCx2 = null;
            }
            c670840QCx2.LIZIZ();
        }
        MultiSceneEnterRoomStatisticsUtils multiSceneEnterRoomStatisticsUtilsLIZIZ = C0Q38.LIZIZ();
        if (multiSceneEnterRoomStatisticsUtilsLIZIZ != null) {
            jLJFF = multiSceneEnterRoomStatisticsUtilsLIZIZ.LJFF();
        } else {
            jLJFF = 0;
        }
        C0Q38.LIZ = jLJFF;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("multi control widget start: ");
        sb2.append(System.currentTimeMillis() - C0Q38.LIZ);
        ALogger.i("MultiLinkDynamicWidget-Time", StringBuilderCache.release(sb2));
        if (!C0Q4F.LIZIZ()) {
            Fh();
        }
        if (C063P.LIZIZ(getComponentContext())) {
            C063P.LIZJ(getComponentContext(), InterfaceC1562005xH.class, this);
            if (this.P) {
                LJLJJI((IRoom) this.dataCenter.get("data_room", (String) null));
                ILivePlayerClient currentClient = LivePlatformPlayerManager.getCurrentClient();
                if (currentClient != null) {
                    String value = currentClient.getEventHub().getLastKeyFrameSei().getValue();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("call handleLastKeyFrameSei with lastKeyFrameSei = ");
                    sb3.append(value);
                    C0Q4F.LJ("SEI", StringBuilderCache.release(sb3));
                    if (value != null) {
                        onSei(value);
                    }
                }
                InterfaceC1554905w8 interfaceC1554905w8LIZ = C063P.LIZ(getComponentContext());
                if (interfaceC1554905w8LIZ != null) {
                    if (((LoadState) interfaceC1554905w8LIZ.getLoadState().c).getValue() >= LoadState.P1_BEGIN.getValue()) {
                        MainThreadPostUtils.LIZIZ(new ARunnableS342S0100000_3(this, 2));
                    } else {
                        this.N = IComponentAbilityKt.LIZJ(interfaceC1554905w8LIZ.getLoadState(), new AObjectS486S0100000_3(this, 1));
                    }
                }
            }
        }
    }

    @Override // X.C0C8F, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        WidgetManager widgetManager;
        List<Widget> list;
        CountingMemoryCache<CacheKey, CloseableImage> countingMemoryCache;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LinkMultiControlWidget#onDestroy#");
        sb.append(hashCode());
        C0Q4F.LJ(StringBuilderCache.release(sb), "");
        C1633706Lc.LIZLLL(this);
        C063P.LIZLLL(getComponentContext(), InterfaceC1562005xH.class);
        this.P = false;
        if (C0Q6W.LJLJJI().LJIIL()) {
            this.a.detach();
        }
        C306480Bt5.h.getClass();
        if (C306470Bt4.LJ() != null) {
            C306470Bt4.LJ().LJIILL(this);
        }
        SmoothLeaveRoomManager.LIZ(this.dataCenter);
        if (this.l) {
            HashMap map = new HashMap();
            if (C270180Abd.LIZ(this.n, 2)) {
                map.put("anchor_action_type", "open");
            } else {
                map.put("anchor_action_type", "close");
            }
            MiddlewareLiveLogger.inst().sendLog("livesdk_guest_connection_button_anchor", map, IRoom.class);
        }
        kh();
        this.dataCenter.removeObserver(this);
        if (((IMultiLinkServiceExternal) ServiceManager.getService(IMultiLinkServiceExternal.class)).getPkServiceExternal() != null) {
            ((IMultiLinkServiceExternal) ServiceManager.getService(IMultiLinkServiceExternal.class)).getPkServiceExternal().LJIIIIZZ(this.M);
        }
        if (!this.l && this.k == LiveMode.AUDIO && !C0Q6W.LJJIIJZLJL()) {
            C1673506aA.LIZ().LJFF(this.f1437t, ToolbarButton.INTERACTION_AUDIENCE);
        }
        this.f1436m = null;
        C0C57 c0c57 = this.i;
        if (c0c57 != null) {
            c0c57.detachView();
        }
        Disposable disposable = this.z;
        if (disposable != null && !disposable.isDisposed()) {
            this.z.dispose();
        }
        Disposable disposable2 = this.A;
        if (disposable2 != null && !disposable2.isDisposed()) {
            this.A.dispose();
        }
        this.q = null;
        CompositeDisposable compositeDisposable = this.B;
        if (compositeDisposable != null && !compositeDisposable.isDisposed()) {
            this.B.dispose();
            this.B = null;
        }
        Disposable disposable3 = this.N;
        if (disposable3 != null && !disposable3.isDisposed()) {
            this.N.dispose();
            this.N = null;
        }
        this.I.dispose();
        VoiceInteractSceneDialog voiceInteractSceneDialog = this.s;
        if (voiceInteractSceneDialog != null && voiceInteractSceneDialog.isShowing()) {
            return;
        }
        PluginProperty<Long> pluginProperty = LiveInfraPluginProperties.VIDEO_FRIEND_OPEN_PAIR_TIME;
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, 0L);
        this.w.d.dispose();
        if (vh() != null) {
            vh().LIZIZ();
        }
        BusinessTaskChain.clear();
        C0C5O c0c5oLJ = C306470Bt4.LJ();
        if (c0c5oLJ != null) {
            c0c5oLJ.clear();
        }
        if (!this.l) {
            MultiLinkSeiIndicator multiLinkSeiIndicator = this.f1434J;
            int i = this.n;
            if (multiLinkSeiIndicator.LIZ.isEnableLog()) {
                if (multiLinkSeiIndicator.LJI > 0) {
                    multiLinkSeiIndicator.LIZIZ(i, MultiLinkSeiIndicator.Source.LEAVE_ROOM);
                }
                Disposable disposable4 = multiLinkSeiIndicator.LIZIZ;
                if (disposable4 != null) {
                    disposable4.dispose();
                }
                multiLinkSeiIndicator.LIZJ = -1;
                multiLinkSeiIndicator.LIZLLL = -1;
                multiLinkSeiIndicator.LJ = 0;
                multiLinkSeiIndicator.LJFF = 0;
            }
        }
        TalkRoomLogUtils talkRoomLogUtils = TalkRoomLogUtils.LIZ;
        ((LinkedHashMap) TalkRoomLogUtils.LJI).clear();
        if (new SSettingKey<Boolean>() { // from class: X.0C5c
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue() && (countingMemoryCache = C1889550zA6.LIZ) != null) {
            countingMemoryCache.removeAll(new InterfaceC1885200z35() { // from class: X.0C5d
                @Override // X.InterfaceC1885200z35
                public final boolean apply(Object obj) {
                    CountingMemoryCache<CacheKey, CloseableImage> countingMemoryCache2 = C1889550zA6.LIZ;
                    return true;
                }
            });
            if (new SSettingKey<Boolean>() { // from class: X.0C5a
                {
                    Boolean bool = Boolean.TRUE;
                }
            }.getValue().booleanValue()) {
                C1889550zA6.LIZ = null;
            }
        }
        if (C04LW.LIZ.getValue().booleanValue() && (widgetManager = this.subWidgetManager) != null && (list = widgetManager.widgets) != null && !list.isEmpty()) {
            Iterator<Widget> it = this.subWidgetManager.widgets.iterator();
            while (it.hasNext()) {
                this.subWidgetManager.unload(it.next());
            }
        }
        super.onDestroy();
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x03ec  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Fh() {
        /*
            Method dump skipped, instructions count: 1448
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0C5J.Fh():void");
    }

    @Override // X.C0C3E
    public final boolean LJLJJLL(int i) {
        return C270180Abd.LIZ(this.n, i);
    }

    @Override // X.C0C3E
    public final void Vg(C293010BTs c293010BTs) {
        this.f1436m.LLILLIZIL(c293010BTs);
    }

    @Override // X.C0C3E
    public final void ch(Disposable disposable) {
        CompositeDisposable compositeDisposable = this.B;
        if (compositeDisposable != null) {
            compositeDisposable.add(disposable);
        }
    }

    @Override // X.C0C3E
    public final void eh(String str) {
        this.i.LJLJI(str);
    }

    @Override // X.C0C5B
    public final void Ns0(int i) {
        C0C5L c0c5l = this.H;
        if (c0c5l != null) {
            this.H = new C0C5L(c0c5l.LIZ, i, c0c5l.LIZJ);
        }
    }

    @Override // X.C0C5B
    public final void zK0(C294900BaP c294900BaP) {
        this.q.Zk1().setValue(c294900BaP);
    }

    public final <T> void Ih(Class<T> cls) {
        this.B.add(RxBus.LIZJ().LIZIZ(cls).subscribe(new AConsumerS94S0100000_6(this, 255)));
    }

    @Override // X.C0C5B
    public final void Q50(ILinkmicInfoWithRtcInfoData iLinkmicInfoWithRtcInfoData) {
        C0C5Q c0c5q = this.f;
        if (c0c5q != null) {
            c0c5q.jg();
        }
        C0C5W c0c5w = this.d;
        if (c0c5w != null) {
            c0c5w.continueAnchorLinkMic(iLinkmicInfoWithRtcInfoData.getScene(), iLinkmicInfoWithRtcInfoData);
        }
    }

    @Override // X.C0C3E
    public final void Sg(int i) {
        C297480BeZ c297480BeZ = this.w;
        if (c297480BeZ != null) {
            if (i == 5) {
                c297480BeZ.setAlpha(1.0f);
            } else {
                if (i != 9) {
                    return;
                }
                c297480BeZ.setAlpha(0.34f);
            }
        }
    }

    @Override // X.C0C5B
    public final void UH(C294900BaP c294900BaP) {
        C0BV6 c0bv6 = this.q;
        ((InterfaceC1162304Zu) c0bv6.d.LIZ(c0bv6, C0BV6.f[2])).setValue(c294900BaP);
    }

    @Override // X.C0C3E
    public final void bh(boolean z) {
        ToolbarAudioInteractBehavior toolbarAudioInteractBehavior = this.f1437t;
        if (toolbarAudioInteractBehavior != null) {
            if (z) {
                if (C0C7H.LJIIJ().LJIIL()) {
                    toolbarAudioInteractBehavior.LJI();
                    return;
                }
                return;
            }
            toolbarAudioInteractBehavior.LJ(R.drawable.__res_0x7f0868bb);
        }
    }

    @Override // X.C0C5B
    public final void l1(ILinkMicMessageBridge iLinkMicMessageBridge) {
        if (this.l) {
            C0C5W c0c5w = this.d;
            if (c0c5w != null) {
                c0c5w.l1(iLinkMicMessageBridge);
                return;
            }
            return;
        }
        C0C5S c0c5s = this.e;
        if (c0c5s == null) {
            return;
        }
        c0c5s.l1(iLinkMicMessageBridge);
    }

    @Override // X.C0C3E
    public final void prepareApply(String str) {
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("data_linkmic_close_invite_apply_source", str);
        }
        this.u.LJIIIIZZ(getRoomContext(), str);
    }

    @Override // X.C0C5B
    public final void r(ILinkerClientUIInfoChangeContent iLinkerClientUIInfoChangeContent) {
        if (this.l) {
            C0C5W c0c5w = this.d;
            if (c0c5w != null) {
                c0c5w.r(iLinkerClientUIInfoChangeContent);
                return;
            }
            return;
        }
        C0C5S c0c5s = this.e;
        if (c0c5s == null) {
            return;
        }
        c0c5s.r(iLinkerClientUIInfoChangeContent);
    }

    public final void Dh(int i) {
        boolean zDh = dh();
        if (this.l) {
            InteractAudienceAnchorWidget interactAudienceAnchorWidget = this.b;
            if (interactAudienceAnchorWidget != null) {
                interactAudienceAnchorWidget.Wh(zDh);
            }
        } else {
            InteractAudienceGuestWidget interactAudienceGuestWidget = this.c;
            if (interactAudienceGuestWidget != null) {
                interactAudienceGuestWidget.Mi(zDh);
            }
        }
        C297740Bez.e.getClass();
        InterfaceC1681406bR interfaceC1681406bRLIZIZ = C297750Bf0.LIZIZ();
        if (interfaceC1681406bRLIZIZ != null) {
            interfaceC1681406bRLIZIZ.N2();
        }
        if (i == 4) {
            Jh();
        } else if (i != 4) {
            return;
        }
        VideoRoomPreApplyLinkUtils.INSTANCE.resetDynamicTalkRoomCommentAreaMatchScreen(this.dataCenter);
    }

    public final void Kh(final IBanUser iBanUser) {
        ((InterfaceC1419010mvA) ((LinkApi) LiveClient.get().getService(LinkApi.class)).getLatestBanRecord(13L).as(autoDisposeWithTransformer())).LIZJ(new Consumer() { // from class: X.05ir
            public final /* synthetic */ int c = R.string.__res_0x7f119be0;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) throws Resources.NotFoundException {
                String string;
                String string2;
                C0C5J c0c5j = this.a;
                IBanUser banUser = iBanUser;
                int i = this.c;
                C12M5 latestBanRecord = (C12M5) obj;
                c0c5j.getClass();
                SimpleDateFormat simpleDateFormat = C1472505iq.LIZ;
                Context context = c0c5j.context;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(banUser, "banUser");
                Intrinsics.checkNotNullParameter(latestBanRecord, "latestBanRecord");
                BannedTipsDialog bannedTipsDialog = new BannedTipsDialog(context);
                TextView mTitleText = bannedTipsDialog.getMTitleText();
                String string3 = null;
                if (mTitleText != null) {
                    Resources resources = context.getResources();
                    if (resources != null) {
                        string2 = resources.getString(R.string.__res_0x7f119aa8);
                    } else {
                        string2 = null;
                    }
                    mTitleText.setText(string2);
                }
                TextView mContentText = bannedTipsDialog.getMContentText();
                if (mContentText != null) {
                    mContentText.setText(C1472505iq.LIZ(i, latestBanRecord));
                }
                if (TextUtils.isEmpty(banUser.getUrl())) {
                    TextView mTipsText = bannedTipsDialog.getMTipsText();
                    if (mTipsText != null) {
                        mTipsText.setVisibility(8);
                    }
                    View mTipsIcon = bannedTipsDialog.getMTipsIcon();
                    if (mTipsIcon != null) {
                        mTipsIcon.setVisibility(8);
                    }
                } else {
                    TextView mTipsText2 = bannedTipsDialog.getMTipsText();
                    if (mTipsText2 != null) {
                        mTipsText2.setVisibility(0);
                    }
                    TextView mTipsText3 = bannedTipsDialog.getMTipsText();
                    if (mTipsText3 != null) {
                        mTipsText3.setVisibility(0);
                    }
                    TextView mTipsText4 = bannedTipsDialog.getMTipsText();
                    if (mTipsText4 != null) {
                        Resources resources2 = context.getResources();
                        if (resources2 != null) {
                            string = resources2.getString(R.string.__res_0x7f1190ee);
                        } else {
                            string = null;
                        }
                        mTipsText4.setText(string);
                    }
                    View mTipsContainer = bannedTipsDialog.getMTipsContainer();
                    if (mTipsContainer != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(mTipsContainer, new ACListenerS4S0300000_2(banUser, context, bannedTipsDialog, 14));
                    }
                }
                Button mRightButton = bannedTipsDialog.getMRightButton();
                if (mRightButton != null) {
                    Resources resources3 = context.getResources();
                    if (resources3 != null) {
                        string3 = resources3.getString(R.string.__res_0x7f119d62);
                    }
                    mRightButton.setText(string3);
                }
                Button mLeftButton = bannedTipsDialog.getMLeftButton();
                if (mLeftButton != null) {
                    mLeftButton.setVisibility(8);
                }
                TextView mRoomCenterPadding = bannedTipsDialog.getMRoomCenterPadding();
                if (mRoomCenterPadding != null) {
                    mRoomCenterPadding.setVisibility(8);
                }
                Button mRightButton2 = bannedTipsDialog.getMRightButton();
                if (mRightButton2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(mRightButton2, new ACListenerS40S0100000_2(bannedTipsDialog, 411));
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(bannedTipsDialog);
            }
        }, new C694602gf());
    }

    @Override // X.C0C3E
    public final boolean isMicRoomHost(String uid) {
        if (this.C == null || !((IMiddlewareMicRoomService) ServiceManager.getService(IMiddlewareMicRoomService.class)).isMicRoom(this.j)) {
            return false;
        }
        C268430AXe c268430AXe = this.C;
        c268430AXe.getClass();
        Intrinsics.checkNotNullParameter(uid, "uid");
        List<String> value = c268430AXe.e.getValue();
        if (value == null || !StringsKt__StringsKt.contains$default((CharSequence) value.toString(), (CharSequence) uid, false, 2, (Object) null)) {
            return false;
        }
        return true;
    }

    public static void Hh(boolean z) {
        C078V c078vLJFF = C1673506aA.LJFF();
        ToolbarButton toolbarButton = ToolbarButton.PK;
        c078vLJFF.LIZ(toolbarButton.extended());
        if (z) {
            C1673506aA.LJFF().LJIIIZ(toolbarButton.extended(), C1621630sBy.LJJIII(R.string.__res_0x7f11a994));
        } else {
            C1673506aA.LJFF().LJI(toolbarButton.extended());
        }
        C1673506aA.LJFF().LJ(ToolbarButton.TEAM_FIGHT.extended());
        C1673506aA.LJFF().LJ(ToolbarButton.MULTI_SCENE_GAME_PLAY.extended());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Jg(boolean z) {
        if (!this.l && !z && ((Integer) C0C7H.LJIIJ().LIZIZ).intValue() == 1 && this.j != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            InteractLinkFullLinkMonitor.LJIJJ("exit_room_when_in_waiting_list");
            ((InterfaceC1419010mvA) ((LinkApi) LiveClient.get().getService(LinkApi.class)).leave(this.j.getId(), "exit_room_when_in_waiting_list").as(autoDisposeWithTransformer())).LIZJ(new AConsumerS6S0000100_6(jCurrentTimeMillis, 2), new AConsumerS3S0100100_6(this, jCurrentTimeMillis, 12));
        }
    }

    public final void Lg(int i) {
        if (!this.l && !C0Q6W.LJJIIJZLJL()) {
            LiveMode liveMode = this.k;
            if (liveMode == LiveMode.AUDIO) {
                if (C270180Abd.LIZ(i, 8)) {
                    C1673506aA.LJFF().LIZ(ToolbarButton.INTERACTION_AUDIENCE.extended());
                    return;
                } else {
                    if (i != 0) {
                        return;
                    }
                    C1673506aA.LJFF().LJ(ToolbarButton.INTERACTION_AUDIENCE.extended());
                    return;
                }
            }
            if (liveMode != LiveMode.VIDEO || this.l || !Kg()) {
                return;
            }
            Lh("config tool bar view", true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.0Bix] */
    @Override // X.C0C3E
    public final void Yg(int i) {
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showAudiencePreApplyDialog, mVoiceGuestWidget is null: ");
        if (this.e == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        ALogger.d("LinkControlWidget", StringBuilderCache.release(sb));
        C0C5S c0c5s = this.e;
        if (c0c5s != null) {
            c0c5s.F5(i);
            return;
        }
        ?? r3 = new Runnable() { // from class: X.0Bix
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("preApply successCallback, handler is null: ");
                ServiceManager.LJIIJ(IBaseLiveActionHandler.class);
                sb2.append(false);
                ALogger.d("LinkControlWidget", StringBuilderCache.release(sb2));
                this.a.getClass();
                HashMap map = new HashMap();
                map.put("live_type", "voice_live");
                map.put("source", "pre_apply");
                map.put("voice_mode", "head");
                map.put("function_type", "audio_audience");
                map.put("function_type2", "audio_audience");
                MiddlewareLiveLogger.inst().sendLog("livesdk_guest_connection_apply", map, IRoom.class, C274780Aj3.class);
                C0C58.LJIIL().LJJIJIIJIL = Boolean.TRUE;
                Uri uriLIZJ = new C07Y1(C300210Biy.LIZ.getValue().LIZ()).LIZJ();
                ServiceManager.LJIIJ(IBaseLiveActionHandler.class);
                ((IBaseLiveActionHandler) ServiceManager.LJIIJ(IBaseLiveActionHandler.class)).handle(this.a.context, uriLIZJ);
            }
        };
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("showAudiencePreApplyDialog, LinkPlayerState: ");
        sb2.append(C0C7H.LJIIJ().LIZIZ);
        ALogger.d("LinkControlWidget", StringBuilderCache.release(sb2));
        if (((Integer) C0C7H.LJIIJ().LIZIZ).intValue() == 0) {
            this.i.LJJJLIIL(this.context, this.j, r3);
        } else {
            r3.run();
        }
    }

    @Override // X.C0C5B
    public final void Zc0(Throwable th) throws Resources.NotFoundException {
        if (th instanceof ApiServerException) {
            C314530CEm.LIZ();
            if (((ApiException) th).getErrorCode() == 31011) {
                ((InterfaceC1419010mvA) ((LinkApi) LiveClient.get().getService(LinkApi.class)).getLatestBanRecord(13L).as(autoDisposeWithTransformer())).LIZJ(new AConsumerS272S0200000_6(this, new WeakReference(getContext()), 5), new C694602gf());
                return;
            }
        }
        ExceptionUtils.handleException(this.context, th, R.string.__res_0x7f11a29d);
    }

    @Override // X.C0C5B
    public final void a11(boolean z) {
        if (C0BP7.LIZ.getValue().getEnable()) {
            C0BP6.LIZJ(this.context);
        } else if (VideoRoomPreApplyLinkUtils.INSTANCE.getPreLinkCount() <= 0 && !z) {
            LinkDialog linkDialogLIZIZ = LinkDialog.builder(this.dataCenter, this).LIZIZ(9);
            this.r = linkDialogLIZIZ;
            linkDialogLIZIZ.show(((FragmentActivity) this.context).getSupportFragmentManager(), "LinkDialog");
        } else {
            LinkDialog linkDialogLIZIZ2 = LinkDialog.builder(this.dataCenter, this).LIZIZ(23);
            this.r = linkDialogLIZIZ2;
            linkDialogLIZIZ2.show(((FragmentActivity) this.context).getSupportFragmentManager(), "LinkDialog");
        }
        this.dataCenter.lambda$put$1("data_video_talk_dot_with_number_show", "");
        VideoRoomPreApplyLinkUtils.INSTANCE.setPreMessageNumberDotCount("");
    }

    @Override // com.bytedance.android.live.liveinteract.api.ILinkControlWidget, X.InterfaceC1562005xH
    public final void onSei(String str) {
        C0C5K c0c5k;
        InteractAudienceGuestWidget interactAudienceGuestWidget;
        if (this.l) {
            return;
        }
        this.f1434J.LIZJ(str);
        if (TextUtils.equals(str, this.D) && ((Boolean) C0Q6W.H.getValue(null, C0Q6W.LIZ[265])).booleanValue()) {
            return;
        }
        C0C61 c0c61 = new C0C61(false, "", 0L, 0L, 0L, this.j);
        if (this.n == 2 && (interactAudienceGuestWidget = this.c) != null) {
            interactAudienceGuestWidget.onSei(str, c0c61);
            this.D = str;
        }
        uh(str, c0c61);
        if (C270180Abd.LIZ(this.n, 32) && (c0c5k = this.g) != null) {
            c0c5k.onSei(str, c0c61);
            this.D = str;
        }
    }

    @Override // X.C061L
    public final void LLL(IRoom iRoom) {
        long jHashCode;
        ILinkerDetail linkerDetail;
        String clientUiInfo;
        IRoom iRoom2;
        C0Q4F.LJ("LinkMultiControlWidget", "call updateRoomAfterEnter");
        this.j = iRoom;
        Eh(iRoom, "updateFullMode");
        if (C0Q4F.LIZIZ()) {
            C0C5K c0c5k = this.g;
            long jHashCode2 = 0;
            if (c0c5k != null) {
                jHashCode = c0c5k.hashCode();
            } else {
                jHashCode = 0;
            }
            C0C5S c0c5s = this.e;
            if (c0c5s != null) {
                jHashCode2 = c0c5s.hashCode();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("videoTalkGuestWidgetHashCode = ");
            sb.append(jHashCode);
            sb.append(", voiceGuestWidgetHashCode = ");
            sb.append(jHashCode2);
            C0Q4F.LJ("LinkMultiControlWidget#updateFullMode", StringBuilderCache.release(sb));
            Fh();
            if (C0C6S.LIZIZ() && (iRoom2 = this.j) != null && iRoom2.getLinkerDetail() != null && this.j.getLinkerDetail().getUiLayout() != 0) {
                C306480Bt5.h.getClass();
                if (C306470Bt4.LJ() != null && !C306470Bt4.LJ().LIZLLL(this)) {
                    zh();
                }
            }
            if (this.g != null && r0.hashCode() == jHashCode) {
                this.g.LJLLJ(iRoom);
            }
            C0C5S c0c5s2 = this.e;
            if (c0c5s2 != null && (c0c5s2 instanceof C066P) && c0c5s2.hashCode() == jHashCode2) {
                ((C066P) this.e).LJLLJ(iRoom);
            }
            IRoom iRoom3 = this.j;
            if (C668970Q5s.LJJIJLIJ().LIZ() && !C309430Bxq.LJJI() && iRoom3 != null && (linkerDetail = iRoom3.getLinkerDetail()) != null && (clientUiInfo = linkerDetail.getClientUiInfo()) != null) {
                try {
                    if (clientUiInfo.length() != 0) {
                        JSONObject jSONObject = new JSONObject(clientUiInfo);
                        if (jSONObject.has("ui_translation")) {
                            jSONObject.remove("ui_translation");
                            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                            ILinkerDetail linkerDetail2 = iRoom3.getLinkerDetail();
                            if (linkerDetail2 != null) {
                                linkerDetail2.setClientUiInfo(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                            }
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.ch.ch.int3.ut.lin8", "cleuicliitra6", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
    }

    @Override // X.C0C3E
    public final void gh(final int i) {
        boolean z;
        IRoom iRoom;
        IBaseUser baseOwner;
        boolean z2;
        IBaseUser baseOwner2;
        final ToolbarAudioInteractBehavior toolbarAudioInteractBehavior = this.f1437t;
        C1627510sLS roomContext = getRoomContext();
        toolbarAudioInteractBehavior.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showAudiencePreApplyDialog, isFollowing: ");
        IRoom iRoom2 = toolbarAudioInteractBehavior.r;
        if (iRoom2 != null && (baseOwner2 = iRoom2.getBaseOwner()) != null && !baseOwner2.isFollowing()) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(" mIsAnchor: ");
        sb.append(toolbarAudioInteractBehavior.h);
        ALogger.d("ToolbarAudioInteractBehavior", StringBuilderCache.release(sb));
        if (!toolbarAudioInteractBehavior.h) {
            if (C0C07.LLFII.LIZ().booleanValue() && (iRoom = toolbarAudioInteractBehavior.r) != null && (baseOwner = iRoom.getBaseOwner()) != null && !baseOwner.isFollowing()) {
                if (C309360Bxj.LJIILIIL(roomContext) != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("showFollowGuideDialog, isShowing follow guide dialog: ");
                    LinkFollowGuideDialog linkFollowGuideDialog = toolbarAudioInteractBehavior.n;
                    if (linkFollowGuideDialog != null && linkFollowGuideDialog.isShowing()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    sb2.append(z2);
                    ALogger.d("ToolbarAudioInteractBehavior", StringBuilderCache.release(sb2));
                    LinkFollowGuideDialog linkFollowGuideDialog2 = toolbarAudioInteractBehavior.n;
                    if (linkFollowGuideDialog2 != null && linkFollowGuideDialog2.isShowing()) {
                        return;
                    }
                    LinkFollowGuideDialog linkFollowGuideDialog3 = new LinkFollowGuideDialog(toolbarAudioInteractBehavior.p, C309360Bxj.LJIIJ(), this, false, new C07ED() { // from class: X.0C5N
                        @Override // X.C07ED
                        public final void onFollowFail() {
                        }

                        @Override // X.C07ED
                        public final void LIZ() {
                            boolean z3;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("showFollowGuideDialog onFollowSuccess, internalService is null: ");
                            if (C292570BSa.LIZ() == null) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            sb3.append(z3);
                            ALogger.d("ToolbarAudioInteractBehavior", StringBuilderCache.release(sb3));
                            if (toolbarAudioInteractBehavior.p != null) {
                                int i2 = i;
                                C0C3E c0c3eLIZ = C292570BSa.LIZ();
                                if (c0c3eLIZ != null) {
                                    c0c3eLIZ.Yg(i2);
                                }
                            }
                        }
                    });
                    toolbarAudioInteractBehavior.n = linkFollowGuideDialog3;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(linkFollowGuideDialog3);
                    return;
                }
                return;
            }
            C0C3E c0c3eLIZ = C292570BSa.LIZ();
            if (c0c3eLIZ == null) {
                return;
            }
            c0c3eLIZ.Yg(i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void x(int i) {
        DataCenter dataCenter;
        C302950BnO c302950BnO;
        boolean z;
        int linkMode = ((IInteractService) ServiceManager.getService(IInteractService.class)).getLinkMode();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("currentMode = ");
        sb.append(this.n);
        sb.append(", mode = ");
        sb.append(i);
        sb.append(", currControlWidget = ");
        sb.append(this);
        C0Q4F.LJ("ControlWidget#unLoadWidget", StringBuilderCache.release(sb));
        if (!C270180Abd.LIZ(this.n, i)) {
            return;
        }
        ArrayList arrayList = new ArrayList((Collection) this.dataCenter.get("data_online_changed_list", (String) new ArrayList()));
        arrayList.clear();
        this.dataCenter.lambda$put$1("data_online_changed_list", arrayList);
        this.n = C270180Abd.LIZIZ(this.n, i);
        if (this.dataCenter != null) {
            this.dataCenter.lambda$put$1("data_link_state", Integer.valueOf(((IMultiLinkServiceExternal) ServiceManager.getService(IMultiLinkServiceExternal.class)).getControlServiceExternal().LIZJ() | this.n));
        }
        if (C0C6S.LIZIZ()) {
            C306480Bt5.h.getClass();
            if (C306470Bt4.LJ() != null) {
                C306470Bt4.LJ().LJIILL(this);
            }
        }
        C306480Bt5.h.getClass();
        if (C306470Bt4.LJ() != null) {
            C306470Bt4.LJ().LJI(this.dataCenter);
        }
        if (i == 2) {
            this.f1436m.LLILLIZIL(this.b);
            this.b = null;
            this.f1436m.LLILLIZIL(this.c);
            this.c = null;
            RxBus.LIZJ().LIZ(new C0C5T(2));
            if (!this.l && !C0Q6W.LJJIIJZLJL()) {
                C1673506aA.LJFF().LJ(ToolbarButton.INTERACTION.extended());
            }
            C1673506aA.LJFF().LJI(ToolbarButton.PK.extended());
            kh();
        } else if (i == 32) {
            VideoRoomPreApplyLinkUtils videoRoomPreApplyLinkUtils = VideoRoomPreApplyLinkUtils.INSTANCE;
            videoRoomPreApplyLinkUtils.resetDynamicTalkRoomCommentAreaMatchScreen(this.dataCenter);
            C0C5Q c0c5q = this.f;
            if (c0c5q != null && c0c5q.getWidget() != null) {
                this.f1436m.LLILLIZIL(this.f.getWidget());
            }
            C0C5K c0c5k = this.g;
            if (c0c5k != null && c0c5k.getWidget() != null) {
                this.f1436m.LLILLIZIL(this.g.getWidget());
            }
            this.f = null;
            this.g = null;
            if (!this.l) {
                if (!C0Q6W.LJJIIJZLJL()) {
                    C1673506aA.LJFF().LJ(ToolbarButton.INTERACTION.extended());
                }
                this.dataCenter.lambda$put$1("data_audience_pre_linkmic_waiting", Boolean.FALSE);
                this.dataCenter.lambda$put$1("data_video_talk_dot_with_number_show", "");
                videoRoomPreApplyLinkUtils.setPreMessageNumberDotCount("");
            }
            Oh();
            if (Qh()) {
                C1673506aA.LJFF().LIZ(ToolbarButton.PK.extended());
                C1673506aA.LJFF().LJJIIJZLJL(ToolbarButton.TEAM_FIGHT.extended(), this.w);
            }
            kh();
            if (this.l && C0Q6W.LJJJJLL() && (dataCenter = this.dataCenter) != null) {
                Boolean bool = Boolean.FALSE;
                if (((Boolean) dataCenter.get("data_need_restore_video_interact", (String) bool)).booleanValue()) {
                    this.dataCenter.lambda$put$1("data_need_restore_video_interact", bool);
                    C0CB7.LJLJJL("restore_video_interact", new LinkedHashMap());
                    eh("auto");
                }
            }
        } else if (i == 8) {
            ALogger.i("ttlive_link", "unload mVoiceChatRoomGuestWidget");
            C0C5X c0c5x = this.f1436m;
            if (c0c5x != null) {
                Object obj = this.d;
                if (obj instanceof Widget) {
                    c0c5x.LLILLIZIL((Widget) obj);
                }
                Object obj2 = this.e;
                if (obj2 instanceof Widget) {
                    this.f1436m.LLILLIZIL((Widget) obj2);
                }
            }
            this.d = null;
            this.e = null;
            if (!this.l) {
                if (!C0Q6W.LJJIIJZLJL()) {
                    C1673506aA.LJFF().LJ(ToolbarButton.INTERACTION.extended());
                }
                Lg(0);
            } else if (Rh()) {
                C1673506aA.LJFF().LIZ(ToolbarButton.PK.extended());
                if (this.l && C0Q6W.LJJIJIIJIL()) {
                    C1673506aA.LJFF().LIZIZ(ToolbarButton.INTERACTION_SCENE.extended(), this.v);
                    C1673506aA.LJFF().LJJIIJZLJL(ToolbarButton.TEAM_FIGHT.extended(), this.w);
                }
            } else {
                C1673506aA.LJFF().LIZ(ToolbarButton.INTERACTION.extended());
            }
            kh();
        }
        if (this.u != null) {
            float f = 1.0f;
            if (C270180Abd.LIZ(this.n, 2)) {
                if (this.l || ((Integer) C0C7H.LJIIJ().LIZIZ).intValue() == 0) {
                    this.u.LJI(1.0f, C0C6C.LIZ(), C0C6C.LIZ());
                }
            } else if (C270180Abd.LIZ(this.n, 32)) {
                if (this.l) {
                    this.u.LJI(1.0f, R.drawable.__res_0x7f087291, R.drawable.__res_0x7f087291);
                } else {
                    this.u.LJI(1.0f, C0C6C.LIZ(), C0C6C.LIZ());
                }
            } else if (this.l) {
                LiveMode liveMode = this.k;
                LiveMode liveMode2 = LiveMode.VIDEO;
                if (liveMode == liveMode2) {
                    Ch();
                }
                IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
                if (iInteractService != null && this.l && this.k == liveMode2 && iInteractService.getCurrentScene() == 0 && !VideoTalkIntegrationUtils.INSTANCE.isAnchorEnableIntegrationLink(this.j, true)) {
                    z = true;
                } else {
                    z = false;
                }
                float f2 = 0.34f;
                if (z) {
                    f = 0.34f;
                }
                if (!C270180Abd.LIZ(linkMode, 64)) {
                    f2 = f;
                }
                this.u.LJI(f2, R.drawable.__res_0x7f0868b9, R.drawable.__res_0x7f0868b9);
            } else {
                this.u.LJI(1.0f, C0C6C.LIZ(), C0C6C.LIZ());
            }
        }
        if (i != 32 && this.l && ((IMiddlewareMicRoomService) ServiceManager.getService(IMiddlewareMicRoomService.class)).isMicRoom(this.j) && !this.j.isLiveTypeAudio()) {
            C0C58.LJIIL().LJI = true;
            this.i.LJJJJL(3, 7, 8, 0, "auto", false, true, false, true);
        }
        if (this.n == 0 && !this.l && this.k == LiveMode.VIDEO && (c302950BnO = this.h) != null) {
            c302950BnO.Ig();
        }
        if (C270180Abd.LIZ(this.n, 0) && !this.l && Kg()) {
            Lh("unload widget", true);
        }
        ((IMultiLinkServiceExternal) ServiceManager.getService(IMultiLinkServiceExternal.class)).getControlServiceExternal().unLoadOtherWidget(i);
        ((IMultiPkAudienceLinkOutService) ServiceManager.getService(IMultiPkAudienceLinkOutService.class)).unLoadOtherWidget(i);
        if (i == 32) {
            Jh();
        }
        if (!this.l) {
            MultiLinkSeiIndicator multiLinkSeiIndicator = this.f1434J;
            if (multiLinkSeiIndicator.LIZ.isEnableLog()) {
                Disposable disposable = multiLinkSeiIndicator.LIZIZ;
                if (disposable != null) {
                    disposable.dispose();
                }
                multiLinkSeiIndicator.LIZIZ(i, MultiLinkSeiIndicator.Source.LINK_END);
                multiLinkSeiIndicator.LJI = 0;
                multiLinkSeiIndicator.LJIIJ = 0L;
                multiLinkSeiIndicator.LIZJ = -1;
                multiLinkSeiIndicator.LIZLLL = -1;
                multiLinkSeiIndicator.LJ = 0;
                multiLinkSeiIndicator.LJFF = 0;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x026c  */
    @Override // X.C061L
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJLJJI(com.bytedance.android.livesdkapi.depend.model.live.IRoom r29) {
        /*
            Method dump skipped, instructions count: 1493
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0C5J.LJLJJI(com.bytedance.android.livesdkapi.depend.model.live.IRoom):void");
    }

    @Override // X.C0C3E
    public final void Xg(boolean z) throws JSONException {
        String str;
        Dialog voiceChatRoomConfirmDialog;
        int i;
        InterfaceC312150C5i interfaceC312150C5i = (InterfaceC312150C5i) ServiceManager.getService(InterfaceC312150C5i.class);
        if (interfaceC312150C5i != null && interfaceC312150C5i.LLFZ()) {
            ToastUtil.centerToast("相机连接过程中暂不支持该功能");
            return;
        }
        InterfaceC20862516dg interfaceC20862516dg = (InterfaceC20862516dg) ServiceManager.getService(InterfaceC20862516dg.class);
        if (interfaceC20862516dg != null && interfaceC20862516dg.j1()) {
            ToastUtil.centerToast("正在使用外接手机摄像头，暂不支持该功能");
            return;
        }
        BroadcastPauseEvent broadcastPauseEvent = (BroadcastPauseEvent) this.dataCenter.get("data_broadcast_pause_state");
        if (broadcastPauseEvent != null && ((i = broadcastPauseEvent.LIZ) == 1 || i == 2)) {
            ToastUtil.centerToast(R.string.__res_0x7f119c02);
            return;
        }
        if (!C0Q6W.LJLILLLLZI() && this.j != null && C07P4.LJFF(this.dataCenter)) {
            ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11a994));
            return;
        }
        C0C5Y controlServiceExternal = ((IMultiLinkServiceExternal) ServiceManager.getService(IMultiLinkServiceExternal.class)).getControlServiceExternal();
        if (!controlServiceExternal.LJIIZILJ()) {
            return;
        }
        if (this.k == LiveMode.VIDEO && !((Boolean) C0Q6W.n1.getValue(null, C0Q6W.LIZ[349])).booleanValue()) {
            ToastUtil.centerToast(this.context.getString(R.string.__res_0x7f11a23b));
            return;
        }
        IRoom iRoom = this.j;
        if (iRoom != null && iRoom.getMosaicStatusFlex() == 1) {
            ToastUtil.centerToast(R.string.__res_0x7f11a37b);
            return;
        }
        if (((IMultiLinkServiceExternal) ServiceManager.getService(IMultiLinkServiceExternal.class)).getMultiDataHolderExternal().getChannelId() != 0) {
            if (z) {
                ToastUtil.centerToast(R.string.__res_0x7f119cae);
                return;
            }
            PkLinkABUtils pkLinkABUtils = PkLinkABUtils.INSTANCE;
            if (!pkLinkABUtils.canOpenAudienceLinkInPk()) {
                ToastUtil.centerToast(pkLinkABUtils.getNotSupportPkWithAudienceTips());
                return;
            }
        }
        if (Rg() && ((IMultiLinkServiceExternal) ServiceManager.getService(IMultiLinkServiceExternal.class)).getMultiDataHolderExternal().getChannelId() != 0) {
            ToastUtil.centerToast(R.string.__res_0x7f119bd0);
            return;
        }
        if (this.k == LiveMode.AUDIO) {
            C0C5Y controlServiceExternal2 = ((IMultiLinkServiceExternal) ServiceManager.getService(IMultiLinkServiceExternal.class)).getControlServiceExternal();
            if (this.n == 0) {
                if (((IMultiLinkServiceExternal) ServiceManager.getService(IMultiLinkServiceExternal.class)).getPkServiceExternal().isMatching()) {
                    if (z) {
                        ToastUtil.centerToast(R.string.__res_0x7f119cae);
                        return;
                    } else {
                        ToastUtil.centerToast(R.string.__res_0x7f11a1e6);
                        return;
                    }
                }
                if (Rh()) {
                    qh();
                    voiceChatRoomConfirmDialog = this.s;
                } else {
                    voiceChatRoomConfirmDialog = new VoiceChatRoomConfirmDialog(this.context);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(voiceChatRoomConfirmDialog);
                }
                IMiddlewareBroadcastService iMiddlewareBroadcastService = (IMiddlewareBroadcastService) C1566205xx.LIZ.LIZIZ(IMiddlewareBroadcastService.class);
                if (voiceChatRoomConfirmDialog != null && iMiddlewareBroadcastService != null) {
                    if (iMiddlewareBroadcastService.shouldShowGuidePromptBubble(19)) {
                        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(voiceChatRoomConfirmDialog, new ADListenerS697S0100000_3(iMiddlewareBroadcastService, 2));
                        return;
                    } else {
                        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(voiceChatRoomConfirmDialog, null);
                        return;
                    }
                }
                return;
            }
            if (controlServiceExternal2 != null && C270180Abd.LIZ(controlServiceExternal2.LIZJ(), 4)) {
                ToastUtil.centerToast(R.string.__res_0x7f11a1e5);
                return;
            }
            return;
        }
        ((IMultiPkAudienceLinkOutService) ServiceManager.getService(IMultiPkAudienceLinkOutService.class)).handleInteractClick();
        if (Kg() && !C270180Abd.LIZ(controlServiceExternal.LIZJ(), 4) && !this.l) {
            if (C07P4.LJFF(this.dataCenter) && !C07P4.LIZIZ(this.j)) {
                ToastUtil.centerToast(R.string.__res_0x7f11a98b);
                TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
                boolean zLJFF = C07P4.LJFF(this.dataCenter);
                boolean zLIZIZ = C07P4.LIZIZ(this.j);
                talkRoomBusinessFullLinkMonitor.getClass();
                TalkRoomBusinessFullLinkMonitor.LJJLIIIJL(zLJFF, zLIZIZ);
                return;
            }
            this.u.LJIIIIZZ(getRoomContext(), "");
        }
        if (((Integer) this.dataCenter.get("data_link_state", (String) 0)).intValue() == 0) {
            if (((IMultiLinkServiceExternal) ServiceManager.getService(IMultiLinkServiceExternal.class)).getPkServiceExternal().isMatching()) {
                ToastUtil.centerToast(R.string.__res_0x7f11a1e6);
                return;
            }
            if (!this.l) {
                return;
            }
            VideoTalkIntegrationUtils videoTalkIntegrationUtils = VideoTalkIntegrationUtils.INSTANCE;
            if (videoTalkIntegrationUtils.isAnchorIntegrationV2(this.j)) {
                if (videoTalkIntegrationUtils.isAnchorEnableIntegrationLink(this.j, true)) {
                    this.dataCenter.lambda$put$1("data_room_video_talk_log_open_success_for_enter_from", "link_icon");
                    this.i.LJLJJI(true);
                } else {
                    C0BVD c0bvdLIZ = C0BVD.LIZ();
                    Context context = getContext();
                    c0bvdLIZ.getClass();
                    LiveDialog.Builder builder = new LiveDialog.Builder(context, 4);
                    builder.LJI(R.string.__res_0x7f11b242);
                    builder.LJFF(R.string.__res_0x7f11b241);
                    builder.LIZIZ(0, R.string.__res_0x7f11b240, new ACListenerS535S0100000_6(this, 61));
                    builder.LIZIZ(1, R.string.__res_0x7f11b23f, new ACListenerS201S0000000_6(9));
                    builder.LJII();
                }
            } else if (Kg() && this.n == 0) {
                this.i.LJZ();
            } else if (C0BP7.LIZ.getValue().getEnable()) {
                C0BP6.LIZJ(this.context);
            } else {
                LinkDialog linkDialogLIZIZ = LinkDialog.builder(this.dataCenter, this).LIZIZ(9);
                this.r = linkDialogLIZIZ;
                linkDialogLIZIZ.show(((FragmentActivity) this.context).getSupportFragmentManager(), "LinkDialog");
            }
            HashMap map = new HashMap();
            map.put("action_type", "click");
            map.put("live_type", "video_live");
            map.put("function_type", "live");
            map.put("source", "bottom");
            TalkRoomLogUtils.LJLJLJ(map);
            MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_function_icon", map, IRoom.class, C274780Aj3.class);
            return;
        }
        if (C270180Abd.LIZ(controlServiceExternal.LIZJ(), 64)) {
            if (this.l) {
                ToastUtil.centerToast(R.string.__res_0x7f11a21d);
                return;
            } else {
                ToastUtil.centerToast(R.string.__res_0x7f11a21e);
                return;
            }
        }
        if (C270180Abd.LIZ(this.n, 16)) {
            ToastUtil.centerToast(R.string.__res_0x7f11a1e7);
            return;
        }
        if (C270180Abd.LIZ(controlServiceExternal.LIZJ(), 4)) {
            if (!((Boolean) C668970Q5s.G0.getValue(null, C668970Q5s.LIZ[317])).booleanValue()) {
                return;
            }
            if (this.l) {
                ToastUtil.centerToast(R.string.__res_0x7f11a21d);
                return;
            } else {
                ToastUtil.centerToast(R.string.__res_0x7f11a21e);
                return;
            }
        }
        if (C270180Abd.LIZ(this.n, 2)) {
            if (this.l) {
                if (((IMultiLinkServiceExternal) ServiceManager.getService(IMultiLinkServiceExternal.class)).getPkServiceExternal().isMatching()) {
                    ToastUtil.centerToast(R.string.__res_0x7f11a1e6);
                    return;
                }
                if (TextUtils.isEmpty((String) this.dataCenter.get("data_interact_number_dot_show"))) {
                    if (VideoTalkIntegrationUtils.INSTANCE.isAnchorIntegrationV2(this.j)) {
                        this.dataCenter.lambda$put$1("data_room_video_talk_log_open_success_for_enter_from", "link_icon");
                        this.i.LJLJJI(true);
                    } else if (C0BP7.LIZ.getValue().getEnable()) {
                        C0BP6.LIZJ(this.context);
                        this.r = null;
                    } else {
                        this.r = LinkDialog.builder(this.dataCenter, this).LIZIZ(9);
                    }
                } else if (C0Q6W.LJJJJLL()) {
                    this.r = LinkDialog.builder(this.dataCenter, this).LIZIZ(15);
                } else {
                    this.r = LinkDialog.builder(this.dataCenter, this).LIZIZ(8);
                }
                LinkDialog linkDialog = this.r;
                if (linkDialog == null) {
                    return;
                }
                linkDialog.show(((FragmentActivity) this.context).getSupportFragmentManager(), "LinkDialog");
                return;
            }
            if (((IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)).user().isTalkRoomAdmin()) {
                if (C0Q6W.LJJJJLL()) {
                    this.r = LinkDialog.builder(this.dataCenter, this).LIZIZ(15);
                } else {
                    this.r = LinkDialog.builder(this.dataCenter, this).LIZIZ(8);
                }
                this.r.show(((FragmentActivity) this.context).getSupportFragmentManager(), "LinkDialog");
                return;
            }
            HashMap map2 = new HashMap();
            map2.put("action_type", "click");
            map2.put("request_page", C0C58.LJIIL().LJJIFFI);
            if (Rg()) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            map2.put("is_carousel_room_host", str);
            MiddlewareLiveLogger.inst().sendLog("livesdk_guest_connection", map2, IRoom.class, C274780Aj3.class);
            InteractAudienceGuestWidget interactAudienceGuestWidget = this.c;
            if (interactAudienceGuestWidget == null) {
                return;
            }
            interactAudienceGuestWidget.gj(true);
            return;
        }
        if (!C270180Abd.LIZ(this.n, 32)) {
            return;
        }
        if (C309430Bxq.LJJIIZI()) {
            this.i.LJZ();
            return;
        }
        if (this.l) {
            InterfaceC309910Byc.n2.getClass();
            if (C313420CAf.LIZ() == null) {
                return;
            }
            C313420CAf.LIZ().LJJJLZIJ(0, "bottom", -1, "");
            return;
        }
        if (((IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)).user().isTalkRoomAdmin()) {
            InterfaceC297550Beg.U3.getClass();
            if (C297630Beo.LIZ() == null) {
                return;
            }
            C297630Beo.LIZ().LJJJLZIJ(0, "bottom", -1, "");
            return;
        }
        C0C5K c0c5k = this.g;
        if (c0c5k == null) {
            return;
        }
        c0c5k.wc();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0C5B
    public final void f71(ILinkMicMessageBridge iLinkMicMessageBridge) {
        boolean z;
        boolean z2;
        int i;
        List<Integer> list;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        ILinkerDetail linkerDetail;
        List<Long> playModes;
        InterfaceC1162204Zt<IRoom> room2;
        IRoom value2;
        ILinkerDetail linkerDetail2;
        InterfaceC1162204Zt<IRoom> room3;
        IRoom value3;
        ILinkerDetail linkerDetail3;
        List<Long> playModes2;
        int i2;
        int i3;
        if (isViewValid() && iLinkMicMessageBridge != null) {
            boolean z3 = false;
            if (!this.l && ((Integer) C0C7H.LJIIJ().LIZIZ).intValue() == 1) {
                this.dataCenter.lambda$put$1("data_audience_pre_linkmic_waiting", Boolean.FALSE);
                C0C7H.LJIIJ().LJIILL(0);
            }
            IBanUser banAnchorInfo = iLinkMicMessageBridge.getBanAnchorInfo();
            if (banAnchorInfo != null && banAnchorInfo.isValidAudienceLinkBan(this.l)) {
                z = true;
            } else {
                z = false;
            }
            IBanUser banAnchorInfo2 = iLinkMicMessageBridge.getBanAnchorInfo();
            if (banAnchorInfo2 != null && banAnchorInfo2.isAnchorLinkBan()) {
                z2 = true;
            } else {
                z2 = false;
            }
            int linkMode = ((IInteractService) ServiceManager.getService(IInteractService.class)).getLinkMode();
            if (!C270180Abd.LIZ(linkMode, 4)) {
                linkMode = this.n;
            }
            if (C309430Bxq.LJJIL(iLinkMicMessageBridge)) {
                if (C270180Abd.LIZ(linkMode, 8) && !this.l) {
                    String strLJFF = TalkRoomLogUtils.LJFF();
                    Intrinsics.checkNotNullParameter(strLJFF, "<set-?>");
                    TalkRoomLogUtils.LJIIJ = strLJFF;
                    if (C309360Bxj.LJFF() != null && C309360Bxj.LJFF().LJJ() != null && C309360Bxj.LJFF().LJJ().getValue() != null) {
                        i2 = C309360Bxj.LJFF().LJJ().getValue().LJJIII().LIZ;
                    } else {
                        i2 = 5;
                    }
                    if (C309360Bxj.LJFF() != null && C309360Bxj.LJFF().LJJ() != null && C309360Bxj.LJFF().LJJ().getValue() != null) {
                        i3 = C309360Bxj.LJFF().LJJ().getValue().LJJIII().LIZIZ;
                    } else {
                        i3 = 0;
                    }
                    if (((Integer) C0C7H.LJIIJ().LIZIZ).intValue() == 2) {
                        ToastUtil.centerToast(C1621630sBy.LJJIIJ(R.string.__res_0x7f119074, C312170C5k.LIZ(i2, i3, this.context)));
                    } else {
                        ToastUtil.centerToast(C1621630sBy.LJJIIJ(R.string.__res_0x7f119075, C312170C5k.LIZ(i2, i3, this.context)));
                    }
                    C0C57 c0c57 = this.i;
                    if (c0c57 != null) {
                        c0c57.LLD();
                    }
                    if (C309360Bxj.LJFF() != null && C309360Bxj.LJFF().LJJ() != null && C309360Bxj.LJFF().LJJ().getValue() != null) {
                        C309360Bxj.LJFF().LJJ().getValue().LJ(new C312290C5w(0, 0, new ArrayList(), false, false, null));
                    }
                    x(8);
                }
                if (this.l && z2) {
                    Kh(iLinkMicMessageBridge.getBanAnchorInfo());
                    x(8);
                }
                InterfaceC1591810rPs interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ();
                if (interfaceC1591810rPsLJIIJ != null && (room = interfaceC1591810rPsLJIIJ.getRoom()) != null && (value = room.getValue()) != null && (linkerDetail = value.getLinkerDetail()) != null && (playModes = linkerDetail.getPlayModes()) != null && playModes.contains(32L)) {
                    ArrayList arrayList = new ArrayList();
                    InterfaceC1591810rPs interfaceC1591810rPsLJIIJ2 = C309360Bxj.LJIIJ();
                    if (interfaceC1591810rPsLJIIJ2 != null && (room3 = interfaceC1591810rPsLJIIJ2.getRoom()) != null && (value3 = room3.getValue()) != null && (linkerDetail3 = value3.getLinkerDetail()) != null && (playModes2 = linkerDetail3.getPlayModes()) != null) {
                        Iterator<T> it = playModes2.iterator();
                        while (it.hasNext()) {
                            long jLongValue = ((Number) it.next()).longValue();
                            if (jLongValue != 32) {
                                arrayList.add(Long.valueOf(jLongValue));
                            }
                        }
                    }
                    InterfaceC1591810rPs interfaceC1591810rPsLJIIJ3 = C309360Bxj.LJIIJ();
                    if (interfaceC1591810rPsLJIIJ3 != null && (room2 = interfaceC1591810rPsLJIIJ3.getRoom()) != null && (value2 = room2.getValue()) != null && (linkerDetail2 = value2.getLinkerDetail()) != null) {
                        linkerDetail2.setPlayModes(arrayList);
                        return;
                    }
                    return;
                }
                return;
            }
            if (iLinkMicMessageBridge.getValidScene() == 4 || iLinkMicMessageBridge.getLayout() == 1) {
                z3 = true;
            }
            if (z3) {
                if (C270180Abd.LIZ(linkMode, 2)) {
                    if (z && (this.l || C0C7H.LJIIJ().LJIIL())) {
                        IBanUser banAnchorInfo3 = iLinkMicMessageBridge.getBanAnchorInfo();
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        linkedHashMap.put("ban_user_info", String.valueOf(banAnchorInfo3));
                        C0CB7.LJLJJL("link_banned_finish", linkedHashMap);
                        SimpleDateFormat simpleDateFormat = C1472505iq.LIZ;
                        C1472505iq.LIZJ(this.context, iLinkMicMessageBridge.getBanAnchorInfo(), this.l);
                    }
                    if (this.l && z2) {
                        Kh(iLinkMicMessageBridge.getBanAnchorInfo());
                    }
                    if (!this.l || z || z2) {
                        x(2);
                    }
                    if (!this.l) {
                        if (((Integer) C0C7H.LJIIJ().LIZIZ).intValue() == 2) {
                            ToastUtil.centerToast(R.string.__res_0x7f11a1d0);
                            return;
                        } else {
                            ToastUtil.centerToast(R.string.__res_0x7f11a1cf);
                            return;
                        }
                    }
                    return;
                }
                return;
            }
            if (!C309430Bxq.LJJIJIIJI(iLinkMicMessageBridge) || !C270180Abd.LIZ(linkMode, 32)) {
                return;
            }
            if (C309360Bxj.LJFF() != null && C309360Bxj.LJFF().LLIIZ() != null && C309360Bxj.LJFF().LLIIZ().getValue() != null) {
                i = C309360Bxj.LJFF().LLIIZ().getValue().LJJIII().LIZ;
            } else {
                i = 8;
            }
            Integer numValueOf = null;
            if (C309360Bxj.LJFF() != null && C309360Bxj.LJFF().LLIIZ() != null && C309360Bxj.LJFF().LLIIZ().getValue() != null) {
                list = C309360Bxj.LJFF().LLIIZ().getValue().LJJIII().LIZIZ;
            } else {
                list = null;
            }
            if (C309360Bxj.LJFF() != null && C309360Bxj.LJFF().LLIIZ() != null && C309360Bxj.LJFF().LLIIZ().getValue() != null) {
                numValueOf = Integer.valueOf(C309360Bxj.LJFF().LLIIZ().getValue().LJJIII().LIZJ);
            }
            if (!this.l && ((Integer) C0C7H.LJIIJ().LIZIZ).intValue() == 2) {
                if (ServiceManager.getService(IInteractService.class) != null && ((IInteractService) ServiceManager.getService(IInteractService.class)).dynamicFromAudience()) {
                    ToastUtil.centerToast(R.string.__res_0x7f11a203);
                } else if (numValueOf != null && numValueOf.intValue() == 63) {
                    ToastUtil.centerToast(R.string.__res_0x7f11a53c);
                } else {
                    ToastUtil.centerToast(R.string.__res_0x7f11a204);
                }
            } else if (!this.l) {
                if (ServiceManager.getService(IInteractService.class) != null && ((IInteractService) ServiceManager.getService(IInteractService.class)).dynamicFromAudience()) {
                    ToastUtil.centerToast(R.string.__res_0x7f11a1ce);
                } else if (numValueOf != null && numValueOf.intValue() == 63) {
                    ToastUtil.centerToast(R.string.__res_0x7f11a07f);
                } else if (list != null && list.contains(39)) {
                    ToastUtil.centerToast(R.string.__res_0x7f11a07c);
                } else {
                    ToastUtil.centerToast(R.string.__res_0x7f11a28e);
                }
            }
            if (z && (this.l || C0C7H.LJIIJ().LJIIL())) {
                IBanUser banAnchorInfo4 = iLinkMicMessageBridge.getBanAnchorInfo();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                linkedHashMap2.put("ban_user_info", String.valueOf(banAnchorInfo4));
                C0CB7.LJLJJL("link_banned_finish", linkedHashMap2);
                SimpleDateFormat simpleDateFormat2 = C1472505iq.LIZ;
                C1472505iq.LIZJ(this.context, iLinkMicMessageBridge.getBanAnchorInfo(), this.l);
            }
            if (!this.l || z || z2) {
                x(32);
            }
            if (!this.l) {
                return;
            }
            if (z2) {
                Kh(iLinkMicMessageBridge.getBanAnchorInfo());
            }
            if (i == 8 && LinkMicPlayMode.haveDynamicLayoutPlayMode(list)) {
                x(32);
            } else {
                if (!C270180Abd.LIZ(this.n, 32)) {
                    return;
                }
                x(32);
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002a  */
    @Override // androidx.lifecycle.Observer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onChanged(java.lang.Object r19) {
        /*
            Method dump skipped, instructions count: 1082
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0C5J.onChanged(java.lang.Object):void");
    }

    @Override // X.C0C3E
    public final void initAndTurnOnRadioLinkmicRoom(Runnable runnable, Runnable runnable2) {
        C0C57 c0c57 = this.i;
        if (c0c57 != null) {
            c0c57.LJLIL(runnable, runnable2);
        }
    }

    @Override // X.C0C3E
    public final void Tg(int i, String str) {
        this.i.LJJJJL(3, i, 8, 0, str, false, false, false, true);
    }

    @Override // X.C061L, X.InterfaceC1562005xH
    public void onRoomRootViewTouchEvent(View view, MotionEvent motionEvent) {
        super.onRoomRootViewTouchEvent(view, motionEvent);
        C0C5K c0c5k = this.g;
        if (c0c5k != null) {
            c0c5k.onRoomRootViewTouchEvent(view, motionEvent);
        }
        C0C5Q c0c5q = this.f;
        if (c0c5q != null) {
            c0c5q.onRoomRootViewTouchEvent(view, motionEvent);
        }
    }

    public final boolean wh(int i, boolean z) {
        if (z && i == 64 && this.n == 32) {
            return false;
        }
        int i2 = this.n;
        if ((i2 != 2 && i2 != 32) || (i != 4 && i != 64)) {
            return false;
        }
        return true;
    }

    public final void Eh(IRoom iRoom, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LinkMultiControlWidget#");
        sb.append(hashCode());
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("call printLinkInfoFromRoom from ");
        sb2.append(str);
        sb2.append(", linkerMap = ");
        sb2.append(iRoom.getLinkMap());
        sb2.append(", linkerDetail = ");
        sb2.append(iRoom.getLinkerDetail());
        C0Q4F.LJ(strRelease, StringBuilderCache.release(sb2));
    }

    public final void Mh(DialogInterface.OnClickListener onClickListener, DialogInterface.OnClickListener onClickListener2) {
        LiveDialog.Builder builder = new LiveDialog.Builder(this.context, 0);
        builder.LIZ.LIZ = 4;
        builder.LJFF(R.string.__res_0x7f119b62);
        builder.LJ(2.0f);
        builder.LIZIZ(0, R.string.__res_0x7f119b63, onClickListener);
        builder.LIZIZ(1, R.string.__res_0x7f119b61, onClickListener2);
        builder.LIZ.LJIIJ = false;
        builder.LJII();
    }

    public final void Nh(int i, C0C62 c0c62) {
        LiveDialog.Builder builder = new LiveDialog.Builder(this.context, 0);
        builder.LIZ.LIZ = 4;
        builder.LJI(R.string.__res_0x7f11b019);
        builder.LJFF(R.string.__res_0x7f11b018);
        builder.LIZIZ(0, R.string.__res_0x7f11941b, new ACListenerS62S0101000_6(i, this, 3));
        builder.LIZIZ(1, R.string.__res_0x7f11922b, new ACListenerS535S0100000_6(c0c62, 63));
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(builder.LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0C3E
    public final void Pg(String str, boolean z) {
        HashMap map = new HashMap();
        map.put("mode", str);
        String str2 = "0";
        map.put("stream_mix_on_client", "0");
        if (z || ((Integer) C0C7H.LJIIJ().LIZIZ).intValue() == 2) {
            str2 = ProfileManager.VERSION;
        }
        map.put("is_in", str2);
        ((IPerformanceManager) ServiceManager.getService(IPerformanceManager.class)).onModuleStart("link_mic", map);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0022  */
    @Override // X.InterfaceC1525205rL
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean o9(java.lang.Runnable r2, boolean r3) {
        /*
            r1 = this;
            boolean r0 = r1.l
            if (r0 != 0) goto L22
            X.0C5K r0 = r1.g
            if (r0 == 0) goto L10
            boolean r0 = r0.interceptCloseRoom(r2, r3)
            r1.Jg(r0)
            return r0
        L10:
            com.bytedance.android.live.liveinteract.interact.audience.InteractAudienceGuestWidget r0 = r1.c
            if (r0 == 0) goto L19
            boolean r0 = r0.interceptCloseRoom(r2, r3)
            goto L2a
        L19:
            X.0C5S r0 = r1.e
            if (r0 == 0) goto L22
            boolean r0 = r0.interceptCloseRoom(r2, r3)
            goto L2a
        L22:
            X.0C5K r0 = r1.g
            if (r0 == 0) goto L2e
            boolean r0 = r0.interceptCloseRoom(r2, r3)
        L2a:
            r1.Jg(r0)
            return r0
        L2e:
            r0 = 0
            goto L2a
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0C5J.o9(java.lang.Runnable, boolean):boolean");
    }

    public final void uh(String str, C0C61 c0c61) {
        if (C270180Abd.LIZ(this.n, 8)) {
            C0C5S c0c5s = this.e;
            if (c0c5s != null) {
                c0c5s.onSei(str, c0c61);
                this.D = str;
            }
            C0Q9C.e.getClass();
            if (C0Q9D.LIZJ() != null && str.contains("audio_subtitle")) {
                C0Q9D.LIZJ().Oa(str);
            }
        }
    }

    @Override // X.C0C5B
    public final void DE(int i, String str) {
        C0C58.LJIIL().LJIILIIL(Boolean.TRUE);
        mh(i, str);
        if (this.l && i == 2 && !((Boolean) C0Q6W.o1.getValue(null, C0Q6W.LIZ[350])).booleanValue() && "initV2".equals(str)) {
            RxBus.LIZJ().LIZ(new C304610Bq4(19));
            LinkDialog.builder(this.dataCenter, this).LIZIZ(15).show(((FragmentActivity) this.context).getSupportFragmentManager(), "LinkDialog");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0050  */
    @Override // X.C061L, X.InterfaceC1562005xH
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void j(java.lang.String r4, X.C0C61 r5) {
        /*
            r3 = this;
            boolean r0 = r3.l
            if (r0 == 0) goto L5
            return
        L5:
            com.bytedance.android.live.multilink.impl.MultiLinkSeiIndicator r0 = r3.f1434J
            r0.LIZJ(r4)
            java.lang.String r0 = r3.D
            boolean r0 = android.text.TextUtils.equals(r4, r0)
            if (r0 == 0) goto L28
            kotlin.properties.ReadOnlyProperty r2 = X.C0Q6W.H
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = X.C0Q6W.LIZ
            r0 = 265(0x109, float:3.71E-43)
            r1 = r1[r0]
            r0 = 0
            java.lang.Object r0 = r2.getValue(r0, r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L28
            return
        L28:
            int r0 = r3.n
            r2 = 2
            if (r0 != r2) goto L36
            com.bytedance.android.live.liveinteract.interact.audience.InteractAudienceGuestWidget r0 = r3.c
            if (r0 == 0) goto L36
            r0.onSei(r4, r5)
            r3.D = r4
        L36:
            boolean r0 = r5.LIZ
            if (r0 == 0) goto L50
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r1 = r3.j
            boolean r0 = r3.l
            int r1 = X.C1807306vk.LIZIZ(r1, r0)
            boolean r0 = X.C1807306vk.LIZ(r1, r2)
            if (r0 == 0) goto L53
            r0 = 8
            boolean r0 = X.C1807306vk.LIZ(r1, r0)
            if (r0 == 0) goto L53
        L50:
            r3.uh(r4, r5)
        L53:
            boolean r0 = r5.LIZ
            if (r0 == 0) goto L6c
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r1 = r3.j
            boolean r0 = r3.l
            int r1 = X.C1807306vk.LIZIZ(r1, r0)
            boolean r0 = X.C1807306vk.LIZ(r1, r2)
            if (r0 == 0) goto L7f
            r0 = 4
            boolean r0 = X.C1807306vk.LIZ(r1, r0)
            if (r0 == 0) goto L7f
        L6c:
            int r1 = r3.n
            r0 = 32
            boolean r0 = X.C270180Abd.LIZ(r1, r0)
            if (r0 == 0) goto L7f
            X.0C5K r0 = r3.g
            if (r0 == 0) goto L7f
            r0.onSei(r4, r5)
            r3.D = r4
        L7f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0C5J.j(java.lang.String, X.0C61):void");
    }

    @Override // X.C0C3E
    public final void permitPrepareApply(long j, String str) {
        C0C57 c0c57 = this.i;
        if (c0c57 != null && !c0c57.r) {
            c0c57.r = true;
            long jCurrentTimeMillis = System.currentTimeMillis();
            ((InterfaceC918970Zue) ((LinkAnchorApi) LiveClient.get().getService(LinkAnchorApi.class)).permitPreApply(j, KtExtFunsKt.parseLong(str), str).as(c0c57.autoDisposeWithTransformer())).LIZJ(new AConsumerS5S1100100_6(c0c57, str, jCurrentTimeMillis, 4), new AConsumerS5S1100100_6(c0c57, str, jCurrentTimeMillis, 5));
        }
    }

    public final void Lh(String str, boolean z) {
        InterfaceC1591810rPs interfaceC1591810rPsLJIIJ;
        if (!this.l && C0Q6W.LJJIIJZLJL()) {
            if (C0Q6W.LJJIIJ() && z && (interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ()) != null && interfaceC1591810rPsLJIIJ.oc() != null && (interfaceC1591810rPsLJIIJ.oc().getValue() instanceof InterfaceC1618680s7D)) {
                interfaceC1591810rPsLJIIJ.oc().getValue().H1(26);
                ALogger.i("LinkControlWidget", "[LinkmicIconDoubleCheck] pre linkmic refresh icon");
                return;
            }
            return;
        }
        if (C270180Abd.LIZ(this.n, 64)) {
            C1673506aA.LJFF().LJ(ToolbarButton.INTERACTION.extended());
            return;
        }
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && (iInteractService.getCurrentScene() == 7 || iInteractService.getCurrentScene() == 2)) {
            C1673506aA.LJFF().LJ(ToolbarButton.INTERACTION.extended());
            return;
        }
        if (z) {
            C1673506aA.LJFF().LIZ(ToolbarButton.INTERACTION.extended());
            this.u.LJI(1.0f, C0C6C.LIZ(), C0C6C.LIZ());
        } else {
            C1673506aA.LJFF().LJ(ToolbarButton.INTERACTION.extended());
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showAndienceLinkmicIcon show = ");
        sb.append(z);
        sb.append(", from = ");
        sb.append(str);
        ALogger.d("LinkControlWidget", StringBuilderCache.release(sb));
    }

    @Override // X.C0C5B
    public final void Ps0(String str, boolean z) {
        this.dataCenter.lambda$put$1(str, Boolean.valueOf(z));
        if (C270180Abd.LIZ(this.n, 32)) {
            if (TextUtils.equals(str, "data_big_party_support_send_gift_to_linker")) {
                ((InterfaceC1636390sZm) C1486650ogG.LIZJ(InterfaceC1636390sZm.class)).setAllowSendToGuest(z);
            }
            if (TextUtils.equals(str, "data_video_talk_apply_need_verify")) {
                RxBus.LIZJ().LIZ(new C283190Awc(z));
                return;
            }
            return;
        }
        if (C270180Abd.LIZ(this.n, 2)) {
            if (!TextUtils.equals(str, "data_intimate_chat_support_send_gift_to_linker")) {
                return;
            }
            ((InterfaceC1636390sZm) C1486650ogG.LIZJ(InterfaceC1636390sZm.class)).setAllowSendToGuest(z);
        } else {
            if (!C270180Abd.LIZ(this.n, 8)) {
                return;
            }
            if (TextUtils.equals(str, "data_audio_chat_support_send_gift_to_linker")) {
                ((InterfaceC1636390sZm) C1486650ogG.LIZJ(InterfaceC1636390sZm.class)).setAllowSendToGuest(z);
            }
            if (!TextUtils.equals(str, "data_voice_talk_apply_need_verify")) {
                return;
            }
            RxBus.LIZJ().LIZ(new C1184404dT(z));
        }
    }

    @Override // X.C0C3E
    public final void bc(int i, boolean z) {
        String str;
        DataCenter dataCenter;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unLoadOtherWidget, mode=");
        sb.append(i);
        sb.append(" currentMode=");
        sb.append(this.n);
        if (z) {
            str = " pkSwitchLink=true";
        } else {
            str = "";
        }
        sb.append(str);
        ALogger.w("ttlive_link", StringBuilderCache.release(sb));
        if ((ServiceManager.getService(IMultiLinkServiceExternal.class) == null || ((IMultiLinkServiceExternal) ServiceManager.getService(IMultiLinkServiceExternal.class)).getControlServiceExternal() == null || !((IMultiLinkServiceExternal) ServiceManager.getService(IMultiLinkServiceExternal.class)).getControlServiceExternal().LJIJ()) && !z) {
            if (i == 4) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("call unLoadOtherWidget mode = ");
                sb2.append(i);
                sb2.append(", mCurrentMode = ");
                sb2.append(this.n);
                C0Q4F.LJ("LinkMultiControlWidget", StringBuilderCache.release(sb2));
                if (C270180Abd.LIZ(this.n, 2)) {
                    if (this.l) {
                        this.b = (InteractAudienceAnchorWidget) this.f1436m.n(0, "pk_switch");
                    } else {
                        this.c = (InteractAudienceGuestWidget) this.f1436m.n(1, "pk_switch");
                    }
                    C0C58.LJIIL().LJIILIIL(Boolean.TRUE);
                } else if (C270180Abd.LIZ(this.n, 32)) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(4);
                    C0C5M c0c5m = new C0C5M(8, arrayList, 7);
                    if (C309360Bxj.LJFF() != null && C309360Bxj.LJFF().LLIIZ() != null && C309360Bxj.LJFF().LLIIZ().getValue() != null) {
                        C309360Bxj.LJFF().LLIIZ().getValue().gj(c0c5m);
                    }
                    if (this.l) {
                        VideoRoomPreApplyLinkUtils.INSTANCE.setRecoveryDynamicVideoTalkAfterFinishPK(true);
                        LifecycleOwner lifecycleOwnerN = this.f1436m.n(5, "pk_switch");
                        if (lifecycleOwnerN instanceof C0C5Q) {
                            this.f = (C0C5Q) lifecycleOwnerN;
                        }
                        C0C5Q c0c5q = this.f;
                        if (c0c5q != null) {
                            c0c5q.setSource("pk_switch");
                        }
                        this.u.LJI(1.0f, R.drawable.__res_0x7f087291, R.drawable.__res_0x7f087291);
                        if (((IInteractService) ServiceManager.getService(IInteractService.class)).dynamicFromAudience()) {
                            Oh();
                            Hh(Boolean.valueOf(C07P4.LJFF(this.dataCenter)).booleanValue());
                        } else if (C302690Bmy.LJFF(this.dataCenter)) {
                            Ah();
                        } else if (Qh()) {
                            C078V c078vLJFF = C1673506aA.LJFF();
                            ToolbarButton toolbarButton = ToolbarButton.TEAM_FIGHT;
                            c078vLJFF.LIZIZ(toolbarButton.extended(), this.w);
                            C1673506aA.LJFF().LIZ(toolbarButton.extended());
                            C1673506aA.LJFF().LJ(ToolbarButton.PK.extended());
                            this.f.uc(this.w);
                        }
                    } else {
                        this.u.LJI(1.0f, C0C6C.LIZ(), C0C6C.LIZ());
                        LifecycleOwner lifecycleOwnerN2 = this.f1436m.n(5, "pk_switch");
                        if (lifecycleOwnerN2 instanceof C0C5K) {
                            this.g = (C0C5K) lifecycleOwnerN2;
                        }
                        C0C5K c0c5k = this.g;
                        if (c0c5k != null) {
                            c0c5k.setSource("pk_switch");
                            this.g.a9(this.u);
                        }
                    }
                }
                Jh();
                return;
            }
            if (i != 64) {
                return;
            }
            if (!this.l && Kg()) {
                Lh("anchor linkmic finish", true);
                Jh();
            }
            if (!this.l) {
                return;
            }
            String preMessageNumberDotCount = VideoRoomPreApplyLinkUtils.INSTANCE.getPreMessageNumberDotCount();
            if (TextUtils.isEmpty(preMessageNumberDotCount) || (dataCenter = this.dataCenter) == null) {
                return;
            }
            dataCenter.lambda$put$1("data_video_talk_dot_with_number_show", preMessageNumberDotCount);
        }
    }

    @Override // X.C0C3E
    public final void y9(int i, boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("switchOtherMode targetMode=");
        sb.append(i);
        sb.append(" mCurrentMode=");
        sb.append(this.n);
        sb.append(" isInclusive=");
        sb.append(wh(i, z));
        ALogger.w("ttlive_link", StringBuilderCache.release(sb));
        if (!wh(i, z)) {
            x(this.n);
        }
        if (this.l) {
            C078V c078vLJFF = C1673506aA.LJFF();
            ToolbarButton toolbarButton = ToolbarButton.INTERACTION;
            c078vLJFF.LIZ(toolbarButton.extended());
            if (new SSettingKey<Boolean>() { // from class: X.0C5b
                {
                    Boolean bool = Boolean.TRUE;
                }
            }.getValue().booleanValue() && Rh()) {
                C1673506aA.LJFF().LJ(toolbarButton.extended());
            }
            this.u.LJI(1.0f, R.drawable.__res_0x7f0868b9, R.drawable.__res_0x7f0868b9);
        } else if (!C270180Abd.LIZ(this.n, 2)) {
            if (!C0Q6W.LJJIIJZLJL()) {
                C1673506aA.LJFF().LJ(ToolbarButton.INTERACTION.extended());
            }
            Lg(0);
        } else {
            if (!C0Q6W.LJJIIJZLJL()) {
                C1673506aA.LJFF().LIZ(ToolbarButton.INTERACTION.extended());
            }
            this.u.LJI(1.0f, C0C6C.LIZ(), C0C6C.LIZ());
        }
        DataCenter dataCenter = this.dataCenter;
        Boolean bool = Boolean.TRUE;
        dataCenter.lambda$put$1("live_common_input_dialog_dismiss", bool);
        this.dataCenter.lambda$put$1("cmd_dismiss_digit_avatar_recogntion_mode_dialog", bool);
        if (i == 4) {
            if (this.l) {
                InteractAudienceAnchorWidget interactAudienceAnchorWidget = this.b;
                if (interactAudienceAnchorWidget != null) {
                    this.n = 2 | this.n;
                    if (interactAudienceAnchorWidget.isEngineOn() && !((C307070Bu2) ((IInteractService) ServiceManager.getService(IInteractService.class)).getInteractAudienceService()).LJJIJL()) {
                        this.b.LJJZZIII();
                    }
                    this.f1436m.LLILLIZIL(this.b);
                    this.b = null;
                }
                if (this.f != null) {
                    ((IInteractService) ServiceManager.getService(IInteractService.class)).getVideoTalkService().LJJIIZ();
                    this.n |= 32;
                    boolean zIsRealHasAudienceBeforePk = ((IMultiPkAudienceLinkOutService) ServiceManager.getService(IMultiPkAudienceLinkOutService.class)).isRealHasAudienceBeforePk();
                    if (this.f.isEngineOn() && !zIsRealHasAudienceBeforePk) {
                        this.f.LJJZZIII();
                    }
                    this.f1436m.LLILLIZIL(this.f.getWidget());
                    this.f = null;
                }
                this.u.LJI(1.0f, R.drawable.__res_0x7f086a30, R.drawable.__res_0x7f086a31);
            } else {
                InteractAudienceGuestWidget interactAudienceGuestWidget = this.c;
                if (interactAudienceGuestWidget == null) {
                    if (this.g != null) {
                        this.n |= 32;
                        this.f1436m.LLILLIZIL(this.g.getWidget());
                        this.g = null;
                    } else if (Kg()) {
                        Lh("pk widget load", true);
                    } else if (!C0Q6W.LJJIIJZLJL()) {
                        C1673506aA.LJFF().LJ(ToolbarButton.INTERACTION.extended());
                    }
                } else {
                    this.n |= 2;
                    this.f1436m.LLILLIZIL(interactAudienceGuestWidget);
                    this.c = null;
                }
                if (!C0Q6W.LJJIIJZLJL()) {
                    C1673506aA.LJFF().LIZ(ToolbarButton.INTERACTION.extended());
                }
            }
        } else if (i == 64) {
            InteractAudienceAnchorWidget interactAudienceAnchorWidget2 = this.b;
            if (interactAudienceAnchorWidget2 != null && interactAudienceAnchorWidget2.isEngineOn()) {
                this.b.LJJZZIII();
            }
            C0C5Q c0c5q = this.f;
            if (c0c5q != null) {
                if (c0c5q.isEngineOn()) {
                    this.f.LJJZZIII();
                }
                InterfaceC309910Byc.n2.getClass();
                if (C313420CAf.LIZ() != null) {
                    C313420CAf.LIZ().finishVideoTalk("switchMultiAnchorMode");
                }
            }
            if (this.l) {
                this.dataCenter.lambda$put$1("data_video_talk_dot_with_number_show", "");
                this.u.LJI(0.34f, R.drawable.__res_0x7f0868b9, R.drawable.__res_0x7f0868b9);
                if (Rh()) {
                    this.v.setAlpha(0.34f);
                }
            } else {
                this.u.LJI(0.34f, R.drawable.__res_0x7f0868b6, R.drawable.__res_0x7f0868b6);
            }
        }
        Dh(i);
    }

    @Override // X.C0C3E
    public final void mh(int i, String str) {
        IRoom iRoom;
        if (!isViewValid()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("switchMode ");
        sb.append(i);
        sb.append(" ");
        sb.append(C270180Abd.LIZ(this.n, i));
        sb.append(" source=");
        sb.append(str);
        ALogger.e("ttlive_link", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("currentMode = ");
        sb2.append(this.n);
        sb2.append(", targetMode = ");
        sb2.append(i);
        sb2.append(" ");
        sb2.append(C270180Abd.LIZ(this.n, i));
        sb2.append(" source=");
        sb2.append(str);
        sb2.append(", currControlWidget = ");
        sb2.append(this);
        C0Q4F.LJ("LinkMultiControlWidget#switchMode", StringBuilderCache.release(sb2));
        if (C270180Abd.LIZ(this.n, i)) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("duplicate switchMode ");
            sb3.append(this.n);
            sb3.append(" target=");
            sb3.append(i);
            ALogger.i("ktv", StringBuilderCache.release(sb3));
            return;
        }
        boolean z = true;
        if (C0Q6W.LIZLLL() == 1 && (i == 2 || i == 8 || i == 32)) {
            NewPluginType newPluginType = NewPluginType.LiveResource;
            if (!newPluginType.isInstalled()) {
                if (C0C7J.LIZ.getValue().enableMemoryLeakOpt()) {
                    newPluginType.checkInstall(C1621630sBy.LJI(), "interact", (InterfaceC2270621DnN) C02OF.LIZ(this.Q), false);
                } else {
                    newPluginType.checkInstall(this.context, "interact", (InterfaceC2270621DnN) C02OF.LIZ(this.Q), false);
                }
            }
        }
        if (this.l) {
            C1673506aA.LJFF().LIZ(ToolbarButton.INTERACTION.extended());
            this.u.LJI(1.0f, R.drawable.__res_0x7f0868b9, R.drawable.__res_0x7f0868b9);
        } else if (!C270180Abd.LIZ(this.n, 2)) {
            if (!C0Q6W.LJJIIJZLJL()) {
                C1673506aA.LJFF().LJ(ToolbarButton.INTERACTION.extended());
            }
            Lg(0);
        } else {
            if (!C0Q6W.LJJIIJZLJL()) {
                C1673506aA.LJFF().LIZ(ToolbarButton.INTERACTION.extended());
            }
            this.u.LJI(1.0f, C0C6C.LIZ(), C0C6C.LIZ());
        }
        if (C0C6S.LIZIZ()) {
            zh();
        }
        if (C307670Bv0.LIZ.getValue().booleanValue() && this.dataCenter != null && (iRoom = this.j) != null && iRoom.getLinkerDetail() != null && this.j.getLinkerDetail().getPlayModes() != null && this.j.getLinkerDetail().getPlayModes().size() > 0) {
            this.dataCenter.lambda$put$1("key_order_song_first_load", Boolean.valueOf(this.j.getLinkerDetail().getPlayModes().contains(19L)));
        }
        this.n |= i;
        if (this.dataCenter != null) {
            this.dataCenter.lambda$put$1("data_link_state", Integer.valueOf(((IMultiLinkServiceExternal) ServiceManager.getService(IMultiLinkServiceExternal.class)).getControlServiceExternal().LIZJ() | this.n));
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("target: ");
        sb4.append(i);
        sb4.append(" ,current:");
        sb4.append(this.n);
        C0C6Z.LIZIZ("switch", StringBuilderCache.release(sb4));
        int iLIZJ = ((IMultiLinkServiceExternal) ServiceManager.getService(IMultiLinkServiceExternal.class)).getControlServiceExternal().LIZJ();
        if (!C270180Abd.LIZ(iLIZJ, 4)) {
            ((IMultiLinkServiceExternal) ServiceManager.getService(IMultiLinkServiceExternal.class)).getControlServiceExternal().LJIIL(i);
        }
        if (i == 2) {
            if (this.l) {
                if (!C270180Abd.LIZ(iLIZJ, 4)) {
                    RxBus.LIZJ().LIZ(new C0C5T(1));
                    this.b = (InteractAudienceAnchorWidget) this.f1436m.n(0, str);
                }
            } else {
                if (!C270180Abd.LIZ(iLIZJ, 4)) {
                    RxBus.LIZJ().LIZ(new C0C5T(1));
                    this.c = (InteractAudienceGuestWidget) this.f1436m.n(1, str);
                }
                if (Rg()) {
                    this.u.LJI(1.0f, R.drawable.__res_0x7f0869de, R.drawable.__res_0x7f0869de);
                } else {
                    this.u.LJI(1.0f, C0C6C.LIZ(), C0C6C.LIZ());
                }
            }
            if (this.l || !C0Q6W.LJJIIJZLJL()) {
                C1673506aA.LJFF().LIZ(ToolbarButton.INTERACTION.extended());
            }
        } else if (i == 8) {
            if (this.l) {
                Object objN = this.f1436m.n(3, str);
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("anchor, targetMode == MODE_IN_ROOM_AUDIO_INTERACT, widget = ");
                sb5.append(objN);
                ALogger.e("ttlive_link", StringBuilderCache.release(sb5));
                if (objN instanceof C0C5W) {
                    this.d = (C0C5W) objN;
                }
                C0C5W c0c5w = this.d;
                if (c0c5w != null) {
                    c0c5w.LLILZIL(str);
                }
                if (xh()) {
                    C1673506aA.LJFF().LIZ(ToolbarButton.PK.extended());
                    C1673506aA.LJFF().LJJIIJZLJL(ToolbarButton.INTERACTION_SCENE.extended(), this.v);
                }
                if (this.l && C0Q6W.LJJIJIIJIL()) {
                    C1673506aA.LJFF().LIZIZ(ToolbarButton.TEAM_FIGHT.extended(), this.w);
                    C1673506aA.LJFF().LJJIIJZLJL(ToolbarButton.INTERACTION_SCENE.extended(), this.v);
                }
            } else {
                Object objN2 = this.f1436m.n(3, str);
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("guest, targetMode == MODE_IN_ROOM_AUDIO_INTERACT, widget = ");
                sb6.append(objN2);
                ALogger.e("ttlive_link", StringBuilderCache.release(sb6));
                if (objN2 instanceof C0C5S) {
                    this.e = (C0C5S) objN2;
                }
                C0C5S c0c5s = this.e;
                if (c0c5s != null) {
                    c0c5s.LLILZIL(str);
                }
                C0C57 c0c57 = this.i;
                if (c0c57 != null && c0c57.j) {
                    C0C62 c0c62LJFF = C309360Bxj.LJFF();
                    if (c0c62LJFF != null && c0c62LJFF.LJJ() != null && c0c62LJFF.LJJ().getValue() != null && c0c62LJFF.LJJ().getValue().LJJIII() != null) {
                        int i2 = c0c62LJFF.LJJ().getValue().LJJIII().LIZ;
                        int i3 = c0c62LJFF.LJJ().getValue().LJJIII().LIZIZ;
                        if (i2 == 5) {
                            if (xh()) {
                                ToastUtil.centerToast(R.string.__res_0x7f11a212);
                            } else {
                                ToastUtil.centerToast(R.string.__res_0x7f11a214);
                            }
                        } else if (i2 == 9) {
                            if (i3 == 61) {
                                ToastUtil.centerToast(R.string.__res_0x7f11a213);
                            } else if (i3 == 0) {
                                ToastUtil.centerToast(R.string.__res_0x7f11a215);
                            }
                        }
                    }
                    this.i.j = false;
                }
            }
            ALogger.i("ttlive_link", "load voice chat widget");
            Lg(this.n);
            if (this.l || !C0Q6W.LJJIIJZLJL()) {
                C1673506aA.LJFF().LJ(ToolbarButton.INTERACTION.extended());
            }
            if (Rh() && !xh()) {
                C1673506aA.LJFF().LIZIZ(ToolbarButton.INTERACTION_SCENE.extended(), this.v);
            }
        } else if (i == 32) {
            if (C309360Bxj.LJIIJ() != null && C309360Bxj.LJIIJ().LLFZ() != null && C309360Bxj.LJIIJ().LLFZ().booleanValue() && C309360Bxj.LJIIJ().LLJJIJIIJIL() != null && !C309360Bxj.LJIIJ().LLJJIJIIJIL().booleanValue() && !((Boolean) C0Q6W.s1.getValue(null, C0Q6W.LIZ[354])).booleanValue()) {
                this.u.qd(new C078Z(8));
                return;
            }
            if ((!str.equals("fast_init_mode") && !str.equals("syncRoom")) || !C0Q4F.LIZIZ() || this.j.getLinkMap() == null || !this.j.getLinkMap().containsKey(String.valueOf(1))) {
                z = false;
            }
            boolean zLIZ = C270180Abd.LIZ(iLIZJ, 4);
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("switchMode targetMode == MODE_VIDEO_TALK, source = ");
            sb7.append(str);
            sb7.append(", revCurrentMode = ");
            sb7.append(iLIZJ);
            sb7.append(", mCurrentMode = ");
            sb7.append(this.n);
            sb7.append(", linkMap = ");
            sb7.append(this.j.getLinkMap());
            sb7.append(", containPKWhenAttach = ");
            sb7.append(z);
            sb7.append(", revCurrentModeContainPK = ");
            sb7.append(zLIZ);
            C0Q4F.LJ("LinkMultiControlWidget", StringBuilderCache.release(sb7));
            if (!zLIZ && !z) {
                Pg("big_party", this.l);
                if (this.l) {
                    LifecycleOwner lifecycleOwnerN = this.f1436m.n(5, str);
                    if (lifecycleOwnerN instanceof C0C5Q) {
                        this.f = (C0C5Q) lifecycleOwnerN;
                    }
                    C0C5Q c0c5q = this.f;
                    if (c0c5q != null) {
                        c0c5q.setSource(str);
                    }
                    this.u.LJI(1.0f, R.drawable.__res_0x7f087291, R.drawable.__res_0x7f087291);
                    Bh();
                } else {
                    this.u.LJI(1.0f, C0C6C.LIZ(), C0C6C.LIZ());
                    LifecycleOwner lifecycleOwnerN2 = this.f1436m.n(5, str);
                    if (lifecycleOwnerN2 instanceof C0C5K) {
                        this.g = (C0C5K) lifecycleOwnerN2;
                    }
                    C0C5K c0c5k = this.g;
                    if (c0c5k != null) {
                        c0c5k.setSource(str);
                        this.g.a9(this.u);
                    }
                    C302950BnO c302950BnO = this.h;
                    if (c302950BnO != null) {
                        c302950BnO.Jg();
                    }
                }
                if (!C0Q6W.LJJIIJZLJL()) {
                    C1673506aA.LJFF().LIZ(ToolbarButton.INTERACTION.extended());
                }
                Jh();
            } else {
                if (this.l && ServiceManager.getService(IMultiPkAudienceLinkOutService.class) != null) {
                    ((IMultiPkAudienceLinkOutService) ServiceManager.getService(IMultiPkAudienceLinkOutService.class)).showInviteAndPermitDialog();
                }
                if (!this.l && !C0Q6W.LJJIIJZLJL()) {
                    C1673506aA.LJFF().LIZ(ToolbarButton.INTERACTION.extended());
                    return;
                }
                return;
            }
        } else if (this.l) {
            C1673506aA.LJFF().LIZ(ToolbarButton.INTERACTION.extended());
            this.u.LJI(1.0f, R.drawable.__res_0x7f0868b9, R.drawable.__res_0x7f0868b9);
        } else {
            if (!C0Q6W.LJJIIJZLJL()) {
                C1673506aA.LJFF().LJ(ToolbarButton.INTERACTION.extended());
            }
            Lg(0);
        }
        Dh(i);
        if (!this.l) {
            MultiLinkSeiIndicator multiLinkSeiIndicator = this.f1434J;
            if (multiLinkSeiIndicator.LIZ.isEnableLog()) {
                multiLinkSeiIndicator.LJI = i;
                multiLinkSeiIndicator.LJIIJ = System.currentTimeMillis();
                Disposable disposable = multiLinkSeiIndicator.LIZIZ;
                if (disposable != null) {
                    disposable.dispose();
                }
                Observable observableDelay = Observable.just(0).delay(multiLinkSeiIndicator.LIZ.getTimerDuration(), TimeUnit.MILLISECONDS);
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                multiLinkSeiIndicator.LIZIZ = observableDelay.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS111S0101000_6(multiLinkSeiIndicator, i, 7), 249));
            }
        }
    }

    @Override // X.C0C5B
    public final void Ou0(int i, int i2, List list) {
        this.H = new C0C5L(i, i2, list);
    }

    @Override // X.C0C3E
    public final void updateViewInLiveBg(String str, JsonObject jsonObject, C0C3W c0c3w) {
        this.f1435O.LIZIZ(str, jsonObject, c0c3w);
    }

    @Override // X.C0C3E
    public final void prepareInvite(long j, IBaseUser iBaseUser, String str) {
        if (this.i != null && iBaseUser != null) {
            TalkRoomLogUtils.LJJIIJ(-1, "anchor", iBaseUser.getIdString(), str);
            this.i.LJZI(j, iBaseUser, str);
        }
    }

    @Override // X.C0C3E
    public final void getUserWaitingInfo(final String str, final int i, final ILinkUserInfoCenter.IUserWaitingInfoCallback iUserWaitingInfoCallback) {
        final C0C57 c0c57 = this.i;
        if (c0c57 != null) {
            final long jCurrentTimeMillis = System.currentTimeMillis();
            ((InterfaceC1419010mvA) ((LinkApi) LiveClient.get().getService(LinkApi.class)).getUserWaitingInfo(c0c57.f.getId(), str, i).as(c0c57.autoDisposeWithTransformer())).LIZJ(new Consumer() { // from class: X.0AZP
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) throws JSONException {
                    String uids = str;
                    int i2 = i;
                    long j = jCurrentTimeMillis;
                    ILinkUserInfoCenter.IUserWaitingInfoCallback iUserWaitingInfoCallback2 = iUserWaitingInfoCallback;
                    ExtraResponse response = (ExtraResponse) obj;
                    TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
                    Intrinsics.checkNotNullParameter(uids, "uids");
                    Intrinsics.checkNotNullParameter(response, "response");
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("uids", uids);
                    jSONObject.put("waiting_list_type", i2);
                    TalkRoomBusinessFullLinkMonitor.LJJLIIIIJ(LinkMonitorData.GetWaitingUserInfoApiMonitorData, TalkRoomBusinessFullLinkMonitor.LJIIIZ(j), response.logId, jSONObject);
                    IWaitingListUser iWaitingListUser = null;
                    if (((WaitingUserList) response.LIZJ).getUsers() != null) {
                        for (IWaitingListUser iWaitingListUser2 : ((WaitingUserList) response.LIZJ).getUsers()) {
                            if (iWaitingListUser2 != null && iWaitingListUser2.getUserFlex() != null && iWaitingListUser2.getUserFlex().getIdString().equals(uids)) {
                                iWaitingListUser = iWaitingListUser2;
                            }
                        }
                    }
                    iUserWaitingInfoCallback2.onGetWaitingInfo(iWaitingListUser);
                }
            }, new Consumer() { // from class: X.0AZQ
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) throws JSONException {
                    C0C57 c0c572 = c0c57;
                    String uids = str;
                    int i2 = i;
                    long j = jCurrentTimeMillis;
                    ILinkUserInfoCenter.IUserWaitingInfoCallback iUserWaitingInfoCallback2 = iUserWaitingInfoCallback;
                    Throwable th = (Throwable) obj;
                    c0c572.getClass();
                    TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
                    Intrinsics.checkNotNullParameter(uids, "uids");
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("uids", uids);
                    jSONObject.put("waiting_list_type", i2);
                    TalkRoomBusinessFullLinkMonitor.LJJLI(LinkMonitorData.GetWaitingUserInfoApiMonitorData, TalkRoomBusinessFullLinkMonitor.LJIIIZ(j), th, jSONObject);
                    if (iUserWaitingInfoCallback2 != null) {
                        iUserWaitingInfoCallback2.onGetWaitingInfo(null);
                    }
                    ALogger.stacktrace(6, "ttlive_link", th.getStackTrace());
                    C0C57.LJJJJZ(th);
                }
            });
        }
    }

    /* JADX WARN: Type inference failed for: r0v22, types: [X.0C5g] */
    /* JADX WARN: Type inference failed for: r0v24, types: [X.0C5h] */
    public C0C5J(C0C5X c0c5x, ViewGroup viewGroup, Boolean bool) {
        this.f1436m = c0c5x;
        this.p = viewGroup;
        this.o = bool.booleanValue();
    }

    @Override // X.C0C3E
    public final void fastMatchJump(long j, String requestId, String matchType) {
        String str;
        Collection<ILinkPlayerInfoBridge> onlineUserList;
        String idString;
        String str2;
        MutableLiveData<Integer> mutableLiveData;
        Integer value;
        Map<String, String> map;
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(matchType, "matchType");
        Bundle bundle = new Bundle();
        ChatMatchViewModel chatMatchViewModel = (ChatMatchViewModel) C183P.LJ(ChatMatchViewModel.class, "ChatMatchWidget");
        ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
        if (filter != null && (map = filter.getMap()) != null) {
            str = map.get("enter_from_merge");
        } else {
            str = null;
        }
        if (LiveInfraPluginProperties.LIVE_ROOM_FIRST_FAST_MATCH.LIZ().booleanValue()) {
            ChatMatchWidget.r = true;
        } else {
            String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
            ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkUserInfoCenter();
            if (linkUserInfoCenter != null && (onlineUserList = linkUserInfoCenter.getOnlineUserList()) != null) {
                for (ILinkPlayerInfoBridge iLinkPlayerInfoBridge : onlineUserList) {
                    if (iLinkPlayerInfoBridge.getUser() != null) {
                        IBaseUser user = iLinkPlayerInfoBridge.getUser();
                        if (user != null) {
                            idString = user.getIdString();
                        } else {
                            idString = null;
                        }
                        if (Intrinsics.areEqual(idString, currentUserIdStr)) {
                            ChatMatchWidget.r = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkUserInfoCenter().G(((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr());
                            break;
                        }
                    }
                }
                ChatMatchWidget.r = true;
            } else {
                ChatMatchWidget.r = true;
            }
        }
        if (chatMatchViewModel != null && (mutableLiveData = chatMatchViewModel.i) != null && (value = mutableLiveData.getValue()) != null && value.intValue() == 1) {
            str2 = "shake";
        } else {
            str2 = "match";
        }
        bundle.putString("match_type", matchType);
        bundle.putString("enter_from_merge", "live_detail");
        bundle.putString("enter_method", str2);
        bundle.putString("request_id", requestId);
        if (C309430Bxq.LJIIL()) {
            str = "live_take_end";
        }
        bundle.putString("previous_page", str);
        C285720B1r c285720B1r = new C285720B1r(j, "live_detail", bundle);
        c285720B1r.LJIIIIZZ = "sourceJumpToOtherChatMatchVm";
        RxBus.LIZJ().LIZ(c285720B1r);
        IKtvService iKtvService = (IKtvService) ServiceManager.getService(IKtvService.class);
        if (iKtvService != null) {
            iKtvService.moveOrderedSongToOtherRoom(j);
        }
    }

    @Override // X.C0C3E
    public final void rh(int i, int i2, List<Integer> list) {
        C0C62 c0c62LJFF;
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ;
        C0CCE value;
        C0C5M c0c5mBj;
        if (this.l && (c0c62LJFF = C309360Bxj.LJFF()) != null && (interfaceC1702406epLLIIZ = c0c62LJFF.LLIIZ()) != null && (value = interfaceC1702406epLLIIZ.getValue()) != null && (c0c5mBj = value.bj()) != null && c0c5mBj.LIZJ == 63) {
            Bh();
        }
        VideoTalkAudienceUtils videoTalkAudienceUtils = VideoTalkAudienceUtils.INSTANCE;
        if (videoTalkAudienceUtils.checkNeedRestVideoTalkRoomEntrance(i, i2, list) && this.l && (((IInteractService) ServiceManager.getService(IInteractService.class)).dynamicFromAudience() || C302690Bmy.LJII(this.dataCenter))) {
            Oh();
            ((IInteractService) ServiceManager.getService(IInteractService.class)).setDynamicFromAudience(false);
            C078V c078vLJFF = C1673506aA.LJFF();
            ToolbarButton toolbarButton = ToolbarButton.PK;
            c078vLJFF.LJ(toolbarButton.extended());
            if (C302690Bmy.LJFF(this.dataCenter)) {
                Ah();
            } else if (Qh()) {
                C078V c078vLJFF2 = C1673506aA.LJFF();
                ToolbarButton toolbarButton2 = ToolbarButton.TEAM_FIGHT;
                c078vLJFF2.LIZIZ(toolbarButton2.extended(), this.w);
                C1673506aA.LJFF().LIZ(toolbarButton2.extended());
                C1673506aA.LJFF().LJ(toolbarButton.extended());
                this.f.uc(this.w);
            }
        }
        if (this.l && ((IInteractService) ServiceManager.getService(IInteractService.class)).dynamicFromAudience() && !C302690Bmy.LIZLLL(this.dataCenter)) {
            Oh();
            if (videoTalkAudienceUtils.audienceShouldShowTeamFightIcon(i, i2)) {
                C078V c078vLJFF3 = C1673506aA.LJFF();
                ToolbarButton toolbarButton3 = ToolbarButton.PK;
                c078vLJFF3.LJ(toolbarButton3.extended());
                if (C302690Bmy.LJ(this.dataCenter)) {
                    Ah();
                    return;
                }
                if (!Qh()) {
                    return;
                }
                C078V c078vLJFF4 = C1673506aA.LJFF();
                ToolbarButton toolbarButton4 = ToolbarButton.TEAM_FIGHT;
                c078vLJFF4.LIZIZ(toolbarButton4.extended(), this.w);
                C1673506aA.LJFF().LIZ(toolbarButton4.extended());
                C1673506aA.LJFF().LJ(toolbarButton3.extended());
                this.f.uc(this.w);
                return;
            }
            C1673506aA.LJFF().LIZ(ToolbarButton.PK.extended());
            C1673506aA.LJFF().LJ(ToolbarButton.TEAM_FIGHT.extended());
            C1673506aA.LJFF().LJ(ToolbarButton.MULTI_SCENE_GAME_PLAY.extended());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0495  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x02dd  */
    @Override // X.C0C3E
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateLinkMicStatus(X.C668030Q2c r17, X.C0C3W r18, X.InterfaceC945780abt r19) throws org.json.JSONException, android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1309
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0C5J.updateLinkMicStatus(X.0Q2c, X.0C3W, X.0abt):void");
    }

    @Override // X.C0C3E
    public final void nh(int i, int i2, int i3, String str) {
        C0C5W c0c5w = this.d;
        if (c0c5w != null) {
            c0c5w.Y3(i, i2, i3, str);
        }
    }

    @Override // X.C0C3E
    public final void jh(int i, long j, String str, String str2) {
        C0C57 c0c57 = this.i;
        if (c0c57 != null) {
            c0c57.LJJJLL(i, j, str, str2);
        }
    }

    @Override // X.C0C3E
    public final void hh(String str, int i, int i2, DialogInterface.OnDismissListener onDismissListener) {
        if (this.isViewValid && C0C8B.LIZ() != null) {
            C0C8B.LIZ().Oi1(this.context, this.dataCenter, i2, str, i, this.j, this);
            if (onDismissListener != null) {
                C0C8B.LIZ().setOnDismissListener(onDismissListener);
            }
        }
    }

    @Override // X.C0C3E
    public final void Og(int i, int i2, String str, boolean z) {
        List<Integer> list;
        C0CCE value;
        C0C5M c0c5mLJJIII;
        if (z) {
            C0C57 c0c57 = this.i;
            if (c0c57 != null) {
                c0c57.LJJJJL(0, i2, i, 0, "", false, false, false, false);
                return;
            }
            return;
        }
        C307130Bu8.e.getClass();
        if (C307120Bu7.LJII()) {
            ToastUtil.centerToast(R.string.__res_0x7f11b0a8);
            return;
        }
        InterfaceC309910Byc.n2.getClass();
        InterfaceC309910Byc interfaceC309910BycLIZ = C313420CAf.LIZ();
        if (interfaceC309910BycLIZ != null && interfaceC309910BycLIZ.isLinkCasting()) {
            ToastUtil.centerToast(R.string.__res_0x7f11b0a7);
            return;
        }
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ = C309360Bxj.LJFF().LLIIZ();
        if (interfaceC1702406epLLIIZ != null && (value = interfaceC1702406epLLIIZ.getValue()) != null && (c0c5mLJJIII = value.LJJIII()) != null) {
            list = c0c5mLJJIII.LIZIZ;
        } else {
            list = null;
        }
        if (LinkMicPlayMode.haveCPositionPlayModeVideo(list)) {
            ToastUtil.centerToast(R.string.__res_0x7f11b0a5);
            return;
        }
        C306480Bt5.h.getClass();
        C0C5O c0c5oLJ = C306470Bt4.LJ();
        if (c0c5oLJ != null && !c0c5oLJ.LJIILJJIL(i2)) {
            return;
        }
        if (C0BVB.LIZ()) {
            ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f118e52));
            return;
        }
        if (LinkPanelUtilKt.LJJIII()) {
            ToastUtil.centerToast(R.string.__res_0x7f11b0ee);
            return;
        }
        LinkRoomFightContext.i.getClass();
        if (C308710Bwg.LIZLLL()) {
            ToastUtil.centerToast(R.string.__res_0x7f119faa);
            return;
        }
        C0C5Q c0c5q = this.f;
        if (c0c5q != null) {
            c0c5q.LLIIZ(i, Integer.valueOf(i2), str);
            return;
        }
        C0C5K c0c5k = this.g;
        if (c0c5k == null) {
            return;
        }
        c0c5k.LLF(i, Integer.valueOf(i2), str, Boolean.FALSE);
    }

    @Override // X.C0C3E
    public final void fh(int i, int i2, int i3, String str, int i4, boolean z) {
        if (z) {
            C0C57 c0c57 = this.i;
            if (c0c57 != null) {
                c0c57.mDataCenter.lambda$put$1("data_voice_chat_room_shoot_way", "switch_layout");
                c0c57.LJJJJL(0, i3, 5, i4, "", true, false, false, false);
                return;
            }
            return;
        }
        if (this.d == null) {
            return;
        }
        this.dataCenter.lambda$put$1("data_voice_chat_room_shoot_way", "switch_layout");
        this.d.Y3(i, i2, i3, str);
    }
}
