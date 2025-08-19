package X;

import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.ml.ab.SmartHHRConfig;
import com.ss.android.ugc.aweme.ml.ab.SmartOHRExperiment$SmartOhrModel;
import com.ss.android.ugc.aweme.ml.api.SmartHARService;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import com.ss.ugc.clientai.core.api.SmartService;
import com.ss.ugc.clientai.core.api.SmartServiceConfig;
import com.ss.ugc.clientai.core.api.SmartServiceManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1394, reason: invalid class name */
/* loaded from: classes36.dex */
public final class AnonymousClass1394 extends C139B {
    public final SmartOHRExperiment$SmartOhrModel LIZJ;
    public boolean LIZLLL;
    public SmartService LJ;
    public boolean LJFF;
    public String LJI;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v22, types: [X.1397] */
    public final void LIZIZ() {
        String strLJIIIZ;
        int i;
        if (this.LIZLLL) {
            return;
        }
        this.LIZLLL = true;
        String scene = this.LIZJ.getScene();
        if (scene == null) {
            scene = "ohr_android";
        }
        this.LIZJ.setScene(scene);
        SmartServiceManager.Companion companion = SmartServiceManager.Companion;
        SmartService smartServiceLIZIZ = companion.instance().LIZIZ(scene);
        if (smartServiceLIZIZ == null) {
            return;
        }
        this.LJ = smartServiceLIZIZ;
        SmartServiceConfig smartServiceConfig = this.LIZJ.toSmartServiceConfig(scene);
        smartServiceLIZIZ.LJFF(smartServiceConfig);
        if (smartServiceLIZIZ.enable()) {
            Intrinsics.checkNotNullParameter(smartServiceConfig, "<this>");
            SmartSceneConfig smartSceneConfigLJIIJJI = C199875132g.LJIIJJI(smartServiceConfig);
            String strLJ = null;
            if (smartSceneConfigLJIIJJI != null) {
                strLJIIIZ = C199875132g.LJIIIZ(smartSceneConfigLJIIJJI);
            } else {
                strLJIIIZ = null;
            }
            this.LJI = strLJIIIZ;
            smartServiceLIZIZ.LJIIIZ();
            SmartSceneConfig smartSceneConfigLJIIJJI2 = C199875132g.LJIIJJI(smartServiceConfig);
            if (smartSceneConfigLJIIJJI2 != null) {
                strLJ = C199875132g.LJ(smartSceneConfigLJIIJJI2);
            }
            if (Intrinsics.areEqual(strLJ, "pitaya")) {
                this.LJFF = true;
            }
            final AnonymousClass1395 anonymousClass1395 = C134P.LIZ;
            if (!anonymousClass1395.e) {
                anonymousClass1395.e = true;
                if (!AnonymousClass1398.LIZIZ) {
                    AnonymousClass1398.LIZ = (SmartHHRConfig) ABManager.getInstance().getValueSafely(true, "smart_hhr_service", 31744, SmartHHRConfig.class, null);
                    AnonymousClass1398.LIZIZ = true;
                }
                final SmartHHRConfig smartHHRConfig = AnonymousClass1398.LIZ;
                if (smartHHRConfig != null) {
                    anonymousClass1395.f = smartHHRConfig;
                    String scene2 = smartHHRConfig.getScene();
                    if (scene2 == null) {
                        scene2 = "smart_hhr_service";
                    }
                    SmartService smartServiceLIZIZ2 = companion.instance().LIZIZ(scene2);
                    if (smartServiceLIZIZ2 != null) {
                        anonymousClass1395.g = smartServiceLIZIZ2;
                        smartServiceLIZIZ2.LJFF(smartHHRConfig.toSmartServiceConfig(scene2));
                        if (anonymousClass1395.enable()) {
                            int predictMode = smartHHRConfig.getPredictMode();
                            anonymousClass1395.p = predictMode;
                            if (predictMode == 1) {
                                anonymousClass1395.l = smartHHRConfig.getSensorDim();
                                anonymousClass1395.f4084m = smartHHRConfig.getTrackChannel();
                                boolean useDeviceSize = smartHHRConfig.getUseDeviceSize();
                                anonymousClass1395.n = useDeviceSize;
                                int i2 = (anonymousClass1395.l * 9) + (anonymousClass1395.f4084m * 9);
                                if (useDeviceSize) {
                                    i = 2;
                                } else {
                                    i = 0;
                                }
                                anonymousClass1395.o = i2 + i;
                            } else {
                                anonymousClass1395.o = 135;
                            }
                            SmartHARService.Companion.getClass();
                            C135L.LIZ.addSensorChangedListener(new InterfaceC199913133s() { // from class: X.1396
                                @Override // X.InterfaceC199913133s
                                public final void LIZ(long j, float[] fArr) {
                                    SmartHHRConfig smartHHRConfig2;
                                    int i3;
                                    if (fArr != null) {
                                        AnonymousClass1395 anonymousClass13952 = anonymousClass1395;
                                        if (Math.abs(j - anonymousClass13952.r) <= smartHHRConfig.getSensorAndTrackTimeGap() && (smartHHRConfig2 = anonymousClass13952.f) != null) {
                                            int i4 = smartHHRConfig2.skipCount;
                                            if (i4 > 0 && (i3 = anonymousClass13952.h) < i4) {
                                                anonymousClass13952.h = i3 + 1;
                                                return;
                                            }
                                            if (smartHHRConfig2.runTimeGap > 0) {
                                                long jCurrentTimeMillis = System.currentTimeMillis();
                                                if (jCurrentTimeMillis - anonymousClass13952.i < smartHHRConfig2.runTimeGap) {
                                                    return;
                                                } else {
                                                    anonymousClass13952.i = jCurrentTimeMillis;
                                                }
                                            }
                                            if (fArr.length < anonymousClass13952.j) {
                                                return;
                                            }
                                            float[] fArr2 = anonymousClass13952.q;
                                            if (fArr2.length < anonymousClass13952.k) {
                                                return;
                                            }
                                            int i5 = anonymousClass13952.p;
                                            int i6 = 2;
                                            if (i5 != 0) {
                                                if (i5 != 1) {
                                                    return;
                                                }
                                                int i7 = anonymousClass13952.f4084m;
                                                int i8 = anonymousClass13952.o;
                                                float[] fArr3 = new float[i8];
                                                for (int i9 = 0; i9 < i8; i9++) {
                                                    fArr3[i9] = 0.0f;
                                                }
                                                if (anonymousClass13952.n) {
                                                    fArr3[0] = fArr2[3];
                                                    fArr3[1] = fArr2[4];
                                                } else {
                                                    i6 = 0;
                                                }
                                                int i10 = 0;
                                                do {
                                                    for (int i11 = 0; i11 < i7; i11++) {
                                                        if (i6 < anonymousClass13952.o) {
                                                            fArr3[i6] = fArr2[(i10 * 6) + i11];
                                                            i6++;
                                                        }
                                                    }
                                                    i10++;
                                                } while (i10 < 9);
                                                int i12 = anonymousClass13952.l;
                                                int i13 = 100 / i12;
                                                int i14 = 100 % i12;
                                                for (int i15 = 0; i15 < i12; i15++) {
                                                    int i16 = ((i15 * i13) + i14) * 9;
                                                    int i17 = 0;
                                                    do {
                                                        if (i6 < anonymousClass13952.o) {
                                                            fArr3[i6] = fArr[i16 + i17];
                                                            i6++;
                                                        }
                                                        i17++;
                                                    } while (i17 < 9);
                                                }
                                                anonymousClass13952.LJIILJJIL(fArr3);
                                                return;
                                            }
                                            int i18 = anonymousClass13952.o;
                                            float[] fArr4 = new float[i18];
                                            for (int i19 = 0; i19 < i18; i19++) {
                                                fArr4[i19] = 0.0f;
                                            }
                                            int i20 = 0;
                                            do {
                                                int i21 = i20 * 6;
                                                int i22 = ((i20 * 10) + 2) * 9;
                                                int i23 = 0;
                                                do {
                                                    fArr4[(i20 * 15) + i23] = fArr2[i21 + i23];
                                                    i23++;
                                                } while (i23 < 6);
                                                int i24 = 0;
                                                do {
                                                    fArr4[(i20 * 15) + 6 + i24] = fArr[i22 + i24];
                                                    i24++;
                                                } while (i24 < 9);
                                                i20++;
                                            } while (i20 < 9);
                                            anonymousClass13952.LJIILJJIL(fArr4);
                                        }
                                    }
                                }
                            });
                            C1212510hY6.LIZ.LJII(new C139A() { // from class: X.1397
                                @Override // X.C139A
                                public final void LIZ(long j, float[] inputs) {
                                    Intrinsics.checkNotNullParameter(inputs, "inputs");
                                    AnonymousClass1395 anonymousClass13952 = anonymousClass1395;
                                    anonymousClass13952.q = inputs;
                                    anonymousClass13952.r = j;
                                }
                            });
                        }
                    }
                }
            }
        }
    }

    public AnonymousClass1394(SmartOHRExperiment$SmartOhrModel sceneConfig) {
        Intrinsics.checkNotNullParameter(sceneConfig, "sceneConfig");
        this.LIZJ = sceneConfig;
    }
}
