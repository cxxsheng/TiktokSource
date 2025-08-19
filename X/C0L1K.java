package X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.listener.BitmapSupplier;
import com.bytedance.lighten.core.listener.IBitmapFactory;
import com.bytedance.lighten.core.listener.ITransform;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0L1K, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0L1K implements ITransform {
    public final int LIZ;
    public final Bitmap.Config LIZIZ;

    @Override // com.bytedance.lighten.core.listener.ITransform
    public final String getKey() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append("DegreeBitmapRotateTransform");
        return StringBuilderCache.release(sb);
    }

    public C0L1K(int i, Bitmap.Config bitmapConfig) {
        Intrinsics.checkNotNullParameter(bitmapConfig, "bitmapConfig");
        this.LIZ = i;
        this.LIZIZ = bitmapConfig;
    }

    @Override // com.bytedance.lighten.core.listener.ITransform
    public final BitmapSupplier transform(Bitmap srcBitmap, IBitmapFactory factory) {
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(srcBitmap, "srcBitmap");
        Intrinsics.checkNotNullParameter(factory, "factory");
        int width = srcBitmap.getWidth();
        int height = srcBitmap.getHeight();
        int i3 = this.LIZ;
        if (i3 != 90 && i3 != 270) {
            i = width;
        } else {
            i = height;
        }
        if (i3 != 90 && i3 != 270) {
            i2 = height;
        } else {
            i2 = width;
        }
        BitmapSupplier bitmapSupplierLIZ = factory.LIZ(i, i2, this.LIZIZ);
        Canvas canvas = new Canvas(bitmapSupplierLIZ.getBitmap());
        Matrix matrix = new Matrix();
        matrix.postRotate(this.LIZ);
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(srcBitmap, 0, 0, width, height, matrix, true);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        canvas.drawBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, 0.0f, 0.0f, (Paint) null);
        Intrinsics.checkNotNull(bitmapSupplierLIZ);
        return bitmapSupplierLIZ;
    }
}
