package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.jvm.JvmStatic;

/* renamed from: X.14AC, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14AC {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Digg Failed, aid is ");
        sb.append(str);
        CrashlyticsWrapper.log(4, "FeedWidgetLogger", StringBuilderCache.release(sb));
    }

    @JvmStatic
    public static final void LIZIZ(Integer num, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Digg success, aid is ");
        sb.append(str);
        sb.append(", type is ");
        sb.append(num);
        String strRelease = StringBuilderCache.release(sb);
        if (C701902hq.LIZ >= 2) {
            CrashlyticsWrapper.log(3, "FeedWidgetLogger", strRelease);
        }
    }
}
