package X;

import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.poi.model.PoiImageUrlModel;
import java.util.List;

/* renamed from: X.08hJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2227408hJ {
    public static final UrlModel LIZ(PoiImageUrlModel poiImageUrlModel) {
        String uri;
        UrlModel urlModel = new UrlModel();
        List<String> urlList = null;
        if (poiImageUrlModel != null) {
            uri = poiImageUrlModel.getUri();
        } else {
            uri = null;
        }
        urlModel.setUri(uri);
        if (poiImageUrlModel != null) {
            urlList = poiImageUrlModel.getUrlList();
        }
        urlModel.setUrlList(urlList);
        return urlModel;
    }
}
