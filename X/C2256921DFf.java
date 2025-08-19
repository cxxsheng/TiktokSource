package X;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.live.sdk.message.data.PayloadItem;
import com.ss.ugc.live.sdk.msg.network.IWSBridge2;
import com.ss.ugc.live.sdk.msg.utils.MainTaskScheduler;
import com.ss.ugc.live.sdk.platform.MessagePlatform;
import com.ss.ugc.live.sdk.platform.network.ws.base.LiveWsConnectState;
import com.ss.ugc.live.sdk.platform.network.ws.base.LiveWsMessage;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* renamed from: X.1DFf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2256921DFf implements InterfaceC2256941DFh {
    public C1DFF LIZ;
    public C1DFY LIZIZ;
    public final int LIZJ;
    public final Context LIZLLL;

    public C2256921DFf(int i, Context applicationContext) {
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        this.LIZJ = i;
        this.LIZLLL = applicationContext;
    }

    @Override // com.ss.ugc.live.sdk.msg.network.IWSClient
    public final C1DIP connect(String url, Map<String, String> params, final C1DFY onWSListener, String str) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(onWSListener, "onWSListener");
        try {
            return LIZ(url, params, MapsKt__MapsKt.emptyMap(), onWSListener, str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.u.l.sd.pla.ind.PlatformIndependentWSClient", "con9", "java/lang/Throwable", ProfileManager.VERSION);
            ((Handler) MainTaskScheduler.LIZ.getValue()).post(new Runnable() { // from class: X.1DFg
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1DFY c1dfy = onWSListener;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("exception: ");
                    sb.append(th.getMessage());
                    c1dfy.onWSDisconnected(StringBuilderCache.release(sb));
                }
            });
            return new C1DIP() { // from class: X.1DFi
                @Override // X.C1DIP
                public final void LIZIZ(PayloadItem payloadItem) {
                    Intrinsics.checkNotNullParameter(payloadItem, "payloadItem");
                }

                @Override // X.C1DIP
                public final void LIZJ(PayloadItem payloadItem) {
                    Intrinsics.checkNotNullParameter(payloadItem, "payloadItem");
                }

                @Override // X.C1DIP
                public final void disconnect() {
                }

                @Override // X.C1DIP
                public final boolean isWsConnected() {
                    return false;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [X.1DFo] */
    @Override // X.InterfaceC2256941DFh
    public final C2257011DFo LIZ(String url, Map params, Map headers, final C1DFY onWSListener, String str) {
        Object next;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(onWSListener, "onWSListener");
        HashMap map = new HashMap(params);
        HashMap map2 = new HashMap(headers);
        MessagePlatform.LJIIJ.getClass();
        Map<String, String> mapLJIJI = MessagePlatform.LIZLLL().LJIJI();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, String> entry : mapLJIJI.entrySet()) {
            if (entry.getKey().length() > 0 && entry.getValue().length() > 0) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it = linkedHashMap.keySet().iterator();
        do {
            next = null;
            if (!it.hasNext()) {
                break;
            }
            next = it.next();
        } while (!StringsKt__StringsJVMKt.equals((String) next, "X-Tt-Token", true));
        String str2 = "";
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
                        str2 = obj2;
                    }
                    map2.put(next2, str2);
                }
            }
        }
        params.get("compress");
        this.LIZIZ = onWSListener;
        final C1DFF c1dffLIZJ = C1DFK.LIZJ(this.LIZJ, this.LIZLLL, url, str, map, map2, new InterfaceC2257021DFp() { // from class: X.1DFa
            public boolean LIZ;

            @Override // X.InterfaceC2257021DFp
            public final void LIZ(LiveWsMessage liveWsMessage) {
                Intrinsics.checkNotNullParameter(liveWsMessage, "liveWsMessage");
                try {
                    onWSListener.LIZ(C1DFK.LIZIZ(liveWsMessage));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.u.l.sd.pla.ind.PlatformIndependentWSClient$connect$liveWsBride$1", "orec1ms", "java/lang/Exception", ProfileManager.VERSION);
                }
            }

            @Override // X.InterfaceC2257021DFp
            public void onReceiveConnectEvent(LiveWsConnectState liveWsConnectState, JSONObject jSONObject) {
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                int iOptInt;
                String strRelease;
                if (liveWsConnectState != null) {
                    int i = C11KC.LIZ[liveWsConnectState.ordinal()];
                    if (i != 1) {
                        String strOptString = "";
                        if (i != 2) {
                            if (i != 3) {
                                if (i == 4) {
                                    this.LIZ = true;
                                    C2257081DFv.LIZ("ws connect success");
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
                            sb.append(this.LIZ);
                            C2257081DFv.LIZ(StringBuilderCache.release(sb));
                            if (this.LIZ) {
                                C1DFF c1dff = this.LIZIZ.LIZ;
                                if (c1dff != null) {
                                    c1dff.LIZ();
                                }
                                C1DFY c1dfy = onWSListener;
                                if (strOptString != null && strOptString.length() != 0) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("close_due_to_");
                                    sb2.append(strOptString);
                                    strRelease = StringBuilderCache.release(sb2);
                                } else {
                                    strRelease = "close";
                                }
                                c1dfy.onWSDisconnected(strRelease);
                                this.LIZIZ.LIZIZ = null;
                            }
                            this.LIZ = false;
                            return;
                        }
                        if (jSONObject != null) {
                            iOptInt = jSONObject.optInt("error_code", 0);
                            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "connectJson.toString()");
                            String error = jSONObject.optString("error", "");
                            int iOptInt2 = jSONObject.optInt("channel_type");
                            int iOptInt3 = jSONObject.optInt("type", 1);
                            if (iOptInt2 == 1 && iOptInt3 == 1 && TextUtils.isEmpty(error)) {
                                return;
                            }
                            if (!TextUtils.isEmpty(error)) {
                                Intrinsics.checkNotNullExpressionValue(error, "error");
                                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = error;
                            }
                        } else {
                            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "unknow";
                            iOptInt = 0;
                        }
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("ws connect failed due to ");
                        sb3.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                        sb3.append(", error code: ");
                        sb3.append(iOptInt);
                        C2257081DFv.LIZ(StringBuilderCache.release(sb3));
                        C1DFF c1dff2 = this.LIZIZ.LIZ;
                        if (c1dff2 != null) {
                            c1dff2.LIZ();
                        }
                        onWSListener.onWSDisconnected(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                        this.LIZIZ.LIZIZ = null;
                        this.LIZ = false;
                        return;
                    }
                    this.LIZ = false;
                }
            }
        });
        this.LIZ = c1dffLIZJ;
        return new IWSBridge2() { // from class: X.1DFo
            @Override // X.C1DIP
            public final void LIZIZ(PayloadItem payloadItem) {
                Intrinsics.checkNotNullParameter(payloadItem, "payloadItem");
            }

            @Override // X.C1DIP
            public final boolean isWsConnected() {
                return c1dffLIZJ.isConnected();
            }

            @Override // X.C1DIP
            public final void disconnect() {
                c1dffLIZJ.LIZ();
                this.LIZ.LIZIZ = null;
            }

            @Override // X.C1DIP
            public final void LIZJ(PayloadItem payloadItem) {
                Intrinsics.checkNotNullParameter(payloadItem, "payloadItem");
                if (c1dffLIZJ.isConnected()) {
                    C2256991DFm c2256991DFm = new C2256991DFm(this.LIZ.LIZJ);
                    c2256991DFm.LIZJ = payloadItem.getLogId();
                    c2256991DFm.LJIIIIZZ = payloadItem.getSeqId();
                    c2256991DFm.LIZLLL = 1;
                    c2256991DFm.LJ = 1;
                    c2256991DFm.LJFF = payloadItem.getPayload();
                    c2256991DFm.LJI = payloadItem.getPayloadType();
                    c2256991DFm.LJII = payloadItem.getPayloadEncoding();
                    c2256991DFm.LJIIJ = 2;
                    List<C1603020rhx> headers2 = payloadItem.getHeaders();
                    if (headers2 != null) {
                        for (C1603020rhx c1603020rhx : headers2) {
                            c2256991DFm.LIZ(c1603020rhx.LIZ, c1603020rhx.LIZIZ);
                        }
                    }
                    c1dffLIZJ.LIZIZ(c2256991DFm.LIZIZ());
                }
            }

            @Override // com.ss.ugc.live.sdk.msg.network.IWSBridge2
            public final void send(PayloadItem payloadItem) {
                Intrinsics.checkNotNullParameter(payloadItem, "payloadItem");
                if (c1dffLIZJ.isConnected()) {
                    C2256991DFm c2256991DFm = new C2256991DFm(this.LIZ.LIZJ);
                    c2256991DFm.LIZJ = payloadItem.getLogId();
                    c2256991DFm.LJIIIIZZ = payloadItem.getSeqId();
                    c2256991DFm.LIZLLL = payloadItem.getService();
                    c2256991DFm.LJ = payloadItem.getMethod();
                    c2256991DFm.LJFF = payloadItem.getPayload();
                    c2256991DFm.LJI = payloadItem.getPayloadType();
                    c2256991DFm.LJII = payloadItem.getPayloadEncoding();
                    c2256991DFm.LJIIJ = 2;
                    List<C1603020rhx> headers2 = payloadItem.getHeaders();
                    if (headers2 != null) {
                        for (C1603020rhx c1603020rhx : headers2) {
                            c2256991DFm.LIZ(c1603020rhx.LIZ, c1603020rhx.LIZIZ);
                        }
                    }
                    c1dffLIZJ.LIZIZ(c2256991DFm.LIZIZ());
                }
            }
        };
    }
}
