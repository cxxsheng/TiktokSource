package X;

import Y.ACallableS0S4000000_12;
import android.text.TextUtils;
import bolts.Task;

/* renamed from: X.0Kuw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C536950Kuw {
    public static void LIZ(String str, String str2, String str3, String str4) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            if (TextUtils.isEmpty(str3) && TextUtils.isEmpty(str4)) {
                return;
            }
            Task.callInBackground(new ACallableS0S4000000_12(str2, str3, str4, str, 1));
        }
    }
}
