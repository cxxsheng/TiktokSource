package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.framwork.core.monitor.MonitorUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.net.model.ScopeEnum;
import com.ss.android.ugc.aweme.net.model.UnexpectedConfig;
import com.ss.android.ugc.aweme.net.monitor.NetWorkMonitorManager;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0je7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1293120je7 {
    @JvmStatic
    public static boolean LIZIZ(String className) {
        Intrinsics.checkNotNullParameter(className, "className");
        return StringsKt__StringsKt.contains$default((CharSequence) className, (CharSequence) "Cronet", false, 2, (Object) null);
    }

    @JvmStatic
    public static List LIZ(UnexpectedConfig[] unexpectedConfigArr) {
        String channel = AppContextManager.INSTANCE.getChannel();
        if (unexpectedConfigArr != null) {
            ArrayList arrayList = new ArrayList();
            for (UnexpectedConfig unexpectedConfig : unexpectedConfigArr) {
                C1I5C c1i5c = ScopeEnum.Companion;
                int scope = unexpectedConfig.getScope();
                c1i5c.getClass();
                if (C1I5C.LIZ(channel, scope)) {
                    arrayList.add(unexpectedConfig);
                }
            }
            List list = CollectionsKt___CollectionsKt.toList(arrayList);
            if (list != null) {
                return list;
            }
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @JvmStatic
    public static void LIZJ(String str, String monitorMethod, Exception e) {
        Intrinsics.checkNotNullParameter(monitorMethod, "monitorMethod");
        Intrinsics.checkNotNullParameter(e, "e");
        try {
            JSONObject jSONObject = new JSONObject();
            if (str != null && !StringsKt__StringsKt.isBlank(str)) {
                jSONObject.put("url", str);
            }
            jSONObject.put("exception_name", e.getClass().getSimpleName());
            String message = e.getMessage();
            if (message == null) {
                message = "unknown";
            }
            jSONObject.put("exception_message", message);
            jSONObject.put("monitor_method", monitorMethod);
            MonitorUtils.monitorCommonLog("native_network_monitor_exception_log", jSONObject);
            Object obj = NetWorkMonitorManager.LIZ;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ne.mon.net48", "rmoexc", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
