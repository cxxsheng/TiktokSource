package X;

import android.net.Uri;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.027t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5798027t {
    public static Uri LIZ(Uri uri, Map params) {
        Intrinsics.checkNotNullParameter(uri, "<this>");
        Intrinsics.checkNotNullParameter(params, "params");
        Uri.Builder builderBuildUpon = uri.buildUpon();
        Map mutableMap = MapsKt__MapsKt.toMutableMap(params);
        builderBuildUpon.clearQuery();
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
        for (String str : queryParameterNames) {
            if (!params.containsKey(str)) {
                mutableMap.put(str, uri.getQueryParameter(str));
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : mutableMap.entrySet()) {
            if (StringExtKt.isNotNullOrEmpty((String) entry.getValue())) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            builderBuildUpon.appendQueryParameter((String) entry2.getKey(), (String) entry2.getValue());
        }
        Uri uriBuild = builderBuildUpon.build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
        return uriBuild;
    }
}
