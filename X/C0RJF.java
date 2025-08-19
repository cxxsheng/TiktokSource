package X;

import com.xiaomi.mipush.sdk.Constants;

/* renamed from: X.0RJF, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RJF {
    public static String LIZ(String[] strArr) {
        StringBuilder sb = new StringBuilder();
        if (strArr != null) {
            for (int i = 0; i < strArr.length; i++) {
                sb.append(strArr[i]);
                if (i != strArr.length - 1) {
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
            }
            return sb.toString();
        }
        return sb.toString();
    }
}
