package X;

import android.app.Application;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.model.DynamicType;
import com.bytedance.forest.model.RequestParams;
import com.bytedance.forest.model.ResourceFrom;
import com.bytedance.forest.model.Response;
import com.bytedance.forest.pollyfill.NetWorker;
import com.bytedance.forest.utils.UriParserKt;
import com.bytedance.lynx.hybrid.IKitInitParam;
import com.bytedance.lynx.hybrid.param.HybridContext;
import com.bytedance.lynx.hybrid.param.HybridSchemaParam;
import com.bytedance.lynx.hybrid.service.IResourceService;
import com.bytedance.lynx.hybrid.service.impl.HybridService;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qeU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1562430qeU {
    public static JSONArray LIZ;

    public static boolean LJIIJ(String str) {
        JSONArray jSONArray = LIZ;
        if (jSONArray != null) {
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                String data = JSONArrayProtectorUtils.getString(jSONArray, i);
                Intrinsics.checkExpressionValueIsNotNull(data, "data");
                if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) data, false, 2, (Object) null) || Intrinsics.areEqual(data, "*")) {
                    return true;
                }
            }
        }
        return false;
    }

    public static C1562180qe5 LIZ(HybridContext hybridContext) {
        String str;
        IResourceService iResourceService;
        String str2;
        String str3;
        C1562180qe5 c1562180qe5;
        if (hybridContext != null && (c1562180qe5 = (C1562180qe5) hybridContext.LIZ(C1562180qe5.class)) != null) {
            return c1562180qe5;
        }
        String str4 = "hybridkit_default_bid";
        if (hybridContext == null || (iResourceService = (IResourceService) hybridContext.LIZ(IResourceService.class)) == null) {
            HybridService.LIZJ.getClass();
            HybridService hybridServiceLIZIZ = C1563860qgn.LIZIZ();
            if (hybridContext == null || (str = hybridContext.LIZIZ) == null) {
                str = "hybridkit_default_bid";
            }
            iResourceService = (IResourceService) hybridServiceLIZIZ.LIZIZ(IResourceService.class, str);
            if (iResourceService == null) {
                HybridService.LIZJ.getClass();
                HybridService hybridServiceLIZIZ2 = C1563860qgn.LIZIZ();
                if (hybridContext != null && (str2 = hybridContext.LIZIZ) != null) {
                    str4 = str2;
                }
                return (C1562180qe5) hybridServiceLIZIZ2.LIZIZ(C1562180qe5.class, str4);
            }
        }
        String bid = iResourceService.getBid();
        HybridService.LIZJ.getClass();
        HybridService hybridServiceLIZIZ3 = C1563860qgn.LIZIZ();
        if (hybridContext != null && (str3 = hybridContext.LIZIZ) != null) {
            str4 = str3;
        }
        C1562180qe5 c1562180qe52 = (C1562180qe5) hybridServiceLIZIZ3.LIZIZ(C1562180qe5.class, str4);
        if (c1562180qe52 != null && Intrinsics.areEqual(c1562180qe52.LIZIZ, bid)) {
            return c1562180qe52;
        }
        Application application = C1562300qeH.LIZ.LIZJ;
        if (application == null) {
            Intrinsics.throwNpe();
        }
        C1562180qe5 c1562180qe53 = new C1562180qe5(application, new C1562090qdw(iResourceService.getResourceConfig()));
        C1563860qgn.LIZIZ().LIZ(bid, C1562180qe5.class, c1562180qe53);
        return c1562180qe53;
    }

    public static void LJ(RequestParams requestParams, HybridContext hybridContext) {
        IKitInitParam iKitInitParam;
        HybridSchemaParam hybridSchemaParamLIZLLL;
        String sessionId;
        HybridSchemaParam hybridSchemaParamLIZLLL2;
        if (hybridContext != null && (iKitInitParam = hybridContext.LIZLLL) != null && (hybridSchemaParamLIZLLL = iKitInitParam.LIZLLL()) != null && hybridSchemaParamLIZLLL.getLockResource()) {
            IKitInitParam iKitInitParam2 = hybridContext.LIZLLL;
            if (iKitInitParam2 == null || (hybridSchemaParamLIZLLL2 = iKitInitParam2.LIZLLL()) == null || (sessionId = hybridSchemaParamLIZLLL2.getSessionId()) == null) {
                sessionId = hybridContext.LIZ;
            }
            requestParams.LJIIJ = sessionId;
        }
    }

    public static void LJIIIZ(RequestParams requestParams, HybridSchemaParam hybridSchemaParam) {
        NetWorker netWorker;
        if (hybridSchemaParam == null) {
            return;
        }
        Integer netWorker2 = hybridSchemaParam.getNetWorker();
        if (netWorker2 != null) {
            int iIntValue = netWorker2.intValue();
            if (iIntValue != 1) {
                if (iIntValue != 2) {
                    netWorker = null;
                } else {
                    netWorker = NetWorker.Downloader;
                }
            } else {
                netWorker = NetWorker.TTNet;
            }
            requestParams.LJIILLIIL = netWorker;
        }
        Boolean disableCDN = hybridSchemaParam.getDisableCDN();
        if (disableCDN != null) {
            requestParams.setDisableCdn(disableCDN.booleanValue());
        }
    }

    public static InterfaceC1563890qgq LIZIZ(HybridContext hybridContext, Boolean bool) {
        String str;
        InterfaceC1563890qgq interfaceC1563890qgqLIZIZ;
        boolean zLIZJ;
        if (bool == null) {
            if (hybridContext != null) {
                IKitInitParam iKitInitParam = hybridContext.LIZLLL;
                if (iKitInitParam != null) {
                    zLIZJ = iKitInitParam.LIZJ();
                } else {
                    zLIZJ = false;
                }
                bool = Boolean.valueOf(zLIZJ);
            } else {
                bool = null;
            }
        }
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            return LIZ(hybridContext);
        }
        if (hybridContext == null || (interfaceC1563890qgqLIZIZ = (InterfaceC1563890qgq) hybridContext.LIZ(IResourceService.class)) == null) {
            HybridService.LIZJ.getClass();
            HybridService hybridServiceLIZIZ = C1563860qgn.LIZIZ();
            if (hybridContext == null || (str = hybridContext.LIZIZ) == null) {
                str = "hybridkit_default_bid";
            }
            interfaceC1563890qgqLIZIZ = hybridServiceLIZIZ.LIZIZ(IResourceService.class, str);
            if (interfaceC1563890qgqLIZIZ == null) {
                return LIZ(hybridContext);
            }
        }
        return interfaceC1563890qgqLIZIZ;
    }

    public static void LJII(RequestParams requestParams, HybridSchemaParam hybridSchemaParam) {
        String bundle;
        if (hybridSchemaParam == null) {
            return;
        }
        LJIIIIZZ(requestParams, hybridSchemaParam);
        if (StringsKt__StringsKt.isBlank(requestParams.getAccessKey())) {
            String accessKey = hybridSchemaParam.getAccessKey();
            if (accessKey == null && (accessKey = hybridSchemaParam.getAccessKeyBp()) == null) {
                accessKey = "";
            }
            requestParams.setAccessKey(accessKey);
        }
        String channel = requestParams.getChannel();
        if (channel == null || channel.length() == 0 || (bundle = requestParams.getBundle()) == null || bundle.length() == 0) {
            String channel2 = hybridSchemaParam.getChannel();
            String bundle2 = hybridSchemaParam.getBundle();
            if (channel2.length() > 0 && bundle2.length() > 0) {
                requestParams.setChannel(channel2);
                requestParams.setBundle(bundle2);
            }
        }
    }

    public static void LJIIIIZZ(RequestParams requestParams, HybridSchemaParam hybridSchemaParam) {
        if (hybridSchemaParam == null) {
            return;
        }
        LJIIIZ(requestParams, hybridSchemaParam);
        Boolean disableBuiltin = hybridSchemaParam.getDisableBuiltin();
        if (disableBuiltin != null) {
            requestParams.setDisableBuiltin(disableBuiltin.booleanValue());
        }
        Boolean disableGeckoUpdate = hybridSchemaParam.getDisableGeckoUpdate();
        if (disableGeckoUpdate != null) {
            requestParams.LJI = disableGeckoUpdate.booleanValue();
        }
        Boolean disableOffline = hybridSchemaParam.getDisableOffline();
        if (disableOffline != null || (disableOffline = hybridSchemaParam.getDisableGecko()) != null) {
            requestParams.setDisableOffline(disableOffline.booleanValue());
        }
        Boolean onlyLocal = hybridSchemaParam.getOnlyLocal();
        if (onlyLocal != null) {
            requestParams.setOnlyLocal(onlyLocal.booleanValue());
        }
        Boolean enableMemoryCache = hybridSchemaParam.getEnableMemoryCache();
        if (enableMemoryCache != null) {
            requestParams.setEnableMemoryCache(Boolean.valueOf(enableMemoryCache.booleanValue()));
        }
        Boolean waitGeckoUpdate = hybridSchemaParam.getWaitGeckoUpdate();
        boolean z = false;
        if ((waitGeckoUpdate != null && waitGeckoUpdate.booleanValue()) || DynamicType.INSTANCE.asWaitGeckoUpdate(hybridSchemaParam.getDynamic())) {
            z = true;
        }
        requestParams.setWaitGeckoUpdate(z);
        requestParams.LJJ = hybridSchemaParam.getCdnRegionRedirect();
        requestParams.LJJI = StringsKt__StringsKt.split$default((CharSequence) hybridSchemaParam.getRedirectRegions(), new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
    }

    public static String LIZLLL(String str, RequestParams requestParams) {
        Integer intOrNull;
        boolean z;
        String bundle;
        if (!StringsKt__StringsJVMKt.startsWith$default(str, "http", false, 2, null)) {
            Uri finalUri = Uri.parse(str);
            Intrinsics.checkExpressionValueIsNotNull(finalUri, "finalUri");
            String strSafeGetQueryParameter = UriParserKt.safeGetQueryParameter(finalUri, "disable_builtin");
            if (strSafeGetQueryParameter != null) {
                requestParams.setDisableBuiltin(Intrinsics.areEqual(strSafeGetQueryParameter, ProfileManager.VERSION));
            }
            String strSafeGetQueryParameter2 = UriParserKt.safeGetQueryParameter(finalUri, "disable_offline");
            if (strSafeGetQueryParameter2 != null) {
                requestParams.setDisableOffline(Intrinsics.areEqual(strSafeGetQueryParameter2, ProfileManager.VERSION));
            }
            String strSafeGetQueryParameter3 = UriParserKt.safeGetQueryParameter(finalUri, "disable_gecko");
            if (strSafeGetQueryParameter3 != null) {
                requestParams.setDisableOffline(Intrinsics.areEqual(strSafeGetQueryParameter3, ProfileManager.VERSION));
            }
            String strSafeGetQueryParameter4 = UriParserKt.safeGetQueryParameter(finalUri, "disable_gecko_update");
            if (strSafeGetQueryParameter4 != null) {
                requestParams.LJI = Intrinsics.areEqual(strSafeGetQueryParameter4, ProfileManager.VERSION);
            }
            String strSafeGetQueryParameter5 = UriParserKt.safeGetQueryParameter(finalUri, "disable_cdn");
            if (strSafeGetQueryParameter5 != null) {
                requestParams.setDisableCdn(Intrinsics.areEqual(strSafeGetQueryParameter5, ProfileManager.VERSION));
            }
            String strSafeGetQueryParameter6 = UriParserKt.safeGetQueryParameter(finalUri, "only_local");
            if (strSafeGetQueryParameter6 != null) {
                requestParams.setOnlyLocal(Intrinsics.areEqual(strSafeGetQueryParameter6, ProfileManager.VERSION));
            }
            String strSafeGetQueryParameter7 = UriParserKt.safeGetQueryParameter(finalUri, "enable_memory_cache");
            if (strSafeGetQueryParameter7 != null) {
                requestParams.setEnableMemoryCache(Boolean.valueOf(Intrinsics.areEqual(strSafeGetQueryParameter7, ProfileManager.VERSION)));
            }
            String strSafeGetQueryParameter8 = UriParserKt.safeGetQueryParameter(finalUri, "wait_gecko_update");
            if (strSafeGetQueryParameter8 != null) {
                requestParams.setWaitGeckoUpdate(Intrinsics.areEqual(strSafeGetQueryParameter8, ProfileManager.VERSION));
            } else {
                String strSafeGetQueryParameter9 = UriParserKt.safeGetQueryParameter(finalUri, "dynamic");
                if (strSafeGetQueryParameter9 != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(strSafeGetQueryParameter9)) != null) {
                    requestParams.setWaitGeckoUpdate(DynamicType.INSTANCE.asWaitGeckoUpdate(intOrNull.intValue()));
                }
            }
            if (requestParams.getAccessKey().length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                String strSafeGetQueryParameter10 = UriParserKt.safeGetQueryParameter(finalUri, "accessKey");
                if (strSafeGetQueryParameter10 == null && (strSafeGetQueryParameter10 = UriParserKt.safeGetQueryParameter(finalUri, "access_key")) == null) {
                    strSafeGetQueryParameter10 = "";
                }
                requestParams.setAccessKey(strSafeGetQueryParameter10);
            }
            String channel = requestParams.getChannel();
            if (channel == null || channel.length() == 0 || (bundle = requestParams.getBundle()) == null || bundle.length() == 0) {
                String strSafeGetQueryParameter11 = UriParserKt.safeGetQueryParameter(finalUri, "channel");
                String strSafeGetQueryParameter12 = UriParserKt.safeGetQueryParameter(finalUri, "bundle");
                if (strSafeGetQueryParameter11 != null && strSafeGetQueryParameter11.length() != 0 && strSafeGetQueryParameter12 != null && strSafeGetQueryParameter12.length() != 0) {
                    requestParams.setChannel(strSafeGetQueryParameter11);
                    requestParams.setBundle(strSafeGetQueryParameter12);
                }
            }
            String strSafeGetQueryParameter13 = UriParserKt.safeGetQueryParameter(finalUri, "redirect_cdn_by_region");
            if (strSafeGetQueryParameter13 != null) {
                requestParams.LJJ = Intrinsics.areEqual(strSafeGetQueryParameter13, ProfileManager.VERSION);
            }
            String strSafeGetQueryParameter14 = UriParserKt.safeGetQueryParameter(finalUri, "redirect_regions");
            if (strSafeGetQueryParameter14 != null) {
                requestParams.LJJI = StringsKt__StringsKt.split$default((CharSequence) strSafeGetQueryParameter14, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
            }
            str = UriParserKt.safeGetQueryParameter(finalUri, "url");
            if (str == null && (str = UriParserKt.safeGetQueryParameter(finalUri, "surl")) == null && (str = UriParserKt.safeGetQueryParameter(finalUri, "res_url")) == null) {
                return "";
            }
        }
        return str;
    }

    public static String LIZJ(HybridSchemaParam hybridSchemaParam, String str, boolean z) {
        if (str != null && StringsKt__StringsJVMKt.startsWith$default(str, "http", false, 2, null)) {
            return str;
        }
        if (z) {
            if (!StringsKt__StringsKt.isBlank(hybridSchemaParam.getUrl())) {
                return hybridSchemaParam.getUrl();
            }
            if (!StringsKt__StringsKt.isBlank(hybridSchemaParam.getSurl())) {
                return hybridSchemaParam.getSurl();
            }
            return "";
        }
        if (!StringsKt__StringsKt.isBlank(hybridSchemaParam.getUrl())) {
            return hybridSchemaParam.getUrl();
        }
        if (!StringsKt__StringsKt.isBlank(hybridSchemaParam.getSurl())) {
            return hybridSchemaParam.getSurl();
        }
        return hybridSchemaParam.getFallbackUrl();
    }

    public static void LJFF(String str, JSONObject jSONObject, Response response, long j, long j2, boolean z) throws JSONException {
        boolean z2;
        boolean z3;
        if (!z && LJIIJ(str)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            jSONObject.put("res_from", response.getSourceType(response.from));
            if (response.getFrom() == ResourceFrom.MEMORY) {
                z3 = true;
            } else {
                z3 = false;
            }
            jSONObject.put("is_memory", z3);
        } else if (response.getFrom() == ResourceFrom.MEMORY) {
            jSONObject.put("is_memory", 1);
            jSONObject.put("res_from", response.getSourceType(response.getOriginFrom()));
        } else {
            jSONObject.put("is_memory", 0);
            jSONObject.put("res_from", response.getSourceType(response.from));
        }
        jSONObject.put("res_version", response.getVersion());
        jSONObject.put("gecko_channel", response.LJIILLIIL.getGeckoModel().getChannel());
        jSONObject.put("gecko_bundle", response.LJIILLIIL.getGeckoModel().getBundle());
        jSONObject.put("res_load_cost", j2 - j);
        Long lValueOf = Long.valueOf(jSONObject.optLong("container_init_cost"));
        if (0 != lValueOf.longValue()) {
            jSONObject.put("container_init_cost", j - lValueOf.longValue());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00c3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJI(java.lang.String r7, org.json.JSONObject r8, com.bytedance.lynx.hybrid.resource.model.ResourceInfo r9, com.bytedance.lynx.hybrid.resource.config.TaskConfig r10, long r11, boolean r13) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 210
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1562430qeU.LJI(java.lang.String, org.json.JSONObject, com.bytedance.lynx.hybrid.resource.model.ResourceInfo, com.bytedance.lynx.hybrid.resource.config.TaskConfig, long, boolean):void");
    }
}
