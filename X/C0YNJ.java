package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0YNJ, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YNJ {
    @JvmStatic
    public static C0YNK LIZ(Context context) {
        FragmentActivity fragmentActivity;
        if (context == null || !(context instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) context) == null) {
            return null;
        }
        return (C0YNK) ViewModelProviders.of(fragmentActivity).get(C0YNK.class);
    }
}
