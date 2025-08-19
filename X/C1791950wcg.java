package X;

import com.GlobalProxyLancet;
import com.benchmark.IBTCHApplog;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0wcg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1791950wcg {
    public static InterfaceC1791960wch LIZ;

    public static synchronized void LIZ(InterfaceC1791960wch interfaceC1791960wch) {
        LIZ = interfaceC1791960wch;
    }

    public static void onEvent(String str, JSONObject jSONObject) {
        if (jSONObject != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(": ");
            sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            StringBuilderCache.release(sb);
            C1784050wPw.LIZ("ByteBench AppLogCenter");
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str);
            sb2.append(": param is null");
            StringBuilderCache.release(sb2);
            C1784050wPw.LJ("ByteBench AppLogCenter");
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.put("sdk_version", "2.0.10-1");
        } catch (JSONException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        InterfaceC1791960wch interfaceC1791960wch = LIZ;
        if (interfaceC1791960wch != null) {
            interfaceC1791960wch.onEvent(str, jSONObject);
            return;
        }
        IBTCHApplog iBTCHApplog = (IBTCHApplog) ServiceManager.get().getService(IBTCHApplog.class);
        if (iBTCHApplog == null) {
            return;
        }
        iBTCHApplog.onEvent(str, jSONObject);
    }
}
