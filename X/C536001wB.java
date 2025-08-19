package X;

import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01wB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C536001wB extends WeakReference<Function1<? super FollowStatus, ? extends Unit>> implements Observer<FollowStatus> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C536001wB(Function1<? super FollowStatus, Unit> block) {
        super(block);
        Intrinsics.checkNotNullParameter(block, "block");
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object t2) {
        Intrinsics.checkNotNullParameter(t2, "t");
        Function1<? super FollowStatus, ? extends Unit> function1 = get();
        if (function1 != null) {
            function1.invoke(t2);
        }
    }
}
