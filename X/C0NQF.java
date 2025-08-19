package X;

import androidx.cardview.widget.CardView;
import com.bytedance.android.shopping.store.hybridproduct.module.ECShopDymallRecommenModule;
import com.bytedance.android.shopping.store.repository.dto.DymallRecommendInfoResponseDTO;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NQF, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NQF extends C0NOI {
    public static final C0NQT s = new Object() { // from class: X.0NQT
    };
    public final QUIManager r;

    @Override // X.C0NOI
    public final void l2(Object obj, String itemId) {
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        C603010NeC c603010NeC = C602990NeA.h;
        if (!(obj instanceof C602990NeA)) {
            if (!(obj instanceof DymallRecommendInfoResponseDTO)) {
                obj = null;
            }
            DymallRecommendInfoResponseDTO dymallRecommendInfoResponseDTO = (DymallRecommendInfoResponseDTO) obj;
            if (dymallRecommendInfoResponseDTO == null) {
                obj = null;
            } else {
                c603010NeC.getClass();
                obj = C603010NeC.LIZ(dymallRecommendInfoResponseDTO);
            }
        }
        C0NQN c0nqn = (C0NQN) obj;
        if (c0nqn == null) {
            return;
        }
        this.r.bind(ECShopDymallRecommenModule.class, c0nqn);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0NQF(QUIManager uiManager, CardView itemView, ECStoreViewModel storeViewModel) {
        super(itemView, storeViewModel);
        Intrinsics.checkNotNullParameter(uiManager, "uiManager");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(storeViewModel, "storeViewModel");
        this.r = uiManager;
    }
}
