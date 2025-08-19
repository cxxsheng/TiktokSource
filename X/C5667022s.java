package X;

import io.reactivex.functions.Consumer;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.022s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5667022s implements Consumer {
    public final /* synthetic */ Function1 a;

    public C5667022s(Function1 function) {
        Intrinsics.checkNotNullParameter(function, "function");
        this.a = function;
    }

    @Override // io.reactivex.functions.Consumer
    public final /* synthetic */ void accept(Object obj) {
        this.a.invoke(obj);
    }
}
