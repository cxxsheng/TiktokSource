package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.download.api.utils.MarketUriUtils;
import com.ss.android.newmedia.data.AppBaseUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl;
import com.ss.android.ugc.aweme.commercialize.applink.AppLinkHelper;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live_ad.ab.LiveAdSchemaEnterRoomOptAb;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* renamed from: X.0qXw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1558370qXw {
    public static final boolean LIZIZ(Context context, String str) {
        String queryParameter;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        Uri uri = Uri.parse(str);
        if (!uri.isHierarchical()) {
            return false;
        }
        if (!TextUtils.equals(uri.getQueryParameter("isAds"), ProfileManager.VERSION) && (((queryParameter = uri.getQueryParameter("url")) == null && (queryParameter = uri.getQueryParameter("surl")) == null) || !Intrinsics.areEqual(Uri.parse(queryParameter).getQueryParameter("isAds"), ProfileManager.VERSION))) {
            return false;
        }
        if (!NetworkUtils.LIZJ(str) && ((!TextUtils.equals(uri.getHost(), "webview") && !TextUtils.equals(uri.getHost(), "lynxview")) || (!TextUtils.equals(uri.getScheme(), "aweme") && !TextUtils.equals(uri.getScheme(), "sslocal")))) {
            return false;
        }
        SmartRouter.buildRoute(context, str).open();
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean LIZ(Context context, String str, String str2) {
        boolean zHandleSchema;
        boolean z;
        boolean z2;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("url", str);
            zHandleSchema = jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.ut.adu", "stadappac", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            zHandleSchema = th;
        }
        if (context == null) {
            return false;
        }
        try {
            try {
                if (!StringUtils.isEmpty(str)) {
                    Uri uriBuild = Uri.parse(str);
                    if (MarketUriUtils.isMarketUri(uriBuild)) {
                        try {
                            C1550150qKg c1550150qKg = new C1550150qKg();
                            c1550150qKg.LIZJ = str;
                            if (C1570310qrC.LIZIZ.LJIIIIZZ(context, c1550150qKg)) {
                                return true;
                            }
                        } catch (Exception e) {
                            e = e;
                            z = false;
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.ut.adu", "stadappac", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            return z;
                        }
                    }
                    if (str == null || !LIZIZ(context, str)) {
                        if (!NetworkUtils.LIZJ(str)) {
                            String scheme = uriBuild.getScheme();
                            if (scheme == null) {
                                scheme = "";
                            }
                            boolean zLIZIZ = C850980XJt.LIZIZ(scheme) | Intrinsics.areEqual(scheme, "aweme");
                            String host = uriBuild.getHost();
                            try {
                                if (!zLIZIZ) {
                                    Intent intent = new Intent("android.intent.action.VIEW");
                                    intent.setData(uriBuild);
                                    List<String> queryParameters = uriBuild.getQueryParameters("isClearTop");
                                    if (!ToolUtils.isInstalledApp(context, intent)) {
                                        if (StringsKt__StringsJVMKt.startsWith$default(scheme, "snssdk", false, 2, null)) {
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("com.ss.android.sdk.");
                                            sb.append(scheme);
                                            Intent intent2 = new Intent(StringBuilderCache.release(sb));
                                            if (ToolUtils.isInstalledApp(context, intent2)) {
                                                intent2.putExtra("open_url", str);
                                                C1558390qXy.LIZ(context, intent2);
                                                return true;
                                            }
                                        }
                                        z2 = false;
                                    } else {
                                        boolean zAreEqual = Intrinsics.areEqual(ProfileManager.VERSION, uriBuild.getQueryParameter("polaris_is_splash"));
                                        if (Intrinsics.areEqual(uriBuild.getScheme(), "weixin")) {
                                            intent = ToolUtils.getLaunchIntentForPackage(context, "com.tencent.mm");
                                            Intrinsics.checkNotNullExpressionValue(intent, "getLaunchIntentForPackage(...)");
                                        } else if (zAreEqual && Intrinsics.areEqual(uriBuild.getScheme(), "mqq")) {
                                            intent = ToolUtils.getLaunchIntentForPackage(context, "com.tencent.mobileqq");
                                            Intrinsics.checkNotNullExpressionValue(intent, "getLaunchIntentForPackage(...)");
                                        }
                                        intent.putExtra("open_url", str);
                                        if (zAreEqual) {
                                            intent.addFlags(268435456);
                                            boolean z3 = AppLinkHelper.LIZ;
                                            C19818012Zb.LIZJ("splash_ad", "not_use_app_link_sdk", "0", str, null, null, Boolean.FALSE, null).LJIIIZ();
                                        }
                                        if (!queryParameters.isEmpty() && Intrinsics.areEqual(queryParameters.get(0), "true")) {
                                            intent.addFlags(67108864);
                                        }
                                        C1558390qXy.LIZ(context, intent);
                                        return true;
                                    }
                                } else {
                                    try {
                                        if (Intrinsics.areEqual("webview", host)) {
                                            Intent intentLIZ = C1548410qHs.LIZ(context, uriBuild);
                                            if (intentLIZ != null) {
                                                intentLIZ.putExtra("swipe_mode", 2);
                                                intentLIZ.putExtra("key_bundle_slide_anim_type", -1);
                                                if (!(context instanceof Activity)) {
                                                    intentLIZ.addFlags(268435456);
                                                }
                                                AppBaseUtils.LIZJ(context, intentLIZ);
                                                return true;
                                            }
                                            return true;
                                        }
                                        String host2 = uriBuild.getHost();
                                        String queryParameter = uriBuild.getQueryParameter("task_id");
                                        if (Intrinsics.areEqual(host2, "webcast_webview") && !TextUtils.isEmpty(queryParameter)) {
                                            boolean zHandleSchema2 = LiveOuterService.LLLLLLIL().getLive().handleSchema(context, uriBuild);
                                            if (zHandleSchema2) {
                                                return zHandleSchema2;
                                            }
                                        }
                                        if (C928960aAl.LIZ(str)) {
                                            uriBuild = uriBuild.buildUpon().appendQueryParameter("ad_schema_enter_time", String.valueOf(System.currentTimeMillis())).build();
                                            if (((Boolean) LiveAdSchemaEnterRoomOptAb.LIZ.getValue()).booleanValue() && (zHandleSchema = LiveOuterService.LLLLLLIL().getLive().handleSchema(context, uriBuild)) != 0) {
                                                try {
                                                    String string = context.getString(R.string.__res_0x7f11543c);
                                                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                                    C1564920qiV.LIZ(context, string);
                                                    return true;
                                                } catch (Exception e2) {
                                                    e = e2;
                                                    z = zHandleSchema;
                                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.ut.adu", "stadappac", "java/lang/Exception", ProfileManager.VERSION);
                                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                                    return z;
                                                }
                                            }
                                        }
                                        Intent intent3 = new Intent(context, DeepLinkServiceImpl.LIZ().DeepLinkHandlerActivity_class());
                                        intent3.setData(uriBuild);
                                        intent3.putExtra("is_from_self", true);
                                        if (!(context instanceof Activity)) {
                                            intent3.addFlags(268435456);
                                        }
                                        intent3.putExtra("key_bundle_slide_anim_type", -1);
                                        C1558390qXy.LIZ(context, intent3);
                                        return true;
                                    } catch (Exception e3) {
                                        e = e3;
                                        zHandleSchema = 1;
                                    }
                                }
                            } catch (Exception e4) {
                                e = e4;
                                z = false;
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.ut.adu", "stadappac", "java/lang/Exception", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                return z;
                            }
                        } else {
                            try {
                                Intent intent4 = new Intent();
                                intent4.setData(uriBuild);
                                intent4.putExtra("swipe_mode", 2);
                                intent4.putExtra("key_bundle_slide_anim_type", -1);
                                AppBaseUtils.LIZJ(context, intent4);
                                return true;
                            } catch (Exception e5) {
                                e = e5;
                                z = true;
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.ut.adu", "stadappac", "java/lang/Exception", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                return z;
                            }
                        }
                    } else {
                        return true;
                    }
                } else {
                    z2 = false;
                }
            } catch (Exception e6) {
                e = e6;
            }
        } catch (Exception e7) {
            e = e7;
            z = false;
        }
        try {
            if (StringUtils.isEmpty(str2)) {
                return z2;
            }
            if (!ToolUtils.isInstalledApp(context, str2)) {
                return z2;
            }
            C1558390qXy.LIZ(context, ToolUtils.getLaunchIntentForPackage(context, str2));
            return true;
        } catch (Exception e8) {
            e = e8;
            z = false;
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.ut.adu", "stadappac", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return z;
        }
    }
}
