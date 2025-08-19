package X;

import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cbU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public abstract class AbstractC1022410cbU {
    public String LIZ;
    public String LIZIZ;
    public int LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public String LJFF;
    public Integer LJI;
    public Integer LJII;
    public final Float LJIIIIZZ;
    public final boolean LJIIIZ;
    public boolean LJIIJ;
    public Integer LJIIJJI;
    public Map<String, ? extends Object> LJIIL;
    public Map<String, ? extends Object> LJIILIIL;
    public Function0<? extends Map<String, ? extends Object>> LJIILJJIL;
    public List<C1790480waJ> LJIILL;
    public boolean LJIILLIIL;
    public final Boolean LJIIZILJ;
    public final Boolean LJIJ;
    public final Boolean LJIJI;
    public final Boolean LJIJJ;
    public AbstractC1022140cb3 LJIJJLI;
    public Long LJIL;

    public AbstractC1022410cbU() {
        throw null;
    }

    public final void LIZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZIZ = str;
    }

    public AbstractC1022410cbU(String str, int i, Integer num, Integer num2, int i2) {
        boolean z;
        String str2;
        i = (i2 & 4) != 0 ? 5 : i;
        if ((i2 & 8) != 0) {
            z = true;
        } else {
            z = false;
        }
        if ((i2 & 32) != 0) {
            str2 = str;
        } else {
            str2 = null;
        }
        num = (i2 & 64) != 0 ? null : num;
        num2 = (i2 & 128) != 0 ? null : num2;
        boolean z2 = (i2 & 512) != 0;
        this.LIZ = str;
        this.LIZIZ = "";
        this.LIZJ = i;
        this.LIZLLL = z;
        this.LJ = false;
        this.LJFF = str2;
        this.LJI = num;
        this.LJII = num2;
        this.LJIIIIZZ = null;
        this.LJIIIZ = z2;
        this.LJIIJ = false;
        this.LJIIJJI = null;
        this.LJIIL = null;
        this.LJIILIIL = null;
        this.LJIILJJIL = null;
        this.LJIILL = null;
        this.LJIILLIIL = false;
        this.LJIIZILJ = null;
        this.LJIJ = null;
        this.LJIJI = null;
        this.LJIJJ = null;
    }
}
