package com.bytedance.android.ec.core.utils;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes.dex */
public final class SchemaUtilsKt {
    public static final Set<String> getQueryParameterNamesSafely(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "<this>");
        if (!uri.isHierarchical()) {
            return null;
        }
        return uri.getQueryParameterNames();
    }

    public static final HashMap<String, String> getQueryMap(Uri uri) {
        Object obj;
        boolean z;
        Intrinsics.checkNotNullParameter(uri, "<this>");
        Object obj2 = null;
        try {
            HashMap<String, String> map = new HashMap<>();
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
            for (String str : queryParameterNames) {
                boolean z2 = false;
                if (str != null && !StringsKt__StringsKt.isBlank(str)) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z) {
                    String queryParameter = uri.getQueryParameter(str);
                    if (queryParameter == null || StringsKt__StringsKt.isBlank(queryParameter)) {
                        z2 = true;
                    }
                    if (!(!z2)) {
                        queryParameter = null;
                    }
                    if (queryParameter != null) {
                        map.put(str, queryParameter);
                    }
                }
            }
            Result.m1866constructorimpl(map);
            obj = map;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ut.SchemaUtilsKt", "gqma", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            obj = objCreateFailure;
        }
        if (!Result.m1872isFailureimpl(obj)) {
            obj2 = obj;
        }
        HashMap<String, String> map2 = (HashMap) obj2;
        if (map2 == null) {
            return new HashMap<>();
        }
        return map2;
    }

    public static final String getQueryParameterSafely(Uri uri, String key) {
        Intrinsics.checkNotNullParameter(uri, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (!uri.isHierarchical()) {
            return null;
        }
        return uri.getQueryParameter(key);
    }

    public static final Uri removeQueryParameterSafely(Uri uri, String queryParameterName) {
        Intrinsics.checkNotNullParameter(uri, "<this>");
        Intrinsics.checkNotNullParameter(queryParameterName, "queryParameterName");
        if (!uri.isHierarchical()) {
            return uri;
        }
        Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
        Intrinsics.checkNotNullExpressionValue(builderClearQuery, "clearQuery(...)");
        for (String str : uri.getQueryParameterNames()) {
            if (!Intrinsics.areEqual(str, queryParameterName)) {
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
}
