package X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0v4G, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1732170v4G {
    @JvmStatic
    public static FragmentActivity LIZ() {
        Activity activity;
        Activity[] activityStack = ActivityStack.getActivityStack();
        if (activityStack.length <= 0) {
            activity = null;
        } else if (activityStack.length < 2) {
            activity = activityStack[0];
        } else {
            activity = activityStack[activityStack.length - 2];
        }
        if (!(activity instanceof FragmentActivity)) {
            return null;
        }
        return (FragmentActivity) activity;
    }
}
