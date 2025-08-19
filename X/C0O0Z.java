package X;

import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0O0Z, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0O0Z {
    public static final Gson LIZ = new Gson();

    public static final Object LIZ(JsonObject jsonObject, Class classOfT) {
        Intrinsics.checkNotNullParameter(classOfT, "classOfT");
        Object objFromJson = null;
        if (jsonObject == null) {
            return null;
        }
        try {
            objFromJson = LIZ.fromJson((JsonElement) jsonObject, (Class<Object>) classOfT);
            return objFromJson;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.wi.ba.dyn8.uti.dyn19", "saffj", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
            return objFromJson;
        }
    }

    public static final Object LIZIZ(Class classOfT, String str) {
        Intrinsics.checkNotNullParameter(classOfT, "classOfT");
        Object objFromJson = null;
        if (str == null) {
            return null;
        }
        try {
            objFromJson = LIZ.fromJson(str, classOfT);
            return objFromJson;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.wi.ba.dyn8.uti.dyn19", "saffj", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
            return objFromJson;
        }
    }
}
