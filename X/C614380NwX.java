package X;

import android.graphics.Rect;
import android.view.View;
import androidx.core.text.TextUtilsCompat;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NwX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C614380NwX extends RecyclerView.ItemDecoration {
    public final int a;
    public final int b;
    public final int c;

    public C614380NwX(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        int childAdapterPosition = parent.getChildAdapterPosition(view);
        RecyclerView.Adapter adapter = parent.getAdapter();
        if (adapter != null) {
            int itemCount = adapter.getItemCount();
            if (TextUtilsCompat.getLayoutDirectionFromLocale(Locale.getDefault()) == 1) {
                if (childAdapterPosition == 0) {
                    outRect.right = this.a;
                } else {
                    outRect.right = this.b;
                }
                if (childAdapterPosition == itemCount - 1) {
                    outRect.left = this.c;
                    return;
                }
                return;
            }
            if (childAdapterPosition == 0) {
                outRect.left = this.a;
            } else {
                outRect.left = this.b;
            }
            if (childAdapterPosition != itemCount - 1) {
                return;
            }
            outRect.right = this.c;
        }
    }
}
