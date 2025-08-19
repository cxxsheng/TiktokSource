package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0wfI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class C1793570wfI {
    public final String LIZ;
    public int LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public int LJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioElement{path='");
        sb.append(this.LIZ);
        sb.append('\'');
        sb.append(", startTime=");
        sb.append(this.LIZIZ);
        sb.append(", endTime=");
        sb.append(this.LIZJ);
        sb.append(", seqInTime=");
        sb.append(this.LIZLLL);
        sb.append(", seqOutTime=");
        sb.append(this.LJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C1793570wfI(String str, int i, int i2, int i3, int i4) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = i4;
    }
}
