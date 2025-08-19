package X;

import com.bytedance.gamecp.cloudgame_impl.api.LoginType;

/* renamed from: X.12BQ, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12BQ {
    public static LoginType LIZ(Integer num) {
        for (LoginType loginType : LoginType.values()) {
            int type = loginType.getType();
            if (num != null && type == num.intValue()) {
                return loginType;
            }
        }
        return LoginType.UNKNOWN;
    }
}
