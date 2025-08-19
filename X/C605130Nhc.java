package X;

import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.store.product.presenter.element.addCart.ECProductCardAddCartElementPresenter;
import com.bytedance.android.ec.store.repository.vo.StoreV2ProductItemVO;
import com.bytedance.android.ui.ec.widget.toast.ECToast;
import com.bytedance.commerce.base.json.JSONObjectEnvPair;
import com.bytedance.commerce.base.json.JsonDslUtilKt;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Nhc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C605130Nhc extends ECProductCardAddCartElementPresenter {
    @Override // com.bytedance.android.ec.store.product.presenter.element.addCart.ECProductCardAddCartElementPresenter
    public final Map<String, String> LLJZ() {
        String strLIZJ = this.a.LIZJ();
        if (strLIZJ == null) {
            strLIZJ = "";
        }
        return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("author_id", strLIZJ));
    }

    @Override // com.bytedance.android.ec.store.product.presenter.element.addCart.ECProductCardAddCartElementPresenter
    public final boolean LLJLILLLLZIIL() {
        C605550NiI c605550NiI;
        String str;
        C605550NiI c605550NiI2;
        StoreV2ProductItemVO storeV2ProductItemVO = this.f;
        if (storeV2ProductItemVO != null) {
            this.b.LIZLLL(storeV2ProductItemVO);
        }
        T t2 = this.f;
        if (t2 != 0 && (c605550NiI = t2.y) != null && Intrinsics.areEqual(c605550NiI.LIZ, Boolean.TRUE)) {
            T t3 = this.f;
            if (t3 != 0 && (c605550NiI2 = t3.y) != null) {
                str = c605550NiI2.LIZIZ;
            } else {
                str = null;
            }
            ECToast.INSTANCE.showToast(getQContext().context(), str, null);
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.ec.store.product.presenter.element.addCart.ECProductCardAddCartElementPresenter
    public final String LLJLLL() {
        String strOptString;
        String strOptString2;
        String strOptString3;
        String strOptString4;
        String strOptString5;
        JSONObject jSONObjectLJIJI = C337620D5h.LJIJI(this.a.LJI());
        JSONObjectEnvPair[] jSONObjectEnvPairArr = new JSONObjectEnvPair[10];
        jSONObjectEnvPairArr[0] = JsonDslUtilKt.objto("carrier_source", "store_page");
        jSONObjectEnvPairArr[1] = JsonDslUtilKt.objto("store_type", "shop");
        jSONObjectEnvPairArr[2] = JsonDslUtilKt.objto("source_method", "products");
        jSONObjectEnvPairArr[3] = JsonDslUtilKt.objto("source_method_second", "101");
        String strOptString6 = null;
        if (jSONObjectLJIJI != null) {
            strOptString = jSONObjectLJIJI.optString("product_form");
        } else {
            strOptString = null;
        }
        jSONObjectEnvPairArr[4] = JsonDslUtilKt.objto("product_form", String.valueOf(strOptString));
        if (jSONObjectLJIJI != null) {
            strOptString2 = jSONObjectLJIJI.optString("is_discount_selected");
        } else {
            strOptString2 = null;
        }
        jSONObjectEnvPairArr[5] = JsonDslUtilKt.objto("is_discount_selected", String.valueOf(strOptString2));
        if (jSONObjectLJIJI != null) {
            strOptString3 = jSONObjectLJIJI.optString("product_source_page");
        } else {
            strOptString3 = null;
        }
        jSONObjectEnvPairArr[6] = JsonDslUtilKt.objto("product_source_page", String.valueOf(strOptString3));
        if (jSONObjectLJIJI != null) {
            strOptString4 = jSONObjectLJIJI.optString("store_source_page");
        } else {
            strOptString4 = null;
        }
        jSONObjectEnvPairArr[7] = JsonDslUtilKt.objto("store_source_page", String.valueOf(strOptString4));
        if (jSONObjectLJIJI != null) {
            strOptString5 = jSONObjectLJIJI.optString("store_source_method");
        } else {
            strOptString5 = null;
        }
        jSONObjectEnvPairArr[8] = JsonDslUtilKt.objto("store_source_method", String.valueOf(strOptString5));
        if (jSONObjectLJIJI != null) {
            strOptString6 = jSONObjectLJIJI.optString("store_group_type");
        }
        jSONObjectEnvPairArr[9] = JsonDslUtilKt.objto("store_group_type", String.valueOf(strOptString6));
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(JsonDslUtilKt.jsonObj(jSONObjectEnvPairArr));
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    @Override // com.bytedance.android.ec.store.product.presenter.element.addCart.ECProductCardAddCartElementPresenter
    public final String LLJZIJLIL() throws JSONException {
        String str;
        String strOptString;
        String strOptString2;
        String strOptString3;
        String strOptString4;
        String strOptString5;
        String strOptString6;
        C605550NiI c605550NiI;
        String str2;
        C604960NhL c604960NhL;
        JSONObject jSONObjectLJIJI = C337620D5h.LJIJI(this.a.LJI());
        JSONObjectEnvPair[] jSONObjectEnvPairArr = new JSONObjectEnvPair[1];
        JSONObjectEnvPair[] jSONObjectEnvPairArr2 = new JSONObjectEnvPair[12];
        jSONObjectEnvPairArr2[0] = JsonDslUtilKt.objto("carrier_source", "store_page");
        jSONObjectEnvPairArr2[1] = JsonDslUtilKt.objto("source_method", "products");
        T t2 = this.f;
        if (t2 != 0 && (c604960NhL = t2.f5328t) != null && c604960NhL.LIZLLL()) {
            str = "live";
        } else {
            str = UGCMonitor.TYPE_VIDEO;
        }
        jSONObjectEnvPairArr2[2] = JsonDslUtilKt.objto("ecom_group_type", str);
        String strOptString7 = null;
        if (jSONObjectLJIJI != null) {
            strOptString7 = jSONObjectLJIJI.optString("enter_from");
        }
        if (strOptString7 == null) {
            strOptString7 = "";
        }
        jSONObjectEnvPairArr2[3] = JsonDslUtilKt.objto("product_source_page", strOptString7);
        jSONObjectEnvPairArr2[4] = JsonDslUtilKt.objto("store_type", "shop");
        if (jSONObjectLJIJI == null || (strOptString = jSONObjectLJIJI.optString("store_source_page")) == null) {
            strOptString = "";
        }
        jSONObjectEnvPairArr2[5] = JsonDslUtilKt.objto("store_source_page", strOptString);
        if (jSONObjectLJIJI == null || (strOptString2 = jSONObjectLJIJI.optString("store_source_method")) == null) {
            strOptString2 = "";
        }
        jSONObjectEnvPairArr2[6] = JsonDslUtilKt.objto("store_source_method", strOptString2);
        if (jSONObjectLJIJI == null || (strOptString3 = jSONObjectLJIJI.optString("store_group_type")) == null) {
            strOptString3 = "";
        }
        jSONObjectEnvPairArr2[7] = JsonDslUtilKt.objto("store_group_type", strOptString3);
        if (jSONObjectLJIJI == null || (strOptString4 = jSONObjectLJIJI.optString("product_form")) == null) {
            strOptString4 = "";
        }
        jSONObjectEnvPairArr2[8] = JsonDslUtilKt.objto("product_form", strOptString4);
        if (jSONObjectLJIJI == null || (strOptString5 = jSONObjectLJIJI.optString("temp_id")) == null) {
            strOptString5 = "";
        }
        jSONObjectEnvPairArr2[9] = JsonDslUtilKt.objto("temp_id", strOptString5);
        if (jSONObjectLJIJI == null || (strOptString6 = jSONObjectLJIJI.optString("customer_id")) == null) {
            strOptString6 = "";
        }
        jSONObjectEnvPairArr2[10] = JsonDslUtilKt.objto("customer_id", strOptString6);
        jSONObjectEnvPairArr2[11] = JsonDslUtilKt.objto("page_type", "");
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(JsonDslUtilKt.jsonObj(jSONObjectEnvPairArr2));
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        jSONObjectEnvPairArr[0] = JsonDslUtilKt.objto("cart_track", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        JSONObject jSONObjectJsonObj = JsonDslUtilKt.jsonObj(jSONObjectEnvPairArr);
        T t3 = this.f;
        if (t3 != 0 && (c605550NiI = t3.y) != null && (str2 = c605550NiI.LIZJ) != null) {
            StringExtensionsKt.putJSONString(jSONObjectJsonObj, str2);
        }
        jSONObjectJsonObj.accumulate("ecom_scene_id", "1003");
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectJsonObj);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C605130Nhc(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC605140Nhd
    public final void LLJL(StoreV2ProductItemVO storeV2ProductItemVO) {
        if (storeV2ProductItemVO != 0) {
            this.f = storeV2ProductItemVO;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) this.h.getValue(), this.g);
        if (storeV2ProductItemVO != 0) {
            this.f = storeV2ProductItemVO;
            ImageView imageView = (ImageView) getQuery().find(R.id.y7d).view();
            C605550NiI c605550NiI = storeV2ProductItemVO.y;
            if (c605550NiI != null && Intrinsics.areEqual(c605550NiI.LIZ, Boolean.TRUE)) {
                imageView.setBackgroundResource(R.drawable.__res_0x7f081ab4);
            } else {
                imageView.setBackgroundResource(R.drawable.__res_0x7f081ab5);
            }
            C605550NiI c605550NiI2 = storeV2ProductItemVO.y;
            if (c605550NiI2 != null && Intrinsics.areEqual(c605550NiI2.LIZLLL, Boolean.TRUE)) {
                imageView.setVisibility(0);
                this.b.LIZJ(storeV2ProductItemVO);
            } else {
                imageView.setVisibility(8);
            }
        }
    }
}
