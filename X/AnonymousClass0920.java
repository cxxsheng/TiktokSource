package X;

import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0920, reason: invalid class name */
/* loaded from: classes45.dex */
public final class AnonymousClass0920 {
    public static final int LIZ(RecyclerView.ViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(viewHolder, "<this>");
        int adapterPosition = viewHolder.getAdapterPosition();
        if (adapterPosition < 0) {
            return 0;
        }
        return adapterPosition;
    }
}
