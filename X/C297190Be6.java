package X;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Be6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C297190Be6<T> {
    public final C297170Be4<T> LIZ;

    public C297190Be6(RecyclerView recyclerView, C297180Be5 vhProvider) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(vhProvider, "vhProvider");
        C297170Be4<T> c297170Be4 = new C297170Be4<>(vhProvider);
        this.LIZ = c297170Be4;
        recyclerView.setAdapter(c297170Be4);
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
    }
}
