package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0flP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1143880flP {
    public long LIZ;
    public boolean LIZIZ;
    public int LIZJ;
    public long LIZLLL;
    public long LJ;
    public String LJFF;
    public int LJI;
    public C1143920flT LJII;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UserSignState{nextTreasureTime=");
        sb.append(this.LIZ);
        sb.append(", hasSigned=");
        sb.append(this.LIZIZ);
        sb.append(", signCount=");
        sb.append(this.LIZJ);
        sb.append(", responseTime=");
        sb.append(this.LIZLLL);
        sb.append(", responseTimeStamp=");
        sb.append(this.LJ);
        sb.append(", signToastText='");
        sb.append(this.LJFF);
        sb.append('\'');
        sb.append(", signToastMaxShowTime=");
        sb.append(this.LJI);
        sb.append(", entranceTaskInfo=");
        sb.append(this.LJII);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
