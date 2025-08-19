package X;

import com.bytedance.android.annie.bridge.FetchTimingSession;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nC5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1429500nC5 {
    public static FetchTimingSession LIZ(boolean z) {
        if (!z) {
            return null;
        }
        try {
            FetchTimingSession fetchTimingSession = new FetchTimingSession();
            fetchTimingSession.recordJsbStartTiming();
            return fetchTimingSession;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ann.br.fet18", "c", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return null;
        }
    }

    public static FetchTimingSession LIZIZ(JsonObject params) {
        Intrinsics.checkNotNullParameter(params, "params");
        JsonPrimitive asJsonPrimitive = params.getAsJsonPrimitive("enable_timing");
        if (asJsonPrimitive == null || !asJsonPrimitive.isBoolean()) {
            return null;
        }
        boolean asBoolean = asJsonPrimitive.getAsBoolean();
        FetchTimingSession.Companion.getClass();
        return LIZ(asBoolean);
    }
}
