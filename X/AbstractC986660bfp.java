package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.locallife.aweme.groupon.bizmodule.diamond.model.DiamondCardContextState;
import com.bytedance.locallife.aweme.groupon.container.api.model.GrouponColumn;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.o.oseekbar.util.ExtKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bfp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public abstract class AbstractC986660bfp extends RecyclerView.ViewHolder implements InterfaceC986500bfZ {
    public final C986730bfw a;
    public final int b;
    public final C986510bfa c;

    public void i2(C986510bfa group) {
        Intrinsics.checkNotNullParameter(group, "group");
    }

    @Override // X.InterfaceC986500bfZ
    public final void onViewDetachedFromWindow() {
        CrashlyticsWrapper.log("BaseDiamondItemViewHolder", "onViewDetachedFromWindow");
        this.c.onViewDetachedFromWindow();
    }

    @Override // X.InterfaceC986500bfZ
    public final void onViewAttachedToWindow() {
        CrashlyticsWrapper.log("BaseDiamondItemViewHolder", "onViewAttachedToWindow");
        C985670beE c985670beE = this.a.LIZIZ;
        if (c985670beE != null && this.b == GrouponColumn.FULL.getValue()) {
            ViewGroup.LayoutParams layoutParams = this.itemView.getLayoutParams();
            if (layoutParams instanceof StaggeredGridLayoutManager.LayoutParams) {
                StaggeredGridLayoutManager.LayoutParams layoutParams2 = (StaggeredGridLayoutManager.LayoutParams) layoutParams;
                layoutParams2.setFullSpan(true);
                layoutParams2.setMarginStart(-ExtKt.LJ(c985670beE.LJFF));
                layoutParams2.setMarginEnd(-ExtKt.LJ(c985670beE.LJI));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.itemView, layoutParams);
            }
        }
        this.c.onViewAttachedToWindow();
    }

    public void h2(C986590bfi c986590bfi) {
        C986510bfa c986510bfa = this.c;
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        c986510bfa.LIZIZ(c986590bfi, itemView);
    }

    @Override // X.InterfaceC986500bfZ
    public final void LLJJIJIL(DiamondCardContextState contextState) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCardVisible: contextState");
        sb.append(contextState.LIZ);
        CrashlyticsWrapper.log("BaseDiamondItemViewHolder", StringBuilderCache.release(sb));
        this.c.LLJJIJIL(contextState);
    }

    @Override // X.InterfaceC986500bfZ
    public final void u0(DiamondCardContextState contextState) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCardInvisible: contextState");
        sb.append(contextState.LIZ);
        sb.append(' ');
        CrashlyticsWrapper.log("BaseDiamondItemViewHolder", StringBuilderCache.release(sb));
        this.c.u0(contextState);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC986660bfp(C986730bfw vhContext, View itemView, int i) {
        super(itemView);
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = vhContext;
        this.b = i;
        C986510bfa c986510bfa = new C986510bfa();
        i2(c986510bfa);
        this.c = c986510bfa;
    }
}
