package X;

import Y.ACListenerS16S0200000_2;
import Y.ACListenerS18S0200000_4;
import Y.ACListenerS6S0300000_4;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.dito.baseview.RoundLinearLayout;
import com.bytedance.locallife.dito.core.BaseDitoView;
import com.bytedance.locallife.model.poi.resp.PoiDetail;
import com.bytedance.locallife.poi.experiment.PoiBigFontExperiment;
import com.bytedance.locallife.poi.newdetail.component.PoiMerchantFollowData;
import com.bytedance.locallife.poi.newdetail.widget.CircleImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import defpackage.v2;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.0967, reason: invalid class name */
/* loaded from: classes45.dex */
public final class AnonymousClass0967 extends BaseDitoView<C977530bR6> implements InterfaceC20787516Fy {
    public int A;
    public View B;
    public DuxTextView C;
    public AppCompatImageView D;
    public LinearLayout E;
    public CircleImageView F;
    public AppCompatImageView G;
    public DuxTextView H;
    public DuxTextView I;

    /* renamed from: J, reason: collision with root package name */
    public DuxTextView f1314J;
    public final AnonymousClass0968 K;
    public PoiBundle v;
    public PoiDetail w;
    public C1914320zo3 x;
    public boolean y;
    public boolean z;

    @Override // X.InterfaceC20787516Fy
    public final void BJ() {
    }

    @Override // X.InterfaceC20787516Fy
    public final void L8() {
    }

    @Override // X.InterfaceC20787516Fy
    public final void kd() {
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void onDestroy() {
        super.onDestroy();
        this.K.LIZ(this);
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void LJJIL() {
        PoiMerchantFollowData poiMerchantFollowDataLIZJ;
        PoiMerchantFollowData poiMerchantFollowDataLIZJ2;
        super.LJJIL();
        getDataCenter().LJJJJZI(1, "insert_component_type").setValue(new JSONObject().put("insert_component_type", "poi_detail_merchant_follow"));
        boolean followed = false;
        if (this.z) {
            this.z = false;
            C977530bR6 model = getModel();
            if (model != null && (poiMerchantFollowDataLIZJ2 = model.LIZJ()) != null) {
                DuxTextView duxTextView = this.C;
                if (duxTextView != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS18S0200000_4(duxTextView, this, 77));
                }
                AppCompatImageView appCompatImageView = this.D;
                if (appCompatImageView != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(appCompatImageView, new ACListenerS16S0200000_2(appCompatImageView, this, 245));
                }
                LinearLayout linearLayout = this.E;
                if (linearLayout != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new ACListenerS6S0300000_4(linearLayout, this, poiMerchantFollowDataLIZJ2, 12));
                }
                C677520Qb5.LIZ(this.F, poiMerchantFollowDataLIZJ2.getAvatarUrl());
                if (poiMerchantFollowDataLIZJ2.getCertified()) {
                    AppCompatImageView appCompatImageView2 = this.G;
                    if (appCompatImageView2 != null) {
                        appCompatImageView2.setVisibility(0);
                    }
                } else {
                    AppCompatImageView appCompatImageView3 = this.G;
                    if (appCompatImageView3 != null) {
                        appCompatImageView3.setVisibility(4);
                    }
                }
                DuxTextView duxTextView2 = this.H;
                if (duxTextView2 != null) {
                    duxTextView2.setText(poiMerchantFollowDataLIZJ2.getName());
                }
                DuxTextView duxTextView3 = this.I;
                if (duxTextView3 != null) {
                    duxTextView3.setText(poiMerchantFollowDataLIZJ2.getContent());
                }
                LJJJJJL(poiMerchantFollowDataLIZJ2.getFollowed());
                DuxTextView duxTextView4 = this.f1314J;
                if (duxTextView4 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView4, new ACListenerS18S0200000_4(duxTextView4, this, 78));
                }
            }
            TimonTransmit.android_view_View_post(this, new RunnableC1423405av(this));
            return;
        }
        C977530bR6 model2 = getModel();
        if (model2 != null && (poiMerchantFollowDataLIZJ = model2.LIZJ()) != null) {
            followed = poiMerchantFollowDataLIZJ.getFollowed();
        }
        LJJJJJL(followed);
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void onCreate() {
        PoiBundle poiBundle;
        PoiDetail poiDetail;
        C1914320zo3 c1914320zo3;
        View viewLIZ;
        DuxTextView duxTextView;
        AppCompatImageView appCompatImageView;
        LinearLayout linearLayout;
        CircleImageView circleImageView;
        AppCompatImageView appCompatImageView2;
        DuxTextView duxTextView2;
        DuxTextView duxTextView3;
        DuxTextView duxTextView4;
        Paint paint;
        Paint paint2;
        DuxTextView duxTextView5;
        RoundLinearLayout roundLinearLayout;
        C1018920cVr c1018920cVr;
        super.onCreate();
        this.K.LIZIZ(this);
        Object obj = getDitoViewModel().A.get("poi_bundle");
        Paint paint3 = null;
        if (obj instanceof PoiBundle) {
            poiBundle = (PoiBundle) obj;
        } else {
            poiBundle = null;
        }
        this.v = poiBundle;
        Object obj2 = getDitoViewModel().A.get("poi_detail");
        if (obj2 instanceof PoiDetail) {
            poiDetail = (PoiDetail) obj2;
        } else {
            poiDetail = null;
        }
        this.w = poiDetail;
        Object obj3 = getDitoViewModel().A.get("card_style");
        if (obj3 instanceof C1914320zo3) {
            c1914320zo3 = (C1914320zo3) obj3;
        } else {
            c1914320zo3 = null;
        }
        this.x = c1914320zo3;
        Object obj4 = getDitoViewModel().A.get("inflater_manager");
        if ((obj4 instanceof C1018920cVr) && (c1018920cVr = (C1018920cVr) obj4) != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            viewLIZ = c1018920cVr.LIZ(context, R.layout.__res_0x7f0d2d0a, this);
        } else {
            viewLIZ = null;
        }
        this.B = viewLIZ;
        if (viewLIZ != null) {
            duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.t61);
        } else {
            duxTextView = null;
        }
        this.C = duxTextView;
        View view = this.B;
        if (view != null) {
            appCompatImageView = (AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.t6x);
        } else {
            appCompatImageView = null;
        }
        this.D = appCompatImageView;
        View view2 = this.B;
        if (view2 != null) {
            linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.t6y);
        } else {
            linearLayout = null;
        }
        this.E = linearLayout;
        View view3 = this.B;
        if (view3 != null) {
            circleImageView = (CircleImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.t6u);
        } else {
            circleImageView = null;
        }
        this.F = circleImageView;
        View view4 = this.B;
        if (view4 != null) {
            appCompatImageView2 = (AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.t6w);
        } else {
            appCompatImageView2 = null;
        }
        this.G = appCompatImageView2;
        View view5 = this.B;
        if (view5 != null) {
            duxTextView2 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.t60);
        } else {
            duxTextView2 = null;
        }
        this.H = duxTextView2;
        View view6 = this.B;
        if (view6 != null) {
            duxTextView3 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.t6z);
        } else {
            duxTextView3 = null;
        }
        this.I = duxTextView3;
        View view7 = this.B;
        if (view7 != null) {
            duxTextView4 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, R.id.t6v);
        } else {
            duxTextView4 = null;
        }
        this.f1314J = duxTextView4;
        int[] iArrLIZ = C096D.LIZ(this.x);
        int[] iArrLIZIZ = C096D.LIZIZ(this.x);
        int iLIZJ = C096D.LIZJ(this.x);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iArrLIZ[0], GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iArrLIZ[1], GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iArrLIZ[2], GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iArrLIZ[3], GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        addView(this.B, layoutParams);
        View view8 = this.B;
        if (view8 != null) {
            view8.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iArrLIZIZ[0], GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iArrLIZIZ[1], GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iArrLIZIZ[2], GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iArrLIZIZ[3], GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        View view9 = this.B;
        if ((view9 instanceof RoundLinearLayout) && (roundLinearLayout = (RoundLinearLayout) view9) != null) {
            roundLinearLayout.setRadius(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iLIZJ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        DuxTextView duxTextView6 = this.C;
        if (duxTextView6 != null) {
            paint = duxTextView6.getPaint();
        } else {
            paint = null;
        }
        LJJJJJ(LivePhotoEditExperiments.DEFAULT, paint);
        DuxTextView duxTextView7 = this.H;
        if (duxTextView7 != null) {
            paint2 = duxTextView7.getPaint();
        } else {
            paint2 = null;
        }
        LJJJJJ(LivePhotoEditExperiments.DEFAULT, paint2);
        DuxTextView duxTextView8 = this.f1314J;
        if (duxTextView8 != null) {
            paint3 = duxTextView8.getPaint();
        }
        LJJJJJ(LivePhotoEditExperiments.DEFAULT, paint3);
        DuxTextView duxTextView9 = this.C;
        if (duxTextView9 != null) {
            C09FK.LIZ(duxTextView9, 12.0f);
        }
        DuxTextView duxTextView10 = this.H;
        if (duxTextView10 != null) {
            C09FK.LIZ(duxTextView10, 14.0f);
        }
        DuxTextView duxTextView11 = this.I;
        if (duxTextView11 != null) {
            C09FK.LIZ(duxTextView11, 12.0f);
        }
        DuxTextView duxTextView12 = this.f1314J;
        if (duxTextView12 != null) {
            C09FK.LIZ(duxTextView12, 14.0f);
        }
        if (PoiBigFontExperiment.LIZ() && (duxTextView5 = this.f1314J) != null) {
            C1111104Gc.LIZ(64, 28, duxTextView5);
        }
    }

    @Override // X.InterfaceC20787516Fy
    public void onImShareDialogEvent(boolean z) {
        C096R.onImShareDialogEvent(this, z);
    }

    @Override // X.InterfaceC20787516Fy
    public final void bK(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
    }

    @Override // X.InterfaceC20787516Fy
    public final void wn(C1001440c3f event) {
        Intrinsics.checkNotNullParameter(event, "event");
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
                CatcherTrace.reportThrowable(e, "c.b.lo.p.new1.com3.PoiMerchantFollowDitoView", "com_bytedance_locallife_poi_newdetail_component_PoiMerchantFollowDitoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJJJJJL(boolean z) {
        Drawable drawableLIZ;
        DuxTextView duxTextView = this.f1314J;
        if (duxTextView != null) {
            if (z) {
                drawableLIZ = C835750Wji.LIZ(new ALambdaS921S0100000_37(this, 269));
            } else {
                drawableLIZ = C835750Wji.LIZ(new ALambdaS921S0100000_37(this, 270));
            }
            duxTextView.setBackground(drawableLIZ);
        }
        CharSequence text = null;
        if (z) {
            DuxTextView duxTextView2 = this.f1314J;
            if (duxTextView2 != null) {
                Context context = getContext();
                if (context != null) {
                    text = context.getText(R.string.__res_0x7f116916);
                }
                duxTextView2.setText(text);
            }
            DuxTextView duxTextView3 = this.f1314J;
            if (duxTextView3 != null) {
                duxTextView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f06023b));
                return;
            }
            return;
        }
        DuxTextView duxTextView4 = this.f1314J;
        if (duxTextView4 != null) {
            Context context2 = getContext();
            if (context2 != null) {
                text = context2.getText(R.string.__res_0x7f116914);
            }
            duxTextView4.setText(text);
        }
        DuxTextView duxTextView5 = this.f1314J;
        if (duxTextView5 == null) {
            return;
        }
        duxTextView5.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060226));
    }

    public final void LJJJJIZL(String str) {
        String str2;
        String str3;
        String str4;
        String backendType;
        String poiId;
        String merchantUserid;
        String merchantUserid2;
        PoiMerchantFollowData poiMerchantFollowDataLIZJ;
        PoiMerchantFollowData poiMerchantFollowDataLIZJ2;
        PoiMerchantFollowData poiMerchantFollowDataLIZJ3;
        C1909230zfq c1909230zfq = new C1909230zfq();
        c1909230zfq.LJ("enter_from", "poi_page");
        c1909230zfq.LJ("enter_method", "click_button");
        PoiBundle poiBundle = this.v;
        String merchantAccountId = null;
        if (poiBundle != null) {
            str2 = poiBundle.from;
        } else {
            str2 = null;
        }
        c1909230zfq.LJ("poi_enter_page", str2);
        PoiBundle poiBundle2 = this.v;
        if (poiBundle2 != null) {
            str3 = poiBundle2.enterMethod;
        } else {
            str3 = null;
        }
        c1909230zfq.LJ("poi_enter_method", str3);
        PoiBundle poiBundle3 = this.v;
        if (poiBundle3 != null) {
            str4 = poiBundle3.sessionId;
        } else {
            str4 = null;
        }
        c1909230zfq.LJ("poi_enter_id", str4);
        PoiDetail poiDetail = this.w;
        if (poiDetail != null) {
            backendType = poiDetail.getBackendType();
        } else {
            backendType = null;
        }
        c1909230zfq.LJ("poi_backend_type", backendType);
        PoiDetail poiDetail2 = this.w;
        if (poiDetail2 != null) {
            poiId = poiDetail2.getPoiId();
        } else {
            poiId = null;
        }
        c1909230zfq.LJ("poi_id", poiId);
        C977530bR6 model = getModel();
        if (model != null && (poiMerchantFollowDataLIZJ3 = model.LIZJ()) != null) {
            merchantUserid = poiMerchantFollowDataLIZJ3.getMerchantUserid();
        } else {
            merchantUserid = null;
        }
        c1909230zfq.LJ("merchant_user_id", merchantUserid);
        C977530bR6 model2 = getModel();
        if (model2 != null && (poiMerchantFollowDataLIZJ2 = model2.LIZJ()) != null) {
            merchantUserid2 = poiMerchantFollowDataLIZJ2.getMerchantUserid();
        } else {
            merchantUserid2 = null;
        }
        c1909230zfq.LJ("to_user_id", merchantUserid2);
        C977530bR6 model3 = getModel();
        if (model3 != null && (poiMerchantFollowDataLIZJ = model3.LIZJ()) != null) {
            merchantAccountId = poiMerchantFollowDataLIZJ.getMerchantAccountId();
        }
        c1909230zfq.LJ("account_id", merchantAccountId);
        c1909230zfq.LJ("button_type", "follow_type");
        Map<String, String> map = c1909230zfq.LIZ;
        Intrinsics.checkNotNullExpressionValue(map, "newBuilder()\n           …\")\n            .builder()");
        C1015280cPz.LIZJ(str, map);
    }

    @Override // X.InterfaceC20787516Fy
    public void onJsEvent(String str, JSONObject jSONObject) {
        C096R.onJsEvent(this, str, jSONObject);
    }

    @Override // X.InterfaceC20787516Fy
    public void onPoiComboCollectEvent(String str, String str2) {
        C096R.onPoiComboCollectEvent(this, str, str2);
    }

    public final void LJJJJJ(int i, Paint paint) {
        boolean z;
        if (Build.VERSION.SDK_INT >= 28 && paint != null) {
            Typeface typeface = paint.getTypeface();
            Typeface typeface2 = paint.getTypeface();
            if (typeface2 != null && typeface2.getStyle() == 2) {
                z = true;
            } else {
                z = false;
            }
            paint.setTypeface(Typeface.create(typeface, LivePhotoEditExperiments.DEFAULT, z));
        }
    }

    @Override // X.InterfaceC20787516Fy
    public void onAwemeVideoEvent(int i, String str, Object obj) {
        C096R.onAwemeVideoEvent(this, i, str, obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnonymousClass0967(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.z = true;
        this.K = HostServiceUtilsKt.LJIJI();
    }

    @Override // X.InterfaceC20787516Fy
    public void onCollectEvent(String str, int i, boolean z, boolean z2, String str2, int i2) {
        View view;
        PoiBundle poiBundle = this.v;
        if (poiBundle != null && i != 0 && z && Intrinsics.areEqual(str, poiBundle.poiId) && (view = this.B) != null && view.getVisibility() == 8) {
            TimonTransmit.android_view_View_post(this, new RunnableC1423405av(this));
        }
    }
}
