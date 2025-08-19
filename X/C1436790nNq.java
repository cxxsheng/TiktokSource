package X;

import android.widget.ImageView;
import com.bytedance.android.live.effect.base.AdjustPercentBar;
import com.bytedance.android.live.effect.base.BeautifyAdjustPercentBar;

/* renamed from: X.0nNq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1436790nNq implements InterfaceC1394760mI3 {
    public final /* synthetic */ BeautifyAdjustPercentBar LIZ;

    @Override // X.InterfaceC1394760mI3
    public final void LIZ(int i) {
    }

    @Override // X.InterfaceC1394760mI3
    public final void LIZIZ() {
    }

    public C1436790nNq(BeautifyAdjustPercentBar beautifyAdjustPercentBar) {
        this.LIZ = beautifyAdjustPercentBar;
    }

    @Override // X.InterfaceC1394760mI3
    public final void LIZLLL(int i) {
        int maxPercent;
        int minPercent;
        boolean z;
        ImageView minusIcon = this.LIZ.getMinusIcon();
        boolean z2 = true;
        if (minusIcon != null) {
            AdjustPercentBar adjustPercentBar = this.LIZ.getAdjustPercentBar();
            if (adjustPercentBar != null) {
                minPercent = adjustPercentBar.getMinPercent();
            } else {
                minPercent = 0;
            }
            if (i > minPercent) {
                z = true;
            } else {
                z = false;
            }
            minusIcon.setEnabled(z);
        }
        ImageView plusIcon = this.LIZ.getPlusIcon();
        if (plusIcon != null) {
            AdjustPercentBar adjustPercentBar2 = this.LIZ.getAdjustPercentBar();
            if (adjustPercentBar2 != null) {
                maxPercent = adjustPercentBar2.getMaxPercent();
            } else {
                maxPercent = 0;
            }
            if (i >= maxPercent) {
                z2 = false;
            }
            plusIcon.setEnabled(z2);
        }
    }
}
