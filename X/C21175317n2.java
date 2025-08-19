package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.ref.Reference;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17n2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21175317n2 implements InterfaceC2359281HGx {
    public static final C21175317n2 a = new C21175317n2();

    @Override // X.InterfaceC2359281HGx
    public final void A1() {
    }

    @Override // X.InterfaceC2359281HGx
    public final void LJJJLIIL() {
    }

    @Override // X.InterfaceC2359281HGx
    public final void f9(String eventName, Map<String, String> params) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        LIZ(eventName, params);
    }

    public static void LIZ(String eventName, Map eventProperties) {
        C21177617nP c21177617nP;
        String str;
        String strRelease;
        String string;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(eventProperties, "eventProperties");
        Object obj = eventProperties.get("_exchange_session_id");
        if (obj == null) {
            return;
        }
        Reference reference = (Reference) ((LinkedHashMap) C21177617nP.LJIIL).get(obj);
        Boolean boolValueOf = null;
        if (reference != null && (c21177617nP = (C21177617nP) reference.get()) != null) {
            eventProperties.remove("_exchange_session_id");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("request_page", "diamond_not_enough");
            InterfaceC15980067j.LJJLIL.getClass();
            InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
            if (interfaceC1642330sjM != null) {
                boolValueOf = Boolean.valueOf(interfaceC1642330sjM.isAnchor());
            }
            if (boolValueOf != null && boolValueOf.booleanValue()) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            linkedHashMap.put("is_anchor", str);
            linkedHashMap.put("gem_balance", String.valueOf(c21177617nP.LIZJ()));
            String str2 = "";
            switch (C21175217n1.LIZ[c21177617nP.LIZ.LIZIZ.ordinal()]) {
                case 1:
                    C02ZS c02zs = c21177617nP.LJI;
                    String str3 = (String) c02zs.b.LIZ(c02zs, C02ZS.c[0]);
                    if (str3.length() > 0) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("sendgift_");
                        sb.append(str3);
                        strRelease = StringBuilderCache.release(sb);
                        break;
                    } else {
                        strRelease = "gift_panel_sendgift";
                        break;
                    }
                case 2:
                    strRelease = "send_danmu";
                    break;
                case 3:
                    strRelease = "fansclub_panel_join_fansclub";
                    break;
                case 4:
                    strRelease = "send_redpackage";
                    break;
                case 5:
                    strRelease = "send_luckybag";
                    break;
                case 6:
                case 7:
                    strRelease = "luckybag_join_fansclub";
                    break;
                default:
                    strRelease = "";
                    break;
            }
            linkedHashMap.put("exchange_scene", strRelease);
            Long l = c21177617nP.LIZ.LJI;
            if (l != null && (string = l.toString()) != null) {
                str2 = string;
            }
            linkedHashMap.put("selected_gift_id", str2);
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                Object key = entry.getKey();
                Object value = entry.getValue();
                if (!eventProperties.containsKey(key)) {
                    eventProperties.put(key, value);
                }
            }
        }
    }
}
