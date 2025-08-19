package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.18pC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21443518pC {
    public boolean LIZ;
    public Integer LIZIZ;
    public int LIZJ;
    public String LIZLLL = "";
    public long LJ;
    public long LJFF;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SpeedResult(isSuccess=");
        sb.append(this.LIZ);
        sb.append(", vidContextType=");
        sb.append(this.LIZIZ);
        sb.append(", speed=");
        sb.append(this.LIZJ);
        sb.append(", info='");
        sb.append(this.LIZLLL);
        sb.append("', probeStartTime=");
        sb.append(this.LJ);
        sb.append(", probeEndTime=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
