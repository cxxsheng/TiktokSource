package com.bytedance.android.live.pushstream;

import X.AbstractC659440Pn1;
import X.C1621630sBy;
import X.C629360Ofb;
import X.C630610Ohc;
import X.C630620Ohd;
import X.C631190OiY;
import X.C637810OtE;
import X.C641020OyP;
import X.InterfaceC1448240ngJ;
import X.InterfaceC1450130njM;
import X.InterfaceC316240CLb;
import X.InterfaceC316340CLl;
import X.InterfaceC630960OiB;
import X.InterfaceC631040OiJ;
import X.InterfaceC636970Ors;
import X.InterfaceC639050OvE;
import X.InterfaceC639450Ovs;
import android.content.Context;
import android.view.SurfaceView;
import com.bytedance.android.live.broadcast.live.newstream.LiveStreamCenterController;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.pushstream.report.PushStreamReporter;
import com.bytedance.android.live.pushstream.utils.StreamSignHelper;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.android.livesdk.config.LIVE_WS_MESSAGE_PUSH_ENABLE;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.avframework.livestreamv2.core.ILayerControl;
import com.ss.avframework.livestreamv2.core.LiveCore;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class PushStreamService implements IPushStreamService {
    public LiveStream4 liveStream;
    public WeakReference<LiveStream4> pushLiveStream;

    @Override // com.bytedance.android.live.pushstream.IPushStreamService
    public InterfaceC316240CLb createGuestAudioFactory(Context context) {
        return null;
    }

    @Override // com.bytedance.android.live.pushstream.IPushStreamService
    public Client createGuestClient(Context context, C641020OyP c641020OyP) {
        return null;
    }

    @Override // com.bytedance.android.live.pushstream.IPushStreamService
    public void init() {
    }

    public PushStreamService() {
        ServiceManager.registerService(IPushStreamService.class, this);
    }

    @Override // com.bytedance.android.live.pushstream.IPushStreamService
    public InterfaceC639450Ovs getPushLiveStream() {
        WeakReference<LiveStream4> weakReference = this.pushLiveStream;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // com.bytedance.android.live.pushstream.IPushStreamService
    public void releaseRecordLiveStream() {
        LiveStream4 liveStream4 = this.liveStream;
        if (liveStream4 != null) {
            liveStream4.release();
        }
        this.liveStream = null;
    }

    @Override // com.bytedance.android.live.pushstream.IPushStreamService
    public JSONObject getClientDebugInfo() {
        LiveStream4 liveStream4;
        Client client;
        WeakReference<LiveStream4> weakReference = this.pushLiveStream;
        if (weakReference == null || (liveStream4 = weakReference.get()) == null || (client = liveStream4.LJIIJJI) == null) {
            return null;
        }
        return client.getDebugInfo();
    }

    @Override // com.bytedance.android.live.pushstream.IPushStreamService
    public LiveCore.Builder getLiveCoreBuilder() {
        LiveStream4 liveStream4;
        LiveCore liveCore;
        WeakReference<LiveStream4> weakReference = this.pushLiveStream;
        if (weakReference != null && (liveStream4 = weakReference.get()) != null && (liveCore = liveStream4.LJIIIZ) != null) {
            return liveCore.getBuilder();
        }
        return null;
    }

    @Override // com.bytedance.android.live.pushstream.IPushStreamService
    public JSONObject getLiveCoreDebugInfo() {
        LiveStream4 liveStream4;
        LiveCore liveCore;
        WeakReference<LiveStream4> weakReference = this.pushLiveStream;
        if (weakReference != null && (liveStream4 = weakReference.get()) != null && (liveCore = liveStream4.LJIIIZ) != null) {
            return liveCore.getDebugInfo();
        }
        return null;
    }

    @Override // com.bytedance.android.live.pushstream.IPushStreamService
    public double getRenderFps() {
        LiveStream4 liveStream4;
        LiveCore liveCore;
        ILayerControl layerControl;
        WeakReference<LiveStream4> weakReference = this.pushLiveStream;
        if (weakReference != null && (liveStream4 = weakReference.get()) != null && (liveCore = liveStream4.LJIIIZ) != null && (layerControl = liveCore.getLayerControl()) != null) {
            return layerControl.getRealRenderFps();
        }
        return -1.0d;
    }

    @Override // com.bytedance.android.live.pushstream.IPushStreamService
    public Map<String, String> getFpsInfo() {
        LiveStream4 liveStream4;
        double dLIZJ;
        ILayerControl layerControl;
        WeakReference<LiveStream4> weakReference = this.pushLiveStream;
        if (weakReference != null && (liveStream4 = weakReference.get()) != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            C629360Ofb c629360Ofb = liveStream4.LJJIIJZLJL;
            double realRenderFps = -1.0d;
            if (c629360Ofb != null) {
                dLIZJ = c629360Ofb.LIZJ();
            } else {
                dLIZJ = -1.0d;
            }
            linkedHashMap.put("videoCaptureFps", String.valueOf(dLIZJ));
            linkedHashMap.put("streamFps", String.valueOf(liveStream4.LJIILJJIL));
            LiveCore liveCore = liveStream4.LJIIIZ;
            if (liveCore != null && (layerControl = liveCore.getLayerControl()) != null) {
                realRenderFps = layerControl.getRealRenderFps();
            }
            linkedHashMap.put("previewFps", String.valueOf(realRenderFps));
            return linkedHashMap;
        }
        return null;
    }

    @Override // com.bytedance.android.live.pushstream.IPushStreamService
    public InterfaceC316340CLl createStreamSignHelper(IRoom iRoom) {
        return new StreamSignHelper(iRoom);
    }

    @Override // com.bytedance.android.live.pushstream.IPushStreamService
    public InterfaceC639050OvE getLiveStreamController(Context context) {
        return new LiveStreamCenterController(context);
    }

    @Override // com.bytedance.android.live.pushstream.IPushStreamService
    public InterfaceC639450Ovs createLiveStreamWithConfig(C630610Ohc config) {
        Intrinsics.checkNotNullParameter(config, "config");
        LiveStream4 liveStream4 = new LiveStream4(config);
        this.pushLiveStream = new WeakReference<>(liveStream4);
        return liveStream4;
    }

    @Override // com.bytedance.android.live.pushstream.IPushStreamService
    public InterfaceC639450Ovs getRecordLiveStream(Context context) {
        LiveStream4 liveStream4 = this.liveStream;
        if (liveStream4 == null) {
            C630620Ohd c630620Ohd = new C630620Ohd(context);
            c630620Ohd.LJIL = C1621630sBy.LJJIII(R.string.__res_0x7f11b062);
            c630620Ohd.LJJIIZ = new InterfaceC636970Ors() { // from class: X.0OsJ
                @Override // X.InterfaceC636970Ors
                public final void LIZ(String str, JSONObject jSONObject) throws JSONException {
                    int i;
                    if (jSONObject == null) {
                        return;
                    }
                    String strOptString = jSONObject.optString("mode", "");
                    if (Intrinsics.areEqual(strOptString, "push")) {
                        return;
                    }
                    if (!Intrinsics.areEqual("live_client_monitor_log", str)) {
                        ((InterfaceC936960aNf) ServiceManager.LJIIJ(InterfaceC936960aNf.class)).monitorCommonLog(str, jSONObject);
                        return;
                    }
                    try {
                        if (Intrinsics.areEqual("live_client_monitor_log", str) && Intrinsics.areEqual("rtc", strOptString)) {
                            boolean zLJII = C1461740o25.LJII();
                            Boolean value = LIVE_WS_MESSAGE_PUSH_ENABLE.INSTANCE.getValue();
                            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                            if (!value.booleanValue()) {
                                if (!zLJII) {
                                    i = 0;
                                } else {
                                    i = 1;
                                }
                            } else if (!zLJII) {
                                i = 2;
                            } else {
                                i = 3;
                            }
                            jSONObject.put("live_message_fetch_type", i);
                            ((InterfaceC936960aNf) ServiceManager.LJIIJ(InterfaceC936960aNf.class)).monitorCommonLog(str, jSONObject);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.pus1.mon.pus52", "upl", "java/lang/Exception", ProfileManager.VERSION);
                        Logger.e("uploadLog", e.getMessage());
                    }
                }
            };
            c630620Ohd.LJIJJ = new InterfaceC630960OiB() { // from class: X.0OiR
                @Override // X.InterfaceC630960OiB
                public final void i() {
                }

                @Override // X.InterfaceC630960OiB
                public final void e(String str, Throwable th) {
                    ALogger.e("live-stream-sdk", str, th);
                }
            };
            c630620Ohd.LJIJ = 0;
            c630620Ohd.LJJIIZI = new InterfaceC631040OiJ() { // from class: X.0OiW
            };
            C630610Ohc c630610OhcLIZ = c630620Ohd.LIZ();
            Intrinsics.checkNotNull(c630610OhcLIZ);
            LiveStream4 liveStream42 = new LiveStream4(c630610OhcLIZ);
            this.liveStream = liveStream42;
            return liveStream42;
        }
        return liveStream4;
    }

    @Override // com.bytedance.android.live.pushstream.IPushStreamService
    public InterfaceC1450130njM getStreamReporter(IRoom room, InterfaceC1448240ngJ statusResultListener) {
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(statusResultListener, "statusResultListener");
        return new PushStreamReporter(room, statusResultListener);
    }

    @Override // com.bytedance.android.live.pushstream.IPushStreamService
    public AbstractC659440Pn1 getCameraCaptureInst(SurfaceView surfaceView, InterfaceC639450Ovs liveStream) {
        Intrinsics.checkNotNullParameter(surfaceView, "surfaceView");
        Intrinsics.checkNotNullParameter(liveStream, "liveStream");
        return new C637810OtE(surfaceView, liveStream, false);
    }

    @Override // com.bytedance.android.live.pushstream.IPushStreamService
    public AbstractC659440Pn1 getVoiceRoomCameraCaptureInst(SurfaceView surfaceView, InterfaceC639450Ovs liveStream) {
        Intrinsics.checkNotNullParameter(surfaceView, "surfaceView");
        Intrinsics.checkNotNullParameter(liveStream, "liveStream");
        return new C637810OtE(surfaceView, liveStream, true);
    }

    @Override // com.bytedance.android.live.pushstream.IPushStreamService
    public InterfaceC316240CLb createFriendRoomAudioFactory(Context context, final int i, C631190OiY params) {
        Intrinsics.checkNotNullParameter(params, "params");
        new InterfaceC316240CLb(i) { // from class: X.0OiU
            @Override // X.InterfaceC316240CLb
            public final InterfaceC639450Ovs getLiveStream() {
                return null;
            }

            @Override // X.InterfaceC316240CLb
            public final LiveCore getLiveCore() {
                throw null;
            }

            @Override // X.InterfaceC316240CLb
            public final void release() {
                throw null;
            }

            {
                Intrinsics.checkNotNullParameter(null, "params");
                throw null;
            }

            @Override // X.InterfaceC316240CLb
            public final Client LJLJJL(C641020OyP c641020OyP) {
                if (!HeliosOptimize.shouldSkip(9200012, null)) {
                    Object[] objArr = {"friend room create"};
                    if (!HeliosOptimize.shouldSkip(9200012, null, objArr)) {
                        HeliosApiHook heliosApiHook = new HeliosApiHook();
                        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)V");
                        extraInfo.setHashTokenValue(-1530172833);
                        extraInfo.psm = 0;
                        if (heliosApiHook.preInvoke(9200012, "com/bytedance/android/live/pushstream/ILiveStream", "startAudioCapture", null, objArr, "void", extraInfo).isIntercept() && !HeliosOptimize.shouldSkip(9200009, null)) {
                            Object[] objArr2 = new Object[0];
                            if (!HeliosOptimize.shouldSkip(9200009, null, objArr2)) {
                                HeliosApiHook heliosApiHook2 = new HeliosApiHook();
                                ExtraInfo extraInfo2 = new ExtraInfo(false, "()V");
                                extraInfo2.setHashTokenValue(-1530172833);
                                extraInfo2.psm = 0;
                                if (heliosApiHook2.preInvoke(9200009, "com/bytedance/android/live/pushstream/ILiveStream", "startVideoCapture", null, objArr2, "void", extraInfo2).isIntercept()) {
                                    throw null;
                                }
                                throw null;
                            }
                            throw null;
                        }
                        throw null;
                    }
                    throw null;
                }
                throw null;
            }

            @Override // X.InterfaceC316240CLb
            public final void LJZL(boolean z, String reason) {
                Intrinsics.checkNotNullParameter(reason, "reason");
                if (!HeliosOptimize.shouldSkip(9200014, null)) {
                    Object[] objArr = {Boolean.valueOf(z), reason};
                    if (!HeliosOptimize.shouldSkip(9200014, null, objArr)) {
                        HeliosApiHook heliosApiHook = new HeliosApiHook();
                        ExtraInfo extraInfo = new ExtraInfo(false, "(ZLjava/lang/String;)V");
                        extraInfo.setHashTokenValue(-709526491);
                        extraInfo.psm = 0;
                        if (heliosApiHook.preInvoke(9200014, "com/bytedance/android/live/pushstream/ILiveStream", "setAudioMute", null, objArr, "void", extraInfo).isIntercept()) {
                            return;
                        } else {
                            throw null;
                        }
                    }
                    throw null;
                }
                throw null;
            }
        };
        throw null;
    }
}
