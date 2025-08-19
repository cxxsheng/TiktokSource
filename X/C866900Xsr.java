package X;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchRecomWordModel;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.model.SearchCardStaggerModel;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.quick.module.root.StaggerCardVideoRootModule;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.viewholder.vh.SearchStaggerBaseStaggerQuickViewHolder;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0Xsr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C866900Xsr extends SearchStaggerBaseStaggerQuickViewHolder {
    public static final /* synthetic */ int A = 0;

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.viewholder.vh.SearchStaggerBaseStaggerQuickViewHolder
    public final void l2() throws JSONException {
        this.f9474t.unbind(StaggerCardVideoRootModule.class);
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.viewholder.vh.SearchStaggerBaseStaggerQuickViewHolder
    public final void k2() {
        QUIManager qUIManager = this.f9474t;
        qUIManager.setFragment(this.h);
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        StaggerCardVideoRootModule staggerCardVideoRootModule = new StaggerCardVideoRootModule(itemView, (C863560XnT) this.z.getValue());
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        qUIManager.init(staggerCardVideoRootModule, context, C866890Xsq.LIZIZ);
        this.s.add(qUIManager);
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.viewholder.vh.SearchStaggerBaseStaggerQuickViewHolder
    public final void j2(SearchCardStaggerModel qModel) {
        Intrinsics.checkNotNullParameter(qModel, "qModel");
        this.f9474t.bind(StaggerCardVideoRootModule.class, qModel);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C866900Xsr(View itemView, Fragment fragment, SearchRecomWordModel searchRecomWordModel, C0ZHL c0zhl, C1074360dxH c1074360dxH, InterfaceC872300Y3t interfaceC872300Y3t, C0Y11 c0y11, a0 a0Var, String eventType) {
        super(itemView, fragment, searchRecomWordModel, c0zhl, c1074360dxH, interfaceC872300Y3t, c0y11, a0Var, eventType);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
    }
}
