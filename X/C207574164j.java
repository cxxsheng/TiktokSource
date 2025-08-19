package X;

import Y.AObjectS174S0100000_37;
import Y.AObjectS179S0100000_42;
import Y.AObserverS238S0100000_4;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.locallife.core.service.LifeServiceManager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.locallife.ability.model.AbilityEnum;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.dito.core.BaseDitoView;
import com.bytedance.locallife.model.poi.resp.PoiDetail;
import com.bytedance.locallife.model.poi.resp.PoiExtension;
import com.bytedance.locallife.poi.dito.poi.ui.HeaderImageMaskView;
import com.bytedance.locallife.poi.newdetail.widget.PoiDetailBgView;
import com.bytedance.locallife.poi.newdetail.widget.contentplayer.PoiContentPlayerView;
import com.bytedance.locallife.poi.newdetail.widget.lynx.PoiSimpleLynxView;
import com.bytedance.locallife.poi.newdetail.widget.trip.TripPoiHeadWidget;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.poi.model.AlbumTabListModel;
import com.ss.android.ugc.aweme.poi.model.HeadVideoStrict;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiPhoto;
import defpackage.v2;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.164j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C207574164j extends BaseDitoView<C977490bR2> {
    public TripPoiHeadWidget A;
    public PoiSimpleLynxView B;
    public FrameLayout C;
    public SmartImageView D;
    public HeaderImageMaskView E;
    public PoiDetailBgView F;
    public PoiContentPlayerView G;
    public boolean H;
    public JSONObject H0;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public PoiPhoto f4234J;
    public int K;
    public int L;
    public final AObjectS174S0100000_37 L0;
    public int M;
    public int N;

    /* renamed from: O, reason: collision with root package name */
    public boolean f4235O;
    public int P;
    public int Q;
    public final AObjectS179S0100000_42 R;
    public final AObjectS179S0100000_42 S;
    public final AObjectS179S0100000_42 T;
    public final AObjectS179S0100000_42 U;
    public boolean V;
    public final AObjectS179S0100000_42 W;
    public PoiBundle v;
    public PoiDetail w;
    public String x;
    public boolean y;
    public FrameLayout z;

    private final InterfaceC207586164v getPoiContentPlayerCallback() {
        C207566164b c207566164b = new C207566164b() { // from class: X.164d
            @Override // X.InterfaceC207586164v
            public final void LIZ() throws JSONException {
                JSONObject jSONObjectLJIIJ = LJIIJ();
                JSONObject jSONObjectLJJJJL = this.LJ.LJJJJL();
                C207574164j c207574164j = this.LJ;
                Boolean bool = Boolean.TRUE;
                c207574164j.LJJJJJ(1, "slide", jSONObjectLJIIJ, 0, false, false, jSONObjectLJJJJL, null, Boolean.FALSE, Boolean.FALSE, UGCMonitor.TYPE_PHOTO, Boolean.FALSE, bool, null, Boolean.FALSE, Boolean.FALSE, bool);
            }

            @Override // X.C207566164b, X.InterfaceC207586164v
            public final void LJII(C20646115js tagItem) throws JSONException {
                String strLJ;
                boolean z;
                Intrinsics.checkNotNullParameter(tagItem, "tagItem");
                super.LJII(tagItem);
                AnonymousClass1645 anonymousClass1645LIZIZ = tagItem.LIZIZ();
                String strLIZ = null;
                if (anonymousClass1645LIZIZ != null) {
                    strLJ = anonymousClass1645LIZIZ.LJ();
                } else {
                    strLJ = null;
                }
                AnonymousClass1645 anonymousClass1645LIZIZ2 = tagItem.LIZIZ();
                if (anonymousClass1645LIZIZ2 != null) {
                    strLIZ = anonymousClass1645LIZIZ2.LIZ();
                }
                JSONObject jSONObjectLJIIJ = LJIIJ();
                if (strLIZ != null) {
                    z = true;
                } else {
                    z = false;
                }
                JSONObject jSONObjectLJJJJL = this.LJ.LJJJJL();
                C207574164j c207574164j = this.LJ;
                Boolean bool = Boolean.TRUE;
                c207574164j.LJJJJJ(1, "click_photo", jSONObjectLJIIJ, 0, false, z, jSONObjectLJJJJL, strLIZ, Boolean.FALSE, Boolean.FALSE, strLJ, Boolean.FALSE, bool, null, Boolean.FALSE, Boolean.FALSE, bool);
            }

            @Override // X.C207566164b, X.InterfaceC207586164v
            public final void LJFF(int i, List<C20646115js> tabList) throws JSONException {
                String strLJ;
                boolean z;
                Intrinsics.checkNotNullParameter(tabList, "tabList");
                super.LJFF(i, tabList);
                AnonymousClass1645 anonymousClass1645LIZIZ = tabList.get(i).LIZIZ();
                String strLIZ = null;
                if (anonymousClass1645LIZIZ != null) {
                    strLJ = anonymousClass1645LIZIZ.LJ();
                } else {
                    strLJ = null;
                }
                AnonymousClass1645 anonymousClass1645LIZIZ2 = tabList.get(i).LIZIZ();
                if (anonymousClass1645LIZIZ2 != null) {
                    strLIZ = anonymousClass1645LIZIZ2.LIZ();
                }
                JSONObject jSONObjectLJIIJ = LJIIJ();
                if (strLIZ != null) {
                    z = true;
                } else {
                    z = false;
                }
                JSONObject jSONObjectLJJJJL = this.LJ.LJJJJL();
                C207574164j c207574164j = this.LJ;
                Boolean bool = Boolean.TRUE;
                c207574164j.LJJJJJ(1, "click_arrow", jSONObjectLJIIJ, 0, false, z, jSONObjectLJJJJL, strLIZ, Boolean.FALSE, Boolean.FALSE, strLJ, Boolean.FALSE, bool, null, Boolean.FALSE, Boolean.FALSE, bool);
            }
        };
        c207566164b.LIZJ = this.I;
        c207566164b.LIZ = this.v;
        c207566164b.LIZIZ = getDataCenter();
        return c207566164b;
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void onDestroy() {
        PoiSimpleLynxView poiSimpleLynxView;
        super.onDestroy();
        if (this.y && (poiSimpleLynxView = this.B) != null) {
            poiSimpleLynxView.LJFF();
        }
        C207611165u.LIZJ(this);
    }

    public final JSONObject LJJJJL() throws JSONException {
        C165L c165lLIZJ;
        JsonObject jsonObjectLIZ;
        JSONObject jSONObject = this.H0;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        C977490bR2 model = getModel();
        if (model != null && (c165lLIZJ = model.LIZJ()) != null && (jsonObjectLIZ = c165lLIZJ.LIZ()) != null) {
            try {
                Set<Map.Entry<String, JsonElement>> entrySet = jsonObjectLIZ.entrySet();
                Intrinsics.checkNotNullExpressionValue(entrySet, "entrySet");
                Iterator<T> it = entrySet.iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    jSONObject.put((String) entry.getKey(), FastJSONObject.LIZIZ((JsonElement) entry.getValue()));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.p.dit.p.com3.poi176", "getri3botbari", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return jSONObject;
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void onCreate() {
        View viewLIZ;
        FrameLayout frameLayout;
        TripPoiHeadWidget tripPoiHeadWidget;
        PoiSimpleLynxView poiSimpleLynxView;
        FrameLayout frameLayout2;
        SmartImageView smartImageView;
        HeaderImageMaskView headerImageMaskView;
        PoiDetailBgView poiDetailBgView;
        C1018920cVr c1018920cVr;
        super.onCreate();
        C096Q.LIZIZ(this);
        setTag(C1907580zdB.LIZIZ, Boolean.TRUE);
        Object obj = getDitoViewModel().A.get("inflater_manager");
        PoiContentPlayerView poiContentPlayerView = null;
        if ((obj instanceof C1018920cVr) && (c1018920cVr = (C1018920cVr) obj) != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            viewLIZ = c1018920cVr.LIZ(context, R.layout.__res_0x7f0d2d14, this);
        } else {
            viewLIZ = null;
        }
        addView(viewLIZ);
        if (viewLIZ != null) {
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.t2o);
        } else {
            frameLayout = null;
        }
        this.z = frameLayout;
        if (viewLIZ != null) {
            tripPoiHeadWidget = (TripPoiHeadWidget) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.t_k_res_0x7f0a8523);
        } else {
            tripPoiHeadWidget = null;
        }
        this.A = tripPoiHeadWidget;
        if (viewLIZ != null) {
            poiSimpleLynxView = (PoiSimpleLynxView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.t6e);
        } else {
            poiSimpleLynxView = null;
        }
        this.B = poiSimpleLynxView;
        if (viewLIZ != null) {
            frameLayout2 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.t68);
        } else {
            frameLayout2 = null;
        }
        this.C = frameLayout2;
        if (viewLIZ != null) {
            smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.t2n);
        } else {
            smartImageView = null;
        }
        this.D = smartImageView;
        if (viewLIZ != null) {
            headerImageMaskView = (HeaderImageMaskView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.t2p);
        } else {
            headerImageMaskView = null;
        }
        this.E = headerImageMaskView;
        if (viewLIZ != null) {
            poiDetailBgView = (PoiDetailBgView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.t2m);
        } else {
            poiDetailBgView = null;
        }
        this.F = poiDetailBgView;
        if (viewLIZ != null) {
            poiContentPlayerView = (PoiContentPlayerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.txd);
        }
        this.G = poiContentPlayerView;
        C207611165u.LIZIZ(this);
        getDataCenter().LJJLIIIJL().observe(this, this.R);
        getDataCenter().LJJLIIIJLJLI().observe(this, this.S);
        getDataCenter().LJIJJLI().observe(this, this.T);
        getDataCenter().LJJJJI().observe(this, this.U);
        getDataCenter().LJJIJLIJ().observe(this, this.W);
        getDataCenter().LJJJJZI(1, "poi_bottom_bar_service_button_info").observe(this, this.L0);
        getDataCenter().LJJJJZI(1, "click_header_image").observe(this, new AObserverS238S0100000_4(this, 9));
        getDataCenter().LJJJJZI(1, "click_placeholder_trans").observe(this, new AObserverS238S0100000_4(this, 10));
    }

    /* JADX WARN: Removed duplicated region for block: B:211:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x034d  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0359  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0383 A[PHI: r7
      0x0383: PHI (r7v2 java.util.List<com.ss.android.ugc.aweme.poi.model.PoiPhoto>) = 
      (r7v1 java.util.List<com.ss.android.ugc.aweme.poi.model.PoiPhoto>)
      (r7v4 java.util.List<com.ss.android.ugc.aweme.poi.model.PoiPhoto>)
     binds: [B:263:0x037f, B:201:0x02a5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0153 A[PHI: r1
      0x0153: PHI (r1v3 java.lang.String) = (r1v1 java.lang.String), (r1v5 java.lang.String) binds: [B:91:0x014b, B:93:0x0151] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIL() {
        /*
            Method dump skipped, instructions count: 1376
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C207574164j.LJJIL():void");
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C164W event) {
        Intrinsics.checkNotNullParameter(event, "event");
        PoiBundle poiBundle = this.v;
        if (poiBundle != null && TextUtils.equals(event.LIZ, poiBundle.sessionId)) {
            LJJJJJ(this.P, "click_photo", null, 0, false, false, null, null, event.LIZIZ, Boolean.FALSE, UGCMonitor.TYPE_PHOTO, Boolean.FALSE, Boolean.FALSE, event.LIZJ, Boolean.FALSE, Boolean.FALSE, Boolean.FALSE);
        }
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView, com.bytedance.locallife.dito.baseview.RoundFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.lo.p.dit.p.com3.poi176", "com_bytedance_locallife_poi_dito_poi_component_PoiHeadImageDitoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJJJJIZL(String str) {
        String string;
        String str2;
        C165L c165lLIZJ;
        JsonObject jsonObjectLIZLLL;
        PoiSimpleLynxView poiSimpleLynxView = this.B;
        if (poiSimpleLynxView != null) {
            poiSimpleLynxView.LJIIIZ(false, this);
        }
        PoiSimpleLynxView poiSimpleLynxView2 = this.B;
        if (poiSimpleLynxView2 != null) {
            C977490bR2 model = getModel();
            String str3 = "";
            if (model == null || (c165lLIZJ = model.LIZJ()) == null || (jsonObjectLIZLLL = c165lLIZJ.LIZLLL()) == null || (string = jsonObjectLIZLLL.toString()) == null) {
                string = "";
            }
            PoiBundle poiBundle = this.v;
            if (poiBundle != null) {
                str2 = poiBundle.sessionId;
            } else {
                str2 = null;
            }
            Pair[] pairArr = new Pair[2];
            String str4 = getDitoViewModel().z.get("dito_trace_session_id");
            if (str4 != null) {
                str3 = str4;
            }
            pairArr[0] = TuplesKt.to("trace_session_id", str3);
            pairArr[1] = TuplesKt.to("font_scale", String.valueOf(HostServiceUtilsKt.LJIL().getCurrentFontScale()));
            poiSimpleLynxView2.LIZ(str, string, str2, MapsKt__MapsKt.mapOf(pairArr), new InterfaceC1915310zpe() { // from class: X.0zrT
                @Override // X.InterfaceC1915310zpe
                public final Map<String, Object> LIZ() {
                    return MapsKt__MapsKt.emptyMap();
                }

                @Override // X.InterfaceC1915310zpe
                public final Map<String, Object> getGlobalProps() {
                    int i = C1918330zuW.LIZJ;
                    if (i > 0) {
                        int iLIZLLL = C1906080zal.LIZLLL(Integer.valueOf(i));
                        DuxWindowAdaptManager.INSTANCE.getClass();
                        return MapsKt__MapsKt.mapOf(TuplesKt.to("screenWidth", Integer.valueOf(iLIZLLL)), TuplesKt.to("contentWidth", Integer.valueOf(iLIZLLL)), TuplesKt.to("cubeScreenWidth", Integer.valueOf(iLIZLLL)), TuplesKt.to("padAndFoldPercent", Integer.valueOf(MathKt__MathJVMKt.roundToInt((iLIZLLL / DuxWindowAdaptManager.LJI(null).getWidth()) * 100))));
                    }
                    return MapsKt__MapsKt.emptyMap();
                }
            });
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C164U event) {
        Intrinsics.checkNotNullParameter(event, "event");
        PoiBundle poiBundle = this.v;
        if (poiBundle != null && TextUtils.equals(event.LIZIZ, poiBundle.sessionId)) {
            LJJJJJ(event.LIZJ, "click_top_pic", event.LIZLLL, event.LIZ, false, event.LJ, event.LJFF, event.LJIIJJI, event.LJI, event.LJII, event.LJIIIIZZ, event.LJIIIZ, event.LJIIJ, event.LJIIL, event.LJIILIIL, event.LJIILJJIL, event.LJIILL);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C207574164j(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.H = true;
        int iLIZLLL = C1918330zuW.LIZLLL();
        this.K = iLIZLLL;
        this.L = iLIZLLL;
        this.N = 1;
        this.R = new AObjectS179S0100000_42(this, 64);
        this.S = new AObjectS179S0100000_42(this, 65);
        this.T = new AObjectS179S0100000_42(this, 66);
        this.U = new AObjectS179S0100000_42(this, 67);
        this.W = new AObjectS179S0100000_42(this, 68);
        this.L0 = new AObjectS174S0100000_37(this, 35);
    }

    public final void LJJJJLI(String str, String str2, String str3, PoiPhoto poiPhoto, int i, int i2, Map<String, String> map) {
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String string;
        Object objValueOf;
        Set<Map.Entry<String, String>> setEntrySet;
        PoiExtension poiExtension;
        HeadVideoStrict headVideoStrict;
        String entryDesc;
        PoiExtension poiExtension2;
        HeadVideoStrict headVideoStrict2;
        Integer userCnt;
        C1909230zfq c1909230zfq = new C1909230zfq();
        c1909230zfq.LJ("enter_from", "poi_page");
        PoiBundle poiBundle = this.v;
        String medium = null;
        if (poiBundle != null) {
            str4 = poiBundle.backendType;
        } else {
            str4 = null;
        }
        c1909230zfq.LJ("poi_backend_type", str4);
        PoiBundle poiBundle2 = this.v;
        if (poiBundle2 != null) {
            str5 = poiBundle2.poiId;
        } else {
            str5 = null;
        }
        c1909230zfq.LJ("poi_id", str5);
        InterfaceC207658167p interfaceC207658167pLJIILL = HostServiceUtilsKt.LJIILL();
        PoiBundle poiBundle3 = this.v;
        if (poiBundle3 != null) {
            str6 = poiBundle3.cityCode;
        } else {
            str6 = null;
        }
        boolean zLIZ = interfaceC207658167pLJIILL.LIZ(str6);
        String str11 = ProfileManager.VERSION;
        if (!zLIZ) {
            str7 = "0";
        } else {
            str7 = ProfileManager.VERSION;
        }
        c1909230zfq.LJ("poi_device_samecity", str7);
        PoiBundle poiBundle4 = this.v;
        if (poiBundle4 != null) {
            str8 = poiBundle4.enterId;
        } else {
            str8 = null;
        }
        c1909230zfq.LJ("poi_enter_id", str8);
        PoiBundle poiBundle5 = this.v;
        if (poiBundle5 != null) {
            str9 = poiBundle5.from;
        } else {
            str9 = null;
        }
        c1909230zfq.LJ("poi_enter_page", str9);
        PoiBundle poiBundle6 = this.v;
        if (poiBundle6 != null) {
            str10 = poiBundle6.enterMethod;
        } else {
            str10 = null;
        }
        c1909230zfq.LJ("poi_enter_method", str10);
        c1909230zfq.LIZ(this.N, "poi_pic_mode");
        c1909230zfq.LJ("75_full_flag", "full");
        PoiDetail poiDetail = this.w;
        Object objValueOf2 = "";
        if (poiDetail == null || (poiExtension2 = poiDetail.poiExtension) == null || (headVideoStrict2 = poiExtension2.headVideo) == null || (userCnt = headVideoStrict2.getUserCnt()) == null || (string = userCnt.toString()) == null) {
            string = "";
        }
        c1909230zfq.LJ("check_in_nums", string);
        PoiDetail poiDetail2 = this.w;
        if (poiDetail2 == null || (poiExtension = poiDetail2.poiExtension) == null || (headVideoStrict = poiExtension.headVideo) == null || (entryDesc = headVideoStrict.getEntryDesc()) == null || entryDesc.length() == 0) {
            str11 = "0";
        }
        c1909230zfq.LJ("is_check_in_video", str11);
        if (str2 != null) {
            c1909230zfq.LIZLLL("enter_method", str2);
        }
        if (str3 != null) {
            c1909230zfq.LIZLLL("section_type", str3);
        }
        if (poiPhoto != null) {
            Float fValueOf = poiPhoto.picScore;
            if (fValueOf == null) {
                fValueOf = Float.valueOf(0.0f);
            }
            c1909230zfq.LIZLLL("pic_score", String.valueOf(fValueOf.floatValue()));
            String str12 = poiPhoto.picSource;
            if (str12 == null) {
                str12 = "";
            }
            c1909230zfq.LIZLLL("pic_source", str12);
            if (!TextUtils.isEmpty(poiPhoto.tabName)) {
                c1909230zfq.LIZLLL("tab_name", poiPhoto.tabName);
            }
        }
        if (i > 0) {
            c1909230zfq.LIZLLL("pic_cnt", String.valueOf(i));
        }
        if (i2 > 0) {
            c1909230zfq.LIZLLL("pic_location", String.valueOf(i2));
        }
        if (map != null && (setEntrySet = map.entrySet()) != null) {
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                c1909230zfq.LIZLLL((String) entry.getKey(), (String) entry.getValue());
            }
        }
        if (poiPhoto != null) {
            medium = poiPhoto.getMedium();
        }
        c1909230zfq.LIZLLL("uri", medium);
        c1909230zfq.LIZLLL("module_location", "top_collection");
        FrameLayout frameLayout = this.C;
        if (frameLayout == null) {
            objValueOf = "";
        } else {
            objValueOf = Integer.valueOf(frameLayout.getHeight());
        }
        c1909230zfq.LIZJ(objValueOf, "pic_length");
        FrameLayout frameLayout2 = this.C;
        if (frameLayout2 != null) {
            objValueOf2 = Integer.valueOf(frameLayout2.getWidth());
        }
        c1909230zfq.LIZJ(objValueOf2, "pic_width");
        Map<String, String> map2 = c1909230zfq.LIZ;
        Intrinsics.checkNotNullExpressionValue(map2, "newBuilder()\n           … }\n            .builder()");
        C1015280cPz.LIZJ(str, map2);
    }

    public final void LJJJJJ(int i, String str, JSONObject jSONObject, int i2, boolean z, boolean z2, JSONObject jSONObject2, String str2, Boolean bool, Boolean bool2, String str3, Boolean bool3, Boolean bool4, List<AlbumTabListModel> list, Boolean bool5, Boolean bool6, Boolean bool7) {
        boolean z3;
        boolean z4;
        boolean zBooleanValue;
        boolean zBooleanValue2;
        C165L c165lLIZJ;
        Boolean boolLJIIL;
        C165L c165lLIZJ2;
        Boolean boolLJIIJJI;
        Iterator<String> itKeys;
        C165L c165lLIZJ3;
        List<AlbumTabListModel> listLJFF = list;
        String str4 = str3;
        ConcurrentHashMap<Class<?>, Object> concurrentHashMap = LifeServiceManager.LIZ;
        if (!((InterfaceC1492840oqF) LifeServiceManager.LIZ(InterfaceC1492840oqF.class)).LIZ(AbilityEnum.ALBUM_SERVICE)) {
            return;
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        if (listLJFF == null) {
            C977490bR2 model = getModel();
            if (model != null && (c165lLIZJ3 = model.LIZJ()) != null) {
                listLJFF = c165lLIZJ3.LJFF();
            } else {
                listLJFF = null;
            }
        }
        PoiBundle poiBundle = this.v;
        if (poiBundle == null) {
            return;
        }
        HashMap<String, String> mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("75_full_flag", "full"), TuplesKt.to("enter_from", "poi_page"), TuplesKt.to("enter_method", str), TuplesKt.to("poi_pic_mode", String.valueOf(this.N)));
        if (jSONObject != null && (itKeys = jSONObject.keys()) != null) {
            while (itKeys.hasNext()) {
                String it = itKeys.next();
                String value = jSONObject.optString(it);
                if (C1912220zkf.LJIIIZ(value)) {
                    Intrinsics.checkNotNullExpressionValue(it, "it");
                    Intrinsics.checkNotNullExpressionValue(value, "value");
                    mapHashMapOf.put(it, value);
                }
            }
        }
        InterfaceC1493690orc interfaceC1493690orcLJJJ = HostServiceUtilsKt.LJJJ();
        String str5 = this.x;
        if (jSONObject2 != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
        }
        C977490bR2 model2 = getModel();
        if ((model2 != null && (c165lLIZJ2 = model2.LIZJ()) != null && (boolLJIIJJI = c165lLIZJ2.LJIIJJI()) != null && boolLJIIJJI.booleanValue()) || (bool3 != null && bool3.booleanValue())) {
            z3 = true;
        } else {
            z3 = false;
        }
        C977490bR2 model3 = getModel();
        if ((model3 != null && (c165lLIZJ = model3.LIZJ()) != null && (boolLJIIL = c165lLIZJ.LJIIL()) != null && boolLJIIL.booleanValue()) || (bool4 != null && bool4.booleanValue())) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (bool2 != null) {
            zBooleanValue = bool2.booleanValue();
        } else {
            zBooleanValue = false;
        }
        if (bool != null) {
            zBooleanValue2 = bool.booleanValue();
        } else {
            zBooleanValue2 = false;
        }
        if (str4 == null) {
            str4 = UGCMonitor.TYPE_PHOTO;
        }
        interfaceC1493690orcLJJJ.LJJIII(this, poiBundle, str5, i, i2, z, mapHashMapOf, z2, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, str2, z3, z4, zBooleanValue, zBooleanValue2, str4, listLJFF, bool5, bool6, bool7);
    }
}
