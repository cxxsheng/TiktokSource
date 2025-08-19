package X;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import com.GlobalProxyLancet;
import com.facebook.common.references.CloseableReference;
import com.facebook.common.references.ResourceReleaser;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wEO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1776890wEO {
    public static final C1776890wEO LIZ = new C1776890wEO();

    public static CloseableReference LIZ(int i, int i2, Bitmap.Config config) {
        Intrinsics.checkNotNullParameter(config, "config");
        final Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        CloseableReference closeableReferenceOf = CloseableReference.of(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, new ResourceReleaser() { // from class: X.0wEM
            @Override // com.facebook.common.references.ResourceReleaser
            public final void release(Object obj) {
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.recycle();
            }
        });
        Intrinsics.checkNotNullExpressionValue(closeableReferenceOf, "run(...)");
        return closeableReferenceOf;
    }

    public static CloseableReference LIZIZ(Bitmap source, int i, int i2, Matrix matrix) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(matrix, "matrix");
        final Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(source, 0, 0, i, i2, matrix, true);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        CloseableReference closeableReferenceOf = CloseableReference.of(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, new ResourceReleaser() { // from class: X.0wEN
            @Override // com.facebook.common.references.ResourceReleaser
            public final void release(Object obj) {
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.recycle();
            }
        });
        Intrinsics.checkNotNullExpressionValue(closeableReferenceOf, "run(...)");
        return closeableReferenceOf;
    }
}
