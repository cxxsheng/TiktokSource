package X;

import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0r1H, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1576560r1H {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final String LIZ() {
        InterfaceC1162204Zt<? extends C1584160rDX> interfaceC1162204ZtSQ0;
        C1584160rDX value;
        InterfaceC1162204Zt<? extends C1584160rDX> interfaceC1162204ZtSQ02;
        C1584160rDX value2;
        InterfaceC1162204Zt<? extends C1584160rDX> interfaceC1162204ZtSQ03;
        C1584160rDX value3;
        InterfaceC1576830r1i interfaceC1576830r1iLJIIJJI = C1635900sYz.LJIIJJI();
        if (interfaceC1576830r1iLJIIJJI != null && (interfaceC1162204ZtSQ0 = interfaceC1576830r1iLJIIJJI.sQ0()) != null && (value = interfaceC1162204ZtSQ0.getValue()) != null) {
            int i = value.LIZLLL;
            if (i != 0) {
                long j = 0;
                if (i != 1) {
                    if (i == 2) {
                        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                        InterfaceC1576830r1i interfaceC1576830r1iLJIIJJI2 = C1635900sYz.LJIIJJI();
                        if (interfaceC1576830r1iLJIIJJI2 != null && (interfaceC1162204ZtSQ03 = interfaceC1576830r1iLJIIJJI2.sQ0()) != null && (value3 = interfaceC1162204ZtSQ03.getValue()) != null) {
                            j = value3.LJIIJ;
                        }
                        if (jCurrentTimeMillis - j > 1209600) {
                            return "expired_out_14d";
                        }
                        return "expired_in_14d";
                    }
                    return "null";
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis() / 1000;
                InterfaceC1576830r1i interfaceC1576830r1iLJIIJJI3 = C1635900sYz.LJIIJJI();
                if (interfaceC1576830r1iLJIIJJI3 != null && (interfaceC1162204ZtSQ02 = interfaceC1576830r1iLJIIJJI3.sQ0()) != null && (value2 = interfaceC1162204ZtSQ02.getValue()) != null) {
                    j = value2.LJIIJ;
                }
                if (j - jCurrentTimeMillis2 > 604800) {
                    return "activated_over_7d";
                }
                return "activated_in_7d";
            }
            return "nonactivated";
        }
        return "null";
    }

    public static void LIZIZ(int i, boolean z) {
        boolean zBooleanValue;
        Object obj;
        String str;
        String str2;
        InterfaceC1702306eo<Boolean> interfaceC1702306eoIsAnchor;
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to("livevip_status", LIZ());
        InterfaceC1576830r1i interfaceC1576830r1iLJIIJJI = C1635900sYz.LJIIJJI();
        if (interfaceC1576830r1iLJIIJJI != null && (interfaceC1702306eoIsAnchor = interfaceC1576830r1iLJIIJJI.isAnchor()) != null) {
            zBooleanValue = interfaceC1702306eoIsAnchor.getValue().booleanValue();
        } else {
            zBooleanValue = false;
        }
        String str3 = ProfileManager.VERSION;
        if (!zBooleanValue) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        pairArr[1] = TuplesKt.to("is_anchor", obj);
        if (!z) {
            str3 = "0";
        }
        pairArr[2] = TuplesKt.to("is_dotted", str3);
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        if (i == 2) {
            if (InterfaceC1584170rDY.LJIJI.LIZ().booleanValue()) {
                str2 = "vip_page";
            } else {
                str2 = UGCMonitor.EVENT_COMMENT;
            }
            mapMutableMapOf.put("request_page", str2);
        } else {
            if (i == 1) {
                str = "livesdk_livevip_emoji_tab_show";
            }
            MiddlewareLiveLogger.inst().sendLog(str, mapMutableMapOf, IRoom.class, C274780Aj3.class);
        }
        str = "livesdk_livevip_emoji_tab_click";
        MiddlewareLiveLogger.inst().sendLog(str, mapMutableMapOf, IRoom.class, C274780Aj3.class);
    }
}
