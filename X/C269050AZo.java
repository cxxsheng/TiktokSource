package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.ss.android.ugc.aweme.base.model.UrlModel;

/* renamed from: X.0AZo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C269050AZo {
    public static ImageModel LIZ(UrlModel urlModel) {
        ImageModel imageModel = new ImageModel();
        if (urlModel != null) {
            imageModel.width = urlModel.getWidth().intValue();
            imageModel.height = urlModel.getHeight().intValue();
            imageModel.setUri(urlModel.getUri());
            imageModel.setUrls(urlModel.getUrlList());
        }
        return imageModel;
    }
}
