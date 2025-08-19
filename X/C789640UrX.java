package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UrX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C789640UrX {
    public int LIZ;
    public long LIZIZ;
    public Integer LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C789640UrX)) {
            return false;
        }
        C789640UrX c789640UrX = (C789640UrX) obj;
        return this.LIZ == c789640UrX.LIZ && this.LIZIZ == c789640UrX.LIZIZ && Intrinsics.areEqual(this.LIZJ, c789640UrX.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c789640UrX.LIZLLL);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        long j = this.LIZIZ;
        int i2 = (i + ((int) (j ^ (j >>> 32)))) * 31;
        Integer num = this.LIZJ;
        return ((i2 + (num == null ? 0 : num.hashCode())) * 31) + this.LIZLLL.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CacheRecord(count=");
        sb.append(this.LIZ);
        sb.append(", lastTimestamp=");
        sb.append(this.LIZIZ);
        sb.append(", templateSize=");
        sb.append(this.LIZJ);
        sb.append(", url=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C789640UrX(String url, long j, Integer num) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.LIZ = 1;
        this.LIZIZ = j;
        this.LIZJ = num;
        this.LIZLLL = url;
    }
}
