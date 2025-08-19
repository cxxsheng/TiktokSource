package X;

import com.bytedance.bdp.appbase.context.BdpAppContext;

/* renamed from: X.0IpP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C482560IpP {
    public static void LIZ(BdpAppContext bdpAppContext, String str, String str2) {
        C473260IaP c473260IaP = new C473260IaP("mp_auth_alert_result", bdpAppContext, null, null);
        c473260IaP.LIZ.kv("auth_type", str);
        c473260IaP.LIZ.kv("fail_type", str2);
        c473260IaP.LIZ.kv("result", "fail");
        c473260IaP.LIZ();
    }
}
