package X;

import android.graphics.Rect;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointClass;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.10A1, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10A1 extends RecyclerView.ItemDecoration {
    public final int a;
    public final int b;
    public final int c;
    public int e;
    public final boolean d = true;
    public final SparseArray<Integer> f = new SparseArray<>();

    public C10A1(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        int itemCount;
        int i;
        int itemCount2;
        int i2;
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        boolean z = true;
        boolean z2 = false;
        if (this.d) {
            int childAdapterPosition = parent.getChildAdapterPosition(view);
            DuxWindowAdaptManager.INSTANCE.getClass();
            BreakPointClass breakPointClassLJIIIZ = DuxWindowAdaptManager.LJIIIZ();
            float fLJFF = DuxWindowAdaptManager.LJFF(null);
            int i3 = (int) (((breakPointClassLJIIIZ.LIZIZ.LIZ / this.a) * fLJFF) + ((r5 - 1) * r6.LIZIZ));
            int i4 = DuxWindowAdaptManager.LJI(null).LIZJ / this.a;
            if (childAdapterPosition >= 0) {
                RecyclerView.Adapter adapter = parent.getAdapter();
                if (adapter != null) {
                    itemCount2 = adapter.getItemCount();
                } else {
                    itemCount2 = this.a;
                }
                int i5 = childAdapterPosition % this.a;
                if (i5 == 0) {
                    z2 = true;
                }
                if (this.f.get(i5) == null) {
                    SparseArray<Integer> sparseArray = this.f;
                    if (z2) {
                        i2 = this.b;
                        this.e = i4 - (i3 + i2);
                    } else {
                        i2 = this.c - this.e;
                        this.e = i4 - (i3 + i2);
                    }
                    sparseArray.put(i5, Integer.valueOf(i2));
                }
                Integer num = this.f.get(i5);
                if (num != null) {
                    outRect.left = num.intValue();
                }
                if (itemCount2 - childAdapterPosition > this.a) {
                    outRect.bottom = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("left: ");
                sb.append(outRect.left);
                C109X.LIZ("PadChannelMultiRowSection", StringBuilderCache.release(sb));
                return;
            }
            return;
        }
        int childAdapterPosition2 = parent.getChildAdapterPosition(view);
        int i6 = C19245610Ax.LIZ / this.a;
        if (childAdapterPosition2 < 0) {
            return;
        }
        RecyclerView.Adapter adapter2 = parent.getAdapter();
        if (adapter2 != null) {
            itemCount = adapter2.getItemCount();
        } else {
            itemCount = this.a;
        }
        int i7 = childAdapterPosition2 % this.a;
        if (i7 != 0) {
            z = false;
        }
        if (this.f.get(i7) == null) {
            SparseArray<Integer> sparseArray2 = this.f;
            if (z) {
                i = this.b;
                this.e = i6 - i;
            } else {
                i = this.c - this.e;
                this.e = i6 - i;
            }
            sparseArray2.put(i7, Integer.valueOf(i));
        }
        Integer num2 = this.f.get(i7);
        if (num2 != null) {
            outRect.left = num2.intValue();
        }
        if (itemCount - childAdapterPosition2 > this.a) {
            outRect.bottom = this.c;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("left: ");
        sb2.append(outRect.left);
        C109X.LIZ("PadChannelMultiRowSection", StringBuilderCache.release(sb2));
    }
}
