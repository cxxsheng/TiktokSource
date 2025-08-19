package X;

import android.os.Message;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.live.sdk.message.data.PayloadItem;
import com.ss.ugc.live.sdk.message.data.PayloadItemType;
import com.ss.ugc.live.sdk.message.interfaces.ILogger;
import com.ss.ugc.live.sdk.message.interfaces.IMonitor;
import com.ss.ugc.live.sdk.msg.data.SdkUplinkPacket;
import com.ss.ugc.live.sdk.msg.network.HttpMethod;
import com.ss.ugc.live.sdk.msg.uplink.UplinkException;
import com.ss.ugc.live.sdk.msg.uplink.UplinkStrategy;
import com.ss.ugc.live.sdk.msg.utils.MainTaskScheduler;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.zip.GZIPOutputStream;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1DIx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2257881DIx implements C1DFY, InterfaceC1234300i7F {

    /* renamed from: m, reason: collision with root package name */
    public static final int f4693m = 12346;
    public static final int n = 12347;
    public static final int o = 12348;
    public static final int p = 12349;
    public static final int q = 12350;
    public UplinkStrategy a;
    public C1DJE b;
    public HandlerC1234290i7E c;
    public HandlerC1234290i7E d;
    public HandlerC1234290i7E e;
    public final C1DJG f;
    public final C1DJJ g;
    public final C1DHZ h;
    public final C1DHX i;
    public final InterfaceC19868012hf j;
    public final IMonitor k;
    public final ILogger l;

    @Override // X.C1DFY
    public final void LIZ(PayloadItem payloadItem) {
        Intrinsics.checkNotNullParameter(payloadItem, "payloadItem");
    }

    @Override // X.C1DFY
    public final void onWSConnected() {
    }

    @Override // X.C1DFY
    public final void LJ(PayloadItem payloadItem) {
        Message messageObtainMessage;
        Intrinsics.checkNotNullParameter(payloadItem, "payloadItem");
        HandlerC1234290i7E handlerC1234290i7E = this.d;
        if (handlerC1234290i7E != null && (messageObtainMessage = handlerC1234290i7E.obtainMessage(f4693m, payloadItem)) != null) {
            messageObtainMessage.sendToTarget();
        }
    }

    @Override // X.C1DFY
    public final void onWSDisconnected(String reason) {
        HandlerC1234290i7E handlerC1234290i7E;
        Intrinsics.checkNotNullParameter(reason, "reason");
        C1DJE c1dje = this.b;
        if (c1dje != null && c1dje.getLooper() != null && (handlerC1234290i7E = this.e) != null) {
            handlerC1234290i7E.sendEmptyMessage(q);
        }
    }

    public final void LJFF(final C2257901DIz c2257901DIz) {
        ILogger iLogger = this.l;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("send uplink packet by origin http, serviceId: ");
        sb.append(c2257901DIz.LJIIJJI);
        sb.append(", uniqueId: ");
        sb.append(c2257901DIz.LJIIJ);
        C1618190s6Q.LIZJ(iLogger, StringBuilderCache.release(sb));
        HttpMethod httpMethod = c2257901DIz.LJIILIIL.LIZ;
        if (httpMethod == null) {
            httpMethod = HttpMethod.POST;
        }
        int i = C12NB.LIZ[httpMethod.ordinal()];
        if (i != 1) {
            if (i == 2) {
                this.j.LIZIZ(c2257901DIz.LJIILIIL, new C1DJ8(this, c2257901DIz));
                return;
            }
            return;
        }
        this.j.LIZJ(c2257901DIz.LJIILIIL, new InterfaceC1626610sK0() { // from class: X.1DJ7
            @Override // X.InterfaceC1626610sK0
            public final void LIZ(AbstractC1607270roo<C19867812hd, ? extends Exception> result) {
                Message messageObtainMessage;
                Intrinsics.checkNotNullParameter(result, "result");
                C2257901DIz c2257901DIz2 = c2257901DIz;
                c2257901DIz2.LIZJ = result;
                HandlerC1234290i7E handlerC1234290i7E = this.LIZ.d;
                if (handlerC1234290i7E != null && (messageObtainMessage = handlerC1234290i7E.obtainMessage(C2257881DIx.o, c2257901DIz2)) != null) {
                    messageObtainMessage.sendToTarget();
                }
            }
        });
    }

    public final void LJI(final C2257901DIz c2257901DIz) throws IOException {
        ILogger iLogger = this.l;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("send uplink packet by uplink http, serviceId: ");
        sb.append(c2257901DIz.LJIIJJI);
        sb.append(", uniqueId: ");
        sb.append(c2257901DIz.LJIIJ);
        C1618190s6Q.LIZJ(iLogger, StringBuilderCache.release(sb));
        String uplinkHttpUrl = this.h.LJ();
        Intrinsics.checkNotNullParameter(uplinkHttpUrl, "uplinkHttpUrl");
        SdkUplinkPacket sdkUplinkPacketLIZIZ = c2257901DIz.LIZIZ();
        C12Z7 c12z7 = new C12Z7();
        C12Z6 c12z6 = c12z7.LIZ;
        c12z6.LJI = "application/protobuf";
        c12z6.LIZIZ = uplinkHttpUrl;
        c12z7.LIZ.LJ = sdkUplinkPacketLIZIZ.encode();
        C12Z6 c12z6LIZ = c12z7.LIZ();
        Intrinsics.checkNotNullExpressionValue(c12z6LIZ, "HttpRequest.Builder()\n  …e())\n            .build()");
        this.j.LIZJ(c12z6LIZ, new InterfaceC1626610sK0() { // from class: X.1DJ9
            @Override // X.InterfaceC1626610sK0
            public final void LIZ(AbstractC1607270roo<C19867812hd, ? extends Exception> result) {
                Message messageObtainMessage;
                Intrinsics.checkNotNullParameter(result, "result");
                C2257901DIz c2257901DIz2 = c2257901DIz;
                c2257901DIz2.LIZIZ = result;
                HandlerC1234290i7E handlerC1234290i7E = this.LIZ.d;
                if (handlerC1234290i7E != null && (messageObtainMessage = handlerC1234290i7E.obtainMessage(C2257881DIx.n, c2257901DIz2)) != null) {
                    messageObtainMessage.sendToTarget();
                }
            }
        });
    }

    public final void LIZJ(final C2257901DIz c2257901DIz) throws JSONException {
        final AbstractC1607270roo<C19867812hd, Exception> abstractC1607270rooLIZ;
        HandlerC1234290i7E handlerC1234290i7E;
        C1618190s6Q.LIZJ(this.l, "uplink request finished, serviceId: " + c2257901DIz.LJIIJJI + ", uniqueId: " + c2257901DIz.LJIIJ);
        C1DJG c1djg = this.f;
        c1djg.getClass();
        c1djg.LIZ.remove(Long.valueOf(c2257901DIz.LJIIJ));
        Runnable runnable = c2257901DIz.LJIIIIZZ;
        if (runnable != null && (handlerC1234290i7E = this.c) != null) {
            QmiHandler.removeCallbacks2(handlerC1234290i7E, runnable);
        }
        C1DJF c1djf = c2257901DIz.LJII;
        IMonitor monitor = this.k;
        ILogger logger = this.l;
        c1djf.getClass();
        Intrinsics.checkNotNullParameter(monitor, "monitor");
        Intrinsics.checkNotNullParameter(logger, "logger");
        if (c1djf.LJFF > c1djf.LJ) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("service_id", c1djf.LJIIJJI);
            jSONObject.put("status_code", c1djf.LJII);
            jSONObject.put("expect_strategy", c1djf.LIZ);
            jSONObject.put("actual_strategy", c1djf.LIZIZ);
            jSONObject.put("ws_connected_on_send", c1djf.LIZJ);
            jSONObject.put("ws_connected_on_finish", c1djf.LIZLLL);
            jSONObject.put("success", c1djf.LJI);
            long j = c1djf.LJFF - c1djf.LJ;
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("use_time", j);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("unique_id", c1djf.LJIIJ);
            jSONObject3.put("status_message", c1djf.LJIIIIZZ);
            jSONObject3.put("send_time", c1djf.LJ);
            jSONObject3.put("finish_time", c1djf.LJFF);
            String str = c1djf.LJIIIZ;
            if (str != null && str.length() != 0) {
                jSONObject3.put("log_id", c1djf.LJIIIZ);
            }
            monitor.monitorLatency("uplink_status_all", j, jSONObject, jSONObject2, jSONObject3);
            if (!c1djf.LJI) {
                monitor.monitor("uplink_status_error", jSONObject, jSONObject2, jSONObject3);
            }
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("category", jSONObject);
            jSONObject4.put("metric", jSONObject2);
            jSONObject4.put(MiPushMessage.KEY_EXTRA, jSONObject3);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("uplink stat: ");
            sb.append(jSONObject4);
            C1618190s6Q.LIZJ(logger, StringBuilderCache.release(sb));
        }
        try {
            abstractC1607270rooLIZ = c2257901DIz.LIZ();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.u.l.sd.ms.upl3.UplinkClient", "notifyRequestFinish", "java/lang/Exception", ProfileManager.VERSION);
            abstractC1607270rooLIZ = C19865812hJ.LIZ(e);
        }
        MainTaskScheduler.LIZ(new Runnable() { // from class: X.1DJM
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                c2257901DIz.LJIILJJIL.LIZ(abstractC1607270rooLIZ);
            }
        });
    }

    public final void LJII(C2257901DIz c2257901DIz) throws JSONException, IOException {
        ILogger iLogger = this.l;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("send uplink packet by ws, serviceId: ");
        sb.append(c2257901DIz.LJIIJJI);
        sb.append(", uniqueId: ");
        sb.append(c2257901DIz.LJIIJ);
        C1618190s6Q.LIZJ(iLogger, StringBuilderCache.release(sb));
        SdkUplinkPacket sdkUplinkPacketLIZIZ = c2257901DIz.LIZIZ();
        final long j = c2257901DIz.LJIIJ;
        Runnable runnable = new Runnable(j) { // from class: X.1DJ5
            public CallbackRunnable _d_p;
            public final long a;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                C2257901DIz c2257901DIzLIZ = this.b.f.LIZ(this.a);
                if (c2257901DIzLIZ != null) {
                    ILogger iLogger2 = this.b.l;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("ws uplink timeout, serviceId: ");
                    sb2.append(c2257901DIzLIZ.LJIIJJI);
                    sb2.append(", uniqueId: ");
                    sb2.append(c2257901DIzLIZ.LJIIJ);
                    C1618190s6Q.LIZJ(iLogger2, StringBuilderCache.release(sb2));
                    c2257901DIzLIZ.LIZJ("ws", this.b.i.isWSConnected(), new UplinkException(-2, "ws timeout", null, null));
                    this.b.LIZJ(c2257901DIzLIZ);
                }
            }

            {
                this.a = j;
            }
        };
        c2257901DIz.LJIIIIZZ = runnable;
        c2257901DIz.LJIIIZ = true;
        byte[] bArrEncode = sdkUplinkPacketLIZIZ.encode();
        ArrayList arrayList = new ArrayList();
        if (this.i.LIZLLL()) {
            arrayList.add(new C1603020rhx("compress_type", "gzip"));
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrEncode);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            byte[] bArr = new byte[4096];
            while (true) {
                int i = byteArrayInputStream.read(bArr, 0, 4096);
                if (i == -1) {
                    break;
                } else {
                    gZIPOutputStream.write(bArr, 0, i);
                }
            }
            gZIPOutputStream.finish();
            gZIPOutputStream.flush();
            gZIPOutputStream.close();
            bArrEncode = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.flush();
            byteArrayOutputStream.close();
            byteArrayInputStream.close();
        }
        arrayList.add(new C1603020rhx("im_uplink_service_id", String.valueOf(c2257901DIz.LJIIJJI)));
        if (c2257901DIz.LIZ) {
            arrayList.add(new C1603020rhx("BYTELINK-DISABLE-RESPONSE", "true"));
        }
        String type = PayloadItemType.PAYLOAD_TYPE_UPLINK.getType();
        Long l = sdkUplinkPacketLIZIZ.uniqueID;
        Intrinsics.checkNotNullExpressionValue(l, "uplinkPacket.uniqueID");
        long jLongValue = l.longValue();
        Long l2 = sdkUplinkPacketLIZIZ.uniqueID;
        Intrinsics.checkNotNullExpressionValue(l2, "uplinkPacket.uniqueID");
        this.i.LIZIZ(new PayloadItem(type, "pb", bArrEncode, arrayList, jLongValue, l2.longValue()));
        if (c2257901DIz.LIZ) {
            C1618190s6Q.LIZ(this.l, "disable bytelink response，direct success");
            boolean zIsWSConnected = this.i.isWSConnected();
            C1DJF c1djf = c2257901DIz.LJII;
            c1djf.getClass();
            c1djf.LJFF = System.currentTimeMillis();
            c1djf.LIZIZ = "ws";
            c1djf.LIZLLL = zIsWSConnected;
            c1djf.LJI = true;
            c1djf.LJII = 0;
            c1djf.LJIIIIZZ = "disable_response";
            LIZJ(c2257901DIz);
            return;
        }
        ILogger iLogger2 = this.l;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("post ws timeout task, timeout: ");
        sb2.append(c2257901DIz.LJIIL);
        C1618190s6Q.LIZ(iLogger2, StringBuilderCache.release(sb2));
        HandlerC1234290i7E handlerC1234290i7E = this.c;
        if (handlerC1234290i7E == null) {
            return;
        }
        handlerC1234290i7E.postDelayed(runnable, c2257901DIz.LJIIL);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x028b A[Catch: Exception -> 0x02e6, TryCatch #5 {Exception -> 0x02e6, blocks: (B:90:0x023b, B:92:0x023f, B:94:0x0243, B:102:0x0285, B:106:0x0290, B:108:0x0296, B:110:0x029c, B:111:0x02a7, B:114:0x02b7, B:105:0x028e, B:103:0x0288, B:104:0x028b, B:115:0x02c5, B:117:0x02c9, B:118:0x02e0, B:119:0x02e5), top: B:187:0x023b }] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x02a7 A[Catch: Exception -> 0x02e6, TryCatch #5 {Exception -> 0x02e6, blocks: (B:90:0x023b, B:92:0x023f, B:94:0x0243, B:102:0x0285, B:106:0x0290, B:108:0x0296, B:110:0x029c, B:111:0x02a7, B:114:0x02b7, B:105:0x028e, B:103:0x0288, B:104:0x028b, B:115:0x02c5, B:117:0x02c9, B:118:0x02e0, B:119:0x02e5), top: B:187:0x023b }] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x018a A[Catch: Exception -> 0x01c8, TryCatch #3 {Exception -> 0x01c8, blocks: (B:43:0x0111, B:45:0x0121, B:46:0x012a, B:48:0x015e, B:51:0x016b, B:59:0x0184, B:63:0x018f, B:65:0x0195, B:67:0x019b, B:68:0x01a5, B:69:0x01a9, B:72:0x01b9, B:62:0x018d, B:60:0x0187, B:61:0x018a, B:49:0x0164), top: B:184:0x0111 }] */
    @Override // X.InterfaceC1234300i7F
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handleMsg(android.os.Message r21) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1108
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2257881DIx.handleMsg(android.os.Message):void");
    }

    public final void LIZLLL(long j, C12Z6 request, InterfaceC1626610sK0 callback) {
        Message messageObtainMessage;
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(callback, "callback");
        long jIncrementAndGet = this.g.LIZ.incrementAndGet();
        long jLIZJ = request.LJIIIIZZ;
        if (jLIZJ <= 0) {
            jLIZJ = this.h.LIZJ();
        }
        C2257901DIz c2257901DIz = new C2257901DIz(jIncrementAndGet, j, jLIZJ, request, callback);
        HandlerC1234290i7E handlerC1234290i7E = this.c;
        if (handlerC1234290i7E != null && (messageObtainMessage = handlerC1234290i7E.obtainMessage(12345, c2257901DIz)) != null) {
            messageObtainMessage.sendToTarget();
        }
    }

    public final void LIZIZ(long j, String str, boolean z, Exception exc) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("service_id", j);
        jSONObject.put("send_uplink_strategy", str);
        jSONObject.put("ws_connected", z);
        JSONObject jSONObject2 = new JSONObject();
        String message = exc.getMessage();
        if (message == null) {
            message = "Unknown exception";
        }
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("error", message);
        this.k.monitor("uplink_send_error", jSONObject, jSONObject2, jSONObject3);
        ILogger iLogger = this.l;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("uplink send error, use strategy: ");
        sb.append(str);
        sb.append(", ws connect: ");
        sb.append(z);
        sb.append(", error: ");
        sb.append(message);
        C1618190s6Q.LIZJ(iLogger, StringBuilderCache.release(sb));
    }

    public C2257881DIx(C1DHZ uplinkConfig, C1DHX wsState, InterfaceC19868012hf httpClient, IMonitor monitor, ILogger logger) {
        UplinkStrategy uplinkStrategy;
        Intrinsics.checkNotNullParameter(uplinkConfig, "uplinkConfig");
        Intrinsics.checkNotNullParameter(wsState, "wsState");
        Intrinsics.checkNotNullParameter(httpClient, "httpClient");
        Intrinsics.checkNotNullParameter(monitor, "monitor");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.h = uplinkConfig;
        this.i = wsState;
        this.j = httpClient;
        this.k = monitor;
        this.l = logger;
        if (uplinkConfig.LIZ() && uplinkConfig.LIZLLL()) {
            uplinkStrategy = UplinkStrategy.WS_MSG_ORIGIN;
        } else if (uplinkConfig.LIZ()) {
            uplinkStrategy = UplinkStrategy.WS_ORIGIN;
        } else {
            uplinkStrategy = UplinkStrategy.ORIGIN;
        }
        this.a = uplinkStrategy;
        this.f = new C1DJG();
        this.g = new C1DJJ();
    }
}
