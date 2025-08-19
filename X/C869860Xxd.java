package X;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.model.SearchCardStaggerModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.search.visualsearch.container.quick.module.root.VisualCardPictureRootModule;
import com.ss.android.ugc.aweme.search.visualsearch.container.vh.viewholder.VisualSearchBaseStaggerQuickViewHolder;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0Xxd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C869860Xxd extends VisualSearchBaseStaggerQuickViewHolder {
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
            qUIManager.unbind(VisualCardPictureRootModule.class);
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
            VisualCardPictureRootModule visualCardPictureRootModule = new VisualCardPictureRootModule(itemView);
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            qUIManager.init(visualCardPictureRootModule, context);
            this.r.add(qUIManager);
        }
    }

    @Override // com.ss.android.ugc.aweme.search.visualsearch.container.vh.viewholder.VisualSearchBaseStaggerQuickViewHolder
    public final void j2(SearchCardStaggerModel qModel) {
        Intrinsics.checkNotNullParameter(qModel, "qModel");
        QUIManager qUIManager = this.u;
        if (qUIManager != null) {
            qUIManager.bind(VisualCardPictureRootModule.class, qModel);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C869860Xxd(C08LN itemView, Fragment fragment, String eventType, String str) {
        super(itemView, fragment, null, null, eventType, str);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
    }
}
