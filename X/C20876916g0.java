package X;

import com.bytedance.android.live.core.monitor.LiveTracingMonitorKt;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.16g0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20876916g0 extends C20899216jb {
    public static final /* synthetic */ int e = 0;

    public final void LJIIL(Throwable th) {
        if (!LJIIJ()) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        if (th != null) {
            C20899216jb.LJIIJJI(th, jSONObject);
            LJIILJJIL("manual_clear_link_score_failed", jSONObject);
        } else {
            LJIILJJIL("manual_clear_link_score_success", jSONObject);
        }
    }

    public final void LJIILIIL(Throwable th, boolean z) {
        if (!LJIIJ()) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        C20881316gi.LJFF(jSONObject, "show_score", z);
        if (th != null) {
            C20899216jb.LJIIJJI(th, jSONObject);
            LJIILJJIL("manual_switch_link_score_status_failed", jSONObject);
        } else {
            LJIILJJIL("manual_switch_link_score_status_success", jSONObject);
        }
    }

    public final void LJIILJJIL(String event, JSONObject params) {
        InterfaceC20945216r1 interfaceC20945216r1LLFII;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(params, "params");
        LJI(params);
        LIZJ(params);
        C20881316gi.LIZLLL(params, "event", event);
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        HashMap map = new HashMap();
        map.put("android_event_key", event);
        InterfaceC20901816k1 interfaceC20901816k1 = this.d;
        if (interfaceC20901816k1 != null && (interfaceC20945216r1LLFII = interfaceC20901816k1.LLFII()) != null) {
            interfaceC20945216r1LLFII.LIZJ(event, LiveTracingMonitorKt.EventModule.MULTI_LINKER, 0, null, map, params, jSONObject, jSONObject2);
        }
    }

    public C20876916g0(InterfaceC20896516jA interfaceC20896516jA, InterfaceC1487320ohL interfaceC1487320ohL, C20900616jp c20900616jp) {
        super(interfaceC20896516jA, interfaceC1487320ohL, c20900616jp);
    }
}
