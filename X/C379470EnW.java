package X;

import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EnW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C379470EnW {
    public static C379460EnV LIZ() {
        return new C379460EnV(true, CollectionsKt__CollectionsKt.emptyList());
    }

    public static C379460EnV LIZIZ(List uids) {
        Intrinsics.checkNotNullParameter(uids, "uids");
        return new C379460EnV(false, uids);
    }
}
