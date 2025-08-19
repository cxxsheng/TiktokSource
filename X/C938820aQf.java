package X;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aQf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C938820aQf {
    @JvmStatic
    public static void LIZ(String method, Class dataType) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(dataType, "dataType");
        ((ConcurrentHashMap) C938850aQi.LIZ).put(method, dataType);
    }
}
