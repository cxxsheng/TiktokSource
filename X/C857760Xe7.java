package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.oscar.logger.LLog;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xe7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C857760Xe7 {
    public static final Gson LIZ;

    public static Gson LIZ() {
        return LIZ;
    }

    static {
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.excludeFieldsWithModifiers(128, 8);
        Gson gsonCreate = gsonBuilder.create();
        Intrinsics.checkExpressionValueIsNotNull(gsonCreate, "GsonBuilder().excludeFie…Modifier.STATIC).create()");
        LIZ = gsonCreate;
        GsonBuilder gsonBuilder2 = new GsonBuilder();
        gsonBuilder2.disableHtmlEscaping();
        gsonBuilder2.excludeFieldsWithModifiers(128, 8);
        Intrinsics.checkExpressionValueIsNotNull(gsonBuilder2.create(), "GsonBuilder().disableHtm…Modifier.STATIC).create()");
    }

    public static String LIZIZ(Object obj) {
        try {
            return LIZ.toJson(obj);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.os.com.gs.GsonUtils", "saf1tj", "java/lang/Throwable", ProfileManager.VERSION);
            LLog.LJIIIZ.getClass();
            LLog.LJFF("GsonUtils", th, "", new Object[0]);
            return null;
        }
    }
}
