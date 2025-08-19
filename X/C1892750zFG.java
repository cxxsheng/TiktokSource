package X;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import com.facebook.imagepipeline.image.ImageInfo;

/* renamed from: X.0zFG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1892750zFG extends InsetDrawable {
    public ImageInfo a;

    @Override // android.graphics.drawable.InsetDrawable, android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        ImageInfo imageInfo = this.a;
        if (imageInfo != null) {
            return imageInfo.getHeight();
        }
        return super.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.InsetDrawable, android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        ImageInfo imageInfo = this.a;
        if (imageInfo != null) {
            return imageInfo.getWidth();
        }
        return super.getIntrinsicWidth();
    }

    public C1892750zFG(Drawable drawable) {
        super(drawable, 0);
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        return super.setVisible(z, z2);
    }
}
