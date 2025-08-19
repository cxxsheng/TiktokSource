package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* renamed from: X.0FoG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C405410FoG {
    public static boolean LIZ(Aweme aweme) {
        boolean z;
        if (aweme != null && aweme.novelCommentBarInfo != null) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aLog, shouldShow= ");
        sb.append(z);
        ALog.i("NovelBookCommentHeaderView", StringBuilderCache.release(sb));
        return z;
    }
}
