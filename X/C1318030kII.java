package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.logger.WarmBootLogger;

/* renamed from: X.0kII, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1318030kII {
    public static boolean LIZ() {
        int i = WarmBootLogger.LJ;
        if (i != 1 && i != 2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isHotBoot >>> 冷启动避让判断，launchType=");
            sb.append(i);
            C1316930kGW.LJ(StringBuilderCache.release(sb));
            return false;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("isHotBoot >>> 热启动避让判断，launchType=");
        sb2.append(i);
        C1316930kGW.LJ(StringBuilderCache.release(sb2));
        return true;
    }
}
