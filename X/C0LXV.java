package X;

import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.qrcode.data.AiQRCodeStruct;
import com.ss.android.ugc.aweme.qrcode.data.QRStyleModel;
import com.ss.android.ugc.aweme.qrcode.experiments.QRCodeTemplateConfig;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.0LXV, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LXV {
    public static QRStyleModel LIZ(AiQRCodeStruct aiQRCodeStruct) {
        String str;
        UrlModel qrImageBgModel;
        List<String> urlList;
        QRCodeTemplateConfig qRCodeTemplateConfig = new QRCodeTemplateConfig();
        if (aiQRCodeStruct == null || (qrImageBgModel = aiQRCodeStruct.getQrImageBgModel()) == null || (urlList = qrImageBgModel.getUrlList()) == null || (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList)) == null) {
            str = "";
        }
        qRCodeTemplateConfig.setTemplateImageUrl(str);
        qRCodeTemplateConfig.setTemplateContentMode(1);
        qRCodeTemplateConfig.setTemplateStartColor("");
        qRCodeTemplateConfig.setTemplateEndColor("");
        qRCodeTemplateConfig.setTemplateQRCodeColor("");
        qRCodeTemplateConfig.setTemplateTrackEvent("aigc");
        QRStyleModel qRStyleModel = new QRStyleModel("aigc");
        qRStyleModel.setAigcQR(aiQRCodeStruct);
        qRStyleModel.setTemplate(qRCodeTemplateConfig);
        return qRStyleModel;
    }
}
