package X;

import android.content.Context;
import android.graphics.Rect;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import androidx.appcompat.view.menu.CascadingMenuPopup;

/* renamed from: X.1CJg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public abstract class AbstractC2232491CJg implements C1CK5, C1CJN, AdapterView.OnItemClickListener {
    public Rect a;

    public abstract void LIZ(C1CJJ c1cjj);

    public abstract void LIZJ(View view);

    public abstract void LIZLLL(boolean z);

    public abstract void LJ(int i);

    public abstract void LJFF(int i);

    public abstract void LJI(PopupWindow.OnDismissListener onDismissListener);

    public abstract void LJII(boolean z);

    public abstract void LJIIIIZZ(int i);

    @Override // X.C1CJN
    public final boolean collapseItemActionView(C1CJJ c1cjj, C1CJK c1cjk) {
        return false;
    }

    @Override // X.C1CJN
    public final boolean expandItemActionView(C1CJJ c1cjj, C1CJK c1cjk) {
        return false;
    }

    @Override // X.C1CJN
    public final int getId() {
        return 0;
    }

    @Override // X.C1CJN
    public final void initForMenu(Context context, C1CJJ c1cjj) {
    }

    public static boolean LJIIIZ(C1CJJ c1cjj) {
        int size = c1cjj.size();
        for (int i = 0; i < size; i++) {
            MenuItem item = c1cjj.getItem(i);
            if (item.isVisible() && item.getIcon() != null) {
                return true;
            }
        }
        return false;
    }

    public static int LIZIZ(C1CJA c1cja, Context context, int i) {
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
        int count = c1cja.getCount();
        int i2 = 0;
        int i3 = 0;
        FrameLayout frameLayout = null;
        View view = null;
        for (int i4 = 0; i4 < count; i4++) {
            int itemViewType = c1cja.getItemViewType(i4);
            if (itemViewType != i3) {
                view = null;
                i3 = itemViewType;
            }
            if (frameLayout == null) {
                frameLayout = new FrameLayout(context);
            }
            view = c1cja.getView(i4, view, frameLayout);
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            int measuredWidth = view.getMeasuredWidth();
            if (measuredWidth >= i) {
                return i;
            }
            if (measuredWidth > i2) {
                i2 = measuredWidth;
            }
        }
        return i2;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        C1CJA c1cja;
        int i2;
        ListAdapter listAdapter = (ListAdapter) adapterView.getAdapter();
        if (listAdapter instanceof HeaderViewListAdapter) {
            c1cja = (C1CJA) ((HeaderViewListAdapter) listAdapter).getWrappedAdapter();
        } else {
            c1cja = (C1CJA) listAdapter;
        }
        C1CJJ c1cjj = c1cja.a;
        MenuItem menuItem = (MenuItem) listAdapter.getItem(i);
        if (!(this instanceof CascadingMenuPopup)) {
            i2 = 0;
        } else {
            i2 = 4;
        }
        c1cjj.performItemAction(menuItem, this, i2);
    }
}
