package X;

import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0rpN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1607620rpN {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(Map map, boolean z) {
        String str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        linkedHashMap.put("is_notice", str);
        LJ("livesdk_vs_guest_book_skin_show", linkedHashMap);
    }

    public static void LJ(String str, Map map) {
        InterfaceC1702406ep<Object> interfaceC1702406epSl1;
        ReplayDataContext replayDataContextLJFF;
        InterfaceC1753706n6 interfaceC1753706n6LIZJ = C1756906nc.LIZJ();
        if (interfaceC1753706n6LIZJ != null && (replayDataContextLJFF = interfaceC1753706n6LIZJ.LJFF(null)) != null) {
            interfaceC1702406epSl1 = replayDataContextLJFF.sl1();
        } else {
            interfaceC1702406epSl1 = null;
        }
        if ((interfaceC1702406epSl1 instanceof InterfaceC1702406ep) && interfaceC1702406epSl1 != null && interfaceC1702406epSl1.getValue() != null) {
            InterfaceC1894107Ng interfaceC1894107NgLJFF = C1756906nc.LJFF();
            if (interfaceC1894107NgLJFF != null) {
                interfaceC1894107NgLJFF.LIZIZ(null, str, map, new Object[0]);
                return;
            }
            return;
        }
        AnonymousClass0701.LJIIJJI().LJIILL(str, "live", "", "live_detail", MapsKt__MapsKt.toMap(map));
    }

    public static void LIZ(boolean z, boolean z2, Map map) {
        String str;
        String str2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        if (z2) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        linkedHashMap.put("is_notice", str);
        if (z) {
            str2 = "choose";
        } else {
            str2 = "cancel";
        }
        linkedHashMap.put("click_type", str2);
        LJ("livesdk_vs_guest_book_skin_click", linkedHashMap);
    }

    public static void LIZLLL(boolean z, boolean z2, boolean z3, Map map) {
        Object obj;
        String str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        String str2 = ProfileManager.VERSION;
        if (!z) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        linkedHashMap.put("pay_status", obj);
        if (z2) {
            str = "skin";
        } else {
            str = "nameplate";
        }
        linkedHashMap.put("vs_skin_type", str);
        if (!z3) {
            str2 = "0";
        }
        linkedHashMap.put("is_free", str2);
        LJ("livesdk_vs_guest_book_skin_item_show", linkedHashMap);
    }

    public static void LIZJ(String str, boolean z, boolean z2, boolean z3, Map map) {
        Object obj;
        String str2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        String str3 = ProfileManager.VERSION;
        if (!z) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        linkedHashMap.put("pay_status", obj);
        if (z2) {
            str2 = "skin";
        } else {
            str2 = "nameplate";
        }
        linkedHashMap.put("vs_skin_type", str2);
        if (!z3) {
            str3 = "0";
        }
        linkedHashMap.put("is_free", str3);
        linkedHashMap.put("click_type", "choose");
        if (z2) {
            if (str == null) {
                str = "";
            }
            linkedHashMap.put("vs_skin_id", str);
        } else {
            if (str == null) {
                str = "";
            }
            linkedHashMap.put("vs_medal_id", str);
        }
        LJ("livesdk_vs_guest_book_skin_item_click", linkedHashMap);
    }
}
