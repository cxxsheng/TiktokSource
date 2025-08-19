package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.03Av, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C842603Av {
    public static final /* synthetic */ int LIZ = 0;

    public static JSONObject LIZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        try {
            return new JSONObject(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.mar.sd.im.ext1.for12", "tjsonob", "java/lang/Exception", ProfileManager.VERSION);
            return new JSONObject();
        }
    }
}
