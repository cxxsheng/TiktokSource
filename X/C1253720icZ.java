package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;

/* renamed from: X.0icZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1253720icZ {
    public final String LIZ;
    public final String LIZIZ;
    public final List<String> LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{lastCertId=");
        sb.append(this.LIZ);
        sb.append(", nowCertId=");
        sb.append(this.LIZIZ);
        sb.append(", certIdList=");
        sb.append(this.LIZJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C1253720icZ(String str, String str2, List<String> list) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = list;
    }
}
