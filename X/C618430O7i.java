package X;

import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0O7i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C618430O7i {
    public final String LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final long LIZLLL;
    public final long LJ;
    public final float LJFF;
    public final long LJI;

    public C618430O7i() {
        this(null, NitaOptAB.OPEN_ALL);
    }

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), Long.valueOf(this.LJ), Float.valueOf(this.LJFF), Long.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C618430O7i) {
            return CheckNpe.checkEqual(((C618430O7i) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PluginState:%s,%s,%s,%s,%s,%s,%s", LIZIZ());
    }

    public /* synthetic */ C618430O7i(String str, int i) {
        this(0.0f, 0, 0, 0L, 0L, 0L, (i & 1) != 0 ? "" : str);
    }

    public C618430O7i(float f, int i, int i2, long j, long j2, long j3, String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        this.LIZ = packageName;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = j;
        this.LJ = j2;
        this.LJFF = f;
        this.LJI = j3;
    }

    public static C618430O7i LIZ(C618430O7i c618430O7i, int i, int i2, long j, long j2, float f, long j3, int i3) {
        String packageName;
        long j4 = j3;
        long j5 = j2;
        long j6 = j;
        float f2 = f;
        int i4 = i2;
        int i5 = i;
        if ((i3 & 1) != 0) {
            packageName = c618430O7i.LIZ;
        } else {
            packageName = null;
        }
        if ((i3 & 2) != 0) {
            i5 = c618430O7i.LIZIZ;
        }
        if ((i3 & 4) != 0) {
            i4 = c618430O7i.LIZJ;
        }
        if ((i3 & 8) != 0) {
            j6 = c618430O7i.LIZLLL;
        }
        if ((i3 & 16) != 0) {
            j5 = c618430O7i.LJ;
        }
        if ((i3 & 32) != 0) {
            f2 = c618430O7i.LJFF;
        }
        if ((i3 & 64) != 0) {
            j4 = c618430O7i.LJI;
        }
        c618430O7i.getClass();
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        return new C618430O7i(f2, i5, i4, j6, j5, j4, packageName);
    }
}
