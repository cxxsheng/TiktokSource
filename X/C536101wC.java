package X;

import com.ss.android.ugc.aweme.compat.nullable.Observer;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01wC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C536101wC extends WeakReference<Function1<? super C10W7, ? extends Unit>> implements Observer<C10W7> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C536101wC(Function1<? super C10W7, Unit> block) {
        super(block);
        Intrinsics.checkNotNullParameter(block, "block");
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object t2) {
        Intrinsics.checkNotNullParameter(t2, "t");
        Function1<? super C10W7, ? extends Unit> function1 = get();
        if (function1 != null) {
            function1.invoke(t2);
        }
    }
}
