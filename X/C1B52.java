package X;

import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.redux.QReducerDelegate;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QStateViewModel;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelContinueRefreshOpt;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelRefreshStyleOpt;
import com.ss.android.ugc.aweme.ml.video.channel.api.MLVideoChannelType;
import com.ss.android.ugc.aweme.ml.video.channel.middleware.LoadDataMiddlewareKt$LoadDataMiddleware$1;
import com.ss.android.ugc.aweme.ml.video.channel.model.MLChannelPlayableCardModel;
import com.ss.android.ugc.aweme.ml.video.channel.repository.params.PullType;
import com.ss.android.ugc.aweme.ml.video.channel.strategy.RecommendByPlayProgressStrategy;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.ugc.aweme.ChanFeedVideoStruct;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B52, reason: invalid class name */
/* loaded from: classes42.dex */
public class C1B52 extends QStateViewModel<C1701930uHU> {
    public final MLVideoChannelType e;
    public final List<InterfaceC934040aIx<C1701930uHU>> f;
    public final List<InterfaceC934040aIx<C1701930uHU>> g;

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QStateViewModel
    public List<InterfaceC934040aIx<C1701930uHU>> Yk1() {
        return this.g;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QStateViewModel
    public List<InterfaceC934040aIx<C1701930uHU>> Zk1() {
        return this.f;
    }

    public MLVideoChannelType bl1() {
        return this.e;
    }

    public final boolean cl1() {
        if (C1B0L.LIZ.isEmpty()) {
            return false;
        }
        Intrinsics.checkNotNullParameter(this, "<this>");
        for (Object obj : al1().LIZJ) {
            C2Model c2Model = (C2Model) obj;
            if (c2Model instanceof MLChannelPlayableCardModel) {
                Set<String> set = C1B0L.LIZ;
                if (!CollectionsKt___CollectionsKt.contains(C1B0L.LIZ, ((MLChannelPlayableCardModel) c2Model).a.getAid())) {
                    if (obj == null) {
                        return false;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public C1B52() {
        C934030aIw c934030aIw;
        super(C1701930uHU.LJ);
        MLVideoChannelType type = MLVideoChannelType.ORIGIN;
        this.e = type;
        this.f = CollectionsKt__CollectionsKt.listOf((Object[]) new QReducerDelegate[]{new QReducerDelegate(new C1686850ttA()), new QReducerDelegate(new C1686880ttD()), new QReducerDelegate(new C1686870ttC()), new QReducerDelegate(new C1B3R()), new QReducerDelegate(new C1685600tr9()), new QReducerDelegate(new InterfaceC934060aIz<C1701930uHU, C1686840tt9>() { // from class: X.0tt8
            @Override // X.InterfaceC934060aIz
            public final Class<C1686840tt9> LIZ() {
                return C1686840tt9.class;
            }

            @Override // X.InterfaceC934060aIz
            public final C1701930uHU LIZIZ(C0M4N dispatcher, C1701930uHU c1701930uHU, C1686840tt9 c1686840tt9) {
                MutableLiveData mutableLiveData;
                C1701930uHU data = c1701930uHU;
                C1686840tt9 action = c1686840tt9;
                Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(action, "action");
                List<C2Model> list = data.LIZJ;
                ArrayList arrayList = new ArrayList();
                for (Object objLJIIJ : list) {
                    if (objLJIIJ instanceof MLChannelPlayableCardModel) {
                        MLChannelPlayableCardModel mLChannelPlayableCardModel = (MLChannelPlayableCardModel) objLJIIJ;
                        if (Intrinsics.areEqual(mLChannelPlayableCardModel.a.getAid(), action.LIZ)) {
                            objLJIIJ = MLChannelPlayableCardModel.LJIIJ(mLChannelPlayableCardModel, action.LIZIZ, false, false, 0, 30);
                            C1686390tsQ c1686390tsQLIZIZ = C0YXC.LIZIZ(action.LIZJ);
                            if (c1686390tsQLIZIZ != null && (mutableLiveData = c1686390tsQLIZIZ.l) != null) {
                                mutableLiveData.postValue(objLJIIJ);
                            }
                        }
                    }
                    if (objLJIIJ != null) {
                        arrayList.add(objLJIIJ);
                    }
                }
                return C1701930uHU.LIZ(data, false, false, arrayList, 11);
            }
        }), new QReducerDelegate(new InterfaceC934060aIz<C1701930uHU, C1687150tte>() { // from class: X.0ttd
            @Override // X.InterfaceC934060aIz
            public final Class<C1687150tte> LIZ() {
                return C1687150tte.class;
            }

            @Override // X.InterfaceC934060aIz
            public final C1701930uHU LIZIZ(C0M4N dispatcher, C1701930uHU c1701930uHU, C1687150tte action) {
                C1701930uHU data = c1701930uHU;
                Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(action, "action");
                return C1701930uHU.LIZ(data, true, false, CollectionsKt__CollectionsKt.emptyList(), 10);
            }
        }), new QReducerDelegate(new InterfaceC934060aIz<C1701930uHU, C0M4L>() { // from class: X.0ttS
            @Override // X.InterfaceC934060aIz
            public final Class<C0M4L> LIZ() {
                return C0M4L.class;
            }

            @Override // X.InterfaceC934060aIz
            public final C1701930uHU LIZIZ(C0M4N dispatcher, C1701930uHU c1701930uHU, C0M4L c0m4l) {
                String str;
                ChanFeedVideoStruct chanFeedVideoStruct;
                C1701930uHU data = c1701930uHU;
                C0M4L action = c0m4l;
                Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(action, "action");
                List<C2Model> list = data.LIZJ;
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    C2Model c2Model = (C2Model) obj;
                    if (c2Model instanceof C1687080ttX) {
                        String str2 = action.LIZ;
                        Aweme aweme = ((C1687080ttX) c2Model).a;
                        if (aweme != null && (chanFeedVideoStruct = aweme.chanFeedVideo) != null) {
                            str = chanFeedVideoStruct.source;
                        } else {
                            str = null;
                        }
                        if (Intrinsics.areEqual(str2, str)) {
                        }
                    }
                    arrayList.add(obj);
                }
                return C1701930uHU.LIZ(data, false, false, arrayList, 11);
            }
        }), new QReducerDelegate(new InterfaceC934060aIz<C1701930uHU, C1B50>() { // from class: X.1B51
            @Override // X.InterfaceC934060aIz
            public final Class<C1B50> LIZ() {
                return C1B50.class;
            }

            @Override // X.InterfaceC934060aIz
            public final C1701930uHU LIZIZ(C0M4N dispatcher, C1701930uHU data, C1B50 c1b50) {
                C1B50 action = c1b50;
                Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(action, "action");
                C1B5U c1b5u = action.LIZ;
                List<C2Model> feed = c1b5u.LIZIZ;
                data.getClass();
                Intrinsics.checkNotNullParameter(feed, "feed");
                return new C1701930uHU(false, false, feed, c1b5u);
            }
        })});
        C934030aIw[] c934030aIwArr = new C934030aIw[2];
        if (MLChannelContinueRefreshOpt.LIZ()) {
            Intrinsics.checkNotNullParameter(type, "type");
            c934030aIw = new C934030aIw(new C1B35(type));
        } else {
            Intrinsics.checkNotNullParameter(type, "type");
            c934030aIw = new C934030aIw(new LoadDataMiddlewareKt$LoadDataMiddleware$1(type));
        }
        c934030aIwArr[0] = c934030aIw;
        c934030aIwArr[1] = new C934030aIw(new C23657098q());
        this.g = CollectionsKt__CollectionsKt.listOf((Object[]) c934030aIwArr);
        RecommendByPlayProgressStrategy.LIZIZ();
    }

    public final void dl1(boolean z) {
        wM(new C1B3J(z, cl1()));
    }

    public final void el1(PullType pullType, String method, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(pullType, "pullType");
        if (!z2 && MLChannelRefreshStyleOpt.LIZ()) {
            Ej0(new C1B56(z, method, pullType), false);
        } else {
            wM(new C1B38(pullType, method, z, cl1()));
        }
    }
}
