package X;

import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.concatadapter.ConcatAdapter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FFH, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FFH {
    public final ConcatAdapter LIZ;
    public final RecyclerView.Adapter<?> LIZIZ;
    public final RecyclerView.Adapter<?> LIZJ;
    public final RecyclerView.Adapter<?> LIZLLL;

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZIZ(boolean z) {
        if (z) {
            LIZ(this.LIZIZ);
        } else {
            this.LIZ.LLLLLIL(this.LIZIZ);
        }
    }

    public final void LIZ(RecyclerView.Adapter<?> adapter) {
        int i;
        int i2 = 0;
        if (this.LIZ.LLLLL(this.LIZIZ) == 0) {
            i = 1;
        } else {
            i = 0;
        }
        if (!Intrinsics.areEqual(adapter, this.LIZIZ)) {
            if (Intrinsics.areEqual(adapter, this.LIZJ) || Intrinsics.areEqual(adapter, this.LIZLLL)) {
                i2 = i;
            } else {
                return;
            }
        }
        ConcatAdapter concatAdapter = this.LIZ;
        concatAdapter.getClass();
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        concatAdapter.a.LIZ(i2, adapter);
    }

    public C0FFH(ConcatAdapter concatAdapter, C0FGY guideCellAdapter, C0FGY emptyCellAdapter, RecyclerView.Adapter bizAdapterWrapper) {
        Intrinsics.checkNotNullParameter(concatAdapter, "concatAdapter");
        Intrinsics.checkNotNullParameter(guideCellAdapter, "guideCellAdapter");
        Intrinsics.checkNotNullParameter(emptyCellAdapter, "emptyCellAdapter");
        Intrinsics.checkNotNullParameter(bizAdapterWrapper, "bizAdapterWrapper");
        this.LIZ = concatAdapter;
        this.LIZIZ = guideCellAdapter;
        this.LIZJ = emptyCellAdapter;
        this.LIZLLL = bizAdapterWrapper;
    }
}
