package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0iGK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1239930iGK {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final boolean LJI;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF), Boolean.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1239930iGK) {
            return CheckNpe.checkEqual(((C1239930iGK) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FeedCacheRequestShunt$TimeStage:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1239930iGK(int i, int i2, int i3, int i4, int i5, int i6, boolean z) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = i5;
        this.LJFF = i6;
        this.LJI = z;
        if (i < i3 || (i == i3 && i2 < i4)) {
            if (i5 >= 0 && i5 < 1001) {
                if (i6 >= 0) {
                    return;
                }
                "this migrateRange must be >= 0".toString();
                throw new IllegalArgumentException("this migrateRange must be >= 0");
            }
            "this flowRatio not in [0, 1000]".toString();
            throw new IllegalArgumentException("this flowRatio not in [0, 1000]");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("this format is incorrect : startHour(");
        sb.append(i);
        sb.append(")、startMinute(");
        sb.append(i2);
        sb.append(")、endHour(");
        sb.append(i3);
        sb.append(")、endMinute(");
        sb.append(i4);
        sb.append(')');
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalArgumentException(strRelease);
    }
}
