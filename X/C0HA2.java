package X;

import android.content.ContextWrapper;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.ResolveInfo;

/* renamed from: X.0HA2, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HA2 {
    public static boolean LIZ(ContextWrapper contextWrapper, Intent intent, boolean z) {
        ResolveInfo resolveInfoResolveActivity;
        ActivityInfo activityInfo;
        ApplicationInfo applicationInfo;
        if (contextWrapper == null || intent == null) {
            return false;
        }
        if (z) {
            resolveInfoResolveActivity = contextWrapper.getPackageManager().resolveService(intent, 0);
        } else {
            resolveInfoResolveActivity = contextWrapper.getPackageManager().resolveActivity(intent, 0);
        }
        if (resolveInfoResolveActivity == null || (activityInfo = resolveInfoResolveActivity.activityInfo) == null || (applicationInfo = activityInfo.applicationInfo) == null || applicationInfo.uid != contextWrapper.getApplicationInfo().uid) {
            return false;
        }
        return true;
    }
}
