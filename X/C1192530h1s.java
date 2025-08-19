package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0h1s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1192530h1s {
    @JvmStatic
    public static C1192520h1r LIZ(FragmentActivity fragmentActivity) {
        if (fragmentActivity == null) {
            return null;
        }
        return (C1192520h1r) ViewModelProviders.of(fragmentActivity).get(C1192520h1r.class);
    }
}
