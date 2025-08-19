package X;

import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.comment.api.ICommentItem;
import com.ss.android.ugc.aweme.comment.model.CommentItemViewState;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d6Z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1041680d6Z {
    /* JADX WARN: Multi-variable type inference failed */
    public static final ICommentItem LIZ(RecyclerView.ViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(viewHolder, "<this>");
        if (viewHolder instanceof InterfaceC1041550d6M) {
            return ((InterfaceC1041550d6M) viewHolder).LLJJ();
        }
        if (viewHolder instanceof AbstractC1041720d6d) {
            return new CommentItemViewState(((AbstractC1041720d6d) viewHolder).i2());
        }
        return null;
    }
}
