package X;

import Y.ACListenerS3S0201000_4;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.ec.core.toolbox.text.SpannableStringBuilderEnvImpl;
import com.bytedance.android.ec.core.widget.price.PriceView;
import com.bytedance.android.shopping.anchorv4.productlist.dto.ProductItem;
import com.bytedance.android.shopping.anchorv4.productlist.widget.ProductItemView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS15S0000100_7;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0E4d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C362800E4d extends RecyclerView.Adapter<C362960E4t> {
    public final Context a;
    public final C08TU b;
    public final List<ProductItem> c;
    public Integer d;
    public final Lazy e;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.c).size();
    }

    public final int LLLLIL(String str) {
        int size = ((ArrayList) this.c).size();
        for (int i = 0; i < size; i++) {
            if (Intrinsics.areEqual(str, ((ProductItem) ((ArrayList) this.c).get(i)).getPromotionId())) {
                return i;
            }
        }
        return -1;
    }

    public C362800E4d(Context context, C362810E4e callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.a = context;
        this.b = callback;
        this.c = new ArrayList();
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 47));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        ProductItemView productItemView = new ProductItemView(this.a);
        RecyclerView.LayoutParams layoutParams = new RecyclerView.LayoutParams(-2, -2);
        ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = C357840Dtj.LIZ(8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(productItemView, layoutParams);
        return new C362960E4t(productItemView);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C362960E4t holder = (C362960E4t) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        ProductItem productItem = (ProductItem) ((ArrayList) this.c).get(i);
        holder.itemView.setTag(Integer.valueOf(i));
        holder.itemView.addOnAttachStateChangeListener((C08TV) this.e.getValue());
        ProductItemView productItemView = holder.a;
        ImageHelper.LJ(productItemView.e, productItem.getCover(), C04FT.f, null, null, 120);
        if (C337620D5h.LIZJ(productItem.getPriceStr())) {
            PriceView tvPrice = holder.a.getTvPrice();
            SpannableStringBuilderEnvImpl spannableStringBuilderEnvImpl = new SpannableStringBuilderEnvImpl(new SpannableStringBuilder());
            spannableStringBuilderEnvImpl.LJ(10, new ALambdaS891S0100000_7(this, 171));
            spannableStringBuilderEnvImpl.LJ(12, new ALambdaS891S0100000_7(productItem, 172));
            tvPrice.setText(spannableStringBuilderEnvImpl.buildSpannableString());
        } else {
            Long minPrice = productItem.getMinPrice();
            if (minPrice != null) {
                holder.a.getTvPrice().updatePrice(new ALambdaS15S0000100_7(minPrice.longValue(), 0));
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS3S0201000_4(i, this, productItem, 5));
        holder.a.setIsSelected(Intrinsics.areEqual(this.b.LIZJ(), productItem.getPromotionId()));
    }
}
