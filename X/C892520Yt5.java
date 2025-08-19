package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Yt5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C892520Yt5 {
    public final int LIZ;
    public final int LIZIZ;
    public final String LIZJ;

    /* JADX WARN: Illegal instructions before constructor call */
    public C892520Yt5() {
        int i = 0;
        this(i, i, 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C892520Yt5)) {
            return false;
        }
        C892520Yt5 c892520Yt5 = (C892520Yt5) obj;
        return this.LIZ == c892520Yt5.LIZ && this.LIZIZ == c892520Yt5.LIZIZ && Intrinsics.areEqual(this.LIZJ, c892520Yt5.LIZJ);
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LynxDataCenter(position=");
        sb.append(this.LIZ);
        sb.append(", sessionId=");
        sb.append(this.LIZIZ);
        sb.append(", scene=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C892520Yt5(int i, int i2, int i3) {
        this((i3 & 1) != 0 ? -1 : i, (i3 & 2) != 0 ? -1 : i2, (String) null);
    }

    public C892520Yt5(int i, int i2, String str) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = str;
    }
}
