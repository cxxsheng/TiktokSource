package X;

import Y.ACListenerS34S0200000_21;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.ProductInfo;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0YHa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C875750YHa extends RecyclerView.Adapter<C0YHZ> {
    public final C0YHY a;
    public ItemMobParam b;
    public int c;
    public final List<ProductInfo> d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<ProductInfo> list = this.d;
        if (list != null) {
            return ((ArrayList) list).size();
        }
        return 0;
    }

    public C875750YHa(C0YHY bindParams) {
        Intrinsics.checkNotNullParameter(bindParams, "bindParams");
        this.a = bindParams;
        this.d = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        int i2 = C0YHZ.j;
        int i3 = this.c;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3153, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        C0YHZ c0yhz = new C0YHZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        View view = c0yhz.itemView;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = i3;
            layoutParams.width = i3;
        } else {
            layoutParams = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        return c0yhz;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int length;
        C0YHZ holder = (C0YHZ) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        C0YI8 c0yi8 = ItemMobParam.LJLIL;
        ItemMobParam itemMobParam = this.b;
        c0yi8.getClass();
        holder.LJJII(C0YI8.LIZ(itemMobParam));
        ProductInfo productInfo = (ProductInfo) ((ArrayList) this.d).get(i);
        C0YHY bindParams = this.a;
        Intrinsics.checkNotNullParameter(productInfo, "productInfo");
        Intrinsics.checkNotNullParameter(bindParams, "bindParams");
        holder.i = bindParams;
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.qa6)).setText(productInfo.getPricePreffix());
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.qgn)).setText(productInfo.getPrice());
        String cover = productInfo.getCover();
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new C2226908hE(cover, CollectionsKt__CollectionsJVMKt.listOf(cover)));
        lightenImageRequestBuilderLoad.callerId("SearchShopWindowViewHolder");
        lightenImageRequestBuilderLoad.into(holder.h);
        lightenImageRequestBuilderLoad.display();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS34S0200000_21(productInfo, holder, 39));
        String price = productInfo.getPrice();
        if (price == null) {
            price = "";
        }
        if (StringsKt__StringsKt.contains$default((CharSequence) price, (CharSequence) ".", false, 2, (Object) null)) {
            length = StringsKt__StringsKt.trim((CharSequence) price).toString().length() - 2;
        } else {
            length = StringsKt__StringsKt.trim((CharSequence) price).toString().length() - 1;
        }
        if (length > 8) {
            ((AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.qa6)).setTextSize(2, 9.0f);
            ((AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.qgn)).setTextSize(2, 9.0f);
        } else {
            ((AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.qa6)).setTextSize(2, 10.0f);
            ((AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.qgn)).setTextSize(2, 11.0f);
        }
    }
}
