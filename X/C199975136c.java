package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Objects;

/* renamed from: X.136c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C199975136c {
    public final int LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final boolean LJI;
    public final boolean LJII;

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Boolean.valueOf(this.LJFF), Boolean.valueOf(this.LJI), Boolean.valueOf(this.LJII));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StatConfig{period=");
        sb.append(this.LIZ);
        sb.append(", enableListen=");
        sb.append(this.LIZIZ);
        sb.append(", enableProCpuUsage=");
        sb.append(this.LIZJ);
        sb.append(", enableProcCpuSpeed=");
        sb.append(this.LIZLLL);
        sb.append(", enableBatteryLevel=");
        sb.append(this.LJ);
        sb.append(", enableBatteryTemp=");
        sb.append(this.LJFF);
        sb.append(", enablePowerSaveMode=");
        sb.append(this.LJI);
        sb.append(", enableThermalStatus=");
        sb.append(this.LJII);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C199975136c(C136X c136x) {
        this.LIZ = c136x.LIZ;
        this.LIZIZ = c136x.LIZIZ;
        this.LIZJ = c136x.LIZJ;
        this.LIZLLL = c136x.LIZLLL;
        this.LJ = c136x.LJ;
        this.LJFF = c136x.LJFF;
        this.LJI = c136x.LJI;
        this.LJII = c136x.LJII;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C199975136c.class != obj.getClass()) {
            return false;
        }
        C199975136c c199975136c = (C199975136c) obj;
        if (this.LIZ == c199975136c.LIZ && this.LIZIZ == c199975136c.LIZIZ && this.LIZJ == c199975136c.LIZJ && this.LIZLLL == c199975136c.LIZLLL && this.LJ == c199975136c.LJ && this.LJFF == c199975136c.LJFF && this.LJI == c199975136c.LJI && this.LJII == c199975136c.LJII) {
            return true;
        }
        return false;
    }
}
