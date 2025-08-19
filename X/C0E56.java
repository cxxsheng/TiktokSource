package X;

import android.content.Context;
import android.graphics.Rect;
import android.os.Handler;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0E56, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0E56 extends C0E58 {
    public Handler LIZLLL;
    public final /* synthetic */ C0E54 LJ;

    /* JADX WARN: Illegal instructions before constructor call */
    public C0E56(C0E54 c0e54) {
        this.LJ = c0e54;
        Context context = c0e54.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        super(context);
        new Rect();
        new Rect();
    }

    public final void LIZ(RecyclerView recyclerView) {
        RecyclerView.OnScrollListener firstFpsHook = this.LJ.getFirstFpsHook();
        if (firstFpsHook != null && recyclerView != null) {
            recyclerView.removeOnScrollListener(firstFpsHook);
        }
        RecyclerView.OnScrollListener secondFpsHook = this.LJ.getSecondFpsHook();
        if (secondFpsHook != null) {
            if (recyclerView != null) {
                recyclerView.removeOnScrollListener(secondFpsHook);
            } else {
                return;
            }
        } else if (recyclerView == null) {
            return;
        }
        recyclerView.removeOnScrollListener(this.LJ.l);
    }
}
