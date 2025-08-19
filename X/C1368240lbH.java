package X;

import Y.AConsumerS116S0100000_29;
import Y.AFunctionS462S0100000_29;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.jedi.arch.Tuple3;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.filter.repository.internal.main.DefaultFilterRepository;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lbH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1368240lbH implements InterfaceC1368270lbK {
    public CompositeDisposable LIZ = new CompositeDisposable();
    public final MutableLiveData<List<FilterBean>> LIZIZ = new MutableLiveData<>();
    public final MutableLiveData<List<EffectCategoryResponse>> LIZJ = new MutableLiveData<>();
    public final MutableLiveData<List<Pair<EffectCategoryResponse, List<FilterBean>>>> LIZLLL = new MutableLiveData<>();
    public final MutableLiveData<Map<String, Effect>> LJ = new MutableLiveData<>();
    public final MutableLiveData<List<FilterBean>> LJFF = new MutableLiveData<>();
    public final Map<Integer, C1368230lbG> LJI = new LinkedHashMap();
    public final List<Tuple3<C1368780lc9, C1368230lbG, FilterBean>> LJII = new ArrayList();

    @Override // X.C0R7Z
    public final MutableLiveData C9() {
        return this.LIZIZ;
    }

    @Override // X.C0R7Z
    public final MutableLiveData LIZ() {
        return this.LJ;
    }

    @Override // X.C0R7Z
    public final MutableLiveData LIZIZ() {
        return this.LIZLLL;
    }

    @Override // X.C0R7Z
    public final MutableLiveData LIZLLL() {
        return this.LJFF;
    }

    @Override // X.InterfaceC1368270lbK
    public final void LIZJ(DefaultFilterRepository repository) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        synchronized (this) {
            this.LIZ.dispose();
            this.LIZ.clear();
            this.LIZ = compositeDisposable;
        }
        Observable observableObserveOn = repository.LJIILJJIL().subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).flatMap(new AFunctionS462S0100000_29((Function1) new ALambdaS913S0100000_29(this, 348), 14)).observeOn(AndroidSchedulers.mainThread());
        AConsumerS116S0100000_29 aConsumerS116S0100000_29 = new AConsumerS116S0100000_29(this, 63);
        C0MAT c0mat = C567970M9g.LIZ;
        compositeDisposable.add(observableObserveOn.subscribe(aConsumerS116S0100000_29, c0mat));
        compositeDisposable.add(repository.LJJIIJ().subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).flatMap(new AFunctionS462S0100000_29((Function1) new ALambdaS913S0100000_29(this, 349), 14)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS116S0100000_29(this, 64), c0mat));
    }
}
