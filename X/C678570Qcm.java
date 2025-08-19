package X;

import android.graphics.Bitmap;
import android.net.Uri;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.facebook.imagepipeline.common.ImageDecodeOptions;
import com.facebook.imagepipeline.common.ImageDecodeOptionsBuilder;
import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.ugc.aweme.property.EnableRecordEffectIconOpti;
import com.ss.android.ugc.aweme.shortvideo.util.performance.EffectIconPrefetchTask;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0Qcm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C678570Qcm {
    public static Keva LIZJ() {
        return EffectIconPrefetchTask.LIZJ.getValue();
    }

    public static Triple LIZ() {
        return new Triple(LIZJ().getString("ICON_URL_KEY", null), LIZJ().getString("ICON_NAME_KEY", null), LIZJ().getString("ICON_ID_KEY", null));
    }

    public static Pair LJ(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        Uri uri = Uri.parse(url);
        String string = LIZJ().getString("ICON_URL_KEY", null);
        if (string == null) {
            return new Pair(uri, Boolean.FALSE);
        }
        Uri uri2 = Uri.parse(string);
        if (Intrinsics.areEqual(uri.getPath(), uri2.getPath())) {
            return new Pair(uri2, Boolean.TRUE);
        }
        return new Pair(uri, Boolean.FALSE);
    }

    public static ImageRequest LIZIZ(Uri iconUri) {
        Intrinsics.checkNotNullParameter(iconUri, "iconUri");
        ImageDecodeOptionsBuilder imageDecodeOptionsBuilderNewBuilder = ImageDecodeOptions.newBuilder();
        imageDecodeOptionsBuilderNewBuilder.setBitmapConfig(Bitmap.Config.RGB_565);
        if (!EnableRecordEffectIconOpti.LJIIIIZZ) {
            imageDecodeOptionsBuilderNewBuilder.setForceStaticImage(true);
        }
        ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(iconUri);
        float f = 50;
        imageRequestBuilderNewBuilderWithSource.setResizeOptions(new ResizeOptions(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
        imageRequestBuilderNewBuilderWithSource.setRequestPriority(Priority.HIGH);
        imageRequestBuilderNewBuilderWithSource.setImageDecodeOptions(imageDecodeOptionsBuilderNewBuilder.build());
        imageRequestBuilderNewBuilderWithSource.setMimeType("image/");
        ImageRequest imageRequestBuild = imageRequestBuilderNewBuilderWithSource.build();
        Intrinsics.checkNotNullExpressionValue(imageRequestBuild, "build(...)");
        return imageRequestBuild;
    }

    public static void LIZLLL(String url, String name, String id) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(id, "id");
        LIZJ().storeString("ICON_URL_KEY", url);
        LIZJ().storeString("ICON_NAME_KEY", name);
        LIZJ().storeString("ICON_ID_KEY", id);
        LIZJ().storeLong("SAVE_TIME_KEY", System.currentTimeMillis());
    }
}
