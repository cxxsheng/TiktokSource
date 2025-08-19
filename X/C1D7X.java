package X;

import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.follow.tetris.component.notice.bottom.FollowRedPointHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1D7X, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1D7X<T> implements Observer {
    public static final C1D7X<T> a = new C1D7X<>();

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        Integer num = (Integer) obj;
        AbstractC21647719h2 abstractC21647719h2 = FollowRedPointHelper.LJ;
        if (abstractC21647719h2 != null) {
            Intrinsics.checkNotNull(num);
            Integer numValueOf = Integer.valueOf(abstractC21647719h2.il1(num.intValue()));
            if (numValueOf != null && numValueOf.intValue() == 1) {
                FollowRedPointHelper followRedPointHelper = FollowRedPointHelper.LIZ;
                FollowRedPointHelper.LIZLLL();
            }
        }
    }
}
