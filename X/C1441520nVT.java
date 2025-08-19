package X;

import com.GlobalProxyLancet;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0nVT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1441520nVT {
    public static String LIZ = "self";
    public static long LIZIZ;

    public static boolean LJIIIIZZ(boolean z, boolean z2) {
        return !z || z2;
    }

    public static Boolean LIZJ() {
        return C1433210nI4.LIZ.getValue();
    }

    @JvmStatic
    public static final void LIZIZ() {
        Integer value;
        C1773906qM c1773906qM = C1773906qM.LIZ;
        Integer value2 = c1773906qM.getValue();
        if ((value2 == null || value2.intValue() != 2) && (value = c1773906qM.getValue()) != null) {
            value.intValue();
        }
    }

    public static String LIZLLL() {
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        String currentUserIdStr;
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService == null || (interfaceC1485280oe3User = iUserService.user()) == null || (currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr()) == null) {
            return "0";
        }
        return currentUserIdStr;
    }

    @JvmStatic
    public static final String LJ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        C635860Oq5 c635860Oq5 = new SSettingKey<Boolean>() { // from class: X.0Oq5
            {
                Boolean bool = Boolean.FALSE;
            }
        };
        jSONObject.put(c635860Oq5.getName(), c635860Oq5.getValue().booleanValue() ? 1 : 0);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    @JvmStatic
    public static final void LJIIJJI() {
        C2359291HGy.LIZLLL().sendLog("livesdk_live_moke_live_pop_window_show", MapsKt__MapsKt.mapOf(TuplesKt.to("moke_live_duration", String.valueOf((System.currentTimeMillis() - LIZIZ) / 1000)), TuplesKt.to("select_type", LIZ)), new Object[0]);
    }

    @JvmStatic
    public static final boolean LIZ(LiveMode liveMode) {
        if (liveMode != LiveMode.VIDEO && liveMode != LiveMode.AUDIO && liveMode != LiveMode.SCREEN_RECORD) {
            return false;
        }
        return true;
    }

    public static String LJII(LiveMode liveMode) {
        if (liveMode != null) {
            int i = C04PH.LIZ[liveMode.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i == 5) {
                                return "media";
                            }
                            return "";
                        }
                        return "video_live";
                    }
                    return "game";
                }
                return "third_party";
            }
            return "voice_live";
        }
        return "";
    }

    @JvmStatic
    public static final void LJIIJ(String clickType) {
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        C2359291HGy.LIZLLL().sendLog("livesdk_live_moke_live_pop_window_click", MapsKt__MapsKt.mapOf(TuplesKt.to("moke_live_duration", String.valueOf((System.currentTimeMillis() - LIZIZ) / 1000)), TuplesKt.to("select_type", LIZ), TuplesKt.to("action_type", clickType)), new Object[0]);
    }

    public static boolean LJIIIZ(boolean z, boolean z2) {
        Boolean boolLJIIIIZZ;
        if ((z && !z2) || (boolLJIIIIZZ = C1441530nVU.LIZ.getValue().LJIIIIZZ()) == null || !boolLJIIIIZZ.booleanValue()) {
            return false;
        }
        return true;
    }

    public static Map LJFF(String enterFromPage, String str, LiveMode liveMode) {
        Intrinsics.checkNotNullParameter(enterFromPage, "enterFromPage");
        Pair[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to("anchor_id", LIZLLL());
        if (str == null) {
            str = "live_take_page";
        }
        pairArr[1] = TuplesKt.to("event_page", str);
        pairArr[2] = TuplesKt.to("enter_from_page", enterFromPage);
        pairArr[3] = TuplesKt.to("live_type", LJII(liveMode));
        return MapsKt__MapsKt.mutableMapOf(pairArr);
    }
}
