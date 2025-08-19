package X;

import Y.ACListenerS15S0101000_24;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.enterprise.messagecard.model.product.ProductContent;
import com.ss.android.ugc.aweme.enterprise.messagecard.model.video.enterchat.CoverUrl;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0ywU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1881110ywU extends RecyclerView.Adapter<C1881120ywV> {
    public final Message a;
    public List<ProductContent> b;
    public boolean c;
    public final InterfaceC1028630clW d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0fc5, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C1881120ywV(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        String uri;
        List<String> urlList;
        Map<String, String> localExt;
        String str;
        Map<String, String> localExt2;
        String str2;
        C1881120ywV holder = (C1881120ywV) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder.g.c) {
            holder.b.setVisibility(0);
            holder.a.setVisibility(8);
            return;
        }
        holder.b.setVisibility(8);
        holder.a.setVisibility(0);
        ProductContent productContent = holder.g.b.get(i);
        UrlModel urlModel = new UrlModel();
        CoverUrl img = productContent.getImg();
        String str3 = null;
        if (img != null) {
            uri = img.getUri();
        } else {
            uri = null;
        }
        urlModel.setUri(uri);
        CoverUrl img2 = productContent.getImg();
        if (img2 != null) {
            urlList = img2.getUrlList();
        } else {
            urlList = null;
        }
        urlModel.setUrlList(urlList);
        FrescoHelper.LJIIJJI(urlModel, holder.c);
        Message message = holder.g.a;
        if (message != null && (localExt2 = message.getLocalExt()) != null && (str2 = localExt2.get("title_color")) != null) {
            holder.d.setTextColor(Integer.parseInt(str2));
        }
        holder.d.setText(productContent.getTitle());
        Message message2 = holder.g.a;
        if (message2 != null && (localExt = message2.getLocalExt()) != null && (str = localExt.get("recommend_color")) != null) {
            holder.e.setTextColor(Integer.parseInt(str));
        }
        if (productContent.getRecommendRemark() != null && !StringsKt__StringsJVMKt.equals$default(productContent.getRecommendRemark(), "", false, 2, null)) {
            holder.e.setText(productContent.getRecommendRemark());
        } else {
            holder.e.setVisibility(8);
        }
        TextView textView = holder.f;
        String effectivePrice = productContent.getEffectivePrice();
        if (effectivePrice != null) {
            holder.g.getClass();
            str3 = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(Float.parseFloat(effectivePrice) / 100)}, 1));
            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
        }
        textView.setText(str3);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.a, new ACListenerS15S0101000_24(holder.g, i, 0));
    }

    public C1881110ywU(Message message, List<ProductContent> productList, boolean z, InterfaceC1028630clW enterpriseMessageCardAction) {
        Intrinsics.checkNotNullParameter(productList, "productList");
        Intrinsics.checkNotNullParameter(enterpriseMessageCardAction, "enterpriseMessageCardAction");
        this.a = message;
        this.b = productList;
        this.c = z;
        this.d = enterpriseMessageCardAction;
    }
}
