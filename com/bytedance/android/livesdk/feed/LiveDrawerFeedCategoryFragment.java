package com.bytedance.android.livesdk.feed;

import X.AbstractC2284191EMc;
import X.C04YG;
import X.C0B2W;
import X.C0B34;
import X.C0B36;
import X.C0B4J;
import X.C0B4K;
import X.C0B8Y;
import X.C0BEM;
import X.C0BLG;
import X.C0XNL;
import X.C1408530meG;
import X.C1478810oTc;
import X.C1621630sBy;
import X.C1EMU;
import X.C1EMV;
import X.C1EN1;
import X.C1ENQ;
import X.C1ENR;
import X.C1EOA;
import X.C1EOG;
import X.C1EUQ;
import X.C2284001ELj;
import X.C2284011ELk;
import X.C2284211EMe;
import X.C2284231EMg;
import X.C2284241EMh;
import X.C2284261EMj;
import X.C2284431ENa;
import X.C2284471ENe;
import X.C286110B3e;
import X.C286920B6h;
import X.C288980BEf;
import X.C289490BGe;
import X.C289710BHa;
import X.C302660Bmv;
import X.C773800UGx;
import X.C910450Zgu;
import X.C911500Zib;
import X.C912280Zjr;
import X.C912290Zjs;
import X.InterfaceC1162204Zt;
import X.InterfaceC1485280oe3;
import X.InterfaceC2283991ELi;
import X.InterfaceC2284041ELn;
import X.InterfaceC2284511ENi;
import X.InterfaceC285980B2r;
import X.InterfaceC911610Zim;
import Y.AConsumerS136S0100000_49;
import Y.AObjectS184S0100000_49;
import Y.ASListenerS35S0100000_49;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.ai.api.IAiService;
import com.bytedance.android.live.ai.api.InferResponse;
import com.bytedance.android.live.ai.api.business.drawerPredict.DrawerPredictResultStrategy;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.base.model.follow.PlaceHolder;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.ui.DouyinLoadingLayout;
import com.bytedance.android.livesdk.chatroom.ui.pullrefresh.DoubleBallSwipeRefreshLayout;
import com.bytedance.android.livesdk.feed.LiveDrawerFeedCategoryFragment;
import com.bytedance.android.livesdk.feed.drawerfeed.autoplay.DrawerFeedPreviewHelper;
import com.bytedance.android.livesdk.feed.drawerfeed.viewholder.DrawerHistoryItemViewHolder;
import com.bytedance.android.livesdk.feed.repository.BaseFeedRepository;
import com.bytedance.android.livesdk.feed.setting.LiveFeedSettings;
import com.bytedance.android.livesdk.feed.tab.repository.newtab.NewTabRepository;
import com.bytedance.android.livesdk.user.LiveEmptyObserver;
import com.bytedance.android.livesdk.user.MiddlewareLoginParams;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.feed.LiveRoomListDataSource;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.livesdkapi.util.url.UrlBuilder;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;
import io.reactivex.subjects.PublishSubject;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public final class LiveDrawerFeedCategoryFragment extends AbstractC2284191EMc implements C0BEM, C1EOG, InterfaceC285980B2r {
    public boolean A;
    public int B;
    public int C;
    public long D;
    public long E;
    public int F;
    public boolean G;
    public final List<Integer> H;
    public int I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f6432J;
    public LinearLayout K;
    public WeakReference<C910450Zgu> L;
    public WeakReference<InterfaceC911610Zim> M;
    public Map<String, String> N;

    /* renamed from: O, reason: collision with root package name */
    public final C286920B6h f6433O;
    public C1EN1 h;
    public DoubleBallSwipeRefreshLayout j;
    public DouyinLoadingLayout k;
    public final InterfaceC2284511ENi l;

    /* renamed from: m, reason: collision with root package name */
    public final C289710BHa f6434m;
    public final DrawerFeedPreviewHelper n;
    public C1EMV o;
    public C302660Bmv p;
    public String q;
    public C2284471ENe r;
    public View s;

    /* renamed from: t, reason: collision with root package name */
    public final CompositeDisposable f6435t;
    public C2284211EMe u;
    public InterfaceC2283991ELi v;
    public C2284011ELk w;
    public InterfaceC2284041ELn x;
    public C2284231EMg y;
    public boolean z;

    @Override // X.AbstractC2284191EMc
    public final String CV() {
        return "";
    }

    @Override // X.C0BEM
    public final boolean OF() {
        return true;
    }

    @Override // X.AbstractC2284191EMc
    public final int getLayoutRes() {
        return R.layout.__res_0x7f0d3b50;
    }

    @Override // X.AbstractC2284191EMc, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/livesdk/feed/LiveDrawerFeedCategoryFragment";
    }

    @Override // X.AbstractC2284191EMc, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "LiveDrawerFeedCategoryFragment";
    }

    @Override // X.C04YA, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.a201";
    }

    @Override // X.AbstractC2284191EMc
    public final List<Integer> AV() {
        return this.H;
    }

    @Override // X.AbstractC2284191EMc
    public final DoubleBallSwipeRefreshLayout BV() {
        return this.j;
    }

    @Override // X.C0BEM
    public final Map<String, String> OM() {
        return this.N;
    }

    @Override // X.C0BEM
    public final C2284211EMe a7() {
        return this.u;
    }

    @Override // X.AbstractC2284191EMc, X.InterfaceC2284561ENn
    public final String k2() {
        return this.q;
    }

    @Override // X.AbstractC2284191EMc
    public final C1ENQ xV() {
        return this.f6434m;
    }

    @Override // X.AbstractC2284191EMc, X.InterfaceC2284561ENn
    public final long EH() {
        return this.u.LJFF();
    }

    @Override // X.AbstractC2284191EMc
    public final void EV() {
        C2284231EMg c2284231EMg = this.y;
        if (c2284231EMg != null) {
            c2284231EMg.LIZ();
        }
    }

    @Override // X.AbstractC2284191EMc
    public final RecyclerView.ItemDecoration zV() {
        return new C0BLG();
    }

    @Override // X.C1EOG
    public final boolean ki() {
        if (this.u.LJIILIIL() == 1) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC2284191EMc, androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        ((ArrayList) this.H).clear();
        LJJLIIIJL();
    }

    @Override // X.AbstractC2284191EMc, X.InterfaceC2284561ENn
    public final String un() {
        String strLJIIIZ = this.u.LJIIIZ();
        Intrinsics.checkNotNullExpressionValue(strLJIIIZ, "getReplaceEvent(...)");
        return strLJIIIZ;
    }

    @Override // X.AbstractC2284191EMc
    public final boolean FV() {
        if (this.u.LJIILLIIL() && !((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().isLogin()) {
            return true;
        }
        return false;
    }

    public final boolean GV() {
        View view = this.s;
        if ((view != null && view.getVisibility() == 0) || this.A) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC285980B2r
    public final String aE() {
        String strLJI;
        if (this.u.LJIILIIL() == 1 || (strLJI = this.u.LJI()) == null) {
            return "";
        }
        return strLJI;
    }

    @Override // X.AbstractC2284191EMc
    public final RecyclerView.LayoutManager getLayoutManager() {
        LiveDrawerGridLayoutManager liveDrawerGridLayoutManager = new LiveDrawerGridLayoutManager(getContext());
        liveDrawerGridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: X.1ELm
            @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
            public final int getSpanSize(int i) {
                int itemViewType = this.LIZ.f6434m.getItemViewType(i);
                this.LIZ.getClass();
                if (itemViewType == R.layout.__res_0x7f0d3b5e || itemViewType == R.layout.__res_0x7f0d3b5a) {
                    return 1;
                }
                return 2;
            }
        });
        return liveDrawerGridLayoutManager;
    }

    @Override // X.C1EOG
    public final Integer uT() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            return Integer.valueOf(arguments.getInt("insert_room_reason"));
        }
        return null;
    }

    public final void LJJLIIIJL() {
        C1EMV c1emv = this.o;
        if (c1emv != null && c1emv.e == Long.MAX_VALUE) {
            c1emv.e = System.currentTimeMillis();
        }
        C2284231EMg c2284231EMg = this.y;
        if (c2284231EMg != null) {
            c2284231EMg.LIZIZ();
        }
        this.n.LIZJ();
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        C1ENR c1enr;
        super.onDestroyView();
        this.e.setAdapter(null);
        Boolean value = C1408530meG.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        if (value.booleanValue() && (c1enr = this.f) != null) {
            c1enr.LIZ();
        }
    }

    @Override // X.C1EOG
    public final long os() {
        long j = this.E;
        if (j == -1 || !Long.valueOf(j).equals(Long.valueOf(this.u.LJIILIIL()))) {
            return -1L;
        }
        return this.D;
    }

    @Override // X.InterfaceC285980B2r
    public final C2284211EMe T6() {
        C2284211EMe c2284211EMe;
        boolean z = C289490BGe.LIZLLL;
        List<C2284211EMe> listLIZJ = C0B4J.LIZ().LIZJ();
        if (listLIZJ != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listLIZJ) {
                if (((C2284211EMe) obj).LJIILIIL() == 1) {
                    arrayList.add(obj);
                }
            }
            if ((!arrayList.isEmpty()) && (c2284211EMe = (C2284211EMe) arrayList.get(0)) != null) {
                return c2284211EMe;
            }
        }
        return this.u;
    }

    @Override // X.AbstractC2284191EMc, X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroy() {
        IFeedRepository iFeedRepository;
        C1EN1 c1en1;
        C1EOA c1eoa;
        C1EN1 c1en1Yk1;
        super.onDestroy();
        C2284011ELk c2284011ELk = this.w;
        if (c2284011ELk != null && (c1en1Yk1 = c2284011ELk.Yk1(this.u.LJFF())) != null) {
            iFeedRepository = c1en1Yk1.s;
        } else {
            iFeedRepository = null;
        }
        if ((iFeedRepository instanceof C1EOA) && (c1eoa = (C1EOA) iFeedRepository) != null) {
            c1eoa.v = null;
        }
        this.f6435t.clear();
        DrawerFeedPreviewHelper drawerFeedPreviewHelper = this.n;
        drawerFeedPreviewHelper.LIZJ();
        Disposable disposable = drawerFeedPreviewHelper.LIZJ;
        if (disposable != null) {
            disposable.dispose();
        }
        QmiHandler.removeCallbacks2(GlobalHandler.LIZIZ(), drawerFeedPreviewHelper.LJ);
        if (this.f6432J && (c1en1 = this.h) != null) {
            c1en1.L = false;
            c1en1.nJ();
        }
        this.M = null;
        this.L = null;
        C1EN1 c1en12 = this.h;
        if (c1en12 != null && !c1en12.L) {
            c1en12.j.postValue(null);
        }
    }

    public final void refresh() {
        String strRelease = "";
        if (!TextUtils.isEmpty("")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("");
            sb.append('_');
            strRelease = StringBuilderCache.release(sb);
        }
        C2284231EMg c2284231EMg = this.y;
        if (c2284231EMg != null) {
            c2284231EMg.LIZJ(3);
        }
        C1EN1 c1en1 = this.h;
        if (c1en1 != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append("click_top_tab");
            c1en1.fl1(StringBuilderCache.release(sb2));
        }
        if (!NetworkUtils.isNetworkAvailable(getContext())) {
            C1478810oTc.LIZ(getContext(), R.string.__res_0x7f1196ce);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // X.AbstractC2284191EMc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1EMU uV() {
        /*
            r11 = this;
            X.1ELk r2 = r11.w
            if (r2 == 0) goto L24
            X.1EMe r0 = r11.u
            long r0 = r0.LJFF()
            X.1EN1 r0 = r2.Yk1(r0)
            if (r0 == 0) goto L24
            com.bytedance.android.livesdk.feed.IFeedRepository r3 = r0.s
            com.bytedance.android.livesdk.feed.feed.FeedDataKey r1 = r0.bl1()
            X.0UGx r0 = X.C773800UGx.LIZ
            r0.getClass()
            X.1ENi r0 = X.C773800UGx.LIZ()
            r0.LJII(r1, r3)
            if (r3 != 0) goto L9c
        L24:
            X.1EMe r0 = r11.u
            java.lang.String r0 = r0.LJIIIZ()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L5b
            X.1EMe r0 = r11.u
            java.lang.String r3 = r0.LJIIIZ()
            X.1EMe r0 = r11.u
            java.lang.String r2 = r0.LJIILJJIL()
            X.1EMe r0 = r11.u
            long r0 = r0.LJFF()
            com.bytedance.android.livesdk.feed.feed.FeedDataKey r1 = com.bytedance.android.livesdk.feed.feed.FeedDataKey.LIZ(r0, r3, r2)
            X.0UGx r0 = X.C773800UGx.LIZ
            r0.getClass()
            X.1ENi r0 = X.C773800UGx.LIZ()
            X.1ENj r3 = r0.LJFF(r1)
            boolean r0 = r3 instanceof com.bytedance.android.livesdk.feed.IFeedRepository
            if (r0 == 0) goto L5b
            com.bytedance.android.livesdk.feed.IFeedRepository r3 = (com.bytedance.android.livesdk.feed.IFeedRepository) r3
            if (r3 != 0) goto L9c
        L5b:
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
            X.1EO2<T, R> r2 = new io.reactivex.functions.Function() { // from class: X.1EO2
                static {
                    /*
                        X.1EO2 r0 = new X.1EO2
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:X.1EO2<T, R>) X.1EO2.a X.1EO2
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1EO2.<clinit>():void");
                }

                {
                    /*
                        r0 = this;
                        r0.<init>()
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1EO2.<init>():void");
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
                    throw new UnsupportedOperationException("Method not decompiled: X.C1EO2.apply(java.lang.Object):java.lang.Object");
                }
            }
            X.0BI9 r1 = new X.0BI9
            r1.<init>()
            X.0dqN<T1, T2, R> r0 = new io.reactivex.functions.BiFunction() { // from class: X.0dqN
                static {
                    /*
                        X.0dqN r0 = new X.0dqN
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:X.0dqN<T1, T2, R>) X.0dqN.LIZ X.0dqN
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1070080dqN.<clinit>():void");
                }

                {
                    /*
                        r0 = this;
                        r0.<init>()
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1070080dqN.<init>():void");
                }

                @Override // io.reactivex.functions.BiFunction
                public final java.lang.Object apply(java.lang.Object r1, java.lang.Object r2) {
                    /*
                        r0 = this;
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
                        return r2
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1070080dqN.apply(java.lang.Object, java.lang.Object):java.lang.Object");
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
        L9c:
            boolean r0 = r3 instanceof X.C1EOA
            if (r0 == 0) goto La7
            r0 = r3
            X.1EOA r0 = (X.C1EOA) r0
            if (r0 == 0) goto La7
            r0.v = r11
        La7:
            X.1EMU r2 = new X.1EMU
            boolean r0 = X.C289490BGe.LIZLLL
            com.bytedance.android.livesdk.feed.tab.repository.newtab.NewTabRepository r4 = X.C0B4J.LIZ()
            android.content.Context r0 = com.bytedance.android.livesdk.feed.context.LiveFeedContext.appContext()
            android.content.Context r5 = r0.getApplicationContext()
            X.1ENF r6 = new X.1ENF
            r6.<init>()
            X.1EN3 r7 = new X.1EN3
            r7.<init>()
            r2.<init>(r3, r4, r5, r6, r7)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.feed.LiveDrawerFeedCategoryFragment.uV():X.1EMU");
    }

    /* JADX WARN: Type inference failed for: r0v41, types: [X.0B6h] */
    public LiveDrawerFeedCategoryFragment() {
        C773800UGx.LIZ.getClass();
        this.l = C773800UGx.LIZ();
        final C288980BEf c288980BEf = new C288980BEf(this, this);
        HashMap map = new HashMap();
        Integer numValueOf = Integer.valueOf(R.layout.__res_0x7f0d3ca5);
        final C0B2W c0b2w = c288980BEf.LJFF;
        final InterfaceC2284511ENi interfaceC2284511ENi = c288980BEf.LIZJ;
        final NewTabRepository newTabRepository = c288980BEf.LIZLLL;
        final LiveRoomListDataSource liveRoomListDataSource = c288980BEf.LJ;
        map.put(numValueOf, new C0B4K() { // from class: X.0BET
            /* JADX WARN: Removed duplicated region for block: B:32:0x0084  */
            /* JADX WARN: Removed duplicated region for block: B:33:0x0086  */
            /* JADX WARN: Removed duplicated region for block: B:34:0x0088  */
            @Override // X.C0B4K
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final X.C0BF6 LIZ(android.view.ViewGroup r14, java.lang.Object[] r15) throws java.lang.Throwable {
                /*
                    r13 = this;
                    java.lang.String r0 = "parent"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
                    java.lang.String r0 = "payloads"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r0)
                    android.content.Context r0 = r14.getContext()
                    android.view.LayoutInflater r2 = android.view.LayoutInflater.from(r0)
                    r0 = 2131573925(0x7f0d3ca5, float:1.8773603E38)
                    r1 = 0
                    android.view.View r4 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(r2, r0, r14, r1)
                    int r0 = r15.length
                    r2 = 1
                    if (r0 != 0) goto L8a
                    r0 = 1
                L1f:
                    r0 = r0 ^ 1
                    r3 = 0
                    if (r0 == 0) goto L88
                    r1 = r15[r1]
                    boolean r0 = r1 instanceof X.InterfaceC289120BEt
                    if (r0 == 0) goto L88
                    java.lang.String r0 = "null cannot be cast to non-null type com.bytedance.android.livesdk.feed.adapter.IPayloadProvider"
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
                    X.0BEt r1 = (X.InterfaceC289120BEt) r1
                    com.bytedance.android.livesdk.feed.feed.FeedDataKey r7 = r1.LIZ()
                L35:
                    int r0 = r15.length
                    if (r0 <= r2) goto L86
                    r10 = r15[r2]
                    boolean r0 = r10 instanceof io.reactivex.subjects.PublishSubject
                    if (r0 == 0) goto L86
                    java.lang.String r0 = "null cannot be cast to non-null type io.reactivex.subjects.PublishSubject<com.bytedance.android.live.base.model.feed.FeedItem?>"
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r10, r0)
                    io.reactivex.subjects.PublishSubject r10 = (io.reactivex.subjects.PublishSubject) r10
                L45:
                    int r1 = r15.length
                    java.lang.String r2 = "null cannot be cast to non-null type io.reactivex.subjects.PublishSubject<kotlin.Any?>"
                    r0 = 2
                    if (r1 <= r0) goto L54
                    r1 = r15[r0]
                    boolean r0 = r1 instanceof io.reactivex.subjects.PublishSubject
                    if (r0 == 0) goto L54
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r2)
                L54:
                    int r1 = r15.length
                    r0 = 3
                    if (r1 <= r0) goto L61
                    r1 = r15[r0]
                    boolean r0 = r1 instanceof io.reactivex.subjects.PublishSubject
                    if (r0 == 0) goto L61
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r2)
                L61:
                    int r1 = r15.length
                    r0 = 4
                    if (r1 <= r0) goto L84
                    r11 = r15[r0]
                    boolean r0 = r11 instanceof io.reactivex.subjects.PublishSubject
                    if (r0 == 0) goto L84
                    java.lang.String r0 = "null cannot be cast to non-null type io.reactivex.subjects.PublishSubject<kotlin.Boolean?>"
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r11, r0)
                    io.reactivex.subjects.PublishSubject r11 = (io.reactivex.subjects.PublishSubject) r11
                L72:
                    X.0B3j r3 = new X.0B3j
                    X.0B2W r5 = r4
                    X.1ENi r6 = r1
                    X.1EOf r8 = r2
                    X.0Ajb r9 = r5
                    X.0BEf r0 = r3
                    com.bytedance.android.livesdk.feed.LiveDrawerFeedCategoryFragment r12 = r0.LIZ
                    r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12)
                    return r3
                L84:
                    r11 = r3
                    goto L72
                L86:
                    r10 = r3
                    goto L45
                L88:
                    r7 = r3
                    goto L35
                L8a:
                    r0 = 0
                    goto L1f
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0BET.LIZ(android.view.ViewGroup, java.lang.Object[]):X.0BF6");
            }
        });
        Integer numValueOf2 = Integer.valueOf(R.layout.__res_0x7f0d3b5e);
        final C0B2W c0b2w2 = c288980BEf.LJFF;
        final InterfaceC2284511ENi interfaceC2284511ENi2 = c288980BEf.LIZJ;
        final NewTabRepository newTabRepository2 = c288980BEf.LIZLLL;
        final LiveRoomListDataSource liveRoomListDataSource2 = c288980BEf.LJ;
        map.put(numValueOf2, new C0B4K() { // from class: X.0BES
            /* JADX WARN: Removed duplicated region for block: B:32:0x0094  */
            /* JADX WARN: Removed duplicated region for block: B:33:0x0096  */
            /* JADX WARN: Removed duplicated region for block: B:34:0x0098  */
            @Override // X.C0B4K
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final X.C0BF6 LIZ(android.view.ViewGroup r18, java.lang.Object[] r19) throws java.lang.Throwable {
                /*
                    r17 = this;
                    java.lang.String r0 = "parent"
                    r13 = r18
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
                    java.lang.String r0 = "payloads"
                    r3 = r19
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
                    android.content.Context r0 = r13.getContext()
                    android.view.LayoutInflater r2 = android.view.LayoutInflater.from(r0)
                    r0 = 2131573598(0x7f0d3b5e, float:1.877294E38)
                    r1 = 0
                    android.view.View r5 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(r2, r0, r13, r1)
                    int r0 = r3.length
                    r2 = 1
                    if (r0 != 0) goto L9a
                    r0 = 1
                L23:
                    r0 = r0 ^ 1
                    r4 = 0
                    if (r0 == 0) goto L98
                    r1 = r3[r1]
                    boolean r0 = r1 instanceof X.InterfaceC289120BEt
                    if (r0 == 0) goto L98
                    java.lang.String r0 = "null cannot be cast to non-null type com.bytedance.android.livesdk.feed.adapter.IPayloadProvider"
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
                    X.0BEt r1 = (X.InterfaceC289120BEt) r1
                    com.bytedance.android.livesdk.feed.feed.FeedDataKey r8 = r1.LIZ()
                L39:
                    int r0 = r3.length
                    if (r0 <= r2) goto L96
                    r11 = r3[r2]
                    boolean r0 = r11 instanceof io.reactivex.subjects.PublishSubject
                    if (r0 == 0) goto L96
                    java.lang.String r0 = "null cannot be cast to non-null type io.reactivex.subjects.PublishSubject<com.bytedance.android.live.base.model.feed.FeedItem?>"
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r11, r0)
                    io.reactivex.subjects.PublishSubject r11 = (io.reactivex.subjects.PublishSubject) r11
                L49:
                    int r1 = r3.length
                    java.lang.String r2 = "null cannot be cast to non-null type io.reactivex.subjects.PublishSubject<kotlin.Any?>"
                    r0 = 2
                    if (r1 <= r0) goto L58
                    r1 = r3[r0]
                    boolean r0 = r1 instanceof io.reactivex.subjects.PublishSubject
                    if (r0 == 0) goto L58
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r2)
                L58:
                    int r1 = r3.length
                    r0 = 3
                    if (r1 <= r0) goto L65
                    r1 = r3[r0]
                    boolean r0 = r1 instanceof io.reactivex.subjects.PublishSubject
                    if (r0 == 0) goto L65
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r2)
                L65:
                    int r1 = r3.length
                    r0 = 4
                    if (r1 <= r0) goto L94
                    r12 = r3[r0]
                    boolean r0 = r12 instanceof io.reactivex.subjects.PublishSubject
                    if (r0 == 0) goto L94
                    java.lang.String r0 = "null cannot be cast to non-null type io.reactivex.subjects.PublishSubject<kotlin.Boolean?>"
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r12, r0)
                    io.reactivex.subjects.PublishSubject r12 = (io.reactivex.subjects.PublishSubject) r12
                L76:
                    r1 = r17
                    X.0BEf r0 = r3
                    X.0BEM r0 = r0.LIZIZ
                    java.util.Map r14 = r0.OM()
                    X.0B2p r4 = new X.0B2p
                    X.0B2W r6 = r4
                    X.1ENi r7 = r1
                    X.1EOf r9 = r2
                    X.0Ajb r10 = r5
                    X.0BEf r0 = r3
                    com.bytedance.android.livesdk.feed.LiveDrawerFeedCategoryFragment r15 = r0.LIZ
                    r16 = r15
                    r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
                    return r4
                L94:
                    r12 = r4
                    goto L76
                L96:
                    r11 = r4
                    goto L49
                L98:
                    r8 = r4
                    goto L39
                L9a:
                    r0 = 0
                    goto L23
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0BES.LIZ(android.view.ViewGroup, java.lang.Object[]):X.0BF6");
            }
        });
        map.put(Integer.valueOf(R.layout.__res_0x7f0d3b6e), new C0B4K() { // from class: X.0BEh
            public final /* synthetic */ InterfaceC2284941EOz LIZ = new InterfaceC2284941EOz() { // from class: X.0BEv
                @Override // X.InterfaceC2284941EOz
                public final void LIZ() {
                }
            };

            /* JADX WARN: Removed duplicated region for block: B:27:0x0072  */
            /* JADX WARN: Removed duplicated region for block: B:28:0x0074  */
            /* JADX WARN: Removed duplicated region for block: B:29:0x0076  */
            /* JADX WARN: Removed duplicated region for block: B:30:0x0078  */
            @Override // X.C0B4K
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final X.C0BF6 LIZ(android.view.ViewGroup r13, java.lang.Object[] r14) throws java.lang.Throwable {
                /*
                    r12 = this;
                    java.lang.String r0 = "parent"
                    r11 = r13
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
                    java.lang.String r0 = "payloads"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
                    android.content.Context r0 = r11.getContext()
                    android.view.LayoutInflater r2 = android.view.LayoutInflater.from(r0)
                    r0 = 2131573614(0x7f0d3b6e, float:1.8772972E38)
                    r1 = 0
                    android.view.View r4 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(r2, r0, r11, r1)
                    int r0 = r14.length
                    if (r0 != 0) goto L7b
                    r0 = 1
                L1f:
                    r0 = r0 ^ 1
                    r3 = 0
                    if (r0 == 0) goto L78
                    r1 = r14[r1]
                    boolean r0 = r1 instanceof X.InterfaceC289120BEt
                    if (r0 == 0) goto L78
                    java.lang.String r0 = "null cannot be cast to non-null type com.bytedance.android.livesdk.feed.adapter.IPayloadProvider"
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
                    X.0BEt r1 = (X.InterfaceC289120BEt) r1
                    com.bytedance.android.livesdk.feed.feed.FeedDataKey r6 = r1.LIZ()
                    X.0B8Y r5 = r1.LIZIZ()
                L39:
                    int r1 = r14.length
                    java.lang.String r2 = "null cannot be cast to non-null type io.reactivex.subjects.PublishSubject<kotlin.Any?>"
                    r0 = 2
                    if (r1 <= r0) goto L76
                    r7 = r14[r0]
                    boolean r0 = r7 instanceof io.reactivex.subjects.PublishSubject
                    if (r0 == 0) goto L76
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r7, r2)
                    io.reactivex.subjects.PublishSubject r7 = (io.reactivex.subjects.PublishSubject) r7
                L4a:
                    int r1 = r14.length
                    r0 = 3
                    if (r1 <= r0) goto L74
                    r8 = r14[r0]
                    boolean r0 = r8 instanceof io.reactivex.subjects.PublishSubject
                    if (r0 == 0) goto L74
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r8, r2)
                    io.reactivex.subjects.PublishSubject r8 = (io.reactivex.subjects.PublishSubject) r8
                L59:
                    int r1 = r14.length
                    r0 = 4
                    if (r1 <= r0) goto L72
                    r9 = r14[r0]
                    boolean r0 = r9 instanceof io.reactivex.subjects.PublishSubject
                    if (r0 == 0) goto L72
                    java.lang.String r0 = "null cannot be cast to non-null type io.reactivex.subjects.PublishSubject<kotlin.Boolean?>"
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r9, r0)
                    io.reactivex.subjects.PublishSubject r9 = (io.reactivex.subjects.PublishSubject) r9
                L6a:
                    X.1EP1 r3 = new X.1EP1
                    X.1EOz r10 = r12.LIZ
                    r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11)
                    return r3
                L72:
                    r9 = r3
                    goto L6a
                L74:
                    r8 = r3
                    goto L59
                L76:
                    r7 = r3
                    goto L4a
                L78:
                    r5 = r3
                    r6 = r3
                    goto L39
                L7b:
                    r0 = 0
                    goto L1f
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C289000BEh.LIZ(android.view.ViewGroup, java.lang.Object[]):X.0BF6");
            }
        });
        map.put(Integer.valueOf(R.layout.__res_0x7f0d4230), new C0B4K() { // from class: X.0BF3
            @Override // X.C0B4K
            public final C0BF6 LIZ(ViewGroup parent, Object[] objArr) {
                Intrinsics.checkNotNullParameter(parent, "parent");
                return new C0BF5(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d4230, parent, false));
            }
        });
        map.put(Integer.valueOf(R.layout.__res_0x7f0d422f), new C0B4K() { // from class: X.0BEr
            @Override // X.C0B4K
            public final C0BF6 LIZ(ViewGroup parent, Object[] objArr) {
                Intrinsics.checkNotNullParameter(parent, "parent");
                return new C289090BEq(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d422f, parent, false));
            }
        });
        map.put(Integer.valueOf(R.layout.__res_0x7f0d3cab), new C0B4K() { // from class: X.0BEb
            /* JADX WARN: Removed duplicated region for block: B:14:0x0050  */
            @Override // X.C0B4K
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final X.C0BF6 LIZ(android.view.ViewGroup r5, java.lang.Object[] r6) throws java.lang.Throwable {
                /*
                    r4 = this;
                    java.lang.String r0 = "parent"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                    java.lang.String r0 = "payloads"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                    int r0 = r6.length
                    r2 = 0
                    if (r0 == 0) goto L50
                    r1 = r6[r2]
                    boolean r0 = r1 instanceof X.InterfaceC289120BEt
                    if (r0 == 0) goto L50
                    java.lang.String r0 = "null cannot be cast to non-null type com.bytedance.android.livesdk.feed.adapter.IPayloadProvider"
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
                    X.0BEt r1 = (X.InterfaceC289120BEt) r1
                    X.0B8Y r3 = r1.LIZIZ()
                L1f:
                    android.content.Context r0 = r5.getContext()
                    android.view.LayoutInflater r1 = android.view.LayoutInflater.from(r0)
                    r0 = 2131573931(0x7f0d3cab, float:1.8773615E38)
                    android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(r1, r0, r5, r2)
                    com.bytedance.android.live.core.setting.SettingKey<java.lang.Integer> r0 = com.bytedance.android.livesdk.feed.setting.LiveFeedSettings.DOUYIN_LIVE_FEED_TOP_HINT
                    java.lang.Object r0 = r0.getValue()
                    java.lang.Integer r0 = (java.lang.Integer) r0
                    if (r0 == 0) goto L4a
                    int r0 = r0.intValue()
                    if (r0 != 0) goto L4a
                    r0 = 2131407534(0x7f0ab2ae, float:1.8436122E38)
                    android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r2, r0)
                    r0 = 8
                    r1.setVisibility(r0)
                L4a:
                    X.0B3L r0 = new X.0B3L
                    r0.<init>(r2, r3)
                    return r0
                L50:
                    r3 = 0
                    goto L1f
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C288940BEb.LIZ(android.view.ViewGroup, java.lang.Object[]):X.0BF6");
            }
        });
        map.put(Integer.valueOf(R.layout.__res_0x7f0d3b5b), new C0B4K() { // from class: X.0BEw
            @Override // X.C0B4K
            public final C0BF6 LIZ(ViewGroup viewGroup, Object[] objArr) throws Throwable {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d3b5b, viewGroup, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                Intrinsics.checkNotNull(viewGroup);
                return new C0BF8(viewGroup, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }
        });
        map.put(Integer.valueOf(R.layout.__res_0x7f0d3b5a), new C0B4K() { // from class: X.0BEy
            @Override // X.C0B4K
            public final C0BF6 LIZ(ViewGroup viewGroup, Object[] objArr) throws Throwable {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d3b5a, viewGroup, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                Intrinsics.checkNotNull(viewGroup);
                return new C0BF7(viewGroup, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }
        });
        Integer numValueOf3 = Integer.valueOf(R.layout.__res_0x7f0d3ca4);
        final C0B2W c0b2w3 = c288980BEf.LJFF;
        final InterfaceC2284511ENi interfaceC2284511ENi3 = c288980BEf.LIZJ;
        final NewTabRepository newTabRepository3 = c288980BEf.LIZLLL;
        final LiveRoomListDataSource liveRoomListDataSource3 = c288980BEf.LJ;
        map.put(numValueOf3, new C0B4K(c0b2w3, interfaceC2284511ENi3, newTabRepository3, liveRoomListDataSource3) { // from class: X.0BEU
            public final /* synthetic */ InterfaceC2284511ENi LIZ;
            public final /* synthetic */ InterfaceC2284741EOf LIZIZ;

            {
                this.LIZ = interfaceC2284511ENi3;
                this.LIZIZ = newTabRepository3;
            }

            /* JADX WARN: Removed duplicated region for block: B:32:0x007c  */
            /* JADX WARN: Removed duplicated region for block: B:33:0x007e  */
            /* JADX WARN: Removed duplicated region for block: B:34:0x0080  */
            @Override // X.C0B4K
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final X.C0BF6 LIZ(android.view.ViewGroup r11, java.lang.Object[] r12) throws java.lang.Throwable {
                /*
                    r10 = this;
                    java.lang.String r0 = "parent"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
                    java.lang.String r0 = "payloads"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
                    android.content.Context r0 = r11.getContext()
                    android.view.LayoutInflater r2 = android.view.LayoutInflater.from(r0)
                    r0 = 2131573924(0x7f0d3ca4, float:1.8773601E38)
                    r1 = 0
                    android.view.View r4 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(r2, r0, r11, r1)
                    int r0 = r12.length
                    r2 = 1
                    if (r0 != 0) goto L82
                    r0 = 1
                L1f:
                    r0 = r0 ^ 1
                    r3 = 0
                    if (r0 == 0) goto L80
                    r1 = r12[r1]
                    boolean r0 = r1 instanceof X.InterfaceC289120BEt
                    if (r0 == 0) goto L80
                    java.lang.String r0 = "null cannot be cast to non-null type com.bytedance.android.livesdk.feed.adapter.IPayloadProvider"
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
                    X.0BEt r1 = (X.InterfaceC289120BEt) r1
                    com.bytedance.android.livesdk.feed.feed.FeedDataKey r6 = r1.LIZ()
                L35:
                    int r0 = r12.length
                    if (r0 <= r2) goto L43
                    r1 = r12[r2]
                    boolean r0 = r1 instanceof io.reactivex.subjects.PublishSubject
                    if (r0 == 0) goto L43
                    java.lang.String r0 = "null cannot be cast to non-null type io.reactivex.subjects.PublishSubject<com.bytedance.android.live.base.model.feed.FeedItem?>"
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
                L43:
                    int r1 = r12.length
                    java.lang.String r2 = "null cannot be cast to non-null type io.reactivex.subjects.PublishSubject<kotlin.Any?>"
                    r0 = 2
                    if (r1 <= r0) goto L7e
                    r8 = r12[r0]
                    boolean r0 = r8 instanceof io.reactivex.subjects.PublishSubject
                    if (r0 == 0) goto L7e
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r8, r2)
                    io.reactivex.subjects.PublishSubject r8 = (io.reactivex.subjects.PublishSubject) r8
                L54:
                    int r1 = r12.length
                    r0 = 3
                    if (r1 <= r0) goto L7c
                    r9 = r12[r0]
                    boolean r0 = r9 instanceof io.reactivex.subjects.PublishSubject
                    if (r0 == 0) goto L7c
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r9, r2)
                    io.reactivex.subjects.PublishSubject r9 = (io.reactivex.subjects.PublishSubject) r9
                L63:
                    int r1 = r12.length
                    r0 = 4
                    if (r1 <= r0) goto L72
                    r1 = r12[r0]
                    boolean r0 = r1 instanceof io.reactivex.subjects.PublishSubject
                    if (r0 == 0) goto L72
                    java.lang.String r0 = "null cannot be cast to non-null type io.reactivex.subjects.PublishSubject<kotlin.Boolean?>"
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
                L72:
                    X.1EP4 r3 = new X.1EP4
                    X.1ENi r5 = r10.LIZ
                    X.1EOf r7 = r10.LIZIZ
                    r3.<init>(r4, r5, r6, r7, r8, r9)
                    return r3
                L7c:
                    r9 = r3
                    goto L63
                L7e:
                    r8 = r3
                    goto L54
                L80:
                    r6 = r3
                    goto L35
                L82:
                    r0 = 0
                    goto L1f
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0BEU.LIZ(android.view.ViewGroup, java.lang.Object[]):X.0BF6");
            }
        });
        map.put(Integer.valueOf(R.layout.__res_0x7f0d37cb), new C0B4K() { // from class: X.0BFN
            @Override // X.C0B4K
            public final C0BF6 LIZ(ViewGroup parent, Object[] objArr) throws Throwable {
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d37cb, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new ViewOnClickListenerC940720aTj(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, c288980BEf.LIZ.getContext(), 2, c288980BEf.LIZ);
            }
        });
        Integer numValueOf4 = Integer.valueOf(R.layout.__res_0x7f0d3b5c);
        final NewTabRepository newTabRepository4 = c288980BEf.LIZLLL;
        map.put(numValueOf4, new C0B4K() { // from class: X.0BEQ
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
                return new C285950B2o(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, newTabRepository4);
            }
        });
        map.put(Integer.valueOf(R.layout.__res_0x7f0d3b4d), new C0B4K() { // from class: X.0B1l
            @Override // X.C0B4K
            public final C0BF6 LIZ(ViewGroup viewGroup, Object[] objArr) throws Throwable {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d3b4d, viewGroup, false);
                if (objArr.length > 4) {
                    Object obj = objArr[4];
                    if (obj instanceof PublishSubject) {
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type io.reactivex.subjects.PublishSubject<kotlin.Boolean?>");
                    }
                }
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new C285610B1g(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }
        });
        map.put(Integer.valueOf(R.layout.__res_0x7f0d3b59), new C0B4K() { // from class: X.0BEi
            /* JADX WARN: Removed duplicated region for block: B:24:0x0062  */
            /* JADX WARN: Removed duplicated region for block: B:25:0x0064  */
            @Override // X.C0B4K
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final X.C0BF6 LIZ(android.view.ViewGroup r8, java.lang.Object[] r9) throws java.lang.Throwable {
                /*
                    r7 = this;
                    android.content.Context r0 = r8.getContext()
                    android.view.LayoutInflater r2 = android.view.LayoutInflater.from(r0)
                    r0 = 2131573593(0x7f0d3b59, float:1.877293E38)
                    r1 = 0
                    android.view.View r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(r2, r0, r8, r1)
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r9)
                    int r0 = r9.length
                    if (r0 == 0) goto L29
                    r1 = r9[r1]
                    boolean r0 = r1 instanceof X.InterfaceC289120BEt
                    if (r0 == 0) goto L29
                    java.lang.String r0 = "null cannot be cast to non-null type com.bytedance.android.livesdk.feed.adapter.IPayloadProvider"
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
                    X.0BEt r1 = (X.InterfaceC289120BEt) r1
                    r1.LIZ()
                    r1.LIZIZ()
                L29:
                    int r1 = r9.length
                    r6 = 0
                    java.lang.String r5 = "null cannot be cast to non-null type io.reactivex.subjects.PublishSubject<kotlin.Any?>"
                    r0 = 2
                    if (r1 <= r0) goto L64
                    r4 = r9[r0]
                    boolean r0 = r4 instanceof io.reactivex.subjects.PublishSubject
                    if (r0 == 0) goto L64
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r4, r5)
                    io.reactivex.subjects.PublishSubject r4 = (io.reactivex.subjects.PublishSubject) r4
                L3b:
                    int r1 = r9.length
                    r0 = 3
                    if (r1 <= r0) goto L62
                    r2 = r9[r0]
                    boolean r0 = r2 instanceof io.reactivex.subjects.PublishSubject
                    if (r0 == 0) goto L62
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r5)
                    io.reactivex.subjects.PublishSubject r2 = (io.reactivex.subjects.PublishSubject) r2
                L4a:
                    int r1 = r9.length
                    r0 = 4
                    if (r1 <= r0) goto L5c
                    r1 = r9[r0]
                    boolean r0 = r1 instanceof io.reactivex.subjects.PublishSubject
                    if (r0 == 0) goto L5c
                    java.lang.String r0 = "null cannot be cast to non-null type io.reactivex.subjects.PublishSubject<kotlin.Boolean?>"
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
                    r6 = r1
                    io.reactivex.subjects.PublishSubject r6 = (io.reactivex.subjects.PublishSubject) r6
                L5c:
                    X.1EP0 r0 = new X.1EP0
                    r0.<init>(r3, r4, r2, r6)
                    return r0
                L62:
                    r2 = r6
                    goto L4a
                L64:
                    r4 = r6
                    goto L3b
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C289010BEi.LIZ(android.view.ViewGroup, java.lang.Object[]):X.0BF6");
            }
        });
        map.put(Integer.valueOf(R.layout.__res_0x7f0d3b4e), new C0B4K() { // from class: X.0BF2
            @Override // X.C0B4K
            public final C0BF6 LIZ(ViewGroup viewGroup, Object[] objArr) throws Throwable {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d3b4e, viewGroup, false);
                Lifecycle lifecycle = c288980BEf.LIZ.getLifecycle();
                Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
                return new DrawerHistoryItemViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, lifecycle, c288980BEf.LIZ.v);
            }
        });
        this.f6434m = new C289710BHa(map, c288980BEf.LIZJ, c288980BEf.LIZ);
        this.n = new DrawerFeedPreviewHelper();
        this.q = "";
        this.f6435t = new CompositeDisposable();
        boolean z = C289490BGe.LIZLLL;
        C2284211EMe c2284211EMe = C0B4J.LIZ().LIZJ().get(0);
        Intrinsics.checkNotNullExpressionValue(c2284211EMe, "get(...)");
        this.u = c2284211EMe;
        this.A = true;
        this.D = -1L;
        this.E = -1L;
        this.H = new ArrayList();
        this.f6433O = new LiveEmptyObserver<IBaseUser>() { // from class: X.0B6h
            @Override // com.bytedance.android.livesdk.user.LiveEmptyObserver, io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
                this.a.f6435t.add(d);
            }
        };
    }

    @Override // X.AbstractC2284191EMc
    public final C1EN1 vV() throws JSONException {
        C2284431ENa c2284431ENa;
        String enterFromMerge;
        C0B36 liveOntologyRecord;
        C1EN1 c1en1;
        long roomId;
        C910450Zgu c910450Zgu;
        IAiService iAiService;
        InterfaceC911610Zim interfaceC911610Zim;
        InterfaceC1162204Zt<Room> room;
        Room value;
        C1EN1 c1en1Yk1;
        C2284011ELk c2284011ELk = this.w;
        if (c2284011ELk != null && (c1en1Yk1 = c2284011ELk.Yk1(this.u.LJFF())) != null) {
            this.h = c1en1Yk1;
        } else {
            C1EMU c1emu = this.d;
            c1emu.c = this.u.LJFF();
            String str = this.q;
            String strUn = un();
            long jEH = EH();
            C1ENR c1enr = this.f;
            if (c1enr != null) {
                c2284431ENa = c1enr.LIZJ;
            } else {
                c2284431ENa = null;
            }
            if ((c2284431ENa instanceof C2284241EMh) && c2284431ENa != null) {
                c2284431ENa.bl1();
            }
            c1emu.d = C0B34.LIZ(str, strUn, jEH, 4);
            this.h = (C1EN1) ViewModelProviders.of(this, c1emu).get(C1EN1.class);
            C2284011ELk c2284011ELk2 = this.w;
            if (c2284011ELk2 != null) {
                long jLJFF = this.u.LJFF();
                C1EN1 viewModel = this.h;
                Intrinsics.checkNotNull(viewModel);
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                c2284011ELk2.a.put(Long.valueOf(jLJFF), viewModel);
            }
        }
        if (this.u.LJIILIIL() == 1 && this.I == 1) {
            C911500Zib c911500Zib = C911500Zib.LIZ;
            Integer value2 = c911500Zib.getValue();
            if (value2 != null && value2.intValue() == 1) {
                C1EN1 c1en12 = this.h;
                if (c1en12 != null) {
                    c1en12.L = false;
                    c1en12.nJ();
                }
            } else {
                Integer value3 = c911500Zib.getValue();
                if (value3 != null && value3.intValue() == 2) {
                    final C912290Zjs value4 = C912280Zjr.LIZ.getValue();
                    if (value4.LIZJ()) {
                        IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
                        if (iFeatureService != null && !((Boolean) iFeatureService.getFeatureManager().getFeature("drawer_preload_already", Boolean.FALSE)).booleanValue()) {
                            Intrinsics.checkNotNull(value4);
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("predict_action", 1);
                            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                            if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null) {
                                roomId = value.getRoomId();
                            } else {
                                roomId = -1;
                            }
                            jSONObject.put("room_id", roomId);
                            if (this.L == null) {
                                if (this.M == null) {
                                    this.M = new WeakReference<>(new InterfaceC911610Zim() { // from class: X.0Zjz
                                        @Override // X.InterfaceC911610Zim
                                        public final void LIZ(InferResponse inferResponse) {
                                            Integer predictAction;
                                            Boolean value5;
                                            if (inferResponse.LIZ && (inferResponse instanceof C911860ZjB)) {
                                                C911860ZjB c911860ZjB = (C911860ZjB) inferResponse;
                                                DrawerPredictResultStrategy drawerPredictResultStrategy = c911860ZjB.LJFF;
                                                if (drawerPredictResultStrategy != null && (predictAction = drawerPredictResultStrategy.getPredictAction()) != null && predictAction.intValue() == 1) {
                                                    DrawerPredictResultStrategy drawerPredictResultStrategy2 = c911860ZjB.LJFF;
                                                    if (drawerPredictResultStrategy2 != null && Intrinsics.areEqual(drawerPredictResultStrategy2.getValue(), Boolean.TRUE)) {
                                                        this.a.f6432J = true;
                                                    }
                                                    HashMap map = new HashMap();
                                                    map.put("predict_action", "refresh");
                                                    DrawerPredictResultStrategy drawerPredictResultStrategy3 = c911860ZjB.LJFF;
                                                    if (drawerPredictResultStrategy3 != null) {
                                                        value5 = drawerPredictResultStrategy3.getValue();
                                                    } else {
                                                        value5 = null;
                                                    }
                                                    map.put("predict_value", String.valueOf(value5));
                                                    C0B3N.LIZLLL("livesdk_liveai_drawer_predict", map);
                                                    return;
                                                }
                                                return;
                                            }
                                            if (!value4.LIZLLL()) {
                                                return;
                                            }
                                            this.a.f6432J = true;
                                        }
                                    });
                                }
                                WeakReference<InterfaceC911610Zim> weakReference = this.M;
                                if (weakReference != null && (interfaceC911610Zim = weakReference.get()) != null) {
                                    this.L = new WeakReference<>(new C910450Zgu(String.valueOf(System.currentTimeMillis()), jSONObject, interfaceC911610Zim));
                                }
                            }
                            WeakReference<C910450Zgu> weakReference2 = this.L;
                            if (weakReference2 != null && (c910450Zgu = weakReference2.get()) != null && (iAiService = (IAiService) ServiceManager.getService(IAiService.class)) != null) {
                                iAiService.predict(c910450Zgu);
                            }
                        }
                    } else if (value4.LIZLLL() && (c1en1 = this.h) != null) {
                        c1en1.L = false;
                        c1en1.nJ();
                    }
                }
            }
        }
        final C1EN1 c1en13 = this.h;
        Intrinsics.checkNotNull(c1en13);
        c1en13.e.observe(this, new AObjectS184S0100000_49(this, 3));
        final String strRelease = "";
        if (!TextUtils.isEmpty("")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("");
            sb.append('_');
            strRelease = StringBuilderCache.release(sb);
        }
        MutableLiveData<BaseFeedRepository.ApiDataStatus> mutableLiveData = c1en13.y;
        Intrinsics.checkNotNullExpressionValue(mutableLiveData, "refreshApiStatus(...)");
        MutableLiveData<BaseFeedRepository.ApiDataStatus> mutableLiveData2 = c1en13.z;
        Intrinsics.checkNotNullExpressionValue(mutableLiveData2, "loadMoreStatus(...)");
        String strLJIIIZ = this.u.LJIIIZ();
        Intrinsics.checkNotNullExpressionValue(strLJIIIZ, "getReplaceEvent(...)");
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService == null || (liveOntologyRecord = liveService.getLiveOntologyRecord()) == null || (enterFromMerge = liveOntologyRecord.getEnterFromMerge()) == null) {
            enterFromMerge = "drawer_null";
        }
        this.y = new C2284231EMg(this, mutableLiveData, mutableLiveData2, strLJIIIZ, enterFromMerge);
        DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout = this.j;
        if (doubleBallSwipeRefreshLayout != null) {
            doubleBallSwipeRefreshLayout.setOnRefreshListener(new C1EUQ() { // from class: X.1EMt
                @Override // X.C1EUQ
                public final void onRefresh() {
                    LiveDrawerFeedCategoryFragment liveDrawerFeedCategoryFragment = this.LIZ;
                    liveDrawerFeedCategoryFragment.z = true;
                    C2284231EMg c2284231EMg = liveDrawerFeedCategoryFragment.y;
                    if (c2284231EMg != null) {
                        c2284231EMg.LIZJ(1);
                    }
                    C1EN1 c1en14 = c1en13;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strRelease);
                    sb2.append("feed_refresh");
                    c1en14.fl1(StringBuilderCache.release(sb2));
                    if (!NetworkUtils.isNetworkAvailable(this.LIZ.getContext())) {
                        C1478810oTc.LIZ(this.LIZ.getContext(), R.string.__res_0x7f1196ce);
                    }
                }
            });
        }
        return c1en13;
    }

    @Override // X.AbstractC2284191EMc
    public final C2284261EMj wV(C2284261EMj c2284261EMj) {
        c2284261EMj.LJIIIZ = new C0B8Y() { // from class: X.1EN7
            @Override // X.C0B8Y
            public final void LIZIZ(RecyclerView recyclerView) {
                this.LIZ.getClass();
            }

            @Override // X.C0B8Y
            public final void LIZ(ViewPager viewPager, View view) {
                this.LIZ.getClass();
            }
        };
        return c2284261EMj;
    }

    @Override // X.C1EOG
    public final String Bx(boolean z) {
        if (z && this.u.LJIILIIL() != 1) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(T6().LJIIIZ());
            sb.append("-drawer_cover");
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this.u.LJIIIZ());
        sb2.append("-drawer_cover");
        return StringBuilderCache.release(sb2);
    }

    @Override // X.InterfaceC285980B2r
    public final boolean Vb(int i) {
        PlaceHolder placeHolder;
        if (this.u.LJIILIIL() == 1) {
            return true;
        }
        if (this.f6434m.getItemCount() >= i && i >= 0) {
            int i2 = 0;
            while (true) {
                FeedItem item = this.f6434m.getItem(i2);
                if (item != null && (placeHolder = item.placeHolder) != null && placeHolder.type == 1) {
                    return true;
                }
                if (i2 == i) {
                    break;
                }
                i2++;
            }
        }
        return false;
    }

    @Override // X.C1EOG
    public final String kq(String backUrl) {
        PlaceHolder placeHolder;
        String str;
        Intrinsics.checkNotNullParameter(backUrl, "backUrl");
        if (this.u.LJIILIIL() == 1) {
            return backUrl;
        }
        int iLLLLLJLJLL = this.f6434m.LLLLLJLJLL();
        for (int i = 0; i < iLLLLLJLJLL; i++) {
            FeedItem item = this.f6434m.getItem(i);
            if (item != null && item.type == 11 && (placeHolder = item.placeHolder) != null && placeHolder.type == 1) {
                if (this.u.LJIILIIL() == 5) {
                    str = "webcast/appointment/feed/";
                } else {
                    str = "/webcast/feed/";
                }
                UrlBuilder urlBuilder = new UrlBuilder(str);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.u.LJIIIZ());
                sb.append("_drawer_cover");
                urlBuilder.addParam("source_key", StringBuilderCache.release(sb));
                urlBuilder.addParam("need_map", 1);
                urlBuilder.addParam("tab_id", this.u.LJFF());
                String strBuild = urlBuilder.build();
                Intrinsics.checkNotNullExpressionValue(strBuild, "build(...)");
                return strBuild;
            }
        }
        return backUrl;
    }

    @Override // X.AbstractC2284191EMc, androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (!z) {
            LJJLIIIJL();
            return;
        }
        C1EMV c1emv = this.o;
        if (c1emv != null) {
            if (c1emv.e != Long.MAX_VALUE && System.currentTimeMillis() - c1emv.e > LiveFeedSettings.DRAWER_REFRESH_TIME_OUT.getValue().intValue() * 1000) {
                c1emv.d.onNext(RxUtil.LIZLLL);
            }
            c1emv.e = Long.MAX_VALUE;
        }
        C2284231EMg c2284231EMg = this.y;
        if (c2284231EMg != null) {
            c2284231EMg.LJFF = SystemClock.elapsedRealtime();
        }
        this.n.LIZLLL();
    }

    @Override // X.AbstractC2284191EMc, X.C04YA, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        long j;
        String str;
        super.onCreate(bundle);
        ((IHostBusiness) ServiceManager.LJIIJ(IHostBusiness.class)).registerBtmPage(LiveDrawerFeedCategoryFragment.class, "livesdk_drawer_feed_page");
        this.q = C0B34.LIZJ(this.u);
        C1EMU c1emu = this.d;
        c1emu.c = this.u.LJFF();
        C2284471ENe c2284471ENe = (C2284471ENe) ViewModelProviders.of(this, c1emu).get(C2284471ENe.class);
        this.r = c2284471ENe;
        if (c2284471ENe != null) {
            c2284471ENe.Zk1();
        }
        C2284471ENe c2284471ENe2 = this.r;
        if (c2284471ENe2 != null) {
            c2284471ENe2.j = this.q;
            c2284471ENe2.i = true;
            c2284471ENe2.d.Cj0();
        }
        Bundle arguments = getArguments();
        boolean z = false;
        if (arguments != null) {
            this.N = new LinkedHashMap();
            String string = arguments.getString("pull_type");
            if (string == null) {
                string = "";
            }
            Map<String, String> map = this.N;
            if (map != null) {
                if (!TextUtils.isEmpty(string)) {
                    map.put("pull_type", string);
                }
                if (arguments.getBoolean("live_drawer_is_preview", false)) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                map.put("is_preview", str);
                String string2 = arguments.getString("cover_content_category");
                if (string2 != null) {
                    map.put("cover_content_category", string2);
                }
            }
        }
        Bundle arguments2 = getArguments();
        long j2 = -1;
        if (arguments2 != null) {
            j = arguments2.getLong("tag_id");
        } else {
            j = -1;
        }
        this.D = j;
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            j2 = arguments3.getLong("tab_type");
        }
        this.E = j2;
        Bundle arguments4 = getArguments();
        if (arguments4 != null) {
            z = arguments4.getBoolean("is_sub_tag");
        }
        this.G = z;
    }

    @Override // X.AbstractC2284191EMc, X.C04YA, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        C2284001ELj c2284001ELj;
        PublishSubject<Object> publishSubject;
        Disposable disposableSubscribe;
        Intrinsics.checkNotNullParameter(view, "view");
        this.I++;
        super.onViewCreated(view, bundle);
        C1EMU c1emu = this.d;
        c1emu.c = this.u.LJFF();
        this.p = (C302660Bmv) ViewModelProviders.of(this, c1emu).get(C302660Bmv.class);
        Long lValueOf = null;
        if (!this.u.LJIILLIIL() && !this.u.LJIJ()) {
            C1EMU c1emu2 = this.d;
            c1emu2.c = this.u.LJFF();
            C1EMV c1emv = (C1EMV) ViewModelProviders.of(this, c1emu2).get(C1EMV.class);
            this.o = c1emv;
            if (c1emv != null && (publishSubject = c1emv.d) != null && (disposableSubscribe = publishSubject.subscribe(new AConsumerS136S0100000_49(this, 51), new AConsumerS136S0100000_49((Function1) AFLambdaS358S0000000_6.get$arr$(206), 52))) != null) {
                this.f6435t.add(disposableSubscribe);
            }
        }
        this.c.y.observe(this, new AObjectS184S0100000_49(this, 4));
        this.c.g.observe(this, new AObjectS184S0100000_49(this, 5));
        if (this.G && this.F < 1 && Long.valueOf(this.E).equals(Long.valueOf(this.u.LJIILIIL()))) {
            Long lValueOf2 = Long.valueOf(this.D);
            C2284011ELk c2284011ELk = this.w;
            if (c2284011ELk != null && (c2284001ELj = c2284011ELk.b) != null) {
                lValueOf = Long.valueOf(c2284001ELj.LIZLLL);
            }
            if (!lValueOf2.equals(lValueOf)) {
                this.F++;
                refresh();
            }
        }
        DrawerFeedPreviewHelper drawerFeedPreviewHelper = this.n;
        RecyclerView recyclerView = this.e;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "recyclerView");
        drawerFeedPreviewHelper.LIZIZ(recyclerView);
    }

    @Override // X.AbstractC2284191EMc, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewOnCreateView = super.onCreateView(inflater, viewGroup, bundle);
        Intrinsics.checkNotNull(viewOnCreateView);
        this.j = (DoubleBallSwipeRefreshLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewOnCreateView, R.id.zlz);
        this.k = (DouyinLoadingLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewOnCreateView, R.id.loading_view);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewOnCreateView, R.id.login);
        this.s = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, R.id.p1f);
        } else {
            linearLayout = null;
        }
        this.K = linearLayout;
        this.e.addOnScrollListener(new ASListenerS35S0100000_49(this, 5));
        if (this.u.LJIILLIIL() && !((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().isLogin()) {
            InterfaceC2283991ELi interfaceC2283991ELi = this.v;
            if (interfaceC2283991ELi != null) {
                interfaceC2283991ELi.LJJLIIIIJ();
            }
            View view = this.s;
            if (view != null) {
                view.setVisibility(0);
            }
            RecyclerView recyclerView = this.e;
            if (recyclerView != null) {
                recyclerView.setVisibility(8);
            }
            View view2 = this.s;
            if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.gj9)) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new View.OnClickListener() { // from class: com.bytedance.android.livesdk.feed.LiveDrawerFeedCategoryFragment$initView$2
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view3) {
                        ViewEventTracker.onViewClick(view3);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view3);
                        } else {
                            OperateMonitor.onClick(view3, LiveDrawerFeedCategoryFragment$initView$2.class.getName());
                            LIZ(this, view3);
                        }
                    }

                    public static void LIZ(LiveDrawerFeedCategoryFragment$initView$2 liveDrawerFeedCategoryFragment$initView$2, View view3) {
                        String simpleName;
                        liveDrawerFeedCategoryFragment$initView$2.getClass();
                        InterfaceC1485280oe3 interfaceC1485280oe3User = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user();
                        Context context = liveDrawerFeedCategoryFragment$initView$2.a.getContext();
                        MiddlewareLoginParams.Builder builder = MiddlewareLoginParams.builder();
                        builder.setFromType(-1);
                        interfaceC1485280oe3User.login(context, builder.build()).subscribe(liveDrawerFeedCategoryFragment$initView$2.a.f6433O);
                        liveDrawerFeedCategoryFragment$initView$2.a.f6435t.add(((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().currentUserStateChange().LJIILJJIL(new Predicate(AFLambdaS358S0000000_6.get$arr$(205)) { // from class: X.0B6i
                            public final /* synthetic */ Function1 a;

                            {
                                Intrinsics.checkNotNullParameter(function, "function");
                                this.a = function;
                            }

                            @Override // io.reactivex.functions.Predicate
                            public final /* synthetic */ boolean test(Object obj) {
                                return ((Boolean) this.a.invoke(obj)).booleanValue();
                            }
                        }).LJJIJ(new AConsumerS136S0100000_49(liveDrawerFeedCategoryFragment$initView$2.a, 50)));
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(liveDrawerFeedCategoryFragment$initView$2.toString());
                                sb.append(',');
                                if (view3 == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view3.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.li.f.LiveDrawerFeedCategoryFragment$initView$2", "com_bytedance_android_livesdk_feed_LiveDrawerFeedCategoryFragment$initView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
            }
        }
        if (C286110B3e.LIZIZ() && OrientationUtils.LJIIL() && (linearLayout2 = this.K) != null) {
            LayoutParamExtensionsKt.LJIILJJIL(C1621630sBy.LIZJ(20.0f), linearLayout2);
        }
        return viewOnCreateView;
    }
}
