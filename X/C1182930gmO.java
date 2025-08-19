package X;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;

/* renamed from: X.0gmO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1182930gmO {
    public static C1182940gmP LIZ(View view) {
        FragmentActivity fragmentActivity;
        Context context = view.getContext();
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            return (C1182940gmP) ViewModelProviders.of(fragmentActivity).get(C1182940gmP.class);
        }
        return new C1182940gmP();
    }

    public static C1182940gmP LIZIZ(Fragment fragment) {
        if (fragment != null) {
            return (C1182940gmP) ViewModelProviders.of(fragment).get(C1182940gmP.class);
        }
        return new C1182940gmP();
    }
}
