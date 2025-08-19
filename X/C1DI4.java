package X;

import android.net.Uri;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.data.PayloadItem;
import com.ss.ugc.live.sdk.message.data.PayloadItemType;
import com.ss.ugc.live.sdk.message.interfaces.OnWSPayloadListener;
import com.ss.ugc.live.sdk.message.interfaces.UrlSwitcher;
import com.ss.ugc.live.sdk.message.wrds.IWRDSSupportMessage;
import com.ss.ugc.live.sdk.msg.config.NetworkConfigV2;
import com.ss.ugc.live.sdk.msg.data.HeartbeatPacket;
import com.ss.ugc.live.sdk.msg.data.SdkMessage;
import com.ss.ugc.live.sdk.msg.data.SdkResponse;
import com.ss.ugc.live.sdk.msg.network.HttpException;
import com.ss.ugc.live.sdk.msg.network.WSState;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1DI4, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DI4 implements InterfaceC2257401DHb, C1DHD {
    public static String D = "0";
    public static String E = "";
    public final WSState A;
    public final C1DI3 B;
    public final List<C1DHV> C;
    public final InterfaceC19868012hf a;
    public final boolean b;
    public final C2257211DGi c;
    public final C1DH4 d;
    public final boolean e;
    public OnWSPayloadListener f;
    public final C1DI5 g;
    public final HandlerC2215261BgH h;
    public String i;
    public volatile String j;
    public long k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public long f4691m;
    public long n;
    public long o;
    public long p;
    public long q;
    public long r;
    public volatile boolean s;

    /* renamed from: t, reason: collision with root package name */
    public int f4692t;
    public int u;
    public final C1DHS v;
    public final List<Long> w;
    public final AtomicLong x;
    public long y;
    public final C1DHQ z;

    @Override // X.C1DHD
    public final long LIZIZ() {
        return this.q;
    }

    @Override // X.C1DHD
    public final long LIZLLL() {
        return this.k;
    }

    public final boolean LJIIJ() {
        return this.z.isRunning();
    }

    public final void LIZ() {
        if (QmiHandler.hasMessages2(this.g, 2111)) {
            QmiHandler.removeMessages2(this.g, 2111);
        }
    }

    public final String LJII() {
        UrlSwitcher urlSwitcherLIZ;
        String switchWSUrl;
        String strLJ = this.B.LJ();
        UrlSwitcher urlSwitcherLIZ2 = C1DIZ.LIZ(this.B);
        if (urlSwitcherLIZ2 != null && urlSwitcherLIZ2.canSwitch() && (urlSwitcherLIZ = C1DIZ.LIZ(this.B)) != null && (switchWSUrl = urlSwitcherLIZ.getSwitchWSUrl()) != null && switchWSUrl.length() != 0) {
            return switchWSUrl;
        }
        return strLJ;
    }

    public final void LJIILJJIL() {
        if (!LJIIJ()) {
            return;
        }
        C1618190s6Q.LIZJ(this.z, "trigger heartbeat timer");
        if (QmiHandler.hasMessages2(this.g, 2108)) {
            QmiHandler.removeMessages2(this.g, 2108);
        }
        Message messageObtainMessage = obtainMessage(2108);
        Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "mainHandler.obtainMessage(MSG_WHAT_SEND_HEARTBEAT)");
        sendMessageDelayed(messageObtainMessage, this.r * 1000);
    }

    public final String LJIIIZ() {
        UrlSwitcher urlSwitcherLIZ;
        String switchHttpUrl;
        String baseUrl = this.B.getBaseUrl();
        UrlSwitcher urlSwitcherLIZ2 = C1DIZ.LIZ(this.B);
        if (urlSwitcherLIZ2 != null && urlSwitcherLIZ2.canSwitch() && (urlSwitcherLIZ = C1DIZ.LIZ(this.B)) != null && (switchHttpUrl = urlSwitcherLIZ.getSwitchHttpUrl()) != null && switchHttpUrl.length() != 0) {
            baseUrl = switchHttpUrl;
        }
        if (this.B.LJIIIZ() && Intrinsics.areEqual(this.j, "0")) {
            baseUrl = Uri.parse(baseUrl).buildUpon().appendEncodedPath("first/").build().toString();
        }
        Intrinsics.checkNotNullExpressionValue(baseUrl, "if (config.supportFirstP…        httpUrl\n        }");
        return baseUrl;
    }

    public final void LJ() {
        UrlSwitcher urlSwitcherLIZ;
        String switchPrivateProtocolWSUrl;
        if (!LJIIJ()) {
            return;
        }
        String strLJII = LJII();
        C1DHQ c1dhq = this.z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("direct connect ws, url: ");
        sb.append(strLJII);
        C1618190s6Q.LIZJ(c1dhq, StringBuilderCache.release(sb));
        if (strLJII != null && strLJII.length() != 0) {
            HashMap map = new HashMap();
            map.putAll(this.d.LIZIZ());
            map.putAll(LJIIIIZZ());
            map.putAll(this.B.LIZIZ());
            C1DI8 c1di8 = new C1DI8(this);
            WSState wSState = this.A;
            C1DI3 c1di3 = this.B;
            String defaultWSPrivateProtocolUrl = null;
            if (!(c1di3 instanceof NetworkConfigV2)) {
                c1di3 = null;
            }
            NetworkConfigV2 networkConfigV2 = (NetworkConfigV2) c1di3;
            if (networkConfigV2 != null) {
                defaultWSPrivateProtocolUrl = networkConfigV2.getDefaultWSPrivateProtocolUrl();
            }
            UrlSwitcher urlSwitcherLIZ2 = C1DIZ.LIZ(this.B);
            if (urlSwitcherLIZ2 != null && urlSwitcherLIZ2.canSwitch() && (urlSwitcherLIZ = C1DIZ.LIZ(this.B)) != null && (switchPrivateProtocolWSUrl = urlSwitcherLIZ.getSwitchPrivateProtocolWSUrl()) != null && switchPrivateProtocolWSUrl.length() != 0) {
                defaultWSPrivateProtocolUrl = switchPrivateProtocolWSUrl;
            }
            wSState.LJI(strLJII, map, c1di8, defaultWSPrivateProtocolUrl);
            LJIILL(PageSessionHandleDelay.DEFAULT);
            return;
        }
        C1618190s6Q.LIZJ(this.z, "direct ws url is empty");
        C1618190s6Q.LIZJ(this.z, "fallback to determine message fetch strategy");
        LJIILIIL(0L);
    }

    public final Map<String, String> LJIIIIZZ() {
        HashMap map = new HashMap();
        map.put("support_cache", ProfileManager.VERSION);
        map.put("live_cursor", D);
        map.put("wrds_preload_ext", E);
        map.put("cursor", this.j);
        if (this.i.length() > 0 && !TextUtils.equals(this.j, "0") && (!StringsKt__StringsKt.isBlank(this.j))) {
            map.put("internal_ext", this.i);
        }
        map.put("resp_content_type", "protobuf");
        long j = this.p;
        if (j > 0) {
            map.put("fetch_time", String.valueOf(j));
        }
        map.put("parse_cnt", String.valueOf(this.n));
        map.put("recv_cnt", String.valueOf(this.f4691m));
        map.put("last_rtt", String.valueOf(this.l));
        map.put("support_wrds", ProfileManager.VERSION);
        if (((ArrayList) this.w).size() > 0) {
            String ackIdsStr = TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, this.w);
            Intrinsics.checkNotNullExpressionValue(ackIdsStr, "ackIdsStr");
            map.put("ack_ids", ackIdsStr);
            ((ArrayList) this.w).clear();
        }
        return map;
    }

    public final void LJFF(String str) {
        C1DHQ c1dhq = this.z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("disconnect ws due to ");
        sb.append(str);
        C1618190s6Q.LIZJ(c1dhq, StringBuilderCache.release(sb));
        this.A.LJIIIIZZ(str);
    }

    public final void LJIILL(long j) {
        if (!LJIIJ()) {
            return;
        }
        C1618190s6Q.LIZJ(this.z, "trigger ws fallback timer");
        LIZ();
        Message messageObtainMessage = obtainMessage(2111);
        Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "mainHandler.obtainMessag…G_WHAT_WS_FALLBACK_TIMER)");
        sendMessageDelayed(messageObtainMessage, Math.max(1000L, j));
    }

    public final void LJI(C1DI0 c1di0) {
        List<IMessage> list = c1di0.LJ;
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((IMessage) obj).needMonitor()) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(Long.valueOf(((IMessage) it.next()).getMessageId()));
            }
            ((ArrayList) this.w).addAll(arrayList2);
            C1DHW c1dhw = this.z.b;
            if (c1dhw == null) {
                Intrinsics.throwUninitializedPropertyAccessException("messageConsumer");
            }
            c1dhw.LIZ(list);
        }
    }

    public final void LJIILIIL(long j) {
        if (LJIIJ() && !this.A.isWSConnected() && !QmiHandler.hasMessages2(this.g, 2103) && !QmiHandler.hasMessages2(this.g, 2104)) {
            LIZ();
            C1DHQ c1dhq = this.z;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("redetermineMessageFetchStrategy, delay: ");
            sb.append(j);
            C1618190s6Q.LIZJ(c1dhq, StringBuilderCache.release(sb));
            sendEmptyMessageDelayed(2104, j);
        }
    }

    public final void LJIILLIIL(String str) {
        long jLJIIJJI;
        if (LJIIJ() && !this.A.isWSConnected() && !QmiHandler.hasMessages2(this.g, 2103) && !QmiHandler.hasMessages2(this.g, 2104)) {
            C1DHQ c1dhq = this.z;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("start next fetch with rule ");
            sb.append(str);
            C1618190s6Q.LIZJ(c1dhq, StringBuilderCache.release(sb));
            long jMin = this.k;
            if (jMin <= 0) {
                jMin = 1000;
            }
            int i = this.u;
            if (i > 0) {
                long jPow = jMin * ((long) Math.pow(2.0d, i));
                C1DI3 c1di3 = this.B;
                if (!(c1di3 instanceof NetworkConfigV2)) {
                    c1di3 = null;
                }
                NetworkConfigV2 networkConfigV2 = (NetworkConfigV2) c1di3;
                if (networkConfigV2 != null) {
                    jLJIIJJI = networkConfigV2.LJIIJJI();
                } else {
                    jLJIIJJI = 8000;
                }
                jMin = Math.min(jPow, jLJIIJJI);
            }
            sendMessageDelayed(obtainMessage(2103, str), jMin);
        }
    }

    public final void LJIIJJI(Throwable th) throws JSONException {
        long jMin;
        long jLJIIJJI;
        C1DHQ c1dhq = this.z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onApiError: ");
        sb.append(th.getMessage());
        C1618190s6Q.LIZJ(c1dhq, StringBuilderCache.release(sb));
        this.s = false;
        this.f4692t++;
        if (th instanceof HttpException) {
            if (((HttpException) th).getCode() == 503) {
                this.u++;
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("server_limit_count", this.u);
                this.z.monitor("message_server_limit_trigger", jSONObject, jSONObject2, new JSONObject());
            } else {
                this.u = 0;
            }
        }
        this.l = -1L;
        this.f4691m = 0L;
        this.n = 0L;
        if (this.b) {
            long j = this.k;
            if (j <= 0) {
                j = 1000;
            }
            int i = this.u;
            if (i > 0) {
                long jPow = j * ((long) Math.pow(2.0d, i));
                C1DI3 c1di3 = this.B;
                if (!(c1di3 instanceof NetworkConfigV2)) {
                    c1di3 = null;
                }
                NetworkConfigV2 networkConfigV2 = (NetworkConfigV2) c1di3;
                if (networkConfigV2 != null) {
                    jLJIIJJI = networkConfigV2.LJIIJJI();
                } else {
                    jLJIIJJI = 8000;
                }
                jMin = Math.min(jPow, jLJIIJJI);
            } else {
                int i2 = this.f4692t;
                if (i2 > 3) {
                    jMin = 5000;
                } else {
                    jMin = i2 * 1000;
                }
            }
            LJIILIIL(jMin);
            return;
        }
        LJIILLIIL("0");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC2257401DHb
    public final void LIZJ(C1DIW whatResult) throws JSONException {
        String payloadType;
        PayloadItem payloadItem;
        Intrinsics.checkNotNullParameter(whatResult, "whatResult");
        AbstractC2257781DIn abstractC2257781DIn = whatResult.LIZ;
        long j = 1000;
        if (abstractC2257781DIn instanceof C1DIR) {
            AbstractC1607270roo<?, Throwable> result = whatResult.LIZIZ;
            abstractC2257781DIn.getClass();
            Intrinsics.checkNotNullParameter(result, "result");
            if (result instanceof C1607250rom) {
                C1DI0 c1di0 = (C1DI0) ((C1607250rom) result).LIZIZ;
                C1DHQ c1dhq = this.z;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onDetermineMessageFetchStrategy, logId: ");
                sb.append(C2257601DHv.LJFF(c1di0.LIZ));
                C1618190s6Q.LIZ(c1dhq, StringBuilderCache.release(sb));
                this.s = false;
                this.f4692t = 0;
                this.u = 0;
                LJIIL(c1di0, false);
                SdkResponse sdkResponse = c1di0.LIZLLL;
                Integer num = sdkResponse.fetch_type;
                if (num != null && num.intValue() == 1 && !TextUtils.isEmpty(sdkResponse.push_server) && !this.A.isWSConnected()) {
                    C1618190s6Q.LIZ(this.z, "onDetermineMessageFetchStrategy, use ws");
                    LJI(c1di0);
                    obtainMessage(2105, sdkResponse).sendToTarget();
                } else {
                    C1618190s6Q.LIZ(this.z, "onDetermineMessageFetchStrategy, use http, redetermine");
                    LJI(c1di0);
                    long j2 = this.k;
                    if (j2 > 0) {
                        j = j2;
                    }
                    LJIILIIL(j);
                }
                C1618190s6Q.LIZJ(this.z, "on messages fetch from http, determine strategy: " + sdkResponse.fetch_type + ", messages: " + C2257601DHv.LJI(sdkResponse));
                return;
            }
            if (result instanceof C1607260ron) {
                LJIIJJI(((C1607260ron) result).LIZIZ);
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
        if (abstractC2257781DIn instanceof C1DIT) {
            AbstractC1607270roo<?, Throwable> result2 = whatResult.LIZIZ;
            abstractC2257781DIn.getClass();
            Intrinsics.checkNotNullParameter(result2, "result");
            if (result2 instanceof C1607250rom) {
                C1DI0 c1di02 = (C1DI0) ((C1607250rom) result2).LIZIZ;
                C1DHQ c1dhq2 = this.z;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onApiSuccess, logId: ");
                sb2.append(C2257601DHv.LJFF(c1di02.LIZ));
                C1618190s6Q.LIZ(c1dhq2, StringBuilderCache.release(sb2));
                this.s = false;
                this.f4692t = 0;
                this.u = 0;
                LJIIL(c1di02, false);
                LJI(c1di02);
                if (this.A.LJIIIZ()) {
                    LJIILLIIL("2");
                } else if (this.b) {
                    long j3 = this.k;
                    if (j3 > 0) {
                        j = j3;
                    }
                    LJIILIIL(j);
                } else {
                    LJIILLIIL("0");
                }
                C1DHQ c1dhq3 = this.z;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("on messages fetch from http, messages: ");
                sb3.append(C2257601DHv.LJI(c1di02.LIZLLL));
                C1618190s6Q.LIZJ(c1dhq3, StringBuilderCache.release(sb3));
                return;
            }
            if (result2 instanceof C1607260ron) {
                LJIIJJI(((C1607260ron) result2).LIZIZ);
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
        if (!(abstractC2257781DIn instanceof C1DIU)) {
            return;
        }
        AbstractC1607270roo<?, Throwable> result3 = whatResult.LIZIZ;
        abstractC2257781DIn.getClass();
        Intrinsics.checkNotNullParameter(result3, "result");
        if (result3 instanceof C1607250rom) {
            C1DI0 c1di03 = (C1DI0) ((C1607250rom) result3).LIZIZ;
            C1618190s6Q.LIZ(this.z, "onWSPayloadDecoded");
            PayloadItem payloadItem2 = c1di03.LIZIZ;
            if (payloadItem2 != null) {
                payloadType = payloadItem2.getPayloadType();
            } else {
                payloadType = null;
            }
            if (Intrinsics.areEqual(payloadType, PayloadItemType.PAYLOAD_TYPE_MSG.getType())) {
                LJIIL(c1di03, true);
                LJI(c1di03);
                SdkResponse sdkResponse2 = c1di03.LIZLLL;
                Boolean bool = sdkResponse2.need_ack;
                Intrinsics.checkNotNullExpressionValue(bool, "response.need_ack");
                if (bool.booleanValue()) {
                    C1DHQ c1dhq4 = this.z;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("need send ack: ");
                    sb4.append(c1di03.LIZIZ());
                    C1618190s6Q.LIZ(c1dhq4, StringBuilderCache.release(sb4));
                    if (LJIIJ() && this.A.isWSConnected() && (payloadItem = c1di03.LIZIZ) != null) {
                        String strLIZIZ = c1di03.LIZIZ();
                        if (strLIZIZ == null) {
                            strLIZIZ = "";
                        }
                        c1di03.LJFF.LIZLLL = System.currentTimeMillis();
                        List<C1603020rhx> listLIZIZ = c1di03.LJFF.LIZIZ(this.B);
                        C1DHQ c1dhq5 = this.z;
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("send ack, payload type: ");
                        sb5.append("ack");
                        sb5.append(", internal_ext: ");
                        sb5.append(strLIZIZ);
                        C1618190s6Q.LIZJ(c1dhq5, StringBuilderCache.release(sb5));
                        WSState wSState = this.A;
                        byte[] bytes = strLIZIZ.getBytes(Charsets.UTF_8);
                        Intrinsics.checkNotNullExpressionValue(bytes, "(this as java.lang.String).getBytes(charset)");
                        wSState.LJIIJJI("ack", bytes, listLIZIZ, payloadItem.getLogId(), payloadItem.getSeqId());
                    }
                }
                C1DHQ c1dhq6 = this.z;
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("on messages fetch from ws, messages: ");
                sb6.append(C2257601DHv.LJI(sdkResponse2));
                C1618190s6Q.LIZJ(c1dhq6, StringBuilderCache.release(sb6));
                return;
            }
            if (Intrinsics.areEqual(payloadType, PayloadItemType.PAYLOAD_TYPE_RECONNECT.getType())) {
                UrlSwitcher urlSwitcherLIZ = C1DIZ.LIZ(this.B);
                SdkResponse sdkResponse3 = c1di03.LIZLLL;
                String str = sdkResponse3.proxy_server;
                String str2 = sdkResponse3.push_server;
                String str3 = sdkResponse3.push_server_v2;
                if (urlSwitcherLIZ != null && urlSwitcherLIZ.canSwitch()) {
                    C1DHQ c1dhq7 = this.z;
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("receive reconnect command, process switcher url, http url: ");
                    sb7.append(str);
                    sb7.append(", ws url: ");
                    sb7.append(str2);
                    C1618190s6Q.LIZJ(c1dhq7, StringBuilderCache.release(sb7));
                    if (str != null && str.length() != 0) {
                        urlSwitcherLIZ.processHttpSwitchUrl(str);
                    }
                    if (str2 != null && str2.length() != 0) {
                        urlSwitcherLIZ.processWSSwitchUrl(str2);
                    }
                    if (str3 != null && str3.length() != 0) {
                        urlSwitcherLIZ.processPrivateProtocolWSSwitchUrl(str3);
                    }
                }
                LJFF("server reconnect");
                String strLJII = LJII();
                if (strLJII != null && strLJII.length() != 0) {
                    C1DHQ c1dhq8 = this.z;
                    StringBuilder sb8 = StringBuilderCache.get();
                    sb8.append("receive reconnect command, disconnect ws then connect ws url: ");
                    sb8.append(strLJII);
                    C1618190s6Q.LIZJ(c1dhq8, StringBuilderCache.release(sb8));
                    QmiHandler.removeMessages2(this.g, 2103);
                    QmiHandler.removeMessages2(this.g, 2104);
                    LJ();
                    return;
                }
                C1618190s6Q.LIZJ(this.z, "receive reconnect command, disconnect ws then redetermine");
                LJIILIIL(0L);
                return;
            }
            C1DHQ c1dhq9 = this.z;
            StringBuilder sb9 = StringBuilderCache.get();
            sb9.append("can not process payload type: ");
            sb9.append(payloadType);
            C1618190s6Q.LIZJ(c1dhq9, StringBuilderCache.release(sb9));
            return;
        }
        if (result3 instanceof C1607260ron) {
            E e = ((C1607260ron) result3).LIZIZ;
            C1DHQ c1dhq10 = this.z;
            StringBuilder sb10 = StringBuilderCache.get();
            sb10.append("ws payload decode failed due to ");
            sb10.append(e.getMessage());
            C1618190s6Q.LIZJ(c1dhq10, StringBuilderCache.release(sb10));
            return;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Removed duplicated region for block: B:93:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIL(X.C1DI0 r10, boolean r11) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 435
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1DI4.LJIIL(X.1DI0, boolean):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1DI4(C1DHQ messageContext, WSState wsState, C1DI3 config, List<? extends C1DHV> plugins) {
        boolean z;
        Intrinsics.checkNotNullParameter(messageContext, "messageContext");
        Intrinsics.checkNotNullParameter(wsState, "wsState");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(plugins, "plugins");
        this.z = messageContext;
        this.A = wsState;
        this.B = config;
        this.C = plugins;
        this.a = config.LIZ();
        this.b = config.LJIIIIZZ();
        this.c = new C2257211DGi(config.LJFF(), plugins);
        C1DH4 c1dh4LJIIJ = config.LJIIJ();
        this.d = c1dh4LJIIJ == null ? new C1DH3() : c1dh4LJIIJ;
        if (config.LJI() && !TextUtils.isEmpty(config.LJ())) {
            z = true;
        } else {
            z = false;
        }
        this.e = z;
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.1DI5
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final void LJI(Message msg) {
                Object next;
                String str;
                Long longOrNull;
                Intrinsics.checkNotNullParameter(msg, "msg");
                C1DI4 c1di4 = this.r;
                c1di4.getClass();
                long jLongValue = 0;
                switch (msg.what) {
                    case 2103:
                        Object obj = msg.obj;
                        if (obj != null) {
                            String str2 = (String) obj;
                            if (!c1di4.LJIIJ() || c1di4.s || c1di4.A.isWSConnected()) {
                                return;
                            }
                            C1DHQ c1dhq = c1di4.z;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("fetch message with rule ");
                            sb.append(str2);
                            sb.append(", cursor: ");
                            sb.append(c1di4.j);
                            C1618190s6Q.LIZJ(c1dhq, StringBuilderCache.release(sb));
                            HashMap map = new HashMap();
                            map.putAll(c1di4.B.LIZIZ());
                            HashMap map2 = new HashMap();
                            map2.put("fetch_rule", str2);
                            map2.putAll(c1di4.LJIIIIZZ());
                            C12Z7 c12z7 = new C12Z7();
                            String strLJIIIZ = c1di4.LJIIIZ();
                            C12Z6 c12z6 = c12z7.LIZ;
                            c12z6.LIZIZ = strLJIIIZ;
                            c12z6.LIZLLL = map;
                            c12z6.LJII = map2;
                            c12z6.LJI = "application/x-www-form-urlencoded; charset=UTF-8";
                            C12Z6 httpRequest = c12z7.LIZ();
                            c1di4.q = System.currentTimeMillis();
                            c1di4.s = true;
                            final C1DIT c1dit = C1DIT.LIZ;
                            final InterfaceC19868012hf interfaceC19868012hf = c1di4.a;
                            final C2257211DGi c2257211DGi = c1di4.c;
                            final boolean zAreEqual = Intrinsics.areEqual(c1di4.j, "0");
                            AbstractC2258091DJs<C12Z6, C1DI0> abstractC2258091DJs = new AbstractC2258091DJs<C12Z6, C1DI0>(c1dit, interfaceC19868012hf, c2257211DGi, zAreEqual) { // from class: X.1DHt
                                public final InterfaceC19868012hf LIZJ;
                                public final C1DGR LIZLLL;
                                public final boolean LJ;

                                /* JADX WARN: Multi-variable type inference failed */
                                @Override // X.AbstractC2258091DJs
                                public final void LIZJ(C12Z6 c12z62) throws Throwable {
                                    AbstractC1607270roo abstractC1607270rooLIZ;
                                    AbstractC1607270roo abstractC1607270rooLIZ2;
                                    long jCurrentTimeMillis;
                                    C12Z6 params = c12z62;
                                    Intrinsics.checkNotNullParameter(params, "params");
                                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                                    AbstractC1607270roo<C19867812hd, Exception> abstractC1607270rooLIZ3 = this.LIZJ.LIZ(params);
                                    try {
                                        if (abstractC1607270rooLIZ3 instanceof C1607250rom) {
                                            C19867812hd c19867812hd = (C19867812hd) ((C1607250rom) abstractC1607270rooLIZ3).LIZIZ;
                                            if (c19867812hd.LIZ()) {
                                                abstractC1607270rooLIZ = new C1607250rom(TuplesKt.to(c19867812hd, SdkResponse.ADAPTER.decode(c19867812hd.LIZLLL)));
                                            } else {
                                                abstractC1607270rooLIZ = C19865812hJ.LIZ(new HttpException(c19867812hd.LIZ, C2257601DHv.LJFF(c19867812hd)));
                                            }
                                        } else if (abstractC1607270rooLIZ3 instanceof C1607260ron) {
                                            abstractC1607270rooLIZ = new C1607260ron(((C1607260ron) abstractC1607270rooLIZ3).LIZIZ);
                                        } else {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.s.u.l.sd.ms.ta.HttpCallTask", "exe", "java/lang/Throwable", ProfileManager.VERSION);
                                        if (th instanceof Exception) {
                                            abstractC1607270rooLIZ = C19865812hJ.LIZ(th);
                                        } else {
                                            throw th;
                                        }
                                    }
                                    try {
                                    } catch (Throwable th2) {
                                        th = th2;
                                    }
                                    try {
                                        if (abstractC1607270rooLIZ instanceof C1607250rom) {
                                            Pair pair = (Pair) ((C1607250rom) abstractC1607270rooLIZ).LIZIZ;
                                            long jCurrentTimeMillis3 = System.currentTimeMillis();
                                            C19867812hd c19867812hd2 = (C19867812hd) pair.getFirst();
                                            SdkResponse sdkResponse = (SdkResponse) pair.getSecond();
                                            ArrayList arrayList = new ArrayList();
                                            List<SdkMessage> list = sdkResponse.messages;
                                            if (list != null && !list.isEmpty()) {
                                                long jCurrentTimeMillis4 = System.currentTimeMillis();
                                                for (SdkMessage sdkMessage : sdkResponse.messages) {
                                                    Long l = sdkResponse.now;
                                                    if (l != null) {
                                                        jCurrentTimeMillis = l.longValue();
                                                    } else {
                                                        jCurrentTimeMillis = System.currentTimeMillis();
                                                    }
                                                    Long lLJII = C2257601DHv.LJII(c19867812hd2.LIZJ);
                                                    if (lLJII != null) {
                                                        jCurrentTimeMillis = lLJII.longValue();
                                                    }
                                                    sdkMessage.timestamp = jCurrentTimeMillis;
                                                    sdkMessage.fromHttp = true;
                                                    IMessage iMessageDecode = this.LIZLLL.decode(sdkMessage);
                                                    if (iMessageDecode != null) {
                                                        iMessageDecode.setMessageMethod(sdkMessage.method);
                                                        iMessageDecode.setHttpSendTime(jCurrentTimeMillis2);
                                                        iMessageDecode.setReceiveTime(jCurrentTimeMillis3);
                                                        iMessageDecode.setIsFromFirstRequest(this.LJ);
                                                        if (iMessageDecode instanceof IWRDSSupportMessage) {
                                                            Boolean bool = sdkMessage.need_wrds_store;
                                                            Intrinsics.checkNotNullExpressionValue(bool, "sdkMessage.need_wrds_store");
                                                            ((IWRDSSupportMessage) iMessageDecode).setWRDSMessage(bool.booleanValue());
                                                            Long l2 = sdkMessage.wrds_version;
                                                            Intrinsics.checkNotNullExpressionValue(l2, "sdkMessage.wrds_version");
                                                            ((IWRDSSupportMessage) iMessageDecode).setWRDSVersion(l2.longValue());
                                                            ((IWRDSSupportMessage) iMessageDecode).setWRDSSubKey(sdkMessage.wrds_sub_key);
                                                        }
                                                        arrayList.add(iMessageDecode);
                                                    }
                                                }
                                                long jCurrentTimeMillis5 = System.currentTimeMillis();
                                                Iterator it = arrayList.iterator();
                                                while (it.hasNext()) {
                                                    IMessage iMessage = (IMessage) it.next();
                                                    iMessage.setDecodeStartTime(jCurrentTimeMillis4);
                                                    iMessage.setDecodeEndTime(jCurrentTimeMillis5);
                                                }
                                            }
                                            C1DI0 c1di0 = new C1DI0(sdkResponse, arrayList);
                                            c1di0.LIZ = c19867812hd2;
                                            c1di0.LIZJ = this.LJ;
                                            abstractC1607270rooLIZ2 = new C1607250rom(c1di0);
                                        } else if (abstractC1607270rooLIZ instanceof C1607260ron) {
                                            abstractC1607270rooLIZ2 = new C1607260ron(((C1607260ron) abstractC1607270rooLIZ).LIZIZ);
                                        } else {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        CatcherTrace.reportThrowable(th, "c.s.u.l.sd.ms.ta.HttpCallTask", "exe", "java/lang/Throwable", ProfileManager.VERSION);
                                        if (th instanceof Exception) {
                                            abstractC1607270rooLIZ2 = C19865812hJ.LIZ(th);
                                            LIZIZ(abstractC1607270rooLIZ2);
                                        }
                                        throw th;
                                    }
                                    LIZIZ(abstractC1607270rooLIZ2);
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(c1dit);
                                    Intrinsics.checkNotNullParameter(c1dit, "id");
                                    Intrinsics.checkNotNullParameter(interfaceC19868012hf, "httpClient");
                                    Intrinsics.checkNotNullParameter(c2257211DGi, "messageDecoder");
                                    this.LIZJ = interfaceC19868012hf;
                                    this.LIZLLL = c2257211DGi;
                                    this.LJ = zAreEqual;
                                }
                            };
                            C1DKW c1dkw = c1di4.z.i;
                            Intrinsics.checkNotNullExpressionValue(httpRequest, "httpRequest");
                            c1dkw.LIZIZ(abstractC2258091DJs, httpRequest, c1di4.v);
                            return;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    case 2104:
                        if (!c1di4.LJIIJ() || c1di4.s || c1di4.A.isWSConnected()) {
                            return;
                        }
                        C1DHQ c1dhq2 = c1di4.z;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("determine message fetch strategy, cursor: ");
                        sb2.append(c1di4.j);
                        C1618190s6Q.LIZJ(c1dhq2, StringBuilderCache.release(sb2));
                        HashMap map3 = new HashMap();
                        map3.putAll(c1di4.B.LIZIZ());
                        HashMap map4 = new HashMap();
                        map4.put("fetch_rule", ProfileManager.VERSION);
                        map4.putAll(c1di4.LJIIIIZZ());
                        C12Z7 c12z72 = new C12Z7();
                        String strLJIIIZ2 = c1di4.LJIIIZ();
                        C12Z6 c12z62 = c12z72.LIZ;
                        c12z62.LIZIZ = strLJIIIZ2;
                        c12z62.LIZLLL = map3;
                        c12z62.LJII = map4;
                        c12z62.LJI = "application/x-www-form-urlencoded; charset=UTF-8";
                        C12Z6 httpRequest2 = c12z72.LIZ();
                        c1di4.q = System.currentTimeMillis();
                        c1di4.s = true;
                        final C1DIR c1dir = C1DIR.LIZ;
                        final InterfaceC19868012hf interfaceC19868012hf2 = c1di4.a;
                        final C2257211DGi c2257211DGi2 = c1di4.c;
                        final boolean zAreEqual2 = Intrinsics.areEqual(c1di4.j, "0");
                        AbstractC2258091DJs<C12Z6, C1DI0> abstractC2258091DJs2 = new AbstractC2258091DJs<C12Z6, C1DI0>(c1dir, interfaceC19868012hf2, c2257211DGi2, zAreEqual2) { // from class: X.1DHt
                            public final InterfaceC19868012hf LIZJ;
                            public final C1DGR LIZLLL;
                            public final boolean LJ;

                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // X.AbstractC2258091DJs
                            public final void LIZJ(C12Z6 c12z622) throws Throwable {
                                AbstractC1607270roo abstractC1607270rooLIZ;
                                AbstractC1607270roo abstractC1607270rooLIZ2;
                                long jCurrentTimeMillis;
                                C12Z6 params = c12z622;
                                Intrinsics.checkNotNullParameter(params, "params");
                                long jCurrentTimeMillis2 = System.currentTimeMillis();
                                AbstractC1607270roo<C19867812hd, Exception> abstractC1607270rooLIZ3 = this.LIZJ.LIZ(params);
                                try {
                                    if (abstractC1607270rooLIZ3 instanceof C1607250rom) {
                                        C19867812hd c19867812hd = (C19867812hd) ((C1607250rom) abstractC1607270rooLIZ3).LIZIZ;
                                        if (c19867812hd.LIZ()) {
                                            abstractC1607270rooLIZ = new C1607250rom(TuplesKt.to(c19867812hd, SdkResponse.ADAPTER.decode(c19867812hd.LIZLLL)));
                                        } else {
                                            abstractC1607270rooLIZ = C19865812hJ.LIZ(new HttpException(c19867812hd.LIZ, C2257601DHv.LJFF(c19867812hd)));
                                        }
                                    } else if (abstractC1607270rooLIZ3 instanceof C1607260ron) {
                                        abstractC1607270rooLIZ = new C1607260ron(((C1607260ron) abstractC1607270rooLIZ3).LIZIZ);
                                    } else {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.s.u.l.sd.ms.ta.HttpCallTask", "exe", "java/lang/Throwable", ProfileManager.VERSION);
                                    if (th instanceof Exception) {
                                        abstractC1607270rooLIZ = C19865812hJ.LIZ(th);
                                    } else {
                                        throw th;
                                    }
                                }
                                try {
                                } catch (Throwable th2) {
                                    th = th2;
                                }
                                try {
                                    if (abstractC1607270rooLIZ instanceof C1607250rom) {
                                        Pair pair = (Pair) ((C1607250rom) abstractC1607270rooLIZ).LIZIZ;
                                        long jCurrentTimeMillis3 = System.currentTimeMillis();
                                        C19867812hd c19867812hd2 = (C19867812hd) pair.getFirst();
                                        SdkResponse sdkResponse = (SdkResponse) pair.getSecond();
                                        ArrayList arrayList = new ArrayList();
                                        List<SdkMessage> list = sdkResponse.messages;
                                        if (list != null && !list.isEmpty()) {
                                            long jCurrentTimeMillis4 = System.currentTimeMillis();
                                            for (SdkMessage sdkMessage : sdkResponse.messages) {
                                                Long l = sdkResponse.now;
                                                if (l != null) {
                                                    jCurrentTimeMillis = l.longValue();
                                                } else {
                                                    jCurrentTimeMillis = System.currentTimeMillis();
                                                }
                                                Long lLJII = C2257601DHv.LJII(c19867812hd2.LIZJ);
                                                if (lLJII != null) {
                                                    jCurrentTimeMillis = lLJII.longValue();
                                                }
                                                sdkMessage.timestamp = jCurrentTimeMillis;
                                                sdkMessage.fromHttp = true;
                                                IMessage iMessageDecode = this.LIZLLL.decode(sdkMessage);
                                                if (iMessageDecode != null) {
                                                    iMessageDecode.setMessageMethod(sdkMessage.method);
                                                    iMessageDecode.setHttpSendTime(jCurrentTimeMillis2);
                                                    iMessageDecode.setReceiveTime(jCurrentTimeMillis3);
                                                    iMessageDecode.setIsFromFirstRequest(this.LJ);
                                                    if (iMessageDecode instanceof IWRDSSupportMessage) {
                                                        Boolean bool = sdkMessage.need_wrds_store;
                                                        Intrinsics.checkNotNullExpressionValue(bool, "sdkMessage.need_wrds_store");
                                                        ((IWRDSSupportMessage) iMessageDecode).setWRDSMessage(bool.booleanValue());
                                                        Long l2 = sdkMessage.wrds_version;
                                                        Intrinsics.checkNotNullExpressionValue(l2, "sdkMessage.wrds_version");
                                                        ((IWRDSSupportMessage) iMessageDecode).setWRDSVersion(l2.longValue());
                                                        ((IWRDSSupportMessage) iMessageDecode).setWRDSSubKey(sdkMessage.wrds_sub_key);
                                                    }
                                                    arrayList.add(iMessageDecode);
                                                }
                                            }
                                            long jCurrentTimeMillis5 = System.currentTimeMillis();
                                            Iterator it = arrayList.iterator();
                                            while (it.hasNext()) {
                                                IMessage iMessage = (IMessage) it.next();
                                                iMessage.setDecodeStartTime(jCurrentTimeMillis4);
                                                iMessage.setDecodeEndTime(jCurrentTimeMillis5);
                                            }
                                        }
                                        C1DI0 c1di0 = new C1DI0(sdkResponse, arrayList);
                                        c1di0.LIZ = c19867812hd2;
                                        c1di0.LIZJ = this.LJ;
                                        abstractC1607270rooLIZ2 = new C1607250rom(c1di0);
                                    } else if (abstractC1607270rooLIZ instanceof C1607260ron) {
                                        abstractC1607270rooLIZ2 = new C1607260ron(((C1607260ron) abstractC1607270rooLIZ).LIZIZ);
                                    } else {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    CatcherTrace.reportThrowable(th, "c.s.u.l.sd.ms.ta.HttpCallTask", "exe", "java/lang/Throwable", ProfileManager.VERSION);
                                    if (th instanceof Exception) {
                                        abstractC1607270rooLIZ2 = C19865812hJ.LIZ(th);
                                        LIZIZ(abstractC1607270rooLIZ2);
                                    }
                                    throw th;
                                }
                                LIZIZ(abstractC1607270rooLIZ2);
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(c1dir);
                                Intrinsics.checkNotNullParameter(c1dir, "id");
                                Intrinsics.checkNotNullParameter(interfaceC19868012hf2, "httpClient");
                                Intrinsics.checkNotNullParameter(c2257211DGi2, "messageDecoder");
                                this.LIZJ = interfaceC19868012hf2;
                                this.LIZLLL = c2257211DGi2;
                                this.LJ = zAreEqual2;
                            }
                        };
                        C1DKW c1dkw2 = c1di4.z.i;
                        Intrinsics.checkNotNullExpressionValue(httpRequest2, "httpRequest");
                        c1dkw2.LIZIZ(abstractC2258091DJs2, httpRequest2, c1di4.v);
                        return;
                    case 2105:
                        Object obj2 = msg.obj;
                        if (obj2 != null) {
                            SdkResponse sdkResponse = (SdkResponse) obj2;
                            String str3 = sdkResponse.push_server;
                            Intrinsics.checkNotNullExpressionValue(str3, "response.push_server");
                            Map<String, String> map5 = sdkResponse.route_params;
                            String str4 = sdkResponse.push_server_v2;
                            if (!c1di4.LJIIJ()) {
                                return;
                            }
                            C1DHQ c1dhq3 = c1di4.z;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("connect ws, url: ");
                            sb3.append(str3);
                            C1618190s6Q.LIZJ(c1dhq3, StringBuilderCache.release(sb3));
                            HashMap map6 = new HashMap();
                            if (map5 != null) {
                                map6.putAll(map5);
                            }
                            map6.putAll(c1di4.d.LIZIZ());
                            map6.putAll(c1di4.LJIIIIZZ());
                            map6.putAll(c1di4.B.LIZIZ());
                            c1di4.A.LJI(str3, map6, new C1DI8(c1di4), str4);
                            c1di4.B.LJII();
                            c1di4.LJIILL(5000L);
                            c1di4.LJIILLIIL("2");
                            return;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type com.ss.ugc.live.sdk.msg.data.SdkResponse");
                    case 2106:
                        Object obj3 = msg.obj;
                        if (obj3 != null) {
                            c1di4.LJFF((String) obj3);
                            return;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    case 2107:
                        Object obj4 = msg.obj;
                        if (obj4 != null) {
                            final C2257211DGi c2257211DGi3 = c1di4.c;
                            final C1DH4 c1dh4 = c1di4.d;
                            c1di4.z.i.LIZIZ(new AbstractC2258091DJs<PayloadItem, C1DI0>(c2257211DGi3, c1dh4) { // from class: X.1DHr
                                public final C1DGR LIZJ;
                                public final C1DH4 LIZLLL;

                                @Override // X.AbstractC2258091DJs
                                public final void LIZJ(PayloadItem payloadItem) {
                                    long jCurrentTimeMillis;
                                    Object next2;
                                    PayloadItem params = payloadItem;
                                    Intrinsics.checkNotNullParameter(params, "params");
                                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                                    SdkResponse sdkResponseDecode = SdkResponse.ADAPTER.decode(this.LIZLLL.LIZ(params));
                                    C2257341DGv c2257341DGv = new C2257341DGv();
                                    ArrayList arrayList = new ArrayList();
                                    List<C1603020rhx> headers = params.getHeaders();
                                    String str5 = null;
                                    if (headers != null) {
                                        Iterator<T> it = headers.iterator();
                                        while (true) {
                                            if (it.hasNext()) {
                                                next2 = it.next();
                                                if (StringsKt__StringsJVMKt.equals("im-first_push_flag", ((C1603020rhx) next2).LIZ, true)) {
                                                    break;
                                                }
                                            } else {
                                                next2 = null;
                                                break;
                                            }
                                        }
                                        C1603020rhx c1603020rhx = (C1603020rhx) next2;
                                        if (c1603020rhx != null) {
                                            str5 = c1603020rhx.LIZIZ;
                                        }
                                    }
                                    boolean zAreEqual3 = Intrinsics.areEqual(str5, "true");
                                    List<SdkMessage> list = sdkResponseDecode.messages;
                                    boolean z2 = false;
                                    if (list != null && !list.isEmpty()) {
                                        long jCurrentTimeMillis3 = System.currentTimeMillis();
                                        c2257341DGv.LJ = sdkResponseDecode.messages.size();
                                        for (SdkMessage sdkMessage : sdkResponseDecode.messages) {
                                            Long l = sdkResponseDecode.now;
                                            if (l != null) {
                                                jCurrentTimeMillis = l.longValue();
                                            } else {
                                                jCurrentTimeMillis = System.currentTimeMillis();
                                            }
                                            Long lLJII = C2257601DHv.LJII(params.getHeaders());
                                            if (lLJII != null) {
                                                jCurrentTimeMillis = lLJII.longValue();
                                            }
                                            sdkMessage.timestamp = jCurrentTimeMillis;
                                            sdkMessage.fromHttp = z2;
                                            IMessage iMessageDecode = this.LIZJ.decode(sdkMessage);
                                            if (iMessageDecode != null) {
                                                iMessageDecode.setMessageMethod(sdkMessage.method);
                                                iMessageDecode.setReceiveTime(params.receiveTime);
                                                iMessageDecode.setIsFromFirstRequest(zAreEqual3);
                                                if (iMessageDecode instanceof IWRDSSupportMessage) {
                                                    IWRDSSupportMessage iWRDSSupportMessage = (IWRDSSupportMessage) iMessageDecode;
                                                    Boolean bool = sdkMessage.need_wrds_store;
                                                    Intrinsics.checkNotNullExpressionValue(bool, "sdkMessage.need_wrds_store");
                                                    iWRDSSupportMessage.setWRDSMessage(bool.booleanValue());
                                                    Long l2 = sdkMessage.wrds_version;
                                                    Intrinsics.checkNotNullExpressionValue(l2, "sdkMessage.wrds_version");
                                                    iWRDSSupportMessage.setWRDSVersion(l2.longValue());
                                                    iWRDSSupportMessage.setWRDSSubKey(sdkMessage.wrds_sub_key);
                                                }
                                                arrayList.add(iMessageDecode);
                                            } else {
                                                c2257341DGv.LIZ(sdkMessage.msg_id);
                                            }
                                            z2 = false;
                                        }
                                        long jCurrentTimeMillis4 = System.currentTimeMillis();
                                        Iterator it2 = arrayList.iterator();
                                        while (it2.hasNext()) {
                                            IMessage iMessage = (IMessage) it2.next();
                                            iMessage.setDecodeStartTime(jCurrentTimeMillis3);
                                            iMessage.setDecodeEndTime(jCurrentTimeMillis4);
                                        }
                                    }
                                    c2257341DGv.LIZ = params.receiveTime;
                                    c2257341DGv.LIZIZ = jCurrentTimeMillis2;
                                    c2257341DGv.LIZJ = System.currentTimeMillis();
                                    C1DI0 c1di0 = new C1DI0(sdkResponseDecode, arrayList, c2257341DGv);
                                    c1di0.LIZIZ = params;
                                    c1di0.LIZJ = zAreEqual3;
                                    LIZIZ(new C1607250rom(c1di0));
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(C1DIU.LIZ);
                                    Intrinsics.checkNotNullParameter(c2257211DGi3, "messageDecoder");
                                    Intrinsics.checkNotNullParameter(c1dh4, "wsPayloadCompressStrategy");
                                    this.LIZJ = c2257211DGi3;
                                    this.LIZLLL = c1dh4;
                                }
                            }, obj4, c1di4.v);
                            return;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type com.ss.ugc.live.sdk.message.data.PayloadItem");
                    case 2108:
                        if (!c1di4.LJIIJ() || !c1di4.A.isWSConnected()) {
                            return;
                        }
                        long jIncrementAndGet = c1di4.x.incrementAndGet();
                        c1di4.y = System.currentTimeMillis();
                        HeartbeatPacket.Builder builder = new HeartbeatPacket.Builder();
                        Iterator<T> it = c1di4.C.iterator();
                        while (it.hasNext()) {
                            ((C1DHV) it.next()).processHeartbeatPacket(builder);
                        }
                        HeartbeatPacket heartbeatPacketBuild = builder.build();
                        C1DHQ c1dhq4 = c1di4.z;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("send heartbeat packet: seqId is ");
                        sb4.append(jIncrementAndGet);
                        C1618190s6Q.LIZJ(c1dhq4, StringBuilderCache.release(sb4));
                        ArrayList arrayList = new ArrayList();
                        WSState wSState = c1di4.A;
                        byte[] bArrEncode = HeartbeatPacket.ADAPTER.encode(heartbeatPacketBuild);
                        Intrinsics.checkNotNullExpressionValue(bArrEncode, "HeartbeatPacket.ADAPTER.encode(heartbeatPacket)");
                        wSState.LJIIJJI("hb", bArrEncode, arrayList, jIncrementAndGet, jIncrementAndGet);
                        c1di4.LJIILJJIL();
                        return;
                    case 2109:
                        Object obj5 = msg.obj;
                        if (obj5 != null) {
                            PayloadItem payloadItem = (PayloadItem) obj5;
                            try {
                                payloadItem.getSeqId();
                                long j = c1di4.y;
                                List<C1603020rhx> headers = payloadItem.getHeaders();
                                if (headers != null) {
                                    Iterator<T> it2 = headers.iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            next = it2.next();
                                            if (Intrinsics.areEqual(((C1603020rhx) next).LIZ, "server_time")) {
                                            }
                                        } else {
                                            next = null;
                                        }
                                    }
                                    C1603020rhx c1603020rhx = (C1603020rhx) next;
                                    if (c1603020rhx != null && (str = c1603020rhx.LIZIZ) != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) != null) {
                                        jLongValue = longOrNull.longValue();
                                    }
                                }
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                C1DHQ c1dhq5 = c1di4.z;
                                StringBuilder sb5 = StringBuilderCache.get();
                                sb5.append("sendPacketTime = ");
                                sb5.append(j);
                                sb5.append(", serverTime = ");
                                sb5.append(jLongValue);
                                sb5.append(", receivePacketTime = ");
                                sb5.append(jCurrentTimeMillis);
                                sb5.append(", serverTimeGap = ");
                                sb5.append((jLongValue + ((jCurrentTimeMillis - j) / 2)) - jCurrentTimeMillis);
                                C1618190s6Q.LIZJ(c1dhq5, StringBuilderCache.release(sb5));
                                return;
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.u.l.sd.ms.pro4.ComposeMessageProvider", "processServerHeartbeatPacket", "java/lang/Throwable", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                                return;
                            }
                        }
                        throw new NullPointerException("null cannot be cast to non-null type com.ss.ugc.live.sdk.message.data.PayloadItem");
                    case 2110:
                    default:
                        return;
                    case 2111:
                        if (c1di4.A.LJIIIZ()) {
                            c1di4.LJFF("ws connect timeout");
                        }
                        c1di4.LJIILIIL(0L);
                        return;
                    case 2112:
                        c1di4.LJ();
                        return;
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "ComposeMessageProvider_<init>");
        this.g = (C1DI5) transmitHandler;
        TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) { // from class: X.1BgH
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final void LJI(Message msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                C1DI4 c1di4 = this.r;
                c1di4.getClass();
                int i = msg.what;
                if (i != 2101) {
                    if (i == 2102) {
                        Object obj = msg.obj;
                        if (obj != null) {
                            if (((Boolean) obj).booleanValue()) {
                                c1di4.j = "0";
                                c1di4.i = "";
                            }
                            QmiHandler.removeCallbacksAndMessages2(c1di4.g, null);
                            c1di4.g.sendMessage(c1di4.g.obtainMessage(2106, "pause"));
                            return;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }
                    return;
                }
                c1di4.o = System.currentTimeMillis();
                if (c1di4.b) {
                    if (c1di4.e) {
                        c1di4.g.obtainMessage(2112).sendToTarget();
                        return;
                    } else {
                        c1di4.g.obtainMessage(2104).sendToTarget();
                        return;
                    }
                }
                c1di4.g.obtainMessage(2103, "0").sendToTarget();
            }
        };
        QmiHandler.setName2(transmitHandler2, "ComposeMessageProvider_<init>");
        this.h = (HandlerC2215261BgH) transmitHandler2;
        this.i = "";
        this.j = "0";
        this.k = 1000L;
        this.r = 10L;
        this.v = new C1DHS(this);
        this.w = new ArrayList();
        this.x = new AtomicLong(0L);
    }
}
