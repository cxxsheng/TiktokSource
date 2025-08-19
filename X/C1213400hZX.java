package X;

import android.content.Context;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hZX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1213400hZX implements InterfaceC1213390hZW {
    public final RecyclerView LIZ;

    @Override // X.InterfaceC1213390hZW
    public final int LJI() {
        return -1;
    }

    @Override // X.InterfaceC1213390hZW
    public final boolean LJIIIIZZ() {
        return false;
    }

    @Override // X.InterfaceC1213390hZW
    public final List<String> LJIIJ() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // X.InterfaceC1213390hZW
    public final Context getContext() {
        Context context = this.LIZ.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return context;
    }

    @Override // X.InterfaceC1213390hZW
    public final int LJII() {
        RecyclerView.LayoutManager layoutManager = this.LIZ.getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            return ((LinearLayoutManager) layoutManager).findLastVisibleItemPosition();
        }
        if (layoutManager instanceof StaggeredGridLayoutManager) {
            int[] iArrFindLastVisibleItemPositions = ((StaggeredGridLayoutManager) layoutManager).findLastVisibleItemPositions(null);
            Intrinsics.checkNotNullExpressionValue(iArrFindLastVisibleItemPositions, "findLastVisibleItemPositions(...)");
            return ArraysKt___ArraysKt.last(iArrFindLastVisibleItemPositions);
        }
        return -1;
    }

    @Override // X.InterfaceC1213390hZW
    public final int LJIIIZ() {
        RecyclerView.LayoutManager layoutManager = this.LIZ.getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            return ((LinearLayoutManager) layoutManager).findFirstVisibleItemPosition();
        }
        if (layoutManager instanceof StaggeredGridLayoutManager) {
            int[] iArrFindFirstVisibleItemPositions = ((StaggeredGridLayoutManager) layoutManager).findFirstVisibleItemPositions(null);
            Intrinsics.checkNotNullExpressionValue(iArrFindFirstVisibleItemPositions, "findFirstVisibleItemPositions(...)");
            return ArraysKt___ArraysKt.first(iArrFindFirstVisibleItemPositions);
        }
        return -1;
    }

    public C1213400hZX(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.LIZ = recyclerView;
    }
}
