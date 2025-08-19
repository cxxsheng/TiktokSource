package X;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15T2, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15T2 extends RecyclerView.ViewHolder {
    public static final /* synthetic */ int b = 0;
    public final C15TZ a;

    public final void onViewDetachedFromWindow() {
        Iterator it = ((ArrayList) this.a.o).iterator();
        while (it.hasNext()) {
            ((C20567515Ti) it.next()).a.stop();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15T2(C15TZ view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.a = view;
    }
}
