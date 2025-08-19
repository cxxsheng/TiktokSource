package X;

import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.comment.model.CommentEmoji;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.horizon.api.ICommonHorizonView;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0t56, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1655810t56 extends QViewModel {
    public final QLiveData<Boolean> A;
    public final QLiveData<C1348690l5k> B;
    public final QLiveData<Aweme> C;
    public Function0<Bitmap> D;
    public final QLiveData<Boolean> E;
    public final QLiveData<Boolean> F;
    public final QLiveData<Boolean> G;
    public Function0<? extends View> H;
    public Function0<? extends ImageView> I;

    /* renamed from: J, reason: collision with root package name */
    public final QLiveData<Object> f3554J;
    public final QLiveData<ICommonHorizonView> K;
    public final QLiveData<Boolean> L;
    public final QArchLiveData<Boolean> M;
    public final QLiveData<Boolean> N;

    /* renamed from: O, reason: collision with root package name */
    public Function0<Boolean> f3555O;
    public final QLiveData<Pair<Integer, Integer>> P;
    public final QLiveData<Boolean> Q;
    public final QArchLiveData<Boolean> R;
    public final QArchLiveData<Boolean> S;
    public final QArchLiveData<Float> T;
    public Function0<? extends C1655810t56> U;
    public final QLiveData<Boolean> a = new QLiveData<>();
    public final QLiveData<C1075890dzk> b = new QLiveData<>();
    public final QLiveData<Boolean> c = new QLiveData<>();
    public final QLiveData<User> d = new QLiveData<>();
    public final QLiveData<C1672530tW4> e;
    public final QLiveData<C2081007yn> f;
    public final QLiveData<Boolean> g;
    public final QLiveData<Boolean> h;
    public final QLiveData<Boolean> i;
    public final QLiveData<Pair<Integer, CommentEmoji>> j;
    public final QLiveData<Boolean> k;
    public final QLiveData<Object> l;

    /* renamed from: m, reason: collision with root package name */
    public final QLiveData<Boolean> f3556m;
    public final QLiveData<C1024690cfA> n;
    public final QLiveData<androidx.core.util.Pair<String, Integer>> o;
    public final QLiveData<String> p;
    public final QLiveData<C964150b5W> q;
    public final QArchLiveData<Unit> r;
    public final QArchLiveData<C1075890dzk> s;

    /* renamed from: t, reason: collision with root package name */
    public final QLiveData<Aweme> f3557t;
    public final QLiveData<Aweme> u;
    public final QLiveData<String> v;
    public final QLiveData<C1348690l5k> w;
    public final QLiveData<Integer> x;
    public final MutableLiveData<Boolean> y;
    public final QLiveData<Integer> z;

    public final C1655810t56 Yk1() {
        C1655810t56 c1655810t56Invoke;
        Function0<? extends C1655810t56> function0 = this.U;
        if (function0 == null || (c1655810t56Invoke = function0.invoke()) == null) {
            return this;
        }
        return c1655810t56Invoke;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.D = null;
        this.H = null;
        this.f3555O = null;
        this.U = null;
    }

    public C1655810t56() {
        new QLiveData();
        this.e = new QLiveData<>();
        this.f = new QLiveData<>();
        this.g = new QLiveData<>();
        this.h = new QLiveData<>();
        this.i = new QLiveData<>();
        this.j = new QLiveData<>();
        this.k = new QLiveData<>();
        this.l = new QLiveData<>();
        this.f3556m = new QLiveData<>();
        this.n = new QLiveData<>();
        this.o = new QLiveData<>();
        this.p = new QLiveData<>();
        this.q = new QLiveData<>();
        this.r = new QArchLiveData<>();
        this.s = new QArchLiveData<>();
        this.f3557t = new QLiveData<>();
        this.u = new QLiveData<>();
        this.v = new QLiveData<>();
        this.w = new QLiveData<>();
        this.x = new QLiveData<>();
        this.y = new MutableLiveData<>();
        this.z = new QLiveData<>();
        this.A = new QLiveData<>();
        this.B = new QLiveData<>();
        this.C = new QLiveData<>();
        this.E = new QLiveData<>();
        this.F = new QLiveData<>();
        this.G = new QLiveData<>();
        this.f3554J = new QLiveData<>();
        this.K = new QLiveData<>();
        this.L = new QLiveData<>();
        this.M = new QArchLiveData<>();
        this.N = new QLiveData<>();
        this.P = new QLiveData<>();
        this.Q = new QLiveData<>();
        this.R = new QArchLiveData<>();
        this.S = new QArchLiveData<>();
        this.T = new QArchLiveData<>();
    }
}
