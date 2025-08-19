package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0eVE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1095410eVE {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UploadLimitConfig{crashLimitIssue=");
        sb.append(this.LIZ);
        sb.append(", crashLimitAll=");
        sb.append(this.LIZIZ);
        sb.append(", exceptionAllLimit=");
        sb.append(this.LIZJ);
        sb.append(", exceptionMsgLimit=");
        sb.append(this.LIZLLL);
        sb.append(", exceptionStackLimit=");
        sb.append(this.LJ);
        sb.append(", isNoLimit=");
        sb.append(false);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C1095410eVE(int i, int i2, int i3, int i4, int i5) {
        this.LIZ = 50;
        this.LIZIZ = 100;
        this.LIZJ = 100;
        this.LIZLLL = 5;
        this.LJ = 2;
        if (i > 0) {
            this.LIZ = i;
        }
        if (i2 > 0) {
            this.LIZIZ = i2;
        }
        if (i3 > 0) {
            this.LIZJ = i3;
        }
        if (i4 > 0) {
            this.LIZLLL = i4;
        }
        if (i5 > 0) {
            this.LJ = i5;
        }
    }
}
