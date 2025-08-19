package com.bytedance.android.live.misc;

import X.C5714024n;
import X.InterfaceC1641950sik;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class KTExtendKt {
    /* JADX WARN: Type inference failed for: r1v0, types: [X.024n, X.024n<X.0sik>] */
    public static final C5714024n<InterfaceC1641950sik> LIZ(final InterfaceC1641950sik interfaceC1641950sik) {
        final AFLambdaS396S0000000_38 aFLambdaS396S0000000_38 = AFLambdaS396S0000000_38.get$arr$(15);
        return new Disposable(interfaceC1641950sik, aFLambdaS396S0000000_38) { // from class: X.024n
            public final Function1<T, Unit> a;
            public final WeakReference<T> b;

            @Override // io.reactivex.disposables.Disposable
            public final boolean isDisposed() {
                if (this.b.get() == null) {
                    return true;
                }
                return false;
            }

            @Override // io.reactivex.disposables.Disposable
            public final void dispose() {
                T t2 = this.b.get();
                if (t2 != null) {
                    this.a.invoke(t2);
                }
                this.b.clear();
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(aFLambdaS396S0000000_38, "onDispose");
                this.a = aFLambdaS396S0000000_38;
                this.b = new WeakReference<>(interfaceC1641950sik);
            }
        };
    }
}
