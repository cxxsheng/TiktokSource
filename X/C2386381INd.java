package X;

import android.view.View;
import android.view.WindowInsets;
import androidx.core.graphics.Insets;
import androidx.core.view.WindowInsetsCompat;

/* renamed from: X.1INd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public class C2386381INd extends C2386401INf {
    public static final WindowInsetsCompat LJIILLIIL = WindowInsetsCompat.toWindowInsetsCompat(WindowInsets.CONSUMED);

    @Override // X.C2386351INa, X.C2386361INb
    public final void LIZLLL(View view) {
    }

    @Override // X.C2386351INa, X.C2386361INb
    public Insets LJI(int i) {
        return Insets.LIZJ(this.LIZJ.getInsets(C21647019gv.LIZ(i)));
    }

    @Override // X.C2386351INa, X.C2386361INb
    public Insets LJII(int i) {
        return Insets.LIZJ(this.LIZJ.getInsetsIgnoringVisibility(C21647019gv.LIZ(i)));
    }

    @Override // X.C2386351INa, X.C2386361INb
    public boolean LJIILLIIL(int i) {
        return this.LIZJ.isVisible(C21647019gv.LIZ(i));
    }

    public C2386381INd(WindowInsetsCompat windowInsetsCompat, WindowInsets windowInsets) {
        super(windowInsetsCompat, windowInsets);
    }

    public C2386381INd(WindowInsetsCompat windowInsetsCompat, C2386381INd c2386381INd) {
        super(windowInsetsCompat, c2386381INd);
    }
}
