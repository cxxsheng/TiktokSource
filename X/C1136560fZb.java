package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0fZb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1136560fZb {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String pageName) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("page_name", pageName);
            TrackerAttributionWrapper.appLogNewUtilsOnEventV3("inc_playlet_video_icon_click", jSONObject, "com.ss.android.ugc.pendant_base.playlet_video.hepler.PlayletMobHelper", "com.ss.android.ugc.pendant_base.playlet_video.hepler.PlayletMobHelper", "mobIncPlayletVideoIconClickEvent", "(Ljava/lang/String;)V", "0");
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.pen.pla13.hep.pla23", "minc1pla4viiccle", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static void LIZIZ(int i, String pageName, String taskName, String extText) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        Intrinsics.checkNotNullParameter(extText, "extText");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("page_name", pageName);
            jSONObject.put("task_id", i);
            jSONObject.put("task_name", taskName);
            jSONObject.put("ext_text", extText);
            TrackerAttributionWrapper.appLogNewUtilsOnEventV3("inc_playlet_video_icon_ext_click", jSONObject, "com.ss.android.ugc.pendant_base.playlet_video.hepler.PlayletMobHelper", "com.ss.android.ugc.pendant_base.playlet_video.hepler.PlayletMobHelper", "mobIncPlayletVideoIconExtClickEvent", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "0");
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.pen.pla13.hep.pla23", "minc1pla4viicext1cle", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static void LIZJ(int i, String pageName, String taskName, String extText) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        Intrinsics.checkNotNullParameter(extText, "extText");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("page_name", pageName);
            jSONObject.put("task_id", i);
            jSONObject.put("task_name", taskName);
            jSONObject.put("ext_text", extText);
            TrackerAttributionWrapper.appLogNewUtilsOnEventV3("inc_playlet_video_icon_ext_show", jSONObject, "com.ss.android.ugc.pendant_base.playlet_video.hepler.PlayletMobHelper", "com.ss.android.ugc.pendant_base.playlet_video.hepler.PlayletMobHelper", "mobIncPlayletVideoIconExtShowEvent", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "0");
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.pen.pla13.hep.pla23", "minc1pla4viicext1se", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
