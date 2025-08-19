package X;

import com.ss.android.ugc.aweme.video.simplayer.IPowerThermalTransmitter;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.model.PlayerPowerThermalConfig;
import com.ss.ttvideoengine.TTVideoEngine;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.13KH, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13KH implements IPowerThermalTransmitter {
    public static C13KH LJIIJ;
    public volatile int LIZ;
    public volatile int LIZIZ;
    public volatile int LIZJ;
    public volatile boolean LIZLLL;
    public volatile boolean LJ;
    public volatile boolean LJFF;
    public volatile boolean LJI;
    public volatile int LJII;
    public PlayerPowerThermalConfig LJIIIIZZ;
    public final CopyOnWriteArrayList<C13KG> LJIIIZ = new CopyOnWriteArrayList<>();

    @Override // com.ss.android.ugc.aweme.video.simplayer.IPowerThermalTransmitter
    public final void LJI() {
        this.LJI = true;
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.IPowerThermalTransmitter
    public final boolean LIZ() {
        return this.LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.IPowerThermalTransmitter
    public final int LIZIZ() {
        return this.LJII;
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.IPowerThermalTransmitter
    public final int LJ() {
        return this.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.IPowerThermalTransmitter
    public final int LJIIJ() {
        return this.LIZ;
    }

    public final void LJIILJJIL() {
        if (this.LJIIIIZZ == null) {
            this.LJIIIIZZ = PlayerSettingCenter.INSTANCE.getPlayerPowerThermalConfig();
        }
    }

    public static C13KH LJIILIIL() {
        if (LJIIJ == null) {
            synchronized (C13KH.class) {
                if (LJIIJ == null) {
                    LJIIJ = new C13KH();
                }
            }
        }
        return LJIIJ;
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.IPowerThermalTransmitter
    public final boolean LJFF() {
        if ((this.LIZIZ >= 1 || this.LIZ >= 1) && this.LJI) {
            if (this.LJIIIIZZ == null) {
                LJIILJJIL();
            }
            PlayerPowerThermalConfig playerPowerThermalConfig = this.LJIIIIZZ;
            if (playerPowerThermalConfig != null) {
                return PlayerPowerThermalConfig.isCurveParamFactorValid(playerPowerThermalConfig.curveParamFactor);
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.IPowerThermalTransmitter
    public final float LJIIIZ() {
        float f;
        float f2 = 1.0f;
        if ((this.LIZIZ < 1 && this.LIZ < 1) || !this.LJI) {
            return 1.0f;
        }
        LJIILJJIL();
        PlayerPowerThermalConfig playerPowerThermalConfig = this.LJIIIIZZ;
        if (playerPowerThermalConfig == null || !playerPowerThermalConfig.enableAdjustSr || playerPowerThermalConfig.srFactor == null) {
            return 1.0f;
        }
        if (this.LIZIZ >= 1) {
            f2 = 1.0f * this.LJIIIIZZ.srFactor.lowPowerSrFactor;
        }
        int i = this.LIZ;
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    f = this.LJIIIIZZ.srFactor.severeThermalSrFactor;
                } else {
                    return f2;
                }
            } else {
                f = this.LJIIIIZZ.srFactor.moderateThermalSrFactor;
            }
        } else {
            f = this.LJIIIIZZ.srFactor.lightThermalSrFactor;
        }
        return f2 * f;
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.IPowerThermalTransmitter
    public final List<Float> LJIIJJI() {
        if ((this.LIZIZ >= 1 || this.LIZ >= 1) && this.LJI) {
            LJIILJJIL();
            PlayerPowerThermalConfig playerPowerThermalConfig = this.LJIIIIZZ;
            if (playerPowerThermalConfig != null && playerPowerThermalConfig.enableAdjustBrSelect && PlayerPowerThermalConfig.isCurveParamFactorValid(playerPowerThermalConfig.curveParamFactor)) {
                int i = 0;
                List<Float> listAsList = Arrays.asList(Float.valueOf(1.0f), Float.valueOf(1.0f), Float.valueOf(1.0f), Float.valueOf(1.0f), Float.valueOf(1.0f));
                if (this.LIZIZ == 2) {
                    int i2 = 0;
                    do {
                        listAsList.set(i2, Float.valueOf(listAsList.get(i2).floatValue() * this.LJIIIIZZ.curveParamFactor.lowPowerParamFactor.get(i2).floatValue()));
                        i2++;
                    } while (i2 < 5);
                }
                int i3 = this.LIZ;
                if (i3 != 1) {
                    if (i3 != 2) {
                        if (i3 == 3) {
                            do {
                                listAsList.set(i, Float.valueOf(listAsList.get(i).floatValue() * this.LJIIIIZZ.curveParamFactor.severeThermalParamFactor.get(i).floatValue()));
                                i++;
                            } while (i < 5);
                        }
                    } else {
                        do {
                            listAsList.set(i, Float.valueOf(listAsList.get(i).floatValue() * this.LJIIIIZZ.curveParamFactor.moderateThermalParamFactor.get(i).floatValue()));
                            i++;
                        } while (i < 5);
                    }
                } else {
                    do {
                        listAsList.set(i, Float.valueOf(listAsList.get(i).floatValue() * this.LJIIIIZZ.curveParamFactor.lightThermalParamFactor.get(i).floatValue()));
                        i++;
                    } while (i < 5);
                }
                return listAsList;
            }
            return null;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.IPowerThermalTransmitter
    public final void LJIIL(C13KC c13kc) {
        this.LJIIIZ.add(c13kc);
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.IPowerThermalTransmitter
    public final void LJIIIIZZ(int i) {
        this.LIZ = i;
        TTVideoEngine.businessEvent(1013, i);
        Iterator<C13KG> it = this.LJIIIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZ(this.LIZIZ, this.LIZ);
        }
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.IPowerThermalTransmitter
    public final boolean LJII(int i) {
        if ((this.LIZIZ >= 1 || this.LIZ >= 1) && this.LJI) {
            LJIILJJIL();
            PlayerPowerThermalConfig playerPowerThermalConfig = this.LJIIIIZZ;
            if (playerPowerThermalConfig != null && playerPowerThermalConfig.enableAdjustPreRender) {
                ArrayList arrayList = new ArrayList();
                if (this.LIZIZ >= 1) {
                    int i2 = this.LIZIZ;
                    if (i2 != 1) {
                        if (i2 == 2) {
                            return true;
                        }
                    } else {
                        arrayList.add(6);
                        arrayList.add(1);
                    }
                } else {
                    int i3 = this.LIZ;
                    if (i3 != 2) {
                        if (i3 == 3) {
                            arrayList.add(6);
                            arrayList.add(1);
                        }
                    } else {
                        arrayList.add(6);
                    }
                }
                return arrayList.contains(Integer.valueOf(i));
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.IPowerThermalTransmitter
    public final void LIZJ(int i, int i2, boolean z) {
        int i3;
        this.LIZJ = i;
        this.LIZLLL = z;
        this.LJII = i2;
        if (z) {
            i3 = 1;
        } else {
            i3 = 0;
        }
        TTVideoEngine.businessEvent(1015, i3);
        TTVideoEngine.businessEvent(1016, i);
        TTVideoEngine.businessEvent(1017, i2);
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.IPowerThermalTransmitter
    public final void LIZLLL(int i, boolean z, boolean z2) {
        if (this.LIZIZ != i) {
            this.LIZIZ = i;
            TTVideoEngine.businessEvent(1012, i);
            Iterator<C13KG> it = this.LJIIIZ.iterator();
            while (it.hasNext()) {
                it.next().LIZ(this.LIZIZ, this.LIZ);
            }
        }
        if (this.LJ != z) {
            this.LJ = z;
        }
        if (this.LJFF != z2) {
            this.LJFF = z2;
        }
    }
}
