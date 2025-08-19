package X;

import android.net.Uri;
import com.bytedance.android.shopping.model.GoodShareParam;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.share.command.Schema;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0cvP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1034760cvP implements InterfaceC1034840cvX {
    public final String LIZ = "showcase";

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
    public final Map<String, String> LIZIZ(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("share_content", this.LIZ));
        String queryParameter = uri.getQueryParameter("object_id");
        if (StringUtilKt.isNotNullOrEmpty(queryParameter) && queryParameter != null) {
            mapMutableMapOf.put("author_id", queryParameter);
        }
        return mapMutableMapOf;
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

    @Override // X.InterfaceC1034840cvX
    public final JSONObject LJFF(Object obj) throws JSONException {
        JSONObject jSONObject = null;
        if (obj == null) {
            return null;
        }
        if (obj instanceof GoodShareParam) {
            jSONObject = new JSONObject();
            GoodShareParam goodShareParam = (GoodShareParam) obj;
            String authorId = goodShareParam.getAuthorId();
            if (authorId != null && authorId.length() != 0) {
                jSONObject.put("author_id", goodShareParam.getAuthorId());
            }
        }
        return jSONObject;
    }

    @Override // X.InterfaceC1034840cvX
    public final Map<String, String> LJII(Object data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (data instanceof GoodShareParam) {
            String authorId = ((GoodShareParam) data).getAuthorId();
            if (StringUtilKt.isNotNullOrEmpty(authorId) && authorId != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("share_content", this.LIZ);
                linkedHashMap.put("author_id", authorId);
                return linkedHashMap;
            }
        }
        return null;
    }

    @Override // X.InterfaceC1034840cvX
    public final Map<String, String> LIZ(String str, String itemType) {
        Intrinsics.checkNotNullParameter(itemType, "itemType");
        return null;
    }

    @Override // X.InterfaceC1034840cvX
    public final JSONObject LIZLLL(Uri uri, JSONObject ecParams) throws JSONException {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(ecParams, "ecParams");
        ecParams.put("share_content", this.LIZ);
        String queryParameter = uri.getQueryParameter("object_id");
        if (StringUtilKt.isNotNullOrEmpty(queryParameter) && queryParameter != null) {
            ecParams.put("author_id", queryParameter);
        }
        return ecParams;
    }

    @Override // X.InterfaceC1034840cvX
    public final Map<String, String> LJIIIIZZ(Uri uri, Schema schema) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("share_content", this.LIZ));
        String queryParameter = uri.getQueryParameter("uid");
        if (queryParameter != null) {
            mapMutableMapOf.put("author_id", queryParameter);
        }
        return mapMutableMapOf;
    }
}
