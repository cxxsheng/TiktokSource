package com.bytedance.android.ad.sheo.resource;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.model.DynamicType;
import com.bytedance.forest.model.RequestParams;
import com.bytedance.forest.utils.UriParserKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes26.dex */
public final class ResourceWrapper {
    public static final ResourceWrapper INSTANCE = new ResourceWrapper();

    private final String getSurl(Uri uri) {
        String strSafeGetQueryParameter = UriParserKt.safeGetQueryParameter(uri, "url");
        if (strSafeGetQueryParameter == null && (strSafeGetQueryParameter = UriParserKt.safeGetQueryParameter(uri, "surl")) == null) {
            strSafeGetQueryParameter = UriParserKt.safeGetQueryParameter(uri, "res_url");
        }
        return Uri.decode(strSafeGetQueryParameter);
    }

    private final void parseUriParams(RequestParams requestParams, Uri uri) {
        Integer intOrNull;
        String bundle;
        String strSafeGetQueryParameter = UriParserKt.safeGetQueryParameter(uri, "disable_builtin");
        if (strSafeGetQueryParameter != null) {
            requestParams.setDisableBuiltin(Intrinsics.areEqual(strSafeGetQueryParameter, ProfileManager.VERSION));
        }
        String strSafeGetQueryParameter2 = UriParserKt.safeGetQueryParameter(uri, "disable_offline");
        if (strSafeGetQueryParameter2 != null) {
            requestParams.setDisableOffline(Intrinsics.areEqual(strSafeGetQueryParameter2, ProfileManager.VERSION));
        }
        String strSafeGetQueryParameter3 = UriParserKt.safeGetQueryParameter(uri, "disable_cdn");
        if (strSafeGetQueryParameter3 != null) {
            requestParams.setDisableCdn(Intrinsics.areEqual(strSafeGetQueryParameter3, ProfileManager.VERSION));
        }
        String strSafeGetQueryParameter4 = UriParserKt.safeGetQueryParameter(uri, "only_local");
        if (strSafeGetQueryParameter4 != null) {
            requestParams.setOnlyLocal(Intrinsics.areEqual(strSafeGetQueryParameter4, ProfileManager.VERSION));
        }
        String strSafeGetQueryParameter5 = UriParserKt.safeGetQueryParameter(uri, "enable_memory_cache");
        if (strSafeGetQueryParameter5 != null) {
            requestParams.setEnableMemoryCache(Boolean.valueOf(Intrinsics.areEqual(strSafeGetQueryParameter5, ProfileManager.VERSION)));
        }
        String strSafeGetQueryParameter6 = UriParserKt.safeGetQueryParameter(uri, "enable_cdn_cache");
        if (strSafeGetQueryParameter6 != null) {
            requestParams.setEnableCDNCache(Boolean.valueOf(Intrinsics.areEqual(strSafeGetQueryParameter6, ProfileManager.VERSION)));
        }
        String strSafeGetQueryParameter7 = UriParserKt.safeGetQueryParameter(uri, "wait_gecko_update");
        if (strSafeGetQueryParameter7 != null) {
            requestParams.setWaitGeckoUpdate(Intrinsics.areEqual(strSafeGetQueryParameter7, ProfileManager.VERSION));
        } else {
            String strSafeGetQueryParameter8 = UriParserKt.safeGetQueryParameter(uri, "dynamic");
            if (strSafeGetQueryParameter8 != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(strSafeGetQueryParameter8)) != null) {
                requestParams.setWaitGeckoUpdate(DynamicType.INSTANCE.asWaitGeckoUpdate(intOrNull.intValue()));
            }
        }
        if (requestParams.getAccessKey().length() == 0) {
            String strSafeGetQueryParameter9 = UriParserKt.safeGetQueryParameter(uri, "accessKey");
            if (strSafeGetQueryParameter9 == null) {
                strSafeGetQueryParameter9 = "";
            }
            requestParams.setAccessKey(strSafeGetQueryParameter9);
        }
        String channel = requestParams.getChannel();
        if (channel == null || channel.length() == 0 || (bundle = requestParams.getBundle()) == null || bundle.length() == 0) {
            String strSafeGetQueryParameter10 = UriParserKt.safeGetQueryParameter(uri, "channel");
            String strSafeGetQueryParameter11 = UriParserKt.safeGetQueryParameter(uri, "bundle");
            if (strSafeGetQueryParameter10 != null && strSafeGetQueryParameter10.length() != 0 && strSafeGetQueryParameter11 != null && strSafeGetQueryParameter11.length() != 0) {
                requestParams.setChannel(strSafeGetQueryParameter10);
                requestParams.setBundle(strSafeGetQueryParameter11);
            }
        }
    }

    public final String handleSchemaCase(String url, RequestParams params, Uri finalUri) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(params, "params");
        if (!StringsKt__StringsJVMKt.startsWith$default(url, "http", false, 2, null)) {
            if (finalUri == null) {
                finalUri = Uri.parse(url);
            }
            Intrinsics.checkNotNullExpressionValue(finalUri, "finalUri");
            parseUriParams(params, finalUri);
            String surl = getSurl(finalUri);
            if (surl == null) {
                return "";
            }
            return surl;
        }
        return url;
    }
}
