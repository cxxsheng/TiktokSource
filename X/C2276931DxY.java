package X;

import android.view.ViewParent;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1DxY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2276931DxY {
    public C2276961Dxb LIZ;
    public C2276971Dxc LIZIZ;
    public C2276941DxZ LIZJ;
    public ViewPager2 LIZLLL;
    public long LJ = -1;
    public final /* synthetic */ FragmentStateAdapter LJFF;

    public C2276931DxY(FragmentStateAdapter fragmentStateAdapter) {
        this.LJFF = fragmentStateAdapter;
    }

    public static ViewPager2 LIZ(RecyclerView recyclerView) {
        ViewParent parent = recyclerView.getParent();
        if (parent instanceof ViewPager2) {
            return (ViewPager2) parent;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Expected ViewPager2 instance. Got: ");
        sb.append(parent);
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    public final void LIZIZ(boolean z) {
        int currentItem;
        Fragment fragment;
        boolean z2;
        if (this.LJFF.shouldDelayFragmentTransactions() || this.LIZLLL.getScrollState() != 0 || this.LJFF.mFragments.isEmpty() || this.LJFF.getItemCount() == 0 || (currentItem = this.LIZLLL.getCurrentItem()) >= this.LJFF.getItemCount()) {
            return;
        }
        long itemId = this.LJFF.getItemId(currentItem);
        if ((itemId != this.LJ || z) && (fragment = this.LJFF.mFragments.get(itemId)) != null && fragment.isAdded()) {
            this.LJ = itemId;
            FragmentTransaction fragmentTransactionBeginTransaction = this.LJFF.mFragmentManager.beginTransaction();
            Fragment fragment2 = null;
            for (int i = 0; i < this.LJFF.mFragments.size(); i++) {
                long jKeyAt = this.LJFF.mFragments.keyAt(i);
                Fragment fragmentValueAt = this.LJFF.mFragments.valueAt(i);
                if (fragmentValueAt.isAdded()) {
                    if (jKeyAt != this.LJ) {
                        fragmentTransactionBeginTransaction.setMaxLifecycle(fragmentValueAt, Lifecycle.State.STARTED);
                    } else {
                        fragment2 = fragmentValueAt;
                    }
                    if (jKeyAt == this.LJ) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    fragmentValueAt.setMenuVisibility(z2);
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
