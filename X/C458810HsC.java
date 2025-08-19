package X;

import android.text.TextUtils;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: X.0HsC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C458810HsC {
    public boolean LIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public boolean LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public Set<String> LJIIJ;
    public Set<String> LJIIL;
    public Set<String> LJIILL;
    public InterfaceC2319991Fko LJIILLIIL;
    public Set<String> LJIIZILJ;
    public boolean LJJIJIIJI;
    public InterfaceC458930HsO LJJIJIIJIL;
    public boolean LJJIJIL;
    public boolean LJJIJL;
    public boolean LJJIJLIJ;
    public boolean LJJIL;
    public boolean LIZIZ = true;
    public List<String> LJIIJJI = Collections.emptyList();
    public final int LJIILIIL = 4;
    public boolean LJIILJJIL = false;
    public boolean LJIJ = false;
    public InterfaceC458980HsT LJIJI = null;
    public boolean LJIJJ = false;
    public boolean LJIJJLI = false;
    public boolean LJIL = false;
    public boolean LJJ = false;
    public boolean LJJI = false;
    public boolean LJJIFFI = false;
    public boolean LJJII = false;
    public boolean LJJIII = false;
    public boolean LJJIIJ = false;
    public boolean LJJIIJZLJL = false;
    public boolean LJJIIZ = false;
    public Map<String, List<String>> LJJIIZI = Collections.emptyMap();
    public InterfaceC458970HsS LJJIJ = null;

    public final C458800HsB LIZ() {
        C458800HsB c458800HsB = new C458800HsB();
        c458800HsB.LIZ = true;
        c458800HsB.LIZIZ = this.LIZ;
        c458800HsB.LJJII = this.LJIILIIL;
        c458800HsB.LIZJ = true;
        c458800HsB.LIZLLL = this.LIZIZ;
        c458800HsB.LJ = this.LIZJ;
        c458800HsB.LJII = this.LJFF;
        c458800HsB.LJIIIIZZ = true;
        c458800HsB.LJIIJJI = true;
        c458800HsB.LJIIZILJ = 4;
        c458800HsB.LJIJ = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
        c458800HsB.LJIJI = this.LJIIJ;
        c458800HsB.LJIJJ = this.LJIIJJI;
        c458800HsB.LJIIIZ = this.LJI;
        c458800HsB.LJIIJ = this.LJIILJJIL;
        c458800HsB.LJIIL = this.LJIIIZ;
        c458800HsB.LJIL = this.LJIILL;
        c458800HsB.LJIILIIL = false;
        c458800HsB.LJFF = this.LIZLLL;
        c458800HsB.LJI = this.LJ;
        c458800HsB.LJIJJLI = this.LJIIL;
        c458800HsB.LJIILJJIL = this.LJIJ;
        c458800HsB.LJJIFFI = this.LJIJI;
        c458800HsB.LJJI = this.LJIIZILJ;
        c458800HsB.LJJ = this.LJIILLIIL;
        c458800HsB.LJIILL = this.LJII;
        c458800HsB.LJIILLIIL = this.LJIIIIZZ;
        c458800HsB.LJJIII = this.LJIJJ;
        c458800HsB.LJJIIJ = this.LJIJJLI;
        c458800HsB.LJJIIJZLJL = this.LJIL;
        c458800HsB.LJJIIZ = this.LJJ;
        c458800HsB.LJJIIZI = this.LJJIFFI;
        c458800HsB.LJJIJ = this.LJJII;
        c458800HsB.LJJIZ = this.LJJIII;
        c458800HsB.LJJIJIIJI = this.LJJI;
        c458800HsB.LJJJJIZL = this.LJJIIJ;
        c458800HsB.LJJIJIIJIL = this.LJJIIJZLJL;
        c458800HsB.LJJIJIL = this.LJJIIZ;
        c458800HsB.LJJIJL = this.LJJIIZI;
        c458800HsB.LJJIJLIJ = this.LJJIJ;
        c458800HsB.LJJIL = this.LJJIJIIJI;
        c458800HsB.LJJJ = this.LJJIJIIJIL;
        c458800HsB.LJJJI = this.LJJIJIL;
        c458800HsB.LJJJIL = this.LJJIJL;
        c458800HsB.LJJJJ = this.LJJIJLIJ;
        c458800HsB.LJJJJI = this.LJJIL;
        return c458800HsB;
    }

    public final void LIZIZ(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (this.LJIIJJI.isEmpty()) {
            this.LJIIJJI = new ArrayList(2);
        }
        this.LJIIJJI.add(str);
    }
}
