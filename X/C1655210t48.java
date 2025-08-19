package X;

import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0t48, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1655210t48 extends C818380Vwn {

    /* renamed from: m, reason: collision with root package name */
    public final View f3552m;
    public IPinchViewModel n;
    public final C1655240t4B o = new InterfaceC1655270t4E() { // from class: X.0t4B
    };
    public final C1655250t4C p = new InterfaceC1655260t4D() { // from class: X.0t4C
    };
    public final C1655220t49 q = new InterfaceC2027607qB() { // from class: X.0t49
        @Override // X.InterfaceC2027607qB
        public final boolean LJIJI() {
            IPinchViewModel iPinchViewModel = this.LIZ.n;
            if (iPinchViewModel == null || !iPinchViewModel.Eg1()) {
                return false;
            }
            return true;
        }
    };
    public final C1655230t4A r = new InterfaceC1655280t4F() { // from class: X.0t4A
        @Override // X.InterfaceC1655280t4F
        public final boolean LJIIL() {
            IPinchViewModel iPinchViewModel = this.LIZ.n;
            if (iPinchViewModel == null || !iPinchViewModel.Eg1()) {
                return false;
            }
            return true;
        }
    };
    public final C1655190t46 s = new InterfaceC1655200t47() { // from class: X.0t46
        @Override // X.InterfaceC1655200t47
        public final boolean LJIL() {
            String aid;
            C1655210t48 c1655210t48 = this.LIZ;
            IPinchViewModel iPinchViewModel = c1655210t48.n;
            boolean z = false;
            if (iPinchViewModel != null) {
                Aweme aweme = c1655210t48.videoItemParams.getAweme();
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                if (iPinchViewModel.LC0(aid)) {
                    z = true;
                    IPinchViewModel iPinchViewModel2 = this.LIZ.n;
                    if (iPinchViewModel2 != null) {
                        iPinchViewModel2.m20("");
                    }
                }
            }
            return z;
        }
    };

    /* renamed from: t, reason: collision with root package name */
    public final C1655170t44 f3553t = new InterfaceC1654050t2G() { // from class: X.0t44
        @Override // X.InterfaceC1654050t2G
        public final boolean LJJIII() {
            return false;
        }

        @Override // X.InterfaceC1654050t2G
        public final Pair<Boolean, String> LJJIJ() {
            IPinchViewModel iPinchViewModel;
            String aid;
            Aweme awemeY91;
            IPinchViewModel iPinchViewModel2 = this.LIZ.n;
            if (iPinchViewModel2 != null && iPinchViewModel2.Zj() && (iPinchViewModel = this.LIZ.n) != null && iPinchViewModel.tg0()) {
                Aweme aweme = this.LIZ.videoItemParams.getAweme();
                String aid2 = null;
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                IPinchViewModel iPinchViewModel3 = this.LIZ.n;
                if (iPinchViewModel3 != null && (awemeY91 = iPinchViewModel3.y91()) != null) {
                    aid2 = awemeY91.getAid();
                }
                if (Intrinsics.areEqual(aid, aid2)) {
                    IPinchViewModel iPinchViewModel4 = this.LIZ.n;
                    if (iPinchViewModel4 != null) {
                        iPinchViewModel4.pI0();
                    }
                    return new Pair<>(Boolean.TRUE, "pinchStableViewFirstVideo");
                }
            }
            return new Pair<>(Boolean.FALSE, "");
        }
    };
    public final C1328540kZF u = new InterfaceC1328530kZE() { // from class: X.0kZF
        public static final Map LIZIZ = new HashMap();
        public static final Map LIZJ;

        static {
            HashMap map = new HashMap();
            LIZJ = map;
            map.put("disableSendDiggUpdateFailedEvent", "pinch");
            map.put("disableSendDiggViewClickEvent", "pinch");
        }

        @Override // X.InterfaceC1328530kZE
        public void onUnDiggClick(Aweme aweme, String eventType) {
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            Intrinsics.checkNotNullParameter(eventType, "eventType");
        }

        @Override // X.InterfaceC1328530kZE, X.InterfaceC547400LSd
        public Map<String, Integer> providePriorityInfo() {
            return LIZIZ;
        }

        @Override // X.InterfaceC1328530kZE, X.InterfaceC547400LSd
        public Map<String, String> providePrioritySceneInfo() {
            return LIZJ;
        }

        @Override // X.InterfaceC1328530kZE
        public boolean disableSendDiggUpdateFailedEvent() {
            IPinchViewModel iPinchViewModel = this.LIZ.n;
            if (iPinchViewModel == null || !iPinchViewModel.Eg1()) {
                return false;
            }
            return true;
        }

        @Override // X.InterfaceC1328530kZE
        public boolean disableSendDiggViewClickEvent() {
            IPinchViewModel iPinchViewModel = this.LIZ.n;
            if (iPinchViewModel == null || !iPinchViewModel.Eg1()) {
                return false;
            }
            return true;
        }

        @Override // X.InterfaceC1328530kZE
        public void onDiggClick(Aweme aweme, String eventType) {
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            Intrinsics.checkNotNullParameter(eventType, "eventType");
            C1655210t48 c1655210t48 = this.LIZ;
            IPinchViewModel iPinchViewModel = c1655210t48.n;
            if (iPinchViewModel != null && !iPinchViewModel.Eg1()) {
                C2253641D2p.LIZIZ.LJJJJLL(aweme, c1655210t48.getQContext(), eventType, "like");
            }
        }

        @Override // X.InterfaceC1328530kZE
        public void onDiggFailed(QContext qContext, QModel qModel, Aweme aweme, String str) {
            C1328510kZC.LIZIZ(qContext, qModel, aweme, str);
        }

        @Override // X.InterfaceC1328530kZE
        public void onDiggSuccess(QContext qContext, QModel qModel, Aweme aweme, String str, androidx.core.util.Pair<String, Integer> pair) {
            C1328510kZC.LIZJ(qContext, qModel, aweme, str, pair);
        }

        @Override // X.InterfaceC1328530kZE
        public boolean interceptDiggClick(QContext qContext, QModel qModel, Aweme aweme, boolean z, String str) {
            C1328510kZC.LIZ(qContext, qModel, aweme, str);
            return false;
        }

        @Override // X.InterfaceC1328530kZE
        public void onDiggRequest(int i, QContext qContext, QModel qModel, Aweme aweme, String str) {
            Intrinsics.checkNotNullParameter(qContext, "qContext");
        }

        @Override // X.InterfaceC1328530kZE
        public boolean sendCustomDiggRequest(QContext qContext, QModel qModel, Aweme aweme, boolean z, Function1<? super Throwable, Unit> function1) {
            C1328510kZC.LIZLLL(qContext, function1);
            return false;
        }
    };

    @Override // X.C818380Vwn, X.C818150VwQ, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustUnbind() {
        super.mustUnbind();
    }

    @Override // X.C818380Vwn
    public final void unBind() {
        C1025120cfr c1025120cfr;
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null && (c1025120cfr = videoItemParams.feedItemFragment) != null) {
            InterfaceC1669210tQi interfaceC1669210tQiLIZ = C1328480kZ9.LIZ(c1025120cfr);
            interfaceC1669210tQiLIZ.LIZLLL(InterfaceC1655270t4E.class, this.o);
            interfaceC1669210tQiLIZ.LIZLLL(InterfaceC1655260t4D.class, this.p);
            interfaceC1669210tQiLIZ.LIZLLL(InterfaceC2027607qB.class, this.q);
            interfaceC1669210tQiLIZ.LIZLLL(InterfaceC1655280t4F.class, this.r);
            interfaceC1669210tQiLIZ.LIZLLL(InterfaceC1655200t47.class, this.s);
            interfaceC1669210tQiLIZ.LIZLLL(InterfaceC1328530kZE.class, this.u);
            interfaceC1669210tQiLIZ.LIZLLL(InterfaceC1654050t2G.class, this.f3553t);
        }
    }

    @Override // X.C818380Vwn
    public final void initView(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
    }

    @Override // X.C818380Vwn, X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
    }

    @Override // X.C818380Vwn
    public final void T(VideoItemParams videoItemParams) {
        C1025120cfr c1025120cfr;
        super.T(videoItemParams);
        if (videoItemParams != null && (c1025120cfr = videoItemParams.feedItemFragment) != null) {
            C1328480kZ9.LIZ(c1025120cfr).LIZIZ(InterfaceC1654050t2G.class, this.f3553t);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0t4B] */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0t4C] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0t49] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0t4A] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0t46] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0t44] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0kZF] */
    public C1655210t48(View view) {
        this.f3552m = view;
    }

    @Override // X.C818380Vwn
    public final void bind(VideoItemParams videoItemParams) {
        FragmentActivity activity;
        if (videoItemParams != null) {
            Fragment fragment = videoItemParams.fragment;
            if (fragment != null && (activity = fragment.getActivity()) != null) {
                this.n = FeedPinchService.INSTANCE.getPinchViewModel(activity, this.h);
            }
            C1025120cfr c1025120cfr = videoItemParams.feedItemFragment;
            if (c1025120cfr != null) {
                InterfaceC1669210tQi interfaceC1669210tQiLIZ = C1328480kZ9.LIZ(c1025120cfr);
                interfaceC1669210tQiLIZ.LIZIZ(InterfaceC1655270t4E.class, this.o);
                interfaceC1669210tQiLIZ.LIZIZ(InterfaceC1655260t4D.class, this.p);
                interfaceC1669210tQiLIZ.LIZIZ(InterfaceC2027607qB.class, this.q);
                interfaceC1669210tQiLIZ.LIZIZ(InterfaceC1655280t4F.class, this.r);
                interfaceC1669210tQiLIZ.LIZIZ(InterfaceC1655200t47.class, this.s);
                interfaceC1669210tQiLIZ.LIZIZ(InterfaceC1328530kZE.class, this.u);
            }
        }
    }
}
