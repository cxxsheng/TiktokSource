package X;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.comment.model.Comment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d6d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public abstract class AbstractC1041720d6d<T> extends RecyclerView.ViewHolder {
    public void LJJIIJ() {
    }

    public abstract void h2(Context context, C0YVN c0yvn);

    public Comment i2() {
        return null;
    }

    public abstract void j2();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1041720d6d(C1069200dox itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }
}
