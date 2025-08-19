package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;

/* renamed from: X.0dro, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1070970dro {
    public static C1070960drn LIZ(Context context) {
        if (!(context instanceof FragmentActivity)) {
            return null;
        }
        return (C1070960drn) ViewModelProviders.of((FragmentActivity) context).get(C1070960drn.class);
    }
}
