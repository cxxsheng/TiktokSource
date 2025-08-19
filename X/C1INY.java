package X;

import android.os.Build;
import androidx.core.view.WindowInsetsCompat;

/* renamed from: X.1INY, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1INY {
    public final C1INZ LIZ;

    public final WindowInsetsCompat LIZ() {
        return this.LIZ.LIZIZ();
    }

    public C1INY() {
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            this.LIZ = new C2386391INe();
        } else if (i >= 29) {
            this.LIZ = new C1INX();
        } else {
            this.LIZ = new C1INW();
        }
    }

    public C1INY(WindowInsetsCompat windowInsetsCompat) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            this.LIZ = new C2386391INe(windowInsetsCompat);
        } else if (i >= 29) {
            this.LIZ = new C1INX(windowInsetsCompat);
        } else {
            this.LIZ = new C1INW(windowInsetsCompat);
        }
    }
}
