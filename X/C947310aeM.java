package X;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aeM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C947310aeM {
    public static boolean LIZ(String str) {
        if (str != null && !Intrinsics.areEqual(str, "") && str.length() != 0) {
            return false;
        }
        return true;
    }

    public static ArrayList LIZIZ(Object obj) {
        if (obj == null) {
            return C948920agx.LJIIJJI(new Object[0]);
        }
        return new ArrayList(new ArrayList((List) obj));
    }
}
