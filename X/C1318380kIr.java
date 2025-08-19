package X;

import com.ss.android.ugc.aweme.compliance.api.model.TimingCloseType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kIr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1318380kIr {
    public static final /* synthetic */ int LJ = 0;
    public final long LIZ;
    public final long LIZIZ;
    public final boolean LIZJ;
    public final TimingCloseType LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1318380kIr) {
            return CheckNpe.checkEqual(((C1318380kIr) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TimingCloseMsg:%s,%s,%s,%s", LIZ());
    }

    public C1318380kIr(long j, long j2, boolean z, TimingCloseType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = z;
        this.LIZLLL = type;
    }
}
