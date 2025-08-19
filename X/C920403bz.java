package X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import kotlin.jvm.JvmStatic;

/* renamed from: X.03bz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C920403bz {
    @JvmStatic
    public static C811390VlW LIZ() {
        FragmentActivity fragmentActivity;
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (!(currentActivity instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) currentActivity) == null) {
            return null;
        }
        return (C811390VlW) ViewModelProviders.of(fragmentActivity).get(C811390VlW.class);
    }
}
