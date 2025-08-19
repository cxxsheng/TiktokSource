package X;

import O.O;
import android.content.Context;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IMiddlewareHostNetwork;
import com.bytedance.android.livesdk.config.LIVE_IM_WSS_ACK_ENABLE_HEADER;
import com.bytedance.android.livesdk.config.LIVE_WS_FRONTIER_URL_REPLACE;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.android.livesdkapi.ws.LiveWsConnectState;
import com.bytedance.android.livesdkapi.ws.LiveWsMessage;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.live.sdk.message.data.PayloadItem;
import com.ss.ugc.live.sdk.message.data.PayloadItemType;
import com.ss.ugc.live.sdk.msg.network.IWSBridge2;
import com.ss.ugc.live.sdk.msg.network.IWSClient;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1DGI, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DGI implements IWSClient {
    public final int LIZ;
    public final Context LIZIZ;
    public final InterfaceC1144304Sw<Map<String, String>> LIZJ;
    public final InterfaceC1144304Sw<Long> LIZLLL;
    public final InterfaceC1144304Sw<String> LJ;
    public final InterfaceC1144304Sw<Boolean> LJFF;
    public C1DGE LJI;
    public final C1DGL LJII;
    public C1DFY LJIIIIZZ;
    public final C1DGM LJIIIZ;
    public InterfaceC1144304Sw<Map<String, String>> LJIIJ;

    public final void LIZIZ(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ws disconnected, reason: ");
        sb.append(reason);
        C1DGN.LIZ(StringBuilderCache.release(sb));
        C1DGE c1dge = this.LJI;
        if (c1dge != null) {
            c1dge.LIZ();
        }
        C1DFY c1dfy = this.LJIIIIZZ;
        if (c1dfy != null) {
            c1dfy.onWSDisconnected(reason);
        }
        this.LJIIIIZZ = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.ugc.live.sdk.msg.network.IWSClient
    public final C1DIP connect(String str, Map<String, String> params, final C1DFY onWSListener, String str2) {
        String str3;
        Object next;
        String strC;
        List listSplit$default;
        String str4;
        List listSplit$default2;
        String str5;
        String url = str;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(onWSListener, "onWSListener");
        C1DGL c1dgl = this.LJII;
        c1dgl.LIZLLL = this.LIZ;
        c1dgl.LIZJ = this.LJ.get();
        C1DGL c1dgl2 = this.LJII;
        if (!c1dgl2.LIZIZ) {
            c1dgl2.LIZIZ = true;
            c1dgl2.LIZ = SystemClock.uptimeMillis();
        }
        HashMap map = new HashMap(params);
        HashMap map2 = new HashMap();
        Map<String, String> map3 = this.LIZJ.get();
        Intrinsics.checkNotNullExpressionValue(map3, "get(...)");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, String> entry : map3.entrySet()) {
            if (entry.getKey().length() > 0 && entry.getValue().length() > 0) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it = linkedHashMap.keySet().iterator();
        while (true) {
            str3 = null;
            if (it.hasNext()) {
                next = it.next();
                if (StringsKt__StringsJVMKt.equals((String) next, "X-Tt-Token", true)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        String str6 = "";
        if (next != null) {
            Object obj = linkedHashMap.get(next);
            if (obj == null) {
                obj = "";
            }
            map2.put(next, obj);
        }
        Iterator it2 = linkedHashMap.keySet().iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next2 = it2.next();
            if (StringsKt__StringsJVMKt.equals((String) next2, "sdk-version", true)) {
                if (next2 != null) {
                    Object obj2 = linkedHashMap.get(next2);
                    if (obj2 != 0) {
                        str6 = obj2;
                    }
                    map2.put(next2, str6);
                }
            }
        }
        final String str7 = params.get("compress");
        this.LJIIIIZZ = onWSListener;
        try {
            Boolean value = LIVE_WS_FRONTIER_URL_REPLACE.INSTANCE.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            if (value.booleanValue()) {
                Uri uri = Uri.parse(url);
                String host = uri.getHost();
                if (host != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) host, new String[]{"."}, false, 0, 6, (Object) null)) != null && (str4 = (String) CollectionsKt___CollectionsKt.firstOrNull(listSplit$default)) != null && (listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) str4, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SERVER}, false, 0, 6, (Object) null)) != null && (str5 = (String) CollectionsKt___CollectionsKt.lastOrNull(listSplit$default2)) != null) {
                    int iHashCode = str5.hashCode();
                    if (iHashCode == 3332) {
                        if (!str5.equals("hl")) {
                        }
                        new StringBuilder();
                        strC = O.C("webcast100-ws-frontier-", str5, ".amemv.com");
                    } else {
                        strC = iHashCode != 3450 ? "webcast100-ws-frontier.amemv.com" : "webcast100-ws-frontier.amemv.com";
                    }
                    String string = uri.buildUpon().authority(strC).build().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    url = string;
                } else {
                    String string2 = uri.buildUpon().authority(strC).build().toString();
                    Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                    url = string2;
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.mes.con1.dep.mes38", "con9", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (C1611380rvR.LIZJ()) {
            str3 = str2;
        }
        C1DGN.LIZ(O.C("try register ws channel, private protocol enable ", Boolean.valueOf(C1611380rvR.LIZJ()), ", actual url: ", url, "actual url for private protocol: ", str3));
        this.LJII.LJ = !TextUtils.isEmpty(str3);
        final C1DGE c1dgeRegisterWsChannel = ((IMiddlewareHostNetwork) ServiceManager.LJIIJ(IMiddlewareHostNetwork.class)).registerWsChannel(this.LIZIZ, url, map, map2, new C1DG2() { // from class: X.1DGK
            public boolean a;

            @Override // X.C1DG2
            public final void LIZ(LiveWsMessage liveWsMessage) {
                Intrinsics.checkNotNullParameter(liveWsMessage, "liveWsMessage");
                try {
                    PayloadItem payloadItemLIZIZ = C1DFJ.LIZIZ(liveWsMessage);
                    if (Intrinsics.areEqual(payloadItemLIZIZ.getPayloadType(), PayloadItemType.PAYLOAD_TYPE_UPLINK.getType())) {
                        C1DGN.LIZ("ws uplink packet received");
                        onWSListener.LJ(payloadItemLIZIZ);
                    } else {
                        onWSListener.LIZ(payloadItemLIZIZ);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.mes.con1.dep.MessageWSClient$connect$liveWsBride$1", "orec1ms", "java/lang/Exception", ProfileManager.VERSION);
                }
            }

            @Override // X.C1DG2
            public void onReceiveConnectEvent(LiveWsConnectState liveWsConnectState, JSONObject jSONObject) throws JSONException {
                int i;
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                int iOptInt;
                int i2;
                boolean z;
                if (liveWsConnectState == null) {
                    i = -1;
                } else {
                    i = C11KF.LIZ[liveWsConnectState.ordinal()];
                }
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i == 4) {
                                this.a = true;
                                C1DGI c1dgi = this.b;
                                C1DGL c1dgl3 = c1dgi.LJII;
                                Long l = c1dgi.LIZLLL.get();
                                Intrinsics.checkNotNullExpressionValue(l, "get(...)");
                                l.longValue();
                                String str8 = str7;
                                long jLJIIZILJ = c1dgl3.LJIIZILJ();
                                int i3 = c1dgl3.LIZLLL;
                                String str9 = c1dgl3.LIZJ;
                                boolean z2 = c1dgl3.LJ;
                                JSONObject jSONObject2 = new JSONObject();
                                if (str9 != null) {
                                    jSONObject2.put("room_tag", str9);
                                }
                                jSONObject2.put("channel_id", i3);
                                jSONObject2.put("compress", str8);
                                jSONObject2.put("use_private_protocol", z2);
                                C944720aaB c944720aaB = new C944720aaB("ttlive_msg_ws_connect_status_all", LiveTracingMonitor.EventModule.LIVE_MESSAGE);
                                c944720aaB.LJIILIIL(0);
                                c944720aaB.LJIIIZ(jLJIIZILJ);
                                c944720aaB.LIZIZ(jSONObject2);
                                c944720aaB.LJFF = false;
                                c944720aaB.LIZ().LIZ();
                                C1DGN.LIZ("ws connect success");
                                onWSListener.onWSConnected();
                                return;
                            }
                            return;
                        }
                        if (jSONObject != null) {
                            String strOptString = jSONObject.optString("error", "");
                            if (!TextUtils.isEmpty(strOptString)) {
                                C1DGI c1dgi2 = this.b;
                                C1DGL c1dgl4 = c1dgi2.LJII;
                                Long l2 = c1dgi2.LIZLLL.get();
                                Intrinsics.checkNotNullExpressionValue(l2, "get(...)");
                                l2.longValue();
                                c1dgl4.LJIJ(-4, strOptString, str7);
                            }
                        }
                        boolean z3 = this.a;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("ws connect closed, before ws connected: ");
                        sb.append(z3);
                        C1DGN.LIZ(StringBuilderCache.release(sb));
                        if (this.a) {
                            C1DGE c1dge = this.b.LJI;
                            if (c1dge != null) {
                                c1dge.LIZ();
                            }
                            onWSListener.onWSDisconnected("close");
                            this.b.LJIIIIZZ = null;
                        }
                        this.a = false;
                        return;
                    }
                    if (jSONObject != null) {
                        iOptInt = jSONObject.optInt("error_code", -3);
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                        String strOptString2 = jSONObject.optString("error", "");
                        int iOptInt2 = jSONObject.optInt("channel_type");
                        int iOptInt3 = jSONObject.optInt("type", 1);
                        if (iOptInt2 == 1 && iOptInt3 == 1 && TextUtils.isEmpty(strOptString2)) {
                            return;
                        }
                        if (!TextUtils.isEmpty(strOptString2)) {
                            Intrinsics.checkNotNull(strOptString2);
                            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = strOptString2;
                        }
                    } else {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "unknow";
                        iOptInt = 0;
                    }
                    int length = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.length() - 1;
                    int i4 = 0;
                    boolean z4 = false;
                    while (i4 <= length) {
                        if (!z4) {
                            i2 = i4;
                        } else {
                            i2 = length;
                        }
                        if (Intrinsics.compare((int) strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.charAt(i2), 32) <= 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (!z4) {
                            if (!z) {
                                z4 = true;
                            } else {
                                i4++;
                            }
                        } else if (!z) {
                            break;
                        } else {
                            length--;
                        }
                    }
                    if (TextUtils.equals(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.subSequence(i4, length + 1).toString(), "internet is down, skip...")) {
                        C1DGI c1dgi3 = this.b;
                        C1DGL c1dgl5 = c1dgi3.LJII;
                        Long l3 = c1dgi3.LIZLLL.get();
                        Intrinsics.checkNotNullExpressionValue(l3, "get(...)");
                        l3.longValue();
                        c1dgl5.LJIIZILJ();
                    } else {
                        C1DGI c1dgi4 = this.b;
                        C1DGL c1dgl6 = c1dgi4.LJII;
                        Long l4 = c1dgi4.LIZLLL.get();
                        Intrinsics.checkNotNullExpressionValue(l4, "get(...)");
                        l4.longValue();
                        c1dgl6.LJIJ(iOptInt, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, str7);
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("ws connect failed, reason: ");
                    sb2.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                    C1DGN.LIZ(StringBuilderCache.release(sb2));
                    C1DGE c1dge2 = this.b.LJI;
                    if (c1dge2 != null) {
                        c1dge2.LIZ();
                    }
                    onWSListener.onWSDisconnected(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                    this.b.LJIIIIZZ = null;
                    this.a = false;
                    return;
                }
                this.a = false;
            }
        }, this.LIZ, str3);
        this.LJI = c1dgeRegisterWsChannel;
        return new IWSBridge2() { // from class: X.1DGJ
            @Override // X.C1DIP
            public final void disconnect() {
                C1DGE c1dge = c1dgeRegisterWsChannel;
                if (c1dge != null) {
                    c1dge.LIZ();
                }
                this.LJIIIIZZ = null;
            }

            @Override // X.C1DIP
            public final boolean isWsConnected() {
                C1DGE c1dge = c1dgeRegisterWsChannel;
                if (c1dge != null) {
                    return c1dge.isConnected();
                }
                return false;
            }

            @Override // X.C1DIP
            public final void LIZIZ(PayloadItem payloadItem) {
                Intrinsics.checkNotNullParameter(payloadItem, "payloadItem");
                C1DGE c1dge = c1dgeRegisterWsChannel;
                if (c1dge != null && c1dge.isConnected() && Intrinsics.areEqual(payloadItem.getPayloadType(), PayloadItemType.PAYLOAD_TYPE_UPLINK.getType())) {
                    C1DG0 c1dg0 = new C1DG0(this.LIZ);
                    c1dg0.LIZJ = payloadItem.getLogId();
                    c1dg0.LJIIIIZZ = payloadItem.getSeqId();
                    c1dg0.LIZLLL = 20146;
                    c1dg0.LJ = 1;
                    c1dg0.LJFF = payloadItem.getPayload();
                    c1dg0.LJI = payloadItem.getPayloadType();
                    c1dg0.LJII = payloadItem.getPayloadEncoding();
                    c1dg0.LJIIJ = 2;
                    c1dgeRegisterWsChannel.LIZIZ(c1dg0.LIZIZ());
                }
            }

            @Override // com.ss.ugc.live.sdk.msg.network.IWSBridge2
            public final void send(PayloadItem payloadItem) {
                Intrinsics.checkNotNullParameter(payloadItem, "payloadItem");
                C1DGE c1dge = c1dgeRegisterWsChannel;
                if (c1dge != null && c1dge.isConnected()) {
                    C1DG0 c1dg0 = new C1DG0(this.LIZ);
                    c1dg0.LIZJ = payloadItem.getLogId();
                    c1dg0.LJIIIIZZ = payloadItem.getSeqId();
                    c1dg0.LIZLLL = payloadItem.getService();
                    c1dg0.LJ = payloadItem.getMethod();
                    c1dg0.LJFF = payloadItem.getPayload();
                    c1dg0.LJI = payloadItem.getPayloadType();
                    c1dg0.LJII = payloadItem.getPayloadEncoding();
                    c1dg0.LJIIJ = 2;
                    List<C1603020rhx> headers = payloadItem.getHeaders();
                    if (headers != null) {
                        for (C1603020rhx c1603020rhx : headers) {
                            c1dg0.LIZ(c1603020rhx.LIZ, c1603020rhx.LIZIZ);
                        }
                    }
                    c1dgeRegisterWsChannel.LIZIZ(c1dg0.LIZIZ());
                }
            }

            @Override // X.C1DIP
            public final void LIZJ(PayloadItem payloadItem) throws JSONException {
                boolean z;
                Map<String, String> map4;
                Intrinsics.checkNotNullParameter(payloadItem, "payloadItem");
                C1DGE c1dge = c1dgeRegisterWsChannel;
                if (c1dge != null && c1dge.isConnected()) {
                    if (TextUtils.equals(payloadItem.getPayloadType(), "msg")) {
                        LiveTracingMonitor.LIZLLL("ttlive_illegal_ws_packet_send", LiveTracingMonitor.EventModule.LIVE_MESSAGE, LiveTracingMonitor.EventType.BUSSINESS_API_CALL, null, null, new JSONObject());
                        LiveTraceLogger liveTraceLoggerInst = LiveTraceLogger.inst();
                        Exception exc = new Exception("stack");
                        liveTraceLoggerInst.getClass();
                        AbstractC212611182c.LJ("LiveMessageTracer", "illegal ws packet send", exc);
                    }
                    C1DGI c1dgi = this;
                    if (c1dgi.LIZ == 10001) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        boolean z2 = !c1dgi.LJFF.get().booleanValue();
                        if (Intrinsics.areEqual(payloadItem.getPayloadType(), PayloadItemType.PAYLOAD_TYPE_ACK.getType())) {
                            HashMap map5 = new HashMap();
                            List<C1603020rhx> headers = payloadItem.getHeaders();
                            if (headers != null) {
                                for (C1603020rhx c1603020rhx : headers) {
                                    String str8 = c1603020rhx.LIZ;
                                    String str9 = c1603020rhx.LIZIZ;
                                    if (str8 != null && str8.length() != 0 && str9 != null && str9.length() != 0) {
                                        map5.put(str8, str9);
                                    }
                                }
                            }
                            if (!map5.isEmpty()) {
                                Integer value2 = LIVE_IM_WSS_ACK_ENABLE_HEADER.INSTANCE.getValue();
                                Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                                int iIntValue = value2.intValue();
                                if (iIntValue != 1) {
                                    String str10 = "0";
                                    if (iIntValue != 2) {
                                        if (iIntValue != 3) {
                                            map5.remove("client_recv_time");
                                            map5.remove("client_start_pack_time");
                                            map5.remove("client_finish_pack_time");
                                            map5.remove("client_send_ack_time");
                                        } else {
                                            if (!z2) {
                                                str10 = ProfileManager.VERSION;
                                            }
                                            map5.put("client_status", str10);
                                        }
                                    } else {
                                        map5.remove("client_start_pack_time");
                                        map5.remove("client_finish_pack_time");
                                        map5.remove("client_send_ack_time");
                                        if (!z2) {
                                            str10 = ProfileManager.VERSION;
                                        }
                                        map5.put("client_status", str10);
                                    }
                                } else {
                                    map5.remove("client_start_pack_time");
                                    map5.remove("client_finish_pack_time");
                                    map5.remove("client_send_ack_time");
                                }
                                ArrayList arrayList = new ArrayList(map5.size());
                                for (Map.Entry entry2 : map5.entrySet()) {
                                    arrayList.add(new C1603020rhx((String) entry2.getKey(), (String) entry2.getValue()));
                                }
                                payloadItem.setHeaders(arrayList);
                            }
                        }
                    }
                    C1DG0 c1dg0 = new C1DG0(this.LIZ);
                    c1dg0.LIZJ = payloadItem.getLogId();
                    c1dg0.LJIIIIZZ = payloadItem.getSeqId();
                    c1dg0.LIZLLL = 1;
                    c1dg0.LJ = 1;
                    c1dg0.LJFF = payloadItem.getPayload();
                    c1dg0.LJI = payloadItem.getPayloadType();
                    c1dg0.LJII = payloadItem.getPayloadEncoding();
                    c1dg0.LJIIJ = 2;
                    List<C1603020rhx> headers2 = payloadItem.getHeaders();
                    if (headers2 != null) {
                        for (C1603020rhx c1603020rhx2 : headers2) {
                            c1dg0.LIZ(c1603020rhx2.LIZ, c1603020rhx2.LIZIZ);
                        }
                    }
                    if (TextUtils.equals(payloadItem.getPayloadType(), "ack") && (map4 = this.LJIIJ.get()) != null) {
                        for (Map.Entry<String, String> entry3 : map4.entrySet()) {
                            c1dg0.LIZ(entry3.getKey(), entry3.getValue());
                        }
                    }
                    c1dgeRegisterWsChannel.LIZIZ(c1dg0.LIZIZ());
                }
            }
        };
    }

    public C1DGI(int i, Context applicationContext, InterfaceC1144304Sw<Map<String, String>> tokenParams, InterfaceC1144304Sw<Long> roomIdSupplier, InterfaceC1144304Sw<String> roomTagSupplier, InterfaceC1144304Sw<Boolean> appBackgroundSupplier) {
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        Intrinsics.checkNotNullParameter(tokenParams, "tokenParams");
        Intrinsics.checkNotNullParameter(roomIdSupplier, "roomIdSupplier");
        Intrinsics.checkNotNullParameter(roomTagSupplier, "roomTagSupplier");
        Intrinsics.checkNotNullParameter(appBackgroundSupplier, "appBackgroundSupplier");
        this.LIZ = i;
        this.LIZIZ = applicationContext;
        this.LIZJ = tokenParams;
        this.LIZLLL = roomIdSupplier;
        this.LJ = roomTagSupplier;
        this.LJFF = appBackgroundSupplier;
        this.LJII = new C1DGL();
        this.LJIIIZ = new C1DGM(this);
        this.LJIIJ = new InterfaceC1144304Sw() { // from class: X.069A
            @Override // X.InterfaceC1144304Sw
            public final Object get() {
                return MapsKt__MapsKt.emptyMap();
            }
        };
    }
}
