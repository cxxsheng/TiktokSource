package X;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0x9u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1812550x9u extends AbstractC1816740xGf<C1813080xAl> {
    public final String b;
    public final int c;
    public final ArrayList<InterfaceC1812530x9s> d;
    public final C1812540x9t e;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new C1812780xAH(parent, this.e, this.b, this.c);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0x9t] */
    public C1812550x9u(Context context, String roomId, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        this.b = roomId;
        this.c = i;
        this.d = new ArrayList<>();
        this.e = new InterfaceC1812530x9s() { // from class: X.0x9t
            @Override // X.InterfaceC1812530x9s
            public final void LIZ(C1813080xAl effectGameItem) {
                Intrinsics.checkNotNullParameter(effectGameItem, "effectGameItem");
                Iterator<InterfaceC1812530x9s> it = this.LIZ.d.iterator();
                while (it.hasNext()) {
                    it.next().LIZ(effectGameItem);
                }
            }
        };
    }
}
