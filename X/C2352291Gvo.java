package X;

import androidx.fragment.app.FragmentTransaction;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.android.livesdkapi.depend.model.broadcast.ILiveCoreExtraCameraListener;
import com.bytedance.android.livesdkapi.depend.model.broadcast.ILivePreviewContainer;
import com.bytedance.android.livesdkapi.service.IBaseBroadcastService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.port.in.live.LiveCoreRenderListener;
import com.ss.android.ugc.aweme.services.recording.IRecordingOperationPanel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.videoshop.utils.GlobalHandler;
import java.util.Map;

/* renamed from: X.1Gvo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public class C2352291Gvo extends C638280Otz {
    public final /* synthetic */ C2352281Gvn a;

    @Override // X.C638280Otz, X.InterfaceC1445130nbI
    public final void MI(Map<String, String> map) {
    }

    @Override // X.C638280Otz, X.InterfaceC1445130nbI
    public final void onCloseButtonClick() {
    }

    @Override // X.C638280Otz, X.InterfaceC1445130nbI
    public final boolean Te() {
        return this.a.k;
    }

    @Override // X.C638280Otz, X.InterfaceC1445130nbI
    public final InterfaceC1449330ni4 s1() {
        ILiveCoreExtraCameraListener.ExtraCameraListener extraCameraListener = this.a.f4935m;
        if (extraCameraListener == null) {
            return null;
        }
        return extraCameraListener.LIZIZ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.1Gvu] */
    @Override // X.C638280Otz, X.InterfaceC1445130nbI
    public final void T() {
        C2352281Gvn c2352281Gvn = this.a;
        if (c2352281Gvn.n != null && !c2352281Gvn.l && C912920Zkt.LJI.LIZ().booleanValue()) {
            C2352281Gvn c2352281Gvn2 = this.a;
            if (c2352281Gvn2.h) {
                c2352281Gvn2.l = true;
                c2352281Gvn2.n.LJFF(new InterfaceC703830RcQ() { // from class: X.1Gvu
                    @Override // X.InterfaceC703830RcQ
                    public final void onError() {
                    }

                    @Override // X.InterfaceC703830RcQ
                    public final void LIZ(final float f, final int i) {
                        if (this.LIZ.a.k) {
                            GlobalHandler.getMainHandler().post(new Runnable() { // from class: X.0jty
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    IBaseBroadcastService iBaseBroadcastService = (IBaseBroadcastService) C912940Zkv.LIZLLL(IBaseBroadcastService.class);
                                    if (iBaseBroadcastService != null) {
                                        iBaseBroadcastService.cameraDirtyDetect(f, i);
                                    }
                                }
                            });
                        }
                    }
                });
            }
        }
    }

    @Override // X.C638280Otz, X.InterfaceC1445130nbI
    public final void Q1() {
        IRecordingOperationPanel iRecordingOperationPanel = this.a.b;
        if (iRecordingOperationPanel != null) {
            FragmentTransaction fragmentTransactionBeginTransaction = iRecordingOperationPanel.fragmentManager().beginTransaction();
            InterfaceC1453760npD interfaceC1453760npD = this.a.f;
            if (interfaceC1453760npD != null && interfaceC1453760npD.getFragment() != null && fragmentTransactionBeginTransaction != null) {
                fragmentTransactionBeginTransaction.remove(this.a.f.getFragment());
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            }
            C2352281Gvn c2352281Gvn = this.a;
            ILivePreviewContainer iLivePreviewContainer = c2352281Gvn.d;
            if (iLivePreviewContainer != null) {
                c2352281Gvn.f = iLivePreviewContainer.M8(true);
                C2352281Gvn c2352281Gvn2 = this.a;
                c2352281Gvn2.f.L2(c2352281Gvn2.q);
                C2352281Gvn c2352281Gvn3 = this.a;
                c2352281Gvn3.f.U1(c2352281Gvn3.p);
                FragmentTransaction fragmentTransactionBeginTransaction2 = this.a.b.fragmentManager().beginTransaction();
                fragmentTransactionBeginTransaction2.add(R.id.o2n, this.a.f.getFragment());
                fragmentTransactionBeginTransaction2.commitAllowingStateLoss();
            }
        }
    }

    public C2352291Gvo(C2352281Gvn c2352281Gvn) {
        this.a = c2352281Gvn;
    }

    @Override // X.C638280Otz, X.InterfaceC1445130nbI
    public final void dt(Sticker sticker, String str) {
        if ((this.a.n != null && sticker.getId() == 0) || sticker.getEnableRhythm()) {
            this.a.n.LJI();
        }
    }

    @Override // X.C638280Otz, X.InterfaceC1445130nbI
    public final void qF(Sticker sticker, String str) {
        if (this.a.n != null) {
            if (sticker.getEnableRhythm()) {
                LiveCoreRenderListener liveCoreRenderListener = this.a.n;
                sticker.getRhythmParam();
                liveCoreRenderListener.LJ();
                return;
            }
            this.a.n.LJI();
        }
    }
}
