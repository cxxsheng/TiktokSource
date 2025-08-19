package X;

import com.bytedance.bdp.appbase.netapi.base.RespParamError;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0IgK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C476930IgK {
    @JvmStatic
    public static C476940IgL LIZ(JSONObject json) throws RespParamError {
        Intrinsics.checkNotNullParameter(json, "json");
        JSONObjectProtectorUtils.getLong(json, "err_no");
        String dataPm = JSONObjectProtectorUtils.getString(json, "data");
        Intrinsics.checkNotNullExpressionValue(dataPm, "dataPm");
        if (dataPm.length() == 0) {
            throw new RespParamError("server data:data is empty!");
        }
        return new C476940IgL(dataPm, json);
    }
}
