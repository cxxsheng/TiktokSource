package X;

import android.hardware.SensorEvent;
import com.GlobalProxyLancet;
import com.bef.effectsdk.message.MessageCenter;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.medialib.model.EnigmaResult;
import com.ss.android.medialib.qr.PicScanner;
import com.ss.android.medialib.qr.ScanSettings;
import com.ss.android.ugc.asve.scanner.IScanController;
import com.ss.android.ugc.aweme.services.external.ability.IQRCodeScanner;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.vesdk.VERecorder;
import com.ss.android.vesdk.algorithm.IVEAlgorithmParam;
import com.ss.android.vesdk.algorithm.VEBachAlgorithmParam;
import com.ss.android.vesdk.algorithm.VEBaseAlgorithmParam;
import com.ss.android.vesdk.algorithm.VEScanResult;
import com.ss.android.vesdk.filterparam.VEEffectFilterParam;
import com.ss.android.vesdk.lens.VEBaseRecorderLensParams;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vqb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1762140vqb implements IScanController, MessageCenter.Listener {
    public final VERecorder a;
    public final InterfaceC1764460vuL b;
    public final Function0<Boolean> c;
    public InterfaceC1763420vsf d;
    public PicScanner e;
    public final TransmitHandler f;
    public final RunnableC1762400vr1 g;

    public final InterfaceC1763600vsx LJ() {
        InterfaceC1763600vsx recordScanControl = this.a.LIZIZ.getRecordScanControl();
        Intrinsics.checkNotNullExpressionValue(recordScanControl, "getRecordScanControl(...)");
        return recordScanControl;
    }

    @Override // com.ss.android.ugc.asve.scanner.IScanController
    public final void release() {
        PicScanner picScanner = this.e;
        if (picScanner != null) {
            picScanner.release();
        }
        MessageCenter.removeListener(this);
    }

    @Override // com.ss.android.ugc.asve.scanner.IScanController
    public final void removeAlgorithmCallback() {
        C1762130vqa c1762130vqa = (C1762130vqa) LJ();
        c1762130vqa.LIZJ.setScanListener(null, c1762130vqa.LJFF);
        C1762780vrd c1762780vrd = c1762130vqa.LJFF;
        synchronized (c1762780vrd) {
            ((LinkedList) c1762780vrd.LIZ).clear();
        }
    }

    @Override // com.ss.android.ugc.asve.scanner.IScanController
    public final void stop() {
        if (!this.b.LIZLLL()) {
            stopPicScan();
        }
        LIZ(false, 65536L);
    }

    @Override // com.ss.android.ugc.asve.scanner.IScanController
    public final void stopPicScan() {
        PicScanner picScanner = this.e;
        if (picScanner != null) {
            picScanner.stop();
        }
        QmiHandler.removeCallbacks2(this.f, this.g);
        this.e = null;
    }

    @Override // com.ss.android.ugc.asve.scanner.IScanController
    public final void LIZLLL(C21327718Rs c21327718Rs) {
        this.d = c21327718Rs;
    }

    @Override // com.ss.android.ugc.asve.scanner.IScanController
    public final void pauseEffectAudio(boolean z) {
        this.a.LIZIZ.pauseEffectAudio(z);
    }

    @Override // com.ss.android.ugc.asve.scanner.IScanController
    public final void onSensorChanged(SensorEvent sensorEvent) {
        ((C1762130vqa) LJ()).onSensorChanged(sensorEvent);
    }

    @Override // com.ss.android.ugc.asve.scanner.IScanController
    public final int removeTrackAlgorithm(int i) {
        return removeTrackAlgorithm(i);
    }

    @Override // com.ss.android.ugc.asve.scanner.IScanController
    public final int addAlgorithm(VEBaseAlgorithmParam algorithmParam) {
        Intrinsics.checkNotNullParameter(algorithmParam, "algorithmParam");
        if (((C1762130vqa) LJ()).LIZ(algorithmParam)) {
            return 0;
        }
        return -1;
    }

    @Override // com.ss.android.ugc.asve.scanner.IScanController
    public final void setAlgorithmCallback(final IScanController.VEScanAlgorithmCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        InterfaceC1763600vsx interfaceC1763600vsxLJ = LJ();
        C1762130vqa c1762130vqa = (C1762130vqa) interfaceC1763600vsxLJ;
        c1762130vqa.LIZJ.setScanListener(new InterfaceC1763130vsC() { // from class: X.0vrF
            public AsyncContext _async_context;

            @Override // X.InterfaceC1763130vsC
            public final void onResult(List<VEScanResult> list) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    callback.onResult(list);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }
        }, c1762130vqa.LJFF);
    }

    @Override // com.ss.android.ugc.asve.scanner.IScanController
    public final void processTouchEvent(float f, float f2) {
        this.a.LIZIZ.processTouchEvent(f, f2);
    }

    @Override // com.ss.android.ugc.asve.scanner.IScanController
    public final void LIZ(boolean z, long j) {
        MessageCenter.removeListener(this);
        MessageCenter.addListener(this);
        this.a.LIZIZ.enableScan(z, j);
    }

    @Override // com.ss.android.ugc.asve.scanner.IScanController
    public final int initScanAlgorithm(C698840RMp c698840RMp, VEBaseAlgorithmParam vEBaseAlgorithmParam) {
        ((C1762130vqa) LJ()).LJI = c698840RMp;
        return 0;
    }

    @Override // com.ss.android.ugc.asve.scanner.IScanController
    public final void resetQRDetectZoom(float f, boolean z) {
        ((C1762130vqa) LJ()).LIZJ.resetQRDetectZoom(f, z);
    }

    @Override // com.ss.android.ugc.asve.scanner.IScanController
    public final int removeAlgorithm(VEBaseAlgorithmParam vEBaseAlgorithmParam, int i) {
        C1762130vqa c1762130vqa = (C1762130vqa) LJ();
        if (vEBaseAlgorithmParam == null) {
            c1762130vqa.getClass();
            return -1;
        }
        ((ArrayList) c1762130vqa.LJ).remove(vEBaseAlgorithmParam);
        if (vEBaseAlgorithmParam.getUsage() == IVEAlgorithmParam.Usage.DEFAULT) {
            if (vEBaseAlgorithmParam.getAlgorithmType() == 11 || vEBaseAlgorithmParam.getAlgorithmType() == 12 || vEBaseAlgorithmParam.getAlgorithmType() == 13 || vEBaseAlgorithmParam.getAlgorithmType() == 16) {
                c1762130vqa.LIZJ.enableBachScan(false, (VEBachAlgorithmParam) vEBaseAlgorithmParam);
            } else {
                throw new IllegalArgumentException("Params is not supported now!");
            }
        } else {
            VEBaseRecorderLensParams vEBaseRecorderLensParams = (VEBaseRecorderLensParams) vEBaseAlgorithmParam;
            vEBaseRecorderLensParams.enable = false;
            if (vEBaseRecorderLensParams.algorithmFlag == 34) {
                c1762130vqa.LIZLLL.LJ(c1762130vqa.LIZIZ);
                c1762130vqa.LIZIZ = null;
                c1762130vqa.LIZ = null;
            }
            c1762130vqa.LIZJ.setLensParams(vEBaseRecorderLensParams, null);
        }
        if (!((ArrayList) c1762130vqa.LJ).isEmpty()) {
            return 0;
        }
        c1762130vqa.LIZJ.setRecordScanSettings(c1762130vqa.LJI, false);
        C1762780vrd c1762780vrd = c1762130vqa.LJFF;
        synchronized (c1762780vrd) {
            ((LinkedList) c1762780vrd.LIZ).clear();
        }
        return 0;
    }

    public C1762140vqb(VERecorder veRecorder, InterfaceC1764460vuL recorderContext, Function0<Boolean> interceptCallback) {
        Intrinsics.checkNotNullParameter(veRecorder, "veRecorder");
        Intrinsics.checkNotNullParameter(recorderContext, "recorderContext");
        Intrinsics.checkNotNullParameter(interceptCallback, "interceptCallback");
        this.a = veRecorder;
        this.b = recorderContext;
        this.c = interceptCallback;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "VEScanController_<init>_mainHandler");
        this.f = transmitHandler;
        this.g = new RunnableC1762400vr1(this);
    }

    @Override // com.ss.android.ugc.asve.scanner.IScanController
    public final void LIZIZ(String picPath, ScanSettings scanSettings, long j) {
        InterfaceC1763420vsf interfaceC1763420vsf;
        IQRCodeScanner.OnEnigmaScanListener onEnigmaScanListener;
        Intrinsics.checkNotNullParameter(picPath, "picPath");
        Intrinsics.checkNotNullParameter(scanSettings, "scanSettings");
        stopPicScan();
        if (this.e == null) {
            this.e = new PicScanner();
        }
        MessageCenter.removeListener(this);
        MessageCenter.addListener(this);
        PicScanner picScanner = this.e;
        if ((picScanner == null || picScanner.start(picPath, scanSettings) < 0) && (interfaceC1763420vsf = this.d) != null && (onEnigmaScanListener = ((C21327718Rs) interfaceC1763420vsf).LIZ.LIZIZ) != null) {
            onEnigmaScanListener.onFail(-2000);
        }
        RunnableC1762400vr1 runnableC1762400vr1 = this.g;
        runnableC1762400vr1.a = this.e;
        this.f.postDelayed(runnableC1762400vr1, j);
    }

    @Override // com.ss.android.ugc.asve.scanner.IScanController
    public final int LIZJ(float f, float f2, float f3, float f4) {
        MessageCenter.removeListener(this);
        MessageCenter.addListener(this);
        C1759780vmn c1759780vmn = new C1759780vmn();
        c1759780vmn.LIZ = f;
        c1759780vmn.LIZIZ = f2;
        c1759780vmn.LIZJ = f3;
        c1759780vmn.LIZLLL = f4;
        c1759780vmn.LJ = true;
        c1759780vmn.LJFF = 65536L;
        return addTrackAlgorithm(0, 0, c1759780vmn, 0, UserPublishActiveness.INVALID_VALUE);
    }

    @Override // com.bef.effectsdk.message.MessageCenter.Listener
    public final void onMessageReceived(int i, int i2, int i3, String str) {
        if (!this.c.invoke().booleanValue() && i == 24) {
            PicScanner picScanner = this.e;
            if (picScanner != null) {
                InterfaceC1763420vsf interfaceC1763420vsf = this.d;
                if (interfaceC1763420vsf != null) {
                    Intrinsics.checkNotNull(picScanner);
                    ((C21327718Rs) interfaceC1763420vsf).LIZ(picScanner.getEnigmaResult());
                    return;
                }
                return;
            }
            EnigmaResult enigmaResult = this.a.LIZIZ.getEnigmaResult();
            InterfaceC1763420vsf interfaceC1763420vsf2 = this.d;
            if (interfaceC1763420vsf2 == null) {
                return;
            }
            ((C21327718Rs) interfaceC1763420vsf2).LIZ(enigmaResult);
        }
    }

    @Override // com.ss.android.ugc.asve.scanner.IScanController
    public final void switchEffectWithTag(String strResPath, int i, int i2, String stickerTag) {
        Intrinsics.checkNotNullParameter(strResPath, "strResPath");
        Intrinsics.checkNotNullParameter(stickerTag, "stickerTag");
        VERecorder vERecorder = this.a;
        vERecorder.getClass();
        VEEffectFilterParam vEEffectFilterParam = new VEEffectFilterParam();
        vEEffectFilterParam.effectPath = strResPath;
        vEEffectFilterParam.stickerId = i;
        vEEffectFilterParam.reqId = i2;
        vEEffectFilterParam.stickerTag = stickerTag;
        vERecorder.LIZIZ.switchEffect(vEEffectFilterParam);
    }
}
