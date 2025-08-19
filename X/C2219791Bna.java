package X;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.widget.ImageView;

/* renamed from: X.1Bna, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public class C2219791Bna {
    public static ColorStateList LIZ(ImageView imageView) {
        return imageView.getImageTintList();
    }

    public static PorterDuff.Mode LIZIZ(ImageView imageView) {
        return imageView.getImageTintMode();
    }

    public static void LIZJ(ImageView imageView, ColorStateList colorStateList) {
        imageView.setImageTintList(colorStateList);
    }

    public static void LIZLLL(ImageView imageView, PorterDuff.Mode mode) {
        imageView.setImageTintMode(mode);
    }
}
