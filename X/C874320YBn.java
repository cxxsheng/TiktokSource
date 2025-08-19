package X;

import com.ss.android.ugc.aweme.search.relatedword.RecomWordFetchStage;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YBn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C874320YBn {
    public final int LIZ;
    public final RecomWordFetchStage LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C874320YBn) {
            return CheckNpe.checkEqual(((C874320YBn) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RecomWordFetchState:%s,%s", LIZ());
    }

    public C874320YBn(int i, RecomWordFetchStage stage) {
        Intrinsics.checkNotNullParameter(stage, "stage");
        this.LIZ = i;
        this.LIZIZ = stage;
    }
}
