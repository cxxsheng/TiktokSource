package X;

import Y.AObjectS317S0100000_26;
import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.PoiOptionStruct;
import com.ss.android.ugc.aweme.helper.ambient.PropertyManager;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import java.util.List;

/* renamed from: X.0gjL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1181040gjL extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public List<PoiOptionStruct> a;
    public final InterfaceC1181090gjQ b;
    public int c = 4;
    public int d;
    public final int e;
    public boolean f;
    public final boolean g;
    public InterfaceC1181030gjK h;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<PoiOptionStruct> list = this.a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C1181050gjM(viewGroup, this.b, this.f);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2;
        int i3;
        InterfaceC1181030gjK interfaceC1181030gjK;
        C1181070gjO c1181070gjO;
        FragmentActivity fragmentActivity;
        PropertyManager propertyManager;
        PropertyManager propertyManager2;
        if (viewHolder instanceof C1181050gjM) {
            C1181050gjM c1181050gjM = (C1181050gjM) viewHolder;
            List<PoiOptionStruct> list = this.a;
            if (list != null) {
                PoiOptionStruct poiOptionStruct = list.get(i);
                c1181050gjM.a = poiOptionStruct;
                c1181050gjM.e = i;
                c1181050gjM.b.setText(poiOptionStruct.getName());
                c1181050gjM.f = (int) (c1181050gjM.b.getPaint().measureText(poiOptionStruct.getName()) + UnitUtils.dp2px(12.0d));
                View view = c1181050gjM.c;
                PoiOptionStruct poiOptionStruct2 = c1181050gjM.a;
                if (!C0YWQ.LIZ().getBoolean("search_resent_read_tip_click", false) && poiOptionStruct2.canShowDot()) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                view.setVisibility(i2);
                AwemePaasTargetUtilsKt.call(new AObjectS317S0100000_26(c1181050gjM, 6));
                if (poiOptionStruct.isSelected()) {
                    c1181050gjM.b.setTextColor(c1181050gjM.g);
                    c1181050gjM.b.setTypeface(Typeface.defaultFromStyle(1));
                } else {
                    c1181050gjM.b.setTextColor(c1181050gjM.h);
                    c1181050gjM.b.setTypeface(Typeface.defaultFromStyle(0));
                }
                if (poiOptionStruct.isSelected()) {
                    c1181050gjM.d.setBackground(c1181050gjM.j);
                } else {
                    c1181050gjM.d.setBackground(c1181050gjM.i);
                }
                if (C0ZDO.LIZ(c1181050gjM.itemView.getContext()) && (c1181070gjO = c1181050gjM.k) != null) {
                    AbstractC1177540gdh abstractC1177540gdh = c1181070gjO.LIZIZ;
                    if (abstractC1177540gdh != null && (propertyManager2 = abstractC1177540gdh.h) != null) {
                        propertyManager2.fl1(c1181070gjO.LIZJ);
                    }
                    if (C0Z8X.LIZ(c1181050gjM.itemView.getContext())) {
                        C1181070gjO c1181070gjO2 = c1181050gjM.k;
                        c1181070gjO2.getClass();
                        if (C0ZDO.LIZ((Context) c1181070gjO2.LIZLLL.getValue()) && (fragmentActivity = (FragmentActivity) c1181070gjO2.LIZLLL.getValue()) != null) {
                            AbstractC1177540gdh abstractC1177540gdhAl1 = C0ZIJ.LIZIZ(fragmentActivity).al1();
                            c1181070gjO2.LIZIZ = abstractC1177540gdhAl1;
                            if (abstractC1177540gdhAl1 != null && (propertyManager = abstractC1177540gdhAl1.h) != null) {
                                propertyManager.Yk1(true, new InterfaceC1177720gdz[]{c1181070gjO2.LIZJ});
                            }
                        }
                    }
                }
                if (this.g && (i3 = c1181050gjM.f) != 0 && i3 > this.d) {
                    this.d = i3;
                    int iDp2px = (this.c - 1) * UnitUtils.dp2px(8.0d);
                    int i4 = this.c;
                    if (i4 >= 4 && (this.d * i4) + iDp2px > this.e) {
                        this.c = i4 - 1;
                    }
                    int i5 = this.c;
                    if (i4 != i5 && (interfaceC1181030gjK = this.h) != null) {
                        interfaceC1181030gjK.LIZ(i5);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (!(viewHolder instanceof C1181110gjS)) {
            return;
        }
        getItemCount();
        PoiOptionStruct poiOptionStruct3 = this.a.get(i);
        viewHolder.getClass();
        poiOptionStruct3.getName();
        throw null;
    }

    public C1181040gjL(InterfaceC1181090gjQ interfaceC1181090gjQ, Context context, boolean z) {
        this.b = interfaceC1181090gjQ;
        this.g = z;
        this.e = UIUtils.getScreenWidth(context) - UnitUtils.dp2px(32.0d);
    }
}
