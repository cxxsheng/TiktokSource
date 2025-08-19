package X;

import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.follow.tetris.component.notice.bottom.FollowRedPointHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1D7Y, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1D7Y<T> implements Observer {
    public static final C1D7Y<T> a = new C1D7Y<>();

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        if (Intrinsics.areEqual(obj, "FOLLOW")) {
            FollowRedPointHelper followRedPointHelper = FollowRedPointHelper.LIZ;
            FollowRedPointHelper.LIZLLL();
        }
    }
}
