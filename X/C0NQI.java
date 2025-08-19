package X;

import com.bytedance.android.shopping.store.hybridproduct.dto.ECShopFooterDTO;
import com.bytedance.android.shopping.store.hybridproduct.module.ECShopFooterModule;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NQI, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NQI extends C0NOI {
    public static final C0NQR s = new Object() { // from class: X.0NQR
    };
    public final QUIManager r;

    @Override // X.C0NOI
    public final void l2(Object obj, String itemId) {
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        C0NQW c0nqw = C0NQK.b;
        if (!(obj instanceof C0NQK)) {
            if (!(obj instanceof ECShopFooterDTO)) {
                obj = null;
            }
            ECShopFooterDTO eCShopFooterDTO = (ECShopFooterDTO) obj;
            if (eCShopFooterDTO == null) {
                obj = null;
            } else {
                c0nqw.getClass();
                C0NQK c0nqk = new C0NQK();
                c0nqk.a = eCShopFooterDTO.getText();
                eCShopFooterDTO.getTextColor();
                eCShopFooterDTO.getFontSize();
                obj = c0nqk;
            }
        }
        C0NQK c0nqk2 = (C0NQK) obj;
        if (c0nqk2 == null) {
            return;
        }
        this.r.bind(ECShopFooterModule.class, c0nqk2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0NQI(QUIManager uiManager, C046P itemView, ECStoreViewModel storeViewModel) {
        super(itemView, storeViewModel);
        Intrinsics.checkNotNullParameter(uiManager, "uiManager");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(storeViewModel, "storeViewModel");
        this.r = uiManager;
    }
}
