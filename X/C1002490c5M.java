package X;

import com.ss.android.ugc.aweme.basic.utils.NLynxShotScene;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* renamed from: X.0c5M, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1002490c5M {
    public static final List<NLynxShotScene> LJI = new ArrayList();
    public int LIZ;
    public int LIZIZ;
    public final int LIZJ;
    public int LIZLLL;
    public int LJ;
    public int LJFF;

    public C1002490c5M() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1002490c5M) {
            return CheckNpe.checkEqual(((C1002490c5M) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NLynxShotLogData:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1002490c5M(int i) {
        this.LIZ = 0;
        this.LIZIZ = 0;
        this.LIZJ = 0;
        this.LIZLLL = 0;
        this.LJ = 0;
        this.LJFF = 0;
    }
}
