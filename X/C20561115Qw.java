package X;

import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15Qw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20561115Qw {
    public static final HashMap<String, String> LIZ = new HashMap<>();

    public static boolean LIZ(String eventKey) {
        Intrinsics.checkNotNullParameter(eventKey, "eventKey");
        HashMap<String, String> map = LIZ;
        if (!map.containsKey(eventKey)) {
            map.put(eventKey, "0");
            return false;
        }
        return true;
    }
}
