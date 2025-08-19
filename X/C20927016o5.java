package X;

import com.bytedance.android.live.core.monitor.LiveTracingMonitorKt;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.16o5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20927016o5 {
    public final InterfaceC20901816k1 LIZ;

    public final C20924616nh LIZLLL() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZ;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.A();
        }
        return null;
    }

    public C20927016o5(C20900616jp c20900616jp) {
        this.LIZ = c20900616jp;
    }

    public static void LIZ(HashMap map, C20928316oI c20928316oI) {
        String str;
        C20923616nX c20923616nX = c20928316oI.LIZ;
        map.put("invite_type", String.valueOf(c20923616nX.LIZ));
        map.put("game_app_id", c20923616nX.LIZJ);
        map.put("biz_type", c20923616nX.LIZIZ.toString());
        map.put("invite_isOnceMore", String.valueOf(c20923616nX.LJFF));
        if (c20923616nX.LJ) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("limited_by_stream_mixtype", str);
        map.put("end_reason", c20928316oI.LIZIZ);
    }

    public static void LIZIZ(HashMap map, C20928416oJ c20928416oJ) {
        String str;
        C20923616nX c20923616nX = c20928416oJ.LIZ;
        map.put("invite_type", String.valueOf(c20923616nX.LIZ));
        map.put("game_app_id", c20923616nX.LIZJ);
        map.put("biz_type", c20923616nX.LIZIZ.toString());
        map.put("invite_isOnceMore", String.valueOf(c20923616nX.LJFF));
        if (c20923616nX.LJ) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("limited_by_stream_mixtype", str);
        map.put("name", c20928416oJ.LIZIZ);
    }

    public static void LIZJ(HashMap map, C20928616oL c20928616oL) {
        String str;
        C20923616nX c20923616nX = c20928616oL.LIZ;
        map.put("invite_type", String.valueOf(c20923616nX.LIZ));
        map.put("game_app_id", c20923616nX.LIZJ);
        map.put("biz_type", c20923616nX.LIZIZ.toString());
        map.put("invite_isOnceMore", String.valueOf(c20923616nX.LJFF));
        if (c20923616nX.LJ) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("limited_by_stream_mixtype", str);
        map.put("name", c20928616oL.LIZIZ);
    }

    public static void LJ(C20927016o5 c20927016o5, String str, Map map) {
        InterfaceC20945216r1 interfaceC20945216r1LLFII;
        LiveTracingMonitorKt.EventModule eventModule;
        Integer num = 1;
        JSONObject jSONObject = new JSONObject(new HashMap(map));
        HashMap map2 = new HashMap();
        map2.put("android_event_key", str);
        InterfaceC20901816k1 interfaceC20901816k1 = c20927016o5.LIZ;
        if (interfaceC20901816k1 != null && (interfaceC20945216r1LLFII = interfaceC20901816k1.LLFII()) != null) {
            if (num != null && num.intValue() == 1) {
                eventModule = LiveTracingMonitorKt.EventModule.PK;
            } else {
                eventModule = LiveTracingMonitorKt.EventModule.MULTI_LINKER;
            }
            interfaceC20945216r1LLFII.LIZJ(str, eventModule, 0, null, map2, jSONObject, null, null);
        }
    }
}
