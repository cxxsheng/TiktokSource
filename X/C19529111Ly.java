package X;

import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.downloadlib.DownloadComponentManager;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.11Ly, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19529111Ly {
    public final Map<String, InterfaceC19528811Lv> LIZ = new HashMap();
    public final TransmitHandler LIZIZ;

    public C19529111Ly() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "GAppOrderManager_<init>_mMainHandler");
        this.LIZIZ = transmitHandler;
    }

    public final void LIZIZ(JSONObject jSONObject, JSONObject jSONObject2) {
        String strOptString = jSONObject.optString("reserve_url");
        if (TextUtils.isEmpty(strOptString)) {
            return;
        }
        HashMap map = new HashMap();
        map.put("unified_game_id", jSONObject.optString("order_id"));
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(MiPushMessage.KEY_EXTRA);
        if (jSONObjectOptJSONObject != null) {
            map.put("from_group_id", jSONObjectOptJSONObject.optString("from_group_id"));
        }
        DownloadComponentManager.getInstance().submitCPUTask(new RunnableC19529211Lz(strOptString, map, new C19528711Lu(this, jSONObject, jSONObject2)));
    }

    public static String LIZ(String str, Map map) {
        HashMap map2 = (HashMap) map;
        if (map2.size() != 0) {
            try {
                Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
                for (Map.Entry entry : map2.entrySet()) {
                    builderBuildUpon.appendQueryParameter((String) entry.getKey(), String.valueOf(entry.getValue()));
                }
                return builderBuildUpon.build().toString();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.gam1.ba.gap3", "apqp", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return str;
    }
}
