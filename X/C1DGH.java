package X;

import O.O;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IMiddlewareHostNetwork;
import com.bytedance.android.livesdk.config.LIVE_WS_FRONTIER_URL_REPLACE;
import com.bytedance.android.livesdkapi.ws.LiveWsConnectState;
import com.bytedance.android.livesdkapi.ws.LiveWsMessage;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.live.sdk.message.data.PayloadItem;
import com.ss.ugc.live.sdk.msg.unify.network.IUnifyWSClient;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.1DGH, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DGH implements IUnifyWSClient {
    public final int LIZ;
    public final Context LIZIZ;
    public final InterfaceC1144304Sw<Map<String, String>> LIZJ;
    public C1DGE LIZLLL;
    public InterfaceC2256891DFc LJ;

    public C1DGH(Context applicationContext, C076O tokenParams) {
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        Intrinsics.checkNotNullParameter(tokenParams, "tokenParams");
        this.LIZ = 10000;
        this.LIZIZ = applicationContext;
        this.LIZJ = tokenParams;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.ugc.live.sdk.msg.unify.network.IUnifyWSClient
    public final C1DJS connect(String str, Map<String, String> params, final InterfaceC2256891DFc onWSListener, String str2) {
        Object next;
        String strC;
        List listSplit$default;
        String str3;
        List listSplit$default2;
        String str4;
        String str5 = str2;
        String url = str;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(onWSListener, "onWSListener");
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
        params.get("compress");
        this.LJ = onWSListener;
        try {
            Boolean value = LIVE_WS_FRONTIER_URL_REPLACE.INSTANCE.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            if (value.booleanValue()) {
                Uri uri = Uri.parse(url);
                String host = uri.getHost();
                if (host != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) host, new String[]{"."}, false, 0, 6, (Object) null)) != null && (str3 = (String) CollectionsKt___CollectionsKt.firstOrNull(listSplit$default)) != null && (listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) str3, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SERVER}, false, 0, 6, (Object) null)) != null && (str4 = (String) CollectionsKt___CollectionsKt.lastOrNull(listSplit$default2)) != null) {
                    int iHashCode = str4.hashCode();
                    if (iHashCode == 3332) {
                        if (!str4.equals("hl")) {
                        }
                        new StringBuilder();
                        strC = O.C("webcast100-ws-frontier-", str4, ".amemv.com");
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
            CatcherTrace.reportThrowable(th, "c.b.a.li.uni12.uni27", "con9", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (!C1611380rvR.LIZJ()) {
            str5 = null;
        }
        C1408150mde.LIZ(O.C("try register ws channel, private protocol enable ", Boolean.valueOf(C1611380rvR.LIZJ()), ", actual url: ", url, "actual url for private protocol: ", str5));
        final C1DGE c1dgeRegisterWsChannel = ((IMiddlewareHostNetwork) ServiceManager.LJIIJ(IMiddlewareHostNetwork.class)).registerWsChannel(this.LIZIZ, url, map, map2, new C1DG2() { // from class: X.1DFd
            public boolean a;

            @Override // X.C1DG2
            public final void LIZ(LiveWsMessage liveWsMessage) {
                Intrinsics.checkNotNullParameter(liveWsMessage, "liveWsMessage");
                try {
                    onWSListener.LIZ(C1DFJ.LIZIZ(liveWsMessage));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.uni12.UnifyWSClient$connect$liveWsBride$1", "orec1ms", "java/lang/Exception", ProfileManager.VERSION);
                }
            }

            @Override // X.C1DG2
            public void onReceiveConnectEvent(LiveWsConnectState liveWsConnectState, JSONObject jSONObject) {
                int i;
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                String strRelease;
                if (liveWsConnectState == null) {
                    i = -1;
                } else {
                    i = C11KG.LIZ[liveWsConnectState.ordinal()];
                }
                if (i != 1) {
                    String strOptString = "";
                    if (i != 2) {
                        if (i != 3) {
                            if (i == 4) {
                                this.a = true;
                                C1408150mde.LIZ("ws connect success");
                                onWSListener.onWSConnected();
                                return;
                            }
                            return;
                        }
                        if (jSONObject != null) {
                            strOptString = jSONObject.optString("error", "");
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("ws connect closed, previous connect state: ");
                        sb.append(this.a);
                        C1408150mde.LIZ(StringBuilderCache.release(sb));
                        if (this.a) {
                            C1DGE c1dge = this.b.LIZLLL;
                            if (c1dge != null) {
                                c1dge.LIZ();
                            }
                            InterfaceC2256891DFc interfaceC2256891DFc = onWSListener;
                            if (strOptString != null && strOptString.length() != 0) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("close_due_to_");
                                sb2.append(strOptString);
                                strRelease = StringBuilderCache.release(sb2);
                            } else {
                                strRelease = "close";
                            }
                            interfaceC2256891DFc.onWSDisconnected(strRelease);
                            this.b.LJ = null;
                        }
                        this.a = false;
                        return;
                    }
                    if (jSONObject != null) {
                        jSONObject.optInt("error_code", -3);
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                        String strOptString2 = jSONObject.optString("error", "");
                        int iOptInt = jSONObject.optInt("channel_type");
                        int iOptInt2 = jSONObject.optInt("type", 1);
                        if (iOptInt == 1 && iOptInt2 == 1 && TextUtils.isEmpty(strOptString2)) {
                            return;
                        }
                        if (!TextUtils.isEmpty(strOptString2)) {
                            Intrinsics.checkNotNull(strOptString2);
                            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = strOptString2;
                        }
                    } else {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "unknow";
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("ws connect failed due to ");
                    sb3.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                    C1408150mde.LIZ(StringBuilderCache.release(sb3));
                    C1DGE c1dge2 = this.b.LIZLLL;
                    if (c1dge2 != null) {
                        c1dge2.LIZ();
                    }
                    onWSListener.onWSDisconnected(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                    this.b.LJ = null;
                    this.a = false;
                    return;
                }
                this.a = false;
            }
        }, this.LIZ, str5);
        this.LIZLLL = c1dgeRegisterWsChannel;
        return new C1DJS() { // from class: X.1DG8
            @Override // X.C1DJS
            public final void disconnect() {
                C1DGE c1dge = c1dgeRegisterWsChannel;
                if (c1dge != null) {
                    c1dge.LIZ();
                }
                this.LJ = null;
            }

            @Override // X.C1DJS
            public final boolean isWsConnected() {
                C1DGE c1dge = c1dgeRegisterWsChannel;
                if (c1dge != null) {
                    return c1dge.isConnected();
                }
                return false;
            }

            @Override // X.C1DJS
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
        };
    }
}
