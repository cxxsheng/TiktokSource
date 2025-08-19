package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import dmt.viewpager.DmtViewPager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0N7I, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0N7I {
    public C0N73 LIZ;
    public C0N75 LIZIZ;
    public C0N74 LIZJ;
    public DmtViewPager LIZLLL;
    public long LJ = -1;
    public int LJFF;
    public final /* synthetic */ C0N7H LJI;

    public C0N7I(C0N7H c0n7h) {
        this.LJI = c0n7h;
    }

    public final void LIZ(boolean z) {
        int currentItem;
        Fragment fragment;
        boolean z2;
        DmtViewPager dmtViewPager = this.LIZLLL;
        if (dmtViewPager == null || this.LJI.a.getChildFragmentManager().isStateSaved() || this.LJFF != 0 || this.LJI.d.size() == 0 || this.LJI.getCount() == 0 || (currentItem = dmtViewPager.getCurrentItem()) >= this.LJI.getCount()) {
            return;
        }
        long itemId = this.LJI.getItemId(currentItem);
        if ((itemId != this.LJ || z) && (fragment = this.LJI.d.get(currentItem)) != null && fragment.isAdded()) {
            this.LJ = itemId;
            FragmentTransaction fragmentTransactionBeginTransaction = this.LJI.mFragmentManager.beginTransaction();
            Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
            int size = this.LJI.d.size();
            Fragment fragment2 = null;
            for (int i = 0; i < size; i++) {
                long itemId2 = this.LJI.getItemId(this.LJI.d.keyAt(i));
                Fragment fragmentValueAt = this.LJI.d.valueAt(i);
                Intrinsics.checkNotNullExpressionValue(fragmentValueAt, "valueAt(...)");
                Fragment fragment3 = fragmentValueAt;
                if (fragment3.isAdded()) {
                    if (itemId2 != this.LJ) {
                        fragmentTransactionBeginTransaction.setMaxLifecycle(fragment3, Lifecycle.State.STARTED);
                        Intrinsics.checkNotNull(fragmentTransactionBeginTransaction);
                    } else {
                        fragment2 = fragment3;
                    }
                    if (itemId2 == this.LJ) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    fragment3.setMenuVisibility(z2);
                }
            }
            if (fragment2 != null) {
                fragmentTransactionBeginTransaction.setMaxLifecycle(fragment2, Lifecycle.State.RESUMED);
            }
            if (!fragmentTransactionBeginTransaction.isEmpty()) {
                fragmentTransactionBeginTransaction.commitNow();
            }
        }
    }
}
