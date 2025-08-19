package X;

import com.bytedance.kmp.live.commonui.feed.DuxListFooterStatusEnum;
import com.bytedance.kmp.live.commonui.feed.DuxStatusEnum;
import com.bytedance.kmp.live.commonui.feed.QueryType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ExT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C385640ExT<P, R> {
    public final List<R> LIZ;
    public final DuxStatusEnum LIZIZ;
    public final DuxListFooterStatusEnum LIZJ;
    public final QueryType LIZLLL;

    public C385640ExT() {
        this(0);
    }

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C385640ExT) {
            return CheckNpe.checkEqual(((C385640ExT) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FlexListState:%s,%s,%s,%s", LIZIZ());
    }

    public /* synthetic */ C385640ExT(int i) {
        this(CollectionsKt__CollectionsKt.emptyList(), DuxStatusEnum.LOADING, DuxListFooterStatusEnum.HAS_MORE, QueryType.INITIAL);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C385640ExT(List<? extends R> data, DuxStatusEnum status, DuxListFooterStatusEnum footerStatus, QueryType queryType) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(footerStatus, "footerStatus");
        Intrinsics.checkNotNullParameter(queryType, "queryType");
        this.LIZ = data;
        this.LIZIZ = status;
        this.LIZJ = footerStatus;
        this.LIZLLL = queryType;
    }

    public static C385640ExT LIZ(C385640ExT c385640ExT, List data, DuxStatusEnum status, DuxListFooterStatusEnum footerStatus, QueryType queryType, int i) {
        if ((i & 1) != 0) {
            data = c385640ExT.LIZ;
        }
        if ((i & 2) != 0) {
            status = c385640ExT.LIZIZ;
        }
        if ((i & 4) != 0) {
            footerStatus = c385640ExT.LIZJ;
        }
        if ((i & 8) != 0) {
            queryType = c385640ExT.LIZLLL;
        }
        c385640ExT.getClass();
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(footerStatus, "footerStatus");
        Intrinsics.checkNotNullParameter(queryType, "queryType");
        return new C385640ExT(data, status, footerStatus, queryType);
    }
}
