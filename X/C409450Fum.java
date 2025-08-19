package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fum, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C409450Fum {
    public final String LIZ;
    public final boolean LIZIZ;
    public final String LIZJ;
    public final Long LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C409450Fum)) {
            return false;
        }
        C409450Fum c409450Fum = (C409450Fum) obj;
        return Intrinsics.areEqual(this.LIZ, c409450Fum.LIZ) && this.LIZIZ == c409450Fum.LIZIZ && Intrinsics.areEqual(this.LIZJ, c409450Fum.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c409450Fum.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Long l = this.LIZLLL;
        return iHashCode2 + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DanmakuCloseVideoInfo(aid=");
        sb.append(this.LIZ);
        sb.append(", switch=");
        sb.append(this.LIZIZ);
        sb.append(", eventType=");
        sb.append(this.LIZJ);
        sb.append(", time=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C409450Fum(Long l, boolean z, String aid, String str) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        this.LIZ = aid;
        this.LIZIZ = z;
        this.LIZJ = str;
        this.LIZLLL = l;
    }
}
