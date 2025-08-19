package X;

import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.share.command.Schema;
import com.ss.android.ugc.aweme.share.command.SchemaDetail;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0cvU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1034810cvU implements InterfaceC1034840cvX {
    public final String LIZ = "live";

    @Override // X.InterfaceC1034840cvX
    public final JSONObject LJFF(Object obj) {
        return null;
    }

    @Override // X.InterfaceC1034840cvX
    public final Map<String, String> LJII(Object data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return null;
    }

    @Override // X.InterfaceC1034840cvX
    public final Map<String, String> LJI() {
        return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("share_content", this.LIZ));
    }

    @Override // X.InterfaceC1034840cvX
    public final Map<String, String> LJ() {
        return MapsKt__MapsKt.mapOf(TuplesKt.to("share_content", this.LIZ), TuplesKt.to("enter_from", "live"));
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
        LJIIJ(jSONObjectLJ.optString("shop_guide_id"), jSONObjectLJ);
        return jSONObjectLJ;
    }

    @Override // X.InterfaceC1034840cvX
    public final Map<String, String> LIZIZ(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("share_content", this.LIZ));
        String queryParameter = uri.getQueryParameter("object_id");
        if (StringUtilKt.isNotNullOrEmpty(queryParameter) && queryParameter != null) {
            mapMutableMapOf.put("live_id", queryParameter);
        }
        JSONObject jSONObjectLJ = C1027390cjW.LJ(uri.getQueryParameter("meta_params"));
        if (jSONObjectLJ != null) {
            String strOptString = jSONObjectLJ.optString("sec_author_id");
            if (StringUtilKt.isNotNullOrEmpty(strOptString) && strOptString != null) {
                mapMutableMapOf.put("sec_author_id", strOptString);
            }
        }
        return mapMutableMapOf;
    }

    @Override // X.InterfaceC1034840cvX
    public final Map<String, String> LIZ(String str, String itemType) {
        Intrinsics.checkNotNullParameter(itemType, "itemType");
        return null;
    }

    public static void LJIIJ(String str, JSONObject jSONObject) throws JSONException {
        if (StringUtilKt.isNotNullOrEmpty(str)) {
            JSONObject jSONObjectLJ = C1027390cjW.LJ(jSONObject.optString("pass_through_log_data"));
            if (jSONObjectLJ == null) {
                jSONObjectLJ = new JSONObject();
            }
            jSONObjectLJ.put("shop_guide_id", str);
            jSONObject.put("pass_through_log_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJ));
            jSONObject.remove("shop_guide_id");
        }
    }

    @Override // X.InterfaceC1034840cvX
    public final JSONObject LIZLLL(Uri uri, JSONObject ecParams) throws JSONException {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(ecParams, "ecParams");
        ecParams.put("share_content", this.LIZ);
        String queryParameter = uri.getQueryParameter("object_id");
        if (StringUtilKt.isNotNullOrEmpty(queryParameter) && queryParameter != null) {
            ecParams.put("live_id", queryParameter);
            LJIIJ(uri.getQueryParameter("shop_guide_id"), ecParams);
        }
        return ecParams;
    }

    @Override // X.InterfaceC1034840cvX
    public final Map<String, String> LJIIIIZZ(Uri uri, Schema schema) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("share_content", this.LIZ));
        SchemaDetail schemeDetail = schema.getSchemeDetail();
        String liveRoomData = null;
        if (schemeDetail != null) {
            liveRoomData = schemeDetail.getLiveRoomData();
        }
        JSONObject jSONObjectLJ = C1027390cjW.LJ(liveRoomData);
        if (jSONObjectLJ != null) {
            String strOptString = jSONObjectLJ.optString("id");
            if (StringUtilKt.isNotNullOrEmpty(strOptString) && strOptString != null) {
                mapMutableMapOf.put("live_id", strOptString);
            }
            String strOptString2 = jSONObjectLJ.optString("owner_user_id");
            if (StringUtilKt.isNotNullOrEmpty(strOptString2) && strOptString2 != null) {
                mapMutableMapOf.put("author_id", strOptString2);
            }
        }
        return mapMutableMapOf;
    }
}
