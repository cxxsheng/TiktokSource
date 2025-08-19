package X;

import android.text.TextUtils;
import com.bytedance.ug.sdk.luckydog.api.util.SharePrefHelper;

/* renamed from: X.0gEK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1161810gEK {
    public static String LIZ = SharePrefHelper.getInstance().getPref("luckydog_intercept_path", "");

    public static boolean LIZ(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (!str.startsWith("/luckycat/activity") && !str.startsWith("/luckycat/crossover/v:version/")) {
            return false;
        }
        return true;
    }
}
