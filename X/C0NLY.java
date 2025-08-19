package X;

import android.view.View;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListVO;
import com.bytedance.android.ec.hybrid.list.holder.ECLoadMoreViewHolder;
import com.bytedance.android.shopping.store.moments.module.ECStoreShortVideoLoadMoreViewModule;
import com.bytedance.android.shopping.store.moments.viewmodel.ECStoreMomentViewModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NLY, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NLY extends ECLoadMoreViewHolder {
    public static final /* synthetic */ int r = 0;
    public final QUIManager p;
    public final View q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0NLY(QUIManager uiManager, View itemView, ECStoreMomentViewModel viewModel) {
        super(itemView);
        Intrinsics.checkNotNullParameter(uiManager, "uiManager");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.p = uiManager;
        this.q = itemView;
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void onBind(Object obj, String itemId, ECHybridListVO.ECHybridListItemConfig eCHybridListItemConfig) {
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        super.onBind(obj, itemId, eCHybridListItemConfig);
        this.p.bind(ECStoreShortVideoLoadMoreViewModule.class, null);
    }
}
