package X;

import android.net.Uri;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.028V, reason: invalid class name */
/* loaded from: classes.dex */
public final class C028V {
    public static String LIZIZ(String str, Map params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
        HashMap map = (HashMap) params;
        for (String str2 : map.keySet()) {
            builderBuildUpon.appendQueryParameter(str2, (String) map.get(str2));
        }
        return builderBuildUpon.toString();
    }

    public static String LIZ(String str, Map params) {
        Uri uriBuild;
        Intrinsics.checkNotNullParameter(params, "params");
        String str2 = "";
        if (str == null) {
            return "";
        }
        Uri uri = Uri.parse(str);
        Intrinsics.checkNotNull(uri);
        Intrinsics.checkNotNullParameter(uri, "uri");
        if (uri.getQueryParameterNames() != null && uri.getQueryParameterNames().size() > 0) {
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
            for (String str3 : queryParameterNames) {
                if (!Intrinsics.areEqual("url", str3) && !Intrinsics.areEqual("fallback_url", str3)) {
                    builderClearQuery.appendQueryParameter(str3, uri.getQueryParameter(str3));
                }
            }
            uriBuild = builderClearQuery.build();
            Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
        } else {
            uriBuild = uri;
        }
        Uri.Builder builderBuildUpon = uriBuild.buildUpon();
        String queryParameter = uri.getQueryParameter("url");
        if (queryParameter == null) {
            queryParameter = "";
        }
        builderBuildUpon.appendQueryParameter("url", LIZIZ(queryParameter, params));
        String queryParameter2 = uri.getQueryParameter("fallback_url");
        if (queryParameter2 != null) {
            str2 = queryParameter2;
        }
        builderBuildUpon.appendQueryParameter("fallback_url", LIZIZ(str2, params));
        HashMap map = (HashMap) params;
        String str4 = (String) map.get("wallet_enter_from");
        if (str4 != null) {
            builderBuildUpon.appendQueryParameter("wallet_enter_from", str4);
        }
        String str5 = (String) map.get("sub_title_extra");
        if (str5 != null) {
            builderBuildUpon.appendQueryParameter("sub_title_extra", str5);
        }
        String str6 = (String) map.get("show_page");
        if (str6 != null) {
            builderBuildUpon.appendQueryParameter("show_page", str6);
        }
        return builderBuildUpon.toString();
    }
}
