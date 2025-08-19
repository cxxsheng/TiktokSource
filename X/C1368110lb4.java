package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.shortvideo.infini.AdjustmentData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lb4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1368110lb4 extends AbstractC1359480lN9<AdjustmentData> {
    public Function1<? super AdjustmentData, Unit> b;
    public AdjustmentData c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return i == 0 ? 0 : 1;
    }

    public final int LLLLJI(AdjustmentData adjustmentData) {
        boolean z;
        Integer numValueOf;
        List<T> list = this.a;
        int i = 0;
        if (list != 0 && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (!z && adjustmentData != null) {
            Iterator it = ((ArrayList) this.a).iterator();
            while (it.hasNext()) {
                FilterBean filterBean = ((AdjustmentData) it.next()).getFilterBean();
                Integer numValueOf2 = null;
                if (filterBean != null) {
                    numValueOf = Integer.valueOf(filterBean.getId());
                } else {
                    numValueOf = null;
                }
                FilterBean filterBean2 = adjustmentData.getFilterBean();
                if (filterBean2 != null) {
                    numValueOf2 = Integer.valueOf(filterBean2.getId());
                }
                if (Intrinsics.areEqual(numValueOf, numValueOf2)) {
                    return i;
                }
                i++;
            }
        }
        return -1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        int i2 = C1368120lb5.i;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0297, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C1368120lb5(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0097  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r12, int r13) {
        /*
            Method dump skipped, instructions count: 558
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1368110lb4.onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }
}
