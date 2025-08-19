package androidx.core.view;

import X.C0HKO;
import X.C1CFC;
import X.C1INY;
import X.C2386351INa;
import X.C2386361INb;
import X.C2386371INc;
import X.C2386381INd;
import X.C2386401INf;
import X.C2386411INg;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import androidx.core.graphics.Insets;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes49.dex */
public class WindowInsetsCompat {
    public static final WindowInsetsCompat CONSUMED;
    public final C2386361INb mImpl;

    public WindowInsetsCompat consumeDisplayCutout() {
        return this.mImpl.LIZ();
    }

    public WindowInsetsCompat consumeStableInsets() {
        return this.mImpl.LIZIZ();
    }

    public WindowInsetsCompat consumeSystemWindowInsets() {
        return this.mImpl.LIZJ();
    }

    public C1CFC getDisplayCutout() {
        return this.mImpl.LJFF();
    }

    public Insets getMandatorySystemGestureInsets() {
        return this.mImpl.LJIIIIZZ();
    }

    public Insets getStableInsets() {
        return this.mImpl.LJIIIZ();
    }

    public Insets getSystemGestureInsets() {
        return this.mImpl.LJIIJ();
    }

    public Insets getSystemWindowInsets() {
        return this.mImpl.LJIIJJI();
    }

    public Insets getTappableElementInsets() {
        return this.mImpl.LJIIL();
    }

    public boolean isConsumed() {
        return this.mImpl.LJIILJJIL();
    }

    public boolean isRound() {
        return this.mImpl.LJIILL();
    }

    static {
        if (Build.VERSION.SDK_INT >= 30) {
            CONSUMED = C2386381INd.LJIILLIIL;
        } else {
            CONSUMED = C2386361INb.LIZIZ;
        }
    }

    public int getStableInsetBottom() {
        return this.mImpl.LJIIIZ().bottom;
    }

    public int getStableInsetLeft() {
        return this.mImpl.LJIIIZ().left;
    }

    public int getStableInsetRight() {
        return this.mImpl.LJIIIZ().right;
    }

    public int getStableInsetTop() {
        return this.mImpl.LJIIIZ().top;
    }

    public int getSystemWindowInsetBottom() {
        return this.mImpl.LJIIJJI().bottom;
    }

    public int getSystemWindowInsetLeft() {
        return this.mImpl.LJIIJJI().left;
    }

    public int getSystemWindowInsetRight() {
        return this.mImpl.LJIIJJI().right;
    }

    public int getSystemWindowInsetTop() {
        return this.mImpl.LJIIJJI().top;
    }

    public boolean hasStableInsets() {
        return !this.mImpl.LJIIIZ().equals(Insets.LIZ);
    }

    public boolean hasSystemWindowInsets() {
        return !this.mImpl.LJIIJJI().equals(Insets.LIZ);
    }

    public int hashCode() {
        C2386361INb c2386361INb = this.mImpl;
        if (c2386361INb == null) {
            return 0;
        }
        return c2386361INb.hashCode();
    }

    public WindowInsets toWindowInsets() {
        C2386361INb c2386361INb = this.mImpl;
        if (c2386361INb instanceof C2386351INa) {
            return ((C2386351INa) c2386361INb).LIZJ;
        }
        return null;
    }

    public boolean hasInsets() {
        Insets insets = getInsets(-1);
        Insets insets2 = Insets.LIZ;
        if (insets.equals(insets2) && getInsetsIgnoringVisibility((-1) ^ Type.ime()).equals(insets2) && getDisplayCutout() == null) {
            return false;
        }
        return true;
    }

    public static WindowInsetsCompat toWindowInsetsCompat(WindowInsets windowInsets) {
        return toWindowInsetsCompat(windowInsets, null);
    }

    public void copyRootViewBounds(View view) {
        this.mImpl.LIZLLL(view);
    }

    public Insets getInsets(int i) {
        return this.mImpl.LJI(i);
    }

    public Insets getInsetsIgnoringVisibility(int i) {
        return this.mImpl.LJII(i);
    }

    public boolean isVisible(int i) {
        return this.mImpl.LJIILLIIL(i);
    }

    public void setOverriddenInsets(Insets[] insetsArr) {
        this.mImpl.LJIIZILJ(insetsArr);
    }

    public void setRootViewData(Insets insets) {
        this.mImpl.LJIJ(insets);
    }

    public void setRootWindowInsets(WindowInsetsCompat windowInsetsCompat) {
        this.mImpl.LJIJI(windowInsetsCompat);
    }

    public void setStableInsets(Insets insets) {
        this.mImpl.LJIJJ(insets);
    }

    public WindowInsetsCompat inset(Insets insets) {
        return inset(insets.left, insets.top, insets.right, insets.bottom);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WindowInsetsCompat)) {
            return false;
        }
        return C0HKO.LIZ(this.mImpl, ((WindowInsetsCompat) obj).mImpl);
    }

    public WindowInsetsCompat(WindowInsets windowInsets) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            this.mImpl = new C2386381INd(this, windowInsets);
            return;
        }
        if (i >= 29) {
            this.mImpl = new C2386401INf(this, windowInsets);
        } else if (i >= 28) {
            this.mImpl = new C2386371INc(this, windowInsets);
        } else {
            this.mImpl = new C2386411INg(this, windowInsets);
        }
    }

    public WindowInsetsCompat replaceSystemWindowInsets(Rect rect) {
        C1INY c1iny = new C1INY(this);
        c1iny.LIZ.LJI(Insets.of(rect));
        return c1iny.LIZ();
    }

    /* loaded from: classes54.dex */
    public static final class Type {
        public static int ime() {
            return 8;
        }

        public static int navigationBars() {
            return 2;
        }

        public static int statusBars() {
            return 1;
        }

        public static int systemBars() {
            return 7;
        }

        public static int LIZ(int i) {
            if (i != 1) {
                if (i == 2) {
                    return 1;
                }
                if (i == 4) {
                    return 2;
                }
                if (i != 8) {
                    if (i == 16) {
                        return 4;
                    }
                    if (i != 32) {
                        if (i != 64) {
                            if (i != 128) {
                                if (i == 256) {
                                    return 8;
                                }
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("type needs to be >= FIRST and <= LAST, type=");
                                sb.append(i);
                                throw new IllegalArgumentException(StringBuilderCache.release(sb));
                            }
                            return 7;
                        }
                        return 6;
                    }
                    return 5;
                }
                return 3;
            }
            return 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public WindowInsetsCompat(androidx.core.view.WindowInsetsCompat r4) {
        /*
            r3 = this;
            r3.<init>()
            if (r4 == 0) goto L6b
            X.1INb r2 = r4.mImpl
            int r1 = android.os.Build.VERSION.SDK_INT
            r0 = 30
            if (r1 < r0) goto L1f
            boolean r0 = r2 instanceof X.C2386381INd
            if (r0 == 0) goto L36
            X.1INd r1 = new X.1INd
            r0 = r2
            X.1INd r0 = (X.C2386381INd) r0
            r1.<init>(r3, r0)
            r3.mImpl = r1
        L1b:
            r2.LJ(r3)
            return
        L1f:
            r0 = 29
            if (r1 >= r0) goto L36
            r0 = 28
            if (r1 < r0) goto L45
        L27:
            boolean r0 = r2 instanceof X.C2386371INc
            if (r0 == 0) goto L45
            X.1INc r1 = new X.1INc
            r0 = r2
            X.1INc r0 = (X.C2386371INc) r0
            r1.<init>(r3, r0)
            r3.mImpl = r1
            goto L1b
        L36:
            boolean r0 = r2 instanceof X.C2386401INf
            if (r0 == 0) goto L27
            X.1INf r1 = new X.1INf
            r0 = r2
            X.1INf r0 = (X.C2386401INf) r0
            r1.<init>(r3, r0)
            r3.mImpl = r1
            goto L1b
        L45:
            boolean r0 = r2 instanceof X.C2386411INg
            if (r0 == 0) goto L54
            X.1INg r1 = new X.1INg
            r0 = r2
            X.1INg r0 = (X.C2386411INg) r0
            r1.<init>(r3, r0)
            r3.mImpl = r1
            goto L1b
        L54:
            boolean r0 = r2 instanceof X.C2386351INa
            if (r0 == 0) goto L63
            X.1INa r1 = new X.1INa
            r0 = r2
            X.1INa r0 = (X.C2386351INa) r0
            r1.<init>(r3, r0)
            r3.mImpl = r1
            goto L1b
        L63:
            X.1INb r0 = new X.1INb
            r0.<init>(r3)
            r3.mImpl = r0
            goto L1b
        L6b:
            X.1INb r0 = new X.1INb
            r0.<init>(r3)
            r3.mImpl = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.WindowInsetsCompat.<init>(androidx.core.view.WindowInsetsCompat):void");
    }

    public static WindowInsetsCompat toWindowInsetsCompat(WindowInsets windowInsets, View view) {
        windowInsets.getClass();
        WindowInsetsCompat windowInsetsCompat = new WindowInsetsCompat(windowInsets);
        if (view != null && ViewCompat.isAttachedToWindow(view)) {
            windowInsetsCompat.setRootWindowInsets(ViewCompat.getRootWindowInsets(view));
            windowInsetsCompat.copyRootViewBounds(view.getRootView());
        }
        return windowInsetsCompat;
    }

    public WindowInsetsCompat inset(int i, int i2, int i3, int i4) {
        return this.mImpl.LJIILIIL(i, i2, i3, i4);
    }

    public WindowInsetsCompat replaceSystemWindowInsets(int i, int i2, int i3, int i4) {
        C1INY c1iny = new C1INY(this);
        c1iny.LIZ.LJI(Insets.LIZIZ(i, i2, i3, i4));
        return c1iny.LIZ();
    }

    public static Insets insetInsets(Insets insets, int i, int i2, int i3, int i4) {
        int iMax = Math.max(0, insets.left - i);
        int iMax2 = Math.max(0, insets.top - i2);
        int iMax3 = Math.max(0, insets.right - i3);
        int iMax4 = Math.max(0, insets.bottom - i4);
        if (iMax == i && iMax2 == i2 && iMax3 == i3 && iMax4 == i4) {
            return insets;
        }
        return Insets.LIZIZ(iMax, iMax2, iMax3, iMax4);
    }
}
