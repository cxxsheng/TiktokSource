package X;

import android.text.TextUtils;
import com.bytedance.android.live.broadcast.api.model.OpenPlatformMgInfoModel;
import com.bytedance.android.live.openplatform.api.constant.LaunchParamConstant$Scene;
import com.bytedance.android.live.openplatform.api.constant.MountedMiniGameSource;
import com.bytedance.android.live.openplatform.api.utils.SchemaInfo;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.live.openplatform.impl.minigameanchor.applog.AnchorMiniGameAppLogContextService;
import com.bytedance.android.live.openplatform.impl.minigameanchor.jsb.MiniGameCommonJsbContextService;
import com.bytedance.android.live.openplatform.impl.minigamecommon.context.MiniGameContext;
import com.bytedance.android.live.openplatform.impl.minigamecommon.context.OnMiniGameLifecycleChangeListener;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.depend.livead.ILiveMiniAppService;
import com.bytedance.android.livehostapi.business.depend.livead.IMiddlewareLiveMiniAppService;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0oBt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1467820oBt extends AbstractC1469580oEj {
    public final C1456820nu9 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0nu9] */
    public C1467820oBt(final OpenPlatformContext openPlatformContext) {
        super(openPlatformContext);
        Intrinsics.checkNotNullParameter(openPlatformContext, "openPlatformContext");
        this.a = new OnMiniGameLifecycleChangeListener() { // from class: X.0nu9
            @Override // com.bytedance.android.live.openplatform.impl.minigamecommon.context.OnMiniGameLifecycleChangeListener
            public final void LIZJ() {
                ILiveMiniAppService iLiveMiniAppService = (ILiveMiniAppService) ServiceManager.getService(ILiveMiniAppService.class);
                if (iLiveMiniAppService != null) {
                    iLiveMiniAppService.setMiniAppActivityStatue(true);
                }
            }

            @Override // com.bytedance.android.live.openplatform.impl.minigamecommon.context.OnMiniGameLifecycleChangeListener
            public final void LIZLLL() {
                ILiveMiniAppService iLiveMiniAppService = (ILiveMiniAppService) ServiceManager.getService(ILiveMiniAppService.class);
                if (iLiveMiniAppService != null) {
                    iLiveMiniAppService.setMiniAppActivityStatue(false);
                }
            }

            @Override // com.bytedance.android.live.openplatform.impl.minigamecommon.context.OnMiniGameLifecycleChangeListener
            public final void LJ() {
                ILiveMiniAppService iLiveMiniAppService = (ILiveMiniAppService) ServiceManager.getService(ILiveMiniAppService.class);
                if (iLiveMiniAppService != null) {
                    iLiveMiniAppService.setMiniAppActivityStatue(false);
                }
                ((MiniGameCommonJsbContextService) openPlatformContext.LIZIZ(MiniGameCommonJsbContextService.class)).LJI();
            }

            @Override // com.bytedance.android.live.openplatform.impl.minigamecommon.context.OnMiniGameLifecycleChangeListener
            public final void LIZ() {
                LiveMode streamType;
                InterfaceC1162204Zt<Boolean> interfaceC1162204ZtDl1;
                InterfaceC1702406ep<InterfaceC639450Ovs> liveStream;
                InterfaceC639450Ovs value;
                IMiddlewareLiveMiniAppService iMiddlewareLiveMiniAppService = (IMiddlewareLiveMiniAppService) ServiceManager.getService(ILiveMiniAppService.class);
                if (iMiddlewareLiveMiniAppService != null && iMiddlewareLiveMiniAppService.getMiniAppActivityState()) {
                    Room room = openPlatformContext.g;
                    if (room != null) {
                        streamType = room.getStreamType();
                    } else {
                        streamType = null;
                    }
                    if (streamType == LiveMode.VIDEO) {
                        C1461850o2G.o.getClass();
                        C1461850o2G c1461850o2GLIZ = C1461910o2M.LIZ();
                        if (c1461850o2GLIZ != null && (interfaceC1162204ZtDl1 = c1461850o2GLIZ.dl1()) != null && !interfaceC1162204ZtDl1.getValue().booleanValue()) {
                            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                            if (roomContextLIZLLL != null && (liveStream = roomContextLIZLLL.getLiveStream()) != null && (value = liveStream.getValue()) != null) {
                                value.pause("mini_game_enter_background");
                            }
                            RxBus.LIZJ().LIZ(new LiveEvent(79));
                        }
                    }
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:31:0x00a2  */
            @Override // com.bytedance.android.live.openplatform.impl.minigamecommon.context.OnMiniGameLifecycleChangeListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZIZ() {
                /*
                    r10 = this;
                    java.lang.Class<com.bytedance.android.livehostapi.business.depend.livead.ILiveMiniAppService> r0 = com.bytedance.android.livehostapi.business.depend.livead.ILiveMiniAppService.class
                    com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
                    com.bytedance.android.livehostapi.business.depend.livead.IMiddlewareLiveMiniAppService r0 = (com.bytedance.android.livehostapi.business.depend.livead.IMiddlewareLiveMiniAppService) r0
                    r5 = 1
                    r3 = 0
                    if (r0 == 0) goto La1
                    boolean r0 = r0.getMiniAppActivityState()
                    if (r0 != r5) goto La1
                    com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext r0 = r1
                    com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r0.g
                    r6 = 0
                    if (r0 == 0) goto La6
                    com.bytedance.android.livesdkapi.depend.model.live.LiveMode r1 = r0.getStreamType()
                L1d:
                    com.bytedance.android.livesdkapi.depend.model.live.LiveMode r0 = com.bytedance.android.livesdkapi.depend.model.live.LiveMode.VIDEO
                    if (r1 != r0) goto La1
                    X.0o2M r0 = X.C1461850o2G.o
                    r0.getClass()
                    X.0o2G r0 = X.C1461910o2M.LIZ()
                    if (r0 == 0) goto La1
                    X.04Zt r0 = r0.dl1()
                    if (r0 == 0) goto La1
                    java.lang.Object r0 = r0.getValue()
                    java.lang.Boolean r0 = (java.lang.Boolean) r0
                    boolean r0 = r0.booleanValue()
                    if (r0 != 0) goto La1
                    X.04YG r4 = com.bytedance.android.livesdk.chatroom.RoomContext.R9
                    r1 = 0
                    r0 = 3
                    com.bytedance.android.livesdk.chatroom.RoomContext r0 = X.C04YG.LIZLLL(r4, r6, r1, r0)
                    if (r0 == 0) goto L93
                    X.06ep r0 = r0.getLiveStream()
                    if (r0 == 0) goto L93
                    java.lang.Object r6 = r0.getValue()
                    X.0OtP r6 = (X.InterfaceC637920OtP) r6
                    if (r6 == 0) goto L93
                    r2 = 9200004(0x8c6184, float:1.2891951E-38)
                    boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6)
                    java.lang.String r1 = "mini_game_enter_foreground"
                    if (r0 != 0) goto La2
                    java.lang.Object[] r7 = new java.lang.Object[r5]
                    r7[r3] = r1
                    boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6, r7)
                    if (r0 != 0) goto La2
                    com.bytedance.helios.statichook.api.HeliosApiHook r2 = new com.bytedance.helios.statichook.api.HeliosApiHook
                    r2.<init>()
                    com.bytedance.helios.statichook.api.ExtraInfo r9 = new com.bytedance.helios.statichook.api.ExtraInfo
                    java.lang.String r0 = "(Ljava/lang/String;)V"
                    r9.<init>(r3, r0)
                    r0 = -1425851550(0xffffffffab033b62, float:-4.662296E-13)
                    r9.setHashTokenValue(r0)
                    r9.psm = r3
                    r3 = 9200004(0x8c6184, float:1.2891951E-38)
                    java.lang.String r4 = "com/bytedance/android/live/pushstream/ILiveStream"
                    java.lang.String r5 = "resume"
                    java.lang.String r8 = "void"
                    com.bytedance.helios.statichook.api.Result r0 = r2.preInvoke(r3, r4, r5, r6, r7, r8, r9)
                    boolean r0 = r0.isIntercept()
                    if (r0 == 0) goto La2
                L93:
                    com.bytedance.android.livesdk.rxbus.RxBus r2 = com.bytedance.android.livesdk.rxbus.RxBus.LIZJ()
                    com.bytedance.android.livesdk.chatroom.event.LiveEvent r1 = new com.bytedance.android.livesdk.chatroom.event.LiveEvent
                    r0 = 80
                    r1.<init>(r0)
                    r2.LIZ(r1)
                La1:
                    return
                La2:
                    r6.resume(r1)
                    goto L93
                La6:
                    r1 = r6
                    goto L1d
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1456820nu9.LIZIZ():void");
            }
        };
    }

    @Override // X.AbstractC1469580oEj
    public final Map<String, String> LJII(String openSchema) {
        Intrinsics.checkNotNullParameter(openSchema, "openSchema");
        return new LinkedHashMap();
    }

    @Override // X.AbstractC1469580oEj
    public final Map<String, String> LJI(HashMap<String, String> map) {
        C1461850o2G c1461850o2GLIZ;
        InterfaceC1162704Zy<OpenPlatformMgInfoModel> interfaceC1162704ZyEl1;
        OpenPlatformMgInfoModel value;
        String str;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtBl1;
        InterfaceC1162704Zy<C1467750oBm> interfaceC1162704ZyAl1;
        C1467750oBm value2;
        Map<String, String> mapLJI = super.LJI(map);
        C1461850o2G.o.getClass();
        C1461850o2G c1461850o2GLIZ2 = C1461910o2M.LIZ();
        String taskId = null;
        if (c1461850o2GLIZ2 != null && (interfaceC1162704ZyAl1 = c1461850o2GLIZ2.al1()) != null && (value2 = interfaceC1162704ZyAl1.getValue()) != null) {
            taskId = value2.LJ;
        }
        if ((taskId == null || taskId.length() == 0) && ((c1461850o2GLIZ = C1461910o2M.LIZ()) == null || (interfaceC1162704ZyEl1 = c1461850o2GLIZ.el1()) == null || (value = interfaceC1162704ZyEl1.getValue()) == null || (taskId = value.getTaskId()) == null)) {
            taskId = "";
        }
        mapLJI.put("task_id", taskId);
        C1461850o2G c1461850o2GLIZ3 = C1461910o2M.LIZ();
        if (c1461850o2GLIZ3 != null && (interfaceC1162204ZtBl1 = c1461850o2GLIZ3.bl1()) != null && Intrinsics.areEqual(interfaceC1162204ZtBl1.getValue(), Boolean.TRUE)) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        mapLJI.put("open_camera", str);
        return mapLJI;
    }

    public final void LJIIJ(String str, Function1<? super String, Unit> function1) {
        InterfaceC1162704Zy<C1467750oBm> interfaceC1162704ZyAl1;
        InterfaceC1162704Zy<OpenPlatformMgInfoModel> interfaceC1162704ZyEl1;
        OpenPlatformMgInfoModel value;
        String appId;
        if (str == null) {
            str = "";
        }
        if (StringsKt__StringsKt.isBlank(str)) {
            C1461850o2G.o.getClass();
            C1461850o2G c1461850o2GLIZ = C1461910o2M.LIZ();
            if (c1461850o2GLIZ != null && (interfaceC1162704ZyEl1 = c1461850o2GLIZ.el1()) != null && (value = interfaceC1162704ZyEl1.getValue()) != null && (appId = value.getAppId()) != null && (!StringsKt__StringsKt.isBlank(appId))) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("sslocal://");
                sb.append(SchemaInfo.Host.MICROGAME);
                sb.append("?app_id=");
                sb.append(appId);
                str = StringBuilderCache.release(sb);
            }
        }
        if (TextUtils.isEmpty(str)) {
            if (function1 != null) {
                function1.invoke("fail");
                return;
            }
            return;
        }
        C1461850o2G.o.getClass();
        C1461850o2G c1461850o2GLIZ2 = C1461910o2M.LIZ();
        if (c1461850o2GLIZ2 != null && (interfaceC1162704ZyAl1 = c1461850o2GLIZ2.al1()) != null && interfaceC1162704ZyAl1.getValue() != null) {
            OpenPlatformContext openPlatformContext = getOpenPlatformContext();
            Intrinsics.checkNotNull(openPlatformContext, "null cannot be cast to non-null type com.bytedance.android.live.openplatform.impl.minigamecommon.context.MiniGameContext");
            MiniGameContext miniGameContext = (MiniGameContext) openPlatformContext;
            C1456820nu9 listener = this.a;
            miniGameContext.getClass();
            Intrinsics.checkNotNullParameter(listener, "listener");
            ((ArrayList) miniGameContext.k).remove(listener);
            MiniGameContext miniGameContext2 = (MiniGameContext) getOpenPlatformContext();
            C1456820nu9 listener2 = this.a;
            miniGameContext2.getClass();
            Intrinsics.checkNotNullParameter(listener2, "listener");
            ((ArrayList) miniGameContext2.k).add(listener2);
            LJIIIZ(str, LJIIIIZZ(MountedMiniGameSource.InteractPanel, str, null), function1);
            return;
        }
        LJIIIZ(str, LJIIIIZZ(MountedMiniGameSource.GameLiveBtn, str, null), function1);
        AnchorMiniGameAppLogContextService anchorMiniGameAppLogContextService = (AnchorMiniGameAppLogContextService) getOpenPlatformContext().LIZIZ(AnchorMiniGameAppLogContextService.class);
        HashMap<String, String> map = new HashMap<>();
        map.put("launch_from", "live");
        map.put(Scene.SCENE_SERVICE, LaunchParamConstant$Scene.LIZ);
        map.put("location", "anchor_game_live_btn");
        anchorMiniGameAppLogContextService.reportLiveRoomMgAppLog("mp_click", map);
    }
}
