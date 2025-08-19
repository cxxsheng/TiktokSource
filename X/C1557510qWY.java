package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.geckox.GeckoGlobalManager;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qWY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1557510qWY {
    public static final Map<String, List<String>> LIZ = new ConcurrentHashMap();

    public static boolean LIZ(String str, String str2) {
        List list;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) LIZ;
        if (concurrentHashMap.isEmpty() || (list = (List) concurrentHashMap.get(str)) == null || list.isEmpty()) {
            return false;
        }
        return list.contains(str2);
    }

    public static boolean LIZIZ(String str, String str2) {
        if (LIZ(str, str2)) {
            return true;
        }
        GeckoGlobalManager geckoGlobalManagerInst = GeckoGlobalManager.inst();
        Intrinsics.checkExpressionValueIsNotNull(geckoGlobalManagerInst, "GeckoGlobalManager.inst()");
        String str3 = geckoGlobalManagerInst.getAccessKeyDirs().get(str);
        if (str3 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            String str4 = File.separator;
            sb.append(str4);
            sb.append(str2);
            sb.append(str4);
            sb.append(".consumed");
            return new File(str3, StringBuilderCache.release(sb)).exists();
        }
        return false;
    }

    public static void LIZJ(String str, String str2) throws IOException {
        GeckoGlobalManager geckoGlobalManagerInst = GeckoGlobalManager.inst();
        Intrinsics.checkExpressionValueIsNotNull(geckoGlobalManagerInst, "GeckoGlobalManager.inst()");
        String str3 = geckoGlobalManagerInst.getAccessKeyDirs().get(str);
        if (str3 != null && str3.length() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            String str4 = File.separator;
            sb.append(str4);
            sb.append(str2);
            sb.append(str4);
            sb.append(".consumed");
            File file = new File(str3, StringBuilderCache.release(sb));
            if (file.exists()) {
                return;
            }
            try {
                file.createNewFile();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.gec5.ut.ChannelState", "setChannelConsumed", "java/lang/Exception", ProfileManager.VERSION);
                GeckoLogger.LJII("set channel consumed failed", e);
            }
        }
    }
}
