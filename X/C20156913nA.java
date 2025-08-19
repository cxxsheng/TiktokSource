package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13nA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20156913nA {
    public int LIZ;
    public int LIZIZ;
    public float LIZJ;
    public float LIZLLL;
    public float LJ;
    public float LJFF;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PowerModeDetailStatInfo{cnt=");
        sb.append(this.LIZ);
        sb.append(", currentValidCnt=");
        sb.append(this.LIZIZ);
        sb.append(", current=");
        sb.append(this.LIZJ);
        sb.append(", batteryTemperature=");
        sb.append(this.LIZLLL);
        sb.append(", cpuUsage=");
        sb.append(this.LJ);
        sb.append(", cpuSpeed=");
        sb.append(this.LJFF);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final void LIZ(C20156813n9 info) {
        Intrinsics.checkNotNullParameter(info, "info");
        this.LIZ++;
        if (info.LIZJ > 0.0f) {
            float f = this.LIZJ;
            this.LIZJ = f + f;
            this.LIZIZ++;
        }
        this.LIZLLL += info.LJFF;
        float f2 = info.LJI;
        if (f2 > 0.0f) {
            this.LJ += f2;
        }
        float f3 = info.LJII;
        if (f3 > 0.0f) {
            this.LJFF += f3;
        }
    }
}
