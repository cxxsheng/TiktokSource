package X;

import android.app.Activity;
import com.ss.android.widget.slider.ProgressListener;

/* renamed from: X.0jmX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1298340jmX implements ProgressListener {
    public final Activity LIZ;

    public C1298340jmX(Activity activity) {
        this.LIZ = activity;
    }

    @Override // com.ss.android.widget.slider.ProgressListener
    public final void LIZ(float f, int i) {
        if (i == 5 || i == 8) {
            this.LIZ.getWindow().setStatusBarColor(0);
            if (!this.LIZ.isFinishing()) {
                this.LIZ.finish();
            }
            this.LIZ.overridePendingTransition(0, 0);
        }
    }
}
