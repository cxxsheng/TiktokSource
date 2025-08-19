package X;

import android.app.Activity;
import android.content.Intent;

/* renamed from: X.1E8K, reason: invalid class name */
/* loaded from: classes46.dex */
public class C1E8K {
    public static Intent LIZ(Activity activity) {
        return activity.getParentActivityIntent();
    }

    public static boolean LIZIZ(Activity activity, Intent intent) {
        return activity.navigateUpTo(intent);
    }

    public static boolean LIZJ(Activity activity, Intent intent) {
        return activity.shouldUpRecreateTask(intent);
    }
}
