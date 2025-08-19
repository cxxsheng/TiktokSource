package X;

import com.bytedance.android.live.browser.jsbridge.IJsBridgeAssistService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import org.json.JSONObject;

/* renamed from: X.04Xy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1157504Xy {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ() {
        Map<String, Class<? extends XBridgeMethod>> methodList;
        if (new SSettingKey<Boolean>() { // from class: X.04Xx
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue() && (methodList = ((IJsBridgeAssistService) ServiceManager.LJIIJ(IJsBridgeAssistService.class)).getMethodList()) != null) {
            Iterator<Map.Entry<String, Class<? extends XBridgeMethod>>> it = methodList.entrySet().iterator();
            while (it.hasNext()) {
                C1157604Xz.LIZ(it.next().getValue());
            }
        }
    }

    public static void LIZ(Object obj, JSONObject jSONObject) {
        try {
            if (jSONObject.opt("__code") == null) {
                Object objOpt = jSONObject.opt("code");
                if (objOpt == null) {
                    if (obj != null) {
                    }
                } else {
                    obj = objOpt;
                }
                jSONObject.put("__code", obj);
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.bro1.j.xbr6", "ada1xbrcod", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
