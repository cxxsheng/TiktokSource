package X;

import Y.AObjectS141S0100000_1;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.ss.android.ugc.campaign.float_pendant.FloatViewLayout;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04Co, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1101904Co implements InterfaceC1130540fPt {
    public final FloatViewLayout LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public C04CP LIZLLL;

    @Override // X.InterfaceC1130540fPt
    public final void LIZ() {
        if (this.LIZLLL != null && this.LIZIZ) {
            if (this.LIZ.getY() < r1.getBottom()) {
                if (!this.LIZJ) {
                    this.LIZJ = true;
                    InterfaceC1102104Cq listener = this.LIZ.getListener();
                    if (listener != null) {
                        listener.LJII(this.LIZ);
                        return;
                    }
                    return;
                }
                return;
            }
            if (!this.LIZJ) {
                return;
            }
            this.LIZJ = false;
            InterfaceC1102104Cq listener2 = this.LIZ.getListener();
            if (listener2 == null) {
                return;
            }
            listener2.LJIIJJI(this.LIZ);
        }
    }

    @Override // X.InterfaceC1130540fPt
    public final void LIZIZ() {
        int bottom;
        ViewGroup viewGroup;
        if (this.LIZIZ) {
            C04CP c04cp = this.LIZLLL;
            if (c04cp != null) {
                ViewParent parent = this.LIZ.getParent();
                if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, c04cp);
                }
            }
            C04CP c04cp2 = this.LIZLLL;
            if (c04cp2 != null) {
                bottom = c04cp2.getBottom();
            } else {
                bottom = 0;
            }
            if (this.LIZ.getY() < bottom) {
                CampaignLogger.INSTANCE.i("FloatViewLayout", "onRecycle");
                InterfaceC1102104Cq listener = this.LIZ.getListener();
                if (listener != null) {
                    listener.LJIILLIIL(this.LIZ);
                }
            }
        }
    }

    public C1101904Co(FloatViewLayout layout) {
        Intrinsics.checkNotNullParameter(layout, "layout");
        this.LIZ = layout;
        layout.getMState().observeForever(new AObjectS141S0100000_1(this, 80));
    }
}
