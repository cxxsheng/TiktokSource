package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.im.infra.utils.ImFrescoUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.message.model.Gift;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0e5y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1079750e5y extends RecyclerView.Adapter<C1079760e5z> {
    public final int a;
    public final List<Gift> b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.b.size();
    }

    public C1079750e5y(int i, List<Gift> giftList) {
        Intrinsics.checkNotNullParameter(giftList, "giftList");
        this.a = i;
        this.b = giftList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), this.a, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C1079760e5z(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C1079760e5z holder = (C1079760e5z) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Gift gift = this.b.get(i);
        holder.getClass();
        Intrinsics.checkNotNullParameter(gift, "gift");
        ImFrescoUtils.INSTANCE.bindImage(holder.a, gift.LIZIZ(), "UrgeGiftHolderV2");
        holder.b.setText(holder.itemView.getContext().getString(R.string.__res_0x7f11b592, C1HGI.LIZ(gift.LIZ())));
    }
}
