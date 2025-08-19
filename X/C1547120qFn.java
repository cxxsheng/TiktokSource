package X;

import com.bytedance.android.monitorV2.standard.ContainerStandardApi;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0qFn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1547120qFn {
    public static final ContainerStandardApi LIZ = ContainerStandardApi.INSTANCE;

    public static void LIZ(String monitorId, String key, int i) throws JSONException {
        Intrinsics.checkNotNullParameter(monitorId, "monitorId");
        Intrinsics.checkNotNullParameter(key, "key");
        LIZ.addContext(monitorId, key, i);
    }

    public static void LIZJ(String monitorId, String field, long j) {
        Intrinsics.checkNotNullParameter(monitorId, "monitorId");
        Intrinsics.checkNotNullParameter(field, "field");
        LIZ.collectLong(monitorId, field, j);
    }

    public static void LIZIZ(String monitorId, String key, String value) throws JSONException {
        Intrinsics.checkNotNullParameter(monitorId, "monitorId");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        LIZ.addContext(monitorId, key, value);
    }

    public static void LIZLLL(String monitorId, String field, String value) {
        Intrinsics.checkNotNullParameter(monitorId, "monitorId");
        Intrinsics.checkNotNullParameter(field, "field");
        Intrinsics.checkNotNullParameter(value, "value");
        LIZ.collectString(monitorId, field, value);
    }
}
