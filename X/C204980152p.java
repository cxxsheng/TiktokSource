package X;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import com.bytedance.ug.sdk.luckydog.api.network.NetworkWrapper;
import com.bytedance.ug.sdk.luckydog.api.util.SharePrefHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.152p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C204980152p {
    public static boolean LIZ;
    public static final boolean LIZIZ;

    static {
        SharePrefHelper sharePrefHelper = SharePrefHelper.getInstance("luckydog_market_adapt_config_pref");
        Boolean bool = Boolean.FALSE;
        LIZ = sharePrefHelper.getPref("enable_xiaomi_adapt", bool);
        LIZIZ = SharePrefHelper.getInstance("luckydog_market_adapt_config_pref").getPref("luckydog_has_settings_updated", bool);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init onCall, enableXiaomiAdapt: ");
        sb.append(LIZ);
        LuckyDogLogger.i("LuckyMarketUtils", StringBuilderCache.release(sb));
    }

    public static boolean LIZIZ(Context context) {
        if (context == null || TextUtils.isEmpty("com.xiaomi.market")) {
            return false;
        }
        try {
            PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), "com.xiaomi.market", 0);
            if (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo == null || !packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.applicationInfo.enabled) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.api.mar10.LuckyMarketUtils", "isins3app", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public static void LIZJ(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("sdk_key_LuckyDog");
                if (jSONObjectOptJSONObject != null) {
                    JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("luckydog_market_adapt_config");
                    LuckyDogLogger.i("LuckyMarketUtils", "updateSettings onCall, configObj = " + jSONObjectOptJSONObject2);
                    if (jSONObjectOptJSONObject2 != null) {
                        boolean zOptBoolean = jSONObjectOptJSONObject2.optBoolean("enable_xiaomi_adapt");
                        SharePrefHelper.getInstance("luckydog_market_adapt_config_pref").setPref("enable_xiaomi_adapt", zOptBoolean);
                        if (!LIZIZ) {
                            SharePrefHelper.getInstance("luckydog_market_adapt_config_pref").setPref("luckydog_has_settings_updated", true);
                            LIZ = zOptBoolean;
                            LuckyDogLogger.i("LuckyMarketUtils", "首次更新settings，更新配置到内存, enableXiaomiAdapt: " + LIZ);
                        }
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.mar10.LuckyMarketUtils", "uset1", "java/lang/Throwable", ProfileManager.VERSION);
                LuckyDogLogger.i("LuckyMarketUtils", th.getLocalizedMessage(), th);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [X.152r] */
    public static boolean LIZ(final Context context, final String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleXiaomiMarketJump onCall, pkgName = ");
        sb.append(str);
        LuckyDogLogger.i("LuckyMarketUtils", StringBuilderCache.release(sb));
        if (context != null) {
            final ?? r5 = new InterfaceC204983152s() { // from class: X.152r
                @Override // X.InterfaceC204983152s
                public final void onFail(String str2) {
                    boolean z = C204980152p.LIZ;
                    LuckyDogLogger.i("LuckyMarketUtils", str2);
                    LuckyDogLogger.i("LuckyMarketUtils", "getXiaomiMarketSchema, jump default market schema");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("market://details?id=");
                    sb2.append(str);
                    String strRelease = StringBuilderCache.release(sb2);
                    Intent intent = new Intent("android.intent.action.VIEW");
                    intent.setData(Uri.parse(strRelease));
                    intent.addFlags(268435456);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
                }

                @Override // X.InterfaceC204983152s
                public final void onSuccess(String str2) {
                    if (!TextUtils.isEmpty(str2)) {
                        boolean z = C204980152p.LIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("getXiaomiMarketSchema success, schema: ");
                        sb2.append(str2);
                        LuckyDogLogger.i("LuckyMarketUtils", StringBuilderCache.release(sb2));
                        try {
                            if (C204980152p.LIZIZ(context)) {
                                Intent intent = new Intent("android.intent.action.VIEW");
                                intent.setData(Uri.parse(str2));
                                intent.setPackage("com.xiaomi.market");
                                intent.addFlags(268435456);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
                                return;
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.mar10.LuckyMarketUtils", "getJumpXiaomiMarketIntent", "java/lang/Throwable", ProfileManager.VERSION);
                            LuckyDogLogger.e("LuckyMarketUtils", th.getLocalizedMessage(), th);
                        }
                        onFail("get intent error");
                    }
                }
            };
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getXiaomiMarketSchema onCall, packageName: ");
            sb2.append(str);
            LuckyDogLogger.i("LuckyMarketUtils", StringBuilderCache.release(sb2));
            try {
                if (LIZIZ(context)) {
                    final JSONObject jSONObject = new JSONObject();
                    jSONObject.put(Constants.PACKAGE_NAME, str);
                    LuckyDogApiConfigManager luckyDogApiConfigManager = LuckyDogApiConfigManager.INSTANCE;
                    luckyDogApiConfigManager.getClass();
                    jSONObject.put(Constants.APP_ID, String.valueOf(LuckyDogApiConfigManager.LJIJJ));
                    jSONObject.put("source", "luckydog");
                    jSONObject.put("token", "HTHDSAoEiUwPDNRgRVSpBtaBwbgMMvNECniYAlmQqgE");
                    luckyDogApiConfigManager.execute(new Runnable() { // from class: X.152q
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            try {
                                String strBody = NetworkWrapper.executePostAddTag("https://praisewindow.ugsdk.cn/zebra/praise/url/", jSONObject, true).body();
                                if (TextUtils.isEmpty(strBody)) {
                                    r5.onFail("请求小米市场schema接口不成功, res is empty");
                                    return;
                                }
                                JSONObject jSONObject2 = new JSONObject(strBody);
                                int i = JSONObjectProtectorUtils.getInt(jSONObject2, "code");
                                if (i != 0) {
                                    r5.onFail("请求小米市场schema接口不成功, code = " + i);
                                    return;
                                }
                                String schema = JSONObjectProtectorUtils.getString(JSONObjectProtectorUtils.getJSONObject(jSONObject2, "data"), "deep_link");
                                if (TextUtils.isEmpty(schema)) {
                                    r5.onFail("请求小米市场schema接口不成功, schema 为空");
                                    return;
                                }
                                InterfaceC204983152s interfaceC204983152s = r5;
                                Intrinsics.checkExpressionValueIsNotNull(schema, "schema");
                                interfaceC204983152s.onSuccess(schema);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.mar10.LuckyMarketUtils$getXiaomiMarketSchema$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                boolean z = C204980152p.LIZ;
                                LuckyDogLogger.e("LuckyMarketUtils", "error catch: " + th.getLocalizedMessage(), th);
                                InterfaceC204983152s interfaceC204983152s2 = r5;
                                String localizedMessage = th.getLocalizedMessage();
                                if (localizedMessage == null) {
                                    localizedMessage = "";
                                }
                                interfaceC204983152s2.onFail(localizedMessage);
                            }
                        }
                    });
                } else {
                    r5.onFail("不请求跳转schema, 可能因为com.xiaomi.market 没有安装");
                }
                return true;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.mar10.LuckyMarketUtils", "getXiaomiMarketSchema", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("error catch: ");
                sb3.append(th.getLocalizedMessage());
                LuckyDogLogger.e("LuckyMarketUtils", StringBuilderCache.release(sb3), th);
                String localizedMessage = th.getLocalizedMessage();
                if (localizedMessage == null) {
                    localizedMessage = "";
                }
                r5.onFail(localizedMessage);
                return true;
            }
        }
        return false;
    }
}
