package X;

import android.content.Context;
import android.graphics.Rect;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DtH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C357560DtH extends C357570DtI {
    public final /* synthetic */ C357550DtG LIZLLL;

    /* JADX WARN: Illegal instructions before constructor call */
    public C357560DtH(C357550DtG c357550DtG) {
        this.LIZLLL = c357550DtG;
        Context context = c357550DtG.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        super(context);
        new Rect();
        new Rect();
    }

    public final void LIZ(RecyclerView recyclerView) {
        RecyclerView.OnScrollListener firstFpsHook = this.LIZLLL.getFirstFpsHook();
        if (firstFpsHook != null && recyclerView != null) {
            recyclerView.removeOnScrollListener(firstFpsHook);
        }
        RecyclerView.OnScrollListener secondFpsHook = this.LIZLLL.getSecondFpsHook();
        if (secondFpsHook != null) {
            if (recyclerView != null) {
                recyclerView.removeOnScrollListener(secondFpsHook);
            } else {
                return;
            }
        } else if (recyclerView == null) {
            return;
        }
        recyclerView.removeOnScrollListener(this.LIZLLL.l);
    }
}
