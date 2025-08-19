package X;

import android.util.LruCache;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.feed.model.reward.InspireInfo;
import com.ss.android.ugc.aweme.rewarded_ad.feed.FeedAdRewardNativePendantV2State;
import com.ss.android.ugc.aweme.rewarded_ad.feed.FeedAdRewardPendantShowStyle;
import java.lang.ref.WeakReference;

/* renamed from: X.03oB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C996003oB extends ViewModel {
    public static final LruCache<Integer, WeakReference<C996003oB>> f = new LruCache<>(10);
    public final MutableLiveData<InspireInfo> a = new MutableLiveData<>();
    public final MutableLiveData<FeedAdRewardPendantShowStyle> b = new MutableLiveData<>();
    public final MutableLiveData<C969303js> c = new MutableLiveData<>();
    public final MutableLiveData<C412490Fzg> d = new MutableLiveData<>();
    public final MutableLiveData<FeedAdRewardNativePendantV2State> e = new MutableLiveData<>();
}
