package X;

import X.C04YG;
import X.C06W1;
import X.C079C;
import X.C1394005Qx;
import X.C1430680nDz;
import X.C1461850o2G;
import X.C1461910o2M;
import X.C1467750oBm;
import X.C1635900sYz;
import X.C268930AZc;
import X.C639220OvV;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1162704Zy;
import X.InterfaceC639290Ovc;
import Y.AConsumerS117S0100000_30;
import Y.AOSubscribeS37S1000000_22;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.Surface;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService;
import com.bytedance.android.live.broadcast.api.model.OpenPlatformMgInfoModel;
import com.bytedance.android.live.broadcast.api.model.PreviewSourceParam;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.openplatform.api.constant.LaunchParamConstant$Scene;
import com.bytedance.android.live.openplatform.api.utils.SchemaInfo;
import com.bytedance.android.live.openplatform.impl.base.utils.KtExtensionKt;
import com.bytedance.android.live.openplatform.impl.minigameanchor.applog.AnchorMiniGameAppLogContextService;
import com.bytedance.android.live.openplatform.impl.minigameanchor.cast.LiveMgCastContextService;
import com.bytedance.android.live.openplatform.impl.minigameanchor.cast.MiniGameSingleCastStream;
import com.bytedance.android.live.openplatform.impl.minigameanchor.explaincard.AnchorExplainCardContextService;
import com.bytedance.android.live.openplatform.impl.minigameanchor.jsb.MiniGameCommonJsbContextService;
import com.bytedance.android.live.openplatform.impl.minigameanchor.mount.LiveMgMountContextService;
import com.bytedance.android.live.pushstream.IPushStreamService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.depend.livead.ILiveMiniAppService;
import com.bytedance.android.livehostapi.business.depend.livead.IMiddlewareLiveMiniAppService;
import com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_SCREEN_RECORD_MINIGAME_CATEGORY_ID;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.ToolbarComponentCheckManager;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarComponentCheckInterface;
import com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarMatchInterface;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.avframework.livestreamv2.IInputVideoStream;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.wrds.IWRDSMessageManager;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0nue, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1457130nue extends C068O {
    public C1467880oBz b;

    @Override // X.C068O, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        C1467880oBz c1467880oBz = this.b;
        if (c1467880oBz != null) {
            c1467880oBz.LIZ(Lifecycle.Event.ON_DESTROY);
        }
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [X.0oBz] */
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        super.onCreate();
        if (this.context == null) {
            return;
        }
        final Context context = this.context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        final DataCenter dataCenter = this.dataCenter;
        final ViewGroup viewGroup = this.containerView;
        this.b = new AbstractC1467670oBe(context, viewGroup, dataCenter) { // from class: X.0oBz
            public final boolean n;

            @Override // com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext
            public final boolean LJ() {
                return this.n;
            }

            @Override // X.AbstractC1467670oBe, com.bytedance.android.live.openplatform.impl.minigamecommon.context.MiniGameContext, com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext
            public final void LJFF() {
                OpenPlatformMgInfoModel openPlatformMg;
                InterfaceC1162704Zy<OpenPlatformMgInfoModel> interfaceC1162704ZyEl1;
                OpenPlatformMgInfoModel value;
                String taskId;
                String taskSource;
                InterfaceC1162704Zy<OpenPlatformMgInfoModel> interfaceC1162704ZyEl12;
                InterfaceC1702406ep<PreviewSourceParam> interfaceC1702406epRo1;
                PreviewSourceParam value2;
                super.LJFF();
                C268930AZc.LIZJ("LiveAnchorMiniGameContext", "onCreate");
                RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.c, 0L, 2);
                String appId = null;
                if (roomContextLIZLLL != null && (interfaceC1702406epRo1 = roomContextLIZLLL.ro1()) != null && (value2 = interfaceC1702406epRo1.getValue()) != null) {
                    openPlatformMg = value2.getOpenPlatformMg();
                } else {
                    openPlatformMg = null;
                }
                C1461850o2G.o.getClass();
                C1461850o2G c1461850o2GLIZ = C1461910o2M.LIZ();
                if (c1461850o2GLIZ != null && (interfaceC1162704ZyEl12 = c1461850o2GLIZ.el1()) != null) {
                    interfaceC1162704ZyEl12.setValue(openPlatformMg);
                }
                final LiveMgMountContextService liveMgMountContextService = (LiveMgMountContextService) LIZIZ(LiveMgMountContextService.class);
                Lazy lazy = ToolbarComponentCheckManager.LIZ;
                ToolbarComponentCheckManager.LJ(liveMgMountContextService.getOpenPlatformContext().c, C18537077s.LJ, new ToolbarComponentCheckInterface() { // from class: X.0oBy
                    @Override // com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarComponentCheckInterface
                    public final boolean LIZ(ToolbarMatchInterface model, Function0<Unit> loadButton, Function1<? super String, Unit> stopLoadCallback) {
                        InterfaceC1162704Zy<OpenPlatformMgInfoModel> interfaceC1162704ZyEl13;
                        OpenPlatformMgInfoModel value3;
                        String appId2;
                        Long lLIZ;
                        C1445830ncQ c1445830ncQ;
                        Intrinsics.checkNotNullParameter(model, "model");
                        Intrinsics.checkNotNullParameter(loadButton, "loadButton");
                        Intrinsics.checkNotNullParameter(stopLoadCallback, "stopLoadCallback");
                        String componentExtra = model.getComponentExtra();
                        if (model.getSource() == 1) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("candy toolbar message from IM message, extras: ");
                            sb.append(componentExtra);
                            C268930AZc.LIZJ("LiveMgMountContextService", StringBuilderCache.release(sb));
                            if (!C1673506aA.LJFF().LJIJJLI(ToolbarButton.LITTLE_GAME)) {
                                loadButton.invoke();
                                ((AnchorMiniGameAppLogContextService) liveMgMountContextService.getOpenPlatformContext().LIZIZ(AnchorMiniGameAppLogContextService.class)).reportLiveRoomMgAppLog("livesdk_anchor_micro_game_show", null);
                                Room room = liveMgMountContextService.getOpenPlatformContext().g;
                                if (room != null && (c1445830ncQ = room.gameCategoryInfo) != null) {
                                    lLIZ = c1445830ncQ.LIZ();
                                } else {
                                    lLIZ = null;
                                }
                                if (Intrinsics.areEqual(lLIZ, LiveConfigSettingKeysCollection$LIVE_SCREEN_RECORD_MINIGAME_CATEGORY_ID.INSTANCE.getValue())) {
                                    AnchorMiniGameAppLogContextService anchorMiniGameAppLogContextService = (AnchorMiniGameAppLogContextService) liveMgMountContextService.getOpenPlatformContext().LIZIZ(AnchorMiniGameAppLogContextService.class);
                                    HashMap<String, String> map = new HashMap<>();
                                    map.put("launch_from", "live");
                                    map.put(Scene.SCENE_SERVICE, LaunchParamConstant$Scene.LIZIZ);
                                    map.put("location", "anchor_game_live_btn");
                                    anchorMiniGameAppLogContextService.reportLiveRoomMgAppLog("mp_show", map);
                                }
                            }
                            LiveMgMountContextService liveMgMountContextService2 = liveMgMountContextService;
                            liveMgMountContextService2.c = true;
                            liveMgMountContextService2.LJIIJ(true);
                            ((AnchorExplainCardContextService) liveMgMountContextService.getOpenPlatformContext().LIZIZ(AnchorExplainCardContextService.class)).b = true;
                            liveMgMountContextService.getClass();
                            C1461850o2G.o.getClass();
                            C1461850o2G c1461850o2GLIZ2 = C1461910o2M.LIZ();
                            if (c1461850o2GLIZ2 != null && (interfaceC1162704ZyEl13 = c1461850o2GLIZ2.el1()) != null && (value3 = interfaceC1162704ZyEl13.getValue()) != null && (appId2 = value3.getAppId()) != null && appId2.length() > 0) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("sslocal://");
                                sb2.append(SchemaInfo.Host.MICROGAME);
                                sb2.append("?app_id=");
                                sb2.append(appId2);
                                Observable observableSubscribeOn = Observable.create(new AOSubscribeS37S1000000_22(StringBuilderCache.release(sb2), 3)).subscribeOn(Schedulers.io());
                                Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
                                KtExtensionKt.LJFF(observableSubscribeOn, null);
                            }
                        }
                        return true;
                    }
                });
                C1461850o2G c1461850o2GLIZ2 = C1461910o2M.LIZ();
                if (c1461850o2GLIZ2 != null && (interfaceC1162704ZyEl1 = c1461850o2GLIZ2.el1()) != null && (value = interfaceC1162704ZyEl1.getValue()) != null && (taskId = value.getTaskId()) != null && !StringsKt__StringsKt.isBlank(taskId)) {
                    if (value != null) {
                        taskSource = value.getTaskSource();
                    } else {
                        taskSource = null;
                    }
                    if (Intrinsics.areEqual(taskSource, "pop")) {
                        C268930AZc.LIZJ("LiveAnchorMiniGameContext", "start mount minigame");
                        LiveMgMountContextService liveMgMountContextService2 = (LiveMgMountContextService) LIZIZ(LiveMgMountContextService.class);
                        if (value != null) {
                            appId = value.getAppId();
                        }
                        LiveMgMountContextService.LJIIIIZZ(liveMgMountContextService2, taskId, appId);
                        return;
                    }
                    return;
                }
                C268930AZc.LIZJ("LiveAnchorMiniGameContext", "task id is null or blank, can not start mount minigame");
                C1673506aA.LJFF().LJ(ToolbarButton.LITTLE_GAME.extended());
            }

            @Override // com.bytedance.android.live.openplatform.impl.minigamecommon.context.MiniGameContext
            public final void LJIIIZ(InterfaceC1459970nzE instance) {
                Intrinsics.checkNotNullParameter(instance, "instance");
                super.LJIIIZ(instance);
                ((C1467830oBu) LIZIZ(C1467830oBu.class)).LJIIIIZZ("on_live_biz_resume_cast", new AbstractC1468040oCF(this) { // from class: X.0oC4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(this);
                        Intrinsics.checkNotNullParameter(this, "miniGameContext");
                    }

                    @Override // X.InterfaceC2350361Gsh
                    public final Bundle LIZ(Bundle bundle) {
                        String appId;
                        final LiveMgCastContextService liveMgCastContextService = (LiveMgCastContextService) this.LIZ.LIZIZ(LiveMgCastContextService.class);
                        if (liveMgCastContextService.LJIIIIZZ()) {
                            InterfaceC1459970nzE interfaceC1459970nzE = this.LIZ.j;
                            if (interfaceC1459970nzE == null || (appId = interfaceC1459970nzE.getAppId()) == null) {
                                appId = "";
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("resumeLiveCast appId: ");
                            sb.append(appId);
                            C268930AZc.LIZJ("LiveMgCastContextService", StringBuilderCache.release(sb));
                            GlobalHandler.LIZIZ().post(new Runnable() { // from class: X.0nuN
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    InterfaceC1162204Zt<Boolean> interfaceC1162204ZtIsCasting;
                                    InterfaceC1162204Zt<Boolean> interfaceC1162204ZtBl1;
                                    int i;
                                    InterfaceC639450Ovs interfaceC639450Ovs;
                                    RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                                    if (roomContextLIZLLL != null && (interfaceC1162204ZtIsCasting = roomContextLIZLLL.isCasting()) != null && interfaceC1162204ZtIsCasting.getValue().booleanValue()) {
                                        LiveMgCastContextService liveMgCastContextService2 = liveMgCastContextService;
                                        if (liveMgCastContextService2.g) {
                                            liveMgCastContextService2.g = false;
                                            ((IMiddlewareBroadcastService) ServiceManager.LJIIJ(IBroadcastService.class)).resumeCast(0);
                                            C1461850o2G.o.getClass();
                                            C1461850o2G c1461850o2GLIZ = C1461910o2M.LIZ();
                                            if (c1461850o2GLIZ != null && (interfaceC1162204ZtBl1 = c1461850o2GLIZ.bl1()) != null && Intrinsics.areEqual(interfaceC1162204ZtBl1.getValue(), Boolean.TRUE) && liveMgCastContextService.h) {
                                                PluginProperty<Integer> pluginProperty = LivePluginProperties.KEY_LIVE_CAMERA_TYPE;
                                                pluginProperty.getClass();
                                                Integer num = (Integer) C289870BHq.LIZIZ(pluginProperty);
                                                if (num != null && num.intValue() == 1) {
                                                    i = 90;
                                                } else {
                                                    i = 270;
                                                }
                                                MiniGameSingleCastStream miniGameSingleCastStream = liveMgCastContextService.a;
                                                if (miniGameSingleCastStream != null && (interfaceC639450Ovs = miniGameSingleCastStream.LJIIJ) != null) {
                                                    interfaceC639450Ovs.LLF(i);
                                                }
                                            }
                                        }
                                    }
                                }
                            });
                        }
                        return null;
                    }
                });
                ((C1467830oBu) LIZIZ(C1467830oBu.class)).LJIIIIZZ("on_live_biz_pause_cast", new AbstractC1468040oCF(this) { // from class: X.0oC3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(this);
                        Intrinsics.checkNotNullParameter(this, "miniGameContext");
                    }

                    @Override // X.InterfaceC2350361Gsh
                    public final Bundle LIZ(Bundle bundle) {
                        String string;
                        String appId;
                        if (bundle != null) {
                            string = bundle.getString("exit_reason");
                        } else {
                            string = null;
                        }
                        final LiveMgCastContextService liveMgCastContextService = (LiveMgCastContextService) this.LIZ.LIZIZ(LiveMgCastContextService.class);
                        if (liveMgCastContextService.LJIIIIZZ()) {
                            InterfaceC1459970nzE interfaceC1459970nzE = this.LIZ.j;
                            if (interfaceC1459970nzE == null || (appId = interfaceC1459970nzE.getAppId()) == null) {
                                appId = "";
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("pauseLiveCast appId: ");
                            sb.append(appId);
                            sb.append(", reason:");
                            sb.append(string);
                            C268930AZc.LIZJ("LiveMgCastContextService", StringBuilderCache.release(sb));
                            GlobalHandler.LIZIZ().post(new Runnable() { // from class: com.bytedance.android.live.openplatform.impl.minigameanchor.cast.LiveMgCastContextService$pauseLiveCast$1
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    InterfaceC1162204Zt<Boolean> interfaceC1162204ZtIsCasting;
                                    InterfaceC1162304Zu interfaceC1162304Zu;
                                    Integer num;
                                    InterfaceC1162304Zu interfaceC1162304Zu2;
                                    InterfaceC1162304Zu interfaceC1162304Zu3;
                                    InterfaceC1162304Zu interfaceC1162304Zu4;
                                    InterfaceC1162204Zt<Room> room;
                                    Room value;
                                    LiveMgCastContextService liveMgCastContextService2 = liveMgCastContextService;
                                    liveMgCastContextService2.g = true;
                                    liveMgCastContextService2.LJIIL();
                                    C04YG c04yg = RoomContext.R9;
                                    IRoom iRoomLJ = null;
                                    long roomId = 0;
                                    RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3);
                                    int iIntValue = 0;
                                    if (roomContextLIZLLL != null && (interfaceC1162204ZtIsCasting = roomContextLIZLLL.isCasting()) != null && interfaceC1162204ZtIsCasting.getValue().booleanValue()) {
                                        RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
                                        if (roomContextLIZLLL2 != null && (room = roomContextLIZLLL2.getRoom()) != null && (value = room.getValue()) != null) {
                                            roomId = value.getRoomId();
                                        }
                                        if (!liveMgCastContextService.e.contains(Long.valueOf(roomId))) {
                                            liveMgCastContextService.e.add(Long.valueOf(roomId));
                                            ToastUtil.centerToast("观众仍会看到你的游戏画面");
                                        }
                                        IMiddlewareLiveMiniAppService iMiddlewareLiveMiniAppService = (IMiddlewareLiveMiniAppService) ServiceManager.getService(ILiveMiniAppService.class);
                                        if (iMiddlewareLiveMiniAppService != null && !iMiddlewareLiveMiniAppService.getMiniAppActivityState()) {
                                            C1461850o2G.o.getClass();
                                            C1461850o2G c1461850o2GLIZ = C1461910o2M.LIZ();
                                            if (c1461850o2GLIZ != null && (interfaceC1162304Zu3 = (InterfaceC1162304Zu) c1461850o2GLIZ.l.LIZ(c1461850o2GLIZ, C1461850o2G.p[9])) != null && ((Boolean) interfaceC1162304Zu3.getValue()).booleanValue()) {
                                                C1461850o2G c1461850o2GLIZ2 = C1461910o2M.LIZ();
                                                if (c1461850o2GLIZ2 != null && (interfaceC1162304Zu4 = (InterfaceC1162304Zu) c1461850o2GLIZ2.l.LIZ(c1461850o2GLIZ2, C1461850o2G.p[9])) != null) {
                                                    interfaceC1162304Zu4.setValue(Boolean.FALSE);
                                                }
                                                RxBus.LIZJ().LIZ(new C1430680nDz(CollectionsKt__CollectionsKt.emptyList()));
                                            }
                                        }
                                        IMiddlewareLiveMiniAppService iMiddlewareLiveMiniAppService2 = (IMiddlewareLiveMiniAppService) ServiceManager.getService(ILiveMiniAppService.class);
                                        if (iMiddlewareLiveMiniAppService2 != null && !iMiddlewareLiveMiniAppService2.getMiniAppActivityState()) {
                                            C1461850o2G.o.getClass();
                                            C1461850o2G c1461850o2GLIZ3 = C1461910o2M.LIZ();
                                            if (c1461850o2GLIZ3 != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c1461850o2GLIZ3.f3367m.LIZ(c1461850o2GLIZ3, C1461850o2G.p[10])) != null && ((Boolean) interfaceC1162304Zu.getValue()).booleanValue()) {
                                                C1461850o2G c1461850o2GLIZ4 = C1461910o2M.LIZ();
                                                if (c1461850o2GLIZ4 != null && (interfaceC1162304Zu2 = (InterfaceC1162304Zu) c1461850o2GLIZ4.f3367m.LIZ(c1461850o2GLIZ4, C1461850o2G.p[10])) != null) {
                                                    interfaceC1162304Zu2.setValue(Boolean.FALSE);
                                                }
                                                long jCurrentTimeMillis = System.currentTimeMillis();
                                                DataCenter dataCenter2 = liveMgCastContextService.getOpenPlatformContext().c;
                                                if (dataCenter2 != null && (num = (Integer) dataCenter2.get("data_member_count", (String) 0)) != null) {
                                                    iIntValue = num.intValue();
                                                }
                                                DataCenter dataCenter3 = liveMgCastContextService.getOpenPlatformContext().c;
                                                if (dataCenter3 != null) {
                                                    iRoomLJ = C079C.LJ(dataCenter3);
                                                }
                                                C06W1 c06w1LJIIIZ = C1635900sYz.LJIIIZ();
                                                if (c06w1LJIIIZ != null) {
                                                    c06w1LJIIIZ.sY(liveMgCastContextService.getOpenPlatformContext().b, -1, iRoomLJ, String.valueOf(iIntValue), jCurrentTimeMillis, null, AFLambdaS371S0000000_16.get$arr$(6));
                                                }
                                            }
                                        }
                                    }
                                }
                            });
                        }
                        DataCenter dataCenter2 = this.LIZ.c;
                        if (dataCenter2 != null) {
                            dataCenter2.lambda$put$1("cmd_notify_live_game_play_toolbar_show_bubble", Boolean.TRUE);
                        }
                        return null;
                    }
                });
                ((C1467830oBu) LIZIZ(C1467830oBu.class)).LJIIIIZZ("on_live_biz_start_cast", new AbstractC1468040oCF(this) { // from class: X.0oC1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(this);
                        Intrinsics.checkNotNullParameter(this, "miniGameContext");
                    }

                    @Override // X.InterfaceC2350361Gsh
                    public final Bundle LIZ(Bundle bundle) throws JSONException {
                        final String appId;
                        if (((LiveMgMountContextService) this.LIZ.LIZIZ(LiveMgMountContextService.class)).c) {
                            if (bundle != null) {
                                final Rect rect = (Rect) bundle.getParcelable("live_cast_rect");
                                final Rect rect2 = (Rect) bundle.getParcelable("camera_little_window_rect");
                                if (rect != null && rect2 != null) {
                                    String string = bundle.getString("extra_param", "");
                                    try {
                                        final LiveMgCastContextService liveMgCastContextService = (LiveMgCastContextService) this.LIZ.LIZIZ(LiveMgCastContextService.class);
                                        InterfaceC1459970nzE interfaceC1459970nzE = this.LIZ.j;
                                        if (interfaceC1459970nzE == null || (appId = interfaceC1459970nzE.getAppId()) == null) {
                                            appId = "";
                                        }
                                        final JSONObject jSONObject = new JSONObject(string);
                                        GlobalHandler.LIZIZ().post(new Runnable() { // from class: com.bytedance.android.live.openplatform.impl.minigameanchor.cast.LiveMgCastContextService$startLiveCast$1
                                            public CallbackRunnable _d_p;

                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                String str;
                                                String str2;
                                                InterfaceC1162704Zy<C1467750oBm> interfaceC1162704ZyAl1;
                                                C1467750oBm value;
                                                InterfaceC1162704Zy<C1467750oBm> interfaceC1162704ZyAl12;
                                                C1467750oBm value2;
                                                InterfaceC1162204Zt<Rect> interfaceC1162204ZtZk1;
                                                InterfaceC1162204Zt<Boolean> interfaceC1162204ZtBl1;
                                                Observable<Boolean> observableOnValueChanged;
                                                Disposable disposableSubscribe;
                                                C268930AZc.LIZJ("LiveMgCastContextService", "request startLiveCast");
                                                C1461850o2G.o.getClass();
                                                C1461850o2G c1461850o2GLIZ = C1461910o2M.LIZ();
                                                if (c1461850o2GLIZ != null && (interfaceC1162204ZtBl1 = c1461850o2GLIZ.bl1()) != null && (observableOnValueChanged = interfaceC1162204ZtBl1.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(liveMgCastContextService, 963), 420))) != null) {
                                                    liveMgCastContextService.autoDispose(disposableSubscribe);
                                                }
                                                C1461850o2G c1461850o2GLIZ2 = C1461910o2M.LIZ();
                                                if (c1461850o2GLIZ2 != null && (interfaceC1162204ZtZk1 = c1461850o2GLIZ2.Zk1()) != null) {
                                                    interfaceC1162204ZtZk1.setValue(rect2);
                                                }
                                                liveMgCastContextService.h = jSONObject.optBoolean("is_landScape", false);
                                                C639220OvV c639220OvV = new C639220OvV();
                                                final LiveMgCastContextService liveMgCastContextService2 = liveMgCastContextService;
                                                String str3 = appId;
                                                Rect rect3 = rect;
                                                C1394005Qx c1394005Qx = new C1394005Qx();
                                                c1394005Qx.LIZ = true;
                                                c639220OvV.LJIIL = c1394005Qx;
                                                if (liveMgCastContextService2.a == null) {
                                                    MiniGameSingleCastStream miniGameSingleCastStream = new MiniGameSingleCastStream();
                                                    liveMgCastContextService2.a = miniGameSingleCastStream;
                                                    c639220OvV.LJ = miniGameSingleCastStream;
                                                }
                                                c639220OvV.LJIILIIL = true;
                                                c639220OvV.LIZ = 4;
                                                StringBuilder sb = StringBuilderCache.get();
                                                sb.append("小游戏：");
                                                C1461850o2G c1461850o2GLIZ3 = C1461910o2M.LIZ();
                                                if (c1461850o2GLIZ3 != null && (interfaceC1162704ZyAl12 = c1461850o2GLIZ3.al1()) != null && (value2 = interfaceC1162704ZyAl12.getValue()) != null) {
                                                    str = value2.LIZIZ;
                                                } else {
                                                    str = null;
                                                }
                                                sb.append(str);
                                                c639220OvV.LIZLLL = StringBuilderCache.release(sb);
                                                c639220OvV.LIZJ = str3;
                                                c639220OvV.LJII = rect3.width();
                                                c639220OvV.LJI = rect3.height();
                                                c639220OvV.LJIIIIZZ = liveMgCastContextService2.getOpenPlatformContext().b;
                                                C1461850o2G c1461850o2GLIZ4 = C1461910o2M.LIZ();
                                                if (c1461850o2GLIZ4 == null || (interfaceC1162704ZyAl1 = c1461850o2GLIZ4.al1()) == null || (value = interfaceC1162704ZyAl1.getValue()) == null || (str2 = value.LIZJ) == null) {
                                                    str2 = "";
                                                }
                                                c639220OvV.LJIIJJI = str2;
                                                c639220OvV.LJIIIZ = new InterfaceC639290Ovc() { // from class: X.0oCC
                                                    @Override // X.InterfaceC639290Ovc
                                                    public final void LIZJ() {
                                                    }

                                                    @Override // X.InterfaceC639290Ovc
                                                    public final void onFrameAvailable(int i, int i2, int i3, long j) {
                                                    }

                                                    @Override // X.InterfaceC639290Ovc
                                                    public final void LIZIZ() {
                                                        C268930AZc.LIZJ("LiveMgCastContextService", "onStartCast");
                                                    }

                                                    @Override // X.InterfaceC639290Ovc
                                                    public final void LJFF() {
                                                        C268930AZc.LIZJ("LiveMgCastContextService", "onResumeCast");
                                                    }

                                                    @Override // X.InterfaceC639290Ovc
                                                    public final void LJI() {
                                                        C268930AZc.LIZJ("LiveMgCastContextService", "onMinimizeCast");
                                                    }

                                                    @Override // X.InterfaceC639290Ovc
                                                    public final void LJ() throws JSONException {
                                                        C268930AZc.LIZJ("LiveMgCastContextService", "onStopCast");
                                                        liveMgCastContextService2.LJIIJ(null, true);
                                                    }

                                                    @Override // X.InterfaceC639290Ovc
                                                    public final void LIZ(IInputVideoStream stream) {
                                                        Intrinsics.checkNotNullParameter(stream, "stream");
                                                    }

                                                    @Override // X.InterfaceC639290Ovc
                                                    public final void LIZLLL(String str4) throws JSONException {
                                                        liveMgCastContextService2.LJIIIZ(str4, null);
                                                    }

                                                    @Override // X.InterfaceC639290Ovc
                                                    public final void setSurface(Surface surface) throws JSONException {
                                                        StringBuilder sb2 = StringBuilderCache.get();
                                                        sb2.append("onSurface available: ");
                                                        sb2.append(surface);
                                                        C268930AZc.LIZJ("LiveMgCastContextService", StringBuilderCache.release(sb2));
                                                        liveMgCastContextService2.LJIIIZ(null, surface);
                                                    }
                                                };
                                                ((IMiddlewareBroadcastService) ServiceManager.LJIIJ(IBroadcastService.class)).startCast(c639220OvV);
                                                DataCenter dataCenter2 = liveMgCastContextService.getOpenPlatformContext().c;
                                                if (dataCenter2 != null) {
                                                    dataCenter2.observe("cmd_anchor_broadcast_end", liveMgCastContextService);
                                                }
                                            }
                                        });
                                        return null;
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.b.a.l.o.im.min61.ev.OnLiveBizStartCastEventListener", "oe", "java/lang/Exception", ProfileManager.VERSION);
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("ON_LIVE_BIZ_START_CAST exception: ");
                                        sb.append(e.getMessage());
                                        C268930AZc.LIZJ("MiniGame OnLiveBizStartCastEventListener", StringBuilderCache.release(sb));
                                        ((LiveMgCastContextService) this.LIZ.LIZIZ(LiveMgCastContextService.class)).LJIIIZ("ON_LIVE_BIZ_START_CAST extraParam parse error", null);
                                    }
                                }
                            }
                            return null;
                        }
                        ((LiveMgCastContextService) this.LIZ.LIZIZ(LiveMgCastContextService.class)).LJIIIZ("minigame is not mounted", null);
                        return null;
                    }
                });
                ((C1467830oBu) LIZIZ(C1467830oBu.class)).LJIIIIZZ("on_live_biz_stop_cast", new AbstractC1468040oCF(this) { // from class: X.0oCA
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(this);
                        Intrinsics.checkNotNullParameter(this, "miniGameContext");
                    }

                    @Override // X.InterfaceC2350361Gsh
                    public final Bundle LIZ(Bundle bundle) throws JSONException {
                        String appId;
                        if (((LiveMgMountContextService) this.LIZ.LIZIZ(LiveMgMountContextService.class)).c) {
                            C268930AZc.LIZJ("minigame OnLiveBizStopCastEventListener", "ON_LIVE_BIZ_STOP_CAST");
                            LiveMgCastContextService liveMgCastContextService = (LiveMgCastContextService) this.LIZ.LIZIZ(LiveMgCastContextService.class);
                            InterfaceC1459970nzE interfaceC1459970nzE = this.LIZ.j;
                            if (interfaceC1459970nzE == null || (appId = interfaceC1459970nzE.getAppId()) == null) {
                                appId = "";
                            }
                            liveMgCastContextService.LJIILJJIL(appId, "user trigger");
                            return null;
                        }
                        ((LiveMgCastContextService) this.LIZ.LIZIZ(LiveMgCastContextService.class)).LJIIJ("minigame is not mounted", false);
                        return null;
                    }
                });
                ((C1467830oBu) LIZIZ(C1467830oBu.class)).LJIIIIZZ("on_live_biz_cast_result", new AbstractC1468040oCF(this) { // from class: X.0oC6
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(this);
                        Intrinsics.checkNotNullParameter(this, "miniGameContext");
                    }

                    @Override // X.InterfaceC2350361Gsh
                    public final Bundle LIZ(Bundle bundle) {
                        if (((LiveMgMountContextService) this.LIZ.LIZIZ(LiveMgMountContextService.class)).c && bundle != null) {
                            final LiveMgCastContextService liveMgCastContextService = (LiveMgCastContextService) this.LIZ.LIZIZ(LiveMgCastContextService.class);
                            final boolean z = bundle.getBoolean("result");
                            final String string = bundle.getString(BgAudioManagerClient.API_CALLBACK_ERRMSG, "");
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            GlobalHandler.LIZIZ().post(new Runnable() { // from class: X.0o2R
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    boolean zAreEqual;
                                    IMessageManager iMessageManager;
                                    IWRDSMessageManager iWRDSMessageManager;
                                    InterfaceC1162204Zt<Boolean> interfaceC1162204ZtBl1;
                                    if (z) {
                                        C1461850o2G.o.getClass();
                                        C1461850o2G c1461850o2GLIZ = C1461910o2M.LIZ();
                                        if (c1461850o2GLIZ != null && (interfaceC1162204ZtBl1 = c1461850o2GLIZ.bl1()) != null) {
                                            zAreEqual = Intrinsics.areEqual(interfaceC1162204ZtBl1.getValue(), Boolean.FALSE);
                                        } else {
                                            zAreEqual = false;
                                        }
                                        if (zAreEqual) {
                                            MiniGameSingleCastStream miniGameSingleCastStream = liveMgCastContextService.a;
                                            if (miniGameSingleCastStream != null) {
                                                miniGameSingleCastStream.LJ(true);
                                            }
                                            LiveMgCastContextService liveMgCastContextService2 = liveMgCastContextService;
                                            liveMgCastContextService2.getClass();
                                            GlobalHandler.LIZIZ().post(new RunnableC652620Pc1(true, liveMgCastContextService2));
                                        }
                                        C16003068g.LIZ(true);
                                        LiveMgCastContextService liveMgCastContextService3 = liveMgCastContextService;
                                        DataCenter dataCenter2 = liveMgCastContextService3.getOpenPlatformContext().c;
                                        InterfaceC1456300ntJ interfaceC1456300ntJ = null;
                                        if (dataCenter2 != null) {
                                            interfaceC1456300ntJ = (InterfaceC1456300ntJ) dataCenter2.get("data_room_text_message_presenter", (String) null);
                                        }
                                        liveMgCastContextService3.LJIIJJI(interfaceC1456300ntJ);
                                        DataCenter dataCenter3 = liveMgCastContextService3.getOpenPlatformContext().c;
                                        if (dataCenter3 != null) {
                                            dataCenter3.observe("data_room_text_message_presenter", liveMgCastContextService3);
                                        }
                                        DataCenter dataCenter4 = liveMgCastContextService3.getOpenPlatformContext().c;
                                        if (dataCenter4 != null && (iMessageManager = (IMessageManager) dataCenter4.get("data_message_manager")) != null && (iMessageManager instanceof IWRDSMessageManager) && (iWRDSMessageManager = (IWRDSMessageManager) iMessageManager) != null) {
                                            iWRDSMessageManager.addWRDSMessageListener("WebcastRoomStatsMessage", liveMgCastContextService3);
                                            return;
                                        }
                                        return;
                                    }
                                    ((MiniGameCommonJsbContextService) liveMgCastContextService.getOpenPlatformContext().LIZIZ(MiniGameCommonJsbContextService.class)).LJI();
                                    LiveMgCastContextService liveMgCastContextService4 = (LiveMgCastContextService) liveMgCastContextService.getOpenPlatformContext().LIZIZ(LiveMgCastContextService.class);
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("getLiveCastResult fail: ");
                                    sb.append(string);
                                    liveMgCastContextService4.LJIILJJIL("", StringBuilderCache.release(sb));
                                }
                            });
                            return null;
                        }
                        return null;
                    }
                });
                ((C1467830oBu) LIZIZ(C1467830oBu.class)).LJIIIIZZ("is_live_casting", new AbstractC1468040oCF(this) { // from class: X.0oCB
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(this);
                        Intrinsics.checkNotNullParameter(this, "miniGameContext");
                    }

                    @Override // X.InterfaceC2350361Gsh
                    public final Bundle LIZ(Bundle bundle) {
                        LiveMgCastContextService liveMgCastContextService = (LiveMgCastContextService) this.LIZ.LIZIZ(LiveMgCastContextService.class);
                        Bundle bundle2 = new Bundle();
                        bundle2.putBoolean("is_live_casting", liveMgCastContextService.LJIIIIZZ());
                        return bundle2;
                    }
                });
                ((C1467830oBu) LIZIZ(C1467830oBu.class)).LJIIIIZZ("on_game_process_killed", new AbstractC1468040oCF(this) { // from class: X.0oC0
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(this);
                        Intrinsics.checkNotNullParameter(this, "miniGameContext");
                    }

                    @Override // X.InterfaceC2350361Gsh
                    public final Bundle LIZ(Bundle bundle) {
                        String value;
                        InterfaceC1162204Zt<String> interfaceC1162204ZtCl1;
                        String string;
                        String str = "";
                        if (bundle != null && (string = bundle.getString("mp_id", "")) != null) {
                            str = string;
                        }
                        C1461850o2G.o.getClass();
                        C1461850o2G c1461850o2GLIZ = C1461910o2M.LIZ();
                        if (c1461850o2GLIZ != null && (interfaceC1162204ZtCl1 = c1461850o2GLIZ.cl1()) != null) {
                            value = interfaceC1162204ZtCl1.getValue();
                        } else {
                            value = null;
                        }
                        if (Intrinsics.areEqual(str, value) && ((LiveMgCastContextService) this.LIZ.LIZIZ(LiveMgCastContextService.class)).LJIIIIZZ()) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("on_game_process_killed: ");
                            sb.append(str);
                            C268930AZc.LIZJ("OnGameProcessKillEventListener", StringBuilderCache.release(sb));
                            ((MiniGameCommonJsbContextService) this.LIZ.LIZIZ(MiniGameCommonJsbContextService.class)).LJI();
                            ((LiveMgCastContextService) this.LIZ.LIZIZ(LiveMgCastContextService.class)).LJIILJJIL(str, "game process killed");
                        }
                        return null;
                    }
                });
                ((C1467830oBu) LIZIZ(C1467830oBu.class)).LJIIIIZZ("on_live_biz_start_camera_preview", new AbstractC1468040oCF(this) { // from class: X.0oC5
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(this);
                        Intrinsics.checkNotNullParameter(this, "miniGameContext");
                    }

                    @Override // X.InterfaceC2350361Gsh
                    public final Bundle LIZ(Bundle bundle) {
                        final Surface surface;
                        C268930AZc.LIZJ("minigame_live_cast", "onEvent on_live_biz_start_camera_preview");
                        if (((LiveMgCastContextService) this.LIZ.LIZIZ(LiveMgCastContextService.class)).LJIIIIZZ() && bundle != null && (surface = (Surface) bundle.getParcelable("camera_preview_surface")) != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("onEvent on_live_biz_start_camera_preview, surface: ");
                            sb.append(surface);
                            C268930AZc.LIZJ("minigame_live_cast", StringBuilderCache.release(sb));
                            GlobalHandler.LIZIZ().post(new Runnable() { // from class: X.0oC2
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    InterfaceC1162204Zt<Boolean> interfaceC1162204ZtBl1;
                                    int i;
                                    InterfaceC639450Ovs interfaceC639450Ovs;
                                    LiveMgCastContextService liveMgCastContextService = (LiveMgCastContextService) this.a.LIZ.LIZIZ(LiveMgCastContextService.class);
                                    Surface gameSurface = surface;
                                    Intrinsics.checkNotNullParameter(gameSurface, "gameSurface");
                                    C1461850o2G.o.getClass();
                                    C1461850o2G c1461850o2GLIZ = C1461910o2M.LIZ();
                                    if (c1461850o2GLIZ != null && (interfaceC1162204ZtBl1 = c1461850o2GLIZ.bl1()) != null && Intrinsics.areEqual(interfaceC1162204ZtBl1.getValue(), Boolean.TRUE) && liveMgCastContextService.d == null) {
                                        if (liveMgCastContextService.h) {
                                            PluginProperty<Integer> pluginProperty = LivePluginProperties.KEY_LIVE_CAMERA_TYPE;
                                            pluginProperty.getClass();
                                            Integer num = (Integer) C289870BHq.LIZIZ(pluginProperty);
                                            if (num != null && num.intValue() == 1) {
                                                i = 90;
                                            } else {
                                                i = 270;
                                            }
                                            MiniGameSingleCastStream miniGameSingleCastStream = liveMgCastContextService.a;
                                            if (miniGameSingleCastStream != null && (interfaceC639450Ovs = miniGameSingleCastStream.LJIIJ) != null) {
                                                interfaceC639450Ovs.LLF(i);
                                            }
                                        }
                                        C1H0I c1h0i = new C1H0I(gameSurface);
                                        liveMgCastContextService.d = c1h0i;
                                        InterfaceC639450Ovs pushLiveStream = ((IPushStreamService) ServiceManager.LJIIJ(IPushStreamService.class)).getPushLiveStream();
                                        c1h0i.LIZLLL = pushLiveStream;
                                        if (pushLiveStream != null) {
                                            pushLiveStream.E(c1h0i.LJ);
                                        }
                                    }
                                }
                            });
                            return null;
                        }
                        return null;
                    }
                });
                ((C1467830oBu) LIZIZ(C1467830oBu.class)).LJIIIIZZ("on_live_biz_camera_preview_rect", new AbstractC1468040oCF(this) { // from class: X.0oC8
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(this);
                        Intrinsics.checkNotNullParameter(this, "miniGameContext");
                    }

                    @Override // X.InterfaceC2350361Gsh
                    public final Bundle LIZ(Bundle bundle) {
                        Parcelable parcelable;
                        InterfaceC1162304Zu interfaceC1162304ZuZk1;
                        C268930AZc.LIZJ("minigame_live_cast", "onEvent on_live_biz_camera_preview_rect");
                        if (((LiveMgCastContextService) this.LIZ.LIZIZ(LiveMgCastContextService.class)).LJIIIIZZ() && bundle != null && (parcelable = bundle.getParcelable("camera_little_window_rect")) != null) {
                            C1461850o2G.o.getClass();
                            C1461850o2G c1461850o2GLIZ = C1461910o2M.LIZ();
                            if (c1461850o2GLIZ != null && (interfaceC1162304ZuZk1 = c1461850o2GLIZ.Zk1()) != null) {
                                interfaceC1162304ZuZk1.setValue(parcelable);
                                return null;
                            }
                            return null;
                        }
                        return null;
                    }
                });
                ((C1467830oBu) LIZIZ(C1467830oBu.class)).LJIIIIZZ("on_live_biz_camera_status", new AbstractC1468040oCF(this) { // from class: X.0oC9
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(this);
                        Intrinsics.checkNotNullParameter(this, "miniGameContext");
                    }

                    @Override // X.InterfaceC2350361Gsh
                    public final Bundle LIZ(Bundle bundle) {
                        Boolean value;
                        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtBl1;
                        Bundle bundle2 = new Bundle();
                        C1461850o2G.o.getClass();
                        C1461850o2G c1461850o2GLIZ = C1461910o2M.LIZ();
                        if (c1461850o2GLIZ == null || (interfaceC1162204ZtBl1 = c1461850o2GLIZ.bl1()) == null || (value = interfaceC1162204ZtBl1.getValue()) == null) {
                            value = C1461860o2H.LIZ.getValue();
                        }
                        Intrinsics.checkNotNull(value);
                        bundle2.putBoolean("camera_capture_status", value.booleanValue());
                        return bundle2;
                    }
                });
                ((C1467830oBu) LIZIZ(C1467830oBu.class)).LJIIIIZZ("on_open_lynx_page_in_game", new AbstractC1468040oCF(this) { // from class: X.0oCE
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(this);
                        Intrinsics.checkNotNullParameter(this, "miniGameContext");
                    }

                    @Override // X.InterfaceC2350361Gsh
                    public final Bundle LIZ(Bundle bundle) {
                        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtDl1;
                        C1461850o2G.o.getClass();
                        C1461850o2G c1461850o2GLIZ = C1461910o2M.LIZ();
                        if (c1461850o2GLIZ != null && (interfaceC1162204ZtDl1 = c1461850o2GLIZ.dl1()) != null) {
                            interfaceC1162204ZtDl1.setValue(Boolean.TRUE);
                            return null;
                        }
                        return null;
                    }
                });
                ((C1467830oBu) LIZIZ(C1467830oBu.class)).LJIIIIZZ("on_click_live_audience_num", new AbstractC1468040oCF(this) { // from class: X.0oC7
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(this);
                        Intrinsics.checkNotNullParameter(this, "miniGameContext");
                    }

                    @Override // X.InterfaceC2350361Gsh
                    public final Bundle LIZ(Bundle bundle) {
                        InterfaceC1162304Zu interfaceC1162304Zu;
                        C1461850o2G.o.getClass();
                        C1461850o2G c1461850o2GLIZ = C1461910o2M.LIZ();
                        if (c1461850o2GLIZ != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c1461850o2GLIZ.f3367m.LIZ(c1461850o2GLIZ, C1461850o2G.p[10])) != null) {
                            interfaceC1162304Zu.setValue(Boolean.TRUE);
                        }
                        ((C1467830oBu) this.LIZ.LIZIZ(C1467830oBu.class)).LJII(null, "command_close_minigame");
                        return null;
                    }
                });
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, viewGroup, dataCenter);
                Intrinsics.checkNotNullParameter(context, "context");
                this.n = true;
            }
        };
        C1467880oBz c1467880oBz = this.b;
        if (c1467880oBz != null) {
            c1467880oBz.LIZ(Lifecycle.Event.ON_CREATE);
        }
    }
}
