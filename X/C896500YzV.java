package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.vlayout.LayoutHelper;
import com.alibaba.android.vlayout.layout.StaggeredGridLayoutHelper;
import com.ss.ugc.android.cachalot.api.Trigger;
import com.ss.ugc.android.cachalot.common.container.core.CachalotLayoutManager;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import com.ss.ugc.android.cachalot.core.renderpipeline.FeedCardHost;
import com.ss.ugc.android.cachalot.core.renderpipeline.ICardLocationHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YzV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C896500YzV extends RecyclerView.ViewHolder implements FeedCardHost, ICardLocationHelper, InterfaceC2295661Emf {
    public final RecyclerView a;
    public final CachalotCard<?> b;
    public final CachalotContext c;
    public boolean d;

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.FeedCardHost
    public final CachalotContext getContext() {
        return this.c;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.FeedCardHost
    public final boolean isRefresh() {
        return this.d;
    }

    @Override // X.InterfaceC2295661Emf
    public final void LLI() {
        this.b.afterAsyncBind();
    }

    @Override // X.InterfaceC2295661Emf
    public final void LLL() {
        this.b.afterPreBind();
    }

    @Override // X.InterfaceC2295661Emf
    public final void LLLLLIL() {
        this.b.afterPreBindOnMainThread();
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.FeedCardHost
    public final View getView() {
        return FeedCardHost.DefaultImpls.getView(this);
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.ICardLocationHelper
    public final int getContainerBottom() {
        return this.a.getBottom() + this.a.getPaddingBottom();
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.ICardLocationHelper
    public final int getContainerTop() {
        return this.a.getTop() + this.a.getPaddingTop();
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.ICardLocationHelper
    public final int getCardBottom() {
        RecyclerView.LayoutManager layoutManager = this.a.getLayoutManager();
        Intrinsics.checkNotNull(layoutManager);
        return layoutManager.getDecoratedBottom(this.b.getView());
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.ICardLocationHelper
    public final int getCardLeft() {
        RecyclerView.LayoutManager layoutManager = this.a.getLayoutManager();
        Intrinsics.checkNotNull(layoutManager);
        return layoutManager.getDecoratedLeft(this.b.getView());
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.ICardLocationHelper
    public final int getCardRight() {
        RecyclerView.LayoutManager layoutManager = this.a.getLayoutManager();
        Intrinsics.checkNotNull(layoutManager);
        return layoutManager.getDecoratedRight(this.b.getView());
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.ICardLocationHelper
    public final int getCardTop() {
        RecyclerView.LayoutManager layoutManager = this.a.getLayoutManager();
        Intrinsics.checkNotNull(layoutManager);
        return layoutManager.getDecoratedTop(this.b.getView());
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.FeedCardHost
    public final int getColumnWidth() {
        CachalotLayoutManager cachalotLayoutManager;
        RecyclerView.LayoutManager layoutManager = this.a.getLayoutManager();
        LayoutHelper layoutHelperLJIIZILJ = null;
        if ((layoutManager instanceof CachalotLayoutManager) && (cachalotLayoutManager = (CachalotLayoutManager) layoutManager) != null) {
            layoutHelperLJIIZILJ = cachalotLayoutManager.LJIIZILJ(getPosition());
        }
        if (layoutHelperLJIIZILJ instanceof StaggeredGridLayoutHelper) {
            return ((StaggeredGridLayoutHelper) layoutHelperLJIIZILJ).getColLength();
        }
        return -1;
    }

    @Override // X.InterfaceC2295661Emf
    public final void LLLLLJLJLL(boolean z) {
        this.b.onBindAfterPreBind(z);
    }

    @Override // X.InterfaceC2295661Emf
    public final void z0(Trigger trigger) {
        this.b.onPreBind(trigger);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C896500YzV(RecyclerView recyclerView, CachalotCard<?> feedCard, CachalotContext context) {
        super(feedCard.getView());
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(feedCard, "feedCard");
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = recyclerView;
        this.b = feedCard;
        this.c = context;
        feedCard.setHost(this);
    }
}
