package X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import com.bytedance.lighten.core.listener.BitmapSupplier;
import com.bytedance.lighten.core.listener.IBitmapFactory;
import com.bytedance.lighten.core.listener.ITransform;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wCj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1775860wCj implements ITransform {
    public final ITransform LIZ;
    public final Paint LIZIZ = new Paint();

    @Override // com.bytedance.lighten.core.listener.ITransform
    public final String getKey() {
        String key;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("top_bottom_black_transform");
        ITransform iTransform = this.LIZ;
        if (iTransform == null || (key = iTransform.getKey()) == null) {
            key = "";
        }
        sb.append(key);
        return StringBuilderCache.release(sb);
    }

    public C1775860wCj(ITransform iTransform) {
        this.LIZ = iTransform;
    }

    @Override // com.bytedance.lighten.core.listener.ITransform
    public final BitmapSupplier transform(Bitmap srcBitmap, IBitmapFactory factory) {
        int i;
        int i2;
        BitmapSupplier bitmapSupplierTransform;
        Bitmap bitmap;
        Intrinsics.checkNotNullParameter(srcBitmap, "srcBitmap");
        Intrinsics.checkNotNullParameter(factory, "factory");
        ITransform iTransform = this.LIZ;
        if (iTransform != null && (bitmapSupplierTransform = iTransform.transform(srcBitmap, factory)) != null && (bitmap = bitmapSupplierTransform.getBitmap()) != null) {
            srcBitmap = bitmap;
        }
        int width = srcBitmap.getWidth();
        int height = srcBitmap.getHeight();
        if (width > height) {
            i2 = (width - height) / 2;
            i = width;
        } else {
            i = height;
            i2 = 0;
        }
        BitmapSupplier bitmapSupplierLIZ = factory.LIZ(width, i, Bitmap.Config.RGB_565);
        new Canvas(bitmapSupplierLIZ.getBitmap()).drawBitmap(srcBitmap, new Rect(0, 0, width, height), new Rect(0, i2, width, height + i2), this.LIZIZ);
        return bitmapSupplierLIZ;
    }
}
