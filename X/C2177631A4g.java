package X;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ttnet.TTNetInit;
import java.util.LinkedHashMap;

/* renamed from: X.1A4g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C2177631A4g {
    public static String LIZ(int i, Context context) {
        String providerString;
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ttn.ut.MultiProcessFileUtils", "gd", "java/lang/Exception", ProfileManager.VERSION);
        }
        switch (i) {
            case 1:
                providerString = TTNetInit.getTTNetDepend().getProviderString(context, "ssids", "");
                break;
            case 2:
                providerString = TTNetInit.getTTNetDepend().getProviderString(context, "dns", "");
                break;
            case 3:
                providerString = TTNetInit.getTTNetDepend().getProviderString(context, "https_dns", "");
                break;
            case 4:
                providerString = TTNetInit.getTTNetDepend().getProviderString(context, "tnc_config", "");
                break;
            case 5:
                providerString = TTNetInit.getTTNetDepend().getProviderString(context, "tnc_etag", "");
                break;
            case 6:
                providerString = TTNetInit.getTTNetDepend().getProviderString(context, "tnc_abtest", "");
                break;
            case 7:
                providerString = TTNetInit.getTTNetDepend().getProviderString(context, "is_full_config", "");
                break;
            default:
                providerString = "";
                break;
        }
        if (!(providerString instanceof String)) {
            return "";
        }
        return String.valueOf(providerString);
    }

    public static void LIZIZ(int i, Context context, String str) {
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            switch (i) {
                case 1:
                    linkedHashMap.put("ssids", str);
                    break;
                case 2:
                    linkedHashMap.put("dns", str);
                    break;
                case 3:
                    linkedHashMap.put("https_dns", str);
                    break;
                case 4:
                    linkedHashMap.put("tnc_config", str);
                    break;
                case 5:
                    linkedHashMap.put("tnc_etag", str);
                    break;
                case 6:
                    linkedHashMap.put("tnc_abtest", str);
                    break;
                case 7:
                    linkedHashMap.put("is_full_config", str);
                    break;
            }
            Logger.debug();
            TTNetInit.getTTNetDepend().saveMapToProvider(context, linkedHashMap);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ttn.ut.MultiProcessFileUtils", "sad", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
