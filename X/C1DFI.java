package X;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.wschannel.ChannelInfo;
import com.bytedance.common.wschannel.WsChannelSdk2;
import com.bytedance.common.wschannel.app.OnMessageReceiveListener;
import com.bytedance.common.wschannel.event.ConnectEvent;
import com.bytedance.common.wschannel.event.ConnectionState;
import com.bytedance.common.wschannel.model.WsChannelMsg;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogAppConfig;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import com.bytedance.ug.sdk.luckydog.api.model.AppExtraConfig;
import com.bytedance.ug.sdk.luckydog.api.model.AppInfo;
import com.bytedance.ug.sdk.luckydog.link.ws.LiveWsConnectState;
import com.bytedance.ug.sdk.luckydog.link.ws.LiveWsMessage;
import com.ss.ugc.live.sdk.message.data.PayloadItem;
import com.ss.ugc.live.sdk.message.data.PayloadItemType;
import com.ss.ugc.live.sdk.msg.network.IWSClient;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* renamed from: X.1DFI, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DFI implements IWSClient {
    public C1DFC LIZ;
    public final Context LIZIZ;
    public final Map<String, String> LIZJ;
    public final int LIZLLL;

    public static PayloadItem LIZIZ(LiveWsMessage liveWsMessage) {
        ArrayList arrayList = new ArrayList();
        List<LiveWsMessage.MsgHeader> list = liveWsMessage.e;
        if (list != null) {
            for (LiveWsMessage.MsgHeader msgHeader : list) {
                Intrinsics.checkExpressionValueIsNotNull(msgHeader, "msgHeader");
                arrayList.add(new C1603020rhx(msgHeader.a, msgHeader.b));
            }
        }
        String str = liveWsMessage.g;
        String str2 = liveWsMessage.f;
        if (liveWsMessage.h == null) {
            liveWsMessage.h = new byte[1];
        }
        return new PayloadItem(str, str2, liveWsMessage.h, arrayList, liveWsMessage.b, liveWsMessage.a);
    }

    public C1DFI(Context context, int i, Map map) {
        this.LIZIZ = context;
        this.LIZJ = map;
        this.LIZLLL = i;
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [X.1DFW] */
    @Override // com.ss.ugc.live.sdk.msg.network.IWSClient
    public final C1DIP connect(String str, Map<String, String> map, final C1DFY c1dfy, String str2) {
        int iLongValue;
        Object next;
        String wSChannelKey;
        int wSChannelFPID;
        String installId;
        AppInfo appInfo;
        Long versionCode;
        HashMap map2 = new HashMap(map);
        Map<String, String> map3 = this.LIZJ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<Map.Entry<String, String>> it = map3.entrySet().iterator();
        while (true) {
            iLongValue = 0;
            if (!it.hasNext()) {
                break;
            }
            Map.Entry<String, String> next2 = it.next();
            if (next2.getKey().length() > 0 && next2.getValue().length() > 0) {
                linkedHashMap.put(next2.getKey(), next2.getValue());
            }
        }
        Iterator it2 = linkedHashMap.keySet().iterator();
        do {
            next = null;
            if (!it2.hasNext()) {
                break;
            }
            next = it2.next();
        } while (!StringsKt__StringsJVMKt.equals((String) next, "X-Tt-Token", true));
        String str3 = "";
        if (next != null) {
            Object obj = linkedHashMap.get(next);
            if (obj == null) {
                obj = "";
            }
            map2.put("im-x-tt-token", obj);
        }
        Iterator it3 = linkedHashMap.keySet().iterator();
        while (true) {
            if (!it3.hasNext()) {
                break;
            }
            Object next3 = it3.next();
            if (StringsKt__StringsJVMKt.equals((String) next3, "sdk-version", true)) {
                if (next3 != null) {
                    Object obj2 = linkedHashMap.get(next3);
                    if (obj2 == null) {
                        obj2 = "";
                    }
                    map2.put("im-sdk-version", obj2);
                }
            }
        }
        Context context = this.LIZIZ;
        final ?? r2 = new C1DFX() { // from class: X.1DFW
            public boolean LIZ;

            @Override // X.C1DFX
            public final void LIZ(LiveWsMessage liveWsMessage) {
                try {
                    this.LIZIZ.getClass();
                    PayloadItem payloadItemLIZIZ = C1DFI.LIZIZ(liveWsMessage);
                    if (Intrinsics.areEqual(payloadItemLIZIZ.getPayloadType(), PayloadItemType.PAYLOAD_TYPE_UPLINK.getType())) {
                        LuckyDogLogger.i("long_link_MessageWSClient", "ws uplink packet received");
                        c1dfy.LJ(payloadItemLIZIZ);
                    } else {
                        c1dfy.LIZ(payloadItemLIZIZ);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.lin.con1.dep.MessageWSClient$connect$liveWsBride$1", "orec1ms", "java/lang/Exception", ProfileManager.VERSION);
                }
            }

            @Override // X.C1DFX
            public void onReceiveConnectEvent(LiveWsConnectState liveWsConnectState, JSONObject jSONObject) {
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                int i;
                boolean z;
                if (liveWsConnectState != null) {
                    int i2 = C11KB.LIZ[liveWsConnectState.ordinal()];
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 != 3) {
                                if (i2 == 4) {
                                    this.LIZ = true;
                                    LuckyDogLogger.i("long_link_MessageWSClient", "ws connect success");
                                    c1dfy.onWSConnected();
                                    return;
                                }
                                return;
                            }
                            LuckyDogLogger.i("long_link_MessageWSClient", "ws connect closed");
                            if (this.LIZ) {
                                C1DFC c1dfc = this.LIZIZ.LIZ;
                                if (c1dfc != null) {
                                    c1dfc.LIZ();
                                }
                                c1dfy.onWSDisconnected("close");
                            }
                            this.LIZ = false;
                            return;
                        }
                        if (jSONObject != null) {
                            jSONObject.optInt("error_code", 10086);
                            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                            Intrinsics.checkExpressionValueIsNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "connectJson.toString()");
                            String error = jSONObject.optString("error", "");
                            int iOptInt = jSONObject.optInt("channel_type");
                            int iOptInt2 = jSONObject.optInt("type", 1);
                            if (iOptInt == 1 && iOptInt2 == 1 && TextUtils.isEmpty(error)) {
                                return;
                            }
                            if (!TextUtils.isEmpty(error)) {
                                Intrinsics.checkExpressionValueIsNotNull(error, "error");
                                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = error;
                            }
                        } else {
                            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "unknow";
                        }
                        int length = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.length() - 1;
                        int i3 = 0;
                        boolean z2 = false;
                        while (i3 <= length) {
                            if (!z2) {
                                i = i3;
                            } else {
                                i = length;
                            }
                            if (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.charAt(i) <= ' ') {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (!z2) {
                                if (!z) {
                                    z2 = true;
                                } else {
                                    i3++;
                                }
                            } else if (!z) {
                                break;
                            } else {
                                length--;
                            }
                        }
                        if (TextUtils.equals(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.subSequence(i3, length + 1).toString(), "internet is down, skip...")) {
                            LuckyDogLogger.i("long_link_MessageWSClient", "ttnet no internet check");
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("ws connect failed: ");
                        sb.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                        LuckyDogLogger.i("long_link_MessageWSClient", StringBuilderCache.release(sb));
                        C1DFC c1dfc2 = this.LIZIZ.LIZ;
                        if (c1dfc2 != null) {
                            c1dfc2.LIZ();
                        }
                        c1dfy.onWSDisconnected(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                        this.LIZ = false;
                        return;
                    }
                    this.LIZ = false;
                }
            }
        };
        int i = this.LIZLLL;
        HashMap map4 = new HashMap();
        try {
            for (String str4 : map2.keySet()) {
                String strEncode = Uri.encode(str4);
                Intrinsics.checkExpressionValueIsNotNull(strEncode, "Uri.encode(key)");
                String strEncode2 = Uri.encode((String) map2.get(str4));
                Intrinsics.checkExpressionValueIsNotNull(strEncode2, "Uri.encode(params[key])");
                map4.put(strEncode, strEncode2);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.lin.ut.WSChannelHelper", "registerChannel", "java/lang/Throwable", ProfileManager.VERSION);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        ChannelInfo.Builder builderCreate = ChannelInfo.Builder.create(i);
        LuckyDogApiConfigManager luckyDogApiConfigManager = LuckyDogApiConfigManager.INSTANCE;
        luckyDogApiConfigManager.getClass();
        AppExtraConfig appExtraConfig = LuckyDogApiConfigManager.LJI;
        if (appExtraConfig == null || (wSChannelKey = appExtraConfig.getWSChannelKey()) == null) {
            wSChannelKey = "";
        }
        builderCreate.setAppKey(wSChannelKey);
        AppExtraConfig appExtraConfig2 = LuckyDogApiConfigManager.LJI;
        if (appExtraConfig2 != null) {
            wSChannelFPID = appExtraConfig2.getWSChannelFPID();
        } else {
            wSChannelFPID = 0;
        }
        builderCreate.setFPID(wSChannelFPID);
        builderCreate.setAid(LuckyDogApiConfigManager.LJIJJ);
        AppExtraConfig appExtraConfig3 = LuckyDogApiConfigManager.LJI;
        if (appExtraConfig3 != null && (appInfo = appExtraConfig3.getAppInfo()) != null && (versionCode = appInfo.getVersionCode()) != null) {
            iLongValue = (int) versionCode.longValue();
        }
        builderCreate.setAppVersion(iLongValue);
        builderCreate.setDeviceId(luckyDogApiConfigManager.getDeviceId());
        ILuckyDogAppConfig iLuckyDogAppConfig = LuckyDogApiConfigManager.LJFF;
        if (iLuckyDogAppConfig != null && (installId = iLuckyDogAppConfig.getInstallId()) != null) {
            str3 = installId;
        }
        builderCreate.setInstallId(str3);
        builderCreate.urls(arrayList);
        builderCreate.extras(map4);
        final C1DFC c1dfc = new C1DFC(WsChannelSdk2.registerChannel(context, builderCreate.builder(), new OnMessageReceiveListener() { // from class: X.1DFU
            @Override // com.bytedance.common.wschannel.app.OnMessageReceiveListener
            public final void onReceiveMsg(WsChannelMsg wsChannelMsg) {
                LuckyDogLogger.i("long_link_WSChannelHelper", "onReceiveMsg() called;");
                if (wsChannelMsg == null) {
                    LuckyDogLogger.i("long_link_WSChannelHelper", "onReceiveMsg() msg is null; return");
                    return;
                }
                C1DFT c1dft = new C1DFT(wsChannelMsg.getChannelId());
                c1dft.LIZJ = wsChannelMsg.getLogId();
                c1dft.LJ = wsChannelMsg.getMethod();
                c1dft.LJIIIIZZ = wsChannelMsg.getSeqId();
                c1dft.LIZLLL = wsChannelMsg.getService();
                c1dft.LJI = wsChannelMsg.getPayloadType();
                c1dft.LJII = wsChannelMsg.getPayloadEncoding();
                c1dft.LJFF = wsChannelMsg.getPayload();
                c1dft.LJIIIZ = wsChannelMsg.getReplayToComponentName();
                if (wsChannelMsg.getMsgHeaders() != null) {
                    for (WsChannelMsg.MsgHeader msgHeader : wsChannelMsg.getMsgHeaders()) {
                        Intrinsics.checkExpressionValueIsNotNull(msgHeader, "msgHeader");
                        ((HashMap) c1dft.LIZIZ).put(msgHeader.getKey(), msgHeader.getValue());
                    }
                }
                r2.LIZ(c1dft.LIZ());
            }

            @Override // com.bytedance.common.wschannel.app.OnMessageReceiveListener
            public void onReceiveConnectEvent(ConnectEvent connectEvent, JSONObject jSONObject) {
                LiveWsConnectState liveWsConnectState;
                LuckyDogLogger.i("long_link_WSChannelHelper", "onReceiveConnectEvent() called;");
                if (connectEvent == null) {
                    LuckyDogLogger.i("long_link_WSChannelHelper", "onReceiveConnectEvent() event is null; return");
                    return;
                }
                ConnectionState connectionState = connectEvent.connectionState;
                if (connectionState != null) {
                    int i2 = C11K6.LIZ[connectionState.ordinal()];
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 != 3) {
                                if (i2 != 4) {
                                    if (i2 == 5) {
                                        liveWsConnectState = LiveWsConnectState.CONNECTED;
                                    }
                                } else {
                                    liveWsConnectState = LiveWsConnectState.CONNECT_CLOSED;
                                }
                            } else {
                                liveWsConnectState = LiveWsConnectState.CONNECT_FAILED;
                            }
                        } else {
                            liveWsConnectState = LiveWsConnectState.CONNECTING;
                        }
                    } else {
                        liveWsConnectState = LiveWsConnectState.CONNECTION_UNKNOWN;
                    }
                    r2.onReceiveConnectEvent(liveWsConnectState, jSONObject);
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
        }));
        this.LIZ = c1dfc;
        return new C1DIP() { // from class: X.1DFV
            @Override // X.C1DIP
            public final void disconnect() {
                C1DFZ c1dfz = c1dfc;
                if (c1dfz != null) {
                    c1dfz.LIZ();
                }
            }

            @Override // X.C1DIP
            public final boolean isWsConnected() {
                Boolean boolValueOf;
                C1DFZ c1dfz = c1dfc;
                if (c1dfz != null) {
                    boolValueOf = Boolean.valueOf(c1dfz.isConnected());
                } else {
                    boolValueOf = null;
                }
                return boolValueOf.booleanValue();
            }

            @Override // X.C1DIP
            public final void LIZIZ(PayloadItem payloadItem) {
                C1DFZ c1dfz = c1dfc;
                if (c1dfz != null && c1dfz.isConnected() && Intrinsics.areEqual(payloadItem.getPayloadType(), PayloadItemType.PAYLOAD_TYPE_UPLINK.getType())) {
                    C1DFT c1dft = new C1DFT(this.LIZ.LIZLLL);
                    c1dft.LIZJ = payloadItem.getLogId();
                    c1dft.LJIIIIZZ = payloadItem.getSeqId();
                    c1dft.LIZLLL = 20146;
                    c1dft.LJ = 1;
                    c1dft.LJFF = payloadItem.getPayload();
                    c1dft.LJI = payloadItem.getPayloadType();
                    c1dft.LJII = payloadItem.getPayloadEncoding();
                    c1dft.LJIIJ = 2;
                    c1dfc.LIZIZ(c1dft.LIZ());
                }
            }

            @Override // X.C1DIP
            public final void LIZJ(PayloadItem payloadItem) {
                C1DFZ c1dfz = c1dfc;
                if (c1dfz != null && c1dfz.isConnected()) {
                    C1DFT c1dft = new C1DFT(this.LIZ.LIZLLL);
                    c1dft.LIZJ = payloadItem.getLogId();
                    c1dft.LJIIIIZZ = payloadItem.getSeqId();
                    c1dft.LIZLLL = 1;
                    c1dft.LJ = 1;
                    c1dft.LJFF = payloadItem.getPayload();
                    c1dft.LJI = payloadItem.getPayloadType();
                    c1dft.LJII = payloadItem.getPayloadEncoding();
                    c1dft.LJIIJ = 2;
                    c1dfc.LIZIZ(c1dft.LIZ());
                }
            }
        };
    }
}
