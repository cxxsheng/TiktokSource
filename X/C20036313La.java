package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.13La, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public class C20036313La {
    public Integer LIZ;
    public Object LIZIZ;
    public Integer LIZJ;
    public Integer LIZLLL;
    public Integer LJ;
    public Integer LJFF;
    public Integer LJI;
    public Integer LJII;
    public Integer LJIIIIZZ;
    public Integer LJIIIZ;
    public Float LJIIJ;
    public String LJIIJJI;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Condition");
        sb.append(this.LIZ);
        sb.append("{value=");
        sb.append(this.LIZIZ);
        sb.append(", flag=");
        sb.append(this.LIZJ);
        sb.append(", batteryMin=");
        sb.append(this.LIZLLL);
        sb.append(", batteryMax=");
        sb.append(this.LJ);
        sb.append(", temperatureMin=");
        sb.append(this.LJFF);
        sb.append(", temperatureMax=");
        sb.append(this.LJI);
        sb.append(", charging=");
        sb.append(this.LJII);
        sb.append(", oemPowerSave=");
        sb.append(this.LJIIIIZZ);
        sb.append(", pythiaPowerSave=");
        sb.append(this.LJIIIZ);
        sb.append(", interest=");
        sb.append(this.LJIIJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
