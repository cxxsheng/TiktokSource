package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.model.DynamicType;
import com.bytedance.forest.model.RequestParams;
import com.bytedance.forest.utils.UriParserKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0pnT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1529560pnT {
    public static String LIZ(String str, RequestParams params) {
        Integer intOrNull;
        boolean z;
        String bundle;
        Intrinsics.checkNotNullParameter(params, "params");
        if (str == null) {
            return null;
        }
        if (!StringsKt__StringsJVMKt.startsWith$default(str, "http", false, 2, null)) {
            Uri finalUri = Uri.parse(str);
            Intrinsics.checkNotNullExpressionValue(finalUri, "finalUri");
            String strSafeGetQueryParameter = UriParserKt.safeGetQueryParameter(finalUri, "disable_builtin");
            if (strSafeGetQueryParameter != null) {
                params.setDisableBuiltin(Intrinsics.areEqual(strSafeGetQueryParameter, ProfileManager.VERSION));
            }
            String strSafeGetQueryParameter2 = UriParserKt.safeGetQueryParameter(finalUri, "disable_offline");
            if (strSafeGetQueryParameter2 != null) {
                params.setDisableOffline(Intrinsics.areEqual(strSafeGetQueryParameter2, ProfileManager.VERSION));
            }
            String strSafeGetQueryParameter3 = UriParserKt.safeGetQueryParameter(finalUri, "disable_cdn");
            if (strSafeGetQueryParameter3 != null) {
                params.setDisableCdn(Intrinsics.areEqual(strSafeGetQueryParameter3, ProfileManager.VERSION));
            }
            String strSafeGetQueryParameter4 = UriParserKt.safeGetQueryParameter(finalUri, "only_local");
            if (strSafeGetQueryParameter4 != null) {
                params.setOnlyLocal(Intrinsics.areEqual(strSafeGetQueryParameter4, ProfileManager.VERSION));
            }
            String strSafeGetQueryParameter5 = UriParserKt.safeGetQueryParameter(finalUri, "enable_memory_cache");
            if (strSafeGetQueryParameter5 != null) {
                params.setEnableMemoryCache(Boolean.valueOf(Intrinsics.areEqual(strSafeGetQueryParameter5, ProfileManager.VERSION)));
            }
            String strSafeGetQueryParameter6 = UriParserKt.safeGetQueryParameter(finalUri, "enable_cdn_cache");
            if (strSafeGetQueryParameter6 != null) {
                params.setEnableCDNCache(Boolean.valueOf(Intrinsics.areEqual(strSafeGetQueryParameter6, ProfileManager.VERSION)));
            }
            String strSafeGetQueryParameter7 = UriParserKt.safeGetQueryParameter(finalUri, "wait_gecko_update");
            if (strSafeGetQueryParameter7 != null) {
                params.setWaitGeckoUpdate(Intrinsics.areEqual(strSafeGetQueryParameter7, ProfileManager.VERSION));
            } else {
                String strSafeGetQueryParameter8 = UriParserKt.safeGetQueryParameter(finalUri, "dynamic");
                if (strSafeGetQueryParameter8 != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(strSafeGetQueryParameter8)) != null) {
                    params.setWaitGeckoUpdate(DynamicType.INSTANCE.asWaitGeckoUpdate(intOrNull.intValue()));
                }
            }
            if (params.getAccessKey().length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                String strSafeGetQueryParameter9 = UriParserKt.safeGetQueryParameter(finalUri, "accessKey");
                if (strSafeGetQueryParameter9 == null) {
                    strSafeGetQueryParameter9 = "";
                }
                params.setAccessKey(strSafeGetQueryParameter9);
            }
            String channel = params.getChannel();
            if (channel == null || channel.length() == 0 || (bundle = params.getBundle()) == null || bundle.length() == 0) {
                String strSafeGetQueryParameter10 = UriParserKt.safeGetQueryParameter(finalUri, "channel");
                String strSafeGetQueryParameter11 = UriParserKt.safeGetQueryParameter(finalUri, "bundle");
                if (strSafeGetQueryParameter10 != null && strSafeGetQueryParameter10.length() != 0 && strSafeGetQueryParameter11 != null && strSafeGetQueryParameter11.length() != 0) {
                    params.setChannel(strSafeGetQueryParameter10);
                    params.setBundle(strSafeGetQueryParameter11);
                }
            }
            String strSafeGetQueryParameter12 = UriParserKt.safeGetQueryParameter(finalUri, "url");
            if (strSafeGetQueryParameter12 == null && (strSafeGetQueryParameter12 = UriParserKt.safeGetQueryParameter(finalUri, "surl")) == null) {
                strSafeGetQueryParameter12 = UriParserKt.safeGetQueryParameter(finalUri, "res_url");
            }
            str = Uri.decode(strSafeGetQueryParameter12);
            if (str == null) {
                return "";
            }
        }
        return str;
    }
}
