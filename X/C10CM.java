package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10CM, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10CM {
    public final int LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C10CM) {
            return CheckNpe.checkEqual(((C10CM) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ItemClickReportData:%s,%s,%s", LIZ());
    }

    public C10CM(int i, String pageKey, String id) {
        Intrinsics.checkNotNullParameter(pageKey, "pageKey");
        Intrinsics.checkNotNullParameter(id, "id");
        this.LIZ = i;
        this.LIZIZ = pageKey;
        this.LIZJ = id;
    }
}
