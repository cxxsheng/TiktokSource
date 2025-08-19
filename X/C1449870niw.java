package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.alltoolbar.adapter.AllMoreItemType;
import com.bytedance.android.live.broadcast.alltoolbar.adapter.AllMoreItemViewHolder;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0niw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1449870niw extends RecyclerView.Adapter<AbstractC1449890niy<C1449760nil>> {
    public final List<C1449760nil> a = new ArrayList();

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.a).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        ((ArrayList) this.a).get(i).getClass();
        throw null;
    }

    public final void setData(List<C1449760nil> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        ((ArrayList) this.a).clear();
        ((ArrayList) this.a).addAll(data);
        CollectionsKt__MutableCollectionsJVMKt.sort(this.a);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        AbstractC1449890niy holder = (AbstractC1449890niy) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.h2(((ArrayList) this.a).get(i));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup p0, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(p0, "p0");
        if (i == AllMoreItemType.ITEM.ordinal()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(p0.getContext()), R.layout.__res_0x7f0d4035, p0, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
            return new AllMoreItemViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        }
        if (i == AllMoreItemType.TITLE.ordinal()) {
            final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(p0.getContext()), R.layout.__res_0x7f0d4036, p0, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
            return new AbstractC1449890niy<C1449760nil>(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2) { // from class: X.0nix
                public final TextView a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                    Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "itemView");
                    this.a = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, R.id.aj1);
                }

                @Override // X.AbstractC1449890niy
                public final void h2(C1449760nil itemConfig) {
                    Intrinsics.checkNotNullParameter(itemConfig, "itemConfig");
                    TextView textView = this.a;
                    if (textView != null) {
                        itemConfig.getClass();
                        textView.setText((CharSequence) null);
                    }
                }
            };
        }
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(p0.getContext()), R.layout.__res_0x7f0d4034, p0, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, "inflate(...)");
        return new AbstractC1449890niy<C1449760nil>(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3) { // from class: X.0niz
            @Override // X.AbstractC1449890niy
            public final void h2(C1449760nil itemConfig) {
                Intrinsics.checkNotNullParameter(itemConfig, "itemConfig");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
                Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, "itemView");
            }
        };
    }
}
