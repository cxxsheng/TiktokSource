package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* renamed from: X.13n3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public class C20156213n3 {
    public final List<String> LIZ = C5737025k.LIZ();
    public int LIZIZ = 0;
    public int LIZJ = 0;
    public float LIZLLL = 0.0f;
    public float LJ = 0.0f;
    public float LJFF = 0.0f;
    public float LJI = 0.0f;
    public final HashMap<String, Float> LJII = new HashMap<>();
    public final HashMap<String, Integer> LJIIIIZZ = new HashMap<>();

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PowerModeDetailStatInfo{careScene=");
        sb.append(this.LIZ);
        sb.append(", cnt=");
        sb.append(this.LIZIZ);
        sb.append(", currentValidCnt=");
        sb.append(this.LIZJ);
        sb.append(", current=");
        sb.append(this.LIZLLL);
        sb.append(", batteryTemperature=");
        sb.append(this.LJ);
        sb.append(", cpuUsage=");
        sb.append(this.LJFF);
        sb.append(", cpuSpeed=");
        sb.append(this.LJI);
        sb.append(", cpuByScene=");
        sb.append(this.LJII);
        sb.append(", cpuBySceneCnt=");
        sb.append(this.LJIIIIZZ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final void LIZ(String str, float f, float f2, float f3, float f4) {
        int iValueOf;
        Float fValueOf;
        this.LIZIZ++;
        if (f > 0.0f) {
            this.LIZLLL += f;
            this.LIZJ++;
        }
        this.LJ += f2;
        if (f3 > 0.0f) {
            this.LJFF += f3;
            List<String> list = this.LIZ;
            if (list != null && !((ArrayList) list).isEmpty() && ((ArrayList) this.LIZ).contains(str)) {
                Float f5 = this.LJII.get(str);
                Integer num = this.LJIIIIZZ.get(str);
                if (num == null) {
                    iValueOf = 1;
                } else {
                    iValueOf = Integer.valueOf(num.intValue() + 1);
                }
                this.LJIIIIZZ.put(str, iValueOf);
                if (f5 != null) {
                    fValueOf = Float.valueOf(f5.floatValue() + f3);
                } else {
                    fValueOf = Float.valueOf(f3);
                }
                this.LJII.put(str, fValueOf);
            }
        }
        if (f4 > 0.0f) {
            this.LJI += f4;
        }
    }
}
