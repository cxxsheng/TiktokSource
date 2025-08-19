package X;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.1DBq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2255991DBq {
    public static final String LIZ(String str, String content) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(content, "content");
        return StringsKt__StringsJVMKt.replace$default(str, "%lu", content, false, 4, (Object) null);
    }
}
