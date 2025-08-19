package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0wiC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class C1795370wiC {
    public String LIZ;
    public boolean LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public boolean LJ;
    public int LJFF;
    public boolean LJI;
    public boolean LJII;
    public float LJIIIIZZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioState{src='");
        sb.append(this.LIZ);
        sb.append('\'');
        sb.append(", startTime=");
        sb.append(0L);
        sb.append(", paused=");
        sb.append(this.LIZIZ);
        sb.append(", currentTime=");
        sb.append(this.LIZJ);
        sb.append(", duration=");
        sb.append(this.LIZLLL);
        sb.append(", obeyMuteSwitch=");
        sb.append(this.LJ);
        sb.append(", buffered=");
        sb.append(this.LJFF);
        sb.append(", autoplay=");
        sb.append(this.LJI);
        sb.append(", loop=");
        sb.append(this.LJII);
        sb.append(", volume=");
        sb.append(this.LJIIIIZZ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
