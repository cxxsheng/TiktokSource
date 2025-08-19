package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogALog;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogALogHelper;
import com.google.gson.Gson;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0g4R, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1155680g4R {
    public static final Gson LIZ = new Gson();

    public static String LIZIZ(String str, Map map, C1155670g4Q c1155670g4Q) {
        boolean z;
        boolean z2;
        Map<String, String> mapLIZ;
        boolean z3 = false;
        if (map != null && !map.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z && c1155670g4Q == null) {
            return str;
        }
        try {
            StringBuilder sb = new StringBuilder(str);
            if (map != null && !map.isEmpty()) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (!z2) {
                sb.append("|xParam:");
                sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(map)));
            }
            if (c1155670g4Q != null) {
                mapLIZ = c1155670g4Q.LIZ();
            } else {
                mapLIZ = null;
            }
            if (mapLIZ == null || mapLIZ.isEmpty()) {
                z3 = true;
            }
            if (!z3) {
                sb.append("|xContext:");
                sb.append(LIZ.toJson(c1155670g4Q));
            }
            String string = sb.toString();
            Intrinsics.checkExpressionValueIsNotNull(string, "builder.toString()");
            return string;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.api.log.LuckyDogDyLogger", "forme", "java/lang/Exception", ProfileManager.VERSION);
            LuckyDogALog.e("LuckyDogDyLogger", "formatMessage error : " + e.getMessage());
            return str;
        }
    }

    public static void LIZJ(String str, String str2, Map map, C1155670g4Q c1155670g4Q) {
        String strLIZIZ = LIZIZ(str2, map, c1155670g4Q);
        LuckyDogALogHelper.LJI.getClass();
        LuckyDogALogHelper.LIZ(4, str, strLIZIZ, null);
    }

    public static void LIZ(String str, String str2, Map map, C1155670g4Q c1155670g4Q, int i) {
        if ((i & 4) != 0) {
            map = null;
        }
        if ((i & 8) != 0) {
            c1155670g4Q = null;
        }
        String strLIZIZ = LIZIZ(str2, map, c1155670g4Q);
        LuckyDogALogHelper.LJI.getClass();
        LuckyDogALogHelper.LIZ(6, str, strLIZIZ, null);
    }
}
