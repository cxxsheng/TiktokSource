package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* renamed from: X.0tjo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1681050tjo {
    public boolean LIZ;
    public Aweme LIZIZ;
    public boolean LIZJ;
    public Throwable LIZLLL;
    public Boolean LJ = Boolean.FALSE;
    public int LJFF = -1;
    public C1693640u47 LJI;
    public boolean LJII;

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
        sb.append(" fromPay=");
        sb.append(this.LIZJ);
        sb.append(" error=");
        sb.append(this.LIZLLL);
        sb.append(" fromAdPay=");
        sb.append(this.LJ);
        sb.append(" adIndex=");
        sb.append(this.LJFF);
        return StringBuilderCache.release(sb);
    }
}
