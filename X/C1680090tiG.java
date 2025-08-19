package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* renamed from: X.0tiG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1680090tiG {
    public boolean LIZ;
    public Aweme LIZIZ;
    public Throwable LIZJ;

    public final String toString() {
        String aid;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("success=");
        sb.append(this.LIZ);
        sb.append(" data_aid=");
        Aweme aweme = this.LIZIZ;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(" error=");
        sb.append(this.LIZJ);
        return StringBuilderCache.release(sb);
    }
}
