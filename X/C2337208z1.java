package X;

import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import com.ss.android.ugc.aweme.o.oseekbar.view.SeekBarState;
import java.util.List;
import kotlin.Pair;

/* renamed from: X.08z1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2337208z1 extends QViewModel {
    public final NextLiveData<C2337008yz> a = new NextLiveData<>();
    public final NextLiveData<C1365970lXc> b = new NextLiveData<>();
    public final NextLiveData<Integer> c = new NextLiveData<>();
    public final NextLiveData<C1366190lXy> d = new NextLiveData<>();
    public final NextLiveData<C2337708z6> e = new NextLiveData<>();
    public final NextLiveData<C2337008yz> f = new NextLiveData<>();
    public final NextLiveData<Boolean> g = new NextLiveData<>();
    public final NextLiveData<SeekBarState.Action> h = new NextLiveData<>();
    public final NextLiveData<Pair<SeekBarState.State, SeekBarState.State>> i = new NextLiveData<>();
    public final NextLiveData<List<Integer>> j;
    public final NextLiveData<Float> k;
    public InterfaceC1684230tow l;

    /* renamed from: m, reason: collision with root package name */
    public final NextLiveData<Long> f1308m;
    public final MutableLiveData<Pair<String, Long>> n;
    public C2327008xN o;

    public C2337208z1() {
        new NextLiveData();
        this.j = new NextLiveData<>();
        this.k = new NextLiveData<>();
        this.f1308m = new NextLiveData<>();
        this.n = new MutableLiveData<>();
    }
}
