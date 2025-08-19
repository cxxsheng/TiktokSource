package X;

import com.ss.android.excitingvideo.model.BaseAd;
import com.ss.android.excitingvideo.model.RouterParams;
import kotlin.jvm.JvmStatic;

/* renamed from: X.18tp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21472218tp {
    @JvmStatic
    public static RouterParams LIZ(BaseAd baseAd) {
        if (baseAd == null) {
            return null;
        }
        return new RouterParams(baseAd, baseAd.openUrl, baseAd.webUrl, baseAd.webTitle, baseAd.microAppUrl, baseAd.nativeSiteConfig, baseAd.nativeSiteAdInfo, baseAd.appData, baseAd.siteId, baseAd.weChatMiniAppInfo, null, Boolean.TRUE, baseAd.openUrls);
    }
}
