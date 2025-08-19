package X;

import android.view.DisplayCutout;
import android.view.WindowInsets;
import androidx.core.view.WindowInsetsCompat;
import java.util.Objects;

/* renamed from: X.1INc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public class C2386371INc extends C2386411INg {
    @Override // X.C2386361INb
    public int hashCode() {
        return this.LIZJ.hashCode();
    }

    @Override // X.C2386361INb
    public WindowInsetsCompat LIZ() {
        return WindowInsetsCompat.toWindowInsetsCompat(this.LIZJ.consumeDisplayCutout());
    }

    @Override // X.C2386361INb
    public C1CFC LJFF() {
        DisplayCutout displayCutout = this.LIZJ.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new C1CFC(displayCutout);
    }

    @Override // X.C2386351INa, X.C2386361INb
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2386371INc)) {
            return false;
        }
        C2386351INa c2386351INa = (C2386351INa) obj;
        if (Objects.equals(this.LIZJ, c2386351INa.LIZJ) && Objects.equals(this.LJI, c2386351INa.LJI)) {
            return true;
        }
        return false;
    }

    public C2386371INc(WindowInsetsCompat windowInsetsCompat, WindowInsets windowInsets) {
        super(windowInsetsCompat, windowInsets);
    }

    public C2386371INc(WindowInsetsCompat windowInsetsCompat, C2386371INc c2386371INc) {
        super(windowInsetsCompat, c2386371INc);
    }
}
