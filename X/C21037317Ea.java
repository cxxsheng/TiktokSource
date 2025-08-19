package X;

import android.content.res.Configuration;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.live.link.player.DeviceType;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.17Ea, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21037317Ea implements InterfaceC21047617Hz {
    @Override // X.InterfaceC21047617Hz
    public final DeviceType getDeviceType() {
        Configuration configuration = C1621630sBy.LJIJI().getConfiguration();
        boolean zLJJIIZI = C1621630sBy.LJJIIZI();
        if (PadConfigUtils.LIZJ()) {
            if (zLJJIIZI) {
                return DeviceType.PAD_V;
            }
            return DeviceType.PAD_H;
        }
        if (FoldScreenUtils.LJFF()) {
            if (FoldScreenUtils.LIZIZ(C1621630sBy.LJI(), configuration) == 0) {
                return DeviceType.FOLD_FULL;
            }
            int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(C1621630sBy.LJJI(), C1621630sBy.LJIL());
            if (RangesKt___RangesKt.coerceAtLeast(C1621630sBy.LJJI(), C1621630sBy.LJIL()) != 0 && iCoerceAtMost / r0 > 0.75d) {
                return DeviceType.FOLD_FULL;
            }
        }
        return DeviceType.NORMAL_MOBILE;
    }

    @Override // X.InterfaceC21047617Hz
    public final boolean LIZ(boolean z, boolean z2, boolean z3) {
        int i;
        if (z3) {
            i = C1503405np.LIZ;
        } else {
            i = 0;
        }
        if (C1503405np.LIZIZ) {
            C671140QEb c671140QEb = C671140QEb.LIZ;
            c671140QEb.getClass();
            if ((!((Boolean) C671140QEb.LJ.getValue(c671140QEb, C671140QEb.LIZIZ[2])).booleanValue() || !z3 || C1503405np.LIZJ) && z2 && z && i == 0) {
                return true;
            }
        }
        return false;
    }
}
