package X;

import com.bytedance.android.live.ktv.common.karaokestation.model.FirstLevelTab;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pgi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C655530Pgi {
    public final long LIZ;
    public final long LIZIZ;
    public final long LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final int LJFF;
    public final String LJI;

    public final Object[] LIZIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), this.LIZLLL, this.LJ, Integer.valueOf(this.LJFF), this.LJI};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C655530Pgi) {
            return CheckNpe.checkEqual(((C655530Pgi) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SchemeExtraParams:%s,%s,%s,%s,%s,%s,%s", LIZIZ());
    }

    public C655530Pgi() {
        this(0L, 0L, "", FirstLevelTab.Unknown.getValue(), 0L, "", "");
    }

    public static C655530Pgi LIZ(C655530Pgi c655530Pgi, int i, String str, int i2) {
        long j;
        long j2;
        String liveType;
        String defaultSecondLevelTabName = str;
        int i3 = i;
        long j3 = 0;
        if ((i2 & 1) != 0) {
            j = c655530Pgi.LIZ;
        } else {
            j = 0;
        }
        if ((i2 & 2) != 0) {
            j2 = c655530Pgi.LIZIZ;
        } else {
            j2 = 0;
        }
        if ((i2 & 4) != 0) {
            j3 = c655530Pgi.LIZJ;
        }
        String functionType = null;
        if ((i2 & 8) != 0) {
            liveType = c655530Pgi.LIZLLL;
        } else {
            liveType = null;
        }
        if ((i2 & 16) != 0) {
            functionType = c655530Pgi.LJ;
        }
        if ((i2 & 32) != 0) {
            i3 = c655530Pgi.LJFF;
        }
        if ((i2 & 64) != 0) {
            defaultSecondLevelTabName = c655530Pgi.LJI;
        }
        Intrinsics.checkNotNullParameter(liveType, "liveType");
        Intrinsics.checkNotNullParameter(functionType, "functionType");
        Intrinsics.checkNotNullParameter(defaultSecondLevelTabName, "defaultSecondLevelTabName");
        return new C655530Pgi(j, j2, liveType, i3, j3, functionType, defaultSecondLevelTabName);
    }

    public C655530Pgi(long j, long j2, String liveType, int i, long j3, String functionType, String defaultSecondLevelTabName) {
        Intrinsics.checkNotNullParameter(liveType, "liveType");
        Intrinsics.checkNotNullParameter(functionType, "functionType");
        Intrinsics.checkNotNullParameter(defaultSecondLevelTabName, "defaultSecondLevelTabName");
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = j3;
        this.LIZLLL = liveType;
        this.LJ = functionType;
        this.LJFF = i;
        this.LJI = defaultSecondLevelTabName;
    }
}
