package X;

import android.content.Context;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.api.model.RoomCreateInfo;
import com.bytedance.android.live.broadcast.liveprocast.service.LiveProGameByteSinkManager;
import com.bytedance.android.live.broadcast.preview.PreviewWidgetContext;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.preview.toolbar.PreviewSimpleToolbarItem;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.NewBroadcastMonitor;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.kt.DataContextExtensionKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.log.model.RemoveStagingFlagLog;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0nZi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1444150nZi extends PreviewSimpleToolbarItem {
    public final StartLiveViewModel L;
    public final Context M;
    public final C1444280nZv N;

    @Override // com.bytedance.android.live.broadcast.preview.toolbar.BasePreviewToolbarItem
    public final void LJIIIIZZ() {
        C0PLW liveByteCastSinkService;
        super.LJIIIIZZ();
        ALogger.i("PreviewMultiDeviceToolbarItem", "onDestroy");
        IBroadcastService iBroadcastService = (IBroadcastService) ServiceManager.getService(IBroadcastService.class);
        if (iBroadcastService != null && (liveByteCastSinkService = iBroadcastService.getLiveByteCastSinkService()) != null) {
            liveByteCastSinkService.LJLIIIL("douyin_screencast", this.N);
        }
    }

    public final boolean LJJIIJZLJL() {
        int iIntValue;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtGm1;
        StartLiveViewModel startLiveViewModel = this.L;
        if (startLiveViewModel != null && (interfaceC1162204ZtGm1 = startLiveViewModel.gm1()) != null) {
            iIntValue = interfaceC1162204ZtGm1.getValue().intValue();
        } else {
            iIntValue = 0;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isUsingVideoTalk, videoLinkMicScene: ");
        sb.append(iIntValue);
        ALogger.i("PreviewMultiDeviceToolbarItem", StringBuilderCache.release(sb));
        if (iIntValue == 0) {
            return false;
        }
        return true;
    }

    public final void LJJIIZ() {
        C0PLW liveByteCastSinkService;
        boolean zIsConnected;
        String currentScene;
        String str;
        IBroadcastService iBroadcastService = (IBroadcastService) ServiceManager.getService(IBroadcastService.class);
        if (iBroadcastService != null) {
            liveByteCastSinkService = iBroadcastService.getLiveByteCastSinkService();
        } else {
            liveByteCastSinkService = null;
        }
        if (liveByteCastSinkService != null) {
            zIsConnected = liveByteCastSinkService.isConnected();
        } else {
            zIsConnected = false;
        }
        if (liveByteCastSinkService == null || (currentScene = liveByteCastSinkService.getCurrentScene()) == null) {
            currentScene = "douyin_screencast";
        }
        ALogger.d("PreviewMultiDeviceToolbarItem", "updateButtonStatus");
        if (zIsConnected && Intrinsics.areEqual(currentScene, "douyin_screencast")) {
            str = "已连接手游设备";
        } else {
            str = "去设置";
        }
        LJIIJ(str, false);
    }

    @Override // com.bytedance.android.live.broadcast.preview.toolbar.PreviewSimpleToolbarItem
    public final void LJJ() throws JSONException {
        String str;
        String lowerCase;
        String str2;
        String str3;
        String str4;
        C0PLW liveByteCastSinkService;
        int i = this.k;
        if (i == 1) {
            str = "livesdk_takepage_first_entrance_click";
        } else if (i == 2 || i == 3) {
            str = "livesdk_takepage_second_entrance_click";
        } else {
            return;
        }
        String str5 = this.h.a;
        String lowerCase2 = "";
        if (str5 == null) {
            lowerCase = "";
        } else {
            lowerCase = str5.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        }
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("user_id", C1441520nVT.LIZLLL()), TuplesKt.to("live_type", C1441520nVT.LJII(this.d)), TuplesKt.to("entrance_name", lowerCase));
        if (Intrinsics.areEqual(str, "livesdk_takepage_second_entrance_click")) {
            if (this.k == 3) {
                str3 = "more_operate";
            } else {
                str3 = "more_function";
            }
            mapMutableMapOf.put("panel_from", str3);
            IBroadcastService iBroadcastService = (IBroadcastService) ServiceManager.getService(IBroadcastService.class);
            if (iBroadcastService != null && (liveByteCastSinkService = iBroadcastService.getLiveByteCastSinkService()) != null && liveByteCastSinkService.isConnected()) {
                str4 = "connected";
            } else {
                str4 = "unconnect";
            }
            mapMutableMapOf.put("click_status", str4);
        }
        mapMutableMapOf.putAll(MapsKt__MapsKt.emptyMap());
        C2359291HGy.LIZLLL().sendLog(str, mapMutableMapOf, Room.class, new RemoveStagingFlagLog(), new C274780Aj3(), C16005068i.class);
        C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_ANCHOR_GUIDE_TOOLBAR_CLICK, null, this.d, null);
        c944660aa5LIZJ.LJIILIIL(0);
        String str6 = this.h.a;
        if (str6 != null) {
            lowerCase2 = str6.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        }
        c944660aa5LIZJ.LIZJ(lowerCase2);
        if (Intrinsics.areEqual(str, "livesdk_takepage_first_entrance_click")) {
            str2 = "first_entrance";
        } else {
            str2 = "second_entrance";
        }
        c944660aa5LIZJ.LIZLLL(str2);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", this.h.i);
        c944660aa5LIZJ.LIZIZ(jSONObject);
        c944660aa5LIZJ.LIZ().LIZ();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0081  */
    @Override // com.bytedance.android.live.broadcast.preview.toolbar.PreviewSimpleToolbarItem
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIFFI() {
        /*
            r7 = this;
            super.LJJIFFI()
            java.lang.String r6 = "PreviewMultiDeviceToolbarItem"
            java.lang.String r0 = "onClick"
            com.bytedance.android.live.core.log.ALogger.d(r6, r0)
            boolean r0 = r7.LJJIIJZLJL()
            if (r0 == 0) goto L16
            java.lang.String r0 = "视频聊天室暂不支持外接摄像头"
            com.bytedance.android.live.core.utils.ToastUtil.centerToast(r0)
            return
        L16:
            android.content.Context r1 = r7.M
            boolean r0 = r1 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto Lca
            androidx.fragment.app.FragmentActivity r1 = (androidx.fragment.app.FragmentActivity) r1
            androidx.fragment.app.FragmentManager r4 = r1.getSupportFragmentManager()
            java.lang.String r0 = "getSupportFragmentManager(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r0)
            java.lang.Class<com.bytedance.android.live.broadcast.api.IBroadcastService> r0 = com.bytedance.android.live.broadcast.api.IBroadcastService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.live.broadcast.api.IBroadcastService r0 = (com.bytedance.android.live.broadcast.api.IBroadcastService) r0
            r5 = 0
            if (r0 == 0) goto L7e
            X.0PLW r1 = r0.getLiveByteCastSinkService()
            if (r1 == 0) goto L7f
            boolean r0 = r1.isConnected()
        L3c:
            java.lang.String r3 = "douyin_screencast"
            if (r1 == 0) goto L46
            java.lang.String r2 = r1.getCurrentScene()
            if (r2 != 0) goto L47
        L46:
            r2 = r3
        L47:
            if (r0 == 0) goto L81
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
            if (r0 != 0) goto La5
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "LiveByteCastSinkService isConnected, curScene: "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.android.live.core.log.ALogger.i(r6, r0)
            java.lang.String r0 = "douyin_camera"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 == 0) goto L70
            java.lang.String r0 = "多手机直播过程中暂不支持设置"
            com.bytedance.android.live.core.utils.ToastUtil.centerToast(r0)
        L6f:
            return
        L70:
            java.lang.String r0 = "external_camera"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 == 0) goto L6f
            java.lang.String r0 = "相机连接过程中暂不支持设置"
            com.bytedance.android.live.core.utils.ToastUtil.centerToast(r0)
            return
        L7e:
            r1 = r5
        L7f:
            r0 = 0
            goto L3c
        L81:
            java.lang.Class<com.bytedance.android.live.broadcast.api.IBroadcastService> r0 = com.bytedance.android.live.broadcast.api.IBroadcastService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.live.broadcast.api.IBroadcastService r0 = (com.bytedance.android.live.broadcast.api.IBroadcastService) r0
            if (r0 == 0) goto L95
            X.0PLW r1 = r0.getLiveByteCastSinkService()
            if (r1 == 0) goto L95
            r0 = 0
            r1.LLJZ(r3, r5, r0)
        L95:
            java.lang.Class<X.0PLb> r0 = X.InterfaceC647480PLb.class
            com.bytedance.android.live.base.IService r1 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            X.0PLb r1 = (X.InterfaceC647480PLb) r1
            if (r1 == 0) goto Lca
            java.lang.String r0 = "PreviewMultiDeviceToolbarItem_DualDeviceSelectConnectTypeDialog"
            r1.LLLFZ(r4, r0, r3)
            return
        La5:
            java.lang.Class<com.bytedance.android.live.broadcast.api.IBroadcastService> r0 = com.bytedance.android.live.broadcast.api.IBroadcastService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.live.broadcast.api.IBroadcastService r0 = (com.bytedance.android.live.broadcast.api.IBroadcastService) r0
            if (r0 == 0) goto Lca
            X.0PLW r0 = r0.getLiveByteCastSinkService()
            if (r0 == 0) goto Lca
            X.0PLy r2 = r0.LJJLJ()
            if (r2 == 0) goto Lca
            java.lang.Class<X.0PLb> r0 = X.InterfaceC647480PLb.class
            com.bytedance.android.live.base.IService r1 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            X.0PLb r1 = (X.InterfaceC647480PLb) r1
            if (r1 == 0) goto Lca
            java.lang.String r0 = "PreviewMultiDeviceToolbarItem_ConnectDeviceInfoDialog"
            r1.LLL(r4, r0, r2, r3)
        Lca:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1444150nZi.LJJIFFI():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.0nZv, X.1Bcg] */
    public C1444150nZi(Context context, RoomCreateInfo.ConfigItem config, PreviewWidgetContext dataContext, StartLiveViewModel startLiveViewModel) {
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtGm1;
        C0PLW liveByteCastSinkService;
        super(config);
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataContext, "dataContext");
        this.L = startLiveViewModel;
        this.M = context;
        ?? r2 = new InterfaceC2213031Bcg() { // from class: X.0nZv
            @Override // X.InterfaceC2213031Bcg
            public final void LIZ(JsonObject jsonObject) {
            }

            @Override // X.InterfaceC2213031Bcg
            public final void onConnected(String scene) {
                Intrinsics.checkNotNullParameter(scene, "scene");
                ALogger.d("PreviewMultiDeviceToolbarItem", "onConnected");
                UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS861S0100000_30(this.LIZ, 236));
            }

            @Override // X.InterfaceC2213031Bcg
            public final void LIZIZ(int i, String deviceName, String disconnectReason) {
                Intrinsics.checkNotNullParameter(deviceName, "deviceName");
                Intrinsics.checkNotNullParameter(disconnectReason, "disconnectReason");
                ALogger.d("PreviewMultiDeviceToolbarItem", "onDisconnected");
                UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS861S0100000_30(this.LIZ, 237));
            }
        };
        this.N = r2;
        LJJIIZ();
        CopyOnWriteArrayList<LiveProGameByteSinkManager> copyOnWriteArrayList = LiveProGameByteSinkManager.LJIIJ;
        if (C0PLU.LIZJ()) {
            IBroadcastService iBroadcastService = (IBroadcastService) ServiceManager.getService(IBroadcastService.class);
            if (iBroadcastService != null && (liveByteCastSinkService = iBroadcastService.getLiveByteCastSinkService()) != 0) {
                liveByteCastSinkService.LJJLIL("douyin_screencast", r2);
            }
            if (startLiveViewModel != null && (interfaceC1162204ZtGm1 = startLiveViewModel.gm1()) != null) {
                DataContextExtensionKt.LIZ(interfaceC1162204ZtGm1, new ALambdaS914S0100000_30(this, 276));
            }
        }
    }
}
