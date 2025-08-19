package X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZTq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C904510ZTq {
    public static final Map<Long, C0ZUV> LIZ = new LinkedHashMap();

    public static void LIZ(long j, C0ZUV resolutionInfo) {
        Intrinsics.checkNotNullParameter(resolutionInfo, "resolutionInfo");
        LIZ.put(Long.valueOf(j), resolutionInfo);
    }
}
