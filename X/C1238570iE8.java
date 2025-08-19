package X;

import android.content.Intent;
import android.text.TextUtils;

/* renamed from: X.0iE8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1238570iE8 {
    public static boolean LIZ(Intent intent) {
        if (intent != null && TextUtils.equals(intent.getAction(), "android.intent.action.MAIN") && intent.hasCategory("android.intent.category.LAUNCHER")) {
            return true;
        }
        return false;
    }
}
