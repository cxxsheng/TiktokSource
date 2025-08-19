package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonParser;
import java.lang.reflect.Type;
import kotlin.Result;
import kotlin.ResultKt;

/* renamed from: X.0iK1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1242220iK1 {
    public static final Gson LIZ = new Gson();
    public static final JsonParser LIZIZ = new JsonParser();

    public static String LJ(Object obj) {
        try {
            return LIZJ(obj);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.squirtle.sec.ut.GsonTools", "tjstr", "java/lang/Exception", ProfileManager.VERSION);
            return LIZJ(JsonNull.INSTANCE);
        }
    }

    public static String LIZJ(Object obj) {
        Object objCreateFailure;
        try {
            objCreateFailure = LIZ.toJson(obj);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.squirtle.sec.ut.GsonTools", "tj", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        String str = (String) objCreateFailure;
        if (str == null) {
            return "";
        }
        return str;
    }

    public static JsonElement LIZLLL(String str) {
        Object objCreateFailure;
        try {
            objCreateFailure = LIZIZ.parse(str);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.squirtle.sec.ut.GsonTools", "toJsonElement", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        return (JsonElement) objCreateFailure;
    }

    public static Object LIZ(String str, Class cls) {
        boolean z;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        try {
            return LIZ.fromJson(str, cls);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.squirtle.sec.ut.GsonTools", "fj", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            Result.m1869exceptionOrNullimpl(objCreateFailure);
            return null;
        }
    }

    public static Object LIZIZ(String str, Type type) {
        boolean z;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        try {
            return LIZ.fromJson(str, type);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.squirtle.sec.ut.GsonTools", "fj", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            Result.m1869exceptionOrNullimpl(objCreateFailure);
            return null;
        }
    }
}
