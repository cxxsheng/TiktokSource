package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedCoverPresenter;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.radar.SimRadar;

/* renamed from: X.0tJb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class RunnableC1664800tJb implements Runnable {
    public CallbackRunnable _d_p;
    public final Long a = PlayerSettingCenter.getFeedCoverDelayShowForPreRender();
    public boolean b;
    public boolean c;
    public boolean d;
    public final /* synthetic */ FeedCoverPresenter e;

    @Override // java.lang.Runnable
    public final void run() {
        QLiveData<String> qLiveData;
        this.b = false;
        String aid = null;
        if (this.c && this.d) {
            FeedItemFragmentVM feedItemFragmentVM = this.e.h;
            if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.s5) != null) {
                StringBuilder sb = StringBuilderCache.get();
                Aweme aweme = this.e.g;
                if (aweme != null) {
                    aid = aweme.getAid();
                }
                sb.append(aid);
                sb.append(" CoverDelayShow");
                qLiveData.setValue(StringBuilderCache.release(sb));
                return;
            }
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        Aweme aweme2 = this.e.g;
        if (aweme2 != null) {
            aid = aweme2.getAid();
        }
        sb2.append(aid);
        sb2.append(" tryShowCoverAfterDelay but isFilterByDelayShow=");
        sb2.append(this.c);
        sb2.append(" and isCoverShow=");
        sb2.append(this.d);
        SimRadar.keyScan("SimPlayer", StringBuilderCache.release(sb2), new Object[0]);
    }

    public RunnableC1664800tJb(FeedCoverPresenter feedCoverPresenter) {
        this.e = feedCoverPresenter;
    }
}
