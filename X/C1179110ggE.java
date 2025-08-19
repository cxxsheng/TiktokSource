package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.utils.StackTraceUtils;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ggE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1179110ggE {
    @JvmStatic
    public static final void LIZIZ(String desc) {
        Intrinsics.checkNotNullParameter(desc, "desc");
        LIZJ(4, "ECSearchLog", desc);
    }

    @JvmStatic
    public static final void LIZ(String tag, Throwable th) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        String str = "";
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append("\n");
        sb.append(StackTraceUtils.getStackTraceString(th));
        String strRelease = StringBuilderCache.release(sb);
        if (strRelease != null) {
            str = strRelease;
        }
        LIZJ(6, tag, str);
    }

    @JvmStatic
    public static final void LIZJ(int i, String str, String str2) {
        if (i < 4) {
            if (i != 2) {
                if (i != 3) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("该ALog线上不输出: ");
                    sb.append(str2);
                    StringBuilderCache.release(sb);
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("该ALog线上不输出: ");
                sb2.append(str2);
                StringBuilderCache.release(sb2);
                return;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("该ALog线上不输出: ");
            sb3.append(str2);
            StringBuilderCache.release(sb3);
            return;
        }
        CrashlyticsWrapper.log(i, str, str2);
    }
}
