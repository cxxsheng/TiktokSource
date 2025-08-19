package X;

import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Ow2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C639550Ow2 {
    public static String LIZ() throws JSONException {
        IRoom value;
        Map<String, String> anchorABMap;
        boolean z;
        Iterator<String> itKeys;
        boolean z2;
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObjectLIZIZ = C937180aO1.LIZIZ();
        if (jSONObjectLIZIZ != null && (itKeys = jSONObjectLIZIZ.keys()) != null) {
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (next != null && StringsKt__StringsJVMKt.startsWith$default(next, "rtc_ab", false, 2, null)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    jSONObject.put(next, C937180aO1.LIZLLL(next));
                }
            }
        }
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value = room.getValue()) != null && (anchorABMap = value.getAnchorABMap()) != null) {
            for (String str : anchorABMap.keySet()) {
                if (str != null && StringsKt__StringsJVMKt.startsWith$default(str, "rtc_anchor_ab", false, 2, null)) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    try {
                        jSONObject.put(str, new JSONObject(anchorABMap.get(str)));
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.ut.rtc16", "grtabd", "org/json/JSONException", ProfileManager.VERSION);
                        ALogger.e("rtc_ab", e);
                    }
                }
            }
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }
}
