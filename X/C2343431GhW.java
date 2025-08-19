package X;

import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.ss.android.ugc.aweme.live.util.LiveLocalLifeUtil;
import com.ss.android.ugc.aweme.live.viewmodel.LiveLocalLifeViewModel;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1GhW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2343431GhW {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(String baseUrl, String uniqueKey) throws JSONException {
        String schema;
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(uniqueKey);
        if ((liveLocalLifeViewModelLIZ == null || !liveLocalLifeViewModelLIZ.l) && C21285618Bn.LIZ(uniqueKey) != null && baseUrl.length() != 0) {
            LiveLocalLifeUtil.LIZ.getClass();
            JSONObject jSONObjectLIZJ = LiveLocalLifeUtil.LIZJ(uniqueKey);
            if (jSONObjectLIZJ == null) {
                return baseUrl;
            }
            SchemaInfo.Builder builder = new SchemaInfo.Builder(baseUrl);
            String strOptString = jSONObjectLIZJ.optString("enter_from_merge");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            builder.bdpLogField("enter_from_merge", strOptString);
            builder.bdpLogField("entrance_form", "life_live");
            SchemaInfo schemaInfoBuild = builder.build();
            if (schemaInfoBuild != null && (schema = schemaInfoBuild.toSchema()) != null) {
                return schema;
            }
        }
        return baseUrl;
    }
}
