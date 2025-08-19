package X;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d5A, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1040810d5A extends AbstractC1041740d6f {
    @Override // X.InterfaceC1042970d8e
    public final List<Integer> LIZIZ() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // X.InterfaceC1042970d8e
    public final void LIZ(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        C1041540d6L.LIZ(holder, LJFF(), i);
    }

    @Override // X.InterfaceC1042970d8e
    public final RecyclerView.ViewHolder LIZJ(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return LJFF().LIZLLL().LIZLLL(i, parent);
    }
}
