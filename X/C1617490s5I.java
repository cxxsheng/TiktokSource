package X;

import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.ies.sdk.widgets.Widget;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.List;
import org.json.JSONObject;

/* renamed from: X.0s5I, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1617490s5I {
    public static final /* synthetic */ int LIZJ = 0;
    public final Widget LIZ;
    public List<? extends InterfaceC1617500s5J> LIZIZ;

    public C1617490s5I(Widget widget) {
        this.LIZ = widget;
    }

    public static void LIZ(String str) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("lifecycle", str);
        jSONObject.put(PushMessageHelper.ERROR_TYPE, "data_center_is_null");
        JSONObject jSONObject2 = new JSONObject();
        LiveTracingMonitor.LJ("ttlive_widget_error", LiveTracingMonitor.EventModule.INTERACTION_OPT, jSONObject, new JSONObject(), jSONObject2);
    }
}
