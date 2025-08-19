package X;

import com.ss.android.ugc.aweme.lvideo.theater.api.model.LoadState;
import com.ss.android.ugc.aweme.lvideo.theater.api.model.PageState;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09JC, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09JC {
    public static final C09JC LIZLLL = new C09JC(PageState.Loading, LoadState.Normal, CollectionsKt__CollectionsKt.emptyList());
    public final PageState LIZ;
    public final LoadState LIZIZ;
    public final List<InterfaceC2383809Fp> LIZJ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C09JC) {
            return CheckNpe.checkEqual(((C09JC) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LVTheaterPageState:%s,%s,%s", LIZIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C09JC(PageState pageState, LoadState loadMoreState, List<? extends InterfaceC2383809Fp> result) {
        Intrinsics.checkNotNullParameter(pageState, "pageState");
        Intrinsics.checkNotNullParameter(loadMoreState, "loadMoreState");
        Intrinsics.checkNotNullParameter(result, "result");
        this.LIZ = pageState;
        this.LIZIZ = loadMoreState;
        this.LIZJ = result;
    }

    public static C09JC LIZ(C09JC c09jc, PageState pageState, LoadState loadMoreState, List result, int i) {
        if ((i & 1) != 0) {
            pageState = c09jc.LIZ;
        }
        if ((i & 2) != 0) {
            loadMoreState = c09jc.LIZIZ;
        }
        if ((i & 4) != 0) {
            result = c09jc.LIZJ;
        }
        c09jc.getClass();
        Intrinsics.checkNotNullParameter(pageState, "pageState");
        Intrinsics.checkNotNullParameter(loadMoreState, "loadMoreState");
        Intrinsics.checkNotNullParameter(result, "result");
        return new C09JC(pageState, loadMoreState, result);
    }
}
