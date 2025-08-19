package X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import kotlin.jvm.JvmStatic;

/* renamed from: X.03c0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C920503c0 {
    @JvmStatic
    public static C920603c1 LIZ() {
        FragmentActivity fragmentActivity;
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (!(currentActivity instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) currentActivity) == null) {
            return null;
        }
        return (C920603c1) ViewModelProviders.of(fragmentActivity).get(C920603c1.class);
    }
}
