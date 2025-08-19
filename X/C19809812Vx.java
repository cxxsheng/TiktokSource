package X;

import android.app.Application;
import android.content.Context;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ad.applinksdk.model.AppLinkEventConfig;
import com.ss.android.excitingvideo.model.WeChatMiniAppInfo;
import com.ss.android.excitingvideo.utils.GsonUtil;
import com.ss.android.ugc.aweme.rewarded_ad.model.AdInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12Vx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19809812Vx {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Context context, AdInfo adInfo, final Runnable runnable) {
        String weChatMiniAppInfo;
        WeChatMiniAppInfo weChatMiniAppInfo2;
        String weChatMiniAppSdk;
        int iIntValue;
        int iIntValue2;
        if (context == null || adInfo == null || (weChatMiniAppInfo = adInfo.getWeChatMiniAppInfo()) == null || weChatMiniAppInfo.length() == 0 || (weChatMiniAppInfo2 = (WeChatMiniAppInfo) GsonProtectorUtils.fromJson(GsonUtil.INSTANCE.getGson(), adInfo.getWeChatMiniAppInfo(), WeChatMiniAppInfo.class)) == null || (weChatMiniAppSdk = weChatMiniAppInfo2.getWeChatMiniAppSdk()) == null || weChatMiniAppSdk.length() == 0) {
            return false;
        }
        C12VM c12vm = new C12VM();
        String weChatMiniAppSdk2 = weChatMiniAppInfo2.getWeChatMiniAppSdk();
        String str = "";
        if (weChatMiniAppSdk2 == null) {
            weChatMiniAppSdk2 = "";
        }
        c12vm.LIZLLL = weChatMiniAppSdk2;
        String advId = weChatMiniAppInfo2.getAdvId();
        if (advId == null) {
            advId = "";
        }
        c12vm.LIZ = advId;
        String siteId = weChatMiniAppInfo2.getSiteId();
        if (siteId == null) {
            siteId = "";
        }
        c12vm.LIZJ = siteId;
        Integer weChatOpenMethod = weChatMiniAppInfo2.getWeChatOpenMethod();
        if (weChatOpenMethod != null) {
            iIntValue = weChatOpenMethod.intValue();
        } else {
            iIntValue = c12vm.LJFF;
        }
        c12vm.LJFF = iIntValue;
        Integer weChatAppType = weChatMiniAppInfo2.getWeChatAppType();
        if (weChatAppType != null) {
            iIntValue2 = weChatAppType.intValue();
        } else {
            iIntValue2 = c12vm.LJI;
        }
        c12vm.LJI = iIntValue2;
        String webUrl = adInfo.getWebUrl();
        if (webUrl == null) {
            webUrl = "";
        }
        c12vm.LIZIZ = webUrl;
        c12vm.LJII = adInfo.getLogExtra();
        c12vm.LJ = 2;
        C12VO c12vo = new C12VO();
        c12vo.LIZ.LIZIZ = adInfo.getCreativeId();
        String logExtra = adInfo.getLogExtra();
        if (logExtra != null) {
            str = logExtra;
        }
        c12vo.LIZ.LJ = str;
        c12vo.LIZ.LJIIJJI = c12vm;
        C12VK c12vkLIZ = c12vo.LIZ();
        C12VQ c12vq = new C12VQ();
        AppLinkEventConfig appLinkEventConfig = c12vq.LIZ;
        appLinkEventConfig.LIZLLL = "detail_ad";
        appLinkEventConfig.LJ = "button";
        AppLinkEventConfig appLinkEventConfigLIZ = c12vq.LIZ();
        C1570310qrC c1570310qrC = C1570310qrC.LIZIZ;
        Application application = ApplicationHolder.getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
        c1570310qrC.LJII(application);
        C19808412Vj c19808412Vj = C19808412Vj.LIZ;
        C12WV c12wv = new C12WV() { // from class: X.12WN
            @Override // X.C12WV
            public final void onSuccess() {
            }

            @Override // X.C12WV
            public final void onFailed() {
                Runnable runnable2 = runnable;
                if (runnable2 != null) {
                    runnable2.run();
                }
            }
        };
        c19808412Vj.getClass();
        return C19808412Vj.LJFF(context, c12vkLIZ, appLinkEventConfigLIZ, c12wv);
    }
}
