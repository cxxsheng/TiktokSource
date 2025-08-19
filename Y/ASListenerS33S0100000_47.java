package Y;

import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.bullet.novel.FastScroller;
import com.ss.android.ugc.aweme.bullet.reader.NovelMenuLayout;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public class ASListenerS33S0100000_47 extends RecyclerView.OnScrollListener {
    public final int $t;
    public Object l0;

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        switch (this.$t) {
            case 0:
                onScrolled$0(this, recyclerView, i, i2);
                break;
            case 1:
                onScrolled$1(this, recyclerView, i, i2);
                break;
            default:
                super.onScrolled(recyclerView, i, i2);
                break;
        }
    }

    public ASListenerS33S0100000_47(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onScrolled$1(ASListenerS33S0100000_47 aSListenerS33S0100000_47, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        ((NovelMenuLayout) aSListenerS33S0100000_47.l0).LJIIL(recyclerView);
    }

    public static final void onScrolled$0(ASListenerS33S0100000_47 aSListenerS33S0100000_47, RecyclerView recyclerView, int i, int i2) {
        RecyclerView recyclerView2;
        int height;
        int i3;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        FastScroller fastScroller = (FastScroller) aSListenerS33S0100000_47.l0;
        if (!fastScroller.f && (recyclerView2 = fastScroller.a) != null) {
            float fComputeVerticalScrollOffset = recyclerView2.computeVerticalScrollOffset() / (recyclerView2.computeVerticalScrollRange() - recyclerView2.computeVerticalScrollExtent());
            if (fastScroller.g) {
                height = fastScroller.getHeight();
                i3 = fastScroller.c;
            } else {
                height = fastScroller.getHeight();
                i3 = fastScroller.c;
            }
            fastScroller.e = fComputeVerticalScrollOffset * (height - i3);
            fastScroller.invalidate();
        }
    }
}
