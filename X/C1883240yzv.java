package X;

import android.graphics.drawable.Animatable;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.imagepipeline.common.ImageDecodeOptions;
import com.facebook.imagepipeline.common.ImageDecodeOptionsBuilder;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.listener.BaseRequestListener;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yzv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1883240yzv {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(SimpleDraweeView simpleDraweeView, UrlModel urlModel, Object context, final C1883970z16 c1883970z16) {
        Intrinsics.checkNotNullParameter(simpleDraweeView, "simpleDraweeView");
        Intrinsics.checkNotNullParameter(urlModel, "urlModel");
        Intrinsics.checkNotNullParameter(context, "context");
        List<String> urlList = urlModel.getUrlList();
        if (urlList == null) {
            urlList = CollectionsKt__CollectionsKt.emptyList();
        }
        if (urlList.isEmpty()) {
            simpleDraweeView.setActualImageResource(R.drawable.__res_0x7f084253);
            return;
        }
        Uri uri = Uri.parse((String) CollectionsKt___CollectionsKt.first((List) urlList));
        simpleDraweeView.getHierarchy().setFailureImage(R.drawable.__res_0x7f084253);
        simpleDraweeView.getHierarchy().setPlaceholderImage(R.drawable.__res_0x7f084253);
        ImageDecodeOptions imageDecodeOptionsBuild = new ImageDecodeOptionsBuilder().build();
        ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(uri);
        imageRequestBuilderNewBuilderWithSource.setRequestListener(new BaseRequestListener() { // from class: X.0z17
            @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
            public final void onRequestStart(ImageRequest imageRequest, Object obj, String str, boolean z) {
                super.onRequestStart(imageRequest, obj, str, z);
                C1883970z16 c1883970z162 = c1883970z16;
                if (c1883970z162 != null) {
                    c1883970z162.onRequestStart(imageRequest, obj, str, z);
                }
            }

            @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
            public final void onRequestFailure(ImageRequest request, String requestId, Throwable throwable, boolean z) {
                Intrinsics.checkNotNullParameter(request, "request");
                Intrinsics.checkNotNullParameter(requestId, "requestId");
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                super.onRequestFailure(request, requestId, throwable, z);
                C1883970z16 c1883970z162 = c1883970z16;
                if (c1883970z162 != null) {
                    c1883970z162.onRequestFailure(request, requestId, throwable, z);
                }
            }
        });
        imageRequestBuilderNewBuilderWithSource.setCacheChoice(ImageRequest.CacheChoice.SMALL);
        imageRequestBuilderNewBuilderWithSource.setImageDecodeOptions(imageDecodeOptionsBuild);
        if (urlList.size() > 1) {
            List listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(urlList.subList(1, urlList.size()));
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listFilterNotNull, 10));
            Iterator it = listFilterNotNull.iterator();
            while (it.hasNext()) {
                arrayList.add(Uri.parse((String) it.next()));
            }
            imageRequestBuilderNewBuilderWithSource.setBackup(arrayList);
        }
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(false);
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setCallerContext(context);
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(simpleDraweeView.getController());
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new BaseControllerListener<ImageInfo>() { // from class: X.0yzu
            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onRelease(String str) {
                super.onRelease(str);
                C1883970z16 c1883970z162 = c1883970z16;
                if (c1883970z162 != null) {
                    c1883970z162.onRelease(str);
                }
            }

            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onIntermediateImageFailed(String str, Throwable th) {
                super.onIntermediateImageFailed(str, th);
            }

            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFinalImageSet(String id, Object obj, Animatable animatable) {
                ImageInfo imageInfo = (ImageInfo) obj;
                Intrinsics.checkNotNullParameter(id, "id");
                if (animatable != null) {
                    try {
                        AnimatedDrawable2 animatedDrawable2 = (AnimatedDrawable2) animatable;
                        animatedDrawable2.setPrivateFrameScheduler(new C1890170zB6(animatedDrawable2.getAnimationBackend()));
                        ((AnimatedDrawable2) animatable).start();
                        C1883970z16 c1883970z162 = c1883970z16;
                        if (c1883970z162 != null) {
                            c1883970z162.onFinalImageSet(id, imageInfo, animatable);
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.clo4.CloneXFrescoAnimAvatarUtils$bindAvatar$controller$1", "onFinalImageSet", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
            }
        });
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setImageRequest(imageRequestBuilderNewBuilderWithSource.build());
        AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
        Intrinsics.checkNotNullExpressionValue(abstractDraweeControllerBuild, "build(...)");
        simpleDraweeView.setController(abstractDraweeControllerBuild);
    }
}
