package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.175y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C210163175y {
    public final int LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C210163175y)) {
            return false;
        }
        C210163175y c210163175y = (C210163175y) obj;
        return this.LIZ == c210163175y.LIZ && this.LIZIZ == c210163175y.LIZIZ && Intrinsics.areEqual(this.LIZJ, c210163175y.LIZJ) && this.LIZLLL == c210163175y.LIZLLL;
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        return ((i + (str == null ? 0 : str.hashCode())) * 31) + (this.LIZLLL ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ListExtraInfo(followSize=");
        sb.append(this.LIZ);
        sb.append(", originFollowSize=");
        sb.append(this.LIZIZ);
        sb.append(", requestID=");
        sb.append(this.LIZJ);
        sb.append(", isFromRefresh=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C210163175y(int i, int i2, String str, boolean z) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = str;
        this.LIZLLL = z;
    }
}
