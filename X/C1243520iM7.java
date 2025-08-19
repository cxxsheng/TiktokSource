package X;

import java.util.HashMap;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0iM7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1243520iM7 {
    public static final HashMap<String, String> LIZ = new HashMap<>();

    static {
        LIZ("api_keeper", "4.0.31");
        LIZ("timonbase", "4.0.28");
        LIZ("process_killer", "4.0.3");
        LIZ("bpea", "4.0.0");
        LIZ("permission", "4.0.21.1-bugfix");
        LIZ("clipboard", "4.0.6");
    }

    @JvmStatic
    public static final void LIZ(String str, String str2) {
        LIZ.put(str, str2);
    }
}
