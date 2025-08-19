package X;

import Y.AConsumerS136S0100000_49;
import Y.AConsumerS196S0000000_49;
import Y.AObserverS239S0100000_6;
import Y.AObserverS275S0100000_49;
import Y.ASListenerS5S0110000_49;
import android.content.res.Configuration;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.performance.TimeCostUtil;
import com.bytedance.android.live.core.setting.CoreSettingKeys;
import com.bytedance.android.live.core.utils.JsonUtil;
import com.bytedance.android.livesdk.feed.BannerSwipeRefreshLayout;
import com.bytedance.android.livesdk.feed.IFeedActionCallback;
import com.bytedance.android.livesdk.feed.IFeedRepository;
import com.bytedance.android.livesdk.feed.feed.FeedDataKey;
import com.bytedance.android.livesdk.feed.setting.LiveFeedSettings;
import com.bytedance.android.livesdk.feed.widget.LiveFeedFloatTabView;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.feed.LiveRoomListDataSource;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.subjects.PublishSubject;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1EMa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2284171EMa extends C1EM5 implements C0BEM, IFeedActionCallback {

    /* renamed from: X, reason: collision with root package name */
    public static final /* synthetic */ int f4790X = 0;
    public InterfaceC1046903wO A;
    public C289720BHb B;
    public final InterfaceC2284511ENi C;
    public final C2284821EOn D;
    public final String E;
    public final PublishSubject<JSONObject> F;
    public C0BFM G;
    public final C0BFJ H;
    public GridLayoutManager I;

    /* renamed from: J, reason: collision with root package name */
    public Integer f4791J;
    public final ASListenerS5S0110000_49 K;
    public final Map<Long, FeedDataKey> L;
    public C2284471ENe M;
    public String N;

    /* renamed from: O, reason: collision with root package name */
    public String f4792O;
    public boolean P;
    public boolean Q;
    public C2284211EMe R;
    public C1EOQ S;
    public boolean T;
    public long U;
    public boolean V;
    public final CompositeDisposable W;
    public View y;
    public LiveFeedFloatTabView z;

    @Override // X.AbstractC2284181EMb
    public final void EV() {
    }

    @Override // X.C1EM5
    public final boolean KV() {
        return false;
    }

    @Override // X.C0BEM
    public final Map<String, String> OM() {
        return null;
    }

    @Override // com.bytedance.android.livesdk.feed.IFeedActionCallback
    public final void eo(IFeedActionCallback.FeedAction feedAction, Object obj) {
    }

    @Override // X.C1EM5, X.AbstractC2284181EMb, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/livesdk/feed/fragment/FeedLiveFragment";
    }

    @Override // X.C1EM5, X.AbstractC2284181EMb, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "FeedLiveFragment";
    }

    @Override // X.C04YA, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.a203";
    }

    public void onEvent(C0ZTU c0ztu) {
    }

    @Override // X.C1EM5
    public final void IV() {
        super.IV();
    }

    @Override // X.C1EM5
    public final void LJJLIIIJL() {
        super.LJJLIIIJL();
    }

    @Override // X.C0BEM
    public final C2284211EMe a7() {
        return this.R;
    }

    @Override // X.AbstractC2284181EMb, X.C04YA, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
    }

    @Override // X.AbstractC2284181EMb
    public final C1ENQ xV() {
        return this.B;
    }

    @Override // X.C1EM5, X.AbstractC2284181EMb
    public final RecyclerView.ItemDecoration zV() {
        return super.zV();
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
        C2284211EMe c2284211EMe = this.R;
        if (c2284211EMe != null) {
            return c2284211EMe.LJFF();
        }
        return 1L;
    }

    @Override // X.C1EM5
    public final boolean MV() {
        if (super.MV()) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC2284181EMb, X.InterfaceC2284561ENn
    public final String k2() {
        if (!StringUtils.isEmpty(this.N)) {
            return this.N;
        }
        return "";
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.e.removeOnScrollListener(this.K);
    }

    @Override // X.AbstractC2284181EMb, X.InterfaceC2284561ENn
    public final String un() {
        if (!StringUtils.isEmpty(this.f4792O)) {
            return this.f4792O;
        }
        return "";
    }

    @Override // X.C0BEM
    public final boolean OF() {
        C2284211EMe c2284211EMe = this.R;
        if (c2284211EMe == null) {
            return false;
        }
        if (c2284211EMe.LJIIL() != 2 && this.R.LJIIL() != 3) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC2284181EMb
    public final RecyclerView.LayoutManager getLayoutManager() {
        GridLayoutManager gridLayoutManager = new GridLayoutManager(getContext(), 2);
        gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: X.1EN2
            @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
            public final int getSpanSize(int i) {
                if (getItemViewType(i) == R.layout.__res_0x7f0d3ca6) {
                    return 1;
                }
                return 2;
            }
        });
        return gridLayoutManager;
    }

    @Override // X.AbstractC2284181EMb
    public final int getLayoutRes() {
        if (C919880Zw7.LIZ.getValue().booleanValue()) {
            return R.layout.__res_0x7f0d3b62;
        }
        return R.layout.__res_0x7f0d3b60;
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

    @Override // X.AbstractC2284181EMb, X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        for (FeedDataKey feedDataKey : ((HashMap) this.L).values()) {
            InterfaceC2284521ENj interfaceC2284521ENjLJFF = this.C.LJFF(feedDataKey);
            if (interfaceC2284521ENjLJFF != null) {
                this.C.LJIIIIZZ(feedDataKey, interfaceC2284521ENjLJFF);
            }
        }
        CompositeDisposable compositeDisposable = this.W;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0BFJ] */
    public C2284171EMa() {
        C773800UGx.LIZ.getClass();
        this.C = C773800UGx.LIZ();
        this.F = PublishSubject.create();
        this.H = new IFeedActionCallback() { // from class: X.0BFJ
            @Override // com.bytedance.android.livesdk.feed.IFeedActionCallback
            public final void eo(IFeedActionCallback.FeedAction feedAction, Object obj) {
                if (feedAction == IFeedActionCallback.FeedAction.TAB_CLICK && (obj instanceof C2284211EMe)) {
                    this.a.OV((C2284211EMe) obj);
                } else {
                    if (feedAction != IFeedActionCallback.FeedAction.SET_SWITCH_TAB_LISTENER || !(obj instanceof C0BFM)) {
                        return;
                    }
                    this.a.G = (C0BFM) obj;
                }
            }
        };
        this.f4791J = null;
        this.K = new ASListenerS5S0110000_49(this, 5);
        this.L = new HashMap();
        this.N = "";
        this.f4792O = "";
        this.P = true;
        this.R = null;
        this.T = false;
        this.W = new CompositeDisposable();
        this.D = C2284831EOo.LJFF();
        this.E = "live_merge";
    }

    @Override // X.C1EM5, X.AbstractC2284181EMb, X.C04YA, androidx.fragment.app.Fragment
    public final void onResume() {
        C0BFM c0bfm;
        super.onResume();
        C1EN0 c1en0AV = AV();
        if (!c1en0AV.equals(this.g)) {
            if (c1en0AV.LIZ || c1en0AV.LIZLLL > 0 || !TextUtils.isEmpty(c1en0AV.LIZIZ) || c1en0AV.LIZJ > 0) {
                this.g = c1en0AV;
                IFeedRepository iFeedRepository = this.k.s;
                if (iFeedRepository != null && (iFeedRepository instanceof C1EO9)) {
                    C1EO9 c1eo9 = (C1EO9) iFeedRepository;
                    c1eo9.v = c1en0AV;
                    C1EOB c1eob = c1eo9.s;
                    if (c1eob != null) {
                        c1eob.f4804m = c1en0AV;
                    }
                }
                int i = c1en0AV.LIZJ;
                if (i > 0 && i != HV() && (c0bfm = this.G) != null) {
                    c0bfm.LJLJL(this.g.LIZJ);
                }
                if (this.k != null) {
                    if (!NetworkUtils.isNetworkAvailable(getContext())) {
                        C1478810oTc.LIZ(getContext(), R.string.__res_0x7f1196d0);
                    }
                    this.k.fl1("feed_refresh");
                }
                this.g = null;
            }
        }
    }

    @Override // X.C1EM5, X.AbstractC2284181EMb
    public final C1EN1 vV() {
        C1EMU c1emu = this.d;
        c1emu.c = HV();
        c1emu.d = this;
        this.k = (C2284241EMh) ViewModelProviders.of(this, c1emu).get(C2284241EMh.class);
        this.U = System.currentTimeMillis();
        this.k.e.observe(this, new AObserverS275S0100000_49(this, 19));
        this.k.f.observe(this, new AObserverS275S0100000_49(this, 20));
        this.j.setOnRefreshListener(new InterfaceC283240Awh() { // from class: X.1EMu
            @Override // X.InterfaceC283240Awh
            public final void onRefresh() {
                C2284171EMa c2284171EMa = this.LIZ;
                c2284171EMa.k.fl1("feed_refresh");
                if (!NetworkUtils.isNetworkAvailable(c2284171EMa.getContext())) {
                    C1478810oTc.LIZ(c2284171EMa.getContext(), R.string.__res_0x7f1196ce);
                }
            }
        });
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
        C1EOQ c1eoq = this.S;
        if (c1eoq != null) {
            c1eoq.LIZJ(z);
        }
        if (z) {
            C286260B3t.LIZ++;
        } else {
            C286260B3t.LIZJ = true;
        }
    }

    @Override // X.C1EM5
    public final void initView(View view) {
        super.initView(view);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zka);
        this.y = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(R.drawable.__res_0x7f0867b9);
        this.z = (LiveFeedFloatTabView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.i_3_res_0x7f0a3fa7);
        this.A = (InterfaceC1046903wO) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fdu);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        if (TTLiveService.getLiveService() != null) {
            C1EOQ c1eoq = new C1EOQ(new C1EOW() { // from class: X.1EMl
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
                    C2284211EMe c2284211EMe = this.LIZ.R;
                    if (c2284211EMe != null) {
                        return c2284211EMe.LJ();
                    }
                    return "";
                }
            }, this);
            this.S = c1eoq;
            c1eoq.LJII(OF());
            this.S.LIZJ(getUserVisibleHint());
        }
    }

    public final void OV(C2284211EMe c2284211EMe) {
        JSONObject jSONObject;
        this.R = c2284211EMe;
        this.N = c2284211EMe.LJIILJJIL();
        if (TextUtils.isEmpty(c2284211EMe.LJ())) {
            c2284211EMe.LJJ("live_merge_null");
        }
        this.f4792O = c2284211EMe.LJ();
        C2284241EMh c2284241EMh = (C2284241EMh) this.f.LIZJ;
        if (!((HashMap) this.L).containsKey(Long.valueOf(c2284211EMe.LJFF()))) {
            if (((HashMap) this.L).isEmpty()) {
                ((HashMap) this.L).put(Long.valueOf(HV()), c2284241EMh.bl1());
            }
            ((HashMap) this.L).put(Long.valueOf(c2284211EMe.LJFF()), FeedDataKey.LIZ(HV(), c2284211EMe.LJ(), c2284211EMe.LJIILJJIL()));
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
        ((InterfaceC918970Zue) ((IFeedRepository) this.C.LJFF(c2284241EMh.bl1())).xc0().observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LIZLLL(this))).LIZJ(new AConsumerS136S0100000_49(this, 98), new AConsumerS196S0000000_49(4));
        C1EOQ c1eoq = this.S;
        if (c1eoq != null) {
            c1eoq.LJII(OF());
        }
        this.z.LIZIZ(c2284211EMe);
        HashMap map = new HashMap();
        map.put("action_type", "click");
        map.put("enter_from_merge", c2284211EMe.LJ());
        C0B3N.LIZLLL("livesdk_enter_subtab", map);
        if (this.F != null && LiveFeedSettings.LIVE_FEED_SHOW_NEARBY_GSP_DIALOG.getValue().intValue() == 1) {
            try {
                if (!C1456590ntm.LIZ.getValue().booleanValue() || (jSONObject = FastJSONObject.anyToJSONObject(c2284211EMe)) == null) {
                    jSONObject = new JSONObject(JsonUtil.toJSONString(c2284211EMe));
                }
                this.F.onNext(jSONObject);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.f.fra.fee214", "otabcl", "org/json/JSONException", ProfileManager.VERSION);
                ALogger.e("ttlivefeed", e);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [X.0BF1] */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.0BHb] */
    @Override // X.C1EM5, X.AbstractC2284181EMb, X.C04YA, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        TimeCostUtil.Tag tag = TimeCostUtil.Tag.LiveFeedInit;
        C1132004Od c1132004Od = C1132004Od.LIZ;
        tag.name();
        getContext();
        c1132004Od.getClass();
        getLifecycle();
        getContext();
        getLifecycle();
        super.onCreate(bundle);
        C2284821EOn c2284821EOn = this.D;
        if (c2284821EOn == null) {
            return;
        }
        List<C2284211EMe> listLIZJ = c2284821EOn.LIZJ();
        if (listLIZJ != null && listLIZJ.size() > 0) {
            C2284211EMe c2284211EMe = listLIZJ.get(0);
            this.R = c2284211EMe;
            if (!TextUtils.isEmpty(c2284211EMe.LJIILJJIL())) {
                this.N = this.R.LJIILJJIL();
            }
        }
        if (TextUtils.isEmpty(this.N)) {
            this.N = "https://webcast.amemv.com/webcast/feed/?cate_id=0&channel_id=21&content_type=0&req_type=0&show_location=0&style=2&sub_channel_id=0&sub_type=drawer_hot&tab_id=1&type=live";
        }
        C1EMU c1emu = this.d;
        c1emu.c = HV();
        C2284471ENe c2284471ENe = (C2284471ENe) ViewModelProviders.of(this, c1emu).get(C2284471ENe.class);
        this.M = c2284471ENe;
        c2284471ENe.Zk1();
        final C289080BEp c289080BEp = new C289080BEp(this);
        final HashMap map = new HashMap();
        Integer numValueOf = Integer.valueOf(R.layout.__res_0x7f0d3ca5);
        final C0B2W c0b2w = c289080BEp.LJ;
        final InterfaceC2284511ENi interfaceC2284511ENi = c289080BEp.LIZIZ;
        final C2284821EOn c2284821EOn2 = c289080BEp.LIZJ;
        final LiveRoomListDataSource liveRoomListDataSource = c289080BEp.LIZLLL;
        map.put(numValueOf, new C0B4K() { // from class: X.0BEZ
            /* JADX WARN: Removed duplicated region for block: B:25:0x005d  */
            /* JADX WARN: Removed duplicated region for block: B:26:0x005f  */
            /* JADX WARN: Removed duplicated region for block: B:27:0x0061  */
            @Override // X.C0B4K
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final X.C0BF6 LIZ(android.view.ViewGroup r14, java.lang.Object[] r15) throws java.lang.Throwable {
                /*
                    r13 = this;
                    X.0BEp r2 = r1
                    X.0B2W r5 = r2
                    X.1ENi r6 = r3
                    X.1EOf r8 = r4
                    X.0Ajb r9 = r5
                    r2.getClass()
                    android.content.Context r0 = r14.getContext()
                    android.view.LayoutInflater r3 = android.view.LayoutInflater.from(r0)
                    r0 = 2131573925(0x7f0d3ca5, float:1.8773603E38)
                    r1 = 0
                    android.view.View r4 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(r3, r0, r14, r1)
                    int r0 = r15.length
                    r3 = 0
                    if (r0 <= 0) goto L61
                    r1 = r15[r1]
                    boolean r0 = r1 instanceof X.InterfaceC289120BEt
                    if (r0 == 0) goto L61
                    X.0BEt r1 = (X.InterfaceC289120BEt) r1
                    com.bytedance.android.livesdk.feed.feed.FeedDataKey r7 = r1.LIZ()
                L2d:
                    int r1 = r15.length
                    r0 = 1
                    if (r1 <= r0) goto L5f
                    r10 = r15[r0]
                    boolean r0 = r10 instanceof io.reactivex.subjects.PublishSubject
                    if (r0 == 0) goto L5f
                    io.reactivex.subjects.PublishSubject r10 = (io.reactivex.subjects.PublishSubject) r10
                L39:
                    int r1 = r15.length
                    r0 = 2
                    if (r1 <= r0) goto L41
                    r0 = r15[r0]
                    boolean r0 = r0 instanceof io.reactivex.subjects.PublishSubject
                L41:
                    int r1 = r15.length
                    r0 = 3
                    if (r1 <= r0) goto L49
                    r0 = r15[r0]
                    boolean r0 = r0 instanceof io.reactivex.subjects.PublishSubject
                L49:
                    int r1 = r15.length
                    r0 = 4
                    if (r1 <= r0) goto L5d
                    r11 = r15[r0]
                    boolean r0 = r11 instanceof io.reactivex.subjects.PublishSubject
                    if (r0 == 0) goto L5d
                    io.reactivex.subjects.PublishSubject r11 = (io.reactivex.subjects.PublishSubject) r11
                L55:
                    X.0B3j r3 = new X.0B3j
                    X.1EMa r12 = r2.LIZ
                    r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12)
                    return r3
                L5d:
                    r11 = r3
                    goto L55
                L5f:
                    r10 = r3
                    goto L39
                L61:
                    r7 = r3
                    goto L2d
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0BEZ.LIZ(android.view.ViewGroup, java.lang.Object[]):X.0BF6");
            }
        });
        Integer numValueOf2 = Integer.valueOf(R.layout.__res_0x7f0d3ca6);
        final C0B2W c0b2w2 = c289080BEp.LJ;
        final InterfaceC2284511ENi interfaceC2284511ENi2 = c289080BEp.LIZIZ;
        final C2284821EOn c2284821EOn3 = c289080BEp.LIZJ;
        final LiveRoomListDataSource liveRoomListDataSource2 = c289080BEp.LIZLLL;
        map.put(numValueOf2, new C0B4K() { // from class: X.0BEa
            /* JADX WARN: Removed duplicated region for block: B:25:0x005d  */
            /* JADX WARN: Removed duplicated region for block: B:26:0x005f  */
            /* JADX WARN: Removed duplicated region for block: B:27:0x0061  */
            @Override // X.C0B4K
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final X.C0BF6 LIZ(android.view.ViewGroup r14, java.lang.Object[] r15) throws java.lang.Throwable {
                /*
                    r13 = this;
                    X.0BEp r2 = r1
                    X.0B2W r5 = r2
                    X.1ENi r6 = r3
                    X.1EOf r8 = r4
                    X.0Ajb r9 = r5
                    r2.getClass()
                    android.content.Context r0 = r14.getContext()
                    android.view.LayoutInflater r3 = android.view.LayoutInflater.from(r0)
                    r0 = 2131573926(0x7f0d3ca6, float:1.8773605E38)
                    r1 = 0
                    android.view.View r4 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(r3, r0, r14, r1)
                    int r0 = r15.length
                    r3 = 0
                    if (r0 <= 0) goto L61
                    r1 = r15[r1]
                    boolean r0 = r1 instanceof X.InterfaceC289120BEt
                    if (r0 == 0) goto L61
                    X.0BEt r1 = (X.InterfaceC289120BEt) r1
                    com.bytedance.android.livesdk.feed.feed.FeedDataKey r7 = r1.LIZ()
                L2d:
                    int r1 = r15.length
                    r0 = 1
                    if (r1 <= r0) goto L5f
                    r10 = r15[r0]
                    boolean r0 = r10 instanceof io.reactivex.subjects.PublishSubject
                    if (r0 == 0) goto L5f
                    io.reactivex.subjects.PublishSubject r10 = (io.reactivex.subjects.PublishSubject) r10
                L39:
                    int r1 = r15.length
                    r0 = 2
                    if (r1 <= r0) goto L41
                    r0 = r15[r0]
                    boolean r0 = r0 instanceof io.reactivex.subjects.PublishSubject
                L41:
                    int r1 = r15.length
                    r0 = 3
                    if (r1 <= r0) goto L49
                    r0 = r15[r0]
                    boolean r0 = r0 instanceof io.reactivex.subjects.PublishSubject
                L49:
                    int r1 = r15.length
                    r0 = 4
                    if (r1 <= r0) goto L5d
                    r11 = r15[r0]
                    boolean r0 = r11 instanceof io.reactivex.subjects.PublishSubject
                    if (r0 == 0) goto L5d
                    io.reactivex.subjects.PublishSubject r11 = (io.reactivex.subjects.PublishSubject) r11
                L55:
                    X.0B3i r3 = new X.0B3i
                    X.1EMa r12 = r2.LIZ
                    r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12)
                    return r3
                L5d:
                    r11 = r3
                    goto L55
                L5f:
                    r10 = r3
                    goto L39
                L61:
                    r7 = r3
                    goto L2d
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C288930BEa.LIZ(android.view.ViewGroup, java.lang.Object[]):X.0BF6");
            }
        });
        Integer numValueOf3 = Integer.valueOf(R.layout.__res_0x7f0d4231);
        final C0BFJ c0bfj = c289080BEp.LJFF;
        map.put(numValueOf3, new C0B4K() { // from class: X.0BFI
            @Override // X.C0B4K
            public final C0BF6 LIZ(ViewGroup viewGroup, Object[] objArr) {
                return new C0BFH(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d4231, viewGroup, false), c0bfj);
            }
        });
        Integer numValueOf4 = Integer.valueOf(R.layout.__res_0x7f0d422e);
        final ?? r1 = new InterfaceC2284941EOz() { // from class: X.0BF1
            @Override // X.InterfaceC2284941EOz
            public final void LIZ() {
            }
        };
        map.put(numValueOf4, new C0B4K() { // from class: X.0BF0
            /* JADX WARN: Removed duplicated region for block: B:24:0x0050  */
            /* JADX WARN: Removed duplicated region for block: B:25:0x0052  */
            /* JADX WARN: Removed duplicated region for block: B:26:0x0054  */
            /* JADX WARN: Removed duplicated region for block: B:27:0x0056  */
            @Override // X.C0B4K
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final X.C0BF6 LIZ(android.view.ViewGroup r11, java.lang.Object[] r12) throws java.lang.Throwable {
                /*
                    r10 = this;
                    X.1EOz r9 = r1
                    android.content.Context r0 = r11.getContext()
                    android.view.LayoutInflater r2 = android.view.LayoutInflater.from(r0)
                    r0 = 2131575342(0x7f0d422e, float:1.8776477E38)
                    r1 = 0
                    android.view.View r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(r2, r0, r11, r1)
                    int r0 = r12.length
                    r2 = 0
                    if (r0 <= 0) goto L56
                    r1 = r12[r1]
                    boolean r0 = r1 instanceof X.InterfaceC289120BEt
                    if (r0 == 0) goto L56
                    X.0BEt r1 = (X.InterfaceC289120BEt) r1
                    com.bytedance.android.livesdk.feed.feed.FeedDataKey r5 = r1.LIZ()
                    X.0B8Y r4 = r1.LIZIZ()
                L26:
                    int r1 = r12.length
                    r0 = 2
                    if (r1 <= r0) goto L54
                    r6 = r12[r0]
                    boolean r0 = r6 instanceof io.reactivex.subjects.PublishSubject
                    if (r0 == 0) goto L54
                    io.reactivex.subjects.PublishSubject r6 = (io.reactivex.subjects.PublishSubject) r6
                L32:
                    int r1 = r12.length
                    r0 = 3
                    if (r1 <= r0) goto L52
                    r7 = r12[r0]
                    boolean r0 = r7 instanceof io.reactivex.subjects.PublishSubject
                    if (r0 == 0) goto L52
                    io.reactivex.subjects.PublishSubject r7 = (io.reactivex.subjects.PublishSubject) r7
                L3e:
                    int r1 = r12.length
                    r0 = 4
                    if (r1 <= r0) goto L50
                    r8 = r12[r0]
                    boolean r0 = r8 instanceof io.reactivex.subjects.PublishSubject
                    if (r0 == 0) goto L50
                    io.reactivex.subjects.PublishSubject r8 = (io.reactivex.subjects.PublishSubject) r8
                L4a:
                    X.0BFE r2 = new X.0BFE
                    r2.<init>(r3, r4, r5, r6, r7, r8, r9)
                    return r2
                L50:
                    r8 = r2
                    goto L4a
                L52:
                    r7 = r2
                    goto L3e
                L54:
                    r6 = r2
                    goto L32
                L56:
                    r4 = r2
                    r5 = r2
                    goto L26
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0BF0.LIZ(android.view.ViewGroup, java.lang.Object[]):X.0BF6");
            }
        });
        map.put(Integer.valueOf(R.layout.__res_0x7f0d4230), new C0B4K() { // from class: X.0BF4
            @Override // X.C0B4K
            public final C0BF6 LIZ(ViewGroup viewGroup, Object[] objArr) {
                return new C0BF5(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d4230, viewGroup, false));
            }
        });
        map.put(Integer.valueOf(R.layout.__res_0x7f0d422f), new C0B4K() { // from class: X.0BEs
            @Override // X.C0B4K
            public final C0BF6 LIZ(ViewGroup viewGroup, Object[] objArr) {
                return new C289090BEq(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d422f, viewGroup, false));
            }
        });
        map.put(Integer.valueOf(R.layout.__res_0x7f0d3cab), new C0B4K() { // from class: X.0BEe
            /* JADX WARN: Removed duplicated region for block: B:12:0x003f  */
            @Override // X.C0B4K
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final X.C0BF6 LIZ(android.view.ViewGroup r5, java.lang.Object[] r6) throws java.lang.Throwable {
                /*
                    r4 = this;
                    int r0 = r6.length
                    r2 = 0
                    if (r0 <= 0) goto L3f
                    r1 = r6[r2]
                    boolean r0 = r1 instanceof X.InterfaceC289120BEt
                    if (r0 == 0) goto L3f
                    X.0BEt r1 = (X.InterfaceC289120BEt) r1
                    X.0B8Y r3 = r1.LIZIZ()
                L10:
                    android.content.Context r0 = r5.getContext()
                    android.view.LayoutInflater r1 = android.view.LayoutInflater.from(r0)
                    r0 = 2131573931(0x7f0d3cab, float:1.8773615E38)
                    android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(r1, r0, r5, r2)
                    com.bytedance.android.live.core.setting.SettingKey<java.lang.Integer> r0 = com.bytedance.android.livesdk.feed.setting.LiveFeedSettings.DOUYIN_LIVE_FEED_TOP_HINT
                    java.lang.Object r0 = r0.getValue()
                    java.lang.Integer r0 = (java.lang.Integer) r0
                    int r0 = r0.intValue()
                    if (r0 != 0) goto L39
                    r0 = 2131407534(0x7f0ab2ae, float:1.8436122E38)
                    android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r2, r0)
                    r0 = 8
                    r1.setVisibility(r0)
                L39:
                    X.0B3L r0 = new X.0B3L
                    r0.<init>(r2, r3)
                    return r0
                L3f:
                    r3 = 0
                    goto L10
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C288970BEe.LIZ(android.view.ViewGroup, java.lang.Object[]):X.0BF6");
            }
        });
        Integer numValueOf5 = Integer.valueOf(R.layout.__res_0x7f0d3ca4);
        final C0B2W c0b2w3 = c289080BEp.LJ;
        final InterfaceC2284511ENi interfaceC2284511ENi3 = c289080BEp.LIZIZ;
        final C2284821EOn c2284821EOn4 = c289080BEp.LIZJ;
        final LiveRoomListDataSource liveRoomListDataSource3 = c289080BEp.LIZLLL;
        map.put(numValueOf5, new C0B4K(c0b2w3, interfaceC2284511ENi3, c2284821EOn4, liveRoomListDataSource3) { // from class: X.0BEY
            public final /* synthetic */ InterfaceC2284511ENi LIZ;
            public final /* synthetic */ InterfaceC2284741EOf LIZIZ;

            {
                this.LIZ = interfaceC2284511ENi3;
                this.LIZIZ = c2284821EOn4;
            }

            /* JADX WARN: Removed duplicated region for block: B:25:0x0052  */
            /* JADX WARN: Removed duplicated region for block: B:26:0x0054  */
            /* JADX WARN: Removed duplicated region for block: B:27:0x0056  */
            @Override // X.C0B4K
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final X.C0BF6 LIZ(android.view.ViewGroup r10, java.lang.Object[] r11) throws java.lang.Throwable {
                /*
                    r9 = this;
                    X.1ENi r4 = r9.LIZ
                    X.1EOf r6 = r9.LIZIZ
                    android.content.Context r0 = r10.getContext()
                    android.view.LayoutInflater r2 = android.view.LayoutInflater.from(r0)
                    r0 = 2131573924(0x7f0d3ca4, float:1.8773601E38)
                    r1 = 0
                    android.view.View r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(r2, r0, r10, r1)
                    int r0 = r11.length
                    r2 = 0
                    if (r0 <= 0) goto L56
                    r1 = r11[r1]
                    boolean r0 = r1 instanceof X.InterfaceC289120BEt
                    if (r0 == 0) goto L56
                    X.0BEt r1 = (X.InterfaceC289120BEt) r1
                    com.bytedance.android.livesdk.feed.feed.FeedDataKey r5 = r1.LIZ()
                L24:
                    int r1 = r11.length
                    r0 = 1
                    if (r1 <= r0) goto L2c
                    r0 = r11[r0]
                    boolean r0 = r0 instanceof io.reactivex.subjects.PublishSubject
                L2c:
                    int r1 = r11.length
                    r0 = 2
                    if (r1 <= r0) goto L54
                    r7 = r11[r0]
                    boolean r0 = r7 instanceof io.reactivex.subjects.PublishSubject
                    if (r0 == 0) goto L54
                    io.reactivex.subjects.PublishSubject r7 = (io.reactivex.subjects.PublishSubject) r7
                L38:
                    int r1 = r11.length
                    r0 = 3
                    if (r1 <= r0) goto L52
                    r8 = r11[r0]
                    boolean r0 = r8 instanceof io.reactivex.subjects.PublishSubject
                    if (r0 == 0) goto L52
                    io.reactivex.subjects.PublishSubject r8 = (io.reactivex.subjects.PublishSubject) r8
                L44:
                    int r1 = r11.length
                    r0 = 4
                    if (r1 <= r0) goto L4c
                    r0 = r11[r0]
                    boolean r0 = r0 instanceof io.reactivex.subjects.PublishSubject
                L4c:
                    X.1EP4 r2 = new X.1EP4
                    r2.<init>(r3, r4, r5, r6, r7, r8)
                    return r2
                L52:
                    r8 = r2
                    goto L44
                L54:
                    r7 = r2
                    goto L38
                L56:
                    r5 = r2
                    goto L24
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0BEY.LIZ(android.view.ViewGroup, java.lang.Object[]):X.0BF6");
            }
        });
        final InterfaceC2284511ENi interfaceC2284511ENi4 = c289080BEp.LIZIZ;
        final C2284171EMa c2284171EMa = c289080BEp.LIZ;
        this.B = new C1ENQ(map, interfaceC2284511ENi4, c2284171EMa) { // from class: X.0BHb
            public final C0BEM G;

            @Override // X.C1ENT
            public final C289740BHd LLLLLILLIL(ViewGroup viewGroup) {
                return new C289740BHd(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d38ff, viewGroup, false));
            }

            @Override // X.C1ENQ
            public final int LLLLLZL(int i) {
                if (i != 1) {
                    if (i != 3) {
                        if (i != 6) {
                            if (i == 10000001) {
                                return R.layout.__res_0x7f0d3b4e;
                            }
                            switch (i) {
                                case 1001:
                                    return R.layout.__res_0x7f0d422e;
                                case 1002:
                                    return R.layout.__res_0x7f0d4230;
                                case 1003:
                                    return R.layout.__res_0x7f0d4231;
                                case 1004:
                                    return R.layout.__res_0x7f0d3cab;
                                default:
                                    return -8888;
                            }
                        }
                        return R.layout.__res_0x7f0d422e;
                    }
                    return R.layout.__res_0x7f0d3ca4;
                }
                if (this.G.OF()) {
                    return R.layout.__res_0x7f0d3ca6;
                }
                return R.layout.__res_0x7f0d3ca5;
            }

            @Override // X.C1ENT
            public final RecyclerView.ViewHolder LLLLLJIL(int i, ViewGroup viewGroup) {
                return super.LLLLLJIL(i, viewGroup);
            }

            {
                this.G = c2284171EMa;
            }
        };
        HashMap map2 = new HashMap();
        map2.put("event_type", "click");
        map2.put("event_belong", "tab_click");
        map2.put("enter_from_merge", this.E);
        C0B3N.LIZLLL("live_enter", map2);
        C286260B3t.LIZ++;
        if (getUserVisibleHint()) {
            HashMap map3 = new HashMap();
            map3.put("page_name", C2284171EMa.class.getName());
            C288240BBj.LJIIZILJ().LIZIZ("ttlive_page", map3);
        }
        this.W.add(RxBus.LIZJ().LIZIZ(C0ZTU.class).subscribe(new AConsumerS136S0100000_49(this, 97)));
    }

    @Override // X.C1EM5, X.AbstractC2284181EMb, X.C04YA, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        String strAl1;
        super.onViewCreated(view, bundle);
        this.f.LIZJ.f4797t.observe(this, new AObserverS239S0100000_6(this, 10));
        this.I = (GridLayoutManager) this.e.getLayoutManager();
        if (this.o.Zk1() != null && !Lists.isEmpty(this.o.Zk1())) {
            this.e.addOnScrollListener(this.K);
            this.z.setTabList(this.o.Zk1());
            this.z.setOnTabClickListener(new C0BFQ() { // from class: X.1EMy
                @Override // X.C0BFQ
                public final void LIZ(C2284211EMe c2284211EMe) {
                    C2284171EMa c2284171EMa = this.LIZ;
                    Integer num = c2284171EMa.f4791J;
                    if (num != null) {
                        c2284171EMa.k.k.LIZJ(num.intValue());
                        c2284171EMa.OV(c2284211EMe);
                    }
                }
            });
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
        C2284471ENe c2284471ENe = this.M;
        if (c2284471ENe != null) {
            c2284471ENe.f.observe(this, new AObserverS275S0100000_49(this, 18));
        }
    }
}
