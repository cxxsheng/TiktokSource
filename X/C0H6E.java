package X;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import java.util.List;

/* renamed from: X.0H6E, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H6E {
    public static boolean LIZ(Context context, Intent intent) {
        PackageManager packageManager;
        List<ResolveInfo> listQueryBroadcastReceivers;
        if (context == null || (packageManager = context.getPackageManager()) == null || (listQueryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent, 0)) == null || listQueryBroadcastReceivers.size() <= 0) {
            return false;
        }
        return true;
    }
}
