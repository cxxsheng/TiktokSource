package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0bP8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C976310bP8 {
    @JvmStatic
    public static C984610bcW LIZ(Fragment fragment) {
        if (fragment != null && fragment.getActivity() != null) {
            return (C984610bcW) ViewModelProviders.of(fragment).get("key_groupon_feed", C984610bcW.class);
        }
        return null;
    }
}
