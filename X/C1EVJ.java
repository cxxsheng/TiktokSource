package X;

import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EVJ, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EVJ {
    public final RecyclerView LIZ;
    public final RecyclerView.ViewHolder LIZIZ;
    public final int LIZJ;
    public final RecyclerView.ViewHolder LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final int LJI;

    public C1EVJ(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, int i, RecyclerView.ViewHolder target, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(target, "target");
        this.LIZ = recyclerView;
        this.LIZIZ = viewHolder;
        this.LIZJ = i;
        this.LIZLLL = target;
        this.LJ = i2;
        this.LJFF = i3;
        this.LJI = i4;
    }
}
