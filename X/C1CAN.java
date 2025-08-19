package X;

import androidx.core.text.TextUtilsCompat;
import java.util.Locale;

/* renamed from: X.1CAN, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CAN {
    public boolean LIZ;
    public int LIZIZ;
    public C1CN7 LIZJ;

    public C1CAN() {
        this.LIZ = TextUtilsCompat.getLayoutDirectionFromLocale(Locale.getDefault()) == 1;
        this.LIZJ = C1CN9.LIZLLL;
        this.LIZIZ = 2;
    }

    public final C1CN9 LIZ() {
        if (this.LIZIZ == 2 && this.LIZJ == C1CN9.LIZLLL) {
            if (this.LIZ) {
                return C1CN9.LJII;
            }
            return C1CN9.LJI;
        }
        return new C1CN9(this.LIZ, this.LIZIZ, this.LIZJ);
    }

    public C1CAN(boolean z) {
        this.LIZ = z;
        this.LIZJ = C1CN9.LIZLLL;
        this.LIZIZ = 2;
    }
}
