package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Ff1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C399680Ff1 {
    public static final String LIZIZ(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        return GsonProtectorUtils.toJson(new Gson(), obj);
    }

    public static final JSONObject LIZ(String str) {
        try {
            if (C404380Fmb.LJ(str)) {
                return new JSONObject(str);
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.JsonUtilsExtensionKt", "tjsonobornu", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
