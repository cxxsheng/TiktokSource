package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.12Gj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19769412Gj {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ(String str, Map map) {
        C08HO logger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OuterTestSDK event : ");
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        InterfaceC19768712Gc interfaceC19768712GcLIZ = C19769512Gk.LIZ();
        if (interfaceC19768712GcLIZ != null && (logger = interfaceC19768712GcLIZ.getLogger()) != null) {
            logger.LIZIZ(strRelease, map);
        }
    }

    public static void LIZ(String str, HashMap map) {
        C08HO logger;
        C08HO logger2;
        map.put("params_for_special", "outertest_sdk");
        InterfaceC19768712Gc interfaceC19768712GcLIZ = C19769512Gk.LIZ();
        if (interfaceC19768712GcLIZ != null && (logger2 = interfaceC19768712GcLIZ.getLogger()) != null) {
            logger2.LIZ(str, map);
        }
        InterfaceC19768712Gc interfaceC19768712GcLIZ2 = C19769512Gk.LIZ();
        if (interfaceC19768712GcLIZ2 != null && (logger = interfaceC19768712GcLIZ2.getLogger()) != null) {
            logger.LIZIZ(str, map);
        }
    }

    public static void LIZIZ(String str, String str2, String str3, String str4, String str5, int i) {
        if ((i & 2) != 0) {
            str2 = "";
        }
        if ((i & 4) != 0) {
            str3 = "";
        }
        if ((i & 8) != 0) {
            str4 = "";
        }
        if ((i & 16) != 0) {
            str5 = "";
        }
        HashMap map = new HashMap();
        if (str2.length() > 0) {
            map.put("event_type", str2);
        }
        if (str3.length() > 0) {
            map.put("action_type", str3);
        }
        if (str4 != null && str4.length() != 0) {
            map.put("target_version", str4);
        }
        if (str5.length() > 0) {
            map.put(MiPushMessage.KEY_DESC, str5);
        }
        LIZ(str, map);
    }
}
