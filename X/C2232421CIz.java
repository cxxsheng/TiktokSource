package X;

import android.R;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.AppCompatDrawableManager;
import androidx.appcompat.widget.TintTypedArray;
import androidx.core.view.ViewCompat;
import androidx.core.widget.ImageViewCompat;

/* renamed from: X.1CIz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2232421CIz {
    public final ImageView LIZ;
    public C1CIO LIZIZ;

    public final void LIZ() {
        Drawable drawable = this.LIZ.getDrawable();
        if (drawable != null) {
            Rect rect = C0XNE.LIZ;
            C1CIO c1cio = this.LIZIZ;
            if (c1cio != null) {
                AppCompatDrawableManager.tintDrawable(drawable, c1cio, this.LIZ.getDrawableState());
            }
        }
    }

    public C2232421CIz(ImageView imageView) {
        this.LIZ = imageView;
    }

    public final void LIZJ(int i) {
        if (i != 0) {
            Drawable drawable = AppCompatResources.getDrawable(this.LIZ.getContext(), i);
            if (drawable != null) {
                Rect rect = C0XNE.LIZ;
            }
            this.LIZ.setImageDrawable(drawable);
        } else {
            this.LIZ.setImageDrawable(null);
        }
        LIZ();
    }

    public final void LIZIZ(AttributeSet attributeSet, int i) {
        Drawable drawable;
        TintTypedArray tintTypedArrayObtainStyledAttributes = TintTypedArray.obtainStyledAttributes(this.LIZ.getContext(), attributeSet, new int[]{R.attr.src, com.ss.android.ugc.aweme.R.attr.srcCompat, com.ss.android.ugc.aweme.R.attr.__res_0x7f040c2a, com.ss.android.ugc.aweme.R.attr.__res_0x7f040c46}, i, 0);
        ImageView imageView = this.LIZ;
        ViewCompat.saveAttributeDataForStyleable(imageView, imageView.getContext(), new int[]{R.attr.src, com.ss.android.ugc.aweme.R.attr.srcCompat, com.ss.android.ugc.aweme.R.attr.__res_0x7f040c2a, com.ss.android.ugc.aweme.R.attr.__res_0x7f040c46}, attributeSet, tintTypedArrayObtainStyledAttributes.LIZIZ, i, 0);
        try {
            if (this.LIZ.getDrawable() == null) {
                int resourceId = tintTypedArrayObtainStyledAttributes.getResourceId(1, -1);
                if (resourceId != -1 && (drawable = AppCompatResources.getDrawable(this.LIZ.getContext(), resourceId)) != null) {
                    this.LIZ.setImageDrawable(drawable);
                    Rect rect = C0XNE.LIZ;
                }
            } else {
                Rect rect2 = C0XNE.LIZ;
            }
            if (tintTypedArrayObtainStyledAttributes.hasValue(2)) {
                ImageViewCompat.setImageTintList(this.LIZ, tintTypedArrayObtainStyledAttributes.getColorStateList(2));
            }
            if (tintTypedArrayObtainStyledAttributes.hasValue(3)) {
                C2219791Bna.LIZLLL(this.LIZ, C0XNE.LIZJ(tintTypedArrayObtainStyledAttributes.getInt(3, -1), null));
            }
        } finally {
            tintTypedArrayObtainStyledAttributes.recycle();
        }
    }
}
