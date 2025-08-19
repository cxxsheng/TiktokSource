package X;

import com.GlobalProxyLancet;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lVE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1364490lVE implements InterfaceC1364530lVI {
    public final /* synthetic */ C1364480lVD LIZ;

    public C1364490lVE(C1364480lVD c1364480lVD) {
        this.LIZ = c1364480lVD;
    }

    @Override // X.InterfaceC1364530lVI
    public final void LIZ(final C1364510lVG attrs) {
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "MDImageVideoController$onCreateView$2$1_onAttributeCalculated");
        final C1364480lVD c1364480lVD = this.LIZ;
        transmitHandler.post(new Runnable() { // from class: X.0lVF
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1364480lVD c1364480lVD2 = c1364480lVD;
                SmartImageView smartImageView = c1364480lVD2.f;
                if (smartImageView != null) {
                    C1364510lVG c1364510lVG = attrs;
                    c1364480lVD2.LJIL(smartImageView, c1364510lVG.LJI);
                    smartImageView.setAlpha(c1364510lVG.LIZ);
                    smartImageView.setScaleX(c1364510lVG.LIZJ);
                    smartImageView.setScaleY(c1364510lVG.LIZJ);
                    smartImageView.setTranslationX(c1364510lVG.LJ);
                }
                C1364480lVD c1364480lVD3 = c1364480lVD;
                SmartImageView smartImageView2 = c1364480lVD3.g;
                if (smartImageView2 != null) {
                    C1364510lVG c1364510lVG2 = attrs;
                    c1364480lVD3.LJIL(smartImageView2, c1364510lVG2.LJII);
                    smartImageView2.setAlpha(c1364510lVG2.LIZIZ);
                    smartImageView2.setScaleX(c1364510lVG2.LIZLLL);
                    smartImageView2.setScaleY(c1364510lVG2.LIZLLL);
                    smartImageView2.setTranslationY(c1364510lVG2.LJFF);
                }
            }
        });
    }
}
