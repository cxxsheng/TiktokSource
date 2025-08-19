package X;

import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15mi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20663715mi {
    public static final HashMap<String, C20665115mw> LIZ = new HashMap<>();

    public static C20665115mw LIZIZ(String monitorName) {
        Intrinsics.checkNotNullParameter(monitorName, "monitorName");
        return LIZ.get(monitorName);
    }

    public static void LIZ(String monitorName, String eventName) {
        Intrinsics.checkNotNullParameter(monitorName, "monitorName");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (monitorName.length() == 0) {
            return;
        }
        LIZ.put(monitorName, new C20665115mw(eventName));
    }
}
