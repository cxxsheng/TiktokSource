package X;

import android.graphics.Bitmap;
import com.bytedance.lighten.core.listener.BitmapSupplier;
import com.facebook.common.references.CloseableReference;

/* renamed from: X.0wDP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1776280wDP implements BitmapSupplier {
    public final CloseableReference<Bitmap> LIZ;

    @Override // com.bytedance.lighten.core.listener.BitmapSupplier
    public final Bitmap getBitmap() {
        return this.LIZ.get();
    }

    public C1776280wDP(CloseableReference<Bitmap> closeableReference) {
        this.LIZ = closeableReference;
    }
}
