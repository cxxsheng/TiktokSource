package X;

import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.028Y, reason: invalid class name */
/* loaded from: classes.dex */
public final class C028Y {
    public static String LIZ(String schema, List pairs) {
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(pairs, "pairs");
        Uri uri = Uri.parse(schema);
        Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
        for (String str : uri.getQueryParameterNames()) {
            if (!Intrinsics.areEqual("common_track_params", str)) {
                builderClearQuery.appendQueryParameter(str, uri.getQueryParameter(str));
            }
        }
        try {
            String queryParameter = uri.getQueryParameter("common_track_params");
            if (queryParameter != null) {
                jSONObject = new JSONObject(queryParameter);
            } else {
                jSONObject = new JSONObject();
            }
            Iterator it = pairs.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                jSONObject.put((String) pair.getFirst(), pair.getSecond());
            }
            builderClearQuery.appendQueryParameter("common_track_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            String string = builderClearQuery.build().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.col.uti.col14", "uful1scmpar", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return schema;
        }
    }

    public static String LIZIZ(String schema, List pairs) {
        String string;
        String queryParameter;
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(pairs, "pairs");
        Uri uri = Uri.parse(schema);
        Intrinsics.checkNotNull(uri);
        String queryParameter2 = uri.getQueryParameter("guide_context");
        if (queryParameter2 != null) {
            try {
                string = JSONObjectProtectorUtils.getString(JSONObjectProtectorUtils.getJSONObject(new JSONObject(queryParameter2), "half_screen"), "content_url");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.col.uti.col14", "gcon2ur", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                Result.m1865boximpl(objCreateFailure);
            }
        } else {
            string = null;
        }
        if (string != null) {
            String strLIZ = LIZ(string, pairs);
            String queryParameter3 = uri.getQueryParameter("guide_context");
            if (queryParameter3 != null) {
                try {
                    JSONObject jSONObject = new JSONObject(queryParameter3);
                    JSONObjectProtectorUtils.getJSONObject(jSONObject, "half_screen").put("content_url", strLIZ);
                    Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
                    for (String str : uri.getQueryParameterNames()) {
                        if (Intrinsics.areEqual("guide_context", str)) {
                            queryParameter = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                        } else {
                            queryParameter = uri.getQueryParameter(str);
                        }
                        builderClearQuery.appendQueryParameter(str, queryParameter);
                    }
                    Uri uriBuild = builderClearQuery.build();
                    Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
                    uri = uriBuild;
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.col.uti.col14", "ucon2ur", "java/lang/Throwable", ProfileManager.VERSION);
                    Object objCreateFailure2 = ResultKt.createFailure(th2);
                    Result.m1866constructorimpl(objCreateFailure2);
                    Result.m1865boximpl(objCreateFailure2);
                }
            }
            String string2 = uri.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            return string2;
        }
        return schema;
    }
}
