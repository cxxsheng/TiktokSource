package X;

import com.ss.android.ugc.aweme.rips.State;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0yZi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1866990yZi implements State {
    public final int a;
    public final int b;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.a), Integer.valueOf(this.b)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1866990yZi) {
            return CheckNpe.checkEqual(((C1866990yZi) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LoadingStatusState:%s,%s", LIZIZ());
    }

    public C1866990yZi() {
        this(0, 0);
    }

    public C1866990yZi(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public static C1866990yZi LIZ(C1866990yZi c1866990yZi, int i, int i2, int i3) {
        if ((i3 & 1) != 0) {
            i = c1866990yZi.a;
        }
        if ((i3 & 2) != 0) {
            i2 = c1866990yZi.b;
        }
        c1866990yZi.getClass();
        return new C1866990yZi(i, i2);
    }
}
