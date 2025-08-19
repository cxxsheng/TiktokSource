package X;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lRG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1362030lRG extends AbstractC1362090lRM<Emoji> implements InterfaceC1812630xA2 {
    public final Context c;
    public final List<InterfaceC1362060lRJ> d;

    public C1362030lRG(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = context;
        new ArrayList();
        this.d = new ArrayList();
    }

    @Override // X.InterfaceC1812630xA2
    public final void LJJJJI(float f) {
        Iterator<InterfaceC1362060lRJ> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().k1(f);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        C1362020lRF c1362020lRF = new C1362020lRF(this, this.c, viewGroup);
        ((ArrayList) this.d).add(c1362020lRF);
        return c1362020lRF;
    }
}
