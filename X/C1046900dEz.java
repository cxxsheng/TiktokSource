package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.cmtmanager.adapter.SelectAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dEz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1046900dEz extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public C1046960dF5[] a = new C1046960dF5[0];

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.length;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d049e, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C05V1(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        C05V1 c05v1 = (C05V1) holder;
        C1046960dF5 item = this.a[i];
        c05v1.getClass();
        Intrinsics.checkNotNullParameter(item, "item");
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c05v1.a, R.id.hyd)).setText(item.LIZ());
        RecyclerView.Adapter adapter = ((RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c05v1.a, R.id.j_a)).getAdapter();
        List<C1046950dF4> listLIZIZ = item.LIZIZ();
        if (listLIZIZ == null) {
            listLIZIZ = new ArrayList<>();
        }
        for (C1046950dF4 c1046950dF4 : listLIZIZ) {
            String strLIZ = item.LIZ();
            String str = "";
            if (strLIZ == null) {
                strLIZ = "";
            }
            c1046950dF4.getClass();
            c1046950dF4.LJ = strLIZ;
            String strLIZJ = item.LIZJ();
            if (strLIZJ != null) {
                str = strLIZJ;
            }
            c1046950dF4.LJFF = str;
        }
        if (adapter instanceof SelectAdapter) {
            SelectAdapter selectAdapter = (SelectAdapter) adapter;
            List<C1046950dF4> list = selectAdapter.a;
            if (list == null || list.isEmpty() || !Intrinsics.areEqual(selectAdapter.a.get(0).LJ, item.LIZ())) {
                selectAdapter.a = listLIZIZ;
                selectAdapter.notifyDataSetChanged();
            }
        }
    }
}
