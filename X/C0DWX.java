package X;

import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DWX, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DWX {
    public static final int LIZ(RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        C986390bfO c986390bfO = recyclerView.getRecycledViewPool().mScrap.get(i);
        if (c986390bfO != null) {
            return c986390bfO.LIZIZ;
        }
        return -1;
    }
}
