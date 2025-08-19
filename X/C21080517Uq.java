package X;

import io.reactivex.functions.BiConsumer;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Uq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21080517Uq implements BiConsumer {
    public final /* synthetic */ Function2 a;

    public C21080517Uq(Function2 function) {
        Intrinsics.checkNotNullParameter(function, "function");
        this.a = function;
    }

    @Override // io.reactivex.functions.BiConsumer
    public final /* synthetic */ void accept(Object obj, Object obj2) {
        this.a.invoke(obj, obj2);
    }
}
