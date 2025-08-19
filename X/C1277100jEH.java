package X;

import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.List;

/* renamed from: X.0jEH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1277100jEH {
    public static volatile int LJ = 0;
    public static int LJFF = 100;
    public static final Object LJI = new Object();
    public static C1277100jEH LJII;
    public int LIZ;
    public Type LIZIZ;
    public List<String> LIZJ;
    public C1277100jEH LIZLLL;

    public List<String> LIZ() {
        return this.LIZJ;
    }

    public boolean LIZJ() {
        if ((this.LIZ & 4) != 0) {
            return true;
        }
        return false;
    }

    public boolean LIZLLL() {
        if ((this.LIZ & 2) > 0) {
            return true;
        }
        return false;
    }

    public boolean LJ() {
        if ((this.LIZ & 256) > 0) {
            return true;
        }
        return false;
    }

    public boolean LJFF() {
        if ((this.LIZ & 1) > 0) {
            return true;
        }
        return false;
    }

    public void LJII() {
        this.LIZIZ = null;
        this.LIZJ = null;
        if (LJ < LJFF) {
            synchronized (LJI) {
                this.LIZLLL = LJII;
                LJII = this;
                LJ++;
            }
        }
    }

    public Type LIZIZ() {
        boolean z;
        Type type = this.LIZIZ;
        if (type != null) {
            return type;
        }
        int i = this.LIZ;
        int i2 = (i & ReportExperiment.MASK_REPORT) >> 4;
        if (i2 == 9) {
            return String.class;
        }
        if ((i & 8) != 0) {
            z = true;
        } else {
            z = false;
        }
        if (i2 == 1) {
            if (z) {
                return Integer.class;
            }
            return Integer.TYPE;
        }
        switch (i2) {
            case 2:
                if (z) {
                    return Boolean.class;
                }
                return Boolean.TYPE;
            case 3:
                if (z) {
                    return Byte.class;
                }
                return Byte.TYPE;
            case 4:
                if (z) {
                    return Character.class;
                }
                return Character.TYPE;
            case 5:
                if (z) {
                    return Short.class;
                }
                return Short.TYPE;
            case 6:
                if (z) {
                    return Double.class;
                }
                return Double.TYPE;
            case 7:
                if (z) {
                    return Float.class;
                }
                return Float.TYPE;
            case 8:
                if (z) {
                    return Long.class;
                }
                return Long.TYPE;
            default:
                return null;
        }
    }

    public static void LJIIIIZZ(int i) {
        LJFF = i;
    }

    public C1277100jEH LJIIJ(Type type) {
        this.LIZIZ = type;
        return this;
    }

    public C1277100jEH(int i) {
        this.LIZ = i;
    }

    public C1277100jEH LJIIIZ(String... strArr) {
        this.LIZJ = Arrays.asList(strArr);
        return this;
    }

    public static C1277100jEH LJI(int i) {
        C1277100jEH c1277100jEH;
        if (LJ > 0) {
            synchronized (LJI) {
                c1277100jEH = LJII;
                if (c1277100jEH != null) {
                    LJII = c1277100jEH.LIZLLL;
                    LJ--;
                } else {
                    c1277100jEH = null;
                }
            }
            if (c1277100jEH != null) {
                c1277100jEH.LIZ = i;
                c1277100jEH.LIZLLL = null;
                return c1277100jEH;
            }
        }
        return new C1277100jEH(i);
    }
}
