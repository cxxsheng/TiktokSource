package X;

import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.lvideo.theater.newui.model.EntTheaterSkinConfig;
import java.util.List;

/* renamed from: X.09HX, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09HX {
    public static final boolean LIZ(EntTheaterSkinConfig entTheaterSkinConfig) {
        UrlModel topBgImg;
        List<String> urlList;
        if (entTheaterSkinConfig != null && (topBgImg = entTheaterSkinConfig.getTopBgImg()) != null && (urlList = topBgImg.getUrlList()) != null) {
            return !urlList.isEmpty();
        }
        return false;
    }
}
