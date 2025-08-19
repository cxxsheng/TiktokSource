package X;

import Y.ACListenerS8S0300000_7;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.imagex.ImageExtensionsKt;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.response.anchorv3.SpecDetail;
import com.bytedance.android.shopping.feed.view.InflowSkuThumbnail;
import com.bytedance.android.shopping.feed.widget.InflowSkuWidget;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DEf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C339940DEf extends RecyclerView.Adapter<C0DGN> {
    public List<SpecDetail> a;
    public C0DE8 b;
    public InflowSkuWidget c;
    public String d = "MAIN_PIC";

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<SpecDetail> list = this.a;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        final InflowSkuThumbnail inflowSkuThumbnail = new InflowSkuThumbnail(context, null, 6);
        return new RecyclerView.ViewHolder(inflowSkuThumbnail) { // from class: X.0DGN
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(inflowSkuThumbnail);
                Intrinsics.checkNotNullParameter(inflowSkuThumbnail, "itemView");
            }
        };
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        SpecDetail specDetail;
        InflowSkuThumbnail inflowSkuThumbnail;
        InflowSkuThumbnail inflowSkuThumbnail2;
        ECUrlModel eCUrlModel;
        C0DGN holder = (C0DGN) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        List<SpecDetail> list = this.a;
        Long lValueOf = null;
        if (list != null) {
            specDetail = (SpecDetail) CollectionsKt___CollectionsKt.getOrNull(list, i);
        } else {
            specDetail = null;
        }
        C0DE8 c0de8 = this.b;
        InflowSkuWidget inflowSkuWidget = this.c;
        String selectedSpecId = this.d;
        holder.getClass();
        Intrinsics.checkNotNullParameter(selectedSpecId, "selectedSpecId");
        View view = holder.itemView;
        if ((view instanceof InflowSkuThumbnail) && (inflowSkuThumbnail2 = (InflowSkuThumbnail) view) != null && specDetail != null) {
            inflowSkuThumbnail2.LIZ();
            inflowSkuThumbnail2.a = specDetail;
            List<ECUrlModel> imgList = specDetail.getImgList();
            if (imgList != null && (eCUrlModel = (ECUrlModel) CollectionsKt___CollectionsKt.firstOrNull((List) imgList)) != null) {
                ImageExtensionsKt.LJIILLIIL(inflowSkuThumbnail2.b, eCUrlModel, null, null, null, null, null, null, null, true, null, null, null, null);
            }
        }
        View view2 = holder.itemView;
        if (specDetail != null) {
            lValueOf = Long.valueOf(specDetail.getSpecDetailId());
        }
        view2.setTag(String.valueOf(lValueOf));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS8S0300000_7(holder, c0de8, inflowSkuWidget, 15));
        if (Intrinsics.areEqual(selectedSpecId, holder.itemView.getTag())) {
            View view3 = holder.itemView;
            if ((view3 instanceof InflowSkuThumbnail) && (inflowSkuThumbnail = (InflowSkuThumbnail) view3) != null) {
                inflowSkuThumbnail.LIZJ(true);
            }
        }
    }
}
