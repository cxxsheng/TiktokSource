package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eiv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1103900eiv {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1103900eiv) {
            return CheckNpe.checkEqual(((C1103900eiv) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ReportBean:%s,%s,%s,%s", LIZ());
    }

    public C1103900eiv(String activity_name, String task_id, String campaign_task_type, boolean z) {
        Intrinsics.checkNotNullParameter(activity_name, "activity_name");
        Intrinsics.checkNotNullParameter(task_id, "task_id");
        Intrinsics.checkNotNullParameter(campaign_task_type, "campaign_task_type");
        this.LIZ = activity_name;
        this.LIZIZ = task_id;
        this.LIZJ = campaign_task_type;
        this.LIZLLL = z;
    }
}
