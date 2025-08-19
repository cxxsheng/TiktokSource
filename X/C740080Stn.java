package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Stn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C740080Stn {
    public long LIZ;
    public int LIZIZ;
    public String LIZJ;
    public int LIZLLL;
    public int LJ;

    public C740080Stn() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C740080Stn)) {
            return false;
        }
        C740080Stn c740080Stn = (C740080Stn) obj;
        return this.LIZ == c740080Stn.LIZ && this.LIZIZ == c740080Stn.LIZIZ && Intrinsics.areEqual(this.LIZJ, c740080Stn.LIZJ) && this.LIZLLL == c740080Stn.LIZLLL && this.LJ == c740080Stn.LJ;
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((((int) (j ^ (j >>> 32))) * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        return ((((i + (str == null ? 0 : str.hashCode())) * 31) + this.LIZLLL) * 31) + this.LJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreTextData(clickNextTime=");
        sb.append(this.LIZ);
        sb.append(", type=");
        sb.append(this.LIZIZ);
        sb.append(", templateId=");
        sb.append(this.LIZJ);
        sb.append(", degrade=");
        sb.append(this.LIZLLL);
        sb.append(", textNum=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C740080Stn(int i) {
        this.LIZ = 0L;
        this.LIZIZ = 0;
        this.LIZJ = null;
        this.LIZLLL = 0;
        this.LJ = 0;
    }
}
