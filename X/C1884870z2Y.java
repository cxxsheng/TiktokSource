package X;

import android.graphics.drawable.Drawable;
import com.facebook.imagepipeline.image.CloseableImage;

/* renamed from: X.0z2Y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1884870z2Y extends CloseableImage {
    public Drawable a;

    @Override // com.facebook.imagepipeline.image.CloseableImage, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.a = null;
    }

    @Override // com.facebook.imagepipeline.image.ImageInfo
    public int getImageCount() {
        return 1;
    }

    @Override // com.facebook.imagepipeline.image.CloseableImage
    public int getSizeInBytes() {
        return 0;
    }

    public Drawable getUnderlyingDrawable() {
        return this.a;
    }

    @Override // com.facebook.imagepipeline.image.CloseableImage
    public boolean isClosed() {
        if (this.a == null) {
            return true;
        }
        return false;
    }

    @Override // com.facebook.imagepipeline.image.ImageInfo
    public int getHeight() {
        Drawable drawable = this.a;
        if (drawable == null) {
            return 0;
        }
        return Math.max(0, drawable.getIntrinsicHeight());
    }

    @Override // com.facebook.imagepipeline.image.ImageInfo
    public int getWidth() {
        Drawable drawable = this.a;
        if (drawable == null) {
            return 0;
        }
        return Math.max(0, drawable.getIntrinsicWidth());
    }

    public C1884870z2Y(Drawable drawable) {
        this.a = drawable;
    }
}
