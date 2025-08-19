package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.qrcode.api.QRCodeApi;
import com.ss.android.ugc.aweme.qrcode.model.QRCodeInfo;
import com.ss.android.ugc.aweme.share.ShareQrCodeManager;
import com.ss.android.ugc.aweme.share.config.QrCodeMessage;
import com.ss.android.ugc.aweme.share.config.QrCodeMessageV1;
import com.ss.android.ugc.aweme.share.config.QrCodeMessageV2;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15kf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20651015kf {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(ShareQrcodeConfig config, InterfaceC20650615kb listener) {
        QRCodeInfo qRCodeInfo;
        String shareScene;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(listener, "listener");
        ShareQrCodeManager shareQrCodeManager = ShareQrCodeManager.LIZ;
        QRCodeInfo qRCodeInfoLIZLLL = ShareQrCodeManager.LIZLLL(config.LIZJ);
        if (qRCodeInfoLIZLLL != null) {
            listener.LIZ(qRCodeInfoLIZLLL);
            return;
        }
        if (!shareQrCodeManager.LIZ(config.LIZJ, listener)) {
            return;
        }
        QRCodeInfo qRCodeInfo2 = config.LJI;
        if (qRCodeInfo2 != null && qRCodeInfo2.LJJLJ() != null) {
            shareQrCodeManager.LJIIJ(config.LIZJ, qRCodeInfo2);
            return;
        }
        QrCodeMessage qrCodeMessage = config.LIZJ;
        try {
            if (qrCodeMessage instanceof QrCodeMessageV2) {
                int i = config.LIZIZ;
                String objectId = qrCodeMessage.getObjectId();
                String strLIZIZ = C022I.LIZIZ(((QrCodeMessageV2) qrCodeMessage).getMetaParams());
                int qrCodeType = ((QrCodeMessageV2) qrCodeMessage).getQrCodeType();
                HashMap<String, String> activityInfo = ((QrCodeMessageV2) qrCodeMessage).getActivityInfo();
                String shareScene2 = ((QrCodeMessageV2) qrCodeMessage).getShareScene();
                if (shareScene2 != null && shareScene2.length() != 0) {
                    shareScene = ((QrCodeMessageV2) qrCodeMessage).getShareScene();
                } else {
                    shareScene = null;
                }
                qRCodeInfo = QRCodeApi.LIZIZ(i, objectId, qrCodeType, strLIZIZ, shareScene, activityInfo);
            } else {
                int i2 = config.LIZIZ;
                String objectId2 = qrCodeMessage.getObjectId();
                Intrinsics.checkNotNull(qrCodeMessage, "null cannot be cast to non-null type com.ss.android.ugc.aweme.share.config.QrCodeMessageV1");
                qRCodeInfo = QRCodeApi.LIZ(i2, objectId2, ((QrCodeMessageV1) qrCodeMessage).getEditionId());
            }
            Intrinsics.checkNotNull(qRCodeInfo);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.anc.sha.jsb4.eco38", "gqrcodi", "java/lang/Exception", ProfileManager.VERSION);
            qRCodeInfo = new QRCodeInfo();
        }
        config.LJI = qRCodeInfo;
        ShareQrCodeManager.LIZ.LJIIJ(qrCodeMessage, qRCodeInfo);
    }
}
