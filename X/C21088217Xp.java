package X;

import io.reactivex.functions.BiConsumer;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Xp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21088217Xp implements BiConsumer {
    public final /* synthetic */ Function2 a;

    public C21088217Xp(Function2 function) {
        Intrinsics.checkNotNullParameter(function, "function");
        this.a = function;
    }

    @Override // io.reactivex.functions.BiConsumer
    public final /* synthetic */ void accept(Object obj, Object obj2) {
        this.a.invoke(obj, obj2);
    }
}
