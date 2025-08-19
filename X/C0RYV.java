package X;

import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RYV, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RYV {
    public static final float LIZ(C0RYU c0ryu) {
        Intrinsics.checkNotNullParameter(c0ryu, "<this>");
        C0RGJ c0rgj = (C0RGJ) CollectionsKt___CollectionsKt.firstOrNull((List) c0ryu.LIZJ);
        if (c0rgj != null) {
            return c0rgj.LJII;
        }
        C0RYT c0ryt = (C0RYT) CollectionsKt___CollectionsKt.firstOrNull((List) c0ryu.LIZLLL);
        if (c0ryt != null) {
            return c0ryt.LJII;
        }
        return 1.0f;
    }
}
