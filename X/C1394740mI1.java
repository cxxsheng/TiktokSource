package X;

import com.bytedance.android.live.effect.base.AdjustPercentBar;
import com.bytedance.qmi.handler.base.QmiHandler;

/* renamed from: X.0mI1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public class C1394740mI1 implements InterfaceC1394760mI3 {
    public final /* synthetic */ InterfaceC1394760mI3 LIZ;
    public final /* synthetic */ AdjustPercentBar LIZIZ;

    @Override // X.InterfaceC1394760mI3
    public final void LIZIZ() {
        this.LIZ.LIZIZ();
    }

    @Override // X.InterfaceC1394760mI3
    public final void LIZ(int i) {
        this.LIZ.LIZ(i);
    }

    @Override // X.InterfaceC1394760mI3
    public final void LIZLLL(int i) {
        AdjustPercentBar adjustPercentBar = this.LIZIZ;
        QmiHandler.removeCallbacks2(adjustPercentBar.V0, adjustPercentBar.b1);
        AdjustPercentBar adjustPercentBar2 = this.LIZIZ;
        if (adjustPercentBar2.L0 != null && i == adjustPercentBar2.f5756O) {
            adjustPercentBar2.V0.postDelayed(adjustPercentBar2.b1, 100L);
        }
        this.LIZ.LIZLLL(i);
    }

    public C1394740mI1(AdjustPercentBar adjustPercentBar, InterfaceC1394760mI3 interfaceC1394760mI3) {
        this.LIZIZ = adjustPercentBar;
        this.LIZ = interfaceC1394760mI3;
    }
}
