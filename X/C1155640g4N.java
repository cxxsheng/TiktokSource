package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.impl.utils.LuckyCatALogHelper;
import com.google.gson.Gson;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0g4N, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1155640g4N {
    public static final Gson LIZ = new Gson();

    public static void LIZ(String str, Map map, C1155600g4J c1155600g4J) {
        ((HashMap) map).isEmpty();
        try {
            StringBuilder sb = new StringBuilder(str);
            if (!((HashMap) map).isEmpty()) {
                sb.append("|xParam:");
                sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(map)));
            }
            Map<String, String> mapLIZ = c1155600g4J.LIZ();
            if (mapLIZ != null && !mapLIZ.isEmpty()) {
                sb.append("|xContext:");
                sb.append(LIZ.toJson(c1155600g4J));
            }
            String string = sb.toString();
            Intrinsics.checkExpressionValueIsNotNull(string, "builder.toString()");
            str = string;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.ut.LuckyCatDyLogger", "forme", "java/lang/Exception", ProfileManager.VERSION);
            C1160410gC4.LIZIZ("LuckyCatDyLogger", "formatMessage error : " + e.getMessage());
        }
        LuckyCatALogHelper.LJI.getClass();
        LuckyCatALogHelper.LIZ(4, "RouteALog", str);
    }
}
