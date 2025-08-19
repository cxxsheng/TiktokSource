package X;

import android.content.Intent;
import com.ss.android.ugc.aweme.qrcode.view.ScanQRCodeActivityV2;
import com.ss.android.ugc.aweme.services.external.ability.IQRCodeScanner;
import com.ss.android.ugc.aweme.services.external.ability.qr.AVEnigma;
import com.ss.android.ugc.aweme.services.external.ability.qr.AVEnigmaResult;

/* renamed from: X.1HKf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public class C2360141HKf implements IQRCodeScanner.OnEnigmaScanListener {
    public final /* synthetic */ ScanQRCodeActivityV2 LIZ;

    public C2360141HKf(ScanQRCodeActivityV2 scanQRCodeActivityV2) {
        this.LIZ = scanQRCodeActivityV2;
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IQRCodeScanner.OnEnigmaScanListener
    public final void onFail(int i) {
        IQRCodeScanner iQRCodeScanner;
        InterfaceC2360561HLv interfaceC2360561HLv;
        this.LIZ.LLLJL();
        ScanQRCodeActivityV2 scanQRCodeActivityV2 = this.LIZ;
        if (scanQRCodeActivityV2.r && (interfaceC2360561HLv = scanQRCodeActivityV2.i) != null) {
            interfaceC2360561HLv.LJ(i, scanQRCodeActivityV2.l);
        }
        ScanQRCodeActivityV2 scanQRCodeActivityV22 = this.LIZ;
        if (scanQRCodeActivityV22.l && (iQRCodeScanner = scanQRCodeActivityV22.h) != null) {
            iQRCodeScanner.stopPicScan();
        }
        this.LIZ.l = false;
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IQRCodeScanner.OnEnigmaScanListener
    public final void onSuccess(AVEnigmaResult aVEnigmaResult) {
        String str;
        String text;
        ScanQRCodeActivityV2 scanQRCodeActivityV2 = this.LIZ;
        if (scanQRCodeActivityV2.r && !scanQRCodeActivityV2.p && scanQRCodeActivityV2.i != null && aVEnigmaResult != null) {
            if (aVEnigmaResult.getResult() != null && aVEnigmaResult.getResult().length > 0) {
                String strLIZ = C1HKV.LIZ();
                int iLIZJ = C1HKV.LIZJ();
                if (this.LIZ.l) {
                    str = "gallery";
                } else {
                    str = "camera";
                }
                C14L8.LIZJ(iLIZJ, strLIZ, str);
                C1HKV.LIZLLL(true);
                this.LIZ.p = true;
                AVEnigma[] result = aVEnigmaResult.getResult();
                ScanQRCodeActivityV2 scanQRCodeActivityV22 = this.LIZ;
                if (scanQRCodeActivityV22.f) {
                    Intent intent = new Intent();
                    intent.putExtra("scan_code_result", result[0].getText());
                    intent.putExtra("scan_code_type", result[0].getType());
                    this.LIZ.setResult(-1, intent);
                    this.LIZ.finish();
                    return;
                }
                InterfaceC2360561HLv interfaceC2360561HLv = scanQRCodeActivityV22.i;
                boolean z = scanQRCodeActivityV22.l;
                int type = result[0].getType();
                if (result[0].getText() == null) {
                    text = "";
                } else {
                    text = result[0].getText();
                }
                interfaceC2360561HLv.LIZJ(type, this.LIZ.e, text, "scan", z);
            } else {
                IQRCodeScanner iQRCodeScanner = this.LIZ.h;
                if (iQRCodeScanner != null) {
                    iQRCodeScanner.zoomByRatio(aVEnigmaResult.zoomFactor);
                }
            }
        }
        this.LIZ.l = false;
    }
}
