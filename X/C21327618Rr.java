package X;

import com.ss.android.ugc.aweme.qrcode.experiment.ScanCodeSettings;
import com.ss.android.ugc.aweme.qrcode.scanner.MediaScanConfigure;
import com.ss.android.ugc.aweme.qrcode.scanner.VideoScanStrategy;
import com.ss.android.ugc.aweme.services.external.ability.qr.AVEnigma;
import com.ss.android.ugc.aweme.services.external.ability.qr.AVEnigmaResult;
import com.ss.android.ugc.aweme.services.external.ability.qr.AVScanSettings;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18Rr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21327618Rr {
    public static final C21327418Rp LIZLLL(MediaScanConfigure mediaScanConfigure) {
        C21327518Rq c21327518Rq = new C21327518Rq();
        C21327818Rt c21327818RtLIZ = ScanCodeSettings.LIZ();
        c21327518Rq.LIZIZ = !c21327818RtLIZ.LIZLLL();
        c21327518Rq.LIZ = c21327818RtLIZ.LIZJ();
        return LIZJ(mediaScanConfigure, c21327518Rq);
    }

    public static final AVEnigmaResult LIZ(int i, String result) {
        Intrinsics.checkNotNullParameter(result, "result");
        AVEnigmaResult aVEnigmaResult = new AVEnigmaResult();
        AVEnigma aVEnigma = new AVEnigma();
        aVEnigma.setText(result);
        aVEnigma.setType(i);
        aVEnigmaResult.setResult(new AVEnigma[]{aVEnigma});
        return aVEnigmaResult;
    }

    public static final C21327418Rp LIZJ(MediaScanConfigure mediaScanConfigure, C21327518Rq mediaScanParam) {
        C21327418Rp c21327418Rp;
        VideoScanStrategy videoScanStrategy;
        Intrinsics.checkNotNullParameter(mediaScanParam, "mediaScanParam");
        if (mediaScanConfigure != null) {
            c21327418Rp = new C21327418Rp(mediaScanConfigure, 6);
        } else {
            C20717115vK c20717115vKLIZ = C20717015vJ.LIZ();
            Intrinsics.checkNotNullParameter(c20717115vKLIZ, "<this>");
            int iLJFF = C20717015vJ.LIZ().LJFF();
            if (C20717015vJ.LIZ().LIZ()) {
                videoScanStrategy = VideoScanStrategy.BothCodeScan;
            } else {
                videoScanStrategy = VideoScanStrategy.ExplicitCodeScan;
            }
            c21327418Rp = new C21327418Rp(new MediaScanConfigure(iLJFF, videoScanStrategy, C20717015vJ.LIZ().LIZJ(), c20717115vKLIZ.LJII(), c20717115vKLIZ.LJI(), c20717115vKLIZ.LIZIZ()), 6);
        }
        if (mediaScanParam.LIZIZ) {
            AVScanSettings aVScanSettings = c21327418Rp.LIZIZ;
            aVScanSettings.width = -1;
            aVScanSettings.height = -1;
        }
        c21327418Rp.LIZJ = mediaScanParam;
        return c21327418Rp;
    }

    public static C20719715vk LIZIZ(int i, int i2, String filePath, String message) {
        int i3;
        if ((i2 & 2) != 0) {
            message = "";
        }
        if ((i2 & 4) != 0) {
            i3 = -1;
        } else {
            i3 = 0;
        }
        if ((i2 & 8) != 0) {
            i = -1;
        }
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(message, "message");
        return new C20719715vk(i3, i, filePath, message);
    }
}
