package X;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.security.Sword.Sword;
import org.json.JSONObject;

/* renamed from: X.0IAK, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0IAK {
    public static void LIZ(Context context, JSONObject jSONObject, boolean z) throws Throwable {
        byte[] bytes = new byte[0];
        try {
            bytes = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject).getBytes("UTF-8");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dev4.dtrait.n.DTraitNetworkService", "doBindDTraitRequest", "java/lang/Exception", ProfileManager.VERSION);
        }
        try {
            C0IAR.LIZ(context, Uri.parse("https://log.snssdk.com/service/2/dtrait/").buildUpon().appendQueryParameter("req_id", C0IB9.LIZ()).build().toString(), bytes, z);
            TextUtils.equals(C466210I9w.LIZ, "local_test");
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.dev4.dtrait.n.DTraitNetworkService", "doBindDTraitRequest", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static JSONObject LIZIZ(Context context, JSONObject jSONObject, boolean z) {
        byte[] bytes = new byte[0];
        try {
            byte[] bytes2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject).getBytes("UTF-8");
            bytes = Sword.clientPackedBase64(bytes2, bytes2.length).getBytes("UTF-8");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dev4.dtrait.n.DTraitNetworkService", "doStatsCollectRequest", "java/lang/Exception", ProfileManager.VERSION);
        }
        JSONObject jSONObjectLIZ = null;
        try {
            jSONObjectLIZ = C0IAR.LIZ(context, Uri.parse("https://log.snssdk.com/service/3/device_sdk/stats_collect/").buildUpon().appendQueryParameter("req_id", C0IB9.LIZ()).build().toString(), bytes, z);
            TextUtils.equals(C466210I9w.LIZ, "local_test");
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.dev4.dtrait.n.DTraitNetworkService", "doStatsCollectRequest", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (jSONObjectLIZ == null) {
            return new JSONObject();
        }
        return jSONObjectLIZ;
    }
}
