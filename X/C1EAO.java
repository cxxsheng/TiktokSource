package X;

import android.app.Activity;
import android.app.ActivityOptions;
import android.util.Pair;
import android.view.View;

/* renamed from: X.1EAO, reason: invalid class name */
/* loaded from: classes46.dex */
public class C1EAO {
    public static ActivityOptions LIZJ() {
        return ActivityOptions.makeTaskLaunchBehind();
    }

    public static ActivityOptions LIZIZ(Activity activity, Pair<View, String>... pairArr) {
        return ActivityOptions.makeSceneTransitionAnimation(activity, pairArr);
    }

    public static ActivityOptions LIZ(Activity activity, View view, String str) {
        return ActivityOptions.makeSceneTransitionAnimation(activity, view, str);
    }
}
