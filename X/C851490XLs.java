package X;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.NearbyCities;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XLs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C851490XLs extends RecyclerView.Adapter<C851500XLt> {
    public List<Integer> a;
    public final InterfaceC851510XLu b;
    public List<? extends NearbyCities.CityBean> c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<Integer> list = this.a;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public C851490XLs(InterfaceC851510XLu listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.b = listener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new C851500XLt(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d26c1, parent, false), this.b);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        NearbyCities.CityBean cityBean;
        int iIntValue;
        C851500XLt holder = (C851500XLt) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (!CollectionUtils.isEmpty(this.c)) {
            boolean z = true;
            if (i == getItemCount() - 1) {
                z = false;
            }
            List<? extends NearbyCities.CityBean> list = this.c;
            if (list != null) {
                List<Integer> list2 = this.a;
                if (list2 != null) {
                    iIntValue = list2.get(i).intValue();
                } else {
                    iIntValue = 0;
                }
                cityBean = list.get(iIntValue);
            } else {
                cityBean = null;
            }
            holder.getClass();
            if (cityBean.isL3 && !TextUtils.isEmpty(cityBean.l2Name)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(cityBean.getName());
                sb.append(" · ");
                sb.append(cityBean.l2Name);
                holder.a.setText(StringBuilderCache.release(sb));
            } else {
                holder.a.setText(cityBean.getName());
            }
            holder.a.setTag(cityBean);
            if (z) {
                holder.b.setVisibility(0);
            } else {
                holder.b.setVisibility(8);
            }
        }
    }
}
