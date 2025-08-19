package X;

import com.bytedance.android.ec.host.api.search.MALLSCENE;
import com.bytedance.android.ec.hybrid.card.event.ECEvent;
import com.bytedance.android.ec.hybrid.card.event.ECEventCenter;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.ss.android.ugc.aweme.commerce.sdk.ab.ECLiveWindWaneAB;
import com.ss.android.ugc.aweme.commercialize.ecom.ISearchPitayaService;
import com.ss.android.ugc.effectmanager.common.utils.JsonExtKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONObject;

/* renamed from: X.0NVX, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NVX {
    public static final C0NVX LIZ = new C0NVX();
    public static String LIZIZ = "";
    public static String LIZJ = "";
    public static MALLSCENE LIZLLL = MALLSCENE.MALLSCENE_UNKNOWN;

    public static void LIZLLL(MALLSCENE scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        LIZLLL = scene;
    }

    public static void LIZJ(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        if (((C08EO) ECLiveWindWaneAB.LIZIZ.getValue()).LIZ()) {
            LIZIZ = id;
        }
    }

    public static void LIZIZ(String eventName, String str, JSONObject message) {
        String value = LIZLLL.getValue();
        C0NVY c0nvy = new C0NVY("ecom_receive_pitaya");
        c0nvy.LJ = "Pitaya";
        c0nvy.LJFF = "Native";
        c0nvy.LJI = str;
        c0nvy.LJII = eventName;
        c0nvy.LJIIJ = message;
        c0nvy.LJIIIIZZ = Long.valueOf(System.currentTimeMillis());
        c0nvy.LJIIJJI = value;
        c0nvy.LJI();
        switch (C0NGA.LIZ[LIZLLL.ordinal()]) {
            case 1:
                LIZ(str, eventName, LIZIZ, LIZLLL.getValue(), message);
                ECEventCenter.enqueueEvent(new ECEvent(System.currentTimeMillis(), eventName, LIZIZ, JsonExtKt.toMap(message), C01ZB.LIZJ, false));
                break;
            case 2:
                LIZ(str, eventName, null, LIZLLL.getValue(), message);
                break;
            case 3:
                LIZ(str, eventName, LIZJ, LIZLLL.getValue(), message);
                ECEventCenter.enqueueEvent(new ECEvent(System.currentTimeMillis(), eventName, LIZJ, JsonExtKt.toMap(message), false, false));
                Event event = new Event(eventName, System.currentTimeMillis(), null);
                event.setMapParams(JsonExtKt.toMap(message));
                EventCenter.enqueueEvent(event);
                break;
            case 4:
                LIZ(str, eventName, LIZIZ, LIZLLL.getValue(), message);
                ECEventCenter.enqueueEvent(new ECEvent(System.currentTimeMillis(), eventName, LIZIZ, JsonExtKt.toMap(message), false, false));
                Event event2 = new Event(eventName, System.currentTimeMillis(), null);
                event2.setMapParams(JsonExtKt.toMap(message));
                EventCenter.enqueueEvent(event2);
                break;
            case 5:
            case 6:
                LIZ(str, eventName, LIZIZ, LIZLLL.getValue(), message);
                break;
        }
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (Intrinsics.areEqual(eventName, "update_pitaya_upload_info")) {
            C1171560gU3.LIZ = message;
            ((ISearchPitayaService) ServiceManagerExt.LIZ(Reflection.getOrCreateKotlinClass(ISearchPitayaService.class), new ISearchPitayaService() { // from class: X.0NVf
                @Override // com.ss.android.ugc.aweme.commercialize.ecom.ISearchPitayaService
                public final void LIZ(JSONObject message2) {
                    Intrinsics.checkNotNullParameter(message2, "message");
                }
            })).LIZ(message);
        }
    }

    public static void LIZ(String str, String str2, String str3, String str4, JSONObject jSONObject) {
        C0NVY c0nvy = new C0NVY("ecom_send_pitaya");
        c0nvy.LJ = "Native";
        c0nvy.LJFF = "FE";
        c0nvy.LJI = str;
        c0nvy.LJII = str2;
        c0nvy.LJIIJ = jSONObject;
        c0nvy.LJIIIIZZ = Long.valueOf(System.currentTimeMillis());
        c0nvy.LJIIIZ = str3;
        c0nvy.LJIIJJI = str4;
        c0nvy.LJI();
    }
}
