package com.bytedance.android.live.broadcastgame.opengame.debug;

import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.liveinteract.api.utils.LiveSeiUtil;
import com.bytedance.android.livesdkapi.game_ws.ILiveWsClient;
import com.bytedance.android.livesdkapi.game_ws.ILiveWsListener;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS555S0200000_30;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class LynxDebugBridge implements ILiveWsListener {
    public final boolean LIZ;
    public ILiveWsClient LIZIZ;
    public Function3<? super String, ? super String, ? super String, Unit> LIZJ;
    public boolean LIZLLL;
    public String LJ = "";

    @Override // com.bytedance.android.livesdkapi.game_ws.ILiveWsListener
    public final void onClosed(boolean z) {
    }

    @Override // com.bytedance.android.livesdkapi.game_ws.ILiveWsListener
    public final void onFailure() {
    }

    @Override // com.bytedance.android.livesdkapi.game_ws.ILiveWsListener
    public final void onConnect() {
        this.LIZLLL = true;
        ALogger.d("OpenPlatformLog", "成功连接IDE");
    }

    public LynxDebugBridge(boolean z) {
        this.LIZ = z;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.bytedance.android.livesdkapi.game_ws.ILiveWsListener
    public final void onMessage(String msg) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONObject jSONObjectOptJSONObject3;
        Intrinsics.checkNotNullParameter(msg, "msg");
        try {
            JSONObject rawSeiJsonObject = LiveSeiUtil.INSTANCE.getRawSeiJsonObject(msg);
            String string = JSONObjectProtectorUtils.getString(rawSeiJsonObject, "event");
            if (string != null) {
                switch (string.hashCode()) {
                    case -1636810716:
                        if (string.equals("RoomJoined")) {
                            ALogger.d("OpenPlatformLog", "成功初始化调试环境");
                            break;
                        }
                        break;
                    case -1430411344:
                        if (string.equals("Initialize")) {
                            LIZ("Register", null, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("id", Long.valueOf(JSONObjectProtectorUtils.getLong(rawSeiJsonObject, "data"))), TuplesKt.to("info", new JSONObject()), TuplesKt.to("type", "runtime")));
                            break;
                        }
                        break;
                    case 123533986:
                        if (string.equals("Registered")) {
                            LIZ("JoinRoom", this.LJ, null);
                            break;
                        }
                        break;
                    case 412407969:
                        if (string.equals("Customized") && (jSONObjectOptJSONObject = rawSeiJsonObject.optJSONObject("data")) != null && Intrinsics.areEqual(JSONObjectProtectorUtils.getString(jSONObjectOptJSONObject, "type"), "OpenCard") && (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("data")) != null && (jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("url")) != null) {
                            if (this.LIZ) {
                                JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3.optJSONObject("anchor");
                                if (jSONObjectOptJSONObject4 != null) {
                                    UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS555S0200000_30(jSONObjectOptJSONObject4, this, 28));
                                    break;
                                }
                            } else {
                                JSONObject jSONObjectOptJSONObject5 = jSONObjectOptJSONObject3.optJSONObject("audience");
                                if (jSONObjectOptJSONObject5 != null) {
                                    UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS555S0200000_30(jSONObjectOptJSONObject5, this, 29));
                                    break;
                                }
                            }
                        }
                        break;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.ope.deb.lyn97", "ome", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void LIZ(String str, String str2, Map<String, ? extends Object> map) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("event", str);
        if (str2 != null) {
            jSONObject.put("data", str2);
        }
        if (map != null) {
            JSONObject jSONObject2 = new JSONObject();
            for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
                jSONObject2.put(entry.getKey(), entry.getValue());
            }
            jSONObject.put("data", jSONObject2);
        }
        ILiveWsClient iLiveWsClient = this.LIZIZ;
        if (iLiveWsClient != null) {
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            iLiveWsClient.send(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        }
    }
}
