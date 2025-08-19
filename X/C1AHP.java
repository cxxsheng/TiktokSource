package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.ugc.aweme.learning.feed.card.viewholder.base.LearningBaseCardHolder;
import com.bytedance.ies.ugc.aweme.learning.model.FeedLearningResponse;
import com.bytedance.ies.ugc.aweme.learning.model.LearnAssembleResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.1AHP, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AHP extends C10FW {
    public final MutableLiveData<C1AH4> b = new MutableLiveData<>();
    public final MutableLiveData<FeedLearningResponse> c = new MutableLiveData<>();
    public final MutableLiveData<LearnAssembleResponse.TodayExcellentResponse> d = new MutableLiveData<>();
    public final MutableLiveData<LearnAssembleResponse.LearnLabelResponse> e = new MutableLiveData<>();
    public final MutableLiveData<List<C0A0N>> f = new MutableLiveData<>();
    public final MutableLiveData<Boolean> g = new MutableLiveData<>();
    public final MutableLiveData<Boolean> h = new MutableLiveData<>();
    public final AtomicInteger i = new AtomicInteger();
    public final MutableLiveData<Boolean> j = new MutableLiveData<>();
    public final AtomicBoolean k = new AtomicBoolean(false);
    public final MutableLiveData<Boolean> l;

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData<Boolean> f4560m;
    public final AtomicBoolean n;
    public volatile CountDownLatch o;
    public final AtomicBoolean p;
    public LearnAssembleResponse q;
    public final List<LearningBaseCardHolder> r;
    public final MutableLiveData<Aweme> s;

    /* renamed from: t, reason: collision with root package name */
    public final MutableLiveData<Boolean> f4561t;

    public final Integer Yk1() {
        int size;
        List<C0A0N> value;
        C0A0N c0a0n;
        List<C0A0N> value2 = this.f.getValue();
        if (value2 != null) {
            size = value2.size();
        } else {
            size = 0;
        }
        if (size <= 0 || (value = this.f.getValue()) == null || (c0a0n = value.get(0)) == null) {
            return null;
        }
        return c0a0n.LIZ();
    }

    public final String Zk1() {
        int size;
        List<C0A0N> value;
        C0A0N c0a0n;
        List<C0A0N> value2 = this.f.getValue();
        if (value2 != null) {
            size = value2.size();
        } else {
            size = 0;
        }
        if (size <= 0 || (value = this.f.getValue()) == null || (c0a0n = value.get(0)) == null) {
            return null;
        }
        return c0a0n.LIZIZ();
    }

    public C1AHP() {
        Boolean bool = Boolean.FALSE;
        this.l = new MutableLiveData<>(bool);
        this.f4560m = new MutableLiveData<>();
        this.n = new AtomicBoolean(false);
        this.p = new AtomicBoolean(false);
        this.r = new ArrayList();
        this.s = new MutableLiveData<>();
        this.f4561t = new MutableLiveData<>(bool);
    }
}
