package X;

import com.bytedance.vmsdk.worker.JsWorker;
import com.google.gson.reflect.TypeToken;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yq5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1877140yq5<T> {
    public final C1877100yq1 LIZ;
    public final TypeToken<T> LIZIZ;
    public final InterfaceC1877180yq9<T> LIZJ;
    public final Lazy LIZLLL;
    public long LJ;

    public final JsWorker LIZ() {
        return (JsWorker) this.LIZLLL.getValue();
    }

    public C1877140yq5(C1877100yq1 input, C1877190yqA typeToken, C1877120yq3 listener) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(typeToken, "typeToken");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ = input;
        this.LIZIZ = typeToken;
        this.LIZJ = listener;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, (C1877140yq5<Object>) 272));
    }
}
