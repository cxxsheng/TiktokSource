package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.store.product.holder.LayoutTypes;
import com.bytedance.android.ec.store.repository.vo.StoreV2ProductItemVO;
import com.bytedance.android.shopping.store.product.presenter.aggregate.ECShopClassificationProductCardGroupPresenter;
import com.bytedance.android.shopping.widget.ecvideoplayer.ECVideoPlayer;
import com.bytedance.commerce.base.json.JSONObjectEnvPair;
import com.bytedance.commerce.base.json.JsonDslUtilKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ngq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C604650Ngq implements InterfaceC605120Nhb {
    public final /* synthetic */ ECShopClassificationProductCardGroupPresenter LIZ;

    @Override // X.InterfaceC605120Nhb
    public final Function1<Integer, Unit> LIZIZ() {
        return null;
    }

    @Override // X.InterfaceC605120Nhb
    public final Function3<String, String, Long, Unit> LIZLLL() {
        return null;
    }

    @Override // X.InterfaceC605120Nhb
    public final void LJII(View view) {
    }

    @Override // X.InterfaceC605120Nhb
    public final C605710NiY<ECVideoPlayer> LJIIIIZZ() {
        return null;
    }

    @Override // X.InterfaceC605120Nhb
    public final long LJIIIZ() {
        return -1L;
    }

    @Override // X.InterfaceC605120Nhb
    public final C605700NiX LJIIJ() {
        return null;
    }

    @Override // X.InterfaceC605120Nhb
    public final C1886380z4z LJIIJJI(Integer num) {
        return null;
    }

    @Override // X.InterfaceC605120Nhb
    public final C602430NdG<C596990NMw> LJIIL() {
        return null;
    }

    @Override // X.InterfaceC605120Nhb
    public final boolean LJIILIIL(StoreV2ProductItemVO storeV2ProductItemVO) {
        return false;
    }

    @Override // X.InterfaceC605120Nhb
    public final boolean LJIILL(StoreV2ProductItemVO storeV2ProductItemVO) {
        return false;
    }

    @Override // X.InterfaceC605120Nhb
    public final Integer LJIILLIIL() {
        return 1;
    }

    @Override // X.InterfaceC605120Nhb
    public final C605700NiX LJFF() {
        return this.LIZ.LLJZ().q;
    }

    @Override // X.InterfaceC605120Nhb
    public final String LIZ() {
        return this.LIZ.LLJZ().Zk1().getStoreAccountParam().getSecUserId();
    }

    @Override // X.InterfaceC605120Nhb
    public final String LIZJ() {
        return this.LIZ.LLJZ().Zk1().getStoreAccountParam().getUserId();
    }

    @Override // X.InterfaceC605120Nhb
    public final LayoutTypes LJ() {
        LayoutTypes value = this.LIZ.LLJZ().r.getValue();
        if (value == null) {
            return LayoutTypes.RECYCLER_VIEW_ITEM_DOUBLE;
        }
        return value;
    }

    @Override // X.InterfaceC605120Nhb
    public final boolean isClickable() {
        return !this.LIZ.LLJZ().Zk1().isPreview();
    }

    @Override // X.InterfaceC605120Nhb
    public final String LJI() {
        JSONObjectEnvPair[] jSONObjectEnvPairArr = new JSONObjectEnvPair[6];
        String storeSourcePage = this.LIZ.LLJZ().Zk1().getStoreSourcePage();
        String str = "";
        if (storeSourcePage == null) {
            storeSourcePage = "";
        }
        jSONObjectEnvPairArr[0] = JsonDslUtilKt.objto("store_source_page", storeSourcePage);
        String storeSourceMethod = this.LIZ.LLJZ().Zk1().getStoreSourceMethod();
        if (storeSourceMethod == null) {
            storeSourceMethod = "";
        }
        jSONObjectEnvPairArr[1] = JsonDslUtilKt.objto("store_source_method", storeSourceMethod);
        String storeGroupType = this.LIZ.LLJZ().Zk1().getStoreGroupType();
        if (storeGroupType == null) {
            storeGroupType = "";
        }
        jSONObjectEnvPairArr[2] = JsonDslUtilKt.objto("store_group_type", storeGroupType);
        jSONObjectEnvPairArr[3] = JsonDslUtilKt.objto("enter_from", this.LIZ.LLJZ().Zk1().getEnterFrom());
        String tempId = this.LIZ.LLJZ().Zk1().getTempId();
        if (tempId == null) {
            tempId = "";
        }
        jSONObjectEnvPairArr[4] = JsonDslUtilKt.objto("temp_id", tempId);
        String materialId = this.LIZ.LLJZ().Zk1().getProductBasicRequestParam().getMaterialId();
        if (materialId != null) {
            str = materialId;
        }
        jSONObjectEnvPairArr[5] = JsonDslUtilKt.objto("customer_id", str);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(JsonDslUtilKt.jsonObj(jSONObjectEnvPairArr));
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public C604650Ngq(ECShopClassificationProductCardGroupPresenter eCShopClassificationProductCardGroupPresenter) {
        this.LIZ = eCShopClassificationProductCardGroupPresenter;
    }

    @Override // X.InterfaceC605120Nhb
    public final C1886380z4z LJIILJJIL(Integer num) {
        C1886380z4z.LJII.getClass();
        return C612440NtP.LIZLLL("ec_shop_classification_product_card");
    }
}
