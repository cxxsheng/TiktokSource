package X;

import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0DA8, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DA8 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String location, String str, String str2) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2;
        Intrinsics.checkNotNullParameter(location, "location");
        try {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject().put("entrance_info", str));
        } catch (JSONException e) {
            e = e;
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        }
        try {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject().put("entrance_info", str2));
        } catch (JSONException e2) {
            e = e2;
            CatcherTrace.reportThrowable(e, "c.b.a.e.inn5.ent69.sch35", "lentidife", "org/json/JSONException", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = null;
            new C0DAB(location, "product_flow", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2).post(null, null);
        }
        new C0DAB(location, "product_flow", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2).post(null, null);
    }
}
