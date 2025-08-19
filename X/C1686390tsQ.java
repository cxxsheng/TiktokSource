package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.ml.video.channel.model.MLChannelPlayableCardModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;

/* renamed from: X.0tsQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1686390tsQ extends ViewModel {
    public static final /* synthetic */ int q = 0;
    public final QArchLiveData<Integer> a = new QArchLiveData<>();
    public final QArchLiveData<Unit> b = new QArchLiveData<>();
    public final QArchLiveData<Boolean> c;
    public final QArchLiveData<Boolean> d;
    public final QArchLiveData<MLChannelPlayableCardModel> e;
    public final QArchLiveData<Long> f;
    public final QArchLiveData<Boolean> g;
    public final QArchLiveData<Boolean> h;
    public final QArchLiveData<Boolean> i;
    public final QArchLiveData<List<Aweme>> j;
    public final QArchLiveData<Boolean> k;
    public final QArchLiveData<MLChannelPlayableCardModel> l;

    /* renamed from: m, reason: collision with root package name */
    public final QArchLiveData<String> f3644m;
    public final QArchLiveData<Boolean> n;
    public final QArchLiveData<Lifecycle.Event> o;
    public final QArchLiveData<Unit> p;

    public C1686390tsQ() {
        Boolean bool = Boolean.FALSE;
        this.c = new QArchLiveData<>(bool);
        this.d = new QArchLiveData<>();
        this.e = new QArchLiveData<>();
        this.f = new QArchLiveData<>();
        this.g = new QArchLiveData<>();
        this.h = new QArchLiveData<>(bool);
        this.i = new QArchLiveData<>();
        this.j = new QArchLiveData<>(new ArrayList());
        this.k = new QArchLiveData<>(bool);
        this.l = new QArchLiveData<>();
        this.f3644m = new QArchLiveData<>();
        this.n = new QArchLiveData<>(bool);
        this.o = new QArchLiveData<>();
        this.p = new QArchLiveData<>();
    }
}
