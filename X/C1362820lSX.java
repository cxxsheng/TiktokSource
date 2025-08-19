package X;

import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0lSX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1362820lSX {
    public final int LIZ;
    public final int LIZIZ;
    public final float LIZJ;
    public final long LIZLLL;
    public final int LJ;

    public C1362820lSX() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), Integer.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1362820lSX) {
            return CheckNpe.checkEqual(((C1362820lSX) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LearningRefreshConfig:%s,%s,%s,%s,%s", LIZ());
    }

    public C1362820lSX(int i) {
        int iLIZLLL = C23573095k.LIZLLL(60);
        int iLIZLLL2 = C23573095k.LIZLLL(140);
        int iLIZLLL3 = C23573095k.LIZLLL(CameraPositionSearchWaitTime.DEFAULT);
        this.LIZ = iLIZLLL;
        this.LIZIZ = iLIZLLL2;
        this.LIZJ = 0.8f;
        this.LIZLLL = 3L;
        this.LJ = iLIZLLL3;
    }
}
