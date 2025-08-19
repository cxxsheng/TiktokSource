package com.bytedance.android.livesdk.gift.util;

import X.C0Q60;
import X.C1615660s2L;
import X.C1646420spx;
import X.C1885700z3t;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.utils.ImageLoadListener;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.gift.configmodel.GiftPanelOptConfig;
import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.GenericDraweeHierarchyBuilder;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.listener.BaseRequestListener;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.facebook.imagepipeline.request.Postprocessor;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;

/* loaded from: classes27.dex */
public final class GiftImageLoader {
    public static final GiftImageLoader LIZ;
    public static final /* synthetic */ KProperty<Object>[] LIZIZ;
    public static final ReadOnlyProperty LIZJ;
    public static final ReadOnlyProperty LIZLLL;
    public static final ReadOnlyProperty LJ;
    public static final ReadOnlyProperty LJFF;
    public static final Lazy LJI;
    public static final Lazy LJII;
    public static final Lazy LJIIIIZZ;
    public static final Lazy LJIIIZ;
    public static int LJIIJ;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GiftImageLoader.class, "LIVE_GIFT_PANEL_ICON_FADE_DURATION", "getLIVE_GIFT_PANEL_ICON_FADE_DURATION()I", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(GiftImageLoader.class, "LIVE_GIFT_PANEL_SELECT_ICON_FADE_DURATION", "getLIVE_GIFT_PANEL_SELECT_ICON_FADE_DURATION()I", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(GiftImageLoader.class, "DISABLE_IMAGE_MONITOR", "getDISABLE_IMAGE_MONITOR()Z", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(GiftImageLoader.class, "LIVE_GIFT_TRAY_IMAGE_SIZE_UNIFORM", "getLIVE_GIFT_TRAY_IMAGE_SIZE_UNIFORM()Z", 0);
        Reflection.property1(propertyReference1Impl4);
        KProperty<?>[] kPropertyArr = {propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
        LIZIZ = kPropertyArr;
        LIZ = new GiftImageLoader();
        Class cls = Integer.TYPE;
        C0Q60 c0q60 = new C0Q60("live_gift_panel_icon_fade_duration", 300, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LIZJ = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, kPropertyArr[0]);
        C0Q60 c0q602 = new C0Q60("live_gift_panel_select_icon_fade_duration", 300, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LIZLLL = UltraSettingsManager.LIZ().LIZ(c0q602.LIZ, c0q602.LIZIZ, c0q602.LIZJ, c0q602.LIZLLL, kPropertyArr[1]);
        Boolean bool = Boolean.FALSE;
        Class cls2 = Boolean.TYPE;
        C0Q60 c0q603 = new C0Q60("live_disable_image_monitor_helper", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls2)), false);
        LJ = UltraSettingsManager.LIZ().LIZ(c0q603.LIZ, c0q603.LIZIZ, c0q603.LIZJ, c0q603.LIZLLL, kPropertyArr[2]);
        C0Q60 c0q604 = new C0Q60("live_gift_tray_image_size_uniform", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls2)), false);
        LJFF = UltraSettingsManager.LIZ().LIZ(c0q604.LIZ, c0q604.LIZIZ, c0q604.LIZJ, c0q604.LIZLLL, kPropertyArr[3]);
        LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(175));
        LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(176));
        LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(178));
        LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(177));
        LJIIJ = -1;
    }

    public static List LIZJ(IImageModel iImageModel, ResizeOptions resizeOptions, Postprocessor postprocessor) {
        List<String> urls;
        if (iImageModel != null && (urls = iImageModel.getUrls()) != null && !urls.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            List<String> urls2 = iImageModel.getUrls();
            Intrinsics.checkNotNullExpressionValue(urls2, "<get-urls>(...)");
            for (String str : urls2) {
                Intrinsics.checkNotNull(str);
                if (str.length() != 0) {
                    ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(str));
                    GiftPanelOptConfig giftPanelOptConfig = (GiftPanelOptConfig) C1646420spx.LJIIJJI.getValue(null, C1646420spx.LIZ[10]);
                    if (giftPanelOptConfig.LIZ() && ((Boolean) giftPanelOptConfig.LIZIZ.getValue()).booleanValue()) {
                        imageRequestBuilderNewBuilderWithSource.setCacheChoice(ImageRequest.CacheChoice.CUSTOM);
                        imageRequestBuilderNewBuilderWithSource.setCustomCacheName("live_gift_fresco_cache");
                    }
                    if (postprocessor != null) {
                        imageRequestBuilderNewBuilderWithSource.setPostprocessor(postprocessor);
                    }
                    if (resizeOptions != null) {
                        imageRequestBuilderNewBuilderWithSource.setResizeOptions(resizeOptions);
                    }
                    LIZ.getClass();
                    if (((Boolean) LJI.getValue()).booleanValue()) {
                        imageRequestBuilderNewBuilderWithSource.setRequestListener(new BaseRequestListener() { // from class: X.0s2K
                            public Object LIZ;
                            public boolean LIZIZ;

                            @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.producers.ProducerListener
                            public final void onUltimateProducerReached(String str2, String str3, boolean z) {
                                if (this.LIZIZ) {
                                    Intrinsics.areEqual(str3, "NetworkFetchProducer");
                                }
                                if (!this.LIZIZ) {
                                    Intrinsics.areEqual(str3, "BitmapMemoryCacheGetProducer");
                                }
                            }

                            @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
                            public final void onRequestStart(ImageRequest imageRequest, Object obj, String str2, boolean z) {
                                this.LIZ = obj;
                                this.LIZIZ = z;
                                System.currentTimeMillis();
                            }
                        });
                    } else {
                        new C1885700z3t().LIZJ(imageRequestBuilderNewBuilderWithSource);
                    }
                    arrayList.add(imageRequestBuilderNewBuilderWithSource.build());
                }
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static void LIZ(SimpleDraweeView simpleDraweeView, IImageModel iImageModel, Drawable drawable, int i, int i2, int i3, Postprocessor postprocessor, ImageLoadListener imageLoadListener, boolean z, boolean z2, String callerContext) {
        List<String> urls;
        ResizeOptions resizeOptions;
        Intrinsics.checkNotNullParameter(callerContext, "callerContext");
        if (simpleDraweeView != null && iImageModel != null && (urls = iImageModel.getUrls()) != null && !urls.isEmpty()) {
            if (z2 && (i2 < 0 || i3 < 0)) {
                i2 = simpleDraweeView.getMeasuredWidth();
                i3 = simpleDraweeView.getMeasuredHeight();
            }
            if (i2 > 0 && i3 > 0) {
                resizeOptions = new ResizeOptions(i2, i3);
            } else {
                resizeOptions = null;
            }
            List listLIZJ = LIZJ(iImageModel, resizeOptions, postprocessor);
            if (listLIZJ.isEmpty()) {
                return;
            }
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(simpleDraweeView.getController());
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setFirstAvailableImageRequests(listLIZJ.toArray(new ImageRequest[0]));
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setCallerContext((Object) callerContext);
            if (z) {
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
            }
            if (drawable != null) {
                if (simpleDraweeView.getHierarchy() == null) {
                    GenericDraweeHierarchyBuilder genericDraweeHierarchyBuilder = new GenericDraweeHierarchyBuilder(simpleDraweeView.getContext().getResources());
                    genericDraweeHierarchyBuilder.setFadeDuration(i);
                    genericDraweeHierarchyBuilder.setPlaceholderImage(drawable);
                    genericDraweeHierarchyBuilder.setPlaceholderImageScaleType(ScalingUtils.ScaleType.CENTER_CROP);
                    simpleDraweeView.setHierarchy(genericDraweeHierarchyBuilder.build());
                } else {
                    GenericDraweeHierarchy hierarchy = simpleDraweeView.getHierarchy();
                    hierarchy.setFadeDuration(i);
                    hierarchy.setPlaceholderImage(drawable);
                    simpleDraweeView.setHierarchy(hierarchy);
                }
            } else if (simpleDraweeView.getHierarchy() == null) {
                GenericDraweeHierarchyBuilder genericDraweeHierarchyBuilder2 = new GenericDraweeHierarchyBuilder(simpleDraweeView.getContext().getResources());
                genericDraweeHierarchyBuilder2.setFadeDuration(i);
                simpleDraweeView.setHierarchy(genericDraweeHierarchyBuilder2.build());
            } else {
                GenericDraweeHierarchy hierarchy2 = simpleDraweeView.getHierarchy();
                hierarchy2.setFadeDuration(i);
                simpleDraweeView.setHierarchy(hierarchy2);
            }
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new C1615660s2L(iImageModel, imageLoadListener, false));
            AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
            Intrinsics.checkNotNullExpressionValue(abstractDraweeControllerBuild, "build(...)");
            simpleDraweeView.setController(abstractDraweeControllerBuild);
            if (iImageModel.getImageContent() != null && !TextUtils.isEmpty(iImageModel.getImageContent().getAccessibilityText())) {
                simpleDraweeView.setFocusable(true);
                simpleDraweeView.setImportantForAccessibility(1);
                LiveAccessibilityHelper.LIZ(simpleDraweeView, iImageModel.getImageContent().getAccessibilityText());
                return;
            }
            simpleDraweeView.setImportantForAccessibility(2);
        }
    }
}
