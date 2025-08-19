package X;

import Y.ARunnableS165S0200000_33;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.feed.experiment.AggregatedPlayerRefactorExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBaseParam;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.util.QExecutor;

/* renamed from: X.0t3H, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public abstract class AbstractC1654680t3H<T extends FeedPlayBaseParam> extends AbstractC1654690t3I<T> {
    public final VideoItemParams b;

    public boolean LIZJ() {
        if (C21621719cq.LJIL(this.b.LJJJIL()) && !AggregatedPlayerRefactorExperiment.LIZIZ(this.b.LJJJIL())) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1654690t3I, androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        FeedPlayBaseParam feedPlayBaseParam = (FeedPlayBaseParam) obj;
        if (LIZIZ(this.b, feedPlayBaseParam.getId()) && LIZJ()) {
            if (this.a) {
                QExecutor.INSTANCE.LIZIZ().post(new ARunnableS165S0200000_33(this, feedPlayBaseParam, 6));
            } else {
                LIZ(feedPlayBaseParam);
            }
        }
    }

    public AbstractC1654680t3H(VideoItemParams videoItemParams, boolean z) {
        super(z);
        this.b = videoItemParams;
    }

    public boolean LIZIZ(VideoItemParams videoItemParams, String str) {
        String aid;
        Aweme aweme = videoItemParams.forwardOriginAweme;
        if (aweme != null && aweme.isForwardAweme() && videoItemParams.forwardOriginAweme.getForwardItem() != null) {
            aid = videoItemParams.forwardOriginAweme.getAid();
        } else if (videoItemParams.getAweme() != null) {
            aid = videoItemParams.getAweme().getAid();
        } else {
            aid = null;
        }
        if (videoItemParams.getAweme() != null && !TextUtils.isEmpty(str) && str.equals(aid)) {
            return true;
        }
        return false;
    }
}
