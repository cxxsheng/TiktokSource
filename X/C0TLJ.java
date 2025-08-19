package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.LynxCardStruct;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0TLJ, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TLJ {
    public static final boolean LIZ(Aweme aweme) {
        Object obj;
        String desc;
        C0TLA c0tla;
        String str;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        String strLIZIZ = null;
        try {
            LynxCardStruct lynxCardStruct = aweme.lynxCardStruct;
            if (lynxCardStruct != null && (str = lynxCardStruct.lynxParams) != null && (jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("video_info")) != null && (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("share_story_ui_info")) != null) {
                C0TLA c0tla2 = new C0TLA();
                c0tla2.LIZJ(jSONObjectOptJSONObject2.optString("ui_name"));
                c0tla2.LIZLLL(jSONObjectOptJSONObject2.optString("ui_version"));
                c0tla = c0tla2;
            } else {
                c0tla = null;
            }
            Result.m1866constructorimpl(c0tla);
            obj = c0tla;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.men1.beh.tra5.biz.ShareStoryTagTransformKt", "shareStoryUIInfo", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            obj = objCreateFailure;
        }
        boolean zM1872isFailureimpl = Result.m1872isFailureimpl(obj);
        Object obj2 = obj;
        if (zM1872isFailureimpl) {
            obj2 = null;
        }
        C0TLA c0tla3 = (C0TLA) obj2;
        if (c0tla3 != null) {
            strLIZIZ = c0tla3.LIZIZ();
        }
        if (Intrinsics.areEqual(strLIZIZ, "non_postscript")) {
            return true;
        }
        if (aweme.isSharePost && (desc = aweme.getDesc()) != null && desc.length() != 0) {
            return true;
        }
        return false;
    }
}
