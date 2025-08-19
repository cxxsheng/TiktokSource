package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0jQ6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1284430jQ6 {
    public boolean LIZ;
    public boolean LIZIZ;
    public long LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public int LJFF;
    public boolean LJI;
    public long LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;
    public long LJIIJJI;
    public long LJIIL;
    public boolean LJIILIIL;
    public boolean LJIILJJIL;
    public boolean LJIILL;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FluencyConfig{enableStackSampling=");
        sb.append(this.LIZ);
        sb.append(", enableTrace=");
        sb.append(this.LIZIZ);
        sb.append(", atraceTag=");
        sb.append(this.LIZJ);
        sb.append(", blockDumpStackEnable=");
        sb.append(this.LIZLLL);
        sb.append(", enableGfxMonitor=");
        sb.append(this.LJ);
        sb.append(", blockMonitorMode=");
        sb.append(this.LJFF);
        sb.append(", seriousBlockEnableUpload=");
        sb.append(this.LJI);
        sb.append(", seriousBlockThreshold=");
        sb.append(this.LJII);
        sb.append(", slowMethodEnableUpload=");
        sb.append(this.LJIIIIZZ);
        sb.append(", dropEnableUpload=");
        sb.append(this.LJIIIZ);
        sb.append(", fpsEnableUpload=");
        sb.append(this.LJIIJ);
        sb.append(", blockThreshold=");
        sb.append(this.LJIIJJI);
        sb.append(", slowMethodDropThreshold=");
        sb.append(this.LJIIL);
        sb.append(", blockEnableUpload=");
        sb.append(this.LJIILIIL);
        sb.append(", dropSlowMethodSwitch=");
        sb.append(this.LJIILJJIL);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
