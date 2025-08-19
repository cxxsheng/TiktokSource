package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge.JsMsg;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0L5Y, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0L5Y {
    @JvmStatic
    public static final void LIZ(JsMsg msg, String enterFrom) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        try {
            ComplianceServiceProvider.settingsService().LJI(enterFrom, JSONObjectProtectorUtils.getString(msg.params, "url"), JSONObjectProtectorUtils.getString(msg.params, "params"));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.com313", "chandpatcom17set1l", "org/json/JSONException", ProfileManager.VERSION);
        }
    }
}
