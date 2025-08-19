package X;

import com.ss.android.ugc.aweme.qrcode.QRCodeParams;

/* renamed from: X.15sj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public class C20701015sj {
    public final QRCodeParams LIZ = new QRCodeParams();

    public final void LIZIZ(String str, String str2) {
        QRCodeParams qRCodeParams = this.LIZ;
        qRCodeParams.type = 4;
        qRCodeParams.objectId = str;
        qRCodeParams.isHashTag = false;
        qRCodeParams.hashTagName = "";
        qRCodeParams.enterFrom = str2;
    }

    public final void LIZ(String str, String str2, boolean z) {
        QRCodeParams qRCodeParams = this.LIZ;
        qRCodeParams.title = str;
        qRCodeParams.describe = str2;
        qRCodeParams.isEnterpriseUser = z;
    }
}
