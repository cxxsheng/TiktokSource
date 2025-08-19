package X;

import X.InterfaceC1822606yD;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Bu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1864307Bu<Model extends InterfaceC1822606yD> {
    public final ArrayList<Pair<ViewGroup, Integer>> LIZ;
    public final RecyclerView LIZIZ;
    public final InterfaceC1824506yW<Model> LIZJ;

    public C1864307Bu(ArrayList<Pair<ViewGroup, Integer>> layoutList, RecyclerView recyclerView, InterfaceC1824506yW<Model> dataViewBinder) {
        Intrinsics.checkNotNullParameter(layoutList, "layoutList");
        Intrinsics.checkNotNullParameter(dataViewBinder, "dataViewBinder");
        this.LIZ = layoutList;
        this.LIZIZ = recyclerView;
        this.LIZJ = dataViewBinder;
    }
}
