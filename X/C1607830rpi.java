package X;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.livesdk.chatroom.ui.VSInputPanelAttrs;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rpi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public class C1607830rpi {
    /* JADX WARN: Type inference failed for: r2v5, types: [X.05WO] */
    public static C05WO LIZ(AbstractC1607590rpK abstractC1607590rpK) {
        VSInputPanelAttrs vSInputPanelAttrsLJIIZILJ;
        final int iLIZJ;
        float f = 2;
        final int iLJIJ = (int) ((((C1621630sBy.LJIJ() - (C1621630sBy.LIZIZ(99.0f) * 3)) - (C1621630sBy.LIZIZ(16.0f) * f)) / f) - C1621630sBy.LIZIZ(5.0f));
        if (iLJIJ <= 0 || iLJIJ >= C1621630sBy.LIZJ(16.0f)) {
            iLJIJ = C1621630sBy.LIZJ(16.0f);
        }
        VSInputPanelAttrs vSInputPanelAttrsLJIIZILJ2 = abstractC1607590rpK.LJIIZILJ();
        if ((vSInputPanelAttrsLJIIZILJ2 != null && vSInputPanelAttrsLJIIZILJ2.isPortrait()) || ((vSInputPanelAttrsLJIIZILJ = abstractC1607590rpK.LJIIZILJ()) != null && vSInputPanelAttrsLJIIZILJ.isPad())) {
            iLIZJ = C1621630sBy.LIZJ(16.0f);
        } else {
            iLIZJ = C1621630sBy.LIZJ(60.0f);
        }
        final int iLIZJ2 = C1621630sBy.LIZJ(16.0f);
        return new RecyclerView.ItemDecoration(iLJIJ, iLIZJ, iLIZJ2) { // from class: X.05WO
            public final int a;
            public final int b;
            public final int c;

            {
                this.a = iLJIJ;
                this.b = iLIZJ;
                this.c = iLIZJ2;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                int childAdapterPosition = parent.getChildAdapterPosition(view);
                if (childAdapterPosition == 0) {
                    outRect.left = this.b;
                } else if (childAdapterPosition == state.getItemCount() - 1) {
                    outRect.left = this.a;
                    outRect.right = this.c;
                } else {
                    outRect.left = this.a;
                }
            }
        };
    }
}
