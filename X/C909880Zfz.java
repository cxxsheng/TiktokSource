package X;

import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zfz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C909880Zfz {
    public static C909840Zfv LIZ(Function1 init) {
        Intrinsics.checkNotNullParameter(init, "init");
        C909860Zfx c909860Zfx = new C909860Zfx(null);
        init.invoke(c909860Zfx);
        STATE state = c909860Zfx.LIZ;
        if (state != 0) {
            return new C909840Zfv(new C909850Zfw(state, MapsKt__MapsKt.toMap(c909860Zfx.LIZIZ), CollectionsKt___CollectionsKt.toList(c909860Zfx.LIZJ)));
        }
        "Required value was null.".toString();
        throw new IllegalArgumentException("Required value was null.");
    }
}
