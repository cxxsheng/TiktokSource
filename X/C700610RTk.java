package X;

import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.tools.ToolsUrlModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0RTk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C700610RTk implements InterfaceC700510RTa {
    public static final C700610RTk LIZ = new C700610RTk();

    @Override // X.InterfaceC700510RTa
    public final void LIZLLL(C0RQZ c0rqz) {
        String strLIZ;
        String strLIZIZ;
        ToolsUrlModel toolsUrlModelLIZJ;
        try {
            JSONObject jSONObject = new JSONObject();
            String strLJ = null;
            if (c0rqz != null && (toolsUrlModelLIZJ = c0rqz.LIZJ()) != null) {
                strLIZ = toolsUrlModelLIZJ.LIZ();
            } else {
                strLIZ = null;
            }
            jSONObject.put("download_urls", strLIZ);
            if (c0rqz != null) {
                strLIZIZ = c0rqz.LIZIZ();
            } else {
                strLIZIZ = null;
            }
            jSONObject.put("name", strLIZIZ);
            if (c0rqz != null) {
                strLJ = c0rqz.LJ();
            }
            jSONObject.put("value", strLJ);
            TerminalMonitor.monitorStatusRate("moji_resource_download_sucess_rate", 0, jSONObject);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.st.ty.mim1.per11", "mores2dowsu", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // X.InterfaceC700510RTa
    public final void LIZIZ(C0RQZ c0rqz, Integer num, String str) {
        String strLIZ;
        String strLIZIZ;
        ToolsUrlModel toolsUrlModelLIZJ;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("error_code", num);
            jSONObject.put("error_msg", str);
            String strLJ = null;
            if (c0rqz != null && (toolsUrlModelLIZJ = c0rqz.LIZJ()) != null) {
                strLIZ = toolsUrlModelLIZJ.LIZ();
            } else {
                strLIZ = null;
            }
            jSONObject.put("download_urls", strLIZ);
            if (c0rqz != null) {
                strLIZIZ = c0rqz.LIZIZ();
            } else {
                strLIZIZ = null;
            }
            jSONObject.put("name", strLIZIZ);
            if (c0rqz != null) {
                strLJ = c0rqz.LJ();
            }
            jSONObject.put("value", strLJ);
            TerminalMonitor.monitorStatusRate("moji_resource_download_sucess_rate", 1, jSONObject);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.st.ty.mim1.per11", "mores2dowfa", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // X.InterfaceC700510RTa
    public final void LIZJ(String id, Effect effect, String action, Integer num) {
        String extra;
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(action, "action");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("md5", id);
            List<String> composerPath = null;
            if (effect != null) {
                extra = effect.getExtra();
            } else {
                extra = null;
            }
            jSONObject.put("id_map", extra);
            jSONObject.put("action", action);
            Gson gson = C2268221DjV.LIZ().LJJLIIIJLJLI().getGson();
            if (effect != null) {
                composerPath = effect.getComposerPath();
            }
            jSONObject.put("filePaths", gson.toJson(composerPath));
            jSONObject.put("pos", num);
            jSONObject.put("duration", SystemClock.elapsedRealtime() - 0);
            TerminalMonitor.monitorStatusRate("aweme_moji_download_sucess_rate", 0, jSONObject);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.st.ty.mim1.per11", "momojdowsu", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // X.InterfaceC700510RTa
    public final void LIZ(String id, Effect effect, String action, Integer num, Integer num2, String str) {
        String extra;
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(action, "action");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("md5", id);
            List<String> composerPath = null;
            if (effect != null) {
                extra = effect.getExtra();
            } else {
                extra = null;
            }
            jSONObject.put("id_map", extra);
            jSONObject.put("action", action);
            Gson gson = C2268221DjV.LIZ().LJJLIIIJLJLI().getGson();
            if (effect != null) {
                composerPath = effect.getComposerPath();
            }
            jSONObject.put("filePaths", gson.toJson(composerPath));
            jSONObject.put("pos", num);
            jSONObject.put("errorCode", num2);
            jSONObject.put("errorDesc", str);
            TerminalMonitor.monitorStatusRate("aweme_moji_download_sucess_rate", 1, jSONObject);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.st.ty.mim1.per11", "momojdowfa", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
