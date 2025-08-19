package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CxL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C334600CxL {
    public static final /* synthetic */ int LIZ = 0;

    public static Object LIZ(Object obj) {
        if (obj instanceof String) {
            if (((CharSequence) obj).length() == 0 || Intrinsics.areEqual("null", obj)) {
                return "";
            }
            return obj;
        }
        return obj;
    }
}
