package com.bytedance.android.live.broadcast.live.widget.roombind;

import X.C04YG;
import X.C06GQ;
import X.C0BVO;
import X.C0PM3;
import X.C0QJA;
import X.C0QJM;
import X.C0QJO;
import X.C0QK6;
import X.C1132004Od;
import X.C1422740n1B;
import X.C1450620nk9;
import X.C2359291HGy;
import X.C672360QIt;
import X.C936910aNa;
import X.InterfaceC1162704Zy;
import X.InterfaceC1583400rCJ;
import X.InterfaceC1702406ep;
import X.InterfaceC639050OvE;
import X.InterfaceC639450Ovs;
import Y.AConsumerS102S0100000_15;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.broadcast.api.monitor.LiveStreamCodeMonitor;
import com.bytedance.android.live.broadcast.live.streampage.BroadcastRoomMediaCorePath;
import com.bytedance.android.live.broadcast.monitor.LiveBroadcastBaseMonitor;
import com.bytedance.android.live.broadcast.monitor.LiveBroadcastRoomCoreMonitor;
import com.bytedance.android.live.broadcast.preview.inter.BroadcastLiveStreamPool;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.room.api.IDiscoveryService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class BroadcastCommonOnRoomBindWidget extends C0QJM {
    @Override // X.C0QJM, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
    }

    @Override // X.C0QJM
    public final void Ig() {
        BroadcastRoomMediaCorePath broadcastRoomMediaCorePath;
        C0PM3 c0pm3 = new C0PM3() { // from class: com.bytedance.android.live.broadcast.live.widget.roombind.BroadcastCommonOnRoomBindWidget$onLoad$callback$1
            @Override // X.C0PM3, X.InterfaceC631080OiN
            public final void onReconnect() {
                LiveStreamCodeMonitor.LIZIZ(3);
            }

            @Override // X.C0PM3, X.InterfaceC631080OiN
            public final void onReconnected() {
                RoomContext roomContextLIZLLL;
                InterfaceC1162704Zy<C0BVO> interfaceC1162704ZyPo1;
                C0BVO value;
                LiveStreamCodeMonitor.LIZIZ(4);
                if (!C06GQ.LIZ.getValue().LIZ() || (roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3)) == null || (interfaceC1162704ZyPo1 = roomContextLIZLLL.po1()) == null || (value = interfaceC1162704ZyPo1.getValue()) == null || !value.isEngineOn()) {
                    C1422740n1B.LIZ(R.string.__res_0x7f11a462);
                }
                HashMap map = new HashMap();
                map.put(PushMessageHelper.ERROR_TYPE, "2");
                C2359291HGy.LIZLLL().sendLog("livesdk_anchor_network_error", map, new Object[0]);
            }

            @Override // X.C0PM3, X.InterfaceC631080OiN
            public final void onStreamStart() {
                InterfaceC1702406ep<ViewModel> interfaceC1702406epSl1;
                Object obj;
                C0QK6 c0qk6;
                BroadcastRoomMediaCorePath broadcastRoomMediaCorePath2;
                InterfaceC639050OvE interfaceC639050OvE;
                InterfaceC639450Ovs liveStream;
                LiveStreamCodeMonitor.LIZIZ(2);
                ((IPerformanceManager) ServiceManager.LJIIJ(IPerformanceManager.class)).startPushStreamMonitor(UGCMonitor.TYPE_VIDEO);
                C1132004Od.LIZ.getClass();
                Observable.timer(1L, TimeUnit.SECONDS).subscribeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this.a, 19), 11));
                C04YG c04yg = RoomContext.R9;
                DataCenter dataCenter = this.a.dataCenter;
                c04yg.getClass();
                RoomContext roomContextLIZ = C04YG.LIZ(0L, dataCenter);
                if (roomContextLIZ != null && (interfaceC1702406epSl1 = roomContextLIZ.Sl1()) != null && (obj = (ViewModel) interfaceC1702406epSl1.getValue()) != null) {
                    BroadcastCommonOnRoomBindWidget broadcastCommonOnRoomBindWidget = this.a;
                    if ((obj instanceof InterfaceC1583400rCJ) && (c0qk6 = broadcastCommonOnRoomBindWidget.a) != null && (broadcastRoomMediaCorePath2 = c0qk6.j) != null && (interfaceC639050OvE = broadcastRoomMediaCorePath2.j) != null && (liveStream = interfaceC639050OvE.getLiveStream()) != null) {
                        ((InterfaceC1583400rCJ) obj).getLiveStream().LIZLLL(liveStream);
                    }
                }
                RoomContext roomContextLIZ2 = C04YG.LIZ(0L, this.a.dataCenter);
                if (roomContextLIZ2 != null) {
                    roomContextLIZ2.n7 = true;
                }
            }

            @Override // X.C0PM3, X.InterfaceC631080OiN
            public final void onInfo(float f) {
                IService iServiceLJIIJ = ServiceManager.LJIIJ(IPerformanceManager.class);
                Intrinsics.checkNotNullExpressionValue(iServiceLJIIJ, "requireService(...)");
                IPerformanceManager iPerformanceManager = (IPerformanceManager) iServiceLJIIJ;
                iPerformanceManager.getStreamRealFps();
                iPerformanceManager.getStreamRenderFps();
                iPerformanceManager.getVideoCaptureFps();
            }

            @Override // X.C0PM3, X.InterfaceC631080OiN
            public final void onNetworkStatus(int i) {
                IDiscoveryService iDiscoveryService = (IDiscoveryService) ServiceManager.LJIIJ(IDiscoveryService.class);
                DataCenter dataCenter = this.a.dataCenter;
                Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
                iDiscoveryService.onNetworkStatus(i, dataCenter);
                LiveBroadcastRoomCoreMonitor.LIZ(i);
            }

            @Override // X.C0PM3, X.InterfaceC631080OiN
            public final void onStreamEndWithReason(int i, C0QJA c0qja, int i2, String str, int i3) throws JSONException {
                String strRelease;
                C0QK6 c0qk6;
                InterfaceC639050OvE interfaceC639050OvELIZIZ;
                String string;
                if (i == 3) {
                    C1422740n1B.LIZ(R.string.__res_0x7f11a400);
                }
                String strValueOf = "";
                if (i > 0) {
                    C1422740n1B.LIZ(R.string.__res_0x7f11a3fd);
                    LiveBroadcastBaseMonitor.LJ(i2, str, false);
                    if (c0qja != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(str);
                        sb.append("  category_code: ");
                        sb.append(c0qja.LIZ);
                        sb.append(" error_code:");
                        sb.append(c0qja.LIZIZ);
                        sb.append(" exception: ");
                        Exception exc = c0qja.LIZJ;
                        if (exc == null || (string = exc.toString()) == null) {
                            string = "";
                        }
                        sb.append(string);
                        strRelease = StringBuilderCache.release(sb);
                    } else {
                        strRelease = str;
                    }
                    LiveBroadcastBaseMonitor.LJFF(strRelease, i3, 4);
                    C1450620nk9.LIZ(this.a.dataCenter);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("room close onStreamEnd code:");
                    sb2.append(i);
                    ALogger.d("BroadcastCommonOnRoomBindWidget", StringBuilderCache.release(sb2));
                    if (C672360QIt.LIZ.getValue().booleanValue() && (c0qk6 = this.a.a) != null && c0qk6.j != null && (interfaceC639050OvELIZIZ = BroadcastLiveStreamPool.LIZIZ()) != null) {
                        interfaceC639050OvELIZIZ.stop();
                    }
                }
                if (c0qja != null) {
                    BroadcastCommonOnRoomBindWidget broadcastCommonOnRoomBindWidget = this.a;
                    int i4 = c0qja.LIZ;
                    Exception exc2 = c0qja.LIZJ;
                    if (exc2 != null) {
                        strValueOf = String.valueOf(exc2);
                    }
                    broadcastCommonOnRoomBindWidget.Jg("live_core_stream_end_close_live", i4, strValueOf);
                } else {
                    this.a.Jg("live_core_stream_end_close_live", 0, "");
                }
                HashMap map = new HashMap(2);
                map.put("errCode", String.valueOf(i2));
                map.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, str);
                LiveStreamCodeMonitor.LIZIZ(5);
            }
        };
        C0QK6 c0qk6 = this.a;
        if (c0qk6 != null && (broadcastRoomMediaCorePath = c0qk6.j) != null) {
            broadcastRoomMediaCorePath.LJIIIZ(c0pm3);
        }
    }

    public final void Jg(String str, int i, String str2) throws JSONException {
        LiveMode liveMode;
        C0QJO c0qjo;
        JSONObject jSONObject = new JSONObject();
        BaseMonitor.LJIILJJIL(jSONObject, "type", "live_core_stream_end_close_live");
        BaseMonitor.LJIIL(jSONObject, "error_code", i);
        BaseMonitor.LJIILJJIL(jSONObject, "error_msg", str2);
        C936910aNa.LJIIIIZZ("ttlive_anchor_close_room", 1, jSONObject);
        C0QK6 c0qk6 = this.a;
        if (c0qk6 != null && (c0qjo = (C0QJO) c0qk6.LIZJ()) != null) {
            liveMode = c0qjo.LJ;
        } else {
            liveMode = null;
        }
        LiveBroadcastBaseMonitor.LIZ(liveMode, "live_core_stream_end_close_live", i, str2);
    }
}
