package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0jMe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1282290jMe {
    public String LIZ = "unknown";
    public String LIZIZ = "default";
    public float LIZJ;
    public float LIZLLL;
    public float LJ;
    public float LJFF;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CpuAbnormalConfig{cpuHardWare='");
        sb.append(this.LIZ);
        sb.append('\'');
        sb.append(", scene='");
        sb.append(this.LIZIZ);
        sb.append('\'');
        sb.append(", cpuSpeed=");
        sb.append(this.LIZJ);
        sb.append(", smallCpuCoreTimePercent=");
        sb.append(this.LIZLLL);
        sb.append(", middleCpuCoreTimePercent=");
        sb.append(this.LJ);
        sb.append(", BigCpuCoreTimePercent=");
        sb.append(this.LJFF);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
