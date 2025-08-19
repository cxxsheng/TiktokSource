package X;

import Y.ACListenerS261S0200000_42;
import Y.ACListenerS40S0200000_28;
import Y.ACListenerS562S0100000_42;
import Y.ACListenerS79S0100000_42;
import Y.AObjectS24S0210000_42;
import Y.AObjectS331S0100000_42;
import Y.ASListenerS30S0100000_42;
import android.app.Activity;
import android.content.Context;
import android.location.LocationManager;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.common.MobClick;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.location.LocationCallback;
import com.ss.android.ugc.aweme.location.LocationException;
import com.ss.android.ugc.aweme.location.LocationResult;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.model.SearchPOI;
import com.ss.android.ugc.aweme.poi.search.utils.PoiSearchDialogParams;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16Ji, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20796316Ji extends FrameLayout implements C0XH9<PoiStruct>, InterfaceC1512505pI, InterfaceC20797916Jy, ByteXGenericLifecycleObserver {
    public boolean A;
    public RecyclerView a;
    public C1334210kiO b;
    public C161Q c;
    public C08NB d;
    public DmtStatusView e;
    public LinearLayout f;
    public C20797116Jq g;
    public C20796616Jl h;
    public final PoiSearchDialogParams i;
    public boolean j;
    public String k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public final int f4280m;
    public String n;
    public SearchPOI o;
    public InterfaceC20797816Jx p;
    public boolean q;
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public C20796716Jm f4281t;
    public int u;
    public boolean v;
    public boolean w;
    public boolean x;
    public final InterfaceC20795916Je y;
    public InterfaceC20796216Jh z;

    public int getPageType() {
        return 0;
    }

    @Override // X.C0XH9
    public final void onLoadLatestResult(List<PoiStruct> list, boolean z) {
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

    public DmtStatusView getStatusView() {
        return this.e;
    }

    @Override // X.C0XH9
    public final void showLoadMoreLoading() {
        this.b.showLoadMoreLoading();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String getLogId() {
        return ((C20796616Jl) this.g.getModel()).a;
    }

    public final boolean LJFF() {
        LocationManager locationManager = (LocationManager) getContext().getSystemService("location");
        if (!locationManager.isProviderEnabled("gps") && !locationManager.isProviderEnabled("network")) {
            return false;
        }
        return true;
    }

    public String getPoiSearchRegionType() {
        int i = this.f4280m;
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
        C20797116Jq c20797116Jq = this.g;
        if (c20797116Jq != null) {
            c20797116Jq.sendRequest(4);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Object context = getContext();
        if (context instanceof LifecycleOwner) {
            C893080Ytz.LIZJ((LifecycleOwner) context, true).getLifecycle().addObserver(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        Object context = getContext();
        if (context instanceof LifecycleOwner) {
            C893080Ytz.LIZJ((LifecycleOwner) context, true).getLifecycle().removeObserver(this);
        }
        super.onDetachedFromWindow();
    }

    @Override // X.C0XH9
    public final void showLoading() {
        this.a.setVisibility(4);
        this.f.setVisibility(8);
        this.e.showLoading();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    private void onResume() {
        LocationResult locationFromCache;
        if (!this.w && !this.j && LJFF() && (locationFromCache = SimpleLocationHelper.Companion.getINSTANCE().getLocationFromCache(TokenCert.with("bpea-publish_poi_anchor_get_accuracy_from_cache_onresume"))) != null) {
            LJIILIIL(locationFromCache);
            if (this.x) {
                LJIIL();
            }
        }
    }

    public final boolean LIZJ() {
        C20796616Jl c20796616Jl;
        if (this.f4281t == null || (c20796616Jl = this.h) == null || c20796616Jl.getData() == null || TextUtils.isEmpty(this.h.getData().n)) {
            return true;
        }
        return TextUtils.equals(this.h.getData().n, this.n);
    }

    public final void LJIIJ() {
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder.addValuePair("service", "search_location");
        eventJsonBuilderNewBuilder.addValuePair("errorDesc", "no available locations near by");
        eventJsonBuilderNewBuilder.addValuePair("action", this.n);
        eventJsonBuilderNewBuilder.addValuePair("longitude", this.k);
        eventJsonBuilderNewBuilder.addValuePair("latitude", this.l);
        eventJsonBuilderNewBuilder.addValuePair("type", String.valueOf(this.f4280m));
        C1271630j5S.monitorCommonLog("location_log", "", eventJsonBuilderNewBuilder.build());
    }

    private int getLocationAccuracy() {
        LocationResult locationFromCache = SimpleLocationHelper.Companion.getINSTANCE().getLocationFromCache(TokenCert.with("bpea-publish_poi_anchor_get_accuracy_from_cache"));
        if (locationFromCache == null) {
            return 0;
        }
        float accuracy = locationFromCache.getAccuracy();
        if (accuracy > 5000.0f) {
            return 0;
        }
        if (accuracy > 1000.0f) {
            return 1;
        }
        if (accuracy > 100.0f) {
            return 2;
        }
        if (accuracy > 15.0f) {
            return 3;
        }
        if (accuracy > 5.0f) {
            return 4;
        }
        return 5;
    }

    public final void LJIIL() {
        String candidateLoc;
        this.x = true;
        C20796816Jn c20796816Jn = new C20796816Jn();
        c20796816Jn.LIZ = this.n;
        c20796816Jn.LIZIZ = this.l;
        c20796816Jn.LIZJ = this.k;
        c20796816Jn.LIZLLL = this.f4280m;
        if (TextUtils.isEmpty(this.i.getCandidateLoc())) {
            candidateLoc = "";
        } else {
            candidateLoc = this.i.getCandidateLoc();
        }
        c20796816Jn.LJ = candidateLoc;
        c20796816Jn.LJFF = this.i.getAwemeId();
        c20796816Jn.LJIIIIZZ = this.i.getTopIdsByVideo();
        c20796816Jn.LJIIIZ = this.i.getHashtags();
        c20796816Jn.LJIIJ = this.i.getCreationId();
        c20796816Jn.LJIIJJI = this.i.getShootWay();
        String lastSelectPoiId = this.i.getLastSelectPoiId();
        Intrinsics.checkNotNullParameter(lastSelectPoiId, "lastSelectPoiId");
        c20796816Jn.LJIILJJIL = lastSelectPoiId;
        c20796816Jn.LJIIL = getPageType();
        c20796816Jn.LJIILIIL = this.w;
        if (this.f4281t != null) {
            this.r = true;
            c20796816Jn.LJII = true;
        }
        this.g.sendRequest(1, c20796816Jn.LIZ());
        InterfaceC20796216Jh interfaceC20796216Jh = this.z;
        if (interfaceC20796216Jh != null) {
            interfaceC20796216Jh.LJIILL(this.f4280m);
        }
        ServiceManagerExt.loadPlugin("m.l.plugin.tools_plugin").then(new AObjectS331S0100000_42(this, 12));
    }

    @Override // X.C0XH9
    public final void showLoadEmpty() {
        if (!LIZJ()) {
            return;
        }
        InterfaceC20796216Jh interfaceC20796216Jh = this.z;
        if (interfaceC20796216Jh != null) {
            interfaceC20796216Jh.LJFF(this.f4280m);
            this.z.LJIJ(this.f4280m);
        }
        if (this.b.isShowFooter()) {
            this.b.setShowFooter(false);
            this.b.notifyDataSetChanged();
            this.b.LLLLLLLLLL();
        }
        this.a.setVisibility(4);
        SearchPOI data = this.h.getData();
        if (data != null && data.LJLJJI() != null && data.LJJZZI() && !this.w) {
            EventMapBuilder eventMapBuilder = new EventMapBuilder();
            eventMapBuilder.appendParam("enter_from", "poi_choose_page");
            C1002310c54.LIZJ("more_info_show", eventMapBuilder.builder());
            this.f.setVisibility(0);
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.f, R.id.t_a_res_0x7f0a84c9)).setText(data.LJLJJI().LIZIZ());
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.f, R.id.t_b_res_0x7f0a84ca);
            textView.setText(data.LJLJJI().LIZ());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS40S0200000_28(this, data, 31));
        } else {
            this.f.setVisibility(8);
        }
        this.e.showEmpty();
        LJIIJ();
        ServiceManagerExt.loadPlugin("m.l.plugin.tools_plugin").then(new AObjectS24S0210000_42(this, null, false, 0));
        if (this.w) {
            LJIIIZ(false);
        }
        LJI(false);
    }

    public void setFmpEventListener(InterfaceC20796216Jh interfaceC20796216Jh) {
        this.z = interfaceC20796216Jh;
    }

    public void setHideImmListener(InterfaceC20797816Jx interfaceC20797816Jx) {
        this.p = interfaceC20797816Jx;
    }

    public void setIsTagSearchMode(boolean z) {
        this.w = z;
    }

    public void setOnItemClickListener(C08NB c08nb) {
        this.d = c08nb;
    }

    @Override // X.C0XH9
    public final void showLoadMoreError(Exception exc) {
        this.b.showLoadMoreError();
    }

    public void setNotShowNoMyLocationInner(boolean z) {
        C1334210kiO c1334210kiO = this.b;
        if (c1334210kiO instanceof C161P) {
            c1334210kiO.E = z;
        }
    }

    public void setPoiActivityTitleInner(String str) {
        C1334210kiO c1334210kiO = this.b;
        if (c1334210kiO instanceof C161P) {
            c1334210kiO.B = str;
        }
    }

    public static void LJII(String str) {
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", "poi_choose_page");
        eventMapBuilder.appendParam("event_type", str);
        C1002310c54.LIZJ("open_gps_guide", eventMapBuilder.builder());
    }

    public final void LJIIIZ(boolean z) {
        C16JU c16ju = new C16JU(6);
        c16ju.LIZLLL = this.h.getData().n;
        c16ju.LIZJ = z;
        EventBusWrapper.post(c16ju);
    }

    public final void LJIILIIL(LocationResult locationResult) {
        this.j = locationResult.isValid();
        String[] strArrLIZ = C160L.LIZ(locationResult);
        if (strArrLIZ != null) {
            this.l = strArrLIZ[0];
            this.k = strArrLIZ[1];
        }
    }

    public final DmtDefaultStatus LIZLLL(String str) {
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getContext());
        builder.title(R.string.__res_0x7f11b48d);
        builder.LIZJ(str);
        builder.button(ButtonStyle.BORDER, R.string.__res_0x7f11b495, new ACListenerS79S0100000_42(this, 89));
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.sea.loc2.PoiLocationSearchLayout", "com_ss_android_ugc_aweme_poi_search_location_PoiLocationSearchLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJI(boolean z) {
        if (this.A && this.i.isFromNewLive()) {
            this.A = false;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("anchor_id", this.i.getLiveMobParams().get("anchor_id"));
            eventMapBuilderNewBuilder.appendParam("room_id", this.i.getLiveMobParams().get("room_id"));
            eventMapBuilderNewBuilder.appendParam("live_status", this.i.getLiveMobParams().get("live_status"));
            eventMapBuilderNewBuilder.appendParamIfNotNull("enter_from", this.i.getLiveMobParams().get("enter_from"));
            eventMapBuilderNewBuilder.appendParam("is_poi_show", z ? 1 : 0);
            C1002310c54.LIZJ("livesdk_anchor_poi_search_show", eventMapBuilderNewBuilder.builder());
        }
    }

    public final void LJIIIIZZ(int i) {
        String str;
        boolean zIsEmpty = TextUtils.isEmpty(this.n);
        C20796616Jl c20796616Jl = this.h;
        if (c20796616Jl != null && c20796616Jl.getData() != null) {
            zIsEmpty = TextUtils.isEmpty(this.h.getData().n);
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "video_post_page");
        eventMapBuilderNewBuilder.appendParam("page_order", i);
        if (zIsEmpty) {
            str = "default_search_poi";
        } else {
            str = "search_poi";
        }
        eventMapBuilderNewBuilder.appendParam("enter_method", str);
        C1903760zX1.LIZIZ("search_poi_show", eventMapBuilderNewBuilder.builder());
    }

    public static /* synthetic */ void LIZIZ(C20796316Ji c20796316Ji) {
        Map<Object, Object> dataMapForEditActivity;
        String str;
        c20796316Ji.getClass();
        IExternalService iExternalService = (IExternalService) com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt.getOrNull(IExternalService.class);
        String str2 = null;
        if (iExternalService != null) {
            dataMapForEditActivity = iExternalService.infoService().getDataMapForEditActivity(c20796316Ji.getContext());
        } else {
            dataMapForEditActivity = null;
        }
        if (dataMapForEditActivity != null) {
            str2 = (String) dataMapForEditActivity.get("enter_from");
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (TextUtils.isEmpty(str2)) {
            MobClick mobClick = new MobClick();
            String str3 = "video_publish_page";
            mobClick.setLabelName("video_publish_page");
            mobClick.setEventName("search_poi");
            C1289540jYL c1289540jYL = new C1289540jYL();
            c1289540jYL.LIZIZ("key_word", c20796316Ji.n);
            mobClick.setJsonObject(c1289540jYL.LIZJ());
            MobClickHelper.onEvent(mobClick);
            if (c20796316Ji.i.isFromLive() || c20796316Ji.i.isFromNewLive()) {
                if (c20796316Ji.i.isInRoom()) {
                    str3 = "live_take_detail";
                } else {
                    str3 = "live_take_entrance";
                }
            }
            eventMapBuilderNewBuilder.appendParam("enter_from", str3);
        } else {
            eventMapBuilderNewBuilder.appendParam("enter_from", str2);
        }
        eventMapBuilderNewBuilder.appendParam("publish_type", "add_location");
        if (!TextUtils.isEmpty(c20796316Ji.n)) {
            str = "search_poi";
        } else {
            str = "default_search_poi";
        }
        eventMapBuilderNewBuilder.appendParam("enter_method", str);
        eventMapBuilderNewBuilder.appendParam("key_word", c20796316Ji.n);
        eventMapBuilderNewBuilder.appendParam("has_gps", Boolean.valueOf(c20796316Ji.j));
        eventMapBuilderNewBuilder.appendParam("location_accuracy", c20796316Ji.getLocationAccuracy());
        eventMapBuilderNewBuilder.appendParam("search_region_type", c20796316Ji.getPoiSearchRegionType());
        PoiSearchDialogParams poiSearchDialogParams = c20796316Ji.i;
        if (poiSearchDialogParams != null) {
            eventMapBuilderNewBuilder.appendParam("creation_id", poiSearchDialogParams.getCreationId());
        }
        C1002310c54.LIZJ("search_poi", eventMapBuilderNewBuilder.builder());
    }

    @Override // X.InterfaceC20797916Jy
    public final void LIZ(String str) {
        String candidateLoc;
        C1334210kiO c1334210kiO = this.b;
        if (c1334210kiO instanceof InterfaceC1327750kXy) {
            c1334210kiO.setKeyword(str);
        }
        this.n = str;
        InterfaceC20796216Jh interfaceC20796216Jh = this.z;
        if (interfaceC20796216Jh != null) {
            interfaceC20796216Jh.LJIILL(this.f4280m);
        }
        ServiceManagerExt.loadPlugin("m.l.plugin.tools_plugin").then(new AObjectS331S0100000_42(this, 12));
        C20796816Jn c20796816Jn = new C20796816Jn();
        c20796816Jn.LIZ = str;
        c20796816Jn.LIZIZ = this.l;
        c20796816Jn.LIZJ = this.k;
        c20796816Jn.LIZLLL = this.f4280m;
        if (TextUtils.isEmpty(this.i.getCandidateLoc())) {
            candidateLoc = "";
        } else {
            candidateLoc = this.i.getCandidateLoc();
        }
        c20796816Jn.LJ = candidateLoc;
        c20796816Jn.LJFF = this.i.getAwemeId();
        c20796816Jn.LJIIIIZZ = this.i.getTopIdsByVideo();
        c20796816Jn.LJIIIZ = this.i.getHashtags();
        c20796816Jn.LJIIJJI = this.i.getShootWay();
        String lastSelectPoiId = this.i.getLastSelectPoiId();
        Intrinsics.checkNotNullParameter(lastSelectPoiId, "lastSelectPoiId");
        c20796816Jn.LJIILJJIL = lastSelectPoiId;
        c20796816Jn.LJIIL = getPageType();
        c20796816Jn.LJIILIIL = this.w;
        if (this.f4281t != null) {
            this.r = true;
            c20796816Jn.LJI = true;
        }
        this.s = true;
        C20797116Jq c20797116Jq = this.g;
        if (c20797116Jq != null) {
            c20797116Jq.sendRequest(1, c20796816Jn.LIZ());
        }
    }

    @Override // X.C0XH9
    public final void showLoadError(Exception exc) {
        if (this.r) {
            this.r = false;
            return;
        }
        InterfaceC20796216Jh interfaceC20796216Jh = this.z;
        if (interfaceC20796216Jh != null) {
            interfaceC20796216Jh.LJFF(this.f4280m);
            this.z.LJIJ(this.f4280m);
        }
        this.a.setVisibility(4);
        if (this.b.isShowFooter()) {
            this.b.setShowFooter(false);
            this.b.notifyDataSetChanged();
        }
        if (exc instanceof ApiServerException) {
            DmtStatusView dmtStatusView = this.e;
            DmtStatusView.Builder builderNewBuilder = dmtStatusView.newBuilder();
            builderNewBuilder.setErrorViewStatus(LIZLLL(((ApiServerException) exc).getErrorMsg()));
            dmtStatusView.setBuilder(builderNewBuilder);
            for (int i = 0; i < this.e.getChildCount(); i++) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.e, i), new ACListenerS79S0100000_42(this, 88));
            }
        }
        this.e.showError();
        this.f.setVisibility(8);
        ServiceManagerExt.loadPlugin("m.l.plugin.tools_plugin").then(new AObjectS24S0210000_42(this, null, false, 0));
        LJIIJ();
        LJI(true);
    }

    public final void LJ(Cert cert, Cert cert2) {
        LocationCallback locationCallback = new LocationCallback(this) { // from class: X.16Js
            public final WeakReference<C20796316Ji> a;

            @Override // com.ss.android.ugc.aweme.location.LocationCallback
            public final void onLocationError(LocationException locationException) {
            }

            {
                this.a = new WeakReference<>(this);
            }

            @Override // com.ss.android.ugc.aweme.location.LocationCallback
            public final void onLocationSuccess(LocationResult locationResult) {
                WeakReference<C20796316Ji> weakReference = this.a;
                if (weakReference != null && weakReference.get() != null) {
                    C20796316Ji c20796316Ji = this.a.get();
                    if (locationResult != null) {
                        c20796316Ji.LJIILIIL(locationResult);
                        c20796316Ji.LJIIL();
                    } else {
                        c20796316Ji.getClass();
                    }
                }
            }
        };
        SimpleLocationHelper.Companion companion = SimpleLocationHelper.Companion;
        companion.getINSTANCE().tryToLocate(cert, locationCallback);
        LocationResult locationFromCache = companion.getINSTANCE().getLocationFromCache(cert2);
        if (locationFromCache != null) {
            LJIILIIL(locationFromCache);
        }
        LJIIL();
        if (!this.j && !LJFF()) {
            Context context = getContext();
            if (context instanceof Activity) {
                Activity activity = (Activity) context;
                DmtDialog.Builder builder = new DmtDialog.Builder(activity);
                builder.setIcon(R.drawable.__res_0x7f0815f7);
                builder.setTitle(R.string.__res_0x7f11545f);
                builder.setMessage(R.string.__res_0x7f1169e3);
                builder.setPositiveButton(R.string.__res_0x7f1169e2, new ACListenerS261S0200000_42(activity, this, 7));
                builder.setNegativeButton(R.string.__res_0x7f1169b2, new ACListenerS562S0100000_42(this, 20));
                builder.create().showDmtDialog();
                LJII("show");
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [T, com.ss.android.ugc.aweme.poi.model.SearchPOI] */
    public final void LJIIJJI(String str, boolean z) {
        ?? r1;
        C20796716Jm c20796716Jm = this.f4281t;
        if (c20796716Jm != null) {
            synchronized (c20796716Jm.LIZJ) {
                ((ArrayList) c20796716Jm.LIZJ).clear();
            }
        }
        C1334210kiO c1334210kiO = this.b;
        if (c1334210kiO instanceof InterfaceC1327750kXy) {
            c1334210kiO.setKeyword(str);
        }
        if (!z && TextUtils.isEmpty(str) && (r1 = this.o) != 0) {
            C20796616Jl c20796616Jl = this.h;
            c20796616Jl.mData = r1;
            c20796616Jl.b = str;
            this.n = "";
            onRefreshResult(r1.getPoiList(), this.o.isHasMore());
            return;
        }
        if (!TextUtils.isEmpty(str) && TextUtils.equals(this.n, str) && !this.e.isShowingError() && !this.s && !this.i.isFromNewLive()) {
            return;
        }
        this.n = str;
        if (StringUtils.isEmpty(this.k) || StringUtils.isEmpty(this.l)) {
            if (!this.q) {
                this.q = true;
                if (!SimpleLocationHelper.isLocationPermissionsGranted()) {
                    SimpleLocationHelper.Companion.getINSTANCE().requestLocationPermissionWithCertification((Activity) getContext(), TokenCert.with("bpea-publish_video_publish_poi_anchor_request_permission"), new C0L2B() { // from class: X.16Jt
                        @Override // X.C0L2B
                        public final void onPermissionDenied() {
                            this.LIZ.LJIIL();
                        }

                        @Override // X.C0L2B
                        public final void onPermissionGranted() {
                            this.LIZ.LJ(TokenCert.with("bpea-publish_poi_anchor_recommend_poi_getlocation_update_request_permission"), TokenCert.with("bpea-publish_poi_anchor_recomment_poi_getlocation_from_cache"));
                        }
                    });
                } else {
                    LJ(TokenCert.with("bpea-publish_poi_anchor_recommend_poi_getlocation_update_has_permission"), TokenCert.with("bpea-publish_poi_anchor_recomment_poi_getlocation_from_cache_has_permission"));
                }
            }
            if (!z) {
                return;
            }
        }
        this.s = false;
        LJIIL();
    }

    @Override // X.C0XH9
    public final void onLoadMoreResult(List<PoiStruct> list, boolean z) {
        if (list != null && !list.isEmpty() && z) {
            this.b.resetLoadMoreState();
        } else {
            SearchPOI data = this.h.getData();
            if (data != null && data.LJJZZI()) {
                C1334220kiP c1334220kiPLJLJJI = data.LJLJJI();
                if (this.i.isFromHalfScreenPanel() && c1334220kiPLJLJJI != null && !TextUtils.isEmpty(c1334220kiPLJLJJI.LIZIZ())) {
                    data.LJLLJ(new C1334220kiP(c1334220kiPLJLJJI.LIZJ(), "暂时没有更多了", c1334220kiPLJLJJI.LIZ()));
                }
                this.b.LLLLZIL(data);
            } else {
                this.b.LLLLLLLLLL();
            }
        }
        if (TextUtils.isEmpty(this.n)) {
            this.o = SearchPOI.LJJLIIIJLJLI(this.h.getData());
        }
        this.b.LLLLZI(list);
        LJIIIIZZ(this.h.getData().getPage() - 2);
        if (this.w) {
            LJIIIZ(true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0XH9
    public final void onRefreshResult(List<PoiStruct> list, boolean z) {
        SearchPOI searchPOI;
        List<PoiStruct> listLJJLJ;
        if (!LIZJ()) {
            return;
        }
        InterfaceC20796216Jh interfaceC20796216Jh = this.z;
        if (interfaceC20796216Jh != null) {
            interfaceC20796216Jh.LJFF(this.f4280m);
            this.z.LJIJ(this.f4280m);
        }
        this.b.setShowFooter(true);
        C1334210kiO c1334210kiO = this.b;
        if (c1334210kiO instanceof C161P) {
            C20796616Jl c20796616Jl = this.h;
            c1334210kiO.C = c20796616Jl.d;
            c1334210kiO.A = c20796616Jl.getData().LJLJLJ();
        }
        if (!z) {
            SearchPOI data = this.h.getData();
            if (data != null && data.LJJZZI() && !this.w) {
                this.b.LLLLZIL(data);
            } else {
                this.b.LLLLLLLLLL();
            }
        } else {
            this.b.resetLoadMoreState();
        }
        C20796616Jl c20796616Jl2 = this.h;
        if (c20796616Jl2 != null) {
            C1334210kiO c1334210kiO2 = this.b;
            T t2 = c20796616Jl2.mData;
            if (t2 == 0) {
                listLJJLJ = null;
            } else {
                listLJJLJ = ((SearchPOI) t2).LJJLJ();
            }
            c1334210kiO2.LJJJIL(listLJJLJ);
        }
        if (TextUtils.isEmpty(this.n)) {
            if (this.o != null) {
                InterfaceC20797816Jx interfaceC20797816Jx = this.p;
                if (interfaceC20797816Jx != null) {
                    interfaceC20797816Jx.LJIIIZ();
                }
                this.a.scrollToPosition(0);
            }
            this.o = SearchPOI.LJJLIIIJLJLI(this.h.getData());
        }
        InterfaceC20795916Je interfaceC20795916Je = this.y;
        if (interfaceC20795916Je != null && (searchPOI = this.o) != null) {
            interfaceC20795916Je.LJIIL(searchPOI.LJLIL());
            this.y.LJIILIIL(this.o.LJJZ());
            this.y.LJIIJ(this.o.LJLJJL());
            this.y.LJII(this.o.LJLJJLL());
        }
        this.b.setData(list);
        this.a.setVisibility(0);
        this.e.reset();
        this.f.setVisibility(8);
        ServiceManagerExt.loadPlugin("m.l.plugin.tools_plugin").then(new AObjectS24S0210000_42(this, list, true, 0));
        C20796716Jm c20796716Jm = this.f4281t;
        if (c20796716Jm != null) {
            c20796716Jm.LIZ();
        }
        Iterator<PoiStruct> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            } else if (it.next().getWithRecommendTag() == 1) {
                this.v = true;
                break;
            }
        }
        LJIIIIZZ(0);
        if (this.v) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "poi_choose_page");
            C1002310c54.LIZJ("show_guess_poi", eventMapBuilderNewBuilder.builder());
        }
        if (this.w) {
            LJIIIZ(true);
        }
        LJI(true);
    }

    public C20796316Ji(Context context, PoiSearchDialogParams poiSearchDialogParams, int i, InterfaceC20795916Je interfaceC20795916Je) throws Throwable {
        super(context, null, 0);
        this.n = "";
        this.u = -1;
        this.A = true;
        this.i = poiSearchDialogParams;
        this.f4280m = i;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d28fd, this, true);
        this.a = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.t_h_res_0x7f0a84d0);
        this.e = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.uje);
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
        builderCreateDefaultBuilder.setErrorViewStatus(LIZLLL(getContext().getString(R.string.__res_0x7f11b489)));
        if (!poiSearchDialogParams.isFromNewLive() && !poiSearchDialogParams.isFromHalfScreenPanel()) {
            ACListenerS79S0100000_42 aCListenerS79S0100000_42 = new ACListenerS79S0100000_42(this, 90);
            builderCreateDefaultBuilder.getClass();
            DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(builderCreateDefaultBuilder.LIZ);
            builder.title(R.string.__res_0x7f11b499);
            builder.desc(R.string.__res_0x7f11b49a);
            builderCreateDefaultBuilder.setEmptyViewStatus(builder.build());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(builderCreateDefaultBuilder.LIZJ, aCListenerS79S0100000_42);
        } else {
            builderCreateDefaultBuilder.setEmptyView(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d29cd, null, false));
        }
        this.e.setBuilder(builderCreateDefaultBuilder);
        LinearLayout linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.t9__res_0x7f0a84c7);
        this.f = linearLayout;
        linearLayout.setVisibility(8);
        C1334210kiO c1334210kiO = new C1334210kiO(getContext(), poiSearchDialogParams.getCurPoiForSimpleSteps(), poiSearchDialogParams.isSimpleStepMode(), poiSearchDialogParams.isTagSearchMode());
        this.b = c1334210kiO;
        String poiSearchRegionType = getPoiSearchRegionType();
        c1334210kiO.F = i;
        c1334210kiO.G = poiSearchRegionType;
        this.b.H = poiSearchDialogParams.getCreationId();
        C1334210kiO c1334210kiO2 = this.b;
        String lastSelectPoiId = poiSearchDialogParams.getLastSelectPoiId();
        boolean zIsFromNewLive = poiSearchDialogParams.isFromNewLive();
        boolean zIsFromLiveSwitch = poiSearchDialogParams.isFromLiveSwitch();
        Map<String, String> liveMobParams = poiSearchDialogParams.getLiveMobParams();
        c1334210kiO2.f4227O = lastSelectPoiId;
        c1334210kiO2.L = zIsFromNewLive;
        c1334210kiO2.M = zIsFromLiveSwitch;
        c1334210kiO2.N = liveMobParams;
        this.b.P = poiSearchDialogParams.isFromHalfScreenPanel();
        this.a.setLayoutManager(new WrapLinearLayoutManager(getContext()));
        C1334210kiO c1334210kiO3 = this.b;
        c1334210kiO3.o = this;
        c1334210kiO3.T = this;
        c1334210kiO3.LLLLLLLLLL();
        this.b.setShowFooter(true);
        C1334210kiO c1334210kiO4 = this.b;
        c1334210kiO4.x = this.c;
        c1334210kiO4.y = new C08NB() { // from class: X.16Jv
            @Override // X.C08NB
            public final void LJIIIIZZ(PoiStruct poiStruct) {
                C08NB c08nb = this.a.d;
                if (c08nb != null) {
                    c08nb.LJIIIIZZ(poiStruct);
                }
            }

            @Override // X.C08NB
            public final void LJIIJJI(int i2, PoiStruct poiStruct) {
                C08NB c08nb = this.a.d;
                if (c08nb != null) {
                    c08nb.LJIIJJI(i2, poiStruct);
                }
            }
        };
        this.a.setAdapter(c1334210kiO4);
        this.a.addOnScrollListener(new ASListenerS30S0100000_42(this, 18));
        this.g = new C20797116Jq();
        this.h = new C20796616Jl();
        this.g.LJJ(this);
        this.g.bindModel(this.h);
        this.e.showLoading();
        this.f4281t = new C20796716Jm(this.g, this);
        this.y = interfaceC20795916Je;
    }
}
