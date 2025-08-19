package X;

import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EUZ, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0EUZ {
    public static final String LIZ(String str, String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return CollectionsKt___CollectionsKt.joinToString$default(CollectionsKt__CollectionsKt.listOfNotNull((Object[]) new String[]{str, name}), "/", null, null, 0, null, null, 62, null);
    }
}
