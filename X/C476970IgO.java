package X;

import com.bytedance.bdp.appbase.netapi.base.RespParamError;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0IgO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C476970IgO {
    @JvmStatic
    public static C476980IgP LIZ(JSONObject json) throws RespParamError {
        Intrinsics.checkNotNullParameter(json, "json");
        JSONObjectProtectorUtils.getLong(json, "error");
        String dataPm = JSONObjectProtectorUtils.getString(json, "data");
        Intrinsics.checkNotNullExpressionValue(dataPm, "dataPm");
        if (dataPm.length() == 0) {
            throw new RespParamError("server data:data is empty!");
        }
        return new C476980IgP(dataPm, json);
    }
}
