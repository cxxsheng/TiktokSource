package X;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.store.repository.vo.ShopSlcProductItemV2;
import com.bytedance.android.ec.store.repository.vo.StoreV2ProductItemVO;
import com.bytedance.android.shopping.store.hybridproduct.ECShopHybridProductViewModel;
import com.bytedance.android.shopping.store.slicecard.SliceActionType;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nh1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C604760Nh1 implements InterfaceC604800Nh5 {
    public final Fragment LIZ;
    public final ECShopHybridProductViewModel LIZIZ;

    @Override // X.InterfaceC604800Nh5
    public final void LIZ(ShopSlcProductItemV2 item, View target, Map<String, ? extends Object> map, Map<String, ? extends Object> map2) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(target, "target");
    }

    public C604760Nh1(Fragment fragment, ECShopHybridProductViewModel eCShopHybridProductViewModel) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZ = fragment;
        this.LIZIZ = eCShopHybridProductViewModel;
    }

    @Override // X.InterfaceC604800Nh5
    public final void LIZJ(StoreV2ProductItemVO item, View target, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(target, "target");
    }

    @Override // X.InterfaceC604800Nh5
    public final void LIZIZ(SliceActionType sliceActionType, StoreV2ProductItemVO storeV2ProductItemVO, View view, Map<String, ? extends Object> map) {
        C605430Ni6.LIZ(sliceActionType, storeV2ProductItemVO, view);
    }

    @Override // X.InterfaceC604800Nh5
    public final void LIZLLL(SliceActionType sliceActionType, ShopSlcProductItemV2 shopSlcProductItemV2, View view, Map<String, ? extends Object> map) {
        C605430Ni6.LIZIZ(sliceActionType, shopSlcProductItemV2, view);
    }
}
