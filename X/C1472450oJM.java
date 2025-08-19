package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.view.businesstools.model.BusinessToolType;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.view.businesstools.viewholder.BaseBusinessToolItemViewHolder;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oJM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1472450oJM extends RecyclerView.Adapter<BaseBusinessToolItemViewHolder> {
    public final InterfaceC1472510oJS a;
    public List<? extends AbstractC1472480oJP> b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.b.size();
    }

    public C1472450oJM(InterfaceC1472510oJS businessToolItemListener) {
        Intrinsics.checkNotNullParameter(businessToolItemListener, "businessToolItemListener");
        this.a = businessToolItemListener;
        this.b = CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return this.b.get(i).LIZIZ().ordinal();
    }

    public final void LLLLIL(List<? extends AbstractC1472480oJP> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : value) {
            if (hashSet.add(((AbstractC1472480oJP) obj).LIZIZ())) {
                arrayList.add(obj);
            }
        }
        this.b = arrayList;
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        BaseBusinessToolItemViewHolder holder = (BaseBusinessToolItemViewHolder) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.h2(this.b.get(i));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3f62, parent, false);
        if (i == BusinessToolType.Coupon.ordinal()) {
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            final InterfaceC1472510oJS interfaceC1472510oJS = this.a;
            return new BaseBusinessToolItemViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, interfaceC1472510oJS) { // from class: X.0oJO
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, interfaceC1472510oJS);
                    Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "itemView");
                    Intrinsics.checkNotNullParameter(interfaceC1472510oJS, "businessToolItemListener");
                }
            };
        }
        if (i == BusinessToolType.PrivateMsg.ordinal()) {
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            final InterfaceC1472510oJS interfaceC1472510oJS2 = this.a;
            return new BaseBusinessToolItemViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, interfaceC1472510oJS2) { // from class: X.0oJN
                public final LinearLayout e;
                public final ImageView f;
                public final TextView g;

                @Override // com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.view.businesstools.viewholder.BaseBusinessToolItemViewHolder
                public final void h2(AbstractC1472480oJP data) {
                    Intrinsics.checkNotNullParameter(data, "data");
                    super.h2(data);
                    if (data instanceof C1472420oJJ) {
                        this.e.setVisibility(0);
                        if (((C1472420oJJ) data).LIZLLL) {
                            this.f.setImageResource(R.drawable.__res_0x7f086f0f);
                            this.g.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a652));
                        } else {
                            this.f.setImageResource(R.drawable.__res_0x7f086f0e);
                            this.g.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a650));
                        }
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, interfaceC1472510oJS2);
                    Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "itemView");
                    Intrinsics.checkNotNullParameter(interfaceC1472510oJS2, "businessToolItemListener");
                    LinearLayout linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ctm);
                    this.e = linearLayout;
                    this.f = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id.ctn);
                    this.g = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id.cto);
                }
            };
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new BaseBusinessToolItemViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.a);
    }
}
