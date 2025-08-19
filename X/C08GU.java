package X;

import android.app.Activity;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.08GU, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08GU {
    public static final void LIZ(final Activity activity, final DialogFragment dialogFragment, final FragmentManager fm, final boolean z) {
        Intrinsics.checkNotNullParameter(dialogFragment, "<this>");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(fm, "fm");
        if (dialogFragment.isAdded()) {
            return;
        }
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "OldSchemaCheckServiceKt_localShow");
        transmitHandler.post(new Runnable() { // from class: X.08dM
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                FragmentTransaction fragmentTransactionBeginTransaction;
                FragmentActivity fragmentActivity;
                FragmentManager supportFragmentManager;
                if (activity.isFinishing() && !z) {
                    Activity validTopActivity = ActivityStack.getValidTopActivity();
                    if ((validTopActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) validTopActivity) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
                        DialogFragment dialogFragment2 = dialogFragment;
                        Activity validTopActivity2 = ActivityStack.getValidTopActivity();
                        Intrinsics.checkNotNullExpressionValue(validTopActivity2, "getValidTopActivity(...)");
                        C08GU.LIZ(validTopActivity2, dialogFragment2, supportFragmentManager, true);
                        return;
                    }
                    return;
                }
                Fragment fragmentFindFragmentByTag = fm.findFragmentByTag(Reflection.getOrCreateKotlinClass(dialogFragment.getClass()).getSimpleName());
                if (fragmentFindFragmentByTag != null) {
                    DialogFragment dialogFragment3 = dialogFragment;
                    FragmentManager fragmentManager = fm;
                    if (Intrinsics.areEqual(fragmentFindFragmentByTag, dialogFragment3)) {
                        return;
                    }
                    fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
                    fragmentTransactionBeginTransaction.remove(fragmentFindFragmentByTag);
                } else {
                    fragmentTransactionBeginTransaction = fm.beginTransaction();
                    Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
                }
                DialogFragment dialogFragment4 = dialogFragment;
                fragmentTransactionBeginTransaction.add(dialogFragment4, dialogFragment4.getClass().getSimpleName());
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            }
        });
    }
}
