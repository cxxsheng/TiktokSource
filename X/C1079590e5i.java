package X;

import android.view.View;
import android.view.ViewGroup;
import com.bytedance.jedi.ext.adapter.multitype.MultiTypeViewHolder;
import com.bytedance.jedi.ext.adapter.multitype.SingleTypeAdapter;
import com.ss.android.ugc.aweme.comment.model.CommentEmoji;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0e5i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1079590e5i extends SingleTypeAdapter<CommentEmoji> {
    public final List<CommentEmoji> b = new ArrayList();
    public Function3<? super View, ? super CommentEmoji, ? super Integer, Unit> c;
    public String d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.b).size();
    }

    @Override // com.bytedance.jedi.ext.adapter.multitype.SingleTypeAdapter
    public final MultiTypeViewHolder<CommentEmoji> LLLLL(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        C1079570e5g c1079570e5g = new C1079570e5g(parent);
        c1079570e5g.d = this.c;
        c1079570e5g.g = this.d;
        return c1079570e5g;
    }

    @Override // X.C0DW1
    public final Object LLLLIL(int i, boolean z) {
        if (i >= 0 && i < ((ArrayList) this.b).size()) {
            return ((ArrayList) this.b).get(i);
        }
        return null;
    }
}
