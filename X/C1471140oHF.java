package X;

import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.openplatform.api.model.shelf.ProductLabelInfo;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0oHF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1471140oHF extends RecyclerView.Adapter<C1471190oHK> {
    public final List<ProductLabelInfo> a;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    public C1471140oHF(List<ProductLabelInfo> itemList) {
        Intrinsics.checkNotNullParameter(itemList, "itemList");
        this.a = itemList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3f7d, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C1471190oHK(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        boolean z;
        C1471190oHK holder = (C1471190oHK) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        ProductLabelInfo labelInfo = this.a.get(i);
        holder.getClass();
        Intrinsics.checkNotNullParameter(labelInfo, "labelInfo");
        List<ImageModel> list = labelInfo.a;
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        int i2 = 8;
        if (z) {
            holder.a.setVisibility(8);
        } else {
            holder.a.setVisibility(0);
            holder.a.LIZ(labelInfo.a);
        }
        holder.b.setTextSize(labelInfo.d);
        holder.c.setTextSize(labelInfo.d);
        holder.b.setTextColor(C333101Aw.LIZ(labelInfo.e));
        holder.c.setTextColor(C333101Aw.LIZ(labelInfo.e));
        View view = holder.d;
        if (labelInfo.g) {
            i2 = 0;
        }
        view.setVisibility(i2);
        View view2 = holder.itemView;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(C06SV.LIZ(holder.itemView.getContext(), 2.0f));
        gradientDrawable.setStroke(UtilityKotlinExtentionsKt.LJIIJ(1), C333101Aw.LIZ(labelInfo.f));
        view2.setBackground(gradientDrawable);
        String str = labelInfo.c;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            holder.c.setText(labelInfo.c);
            UtilityKotlinExtentionsKt.LJIL(holder.c);
        } else {
            UtilityKotlinExtentionsKt.LJIJI(holder.c);
        }
        holder.b.setText(labelInfo.b);
        UtilityKotlinExtentionsKt.LJIL(holder.b);
    }
}
