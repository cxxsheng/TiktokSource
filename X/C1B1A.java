package X;

import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.kiwi.redux.QReducerDelegate;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QStateViewModel;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.aweme.playlet.cinema.middleware.PlayletCinemaLoadDataMiddleware;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B1A, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1B1A extends QStateViewModel<C1B19> {
    public final MutableLiveData<Boolean> e;
    public final MutableLiveData<String> f;
    public final MutableLiveData<List<C2Model>> g;
    public final MutableLiveData<Boolean> h;
    public final MutableLiveData<Boolean> i;
    public final ArrayList<String> j;
    public final List<InterfaceC934040aIx<C1B19>> k;
    public final List<InterfaceC934040aIx<C1B19>> l;

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QStateViewModel
    public final List<InterfaceC934040aIx<C1B19>> Yk1() {
        return this.l;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QStateViewModel
    public final List<InterfaceC934040aIx<C1B19>> Zk1() {
        return this.k;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1B1A(String mPageName, String mPreviousPage) {
        super(C1B19.LJ);
        Intrinsics.checkNotNullParameter(mPageName, "mPageName");
        Intrinsics.checkNotNullParameter(mPreviousPage, "mPreviousPage");
        this.e = new MutableLiveData<>(Boolean.FALSE);
        this.f = new MutableLiveData<>();
        this.g = new MutableLiveData<>();
        this.h = new MutableLiveData<>();
        this.i = new MutableLiveData<>();
        this.j = new ArrayList<>();
        this.k = CollectionsKt__CollectionsJVMKt.listOf(new QReducerDelegate(new InterfaceC934060aIz<C1B19, C1B16>() { // from class: X.1B10
            @Override // X.InterfaceC934060aIz
            public final Class<C1B16> LIZ() {
                return C1B16.class;
            }

            @Override // X.InterfaceC934060aIz
            public final C1B19 LIZIZ(C0M4N dispatcher, C1B19 c1b19, C1B16 c1b16) {
                C1B19 c1b19LIZ;
                C1B19 data = c1b19;
                C1B16 action = c1b16;
                Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(action, "action");
                synchronized (this) {
                    if (action instanceof C2202261B0z) {
                        c1b19LIZ = C1B19.LIZ(data, ((C2202261B0z) action).LIZ, false, null, null, 12);
                    } else if (action instanceof C1B12) {
                        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) ((C1B12) action).LIZ);
                        int i = C1AAL.LIZ[((C1B12) action).LIZIZ.ordinal()];
                        if (i != 1) {
                            if (i == 2) {
                                mutableList.addAll(0, data.LIZJ.LIZ);
                            } else {
                                throw new NoWhenBranchMatchedException();
                            }
                        } else {
                            dispatcher.Ej0(C1B14.LIZ, false);
                        }
                        c1b19LIZ = C1B19.LIZ(data, false, false, new C1B11(mutableList, ((C1B12) action).LIZJ), null, 8);
                    } else if (action instanceof C1B13) {
                        c1b19LIZ = C1B19.LIZ(data, false, false, null, ((C1B13) action).LIZ, 7);
                    } else {
                        c1b19LIZ = C1B19.LIZ(data, false, true, null, null, 12);
                    }
                }
                return c1b19LIZ;
            }
        }));
        this.l = CollectionsKt__CollectionsJVMKt.listOf(new C934030aIw(new PlayletCinemaLoadDataMiddleware(mPageName, mPreviousPage)));
    }
}
