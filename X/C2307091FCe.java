package X;

import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;

/* renamed from: X.1FCe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public class C2307091FCe {
    public C1457905gU LIZ;
    public final C1363400lTT LIZIZ;
    public final InterfaceC2307151FCk LIZJ;
    public C2307141FCj LIZLLL;
    public InterfaceC2307171FCm LJ;
    public final FragmentActivity LJFF;
    public boolean LJI;
    public int LJII;
    public String LJIIIIZZ;
    public boolean LJIIIZ;

    public void LIZ() {
    }

    public void LIZIZ() {
    }

    public void LIZLLL(int i, String str) {
    }

    public void LIZJ(C1457905gU c1457905gU) {
        this.LIZ = c1457905gU;
        c1457905gU.setVisibility(8);
    }

    public final void LJ(String str) {
        C2307141FCj c2307141FCj;
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        InterfaceC2307151FCk interfaceC2307151FCk = this.LIZJ;
        if (interfaceC2307151FCk != null && (c2307141FCj = this.LIZLLL) != null) {
            this.LJIIIIZZ = str;
            interfaceC2307151FCk.LJIJJ(c2307141FCj.LIZIZ, c2307141FCj.LIZJ, str, c2307141FCj.LIZLLL);
        }
    }

    public C2307091FCe(FragmentActivity fragmentActivity, C700750RTy c700750RTy) {
        C0RQ1 c0rq1 = C0RQ1.LIZ;
        if (fragmentActivity == null) {
            return;
        }
        this.LJFF = fragmentActivity;
        this.LIZJ = c700750RTy;
        this.LIZIZ = new C1363400lTT(fragmentActivity, c0rq1, null);
    }
}
