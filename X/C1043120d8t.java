package X;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.comment.adapter.CommentStatusViewHolder;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d8t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1043120d8t extends AbstractC1040700d4z {
    @Override // X.AbstractC1040700d4z
    public final int LJI() {
        return -1;
    }

    @Override // X.InterfaceC1042970d8e
    public final RecyclerView.ViewHolder LIZJ(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new CommentStatusViewHolder(new DmtStatusView(parent.getContext()), LJFF().getFragment());
    }

    @Override // X.InterfaceC1042970d8e
    public final void LIZ(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof CommentStatusViewHolder) {
            CommentStatusViewHolder commentStatusViewHolder = (CommentStatusViewHolder) holder;
            LJFF().LJ();
            commentStatusViewHolder.m2(commentStatusViewHolder.n);
            commentStatusViewHolder.u2(commentStatusViewHolder.itemView, commentStatusViewHolder.n);
            EventBusWrapper.register(commentStatusViewHolder);
        }
    }
}
