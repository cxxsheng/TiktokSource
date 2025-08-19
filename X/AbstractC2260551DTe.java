package X;

import android.graphics.Color;
import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatSeekBar;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;

/* renamed from: X.1DTe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public abstract class AbstractC2260551DTe {
    public View LIZ;
    public AppCompatSeekBar LIZIZ;
    public AppCompatSeekBar LIZJ;
    public TextView LIZLLL;
    public TextView LJ;
    public TextView LJFF;
    public TextView LJI;
    public ImageView LJII;
    public ImageView LJIIIIZZ;
    public View LJIIIZ;
    public TextView LJIIJ;
    public View LJIIJJI;
    public InterfaceC2260691DTs LJIJI;
    public InterfaceC2259871DQo LJIJJ;
    public InterfaceC2260791DUc LJIJJLI;
    public boolean LJIL;
    public final int LJIIL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#c0c0c0");
    public final int LJIILIIL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#ffffff");
    public int LJIILJJIL = 100;
    public int LJIILL = 100;
    public int LJIILLIIL = 100;
    public float LJIIZILJ = 0.0f;
    public boolean LJIJ = false;
    public boolean LJJ = false;
    public final C2260701DTt LJJI = new InterfaceC706080Rg3() { // from class: X.1DTt
        @Override // X.InterfaceC706080Rg3
        public final boolean LIZ(int i) {
            InterfaceC2260691DTs interfaceC2260691DTs;
            AbstractC2260551DTe abstractC2260551DTe = this.LIZ;
            if (i == 4) {
                if (abstractC2260551DTe.LJIJ && (interfaceC2260691DTs = abstractC2260551DTe.LJIJI) != null) {
                    interfaceC2260691DTs.LJJJJIZL();
                    abstractC2260551DTe.LJIJJLI.onBack();
                    return true;
                }
                return false;
            }
            abstractC2260551DTe.getClass();
            return false;
        }
    };

    public abstract AbstractC2260551DTe LIZ(boolean z);

    public abstract AbstractC2260551DTe LIZIZ(boolean z, boolean z2, boolean z3);

    public abstract AbstractC2260551DTe LIZJ(boolean z, boolean z2, boolean z3);

    public abstract void LJ(C2260541DTd c2260541DTd);

    public abstract void LJFF(LifecycleOwner lifecycleOwner);

    public void LJI() {
    }

    public void LJIIIIZZ(boolean z) {
        this.LJIL = z;
    }

    public final void LJII(int i) {
        if (i == 0 || i == 100 || i == 200) {
            Vibrator vibrator = (Vibrator) this.LIZ.getContext().getSystemService("vibrator");
            if (Build.VERSION.SDK_INT >= 26) {
                vibrator.vibrate(VibrationEffect.createOneShot(10L, -1));
            } else {
                vibrator.vibrate(10L);
            }
        }
    }

    public final int LIZLLL(int i) {
        if (i <= 20) {
            return this.LJIIL;
        }
        if (i > 50) {
            return this.LJIILIIL;
        }
        float f = (i - 20) / 30.0f;
        int iRed = Color.red(this.LJIIL);
        int iRed2 = Color.red(this.LJIILIIL);
        int iGreen = Color.green(this.LJIIL);
        int iGreen2 = Color.green(this.LJIILIIL);
        int iBlue = Color.blue(this.LJIIL);
        return Color.argb(255, (int) (iRed + ((iRed2 - iRed) * f) + 0.5d), (int) (iGreen + ((iGreen2 - iGreen) * f) + 0.5d), (int) (iBlue + ((Color.blue(this.LJIILIIL) - iBlue) * f) + 0.5d));
    }

    public void LJIIIZ(int i, boolean z, boolean z2) {
        this.LJJ = z2;
    }
}
