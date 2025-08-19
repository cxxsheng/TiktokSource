package com.bytedance.android.ec.store.product.presenter.element.addCart;

import X.AbstractC605140Nhd;
import X.C337620D5h;
import X.C604960NhL;
import X.C605550NiI;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.store.repository.vo.StoreV2ProductItemVO;
import com.bytedance.commerce.base.json.JSONObjectEnvPair;
import com.bytedance.commerce.base.json.JsonDslUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class ECProductCardAddCartElementPresenter extends AbstractC605140Nhd<StoreV2ProductItemVO> {
    public final Lazy h;

    public boolean LLJLILLLLZIIL() {
        throw null;
    }

    public String LLJLLL() {
        return null;
    }

    public Map<String, String> LLJZ() {
        return MapsKt__MapsKt.emptyMap();
    }

    public String LLJZIJLIL() throws JSONException {
        boolean z;
        String strOptString;
        String strOptString2;
        String str;
        String str2;
        String strOptString3;
        String strOptString4;
        String strOptString5;
        String strOptString6;
        String strOptString7;
        String strOptString8;
        C605550NiI c605550NiI;
        String str3;
        C604960NhL c604960NhL;
        JSONObject jSONObjectLJIJI = C337620D5h.LJIJI(this.a.LJI());
        JSONObject jSONObjectLJIJI2 = C337620D5h.LJIJI(this.a.LJI());
        if (jSONObjectLJIJI2 != null && C337620D5h.LIZJ(jSONObjectLJIJI2.optString("is_ec_share")) && Intrinsics.areEqual(jSONObjectLJIJI2.optString("is_ec_share"), ProfileManager.VERSION)) {
            strOptString2 = jSONObjectLJIJI2.optString("share_content");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
            strOptString = jSONObjectLJIJI2.optString("share_object");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            z = true;
        } else {
            z = false;
            strOptString = "";
            strOptString2 = "";
        }
        JSONObjectEnvPair[] jSONObjectEnvPairArr = new JSONObjectEnvPair[1];
        JSONObjectEnvPair[] jSONObjectEnvPairArr2 = new JSONObjectEnvPair[14];
        if (Intrinsics.areEqual(strOptString2, "shop")) {
            str = "share_alert";
        } else {
            str = "store_page";
        }
        jSONObjectEnvPairArr2[0] = JsonDslUtilKt.objto("carrier_source", str);
        jSONObjectEnvPairArr2[1] = JsonDslUtilKt.objto("source_method", "featured");
        T t2 = this.f;
        if (t2 != 0 && (c604960NhL = t2.f5328t) != null && c604960NhL.LIZLLL()) {
            str2 = "live";
        } else {
            str2 = UGCMonitor.TYPE_VIDEO;
        }
        jSONObjectEnvPairArr2[2] = JsonDslUtilKt.objto("ecom_group_type", str2);
        if (jSONObjectLJIJI == null || (strOptString3 = jSONObjectLJIJI.optString("enter_from")) == null) {
            strOptString3 = "";
        }
        jSONObjectEnvPairArr2[3] = JsonDslUtilKt.objto("product_source_page", strOptString3);
        jSONObjectEnvPairArr2[4] = JsonDslUtilKt.objto("store_type", "shop");
        if (jSONObjectLJIJI == null || (strOptString4 = jSONObjectLJIJI.optString("store_source_page")) == null) {
            strOptString4 = "";
        }
        jSONObjectEnvPairArr2[5] = JsonDslUtilKt.objto("store_source_page", strOptString4);
        if (jSONObjectLJIJI == null || (strOptString5 = jSONObjectLJIJI.optString("store_source_method")) == null) {
            strOptString5 = "";
        }
        jSONObjectEnvPairArr2[6] = JsonDslUtilKt.objto("store_source_method", strOptString5);
        if (jSONObjectLJIJI == null || (strOptString6 = jSONObjectLJIJI.optString("store_group_type")) == null) {
            strOptString6 = "";
        }
        jSONObjectEnvPairArr2[7] = JsonDslUtilKt.objto("store_group_type", strOptString6);
        jSONObjectEnvPairArr2[8] = JsonDslUtilKt.objto("tab_label", "fulldiscount");
        jSONObjectEnvPairArr2[9] = JsonDslUtilKt.objto("product_form", "");
        if (jSONObjectLJIJI == null || (strOptString7 = jSONObjectLJIJI.optString("temp_id")) == null) {
            strOptString7 = "";
        }
        jSONObjectEnvPairArr2[10] = JsonDslUtilKt.objto("temp_id", strOptString7);
        if (jSONObjectLJIJI == null || (strOptString8 = jSONObjectLJIJI.optString("customer_id")) == null) {
            strOptString8 = "";
        }
        jSONObjectEnvPairArr2[11] = JsonDslUtilKt.objto("customer_id", strOptString8);
        jSONObjectEnvPairArr2[12] = JsonDslUtilKt.objto("page_type", "");
        jSONObjectEnvPairArr2[13] = JsonDslUtilKt.objto("page_name", "fulldiscount_page");
        JSONObject jSONObjectJsonObj = JsonDslUtilKt.jsonObj(jSONObjectEnvPairArr2);
        if (z) {
            jSONObjectJsonObj.accumulate("share_content", strOptString2);
            jSONObjectJsonObj.accumulate("share_object", strOptString);
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectJsonObj);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        jSONObjectEnvPairArr[0] = JsonDslUtilKt.objto("cart_track", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        JSONObject jSONObjectJsonObj2 = JsonDslUtilKt.jsonObj(jSONObjectEnvPairArr);
        T t3 = this.f;
        if (t3 != 0 && (c605550NiI = t3.y) != null && (str3 = c605550NiI.LIZJ) != null) {
            StringExtensionsKt.putJSONString(jSONObjectJsonObj2, str3);
        }
        jSONObjectJsonObj2.accumulate("ecom_scene_id", "1003");
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectJsonObj2);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECProductCardAddCartElementPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 51));
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00f2 A[PHI: r6
      0x00f2: PHI (r6v8 java.lang.String) = (r6v5 java.lang.String), (r6v9 java.lang.String) binds: [B:40:0x00f0, B:38:0x00ec] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00f6 A[PHI: r6
      0x00f6: PHI (r6v7 java.lang.String) = (r6v5 java.lang.String), (r6v8 java.lang.String) binds: [B:40:0x00f0, B:42:0x00f4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x02c6 A[PHI: r6
      0x02c6: PHI (r6v3 java.lang.String) = (r6v1 java.lang.String), (r6v4 java.lang.String) binds: [B:63:0x0183, B:61:0x017f] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.AbstractC605140Nhd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLJLIL(android.view.View r127) {
        /*
            Method dump skipped, instructions count: 727
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.store.product.presenter.element.addCart.ECProductCardAddCartElementPresenter.LLJLIL(android.view.View):void");
    }
}
