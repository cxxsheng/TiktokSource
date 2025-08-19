package X;

import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ORU, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0ORU<T> implements Observer<C0ORT<? extends T>> {
    public final Function1<T, Unit> a;

    /* JADX WARN: Multi-variable type inference failed */
    public C0ORU(Function1<? super T, Unit> onActionUnhandledContent) {
        Intrinsics.checkNotNullParameter(onActionUnhandledContent, "onActionUnhandledContent");
        this.a = onActionUnhandledContent;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        C0ORT c0ort = (C0ORT) obj;
        if (c0ort != null && !c0ort.LIZIZ) {
            c0ort.LIZIZ = true;
            T t2 = c0ort.LIZ;
            if (t2 != null) {
                this.a.invoke(t2);
            }
        }
    }
}
