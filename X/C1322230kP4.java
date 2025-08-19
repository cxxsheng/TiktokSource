package X;

import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.fasttimemanager.dialog.DayTimeManagerDialogFragment;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.fasttimemanager.dialog.v2.HalfPopupStyle1DialogFragment;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.fasttimemanager.dialog.v2.HalfPopupStyle2DialogFragment;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.fasttimemanager.dialog.v2.HalfPopupStyle3DialogFragment;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.fasttimemanager.dialog.v2.HalfPopupStyle4DialogFragment;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.usagestatistic.AntiAddictionNoticeComponent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kP4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1322230kP4 {
    public static boolean LIZ(boolean z, C1322240kP5 c1322240kP5, int i) {
        Integer numLIZJ = c1322240kP5.LIZJ();
        if (numLIZJ == null || numLIZJ.intValue() != i) {
            return false;
        }
        if (z) {
            if (c1322240kP5.LIZIZ() == null) {
                return false;
            }
            return true;
        }
        if (c1322240kP5.LIZ() == null) {
            return false;
        }
        return true;
    }

    public static DialogFragment LIZJ(FragmentManager manager, String str, boolean z) {
        C1322240kP5 c1322240kP5LIZ;
        Intrinsics.checkNotNullParameter(manager, "manager");
        AntiAddictionNoticeComponent.a.getClass();
        C1317600kHb c1317600kHb = AntiAddictionNoticeComponent.i.LIZLLL;
        c1317600kHb.LIZ();
        C1316650kG4 c1316650kG4 = c1317600kHb.LJJIJ;
        if (c1316650kG4 != null && (c1322240kP5LIZ = c1316650kG4.LIZ()) != null) {
            DayTimeManagerDialogFragment.Companion.getClass();
            if (LIZ(z, c1322240kP5LIZ, 1)) {
                return LIZIZ(manager, z, str, HalfPopupStyle1DialogFragment.class);
            }
            if (LIZ(z, c1322240kP5LIZ, 2)) {
                return LIZIZ(manager, z, str, HalfPopupStyle2DialogFragment.class);
            }
            if (LIZ(z, c1322240kP5LIZ, 3)) {
                return LIZIZ(manager, z, str, HalfPopupStyle3DialogFragment.class);
            }
            if (LIZ(z, c1322240kP5LIZ, 4)) {
                return LIZIZ(manager, z, str, HalfPopupStyle4DialogFragment.class);
            }
            return LIZIZ(manager, z, str, DayTimeManagerDialogFragment.class);
        }
        return LIZIZ(manager, z, str, DayTimeManagerDialogFragment.class);
    }

    public static DialogFragment LIZIZ(FragmentManager fragmentManager, boolean z, String str, Class cls) throws IllegalAccessException, InstantiationException {
        DialogFragment dialogFragment;
        Bundle bundle = new Bundle();
        bundle.putBoolean("TIME_MANAGER_IS_NIGHT", z);
        bundle.putString("TIME_MANAGER_REGISTRY_ID", str);
        String canonicalName = cls.getCanonicalName();
        Fragment fragmentFindFragmentByTag = fragmentManager.findFragmentByTag(canonicalName);
        if ((fragmentFindFragmentByTag instanceof DialogFragment) && (dialogFragment = (DialogFragment) fragmentFindFragmentByTag) != null) {
            dialogFragment.setArguments(bundle);
            return dialogFragment;
        }
        Object objNewInstance = cls.newInstance();
        Intrinsics.checkNotNull(objNewInstance, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment");
        DialogFragment dialogFragment2 = (DialogFragment) objNewInstance;
        dialogFragment2.setArguments(bundle);
        FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
        fragmentTransactionBeginTransaction.add(dialogFragment2, canonicalName);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        return dialogFragment2;
    }
}
