package X;

import com.GlobalProxyLancet;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.live.xplay.basic.XplayCoreService;
import com.bytedance.android.live.xplay.basic.XplayMonitorSession;
import com.bytedance.android.live.xplay.basic.api.XplayBasicState;
import com.bytedance.android.live.xplay.basic.api.XplayErrorCode;
import com.bytedance.android.live.xplay.basic.api.XplayException;
import com.bytedance.android.live.xplay.basic.log.XplayLog;
import com.bytedance.android.livehostapi.business.depend.xplay.IByteRtcVideoFrame;
import com.bytedance.android.livehostapi.business.depend.xplay.IXplayAudioCallback;
import com.bytedance.android.livehostapi.business.depend.xplay.IXplayInstanceApi;
import com.bytedance.android.livehostapi.business.depend.xplay.IXplayPlayerCallback;
import com.bytedance.android.livehostapi.business.depend.xplay.IXplayVideoCallback;
import com.bytedance.android.livehostapi.business.depend.xplay.PlayerEvent;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.avframework.opengl.YuvHelper;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0oRe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1477590oRe implements IXplayPlayerCallback, IXplayVideoCallback, IXplayAudioCallback {
    public final IXplayInstanceApi LIZ;
    public final /* synthetic */ XplayCoreService LIZIZ;

    @Override // com.bytedance.android.livehostapi.business.depend.xplay.IXplayPlayerCallback
    public final void onInitSuccess() {
        XplayLog.LIZ("XplayCoreService", "onInitSuccess");
        this.LIZIZ.LJIILIIL(XplayBasicState.Loaded);
    }

    @Override // com.bytedance.android.livehostapi.business.depend.xplay.IXplayPlayerCallback
    public final void onPlaySuccess() {
        XplayLog.LIZ("XplayCoreService", "onPlaySuccess");
        this.LIZIZ.c.getClass();
    }

    @Override // com.bytedance.android.livehostapi.business.depend.xplay.IXplayPlayerCallback
    public final void onCloudPlayerList(List<String> players) {
        Intrinsics.checkNotNullParameter(players, "players");
        XplayCoreService xplayCoreService = this.LIZIZ;
        xplayCoreService.l = players;
        InterfaceC1477820oS1 interfaceC1477820oS1 = xplayCoreService.k;
        if (interfaceC1477820oS1 != null) {
            interfaceC1477820oS1.onCloudPlayerList(players);
        }
    }

    @Override // com.bytedance.android.livehostapi.business.depend.xplay.IXplayPlayerCallback
    public void onPlayEvent(PlayerEvent event) throws JSONException {
        String str;
        InterfaceC311640C3j linkMicXplayBasicFullLinkMonitor;
        String str2;
        Intrinsics.checkNotNullParameter(event, "event");
        int iOptInt = event.getData().optInt(MiPushCommandMessage.KEY_REASON, 3);
        Iterator<C0PB3> it = C1477880oS7.LIZ.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            C0PB3 next = it.next();
            if (next instanceof C0PB4) {
                C0PB4 c0pb4 = (C0PB4) next;
                if (c0pb4 != null) {
                    c0pb4.onPlayerEvent(event.getCode(), event.getData());
                }
            }
        }
        int code = event.getCode();
        if (code != 8) {
            if (code != 9) {
                if (code != 13) {
                    if (code != 17) {
                        if (code != 22) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("onPlayEvent, event=");
                            sb.append(event.getCode());
                            sb.append(", reason=");
                            sb.append(iOptInt);
                            XplayLog.LIZ("XplayCoreService", StringBuilderCache.release(sb));
                            return;
                        }
                        this.LIZIZ.b.LIZIZ(22, iOptInt);
                        return;
                    }
                    this.LIZIZ.LJIIJJI(C1477720oRr.LIZIZ(Integer.valueOf(event.getCode()), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(event.getData())));
                    this.LIZIZ.b.LIZIZ(17, iOptInt);
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("performance stats: ");
                sb2.append(event.getData());
                XplayLog.LIZ("XplayCoreService", StringBuilderCache.release(sb2));
                return;
            }
            XplayMonitorSession xplayMonitorSession = this.LIZIZ.b;
            XplayErrorCode xplayErrorCode = XplayErrorCode.RECEIVE_FIRST_FRAME_TIMEOUT;
            Intrinsics.checkNotNullParameter(xplayErrorCode, "xplayErrorCode");
            XplayException xplayException = new XplayException(new C1477700oRp(xplayErrorCode, null), true, "");
            xplayMonitorSession.getClass();
            if (xplayMonitorSession.c != null) {
                return;
            }
            xplayMonitorSession.LIZJ(System.currentTimeMillis() - xplayMonitorSession.b, 0, xplayException.getErrorInfo());
            return;
        }
        XplayLog.LIZJ("XplayCoreService", "first frame arrived");
        if (this.LIZIZ.l != null && (!r0.isEmpty())) {
            XplayCoreService xplayCoreService = this.LIZIZ;
            List<String> list = xplayCoreService.l;
            if (list != null) {
                str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) list);
            } else {
                str2 = null;
            }
            xplayCoreService.f6213m = str2;
            XplayCoreService xplayCoreService2 = this.LIZIZ;
            String str3 = xplayCoreService2.f6213m;
            if (str3 != null) {
                xplayCoreService2.n.add(str3);
            }
        }
        this.LIZIZ.LJIILIIL(XplayBasicState.Running);
        XplayMonitorSession xplayMonitorSession2 = this.LIZIZ.b;
        if (xplayMonitorSession2.c == null) {
            long jCurrentTimeMillis = System.currentTimeMillis() - xplayMonitorSession2.b;
            xplayMonitorSession2.LIZJ(jCurrentTimeMillis, 1, null);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("duration", jCurrentTimeMillis);
            for (Map.Entry entry : ((LinkedHashMap) xplayMonitorSession2.d).entrySet()) {
                jSONObject.put((String) entry.getKey(), ((Number) entry.getValue()).longValue());
            }
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            xplayMonitorSession2.LIZLLL(0, "xplayDuraton", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            xplayMonitorSession2.c = Boolean.TRUE;
            IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
            if (iInteractService != null && (linkMicXplayBasicFullLinkMonitor = iInteractService.getLinkMicXplayBasicFullLinkMonitor()) != null) {
                C1477650oRk.LIZ(linkMicXplayBasicFullLinkMonitor, LinkMonitorData.XPlayBasicShowAndFirstFrameSuccess, null, 0, null, null, null, null, 126);
            }
        }
        XplayMonitorSession xplayMonitorSession3 = this.LIZIZ.b;
        xplayMonitorSession3.getClass();
        IPerformanceManager iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
        if (iPerformanceManager == null) {
            return;
        }
        if (xplayMonitorSession3.a.LIZJ) {
            str = "anchor";
        } else {
            str = "audience";
        }
        iPerformanceManager.onModuleStart("open_platform_xplay", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("launch_form", str)));
    }

    @Override // com.bytedance.android.livehostapi.business.depend.xplay.IXplayVideoCallback
    public final void onVideoFrame(IByteRtcVideoFrame videoFrame) {
        IByteRtcVideoFrame iByteRtcVideoFrame;
        Intrinsics.checkNotNullParameter(videoFrame, "videoFrame");
        C1477690oRo c1477690oRo = this.LIZIZ.q;
        c1477690oRo.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = jCurrentTimeMillis - c1477690oRo.e;
        if (j >= c1477690oRo.d) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("frame statistics: interval = ");
            sb.append(j);
            sb.append(", received = ");
            sb.append(c1477690oRo.f);
            sb.append(", dropped = ");
            sb.append(0);
            sb.append(", current = (");
            sb.append(C644700PAj.LIZ(videoFrame));
            sb.append(')');
            XplayLog.LIZJ("XplayFrameProcessor", StringBuilderCache.release(sb));
            c1477690oRo.f = 0;
            c1477690oRo.e = jCurrentTimeMillis;
        }
        c1477690oRo.f++;
        C1477580oRd c1477580oRd = new C1477580oRd(videoFrame);
        IByteRtcVideoFrame iByteRtcVideoFrame2 = c1477580oRd.LIZ;
        String pixelFormat = iByteRtcVideoFrame2.getPixelFormat();
        if (!Intrinsics.areEqual(pixelFormat, IByteRtcVideoFrame.PixelFormat.TEXTURE_2D.getStringValue()) && !Intrinsics.areEqual(pixelFormat, IByteRtcVideoFrame.PixelFormat.TEXTURE_OES.getStringValue())) {
            ByteBuffer i420ByteBuffer = null;
            if (((Boolean) C669250Q6u.LJI.getValue(null, C669250Q6u.LIZ[5])).booleanValue() && (iByteRtcVideoFrame = c1477580oRd.LIZ) != null && iByteRtcVideoFrame.getI420ByteBuffer() != null) {
                IByteRtcVideoFrame iByteRtcVideoFrame3 = c1477580oRd.LIZ;
                if (iByteRtcVideoFrame3 != null) {
                    i420ByteBuffer = iByteRtcVideoFrame3.getI420ByteBuffer();
                }
                c1477580oRd.LIZIZ = i420ByteBuffer;
            } else {
                int height = iByteRtcVideoFrame2.getHeight();
                int width = iByteRtcVideoFrame2.getWidth();
                int i = (width * height) + (((width + 1) / 2) * ((height + 1) / 2) * 2);
                ByteBuffer byteBufferAllocateDirect = c1477690oRo.c;
                if (byteBufferAllocateDirect == null) {
                    byteBufferAllocateDirect = ByteBuffer.allocateDirect(i);
                    c1477690oRo.c = byteBufferAllocateDirect;
                    Intrinsics.checkNotNull(byteBufferAllocateDirect);
                } else if (i <= byteBufferAllocateDirect.capacity()) {
                    byteBufferAllocateDirect.limit(i);
                    byteBufferAllocateDirect.position(0);
                } else {
                    byteBufferAllocateDirect.clear();
                    byteBufferAllocateDirect = ByteBuffer.allocateDirect(i);
                    c1477690oRo.c = byteBufferAllocateDirect;
                    Intrinsics.checkNotNull(byteBufferAllocateDirect);
                }
                YuvHelper.I420Copy(iByteRtcVideoFrame2.getPlaneData(0), iByteRtcVideoFrame2.getPlaneStride(0), iByteRtcVideoFrame2.getPlaneData(1), iByteRtcVideoFrame2.getPlaneStride(1), iByteRtcVideoFrame2.getPlaneData(2), iByteRtcVideoFrame2.getPlaneStride(2), byteBufferAllocateDirect, width, height);
                byteBufferAllocateDirect.position(0);
                c1477580oRd.LIZIZ = byteBufferAllocateDirect;
            }
        }
        c1477690oRo.a.onNext(c1477580oRd);
    }

    public C1477590oRe(XplayCoreService xplayCoreService, IXplayInstanceApi instance) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        this.LIZIZ = xplayCoreService;
        this.LIZ = instance;
    }

    @Override // com.bytedance.android.livehostapi.business.depend.xplay.IXplayPlayerCallback
    public final void onInitFail(int i, String error) {
        Intrinsics.checkNotNullParameter(error, "error");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onInitFail, code=");
        sb.append(i);
        sb.append(", error=");
        sb.append(error);
        XplayLog.LIZ("XplayCoreService", StringBuilderCache.release(sb));
        this.LIZIZ.LJIIJJI(C1477720oRr.LIZIZ(Integer.valueOf(i), error));
        this.LIZIZ.LJIILJJIL();
    }

    @Override // com.bytedance.android.livehostapi.business.depend.xplay.IXplayPlayerCallback
    public final void onPlayFail(int i, String err) {
        Intrinsics.checkNotNullParameter(err, "err");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPlayFail, code=");
        sb.append(i);
        sb.append(", error=");
        sb.append(err);
        XplayLog.LIZ("XplayCoreService", StringBuilderCache.release(sb));
        this.LIZIZ.LJIIJJI(C1477720oRr.LIZIZ(Integer.valueOf(i), err));
        this.LIZIZ.LJIILJJIL();
    }

    @Override // com.bytedance.android.livehostapi.business.depend.xplay.IXplayPlayerCallback
    public final void onError(String error, String message) {
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(message, "message");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onError, message=");
        sb.append(message);
        sb.append(", error=");
        sb.append(error);
        XplayLog.LIZ("XplayCoreService", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(error);
        sb2.append(": ");
        sb2.append(message);
        this.LIZIZ.LJIIJJI(C1477720oRr.LIZIZ(199, StringBuilderCache.release(sb2)));
        if (!this.LIZ.isPlaying()) {
            this.LIZIZ.LJIILJJIL();
        }
    }

    @Override // com.bytedance.android.livehostapi.business.depend.xplay.IXplayAudioCallback
    public final void onAudioFrame(ByteBuffer buffer, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        this.LIZIZ.getClass();
    }
}
