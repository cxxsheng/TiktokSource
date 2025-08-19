package X;

import Y.AObjectS0S0400001_42;
import Y.AObjectS166S0100000_29;
import Y.AObjectS179S0100000_42;
import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ad.locallife.FeedAdsLocalLifeMobServiceImpl;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.experiment.ViewLeakFixV3;
import com.ss.android.ugc.aweme.feed.anchor.framework.constant.AnchorAnimationType;
import com.ss.android.ugc.aweme.feed.anchor.framework.service.ChildViewInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.model.poi.ExpandAnchorEvent;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.param.PoiFeedParam;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.poi.anchor.IEvent;
import com.ss.android.ugc.aweme.poi.anchor.v2.poi.FeedPoiAnchorV2$mobGeneralClick$1;
import com.ss.android.ugc.aweme.poi.anchor.v2.poi.FeedPoiAnchorV2$mobGeneralShow$1;
import com.ss.android.ugc.aweme.poi.anchor.v2.poi.PoiAnchorV2;
import com.ss.android.ugc.aweme.poi.anchor.v2.poi.PoiViewModelV2;
import com.ss.android.ugc.aweme.poi.model.AnchorIntentionAction;
import com.ss.android.ugc.aweme.poi.service.IPoiService;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.AnchorAnimation;
import com.ss.ugc.aweme.AnchorTextInfo;
import com.ss.ugc.aweme.CommonAnchorBasicInfoStruct;
import com.ss.ugc.aweme.CommonAnchorStruct;
import com.ss.ugc.aweme.DcmInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.169A, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C169A extends PoiAnchorV2<C169F, C207717169w> {
    public final ViewGroup E;
    public C1025120cfr F;
    public final List<Observer<C09BC>> G;
    public boolean H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public final Lazy f4248J;

    @Override // com.ss.android.ugc.aweme.poi.anchor.v2.BaseAnchorV2
    public final void LJJIFFI(int i) {
    }

    @Override // com.ss.android.ugc.aweme.poi.anchor.v2.BaseAnchorV2
    public final void LJJIII(float f) {
    }

    @Override // com.ss.android.ugc.aweme.poi.anchor.v2.BaseAnchorV2
    public final void LJIJ() {
        LJJJJJ(0L);
    }

    @Override // com.ss.android.ugc.aweme.poi.anchor.v2.BaseAnchorV2
    public final void LJJIJIIJI() throws JSONException {
        LJJJJL("leave");
    }

    @Override // com.ss.android.ugc.aweme.poi.anchor.v2.BaseAnchorV2
    public final C16B1 LJJIL() {
        return new C207717169w(this.d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.poi.anchor.v2.BaseAnchorV2
    public final IEvent LJIILL() {
        return new C1029710cnG((PoiViewModelV2) LJJI());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.poi.anchor.v2.poi.PoiAnchorV2
    public final boolean LJJJJI() {
        return ((C169F) LJJ()).d.d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.poi.anchor.v2.BaseAnchorV2
    public final void LJJIJL() {
        C169T c169t = ((C169F) LJJ()).d;
        c169t.d = false;
        c169t.c.cancel();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.poi.anchor.v2.BaseAnchorV2
    public final AnonymousClass1689 LJJIJLIJ() {
        return new C169F(this.a, this, (PoiViewModelV2) LJJI(), LJIJI());
    }

    @Override // com.ss.android.ugc.aweme.poi.anchor.v2.poi.PoiAnchorV2, com.ss.android.ugc.aweme.poi.anchor.v2.BaseAnchorV2, X.InterfaceC21564619Kv
    public final void LIZLLL() {
        String aid;
        super.LIZLLL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("select : Aweme: ");
        Aweme aweme = this.k;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        ALog.d("Poi-AnchorV2", StringBuilderCache.release(sb));
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.169i
            public CallbackRunnable _d_p;

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public final void run() {
                C1318760kJT c1318760kJT;
                androidx.lifecycle.Observer aObjectS166S0100000_29;
                String str;
                C1318760kJT c1318760kJT2;
                Aweme aweme2;
                Integer numValueOf;
                Number numberValueOf;
                int duration;
                if (!TextUtils.equals(this.a.b, "dou_discount_video_page") && C207705169k.LJIIJJI(this.a.k) != 0) {
                    C169A c169a = this.a;
                    VideoItemParams videoItemParams = c169a.c;
                    if (videoItemParams != null && (c1318760kJT = videoItemParams.mDataCenter) != null) {
                        Iterator it = ((ArrayList) c169a.G).iterator();
                        while (it.hasNext()) {
                            c1318760kJT.dl1((androidx.lifecycle.Observer) it.next());
                        }
                        long jLJIIJJI = C207705169k.LJIIJJI(c169a.k);
                        VideoItemParams videoItemParams2 = c169a.c;
                        if (videoItemParams2 != null && (c1318760kJT2 = videoItemParams2.mDataCenter) != null && (aweme2 = ((C207714169t) c169a.LJJI()).d) != null && jLJIIJJI != -1) {
                            if (C21629519e6.LJJJIL(aweme2)) {
                                if (aweme2.getMusic() == null) {
                                    duration = 0;
                                } else {
                                    Music music = aweme2.getMusic();
                                    Intrinsics.checkNotNull(music);
                                    duration = music.getDuration() * 1000;
                                }
                                numValueOf = Integer.valueOf(duration);
                            } else {
                                numValueOf = aweme2.duration;
                            }
                            if (numValueOf != null) {
                                numValueOf.intValue();
                                if (jLJIIJJI >= 0) {
                                    if (jLJIIJJI > numValueOf.intValue()) {
                                        numberValueOf = Integer.valueOf(numValueOf.intValue() - 1);
                                    } else if (numValueOf.intValue() > 0) {
                                        numberValueOf = Long.valueOf(jLJIIJJI);
                                    }
                                    float fFloatValue = numberValueOf.floatValue();
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("video duration:");
                                    sb2.append(numValueOf);
                                    sb2.append(", extend time ");
                                    sb2.append(jLJIIJJI);
                                    sb2.append(" and target progress :");
                                    sb2.append(fFloatValue);
                                    ALog.d("Poi-ExpandViewV2", StringBuilderCache.release(sb2));
                                    AObjectS0S0400001_42 aObjectS0S0400001_42 = new AObjectS0S0400001_42(numValueOf, c169a, aweme2, fFloatValue, c1318760kJT2, 2);
                                    ((ArrayList) c169a.G).add(aObjectS0S0400001_42);
                                    c1318760kJT2.al1("video_progress", aObjectS0S0400001_42, false);
                                }
                            }
                        }
                        Iterator it2 = ((ArrayList) C207705169k.LJIIJ(c169a.k)).iterator();
                        while (it2.hasNext()) {
                            AnchorIntentionAction anchorIntentionAction = (AnchorIntentionAction) it2.next();
                            int[] iArr = C16AB.LIZ;
                            int i = iArr[anchorIntentionAction.ordinal()];
                            if (i != 1) {
                                if (i != 2) {
                                    aObjectS166S0100000_29 = new Observer() { // from class: X.03C0
                                        @Override // androidx.lifecycle.Observer
                                        public final /* bridge */ /* synthetic */ void onChanged(Object obj) {
                                        }
                                    };
                                } else {
                                    aObjectS166S0100000_29 = new AObjectS179S0100000_42(c169a, 130);
                                }
                            } else {
                                aObjectS166S0100000_29 = new AObjectS166S0100000_29(c169a, 194);
                            }
                            int i2 = iArr[anchorIntentionAction.ordinal()];
                            if (i2 != 1) {
                                if (i2 == 2) {
                                    str = "feed_focus_from_avatar";
                                }
                            } else {
                                str = "video_digg";
                            }
                            ((ArrayList) c169a.G).add(aObjectS166S0100000_29);
                            c1318760kJT.al1(str, aObjectS166S0100000_29, false);
                        }
                        return;
                    }
                    return;
                }
                C169A c169a2 = this.a;
                c169a2.getClass();
                ThreadUtils.runOnUiThread(new C169G(c169a2));
                this.a.I = true;
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.poi.anchor.v2.poi.PoiAnchorV2, com.ss.android.ugc.aweme.poi.anchor.v2.BaseAnchorV2, X.InterfaceC21564619Kv
    public final void LJ() throws JSONException {
        String aid;
        super.LJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unselect : Aweme: ");
        Aweme aweme = this.k;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        ALog.d("Poi-AnchorV2", StringBuilderCache.release(sb));
        LJJJJL("slide");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC21564619Kv
    public final void LJI() {
        Aweme aweme;
        ((C169F) LJJ()).d.d = true;
        C169T c169t = ((C169F) LJJ()).d;
        c169t.getClass();
        IPoiService iPoiServiceLLJJJJLIIL = PoiServiceImpl.LLJJJJLIIL();
        if (iPoiServiceLLJJJJLIIL != null) {
            VideoItemParams videoItemParams = c169t.g.b.c;
            if (videoItemParams != null) {
                aweme = videoItemParams.getAweme();
            } else {
                aweme = null;
            }
            iPoiServiceLLJJJJLIIL.LLILLIZIL(4, aweme, true);
        }
        C207688168t c207688168t = new C207688168t("show_poi_tag");
        c207688168t.LJFF(c169t.b);
        c207688168t.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.poi.anchor.v2.poi.PoiAnchorV2, com.ss.android.ugc.aweme.poi.anchor.v2.BaseAnchorV2, X.InterfaceC21564619Kv
    public final void onDestroyView() {
        super.onDestroyView();
        if (ViewLeakFixV3.LIZ()) {
            getLifecycle().removeObserver((LifecycleObserver) this.f4248J.getValue());
        }
        EventBusWrapper.unregister(this);
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.169M
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1318760kJT c1318760kJT;
                C169A c169a = this.a;
                VideoItemParams videoItemParams = c169a.c;
                if (videoItemParams != null) {
                    c1318760kJT = videoItemParams.mDataCenter;
                } else {
                    c1318760kJT = null;
                }
                Iterator it = ((ArrayList) c169a.G).iterator();
                while (it.hasNext()) {
                    androidx.lifecycle.Observer observer = (androidx.lifecycle.Observer) it.next();
                    if (c1318760kJT != null) {
                        c1318760kJT.dl1(observer);
                    }
                }
            }
        });
        this.I = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.poi.anchor.v2.poi.PoiAnchorV2, com.ss.android.ugc.aweme.poi.anchor.v2.BaseAnchorV2
    public final void LJJIIZI() {
        Map<String, String> trackerData;
        Integer numValueOf;
        String dcm;
        PoiViewModelV2 poiViewModelV2;
        MutableLiveData<C207715169u> mutableLiveData;
        C207715169u value;
        DcmInfo dcmInfo;
        FeedParam feedParamLJJ;
        PoiFeedParam poiFeedParam;
        VideoItemParams videoItemParams = this.c;
        if (videoItemParams != null && (feedParamLJJ = videoItemParams.LJJ()) != null && (poiFeedParam = feedParamLJJ.getPoiFeedParam()) != null) {
            trackerData = poiFeedParam.getTrackerData();
        } else {
            trackerData = null;
        }
        VideoItemParams videoItemParams2 = this.c;
        if (videoItemParams2 != null) {
            numValueOf = Integer.valueOf(videoItemParams2.LJIJ() + 1);
        } else {
            numValueOf = null;
        }
        C207688168t c207688168t = new C207688168t("life_anchor_entrance_show");
        c207688168t.LJI(LJJI(), "poi_view_model");
        c207688168t.LJFF(new C1354850lFg(this.A, ((C207714169t) LJJI()).d, ((C207714169t) LJJI()).e));
        c207688168t.LJI(this.A, "activity");
        c207688168t.LJI(LJIJI(), "poi_event_helper");
        c207688168t.LJI("new", "anchor_frame");
        c207688168t.LJI(new C0CW3(numValueOf, trackerData), "life_mall_deps");
        c207688168t.LIZJ();
        if (LJJJJJL(((C207714169t) LJJI()).d) && (!TextUtils.isEmpty(C207705169k.LJFF(((C207714169t) LJJI()).d)))) {
            C207688168t c207688168t2 = new C207688168t("show_poi_tag");
            c207688168t2.LJFF(LJJI());
            c207688168t2.LIZJ();
        }
        FeedAdsLocalLifeMobServiceImpl.LJ().LIZ(((C207714169t) LJJI()).d);
        if (C193I.LJIIJ(this.k, this.b)) {
            LJJJJLI("anchor_ad_entrance_show");
        }
        if (ISearchService.Companion.LIZ(ISearchService.LIZ).LLZILL().isSearchAddGeneralMobForVideo() && Intrinsics.areEqual("search_result", ((C207714169t) LJJI()).e)) {
            C207688168t c207688168t3 = new C207688168t("general_show");
            c207688168t3.LJI(LJJI(), "poi_view_model");
            c207688168t3.LJFF(new C1354850lFg(this.A, ((C207714169t) LJJI()).d, ((C207714169t) LJJI()).e));
            c207688168t3.LJI(this.A, "activity");
            c207688168t3.LJI(LJIJI(), "poi_event_helper");
            BtmItemBuilder btmItemBuilder = new BtmItemBuilder("c70244.d11415", null);
            btmItemBuilder.withPageFinder(PageFinder.via((View) this.a));
            c207688168t3.LJI(btmItemBuilder.obtainEventBtmParams(), "btm_id");
            Aweme aweme = ((C207714169t) LJJI()).d;
            if (aweme != null && (dcmInfo = aweme.getDcmInfo()) != null) {
                dcm = dcmInfo.getDcm();
            } else {
                dcm = null;
            }
            c207688168t3.LJI(dcm, "dcm");
            VM vmLJJI = LJJI();
            if ((vmLJJI instanceof PoiViewModelV2) && (poiViewModelV2 = (PoiViewModelV2) vmLJJI) != null && (mutableLiveData = poiViewModelV2.j) != null && (value = mutableLiveData.getValue()) != null && value.LJIIJJI != null) {
                c207688168t3.LJ(1, "if_new_type");
            }
            if (this.d == QUIModuleBusinessScene.FEED_LAYER_MASK) {
                c207688168t3.LJI("title_toast", "show_from");
            }
            PhotosService.LIZIZ.LJJLIIIJJIZ(null, new FeedPoiAnchorV2$mobGeneralShow$1(c207688168t3));
            c207688168t3.LJI(((C207714169t) LJJI()).d, "aweme");
            c207688168t3.LJI(((C207714169t) LJJI()).e, "event_type");
            c207688168t3.LJI(((C207714169t) LJJI()).b, "request_id");
            c207688168t3.LIZJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.poi.anchor.v2.poi.PoiAnchorV2
    public final JSONObject LJJJI(Aweme aweme) {
        return super.LJJJI(aweme);
    }

    @Subscribe
    public final void onReceiverExpandAnchor(ExpandAnchorEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LJIJ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.poi.anchor.v2.BaseAnchorV2, X.InterfaceC21564619Kv
    public final void LIZIZ(Object obj) {
        super.LIZIZ(obj);
        if (obj instanceof VideoItemParams) {
            PoiViewModelV2 poiViewModelV2 = (PoiViewModelV2) LJJI();
            obj.getClass();
            poiViewModelV2.jl1(null, poiViewModelV2.d);
        }
    }

    public final boolean LJJJJJL(Aweme aweme) {
        String str;
        CommonAnchorStruct commonAnchorStruct;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct;
        AnchorTextInfo anchorTextInfo;
        if (aweme != null && (commonAnchorStruct = aweme.commonAnchor) != null && (commonAnchorBasicInfoStruct = commonAnchorStruct.basicInfo) != null && (anchorTextInfo = commonAnchorBasicInfoStruct.funcDesc) != null) {
            str = anchorTextInfo.content;
        } else {
            str = null;
        }
        return !TextUtils.isEmpty(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.poi.anchor.v2.BaseAnchorV2
    public final void LJJII(C16AX event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof C1140260ffZ) {
            ((C207717169w) LJJI()).onLiveStatusEvent(((C1140260ffZ) event).LIZJ);
            return;
        }
        AnchorIntentionAction anchorIntentionActionZk1 = ((C207714169t) LJJI()).Zk1(event);
        ((C169F) LJJ()).d.LIZJ(anchorIntentionActionZk1);
        if (!((ArrayList) C207705169k.LJIIJ(this.k)).contains(anchorIntentionActionZk1)) {
            return;
        }
        LJJJJJ(300L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJJJJJ(long j) {
        if (((C207714169t) LJJI()).a == QUIModuleBusinessScene.FEED_PLAYER_CTRL || this.I) {
            return;
        }
        if (j == 0) {
            this.I = true;
            ThreadUtils.runOnUiThread(new C169G(this));
        } else {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "FeedPoiAnchorV2_expendPoiAnchor_handler");
            transmitHandler.postDelayed(new Runnable() { // from class: X.169W
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C169A c169a = this.a;
                    c169a.getClass();
                    ThreadUtils.runOnUiThread(new C169G(c169a));
                }
            }, j);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJJJJL(String reason) throws JSONException {
        boolean z;
        Long lValueOf;
        QUIModuleBusinessScene qUIModuleBusinessScene;
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (((PoiViewModelV2) LJJI()).hl1(C207705169k.LJFF(this.k)) && (qUIModuleBusinessScene = this.d) != QUIModuleBusinessScene.FEED_LAYER_MASK && qUIModuleBusinessScene != QUIModuleBusinessScene.FEED_PLAYER_CTRL) {
            z = true;
        } else {
            z = false;
        }
        if (!LJJIIJ() && z && !this.j) {
            this.j = true;
            JSONObject jSONObject = new JSONObject();
            if (LJJJJJL(this.k) && (true ^ TextUtils.isEmpty(C207705169k.LJFF(this.k)))) {
                jSONObject.put("status", "success");
                jSONObject.put("show_time", 0L);
            } else if (((C169F) LJJ()).d.d) {
                jSONObject.put("status", "success");
                C16A4 c16a4 = ((C169F) LJJ()).d.e;
                if (c16a4 != null) {
                    lValueOf = Long.valueOf(c16a4.LIZJ);
                } else {
                    lValueOf = null;
                }
                jSONObject.put("show_time", lValueOf);
            } else {
                jSONObject.put("status", "fail");
                jSONObject.put("fail_reason", reason);
            }
            C1029710cnG c1029710cnGLJIJI = LJIJI();
            c1029710cnGLJIJI.getClass();
            PoiViewModelV2 poiViewModelV2 = c1029710cnGLJIJI.LJI;
            c1029710cnGLJIJI.LIZIZ(poiViewModelV2.d, poiViewModelV2.e, new C168Y("", jSONObject));
            C1002310c54.LIZLLL("life_anchor_text_type_show_status", jSONObject);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x00e1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJLI(java.lang.String r8) {
        /*
            r7 = this;
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.k
            if (r0 == 0) goto Ld9
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r0)
            if (r0 == 0) goto Ld9
            java.lang.Long r0 = r0.getCreativeId()
            if (r0 == 0) goto Ld9
            r0.longValue()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.k
            java.lang.String r6 = "anchor_type"
            java.lang.String r5 = ""
            if (r0 == 0) goto Le1
            com.ss.ugc.aweme.CommonAnchorStruct r0 = r0.commonAnchor
            if (r0 == 0) goto Le1
            com.ss.ugc.aweme.CommonAnchorBasicInfoStruct r0 = r0.basicInfo
            if (r0 == 0) goto Le1
            java.lang.String r1 = r0.tracerInfo
            if (r1 == 0) goto Le1
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L34
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L34
            java.lang.String r4 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getString(r0, r6)     // Catch: java.lang.Throwable -> L34
            kotlin.Result.m1866constructorimpl(r4)     // Catch: java.lang.Throwable -> L34
            goto L47
        L34:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.p.an.v2.p.fee324"
            java.lang.String r2 = "senadm"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r4 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r4)
        L47:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r4)
            if (r0 == 0) goto Ldf
            r4 = r5
        L4e:
            com.ss.android.ugc.aweme.commercialize.log.IAdLogService r2 = com.ss.android.ugc.aweme.commercialize.log.AdLogService.LJI()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.k
            r3 = 0
            if (r0 == 0) goto Ldc
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r1 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r0)
        L5b:
            java.lang.String r0 = "anchor"
            X.12Zc r2 = r2.LJ(r0, r1, r8, r3)
            java.lang.String r1 = r7.b
            java.lang.String r0 = "enter_from"
            r2.LIZJ(r1, r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.k
            if (r0 == 0) goto L72
            java.lang.String r1 = r0.getAuthorUid()
            if (r1 != 0) goto L73
        L72:
            r1 = r5
        L73:
            java.lang.String r0 = "author_id"
            r2.LIZJ(r1, r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.k
            if (r0 == 0) goto L88
            com.ss.ugc.aweme.CommonAnchorStruct r0 = r0.commonAnchor
            if (r0 == 0) goto L88
            com.ss.ugc.aweme.CommonAnchorBasicInfoStruct r0 = r0.basicInfo
            if (r0 == 0) goto L88
            java.lang.String r1 = r0.id
            if (r1 != 0) goto L89
        L88:
            r1 = r5
        L89:
            java.lang.String r0 = "anchor_id"
            r2.LIZJ(r1, r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.k
            if (r0 == 0) goto L99
            java.lang.String r0 = r0.getGroupId()
            if (r0 == 0) goto L99
            r5 = r0
        L99:
            java.lang.String r0 = "group_id"
            r2.LIZJ(r5, r0)
            r2.LIZJ(r4, r6)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.k
            if (r0 == 0) goto Lda
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r0)
            if (r0 == 0) goto Lda
            int r0 = r0.getStock_type()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
        Lb3:
            java.lang.String r0 = "stock_type"
            r2.LIZJ(r1, r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.k
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r0)
            if (r0 == 0) goto Lca
            com.ss.android.ugc.aweme.commercialize.model.AdEventData r0 = r0.getAdEventData()
            if (r0 == 0) goto Lca
            java.lang.String r3 = r0.getHardtosoft()
        Lca:
            java.lang.String r0 = "hardtosoft"
            r2.LIZJ(r3, r0)
            java.lang.String r1 = "refer"
            java.lang.String r0 = "feed_anchor_ad"
            r2.LIZLLL(r0, r1)
            r2.LJIIIZ()
        Ld9:
            return
        Lda:
            r1 = r3
            goto Lb3
        Ldc:
            r1 = r3
            goto L5b
        Ldf:
            if (r4 != 0) goto L4e
        Le1:
            r4 = r5
            goto L4e
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C169A.LJJJJLI(java.lang.String):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.poi.anchor.v2.poi.PoiAnchorV2, com.ss.android.ugc.aweme.poi.anchor.v2.BaseAnchorV2
    public final void LJJIIJZLJL(Integer num) {
        String str;
        Map<String, String> trackerData;
        Integer numValueOf;
        String dcm;
        PoiViewModelV2 poiViewModelV2;
        MutableLiveData<C207715169u> mutableLiveData;
        C207715169u value;
        DcmInfo dcmInfo;
        FeedParam feedParamLJJ;
        PoiFeedParam poiFeedParam;
        super.LJJIIJZLJL(num);
        if (LJJJJJL(((C207714169t) LJJI()).d)) {
            int id = ChildViewInfo.FUNCDESC.getId();
            if (num != null && num.intValue() == id) {
                str = "button";
            } else {
                str = "anchor";
            }
        } else {
            str = null;
        }
        VideoItemParams videoItemParams = this.c;
        if (videoItemParams != null && (feedParamLJJ = videoItemParams.LJJ()) != null && (poiFeedParam = feedParamLJJ.getPoiFeedParam()) != null) {
            trackerData = poiFeedParam.getTrackerData();
        } else {
            trackerData = null;
        }
        VideoItemParams videoItemParams2 = this.c;
        if (videoItemParams2 != null) {
            numValueOf = Integer.valueOf(videoItemParams2.LJIJ() + 1);
        } else {
            numValueOf = null;
        }
        C207688168t c207688168t = new C207688168t("life_anchor_entrance_click");
        c207688168t.LJI(LJJI(), "poi_view_model");
        c207688168t.LJFF(new C1354850lFg(this.A, ((C207714169t) LJJI()).d, ((C207714169t) LJJI()).e));
        c207688168t.LJI(this.A, "activity");
        c207688168t.LJI(LJIJI(), "poi_event_helper");
        c207688168t.LJI("new", "anchor_frame");
        c207688168t.LJI(new C0CW3(numValueOf, trackerData), "life_mall_deps");
        if (str != null) {
            c207688168t.LJI(str, "icon_click_area");
        }
        c207688168t.LIZJ();
        if (ISearchService.Companion.LIZ(ISearchService.LIZ).LLZILL().isSearchAddGeneralMobForVideo() && Intrinsics.areEqual("search_result", ((C207714169t) LJJI()).e)) {
            C207688168t c207688168t2 = new C207688168t("general_click");
            c207688168t2.LJI(((C207714169t) LJJI()).e, "event_type");
            c207688168t2.LJI(((C207714169t) LJJI()).b, "request_id");
            c207688168t2.LJFF(new C1354850lFg(this.A, ((C207714169t) LJJI()).d, ((C207714169t) LJJI()).e));
            BtmItemBuilder btmItemBuilder = new BtmItemBuilder("c70244.d11415", null);
            btmItemBuilder.withPageFinder(PageFinder.via((View) this.a));
            c207688168t2.LJI(btmItemBuilder.obtainEventBtmParams(), "btm_id");
            Aweme aweme = ((C207714169t) LJJI()).d;
            if (aweme != null && (dcmInfo = aweme.getDcmInfo()) != null) {
                dcm = dcmInfo.getDcm();
            } else {
                dcm = null;
            }
            c207688168t2.LJI(dcm, "dcm");
            VM vmLJJI = LJJI();
            if ((vmLJJI instanceof PoiViewModelV2) && (poiViewModelV2 = (PoiViewModelV2) vmLJJI) != null && (mutableLiveData = poiViewModelV2.j) != null && (value = mutableLiveData.getValue()) != null && value.LJIIJJI != null) {
                c207688168t2.LJ(1, "if_new_type");
            }
            if (this.d == QUIModuleBusinessScene.FEED_LAYER_MASK) {
                c207688168t2.LJI("title_toast", "show_from");
            }
            PhotosService.LIZIZ.LJJLIIIJJIZ(null, new FeedPoiAnchorV2$mobGeneralClick$1(c207688168t2));
            c207688168t2.LJI(((C207714169t) LJJI()).d, "aweme");
            c207688168t2.LJI(LJJI(), "poi_view_model");
            c207688168t2.LJI(this.A, "activity");
            c207688168t2.LJI(LJIJI(), "poi_event_helper");
            if (str != null) {
                c207688168t2.LJI(str, "icon_click_area");
            }
            c207688168t2.LIZJ();
            if (C193I.LJIIJ(this.k, this.b)) {
                LJJJJLI("anchor_ad_entrance_click");
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C169A(ViewGroup parent, Activity activity, String eventType) {
        super(parent, activity, eventType);
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.E = null;
        this.G = new ArrayList();
        this.f4248J = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 463));
    }

    @Override // com.ss.android.ugc.aweme.poi.anchor.v2.poi.PoiAnchorV2, com.ss.android.ugc.aweme.poi.anchor.v2.BaseAnchorV2, X.InterfaceC21564619Kv
    public final void LJIIJ(Aweme aweme, JSONObject jSONObject, C1025120cfr c1025120cfr) {
        String aid;
        super.LJIIJ(aweme, jSONObject, c1025120cfr);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bind : Aweme: ");
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        ALog.d("Poi-AnchorV2", StringBuilderCache.release(sb));
        this.F = c1025120cfr;
        EventBusWrapper.register(this);
        getLifecycle().addObserver((LifecycleObserver) this.f4248J.getValue());
        if (c1025120cfr != null) {
            String strLJFF = C207705169k.LJFF(aweme);
            if (!TextUtils.isEmpty(C207705169k.LJFF(aweme))) {
                AnchorTextInfo anchorTextInfo = new AnchorTextInfo(strLJFF, null, null, null, Boolean.FALSE);
                InterfaceC21562519Ka interfaceC21562519KaLJIIIIZZ = C207705169k.LJIIIIZZ(c1025120cfr);
                if (interfaceC21562519KaLJIIIIZZ != null) {
                    interfaceC21562519KaLJIIIIZZ.LJLIIL(anchorTextInfo, true);
                }
            }
            if (LJJJJJL(aweme)) {
                AnchorAnimation anchorAnimation = new AnchorAnimation(Integer.valueOf(AnchorAnimationType.Default.getValue()), 0L, 0L);
                InterfaceC21562519Ka interfaceC21562519KaLJIIIIZZ2 = C207705169k.LJIIIIZZ(c1025120cfr);
                if (interfaceC21562519KaLJIIIIZZ2 != null) {
                    interfaceC21562519KaLJIIIIZZ2.k(anchorAnimation);
                    return;
                }
                return;
            }
            AnchorAnimation anchorAnimation2 = new AnchorAnimation(Integer.valueOf(AnchorAnimationType.ManualControl.getValue()), 0L, 0L);
            InterfaceC21562519Ka interfaceC21562519KaLJIIIIZZ3 = C207705169k.LJIIIIZZ(c1025120cfr);
            if (interfaceC21562519KaLJIIIIZZ3 == null) {
                return;
            }
            interfaceC21562519KaLJIIIIZZ3.k(anchorAnimation2);
        }
    }
}
