package X;

import android.graphics.Bitmap;
import com.facebook.common.logging.FLog;
import com.facebook.imageutils.BitmapUtil;

/* renamed from: X.0zC2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1890750zC2 extends AbstractC1890760zC3<Bitmap> {
    @Override // X.C0FOP
    public int getSize(Bitmap bitmap) {
        return BitmapUtil.getSizeInBytes(bitmap);
    }

    @Override // X.AbstractC1890760zC3, X.C0FOP
    public void put(Bitmap bitmap) {
        if (LIZ(bitmap)) {
            super.put((C1890750zC2) bitmap);
        }
    }

    @Override // X.AbstractC1890760zC3, X.C0FOP
    public Bitmap get(int i) {
        Bitmap bitmap = (Bitmap) super.get(i);
        if (bitmap != null && LIZ(bitmap)) {
            bitmap.eraseColor(0);
            return bitmap;
        }
        return null;
    }

    public static boolean LIZ(Bitmap bitmap) {
        if (bitmap == null) {
            return false;
        }
        if (bitmap.isRecycled()) {
            FLog.wtf("BitmapPoolBackend", "Cannot reuse a recycled bitmap: %s", bitmap);
            return false;
        }
        if (bitmap.isMutable()) {
            return true;
        }
        FLog.wtf("BitmapPoolBackend", "Cannot reuse an immutable bitmap: %s", bitmap);
        return false;
    }
}
