package X;

import androidx.lifecycle.LiveData;
import androidx.paging.PagedList;
import com.bytedance.android.ec.core.data.LoadingStatus;
import com.bytedance.android.ec.core.data.PagingLoadingStatus;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Di3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C350600Di3<T> {
    public final LiveData<PagedList<T>> LIZ;
    public final LiveData<PagingLoadingStatus> LIZIZ;
    public final LiveData<LoadingStatus> LIZJ;
    public final Function0<Unit> LIZLLL;
    public final Function0<Unit> LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C350600Di3) {
            return CheckNpe.checkEqual(((C350600Di3) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Listing:%s,%s,%s,%s,%s", LIZ());
    }

    public C350600Di3(LiveData<PagedList<T>> pagedList, LiveData<PagingLoadingStatus> pagingLoadingStatus, LiveData<LoadingStatus> refreshLoadingStatus, Function0<Unit> refresh, Function0<Unit> retry) {
        Intrinsics.checkNotNullParameter(pagedList, "pagedList");
        Intrinsics.checkNotNullParameter(pagingLoadingStatus, "pagingLoadingStatus");
        Intrinsics.checkNotNullParameter(refreshLoadingStatus, "refreshLoadingStatus");
        Intrinsics.checkNotNullParameter(refresh, "refresh");
        Intrinsics.checkNotNullParameter(retry, "retry");
        this.LIZ = pagedList;
        this.LIZIZ = pagingLoadingStatus;
        this.LIZJ = refreshLoadingStatus;
        this.LIZLLL = refresh;
        this.LJ = retry;
    }
}
