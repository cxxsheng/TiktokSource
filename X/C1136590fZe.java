package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fZe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1136590fZe {
    public final String LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public long LIZLLL;
    public long LJ;
    public float LJFF;
    public boolean LJI;
    public boolean LJII;

    public C1136590fZe() {
        this(null, 0, 0, 0L, 0L, 0.0f, false, 255);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), Long.valueOf(this.LJ), Float.valueOf(this.LJFF), Boolean.valueOf(this.LJI), Boolean.valueOf(this.LJII)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1136590fZe) {
            return CheckNpe.checkEqual(((C1136590fZe) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VideoCountDownModel:%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1136590fZe(String aid, int i, int i2, long j, long j2, float f, boolean z, int i3) {
        aid = (i3 & 1) != 0 ? "" : aid;
        i = (i3 & 2) != 0 ? 0 : i;
        i2 = (i3 & 4) != 0 ? 0 : i2;
        j = (i3 & 8) != 0 ? 0L : j;
        j2 = (i3 & 16) != 0 ? 0L : j2;
        f = (i3 & 32) != 0 ? 0.0f : f;
        z = (i3 & 128) != 0 ? false : z;
        Intrinsics.checkNotNullParameter(aid, "aid");
        this.LIZ = aid;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = j;
        this.LJ = j2;
        this.LJFF = f;
        this.LJI = false;
        this.LJII = z;
    }
}
