package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.watson.assist.utils.DebugLog;

/* renamed from: X.0jM8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1281970jM8 {
    public static final C1281970jM8 LJIILIIL = new C1281970jM8();
    public int LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public double LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public boolean LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public final int LJIIJ = 37;
    public final int LJIIJJI = 30;
    public C1282290jMe LJIIL = new C1282290jMe();

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AssistConfig{enableProcessCpuSpeedStat=");
        sb.append(this.LIZIZ);
        sb.append(", enableProcessCpuUsageStat=");
        sb.append(this.LIZJ);
        sb.append(", threadCpuUsageStatProcessThreshold=");
        sb.append(this.LIZLLL);
        sb.append(", threadCpuSpeedStatProcessThreshold=");
        sb.append(0.0d);
        sb.append(", enableThreadCpuSpeedStat=");
        sb.append(this.LJ);
        sb.append(", enableThreadCpuUsageStat=");
        sb.append(this.LJFF);
        sb.append(", enableCareThreadStat=");
        sb.append(this.LJI);
        sb.append(", enableSystemCpuUsageStat=");
        sb.append(this.LJII);
        sb.append(", enableProcessTimeFreqPercent=");
        sb.append(this.LJIIIIZZ);
        sb.append(", enableSystemCpuTimeFreqPercent=");
        sb.append(false);
        sb.append(", cpuSampleBatteryTemp=");
        sb.append(this.LJIIJ);
        sb.append(", cpuSampleBatteryLevel=");
        sb.append(this.LJIIJJI);
        sb.append(", cpuAbnormalConfig=");
        sb.append(this.LJIIL);
        sb.append(", enableProcExtraInfo=");
        sb.append(false);
        sb.append(", enableNormalizedCpuUsage=");
        sb.append(this.LJIIIZ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final void LIZ(int i) {
        this.LIZ |= i;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addOptFlag for config:");
        sb.append(i);
        sb.append(",now:");
        sb.append(this.LIZ);
        DebugLog.LIZJ(StringBuilderCache.release(sb));
    }
}
