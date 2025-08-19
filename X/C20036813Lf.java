package X;

import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.commercialize.power.FeedAdLowPowerServiceImpl;
import com.ss.android.ugc.aweme.commercialize.power.IFeedAdLowPowerService;
import com.ss.android.ugc.aweme.power.powersave.PowerSavingMode;

/* renamed from: X.13Lf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public class C20036813Lf extends AbstractC20036713Le {
    public float LIZIZ;
    public final /* synthetic */ PowerSavingMode LIZJ;

    @Override // X.AbstractC20036713Le
    public final String LIZIZ() {
        return "pythia";
    }

    @Override // X.AbstractC20036713Le
    public final int LIZ() {
        if (this.LIZIZ > 0.0f) {
            if (C13LX.LJIILLIIL == -2.0f) {
                C13LX.LJIILLIIL = ABManager.getInstance().getFloatValue(true, "low_power_pythia_level", 31744, -1.0f);
            }
            float f = C13LX.LJIILLIIL;
            if (f > 0.0f) {
                float f2 = this.LIZIZ;
                if (f == -2.0f) {
                    C13LX.LJIILLIIL = ABManager.getInstance().getFloatValue(true, "low_power_pythia_level", 31744, -1.0f);
                }
                if (f2 <= C13LX.LJIILLIIL) {
                    return 1;
                }
                return 0;
            }
            return 0;
        }
        return 0;
    }

    public C20036813Lf(PowerSavingMode powerSavingMode) {
        this.LIZJ = powerSavingMode;
        this.LIZIZ = -1.0f;
        if (C13LX.LJIILL == -2) {
            C13LX.LJIILL = ABManager.getInstance().getIntValue(true, "low_power_pythia_enable", 31744, 0);
        }
        if (C13LX.LJIILL == 1) {
            AnonymousClass1373.LIZJ(new C137I() { // from class: X.13Lg
                @Override // X.C137I
                public final void LIZIZ(C987680bhT c987680bhT) {
                    boolean z;
                    InterfaceC1013140cMX interfaceC1013140cMX = c987680bhT.LIZ;
                    if (interfaceC1013140cMX != null) {
                        Float fValueOf = Float.valueOf(interfaceC1013140cMX.LIZJ());
                        interfaceC1013140cMX.LIZ();
                        interfaceC1013140cMX.LIZIZ();
                        if (fValueOf != null && this.a.LIZIZ != fValueOf.floatValue()) {
                            this.a.LIZIZ = fValueOf.floatValue();
                            int iLIZ = this.a.LIZ();
                            C20036813Lf c20036813Lf = this.a;
                            if (iLIZ != c20036813Lf.LIZ) {
                                c20036813Lf.LIZ = iLIZ;
                                PowerSavingMode powerSavingMode2 = c20036813Lf.LIZJ;
                                if (iLIZ != 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                powerSavingMode2.LJIIJ = z;
                                C1757560vjD.LIZ().LIZLLL(16);
                                C20037113Li c20037113LiLIZIZ = C20037113Li.LIZIZ();
                                boolean z2 = this.a.LIZJ.LJIIJ;
                                if (c20037113LiLIZIZ.LJ != z2) {
                                    c20037113LiLIZIZ.LJ = z2;
                                    c20037113LiLIZIZ.LIZJ();
                                    IFeedAdLowPowerService iFeedAdLowPowerServiceLIZJ = FeedAdLowPowerServiceImpl.LIZJ();
                                    if (iFeedAdLowPowerServiceLIZJ != null) {
                                        iFeedAdLowPowerServiceLIZJ.LIZ(c20037113LiLIZIZ.LIZ);
                                    }
                                    c20037113LiLIZIZ.LIZLLL();
                                }
                                this.a.LIZJ.LJFF();
                            }
                        }
                    }
                }
            });
            InterfaceC1279060jHR interfaceC1279060jHRLIZ = AnonymousClass1373.LIZ();
            if (interfaceC1279060jHRLIZ != null) {
                InterfaceC1013140cMX interfaceC1013140cMX = ((C987680bhT) interfaceC1279060jHRLIZ).LIZ;
                Float fValueOf = Float.valueOf(interfaceC1013140cMX.LIZJ());
                interfaceC1013140cMX.LIZ();
                interfaceC1013140cMX.LIZIZ();
                if (fValueOf != null && this.LIZIZ != fValueOf.floatValue()) {
                    this.LIZIZ = fValueOf.floatValue();
                    int iLIZ = LIZ();
                    this.LIZ = iLIZ;
                    powerSavingMode.LJIIJ = iLIZ != 0;
                    C20037113Li c20037113LiLIZIZ = C20037113Li.LIZIZ();
                    boolean z = powerSavingMode.LJIIJ;
                    if (c20037113LiLIZIZ.LJ != z) {
                        c20037113LiLIZIZ.LJ = z;
                        c20037113LiLIZIZ.LIZJ();
                        IFeedAdLowPowerService iFeedAdLowPowerServiceLIZJ = FeedAdLowPowerServiceImpl.LIZJ();
                        if (iFeedAdLowPowerServiceLIZJ != null) {
                            iFeedAdLowPowerServiceLIZJ.LIZ(c20037113LiLIZIZ.LIZ);
                        }
                        c20037113LiLIZIZ.LIZLLL();
                    }
                }
            }
        }
    }
}
