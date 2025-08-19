package X;

import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0IR4, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IR4 {
    public final int LIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0IR4) {
            return CheckNpe.checkEqual(((C0IR4) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AudioMetaDataInfo:%s", LIZ());
    }

    public C0IR4() {
        this(ReportExperiment.REPORT_RANDOM_MAX);
    }

    public C0IR4(int i) {
        this.LIZ = i;
    }
}
