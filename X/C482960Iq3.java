package X;

import com.bytedance.bdp.appbase.context.BdpAppContext;

/* renamed from: X.0Iq3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C482960Iq3 {
    public static void LIZ(BdpAppContext bdpAppContext, boolean z) {
        String str;
        C473260IaP c473260IaP = new C473260IaP("mp_get_local_phone_num_result", bdpAppContext, null, null);
        if (z) {
            str = "success";
        } else {
            str = "fail";
        }
        c473260IaP.LIZ.kv("result", str);
        if (!z) {
            c473260IaP.LIZ.kv("err_msg", "can't complete this operation");
            c473260IaP.LIZIZ(4, "err_code");
        }
        c473260IaP.LIZ();
    }

    public static void LIZIZ(BdpAppContext bdpAppContext, boolean z) {
        String str;
        C473260IaP c473260IaP = new C473260IaP("mp_get_local_phone_num_token_result", bdpAppContext, null, null);
        if (z) {
            str = "success";
        } else {
            str = "fail";
        }
        c473260IaP.LIZ.kv("result", str);
        if (!z) {
            c473260IaP.LIZ.kv("err_msg", "can't complete this operation");
            c473260IaP.LIZIZ(4, "err_code");
        }
        c473260IaP.LIZ();
    }
}
