package X;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.impl.lynx.LuckyFloatBarViewManager;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.bytedance.ug.sdk.luckycat.impl.route.AuthorityCheckInterceptor;
import com.bytedance.ug.sdk.luckycat.impl.route.H5PageLaunchModeInterceptor;
import com.bytedance.ug.sdk.luckycat.impl.route.LynxPageLaunchModeInterceptor;
import com.bytedance.ug.sdk.luckycat.impl.route.PreloadPrefetchInterceptor;
import com.bytedance.ug.sdk.luckycat.impl.route.SchemaProxyInterceptor;
import com.bytedance.ug.sdk.luckycat.impl.route.TigerBlockRequestInterceptor;
import com.bytedance.ug.sdk.luckycat.impl.utils.LuckyCatUtils;
import com.bytedance.ug.sdk.luckydog.service.IOpenSchemaCallback;
import com.bytedance.ug.sdk.route.LuckyRoute;
import com.bytedance.ug.sdk.route.LuckyRouteDepend;
import com.bytedance.ug.sdk.route.LuckyRouteRequest;
import com.bytedance.ug.sdk.service.UgServiceMgr;
import java.lang.reflect.Method;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0g4H, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1155580g4H {
    public static final TigerBlockRequestInterceptor LIZ;
    public static final Map<String, Long> LIZIZ;

    static {
        TigerBlockRequestInterceptor tigerBlockRequestInterceptor = new TigerBlockRequestInterceptor();
        LIZ = tigerBlockRequestInterceptor;
        LIZIZ = new HashMap(2);
        UgServiceMgr.set(LuckyRouteDepend.class, new LuckyRouteDepend() { // from class: X.0g4G
            @Override // com.bytedance.ug.sdk.service.IUgService
            public final String name() {
                return "RouteUtils";
            }

            /* JADX WARN: Removed duplicated region for block: B:114:0x034b  */
            @Override // com.bytedance.ug.sdk.route.LuckyRouteDepend
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean open(com.bytedance.ug.sdk.route.LuckyRouteRequest r20) throws org.json.JSONException, java.io.UnsupportedEncodingException {
                /*
                    Method dump skipped, instructions count: 1180
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1155570g4G.open(com.bytedance.ug.sdk.route.LuckyRouteRequest):boolean");
            }
        });
        boolean zRegisterInterceptor = LuckyRoute.registerInterceptor(new SchemaProxyInterceptor());
        boolean zRegisterInterceptor2 = LuckyRoute.registerInterceptor(new PreloadPrefetchInterceptor());
        boolean zRegisterInterceptor3 = LuckyRoute.registerInterceptor(new AuthorityCheckInterceptor());
        boolean zRegisterInterceptor4 = LuckyRoute.registerInterceptor(new LynxPageLaunchModeInterceptor());
        boolean zRegisterInterceptor5 = LuckyRoute.registerInterceptor(new H5PageLaunchModeInterceptor());
        boolean zRegisterInterceptor6 = LuckyRoute.registerInterceptor(tigerBlockRequestInterceptor);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("staticInit registerSchemaProxy=");
        sb.append(zRegisterInterceptor);
        sb.append(" registerAuthorityCheck=");
        sb.append(zRegisterInterceptor3);
        sb.append(" registerLynxPageLaunchMode=");
        sb.append(zRegisterInterceptor4);
        sb.append(" registerH5PageLaunchMode=");
        sb.append(zRegisterInterceptor5);
        sb.append(" registerTiberBlockRequest=");
        sb.append(zRegisterInterceptor6);
        sb.append(" registerPreload=");
        sb.append(zRegisterInterceptor2);
        C1160410gC4.LIZJ("RouteUtils", StringBuilderCache.release(sb));
    }

    public static void LIZ(String str) throws JSONException {
        String str2;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Uri uri = Uri.parse(str);
        String scheme = uri.getScheme();
        String host = uri.getHost();
        List<String> pathSegments = uri.getPathSegments();
        if (pathSegments != null && pathSegments.size() > 0) {
            str2 = pathSegments.get(0);
        } else {
            str2 = "";
        }
        if (TextUtils.equals("sslocal", scheme) && TextUtils.equals(host, "polaris")) {
            if (TextUtils.equals(str2, "lynx") || TextUtils.equals(str2, "lynx_popup") || TextUtils.equals("lynx_page", str2)) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("url", str);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.rou.LuckyRouteUtils", "reportOldLynxSchemaEvent", "org/json/JSONException", ProfileManager.VERSION);
                }
                C1156380g5Z.onAppLogEvent("ug_lucky_online_schema", jSONObject);
            }
        }
    }

    public static String LIZIZ(String str) throws JSONException {
        String strLIZLLL;
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        Uri uri = Uri.parse(str);
        boolean zLJIIIZ = C1155470g46.LJIIIZ(str);
        if (!zLJIIIZ && !C1155470g46.LJIILIIL(str)) {
            return str;
        }
        if (zLJIIIZ) {
            strLIZLLL = str;
        } else {
            strLIZLLL = C1155470g46.LIZLLL(uri);
        }
        String strAddCommonParams = LuckyCatConfigManager.getInstance().addCommonParams(strLIZLLL, true);
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.frameworks.baselib.network.queryfilter.QueryFilterEngine");
            Method declaredMethod = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod("inst", new Class[0]);
            declaredMethod.setAccessible(true);
            strAddCommonParams = (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod("filterUrlWithCommonParams", String.class), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, null, new Object[0]), new Object[]{strAddCommonParams});
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.rou.LuckyRouteUtils", "dealCommonParam", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        if (zLJIIIZ) {
            return strAddCommonParams;
        }
        if (!TextUtils.isEmpty(str)) {
            Uri uri2 = Uri.parse(str);
            Set<String> queryParameterNames = uri2.getQueryParameterNames();
            Uri.Builder builderClearQuery = uri2.buildUpon().clearQuery();
            for (String str2 : queryParameterNames) {
                if (!str2.equals("url") && !str2.equals("fallback")) {
                    builderClearQuery.appendQueryParameter(str2, uri2.getQueryParameter(str2));
                } else if (!TextUtils.isEmpty(strAddCommonParams)) {
                    builderClearQuery.appendQueryParameter(str2, URLEncoder.encode(strAddCommonParams));
                }
            }
            return builderClearQuery.build().toString();
        }
        return str;
    }

    public static void LJ(String str, String str2) {
        C1155600g4J c1155600g4J = new C1155600g4J();
        c1155600g4J.LIZIZ(str);
        C1155640g4N.LIZ(str2, new HashMap(), c1155600g4J);
    }

    public static void LJFF(String str, String str2, Map<String, Object> map) {
        C1155600g4J c1155600g4J = new C1155600g4J();
        c1155600g4J.LIZIZ(str);
        HashMap map2 = new HashMap();
        map2.putAll(map);
        C1155640g4N.LIZ(str2, map2, c1155600g4J);
    }

    public static boolean LIZJ(Context context, String str, IOpenSchemaCallback iOpenSchemaCallback, InterfaceC1155530g4C interfaceC1155530g4C, JSONObject jSONObject) {
        boolean zLJFF = LuckyCatUtils.LJFF(str);
        if (!zLJFF) {
            C556401zT.LIZ(context, "unsafe :debug模式下的一个提示,不影响正常跳转");
        }
        if (C1155470g46.LJIIIIZZ(str)) {
            return LuckyFloatBarViewManager.LJIJ(context, str);
        }
        return LIZLLL(context, str, zLJFF, iOpenSchemaCallback, interfaceC1155530g4C, jSONObject, null);
    }

    public static boolean LIZLLL(Context context, String str, boolean z, IOpenSchemaCallback iOpenSchemaCallback, InterfaceC1155530g4C interfaceC1155530g4C, JSONObject jSONObject, String str2) {
        String str3 = str2;
        String strLIZIZ = str;
        boolean z2 = true;
        if (!TextUtils.isEmpty(strLIZIZ) && context != null) {
            C1155590g4I c1155590g4I = new C1155590g4I(iOpenSchemaCallback);
            if (!TextUtils.isEmpty(strLIZIZ)) {
                Uri uri = Uri.parse(strLIZIZ);
                C1155410g40 c1155410g40 = C1155410g40.b;
                String bulletTracertSessionIDKey = c1155410g40.getBulletTracertSessionIDKey();
                if (!TextUtils.isEmpty(bulletTracertSessionIDKey) && TextUtils.isEmpty(uri.getQueryParameter(bulletTracertSessionIDKey))) {
                    String bulletTracertSessionID = c1155410g40.getBulletTracertSessionID(context, strLIZIZ);
                    if (!TextUtils.isEmpty(bulletTracertSessionID)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(c1155410g40.getBulletTracertSessionIDKey());
                        sb.append("=");
                        sb.append(bulletTracertSessionID);
                        strLIZIZ = C1155470g46.LIZIZ(strLIZIZ, StringBuilderCache.release(sb));
                        ((HashMap) LIZIZ).put(bulletTracertSessionID, Long.valueOf(System.currentTimeMillis()));
                        if (str3 == null) {
                            str3 = "other";
                        }
                        c1155410g40.injectBulletTracertCategory(context, strLIZIZ, "enter_from", str3);
                    }
                }
            }
            LJ(strLIZIZ, "start polaris");
            LuckyRouteRequest.Builder builder = new LuckyRouteRequest.Builder(context, strLIZIZ);
            builder.setRouteRequestCallback(c1155590g4I);
            if (iOpenSchemaCallback == null) {
                z2 = false;
            }
            builder.setAsync(z2);
            builder.setRequestTimeMillis(System.currentTimeMillis());
            builder.LJII = jSONObject;
            builder.LJ = interfaceC1155530g4C;
            builder.setAppendCommonParams(z);
            LuckyRouteRequest luckyRouteRequestBuild = builder.build();
            c1155590g4I.LIZIZ = luckyRouteRequestBuild;
            return LuckyRoute.handle(luckyRouteRequestBuild);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("context is null :");
        if (context != null) {
            z2 = false;
        }
        sb2.append(z2);
        sb2.append(" and url is empty:");
        sb2.append(TextUtils.isEmpty(strLIZIZ));
        String strRelease = StringBuilderCache.release(sb2);
        C1155660g4P.LIZIZ(0L, strLIZIZ, "", "", strRelease, false);
        C1160410gC4.LIZIZ("RouteALog", strRelease);
        return false;
    }
}
