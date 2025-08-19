package X;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.service.ILuckyDogService;
import com.bytedance.ug.sdk.service.UgServiceMgr;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import java.util.List;

/* renamed from: X.0Hwh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C461600Hwh {
    public static List LIZ(PackageManager packageManager, Intent intent) {
        if (HeliosOptimize.shouldSkip(101311, packageManager)) {
            return packageManager.queryIntentActivities(intent, LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP);
        }
        Object[] objArr = {intent, Integer.valueOf(LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP)};
        if (HeliosOptimize.shouldSkip(101311, packageManager, objArr)) {
            return packageManager.queryIntentActivities(intent, LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/content/Intent;I)Ljava/util/List;");
        extraInfo.setHashTokenValue(-112395443);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(101311, "android/content/pm/PackageManager", "queryIntentActivities", packageManager, objArr, "java.util.List", extraInfo);
        return resultPreInvoke.isIntercept() ? (List) resultPreInvoke.getReturnValue() : packageManager.queryIntentActivities(intent, LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP);
    }

    public static boolean LIZJ(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), str, 0);
            if (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo == null || !packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.applicationInfo.enabled) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.ut.MarketJumpUtils", "isins3app", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public static void LIZIZ(Context context, String str, String str2) {
        ILuckyDogService iLuckyDogService;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            if (!TextUtils.isEmpty(str) && str.equalsIgnoreCase("com.sec.android.app.samsungapps")) {
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("http://apps.samsung.com/appquery/appDetail.as?appId=" + str2));
                intent.setPackage("com.sec.android.app.samsungapps");
                intent.addFlags(268435456);
                try {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
                    return;
                } catch (ActivityNotFoundException e) {
                    CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.ut.MarketJumpUtils", "checkIfNeedJumpSamsungAppMarket", "android/content/ActivityNotFoundException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
            if (str.equalsIgnoreCase("com.xiaomi.market") && (iLuckyDogService = (ILuckyDogService) UgServiceMgr.get(ILuckyDogService.class)) != null && iLuckyDogService.LJIJJLI()) {
                iLuckyDogService.LJJIJ(context, str2);
                return;
            }
            Intent intent2 = new Intent("android.intent.action.VIEW");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("market://details?id=");
            sb.append(str2);
            intent2.setData(Uri.parse(StringBuilderCache.release(sb)));
            if (!TextUtils.isEmpty(str)) {
                intent2.setPackage(str);
            }
            try {
                List listLIZ = LIZ(context.getPackageManager(), intent2);
                if (listLIZ != null) {
                    if (listLIZ.size() > 0) {
                        intent2.addFlags(268435456);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent2);
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.ut.MarketJumpUtils", "canResolveIntent", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
    }
}
