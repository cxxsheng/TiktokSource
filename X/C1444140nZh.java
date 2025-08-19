package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.api.model.RoomCreateInfo;
import com.bytedance.android.live.broadcast.liveprocast.service.LiveProByteSinkManager;
import com.bytedance.android.live.broadcast.preview.PreviewWidgetContext;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.preview.toolbar.PreviewSimpleToolbarItem;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.NewBroadcastMonitor;
import com.bytedance.android.live.core.utils.ToastUtil;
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

/* renamed from: X.0nZh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1444140nZh extends PreviewSimpleToolbarItem {
    public final StartLiveViewModel L;
    public final Context M;
    public final C1444270nZu N;

    @Override // com.bytedance.android.live.broadcast.preview.toolbar.BasePreviewToolbarItem
    public final void LJIIIIZZ() {
        C0PLW liveByteCastSinkService;
        super.LJIIIIZZ();
        ALogger.i("PreviewDualDeviceToolbarItem", "onDestroy");
        IBroadcastService iBroadcastService = (IBroadcastService) ServiceManager.getService(IBroadcastService.class);
        if (iBroadcastService != null && (liveByteCastSinkService = iBroadcastService.getLiveByteCastSinkService()) != null) {
            liveByteCastSinkService.LJLIIIL("douyin_camera", this.N);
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
        ALogger.i("PreviewDualDeviceToolbarItem", StringBuilderCache.release(sb));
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
            currentScene = "douyin_camera";
        }
        ALogger.d("PreviewDualDeviceToolbarItem", "updateButtonStatus");
        if (zIsConnected && Intrinsics.areEqual(currentScene, "douyin_camera")) {
            str = "已连接手机摄像头";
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

    @Override // com.bytedance.android.live.broadcast.preview.toolbar.PreviewSimpleToolbarItem
    public final void LJJIFFI() {
        C0PLW liveByteCastSinkService;
        String currentScene;
        C0PLW liveByteCastSinkService2;
        C0PLW liveByteCastSinkService3;
        C647710PLy c647710PLyLJJLJ;
        InterfaceC647480PLb interfaceC647480PLb;
        InterfaceC312150C5i interfaceC312150C5i;
        super.LJJIFFI();
        ALogger.d("PreviewDualDeviceToolbarItem", "onClick");
        if (LJJIIJZLJL()) {
            ToastUtil.centerToast("视频聊天室暂不支持外接摄像头");
            return;
        }
        boolean zIsConnected = false;
        if (C06KB.LIZ.getValue().LIZLLL() && (interfaceC312150C5i = (InterfaceC312150C5i) ServiceManager.getService(InterfaceC312150C5i.class)) != null && interfaceC312150C5i.isConnected()) {
            ALogger.i("PreviewDualDeviceToolbarItem", "external camera isConnected");
            ToastUtil.centerToast("相机连接过程中暂不支持设置");
            return;
        }
        Context context = this.M;
        if (context instanceof FragmentActivity) {
            FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            IBroadcastService iBroadcastService = (IBroadcastService) ServiceManager.getService(IBroadcastService.class);
            if (iBroadcastService != null) {
                liveByteCastSinkService = iBroadcastService.getLiveByteCastSinkService();
                if (liveByteCastSinkService != null) {
                    zIsConnected = liveByteCastSinkService.isConnected();
                }
            } else {
                liveByteCastSinkService = null;
            }
            if (liveByteCastSinkService == null || (currentScene = liveByteCastSinkService.getCurrentScene()) == null) {
                currentScene = "douyin_camera";
            }
            if (zIsConnected) {
                if (!Intrinsics.areEqual(currentScene, "douyin_camera")) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("LiveByteCastSinkService isConnected, curScene: ");
                    sb.append(currentScene);
                    ALogger.i("PreviewDualDeviceToolbarItem", StringBuilderCache.release(sb));
                    if (Intrinsics.areEqual(currentScene, "douyin_screencast")) {
                        ToastUtil.centerToast("手游多设备直播过程中暂不支持设置");
                        return;
                    } else {
                        if (!Intrinsics.areEqual(currentScene, "external_camera")) {
                            return;
                        }
                        ToastUtil.centerToast("相机连接过程中暂不支持设置");
                        return;
                    }
                }
                IBroadcastService iBroadcastService2 = (IBroadcastService) ServiceManager.getService(IBroadcastService.class);
                if (iBroadcastService2 != null && (liveByteCastSinkService3 = iBroadcastService2.getLiveByteCastSinkService()) != null && (c647710PLyLJJLJ = liveByteCastSinkService3.LJJLJ()) != null && (interfaceC647480PLb = (InterfaceC647480PLb) ServiceManager.getService(InterfaceC647480PLb.class)) != null) {
                    interfaceC647480PLb.LLL(supportFragmentManager, "PreviewDualDeviceToolbarItem_ConnectDeviceInfoDialog", c647710PLyLJJLJ, "douyin_camera");
                    return;
                }
                return;
            }
            IBroadcastService iBroadcastService3 = (IBroadcastService) ServiceManager.getService(IBroadcastService.class);
            if (iBroadcastService3 != null && (liveByteCastSinkService2 = iBroadcastService3.getLiveByteCastSinkService()) != null) {
                liveByteCastSinkService2.LLJZ("douyin_camera", null, false);
            }
            InterfaceC647480PLb interfaceC647480PLb2 = (InterfaceC647480PLb) ServiceManager.getService(InterfaceC647480PLb.class);
            if (interfaceC647480PLb2 != null) {
                interfaceC647480PLb2.y0(supportFragmentManager);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.0nZu, X.1Bcg] */
    public C1444140nZh(Context context, RoomCreateInfo.ConfigItem config, PreviewWidgetContext dataContext, StartLiveViewModel startLiveViewModel) {
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtGm1;
        C0PLW liveByteCastSinkService;
        super(config);
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataContext, "dataContext");
        this.L = startLiveViewModel;
        this.M = context;
        ?? r2 = new InterfaceC2213031Bcg() { // from class: X.0nZu
            @Override // X.InterfaceC2213031Bcg
            public final void LIZ(JsonObject jsonObject) {
            }

            @Override // X.InterfaceC2213031Bcg
            public final void onConnected(String scene) {
                Intrinsics.checkNotNullParameter(scene, "scene");
                ALogger.d("PreviewDualDeviceToolbarItem", "onConnected");
                UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS861S0100000_30(this.LIZ, 231));
            }

            @Override // X.InterfaceC2213031Bcg
            public final void LIZIZ(int i, String deviceName, String disconnectReason) {
                Intrinsics.checkNotNullParameter(deviceName, "deviceName");
                Intrinsics.checkNotNullParameter(disconnectReason, "disconnectReason");
                ALogger.d("PreviewDualDeviceToolbarItem", "onDisconnected");
                UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS861S0100000_30(this.LIZ, 232));
            }
        };
        this.N = r2;
        LJJIIZ();
        CopyOnWriteArrayList<LiveProByteSinkManager> copyOnWriteArrayList = LiveProByteSinkManager.LJIIIIZZ;
        if (C0PLS.LIZJ()) {
            IBroadcastService iBroadcastService = (IBroadcastService) ServiceManager.getService(IBroadcastService.class);
            if (iBroadcastService != null && (liveByteCastSinkService = iBroadcastService.getLiveByteCastSinkService()) != 0) {
                liveByteCastSinkService.LJJLIL("douyin_camera", r2);
            }
            if (startLiveViewModel != null && (interfaceC1162204ZtGm1 = startLiveViewModel.gm1()) != null) {
                DataContextExtensionKt.LIZ(interfaceC1162204ZtGm1, new ALambdaS914S0100000_30(this, 271));
            }
        }
    }
}
