package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14uF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20455614uF {
    public final long LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        String str = this.LIZIZ;
        return ((((i + (str == null ? 0 : str.hashCode())) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMItemLiveModel(uid=");
        sb.append(this.LIZ);
        sb.append(", visibleGroupId=");
        sb.append(this.LIZIZ);
        sb.append(", certificate=");
        sb.append(this.LIZJ);
        sb.append(", type=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof C20455614uF)) {
            return false;
        }
        C20455614uF c20455614uF = (C20455614uF) obj;
        if (this.LIZ != c20455614uF.LIZ || !Intrinsics.areEqual(this.LIZIZ, c20455614uF.LIZIZ) || !Intrinsics.areEqual(this.LIZJ, c20455614uF.LIZJ) || this.LIZLLL != c20455614uF.LIZLLL) {
            return false;
        }
        return true;
    }

    public C20455614uF(long j, String str, String certificate, int i) {
        Intrinsics.checkNotNullParameter(certificate, "certificate");
        this.LIZ = j;
        this.LIZIZ = str;
        this.LIZJ = certificate;
        this.LIZLLL = i;
    }
}
