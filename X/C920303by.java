package X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03by, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C920303by {
    @JvmStatic
    public static C993903nq LIZ() {
        FragmentActivity fragmentActivity;
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (!(currentActivity instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) currentActivity) == null) {
            return null;
        }
        return (C993903nq) ViewModelProviders.of(fragmentActivity).get(C993903nq.class);
    }

    @JvmStatic
    public static C993903nq LIZIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return (C993903nq) ViewModelProviders.of(activity).get(C993903nq.class);
    }
}
