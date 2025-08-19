package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;

/* renamed from: X.0YDH, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YDH {
    public static C0YDS LIZ(Context context) {
        if (context == null || !(context instanceof FragmentActivity)) {
            return null;
        }
        return (C0YDS) ViewModelProviders.of((FragmentActivity) context).get(C0YDS.class);
    }
}
