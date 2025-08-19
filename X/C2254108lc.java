package X;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.openplatform.api.model.shelf.ProductIntroductionInfo;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08lc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2254108lc extends RecyclerView.Adapter<C2254008lb> {
    public final List<ProductIntroductionInfo> a;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    public C2254108lc(List<ProductIntroductionInfo> itemList) {
        Intrinsics.checkNotNullParameter(itemList, "itemList");
        this.a = itemList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        final TextView textView = new TextView(parent.getContext());
        return new RecyclerView.ViewHolder(textView) { // from class: X.08lb
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(textView);
                Intrinsics.checkNotNullParameter(textView, "itemView");
            }
        };
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        ProductIntroductionInfo productIntroductionInfo = this.a.get(i);
        holder.getClass();
        Intrinsics.checkNotNullParameter(productIntroductionInfo, "productIntroductionInfo");
        View view = holder.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView = (TextView) view;
        textView.setText(productIntroductionInfo.a);
        textView.setTextColor(C333101Aw.LIZ(productIntroductionInfo.c));
        textView.setTextSize(productIntroductionInfo.b);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        if (i != 0) {
            layoutParams.setMargins(UtilityKotlinExtentionsKt.LJIIJ(6), 0, UtilityKotlinExtentionsKt.LJIIJ(6), 0);
        } else {
            layoutParams.setMargins(0, 0, UtilityKotlinExtentionsKt.LJIIJ(6), 0);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setMaxLines(1);
    }
}
