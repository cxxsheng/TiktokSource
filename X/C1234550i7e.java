package X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.ies.ugc.appcontext.AppMonitor;

/* renamed from: X.0i7e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1234550i7e {
    public static C19AO LIZ(FragmentActivity fragmentActivity) {
        if (fragmentActivity == null) {
            Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            if (!(currentActivity instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) currentActivity) == null) {
                return null;
            }
        }
        return (C19AO) ViewModelProviders.of(fragmentActivity).get(C19AO.class);
    }
}
