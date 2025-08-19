package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.host.api.fresco.FrescoCallback;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.sdk.helper.ECFrescoService;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.imagepipeline.image.CloseableImage;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.model.TrendCardStruct;
import com.ss.android.ugc.aweme.commerce.service.ICommerceService;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15lN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20655415lN extends RecyclerView.Adapter<C20655515lO> {
    public List<TrendCardStruct> a;
    public C04DP b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<TrendCardStruct> list = this.a;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Exception {
        Intrinsics.checkNotNullParameter(parent, "parent");
        ICommerceService iCommerceServiceLIZIZ = C1027220cjF.LIZIZ();
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        View viewByAsyncInflater = iCommerceServiceLIZIZ.getViewByAsyncInflater(context, R.layout.__res_0x7f0d0d1c, parent, false);
        if (viewByAsyncInflater == null) {
            Context context2 = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            viewByAsyncInflater = C618600O7z.LIZ(context2, R.layout.__res_0x7f0d0d1c, parent, false);
        }
        return new C20655515lO(viewByAsyncInflater);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        TrendCardStruct trendCardStruct;
        String firstUrl;
        TrendCardStruct trendCardStruct2;
        ECUrlModel coverUrl;
        ECUrlModel coverUrl2;
        C20655515lO bannerHolder = (C20655515lO) viewHolder;
        Intrinsics.checkNotNullParameter(bannerHolder, "bannerHolder");
        List<TrendCardStruct> list = this.a;
        String title = null;
        if (list != null) {
            trendCardStruct = list.get(i);
        } else {
            trendCardStruct = null;
        }
        bannerHolder.getClass();
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        if (trendCardStruct != null && (coverUrl2 = trendCardStruct.getCoverUrl()) != null) {
            firstUrl = coverUrl2.getFirstUrl();
        } else {
            firstUrl = null;
        }
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(firstUrl);
        AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
        Intrinsics.checkNotNullExpressionValue(abstractDraweeControllerBuild, "build(...)");
        bannerHolder.a.setController(abstractDraweeControllerBuild);
        TextView textView = bannerHolder.b;
        if (trendCardStruct != null) {
            title = trendCardStruct.getTitle();
        }
        textView.setText(title);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(bannerHolder.itemView, this.b);
        List<TrendCardStruct> list2 = this.a;
        if (list2 != null && (trendCardStruct2 = (TrendCardStruct) CollectionsKt___CollectionsKt.getOrNull(list2, i + 1)) != null && (coverUrl = trendCardStruct2.getCoverUrl()) != null) {
            ECFrescoService.INSTANCE.requestImage(coverUrl, new FrescoCallback() { // from class: X.0kRP
                @Override // com.bytedance.android.ec.host.api.fresco.FrescoCallback
                public final void onFailure(Exception exc) {
                }

                @Override // com.bytedance.android.ec.host.api.fresco.FrescoCallback
                public final void onSuccess(DataSource<CloseableReference<CloseableImage>> dataSource) {
                    if (dataSource != null) {
                        dataSource.close();
                    }
                }
            });
        }
    }
}
