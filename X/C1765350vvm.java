package X;

import com.bytedance.creativex.camerakit.camera.session.recorder.impl.RecorderImpl;
import com.ss.android.ttve.model.VEFrame;
import com.ss.android.ugc.asve.scanner.IScanController;
import com.ss.android.ugc.aweme.services.external.ability.IQRCodeScanner;
import com.ss.android.ugc.effectmanager.DownloadableModelSupportResourceFinder;
import com.ss.android.ugc.effectmanager.algorithm.FetchResourcesListener;
import com.ss.android.vesdk.VERecorder;
import com.ss.android.vesdk.algorithm.VEBachObjectScanParam;
import com.ss.android.vesdk.algorithm.VEBachQRCodeParam;
import com.ss.android.vesdk.algorithm.VEScanResult;
import java.net.URI;
import java.util.List;

/* renamed from: X.0vvm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class C1765350vvm implements FetchResourcesListener {
    public final /* synthetic */ IQRCodeScanner.OnAutoScanListener LIZ;
    public final /* synthetic */ float LIZIZ;
    public final /* synthetic */ float LIZJ;
    public final /* synthetic */ C1765360vvn LIZLLL;

    @Override // com.ss.android.ugc.effectmanager.algorithm.FetchResourcesListener
    public final void onFailed(Exception exc) {
    }

    @Override // com.ss.android.ugc.effectmanager.algorithm.FetchResourcesListener
    public final void onSuccess() {
        RecorderImpl recorderImpl = this.LIZLLL.LIZ;
        if (recorderImpl == null) {
            return;
        }
        IScanController scanController = recorderImpl.getScanController();
        C698840RMp c698840RMp = new C698850RMq().LIZ;
        c698840RMp.LIZ = true;
        VEBachQRCodeParam.Builder builder = new VEBachQRCodeParam.Builder();
        builder.LIZ.LIZLLL = true;
        scanController.initScanAlgorithm(c698840RMp, builder.build());
        C1765360vvn c1765360vvn = this.LIZLLL;
        if (c1765360vvn.LJIIJ == null) {
            c1765360vvn.LJIIJ = new C1761670vpq();
            this.LIZLLL.LJIIJ.resultCallback = new VERecorder.VERecorderLensCallback() { // from class: X.0vvr
                @Override // com.ss.android.vesdk.VERecorder.VERecorderLensCallback
                public final void onError(int i, int i2, String str) {
                }

                @Override // com.ss.android.vesdk.VERecorder.VERecorderLensCallback
                public final void onInfo(int i, int i2, int i3, String str) {
                }

                @Override // com.ss.android.vesdk.VERecorder.VERecorderLensCallback
                public final void onSuccess(int i, float f, int i2) {
                    IQRCodeScanner.OnAutoScanListener onAutoScanListener = this.LIZ.LIZ;
                    if (onAutoScanListener != null) {
                        onAutoScanListener.onShakingDetect(i, f, i2);
                    }
                }
            };
        }
        C1765360vvn c1765360vvn2 = this.LIZLLL;
        c1765360vvn2.LJIILJJIL = scanController.addAlgorithm(c1765360vvn2.LJIIJ);
        C1765360vvn c1765360vvn3 = this.LIZLLL;
        if (c1765360vvn3.LJIIJJI == null) {
            c1765360vvn3.LJIIJJI = new C1761680vpr();
            this.LIZLLL.LJIIJJI.LIZ = URI.create(DownloadableModelSupportResourceFinder.findResourceUri(C2316521FfD.d.getAbsolutePath(), "lens_clarity")).getPath();
            this.LIZLLL.LJIIJJI.LIZIZ = C2268221DjV.LIZ().LIZ().getFileProvider().LJ("imageDefinition");
            C1761680vpr c1761680vpr = this.LIZLLL.LJIIJJI;
            c1761680vpr.LIZJ = 1;
            c1761680vpr.LJI = this.LIZIZ;
            c1761680vpr.resultCallback = new VERecorder.VERecorderLensCallback() { // from class: X.0vvt
                @Override // com.ss.android.vesdk.VERecorder.VERecorderLensCallback
                public final void onError(int i, int i2, String str) {
                }

                @Override // com.ss.android.vesdk.VERecorder.VERecorderLensCallback
                public final void onInfo(int i, int i2, int i3, String str) {
                }

                @Override // com.ss.android.vesdk.VERecorder.VERecorderLensCallback
                public final void onSuccess(int i, float f, int i2) {
                }
            };
        }
        C1765360vvn c1765360vvn4 = this.LIZLLL;
        c1765360vvn4.LJIILL = scanController.addAlgorithm(c1765360vvn4.LJIIJJI);
        C1765360vvn c1765360vvn5 = this.LIZLLL;
        if (c1765360vvn5.LJIIL == null) {
            c1765360vvn5.LJIIL = new VEBachObjectScanParam();
            this.LIZLLL.LJIIL.LJI = 0;
        }
        C1765360vvn c1765360vvn6 = this.LIZLLL;
        c1765360vvn6.LJIILLIIL = scanController.addAlgorithm(c1765360vvn6.LJIIL);
        final IQRCodeScanner.OnAutoScanListener onAutoScanListener = this.LIZ;
        final float f = this.LIZJ;
        scanController.setAlgorithmCallback(new IScanController.VEScanAlgorithmCallback() { // from class: X.0vs5
            @Override // com.ss.android.ugc.asve.scanner.IScanController.VEScanAlgorithmCallback
            public final void onResult(List list) {
                VEFrame vEFrame;
                IQRCodeScanner.OnAutoScanListener onAutoScanListener2 = onAutoScanListener;
                float f2 = f;
                if (onAutoScanListener2 != null && list != null && list.size() > 0) {
                    VEScanResult vEScanResult = (VEScanResult) list.get(0);
                    if (vEScanResult instanceof C1763050vs4) {
                        C1763050vs4 c1763050vs4 = (C1763050vs4) vEScanResult;
                        if (c1763050vs4.LIZ > f2 && (vEFrame = c1763050vs4.LIZIZ) != null) {
                            onAutoScanListener2.onObjectDetect(vEFrame.toBitmap());
                        }
                    }
                }
            }
        });
    }

    public C1765350vvm(C1765360vvn c1765360vvn, IQRCodeScanner.OnAutoScanListener onAutoScanListener, float f, float f2) {
        this.LIZLLL = c1765360vvn;
        this.LIZ = onAutoScanListener;
        this.LIZIZ = f;
        this.LIZJ = f2;
    }
}
