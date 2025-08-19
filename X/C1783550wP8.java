package X;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.util.LruCache;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.shopping.infeed.data.idl.InFeedUrlModel;
import com.facebook.cache.common.CacheKey;
import com.facebook.common.references.CloseableReference;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.bitmaps.PlatformBitmapFactory;
import com.facebook.imagepipeline.postprocessors.IterativeBoxBlurPostProcessor;
import com.facebook.imagepipeline.request.Postprocessor;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wP8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1783550wP8 {
    public static final LruCache<String, Bitmap> LIZ = new LruCache<>(3);
    public static final LruCache<String, Bitmap> LIZIZ = new LruCache<>(3);
    public static Bitmap LIZJ;
    public static Bitmap LIZLLL;
    public static boolean LJ;

    public static void LIZ(final Integer num, InFeedUrlModel inFeedUrlModel, final int i, SimpleDraweeView blurIV, C1886380z4z c1886380z4z) {
        Bitmap bitmap;
        List<String> urlList;
        Intrinsics.checkNotNullParameter(blurIV, "blurIV");
        if (!LJ) {
            ImageHelper.LIZIZ(blurIV, inFeedUrlModel, c1886380z4z, null, null, ImageHelper.LJII(2), null);
            return;
        }
        final String str = null;
        if ((inFeedUrlModel != null && (urlList = inFeedUrlModel.getUrlList()) != null && (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList)) != null && str.length() != 0 && (bitmap = LIZIZ.get(str)) != null) || (num != null && num.intValue() == 0 && (bitmap = LIZLLL) != null)) {
            blurIV.getHierarchy().setPlaceholderImage(new BitmapDrawable(blurIV.getResources(), bitmap));
            ImageHelper.LIZIZ(blurIV, inFeedUrlModel, c1886380z4z, null, null, ImageHelper.LJII(2), null);
        } else {
            final IterativeBoxBlurPostProcessor iterativeBoxBlurPostProcessorLJII = ImageHelper.LJII(2);
            ImageHelper.LIZIZ(blurIV, inFeedUrlModel, c1886380z4z, null, null, new Postprocessor() { // from class: X.0wP6
                @Override // com.facebook.imagepipeline.request.Postprocessor
                public final CacheKey getPostprocessorCacheKey() {
                    return iterativeBoxBlurPostProcessorLJII.getPostprocessorCacheKey();
                }

                @Override // com.facebook.imagepipeline.request.Postprocessor
                public final String getName() {
                    String name = iterativeBoxBlurPostProcessorLJII.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    return name;
                }

                @Override // com.facebook.imagepipeline.request.Postprocessor
                public final CloseableReference<Bitmap> process(Bitmap bitmap2, PlatformBitmapFactory platformBitmapFactory) {
                    CloseableReference<Bitmap> closeableReferenceProcess = iterativeBoxBlurPostProcessorLJII.process(bitmap2, platformBitmapFactory);
                    Bitmap bitmap3 = closeableReferenceProcess.get();
                    if (bitmap3 != null) {
                        String str2 = str;
                        int i2 = i;
                        Integer num2 = num;
                        if (C337620D5h.LIZJ(str2) && i2 == 0) {
                            if (num2 != null && num2.intValue() == 0) {
                                LruCache<String, Bitmap> lruCache = C1783550wP8.LIZ;
                                C1783550wP8.LIZLLL = bitmap3.copy(bitmap3.getConfig(), false);
                            }
                            C1783550wP8.LIZIZ.put(str2, bitmap3.copy(bitmap3.getConfig(), false));
                        }
                    }
                    Intrinsics.checkNotNull(closeableReferenceProcess);
                    return closeableReferenceProcess;
                }
            }, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0036 A[PHI: r2 r8
      0x0036: PHI (r2v1 android.graphics.Bitmap) = (r2v0 android.graphics.Bitmap), (r2v3 android.graphics.Bitmap) binds: [B:25:0x005f, B:15:0x0034] A[DONT_GENERATE, DONT_INLINE]
      0x0036: PHI (r8v4 com.facebook.imagepipeline.request.BasePostprocessor) = 
      (r8v2 com.facebook.imagepipeline.request.BasePostprocessor)
      (r8v1 com.facebook.imagepipeline.request.BasePostprocessor)
     binds: [B:25:0x005f, B:15:0x0034] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(final java.lang.Integer r7, com.bytedance.android.shopping.infeed.data.idl.InFeedUrlModel r8, final int r9, com.facebook.drawee.view.SimpleDraweeView r10, X.C1886380z4z r11) {
        /*
            java.lang.String r0 = "view"
            r3 = r10
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            boolean r0 = X.C1783550wP8.LJ
            r5 = r11
            r4 = r8
            if (r0 != 0) goto L15
            r6 = 0
            r7 = r6
            r8 = r6
            r9 = r6
            com.bytedance.android.ec.core.imagex.ImageHelper.LIZIZ(r3, r4, r5, r6, r7, r8, r9)
            return
        L15:
            r8 = 0
            if (r4 == 0) goto L4f
            java.util.List r0 = r4.getUrlList()
            if (r0 == 0) goto L4f
            java.lang.Object r1 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            java.lang.String r1 = (java.lang.String) r1
            if (r1 == 0) goto L50
            int r0 = r1.length()
            if (r0 == 0) goto L50
            android.util.LruCache<java.lang.String, android.graphics.Bitmap> r0 = X.C1783550wP8.LIZ
            java.lang.Object r2 = r0.get(r1)
            android.graphics.Bitmap r2 = (android.graphics.Bitmap) r2
            if (r2 == 0) goto L50
        L36:
            android.graphics.drawable.BitmapDrawable r1 = new android.graphics.drawable.BitmapDrawable
            android.content.res.Resources r0 = r3.getResources()
            r1.<init>(r0, r2)
            com.facebook.drawee.interfaces.DraweeHierarchy r0 = r3.getHierarchy()
            com.facebook.drawee.generic.GenericDraweeHierarchy r0 = (com.facebook.drawee.generic.GenericDraweeHierarchy) r0
            r0.setPlaceholderImage(r1)
        L48:
            r6 = 0
            r7 = r6
            r9 = r6
            com.bytedance.android.ec.core.imagex.ImageHelper.LIZIZ(r3, r4, r5, r6, r7, r8, r9)
            return
        L4f:
            r1 = r8
        L50:
            X.0wP7 r8 = new X.0wP7
            r8.<init>()
            if (r7 == 0) goto L48
            int r0 = r7.intValue()
            if (r0 != 0) goto L48
            android.graphics.Bitmap r2 = X.C1783550wP8.LIZJ
            if (r2 == 0) goto L48
            goto L36
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1783550wP8.LIZIZ(java.lang.Integer, com.bytedance.android.shopping.infeed.data.idl.InFeedUrlModel, int, com.facebook.drawee.view.SimpleDraweeView, X.0z4z):void");
    }
}
