package X;

import java.util.function.Predicate;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UqW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C789010UqW implements Predicate {
    public final /* synthetic */ Function1 LIZ;

    public C789010UqW(Function1 function) {
        Intrinsics.checkNotNullParameter(function, "function");
        this.LIZ = function;
    }

    @Override // java.util.function.Predicate
    public final /* synthetic */ boolean test(Object obj) {
        return ((Boolean) this.LIZ.invoke(obj)).booleanValue();
    }
}
