package X;

import android.content.Context;
import android.content.SharedPreferences;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0I9d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C466020I9d implements InterfaceC466540IBd {
    public final Context LIZ;
    public C466050I9g LIZIZ;

    public final String LIZIZ() {
        HashMap map = new HashMap();
        try {
            SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(this.LIZ, "applog_stats", 0);
            SharedPreferences sharedPreferences2 = KevaSpAopHook.getSharedPreferences(this.LIZ, "snssdk_openudid", 0);
            map.put("did", sharedPreferences.getString("device_id", null));
            map.put("iid", sharedPreferences.getString("install_id", null));
            map.put("client_udid", sharedPreferences2.getString("clientudid", null));
            map.put("openudid", sharedPreferences2.getString("openudid", null));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("offset_did offset installinfo is ");
            sb.append(map);
            C0I9Q.LIZ(StringBuilderCache.release(sb));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdinstall.OpInstallOptionsHelper", "offsetInstallInfo", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return map.toString();
    }

    public C466020I9d(Context context) {
        this.LIZ = context;
    }

    @Override // X.InterfaceC466540IBd
    public final void LIZ(C466030I9e c466030I9e) throws JSONException {
        if (this.LIZIZ == null) {
            return;
        }
        c466030I9e.getClass();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("did", c466030I9e.a);
            jSONObject.put("iid", c466030I9e.b);
            jSONObject.put("openudid", c466030I9e.c);
            jSONObject.put("cliend_udid", c466030I9e.d);
            jSONObject.put("ssid", c466030I9e.e);
            jSONObject.put("eDid", (Object) null);
            jSONObject.put("eIid", (Object) null);
            jSONObject.put("egdi", c466030I9e.f);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.bdinstall.InstallInfo", "tj", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        if (this.LIZIZ.LJJJI) {
            KevaSpAopHook.getSharedPreferences(this.LIZ, "ug_install_op_pref", 0).edit().putString("install_info", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString).apply();
        }
        C0HH5.LIZ(this.LIZ).LIZJ(this.LIZIZ.LIZ(), "install_info", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
    }
}
