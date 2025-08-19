package X;

import O.O;
import android.content.Context;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mira.plugin.trip.zootopia.Zootopia;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.19v2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21734519v2 {
    @JvmStatic
    public static void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        try {
            Zootopia.printALog(msg);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.rep7.zoo", "l", "java/lang/Throwable", ProfileManager.VERSION);
            ALog.e("arsc_hook", O.C("Zootopia.printALog failed, origin log: ", msg));
        }
    }

    @JvmStatic
    public static void LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            LIZ("loadSplitArsc logContextInfo origin AssetsManager " + context.getAssets() + '(' + context.getAssets().hashCode() + ')');
            Map<String, Object> mapLIZIZ = C21734219uz.LIZIZ(context.getAssets());
            LIZ("loadSplitArsc logContextInfo origin ApkAssets Info: ");
            HashMap map = (HashMap) mapLIZIZ;
            for (String str : map.keySet()) {
                Object obj = map.get(str);
                if (obj != null) {
                    LIZ("apkAssets: " + obj + '(' + obj.hashCode() + "), path: " + str);
                } else {
                    LIZ("apkAssets: " + obj + ", path: " + str);
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.rep7.zoo", "lcon5i", "java/lang/Throwable", ProfileManager.VERSION);
            LIZ("loadSplitArsc logContextInfo origin logContextInfo error: " + C635602Tf.LIZ(th));
        }
    }

    @JvmStatic
    public static void LIZJ(String str, String group, Throwable th) throws JSONException {
        Intrinsics.checkNotNullParameter(group, "group");
        JSONObject jSONObject = new JSONObject();
        String strLIZ = C635602Tf.LIZ(th);
        jSONObject.putOpt("msg", str);
        jSONObject.putOpt("err_msg", strLIZ);
        jSONObject.putOpt("group", group);
        jSONObject.putOpt("event_version", 2011);
        ApmAgent.monitorEvent("arsc_load_failed", jSONObject, new JSONObject(), new JSONObject());
    }
}
