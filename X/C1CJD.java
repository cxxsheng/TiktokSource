package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;

/* renamed from: X.1CJD, reason: invalid class name */
/* loaded from: classes43.dex */
public class C1CJD extends BaseAdapter {
    public int a = -1;
    public final /* synthetic */ C1CJF b;

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        LIZIZ();
        super.notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        int size = this.b.c.getNonActionItems().size();
        this.b.getClass();
        if (this.a < 0) {
            return size;
        }
        return size - 1;
    }

    public final void LIZIZ() {
        C1CJK expandedItem = this.b.c.getExpandedItem();
        if (expandedItem != null) {
            ArrayList<C1CJK> nonActionItems = this.b.c.getNonActionItems();
            int size = nonActionItems.size();
            for (int i = 0; i < size; i++) {
                if (nonActionItems.get(i) == expandedItem) {
                    this.a = i;
                    return;
                }
            }
        }
        this.a = -1;
    }

    public C1CJD(C1CJF c1cjf) {
        this.b = c1cjf;
        LIZIZ();
    }

    @Override // android.widget.Adapter
    /* renamed from: LIZJ, reason: merged with bridge method [inline-methods] */
    public final C1CJK getItem(int i) {
        ArrayList<C1CJK> nonActionItems = this.b.c.getNonActionItems();
        this.b.getClass();
        int i2 = this.a;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return nonActionItems.get(i);
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) throws Throwable {
        if (view == null) {
            C1CJF c1cjf = this.b;
            LayoutInflater layoutInflater = c1cjf.b;
            c1cjf.getClass();
            view = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d00b1, viewGroup, false);
        }
        ((C1CJB) view).initialize(getItem(i), 0);
        return view;
    }
}
