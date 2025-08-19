package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07hD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C1972007hD {
    public final int LIZ;
    public final String LIZIZ;
    public final boolean LIZJ = false;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1972007hD)) {
            return false;
        }
        C1972007hD c1972007hD = (C1972007hD) obj;
        return this.LIZ == c1972007hD.LIZ && Intrinsics.areEqual(this.LIZIZ, c1972007hD.LIZIZ) && this.LIZJ == c1972007hD.LIZJ;
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        return ((i + (str == null ? 0 : str.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioCommentControlVideoParam(type=");
        sb.append(this.LIZ);
        sb.append(", eventType=");
        sb.append(this.LIZIZ);
        sb.append(", isPlayingForEvent=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1972007hD(int i, String str) {
        this.LIZ = i;
        this.LIZIZ = str;
    }
}
