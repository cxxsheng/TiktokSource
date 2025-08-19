package X;

import com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0Ygr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class RunnableC884940Ygr implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ BaseSearchMobEvent<BaseSearchMobEvent<Object>> a;

    public RunnableC884940Ygr(BaseSearchMobEvent<BaseSearchMobEvent<Object>> baseSearchMobEvent) {
        this.a = baseSearchMobEvent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.post();
    }
}
