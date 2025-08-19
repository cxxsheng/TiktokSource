package X;

import com.bytedance.android.live.initialize.WTOExecutePeriod;
import com.bytedance.android.live.initialize.api.IWTOLogger;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14Xx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20324614Xx {
    public static IWTOLogger LIZ;

    public static void LIZJ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        IWTOLogger iWTOLogger = LIZ;
        if (iWTOLogger != null) {
            iWTOLogger.i("wto_async_optimizer", msg);
        }
    }

    public static void LIZ(String sceneInfo, String msg) {
        Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
        Intrinsics.checkNotNullParameter(msg, "msg");
        IWTOLogger iWTOLogger = LIZ;
        if (iWTOLogger != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(sceneInfo);
            sb.append(",\n\t");
            sb.append(msg);
            iWTOLogger.i("WTO_", StringBuilderCache.release(sb));
        }
    }

    public static void LIZIZ(String msg, Throwable th) {
        String message;
        Intrinsics.checkNotNullParameter(msg, "msg");
        IWTOLogger iWTOLogger = LIZ;
        if (iWTOLogger != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(msg);
            StackTraceElement[] stackTrace = null;
            if (th != null) {
                message = th.getMessage();
            } else {
                message = null;
            }
            sb.append(message);
            if (th != null) {
                stackTrace = th.getStackTrace();
            }
            sb.append(stackTrace);
            iWTOLogger.e("WTO_SCHDULE_ERROR", StringBuilderCache.release(sb), th);
        }
    }

    public static void LIZLLL(WTOExecutePeriod executePeriod, String msg, Map info) {
        Intrinsics.checkNotNullParameter(executePeriod, "executePeriod");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(info, "info");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{\n\t\"msg\":");
        sb.append(msg);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(",\n\t\"period\":");
        sb2.append(executePeriod.LIZ);
        String strRelease2 = StringBuilderCache.release(sb2);
        for (Map.Entry entry : ((LinkedHashMap) info).entrySet()) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(strRelease2);
            sb3.append(",\n\t\"");
            sb3.append((String) entry.getKey());
            sb3.append("\":");
            sb3.append(entry.getValue());
            strRelease2 = StringBuilderCache.release(sb3);
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(strRelease2);
        sb4.append("\n}");
        String strRelease3 = StringBuilderCache.release(sb4);
        IWTOLogger iWTOLogger = LIZ;
        if (iWTOLogger != null) {
            iWTOLogger.i("WTO_SCHDULE", strRelease3);
        }
    }
}
