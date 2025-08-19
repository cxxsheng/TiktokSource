package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* renamed from: X.0u9C, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1696790u9C {
    public Aweme LIZ;
    public Throwable LIZIZ;
    public boolean LIZJ;
    public long LIZLLL;

    public C1696790u9C() {
        this(0);
    }

    public final String toString() {
        String aid;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlayletPreloadTaskResult(aid=");
        Aweme aweme = this.LIZ;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(", error=");
        sb.append(this.LIZIZ);
        sb.append(", status=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1696790u9C(int i) {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = false;
        this.LIZLLL = 0L;
    }
}
