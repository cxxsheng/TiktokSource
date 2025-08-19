package X;

import Y.ARunnableS45S1200000_46;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.feed.detail_page_panel.pause.view.DetailPagePausePanelLayout;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0hzp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1229700hzp extends AbstractC2206101BFt {
    public final DetailPagePausePanelLayout LJFF;
    public C1229690hzo LJI;
    public final TransmitHandler LJII;

    @Override // X.AbstractC2206101BFt
    public final void LJ() {
        QmiHandler.removeCallbacksAndMessages2(this.LJII, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1229700hzp(DetailPagePausePanelLayout panelLayout) {
        super(panelLayout);
        Intrinsics.checkNotNullParameter(panelLayout, "panelLayout");
        this.LJFF = panelLayout;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "DPPPausePanelLayoutDetector_<init>_uiHandler");
        this.LJII = transmitHandler;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0hyn, X.0hzo, java.lang.Object] */
    @Override // X.AbstractC2206101BFt
    public final void LIZJ(final ARunnableS45S1200000_46 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        final Ref.IntRef intRef = new Ref.IntRef();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (this.LJI == null) {
            ?? r1 = new InterfaceC1229060hyn() { // from class: X.0hzo
                @Override // X.InterfaceC1229060hyn
                public final void LIZ(int i) {
                    if (intRef.element != i) {
                        callback.run();
                        intRef.element = i;
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.InterfaceC1229060hyn
                public final void LIZIZ(DetailPagePausePanelLayout.DetailPagePausePanelState state) {
                    Intrinsics.checkNotNullParameter(state, "state");
                    if (objectRef.element != state) {
                        callback.run();
                        objectRef.element = state;
                    }
                    if (objectRef.element == DetailPagePausePanelLayout.DetailPagePausePanelState.STATE_EXPANDED) {
                        TransmitHandler transmitHandler = this.LJII;
                        final Runnable runnable = callback;
                        transmitHandler.postDelayed(new Runnable() { // from class: X.0hzq
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                runnable.run();
                            }
                        }, 200L);
                    }
                }
            };
            this.LJI = r1;
            DetailPagePausePanelLayout detailPagePausePanelLayout = this.LJFF;
            Intrinsics.checkNotNull(r1);
            detailPagePausePanelLayout.LIZ(r1);
        }
    }
}
