package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UPs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C776090UPs {
    public final String LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C776090UPs) {
            return CheckNpe.checkEqual(((C776090UPs) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SearchParams:%s,%s", LIZ());
    }

    public C776090UPs(String search_id, String search_result_id) {
        Intrinsics.checkNotNullParameter(search_id, "search_id");
        Intrinsics.checkNotNullParameter(search_result_id, "search_result_id");
        this.LIZ = search_id;
        this.LIZIZ = search_result_id;
    }
}
