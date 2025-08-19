package X;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vLf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1742960vLf {
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0JdF] */
    public static final C500500JdF LIZ(final Function0 onLoading, final Function1 onError, final Function2 onSuccess) {
        Intrinsics.checkNotNullParameter(onLoading, "onLoading");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        return new InterfaceC1742980vLh<Object>() { // from class: X.0JdF
            @Override // X.InterfaceC1742980vLh
            public final void onLoading() {
                onLoading.invoke();
            }

            @Override // X.InterfaceC1742980vLh
            public final void onError(Throwable th) {
                onError.invoke(th);
            }

            @Override // X.InterfaceC1742980vLh
            public final void LIZ(List<Object> list, boolean z) {
                onSuccess.invoke(list, Boolean.valueOf(z));
            }
        };
    }
}
