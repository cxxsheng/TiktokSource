package X;

import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.022C, reason: invalid class name */
/* loaded from: classes.dex */
public final class C022C<T> implements Observer {
    public final /* synthetic */ Function1<T, Unit> a;

    /* JADX WARN: Multi-variable type inference failed */
    public C022C(Function1<? super T, Unit> function1) {
        this.a = function1;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(T t2) {
        if (t2 != null) {
            this.a.invoke(t2);
        }
    }
}
