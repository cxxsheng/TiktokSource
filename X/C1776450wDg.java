package X;

import android.graphics.Bitmap;
import com.bytedance.lighten.core.listener.BitmapSupplier;
import com.facebook.common.references.CloseableReference;

/* renamed from: X.0wDg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class C1776450wDg implements BitmapSupplier {
    public final CloseableReference<Bitmap> LIZ;

    @Override // com.bytedance.lighten.core.listener.BitmapSupplier
    public final Bitmap getBitmap() {
        return this.LIZ.get();
    }

    public C1776450wDg(CloseableReference<Bitmap> closeableReference) {
        this.LIZ = closeableReference;
    }
}
