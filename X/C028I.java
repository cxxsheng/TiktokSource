package X;

import O.O;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.028I, reason: invalid class name */
/* loaded from: classes.dex */
public final class C028I {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        try {
            Uri uri = Uri.parse(schema);
            return O.C("channel=", uri.getQueryParameter("channel"), "&bundle=", uri.getQueryParameter("bundle"));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bas1.ut.f.sch25", "getLynxPagePath", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return null;
        }
    }

    public static String LIZIZ(String schema, Map map) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(map, "map");
        try {
            Uri uri = Uri.parse(schema);
            Uri.Builder builderBuildUpon = uri.buildUpon();
            for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
                if (uri.getQueryParameter((String) entry.getKey()) == null) {
                    builderBuildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
                }
            }
            String string = builderBuildUpon.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bas1.ut.f.sch25", "uq", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return schema;
        }
    }
}
