package X;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.workbench.detail.model.ItemActivityStyle1;
import com.ss.android.ugc.aweme.im.sdk.workbench.detail.model.ItemActivityStyle2;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15Io, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20539515Io extends RecyclerView.Adapter<C20539615Ip> {
    public final List<Object> a = new ArrayList();

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.a).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1d04, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C20539615Ip(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C20539615Ip holder = (C20539615Ip) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (i >= 0 && i < ((ArrayList) this.a).size()) {
            Object obj = ((ArrayList) this.a).get(i);
            if (obj instanceof ItemActivityStyle1) {
                ItemActivityStyle1 model = (ItemActivityStyle1) obj;
                holder.getClass();
                Intrinsics.checkNotNullParameter(model, "model");
                holder.a.setText(model.getIconText());
                holder.b.setTextColor(ResUtilKt.getColor(R.color.TextPrimary));
                holder.b.setText(model.getContent());
                if (TextUtils.isEmpty(model.getAttentionText())) {
                    holder.c.setVisibility(8);
                    return;
                }
                holder.c.setVisibility(0);
                holder.c.setTextColor(ResUtilKt.getColor(R.color.__res_0x7f060156));
                holder.c.setText(model.getAttentionText());
                return;
            }
            if (!(obj instanceof ItemActivityStyle2)) {
                return;
            }
            ItemActivityStyle2 model2 = (ItemActivityStyle2) obj;
            holder.getClass();
            Intrinsics.checkNotNullParameter(model2, "model");
            holder.a.setText(model2.getIconText());
            holder.b.setTextColor(ResUtilKt.getColor(R.color.__res_0x7f060156));
            holder.b.setText(model2.getContent());
            holder.c.setVisibility(8);
        }
    }
}
