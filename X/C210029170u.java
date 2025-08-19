package X;

import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.170u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C210029170u {
    public static final List<String> LIZ(InterfaceC210028170t interfaceC210028170t) {
        Intrinsics.checkNotNullParameter(interfaceC210028170t, "<this>");
        List<String> data = interfaceC210028170t.getData();
        if (data != null) {
            return CollectionsKt___CollectionsKt.toList(data);
        }
        return null;
    }
}
