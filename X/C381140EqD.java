package X;

import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EqD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C381140EqD {
    public static C381150EqE LIZIZ(Map data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return new C381150EqE(null, data);
    }

    public static C381150EqE LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        return new C381150EqE(new RuntimeException(msg), MapsKt__MapsKt.emptyMap());
    }
}
