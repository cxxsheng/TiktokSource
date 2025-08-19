package X;

import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.douyin.janna.api.CapabilityType;
import java.util.HashSet;

/* renamed from: X.13oP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public class C20164613oP implements InterfaceC2267321Di3 {
    public final /* synthetic */ C20164513oO LIZ;

    public C20164613oP(C20164513oO c20164513oO) {
        this.LIZ = c20164513oO;
    }

    @Override // X.InterfaceC2267321Di3
    public final void LIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("system callback : ");
        sb.append(str);
        C1282260jMb.LIZ("OPPOProcessor", StringBuilderCache.release(sb));
        if (str != null) {
            int i = this.LIZ.LJ;
            if (str.equals("HighLimit")) {
                this.LIZ.LJ = 3;
            } else if (str.equals("LowLimit")) {
                this.LIZ.LJ = 0;
            } else if (str.equals("MTS:Support")) {
                ((HashSet) this.LIZ.LJII).add(CapabilityType.GET_LOW_POWER_MODE);
                C1282260jMb.LIZ("OPPOProcessor", "support low power info");
            } else if (str.equals("MTS:LOWPOWER_ON")) {
                C20164513oO c20164513oO = this.LIZ;
                if (c20164513oO.LJFF != 1) {
                    c20164513oO.LJFF = 1;
                    c20164513oO.LJIIJ(AbstractC20163113oA.LIZIZ(1));
                }
            } else if (str.equals("MTS:LOWPOWER_OFF")) {
                C20164513oO c20164513oO2 = this.LIZ;
                if (c20164513oO2.LJFF != 0) {
                    c20164513oO2.LJFF = 0;
                    c20164513oO2.LJIIJ(AbstractC20163113oA.LIZIZ(0));
                }
            } else if (str.equals("MTS:PreloadOn")) {
                C20164513oO c20164513oO3 = this.LIZ;
                if (c20164513oO3.LJI != 1) {
                    c20164513oO3.LJI = 1;
                    Bundle bundle = new Bundle();
                    bundle.putInt("open", 1);
                    c20164513oO3.LJIIJ(new C20037413Ll(12, bundle));
                }
            } else if (str.equals("MTS:PreloadOff")) {
                C20164513oO c20164513oO4 = this.LIZ;
                if (c20164513oO4.LJI != 0) {
                    c20164513oO4.LJI = 0;
                    Bundle bundle2 = new Bundle();
                    bundle2.putInt("open", 0);
                    c20164513oO4.LJIIJ(new C20037413Ll(12, bundle2));
                }
            }
            C20164513oO c20164513oO5 = this.LIZ;
            int i2 = c20164513oO5.LJ;
            if (i != i2) {
                Bundle bundle3 = new Bundle();
                bundle3.putInt("thermal_status", i2);
                bundle3.putFloat("thermal_temp", c20164513oO5.LIZJ());
                c20164513oO5.LJIIJ(new C20037413Ll(1, bundle3));
            }
        }
    }
}
