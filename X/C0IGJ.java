package X;

import android.text.TextUtils;

/* renamed from: X.0IGJ, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0IGJ {
    public static boolean LIZ(String str, InterfaceC467770IFw interfaceC467770IFw) {
        if (C0IG7.LIZJ && !TextUtils.isEmpty(C0IGT.LIZ.LIZIZ)) {
            return false;
        }
        C0IFT.LJFF(str, "permission not granted");
        if (interfaceC467770IFw != null) {
            interfaceC467770IFw.LIZIZ(new C467840IGd(-6, "用户未授权，暂时无法使用QQ登录及分享等功能", "用户未授权，暂时无法使用QQ登录及分享等功能"));
        }
        return true;
    }
}
