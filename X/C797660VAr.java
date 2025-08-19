package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0VAr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C797660VAr implements C0V3H {
    public final int LIZ;
    public final boolean LIZIZ;

    public C797660VAr() {
        this(0);
    }

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C797660VAr) {
            return CheckNpe.checkEqual(((C797660VAr) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AccountSmsPasswordTabUIState:%s,%s", LIZIZ());
    }

    public /* synthetic */ C797660VAr(int i) {
        this(0, true);
    }

    public C797660VAr(int i, boolean z) {
        this.LIZ = i;
        this.LIZIZ = z;
    }

    public static C797660VAr LIZ(C797660VAr c797660VAr, int i, boolean z, int i2) {
        if ((i2 & 1) != 0) {
            i = c797660VAr.LIZ;
        }
        if ((i2 & 2) != 0) {
            z = c797660VAr.LIZIZ;
        }
        c797660VAr.getClass();
        return new C797660VAr(i, z);
    }
}
