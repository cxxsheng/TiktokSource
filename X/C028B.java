package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.net.URLDecoder;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.028B, reason: invalid class name */
/* loaded from: classes.dex */
public final class C028B {
    public static final Set<String> LJ(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "<this>");
        if (!uri.isHierarchical()) {
            return null;
        }
        return uri.getQueryParameterNames();
    }

    public static final Uri LJI(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "<this>");
        if (!uri.isHierarchical()) {
            return uri;
        }
        Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
        Intrinsics.checkNotNullExpressionValue(builderClearQuery, "clearQuery(...)");
        for (String str : uri.getQueryParameterNames()) {
            if (!Intrinsics.areEqual(str, "source_btm_token")) {
                Iterator<String> it = uri.getQueryParameters(str).iterator();
                while (it.hasNext()) {
                    builderClearQuery.appendQueryParameter(str, it.next());
                }
            }
        }
        Uri uriBuild = builderClearQuery.build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
        return uriBuild;
    }

    public static final String LJFF(Uri uri, String key) {
        Intrinsics.checkNotNullParameter(uri, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (!uri.isHierarchical()) {
            return null;
        }
        return uri.getQueryParameter(key);
    }

    public static Uri LIZLLL(Uri uri, Map params) {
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
            CharSequence charSequence = (CharSequence) entry.getValue();
            if (charSequence != null && charSequence.length() != 0) {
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

    public static final String LIZIZ(String str, String str2, String str3) {
        boolean z;
        boolean z2;
        boolean z3 = false;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            if (str2.length() == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2) {
                if (str3 == null || str3.length() == 0) {
                    z3 = true;
                }
                if (!z3) {
                    try {
                        Uri uri = Uri.parse(str);
                        Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
                        builderBuildUpon.clearQuery();
                        Set<String> queryParameterNames = uri.getQueryParameterNames();
                        Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
                        for (String str4 : queryParameterNames) {
                            if (!Intrinsics.areEqual(str2, str4)) {
                                builderBuildUpon.appendQueryParameter(str4, uri.getQueryParameter(str4));
                            }
                        }
                        builderBuildUpon.appendQueryParameter(str2, str3);
                        str = builderBuildUpon.build().toString();
                        return str;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.uti.SchemaUtilsKt", "appendParameterToSchema", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            }
        }
        return str;
    }

    public static final Uri LIZJ(Uri uri, String str, String str2) {
        boolean z;
        Intrinsics.checkNotNullParameter(uri, "<this>");
        boolean z2 = false;
        if (str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            if (str2.length() == 0) {
                z2 = true;
            }
            if (!z2 && uri.isHierarchical()) {
                try {
                    Uri.Builder builderBuildUpon = uri.buildUpon();
                    builderBuildUpon.clearQuery();
                    Set<String> queryParameterNames = uri.getQueryParameterNames();
                    Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
                    for (String str3 : queryParameterNames) {
                        if (!Intrinsics.areEqual(str, str3)) {
                            builderBuildUpon.appendQueryParameter(str3, uri.getQueryParameter(str3));
                        }
                    }
                    builderBuildUpon.appendQueryParameter(str, str2);
                    Uri uriBuild = builderBuildUpon.build();
                    Intrinsics.checkNotNull(uriBuild);
                    return uriBuild;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.uti.SchemaUtilsKt", "appendParameterToUri", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
        return uri;
    }

    public static final Uri LIZ(Uri uri, String urlName, Map<String, String> addParams, boolean z) {
        Intrinsics.checkNotNullParameter(uri, "<this>");
        Intrinsics.checkNotNullParameter(urlName, "urlName");
        Intrinsics.checkNotNullParameter(addParams, "addParams");
        if (!uri.isHierarchical()) {
            return uri;
        }
        Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
        Intrinsics.checkNotNullExpressionValue(builderClearQuery, "clearQuery(...)");
        String queryParameter = uri.getQueryParameter(urlName);
        for (String str : uri.getQueryParameterNames()) {
            if (!Intrinsics.areEqual(str, urlName)) {
                Iterator<String> it = uri.getQueryParameters(str).iterator();
                while (it.hasNext()) {
                    builderClearQuery.appendQueryParameter(str, it.next());
                }
            }
        }
        if (z) {
            try {
                queryParameter = URLDecoder.decode(queryParameter, "UTF-8");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.uti.SchemaUtilsKt", "addQueryParameterToUrlInSchema", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        Uri.Builder builderBuildUpon = Uri.parse(queryParameter).buildUpon();
        for (String str2 : addParams.keySet()) {
            builderBuildUpon.appendQueryParameter(str2, addParams.get(str2));
        }
        Result.m1866constructorimpl(builderClearQuery.appendQueryParameter(urlName, builderBuildUpon.build().toString()));
        Uri uriBuild = builderClearQuery.build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
        return uriBuild;
    }
}
