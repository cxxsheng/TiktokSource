package X;

import com.bytedance.bdp.appbase.netapi.base.RespParamError;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0IlN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C480060IlN {
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0IlO] */
    @JvmStatic
    public static C480070IlO LIZ(final JSONObject json) throws RespParamError {
        Intrinsics.checkNotNullParameter(json, "json");
        JSONObjectProtectorUtils.getLong(json, "err_no");
        final String errmsgPm = JSONObjectProtectorUtils.getString(json, "err_msg");
        final String logidPm = JSONObjectProtectorUtils.getString(json, "logid");
        Intrinsics.checkNotNullExpressionValue(logidPm, "logidPm");
        if (logidPm.length() == 0) {
            throw new RespParamError("server data:logid is empty!");
        }
        Intrinsics.checkNotNullExpressionValue(errmsgPm, "errmsgPm");
        return new Object(errmsgPm, logidPm, json) { // from class: X.0IlO
            public static final /* synthetic */ int LIZ = 0;

            {
                Intrinsics.checkNotNullParameter(errmsgPm, "errmsg");
                Intrinsics.checkNotNullParameter(logidPm, "logid");
                Intrinsics.checkNotNullParameter(json, "_rawJson_");
            }
        };
    }
}
