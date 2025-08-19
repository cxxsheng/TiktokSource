package X;

import android.view.View;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListVO;
import com.bytedance.android.ec.hybrid.list.holder.ECLoadMoreViewHolder;
import com.bytedance.android.shopping.store.mall.follows.FollowStoreLoadMoreModule;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NJs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C596170NJs extends ECLoadMoreViewHolder {
    public static final /* synthetic */ int r = 0;
    public final QUIManager p;
    public final View q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C596170NJs(View itemView, QUIManager uiManager) {
        super(itemView);
        Intrinsics.checkNotNullParameter(uiManager, "uiManager");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.p = uiManager;
        this.q = itemView;
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void onBind(Object obj, String itemId, ECHybridListVO.ECHybridListItemConfig eCHybridListItemConfig) {
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        this.p.bind(FollowStoreLoadMoreModule.class, null);
    }
}
