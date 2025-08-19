package X;

import android.os.SystemClock;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.power.powersave.PowerSavingMode;

/* renamed from: X.13Ln, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public class C20037613Ln extends AbstractC20036713Le {
    public long LIZIZ = -1;
    public final /* synthetic */ PowerSavingMode LIZJ;

    @Override // X.AbstractC20036713Le
    public final String LIZIZ() {
        return "session";
    }

    @Override // X.AbstractC20036713Le
    public final int LIZ() {
        if (C13LX.LJIILJJIL == -2) {
            C13LX.LJIILJJIL = ABManager.getInstance().getIntValue(true, "low_power_session_keep_on", 31744, 0);
        }
        if (C13LX.LJIILJJIL == 1) {
            long j = this.LIZJ.LJI;
            if (j > 0) {
                long j2 = this.LIZIZ;
                if (j2 == -1 || j2 < j) {
                    return 1;
                }
            }
        }
        return 0;
    }

    public C20037613Ln(PowerSavingMode powerSavingMode) {
        this.LIZJ = powerSavingMode;
        if (C13LX.LJIILJJIL == -2) {
            C13LX.LJIILJJIL = ABManager.getInstance().getIntValue(true, "low_power_session_keep_on", 31744, 0);
        }
        if (C13LX.LJIILJJIL == 1) {
            C20152713mU.LJI().LJIIIIZZ(new InterfaceC20037813Lp() { // from class: X.13Lm
                @Override // X.InterfaceC20037813Lp
                public final void LIZJ(String str, String str2) {
                    if ("background".equals(str2)) {
                        this.a.LIZIZ = SystemClock.elapsedRealtime();
                        C20037613Ln c20037613Ln = this.a;
                        PowerSavingMode powerSavingMode2 = c20037613Ln.LIZJ;
                        long j = powerSavingMode2.LJI;
                        if (j > 0 && c20037613Ln.LIZIZ > j && PowerSavingMode.LJIILJJIL > 0) {
                            powerSavingMode2.LJFF();
                        }
                    }
                }
            });
        }
    }
}
