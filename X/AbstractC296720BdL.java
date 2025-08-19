package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BdL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public abstract class AbstractC296720BdL<T> extends RecyclerView.ViewHolder {
    public abstract void h2(T t2);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC296720BdL(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }
}
