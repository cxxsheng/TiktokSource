package X;

import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.api.feature.PTYCustomSchemaFunction;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.13Cv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public abstract class AbstractC20015013Cv implements PTYCustomSchemaFunction {
    public static final /* synthetic */ int LIZ = 0;

    public abstract String LIZ();

    @Override // com.bytedance.pitaya.api.feature.PTYCustomSchemaFunction
    public Object invoke(JSONObject jSONObject, JSONArray jSONArray, JSONObject jSONObject2) {
        ECLogService eCLogService = ECLogService.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ecom_feature_infra_");
        sb.append(LIZ());
        ECLogService.ECLogger eCLoggerTag = eCLogService.tag(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("invoke with params = ");
        sb2.append(jSONObject2);
        eCLoggerTag.d(StringBuilderCache.release(sb2));
        return null;
    }
}
