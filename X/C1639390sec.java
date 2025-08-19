package X;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sec, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1639390sec {
    public final Map<String, String> LIZ;

    public C1639390sec(Map<String, String> headersMap) {
        Intrinsics.checkNotNullParameter(headersMap, "headersMap");
        this.LIZ = headersMap;
    }

    public final void LIZ(String str, String value) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZ.put(str, value);
    }
}
