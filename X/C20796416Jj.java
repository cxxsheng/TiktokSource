package X;

import Y.ACListenerS79S0100000_42;
import Y.AObjectS24S0210000_42;
import Y.AObjectS331S0100000_42;
import Y.ASListenerS30S0100000_42;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.location.LocationCallback;
import com.ss.android.ugc.aweme.location.LocationException;
import com.ss.android.ugc.aweme.location.LocationResult;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.model.SearchPOI;
import com.ss.android.ugc.aweme.poi.model.feed.PoiCpsSignModalStruct;
import com.ss.android.ugc.aweme.poi.search.utils.PoiSearchDialogParams;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16Jj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20796416Jj extends FrameLayout implements C0XH9<PoiStruct>, InterfaceC1512505pI, InterfaceC20797916Jy, ByteXGenericLifecycleObserver {
    public boolean a;
    public RecyclerView b;
    public C161S c;
    public DmtStatusView d;
    public C161Q e;
    public C20797116Jq f;
    public C20796616Jl g;
    public final PoiSearchDialogParams h;
    public String i;
    public String j;
    public String k;
    public final int l;

    /* renamed from: m, reason: collision with root package name */
    public SearchPOI f4282m;
    public InterfaceC20797816Jx n;
    public C08NB o;
    public boolean p;
    public boolean q;
    public C20796716Jm r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final InterfaceC20795916Je f4283t;
    public InterfaceC20796216Jh u;

    public int getPageType() {
        return 1;
    }

    @Override // X.C0XH9
    public final void onLoadLatestResult(List<PoiStruct> list, boolean z) {
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void onResume() {
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        }
    }

    @Override // X.C0XH9
    public final void showLoadLatestError(Exception exc) {
    }

    @Override // X.C0XH9
    public final void showLoadLatestLoading() {
    }

    @Override // X.C0XH9
    public final void showLoadMoreLoading() {
        this.c.showLoadMoreLoading();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String getLogId() {
        return ((C20796616Jl) this.f.getModel()).a;
    }

    @Override // X.C0XH9
    public final void showLoading() {
        this.b.setVisibility(4);
        this.d.showLoading();
    }

    public String getPoiSearchRegionType() {
        int i = this.l;
        if (i != 2) {
            if (i != 3) {
                if (i != 4) {
                    return "local";
                }
                return "domestic";
            }
            return "oversea";
        }
        return "domestic";
    }

    @Override // X.InterfaceC1512505pI
    public final void loadMore() {
        C20797116Jq c20797116Jq = this.f;
        if (c20797116Jq != null) {
            c20797116Jq.sendRequest(4);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Object context = getContext();
        if (context instanceof LifecycleOwner) {
            ((LifecycleOwner) context).getLifecycle().addObserver(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        Object context = getContext();
        if (context instanceof LifecycleOwner) {
            ((LifecycleOwner) context).getLifecycle().removeObserver(this);
        }
        super.onDetachedFromWindow();
    }

    public final boolean LIZIZ() {
        C20796616Jl c20796616Jl;
        if (this.r == null || (c20796616Jl = this.g) == null || c20796616Jl.getData() == null || TextUtils.isEmpty(this.g.getData().n)) {
            return true;
        }
        return TextUtils.equals(this.g.getData().n, this.k);
    }

    public final void LIZLLL() {
        C20796616Jl c20796616Jl;
        if (this.a && (c20796616Jl = this.g) != null) {
            PoiCpsSignModalStruct poiCpsSignModalStruct = c20796616Jl.f;
            Context context = getContext();
            if (poiCpsSignModalStruct != null && context != null && poiCpsSignModalStruct.getPop() > 0) {
                SmartRouter.buildRoute(context, poiCpsSignModalStruct.getUrl()).open();
                this.a = false;
            }
        }
    }

    @Override // X.C0XH9
    public final void showLoadEmpty() {
        if (!LIZIZ()) {
            return;
        }
        InterfaceC20796216Jh interfaceC20796216Jh = this.u;
        if (interfaceC20796216Jh != null) {
            interfaceC20796216Jh.LJFF(this.l);
            this.u.LJIJ(this.l);
        }
        if (this.c.isShowFooter()) {
            this.c.setShowFooter(false);
            this.c.notifyDataSetChanged();
            this.c.LLLLLLLLLL();
        }
        this.b.setVisibility(4);
        this.d.showEmpty();
        LIZLLL();
        ServiceManagerExt.loadPlugin("m.l.plugin.tools_plugin").then(new AObjectS24S0210000_42(this, null, false, 1));
    }

    public final void LJFF() {
        String candidateLoc;
        C20796816Jn c20796816Jn = new C20796816Jn();
        c20796816Jn.LIZ = this.k;
        c20796816Jn.LIZIZ = this.j;
        c20796816Jn.LIZJ = this.i;
        c20796816Jn.LIZLLL = this.l;
        if (TextUtils.isEmpty(this.h.getCandidateLoc())) {
            candidateLoc = "";
        } else {
            candidateLoc = this.h.getCandidateLoc();
        }
        c20796816Jn.LJ = candidateLoc;
        c20796816Jn.LJFF = this.h.getAwemeId();
        c20796816Jn.LJIIIIZZ = this.h.getTopIdsByVideo();
        c20796816Jn.LJIIIZ = this.h.getHashtags();
        c20796816Jn.LJIIJ = this.h.getCreationId();
        c20796816Jn.LJIIJJI = this.h.getShootWay();
        c20796816Jn.LJIIL = getPageType();
        if (this.r != null) {
            this.p = true;
            c20796816Jn.LJII = true;
        }
        this.f.sendRequest(1, c20796816Jn.LIZ());
        InterfaceC20796216Jh interfaceC20796216Jh = this.u;
        if (interfaceC20796216Jh != null) {
            interfaceC20796216Jh.LJIILL(this.l);
        }
        ServiceManagerExt.loadPlugin("m.l.plugin.tools_plugin").then(new AObjectS331S0100000_42(this, 14));
    }

    public void setFmpEventListener(InterfaceC20796216Jh interfaceC20796216Jh) {
        this.u = interfaceC20796216Jh;
    }

    public void setHideImmListener(InterfaceC20797816Jx interfaceC20797816Jx) {
        this.n = interfaceC20797816Jx;
    }

    public void setOnItemClickListener(C08NB c08nb) {
        this.o = c08nb;
    }

    @Override // X.C0XH9
    public final void showLoadMoreError(Exception exc) {
        this.c.showLoadMoreError();
    }

    public final DmtDefaultStatus LIZJ(String str) {
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getContext());
        builder.title(R.string.__res_0x7f11b48d);
        builder.LIZJ(str);
        builder.button(ButtonStyle.BORDER, R.string.__res_0x7f11b495, new ACListenerS79S0100000_42(this, 92));
        return builder.build();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.sea.sto.PoiStoreSearchLayout", "com_ss_android_ugc_aweme_poi_search_store_PoiStoreSearchLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.C0XH9
    public final void showLoadError(Exception exc) {
        if (this.p) {
            this.p = false;
            return;
        }
        InterfaceC20796216Jh interfaceC20796216Jh = this.u;
        if (interfaceC20796216Jh != null) {
            interfaceC20796216Jh.LJFF(this.l);
            this.u.LJIJ(this.l);
        }
        this.b.setVisibility(4);
        if (this.c.isShowFooter()) {
            this.c.setShowFooter(false);
            this.c.notifyDataSetChanged();
        }
        if (exc instanceof ApiServerException) {
            DmtStatusView dmtStatusView = this.d;
            DmtStatusView.Builder builderNewBuilder = dmtStatusView.newBuilder();
            builderNewBuilder.setErrorViewStatus(LIZJ(((ApiServerException) exc).getErrorMsg()));
            dmtStatusView.setBuilder(builderNewBuilder);
            for (int i = 0; i < this.d.getChildCount(); i++) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.d, i), new ACListenerS79S0100000_42(this, 94));
            }
        }
        this.d.showError();
        ServiceManagerExt.loadPlugin("m.l.plugin.tools_plugin").then(new AObjectS24S0210000_42(this, null, false, 1));
    }

    @Override // X.InterfaceC20797916Jy
    public final void LIZ(String str) {
        String candidateLoc;
        this.c.y = str;
        this.k = str;
        InterfaceC20796216Jh interfaceC20796216Jh = this.u;
        if (interfaceC20796216Jh != null) {
            interfaceC20796216Jh.LJIILL(this.l);
        }
        ServiceManagerExt.loadPlugin("m.l.plugin.tools_plugin").then(new AObjectS331S0100000_42(this, 14));
        C20796816Jn c20796816Jn = new C20796816Jn();
        c20796816Jn.LIZ = str;
        c20796816Jn.LIZIZ = this.j;
        c20796816Jn.LIZJ = this.i;
        c20796816Jn.LIZLLL = this.l;
        if (TextUtils.isEmpty(this.h.getCandidateLoc())) {
            candidateLoc = "";
        } else {
            candidateLoc = this.h.getCandidateLoc();
        }
        c20796816Jn.LJ = candidateLoc;
        c20796816Jn.LJFF = this.h.getAwemeId();
        c20796816Jn.LJIIIIZZ = this.h.getTopIdsByVideo();
        c20796816Jn.LJIIIZ = this.h.getHashtags();
        c20796816Jn.LJIIJJI = this.h.getShootWay();
        c20796816Jn.LJIIL = getPageType();
        if (this.r != null) {
            this.p = true;
            c20796816Jn.LJI = true;
        }
        this.q = true;
        this.f.sendRequest(1, c20796816Jn.LIZ());
    }

    @Override // X.C0XH9
    public final void onLoadMoreResult(List<PoiStruct> list, boolean z) {
        if (list != null && !list.isEmpty() && z) {
            this.c.resetLoadMoreState();
        } else {
            this.c.LLLLLLLLLL();
        }
        if (TextUtils.isEmpty(this.k)) {
            this.f4282m = SearchPOI.LJJLIIIJLJLI(this.g.getData());
        }
        this.c.LLLLZI(list);
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [T, com.ss.android.ugc.aweme.poi.model.SearchPOI] */
    public final void LJ(String str, boolean z) {
        String[] strArrLIZ;
        ?? r1;
        C20796716Jm c20796716Jm = this.r;
        if (c20796716Jm != null) {
            synchronized (c20796716Jm.LIZJ) {
                ((ArrayList) c20796716Jm.LIZJ).clear();
            }
        }
        C161S c161s = this.c;
        if (c161s != null) {
            c161s.y = str;
        }
        if (!z && TextUtils.isEmpty(str) && (r1 = this.f4282m) != 0) {
            C20796616Jl c20796616Jl = this.g;
            c20796616Jl.mData = r1;
            c20796616Jl.b = str;
            this.k = "";
            onRefreshResult(r1.getPoiList(), this.f4282m.isHasMore());
            return;
        }
        if (!TextUtils.isEmpty(str) && TextUtils.equals(this.k, str) && !this.d.isShowingError() && !this.q) {
            return;
        }
        this.k = str;
        if ((StringUtils.isEmpty(this.i) || StringUtils.isEmpty(this.j)) && !this.s) {
            this.s = true;
            TokenCert tokenCertWith = TokenCert.with("bpea-publish_poi_anchor_recommend_store_search_getlocation_update_has_permission");
            TokenCert tokenCertWith2 = TokenCert.with("bpea-publish_poi_anchor_recomment_store_search_getlocation_from_cache_has_permission");
            if (SimpleLocationHelper.isLocationEnabled()) {
                LocationCallback locationCallback = new LocationCallback(this) { // from class: X.16Jp
                    public final WeakReference<C20796416Jj> a;

                    @Override // com.ss.android.ugc.aweme.location.LocationCallback
                    public final void onLocationError(LocationException locationException) {
                    }

                    {
                        this.a = new WeakReference<>(this);
                    }

                    @Override // com.ss.android.ugc.aweme.location.LocationCallback
                    public final void onLocationSuccess(LocationResult locationResult) {
                        WeakReference<C20796416Jj> weakReference = this.a;
                        if (weakReference != null && weakReference.get() != null) {
                            C20796416Jj c20796416Jj = this.a.get();
                            if (locationResult != null) {
                                c20796416Jj.getClass();
                                String[] strArrLIZ2 = C160L.LIZ(locationResult);
                                if (strArrLIZ2 != null) {
                                    c20796416Jj.j = strArrLIZ2[0];
                                    c20796416Jj.i = strArrLIZ2[1];
                                }
                                c20796416Jj.LJFF();
                                return;
                            }
                            c20796416Jj.getClass();
                        }
                    }
                };
                SimpleLocationHelper.Companion companion = SimpleLocationHelper.Companion;
                companion.getINSTANCE().tryToLocate(tokenCertWith, locationCallback);
                LocationResult locationFromCache = companion.getINSTANCE().getLocationFromCache(tokenCertWith2);
                if (locationFromCache != null && (strArrLIZ = C160L.LIZ(locationFromCache)) != null) {
                    this.j = strArrLIZ[0];
                    this.i = strArrLIZ[1];
                }
            }
        }
        this.q = false;
        LJFF();
    }

    @Override // X.C0XH9
    public final void onRefreshResult(List<PoiStruct> list, boolean z) {
        SearchPOI searchPOI;
        if (!LIZIZ()) {
            return;
        }
        InterfaceC20796216Jh interfaceC20796216Jh = this.u;
        if (interfaceC20796216Jh != null) {
            interfaceC20796216Jh.LJFF(this.l);
            this.u.LJIJ(this.l);
        }
        this.c.setShowFooter(true);
        C161S c161s = this.c;
        c161s.z = this.g.e;
        if (!z) {
            c161s.LLLLLLLLLL();
        } else {
            c161s.resetLoadMoreState();
        }
        if (TextUtils.isEmpty(this.k)) {
            if (this.f4282m != null) {
                InterfaceC20797816Jx interfaceC20797816Jx = this.n;
                if (interfaceC20797816Jx != null) {
                    interfaceC20797816Jx.LJIIIZ();
                }
                this.b.scrollToPosition(0);
            }
            this.f4282m = SearchPOI.LJJLIIIJLJLI(this.g.getData());
        }
        InterfaceC20795916Je interfaceC20795916Je = this.f4283t;
        if (interfaceC20795916Je != null && (searchPOI = this.f4282m) != null) {
            interfaceC20795916Je.LJIIL(searchPOI.LJLIL());
            this.f4283t.LJIILIIL(this.f4282m.LJJZ());
            this.f4283t.LJIIJ(this.f4282m.LJLJJL());
            this.f4283t.LJII(this.f4282m.LJLJJLL());
        }
        this.c.setData(list);
        this.b.setVisibility(0);
        this.d.reset();
        ServiceManagerExt.loadPlugin("m.l.plugin.tools_plugin").then(new AObjectS24S0210000_42(this, list, true, 1));
        C20796716Jm c20796716Jm = this.r;
        if (c20796716Jm != null) {
            c20796716Jm.LIZ();
        }
        LIZLLL();
    }

    public C20796416Jj(Context context, PoiSearchDialogParams poiSearchDialogParams, int i, InterfaceC20795916Je interfaceC20795916Je) throws Throwable {
        super(context, null, 0);
        this.a = true;
        this.k = "";
        this.h = poiSearchDialogParams;
        this.l = i;
        this.f4283t = interfaceC20795916Je;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d28fe, this, true);
        this.b = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.t_h_res_0x7f0a84d0);
        DmtStatusView dmtStatusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.uje);
        this.d = dmtStatusView;
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
        ACListenerS79S0100000_42 aCListenerS79S0100000_42 = new ACListenerS79S0100000_42(this, 93);
        builderCreateDefaultBuilder.getClass();
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(builderCreateDefaultBuilder.LIZ);
        builder.title(R.string.__res_0x7f11b499);
        builder.desc(R.string.__res_0x7f11b49a);
        builderCreateDefaultBuilder.setEmptyViewStatus(builder.build());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(builderCreateDefaultBuilder.LIZJ, aCListenerS79S0100000_42);
        builderCreateDefaultBuilder.setErrorViewStatus(LIZJ(getContext().getString(R.string.__res_0x7f11b489)));
        dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        C161S c161s = new C161S(getContext());
        this.c = c161s;
        String searchRegionType = getPoiSearchRegionType();
        Intrinsics.checkNotNullParameter(searchRegionType, "searchRegionType");
        c161s.A = searchRegionType;
        this.c.B = poiSearchDialogParams.getCreationId();
        C161S c161s2 = this.c;
        C161Q c161q = this.e;
        c161s2.D = c161q;
        if (c161q != null) {
            c161q.LIZIZ(c161s2);
        }
        this.c.C = new C08NB() { // from class: X.16Jw
            @Override // X.C08NB
            public final void LJIIIIZZ(PoiStruct poiStruct) {
                C08NB c08nb = this.a.o;
                if (c08nb != null) {
                    c08nb.LJIIIIZZ(poiStruct);
                }
            }

            @Override // X.C08NB
            public final void LJIIJJI(int i2, PoiStruct poiStruct) {
                C08NB c08nb = this.a.o;
                if (c08nb != null) {
                    c08nb.LJIIJJI(i2, poiStruct);
                }
            }
        };
        this.b.setLayoutManager(new WrapLinearLayoutManager(getContext()));
        C161S c161s3 = this.c;
        c161s3.o = this;
        c161s3.LLLLLLLLLL();
        this.c.setShowFooter(true);
        this.b.setAdapter(this.c);
        this.b.addOnScrollListener(new ASListenerS30S0100000_42(this, 20));
        this.f = new C20797116Jq();
        this.g = new C20796616Jl();
        this.f.LJJ(this);
        this.f.bindModel(this.g);
        this.d.showLoading();
        this.r = new C20796716Jm(this.f, this);
    }
}
