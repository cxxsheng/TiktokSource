package X;

import android.content.Context;
import android.graphics.Point;
import android.net.Uri;
import com.bytedance.android.ec.core.imagex.ImageExperiments;
import com.bytedance.android.ec.core.imagex.ImageExtensionsKt;
import com.bytedance.android.ec.core.imagex.ImageSettings;
import com.bytedance.android.ec.hybrid.ui.ECImageCustomDiskCacheHelper;
import com.bytedance.android.ec.model.ECImageLoadConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.imagepipeline.common.ImageDecodeOptions;
import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.lynx.tasm.ui.image.helper.ImageSource;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0z4o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1886270z4o {
    public static final void LIZ(C1886380z4z callerContext) {
        C1886280z4p c1886280z4p;
        Intrinsics.checkNotNullParameter(callerContext, "callerContext");
        if ((callerContext instanceof C1886280z4p) && (c1886280z4p = (C1886280z4p) callerContext) != null) {
            c1886280z4p.LJIIIIZZ();
        }
    }

    public static final ImageSource LIZJ(Context context, ImageSource imageSource, Object obj) {
        if (context != null && imageSource != null && imageSource.getSource() != null && (obj instanceof C1886380z4z)) {
            Uri uri = imageSource.getUri();
            Intrinsics.checkNotNullExpressionValue(uri, "getUri(...)");
            return new ImageSource(context, ImageExtensionsKt.LIZ(uri).toString());
        }
        return imageSource;
    }

    public static final void LIZIZ(ImageRequestBuilder imageRequestBuilder, Uri uri, Object obj, boolean z) {
        Priority requestPriority;
        C1886280z4p c1886280z4p;
        if (imageRequestBuilder != null && (obj instanceof C1886380z4z)) {
            ImageExperiments imageExperiments = ImageExperiments.LIZ;
            C1886380z4z c1886380z4z = (C1886380z4z) obj;
            String str = c1886380z4z.LIZ;
            String str2 = c1886380z4z.LIZIZ;
            String strValueOf = String.valueOf(uri);
            imageExperiments.getClass();
            if (ImageExperiments.LIZJ(str, str2, strValueOf)) {
                requestPriority = Priority.IMMEDIATE;
            } else {
                ImageSettings.INSTANCE.getClass();
                requestPriority = (Priority) ImageSettings.LJIIL.getValue();
            }
            if ((obj instanceof C1886280z4p) && (c1886280z4p = (C1886280z4p) obj) != null) {
                Intrinsics.checkNotNullParameter(requestPriority, "requestPriority");
                c1886280z4p.LJIIL = Integer.valueOf(requestPriority.ordinal());
            }
            imageRequestBuilder.setRequestPriority(requestPriority);
            if (z) {
                String strValueOf2 = String.valueOf(uri);
                InterfaceC1886640z5P interfaceC1886640z5PLIZJ = C1884720z2J.LIZJ(c1886380z4z);
                ImageDecodeOptions imageDecodeOptions = imageRequestBuilder.getImageDecodeOptions();
                Intrinsics.checkNotNullExpressionValue(imageDecodeOptions, "getImageDecodeOptions(...)");
                C1886650z5Q.LIZ(strValueOf2, interfaceC1886640z5PLIZJ, imageDecodeOptions);
            }
            Lazy lazy = ECImageCustomDiskCacheHelper.LIZ;
            String strLIZ = ECImageCustomDiskCacheHelper.LIZ(c1886380z4z.LIZ, c1886380z4z.LIZIZ, String.valueOf(uri));
            if (strLIZ != null && !StringsKt__StringsKt.isBlank(strLIZ)) {
                imageRequestBuilder.setCacheChoice(ImageRequest.CacheChoice.CUSTOM);
                imageRequestBuilder.setCustomCacheName(strLIZ);
            }
        }
    }

    public static final String LIZLLL(Context context, int i, int i2, String url, C1886380z4z callerContext, ECImageLoadConfig eCImageLoadConfig) {
        C1886280z4p c1886280z4p;
        C1886280z4p c1886280z4p2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(callerContext, "callerContext");
        KProperty<Object>[] kPropertyArr = ImageExtensionsKt.LIZ;
        callerContext.getClass();
        callerContext.LIZLLL = "lynx_new";
        callerContext.LJ("width", Integer.valueOf(i));
        callerContext.LJ("height", Integer.valueOf(i2));
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i);
        sb.append('*');
        sb.append(i2);
        callerContext.LJ("image-size", StringBuilderCache.release(sb));
        if ((callerContext instanceof C1886280z4p) && (c1886280z4p2 = (C1886280z4p) callerContext) != null) {
            c1886280z4p2.LJIJJLI(context);
            if (i > 0 && i2 > 0) {
                c1886280z4p2.LJIIJ = new Point(i, i2);
            }
        }
        ResizeOptions resizeOptionsLJII = ImageExtensionsKt.LJII(Integer.valueOf(i), Integer.valueOf(i2));
        if ((callerContext instanceof C1886280z4p) && (c1886280z4p = (C1886280z4p) callerContext) != null) {
            c1886280z4p.LJIL();
            c1886280z4p.LJJ(resizeOptionsLJII);
        }
        return (String) CollectionsKt___CollectionsKt.firstOrNull((List) C1886290z4q.LIZ(ImageExtensionsKt.LJIIJ(), CollectionsKt__CollectionsJVMKt.listOf(url), resizeOptionsLJII, callerContext, eCImageLoadConfig));
    }
}
