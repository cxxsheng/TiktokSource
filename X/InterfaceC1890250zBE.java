package X;

import android.graphics.Bitmap;
import com.facebook.common.references.CloseableReference;
import com.facebook.imageformat.ImageFormat;

/* renamed from: X.0zBE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public interface InterfaceC1890250zBE {
    CloseableReference<Bitmap> getCachedBitmap(int i, ImageFormat imageFormat, boolean z);

    void onIntermediateResult(int i, Bitmap bitmap);
}
