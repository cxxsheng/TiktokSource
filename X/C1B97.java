package X;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B97, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1B97 implements C1B99 {
    public final View LIZ;
    public final Rect LIZIZ;

    @Override // X.C1B99
    public final Rect LIZ() {
        Rect rect = this.LIZIZ;
        this.LIZ.getGlobalVisibleRect(rect);
        return rect;
    }

    public C1B97(RecyclerView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ = view;
        this.LIZIZ = new Rect();
    }
}
