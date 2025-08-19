package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yzw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1883250yzw extends RecyclerView.ViewHolder {
    public final View a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1883250yzw(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.a = view;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void h2(com.ss.android.ugc.aweme.base.ui.AnimatedImageView r9, com.ss.android.ugc.aweme.base.model.UrlModel r10, com.ss.android.ugc.aweme.story.api.model.AwemeWithComment r11) {
        /*
            r4 = 0
            if (r11 == 0) goto Lf1
            com.ss.android.ugc.aweme.story.api.model.LifeStory r0 = r11.getLifeStory()
            if (r0 == 0) goto Lf1
            com.ss.android.ugc.aweme.story.api.model.LifeStory r0 = r11.getLifeStory()
            com.ss.android.ugc.aweme.feed.model.ImageInfo r0 = r0.getImageInfo()
            if (r0 == 0) goto Lf1
            com.ss.android.ugc.aweme.story.api.model.LifeStory r0 = r11.getLifeStory()
            com.ss.android.ugc.aweme.feed.model.ImageInfo r2 = r0.getImageInfo()
            int r1 = r2.getWidth()
            r0 = 1200(0x4b0, float:1.682E-42)
            if (r1 <= r0) goto Lf1
            int r1 = r2.getHeight()
            r0 = 2000(0x7d0, float:2.803E-42)
            if (r1 <= r0) goto Lf1
            com.facebook.imagepipeline.common.Priority r8 = com.facebook.imagepipeline.common.Priority.HIGH
            if (r9 == 0) goto Lf4
            if (r10 == 0) goto Lf4
            java.util.List r0 = r10.getUrlList()
            if (r0 == 0) goto Lf4
            java.util.List r0 = r10.getUrlList()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r0 = r0.size()
            if (r0 == 0) goto Lf4
            android.content.Context r0 = r9.getContext()
            if (r0 == 0) goto L51
            android.content.Context r0 = r9.getContext()
            r0.getApplicationContext()
        L51:
            java.util.List r0 = r10.getUrlList()
            java.lang.String r3 = "build(...)"
            if (r0 == 0) goto Lb3
            java.util.List r0 = r10.getUrlList()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r0 = r0.size()
            if (r0 == 0) goto Lb3
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            java.util.List r0 = r10.getUrlList()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.util.Iterator r6 = r0.iterator()
        L76:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto Lb6
            java.lang.Object r5 = r6.next()
            java.lang.String r5 = (java.lang.String) r5
            boolean r0 = com.bytedance.common.utility.StringUtils.isEmpty(r5)
            if (r0 != 0) goto L76
            com.facebook.imagepipeline.common.ImageDecodeOptionsBuilder r2 = new com.facebook.imagepipeline.common.ImageDecodeOptionsBuilder
            r2.<init>()
            android.graphics.Bitmap$Config r0 = android.graphics.Bitmap.Config.ARGB_8888
            r2.setBitmapConfig(r0)
            r2.setDecodeAllFrames(r4)
            com.facebook.imagepipeline.common.ImageDecodeOptions r1 = new com.facebook.imagepipeline.common.ImageDecodeOptions
            r1.<init>(r2)
            android.net.Uri r0 = android.net.Uri.parse(r5)
            com.facebook.imagepipeline.request.ImageRequestBuilder r0 = com.facebook.imagepipeline.request.ImageRequestBuilder.newBuilderWithSource(r0)
            r0.setRequestPriority(r8)
            r0.setImageDecodeOptions(r1)
            com.facebook.imagepipeline.request.ImageRequest r0 = r0.build()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r3)
            r7.add(r0)
            goto L76
        Lb3:
            com.facebook.imagepipeline.request.ImageRequest[] r1 = new com.facebook.imagepipeline.request.ImageRequest[r4]
            goto Lbe
        Lb6:
            int r0 = r7.size()
            if (r0 != 0) goto Lea
            com.facebook.imagepipeline.request.ImageRequest[] r1 = new com.facebook.imagepipeline.request.ImageRequest[r4]
        Lbe:
            int r0 = r1.length
            if (r0 == 0) goto Lf4
            com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder r2 = com.facebook.drawee.backends.pipeline.Fresco.newDraweeControllerBuilder()
            com.facebook.drawee.interfaces.DraweeController r0 = r9.getController()
            r2.setOldController(r0)
            r2.setFirstAvailableImageRequests(r1)
            r0 = r1[r4]
            if (r0 == 0) goto Ld6
            r0.getSourceUri()
        Ld6:
            X.0z0q r1 = new X.0z0q
            r0 = 0
            r1.<init>(r0)
            r2.setControllerListener(r1)
            com.facebook.drawee.controller.AbstractDraweeController r0 = r2.build()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r3)
            r9.setController(r0)
            return
        Lea:
            int r0 = r7.size()
            com.facebook.imagepipeline.request.ImageRequest[] r1 = new com.facebook.imagepipeline.request.ImageRequest[r0]
            goto Lbe
        Lf1:
            com.ss.android.ugc.aweme.base.FrescoHelper.LJIIJJI(r10, r9)
        Lf4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1883250yzw.h2(com.ss.android.ugc.aweme.base.ui.AnimatedImageView, com.ss.android.ugc.aweme.base.model.UrlModel, com.ss.android.ugc.aweme.story.api.model.AwemeWithComment):void");
    }
}
