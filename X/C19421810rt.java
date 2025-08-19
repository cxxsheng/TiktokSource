package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.RelationLog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10rt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19421810rt {
    public Aweme LIZ;

    public final String LIZ() {
        String aid;
        if (this.LIZ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("aid: ");
            Aweme aweme = this.LIZ;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            sb.append(aid);
            return StringBuilderCache.release(sb);
        }
        return "";
    }

    public final void LIZIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[CheckShow] ");
        sb.append(msg);
        sb.append(' ');
        sb.append(LIZ());
        RelationLog.i("Social_Rec_Video", StringBuilderCache.release(sb));
    }
}
