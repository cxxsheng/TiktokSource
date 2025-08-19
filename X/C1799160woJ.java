package X;

import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.unbridge.UNBridgeContext;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0woJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class C1799160woJ implements InterfaceC1805750wyw {
    public final /* synthetic */ UNBridgeContext LIZ;

    @Override // X.InterfaceC1805750wyw
    public final void onCancel() throws JSONException {
        BdpLogger.d("ShareModule", "share video cancel");
        HashMap map = new HashMap();
        map.put("state", "cancel");
        this.LIZ.callBackResult(map);
    }

    public C1799160woJ(UNBridgeContext uNBridgeContext) {
        this.LIZ = uNBridgeContext;
    }

    @Override // X.InterfaceC1805750wyw
    public final void onSuccess(JSONObject jSONObject) throws JSONException {
        BdpLogger.d("ShareModule", "share video success");
        HashMap map = new HashMap();
        map.put("state", "success");
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            try {
                String next = itKeys.next();
                map.put(next, jSONObject.get(next));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.min1.ubasicbase.sta.sta2.mod1.ShareModule$2", "osu", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        this.LIZ.callBackResult(map);
    }

    @Override // X.InterfaceC1805750wyw
    public final void onFail(int i, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("share video failed, code: ");
        sb.append(i);
        sb.append(", msg: ");
        sb.append(str);
        BdpLogger.d("ShareModule", StringBuilderCache.release(sb));
        this.LIZ.callBackFailed(i, str);
    }
}
