package X;

import O.O;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gEz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1162220gEz {
    public static String LIZIZ(String str) {
        try {
            Uri uri = Uri.parse(str);
            LuckyDogLogger.i(" UriUtils", "removeQueryParameterSafely call");
            Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
            Intrinsics.checkExpressionValueIsNotNull(builderClearQuery, "uri.buildUpon().clearQuery()");
            for (String str2 : uri.getQueryParameterNames()) {
                if (!Intrinsics.areEqual(str2, "device_platform")) {
                    Iterator<String> it = uri.getQueryParameters(str2).iterator();
                    while (it.hasNext()) {
                        builderClearQuery.appendQueryParameter(str2, it.next());
                    }
                } else {
                    builderClearQuery.appendQueryParameter(str2, "");
                }
            }
            String string = builderClearQuery.toString();
            Intrinsics.checkExpressionValueIsNotNull(string, "builder.toString()");
            return string;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.api.uti.uri1", "removeQueryParameterSafely", "java/lang/Exception", ProfileManager.VERSION);
            LuckyDogLogger.e(" UriUtils", "remove query error, return origin url");
            return str;
        }
    }

    public static String LIZ(String str, String str2, String str3) {
        try {
            Uri uri = Uri.parse(str);
            Intrinsics.checkExpressionValueIsNotNull(uri, "uri");
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            if (!queryParameterNames.contains(str2)) {
                LuckyDogLogger.i(" UriUtils", "append query directly");
                String string = uri.buildUpon().appendQueryParameter(str2, str3).toString();
                Intrinsics.checkExpressionValueIsNotNull(string, "uri.buildUpon().appendQu…y, queryValue).toString()");
                return string;
            }
            if (TextUtils.equals(uri.getQueryParameter(str2), str3)) {
                LuckyDogLogger.i(" UriUtils", "query equals, return origin url");
                return str;
            }
            LuckyDogLogger.i(" UriUtils", O.C("query:", uri.getQuery()));
            HashMap map = new HashMap();
            for (String key : queryParameterNames) {
                if (!TextUtils.equals(key, str2)) {
                    String queryParameter = uri.getQueryParameter(key);
                    if (queryParameter == null) {
                        queryParameter = "";
                    }
                    Intrinsics.checkExpressionValueIsNotNull(key, "key");
                    map.put(key, queryParameter);
                }
            }
            String string2 = uri.buildUpon().clearQuery().toString();
            Intrinsics.checkExpressionValueIsNotNull(string2, "uri.buildUpon().clearQuery().toString()");
            Uri.Builder builderBuildUpon = Uri.parse(string2).buildUpon();
            for (Map.Entry entry : map.entrySet()) {
                builderBuildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
            }
            builderBuildUpon.appendQueryParameter(str2, str3);
            String string3 = builderBuildUpon.build().toString();
            Intrinsics.checkExpressionValueIsNotNull(string3, "builder.build().toString()");
            return string3;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.uti.uri1", "appendOrReplaceQuery", "java/lang/Throwable", ProfileManager.VERSION);
            LuckyDogLogger.e(" UriUtils", "append or replace query error, return origin url");
            return str;
        }
    }
}
