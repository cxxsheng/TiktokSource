package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import com.GlobalProxyLancet;
import java.util.ArrayList;

/* renamed from: X.1CJA, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CJA extends BaseAdapter {
    public final C1CJJ a;
    public int b = -1;
    public boolean c;
    public final boolean d;
    public final LayoutInflater e;
    public final int f;

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        LIZIZ();
        super.notifyDataSetChanged();
    }

    public final void LIZIZ() {
        C1CJK expandedItem = this.a.getExpandedItem();
        if (expandedItem != null) {
            ArrayList<C1CJK> nonActionItems = this.a.getNonActionItems();
            int size = nonActionItems.size();
            for (int i = 0; i < size; i++) {
                if (nonActionItems.get(i) == expandedItem) {
                    this.b = i;
                    return;
                }
            }
        }
        this.b = -1;
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        ArrayList<C1CJK> visibleItems;
        if (this.d) {
            visibleItems = this.a.getNonActionItems();
        } else {
            visibleItems = this.a.getVisibleItems();
        }
        if (this.b < 0) {
            return visibleItems.size();
        }
        return visibleItems.size() - 1;
    }

    @Override // android.widget.Adapter
    /* renamed from: LIZJ, reason: merged with bridge method [inline-methods] */
    public final C1CJK getItem(int i) {
        ArrayList<C1CJK> visibleItems;
        if (this.d) {
            visibleItems = this.a.getNonActionItems();
        } else {
            visibleItems = this.a.getVisibleItems();
        }
        int i2 = this.b;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return visibleItems.get(i);
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        int i2;
        boolean z;
        if (view == null) {
            view = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(this.e, this.f, viewGroup, false);
        }
        int i3 = getItem(i).LIZIZ;
        int i4 = i - 1;
        if (i4 >= 0) {
            i2 = getItem(i4).LIZIZ;
        } else {
            i2 = i3;
        }
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        if (this.a.isGroupDividerEnabled() && i3 != i2) {
            z = true;
        } else {
            z = false;
        }
        listMenuItemView.setGroupDividerEnabled(z);
        C1CJB c1cjb = (C1CJB) view;
        if (this.c) {
            listMenuItemView.setForceShowIcon(true);
        }
        c1cjb.initialize(getItem(i), 0);
        return view;
    }

    public C1CJA(C1CJJ c1cjj, LayoutInflater layoutInflater, boolean z, int i) {
        this.d = z;
        this.e = layoutInflater;
        this.a = c1cjj;
        this.f = i;
        LIZIZ();
    }
}
