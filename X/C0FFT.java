package X;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FFT, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FFT {
    public static final /* synthetic */ C0FFT LIZ = new C0FFT();
    public static final C0FFV LIZIZ = new C0FFU() { // from class: X.0FFV
        @Override // X.C0FFU
        public final int getSpanCount() {
            return 1;
        }

        @Override // X.C0FFU
        public final GridLayoutManager.SpanSizeLookup LJJJLZIJ() {
            return new GridLayoutManager.SpanSizeLookup() { // from class: X.0FFW
                @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
                public final int getSpanSize(int i) {
                    return this.getSpanCount();
                }
            };
        }

        @Override // X.C0FFU
        public final AbstractC192319105q LLJILLL() {
            return new AbstractC192319105q() { // from class: X.0FFi
                @Override // X.AbstractC192319105q
                public final void LIZLLL(Rect outRect, View view, RecyclerView parent, RecyclerView.State state, int i) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    outRect.set(0, 0, 0, 0);
                }
            };
        }
    };
}
