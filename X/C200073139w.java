package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;

/* renamed from: X.139w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C200073139w {
    public static C200074139x LIZ;

    public static void LIZ(String str, String str2, Throwable th) {
        if (LIZ != null) {
            if (th == null) {
                CrashlyticsWrapper.log(str, str2);
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str2);
            sb.append(" erMsg:");
            sb.append(th.getMessage());
            CrashlyticsWrapper.log(str, StringBuilderCache.release(sb));
        }
    }
}
