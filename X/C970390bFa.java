package X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bFa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C970390bFa {
    public static final Map<String, Integer> LIZ = new LinkedHashMap();

    public static void LIZ(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        LIZ.put(conversationId, 1);
    }
}
