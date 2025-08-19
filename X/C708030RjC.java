package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.aweme.creative.LiteVideoDiaryModel;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0RjC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C708030RjC {
    public static final LiteVideoDiaryModel LIZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        try {
            JSONObject jSONObject = new JSONObject(str);
            return new LiteVideoDiaryModel(jSONObject.optString("theme_id"), jSONObject.optString("major"), jSONObject.optString("minor"), jSONObject.optString("diary_type"));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ext.com.dia46", "tdia14mod", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
