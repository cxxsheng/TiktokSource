package X;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import java.util.regex.PatternSyntaxException;

/* renamed from: X.02Go, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C602702Go {
    public static String LIZ(String str, Map<String, String> map) {
        if (map == null) {
            return str;
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            try {
                str = str.replaceAll(entry.getKey(), entry.getValue());
            } catch (PatternSyntaxException e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.per.PermissionUtil", "replaceStringWithRegex", "java/util/regex/PatternSyntaxException", ProfileManager.VERSION);
                BdpLogger.e("PermissionUtil", "replace with illegal pattern: ", e.toString());
            }
        }
        return str;
    }
}
