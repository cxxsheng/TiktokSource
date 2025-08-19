package X;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08CP, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08CP {
    @JvmStatic
    public static C08CQ LIZ(Function1 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        C0LWJ c0lwj = new C0LWJ();
        block.invoke(c0lwj);
        return new C08CQ(c0lwj);
    }
}
