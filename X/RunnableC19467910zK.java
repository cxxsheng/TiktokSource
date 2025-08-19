package X;

import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.following.recent.RecentUpdateActivity;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10zK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class RunnableC19467910zK implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ RecentUpdateActivity a;
    public final /* synthetic */ int b;

    public RunnableC19467910zK(RecentUpdateActivity recentUpdateActivity, int i) {
        this.a = recentUpdateActivity;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.X3().e.getValue() != null) {
            NextLiveData<Long> nextLiveData = this.a.X3().e;
            Long value = this.a.X3().e.getValue();
            Intrinsics.checkNotNull(value);
            nextLiveData.setValue(Long.valueOf(value.longValue() - this.b));
        }
    }
}
