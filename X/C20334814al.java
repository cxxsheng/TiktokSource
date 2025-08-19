package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sync.v4.protocal.Bucket;
import com.bytedance.sync.v4.protocal.ConsumeType;

/* renamed from: X.14al, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20334814al {
    public int LIZ;
    public ConsumeType LIZIZ;
    public Bucket LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Business{id=");
        sb.append(this.LIZ);
        sb.append(", consumeType=");
        sb.append(this.LIZIZ);
        sb.append(", bucket=");
        sb.append(this.LIZJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
