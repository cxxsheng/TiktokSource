package X;

import Y.AConsumerS130S0100000_43;
import Y.AObjectS3S0101100_43;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.livesdk.link.model.IRivalRankRecommendResponse;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.173E, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C173E implements C173Q {
    public final InterfaceC20901816k1 LIZ;
    public Integer LIZIZ;
    public final C173G LIZLLL;
    public List<? extends IAnchorLinkUser> LJ;
    public List<? extends IAnchorLinkUser> LJFF;
    public IRivalRankRecommendResponse LJII;
    public C173F LJIIIIZZ;
    public final C173I LIZJ = new C173I();
    public List<? extends IBaseUser> LJI = CollectionsKt__CollectionsKt.emptyList();
    public final CompositeDisposable LJIIIZ = new CompositeDisposable();

    public static C210075172o LIZLLL() {
        InterfaceC20901816k1 interfaceC20901816k1;
        C210076172p c210076172pLLLLLZIL;
        InterfaceC1702506eq interfaceC1702506eq;
        C210082172v c210082172vLJIILL = C20901916k2.LJIILL();
        if (c210082172vLJIILL == null || (interfaceC20901816k1 = c210082172vLJIILL.LIZ) == null || (c210076172pLLLLLZIL = interfaceC20901816k1.LLLLLZIL()) == null || (interfaceC1702506eq = (InterfaceC1702506eq) c210076172pLLLLLZIL.d.LIZ(c210076172pLLLLLZIL, C210076172p.h[1])) == null) {
            return null;
        }
        return (C210075172o) interfaceC1702506eq.getValue();
    }

    @Override // X.C173Q
    public final void LIZIZ(List<? extends IBaseUser> list) {
        this.LJI = list;
        C173F c173f = this.LJIIIIZZ;
        if (c173f != null) {
            c173f.z71(list);
        }
    }

    public C173E(InterfaceC20901816k1 interfaceC20901816k1) {
        this.LIZ = interfaceC20901816k1;
        this.LIZLLL = new C173G(interfaceC20901816k1);
    }

    public final void LJ(IRivalRankRecommendResponse iRivalRankRecommendResponse) {
        this.LJII = iRivalRankRecommendResponse;
        C173F c173f = this.LJIIIIZZ;
        if (c173f != null) {
            List<? extends IAnchorLinkUser> listEmptyList = this.LJ;
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            List<? extends IAnchorLinkUser> listEmptyList2 = this.LJFF;
            if (listEmptyList2 == null) {
                listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
            }
            c173f.XO0(listEmptyList, listEmptyList2, this.LJI, this.LJII, false);
        }
        C210075172o c210075172oLIZLLL = LIZLLL();
        if (c210075172oLIZLLL != null) {
            c210075172oLIZLLL.LIZIZ("cacheConsumed");
        }
    }

    /* JADX WARN: Type inference failed for: r12v0, types: [X.173D] */
    public final void LIZ(final boolean z) {
        int iIntValue;
        InterfaceC20981816wv interfaceC20981816wvLLZ;
        Observable observableLJJJJJ;
        Integer num = this.LIZIZ;
        if (num != null) {
            iIntValue = num.intValue();
        } else if (C20903616kJ.LIZ()) {
            iIntValue = 3;
        } else {
            iIntValue = 6;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final C173G c173g = this.LIZLLL;
        final int i = iIntValue;
        final ?? r12 = new AnonymousClass1739() { // from class: X.173D
            @Override // X.AnonymousClass1739
            public final void LIZ(IRivalRankRecommendResponse resp) {
                Intrinsics.checkNotNullParameter(resp, "resp");
                C173E c173e = this.LIZ;
                c173e.LJII = resp;
                C173F c173f = c173e.LJIIIIZZ;
                if (c173f != null) {
                    List<? extends IAnchorLinkUser> listEmptyList = c173e.LJ;
                    if (listEmptyList == null) {
                        listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    List<? extends IAnchorLinkUser> listEmptyList2 = this.LIZ.LJFF;
                    if (listEmptyList2 == null) {
                        listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                    }
                    C173E c173e2 = this.LIZ;
                    c173f.XO0(listEmptyList, listEmptyList2, c173e2.LJI, c173e2.LJII, z);
                }
                C210082172v c210082172vLJIILL = C20901916k2.LJIILL();
                if (c210082172vLJIILL != null && c210082172vLJIILL.LIZIZ() && i != 4) {
                    this.LIZ.getClass();
                    C210075172o c210075172oLIZLLL = C173E.LIZLLL();
                    if (c210075172oLIZLLL != null) {
                        c210075172oLIZLLL.LJII = new C210081172u(resp, i, jCurrentTimeMillis, System.currentTimeMillis());
                    }
                }
            }
        };
        c173g.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchRecommendList tabType=");
        sb.append(iIntValue);
        sb.append(" recommendType=");
        sb.append(3);
        Disposable disposableSubscribe = null;
        C21223317um.LJ("ttlive_anchor_link_panel", StringBuilderCache.release(sb), null);
        Disposable disposable = c173g.LIZIZ;
        if (disposable != null) {
            disposable.dispose();
            c173g.LIZIZ = null;
        }
        final long jCurrentTimeMillis2 = System.currentTimeMillis();
        InterfaceC20901816k1 interfaceC20901816k1 = c173g.LIZ;
        if (interfaceC20901816k1 != null && (interfaceC20981816wvLLZ = interfaceC20901816k1.LLZ()) != null && (observableLJJJJJ = interfaceC20981816wvLLZ.LJJJJJ(3, iIntValue, false, 3, "", IRivalRankRecommendResponse.LoadType.All.ordinal())) != null) {
            Scheduler schedulerIo = Schedulers.io();
            Intrinsics.checkNotNullExpressionValue(schedulerIo, "io()");
            Observable observableSubscribeOn = observableLJJJJJ.subscribeOn(schedulerIo);
            if (observableSubscribeOn != null) {
                Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
                Intrinsics.checkNotNullExpressionValue(schedulerMainThread, "mainThread()");
                Observable observableObserveOn = observableSubscribeOn.observeOn(schedulerMainThread);
                if (observableObserveOn != null) {
                    final int i2 = iIntValue;
                    disposableSubscribe = observableObserveOn.subscribe(new AConsumerS130S0100000_43((Object) new Function1() { // from class: X.1738
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) throws JSONException {
                            C20924616nh c20924616nhA;
                            C20939316q4 c20939316q4X1;
                            C173G c173g2 = c173g;
                            int i3 = i2;
                            long j = jCurrentTimeMillis2;
                            AnonymousClass1739 anonymousClass1739 = r12;
                            ExtraResponse extraResponse = (ExtraResponse) obj;
                            InterfaceC20901816k1 interfaceC20901816k12 = c173g2.LIZ;
                            if (interfaceC20901816k12 != null && (c20939316q4X1 = interfaceC20901816k12.x1()) != null) {
                                c20939316q4X1.LJIIZILJ(i3, C20867316eS.LIZ(j), "linking_invite");
                            }
                            InterfaceC20901816k1 interfaceC20901816k13 = c173g2.LIZ;
                            if (interfaceC20901816k13 != null && (c20924616nhA = interfaceC20901816k13.A()) != null) {
                                C20924616nh.LJIJ(c20924616nhA, "battle/rivals/recommend", System.currentTimeMillis() - j, 0, 0, null, 28);
                            }
                            anonymousClass1739.LIZ((IRivalRankRecommendResponse) extraResponse.LIZJ);
                            return Unit.INSTANCE;
                        }
                    }, 300), new AConsumerS130S0100000_43((Object) new AObjectS3S0101100_43(jCurrentTimeMillis2, iIntValue, c173g, 0), 301));
                }
            }
        }
        c173g.LIZIZ = disposableSubscribe;
    }

    @Override // X.C173Q
    public final void LIZJ(List anchorList, List waitingList, List list) {
        Intrinsics.checkNotNullParameter(anchorList, "anchorList");
        Intrinsics.checkNotNullParameter(waitingList, "waitingList");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUserStatusFetch anchorList size=");
        sb.append(((ArrayList) anchorList).size());
        String strRelease = StringBuilderCache.release(sb);
        C20902916kC c20902916kCN = null;
        C21223317um.LJ("ttlive_anchor_link_panel", strRelease, null);
        this.LJ = anchorList;
        this.LJFF = waitingList;
        if (list == null) {
            list = CollectionsKt__CollectionsKt.emptyList();
        }
        this.LJI = list;
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZ;
        if (interfaceC20901816k1 != null) {
            c20902916kCN = interfaceC20901816k1.n();
        }
        if (c20902916kCN == null || !c20902916kCN.LIZLLL()) {
            LIZ(false);
        }
        C173F c173f = this.LJIIIIZZ;
        if (c173f != null) {
            List<? extends IAnchorLinkUser> listEmptyList = this.LJ;
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            List<? extends IAnchorLinkUser> listEmptyList2 = this.LJFF;
            if (listEmptyList2 == null) {
                listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
            }
            c173f.iX(listEmptyList, listEmptyList2, this.LJI, this.LJII, false);
        }
    }
}
