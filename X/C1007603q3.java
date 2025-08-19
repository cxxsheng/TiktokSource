package X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import kotlin.jvm.JvmStatic;

/* renamed from: X.03q3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1007603q3 {
    @JvmStatic
    public static C1007703q4 LIZ() {
        FragmentActivity fragmentActivity;
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (!(currentActivity instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) currentActivity) == null) {
            return null;
        }
        return (C1007703q4) ViewModelProviders.of(fragmentActivity).get(C1007703q4.class);
    }
}
