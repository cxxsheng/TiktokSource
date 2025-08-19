package X;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DCS, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DCS {
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0bGE] */
    public static final C970790bGE LIZ(final Function0 onLoading, final Function1 onError, final Function2 onSuccess) {
        Intrinsics.checkNotNullParameter(onLoading, "onLoading");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        return new C1DCO<Object>() { // from class: X.0bGE
            @Override // X.C1DCO
            public final void onLoading() {
                onLoading.invoke();
            }

            @Override // X.C1DCO
            public final void onError(Throwable th) {
                onError.invoke(th);
            }

            @Override // X.C1DCO
            public final void LIZ(List<Object> list, boolean z) {
                onSuccess.invoke(list, Boolean.valueOf(z));
            }
        };
    }
}
