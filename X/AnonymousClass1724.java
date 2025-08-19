package X;

import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1724, reason: invalid class name */
/* loaded from: classes39.dex */
public final class AnonymousClass1724 {
    public static final List<String> LIZ(AnonymousClass1723 anonymousClass1723) {
        Intrinsics.checkNotNullParameter(anonymousClass1723, "<this>");
        List<String> data = anonymousClass1723.getData();
        if (data != null) {
            return CollectionsKt___CollectionsKt.toList(data);
        }
        return null;
    }
}
