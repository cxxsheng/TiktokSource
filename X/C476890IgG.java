package X;

import com.bytedance.bdp.appbase.netapi.base.RespParamError;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0IgG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C476890IgG {
    @JvmStatic
    public static C476900IgH LIZ(JSONObject json) throws RespParamError {
        Intrinsics.checkNotNullParameter(json, "json");
        long j = JSONObjectProtectorUtils.getLong(json, "code");
        String msgPm = JSONObjectProtectorUtils.getString(json, "msg");
        Intrinsics.checkNotNullExpressionValue(msgPm, "msgPm");
        if (msgPm.length() == 0) {
            throw new RespParamError("server data:msg is empty!");
        }
        C476900IgH c476900IgH = new C476900IgH(j, msgPm, json);
        c476900IgH.LIZIZ = json.optString("data", null);
        return c476900IgH;
    }
}
