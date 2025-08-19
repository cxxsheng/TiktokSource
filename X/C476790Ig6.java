package X;

import com.bytedance.bdp.appbase.netapi.base.RespParamError;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Ig6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C476790Ig6 {
    /* JADX WARN: Type inference failed for: r2v0, types: [X.0Ig7] */
    @JvmStatic
    public static C476800Ig7 LIZ(final JSONObject json) throws RespParamError {
        Intrinsics.checkNotNullParameter(json, "json");
        JSONObjectProtectorUtils.getLong(json, "err_no");
        final String errtipsPm = JSONObjectProtectorUtils.getString(json, "err_tips");
        Intrinsics.checkNotNullExpressionValue(errtipsPm, "errtipsPm");
        if (errtipsPm.length() == 0) {
            throw new RespParamError("server data:err_tips is empty!");
        }
        ?? r2 = new Object(errtipsPm, json) { // from class: X.0Ig7
            public static final /* synthetic */ int LIZ = 0;

            {
                Intrinsics.checkNotNullParameter(errtipsPm, "errtips");
                Intrinsics.checkNotNullParameter(json, "_rawJson_");
            }
        };
        json.optString("data", null);
        return r2;
    }
}
