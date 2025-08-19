package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.feed.vm.FeedLoadCoverInfo;

/* renamed from: X.07rr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2038007rr extends ViewModel {
    public static final /* synthetic */ int c = 0;
    public final MutableLiveData<Integer> a = new MutableLiveData<>();
    public final MutableLiveData<FeedLoadCoverInfo> b;

    public C2038007rr() {
        FeedLoadCoverInfo feedLoadCoverInfo = FeedLoadCoverInfo.LIZJ;
        this.b = new MutableLiveData<>(FeedLoadCoverInfo.LIZJ);
    }
}
