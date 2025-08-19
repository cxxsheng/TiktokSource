package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.model.GalleryMediaModel;
import com.bytedance.android.ec.model.GalleryModel;
import com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionPagerAdapter;
import com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionViewHolder;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DS8, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DS8 extends TransitionPagerAdapter<TransitionViewHolder> {
    public List<? extends GalleryModel> a;

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionPagerAdapter
    public final void onDestroy() {
        super.onDestroy();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<? extends GalleryModel> list = this.a;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        GalleryModel galleryModel;
        Integer numValueOf;
        List<? extends GalleryModel> list = this.a;
        if (list != null && (galleryModel = list.get(i)) != null && (numValueOf = Integer.valueOf(galleryModel.getType())) != null) {
            numValueOf.intValue();
            return 1;
        }
        return 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0d41, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C0DSA(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        GalleryModel galleryModel;
        TransitionViewHolder holder = (TransitionViewHolder) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        List<? extends GalleryModel> list = this.a;
        if (list != null && (galleryModel = list.get(i)) != null && (holder instanceof C0DSA)) {
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            GalleryMediaModel galleryMediaModel = (GalleryMediaModel) galleryModel;
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(galleryMediaModel.getUrl());
            AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
            Intrinsics.checkNotNullExpressionValue(abstractDraweeControllerBuild, "build(...)");
            C0DSA c0dsa = (C0DSA) holder;
            galleryMediaModel.getUrl();
            c0dsa.getClass();
            c0dsa.a.setController(abstractDraweeControllerBuild);
            if (galleryMediaModel.getPlaceHolderDrawable() != null) {
                c0dsa.a.getHierarchy().setImage(galleryMediaModel.getPlaceHolderDrawable(), 1.0f, true);
                c0dsa.a.requestLayout();
            }
        }
    }
}
