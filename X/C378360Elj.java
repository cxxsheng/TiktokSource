package X;

import com.ss.android.ugc.aweme.sidebar.component.recentlyuser.detailfeed.IdListReqParams;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Elj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C378360Elj {
    public final String LIZ;
    public final List<IdListReqParams> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C378360Elj) {
            return CheckNpe.checkEqual(((C378360Elj) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FreqUnreadListRequestParams:%s,%s", LIZ());
    }

    public C378360Elj(String source, List<IdListReqParams> idList) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(idList, "idList");
        this.LIZ = source;
        this.LIZIZ = idList;
    }
}
