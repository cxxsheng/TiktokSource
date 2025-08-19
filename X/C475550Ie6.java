package X;

import com.bytedance.bdp.appbase.netapi.base.RespParamError;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Ie6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C475550Ie6 {
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0Ie5] */
    @JvmStatic
    public static C475540Ie5 LIZ(final JSONObject json) throws RespParamError {
        Intrinsics.checkNotNullParameter(json, "json");
        JSONObjectProtectorUtils.getLong(json, "code");
        final String msgPm = JSONObjectProtectorUtils.getString(json, "msg");
        Intrinsics.checkNotNullExpressionValue(msgPm, "msgPm");
        if (msgPm.length() == 0) {
            throw new RespParamError("server data:msg is empty!");
        }
        return new Object(msgPm, json) { // from class: X.0Ie5
            public static final /* synthetic */ int LIZ = 0;

            {
                Intrinsics.checkNotNullParameter(msgPm, "msg");
                Intrinsics.checkNotNullParameter(json, "_rawJson_");
            }
        };
    }
}
