package X;

import Y.ACListenerS9S0101000_4;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.openplatform.impl.miniappanchor.choose.model.MiniAppBanner;
import com.bytedance.android.live.openplatform.impl.miniappanchor.choose.scope.MiniAppChooseScope;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.backends.pipeline.info.ImageOriginListener;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QdF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C678860QdF extends PagerAdapter {
    public final MiniAppChooseScope a;
    public final InterfaceC2217908fm b;
    public List<MiniAppBanner> c;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final boolean isViewFromObject(View view, Object object) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(object, "object");
        return view == object;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return this.c.size();
    }

    public C678860QdF(MiniAppChooseScope miniAppChooseScope, C1428320nAB clickCallback) {
        Intrinsics.checkNotNullParameter(clickCallback, "clickCallback");
        this.a = miniAppChooseScope;
        this.b = clickCallback;
        this.c = CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final Object instantiateItem(ViewGroup container, int i) {
        List<String> urls;
        final String str;
        ViewGroup.LayoutParams layoutParams;
        Pair pair;
        View view;
        Intrinsics.checkNotNullParameter(container, "container");
        SimpleDraweeView simpleDraweeView = new SimpleDraweeView(container.getContext());
        GenericDraweeHierarchy hierarchy = simpleDraweeView.getHierarchy();
        hierarchy.setActualImageScaleType(ScalingUtils.ScaleType.CENTER_CROP);
        hierarchy.setRoundingParams(RoundingParams.fromCornersRadius(UtilityKotlinExtentionsKt.LJIIIZ(2)));
        hierarchy.setFailureImage(new ColorDrawable(-3355444));
        ImageModel imageModel = this.c.get(i).b;
        if (imageModel != null && (urls = imageModel.getUrls()) != null && (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urls)) != null && str.length() != 0) {
            ViewGroup.LayoutParams layoutParams2 = container.getLayoutParams();
            Object parent = container.getParent();
            if (!(parent instanceof View) || (view = (View) parent) == null || (layoutParams = view.getLayoutParams()) == null) {
                layoutParams = new ViewGroup.LayoutParams(-1, -2);
            }
            if (container.getWidth() > 0 && container.getHeight() > 0) {
                pair = TuplesKt.to(Integer.valueOf(container.getWidth()), Integer.valueOf(container.getHeight()));
            } else {
                int i2 = layoutParams2.width;
                if (i2 > 0 && layoutParams2.height > 0) {
                    pair = TuplesKt.to(Integer.valueOf(i2), Integer.valueOf(layoutParams2.height));
                } else {
                    int i3 = layoutParams.width;
                    if (i3 > 0 && layoutParams.height > 0) {
                        pair = TuplesKt.to(Integer.valueOf(i3), Integer.valueOf(layoutParams.height));
                    } else {
                        pair = TuplesKt.to(0, 0);
                    }
                }
            }
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(str));
            imageRequestBuilderNewBuilderWithSource.enableResizedImageDiskCache(true);
            imageRequestBuilderNewBuilderWithSource.setResizeOptions(ResizeOptions.forDimensions(((Number) pair.getFirst()).intValue(), ((Number) pair.getSecond()).intValue()));
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setImageRequest(imageRequestBuilderNewBuilderWithSource.build());
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilder = pipelineDraweeControllerBuilderNewDraweeControllerBuilder;
            pipelineDraweeControllerBuilder.setImageOriginListener(new ImageOriginListener() { // from class: X.0QdG
                @Override // com.facebook.drawee.backends.pipeline.info.ImageOriginListener
                public final void onImageLoaded(String str2, int i4, boolean z) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("on banner image loaded, origin: ");
                    sb.append(i4);
                    sb.append(", successful: ");
                    sb.append(z);
                    C268930AZc.LIZJ("choose_list", StringBuilderCache.release(sb));
                }
            });
            pipelineDraweeControllerBuilder.setControllerListener(new BaseControllerListener<ImageInfo>() { // from class: X.0QdH
                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onFailure(String str2, Throwable th) {
                    C268930AZc.LIZIZ("choose_list", "on banner image load fail", th);
                }

                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onSubmit(String str2, Object obj) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("on banner image loaded, url: ");
                    sb.append(str);
                    C268930AZc.LIZJ("choose_list", StringBuilderCache.release(sb));
                }

                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onFinalImageSet(String str2, Object obj, Animatable animatable) {
                    C268930AZc.LIZJ("choose_list", "on banner image load success");
                }
            });
            simpleDraweeView.setController(pipelineDraweeControllerBuilder.build());
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(simpleDraweeView, new ACListenerS9S0101000_4(i, this, 13));
        container.addView(simpleDraweeView);
        return simpleDraweeView;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup container, int i, Object object) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(object, "object");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(container, (View) object);
    }
}
