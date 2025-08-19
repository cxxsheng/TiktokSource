package X;

import android.net.Uri;
import android.os.BaseBundle;
import android.os.Bundle;
import com.bytedance.android.shopping.model.ProductDetailGoodShareParams;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.share.command.Schema;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0cvT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1034800cvT implements InterfaceC1034840cvX {
    public final String LIZ = "product_detail";
    public final String LIZIZ = "product_detail_gallery";
    public final String LIZJ = "video_product_card";

    @Override // X.InterfaceC1034840cvX
    public final Map<String, String> LJ() {
        return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("share_content", this.LIZ));
    }

    @Override // X.InterfaceC1034840cvX
    public final Map<String, String> LJI() {
        return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("share_content", this.LIZ));
    }

    @Override // X.InterfaceC1034840cvX
    public final Map<String, String> LJIIIZ(Map<String, String> ecParams) {
        Intrinsics.checkNotNullParameter(ecParams, "ecParams");
        return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("share_content", this.LIZ));
    }

    @Override // X.InterfaceC1034840cvX
    public final JSONObject LIZJ(String str) throws JSONException {
        JSONObject jSONObjectLJ = C1027390cjW.LJ(str);
        if (jSONObjectLJ == null || jSONObjectLJ.length() <= 0 || !Intrinsics.areEqual(jSONObjectLJ.optString("is_ec_shopping"), ProfileManager.VERSION)) {
            return null;
        }
        jSONObjectLJ.put("share_content", this.LIZ);
        return jSONObjectLJ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1034840cvX
    public final Map<String, String> LIZIZ(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("share_content", this.LIZ));
        String queryParameter = uri.getQueryParameter("object_id");
        if (StringUtilKt.isNotNullOrEmpty(queryParameter) && queryParameter != null) {
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) queryParameter, new String[]{"_"}, false, 0, 6, (Object) null);
            if (listSplit$default.size() == 4) {
                mapMutableMapOf.put("product_id", listSplit$default.get(2));
                mapMutableMapOf.put("author_id", listSplit$default.get(0));
            }
        }
        return mapMutableMapOf;
    }

    @Override // X.InterfaceC1034840cvX
    public final JSONObject LJFF(Object obj) throws JSONException {
        JSONObject jSONObjectLJ;
        String strLIZ;
        if (obj == null || !(obj instanceof Bundle)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        BaseBundle baseBundle = (BaseBundle) obj;
        String string = baseBundle.getString("shop_id");
        if (StringUtilKt.isNotNullOrEmpty(string) && string != null) {
            jSONObject.put("shop_id", string);
        }
        String string2 = baseBundle.getString("product_id");
        if (StringUtilKt.isNotNullOrEmpty(string2) && string2 != null) {
            jSONObject.put("product_id", string2);
        }
        String string3 = baseBundle.getString("is_from_inflow_feed");
        if (Intrinsics.areEqual(string3, ProfileManager.VERSION) && string3 != null) {
            jSONObject.put("is_from_inflow_feed", ProfileManager.VERSION);
        }
        String string4 = baseBundle.getString("share_id");
        if (string4 != null && StringUtilKt.isNotNullOrEmpty(string4)) {
            jSONObject.put("share_id", string4);
        }
        String string5 = baseBundle.getString("ngroup_buy_token");
        if (string5 != null && (strLIZ = C550160Lb9.LIZ(string5)) != null) {
            jSONObject.put("ngroup_buy_token", strLIZ);
        }
        jSONObject.put("inflow_product_card_mode", baseBundle.getString("inflow_product_card_mode", ""));
        String string6 = baseBundle.getString("shop_guide_id");
        if (string6 == null) {
            jSONObject.put("is_from_shopping_guide", 0);
        } else {
            jSONObject.put("is_from_shopping_guide", 1);
            jSONObject.put("shop_guide_id", string6);
        }
        jSONObject.put("share_content", "prodcut_detail");
        String string7 = baseBundle.getString("meta_param");
        if (StringUtilKt.isNotNullOrEmpty(string7) && string7 != null && (jSONObjectLJ = C1027390cjW.LJ(string7)) != null) {
            jSONObject.put("live_room_id", jSONObjectLJ.optString("live_room_id"));
        }
        return jSONObject;
    }

    @Override // X.InterfaceC1034840cvX
    public final Map<String, String> LJII(Object data) {
        Intrinsics.checkNotNullParameter(data, "data");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (data instanceof ProductDetailGoodShareParams) {
            ProductDetailGoodShareParams productDetailGoodShareParams = (ProductDetailGoodShareParams) data;
            Bundle bundle = productDetailGoodShareParams.LIZ;
            linkedHashMap.putAll(productDetailGoodShareParams.LIZIZ);
            data = bundle;
        }
        if (data instanceof Bundle) {
            BaseBundle baseBundle = (BaseBundle) data;
            if (Intrinsics.areEqual(baseBundle.getString("is_from_inflow_feed"), ProfileManager.VERSION)) {
                linkedHashMap.put("share_content", this.LIZJ);
                if (Intrinsics.areEqual(baseBundle.getString("is_from_guess_u_like"), ProfileManager.VERSION)) {
                    linkedHashMap.put("module_label", "guess_you_like_product");
                }
                linkedHashMap.put("author_id", baseBundle.getString("author_id", ""));
                linkedHashMap.put("video_id", baseBundle.getString("video_id", ""));
            } else if (Intrinsics.areEqual(baseBundle.getString("is_from_pdp_gallery"), ProfileManager.VERSION)) {
                linkedHashMap.put("share_content", this.LIZIZ);
            } else {
                linkedHashMap.put("share_content", this.LIZ);
            }
            String string = baseBundle.getString("product_id");
            if (string != null) {
                linkedHashMap.put("product_id", string);
            }
            String string2 = baseBundle.getString("shop_id");
            if (string2 != null) {
                linkedHashMap.put("shop_id", string2);
            }
            linkedHashMap.put("inflow_product_card_mode", baseBundle.getString("inflow_product_card_mode", ""));
            String str = "0";
            if (baseBundle.getString("shop_guide_id") != null) {
                linkedHashMap.put("is_guide", ProfileManager.VERSION);
            } else {
                linkedHashMap.put("is_guide", "0");
            }
            String string3 = baseBundle.getString("button_location");
            if (string3 != null) {
                linkedHashMap.put("button_location", string3);
            }
            String string4 = baseBundle.getString("btm_id");
            if (string4 != null) {
                linkedHashMap.put("btm_id", string4);
            }
            String string5 = baseBundle.getString("request_id");
            if (string5 != null) {
                linkedHashMap.put("request_id", string5);
            }
            try {
                if (((Bundle) data).getBoolean("display_share_touch_point")) {
                    str = ProfileManager.VERSION;
                }
                linkedHashMap.put("with_touch_point", str);
                Result.m1866constructorimpl(Unit.INSTANCE);
                return linkedHashMap;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.sha.se.eca9", "gecshclp", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        return linkedHashMap;
    }

    @Override // X.InterfaceC1034840cvX
    public final Map<String, String> LIZ(String str, String itemType) {
        Intrinsics.checkNotNullParameter(itemType, "itemType");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        JSONObject jSONObjectLJ = C1027390cjW.LJ(str);
        if (jSONObjectLJ != null) {
            String strOptString = jSONObjectLJ.optString("enter_from");
            if (StringUtilKt.isNotNullOrEmpty(strOptString) && strOptString != null) {
                linkedHashMap.put("share_previous_page", strOptString);
            }
            String strOptString2 = jSONObjectLJ.optString("product_id");
            if (StringUtilKt.isNotNullOrEmpty(strOptString2) && strOptString2 != null) {
                linkedHashMap.put("product_id", strOptString2);
            }
            String strOptString3 = jSONObjectLJ.optString("shop_guide_id");
            if (strOptString3 != null) {
                linkedHashMap.put("shop_guide_id", strOptString3);
            }
        }
        return linkedHashMap;
    }

    @Override // X.InterfaceC1034840cvX
    public final Map<String, String> LJIIIIZZ(Uri uri, Schema schema) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Uri uri2 = Uri.parse(schema.getSchema());
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("share_content", this.LIZ));
        String queryParameter = uri2.getQueryParameter("author_id");
        if (queryParameter != null) {
            mapMutableMapOf.put("author_id", queryParameter);
        }
        String queryParameter2 = uri2.getQueryParameter("product_id");
        if (queryParameter2 != null) {
            mapMutableMapOf.put("product_id", queryParameter2);
        }
        return mapMutableMapOf;
    }

    @Override // X.InterfaceC1034840cvX
    public final JSONObject LIZLLL(Uri uri, JSONObject ecParams) throws JSONException {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(ecParams, "ecParams");
        ecParams.put("share_content", this.LIZ);
        String queryParameter = uri.getQueryParameter("object_id");
        if (StringUtilKt.isNotNullOrEmpty(queryParameter) && queryParameter != null) {
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) queryParameter, new String[]{"_"}, false, 0, 6, (Object) null);
            if (listSplit$default.size() == 4) {
                ecParams.put("product_id", listSplit$default.get(2));
                ecParams.put("author_id", listSplit$default.get(0));
            }
        }
        return ecParams;
    }
}
