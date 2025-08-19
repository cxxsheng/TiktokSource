package X;

import android.app.Activity;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.xr.fusion.AvCallPanelContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0x7y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class RunnableC1811350x7y implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ AvCallPanelContainer a;

    public RunnableC1811350x7y(AvCallPanelContainer avCallPanelContainer) {
        this.a = avCallPanelContainer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AvCallPanelContainer avCallPanelContainer = this.a;
        if (avCallPanelContainer.LJII == null && avCallPanelContainer.LJIIL().getVisibility() == 0) {
            float fLJII = C1822360xPj.LJII(-56);
            float fLJII2 = C1822360xPj.LJII(Float.valueOf(53.0f));
            AvCallPanelContainer avCallPanelContainer2 = this.a;
            Context context = avCallPanelContainer2.LIZ;
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            C0OA4 c0oa4 = new C0OA4((Activity) context);
            c0oa4.LJIIJJI = R.string.__res_0x7f11bb74;
            c0oa4.LIZLLL = true;
            c0oa4.LJ = true;
            c0oa4.LJIJ = true;
            c0oa4.LJII = 4000L;
            c0oa4.LJI = -12;
            c0oa4.LJFF = (int) fLJII;
            c0oa4.LIZIZ = fLJII2;
            avCallPanelContainer2.LJII = new C0OA2(c0oa4);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this.a.LJIIL(), new int[2]);
            AvCallPanelContainer avCallPanelContainer3 = this.a;
            C0OA2 c0oa2 = avCallPanelContainer3.LJII;
            if (c0oa2 != null) {
                c0oa2.LJI(avCallPanelContainer3.LJIIL(), 48, true);
            }
            C1812390x9e.LIZ.getClass();
            InterfaceC1815200xEB interfaceC1815200xEB = C1812390x9e.LIZIZ;
            if (interfaceC1815200xEB != null) {
                interfaceC1815200xEB.LIZ(Boolean.TRUE, "key_xr_show_switch_effect");
            }
        }
    }
}
