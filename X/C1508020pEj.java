package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.DefaultType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pEj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1508020pEj {
    public final DefaultType LIZ;
    public final double LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;
    public final boolean LJ;
    public final long LJFF;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Double.valueOf(this.LIZIZ), this.LIZJ, Integer.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Long.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1508020pEj) {
            return CheckNpe.checkEqual(((C1508020pEj) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IDLDefaultValue:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1508020pEj() {
        this(DefaultType.NONE, 0.0d, "", 0, false, 0L);
    }

    public C1508020pEj(DefaultType type, double d, String stringValue, int i, boolean z, long j) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(stringValue, "stringValue");
        this.LIZ = type;
        this.LIZIZ = d;
        this.LIZJ = stringValue;
        this.LIZLLL = i;
        this.LJ = z;
        this.LJFF = j;
    }
}
