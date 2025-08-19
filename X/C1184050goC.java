package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.utils.StackTraceUtils;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.search.vision.settings.PhotoSearchALogSettings;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0goC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1184050goC {
    public static void LIZIZ(String desc) {
        Intrinsics.checkNotNullParameter(desc, "desc");
        if (((Number) PhotoSearchALogSettings.LIZ.getValue()).intValue() == 1) {
            CrashlyticsWrapper.log(4, "PhotoSearchLog", desc);
        }
    }

    public static void LIZ(String desc, Throwable th) {
        Intrinsics.checkNotNullParameter(desc, "desc");
        if (th != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(desc);
            sb.append("\n");
            sb.append(StackTraceUtils.getStackTraceString(th));
            String strRelease = StringBuilderCache.release(sb);
            if (strRelease != null) {
                desc = strRelease;
            }
        }
        if (((Number) PhotoSearchALogSettings.LIZ.getValue()).intValue() == 1) {
            CrashlyticsWrapper.log(6, "PhotoSearchLog", desc);
        }
    }
}
