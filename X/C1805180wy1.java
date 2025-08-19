package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.OnAdStateChangeListener;
import com.bytedance.unbridge.UNBridge;
import com.minigame.merge.miniapphost.ubasicbase.stark.starksdk.modules.GameAdvertisingModule;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0wy1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1805180wy1 implements OnAdStateChangeListener {
    public final /* synthetic */ String LIZ;
    public final /* synthetic */ GameAdvertisingModule LIZIZ;

    public C1805180wy1(GameAdvertisingModule gameAdvertisingModule, String str) {
        this.LIZIZ = gameAdvertisingModule;
        this.LIZ = str;
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.OnAdStateChangeListener
    public final void onAdStateChange(String str, String str2, JSONObject jSONObject) throws JSONException {
        int i;
        int iOptInt;
        int iOptInt2;
        int iOptInt3;
        HashMap map = new HashMap();
        map.put("event", this.LIZ);
        map.put("state", str2);
        map.put("adUnitId", str);
        if ("error".equals(str2)) {
            int iOptInt4 = jSONObject.optInt("errCode", -1);
            String strOptString = jSONObject.optString(BgAudioManagerClient.API_CALLBACK_ERRMSG, "Unknown error");
            map.put("errCode", Integer.valueOf(iOptInt4));
            map.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, strOptString);
        } else if ("loaded".equals(str2)) {
            map.put("errCode", 0);
        } else if ("close".equals(str2)) {
            int iOptInt5 = jSONObject.optInt("count", -1);
            if (iOptInt5 >= 1) {
                iOptInt = 30;
                iOptInt2 = 25;
                i = 0;
                iOptInt3 = 30;
            } else {
                i = 0;
                iOptInt = jSONObject.optInt("watchedTime", 0);
                iOptInt2 = jSONObject.optInt("effectiveTime", 25);
                iOptInt3 = jSONObject.optInt("duration");
            }
            map.put("errCode", Integer.valueOf(i));
            map.put("watchedTime", Integer.valueOf(iOptInt));
            map.put("effectiveTime", Integer.valueOf(iOptInt2));
            map.put("duration", Integer.valueOf(iOptInt3));
            map.put("count", Integer.valueOf(iOptInt5));
        } else if ("resize".equals(str2)) {
            map.put("errCode", 0);
            map.put("width", Integer.valueOf(jSONObject.optInt("width")));
            map.put("height", Integer.valueOf(jSONObject.optInt("height")));
            map.put("left", Integer.valueOf(jSONObject.optInt("left")));
            map.put("top", Integer.valueOf(jSONObject.optInt("top")));
        } else if (!"initiative_close".equals(str2)) {
            map.put("errCode", -1);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("state error :");
            sb.append(str2);
            map.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, StringBuilderCache.release(sb));
        }
        if ("onBannerAdStateChange".equals(this.LIZ)) {
            if (("resize".equals(str2) || str2.contains("close")) && this.LIZIZ.LIZ != null) {
                if (str2.contains("close")) {
                    map.put("state", "close");
                }
                InterfaceC493050JFc interfaceC493050JFc = this.LIZIZ.LJII;
                if (interfaceC493050JFc != null) {
                    interfaceC493050JFc.LIZ(map);
                    return;
                } else {
                    UNBridge.call("onAdStateChanged", map);
                    UNBridge.call("BannerAdCallBack", map);
                    return;
                }
            }
            this.LIZIZ.LIZ.callBackResult(map);
            return;
        }
        if ("onInterstitialAdStateChange".equals(this.LIZ)) {
            if (!"loaded".equals(str2) && !str2.contains("close")) {
                this.LIZIZ.LIZIZ.callBackResult(map);
                return;
            }
            if (str2.contains("close")) {
                map.put("state", "close");
            }
            InterfaceC493050JFc interfaceC493050JFc2 = this.LIZIZ.LJII;
            if (interfaceC493050JFc2 != null) {
                interfaceC493050JFc2.LIZ(map);
                return;
            } else {
                UNBridge.call("onAdStateChanged", map);
                return;
            }
        }
        InterfaceC493050JFc interfaceC493050JFc3 = this.LIZIZ.LJII;
        if (interfaceC493050JFc3 != null) {
            interfaceC493050JFc3.LIZ(map);
        } else {
            UNBridge.call("onAdStateChanged", map);
        }
    }
}
