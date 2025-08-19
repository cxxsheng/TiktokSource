package X;

import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.rewarded_ad.feed.nonad.FeedRewardVideoPendantManager;
import com.ss.android.ugc.aweme.rewarded_ad.feed.nonad.RewardVideoDualWidgetInfo;
import com.ss.android.ugc.aweme.rewarded_ad.utils.FifoMap;
import com.ss.android.ugc.aweme.rewarded_ad.utils.RewardedAdTimer;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.19AO, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19AO extends ViewModel {
    public static final /* synthetic */ int k = 0;
    public RewardVideoDualWidgetInfo d;
    public FeedRewardVideoPendantManager e;
    public boolean j;
    public final AtomicInteger a = new AtomicInteger(0);
    public final C1673830tYA<Map<String, Long>> b = new C1673830tYA<>("finishedAwemeSet");
    public final C1673830tYA<Set<String>> c = new C1673830tYA<>("unfinishedAwemeSet");
    public final AtomicReference<Boolean> f = new AtomicReference<>(Boolean.FALSE);
    public final FifoMap<String, RewardedAdTimer> g = new FifoMap<>(AnonymousClass0195.LIZ().LJFF());
    public final AtomicBoolean h = new AtomicBoolean(false);
    public final AtomicBoolean i = new AtomicBoolean(false);

    public final void Yk1() {
        Map<String, Long> value = this.b.getValue();
        if (value != null) {
            value.clear();
        }
        Set<String> value2 = this.c.getValue();
        if (value2 != null) {
            value2.clear();
        }
        this.e = null;
        this.d = null;
        this.h.set(false);
        this.i.set(false);
    }
}
