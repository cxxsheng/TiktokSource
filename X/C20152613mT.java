package X;

import com.ss.android.ugc.aweme.power.powersave.PowerSavingMode;

/* renamed from: X.13mT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20152613mT {
    public static C20152613mT LIZJ;
    public static boolean LIZLLL;
    public final boolean LIZ;
    public C1757570vjE LIZIZ;

    public C20152613mT() {
        boolean z;
        if (C13LX.LIZJ() == 2) {
            z = true;
        } else {
            z = false;
        }
        this.LIZ = z;
        this.LIZIZ = null;
    }

    public static C20152613mT LIZ() {
        if (LIZJ == null) {
            synchronized (PowerSavingMode.class) {
                if (LIZJ == null) {
                    LIZJ = new C20152613mT();
                }
            }
        }
        return LIZJ;
    }
}
