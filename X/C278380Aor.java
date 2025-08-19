package X;

import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.performance.scrollstall.ScrollState;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Aor, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C278380Aor {
    public String LIZ = ScrollState.IDEL.getValue();
    public long LIZIZ = -1;
    public float LIZJ = -1.0f;
    public final List<Float> LIZLLL = new ArrayList();
    public double LJ = -1.0d;
    public long LJFF = -1;
    public float LJI = -1.0f;
    public float LJII = -1.0f;
    public long LJIIIIZZ = -1;
    public float LJIIIZ = -1.0f;
    public float LJIIJ = -1.0f;
    public long LJIIJJI = -1;
    public float LJIIL = -1.0f;
    public float LJIILIIL = -1.0f;
    public long LJIILJJIL = -1;
    public float LJIILL = -1.0f;
    public double LJIILLIIL = -1.0d;
    public double LJIIZILJ = -1.0d;
    public String LJIJ = "";

    public final void LIZIZ(long j) {
        this.LIZIZ = j;
        this.LJ = this.LJI / j;
        float f = j;
        this.LJII = this.LJIIIZ / f;
        this.LJIIJ = this.LJIIL / f;
        this.LJIILIIL = this.LJIILL / f;
    }

    public final void LIZ(Map<String, Double> map) {
        double dDoubleValue;
        Double d;
        Double d2;
        if (map != null && (d2 = map.get("cpu_rate")) != null) {
            dDoubleValue = d2.doubleValue();
        } else {
            dDoubleValue = -1.0d;
        }
        this.LJIILLIIL = dDoubleValue;
        if (map != null && (d = map.get("cpu_speed")) != null) {
            d.doubleValue();
        }
    }

    public final void LIZJ(double d, JSONObject jSONObject) throws NumberFormatException {
        long j;
        long j2;
        long j3;
        float f;
        float f2;
        int size;
        float f3 = (float) d;
        this.LIZJ = f3;
        synchronized (this) {
            if (((ArrayList) this.LIZLLL).size() >= 4 && (size = ((ArrayList) this.LIZLLL).size() - 4) >= 0) {
                int i = 0;
                while (true) {
                    ((ArrayList) this.LIZLLL).remove(0);
                    if (i == size) {
                        break;
                    } else {
                        i++;
                    }
                }
            }
            ((ArrayList) this.LIZLLL).add(Float.valueOf(f3));
            if (((ArrayList) this.LIZLLL).size() == 4) {
                Iterator it = ((ArrayList) this.LIZLLL).iterator();
                while (it.hasNext()) {
                    ((Number) it.next()).floatValue();
                }
            }
        }
        if (jSONObject != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        }
        float f4 = 0.0f;
        if (jSONObject != null) {
            float f5 = C1289940jYz.LIZ;
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNull(itKeys);
            j = 0;
            j2 = 0;
            j3 = 0;
            f = 0.0f;
            f2 = 0.0f;
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Intrinsics.checkNotNull(next);
                int i2 = Integer.parseInt(next);
                int iOptInt = jSONObject.optInt(next);
                if (3 <= i2) {
                    if (i2 < 7) {
                        j += iOptInt;
                        f4 += i2 * iOptInt * f5;
                    } else if (7 <= i2) {
                        if (i2 < 14) {
                            j2 += iOptInt;
                            f += i2 * iOptInt * f5;
                        } else {
                            j3 += iOptInt;
                            f2 += i2 * iOptInt * f5;
                        }
                    }
                }
            }
        } else {
            j = 0;
            j2 = 0;
            j3 = 0;
            f = 0.0f;
            f2 = 0.0f;
        }
        this.LJIIIIZZ = j;
        this.LJIIIZ = f4;
        this.LJIIJJI = j2;
        this.LJIIL = f;
        this.LJIILJJIL = j3;
        this.LJIILL = f2;
        this.LJFF = j + j2 + j3;
        this.LJI = f4 + f + f2;
    }
}
