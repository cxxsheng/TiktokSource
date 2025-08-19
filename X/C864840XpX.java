package X;

import Y.AObjectS159S0100000_21;
import android.content.Context;
import android.view.View;
import androidx.core.app.ComponentActivity;
import com.ss.android.ugc.aweme.awemeservice.AwemeCollectEventDispatcherServiceImp;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeCollectEventDispatcher;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.favorites.presenter.CollectActionPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.flowfeed.collect.CollectHelper;
import com.ss.android.ugc.aweme.flowfeed.ui.CommentLikeListView;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XpX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C864840XpX extends C864590Xp8<SearchCardParams> {
    public CollectHelper b;
    public CollectActionPresenter c;
    public final IAwemeService d;
    public final IAwemeCollectEventDispatcher e;
    public Function0<Unit> f;
    public final AObjectS159S0100000_21 g;
    public final AObjectS159S0100000_21 h;
    public final AObjectS159S0100000_21 i;
    public final AObjectS159S0100000_21 j;

    public C864840XpX() {
        IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
        Intrinsics.checkNotNullExpressionValue(iAwemeServiceLJIJI, "getService(...)");
        this.d = iAwemeServiceLJIJI;
        this.e = AwemeCollectEventDispatcherServiceImp.LIZJ();
        this.g = new AObjectS159S0100000_21(this, 21);
        this.h = new AObjectS159S0100000_21(this, 20);
        this.i = new AObjectS159S0100000_21(this, 19);
        this.j = new AObjectS159S0100000_21(this, 22);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        QLiveData<C2156708Qg> qLiveData;
        QLiveData<C2157008Qj> qLiveData2;
        QLiveData<C862130XlA> qLiveData3;
        QLiveData<C864830XpW> qLiveData4;
        super.onUnBind();
        C864820XpV c864820XpV = (C864820XpV) getQContext().vmOfManager(C864820XpV.class);
        if (c864820XpV != null && (qLiveData4 = c864820XpV.a) != null) {
            qLiveData4.removeObserver(this.i);
        }
        C864480Xox c864480Xox = (C864480Xox) getQContext().vmOfManager(C864480Xox.class);
        if (c864480Xox != null && (qLiveData3 = c864480Xox.a) != null) {
            qLiveData3.removeObserver(this.g);
        }
        C864420Xor c864420Xor = (C864420Xor) getQContext().vmOfManager(C864420Xor.class);
        if (c864420Xor != null && (qLiveData2 = c864420Xor.a) != null) {
            qLiveData2.removeObserver(this.h);
        }
        C864270Xoc c864270Xoc = (C864270Xoc) getQContext().vmOfManager(C864270Xoc.class);
        if (c864270Xoc != null && (qLiveData = c864270Xoc.a) != null) {
            qLiveData.removeObserver(this.j);
        }
    }

    @Override // X.C864590Xp8
    public final void V(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        Function0<Unit> function0 = this.f;
        if (function0 != null) {
            function0.invoke();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C864590Xp8
    public final void U(View v) {
        String aid;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(v, "v");
        IAwemeCollectEventDispatcher iAwemeCollectEventDispatcher = this.e;
        SearchCardParams searchCardParams = (SearchCardParams) this.a;
        if (searchCardParams == null || (aweme = searchCardParams.f8617m) == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        C1EIE c1eie = new C1EIE() { // from class: X.0XpY
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.C1EIE
            public final void K(String awemeId, boolean z) {
                QLiveData<C777030UTi> qLiveData;
                long collectCount;
                AwemeStatistics statistics;
                Intrinsics.checkNotNullParameter(awemeId, "awemeId");
                Aweme awemeById = this.a.d.getAwemeById(awemeId);
                if (awemeById == null) {
                    SearchCardParams searchCardParams2 = (SearchCardParams) this.a.a;
                    if (searchCardParams2 != null) {
                        awemeById = searchCardParams2.f8617m;
                    } else {
                        awemeById = null;
                    }
                }
                C864820XpV c864820XpV = (C864820XpV) this.a.getQContext().vmOfManager(C864820XpV.class);
                if (c864820XpV != null && (qLiveData = c864820XpV.b) != null) {
                    if (awemeById != null && (statistics = awemeById.getStatistics()) != null) {
                        collectCount = statistics.getCollectCount();
                    } else {
                        collectCount = 0;
                    }
                    qLiveData.postValue(new C777030UTi(z, Long.valueOf(collectCount)));
                }
            }
        };
        Context context = getView().getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        this.f = iAwemeCollectEventDispatcher.LIZIZ(aid, c1eie, (ComponentActivity) context);
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [S, com.ss.android.ugc.aweme.base.SearchCardParams, java.lang.Object] */
    @Override // X.C864590Xp8
    public final void T(SearchCardParams searchCardParams) {
        QLiveData<C2156708Qg> qLiveData;
        QLiveData<C2157008Qj> qLiveData2;
        QLiveData<C862130XlA> qLiveData3;
        QLiveData<C864830XpW> qLiveData4;
        final SearchCardParams model = searchCardParams;
        Intrinsics.checkNotNullParameter(model, "model");
        this.a = model;
        final IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
        Intrinsics.checkNotNullExpressionValue(iAwemeServiceLJIJI, "getService(...)");
        CollectActionPresenter collectActionPresenter = new CollectActionPresenter();
        collectActionPresenter.setEnterFrom(model.getEventType());
        collectActionPresenter.setShowCollectToast(false);
        collectActionPresenter.setShowUnCollectToast(false);
        collectActionPresenter.aweme = model.f8617m;
        collectActionPresenter.LJJ(new InterfaceC1341470ku6() { // from class: X.0Xpb
            @Override // X.InterfaceC1341470ku6
            public final void onCollectSuccess(BaseResponse response) {
                Intrinsics.checkNotNullParameter(response, "response");
            }

            @Override // X.InterfaceC1341470ku6
            public final void onCollectFailed(Exception e) {
                IAwemeCollectEventDispatcher.CollectEventReason collectEventReason;
                Intrinsics.checkNotNullParameter(e, "e");
                Aweme aweme = model.f8617m;
                if (aweme != null) {
                    IAwemeService iAwemeService = iAwemeServiceLJIJI;
                    int i = !aweme.isCollected() ? 1 : 0;
                    if (aweme.isCollected()) {
                        collectEventReason = IAwemeCollectEventDispatcher.CollectEventReason.UN_COLLECT;
                    } else {
                        collectEventReason = IAwemeCollectEventDispatcher.CollectEventReason.COLLECT;
                    }
                    iAwemeService.LJIILL(aweme, i, collectEventReason);
                }
            }
        });
        this.c = collectActionPresenter;
        Context context = getView().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        CollectHelper collectHelper = new CollectHelper(context, model.getEventType());
        collectHelper.LIZJ = model.f8617m;
        this.b = collectHelper;
        model.s = new InterfaceC864890Xpc() { // from class: X.0Xoy
            @Override // X.InterfaceC864890Xpc
            public final void LIZ(CommentLikeListView commentLikeListView) {
                QLiveData<CommentLikeListView> qLiveData5;
                C864480Xox c864480Xox = (C864480Xox) this.LIZ.getQContext().vmOfManager(C864480Xox.class);
                if (c864480Xox != null && (qLiveData5 = c864480Xox.d) != null) {
                    qLiveData5.postValue(commentLikeListView);
                }
            }
        };
        C864820XpV c864820XpV = (C864820XpV) getQContext().vmOfManager(C864820XpV.class);
        if (c864820XpV != null && (qLiveData4 = c864820XpV.a) != null) {
            qLiveData4.observe(getQContext().lifecycleOwner(), this.i);
        }
        C864480Xox c864480Xox = (C864480Xox) getQContext().vmOfManager(C864480Xox.class);
        if (c864480Xox != null && (qLiveData3 = c864480Xox.a) != null) {
            qLiveData3.observe(getQContext().lifecycleOwner(), this.g);
        }
        C864420Xor c864420Xor = (C864420Xor) getQContext().vmOfManager(C864420Xor.class);
        if (c864420Xor != null && (qLiveData2 = c864420Xor.a) != null) {
            qLiveData2.observe(getQContext().lifecycleOwner(), this.h);
        }
        C864270Xoc c864270Xoc = (C864270Xoc) getQContext().vmOfManager(C864270Xoc.class);
        if (c864270Xoc != null && (qLiveData = c864270Xoc.a) != null) {
            qLiveData.observe(getQContext().lifecycleOwner(), this.j);
        }
    }
}
