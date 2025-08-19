package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import org.json.JSONObject;

/* renamed from: X.028J, reason: invalid class name */
/* loaded from: classes.dex */
public final class C028J {
    public static final ConcurrentHashMap<String, JSONObject> LIZ = new ConcurrentHashMap<>();

    public static String LIZ(String str) {
        Object objCreateFailure;
        Object obj = null;
        if (str == null) {
            return null;
        }
        try {
            objCreateFailure = Uri.parse(str).buildUpon().clearQuery().build().toString();
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.pre1.ecm65", "guriwitq", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (String) obj;
    }
}
