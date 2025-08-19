package Y;

import X.C1450660nkD;
import X.C1479660oUz;
import X.C270180Abd;
import X.InterfaceC316780CNd;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.utility.ServiceManager;

/* loaded from: classes25.dex */
public class ARunnableS19S0110000_30 implements Runnable {
    public final int $t;
    public Object l0;
    public boolean z1;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$0(ARunnableS19S0110000_30 aRunnableS19S0110000_30) {
        int i;
        C1450660nkD c1450660nkD = (C1450660nkD) aRunnableS19S0110000_30.l0;
        boolean z = aRunnableS19S0110000_30.z1;
        c1450660nkD.getClass();
        if (C270180Abd.LIZ(((ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class)).getControlServiceExternal().LIZJ(), 4)) {
            InterfaceC316780CNd multiDataHolderExternal = ((ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class)).getMultiDataHolderExternal();
            if (!c1450660nkD.c && multiDataHolderExternal.getChannelId() != 0 && !((Boolean) c1450660nkD.h.get("cmd_what_is_single_view_mode", (String) Boolean.FALSE)).booleanValue() && c1450660nkD.f3345m != null) {
                C1479660oUz c1479660oUzBc = ((ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class)).getPkServiceExternal().Bc();
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) c1450660nkD.f3345m.getLayoutParams();
                if (z) {
                    i = c1479660oUzBc.LIZJ - (c1479660oUzBc.LIZIZ / 2);
                } else {
                    i = c1479660oUzBc.LIZJ;
                }
                layoutParams.height = i;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1450660nkD.f3345m, layoutParams);
            }
        }
    }

    public static final void run$1(ARunnableS19S0110000_30 aRunnableS19S0110000_30) {
        int i;
        C1450660nkD c1450660nkD = (C1450660nkD) aRunnableS19S0110000_30.l0;
        boolean z = aRunnableS19S0110000_30.z1;
        c1450660nkD.getClass();
        InterfaceC316780CNd multiDataHolderExternal = ((ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class)).getMultiDataHolderExternal();
        if (!c1450660nkD.c && c1450660nkD.f != null && multiDataHolderExternal.getChannelId() != 0) {
            C1479660oUz c1479660oUzBc = ((ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class)).getPkServiceExternal().Bc();
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) c1450660nkD.f.getLayoutParams();
            if (z) {
                i = c1479660oUzBc.LIZJ - (c1479660oUzBc.LIZIZ / 2);
            } else {
                i = c1479660oUzBc.LIZJ;
            }
            layoutParams.height = i;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1450660nkD.f, layoutParams);
        }
    }

    public ARunnableS19S0110000_30(C1450660nkD c1450660nkD, boolean z, int i) {
        this.$t = i;
        this.l0 = c1450660nkD;
        this.z1 = z;
    }
}
