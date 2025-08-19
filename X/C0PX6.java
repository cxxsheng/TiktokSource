package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PX6, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PX6 {
    public final String LIZ;
    public Integer LIZIZ;
    public Long LIZJ;
    public Long LIZLLL;
    public String LJ;
    public Integer LJFF;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MvReportEvent:%s", this.LIZ);
    }

    public C0PX6(String vId) {
        Intrinsics.checkNotNullParameter(vId, "vId");
        this.LIZ = vId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0PX6)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C0PX6) obj).LIZ}, new Object[]{this.LIZ});
    }
}
