package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0ZuW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C918890ZuW {
    public final long LIZ;
    public final long LIZIZ;
    public final long LIZJ;
    public final byte[] LIZLLL;
    public final Map<String, String> LJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecognizeRequest{id=");
        sb.append(this.LIZ);
        sb.append(", startTime=");
        sb.append(this.LIZIZ);
        sb.append(", endTime=");
        sb.append(this.LIZJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C918890ZuW(long j, long j2, long j3, byte[] bArr, Map<String, String> map) {
        this.LIZ = -1L;
        HashMap map2 = new HashMap();
        this.LJ = map2;
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = j3;
        this.LIZLLL = bArr;
        map2.putAll(map);
    }
}
