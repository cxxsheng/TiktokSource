package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15Hz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20538015Hz {
    public final long LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final long LJ;
    public final long LJFF;
    public final String LJI;
    public final int LJII;
    public final Object LJIIIIZZ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), this.LIZIZ, Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Long.valueOf(this.LJ), Long.valueOf(this.LJFF), this.LJI, Integer.valueOf(this.LJII), this.LJIIIIZZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20538015Hz) {
            return CheckNpe.checkEqual(((C20538015Hz) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LiveRemindEvent:%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C20538015Hz() {
        this(0L, "", 0, 0, 0L, 0L, "", -1, new Object());
    }

    public C20538015Hz(long j, String identifier, int i, int i2, long j2, long j3, String extraTag, int i3, Object originEvent) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Intrinsics.checkNotNullParameter(extraTag, "extraTag");
        Intrinsics.checkNotNullParameter(originEvent, "originEvent");
        this.LIZ = j;
        this.LIZIZ = identifier;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = j2;
        this.LJFF = j3;
        this.LJI = extraTag;
        this.LJII = i3;
        this.LJIIIIZZ = originEvent;
    }
}
