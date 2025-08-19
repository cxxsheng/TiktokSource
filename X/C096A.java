package X;

import Y.AConsumerS92S0100000_4;
import android.content.Context;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.AppCompatImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.dito.baseview.RoundLinearLayout;
import com.bytedance.locallife.dito.core.BaseDitoView;
import com.bytedance.locallife.model.poi.resp.PoiDetail;
import com.bytedance.locallife.model.poi.resp.SimplePoiInfoStruct;
import com.bytedance.locallife.poi.newdetail.api.PoiCollectRecommendApi;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import defpackage.v2;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONObject;

/* renamed from: X.096A, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C096A extends BaseDitoView<C1908780zf7> implements InterfaceC20787516Fy {
    public AppCompatImageView A;
    public final Map<String, C096F> B;
    public int C;
    public int D;
    public List<SimplePoiInfoStruct> E;
    public PoiBundle F;
    public PoiDetail G;
    public C1914320zo3 H;
    public final Set<String> I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f1315J;
    public final AnonymousClass0968 K;
    public DuxTextView v;
    public DuxTextView w;
    public RelativeLayout x;
    public LinearLayout y;
    public RoundLinearLayout z;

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
    public final void LJJIL() {
        super.LJJIL();
        if (this.f1315J) {
            this.f1315J = false;
            LJJJJIZL();
        }
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void onDestroy() {
        super.onDestroy();
        this.K.LIZ(this);
    }

    public final void LJJJJIZL() {
        PoiBundle poiBundle = this.F;
        if (poiBundle == null) {
            return;
        }
        PoiCollectRecommendApi.LIZ.getClass();
        ((PoiCollectRecommendApi) HostServiceUtilsKt.LJJIJLIJ().create(HostServiceUtilsKt.LJJIJLIJ().LIZIZ(), PoiCollectRecommendApi.class)).requestCollectRecommendList(poiBundle.poiId, 0, 3).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS92S0100000_4(this, 6));
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void onCreate() {
        PoiBundle poiBundle;
        PoiDetail poiDetail;
        C1914320zo3 c1914320zo3;
        View viewLIZ;
        C1018920cVr c1018920cVr;
        super.onCreate();
        Object obj = getDitoViewModel().A.get("poi_bundle");
        RoundLinearLayout roundLinearLayout = null;
        if (obj instanceof PoiBundle) {
            poiBundle = (PoiBundle) obj;
        } else {
            poiBundle = null;
        }
        this.F = poiBundle;
        Object obj2 = getDitoViewModel().A.get("poi_detail");
        if (obj2 instanceof PoiDetail) {
            poiDetail = (PoiDetail) obj2;
        } else {
            poiDetail = null;
        }
        this.G = poiDetail;
        Object obj3 = getDitoViewModel().A.get("card_style");
        if (obj3 instanceof C1914320zo3) {
            c1914320zo3 = (C1914320zo3) obj3;
        } else {
            c1914320zo3 = null;
        }
        this.H = c1914320zo3;
        Object obj4 = getDitoViewModel().A.get("inflater_manager");
        if ((obj4 instanceof C1018920cVr) && (c1018920cVr = (C1018920cVr) obj4) != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            viewLIZ = c1018920cVr.LIZ(context, R.layout.__res_0x7f0d2d09, this);
        } else {
            viewLIZ = null;
        }
        int[] iArrLIZ = C096D.LIZ(this.H);
        int[] iArrLIZIZ = C096D.LIZIZ(this.H);
        int iLIZJ = C096D.LIZJ(this.H);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iArrLIZ[0], GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iArrLIZ[1], GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iArrLIZ[2], GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iArrLIZ[3], GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        addView(viewLIZ, layoutParams);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._2d__res_0x7f0ab8b5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(R.id.tv_guess_u_wanna_go)");
        this.v = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tw5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(R.id.poi_component_container)");
        this.z = (RoundLinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.t56);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(R.id.poi_ll_collect_recommend)");
        this.x = (RelativeLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tvz);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(R.id.poi_collect_recommend_list)");
        this.y = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tvy);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(R.id.poi_collect_recommend_back)");
        this.A = (AppCompatImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tv0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(R.id.poi_collect_recommend_title)");
        this.w = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        RelativeLayout relativeLayout = this.x;
        if (relativeLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("poi_ll_collect_recommend");
            relativeLayout = null;
        }
        relativeLayout.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iArrLIZIZ[0], GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iArrLIZIZ[1], GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iArrLIZIZ[2], GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0);
        DuxTextView duxTextView = this.v;
        if (duxTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tv_guess_u_wanna_go");
            duxTextView = null;
        }
        duxTextView.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iArrLIZIZ[0], GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iArrLIZIZ[0], GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0);
        LinearLayout linearLayout = this.y;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("poi_collect_recommend_list");
            linearLayout = null;
        }
        linearLayout.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iArrLIZIZ[0], GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iArrLIZIZ[2], GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iArrLIZIZ[3] - 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        RoundLinearLayout roundLinearLayout2 = this.z;
        if (roundLinearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("poi_component_container");
        } else {
            roundLinearLayout = roundLinearLayout2;
        }
        roundLinearLayout.setRadius(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iLIZJ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        this.K.LIZIZ(this);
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
                CatcherTrace.reportThrowable(e, "c.b.lo.p.new1.com3.PoiRecommendDitoView", "com_bytedance_locallife_poi_newdetail_component_PoiRecommendDitoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC20787516Fy
    public void onJsEvent(String str, JSONObject jSONObject) {
        C096R.onJsEvent(this, str, jSONObject);
    }

    @Override // X.InterfaceC20787516Fy
    public void onPoiComboCollectEvent(String str, String str2) {
        C096R.onPoiComboCollectEvent(this, str, str2);
    }

    @Override // X.InterfaceC20787516Fy
    public void onAwemeVideoEvent(int i, String str, Object obj) {
        C096R.onAwemeVideoEvent(this, i, str, obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C096A(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.B = new LinkedHashMap();
        this.I = new LinkedHashSet();
        this.f1315J = true;
        this.K = HostServiceUtilsKt.LJIJI();
    }

    @Override // X.InterfaceC20787516Fy
    public void onCollectEvent(String str, int i, boolean z, boolean z2, String str2, int i2) {
        C096F c096f;
        boolean z3;
        PoiBundle poiBundle = this.F;
        if (poiBundle == null) {
            return;
        }
        RoundLinearLayout roundLinearLayout = this.z;
        RoundLinearLayout roundLinearLayout2 = null;
        if (roundLinearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("poi_component_container");
            roundLinearLayout = null;
        }
        if (roundLinearLayout.getVisibility() == 0 && str != null && (c096f = (C096F) ((LinkedHashMap) this.B).get(str)) != null) {
            if (i != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            c096f.c = z3;
            c096f.LIZ();
        }
        if (!z || i == 0 || !Intrinsics.areEqual(str, poiBundle.poiId)) {
            return;
        }
        RoundLinearLayout roundLinearLayout3 = this.z;
        if (roundLinearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("poi_component_container");
        } else {
            roundLinearLayout2 = roundLinearLayout3;
        }
        if (roundLinearLayout2.getVisibility() == 8) {
            this.C = i2;
            LJJJJIZL();
        }
    }
}
