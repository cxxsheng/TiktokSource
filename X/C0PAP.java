package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceBusiness;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceEvent;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.android.livesdk.config.LiveKtvRealtimeChorusDynamicSettingConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.ss.avframework.livestreamv2.core.ILayerControl;
import com.ss.bytertc.engine.NetworkTimeInfo;
import com.ss.bytertc.engine.data.RemoteStreamKey;
import com.ss.bytertc.engine.data.StreamSycnInfoConfig;
import com.ss.bytertc.engine.data.VideoFrameInfo;
import com.ss.bytertc.engine.type.NetworkDetectionLinkType;
import com.ss.bytertc.engine.type.NetworkQualityStats;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0PAP, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PAP {
    public final String LIZ;
    public final C0C8C LIZIZ;
    public final C0PAO LIZJ;

    public final void LIZIZ(JsonObject jsonObject, String str) {
        InterfaceC314510CEk interfaceC314510CEkDynamicService;
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && (interfaceC314510CEkDynamicService = iInteractService.dynamicService()) != null) {
            interfaceC314510CEkDynamicService.X3(this.LIZ, jsonObject, str, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0CL2, X.0PAO] */
    public C0PAP(String businessId, C0C8C c0c8c) {
        C0C8G c0c8g;
        C0CBI c0cbiLJLJLJ;
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        this.LIZ = businessId;
        this.LIZIZ = c0c8c;
        ?? r1 = new C0CIM() { // from class: X.0PAO
            @Override // X.C0CIM, X.C0CL2
            public /* bridge */ /* synthetic */ void E7(int i) {
            }

            @Override // X.C0CIM, X.C0CL2
            public /* bridge */ /* synthetic */ void Ed(int i, int i2) {
            }

            @Override // X.C0CIM, X.C0CL2, X.C0CL8
            public /* bridge */ /* synthetic */ void LJJJI(String str, ByteBuffer byteBuffer, int i) {
            }

            @Override // X.C0CIM, X.C0CL2
            public /* bridge */ /* synthetic */ void LLIZLLLIL(String str, String str2) {
                C0PAR.LIZIZ(str, str2);
            }

            @Override // X.C0CIM, X.C0CL2, X.C0CL8
            public /* bridge */ /* synthetic */ void LLJLL(String str) {
            }

            @Override // X.C0CIM, X.C0CL2
            public /* bridge */ /* synthetic */ void LLLI(String str, String str2) {
                C0PAR.LIZ(str, str2);
            }

            @Override // X.C0CIM, X.C0CL2, X.C0CL8
            public /* bridge */ /* synthetic */ void LLLJL(String str, int i) {
            }

            @Override // X.C0CIM, X.C0CL2, X.C0CL8
            public /* bridge */ /* synthetic */ void LLLLLLZ(String str, VideoFrameInfo videoFrameInfo) {
            }

            @Override // X.C0CIM, X.C0CL2
            public /* bridge */ /* synthetic */ void LLLLLZ(String str, String str2) {
                C0PAR.LIZJ(str, str2);
            }

            @Override // X.C0CIM, X.C0CL2
            public void Nb(int i, String deviceId, int i2) {
                Intrinsics.checkNotNullParameter(deviceId, "deviceId");
            }

            @Override // X.C0CIM, X.C0CL2
            public /* bridge */ /* synthetic */ void U5(RemoteStreamKey remoteStreamKey, StreamSycnInfoConfig.SyncInfoStreamType syncInfoStreamType, ByteBuffer byteBuffer) {
                C0PAR.LJ(remoteStreamKey, syncInfoStreamType, byteBuffer);
            }

            @Override // X.C0CIM, X.C0CL2
            public void Yd(int i, int i2, String taskId) {
                Intrinsics.checkNotNullParameter(taskId, "taskId");
            }

            @Override // X.C0CIM, X.C0CL2
            public /* bridge */ /* synthetic */ void i4() {
                C0C8Z.LJIJI(this);
            }

            @Override // X.C0CIM, X.C0CL2
            public void C7() {
                long j;
                C0C8G c0c8g2;
                C0CBI c0cbiLJLJLJ2;
                Client client;
                NetworkTimeInfo networkTimeInfoLLIIIZ;
                C0C8C c0c8c2 = this.a.LIZIZ;
                if (c0c8c2 != null && (c0c8g2 = (C0C8G) c0c8c2.getScopeServiceOrNullInMultiLinkRoom(C0C8G.class)) != null && (c0cbiLJLJLJ2 = c0c8g2.LJLJLJ()) != null && (client = c0cbiLJLJLJ2.getClient()) != null && (networkTimeInfoLLIIIZ = client.LLIIIZ()) != null) {
                    j = networkTimeInfoLLIIIZ.timestamp;
                } else {
                    j = 0;
                }
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty("sub_type", "chorus");
                jsonObject.addProperty("ntp_time", Long.valueOf(j));
                jsonObject.addProperty("current_time", Long.valueOf(System.currentTimeMillis()));
                this.a.LIZIZ(jsonObject, "onNtpTimeSynchronizationCompleted");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onNtpTimeSynchronizationCompleted, ntp: ");
                sb.append(j);
                ALogger.i("ChorusJsbService", StringBuilderCache.release(sb));
            }

            @Override // X.C0CIM, X.C0CL2
            /* renamed from: if */
            public void mo7if(NetworkQualityStats localQuality, NetworkQualityStats[] remoteQualities) {
                Intrinsics.checkNotNullParameter(localQuality, "localQuality");
                Intrinsics.checkNotNullParameter(remoteQualities, "remoteQualities");
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty("sub_type", "chorus");
                jsonObject.addProperty("rtt", Integer.valueOf(localQuality.rtt));
                jsonObject.addProperty("fraction_lost", Double.valueOf(localQuality.fractionLost));
                jsonObject.addProperty("tx_quality", Integer.valueOf(localQuality.txQuality));
                this.a.LIZIZ(jsonObject, "onNetworkQuality");
            }

            @Override // X.C0CIM, X.C0CL2
            public void n6(String interactId, int i) {
                Intrinsics.checkNotNullParameter(interactId, "interactId");
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty("sub_type", "chorus");
                jsonObject.addProperty("audio_device_loop_delay", Integer.valueOf(i));
                this.a.LIZIZ(jsonObject, "onAudioDeviceLoopDelayUpdate");
            }

            @Override // X.C0CIM, X.C0CL2, X.C0CL8
            public void LJJ(String interactId, Boolean bool) {
                Intrinsics.checkNotNullParameter(interactId, "interactId");
                if (interactId.length() != 0 && bool != null && !Intrinsics.areEqual(bool, Boolean.TRUE)) {
                    String accompanimentRobotPrefix = ((LiveKtvRealtimeChorusDynamicSettingConfig) KtvSettingHelper.LJLLI.getValue()).getAccompanimentRobotPrefix();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(accompanimentRobotPrefix);
                    sb.append(C309430Bxq.LIZ());
                    if (Intrinsics.areEqual(interactId, StringBuilderCache.release(sb))) {
                        JsonObject jsonObject = new JsonObject();
                        jsonObject.addProperty("sub_type", "chorus");
                        jsonObject.addProperty("interactId", interactId);
                        jsonObject.addProperty("mute", bool);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onRemoteAudioMute, interactId: ");
                        sb2.append(interactId);
                        sb2.append(", mute: ");
                        sb2.append(bool);
                        ALogger.i("ChorusJsbService", StringBuilderCache.release(sb2));
                        this.a.LIZIZ(jsonObject, "onUserPublishStreamAudio");
                    }
                }
            }

            @Override // X.C0CIM, X.C0CL2, X.C0CL8
            public void LJJJ(String str, ILayerControl.ILayer iLayer, int i, int i2) throws JSONException {
                if (!C0CDM.LIZ.getValue().booleanValue()) {
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onFirstRemoteVideoFrameRender, linkId: ");
                sb.append(str);
                ALogger.i("ChorusJsbService", StringBuilderCache.release(sb));
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty("sub_type", "chorus");
                jsonObject.addProperty("linkId", str);
                this.a.LIZIZ(jsonObject, "onFirstRemoteVideoFrameDecode");
                C0PAN.LIZ(str);
            }

            @Override // X.C0CIM, X.C0CL2, X.C0CL8
            public void LJZ(String str, ILayerControl.ILayer iLayer, int i, int i2) throws JSONException {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onFirstRemoteVideoFrame, linkId: ");
                sb.append(str);
                ALogger.i("ChorusJsbService", StringBuilderCache.release(sb));
                if (C0CDM.LIZ.getValue().booleanValue()) {
                    return;
                }
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty("sub_type", "chorus");
                jsonObject.addProperty("linkId", str);
                this.a.LIZIZ(jsonObject, "onFirstRemoteVideoFrameDecode");
                C0PAN.LIZ(str);
            }

            @Override // X.C0CIM, X.C0CL2
            public void eg(NetworkDetectionLinkType type, int i, int i2, double d, int i3, int i4) {
                Intrinsics.checkNotNullParameter(type, "type");
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty("sub_type", "chorus");
                jsonObject.addProperty("rtt", Integer.valueOf(i2));
                jsonObject.addProperty("fraction_lost", Double.valueOf(d));
                this.a.LIZIZ(jsonObject, "onNetworkDetectionResult");
            }
        };
        this.LIZJ = r1;
        if (c0c8c != null && (c0c8g = (C0C8G) c0c8c.getScopeServiceOrNullInMultiLinkRoom(C0C8G.class)) != null && (c0cbiLJLJLJ = c0c8g.LJLJLJ()) != 0) {
            c0cbiLJLJLJ.LJIILJJIL(r1);
        }
    }

    public final void LIZ(String source, boolean z) throws JSONException {
        int i;
        Intrinsics.checkNotNullParameter(source, "source");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCheckPerMissionResult, result: ");
        sb.append(z);
        ALogger.i("ChorusJsbService", StringBuilderCache.release(sb));
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("sub_type", "chorus");
        jsonObject.addProperty("Success", Boolean.valueOf(z));
        LIZIZ(jsonObject, "onCheckPermissionFinished");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("check_result", z);
        jSONObject.put("source", source);
        MultiTraceData$TraceBusiness multiTraceData$TraceBusinessLIZIZ = C0PAN.LIZIZ();
        MultiTraceData$TraceEvent multiTraceData$TraceEvent = MultiTraceData$TraceEvent.JoinChorus;
        if (z) {
            i = 0;
        } else {
            i = -1;
        }
        C936650aNA.LIZIZ(multiTraceData$TraceBusinessLIZIZ, multiTraceData$TraceEvent, "checkPermission", i, null, jSONObject, 80);
    }
}
