package X;

import android.R;
import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityViewCommand;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;

/* renamed from: X.1EAl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2281161EAl extends AbstractC2281091EAe {
    public final C2281171EAm LIZ = new AccessibilityViewCommand() { // from class: X.1EAm
        @Override // androidx.core.view.accessibility.AccessibilityViewCommand
        public final boolean perform(View view, AccessibilityViewCommand.CommandArguments commandArguments) {
            C2281161EAl c2281161EAl = this.LIZ;
            int currentItem = ((ViewPager2) view).getCurrentItem() + 1;
            if (c2281161EAl.LIZLLL.isUserInputEnabled()) {
                c2281161EAl.LIZLLL.setCurrentItemInternal(currentItem, true);
            }
            return true;
        }
    };
    public final C2281181EAn LIZIZ = new AccessibilityViewCommand() { // from class: X.1EAn
        @Override // androidx.core.view.accessibility.AccessibilityViewCommand
        public final boolean perform(View view, AccessibilityViewCommand.CommandArguments commandArguments) {
            C2281161EAl c2281161EAl = this.LIZ;
            int currentItem = ((ViewPager2) view).getCurrentItem() - 1;
            if (c2281161EAl.LIZLLL.isUserInputEnabled()) {
                c2281161EAl.LIZLLL.setCurrentItemInternal(currentItem, true);
            }
            return true;
        }
    };
    public C2281151EAk LIZJ;
    public final /* synthetic */ ViewPager2 LIZLLL;

    @Override // X.AbstractC2281091EAe
    public final boolean LIZIZ(int i) {
        return i == 8192 || i == 4096;
    }

    @Override // X.AbstractC2281091EAe
    public final String LJ() {
        return "androidx.viewpager.widget.ViewPager";
    }

    @Override // X.AbstractC2281091EAe
    public final void LJIIJ() {
        LJIILLIIL();
    }

    @Override // X.AbstractC2281091EAe
    public final void LJIIL() {
        LJIILLIIL();
    }

    @Override // X.AbstractC2281091EAe
    public final void LJIILIIL() {
        LJIILLIIL();
    }

    @Override // X.AbstractC2281091EAe
    public final void LJIILJJIL() {
        LJIILLIIL();
    }

    @Override // X.AbstractC2281091EAe
    public final void LJIILL() {
        LJIILLIIL();
    }

    public final void LJIILLIIL() {
        int itemCount;
        int i;
        ViewPager2 viewPager2 = this.LIZLLL;
        int i2 = R.id.accessibilityActionPageLeft;
        ViewCompat.removeAccessibilityAction(viewPager2, R.id.accessibilityActionPageLeft);
        ViewCompat.removeAccessibilityAction(viewPager2, R.id.accessibilityActionPageRight);
        ViewCompat.removeAccessibilityAction(viewPager2, R.id.accessibilityActionPageUp);
        ViewCompat.removeAccessibilityAction(viewPager2, R.id.accessibilityActionPageDown);
        if (this.LIZLLL.getAdapter() == null || (itemCount = this.LIZLLL.getAdapter().getItemCount()) == 0 || !this.LIZLLL.isUserInputEnabled()) {
            return;
        }
        if (this.LIZLLL.getOrientation() == 0) {
            if (this.LIZLLL.isRtl()) {
                i = R.id.accessibilityActionPageLeft;
                i2 = R.id.accessibilityActionPageRight;
            } else {
                i = R.id.accessibilityActionPageRight;
            }
            if (this.LIZLLL.mCurrentItem < itemCount - 1) {
                ViewCompat.replaceAccessibilityAction(viewPager2, new AccessibilityNodeInfoCompat.AccessibilityActionCompat(i, null), null, this.LIZ);
            }
            if (this.LIZLLL.mCurrentItem > 0) {
                ViewCompat.replaceAccessibilityAction(viewPager2, new AccessibilityNodeInfoCompat.AccessibilityActionCompat(i2, null), null, this.LIZIZ);
                return;
            }
            return;
        }
        if (this.LIZLLL.mCurrentItem < itemCount - 1) {
            ViewCompat.replaceAccessibilityAction(viewPager2, new AccessibilityNodeInfoCompat.AccessibilityActionCompat(R.id.accessibilityActionPageDown, null), null, this.LIZ);
        }
        if (this.LIZLLL.mCurrentItem <= 0) {
            return;
        }
        ViewCompat.replaceAccessibilityAction(viewPager2, new AccessibilityNodeInfoCompat.AccessibilityActionCompat(R.id.accessibilityActionPageUp, null), null, this.LIZIZ);
    }

    @Override // X.AbstractC2281091EAe
    public final void LIZLLL(RecyclerView.Adapter<?> adapter) {
        if (adapter != null) {
            adapter.unregisterAdapterDataObserver(this.LIZJ);
        }
    }

    @Override // X.AbstractC2281091EAe
    public final void LIZJ(RecyclerView.Adapter<?> adapter) {
        LJIILLIIL();
        if (adapter != null) {
            adapter.registerAdapterDataObserver(this.LIZJ);
        }
    }

    @Override // X.AbstractC2281091EAe
    public void onRvInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        accessibilityEvent.setSource(this.LIZLLL);
        accessibilityEvent.setClassName("androidx.viewpager.widget.ViewPager");
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.1EAm] */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.1EAn] */
    public C2281161EAl(ViewPager2 viewPager2) {
        this.LIZLLL = viewPager2;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.1EAk] */
    @Override // X.AbstractC2281091EAe
    public final void LJFF(RecyclerView recyclerView) {
        ViewCompat.setImportantForAccessibility(recyclerView, 2);
        this.LIZJ = new AbstractC2277061Dxl() { // from class: X.1EAk
            @Override // X.AbstractC2277061Dxl, androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onChanged() {
                this.LIZ.LJIILLIIL();
            }

            {
                super(0);
            }
        };
        if (ViewCompat.getImportantForAccessibility(this.LIZLLL) == 0) {
            ViewCompat.setImportantForAccessibility(this.LIZLLL, 1);
        }
    }

    @Override // X.AbstractC2281091EAe
    public final void LJI(AccessibilityNodeInfo accessibilityNodeInfo) {
        int itemCount;
        int itemCount2;
        int itemCount3;
        if (this.LIZLLL.getAdapter() != null) {
            if (this.LIZLLL.getOrientation() == 1) {
                itemCount = this.LIZLLL.getAdapter().getItemCount();
                itemCount2 = 0;
            } else {
                itemCount2 = this.LIZLLL.getAdapter().getItemCount();
                itemCount = 0;
            }
        } else {
            itemCount = 0;
            itemCount2 = 0;
        }
        AccessibilityNodeInfoCompat.wrap(accessibilityNodeInfo).setCollectionInfo(AccessibilityNodeInfoCompat.CollectionInfoCompat.obtain(itemCount, itemCount2, false, 0));
        RecyclerView.Adapter adapter = this.LIZLLL.getAdapter();
        if (adapter != null && (itemCount3 = adapter.getItemCount()) != 0 && this.LIZLLL.isUserInputEnabled()) {
            if (this.LIZLLL.mCurrentItem > 0) {
                accessibilityNodeInfo.addAction(8192);
            }
            if (this.LIZLLL.mCurrentItem < itemCount3 - 1) {
                accessibilityNodeInfo.addAction(4096);
            }
            accessibilityNodeInfo.setScrollable(true);
        }
    }

    @Override // X.AbstractC2281091EAe
    public final boolean LJIIIZ(int i, Bundle bundle) {
        int currentItem;
        if (LIZIZ(i)) {
            if (i == 8192) {
                currentItem = this.LIZLLL.getCurrentItem() - 1;
            } else {
                currentItem = this.LIZLLL.getCurrentItem() + 1;
            }
            if (this.LIZLLL.isUserInputEnabled()) {
                this.LIZLLL.setCurrentItemInternal(currentItem, true);
            }
            return true;
        }
        throw new IllegalStateException();
    }
}
