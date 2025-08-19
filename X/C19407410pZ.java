package X;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.friends.ui.FindFriendsHorizontalChannelView;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10pZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19407410pZ extends RecyclerView.Adapter<C19407510pa> {
    public final List<C19381010lJ> a;
    public final Function1<String, Unit> b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    public C19407410pZ(List items, Function1 listener) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = items;
        this.b = listener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new C19407510pa(new FindFriendsHorizontalChannelView(context));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C19407510pa holder = (C19407510pa) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        C19381010lJ c19381010lJ = (C19381010lJ) CollectionsKt___CollectionsKt.getOrNull(this.a, i);
        if (c19381010lJ != null) {
            FindFriendsHorizontalChannelView findFriendsHorizontalChannelView = holder.a;
            findFriendsHorizontalChannelView.setChannelClickListener(new ALambdaS922S0100000_38(this, 492));
            findFriendsHorizontalChannelView.LIZ(c19381010lJ, getItemCount());
        }
    }
}
