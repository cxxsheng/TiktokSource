package X;

import com.bytedance.apm.ApmContext;
import com.bytedance.apm.logging.Logger;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0HRQ, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HRQ {
    public static void LIZ(int i, String str, String str2, Map map) {
        HashMap map2;
        if (ApmContext.isDebugMode()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("report: commandId=");
            sb.append(str);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(", message=");
            sb2.append(str2);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(", code=");
            sb3.append(i);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(", specificParams=");
            sb4.append(map);
            Logger.d("cloudmessage", StringBuilderCache.release(sb), StringBuilderCache.release(sb2), StringBuilderCache.release(sb3), StringBuilderCache.release(sb4));
        }
        if (map != null) {
            map2 = new HashMap(map);
        } else {
            map2 = null;
        }
        C0HRN c0hrn = new C0HRN(str, map2);
        c0hrn.LIZLLL = i;
        c0hrn.LJ = str2;
        C0HRM.LIZJ(c0hrn);
    }

    public static boolean LIZIZ(File file, String str, String str2, String str3) {
        if (ApmContext.isDebugMode()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("postFile: commandId=");
            sb.append(str);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("postFile=");
            sb2.append(file.getAbsolutePath());
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(", uploadMessage=");
            sb3.append(str3);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(", fileType=");
            sb4.append(str2);
            Logger.d("cloudmessage", StringBuilderCache.release(sb), StringBuilderCache.release(sb2), StringBuilderCache.release(sb3), StringBuilderCache.release(sb4));
        }
        return C0HRK.LIZ(C0HRK.LIZ, file, 1, str2, str, str3, System.currentTimeMillis(), null);
    }
}
