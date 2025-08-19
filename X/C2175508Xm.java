package X;

import Y.ACListenerS18S0200000_4;
import Y.ACListenerS42S0100000_4;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.newdetail.widget.PoiRepeatTextureBgView;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.ugc.PoiUgcUiHelperKt;
import com.ss.android.ugc.aweme.poi.ugc.component.PoiUgcRateFoldedLoadMoreModel;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.08Xm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2175508Xm extends BaseDitoView<PoiUgcRateFoldedLoadMoreModel> {
    public Map<Integer, View> v;
    public PoiBundle w;
    public TextView x;
    public boolean y;
    public C2226408h9 z;

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void LJJIL() {
        PoiUgcRateFoldedLoadMoreModel model;
        C2175608Xn c2175608XnLIZJ;
        super.LJJIL();
        if (!this.y && (model = getModel()) != null && (c2175608XnLIZJ = model.LIZJ()) != null && c2175608XnLIZJ.LIZJ()) {
            LJJJLIIL("show_comment_fold_hint");
            this.y = true;
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void onCreate() {
        PoiBundle poiBundle;
        C2226408h9 c2226408h9;
        super.onCreate();
        Object obj = getDitoViewModel().z.get("poi_bundle");
        if (obj instanceof PoiBundle) {
            poiBundle = (PoiBundle) obj;
        } else {
            poiBundle = null;
        }
        this.w = poiBundle;
        Object obj2 = getDitoViewModel().z.get("skin_style");
        if (obj2 instanceof C2226408h9) {
            c2226408h9 = (C2226408h9) obj2;
        } else {
            c2226408h9 = null;
        }
        this.z = c2226408h9;
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d29bb, this);
        View viewInflate2 = LayoutInflater.from(getContext()).inflate(R.layout.view_default_empty_list, (ViewGroup) null);
        Intrinsics.checkNotNull(viewInflate2, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView = (TextView) viewInflate2;
        textView.setGravity(17);
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060247));
        View viewInflate3 = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d4472, (ViewGroup) null);
        Intrinsics.checkNotNull(viewInflate3, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView2 = (TextView) viewInflate3;
        textView2.setGravity(17);
        textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f06024c));
        this.x = textView2;
        DmtStatusView dmtStatusView = (DmtStatusView) LJJJJZI(R.id.y0f);
        if (dmtStatusView != null) {
            DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
            builderCreateDefaultBuilder.setEmptyView(textView);
            builderCreateDefaultBuilder.setErrorView(textView2);
            dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        }
        DmtStatusView dmtStatusView2 = (DmtStatusView) LJJJJZI(R.id.y0f);
        if (dmtStatusView2 != null) {
            dmtStatusView2.setForceLightTheme(Boolean.TRUE);
        }
        PoiRepeatTextureBgView poiRepeatTextureBgView = (PoiRepeatTextureBgView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.jba);
        Intrinsics.checkNotNull(viewInflate);
        Intrinsics.checkNotNull(poiRepeatTextureBgView);
        PoiUgcUiHelperKt.LJ(viewInflate, poiRepeatTextureBgView, this.z);
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void LJJJJI() {
        String strLIZ;
        boolean z;
        boolean z2;
        C2175608Xn c2175608XnLIZJ;
        C2175608Xn c2175608XnLIZJ2;
        String strLIZ2;
        C2175608Xn c2175608XnLIZJ3;
        C2175608Xn c2175608XnLIZJ4;
        super.LJJJJI();
        PoiUgcRateFoldedLoadMoreModel model = getModel();
        if (model != null && (c2175608XnLIZJ4 = model.LIZJ()) != null) {
            strLIZ = c2175608XnLIZJ4.LIZ();
        } else {
            strLIZ = null;
        }
        if (strLIZ != null && !StringsKt__StringsKt.isBlank(strLIZ)) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            setVisibility(8);
            return;
        }
        ArrayList arrayList = new ArrayList();
        C1910320zhb c1910320zhb = (C1910320zhb) ((LinkedHashMap) getDitoViewModel().q).get("body");
        if (c1910320zhb != null) {
            C1910320zhb.LJI(arrayList, AFLambdaS356S0000000_4.get$arr$(519), c1910320zhb);
        }
        ArrayList arrayList2 = new ArrayList();
        C1910320zhb c1910320zhb2 = (C1910320zhb) ((LinkedHashMap) getDitoViewModel().q).get("body");
        if (c1910320zhb2 != null) {
            C1910320zhb.LJI(arrayList2, AFLambdaS356S0000000_4.get$arr$(520), c1910320zhb2);
        }
        if (arrayList.size() == 0 && arrayList2.isEmpty()) {
            setPadding(0, DimensUtilKt.LIZ(20), 0, 0);
        } else {
            setPadding(0, 0, 0, 0);
        }
        PoiUgcRateFoldedLoadMoreModel model2 = getModel();
        if (model2 != null && (c2175608XnLIZJ3 = model2.LIZJ()) != null && c2175608XnLIZJ3.LIZIZ()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            setVisibility(0);
            View viewLJJJJZI = LJJJJZI(R.id.pvu);
            if (viewLJJJJZI != null) {
                viewLJJJJZI.setVisibility(0);
            }
            View viewLJJJJZI2 = LJJJJZI(R.id.y0f);
            if (viewLJJJJZI2 != null) {
                viewLJJJJZI2.setVisibility(8);
            }
        } else {
            PoiUgcRateFoldedLoadMoreModel model3 = getModel();
            if (model3 != null && (c2175608XnLIZJ = model3.LIZJ()) != null && !c2175608XnLIZJ.LIZJ()) {
                setVisibility(0);
                View viewLJJJJZI3 = LJJJJZI(R.id.pvu);
                if (viewLJJJJZI3 != null) {
                    viewLJJJJZI3.setVisibility(8);
                }
                View viewLJJJJZI4 = LJJJJZI(R.id.y0f);
                if (viewLJJJJZI4 != null) {
                    viewLJJJJZI4.setVisibility(0);
                }
                DmtStatusView dmtStatusView = (DmtStatusView) LJJJJZI(R.id.y0f);
                if (dmtStatusView != null) {
                    dmtStatusView.showEmpty();
                }
            } else {
                setVisibility(0);
                View viewLJJJJZI5 = LJJJJZI(R.id.pvu);
                if (viewLJJJJZI5 != null) {
                    viewLJJJJZI5.setVisibility(0);
                }
                View viewLJJJJZI6 = LJJJJZI(R.id.y0f);
                if (viewLJJJJZI6 != null) {
                    viewLJJJJZI6.setVisibility(8);
                }
            }
        }
        PoiUgcRateFoldedLoadMoreModel model4 = getModel();
        if (model4 != null && (c2175608XnLIZJ2 = model4.LIZJ()) != null && (strLIZ2 = c2175608XnLIZJ2.LIZ()) != null) {
            ((TextView) LJJJJZI(R.id.pvu)).setText(strLIZ2);
        }
        View viewLJJJJZI7 = LJJJJZI(R.id.pvu);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLJJJJZI7, new ACListenerS18S0200000_4(viewLJJJJZI7, this, 298));
        TextView textView = this.x;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS42S0100000_4(this, 469));
        }
    }

    public final void LJJJLIIL(String str) {
        HashMap<String, String> map;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        PoiBundle poiBundle = this.w;
        if (poiBundle != null) {
            map = poiBundle.ugcMobParams;
        } else {
            map = null;
        }
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) map);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ(str, mapBuilder);
    }

    public final View LJJJJZI(int i) {
        if (this.v == null) {
            this.v = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.v.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.v.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView, com.bytedance.ies.ugc.aweme.dito.baseview.RoundFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.u.com3.PoiUgcRateFoldedLoadMore", "com_ss_android_ugc_aweme_poi_ugc_component_PoiUgcRateFoldedLoadMore_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2175508Xm(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.v = new LinkedHashMap();
    }
}
