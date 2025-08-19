package X;

import android.net.Uri;
import androidx.fragment.app.Fragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bTL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C978920bTL {
    public static final boolean LIZJ(Fragment fragment) {
        if (fragment != null && fragment.isAdded() && !fragment.isDetached() && fragment.getActivity() != null && !fragment.isRemoving()) {
            return true;
        }
        return false;
    }

    public static final void LIZLLL(JsonObject jsonObject, String value) {
        Intrinsics.checkNotNullParameter(jsonObject, "<this>");
        Intrinsics.checkNotNullParameter(value, "value");
        jsonObject.addProperty("source_btm_token", value);
    }

    public static final String LIZIZ(Uri uri, String key) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(uri, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Object obj = null;
        try {
            if (!uri.isHierarchical()) {
                uri = null;
            }
            if (uri == null) {
                objCreateFailure = null;
            } else {
                objCreateFailure = uri.getQueryParameter(key);
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bi.top3.top18", "gqpar1saf1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (String) obj;
    }

    public static final void LJ(HashMap<String, String> map, Map<String, ? extends Object> map2) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        if (map2 != null) {
            for (Map.Entry<String, ? extends Object> entry : map2.entrySet()) {
                Object value = entry.getValue();
                if (value != null) {
                    map.put(entry.getKey(), value.toString());
                }
            }
        }
    }

    public static final void LJFF(Map map, JsonObject jsonObject) {
        Intrinsics.checkNotNullParameter(jsonObject, "<this>");
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                Object value = entry.getValue();
                if (value != null) {
                    jsonObject.addProperty((String) entry.getKey(), value.toString());
                }
            }
        }
    }

    public static final Uri LIZ(Uri uri, String queryParameterName, String newValue) {
        Object objCreateFailure;
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(uri, "<this>");
        Intrinsics.checkNotNullParameter(queryParameterName, "queryParameterName");
        Intrinsics.checkNotNullParameter(newValue, "newValue");
        Object obj = null;
        try {
            if (!uri.isHierarchical()) {
                objCreateFailure = uri.buildUpon().build();
            } else {
                Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
                Intrinsics.checkNotNullExpressionValue(builderClearQuery, "clearQuery(...)");
                List<String> queryParameters = null;
                for (String str : uri.getQueryParameterNames()) {
                    if (Intrinsics.areEqual(str, queryParameterName)) {
                        queryParameters = uri.getQueryParameters(str);
                    } else {
                        Iterator<String> it = uri.getQueryParameters(str).iterator();
                        while (it.hasNext()) {
                            builderClearQuery.appendQueryParameter(str, it.next());
                        }
                    }
                }
                if (queryParameters != null) {
                    arrayList = new ArrayList();
                    for (Object obj2 : queryParameters) {
                        if (C1009520cGh.LIZ((String) obj2)) {
                            arrayList.add(obj2);
                        }
                    }
                } else {
                    arrayList = null;
                }
                if (arrayList != null) {
                    arrayList.isEmpty();
                }
                builderClearQuery.appendQueryParameter(queryParameterName, newValue);
                objCreateFailure = builderClearQuery.build();
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bi.top3.top18", "apqpar1saf1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        Uri uri2 = (Uri) obj;
        if (uri2 == null) {
            Uri uriBuild = uri.buildUpon().build();
            Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
            return uriBuild;
        }
        return uri2;
    }
}
