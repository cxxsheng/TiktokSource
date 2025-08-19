package X;

import com.ss.android.ugc.aweme.account.saas.depend.Dialog;
import com.ss.android.ugc.aweme.account.saas.depend.LogoutParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VPF, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VPF {
    public static final void LIZ(LogoutParam logoutParam, C801630VPy c801630VPy) {
        String str;
        String str2;
        if (logoutParam.isKickLogout()) {
            if (c801630VPy != null) {
                logoutParam.setProtocolType(c801630VPy.LIZJ);
                String str3 = c801630VPy.LJIIIIZZ;
                Intrinsics.checkNotNullExpressionValue(str3, "getReason(...)");
                logoutParam.setReason(str3);
                if (logoutParam.getDialog() == null) {
                    String str4 = c801630VPy.LIZIZ;
                    int i = 1;
                    if (str4 == null || str4.length() <= 0 || !c801630VPy.LJII) {
                        str4 = "账号已退出登录";
                    }
                    if (!c801630VPy.LJII) {
                        str = c801630VPy.LIZIZ;
                        if (str == null || str.length() <= 0) {
                            str = "账号登录信息失效，请重新登录";
                        }
                    } else {
                        str = "";
                    }
                    if (c801630VPy.LJI) {
                        str2 = "重新登录";
                        i = 2;
                    } else {
                        str2 = "我知道了";
                    }
                    logoutParam.setDialog(new Dialog(str4, str, str2, i));
                }
            }
            if (logoutParam.getDialog() == null) {
                logoutParam.setDialog(new Dialog("账号已退出登录", "账号登录信息失效，请重新登录", "我知道了", 1));
            }
        }
    }
}
