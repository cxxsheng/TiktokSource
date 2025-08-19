package X;

import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0mUS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1402450mUS {
    public static final /* synthetic */ int LIZ = 0;

    public static ImageUrlStruct LIZ(UrlModel urlModel) {
        String uri;
        List<String> urlList;
        int iIntValue;
        Integer height;
        Integer width;
        ImageUrlStruct imageUrlStruct = new ImageUrlStruct();
        List<String> downUrlList = null;
        if (urlModel != null) {
            uri = urlModel.getUri();
        } else {
            uri = null;
        }
        imageUrlStruct.uri = uri;
        if (urlModel != null) {
            urlList = urlModel.getUrlList();
        } else {
            urlList = null;
        }
        imageUrlStruct.urlList = urlList;
        int iIntValue2 = 0;
        if (urlModel != null && (width = urlModel.getWidth()) != null) {
            iIntValue = width.intValue();
        } else {
            iIntValue = 0;
        }
        imageUrlStruct.width = iIntValue;
        if (urlModel != null && (height = urlModel.getHeight()) != null) {
            iIntValue2 = height.intValue();
        }
        imageUrlStruct.height = iIntValue2;
        if (urlModel != null) {
            downUrlList = urlModel.getDownUrlList();
        }
        imageUrlStruct.downloadUrlList = downUrlList;
        imageUrlStruct.maskUrlList = CollectionsKt__CollectionsKt.emptyList();
        return imageUrlStruct;
    }
}
