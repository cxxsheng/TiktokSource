package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.tools.mvtemplate.MvThemeData;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import org.json.JSONObject;

/* renamed from: X.0Gt5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C433880Gt5 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(MvThemeData mvThemeData, ExceptionResult exceptionResult, boolean z) {
        boolean z2;
        String string;
        String string2;
        if (mvThemeData == null) {
            return;
        }
        if (!TextUtils.isEmpty(mvThemeData.LIZIZ()) && !TextUtils.isEmpty(mvThemeData.LIZJ())) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("url", mvThemeData.LIZIZ());
                jSONObject.put("mv_res_id", mvThemeData.LIZJ());
                jSONObject.put("mv_res_name", mvThemeData.LJ());
                TerminalMonitor.monitorStatusRate("mv_resource_download_error_state", 11, jSONObject);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.mv.ut.mvm", "modowerd", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        if (z) {
            try {
                TerminalMonitor.monitorStatusRate("mv_resource_download_error_state", 0, new JSONObject());
                Result.m1866constructorimpl(Unit.INSTANCE);
                return;
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.t.mv.ut.mvm", "modowmvres4", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th2));
                return;
            }
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("url", mvThemeData.LIZIZ());
            jSONObject2.put("mv_res_id", mvThemeData.LIZJ());
            jSONObject2.put("mv_res_name", mvThemeData.LJ());
            String strLIZ = "";
            if (exceptionResult == null || (string = Integer.valueOf(exceptionResult.getErrorCode()).toString()) == null) {
                string = "";
            }
            jSONObject2.put("error_code", string);
            if (exceptionResult == null || (string2 = exceptionResult.toString()) == null) {
                string2 = "";
            }
            jSONObject2.put(PushMessageHelper.ERROR_MESSAGE, string2);
            if (exceptionResult != null && exceptionResult.getException() != null) {
                strLIZ = C1785210wRo.LIZ(exceptionResult.getException());
            }
            jSONObject2.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, strLIZ);
            TerminalMonitor.monitorStatusRate("mv_resource_download_error_state", 1, jSONObject2);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th3) {
            CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.t.mv.ut.mvm", "modowmvres4", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th3));
        }
    }
}
