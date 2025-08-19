package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.comment.api.ICommentItem;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dAm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public abstract class AbstractC1044290dAm<Item extends ICommentItem> extends RecyclerView.ViewHolder {
    public final View a;
    public Item b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1044290dAm(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = itemView;
    }
}
