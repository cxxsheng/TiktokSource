package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08SL, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08SL extends RecyclerView.ViewHolder {
    public final C08SK a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C08SL(View itemView, C08SK callback) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.a = callback;
    }
}
