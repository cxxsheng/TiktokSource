package X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import kotlin.jvm.JvmStatic;

/* renamed from: X.07t9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2046007t9 {
    @JvmStatic
    public static C2184731AVo LIZ() {
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity instanceof FragmentActivity) {
            return (C2184731AVo) ViewModelProviders.of((FragmentActivity) currentActivity).get("GoldInteractionDialogViewModel", C2184731AVo.class);
        }
        return null;
    }
}
