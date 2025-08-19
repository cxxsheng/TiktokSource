package X;

import android.app.Application;
import android.text.TextUtils;

/* renamed from: X.0aMS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C936210aMS {
    public static Application LIZ;

    public static boolean LIZ() {
        Application application = LIZ;
        if (application == null) {
            return false;
        }
        String packageName = application.getPackageName();
        if (TextUtils.isEmpty(packageName) || !packageName.startsWith("com.bytedance.android.gamecp")) {
            return false;
        }
        return true;
    }
}
