package X;

import com.ss.android.ugc.aweme.account.AccountProxyService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wAD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1774300wAD {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZLLL(String[] strArr) {
        int i = 0;
        if (strArr.length == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        int length = strArr.length - 2;
        if (length >= 0) {
            while (true) {
                sb.append(strArr[i]);
                sb.append("_");
                if (i == length) {
                    break;
                }
                i++;
            }
        }
        sb.append(strArr[strArr.length - 1]);
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static String LIZ(int i, int i2) {
        String[] strArr = new String[4];
        strArr[0] = "count";
        String curSecUserId = AccountProxyService.userService().getCurSecUserId();
        if (curSecUserId == null) {
            curSecUserId = "";
        }
        strArr[1] = curSecUserId;
        strArr[2] = String.valueOf(i);
        strArr[3] = String.valueOf(i2);
        return LIZLLL(strArr);
    }

    public static String LIZIZ(int i, int i2) {
        String[] strArr = new String[4];
        strArr[0] = "effect_time";
        String curSecUserId = AccountProxyService.userService().getCurSecUserId();
        if (curSecUserId == null) {
            curSecUserId = "";
        }
        strArr[1] = curSecUserId;
        strArr[2] = String.valueOf(i);
        strArr[3] = String.valueOf(i2);
        return LIZLLL(strArr);
    }

    public static String LIZJ(int i, int i2) {
        String[] strArr = new String[4];
        strArr[0] = "first_action_time";
        String curSecUserId = AccountProxyService.userService().getCurSecUserId();
        if (curSecUserId == null) {
            curSecUserId = "";
        }
        strArr[1] = curSecUserId;
        strArr[2] = String.valueOf(i);
        strArr[3] = String.valueOf(i2);
        return LIZLLL(strArr);
    }
}
