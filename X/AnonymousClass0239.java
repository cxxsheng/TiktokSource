package X;

import io.reactivex.functions.Consumer;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0239, reason: invalid class name */
/* loaded from: classes.dex */
public final /* synthetic */ class AnonymousClass0239 implements Consumer {
    public final /* synthetic */ Function1 a;

    public AnonymousClass0239(Function1 function) {
        Intrinsics.checkNotNullParameter(function, "function");
        this.a = function;
    }

    @Override // io.reactivex.functions.Consumer
    public final /* synthetic */ void accept(Object obj) {
        this.a.invoke(obj);
    }
}
