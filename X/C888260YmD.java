package X;

import android.net.Uri;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.common.RotationOptions;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0YmD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C888260YmD {
    /* JADX WARN: Removed duplicated region for block: B:37:? A[RETURN, SYNTHETIC] */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.List<com.ss.ugc.aweme.ImageUrlStruct> LIZ(com.ss.android.ugc.aweme.feed.model.Aweme r4, java.lang.String r5) {
        /*
            r3 = 0
            if (r5 == 0) goto L55
            if (r4 == 0) goto L59
            java.util.List<com.ss.ugc.aweme.ImageGearedStruct> r0 = r4.imgBitrate
            if (r0 == 0) goto L57
            java.util.Iterator r1 = r0.iterator()
        Ld:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L53
            java.lang.Object r2 = r1.next()
            r0 = r2
            com.ss.ugc.aweme.ImageGearedStruct r0 = (com.ss.ugc.aweme.ImageGearedStruct) r0
            java.lang.String r0 = r0.name
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r5)
            if (r0 == 0) goto Ld
        L22:
            com.ss.ugc.aweme.ImageGearedStruct r2 = (com.ss.ugc.aweme.ImageGearedStruct) r2
            if (r2 == 0) goto L55
            java.util.List<com.ss.ugc.aweme.ImageUrlStruct> r0 = r2.images
            if (r0 == 0) goto L51
            java.util.List r0 = kotlin.collections.CollectionsKt.filterNotNull(r0)
            if (r0 == 0) goto L51
            int r0 = r0.size()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
        L38:
            if (r4 == 0) goto L4f
            java.util.List<com.ss.ugc.aweme.ImageUrlStruct> r0 = r4.images
            if (r0 == 0) goto L4f
            int r0 = r0.size()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L46:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L55
            java.util.List<com.ss.ugc.aweme.ImageUrlStruct> r0 = r2.images
            return r0
        L4f:
            r0 = r3
            goto L46
        L51:
            r1 = r3
            goto L38
        L53:
            r2 = r3
            goto L22
        L55:
            if (r4 == 0) goto L59
        L57:
            java.util.List<com.ss.ugc.aweme.ImageUrlStruct> r3 = r4.images
        L59:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C888260YmD.LIZ(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String):java.util.List");
    }

    @JvmStatic
    public static final void LIZIZ(String str, Aweme aweme, int i) {
        int size;
        ImageUrlStruct imageUrlStruct;
        List<String> list;
        String str2;
        List<ImageUrlStruct> listLIZ = LIZ(aweme, str);
        if (listLIZ != null) {
            size = listLIZ.size();
        } else {
            size = 0;
        }
        if (size > i) {
            if (listLIZ != null) {
                listLIZ = listLIZ.subList(0, i);
            } else {
                return;
            }
        }
        if (listLIZ != null) {
            Iterator<T> it = listLIZ.iterator();
            while (it.hasNext() && (imageUrlStruct = (ImageUrlStruct) it.next()) != null && (list = imageUrlStruct.urlList) != null && (str2 = (String) CollectionsKt___CollectionsKt.getOrNull(list, 0)) != null && str2.length() != 0 && !FrescoHelper.isDownloaded(Uri.parse(str2))) {
                ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(str2));
                if (C210800kp.LIZ) {
                    imageRequestBuilderNewBuilderWithSource.setRotationOptions(RotationOptions.autoRotateAtRenderTime());
                }
                Fresco.getImagePipeline().prefetchToDiskCache(imageRequestBuilderNewBuilderWithSource.build(), null);
            }
        }
    }
}
