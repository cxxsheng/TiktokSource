package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.model.DownloadEventModel;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.11YD, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11YD {
    public static JSONObject LIZ(DownloadEventModel eventModel) {
        String strOptString;
        Intrinsics.checkNotNullParameter(eventModel, "eventModel");
        JSONObject extJson = eventModel.getExtJson();
        if (extJson != null && (strOptString = extJson.optString("ad_extra_data")) != null) {
            try {
                return new JSONObject(strOptString);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.do.dep.adg3", "optgapobj", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
        return null;
    }
}
