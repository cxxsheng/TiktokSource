package X;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.douyin.janna.api.CapabilityType;
import com.oplus.ocs.base.common.ConnectionResult;
import com.oplus.ocs.base.common.api.OnConnectionFailedListener;
import com.oplus.ocs.base.common.api.OnConnectionSucceedListener;
import com.oplus.ocs.base.utils.ServiceCheck;
import com.oplus.util.OplusHoraeThermalHelper;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashSet;
import java.util.List;

/* renamed from: X.13oO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20164513oO extends AbstractC20163113oA {
    public C20164613oP LJIJ;
    public C2269301DlF LJIJI;
    public int LJIJJ;

    @Override // X.AbstractC20163113oA
    public final void LJIIJJI() {
    }

    @Override // X.AbstractC20163113oA
    public final int LIZLLL() {
        return this.LJ;
    }

    @Override // X.AbstractC20163113oA
    public final float LIZJ() {
        this.LIZLLL = OplusHoraeThermalHelper.getInstance().getCurrentThermal();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("current temp:");
        sb.append(this.LIZLLL);
        C1282260jMb.LIZ("OPPOProcessor", StringBuilderCache.release(sb));
        return this.LIZLLL;
    }

    public final void LJIJJLI() {
        if (this.LIZJ && this.LJIJI != null && this.LJIJ == null) {
            C20164613oP c20164613oP = new C20164613oP(this);
            this.LJIJ = c20164613oP;
            InterfaceC20165313oW interfaceC20165313oW = C2269301DlF.LIZLLL;
            if (interfaceC20165313oW != null) {
                boolean zLJ = interfaceC20165313oW.LJ(c20164613oP);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("register hyberboost notify : ");
                sb.append(zLJ);
                C1282260jMb.LIZ("OPPOProcessor", StringBuilderCache.release(sb));
                return;
            }
            throw new RuntimeException("mHyperBoostUnitInterface has already destroyed, call it before destroy() ");
        }
    }

    @Override // X.AbstractC20163113oA
    public final void LJIIIIZZ() {
        InterfaceC20165313oW c2267271Dhy;
        C2269301DlF c2269301DlF;
        Context context = this.LIZ;
        synchronized (C2269301DlF.class) {
            C2269301DlF c2269301DlF2 = C2269301DlF.LIZJ;
            if (c2269301DlF2 != null) {
                c2269301DlF2.addThis2Cache();
                c2269301DlF = C2269301DlF.LIZJ;
            } else {
                if (ServiceCheck.check(context, "com.oplus.cosa")) {
                    c2267271Dhy = new C2267261Dhx();
                } else {
                    c2267271Dhy = new C2267271Dhy();
                }
                c2269301DlF = new C2269301DlF(context, c2267271Dhy);
                C2269301DlF.LIZJ = c2269301DlF;
            }
        }
        this.LJIJI = c2269301DlF;
        if (c2269301DlF == null) {
            C1282260jMb.LIZIZ("OPPOProcessor", "HyperBoost client create fail");
        } else {
            c2269301DlF.addOnConnectionSucceedListener(new OnConnectionSucceedListener() { // from class: X.13oN
                @Override // com.oplus.ocs.base.common.api.OnConnectionSucceedListener
                public final void onConnectionSucceed() {
                    int i;
                    if (this.LIZ.LJIJI == null) {
                        return;
                    }
                    InterfaceC20165313oW interfaceC20165313oW = C2269301DlF.LIZLLL;
                    if (interfaceC20165313oW != null) {
                        interfaceC20165313oW.a();
                        C20164513oO c20164513oO = this.LIZ;
                        ((HashSet) c20164513oO.LJII).add(CapabilityType.GET_THERMAL_STATUS_INFO);
                        ((HashSet) c20164513oO.LJII).add(CapabilityType.RECEIVE_THERMAL_STATUS_INFO);
                        c20164513oO.LIZJ();
                        c20164513oO.LJ = 1;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("init limit status:");
                        sb.append(c20164513oO.LJ);
                        C1282260jMb.LIZ("OPPOProcessor", StringBuilderCache.release(sb));
                        ((HashSet) c20164513oO.LJII).add(CapabilityType.SET_FPS);
                        ((HashSet) c20164513oO.LJII).add(CapabilityType.CANCEL_FPS);
                        ((HashSet) c20164513oO.LJII).add(CapabilityType.APP_LONG_BOOST);
                        ((HashSet) c20164513oO.LJII).add(CapabilityType.APP_SHORT_BOOST);
                        ((HashSet) c20164513oO.LJII).add(CapabilityType.GPU_BOOST);
                        ((HashSet) c20164513oO.LJII).add(CapabilityType.DDR_BOOST);
                        ((HashSet) c20164513oO.LJII).add(CapabilityType.SET_IMPORTANT_THREAD);
                        ((HashSet) c20164513oO.LJII).add(CapabilityType.SET_CPU_SCENE_INFO);
                        this.LIZ.LIZJ = true;
                        C20164513oO c20164513oO2 = this.LIZ;
                        if (c20164513oO2.LJIJ == null) {
                            c20164513oO2.LJIJJLI();
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("HyperBoost onConnection success, version:");
                        C20164513oO c20164513oO3 = this.LIZ;
                        if (c20164513oO3.LIZJ && c20164513oO3.LJIJI != null) {
                            i = 100001;
                        } else {
                            i = -1;
                        }
                        sb2.append(i);
                        C1282260jMb.LIZ("OPPOProcessor", StringBuilderCache.release(sb2));
                        this.LIZ.LJIIJ(new C20037413Ll(0, null));
                        return;
                    }
                    throw new RuntimeException("mHyperBoostUnitInterface has already destroyed, call it before destroy() ");
                }
            });
            this.LJIJI.addOnConnectionFailedListener(new OnConnectionFailedListener() { // from class: X.13oU
                @Override // com.oplus.ocs.base.common.api.OnConnectionFailedListener
                public final void onConnectionFailed(ConnectionResult connectionResult) {
                    this.LIZ.LJIJJ = connectionResult.getErrorCode();
                    this.LIZ.LIZJ = false;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("HyperBoost onConnection failed code ");
                    sb.append(this.LIZ.LJIJJ);
                    C1282260jMb.LIZ("OPPOProcessor", StringBuilderCache.release(sb));
                }
            });
        }
        if (LIZJ() != -1.0f) {
            ((HashSet) this.LJII).add(CapabilityType.GET_PHONE_TEMP);
        }
    }

    @Override // X.AbstractC20163113oA
    public final int LIZ(String str) {
        LJIILIIL(str, 0);
        return 0;
    }

    public C20164513oO(Context context) {
        super(context);
        ((HashSet) this.LJII).add(CapabilityType.SET_REFRESH_RATE);
    }

    @Override // X.AbstractC20163113oA
    public final void LJIIIZ(String str) {
        if (this.LJIJ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("debug system callback : ");
            sb.append(str);
            C1282260jMb.LIZ("OPPOProcessor", StringBuilderCache.release(sb));
            this.LJIJ.LIZ(str);
        }
    }

    @Override // X.AbstractC20163113oA
    public final int LJIILLIIL(String str) {
        if (this.LJIJI != null) {
            InterfaceC20165313oW interfaceC20165313oW = C2269301DlF.LIZLLL;
            if (interfaceC20165313oW != null) {
                interfaceC20165313oW.a(str);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("specificAction , info:");
                sb.append(str);
                C1282260jMb.LIZ("OPPOProcessor", StringBuilderCache.release(sb));
                return 0;
            }
            throw new RuntimeException("mHyperBoostUnitInterface has already destroyed, call it before destroy() ");
        }
        C1282260jMb.LIZ("OPPOProcessor", "specificAction , hyberboost not init");
        return -1;
    }

    @Override // X.AbstractC20163113oA
    public final int LJIIZILJ(long j) {
        if (!this.LIZJ || this.LJIJI == null) {
            return -1;
        }
        int iIntValue = Long.valueOf(j).intValue();
        InterfaceC20165313oW interfaceC20165313oW = C2269301DlF.LIZLLL;
        if (interfaceC20165313oW != null) {
            if (!interfaceC20165313oW.LIZIZ(iIntValue, 3)) {
                return -1;
            }
            return 0;
        }
        throw new RuntimeException("mHyperBoostUnitInterface has already destroyed, call it before destroy() ");
    }

    @Override // X.AbstractC20163113oA
    public final int LJIJ(long j) {
        if (!this.LIZJ || this.LJIJI == null) {
            return -1;
        }
        int iIntValue = Long.valueOf(j).intValue();
        InterfaceC20165313oW interfaceC20165313oW = C2269301DlF.LIZLLL;
        if (interfaceC20165313oW != null) {
            if (!interfaceC20165313oW.LIZJ(iIntValue, 3)) {
                return -1;
            }
            return 0;
        }
        throw new RuntimeException("mHyperBoostUnitInterface has already destroyed, call it before destroy() ");
    }

    @Override // X.AbstractC20163113oA
    public final int LJIJI(long j) {
        if (!this.LIZJ || this.LJIJI == null) {
            return -1;
        }
        int iIntValue = Long.valueOf(j).intValue();
        InterfaceC20165313oW interfaceC20165313oW = C2269301DlF.LIZLLL;
        if (interfaceC20165313oW != null) {
            if (!interfaceC20165313oW.LIZLLL(iIntValue, 3)) {
                return -1;
            }
            return 0;
        }
        throw new RuntimeException("mHyperBoostUnitInterface has already destroyed, call it before destroy() ");
    }

    @Override // X.AbstractC20163113oA
    public final void LJIJJ(InterfaceC20165613oZ interfaceC20165613oZ, List<Integer> list) {
        super.LJIJJ(interfaceC20165613oZ, list);
    }

    @Override // X.AbstractC20163113oA
    public final void LJIIL(InterfaceC20165613oZ interfaceC20165613oZ, List<Integer> list) {
        int i;
        super.LJIIL(interfaceC20165613oZ, list);
        LJIJJLI();
        if (this.LIZJ && list.contains(11) && (i = this.LJFF) == 1) {
            interfaceC20165613oZ.onEvent(AbstractC20163113oA.LIZIZ(i));
        }
    }

    @Override // X.AbstractC20163113oA
    public final int LJIILIIL(String str, int i) {
        if (this.LJIJI != null) {
            if (i == 0 && C1290030jZ8.LIZ.LIZJ) {
                i = C468450IIm.LIZIZ("debug.janna.default", 0);
            }
            StringBuilder sb = new StringBuilder();
            sb.append(i);
            sb.append(Constants.COLON_SEPARATOR);
            sb.append(str);
            C2269301DlF c2269301DlF = this.LJIJI;
            String string = sb.toString();
            c2269301DlF.getClass();
            InterfaceC20165313oW interfaceC20165313oW = C2269301DlF.LIZLLL;
            if (interfaceC20165313oW != null) {
                interfaceC20165313oW.a(string);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("scaleFpsImp , info:");
                sb2.append(sb.toString());
                C1282260jMb.LIZ("OPPOProcessor", StringBuilderCache.release(sb2));
                return 0;
            }
            throw new RuntimeException("mHyperBoostUnitInterface has already destroyed, call it before destroy() ");
        }
        return -1;
    }
}
