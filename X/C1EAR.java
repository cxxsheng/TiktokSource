package X;

import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.view.View;

/* renamed from: X.1EAR, reason: invalid class name */
/* loaded from: classes46.dex */
public class C1EAR {
    public static ActivityOptions LIZ() {
        return ActivityOptions.makeBasic();
    }

    public static void LIZJ(ActivityOptions activityOptions, PendingIntent pendingIntent) {
        activityOptions.requestUsageTimeReport(pendingIntent);
    }

    public static ActivityOptions LIZIZ(View view, int i, int i2, int i3, int i4) {
        return ActivityOptions.makeClipRevealAnimation(view, i, i2, i3, i4);
    }
}
