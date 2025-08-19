package X;

import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.UnconsumedFeedCacheMultiFeedsConfig;
import com.ss.android.ugc.aweme.serviceimpl.CommonFeedServiceImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0iHH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class RunnableC1240520iHH implements Runnable {
    public static final RunnableC1240520iHH a = new RunnableC1240520iHH();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        if (UnconsumedFeedCacheMultiFeedsConfig.LIZIZ) {
            CommonFeedServiceImpl.LJJJ().LJIIIZ().LIZ(4);
        } else {
            CommonFeedServiceImpl.LJJJ().LJI().LIZ(4);
        }
    }
}
