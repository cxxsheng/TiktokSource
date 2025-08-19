package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lvideo.DiversionInfo;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Feed;
import java.util.HashMap;
import java.util.List;
import kotlin.Pair;

/* renamed from: X.05n8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1499105n8 extends ViewModel {
    public C2Feed a;
    public final NextLiveData<Boolean> b = new NextLiveData<>();
    public final NextLiveData<Boolean> c = new NextLiveData<>();
    public final NextLiveData<Boolean> d = new NextLiveData<>();
    public final NextLiveData<Boolean> e = new NextLiveData<>();
    public final NextLiveData<Integer> f = new NextLiveData<>();
    public final NextLiveData<Boolean> g = new NextLiveData<>();
    public final NextLiveData<Integer> h = new NextLiveData<>();
    public final MutableLiveData<Boolean> i = new MutableLiveData<>();
    public final NextLiveData<String> j = new NextLiveData<>();
    public final HashMap<Aweme, Boolean> k = new HashMap<>();
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final NextLiveData<C1499305nA> f1189m;
    public final NextLiveData<Integer> n;
    public final NextLiveData<Boolean> o;
    public final NextLiveData<List<C565010Lz6>> p;
    public final NextLiveData<Pair<Aweme, Integer>> q;
    public String r;
    public final NextLiveData<Integer> s;

    /* renamed from: t, reason: collision with root package name */
    public final NextLiveData<DiversionInfo> f1190t;

    public C1499105n8() {
        new NextLiveData();
        this.f1189m = new NextLiveData<>();
        this.n = new NextLiveData<>();
        this.o = new NextLiveData<>();
        this.p = new NextLiveData<>();
        this.q = new NextLiveData<>();
        this.r = "";
        this.s = new NextLiveData<>();
        this.f1190t = new NextLiveData<>();
    }
}
