package X;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BnR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2219701BnR extends RecyclerView.ViewHolder {
    public final C2219641BnL a;
    public final StaggeredGridLayoutManager.LayoutParams b;

    public final void h2(boolean z) {
        if (z) {
            C2219641BnL c2219641BnL = this.a;
            if (c2219641BnL.b != 1) {
                c2219641BnL.setVisibility(0);
                c2219641BnL.setStatus(1);
                return;
            }
            return;
        }
        C2219641BnL c2219641BnL2 = this.a;
        if (c2219641BnL2.b != 1) {
            return;
        }
        c2219641BnL2.LIZIZ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2219701BnR(C2271711Dp8 c2271711Dp8, C2219641BnL itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = itemView;
        StaggeredGridLayoutManager.LayoutParams layoutParams = new StaggeredGridLayoutManager.LayoutParams(-1, -2);
        layoutParams.setFullSpan(true);
        this.b = layoutParams;
        int i = c2271711Dp8.e;
        if (i != -1) {
            if (i != 0) {
                if (i == 1) {
                    itemView.setVisibility(0);
                    itemView.setStatus(0);
                }
            } else {
                itemView.setVisibility(0);
                itemView.setStatus(1);
            }
        } else {
            itemView.LIZIZ();
        }
        itemView.setEmptyViewMessage("暂时没有更多了");
        itemView.setErrorViewMessage("没有找到相关视频");
    }
}
