package X;

import android.graphics.Rect;
import android.util.SparseIntArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointClass;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10A0, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10A0 extends RecyclerView.ItemDecoration {
    public final int a;
    public final int b;
    public final int c;
    public final Function0<? extends List<Pair<Integer, Integer>>> d;
    public int e;
    public final SparseIntArray f;

    public C10A0(int i, int i2, int i3, Function0<? extends List<Pair<Integer, Integer>>> columnRowInfoListGetter) {
        Intrinsics.checkNotNullParameter(columnRowInfoListGetter, "columnRowInfoListGetter");
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = columnRowInfoListGetter;
        this.f = new SparseIntArray();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        int itemCount;
        int i;
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        DuxWindowAdaptManager.INSTANCE.getClass();
        BreakPointClass breakPointClassLJIIIZ = DuxWindowAdaptManager.LJIIIZ();
        float fLJFF = DuxWindowAdaptManager.LJFF(null);
        C192432109z c192432109z = C192432109z.LIZJ;
        int iIntValue = this.d.invoke().get(C192428109v.LIZ(breakPointClassLJIIIZ)).getFirst().intValue();
        int childAdapterPosition = parent.getChildAdapterPosition(view);
        boolean z = true;
        float f = (iIntValue * fLJFF) + ((iIntValue - 1) * breakPointClassLJIIIZ.LIZIZ.LIZIZ);
        float fLIZIZ = f - C085A.LIZIZ((this.a + 1) * 12);
        float f2 = this.a;
        int i2 = (int) (fLIZIZ / f2);
        int i3 = (int) (f / f2);
        if (childAdapterPosition >= 0) {
            RecyclerView.Adapter adapter = parent.getAdapter();
            if (adapter != null) {
                itemCount = adapter.getItemCount();
            } else {
                itemCount = this.a;
            }
            int i4 = childAdapterPosition % this.a;
            if (i4 != 0) {
                z = false;
            }
            if (this.f.get(i4) == 0) {
                SparseIntArray sparseIntArray = this.f;
                if (z) {
                    i = this.b;
                    this.e = i3 - (i2 + i);
                } else {
                    i = this.c - this.e;
                    this.e = i3 - (i2 + i);
                }
                sparseIntArray.put(i4, i);
            }
            outRect.left = this.f.get(i4);
            if (itemCount - childAdapterPosition > this.a) {
                outRect.bottom = this.c;
            }
        }
    }
}
