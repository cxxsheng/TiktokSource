package X;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.model.SearchCardStaggerModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.search.visualsearch.container.quick.module.VisualCardVideoRootModule;
import com.ss.android.ugc.aweme.search.visualsearch.container.vh.viewholder.VisualSearchBaseStaggerQuickViewHolder;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0Xyi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C870530Xyi extends VisualSearchBaseStaggerQuickViewHolder {
    public static final /* synthetic */ int v = 0;
    public QUIManager u;

    @Override // com.ss.android.ugc.aweme.search.visualsearch.container.vh.viewholder.VisualSearchBaseStaggerQuickViewHolder, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.search.visualsearch.container.vh.viewholder.VisualSearchBaseStaggerQuickViewHolder
    public final void m2() throws JSONException {
        QUIManager qUIManager = this.u;
        if (qUIManager != null) {
            qUIManager.unbind(VisualCardVideoRootModule.class);
        }
    }

    @Override // com.ss.android.ugc.aweme.search.visualsearch.container.vh.viewholder.VisualSearchBaseStaggerQuickViewHolder
    public final void l2() {
        if (this.u == null) {
            this.u = new QUIManager();
        }
        QUIManager qUIManager = this.u;
        if (qUIManager != null) {
            View itemView = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            this.f12202t.getValue();
            VisualCardVideoRootModule visualCardVideoRootModule = new VisualCardVideoRootModule(itemView);
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            qUIManager.init(visualCardVideoRootModule, context, C220100mK.LIZ);
            this.r.add(qUIManager);
        }
    }

    @Override // com.ss.android.ugc.aweme.search.visualsearch.container.vh.viewholder.VisualSearchBaseStaggerQuickViewHolder
    public final void j2(SearchCardStaggerModel qModel) {
        Intrinsics.checkNotNullParameter(qModel, "qModel");
        QUIManager qUIManager = this.u;
        if (qUIManager != null) {
            qUIManager.bind(VisualCardVideoRootModule.class, qModel);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C870530Xyi(C08LN itemView, Fragment fragment, C1074360dxH diggAwemeListener, String eventType, String str) {
        C871010XzU c871010XzU = C871010XzU.a;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(diggAwemeListener, "diggAwemeListener");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        super(itemView, fragment, diggAwemeListener, c871010XzU, eventType, str);
    }
}
