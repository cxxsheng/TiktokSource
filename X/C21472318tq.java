package X;

import android.content.Context;
import com.ss.android.excitingvideo.depend.IRouterDepend;
import com.ss.android.excitingvideo.model.BaseAd;
import com.ss.android.excitingvideo.model.NativeSiteConfig;
import com.ss.android.excitingvideo.model.RouterParams;
import com.ss.android.excitingvideo.model.WeChatMiniAppInfo;
import com.ss.android.ugc.aweme.rewarded_ad.model.AdInfo;
import com.ss.android.ugc.aweme.rewarded_ad.router.RewardedAdRouterUtils;
import com.ss.android.ugc.aweme.rewarded_ad.utils.RewardedAdUtilsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18tq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21472318tq implements IRouterDepend {
    @Override // com.ss.android.excitingvideo.depend.IRouterDepend
    public final boolean open(Context context, RouterParams params) {
        AdInfo adInfo;
        String json;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        BaseAd baseAd = params.getBaseAd();
        if (baseAd == null || (adInfo = RewardedAdUtilsKt.toAdInfo(baseAd)) == null) {
            adInfo = new AdInfo();
        }
        adInfo.setOpenUrl(params.getOpenUrl());
        adInfo.setWebUrl(params.getWebUrl());
        adInfo.setWebTitle(params.getWebTitle());
        adInfo.setMpUrl(params.getMicroAppUrl());
        NativeSiteConfig nativeSiteConfig = params.getNativeSiteConfig();
        String json2 = null;
        if (nativeSiteConfig != null) {
            json = nativeSiteConfig.toJson();
        } else {
            json = null;
        }
        adInfo.setNativeSiteConfig(json);
        adInfo.setNativeSiteAdInfo(params.getNativeSiteAdInfo());
        adInfo.setAppData(params.getAppData());
        adInfo.setSiteId(params.getSiteId());
        adInfo.setTrackParams(params.getTrackParams());
        WeChatMiniAppInfo weChatMiniAppInfo = params.getWeChatMiniAppInfo();
        if (weChatMiniAppInfo != null) {
            json2 = weChatMiniAppInfo.toJson();
        }
        adInfo.setWeChatMiniAppInfo(json2);
        adInfo.setAdRouting(params.isAdRouting());
        return RewardedAdRouterUtils.open(context, adInfo);
    }
}
