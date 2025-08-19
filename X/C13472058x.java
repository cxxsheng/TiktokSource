package X;

import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import kotlin.jvm.JvmStatic;

/* renamed from: X.058x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C13472058x {
    @JvmStatic
    public static void LIZ(FragmentActivity fragmentActivity, DialogFragment dialogFragment) {
        String canonicalName;
        FragmentManager supportFragmentManager = null;
        if (dialogFragment != null) {
            canonicalName = dialogFragment.getClass().getCanonicalName();
        } else {
            canonicalName = null;
        }
        if (fragmentActivity != null) {
            supportFragmentManager = fragmentActivity.getSupportFragmentManager();
        }
        LIZIZ(supportFragmentManager, dialogFragment, canonicalName);
    }

    @JvmStatic
    public static void LIZIZ(FragmentManager fragmentManager, DialogFragment dialogFragment, String str) {
        if (fragmentManager != null && dialogFragment != null) {
            if (str == null) {
                str = dialogFragment.getClass().getCanonicalName();
            }
            dialogFragment.show(fragmentManager, str);
        }
    }
}
