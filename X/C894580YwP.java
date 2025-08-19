package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0YwP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C894580YwP {
    @JvmStatic
    public static C894590YwQ LIZ(FragmentActivity fragmentActivity) {
        if (fragmentActivity == null || fragmentActivity.isFinishing() || fragmentActivity.isDestroyed()) {
            return null;
        }
        return (C894590YwQ) ViewModelProviders.of(fragmentActivity).get(C894590YwQ.class);
    }
}
