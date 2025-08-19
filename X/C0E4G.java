package X;

import androidx.lifecycle.LiveData;
import androidx.paging.PagedList;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0E4G, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0E4G<T> {
    public final LiveData<PagedList<T>> LIZ;
    public final Function1<Integer, Unit> LIZIZ;
    public final Function1<Boolean, Unit> LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0E4G) {
            return CheckNpe.checkEqual(((C0E4G) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PagingListing:%s,%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0E4G(LiveData<PagedList<T>> pagedList, Function1<? super Integer, Unit> refresh, Function1<? super Boolean, Unit> retryLoadMore) {
        Intrinsics.checkNotNullParameter(pagedList, "pagedList");
        Intrinsics.checkNotNullParameter(refresh, "refresh");
        Intrinsics.checkNotNullParameter(retryLoadMore, "retryLoadMore");
        this.LIZ = pagedList;
        this.LIZIZ = refresh;
        this.LIZJ = retryLoadMore;
    }
}
