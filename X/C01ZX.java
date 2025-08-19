package X;

import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.01ZX, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01ZX {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0029 -> B:24:0x0034). Please report as a decompilation issue!!! */
    public static String LIZ(String str, String str2, String str3) throws JSONException {
        JSONObject jSONObject;
        boolean z;
        if (str == null) {
            return "";
        }
        if (str3 == null) {
            return str;
        }
        try {
            if (str.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                jSONObject = new JSONObject(str);
            } else {
                jSONObject = new JSONObject();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.ut.jso18", "puifnot1exi1", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
            jSONObject = new JSONObject();
        }
        try {
            if (jSONObject.opt(str2) == null) {
                jSONObject.put(str2, str3);
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.liv.ut.jso18", "puifnot1exi1", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e2);
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }
}
