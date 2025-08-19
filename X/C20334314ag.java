package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sync.v4.protocal.Bucket;
import com.bytedance.sync.v4.protocal.TopicType;

/* renamed from: X.14ag, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20334314ag {
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public TopicType LIZLLL;
    public Bucket LJ;
    public long LJFF;
    public long LJI;

    public C20334314ag() {
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SyncCursor{did='");
        sb.append(this.LIZIZ);
        sb.append('\'');
        sb.append(", uid='");
        sb.append(this.LIZJ);
        sb.append('\'');
        sb.append(", syncId='");
        sb.append(this.LIZ);
        sb.append('\'');
        sb.append(", topicType=");
        sb.append(this.LIZLLL);
        sb.append(", bucket=");
        sb.append(this.LJ);
        sb.append(", receiveCursor=");
        sb.append(this.LJFF);
        sb.append(", reportCursor=");
        sb.append(this.LJI);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C20334314ag(C20334314ag c20334314ag) {
        this.LIZIZ = c20334314ag.LIZIZ;
        this.LIZJ = c20334314ag.LIZJ;
        this.LIZ = c20334314ag.LIZ;
        this.LIZLLL = c20334314ag.LIZLLL;
        this.LJ = c20334314ag.LJ;
        this.LJFF = c20334314ag.LJFF;
        this.LJI = c20334314ag.LJI;
    }
}
