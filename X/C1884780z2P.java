package X;

import android.content.res.Resources;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.facebook.imagepipeline.drawable.DrawableFactory;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.image.CloseableStaticBitmap;

/* renamed from: X.0z2P, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1884780z2P implements DrawableFactory {
    public final Resources LIZ;
    public final DrawableFactory LIZIZ;

    @Override // com.facebook.imagepipeline.drawable.DrawableFactory
    public final boolean supportsImageType(CloseableImage closeableImage) {
        return true;
    }

    @Override // com.facebook.imagepipeline.drawable.DrawableFactory
    public final Drawable createDrawable(CloseableImage closeableImage) {
        boolean z;
        try {
            if (C2399681Iq3.isTracing()) {
                C2399681Iq3.beginSection("DefaultDrawableFactory#createDrawable");
            }
            if (closeableImage instanceof CloseableStaticBitmap) {
                CloseableStaticBitmap closeableStaticBitmap = (CloseableStaticBitmap) closeableImage;
                BitmapDrawable bitmapDrawable = new BitmapDrawable(this.LIZ, closeableStaticBitmap.getUnderlyingBitmap());
                boolean z2 = true;
                if (closeableStaticBitmap.getRotationAngle() != 0 && closeableStaticBitmap.getRotationAngle() != -1) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    if (closeableStaticBitmap.getExifOrientation() == 1 || closeableStaticBitmap.getExifOrientation() == 0) {
                        z2 = false;
                    }
                    if (!z2) {
                        return bitmapDrawable;
                    }
                }
                C1892290zEW c1892290zEW = new C1892290zEW(bitmapDrawable, closeableStaticBitmap.getRotationAngle(), closeableStaticBitmap.getExifOrientation());
                if (C2399681Iq3.isTracing()) {
                    C2399681Iq3.endSection();
                }
                return c1892290zEW;
            }
            DrawableFactory drawableFactory = this.LIZIZ;
            if (drawableFactory != null && drawableFactory.supportsImageType(closeableImage)) {
                Drawable drawableCreateDrawable = this.LIZIZ.createDrawable(closeableImage);
                if (C2399681Iq3.isTracing()) {
                    C2399681Iq3.endSection();
                }
                return drawableCreateDrawable;
            }
            if (C2399681Iq3.isTracing()) {
                C2399681Iq3.endSection();
                return null;
            }
            return null;
        } finally {
            if (C2399681Iq3.isTracing()) {
                C2399681Iq3.endSection();
            }
        }
    }

    public C1884780z2P(Resources resources, DrawableFactory drawableFactory) {
        this.LIZ = resources;
        this.LIZIZ = drawableFactory;
    }

    @Override // com.facebook.imagepipeline.drawable.DrawableFactory
    public final Drawable createDrawable(CloseableImage closeableImage, Drawable drawable) {
        try {
            if (C2399681Iq3.isTracing()) {
                C2399681Iq3.beginSection("DefaultDrawableFactory#createDrawable");
            }
            if (closeableImage instanceof CloseableStaticBitmap) {
                return createDrawable(closeableImage);
            }
            DrawableFactory drawableFactory = this.LIZIZ;
            if (drawableFactory != null && drawableFactory.supportsImageType(closeableImage)) {
                Drawable drawableCreateDrawable = this.LIZIZ.createDrawable(closeableImage, drawable);
                if (C2399681Iq3.isTracing()) {
                    C2399681Iq3.endSection();
                }
                return drawableCreateDrawable;
            }
            if (C2399681Iq3.isTracing()) {
                C2399681Iq3.endSection();
                return null;
            }
            return null;
        } finally {
            if (C2399681Iq3.isTracing()) {
                C2399681Iq3.endSection();
            }
        }
    }
}
