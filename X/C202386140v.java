package X;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.feed.model.FollowSkylightRefreshStatusAndAction;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* renamed from: X.140v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C202386140v extends ViewModel {
    public static final /* synthetic */ int r = 0;
    public final MutableLiveData<String> a = new MutableLiveData<>();
    public final MutableLiveData<Boolean> b;
    public final MutableLiveData<Pair<Boolean, Boolean>> c;
    public final MutableLiveData<Pair<Boolean, Boolean>> d;
    public FollowSkylightRefreshStatusAndAction e;
    public final MutableLiveData<Boolean> f;
    public final MutableLiveData<Boolean> g;
    public final MutableLiveData<Unit> h;
    public final MutableLiveData<Boolean> i;
    public final MutableLiveData<Unit> j;
    public boolean k;
    public final MutableStateFlow<Integer> l;

    /* renamed from: m, reason: collision with root package name */
    public final MutableStateFlow f4129m;
    public final MutableLiveData<Unit> n;
    public List<? extends C141Y> o;
    public C141S p;
    public LifecycleOwner q;

    public C202386140v() {
        new MutableLiveData();
        this.b = new MutableLiveData<>();
        this.c = new MutableLiveData<>();
        this.d = new MutableLiveData<>();
        new MutableLiveData();
        this.e = new FollowSkylightRefreshStatusAndAction(0);
        this.f = new MutableLiveData<>();
        new MutableLiveData(-1);
        this.g = new MutableLiveData<>();
        this.h = new MutableLiveData<>();
        this.i = new MutableLiveData<>();
        this.j = new MutableLiveData<>();
        MutableStateFlow<Integer> MutableStateFlow = StateFlowKt.MutableStateFlow(-1);
        this.l = MutableStateFlow;
        this.f4129m = MutableStateFlow;
        this.n = new MutableLiveData<>();
        this.o = CollectionsKt__CollectionsKt.emptyList();
        new MutableLiveData();
        new MutableLiveData();
    }
}
