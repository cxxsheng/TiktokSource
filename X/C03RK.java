package X;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.03RK, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03RK {
    public static void onEvent(C03RD c03rd, String category, String tag, String str, long j, long j2, String str2) {
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(tag, "tag");
    }

    public static void onMiscEvent(C03RD c03rd, String logType, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(logType, "logType");
    }
}
