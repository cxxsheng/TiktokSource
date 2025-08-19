package X;

import android.app.Activity;
import android.app.SharedElementCallback;

/* renamed from: X.1E8Q, reason: invalid class name */
/* loaded from: classes46.dex */
public class C1E8Q {
    public static void LIZ(Activity activity) {
        activity.finishAfterTransition();
    }

    public static void LIZIZ(Activity activity) {
        activity.postponeEnterTransition();
    }

    public static void LJ(Activity activity) {
        activity.startPostponedEnterTransition();
    }

    public static void LIZJ(Activity activity, SharedElementCallback sharedElementCallback) {
        activity.setEnterSharedElementCallback(sharedElementCallback);
    }

    public static void LIZLLL(Activity activity, SharedElementCallback sharedElementCallback) {
        activity.setExitSharedElementCallback(sharedElementCallback);
    }
}
