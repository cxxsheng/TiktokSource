package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0I2s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C464350I2s {
    public static final Gson LIZ;

    static {
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.excludeFieldsWithModifiers(128, 8);
        Gson gsonCreate = gsonBuilder.create();
        Intrinsics.checkNotNullExpressionValue(gsonCreate, "create(...)");
        LIZ = gsonCreate;
        GsonBuilder gsonBuilder2 = new GsonBuilder();
        gsonBuilder2.disableHtmlEscaping();
        gsonBuilder2.excludeFieldsWithModifiers(128, 8);
        Intrinsics.checkNotNullExpressionValue(gsonBuilder2.create(), "create(...)");
    }

    public static String LIZ(Object obj) {
        try {
            return LIZ.toJson(obj);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.sa.sm.ut.gs.GsonUtils", "saf1tj", "java/lang/Throwable", ProfileManager.VERSION);
            return "";
        }
    }
}
