package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.editSticker.model.RecCoverTitleBean;
import com.ss.android.ugc.aweme.experiment.CoverTextEditorOptimizeExperiment;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05Hd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1368605Hd extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final Context a;
    public final Function2<RecCoverTitleBean, Boolean, Unit> b;
    public final List<RecCoverTitleBean> c;
    public final List<Long> d;
    public int e;
    public Function1<? super RecCoverTitleBean, Unit> f;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return i == 0 ? 1 : 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.c).size();
    }

    public final void LLLLIL(List<RecCoverTitleBean> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        ArrayList arrayList = (ArrayList) this.c;
        arrayList.clear();
        arrayList.addAll(list);
        notifyDataSetChanged();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1368605Hd(Context mContext, Function2<? super RecCoverTitleBean, ? super Boolean, Unit> itemClick) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(itemClick, "itemClick");
        this.a = mContext;
        this.b = itemClick;
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = -1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        int i2;
        Intrinsics.checkNotNullParameter(parent, "parent");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.a);
        if (CoverTextEditorOptimizeExperiment.LIZ()) {
            i2 = R.layout.__res_0x7f0d26fe;
        } else {
            i2 = R.layout.__res_0x7f0d26fd;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, i2, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.widget.TextView");
        return new C1368505Hc(this, (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (i < getItemCount() && (holder instanceof C1368505Hc)) {
            RecCoverTitleBean bean = (RecCoverTitleBean) ((ArrayList) this.c).get(i);
            C1368505Hc c1368505Hc = (C1368505Hc) holder;
            c1368505Hc.getClass();
            Intrinsics.checkNotNullParameter(bean, "bean");
            if (CoverTextEditorOptimizeExperiment.LIZ()) {
                c1368505Hc.a.setBackgroundResource(R.drawable.__res_0x7f084aa6);
            } else {
                c1368505Hc.a.setBackgroundResource(R.drawable.__res_0x7f084aa5);
            }
            c1368505Hc.a.setText(bean.getContent());
            if (!((ArrayList) c1368505Hc.b.d).contains(Long.valueOf(bean.getId()))) {
                ((ArrayList) c1368505Hc.b.d).add(Long.valueOf(bean.getId()));
            }
        }
    }
}
