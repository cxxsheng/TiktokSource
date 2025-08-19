package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import kotlin.Pair;

/* renamed from: X.0thl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1679780thl extends ViewModel {
    public boolean d;
    public boolean f;
    public boolean i;
    public FeedParam j;
    public String p;
    public boolean q;
    public C1681330tkG w;
    public final MutableLiveData<Aweme> a = new MutableLiveData<>();
    public final MutableLiveData<Integer> b = new MutableLiveData<>();
    public final NextLiveData<Boolean> c = new NextLiveData<>();
    public final MutableLiveData<Integer> e = new MutableLiveData<>();
    public String g = "";
    public final MutableLiveData<Pair<Long, Long>> h = new MutableLiveData<>(null);
    public final MutableLiveData<C1399600mPr> k = new MutableLiveData<>();
    public final QArchLiveData<Float> l = new QArchLiveData<>();

    /* renamed from: m, reason: collision with root package name */
    public final QArchLiveData<Float> f3634m = new QArchLiveData<>();
    public final MutableLiveData<Float> n = new MutableLiveData<>();
    public final MutableLiveData<Integer> o = new MutableLiveData<>();
    public final MutableLiveData<Boolean> r = new MutableLiveData<>();
    public final MutableLiveData<C1679810tho> s = new MutableLiveData<>();

    /* renamed from: t, reason: collision with root package name */
    public final MutableLiveData<Boolean> f3635t = new MutableLiveData<>();
    public final MutableLiveData<Integer> u = new MutableLiveData<>();
    public final MutableLiveData<Pair<String, Long>> v = new MutableLiveData<>();

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.w = null;
    }
}
