package X;

import android.net.Uri;
import com.bytedance.commerce.base.string.StringUtilKt;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.028K, reason: invalid class name */
/* loaded from: classes.dex */
public final class C028K {
    public static final Uri LIZ(boolean z, Map params, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "<this>");
        Intrinsics.checkNotNullParameter(params, "params");
        Uri.Builder builderBuildUpon = uri.buildUpon();
        if (z) {
            Map mutableMap = MapsKt__MapsKt.toMutableMap(params);
            builderBuildUpon.clearQuery();
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
            for (String str : queryParameterNames) {
                if (!params.containsKey(str)) {
                    mutableMap.put(str, uri.getQueryParameter(str));
                }
            }
            params = mutableMap;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : params.entrySet()) {
            if (StringUtilKt.isNotNullOrEmpty((String) entry.getValue())) {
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
