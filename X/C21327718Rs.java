package X;

import com.ss.android.medialib.model.Enigma;
import com.ss.android.medialib.model.EnigmaResult;
import com.ss.android.medialib.model.TdPoint;
import com.ss.android.ugc.aweme.services.external.ability.IQRCodeScanner;
import com.ss.android.ugc.aweme.services.external.ability.qr.AVEnigma;
import com.ss.android.ugc.aweme.services.external.ability.qr.AVEnigmaResult;
import com.ss.android.ugc.aweme.services.external.ability.qr.AVTdPoint;

/* renamed from: X.18Rs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public class C21327718Rs implements InterfaceC1763420vsf {
    public final /* synthetic */ C1765360vvn LIZ;

    public C21327718Rs(C1765360vvn c1765360vvn) {
        this.LIZ = c1765360vvn;
    }

    public final void LIZ(EnigmaResult enigmaResult) {
        AVTdPoint[] aVTdPointArr;
        IQRCodeScanner.OnEnigmaScanListener onEnigmaScanListener = this.LIZ.LIZIZ;
        if (onEnigmaScanListener != null) {
            AVEnigmaResult aVEnigmaResult = null;
            if (enigmaResult != null) {
                AVEnigmaResult aVEnigmaResult2 = new AVEnigmaResult();
                aVEnigmaResult2.zoomFactor = enigmaResult.zoomFactor;
                Enigma[] result = enigmaResult.getResult();
                if (result != null) {
                    AVEnigma[] aVEnigmaArr = new AVEnigma[result.length];
                    for (int i = 0; i < result.length; i++) {
                        AVEnigma aVEnigma = new AVEnigma();
                        aVEnigma.setText(result[i].getText());
                        aVEnigma.setType(result[i].getType());
                        TdPoint[] points = result[i].getPoints();
                        if (points == null) {
                            aVTdPointArr = null;
                        } else {
                            aVTdPointArr = new AVTdPoint[points.length];
                            for (int i2 = 0; i2 < points.length; i2++) {
                                AVTdPoint aVTdPoint = new AVTdPoint();
                                aVTdPoint.setX(points[i2].getX());
                                aVTdPoint.setY(points[i2].getY());
                                aVTdPointArr[i2] = aVTdPoint;
                            }
                        }
                        aVEnigma.setPoints(aVTdPointArr);
                        aVEnigmaArr[i] = aVEnigma;
                    }
                    aVEnigmaResult2.setResult(aVEnigmaArr);
                }
                aVEnigmaResult = aVEnigmaResult2;
            }
            onEnigmaScanListener.onSuccess(aVEnigmaResult);
        }
    }
}
