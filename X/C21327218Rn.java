package X;

import Y.ACallableS25S1100000_42;
import bolts.Task;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.qrcode.scanner.ImageScanHandler;
import com.ss.android.ugc.aweme.services.external.ability.IQRCodeScanner;
import com.ss.android.ugc.aweme.services.external.ability.qr.AVEnigma;
import com.ss.android.ugc.aweme.services.external.ability.qr.AVEnigmaResult;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.18Rn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21327218Rn implements IQRCodeScanner.OnEnigmaScanListener {
    public final /* synthetic */ ImageScanHandler LIZ;
    public final /* synthetic */ String LIZIZ;
    public final /* synthetic */ Function1<AbstractC20719615vj, Unit> LIZJ;
    public final /* synthetic */ IQRCodeScanner LIZLLL;

    @Override // com.ss.android.ugc.aweme.services.external.ability.IQRCodeScanner.OnEnigmaScanListener
    public final void onFail(int i) {
        CrashlyticsWrapper.log(5, "MediaQRCodeScanner", "explicit image scan failed.");
        if (this.LIZ.LIZLLL) {
            CrashlyticsWrapper.log(4, "MediaQRCodeScanner", "start implicit image scan");
            Task.callInBackground(new ACallableS25S1100000_42(this.LIZIZ, this.LIZ, this.LIZJ, 4));
        } else {
            this.LIZJ.invoke(C21327618Rr.LIZIZ(i, 4, this.LIZIZ, "scan failed!"));
        }
        this.LIZ.LIZJ(this.LIZLLL);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IQRCodeScanner.OnEnigmaScanListener
    public final void onSuccess(AVEnigmaResult aVEnigmaResult) {
        AVEnigma[] result;
        if (aVEnigmaResult != null && (result = aVEnigmaResult.getResult()) != null && result.length != 0) {
            Function1<AbstractC20719615vj, Unit> function1 = this.LIZJ;
            String str = this.LIZIZ;
            ImageScanHandler imageScanHandler = this.LIZ;
            IQRCodeScanner iQRCodeScanner = this.LIZLLL;
            CrashlyticsWrapper.log(4, "MediaQRCodeScanner", "image scan success with valid result");
            int type = aVEnigmaResult.getResult()[0].getType();
            String text = aVEnigmaResult.getResult()[0].getText();
            if (text == null) {
                text = "";
            }
            function1.invoke(new C20719515vi(0, type, str, text));
            imageScanHandler.LIZJ(iQRCodeScanner);
            return;
        }
        IQRCodeScanner iQRCodeScanner2 = this.LIZLLL;
        Function1<AbstractC20719615vj, Unit> function12 = this.LIZJ;
        String str2 = this.LIZIZ;
        ImageScanHandler imageScanHandler2 = this.LIZ;
        if (aVEnigmaResult != null) {
            CrashlyticsWrapper.log(4, "MediaQRCodeScanner", "image scan,receive zoom message");
            iQRCodeScanner2.zoomByRatio(aVEnigmaResult.zoomFactor);
        } else {
            CrashlyticsWrapper.log(5, "MediaQRCodeScanner", "image scan success with invalid result");
            function12.invoke(C21327618Rr.LIZIZ(0, 12, str2, "scan finish with illegal result"));
            imageScanHandler2.LIZJ(iQRCodeScanner2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C21327218Rn(ImageScanHandler imageScanHandler, String str, Function1<? super AbstractC20719615vj, Unit> function1, IQRCodeScanner iQRCodeScanner) {
        this.LIZ = imageScanHandler;
        this.LIZIZ = str;
        this.LIZJ = function1;
        this.LIZLLL = iQRCodeScanner;
    }
}
