package X;

import android.content.Context;
import android.graphics.Rect;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointClass;
import com.ss.android.ugc.aweme.pad_impl.channel.viewmodel.ChannelDataViewModel;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.10B6, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10B6 extends C10B4 {
    @Override // X.C10BA
    public final RecyclerView.ItemDecoration LLLLLZ() {
        return new RecyclerView.ItemDecoration() { // from class: X.10A4
            public int a;
            public int b;
            public int c;
            public boolean d;
            public final SparseArray<Integer> e = new SparseArray<>();

            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                boolean z;
                int i;
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                if (!this.d) {
                    DuxWindowAdaptManager.INSTANCE.getClass();
                    C815570VsG c815570VsG = DuxWindowAdaptManager.LJIIIZ().LIZIZ;
                    this.b = c815570VsG.LIZJ;
                    this.c = c815570VsG.LIZIZ;
                    this.d = true;
                }
                int childAdapterPosition = parent.getChildAdapterPosition(view) - this.f.E;
                DuxWindowAdaptManager.INSTANCE.getClass();
                BreakPointClass breakPointClassLJIIIZ = DuxWindowAdaptManager.LJIIIZ();
                float fLJFF = DuxWindowAdaptManager.LJFF(null);
                int i2 = (int) (((breakPointClassLJIIIZ.LIZIZ.LIZ / this.f.G) * fLJFF) + ((r3 - 1) * r5.LIZIZ));
                int i3 = DuxWindowAdaptManager.LJI(null).LIZJ / this.f.G;
                if (childAdapterPosition >= 0) {
                    RecyclerView.Adapter adapter = parent.getAdapter();
                    if (adapter != null) {
                        adapter.getItemCount();
                    }
                    int i4 = childAdapterPosition % this.f.G;
                    if (i4 == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (this.e.get(i4) == null) {
                        SparseArray<Integer> sparseArray = this.e;
                        if (z) {
                            i = this.b;
                            this.a = i3 - (i2 + i);
                        } else {
                            i = this.c - this.a;
                            this.a = i3 - (i2 + i);
                        }
                        sparseArray.put(i4, Integer.valueOf(i));
                    }
                    Integer num = this.e.get(i4);
                    if (num != null) {
                        outRect.left = num.intValue();
                    }
                    outRect.bottom = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
            }
        };
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10B6(C10CJ pageKey, String str, RecyclerView recyclerView, ChannelDataViewModel mainViewModel, Context ctx) {
        super(pageKey, str, recyclerView, mainViewModel, ctx);
        Intrinsics.checkNotNullParameter(pageKey, "pageKey");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(mainViewModel, "mainViewModel");
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.x.setViewCacheExtension(this.R);
    }
}
