package X;

import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.rank.api.ab.HotsoonVideoOutFeedReRankAb;
import com.ss.android.ugc.aweme.rank.impl.video.OutFeedVideoDelegateImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.13Gi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class RunnableC20024113Gi implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ OutFeedVideoDelegateImpl a;

    public RunnableC20024113Gi(OutFeedVideoDelegateImpl outFeedVideoDelegateImpl) {
        this.a = outFeedVideoDelegateImpl;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.LIZJ(2);
        OutFeedVideoDelegateImpl outFeedVideoDelegateImpl = this.a;
        QmiHandler.removeCallbacksAndMessages2(outFeedVideoDelegateImpl.LIZJ, null);
        outFeedVideoDelegateImpl.LIZJ.postDelayed(new RunnableC20024113Gi(outFeedVideoDelegateImpl), HotsoonVideoOutFeedReRankAb.LIZ().LJFF() * 1000);
    }
}
