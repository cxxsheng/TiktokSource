package X;

import Y.ACListenerS42S0100000_4;
import Y.AObserverS238S0100000_4;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.dito.core.BaseDitoView;
import com.bytedance.locallife.poi.newdetail.component.PoiDetailPageSwitchData;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.poi.ui.PoiLoadingMode;
import com.ss.android.ugc.aweme.poi.ui.PoiSkinMode;
import defpackage.v2;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08YS, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08YS extends BaseDitoView<C977520bR5> {
    public View v;
    public View w;
    public View x;
    public FrameLayout y;
    public DmtStatusView z;

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void LJJIL() {
        super.LJJIL();
        setVisibility(8);
        Pair<String, Integer> value = getDataCenter().LJZI().getValue();
        if (value != null) {
            LJJJJIZL(value.getSecond().intValue(), value.getFirst());
        }
    }

    private final DmtStatusView.Builder getDefaultPageStatusViewBuilder() {
        final Context context = getContext();
        LinearLayout linearLayout = new LinearLayout(context) { // from class: X.043Q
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
                        CatcherTrace.reportThrowable(e, "c.b.lo.p.new1.com3.PoiDetailStatusView$getDefaultPageStatusViewBuilder$errorViewContainer$1", "com_bytedance_locallife_poi_newdetail_component_PoiDetailStatusView$getDefaultPageStatusViewBuilder$errorViewContainer$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            @Override // android.view.View
            public final void onVisibilityChanged(View changedView, int i) {
                View view;
                Intrinsics.checkNotNullParameter(changedView, "changedView");
                super.onVisibilityChanged(changedView, i);
                if (i == 0 && (view = this.a.v) != null) {
                    view.setVisibility(i);
                }
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new FrameLayout.LayoutParams(-1, -1));
        linearLayout.setGravity(80);
        linearLayout.setOrientation(1);
        linearLayout.setVisibility(8);
        ViewStub viewStub = new ViewStub(getContext());
        viewStub.setLayoutResource(R.layout.__res_0x7f0d2d18);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewStub, new FrameLayout.LayoutParams(-1, -1));
        viewStub.setOnInflateListener(new ViewStub.OnInflateListener() { // from class: X.08YT
            @Override // android.view.ViewStub.OnInflateListener
            public final void onInflate(ViewStub viewStub2, View view) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x73), new ACListenerS42S0100000_4(this.LIZ, 113));
            }
        });
        this.v = viewStub;
        linearLayout.addView(viewStub);
        final Context context2 = getContext();
        LinearLayout linearLayout2 = new LinearLayout(context2) { // from class: X.043P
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
                        CatcherTrace.reportThrowable(e, "c.b.lo.p.new1.com3.PoiDetailStatusView$getDefaultPageStatusViewBuilder$emptyViewContainer$1", "com_bytedance_locallife_poi_newdetail_component_PoiDetailStatusView$getDefaultPageStatusViewBuilder$emptyViewContainer$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            @Override // android.view.View
            public final void onVisibilityChanged(View changedView, int i) {
                View view;
                Intrinsics.checkNotNullParameter(changedView, "changedView");
                super.onVisibilityChanged(changedView, i);
                if (i == 0 && (view = this.a.w) != null) {
                    view.setVisibility(i);
                }
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout2, new FrameLayout.LayoutParams(-1, UIUtils.getScreenHeight(linearLayout2.getContext())));
        linearLayout2.setGravity(80);
        linearLayout2.setOrientation(1);
        linearLayout2.setVisibility(8);
        ViewStub viewStub2 = new ViewStub(getContext());
        viewStub2.setLayoutResource(R.layout.__res_0x7f0d2d18);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewStub2, new FrameLayout.LayoutParams(-1, UIUtils.getScreenHeight(viewStub2.getContext())));
        viewStub2.setOnInflateListener(new ViewStub.OnInflateListener() { // from class: X.08YU
            @Override // android.view.ViewStub.OnInflateListener
            public final void onInflate(ViewStub viewStub3, View view) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x73), new ACListenerS42S0100000_4(this.LIZ, 114));
            }
        });
        this.w = viewStub2;
        linearLayout2.addView(viewStub2);
        DmtStatusView.Builder builder = new DmtStatusView.Builder(getContext());
        builder.LJIIIZ(this.x);
        builder.setEmptyView(linearLayout2);
        builder.setErrorView(linearLayout);
        return builder;
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void onCreate() {
        C1018920cVr c1018920cVr;
        PoiLoadingMode poiLoadingModeLIZ;
        PoiSkinMode poiSkinModeLIZ;
        PoiDetailPageSwitchData poiDetailPageSwitchDataLIZJ;
        PoiDetailPageSwitchData poiDetailPageSwitchDataLIZJ2;
        String str;
        Object objCreateFailure;
        super.onCreate();
        C096Q.LIZIZ(this);
        Object obj = getDitoViewModel().A.get("inflater_manager");
        DmtStatusView dmtStatusView = null;
        if (obj instanceof C1018920cVr) {
            c1018920cVr = (C1018920cVr) obj;
        } else {
            c1018920cVr = null;
        }
        if (c1018920cVr == null) {
            LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d2d11, this);
        } else {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            addView(c1018920cVr.LIZ(context, R.layout.__res_0x7f0d2d11, this));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.y1o);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(R.id.status_view_container)");
        this.y = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.uje);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(R.id.status_view)");
        this.z = (DmtStatusView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        Object obj2 = getDitoViewModel().A.get("poi_detail_status_view_bg_color");
        if ((obj2 instanceof String) && (str = (String) obj2) != null) {
            try {
                setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.p.new1.com3.poi232", "oc", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1865boximpl(objCreateFailure);
        }
        FrameLayout frameLayout = this.y;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("status_view_container");
            frameLayout = null;
        }
        FrameLayout frameLayout2 = this.y;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("status_view_container");
            frameLayout2 = null;
        }
        ViewGroup.LayoutParams layoutParams = frameLayout2.getLayoutParams();
        layoutParams.height = UIUtils.getScreenHeight(getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams);
        InterfaceC1916990zsM interfaceC1916990zsMLJJJJ = HostServiceUtilsKt.LJJJJ();
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "context");
        C977520bR5 model = getModel();
        if (model == null || (poiDetailPageSwitchDataLIZJ2 = model.LIZJ()) == null || (poiLoadingModeLIZ = C2263308n6.LIZ(poiDetailPageSwitchDataLIZJ2.getPoiLoadingMode())) == null) {
            poiLoadingModeLIZ = PoiLoadingMode.FORCE_DOUBLE_BALL;
        }
        C977520bR5 model2 = getModel();
        if (model2 == null || (poiDetailPageSwitchDataLIZJ = model2.LIZJ()) == null || (poiSkinModeLIZ = C2263408n7.LIZ(poiDetailPageSwitchDataLIZJ.getPoiSkinMode())) == null) {
            poiSkinModeLIZ = PoiSkinMode.AUTO_SKIN;
        }
        this.x = interfaceC1916990zsMLJJJJ.LIZIZ(context2, poiLoadingModeLIZ, poiSkinModeLIZ);
        DmtStatusView dmtStatusView2 = this.z;
        if (dmtStatusView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("status_view");
            dmtStatusView2 = null;
        }
        dmtStatusView2.setBuilder(getDefaultPageStatusViewBuilder());
        DmtStatusView dmtStatusView3 = this.z;
        if (dmtStatusView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("status_view");
        } else {
            dmtStatusView = dmtStatusView3;
        }
        dmtStatusView.setForceLightTheme(Boolean.TRUE);
        getDataCenter().LJZI().observe(this, new AObserverS238S0100000_4(this, 15));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C08YS(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void LJJJIL(int i) {
        super.LJJJIL(i);
        Pair<String, Integer> value = getDataCenter().LJZI().getValue();
        if (value != null && value.getSecond().intValue() == 0 && HostServiceUtilsKt.LJJJJ().LIZJ(this.x) && getVisibility() == 0) {
            C1015280cPz.LIZJ("life_slogan_show", C1917460zt7.LIZLLL(getDitoViewModel()));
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
                CatcherTrace.reportThrowable(e, "c.b.lo.p.new1.com3.poi232", "com_bytedance_locallife_poi_newdetail_component_PoiDetailStatusView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJJJJIZL(int i, String str) {
        String str2;
        C1910330zhc c1910330zhc;
        DmtStatusView dmtStatusView = null;
        if (str != null) {
            C977520bR5 model = getModel();
            if (model != null && (c1910330zhc = model.LIZIZ) != null) {
                str2 = c1910330zhc.LIZIZ;
            } else {
                str2 = null;
            }
            if (!Intrinsics.areEqual(str, str2)) {
                return;
            }
        }
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        setVisibility(0);
                        DmtStatusView dmtStatusView2 = this.z;
                        if (dmtStatusView2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("status_view");
                        } else {
                            dmtStatusView = dmtStatusView2;
                        }
                        dmtStatusView.showEmpty();
                        return;
                    }
                    return;
                }
                setVisibility(0);
                DmtStatusView dmtStatusView3 = this.z;
                if (dmtStatusView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("status_view");
                } else {
                    dmtStatusView = dmtStatusView3;
                }
                dmtStatusView.showError();
                return;
            }
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = UIUtils.getScreenHeight(getContext());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams);
            }
            DmtStatusView dmtStatusView4 = this.z;
            if (dmtStatusView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("status_view");
            } else {
                dmtStatusView = dmtStatusView4;
            }
            dmtStatusView.reset();
            setVisibility(8);
            return;
        }
        setVisibility(0);
        DmtStatusView dmtStatusView5 = this.z;
        if (dmtStatusView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("status_view");
        } else {
            dmtStatusView = dmtStatusView5;
        }
        dmtStatusView.showLoading();
    }
}
