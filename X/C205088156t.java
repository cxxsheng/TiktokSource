package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.notice.api.bean.NoticeCount;
import java.util.List;

/* renamed from: X.156t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C205088156t {
    public final int LIZ;
    public final int LIZIZ;
    public final boolean LIZJ;
    public final List<NoticeCount> LIZLLL;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AggregatedEvent{mGroup=");
        sb.append(this.LIZ);
        sb.append(", mNoticeCountList=");
        sb.append(this.LIZLLL);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C205088156t(int i) {
        this.LIZ = i;
        this.LIZJ = true;
    }

    public C205088156t(List<NoticeCount> list, int i) {
        this.LIZLLL = list;
        this.LIZIZ = i;
    }
}
