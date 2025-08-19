package X;

import android.graphics.Bitmap;
import com.bytedance.skity.graphics.Image;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XBH, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XBH {
    @JvmStatic
    public static Image LIZ(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        if (bitmap.isRecycled()) {
            return null;
        }
        long jNativeCreateFromBitmap = Image.nativeCreateFromBitmap(bitmap);
        if (jNativeCreateFromBitmap == 0) {
            return null;
        }
        return new Image(jNativeCreateFromBitmap, bitmap.getByteCount());
    }
}
