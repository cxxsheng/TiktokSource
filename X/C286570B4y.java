package X;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.common.impl.debugtool.DebugMode;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0B4y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C286570B4y extends ListAdapter<C286490B4q, C0B51> {
    public final List<C286490B4q> b;
    public final Function0<DebugMode> c;

    @Override // androidx.recyclerview.widget.ListAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.b.size();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C286570B4y(List<C286490B4q> voList, Function0<? extends DebugMode> debugMode) {
        super(new DiffUtil.ItemCallback<C286490B4q>() { // from class: X.0B53
            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final boolean areContentsTheSame(C286490B4q pre, C286490B4q post) {
                Intrinsics.checkNotNullParameter(pre, "pre");
                Intrinsics.checkNotNullParameter(post, "post");
                return Intrinsics.areEqual(pre, post);
            }

            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final boolean areItemsTheSame(C286490B4q c286490B4q, C286490B4q c286490B4q2) {
                C286490B4q pre = c286490B4q;
                C286490B4q post = c286490B4q2;
                Intrinsics.checkNotNullParameter(pre, "pre");
                Intrinsics.checkNotNullParameter(post, "post");
                return Intrinsics.areEqual(pre.LIZ, post.LIZ);
            }
        });
        Intrinsics.checkNotNullParameter(voList, "voList");
        Intrinsics.checkNotNullParameter(debugMode, "debugMode");
        this.b = voList;
        this.c = debugMode;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new C0B51(new C286560B4x(context, this.c));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C0B51 holder = (C0B51) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        C286490B4q jsonDisplayVO = this.b.get(i);
        holder.getClass();
        Intrinsics.checkNotNullParameter(jsonDisplayVO, "jsonDisplayVO");
        ViewGroup viewGroup = holder.a;
        Intrinsics.checkNotNull(viewGroup, "null cannot be cast to non-null type com.bytedance.android.ec.common.impl.debugtool.VisitListItemView");
        ((C286560B4x) viewGroup).LIZ(jsonDisplayVO);
    }
}
