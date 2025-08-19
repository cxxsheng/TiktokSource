package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;

/* renamed from: X.0FTC, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FTC {
    public static C0FTD LIZ(Context context) {
        if (context instanceof FragmentActivity) {
            return (C0FTD) ViewModelProviders.of((FragmentActivity) context).get(C0FTD.class);
        }
        return null;
    }
}
