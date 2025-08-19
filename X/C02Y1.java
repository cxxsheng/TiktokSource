package X;

import com.xiaomi.mipush.sdk.Constants;

/* renamed from: X.02Y1, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02Y1 {
    public static String LIZ(String str) {
        if (str.isEmpty()) {
            return "";
        }
        String[] strArrSplit = str.split(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        StringBuilder sb = new StringBuilder(strArrSplit.length);
        for (String str2 : strArrSplit) {
            sb.append((char) (((Integer.parseInt(str2, 16) - 3) ^ 90) & 255));
        }
        return sb.toString();
    }
}
