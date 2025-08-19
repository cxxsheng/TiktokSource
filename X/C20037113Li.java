package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.commercialize.power.FeedAdLowPowerServiceImpl;
import com.ss.android.ugc.aweme.commercialize.power.IFeedAdLowPowerService;
import com.ss.android.ugc.aweme.dpf.scenario.IPowerBridge;
import com.ss.android.ugc.aweme.dpf.scenario.PowerBridge;
import com.ss.android.ugc.aweme.video.simplayer.IPowerThermalTransmitter;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayerService;

/* renamed from: X.13Li, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20037113Li implements C0UGK {
    public static C20037113Li LJIIJ;
    public int LIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public int LJFF;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public int LIZIZ = -1;
    public final int LJI = -1;
    public final long LJII = -1;

    public static C20037113Li LIZIZ() {
        if (LJIIJ == null) {
            synchronized (C20037113Li.class) {
                if (LJIIJ == null) {
                    LJIIJ = new C20037113Li();
                }
            }
        }
        return LJIIJ;
    }

    public final void LIZJ() {
        IPowerThermalTransmitter powerThermalTransmitter = ISimPlayerService.CC.get().getPowerThermalTransmitter();
        if (powerThermalTransmitter != null) {
            powerThermalTransmitter.LIZLLL(this.LIZ, this.LIZLLL, this.LJ);
        }
    }

    public final void LIZLLL() {
        IPowerBridge iPowerBridgeLIZJ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPowerBridge.class, false);
        if (serviceFromMap != null) {
            iPowerBridgeLIZJ = (IPowerBridge) serviceFromMap;
        } else {
            iPowerBridgeLIZJ = PowerBridge.LIZJ();
        }
        if (iPowerBridgeLIZJ != null) {
            iPowerBridgeLIZJ.LIZ(this.LIZ, this.LIZLLL, this.LJ);
        }
    }

    @Override // X.C0UGK
    public final void LIZ(int i) {
        this.LIZ = i;
        LIZJ();
        IFeedAdLowPowerService iFeedAdLowPowerServiceLIZJ = FeedAdLowPowerServiceImpl.LIZJ();
        if (iFeedAdLowPowerServiceLIZJ != null) {
            iFeedAdLowPowerServiceLIZJ.LIZ(this.LIZ);
        }
        LIZLLL();
    }
}
