package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.162R, reason: invalid class name */
/* loaded from: classes38.dex */
public abstract class C162R<T> extends RecyclerView.ViewHolder implements InterfaceC1858980yMn {
    public final View a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C162R(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.a = view;
    }
}
