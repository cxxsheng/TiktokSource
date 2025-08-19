package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tEI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1661510tEI extends QViewModel {
    public Function0<C1660520tCh> I;

    /* renamed from: J, reason: collision with root package name */
    public final QLiveData<Set<Integer>> f3587J;
    public Function0<? extends ISimPlayer.IVideoInfoProvider> K;
    public final MutableLiveData<Boolean> L;
    public final QArchLiveData<Pair<String, Float>> M;
    public Function0<Boolean> a;
    public InterfaceC1661720tEd c;
    public int d;
    public int e;
    public boolean f;
    public boolean h;
    public boolean j;
    public boolean k;
    public Aweme l;

    /* renamed from: m, reason: collision with root package name */
    public Function0<? extends InterfaceC1661650tEW> f3588m;
    public Function0<Boolean> p;
    public Function0<Boolean> q;
    public Function0<Boolean> r;
    public Function0<Long> s;
    public final QArchLiveData<Boolean> b = new QArchLiveData<>();
    public final QArchLiveData<Boolean> g = new QArchLiveData<>();
    public boolean i = true;
    public final QArchLiveData<Boolean> n = new QArchLiveData<>();
    public final QArchLiveData<Boolean> o = new QArchLiveData<>();

    /* renamed from: t, reason: collision with root package name */
    public final QArchLiveData<Boolean> f3589t = new QArchLiveData<>();
    public final QArchLiveData<Boolean> u = new QArchLiveData<>();
    public final QArchLiveData<Boolean> v = new QArchLiveData<>();
    public final QArchLiveData<String> w = new QArchLiveData<>();
    public final QArchLiveData<String> x = new QArchLiveData<>();
    public final QArchLiveData<String> y = new QArchLiveData<>();
    public final QArchLiveData<String> z = new QArchLiveData<>();
    public final QArchLiveData<String> A = new QArchLiveData<>();
    public final QArchLiveData<String> B = new QArchLiveData<>();
    public final QArchLiveData<String> C = new QArchLiveData<>();
    public final QArchLiveData<Pair<String, Boolean>> D = new QArchLiveData<>();
    public final QArchLiveData<String> E = new QArchLiveData<>();
    public final QArchLiveData<String> F = new QArchLiveData<>();
    public final QArchLiveData<Boolean> G = new QArchLiveData<>();
    public final QArchLiveData<Integer> H = new QArchLiveData<>();

    public final boolean al1() {
        return C1660490tCe.LJFF(this.l, this.d);
    }

    public final boolean bl1() {
        InterfaceC1661720tEd interfaceC1661720tEd = this.c;
        if (interfaceC1661720tEd != null) {
            interfaceC1661720tEd.isInFastSpeedMode();
            return false;
        }
        return false;
    }

    public final boolean dl1() {
        return Intrinsics.areEqual(this.n.getValue(), Boolean.TRUE);
    }

    public final ImageUrlStruct Yk1() {
        List<ImageUrlStruct> list;
        Aweme aweme = this.l;
        if (aweme != null && (list = aweme.images) != null) {
            return (ImageUrlStruct) CollectionsKt___CollectionsKt.getOrNull(list, this.d);
        }
        return null;
    }

    public final boolean cl1() {
        Boolean value = this.g.getValue();
        if (value != null) {
            return value.booleanValue();
        }
        return false;
    }

    public C1661510tEI() {
        new QArchLiveData();
        this.f3587J = new QLiveData<>();
        this.L = new MutableLiveData<>();
        this.M = new QArchLiveData<>();
    }

    public final void el1(boolean z) {
        this.b.setValue(Boolean.valueOf(z));
    }

    public final ImageUrlStruct Zk1(int i) {
        List<ImageUrlStruct> list;
        Aweme aweme = this.l;
        if (aweme != null && (list = aweme.images) != null) {
            return (ImageUrlStruct) CollectionsKt___CollectionsKt.getOrNull(list, i);
        }
        return null;
    }

    public final void fl1(boolean z) {
        CommonUtilsKt.LJJI(this.n, Boolean.valueOf(z));
        this.o.setValue(Boolean.valueOf(z));
    }
}
