package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02Zc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C650902Zc {
    public final String LIZ;
    public final long LIZIZ;
    public final long LIZJ;

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.LIZIZ;
        int i = ((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LIZJ;
        return i + ((int) (j2 ^ (j2 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MusicInfo(musicId=");
        sb.append(this.LIZ);
        sb.append(", startTime=");
        sb.append(this.LIZIZ);
        sb.append(", duration=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C650902Zc() {
        this(null, 0L, 0L);
    }

    public final boolean equals(Object obj) {
        String str;
        String str2 = this.LIZ;
        C650902Zc c650902Zc = (C650902Zc) obj;
        if (c650902Zc != null) {
            str = c650902Zc.LIZ;
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual(str2, str) || c650902Zc == null || this.LIZIZ != c650902Zc.LIZIZ || this.LIZJ != c650902Zc.LIZJ) {
            return false;
        }
        return true;
    }

    public C650902Zc(String str, long j, long j2) {
        this.LIZ = str;
        this.LIZIZ = j;
        this.LIZJ = j2;
    }
}
