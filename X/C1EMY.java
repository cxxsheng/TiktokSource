package X;

import Y.AConsumerS136S0100000_49;
import Y.AConsumerS196S0000000_49;
import Y.AObjectS526S0100000_49;
import Y.AObserverS239S0100000_6;
import Y.AObserverS275S0100000_49;
import Y.ASListenerS5S0110000_49;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.core.performance.TimeCostUtil;
import com.bytedance.android.live.core.setting.CoreSettingKeys;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.viewholder.MemorySafeGridLayoutManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.ui.DouyinLoadingLayout;
import com.bytedance.android.livesdk.chatroom.ui.pullrefresh.DoubleBallSwipeRefreshLayout;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.feed.BannerSwipeRefreshLayout;
import com.bytedance.android.livesdk.feed.IFeedActionCallback;
import com.bytedance.android.livesdk.feed.IFeedRepository;
import com.bytedance.android.livesdk.feed.drawerfeed.autoplay.DrawerFeedPreviewHelper;
import com.bytedance.android.livesdk.feed.feed.FeedDataKey;
import com.bytedance.android.livesdk.feed.widget.LiveFeedFloatTabView;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSConfigDrawer;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EMY, reason: invalid class name */
/* loaded from: classes46.dex */
public class C1EMY extends C1EM5 implements C0BEM, C1EOG {

    /* renamed from: X, reason: collision with root package name */
    public static final List<String> f4784X = Arrays.asList("homepage_follow", "homepage_follow_ecom", "homepage_ecom_follow");
    public InterfaceC1046903wO A;
    public C0BHZ B;
    public final InterfaceC2284511ENi C;
    public Map<String, String> D;
    public RecyclerView.LayoutManager E;
    public DrawerFeedPreviewHelper F;
    public InterfaceC2283991ELi G;
    public Integer H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public C2284231EMg f4785J;
    public final ASListenerS5S0110000_49 K;
    public final Map<Long, FeedDataKey> L;
    public C2284471ENe M;
    public String N;

    /* renamed from: O, reason: collision with root package name */
    public String f4786O;
    public boolean P;
    public C2284211EMe Q;
    public C1EOQ R;
    public boolean S;
    public DoubleBallSwipeRefreshLayout T;
    public DouyinLoadingLayout U;
    public boolean V;
    public boolean W;
    public View y;
    public LiveFeedFloatTabView z;

    @Override // X.AbstractC2284181EMb
    public final int getLayoutRes() {
        return R.layout.__res_0x7f0d3b51;
    }

    @Override // X.C1EM5, X.AbstractC2284181EMb, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/livesdk/feed/drawerfeed/DrawerFeedLiveFragment";
    }

    @Override // X.C1EM5, X.AbstractC2284181EMb, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "DrawerFeedLiveFragment";
    }

    @Override // X.C04YA, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.a202";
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
    public final Map<String, String> OM() {
        return this.D;
    }

    @Override // X.C0BEM
    public final C2284211EMe a7() {
        return this.Q;
    }

    @Override // X.AbstractC2284181EMb
    public final C1ENQ xV() {
        return this.B;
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
        C2284211EMe c2284211EMe = this.Q;
        if (c2284211EMe != null) {
            return c2284211EMe.LJFF();
        }
        return 1L;
    }

    @Override // X.C1EM5
    public final void IV() {
        super.IV();
        DrawerFeedPreviewHelper drawerFeedPreviewHelper = this.F;
        if (drawerFeedPreviewHelper != null) {
            drawerFeedPreviewHelper.LIZLLL();
        }
    }

    public final void RV() {
        C2284241EMh c2284241EMh = this.k;
        if (c2284241EMh != null) {
            c2284241EMh.L = false;
            c2284241EMh.R = 0;
            c2284241EMh.Q = 0;
            c2284241EMh.nJ();
        }
    }

    @Override // X.AbstractC2284181EMb, X.InterfaceC2284561ENn
    public final String k2() {
        if (!StringUtils.isEmpty(this.N)) {
            return this.N;
        }
        return "";
    }

    @Override // X.C1EM5, X.AbstractC2284181EMb, X.C04YA, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        UIUtils.setViewVisibility(this.r, 8);
    }

    @Override // X.AbstractC2284181EMb, X.InterfaceC2284561ENn
    public final String un() {
        if (!StringUtils.isEmpty(this.f4786O)) {
            return this.f4786O;
        }
        return "";
    }

    public static boolean OV() {
        if (RoomContext.vo1() != null && RoomContext.vo1().LLFZ() && RoomContext.vo1().Tn1()) {
            return true;
        }
        return false;
    }

    @Override // X.C1EM5
    public final boolean MV() {
        if (super.MV() && (!Intrinsics.areEqual(new SSettingKey<Boolean>() { // from class: X.0Opv
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue(), Boolean.TRUE))) {
            return true;
        }
        return false;
    }

    @Override // X.C0BEM
    public final boolean OF() {
        C2284211EMe c2284211EMe = this.Q;
        if (c2284211EMe == null || c2284211EMe.LJIIL() == 2 || this.Q.LJIIL() == 3) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC2284181EMb
    public final RecyclerView.LayoutManager getLayoutManager() {
        MemorySafeGridLayoutManager memorySafeGridLayoutManager = new MemorySafeGridLayoutManager(getContext());
        memorySafeGridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: X.1EME
            @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
            public final int getSpanSize(int i) {
                int itemViewType = getItemViewType(i);
                this.LIZ.getClass();
                RoomContext roomContextVo1 = RoomContext.vo1();
                if (itemViewType == R.layout.__res_0x7f0d3b5e || itemViewType == R.layout.__res_0x7f0d3b5a || (roomContextVo1 != null && roomContextVo1.Tn1() && itemViewType == R.layout.__res_0x7f0d3b5d)) {
                    return 1;
                }
                return 2;
            }
        });
        return memorySafeGridLayoutManager;
    }

    @Override // X.C1EOG
    public final boolean ki() {
        RoomContext roomContextVo1 = RoomContext.vo1();
        if (roomContextVo1 != null && roomContextVo1.LLFZ() && roomContextVo1.Tn1()) {
            return false;
        }
        return true;
    }

    public C1EMY() {
        C773800UGx.LIZ.getClass();
        this.C = C773800UGx.LIZ();
        this.H = null;
        this.I = false;
        this.K = new ASListenerS5S0110000_49(this, 2);
        this.L = new HashMap();
        this.N = "";
        this.f4786O = "";
        this.P = true;
        this.Q = null;
        this.S = false;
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
        super.LJJLIIIJL();
        RecyclerView.LayoutManager layoutManager = this.E;
        if (layoutManager != null && this.k != null) {
            int iLIZ = C2284061ELp.LIZ(layoutManager);
            this.k.Q = iLIZ;
            View viewFindViewByPosition = this.E.findViewByPosition(iLIZ);
            if (viewFindViewByPosition != null) {
                this.k.R = viewFindViewByPosition.getTop();
            }
        }
        DrawerFeedPreviewHelper drawerFeedPreviewHelper = this.F;
        if (drawerFeedPreviewHelper != null) {
            drawerFeedPreviewHelper.LIZJ();
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        C1ENR c1enr;
        super.onDestroyView();
        this.e.removeOnScrollListener(this.K);
        this.e.setAdapter(null);
        if (C1408530meG.LIZ.getValue().booleanValue() && (c1enr = this.f) != null) {
            c1enr.LIZ();
        }
    }

    @Override // X.C1EM5, X.AbstractC2284181EMb
    public final RecyclerView.ItemDecoration zV() {
        RoomContext roomContextVo1 = RoomContext.vo1();
        if (roomContextVo1 != null && roomContextVo1.LLFZ() && roomContextVo1.Tn1()) {
            return new C1472090oIm(1, (int) UIUtils.dip2Px(getContext(), 24.0f), false);
        }
        return super.zV();
    }

    public static String getEnterFromMerge() {
        String enterFromMerge;
        if (TTLiveService.getLiveService() != null) {
            enterFromMerge = TTLiveService.getLiveService().getLiveOntologyRecord().getEnterFromMerge();
        } else {
            enterFromMerge = "drawer_null";
        }
        if (TTLiveService.getLiveService() != null) {
            TTLiveService.getLiveService().getLiveOntologyRecord().getEnterMethod();
        }
        RoomContext roomContextVo1 = RoomContext.vo1();
        if (roomContextVo1 != null && roomContextVo1.Tn1() && roomContextVo1.LLFZ()) {
            return "drawer_sjb";
        }
        if (C0B3A.LIZ(enterFromMerge)) {
            return "drawer_city";
        }
        if (C0B3A.LIZIZ(enterFromMerge)) {
            return "drawer_follow";
        }
        return "drawer_hot";
    }

    @Override // X.AbstractC2284181EMb, X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        Iterator it = ((HashMap) this.L).values().iterator();
        while (it.hasNext()) {
            it.next();
        }
        DrawerFeedPreviewHelper drawerFeedPreviewHelper = this.F;
        if (drawerFeedPreviewHelper != null) {
            drawerFeedPreviewHelper.LIZJ();
            Disposable disposable = drawerFeedPreviewHelper.LIZJ;
            if (disposable != null) {
                disposable.dispose();
            }
            QmiHandler.removeCallbacks2(GlobalHandler.LIZIZ(), drawerFeedPreviewHelper.LJ);
        }
        if (this.W) {
            RV();
        }
        C2284241EMh c2284241EMh = this.k;
        if (c2284241EMh != null && !c2284241EMh.L) {
            c2284241EMh.j.postValue(null);
        }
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
            X.1EMe r0 = r11.Q
            if (r0 == 0) goto L35
            java.lang.String r0 = r0.LJ()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L35
            X.1EMe r0 = r11.Q
            java.lang.String r3 = r0.LJ()
            X.1EMe r0 = r11.Q
            java.lang.String r2 = r0.LJIILJJIL()
            X.1EMe r0 = r11.Q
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
            r0 = 1
            r2.<init>(r0)
            X.0BI9 r1 = new X.0BI9
            r1.<init>()
            X.1ENH r0 = new X.1ENH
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
            X.1ENC r6 = new X.1ENC
            r6.<init>()
            X.1EN3 r7 = new X.1EN3
            r7.<init>()
            r2.<init>(r3, r4, r5, r6, r7)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1EMY.uV():X.1EMU");
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x01ba  */
    @Override // X.C1EM5, X.AbstractC2284181EMb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1EN1 vV() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 558
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1EMY.vV():X.1EN1");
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
        C1EOQ c1eoq = this.R;
        if (c1eoq != null) {
            c1eoq.LIZJ(z);
        }
    }

    @Override // X.C1EOG
    public final String Bx(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getEnterFromMerge());
        sb.append("-drawer_cover");
        return StringBuilderCache.release(sb);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        if (TTLiveService.getLiveService() != null) {
            C1EOQ c1eoq = new C1EOQ(new C1EOW() { // from class: X.1EMk
                @Override // X.C1EOW
                public final FragmentActivity activity() {
                    return this.LIZ.getActivity();
                }

                @Override // X.C1EOW
                public final C1ENQ adapter() {
                    return this.LIZ.B;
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
                    return this.LIZ.y;
                }

                @Override // X.C1EOW
                public final String me() {
                    C2284211EMe c2284211EMe = this.LIZ.Q;
                    if (c2284211EMe != null) {
                        return c2284211EMe.LJ();
                    }
                    return "";
                }
            }, this);
            this.R = c1eoq;
            c1eoq.LJII(OF());
            this.R.LIZJ(getUserVisibleHint());
        }
    }

    @Override // X.C1EM5, X.AbstractC2284181EMb
    public final C2284261EMj wV(C2284261EMj c2284261EMj) {
        FragmentActivity activity = getActivity();
        if (C1408530meG.LIZ.getValue().booleanValue()) {
            activity = this;
        }
        C2284261EMj c2284261EMj2 = new C2284261EMj();
        c2284261EMj2.LJI = activity;
        c2284261EMj2.LIZJ = this.c;
        c2284261EMj2.LIZIZ = this.e;
        c2284261EMj2.LJIIIIZZ = new C1ENZ() { // from class: X.1EN6
            @Override // X.C1ENZ
            public final void LIZ(FeedItem feedItem) {
                this.LIZ.CV();
            }
        };
        c2284261EMj2.LIZ = this.B;
        c2284261EMj2.LIZLLL = getLayoutManager();
        c2284261EMj2.LJFF = zV();
        c2284261EMj2.LJII = false;
        c2284261EMj2.LJ = BV();
        c2284261EMj2.LJIIIZ = new C0B8Y() { // from class: X.1EM7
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

    @Override // X.C1EM5
    public final void initView(View view) {
        super.initView(view);
        this.T = (DoubleBallSwipeRefreshLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zlz);
        InterfaceC2283991ELi interfaceC2283991ELi = this.G;
        if (interfaceC2283991ELi != null) {
            interfaceC2283991ELi.LJJLIIIIJ();
        }
        this.U = (DouyinLoadingLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.loading_view);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zka);
        this.y = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(R.drawable.__res_0x7f0867b9);
        this.z = (LiveFeedFloatTabView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.i_3_res_0x7f0a3fa7);
        this.A = (InterfaceC1046903wO) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fdu);
        if (this.e != null) {
            RoomContext roomContextVo1 = RoomContext.vo1();
            if (roomContextVo1 != null && roomContextVo1.LLFZ() && roomContextVo1.Tn1()) {
                this.e.getItemAnimator().setChangeDuration(0L);
                this.e.setBackgroundResource(0);
            } else {
                this.e.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#f3000000"));
            }
        }
        if (C286110B3e.LIZIZ() && OrientationUtils.LJIIL()) {
            this.e.setBackgroundColor(0);
        }
    }

    public final void PV(C2284211EMe c2284211EMe) {
        this.Q = c2284211EMe;
        this.N = c2284211EMe.LJIILJJIL();
        this.f4786O = c2284211EMe.LJ();
        C2284241EMh c2284241EMh = (C2284241EMh) this.f.LIZJ;
        if (!((HashMap) this.L).containsKey(Long.valueOf(c2284211EMe.LJFF()))) {
            if (((HashMap) this.L).isEmpty()) {
                ((HashMap) this.L).put(Long.valueOf(HV()), c2284241EMh.bl1());
            }
            FeedDataKey feedDataKeyLIZ = FeedDataKey.LIZ(HV(), c2284211EMe.LJ(), c2284211EMe.LJIILJJIL());
            ((HashMap) this.L).put(Long.valueOf(c2284211EMe.LJFF()), feedDataKeyLIZ);
        }
        InterfaceC2284521ENj interfaceC2284521ENjLJFF = this.C.LJFF(c2284241EMh.bl1());
        c2284241EMh.L = false;
        c2284241EMh.G = (FeedDataKey) ((HashMap) this.L).get(Long.valueOf(c2284211EMe.LJFF()));
        this.C.LJII((FeedDataKey) ((HashMap) this.L).get(Long.valueOf(c2284211EMe.LJFF())), interfaceC2284521ENjLJFF);
        c2284241EMh.hl1(c2284211EMe.LJIILJJIL(), c2284211EMe.LJ());
        c2284241EMh.jl1(this.N);
        c2284241EMh.start();
        InterfaceC2284461ENd<T> interfaceC2284461ENd = c2284241EMh.k;
        if (interfaceC2284461ENd != 0) {
            interfaceC2284461ENd.update();
        }
        register(((IFeedRepository) this.C.LJFF(c2284241EMh.bl1())).xc0().observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS136S0100000_49(this, 61), new AConsumerS196S0000000_49(1)));
        C1EOQ c1eoq = this.R;
        if (c1eoq != null) {
            c1eoq.LJII(OF());
        }
        this.z.LIZIZ(c2284211EMe);
        HashMap map = new HashMap();
        map.put("action_type", "click");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("live_merge_");
        sb.append(c2284211EMe.LJ());
        map.put("enter_from_merge", StringBuilderCache.release(sb));
        C0B3N.LIZLLL("livesdk_enter_subtab", map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v37, types: [X.0AOJ] */
    @Override // X.C1EM5, X.AbstractC2284181EMb, X.C04YA, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        C0AOJ c0aoj;
        TimeCostUtil.Tag tag = TimeCostUtil.Tag.LiveFeedInit;
        C1132004Od c1132004Od = C1132004Od.LIZ;
        tag.name();
        getContext();
        c1132004Od.getClass();
        getLifecycle();
        getContext();
        getLifecycle();
        C2284211EMe c2284211EMeLIZIZ = C0B34.LIZIZ();
        this.Q = c2284211EMeLIZIZ;
        this.N = C0B34.LIZLLL(c2284211EMeLIZIZ);
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.D = new HashMap();
            String string = arguments.getString("pull_type");
            if (!TextUtils.isEmpty(string)) {
                ((HashMap) this.D).put("pull_type", string);
            }
            C2284231EMg.LJIIL = arguments.getLong("drawer_enter_time");
            C2283981ELh.LIZ(arguments.getString("pull_type", ""));
        }
        C1EMU c1emu = this.d;
        c1emu.c = HV();
        C2284471ENe c2284471ENe = (C2284471ENe) ViewModelProviders.of(this, c1emu).get(C2284471ENe.class);
        this.M = c2284471ENe;
        c2284471ENe.Zk1();
        C2284471ENe c2284471ENe2 = this.M;
        c2284471ENe2.j = this.N;
        c2284471ENe2.i = true;
        c2284471ENe2.d.Cj0();
        C288960BEd c288960BEd = new C288960BEd(this, null, null, new IFeedActionCallback() { // from class: X.1EMf
            @Override // com.bytedance.android.livesdk.feed.IFeedActionCallback
            public final void eo(IFeedActionCallback.FeedAction feedAction, Object obj) {
                C2284231EMg c2284231EMg;
                C1EMY c1emy = this.a;
                c1emy.getClass();
                if (feedAction != null) {
                    if (feedAction == IFeedActionCallback.FeedAction.TAB_CLICK && (obj instanceof C2284211EMe)) {
                        c1emy.PV((C2284211EMe) obj);
                        return;
                    }
                    if (feedAction != IFeedActionCallback.FeedAction.FIRST_CARD_SHOWN || (c2284231EMg = c1emy.f4785J) == null || C2284231EMg.LJIILLIIL) {
                        return;
                    }
                    C2284231EMg.LJIILLIIL = true;
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    long j = C2284231EMg.LJIIL;
                    if (j == 0) {
                        j = C2284231EMg.LJIILIIL;
                    }
                    String enterFromMerge = c2284231EMg.LIZ;
                    String enterMethod = c2284231EMg.LIZIZ;
                    Intrinsics.checkNotNullParameter(enterFromMerge, "enterFromMerge");
                    Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
                    HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("duration", String.valueOf(jElapsedRealtime - j)));
                    mapHashMapOf.put("enter_from_merge", enterFromMerge);
                    mapHashMapOf.put("enter_method", enterMethod);
                    C2359291HGy.LIZLLL().sendLog("livesdk_feed_drawer_show", mapHashMapOf, new C274780Aj3(), Room.class);
                }
            }
        }, this, this.G, new AObjectS526S0100000_49(this, 0));
        if (OV()) {
            c0aoj = new DiffUtil.ItemCallback<FeedItem>() { // from class: X.0AOJ
                @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
                public final boolean areItemsTheSame(FeedItem feedItem, FeedItem feedItem2) {
                    Long lValueOf;
                    List<VSCameraInfo> list;
                    VSCameraInfo vSCameraInfo;
                    List<VSCameraInfo> list2;
                    VSCameraInfo vSCameraInfo2;
                    FeedItem oldItem = feedItem;
                    FeedItem newItem = feedItem2;
                    Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                    Intrinsics.checkNotNullParameter(newItem, "newItem");
                    if (oldItem.type == newItem.type && oldItem.cameraType == newItem.cameraType && oldItem.getRoom().getId() == newItem.getRoom().getId()) {
                        int i = oldItem.cameraType;
                        if (i == 1 || i != 2) {
                            return true;
                        }
                        EpisodeExtraInfo episodeComponentData = oldItem.getRoom().getEpisodeComponentData();
                        Long lValueOf2 = null;
                        if (episodeComponentData != null && (list2 = episodeComponentData.cameraInfos) != null && (vSCameraInfo2 = (VSCameraInfo) CollectionsKt___CollectionsKt.firstOrNull((List) list2)) != null) {
                            lValueOf = Long.valueOf(vSCameraInfo2.cameraId);
                        } else {
                            lValueOf = null;
                        }
                        EpisodeExtraInfo episodeComponentData2 = newItem.getRoom().getEpisodeComponentData();
                        if (episodeComponentData2 != null && (list = episodeComponentData2.cameraInfos) != null && (vSCameraInfo = (VSCameraInfo) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null) {
                            lValueOf2 = Long.valueOf(vSCameraInfo.cameraId);
                        }
                        return Intrinsics.areEqual(lValueOf, lValueOf2);
                    }
                    return false;
                }

                @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
                public final boolean areContentsTheSame(FeedItem feedItem, FeedItem feedItem2) {
                    IImageModel iImageModel;
                    IImageModel iImageModel2;
                    EpisodeExtraInfo episodeComponentData;
                    String str;
                    String str2;
                    Room room;
                    EpisodeExtraInfo episodeExtraInfo;
                    VSConfigDrawer vSConfigDrawer;
                    IImageModel iImageModel3;
                    EpisodeExtraInfo episodeExtraInfo2;
                    VSConfigDrawer vSConfigDrawer2;
                    List<VSCameraInfo> list;
                    VSCameraInfo vSCameraInfo;
                    String str3;
                    String str4;
                    EpisodeExtraInfo episodeComponentData2;
                    List<VSCameraInfo> list2;
                    VSCameraInfo vSCameraInfo2;
                    IImageModel iImageModel4;
                    IImageModel iImageModel5;
                    Room room2;
                    EpisodeExtraInfo episodeComponentData3;
                    List<VSCameraInfo> list3;
                    VSCameraInfo vSCameraInfo3;
                    IImageModel iImageModel6;
                    EpisodeExtraInfo episodeComponentData4;
                    List<VSCameraInfo> list4;
                    VSCameraInfo vSCameraInfo4;
                    List<VSCameraInfo> list5;
                    VSCameraInfo vSCameraInfo5;
                    List<VSCameraInfo> list6;
                    VSCameraInfo vSCameraInfo6;
                    ImageModel cover;
                    FeedItem oldItem = feedItem;
                    FeedItem newItem = feedItem2;
                    Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                    Intrinsics.checkNotNullParameter(newItem, "newItem");
                    if (oldItem.type != newItem.type || oldItem.cameraType != newItem.cameraType || oldItem.getRoom().getId() != newItem.getRoom().getId()) {
                        return false;
                    }
                    int i = oldItem.cameraType;
                    IImageModel iImageModel7 = null;
                    if (i != 1) {
                        if (i != 2) {
                            String title = oldItem.getRoom().getTitle();
                            if (title == null || !title.equals(newItem.getRoom().getTitle()) || (cover = oldItem.getRoom().getCover()) == null || !cover.equals(newItem.getRoom().getCover())) {
                                return false;
                            }
                        } else {
                            EpisodeExtraInfo episodeComponentData5 = oldItem.getRoom().getEpisodeComponentData();
                            if (episodeComponentData5 == null || (list = episodeComponentData5.cameraInfos) == null || (vSCameraInfo = (VSCameraInfo) CollectionsKt___CollectionsKt.firstOrNull((List) list)) == null || (str3 = vSCameraInfo.title) == null) {
                                return false;
                            }
                            EpisodeExtraInfo episodeComponentData6 = newItem.getRoom().getEpisodeComponentData();
                            if (episodeComponentData6 != null && (list6 = episodeComponentData6.cameraInfos) != null && (vSCameraInfo6 = (VSCameraInfo) CollectionsKt___CollectionsKt.firstOrNull((List) list6)) != null) {
                                str4 = vSCameraInfo6.title;
                            } else {
                                str4 = null;
                            }
                            if (!str3.equals(str4) || (episodeComponentData2 = oldItem.getRoom().getEpisodeComponentData()) == null || (list2 = episodeComponentData2.cameraInfos) == null || (vSCameraInfo2 = (VSCameraInfo) CollectionsKt___CollectionsKt.firstOrNull((List) list2)) == null || (iImageModel4 = vSCameraInfo2.cover) == null) {
                                return false;
                            }
                            EpisodeExtraInfo episodeComponentData7 = newItem.getRoom().getEpisodeComponentData();
                            if (episodeComponentData7 != null && (list5 = episodeComponentData7.cameraInfos) != null && (vSCameraInfo5 = (VSCameraInfo) CollectionsKt___CollectionsKt.firstOrNull((List) list5)) != null) {
                                iImageModel5 = vSCameraInfo5.cover;
                            } else {
                                iImageModel5 = null;
                            }
                            if (!iImageModel4.equals(iImageModel5) || (room2 = oldItem.getRoom()) == null || (episodeComponentData3 = room2.getEpisodeComponentData()) == null || (list3 = episodeComponentData3.cameraInfos) == null || (vSCameraInfo3 = (VSCameraInfo) CollectionsKt___CollectionsKt.firstOrNull((List) list3)) == null || (iImageModel6 = vSCameraInfo3.label) == null) {
                                return false;
                            }
                            Room room3 = newItem.getRoom();
                            if (room3 != null && (episodeComponentData4 = room3.getEpisodeComponentData()) != null && (list4 = episodeComponentData4.cameraInfos) != null && (vSCameraInfo4 = (VSCameraInfo) CollectionsKt___CollectionsKt.firstOrNull((List) list4)) != null) {
                                iImageModel7 = vSCameraInfo4.label;
                            }
                            if (!iImageModel6.equals(iImageModel7)) {
                                return false;
                            }
                        }
                    } else {
                        EpisodeExtraInfo episodeComponentData8 = oldItem.getRoom().getEpisodeComponentData();
                        if (episodeComponentData8 == null || (iImageModel = episodeComponentData8.mainCameraCover) == null) {
                            return false;
                        }
                        EpisodeExtraInfo episodeComponentData9 = newItem.getRoom().getEpisodeComponentData();
                        if (episodeComponentData9 != null) {
                            iImageModel2 = episodeComponentData9.mainCameraCover;
                        } else {
                            iImageModel2 = null;
                        }
                        if (!iImageModel.equals(iImageModel2) || (episodeComponentData = oldItem.getRoom().getEpisodeComponentData()) == null || (str = episodeComponentData.mainCameraTitle) == null) {
                            return false;
                        }
                        EpisodeExtraInfo episodeComponentData10 = newItem.getRoom().getEpisodeComponentData();
                        if (episodeComponentData10 != null) {
                            str2 = episodeComponentData10.mainCameraTitle;
                        } else {
                            str2 = null;
                        }
                        if (!str.equals(str2) || (room = oldItem.getRoom()) == null || (episodeExtraInfo = room.episodeExtra) == null || (vSConfigDrawer = episodeExtraInfo.vsConfigDrawer) == null || (iImageModel3 = vSConfigDrawer.drawerLabel) == null) {
                            return false;
                        }
                        Room room4 = newItem.getRoom();
                        if (room4 != null && (episodeExtraInfo2 = room4.episodeExtra) != null && (vSConfigDrawer2 = episodeExtraInfo2.vsConfigDrawer) != null) {
                            iImageModel7 = vSConfigDrawer2.drawerLabel;
                        }
                        if (!iImageModel3.equals(iImageModel7)) {
                            return false;
                        }
                    }
                    return true;
                }
            };
        } else {
            c0aoj = null;
        }
        this.B = c288960BEd.LIZ(c0aoj);
        if (getActivity() != null) {
            ((C275840Akl) ViewModelProviders.of(getActivity()).get(C275840Akl.class)).r.observe(getActivity(), new Observer() { // from class: X.0AuJ
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    if (((Boolean) obj).booleanValue()) {
                        RxBus.LIZJ().LIZ(new C1EMA(0));
                    }
                }
            });
        }
        HashMap map = new HashMap();
        map.put("event_type", "click");
        map.put("event_belong", "tab_click");
        map.put("enter_from_merge", "live_merge");
        C0B3N.LIZLLL("live_enter", map);
        if (getUserVisibleHint()) {
            HashMap map2 = new HashMap();
            map2.put("page_name", C1EMY.class.getName());
            C288240BBj.LJIIZILJ().LIZIZ("ttlive_page", map2);
        }
        ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(C1EMA.class).compose(RxUtil.LIZJ(this)).as(C1634230sWI.LIZLLL(this))).LIZ(new AConsumerS136S0100000_49(this, 58));
        ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(C286220B3p.class).compose(RxUtil.LIZJ(this)).as(C1634230sWI.LIZLLL(this))).LIZ(new AConsumerS136S0100000_49(this, 60));
    }

    @Override // X.C1EM5, X.AbstractC2284181EMb, X.C04YA, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        String strAl1;
        super.onViewCreated(view, bundle);
        this.f.LIZJ.f4797t.observe(this, new AObserverS239S0100000_6(this, 6));
        this.E = this.e.getLayoutManager();
        if (this.o.Zk1() != null && !Lists.isEmpty(this.o.Zk1())) {
            this.e.addOnScrollListener(this.K);
            this.z.setTabList(this.o.Zk1());
            this.z.setOnTabClickListener(new C0BFQ() { // from class: X.1EMx
                @Override // X.C0BFQ
                public final void LIZ(C2284211EMe c2284211EMe) {
                    C1EMY c1emy = this.LIZ;
                    Integer num = c1emy.H;
                    if (num != null) {
                        c1emy.k.k.LIZJ(num.intValue());
                        c1emy.PV(c2284211EMe);
                    }
                }
            });
        }
        C2284471ENe c2284471ENe = this.M;
        if (c2284471ENe != null) {
            c2284471ENe.f.observe(this, new AObserverS275S0100000_49(this, 4));
        }
        String string = getString(R.string.__res_0x7f1196c8);
        C2284731EOe c2284731EOe = this.o;
        if (c2284731EOe != null && (strAl1 = c2284731EOe.al1()) != null) {
            string = strAl1;
        }
        if (getActivity() != null && (getActivity() instanceof C1ENK)) {
            ((C1ENK) getActivity()).y(string);
        }
        HashMap map = new HashMap();
        map.put("event_belong", "tab_click");
        C0B3N.LIZLLL("live_enter", map);
        this.c.y.observe(this, new AObserverS275S0100000_49(this, 5));
        DrawerFeedPreviewHelper drawerFeedPreviewHelper = new DrawerFeedPreviewHelper();
        this.F = drawerFeedPreviewHelper;
        drawerFeedPreviewHelper.LIZIZ(this.e);
        if (OV()) {
            this.e.setPadding(C1621630sBy.LIZJ(7.0f), 0, C1621630sBy.LIZJ(7.0f), 0);
        }
    }
}
