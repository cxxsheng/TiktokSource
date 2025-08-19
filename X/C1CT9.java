package X;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import androidx.core.view.ViewCompat;
import com.ss.android.widget.slider.ProgressListener;

/* renamed from: X.1CT9, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CT9 implements ProgressListener {
    public final Drawable LIZ;
    public C1CT8 LIZIZ;

    public C1CT9() {
        ColorDrawable colorDrawable = new ColorDrawable(ViewCompat.MEASURED_STATE_MASK);
        this.LIZ = colorDrawable;
        colorDrawable.setAlpha((int) ((0.5d - 0.0f) * 255.0d));
    }

    @Override // com.ss.android.widget.slider.ProgressListener
    public final void LIZ(float f, int i) {
        C1CT6 c1ct6;
        C1CT8 c1ct8 = this.LIZIZ;
        if (c1ct8 != null && (c1ct6 = c1ct8.LJFF) != null && c1ct6.getUndergroundView() != null) {
            this.LIZIZ.LJFF.getUndergroundView().invalidate();
        }
        this.LIZ.setAlpha((int) ((0.5d - (f * 0.5f)) * 255.0d));
    }
}
