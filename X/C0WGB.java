package X;

import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WGB, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WGB implements AutoCloseable {
    public final /* synthetic */ C0WGA<Object> a;
    public final /* synthetic */ Function1<Object, Unit> b;

    @Override // java.lang.AutoCloseable
    public final void close() {
        C0WGA<Object> c0wga = this.a;
        Function1<Object, Unit> callback = this.b;
        c0wga.getClass();
        Intrinsics.checkNotNullParameter(callback, "callback");
        ((ArrayList) c0wga.a).remove(callback);
    }

    public C0WGB(C0WGA<Object> c0wga, Function1<Object, Unit> function1) {
        this.a = c0wga;
        this.b = function1;
    }
}
