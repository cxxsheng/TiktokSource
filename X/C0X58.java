package X;

import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0X58, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0X58 {
    public static final void LIZ(FragmentManager fm, DialogFragment dialogFragment) {
        Intrinsics.checkNotNullParameter(dialogFragment, "<this>");
        Intrinsics.checkNotNullParameter(fm, "fm");
        try {
            FragmentTransaction fragmentTransactionBeginTransaction = fm.beginTransaction();
            fragmentTransactionBeginTransaction.remove(dialogFragment);
            fragmentTransactionBeginTransaction.commit();
            dialogFragment.show(fm, "CloudGameDialogFragment");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.g.cl.ut.dia19", "s", "java/lang/Exception", ProfileManager.VERSION);
            C197347123a.LIZJ("DialogFragment.show() error, " + e);
        }
    }
}
