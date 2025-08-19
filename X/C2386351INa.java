package X;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import androidx.core.graphics.Insets;
import androidx.core.view.WindowInsetsCompat;
import com.GlobalProxyLancet;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;

/* renamed from: X.1INa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public class C2386351INa extends C2386361INb {
    public static boolean LJII;
    public static Method LJIIIIZZ;
    public static Class<?> LJIIIZ;
    public static Field LJIIJ;
    public static Field LJIIJJI;
    public final WindowInsets LIZJ;
    public Insets[] LIZLLL;
    public Insets LJ;
    public WindowInsetsCompat LJFF;
    public Insets LJI;

    @Override // X.C2386361INb
    public boolean LJIILL() {
        return this.LIZJ.isRound();
    }

    private Insets LJJ() {
        WindowInsetsCompat windowInsetsCompat = this.LJFF;
        if (windowInsetsCompat != null) {
            return windowInsetsCompat.getStableInsets();
        }
        return Insets.LIZ;
    }

    public static void LJJII() throws SecurityException {
        try {
            LJIIIIZZ = View.class.getDeclaredMethod("getViewRootImpl", new Class[0]);
            Class<?> clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.view.View$AttachInfo");
            LJIIIZ = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
            LJIIJ = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredField("mVisibleInsets");
            LJIIJJI = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
            LJIIJ.setAccessible(true);
            LJIIJJI.setAccessible(true);
        } catch (ReflectiveOperationException unused) {
        }
        LJII = true;
    }

    @Override // X.C2386361INb
    public final Insets LJIIJJI() {
        if (this.LJ == null) {
            this.LJ = Insets.LIZIZ(this.LIZJ.getSystemWindowInsetLeft(), this.LIZJ.getSystemWindowInsetTop(), this.LIZJ.getSystemWindowInsetRight(), this.LIZJ.getSystemWindowInsetBottom());
        }
        return this.LJ;
    }

    @Override // X.C2386361INb
    public void LJIIZILJ(Insets[] insetsArr) {
        this.LIZLLL = insetsArr;
    }

    @Override // X.C2386361INb
    public void LJIJ(Insets insets) {
        this.LJI = insets;
    }

    @Override // X.C2386361INb
    public void LJIJI(WindowInsetsCompat windowInsetsCompat) {
        this.LJFF = windowInsetsCompat;
    }

    @Override // X.C2386361INb
    public Insets LJI(int i) {
        return LJIJJLI(i, false);
    }

    @Override // X.C2386361INb
    public Insets LJII(int i) {
        return LJIJJLI(i, true);
    }

    @Override // X.C2386361INb
    public void LIZLLL(View view) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        Insets insetsLJJI = LJJI(view);
        if (insetsLJJI == null) {
            insetsLJJI = Insets.LIZ;
        }
        LJIJ(insetsLJJI);
    }

    @Override // X.C2386361INb
    public void LJ(WindowInsetsCompat windowInsetsCompat) {
        windowInsetsCompat.setRootWindowInsets(this.LJFF);
        windowInsetsCompat.setRootViewData(this.LJI);
    }

    @Override // X.C2386361INb
    public boolean LJIILLIIL(int i) {
        int i2 = 1;
        do {
            if ((i & i2) != 0 && !LJJIFFI(i2)) {
                return false;
            }
            i2 <<= 1;
        } while (i2 <= 256);
        return true;
    }

    @Override // X.C2386361INb
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        return Objects.equals(this.LJI, ((C2386351INa) obj).LJI);
    }

    public boolean LJJIFFI(int i) {
        if (i != 1 && i != 2) {
            if (i == 4) {
                return false;
            }
            if (i != 8 && i != 128) {
                return true;
            }
        }
        return !LJIL(i, false).equals(Insets.LIZ);
    }

    private Insets LJJI(View view) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        if (Build.VERSION.SDK_INT < 30) {
            if (!LJII) {
                LJJII();
            }
            Method method = LJIIIIZZ;
            if (method == null || LJIIIZ == null || LJIIJ == null) {
                return null;
            }
            try {
                Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, view, new Object[0]);
                if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke == null) {
                    return null;
                }
                Rect rect = (Rect) LJIIJ.get(LJIIJJI.get(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke));
                if (rect == null) {
                    return null;
                }
                return Insets.of(rect);
            } catch (ReflectiveOperationException unused) {
                return null;
            }
        }
        throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
    }

    public C2386351INa(WindowInsetsCompat windowInsetsCompat, WindowInsets windowInsets) {
        super(windowInsetsCompat);
        this.LIZJ = windowInsets;
    }

    public C2386351INa(WindowInsetsCompat windowInsetsCompat, C2386351INa c2386351INa) {
        this(windowInsetsCompat, new WindowInsets(c2386351INa.LIZJ));
    }

    private Insets LJIJJLI(int i, boolean z) {
        Insets insetsLIZ = Insets.LIZ;
        int i2 = 1;
        do {
            if ((i & i2) != 0) {
                insetsLIZ = Insets.LIZ(insetsLIZ, LJIL(i2, z));
            }
            i2 <<= 1;
        } while (i2 <= 256);
        return insetsLIZ;
    }

    public Insets LJIL(int i, boolean z) {
        int i2;
        Insets insets;
        C1CFC c1cfcLJFF;
        int iLIZLLL;
        int iLJFF;
        int iLJ;
        int iLIZJ = 0;
        if (i != 1) {
            Insets stableInsets = null;
            if (i != 2) {
                if (i != 8) {
                    if (i != 16) {
                        if (i != 32) {
                            if (i != 64) {
                                if (i != 128) {
                                    return Insets.LIZ;
                                }
                                WindowInsetsCompat windowInsetsCompat = this.LJFF;
                                if (windowInsetsCompat != null) {
                                    c1cfcLJFF = windowInsetsCompat.getDisplayCutout();
                                } else {
                                    c1cfcLJFF = LJFF();
                                }
                                if (c1cfcLJFF != null) {
                                    if (Build.VERSION.SDK_INT >= 28) {
                                        iLIZLLL = C2228131C2m.LIZLLL(c1cfcLJFF.LIZ);
                                        iLJFF = C2228131C2m.LJFF(c1cfcLJFF.LIZ);
                                        iLJ = C2228131C2m.LJ(c1cfcLJFF.LIZ);
                                        iLIZJ = C2228131C2m.LIZJ(c1cfcLJFF.LIZ);
                                    } else {
                                        iLIZLLL = 0;
                                        iLJFF = 0;
                                        iLJ = 0;
                                    }
                                    return Insets.LIZIZ(iLIZLLL, iLJFF, iLJ, iLIZJ);
                                }
                                return Insets.LIZ;
                            }
                            return LJIIL();
                        }
                        return LJIIIIZZ();
                    }
                    return LJIIJ();
                }
                Insets[] insetsArr = this.LIZLLL;
                if (insetsArr != null && (insets = insetsArr[WindowInsetsCompat.Type.LIZ(8)]) != null) {
                    return insets;
                }
                Insets insetsLJIIJJI = LJIIJJI();
                Insets insetsLJJ = LJJ();
                int i3 = insetsLJIIJJI.bottom;
                if (i3 > insetsLJJ.bottom) {
                    return Insets.LIZIZ(0, 0, 0, i3);
                }
                Insets insets2 = this.LJI;
                if (insets2 != null && !insets2.equals(Insets.LIZ) && (i2 = this.LJI.bottom) > insetsLJJ.bottom) {
                    return Insets.LIZIZ(0, 0, 0, i2);
                }
                return Insets.LIZ;
            }
            if (z) {
                Insets insetsLJJ2 = LJJ();
                Insets insetsLJIIIZ = LJIIIZ();
                return Insets.LIZIZ(Math.max(insetsLJJ2.left, insetsLJIIIZ.left), 0, Math.max(insetsLJJ2.right, insetsLJIIIZ.right), Math.max(insetsLJJ2.bottom, insetsLJIIIZ.bottom));
            }
            Insets insetsLJIIJJI2 = LJIIJJI();
            WindowInsetsCompat windowInsetsCompat2 = this.LJFF;
            if (windowInsetsCompat2 != null) {
                stableInsets = windowInsetsCompat2.getStableInsets();
            }
            int iMin = insetsLJIIJJI2.bottom;
            if (stableInsets != null) {
                iMin = Math.min(iMin, stableInsets.bottom);
            }
            return Insets.LIZIZ(insetsLJIIJJI2.left, 0, insetsLJIIJJI2.right, iMin);
        }
        if (z) {
            return Insets.LIZIZ(0, Math.max(LJJ().top, LJIIJJI().top), 0, 0);
        }
        return Insets.LIZIZ(0, LJIIJJI().top, 0, 0);
    }

    @Override // X.C2386361INb
    public WindowInsetsCompat LJIILIIL(int i, int i2, int i3, int i4) {
        C1INY c1iny = new C1INY(WindowInsetsCompat.toWindowInsetsCompat(this.LIZJ));
        c1iny.LIZ.LJI(WindowInsetsCompat.insetInsets(LJIIJJI(), i, i2, i3, i4));
        c1iny.LIZ.LJ(WindowInsetsCompat.insetInsets(LJIIIZ(), i, i2, i3, i4));
        return c1iny.LIZ();
    }
}
