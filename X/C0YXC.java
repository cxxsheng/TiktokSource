package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;

/* renamed from: X.0YXC, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YXC {
    public static C1686390tsQ LIZ(Context context) {
        FragmentActivity fragmentActivity;
        if (!(context instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) context) == null) {
            return null;
        }
        return (C1686390tsQ) ViewModelProviders.of(fragmentActivity).get(C1686390tsQ.class);
    }

    public static C1686390tsQ LIZIZ(FragmentActivity fragmentActivity) {
        if (fragmentActivity == null) {
            return null;
        }
        return (C1686390tsQ) ViewModelProviders.of(fragmentActivity).get(C1686390tsQ.class);
    }
}
