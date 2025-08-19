package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0ZHU, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0ZHU {
    @JvmStatic
    public static C0ZHZ LIZ(FragmentActivity fragmentActivity) {
        if (fragmentActivity == null) {
            return null;
        }
        return (C0ZHZ) ViewModelProviders.of(fragmentActivity).get(C0ZHZ.class);
    }
}
