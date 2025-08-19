package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05oh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1508805oh {
    public final C1508605of LIZ;

    public C1508805oh(FragmentActivity fragmentActivity) {
        C1508605of c1508605of;
        if (fragmentActivity != null) {
            Fragment fragmentFindFragmentByTag = fragmentActivity.getSupportFragmentManager().findFragmentByTag("AvoidOnResult");
            if (fragmentFindFragmentByTag == null || (c1508605of = (C1508605of) fragmentFindFragmentByTag) == null) {
                c1508605of = new C1508605of();
                FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
                fragmentTransactionBeginTransaction.add(c1508605of, "AvoidOnResult");
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                supportFragmentManager.executePendingTransactions();
            }
            this.LIZ = c1508605of;
        }
    }

    public final void LIZ(Function1 runnable, C2252151Cyg callback) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1508605of c1508605of = this.LIZ;
        if (c1508605of == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAvoidOnResultFragment");
            c1508605of = null;
        }
        c1508605of.getClass();
        List<InterfaceC1508705og> arrayList = c1508605of.c.get(110);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        arrayList.add(arrayList.size(), callback);
        c1508605of.c.put(110, arrayList);
        runnable.invoke(c1508605of);
    }
}
