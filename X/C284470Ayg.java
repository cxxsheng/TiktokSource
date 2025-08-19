package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.core.setting.SettingKey;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Ayg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C284470Ayg {
    public static final SettingKey<C284480Ayh> LIZ = new SettingKey<>("live_preload_interaction_switch", "直播间是否开启预加载交互层", new C284480Ayh(), new C284480Ayh(), false);
    public static final SettingKey<C284490Ayi> LIZIZ = new SettingKey<>("live_widget_priority_split", "组件优先级打散", new C284490Ayi(), new C284490Ayi(), false);

    @JvmStatic
    public static final boolean LIZIZ() {
        return LJFF().LJI();
    }

    @JvmStatic
    public static final boolean LIZLLL() {
        return LIZIZ.getValue().LIZ();
    }

    public static C284480Ayh LJFF() {
        C284480Ayh value = LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value;
    }

    @JvmStatic
    public static final boolean LIZ() {
        if (LJFF().LJI() && LJFF().LIZ()) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LIZJ() {
        if (LJFF().LJI() && LJFF().LIZIZ()) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final void LJI(String info) {
        Intrinsics.checkNotNullParameter(info, "info");
        ALogger.i("LiveInteractionOpt", info);
    }

    @JvmStatic
    public static final void LJ(String errorService, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(errorService, "errorService");
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : ((HashMap) map).entrySet()) {
            jSONObject.put((String) entry.getKey(), entry.getValue());
        }
        LiveTracingMonitor.LIZJ(errorService, LiveTracingMonitor.EventModule.INTERACTION_OPT, LiveTracingMonitor.EventType.BUSSINESS_API_CALL, jSONObject);
    }
}
