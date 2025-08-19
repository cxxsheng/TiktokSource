package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;

/* renamed from: X.0jMi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1282330jMi {
    public boolean LIZ;
    public boolean LIZIZ;
    public double LIZJ = 3.0d;
    public double LIZLLL = 6.0d;
    public double LJ = 0.05d;
    public boolean LJFF;
    public Map<String, Double> LJI;
    public Map<String, Double> LJII;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CpuExceptionConfig{isOpen=");
        sb.append(this.LIZ);
        sb.append(", isCollectMainThread=");
        sb.append(this.LIZIZ);
        sb.append(", maxProcessBackCpuSpeed=");
        sb.append(this.LIZJ);
        sb.append(", maxProcessForeCpuSpeed=");
        sb.append(this.LIZLLL);
        sb.append(", maxThreadCpuRate=");
        sb.append(this.LJ);
        sb.append(", isCollectAllProcess=");
        sb.append(this.LJFF);
        sb.append(", backSceneMaxSpeedMap=");
        sb.append(this.LJI);
        sb.append(", foreSceneMaxSpeedMap=");
        sb.append(this.LJII);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
