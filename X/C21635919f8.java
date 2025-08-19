package X;

import androidx.recyclerview.widget.RecyclerView;
import java.util.HashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19f8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21635919f8 {
    public static final HashMap<Integer, C1019740cXB> LIZ = new HashMap<>();

    @JvmStatic
    public static final void LIZ(RecyclerView recyclerView, InterfaceC1017920cUF onHasMoreListener) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(onHasMoreListener, "onHasMoreListener");
        recyclerView.addOnScrollListener(new C1360040lO3());
        recyclerView.addOnScrollListener(new C1019740cXB(recyclerView, onHasMoreListener, 4));
    }

    @JvmStatic
    public static final void LIZIZ(RecyclerView recyclerView, InterfaceC1017920cUF onHasMoreListener) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(onHasMoreListener, "onHasMoreListener");
        recyclerView.addOnScrollListener(new C1360040lO3());
        C1019740cXB c1019740cXB = new C1019740cXB(recyclerView, onHasMoreListener, 4);
        LIZ.put(Integer.valueOf(recyclerView.hashCode()), c1019740cXB);
        recyclerView.addOnScrollListener(c1019740cXB);
    }

    @JvmStatic
    public static final void LIZJ(RecyclerView recyclerView, InterfaceC1017920cUF onHasMoreListener, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(onHasMoreListener, "onHasMoreListener");
        C1019740cXB c1019740cXB = LIZ.get(Integer.valueOf(recyclerView.hashCode()));
        if (c1019740cXB != null) {
            recyclerView.removeOnScrollListener(c1019740cXB);
            recyclerView.addOnScrollListener(new C1019740cXB(recyclerView, onHasMoreListener, i));
        }
    }
}
