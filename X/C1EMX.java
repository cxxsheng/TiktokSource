package X;

import Y.ACListenerS40S0100000_2;
import Y.AObjectS184S0100000_49;
import Y.ASListenerS35S0100000_49;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.ui.pullrefresh.DoubleBallSwipeRefreshLayout;
import com.bytedance.android.livesdk.feed.repository.BaseFeedRepository;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EMX, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EMX extends AbstractC2284191EMc implements C0BEM, C1EOG {
    public C1EN1 h;
    public DoubleBallSwipeRefreshLayout j;
    public final C289710BHa k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public C2284471ENe f4783m;
    public final CompositeDisposable n;
    public final C2284211EMe o;
    public C2284231EMg p;
    public final List<Integer> q;
    public final long r;
    public int s;

    @Override // X.C0BEM
    public final boolean OF() {
        return true;
    }

    @Override // X.C0BEM
    public final /* synthetic */ Map OM() {
        return null;
    }

    @Override // X.AbstractC2284191EMc
    public final int getLayoutRes() {
        return R.layout.__res_0x7f0d3b4b;
    }

    @Override // X.AbstractC2284191EMc, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/livesdk/feed/fragment/AppointmentListFragment";
    }

    @Override // X.AbstractC2284191EMc, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "AppointmentListFragment";
    }

    @Override // X.C1EOG
    public final boolean ki() {
        return false;
    }

    @Override // X.C1EOG
    public final String kq(String backUrl) {
        Intrinsics.checkNotNullParameter(backUrl, "backUrl");
        return backUrl;
    }

    @Override // X.C1EOG
    public final long os() {
        return -1L;
    }

    @Override // X.C1EOG
    public final Integer uT() {
        return null;
    }

    @Override // X.AbstractC2284191EMc
    public final List<Integer> AV() {
        return this.q;
    }

    @Override // X.C0BEM
    public final C2284211EMe a7() {
        return this.o;
    }

    @Override // X.AbstractC2284191EMc, X.InterfaceC2284561ENn
    public final String k2() {
        return this.l;
    }

    @Override // X.AbstractC2284191EMc
    public final C1ENQ xV() {
        return this.k;
    }

    @Override // X.AbstractC2284191EMc, X.InterfaceC2284561ENn
    public final long EH() {
        return this.o.LJFF();
    }

    @Override // X.AbstractC2284191EMc
    public final RecyclerView.ItemDecoration zV() {
        return new C0BLG();
    }

    @Override // X.AbstractC2284191EMc
    public final DoubleBallSwipeRefreshLayout BV() {
        DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout = this.j;
        if (doubleBallSwipeRefreshLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("swipeRefresh");
            return null;
        }
        return doubleBallSwipeRefreshLayout;
    }

    @Override // X.AbstractC2284191EMc, X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.n.clear();
    }

    @Override // X.AbstractC2284191EMc, X.InterfaceC2284561ENn
    public final String un() {
        String strLJIIIZ = this.o.LJIIIZ();
        if (strLJIIIZ == null) {
            return "";
        }
        return strLJIIIZ;
    }

    @Override // X.AbstractC2284191EMc
    public final String CV() {
        if (TextUtils.isEmpty(this.o.LJIIJ())) {
            return "";
        }
        String strLJIIJ = this.o.LJIIJ();
        Intrinsics.checkNotNullExpressionValue(strLJIIJ, "getReqFrom(...)");
        return strLJIIJ;
    }

    @Override // X.AbstractC2284191EMc
    public final RecyclerView.LayoutManager getLayoutManager() {
        GridLayoutManager gridLayoutManager = new GridLayoutManager(getContext(), 2);
        gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: X.1ENE
            @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
            public final int getSpanSize(int i) {
                return 2;
            }
        });
        return gridLayoutManager;
    }

    @Override // X.AbstractC2284191EMc, androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        ((ArrayList) this.q).clear();
        C2284231EMg c2284231EMg = this.p;
        if (c2284231EMg != null) {
            c2284231EMg.LIZIZ();
        }
    }

    public C1EMX() {
        final C0BFP c0bfp = new C0BFP(this);
        HashMap map = new HashMap();
        map.put(Integer.valueOf(R.layout.__res_0x7f0d37cb), new C0B4K() { // from class: X.0BFO
            @Override // X.C0B4K
            public final C0BF6 LIZ(ViewGroup parent, Object[] payloads) throws Throwable {
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(payloads, "payloads");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d37cb, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new ViewOnClickListenerC940720aTj(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, c0bfp.LIZ.getContext(), 3, c0bfp.LIZ);
            }
        });
        Integer numValueOf = Integer.valueOf(R.layout.__res_0x7f0d3b5c);
        final C2284821EOn c2284821EOn = c0bfp.LIZJ;
        map.put(numValueOf, new C0B4K() { // from class: X.0BER
            @Override // X.C0B4K
            public final C0BF6 LIZ(ViewGroup viewGroup, Object[] objArr) throws Throwable {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d3b5c, viewGroup, false);
                Intrinsics.checkNotNull(objArr);
                if (objArr.length != 0) {
                    Object obj = objArr[0];
                    if (obj instanceof InterfaceC289120BEt) {
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.livesdk.feed.adapter.IPayloadProvider");
                        ((InterfaceC289120BEt) obj).LIZ();
                    }
                }
                if (objArr.length > 4) {
                    Object obj2 = objArr[4];
                    if (obj2 instanceof PublishSubject) {
                        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type io.reactivex.subjects.PublishSubject<kotlin.Boolean?>");
                    }
                }
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new C285950B2o(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, c2284821EOn);
            }
        });
        this.k = new C289710BHa(map, c0bfp.LIZIZ, c0bfp.LIZ);
        this.l = "";
        this.n = new CompositeDisposable();
        this.o = new C2284211EMe();
        this.q = new ArrayList();
        this.r = 10L;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0037  */
    @Override // X.AbstractC2284191EMc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1EMU uV() {
        /*
            r11 = this;
            X.1EMe r0 = r11.o
            java.lang.String r0 = r0.LJIIIZ()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L37
            X.1EMe r0 = r11.o
            java.lang.String r3 = r0.LJIIIZ()
            X.1EMe r0 = r11.o
            java.lang.String r2 = r0.LJIILJJIL()
            X.1EMe r0 = r11.o
            long r0 = r0.LJFF()
            com.bytedance.android.livesdk.feed.feed.FeedDataKey r1 = com.bytedance.android.livesdk.feed.feed.FeedDataKey.LIZ(r0, r3, r2)
            X.0UGx r0 = X.C773800UGx.LIZ
            r0.getClass()
            X.1ENi r0 = X.C773800UGx.LIZ()
            X.1ENj r3 = r0.LJFF(r1)
            boolean r0 = r3 instanceof com.bytedance.android.livesdk.feed.IFeedRepository
            if (r0 == 0) goto L37
            com.bytedance.android.livesdk.feed.IFeedRepository r3 = (com.bytedance.android.livesdk.feed.IFeedRepository) r3
            if (r3 != 0) goto L78
        L37:
            X.1EOA r3 = new X.1EOA
            X.0UGx r0 = X.C773800UGx.LIZ
            r0.getClass()
            X.1ENi r4 = X.C773800UGx.LIZ()
            com.bytedance.android.live.network.LiveClient r1 = com.bytedance.android.live.network.LiveClient.get()
            java.lang.Class<com.bytedance.android.live.core.feed.FeedApi> r0 = com.bytedance.android.live.core.feed.FeedApi.class
            java.lang.Object r5 = r1.getService(r0)
            com.bytedance.android.live.core.feed.FeedApi r5 = (com.bytedance.android.live.core.feed.FeedApi) r5
            X.0saM r6 = new X.0saM
            r6.<init>()
            X.0saP r7 = new X.0saP
            X.1EO5<T, R> r2 = new io.reactivex.functions.Function() { // from class: X.1EO5
                static {
                    /*
                        X.1EO5 r0 = new X.1EO5
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:X.1EO5<T, R>) X.1EO5.a X.1EO5
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1EO5.<clinit>():void");
                }

                {
                    /*
                        r0 = this;
                        r0.<init>()
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1EO5.<init>():void");
                }

                @Override // io.reactivex.functions.Function
                public final java.lang.Object apply(java.lang.Object r2) {
                    /*
                        r1 = this;
                        com.bytedance.android.livesdk.feed.feed.FeedDataKey r2 = (com.bytedance.android.livesdk.feed.feed.FeedDataKey) r2
                        java.lang.String r0 = "obj"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
                        int r0 = r2.hashCode()
                        java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1EO5.apply(java.lang.Object):java.lang.Object");
                }
            }
            X.0BI9 r1 = new X.0BI9
            r1.<init>()
            X.0dqQ<T1, T2, R> r0 = new io.reactivex.functions.BiFunction() { // from class: X.0dqQ
                static {
                    /*
                        X.0dqQ r0 = new X.0dqQ
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:X.0dqQ<T1, T2, R>) X.0dqQ.LIZ X.0dqQ
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1070110dqQ.<clinit>():void");
                }

                {
                    /*
                        r0 = this;
                        r0.<init>()
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1070110dqQ.<init>():void");
                }

                @Override // io.reactivex.functions.BiFunction
                public final java.lang.Object apply(java.lang.Object r1, java.lang.Object r2) {
                    /*
                        r0 = this;
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
                        return r2
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1070110dqQ.apply(java.lang.Object, java.lang.Object):java.lang.Object");
                }
            }
            r7.<init>(r2, r1, r0)
            X.0saM r8 = new X.0saM
            r8.<init>()
            X.1ENq r9 = X.C773800UGx.LIZIZ()
            X.1END r10 = new X.1END
            boolean r0 = X.C289490BGe.LIZLLL
            com.bytedance.android.livesdk.feed.tab.repository.newtab.NewTabRepository r0 = X.C0B4J.LIZ()
            r10.<init>(r0)
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
        L78:
            boolean r0 = r3 instanceof X.C1EOA
            if (r0 == 0) goto L83
            r0 = r3
            X.1EOA r0 = (X.C1EOA) r0
            if (r0 == 0) goto L83
            r0.v = r11
        L83:
            X.1EMU r2 = new X.1EMU
            boolean r0 = X.C289490BGe.LIZLLL
            com.bytedance.android.livesdk.feed.tab.repository.newtab.NewTabRepository r4 = X.C0B4J.LIZ()
            android.content.Context r0 = com.bytedance.android.livesdk.feed.context.LiveFeedContext.appContext()
            android.content.Context r5 = r0.getApplicationContext()
            X.1ENJ r6 = new X.1ENJ
            r6.<init>()
            X.1EN3 r7 = new X.1EN3
            r7.<init>()
            r2.<init>(r3, r4, r5, r6, r7)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1EMX.uV():X.1EMU");
    }

    @Override // X.AbstractC2284191EMc
    public final C1EN1 vV() {
        final String strRelease;
        String enterFromMerge;
        C0B36 liveOntologyRecord;
        C1EMU c1emu = this.d;
        c1emu.c = this.o.LJFF();
        c1emu.d = this;
        C1EN1 c1en1 = (C1EN1) ViewModelProviders.of(this, c1emu).get(C1EN1.class);
        this.h = c1en1;
        if (c1en1 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataModel");
            c1en1 = null;
        }
        c1en1.e.observe(this, new AObjectS184S0100000_49(this, 31));
        String strCV = CV();
        if (!TextUtils.isEmpty(strCV)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strCV);
            sb.append('_');
            strRelease = StringBuilderCache.release(sb);
        } else {
            strRelease = "";
        }
        C1EN1 c1en12 = this.h;
        if (c1en12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataModel");
            c1en12 = null;
        }
        MutableLiveData<BaseFeedRepository.ApiDataStatus> mutableLiveData = c1en12.y;
        Intrinsics.checkNotNullExpressionValue(mutableLiveData, "refreshApiStatus(...)");
        C1EN1 c1en13 = this.h;
        if (c1en13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataModel");
            c1en13 = null;
        }
        MutableLiveData<BaseFeedRepository.ApiDataStatus> mutableLiveData2 = c1en13.z;
        Intrinsics.checkNotNullExpressionValue(mutableLiveData2, "loadMoreStatus(...)");
        String strLJIIIZ = this.o.LJIIIZ();
        Intrinsics.checkNotNullExpressionValue(strLJIIIZ, "getReplaceEvent(...)");
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService == null || (liveOntologyRecord = liveService.getLiveOntologyRecord()) == null || (enterFromMerge = liveOntologyRecord.getEnterFromMerge()) == null) {
            enterFromMerge = "drawer_null";
        }
        this.p = new C2284231EMg(this, mutableLiveData, mutableLiveData2, strLJIIIZ, enterFromMerge);
        DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout = this.j;
        if (doubleBallSwipeRefreshLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("swipeRefresh");
            doubleBallSwipeRefreshLayout = null;
        }
        doubleBallSwipeRefreshLayout.setOnRefreshListener(new C1EUQ() { // from class: X.1EMp
            @Override // X.C1EUQ
            public final void onRefresh() {
                C2284231EMg c2284231EMg = this.LIZ.p;
                if (c2284231EMg != null) {
                    c2284231EMg.LIZJ(1);
                }
                C1EN1 c1en14 = this.LIZ.h;
                if (c1en14 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dataModel");
                    c1en14 = null;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                sb2.append("feed_refresh");
                c1en14.fl1(StringBuilderCache.release(sb2));
                if (!NetworkUtils.isNetworkAvailable(this.LIZ.getContext())) {
                    C1478810oTc.LIZ(this.LIZ.getContext(), R.string.__res_0x7f1196ce);
                }
            }
        });
        C1EN1 c1en14 = this.h;
        if (c1en14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataModel");
            return null;
        }
        return c1en14;
    }

    @Override // X.C1EOG
    public final String Bx(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.o.LJIIIZ());
        sb.append("-drawer_cover");
        return StringBuilderCache.release(sb);
    }

    @Override // X.AbstractC2284191EMc, androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (!z) {
            C2284231EMg c2284231EMg = this.p;
            if (c2284231EMg != null) {
                c2284231EMg.LIZIZ();
                return;
            }
            return;
        }
        C2284231EMg c2284231EMg2 = this.p;
        if (c2284231EMg2 == null) {
            return;
        }
        c2284231EMg2.LJFF = SystemClock.elapsedRealtime();
    }

    @Override // X.AbstractC2284191EMc, X.C04YA, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C2284211EMe c2284211EMe = this.o;
        c2284211EMe.LJJIJ("https://webcast.amemv.com/webcast/appointment/feed/");
        c2284211EMe.LJJIII("drawer_chosen");
        c2284211EMe.LJJIIZI(5);
        c2284211EMe.LJJI(this.r);
        String strLJIILJJIL = this.o.LJIILJJIL();
        Intrinsics.checkNotNullExpressionValue(strLJIILJJIL, "getUrl(...)");
        this.l = strLJIILJJIL;
        C1EMU c1emu = this.d;
        c1emu.c = this.o.LJFF();
        C2284471ENe c2284471ENe = (C2284471ENe) ViewModelProviders.of(this, c1emu).get(C2284471ENe.class);
        this.f4783m = c2284471ENe;
        if (c2284471ENe != null) {
            c2284471ENe.Zk1();
        }
        C2284471ENe c2284471ENe2 = this.f4783m;
        if (c2284471ENe2 != null) {
            c2284471ENe2.j = this.l;
            c2284471ENe2.i = true;
            c2284471ENe2.d.Cj0();
        }
    }

    @Override // X.AbstractC2284191EMc, X.C04YA, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.back_btn);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBackBtn");
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 4578));
    }

    @Override // X.AbstractC2284191EMc, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewOnCreateView = super.onCreateView(inflater, viewGroup, bundle);
        if (viewOnCreateView != null) {
            this.j = (DoubleBallSwipeRefreshLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewOnCreateView, R.id.zlz);
            this.e.addOnScrollListener(new ASListenerS35S0100000_49(this, 14));
        }
        HashMap map = new HashMap();
        map.put("enter_method", "research_activity_page");
        C0B3N.LIZLLL("livesdk_live_program_page_show", map);
        return viewOnCreateView;
    }
}
