package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02yI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C803902yI {
    public static final boolean LIZ(Object obj) {
        if (obj == null || Intrinsics.areEqual(obj, (Object) 0) || Intrinsics.areEqual(obj, "")) {
            return false;
        }
        if ((obj instanceof Number) || (obj instanceof String) || !(obj instanceof Boolean)) {
            return true;
        }
        return ((Boolean) obj).booleanValue();
    }
}
