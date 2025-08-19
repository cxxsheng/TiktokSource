package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Objects;

/* renamed from: X.0UZi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public class C778590UZi {
    public final long LIZ;
    public final int LIZIZ;

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BinaryDiffData{mSize=");
        sb.append(this.LIZ);
        sb.append(", mOffset=");
        sb.append(this.LIZIZ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C778590UZi.class != obj.getClass()) {
            return false;
        }
        C778590UZi c778590UZi = (C778590UZi) obj;
        if (this.LIZ == c778590UZi.LIZ && this.LIZIZ == c778590UZi.LIZIZ) {
            return true;
        }
        return false;
    }

    public C778590UZi(long j, int i) {
        this.LIZ = j;
        this.LIZIZ = i;
    }
}
