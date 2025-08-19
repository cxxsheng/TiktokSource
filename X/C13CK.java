package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.speedpredictor.api.ISpeedCalculator;
import com.ss.android.ugc.aweme.speedpredictor.api.ISpeedCalculatorConfig;
import com.ss.android.ugc.aweme.speedpredictor.api.SpeedAlgorithm;
import com.ss.android.ugc.networkspeed.IntelligentSpeedAlgorithm;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;

/* renamed from: X.13CK, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13CK implements ISpeedCalculator {
    public C471330ITo LIZ;
    public final Map<C13CW, C13CV> LIZIZ = new HashMap();
    public final C13CJ LIZJ = C20049013Px.LJ().LIZ;

    @Override // com.ss.android.ugc.aweme.speedpredictor.api.ISpeedCalculator
    public final int LJ() {
        return C20049013Px.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.speedpredictor.api.ISpeedCalculator
    public final void LIZ() {
        this.LIZJ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.speedpredictor.api.ISpeedCalculator
    public final double calculateSpeed() {
        return this.LIZJ.calculateSpeed();
    }

    @Override // com.ss.android.ugc.aweme.speedpredictor.api.ISpeedCalculator
    public final double getSpeedInBitPerSec() {
        return this.LIZJ.getSpeed();
    }

    @Override // com.ss.android.ugc.aweme.speedpredictor.api.ISpeedCalculator
    public final int getSpeedInKBps() {
        double speed = this.LIZJ.getSpeed();
        if (speed == -1.0d) {
            return -1;
        }
        return (int) ((speed / 8.0d) / 1000.0d);
    }

    @Override // com.ss.android.ugc.aweme.speedpredictor.api.ISpeedCalculator
    public final void LIZIZ(double d) {
        this.LIZJ.LIZIZ = d;
    }

    @Override // com.ss.android.ugc.aweme.speedpredictor.api.ISpeedCalculator
    public final void setSpeedQueueSize(int i) {
        this.LIZJ.setSpeedQueueSize(i);
    }

    @Override // com.ss.android.ugc.aweme.speedpredictor.api.ISpeedCalculator
    public final void LIZJ(final C13CU c13cu) {
        C13CV c13cv = new C13CV() { // from class: X.13CP
            @Override // X.C13CV
            public final void onChange() {
                C13CV c13cv2;
                C13CW c13cw = c13cu;
                if (c13cw != null && (c13cv2 = ((C13CU) c13cw).LIZ) != null) {
                    c13cv2.onChange();
                }
            }
        };
        this.LIZJ.LIZJ(c13cv);
        ((HashMap) this.LIZIZ).put(c13cu, c13cv);
    }

    @Override // com.ss.android.ugc.aweme.speedpredictor.api.ISpeedCalculator
    public final void LJFF(C13CL c13cl) {
        C471330ITo c471330ITo = this.LIZ;
        if (c471330ITo != null) {
            double d = c13cl.a;
            if (d <= c471330ITo.LJI * 8 && d >= c471330ITo.LJFF * 8) {
                double d2 = c13cl.b;
                if (d2 > c471330ITo.LJIIIIZZ || d2 < c471330ITo.LJII) {
                    return;
                }
            } else {
                return;
            }
        }
        this.LIZJ.monitorVideoSpeed(c13cl.c, c13cl.a / 8.0d, (long) c13cl.b);
    }

    @Override // com.ss.android.ugc.aweme.speedpredictor.api.ISpeedCalculator
    public final void LIZLLL(ISpeedCalculatorConfig iSpeedCalculatorConfig) {
        C13A0 c13a0;
        if (!TextUtils.isEmpty(iSpeedCalculatorConfig.getSpeedCalculateConfig())) {
            this.LIZ = new C471330ITo(iSpeedCalculatorConfig.getSpeedCalculateConfig());
        }
        this.LIZJ.setSpeedQueueSize(iSpeedCalculatorConfig.getSpeedQueueSize());
        this.LIZJ.LIZIZ = iSpeedCalculatorConfig.getDefaultSpeedInBPS();
        SpeedAlgorithm.Type speedAlgorithmType = iSpeedCalculatorConfig.getSpeedAlgorithmType();
        if (speedAlgorithmType == SpeedAlgorithm.Type.INTELLIGENT) {
            this.LIZJ.LJI = new IntelligentSpeedAlgorithm(new C13CQ(iSpeedCalculatorConfig));
            C13CS c13cs = C13CT.LIZ;
            final C13CY intelligentAlgoConfig = iSpeedCalculatorConfig.getIntelligentAlgoConfig();
            if (intelligentAlgoConfig == null) {
                c13a0 = null;
            } else {
                c13a0 = new C13A0() { // from class: X.13CR
                    @Override // X.C13A0
                    public final boolean enable() {
                        intelligentAlgoConfig.getClass();
                        return false;
                    }

                    @Override // X.C13A0
                    public final String getModelDirName() {
                        intelligentAlgoConfig.getClass();
                        return "";
                    }

                    @Override // X.C13A0
                    public final String getModelType() {
                        intelligentAlgoConfig.getClass();
                        return "";
                    }

                    @Override // X.C13A0
                    public final String modelUrl() {
                        intelligentAlgoConfig.getClass();
                        return "";
                    }
                };
            }
            C13A1 c13a1 = new C13A1(c13a0);
            c13cs.LIZ = c13a1;
            c13a1.LIZLLL();
            return;
        }
        if (speedAlgorithmType == SpeedAlgorithm.Type.AVERAGE) {
            this.LIZJ.LJI = new C13CI() { // from class: X.13CH
                @Override // X.C13CI
                public final double LIZIZ(Queue<C13CF> queue, C13CF[] c13cfArr) {
                    return LIZ(queue, c13cfArr);
                }

                @Override // X.C13CI
                public final double LIZ(Queue<C13CF> queue, C13CF[] c13cfArr) {
                    if (queue.size() < 1) {
                        return -1.0d;
                    }
                    queue.toArray(c13cfArr);
                    long j = 0;
                    int i = 0;
                    for (int i2 = 0; i2 < queue.size(); i2++) {
                        C13CF c13cf = c13cfArr[i2];
                        i = (int) (i + c13cf.b);
                        j += c13cf.c;
                    }
                    double d = (i * 8.0d) / (j / 1000.0d);
                    if (d >= 0.0d) {
                        return d;
                    }
                    throw new IllegalArgumentException();
                }
            };
            return;
        }
        C13CG c13cg = new C13CG();
        C471330ITo c471330ITo = this.LIZ;
        if (c471330ITo != null) {
            c13cg.LIZ = c471330ITo;
        }
        this.LIZJ.LJI = c13cg;
    }
}
