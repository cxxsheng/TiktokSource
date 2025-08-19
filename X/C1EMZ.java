package X;

import Y.ACListenerS41S0100000_3;
import Y.AConsumerS136S0100000_49;
import Y.AConsumerS187S0000000_30;
import Y.AConsumerS194S0000000_43;
import Y.AConsumerS196S0000000_49;
import Y.AObjectS336S0100000_49;
import Y.AObserverS239S0100000_6;
import Y.AObserverS275S0100000_49;
import Y.ASListenerS5S0110000_49;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.core.performance.TimeCostUtil;
import com.bytedance.android.live.core.setting.CoreSettingKeys;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.viewholder.MemorySafeGridLayoutManager;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.chatroom.ui.pullrefresh.DoubleBallSwipeRefreshLayout;
import com.bytedance.android.livesdk.feed.BannerSwipeRefreshLayout;
import com.bytedance.android.livesdk.feed.IFeedActionCallback;
import com.bytedance.android.livesdk.feed.IFeedRepository;
import com.bytedance.android.livesdk.feed.api.RecycleFeedApi;
import com.bytedance.android.livesdk.feed.feed.FeedDataKey;
import com.bytedance.android.livesdk.feed.repository.BaseFeedRepository;
import com.bytedance.android.livesdk.feed.widget.LiveFeedFloatTabView;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: X.1EMZ, reason: invalid class name */
/* loaded from: classes46.dex */
public class C1EMZ extends C1EM5 implements C0BEM, C1EOG, C0BEW {

    /* renamed from: X, reason: collision with root package name */
    public static final List<String> f4787X = Arrays.asList("homepage_follow", "homepage_follow_ecom", "homepage_ecom_follow");
    public InterfaceC1046903wO A;
    public ImageView B;
    public C0BHZ C;
    public final InterfaceC2284511ENi D;
    public GridLayoutManager E;
    public DoubleBallSwipeRefreshLayout F;
    public boolean G;
    public InterfaceC2283991ELi H;
    public Integer I;

    /* renamed from: J, reason: collision with root package name */
    public long f4788J;
    public long K;
    public boolean L;
    public C2284231EMg M;
    public final ASListenerS5S0110000_49 N;

    /* renamed from: O, reason: collision with root package name */
    public final Map<Long, FeedDataKey> f4789O;
    public final Set<Long> P;
    public C2284471ENe Q;
    public String R;
    public String S;
    public boolean T;
    public C2284211EMe U;
    public C1EOQ V;
    public boolean W;
    public TextView y;
    public LiveFeedFloatTabView z;

    @Override // X.C1EM5
    public final boolean NV() {
        return false;
    }

    @Override // X.C0BEM
    public final Map<String, String> OM() {
        return null;
    }

    @Override // X.AbstractC2284181EMb
    public final int getLayoutRes() {
        return R.layout.__res_0x7f0d3b71;
    }

    @Override // X.C1EM5, X.AbstractC2284181EMb, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/livesdk/feed/drawerfeed/VSDrawerFeedLiveFragment";
    }

    @Override // X.C1EM5, X.AbstractC2284181EMb, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "VSDrawerFeedLiveFragment";
    }

    @Override // X.C04YA, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.a202";
    }

    @Override // X.C1EOG
    public final boolean ki() {
        return false;
    }

    @Override // X.C1EOG
    public final String kq(String str) {
        return str;
    }

    @Override // X.C1EOG
    public final long os() {
        return -1L;
    }

    @Override // X.C1EOG
    public final Integer uT() {
        return null;
    }

    @Override // X.C0BEM
    public final C2284211EMe a7() {
        return this.U;
    }

    @Override // X.AbstractC2284181EMb
    public final C1ENQ xV() {
        return this.C;
    }

    @Override // X.C1EM5
    public final boolean MV() {
        return super.MV();
    }

    @Override // X.AbstractC2284181EMb
    public final int BV() {
        if (OF()) {
            return 2;
        }
        return 1;
    }

    @Override // X.C1EM5
    public final long HV() {
        C2284211EMe c2284211EMe = this.U;
        if (c2284211EMe != null) {
            return c2284211EMe.LJFF();
        }
        return 1L;
    }

    @Override // X.C1EM5
    public final void IV() {
        super.IV();
        this.f4788J = SystemClock.elapsedRealtime();
    }

    @Override // X.AbstractC2284181EMb, X.InterfaceC2284561ENn
    public final String k2() {
        if (!StringUtils.isEmpty(this.R)) {
            return this.R;
        }
        return "";
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.e.removeOnScrollListener(this.N);
    }

    @Override // X.C1EM5, X.AbstractC2284181EMb, X.C04YA, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        UIUtils.setViewVisibility(this.r, 8);
    }

    @Override // X.AbstractC2284181EMb, X.InterfaceC2284561ENn
    public final String un() {
        if (!StringUtils.isEmpty(this.S)) {
            return this.S;
        }
        return "";
    }

    @Override // X.C0BEM
    public final boolean OF() {
        C2284211EMe c2284211EMe = this.U;
        if (c2284211EMe == null || c2284211EMe.LJIIL() == 2 || this.U.LJIIL() == 3) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC2284181EMb
    public final RecyclerView.LayoutManager getLayoutManager() {
        MemorySafeGridLayoutManager memorySafeGridLayoutManager = new MemorySafeGridLayoutManager(getContext());
        memorySafeGridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: X.1EMF
            @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
            public final int getSpanSize(int i) {
                if (getItemViewType(i) == R.layout.__res_0x7f0d3b5f) {
                    return 1;
                }
                return 2;
            }
        });
        return memorySafeGridLayoutManager;
    }

    @Override // X.AbstractC2284181EMb, X.C04YA, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        if (this.f4788J > 0) {
            this.K += SystemClock.elapsedRealtime() - this.f4788J;
            this.f4788J = 0L;
        }
    }

    public C1EMZ() {
        C773800UGx.LIZ.getClass();
        this.D = C773800UGx.LIZ();
        this.I = null;
        this.f4788J = 0L;
        this.K = 0L;
        this.L = false;
        this.N = new ASListenerS5S0110000_49(this, 1);
        this.f4789O = new HashMap();
        this.P = new HashSet();
        this.R = "";
        this.S = "";
        this.T = true;
        this.U = null;
        this.W = false;
    }

    @Override // X.C1EM5, X.AbstractC2284181EMb, X.InterfaceC2284561ENn
    public final int Hr() {
        int iLIZIZ;
        C939360aRX value = CoreSettingKeys.LIVE_FEED_PRELOAD.getValue();
        if (value != null) {
            if (OF()) {
                iLIZIZ = value.LIZJ();
            } else {
                iLIZIZ = value.LIZIZ();
            }
            if (iLIZIZ > 1) {
                return iLIZIZ;
            }
        }
        return super.Hr();
    }

    @Override // X.C1EM5
    public final void LJJLIIIJL() {
        C2284241EMh c2284241EMh;
        super.LJJLIIIJL();
        GridLayoutManager gridLayoutManager = this.E;
        if (gridLayoutManager != null && (c2284241EMh = this.k) != null) {
            c2284241EMh.Q = gridLayoutManager.findFirstCompletelyVisibleItemPosition();
            View viewFindViewByPosition = this.E.findViewByPosition(this.k.Q);
            if (viewFindViewByPosition != null) {
                this.k.R = viewFindViewByPosition.getTop();
            }
        }
        if (this.f4788J > 0) {
            this.K += SystemClock.elapsedRealtime() - this.f4788J;
            this.f4788J = 0L;
        }
    }

    @Override // X.AbstractC2284181EMb, X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        StringBuilder sb = new StringBuilder();
        InterfaceC2284461ENd<T> interfaceC2284461ENd = this.c.k;
        int size = interfaceC2284461ENd.size();
        for (int i = 0; i < size; i++) {
            if (interfaceC2284461ENd.get(i) != null && ((FeedItem) interfaceC2284461ENd.get(i)).episode != null) {
                long idExt = ((FeedItem) interfaceC2284461ENd.get(i)).episode.getIdExt();
                if (!((HashSet) this.P).contains(Long.valueOf(idExt))) {
                    if (i != size - 1) {
                        sb.append(String.valueOf(idExt));
                        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    } else {
                        sb.append(String.valueOf(idExt));
                    }
                }
            }
        }
        if (!TextUtils.isEmpty(sb.toString())) {
            Observable<C1430760nE7<Object, Extra>> observableRecycleVSDrawerFeed = ((RecycleFeedApi) LiveClient.get().getService(RecycleFeedApi.class)).recycleVSDrawerFeed(sb.toString());
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            ((InterfaceC918970Zue) observableRecycleVSDrawerFeed.compose(new C945080aal()).as(C1634230sWI.LIZLLL(this))).LIZJ(new AConsumerS194S0000000_43(0), new AConsumerS187S0000000_30(0));
        }
        Iterator it = ((HashMap) this.f4789O).values().iterator();
        while (it.hasNext()) {
            it.next();
        }
        HashMap map = new HashMap();
        map.put("action_type", "click");
        if (this.f4788J > 0) {
            this.K += SystemClock.elapsedRealtime() - this.f4788J;
        }
        map.put("duration", String.valueOf(this.K));
        map.put("drawer_page", "homepage_hot");
        this.H.getDataCenter();
        C18490075x.LIZ(null).LIZLLL("vs_format_drawer_page_duration", map, new Object[0]);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0035  */
    @Override // X.AbstractC2284181EMb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1EMU uV() {
        /*
            r11 = this;
            X.1EMe r0 = r11.U
            if (r0 == 0) goto L35
            java.lang.String r0 = r0.LJ()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L35
            X.1EMe r0 = r11.U
            java.lang.String r3 = r0.LJ()
            X.1EMe r0 = r11.U
            java.lang.String r2 = r0.LJIILJJIL()
            X.1EMe r0 = r11.U
            long r0 = r0.LJFF()
            com.bytedance.android.livesdk.feed.feed.FeedDataKey r1 = com.bytedance.android.livesdk.feed.feed.FeedDataKey.LIZ(r0, r3, r2)
            X.0UGx r0 = X.C773800UGx.LIZ
            r0.getClass()
            X.1ENi r0 = X.C773800UGx.LIZ()
            X.1ENj r3 = r0.LJFF(r1)
            com.bytedance.android.livesdk.feed.IFeedRepository r3 = (com.bytedance.android.livesdk.feed.IFeedRepository) r3
            if (r3 != 0) goto L7d
        L35:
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
            Y.AFunctionS243S0000000_49 r2 = new Y.AFunctionS243S0000000_49
            r0 = 0
            r2.<init>(r0)
            X.0BI9 r1 = new X.0BI9
            r1.<init>()
            X.1ENG r0 = new X.1ENG
            r0.<init>()
            r7.<init>(r2, r1, r0)
            X.0saM r8 = new X.0saM
            r8.<init>()
            X.1ENq r9 = X.C773800UGx.LIZIZ()
            X.1END r10 = new X.1END
            boolean r0 = X.C289490BGe.LIZLLL
            X.1EOn r0 = X.C0B4J.LIZIZ()
            r10.<init>(r0)
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
        L7d:
            boolean r0 = r3 instanceof X.C1EOA
            if (r0 == 0) goto L86
            r0 = r3
            X.1EOA r0 = (X.C1EOA) r0
            r0.v = r11
        L86:
            X.1EMU r2 = new X.1EMU
            boolean r0 = X.C289490BGe.LIZLLL
            X.1EOn r4 = X.C0B4J.LIZIZ()
            android.content.Context r0 = com.bytedance.android.livesdk.feed.context.LiveFeedContext.appContext()
            android.content.Context r5 = r0.getApplicationContext()
            X.1ENB r6 = new X.1ENB
            r6.<init>()
            X.1EN3 r7 = new X.1EN3
            r7.<init>()
            r2.<init>(r3, r4, r5, r6, r7)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1EMZ.uV():X.1EMU");
    }

    @Override // X.C1EM5, X.AbstractC2284181EMb
    public final C1EN1 vV() {
        String enterFromMerge;
        String str;
        String reqFrom;
        FragmentActivity activity = getActivity();
        C1EMU c1emu = this.d;
        c1emu.c = HV();
        c1emu.d = this;
        C2284241EMh c2284241EMh = (C2284241EMh) ViewModelProviders.of(activity, c1emu).get(C2284241EMh.class);
        this.k = c2284241EMh;
        String strCl1 = c2284241EMh.cl1();
        this.k.jl1(this.R);
        if (!TextUtils.equals(strCl1, this.k.cl1())) {
            C2284241EMh c2284241EMh2 = this.k;
            c2284241EMh2.L = false;
            c2284241EMh2.R = 0;
            c2284241EMh2.Q = 0;
            c2284241EMh2.nJ();
        }
        this.k.e.observe(this, new AObserverS275S0100000_49(this, 6));
        if (TTLiveService.getLiveService() != null) {
            enterFromMerge = TTLiveService.getLiveService().getLiveOntologyRecord().getEnterFromMerge();
        } else {
            enterFromMerge = "drawer_null";
        }
        if (f4787X.contains(enterFromMerge)) {
            str = "drawer_follow";
        } else {
            str = "drawer_hot";
        }
        C2284241EMh c2284241EMh3 = this.k;
        MutableLiveData<BaseFeedRepository.ApiDataStatus> mutableLiveData = c2284241EMh3.y;
        MutableLiveData<BaseFeedRepository.ApiDataStatus> mutableLiveData2 = c2284241EMh3.z;
        final String strRelease = "";
        if (enterFromMerge == null) {
            enterFromMerge = "";
        }
        this.M = new C2284231EMg(this, mutableLiveData, mutableLiveData2, str, enterFromMerge);
        if (TTLiveService.getLiveService() == null) {
            reqFrom = "";
        } else {
            reqFrom = TTLiveService.getLiveService().getLiveOntologyRecord().getReqFrom();
        }
        if (!TextUtils.isEmpty(reqFrom)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(reqFrom);
            sb.append("_");
            strRelease = StringBuilderCache.release(sb);
        }
        BannerSwipeRefreshLayout bannerSwipeRefreshLayout = this.j;
        if (bannerSwipeRefreshLayout != null) {
            bannerSwipeRefreshLayout.setOnRefreshListener(new InterfaceC283240Awh() { // from class: X.1EMr
                @Override // X.InterfaceC283240Awh
                public final void onRefresh() {
                    C1EMZ c1emz = this.LIZ;
                    String str2 = strRelease;
                    C2284241EMh c2284241EMh4 = c1emz.k;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(str2);
                    sb2.append("feed_refresh");
                    c2284241EMh4.fl1(StringBuilderCache.release(sb2));
                    C2284231EMg c2284231EMg = c1emz.M;
                    if (c2284231EMg != null) {
                        c2284231EMg.LIZJ(1);
                    }
                    if (!NetworkUtils.isNetworkAvailable(c1emz.getContext())) {
                        C1478810oTc.LIZ(c1emz.getContext(), R.string.__res_0x7f1196ce);
                    }
                }
            });
        }
        DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout = this.F;
        if (doubleBallSwipeRefreshLayout != null) {
            doubleBallSwipeRefreshLayout.setOnRefreshListener(new C1EUQ() { // from class: X.1EMo
                @Override // X.C1EUQ
                public final void onRefresh() {
                    C1EMZ c1emz = this.LIZ;
                    String str2 = strRelease;
                    c1emz.G = true;
                    C2284241EMh c2284241EMh4 = c1emz.k;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(str2);
                    sb2.append("feed_refresh");
                    c2284241EMh4.fl1(StringBuilderCache.release(sb2));
                    C2284231EMg c2284231EMg = c1emz.M;
                    if (c2284231EMg != null) {
                        c2284231EMg.LIZJ(1);
                    }
                    if (!NetworkUtils.isNetworkAvailable(c1emz.getContext())) {
                        C1478810oTc.LIZ(c1emz.getContext(), R.string.__res_0x7f1196ce);
                    }
                }
            });
        }
        return this.k;
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        C286150B3i.F = -1;
        C286160B3j.F = -1;
        notifyDataSetChanged();
    }

    @Override // X.C1EM5, X.AbstractC2284181EMb, androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        C1EOQ c1eoq = this.V;
        if (c1eoq != null) {
            c1eoq.LIZJ(z);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        if (TTLiveService.getLiveService() != null) {
            C1EOQ c1eoq = new C1EOQ(new C1EOW() { // from class: X.1EMm
                @Override // X.C1EOW
                public final FragmentActivity activity() {
                    return this.LIZ.getActivity();
                }

                @Override // X.C1EOW
                public final C1ENQ adapter() {
                    return this.LIZ.C;
                }

                @Override // X.C1EOW
                public final Lifecycle lifecycle() {
                    return this.LIZ.getLifecycle();
                }

                @Override // X.C1EOW
                public final InterfaceC1046903wO ne() {
                    return this.LIZ.A;
                }

                @Override // X.C1EOW
                public final BannerSwipeRefreshLayout oe() {
                    return this.LIZ.j;
                }

                @Override // X.C1EOW
                public final RecyclerView pe() {
                    return this.LIZ.e;
                }

                @Override // X.C1EOW
                public final View qe() {
                    this.LIZ.getClass();
                    return null;
                }

                @Override // X.C1EOW
                public final String me() {
                    C2284211EMe c2284211EMe = this.LIZ.U;
                    if (c2284211EMe != null) {
                        return c2284211EMe.LJ();
                    }
                    return "";
                }
            }, this);
            this.V = c1eoq;
            c1eoq.LJII(OF());
            this.V.LIZJ(getUserVisibleHint());
        }
    }

    @Override // X.C1EM5, X.AbstractC2284181EMb
    public final C2284261EMj wV(C2284261EMj c2284261EMj) {
        C2284261EMj c2284261EMj2 = new C2284261EMj();
        c2284261EMj2.LJI = getActivity();
        c2284261EMj2.LIZJ = this.c;
        c2284261EMj2.LIZIZ = this.e;
        c2284261EMj2.LJIIIIZZ = new C1ENZ() { // from class: X.1EN5
            @Override // X.C1ENZ
            public final void LIZ(FeedItem feedItem) {
                this.LIZ.CV();
            }
        };
        c2284261EMj2.LIZ = this.C;
        c2284261EMj2.LIZLLL = getLayoutManager();
        c2284261EMj2.LJFF = zV();
        c2284261EMj2.LJII = false;
        c2284261EMj2.LJ = BV();
        c2284261EMj2.LJIIIZ = new C0B8Y() { // from class: X.1EM8
            @Override // X.C0B8Y
            public final void LIZIZ(RecyclerView recyclerView) {
                BannerSwipeRefreshLayout bannerSwipeRefreshLayout = this.LIZ.j;
                if (bannerSwipeRefreshLayout != null) {
                    bannerSwipeRefreshLayout.G = recyclerView;
                }
            }

            @Override // X.C0B8Y
            public final void LIZ(ViewPager viewPager, View view) {
                BannerSwipeRefreshLayout bannerSwipeRefreshLayout = this.LIZ.j;
                if (bannerSwipeRefreshLayout != null) {
                    bannerSwipeRefreshLayout.E = viewPager;
                    bannerSwipeRefreshLayout.F = view;
                }
            }
        };
        return c2284261EMj2;
    }

    @Override // X.C1EOG
    public final String Bx(boolean z) {
        String enterFromMerge;
        String str;
        StringBuilder sb = StringBuilderCache.get();
        if (TTLiveService.getLiveService() != null) {
            enterFromMerge = TTLiveService.getLiveService().getLiveOntologyRecord().getEnterFromMerge();
        } else {
            enterFromMerge = "drawer_null";
        }
        if (TTLiveService.getLiveService() != null) {
            TTLiveService.getLiveService().getLiveOntologyRecord().getEnterMethod();
        }
        if (C0B3A.LIZ(enterFromMerge)) {
            str = "drawer_city";
        } else if (C0B3A.LIZIZ(enterFromMerge)) {
            str = "drawer_follow";
        } else {
            str = "drawer_hot";
        }
        sb.append(str);
        sb.append("-drawer_cover");
        return StringBuilderCache.release(sb);
    }

    @Override // X.C1EM5
    public final void initView(View view) {
        super.initView(view);
        this.F = (DoubleBallSwipeRefreshLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zlz);
        HashMap map = new HashMap();
        map.put("drawer_page", "homepage_hot");
        map.put("action_type", "show");
        this.H.getDataCenter();
        C18490075x.LIZ(null).LIZLLL("vs_drawer_history_page_icon", map, new Object[0]);
        this.z = (LiveFeedFloatTabView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.i_3_res_0x7f0a3fa7);
        this.A = (InterfaceC1046903wO) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fdu);
        this.B = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._48v_res_0x7f0aca2a);
        this.y = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._48t_res_0x7f0aca28);
        AwemePaasTargetUtilsKt.call(new AObjectS336S0100000_49(this, 0));
        RecyclerView recyclerView = this.e;
        if (recyclerView != null) {
            recyclerView.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161616"));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.y, new ACListenerS41S0100000_3(this, 180));
    }

    @Override // X.C1EM5, X.AbstractC2284181EMb, X.C04YA, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        String strLJIIIZ;
        TimeCostUtil.Tag tag = TimeCostUtil.Tag.LiveFeedInit;
        C1132004Od c1132004Od = C1132004Od.LIZ;
        tag.name();
        getContext();
        c1132004Od.getClass();
        getLifecycle();
        getContext();
        getLifecycle();
        if (TTLiveService.getLiveService() != null) {
            strLJIIIZ = TTLiveService.getLiveService().getLiveOntologyRecord().LJIIIZ();
        } else {
            strLJIIIZ = null;
        }
        if (!TextUtils.isEmpty(strLJIIIZ)) {
            this.R = strLJIIIZ;
        } else {
            boolean z = C289490BGe.LIZLLL;
            List<C2284211EMe> listLIZJ = C0B4J.LIZ().LIZJ();
            if (listLIZJ != null && listLIZJ.size() > 0) {
                C2284211EMe c2284211EMe = listLIZJ.get(0);
                this.U = c2284211EMe;
                this.R = c2284211EMe.LJIILJJIL();
            }
        }
        super.onCreate(bundle);
        PluginProperty<Boolean> pluginProperty = LivePluginProperties.VS_ENABLE_SHOW_DRAWER_GUIDE;
        if (pluginProperty.LIZ().booleanValue()) {
            C289910BHu.LJ(pluginProperty, Boolean.FALSE);
        }
        C1EMU c1emu = this.d;
        c1emu.c = HV();
        C2284471ENe c2284471ENe = (C2284471ENe) ViewModelProviders.of(this, c1emu).get(C2284471ENe.class);
        this.Q = c2284471ENe;
        c2284471ENe.Zk1();
        C2284471ENe c2284471ENe2 = this.Q;
        c2284471ENe2.j = this.R;
        c2284471ENe2.i = true;
        c2284471ENe2.d.Cj0();
        this.C = new C288960BEd(this, this, "vs_drawer", new IFeedActionCallback() { // from class: X.1EMd
            @Override // com.bytedance.android.livesdk.feed.IFeedActionCallback
            public final void eo(IFeedActionCallback.FeedAction feedAction, Object obj) {
                C1EMZ c1emz = this.a;
                c1emz.getClass();
                if (feedAction != null && feedAction == IFeedActionCallback.FeedAction.TAB_CLICK && (obj instanceof C2284211EMe)) {
                    C2284211EMe c2284211EMe2 = (C2284211EMe) obj;
                    c1emz.U = c2284211EMe2;
                    c1emz.R = c2284211EMe2.LJIILJJIL();
                    c1emz.S = c2284211EMe2.LJ();
                    C2284241EMh c2284241EMh = (C2284241EMh) c1emz.f.LIZJ;
                    if (!((HashMap) c1emz.f4789O).containsKey(Long.valueOf(c2284211EMe2.LJFF()))) {
                        if (((HashMap) c1emz.f4789O).isEmpty()) {
                            ((HashMap) c1emz.f4789O).put(Long.valueOf(c1emz.HV()), c2284241EMh.bl1());
                        }
                        FeedDataKey feedDataKeyLIZ = FeedDataKey.LIZ(c1emz.HV(), c2284211EMe2.LJ(), c2284211EMe2.LJIILJJIL());
                        ((HashMap) c1emz.f4789O).put(Long.valueOf(c2284211EMe2.LJFF()), feedDataKeyLIZ);
                    }
                    InterfaceC2284521ENj interfaceC2284521ENjLJFF = c1emz.D.LJFF(c2284241EMh.bl1());
                    c2284241EMh.L = false;
                    c2284241EMh.G = (FeedDataKey) ((HashMap) c1emz.f4789O).get(Long.valueOf(c2284211EMe2.LJFF()));
                    c1emz.D.LJII((FeedDataKey) ((HashMap) c1emz.f4789O).get(Long.valueOf(c2284211EMe2.LJFF())), interfaceC2284521ENjLJFF);
                    c2284241EMh.hl1(c2284211EMe2.LJIILJJIL(), c2284211EMe2.LJ());
                    c2284241EMh.jl1(c1emz.R);
                    c2284241EMh.start();
                    InterfaceC2284461ENd<T> interfaceC2284461ENd = c2284241EMh.k;
                    if (interfaceC2284461ENd != 0) {
                        interfaceC2284461ENd.update();
                    }
                    c1emz.register(((IFeedRepository) c1emz.D.LJFF(c2284241EMh.bl1())).xc0().observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS136S0100000_49(c1emz, 65), new AConsumerS196S0000000_49(0)));
                    C1EOQ c1eoq = c1emz.V;
                    if (c1eoq != null) {
                        c1eoq.LJII(c1emz.OF());
                    }
                }
            }
        }, this, this.H, null).LIZ(null);
        if (getUserVisibleHint()) {
            HashMap map = new HashMap();
            map.put("page_name", C1EMZ.class.getName());
            C288240BBj.LJIIZILJ().LIZIZ("ttlive_page", map);
        }
        ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(C1EMA.class).compose(RxUtil.LIZJ(this)).as(C1634230sWI.LIZLLL(this))).LIZ(new AConsumerS136S0100000_49(this, 57));
        ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(C286220B3p.class).compose(RxUtil.LIZJ(this)).as(C1634230sWI.LIZLLL(this))).LIZ(new AConsumerS136S0100000_49(this, 59));
        HashMap map2 = new HashMap();
        map2.put("action_type", "pull");
        map2.put("drawer_page", "homepage_hot");
        this.H.getDataCenter();
        C18490075x.LIZ(null).LIZLLL("vs_format_drawer_page_enter", map2, new Object[0]);
    }

    @Override // X.C1EM5, X.AbstractC2284181EMb, X.C04YA, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        String strAl1;
        super.onViewCreated(view, bundle);
        this.f.LIZJ.f4797t.observe(this, new AObserverS239S0100000_6(this, 8));
        this.E = (GridLayoutManager) this.e.getLayoutManager();
        C2284471ENe c2284471ENe = this.Q;
        if (c2284471ENe != null) {
            c2284471ENe.f.observe(this, new AObserverS275S0100000_49(this, 2));
        }
        String string = getString(R.string.__res_0x7f1196c8);
        C2284731EOe c2284731EOe = this.o;
        if (c2284731EOe != null && (strAl1 = c2284731EOe.al1()) != null) {
            string = strAl1;
        }
        if (getActivity() != null && (getActivity() instanceof C1ENK)) {
            ((C1ENK) getActivity()).y(string);
        }
        this.c.y.observe(this, new AObserverS275S0100000_49(this, 3));
    }
}
