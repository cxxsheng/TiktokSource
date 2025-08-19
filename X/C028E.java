package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.028E, reason: invalid class name */
/* loaded from: classes.dex */
public final class C028E {
    public static final String LIZ(String str, String value) {
        Object objCreateFailure;
        Uri uriBuild;
        Intrinsics.checkNotNullParameter(value, "value");
        Object obj = null;
        try {
            Uri uri = Uri.parse(str);
            Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
            if (!uri.getQueryParameterNames().contains("trace_session_id")) {
                builderBuildUpon.appendQueryParameter("trace_session_id", value);
            }
            if (builderBuildUpon == null || (uriBuild = builderBuildUpon.build()) == null) {
                objCreateFailure = null;
            } else {
                objCreateFailure = uriBuild.toString();
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.tra16.goo.ut.SchemaUtilKt", "appendParamIfAbsent", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        String str2 = (String) obj;
        if (str2 != null) {
            return str2;
        }
        return str;
    }
}
