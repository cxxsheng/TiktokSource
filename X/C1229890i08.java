package X;

import Y.ARunnableS45S1200000_46;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.feed.detail_page_panel.ui.DetailPagePanelLayout;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0i08, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1229890i08 extends AbstractC2206101BFt {
    public final DetailPagePanelLayout LJFF;
    public C1229910i0A LJI;
    public final TransmitHandler LJII;

    @Override // X.AbstractC2206101BFt
    public final void LJ() {
        C1229910i0A c1229910i0A = this.LJI;
        if (c1229910i0A != null) {
            this.LJFF.LJIIJJI(c1229910i0A);
            this.LJI = null;
        }
        QmiHandler.removeCallbacksAndMessages2(this.LJII, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1229890i08(DetailPagePanelLayout detailPagePanelLayout) {
        super(detailPagePanelLayout);
        Intrinsics.checkNotNullParameter(detailPagePanelLayout, "detailPagePanelLayout");
        this.LJFF = detailPagePanelLayout;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "DetailPagePanelLongVideoLayoutDetector_<init>_uiHandler");
        this.LJII = transmitHandler;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0hwI, X.0i0A] */
    @Override // X.AbstractC2206101BFt
    public final void LIZJ(final ARunnableS45S1200000_46 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        final Ref.FloatRef floatRef = new Ref.FloatRef();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? r1 = new InterfaceC1227510hwI() { // from class: X.0i0A
            @Override // X.InterfaceC1227510hwI
            public final void LIZ(int i) {
            }

            @Override // X.InterfaceC1227510hwI
            public final void LIZLLL(float f) {
                if (floatRef.element != f) {
                    callback.run();
                    floatRef.element = f;
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC1227510hwI
            public final void LIZIZ(DetailPagePanelLayout.DetailPagePanelState state) {
                Intrinsics.checkNotNullParameter(state, "state");
                if (objectRef.element != state) {
                    callback.run();
                    objectRef.element = state;
                }
                if (objectRef.element == DetailPagePanelLayout.DetailPagePanelState.STATE_EXPANDED) {
                    TransmitHandler transmitHandler = this.LJII;
                    final Runnable runnable = callback;
                    transmitHandler.postDelayed(new Runnable() { // from class: X.0i0E
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            runnable.run();
                        }
                    }, 200L);
                }
            }
        };
        this.LJFF.LIZ(r1);
        this.LJI = r1;
    }
}
