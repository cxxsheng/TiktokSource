package X;

import android.graphics.Bitmap;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.imageformat.ImageFormat;
import com.facebook.imagepipeline.common.ImageDecodeOptions;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0z5Q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1886650z5Q {
    public static C1886660z5R LIZ;

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0z5R, X.0zCW] */
    public static void LIZ(String url, InterfaceC1886640z5P interfaceC1886640z5P, ImageDecodeOptions imageDecodeOptions) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(imageDecodeOptions, "imageDecodeOptions");
        if (interfaceC1886640z5P != null) {
            if (!Intrinsics.areEqual(interfaceC1886640z5P.getQuery().LIZIZ("ec_rgb565"), ProfileManager.VERSION)) {
                return;
            }
        } else if (!StringsKt__StringsKt.contains$default((CharSequence) url, (CharSequence) "ec_rgb565=1", false, 2, (Object) null)) {
            return;
        }
        imageDecodeOptions.isSelectBitmapConfig = false;
        C1886660z5R c1886660z5R = LIZ;
        if (c1886660z5R != null && c1886660z5R == AbstractC1891050zCW.getStrategy()) {
            return;
        }
        final AbstractC1891050zCW strategy = AbstractC1891050zCW.getStrategy();
        if (strategy == null) {
            strategy = AbstractC1891050zCW.DEFAULT;
        }
        ?? r0 = new AbstractC1891050zCW() { // from class: X.0z5R
            @Override // X.AbstractC1891050zCW
            public final Bitmap.Config getBitmapConfig(String str, int i, int i2, int i3, int i4, boolean z, ImageFormat imageFormat) {
                boolean z2 = false;
                try {
                    Uri uri = Uri.parse(str);
                    if (Intrinsics.areEqual(uri.getQueryParameter("from_ec_image_loaded"), ProfileManager.VERSION)) {
                        if (Intrinsics.areEqual(uri.getQueryParameter("ec_rgb565"), ProfileManager.VERSION)) {
                            z2 = true;
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.e.co.ima2.op.DecodeRGB565ConfigHelper$setRGB565Strategy$2", "getBitmapConfig", "java/lang/Exception", ProfileManager.VERSION);
                }
                if (z2) {
                    Bitmap.Config bitmapConfig = AbstractC1891050zCW.MEMORY_AT_LEAST.getBitmapConfig(str, i, i2, i3, i4, z, imageFormat);
                    Intrinsics.checkNotNull(bitmapConfig);
                    return bitmapConfig;
                }
                Bitmap.Config bitmapConfig2 = strategy.getBitmapConfig(str, i, i2, i3, i4, z, imageFormat);
                Intrinsics.checkNotNull(bitmapConfig2);
                return bitmapConfig2;
            }
        };
        LIZ = r0;
        AbstractC1891050zCW.setStrategy(r0);
        C1889150z9S.setOptRgbaForPostProcessor(true);
        C1888670z8g.setEnableOOMHeif(true);
    }
}
