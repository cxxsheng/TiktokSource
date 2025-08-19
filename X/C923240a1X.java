package X;

import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.Iterator;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0a1X, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C923240a1X extends BaseMonitor {
    public static final C923240a1X LIZ = new C923240a1X();

    public static String LJIIZILJ() {
        StackTraceElement[] stackTrace = ThreadMethodProxy.currentThread().getStackTrace();
        StringBuilder sb = new StringBuilder();
        Iterator it = ArrayIteratorKt.iterator(stackTrace);
        while (it.hasNext()) {
            sb.append(((StackTraceElement) it.next()).toString());
            sb.append("\n");
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static void LJIJ(String errorMsg, String roomId, String clazzName, String str) throws JSONException {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(clazzName, "clazzName");
        if (!LiveInfraSettingKeys.LIVE_BACKEND_TASK_CONFIG.getValue().LIZJ()) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        BaseMonitor.LJIILJJIL(jSONObject, "room_id", roomId);
        BaseMonitor.LJIILJJIL(jSONObject, "biz_class_name", clazzName);
        if (str != null) {
            BaseMonitor.LJIILJJIL(jSONObject, "server_room_id", str);
        }
        BaseMonitor.LJIILJJIL(jSONObject2, PushMessageHelper.ERROR_MESSAGE, errorMsg);
        LiveTracingMonitor.LIZLLL("ttlive_backend_business_fail", LiveTracingMonitor.EventModule.BACKEND, LiveTracingMonitor.EventType.SERVER_API_CALL, null, jSONObject2, jSONObject);
    }
}
