package X;

import com.bytedance.bdp.appbase.netapi.base.RespParamError;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0J4u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C490370J4u {
    @JvmStatic
    public static C490380J4v LIZ(JSONObject json) throws RespParamError {
        Intrinsics.checkNotNullParameter(json, "json");
        String downloadurlPm = JSONObjectProtectorUtils.getString(json, "download_url");
        Intrinsics.checkNotNullExpressionValue(downloadurlPm, "downloadurlPm");
        if (downloadurlPm.length() == 0) {
            throw new RespParamError("server data:download_url is empty!");
        }
        String taskidPm = JSONObjectProtectorUtils.getString(json, "task_id");
        Intrinsics.checkNotNullExpressionValue(taskidPm, "taskidPm");
        if (taskidPm.length() == 0) {
            throw new RespParamError("server data:task_id is empty!");
        }
        C490380J4v c490380J4v = new C490380J4v(downloadurlPm, taskidPm, json);
        c490380J4v.LIZJ = json.optString("pre_url", null);
        c490380J4v.LIZLLL = json.optString(MiPushMessage.KEY_TITLE, null);
        return c490380J4v;
    }
}
