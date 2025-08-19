package X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0d5w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1041290d5w {
    @JvmStatic
    public static C1048340dHJ LIZ() {
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity instanceof FragmentActivity) {
            return (C1048340dHJ) ViewModelProviders.of((FragmentActivity) currentActivity).get("CommentPanalParamViewModel", C1048340dHJ.class);
        }
        return null;
    }

    @JvmStatic
    public static C1048340dHJ LIZIZ(FragmentActivity fragmentActivity) {
        if (fragmentActivity == null) {
            return null;
        }
        return (C1048340dHJ) ViewModelProviders.of(fragmentActivity).get("CommentPanalParamViewModel", C1048340dHJ.class);
    }
}
