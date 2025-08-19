package X;

import com.bytedance.android.ec.model.ECUrlModel;
import com.ss.android.ugc.aweme.base.model.UrlModel;

/* renamed from: X.0zI2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1894470zI2 {
    public static final /* synthetic */ int LIZ = 0;

    public static UrlModel LIZ(ECUrlModel eCUrlModel) {
        if (eCUrlModel == null) {
            return null;
        }
        UrlModel urlModel = new UrlModel();
        urlModel.setUri(eCUrlModel.getUri());
        urlModel.setUrlList(eCUrlModel.getUrlList());
        urlModel.setWidth(Integer.valueOf(eCUrlModel.getWidth()));
        urlModel.setHeight(Integer.valueOf(eCUrlModel.getHeight()));
        urlModel.setUrlKey(eCUrlModel.getUrlKey());
        urlModel.setSize(eCUrlModel.getSize());
        urlModel.setFileHash(eCUrlModel.getFileHash());
        return urlModel;
    }
}
