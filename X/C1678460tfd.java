package X;

import android.widget.ImageView;
import androidx.palette.graphics.Palette;
import androidx.palette.graphics.Target;

/* renamed from: X.0tfd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1678460tfd implements InterfaceC1678510tfi {
    public final /* synthetic */ C1708606fp LIZ;

    public C1678460tfd(C1708606fp c1708606fp) {
        this.LIZ = c1708606fp;
    }

    @Override // X.InterfaceC1678510tfi
    public final void LIZ(Palette palette) {
        int rgb;
        Palette.Swatch swatchForTarget;
        ImageView imageView = this.LIZ.s;
        if (imageView != null) {
            if (palette != null && (swatchForTarget = palette.getSwatchForTarget(Target.LJI)) != null) {
                rgb = swatchForTarget.getRgb();
            } else {
                rgb = 0;
            }
            imageView.setBackgroundColor(rgb);
        }
    }
}
