package X;

import Y.AObjectS144S0100000_4;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.dito.core.BaseDitoView;
import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import com.bytedance.locallife.dito.data.DitoActionModel;
import com.bytedance.locallife.pdp.groupondetail.view.baseview.FlowLayout;
import com.bytedance.locallife.pdp.groupondetail.vo.ActionTriggerType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.08aN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2184408aN extends BaseDitoView<C977600bRD> {
    public final Map<View, C2184608aP> A;
    public final AObjectS144S0100000_4 B;
    public int v;
    public boolean w;
    public LinearLayout x;
    public FlowLayout y;
    public float z;

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void LJJIZ() {
        super.LJJIZ();
        LJJJJJ();
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void LJJIL() {
        C977600bRD model;
        C2028407qJ c2028407qJLIZJ;
        List<C2182908a8> listLIZIZ;
        super.LJJIL();
        if (!this.w && (model = getModel()) != null && (c2028407qJLIZJ = model.LIZJ()) != null && (listLIZIZ = c2028407qJLIZJ.LIZIZ()) != null && listLIZIZ.size() > 0 && !C966550b9O.LIZ()) {
            getDataCenter().LJJJJZI(1, "dialog_top_event").observe(this, this.B);
        }
        LJJJJJ();
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void LJJJI() {
        C977600bRD model;
        C2028407qJ c2028407qJLIZJ;
        List<C2182908a8> listLIZIZ;
        super.LJJJI();
        if (!this.w && (model = getModel()) != null && (c2028407qJLIZJ = model.LIZJ()) != null && (listLIZIZ = c2028407qJLIZJ.LIZIZ()) != null && listLIZIZ.size() > 0) {
            getDataCenter().LJJJJZI(1, "dialog_top_event").removeObserver(this.B);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0061  */
    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate() {
        /*
            r4 = this;
            super.onCreate()
            com.bytedance.locallife.dito.core.viewmodel.DitoViewModel r0 = r4.getDitoViewModel()
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Object> r1 = r0.A
            java.lang.String r0 = "inflater_manager"
            java.lang.Object r2 = r1.get(r0)
            boolean r0 = r2 instanceof X.C1018880cVn
            r3 = 0
            if (r0 == 0) goto L63
            X.0cVn r2 = (X.C1018880cVn) r2
            if (r2 == 0) goto L63
            android.content.Context r1 = r4.getContext()
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r0 = 2131566987(0x7f0d218b, float:1.8759531E38)
            android.view.View r2 = r2.LIZ(r1, r0, r4)
            if (r2 == 0) goto L64
            r0 = 2131378678(0x7f0a41f6, float:1.8377595E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r2, r0)
            android.widget.LinearLayout r0 = (android.widget.LinearLayout) r0
        L33:
            r4.x = r0
            if (r2 == 0) goto L61
            r0 = 2131380026(0x7f0a473a, float:1.838033E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r2, r0)
            com.bytedance.locallife.pdp.groupondetail.view.baseview.FlowLayout r0 = (com.bytedance.locallife.pdp.groupondetail.view.baseview.FlowLayout) r0
        L40:
            r4.y = r0
            com.bytedance.locallife.dito.core.viewmodel.DitoViewModel r0 = r4.getDitoViewModel()
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Object> r1 = r0.A
            java.lang.String r0 = "view_screen_is_full"
            java.lang.Object r1 = r1.get(r0)
            boolean r0 = r1 instanceof java.lang.Boolean
            if (r0 == 0) goto L53
            r3 = r1
        L53:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            r0 = r0 ^ 1
            r4.w = r0
            r4.addView(r2)
            return
        L61:
            r0 = r3
            goto L40
        L63:
            r2 = r3
        L64:
            r0 = r3
            goto L33
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2184408aN.onCreate():void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJJJJJ() {
        int iHashCode;
        C977600bRD model;
        C2028407qJ c2028407qJLIZJ;
        List<C2182908a8> listLIZIZ;
        C2028407qJ c2028407qJLIZJ2;
        List<C2182908a8> listLIZIZ2;
        FlowLayout flowLayout;
        C2028407qJ c2028407qJLIZJ3;
        List<C2182908a8> listLIZ;
        int iIntValue;
        int iIntValue2;
        Integer numLIZIZ;
        Integer numLIZJ;
        Map<String, List<C2184708aQ>> mapLIZ;
        List<C2184708aQ> list;
        C2028407qJ c2028407qJLIZJ4;
        C2028407qJ c2028407qJLIZJ5;
        C977600bRD model2 = getModel();
        if (model2 != null && (c2028407qJLIZJ5 = model2.LIZJ()) != null && c2028407qJLIZJ5.hashCode() == this.v) {
            return;
        }
        C977600bRD model3 = getModel();
        if (model3 != null && (c2028407qJLIZJ4 = model3.LIZJ()) != null) {
            iHashCode = c2028407qJLIZJ4.hashCode();
        } else {
            iHashCode = 0;
        }
        this.v = iHashCode;
        LinearLayout linearLayout = this.x;
        if (linearLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout);
        }
        ((LinkedHashMap) this.A).clear();
        C977600bRD model4 = getModel();
        if (model4 != null && (c2028407qJLIZJ3 = model4.LIZJ()) != null && (listLIZ = c2028407qJLIZJ3.LIZ()) != null) {
            for (C2182908a8 c2182908a8 : listLIZ) {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "context");
                View viewLIZ = C2182508a4.LIZ(c2182908a8, context);
                if (viewLIZ != null) {
                    C2184208aL c2184208aLLIZLLL = C2182508a4.LIZLLL(c2182908a8);
                    if (c2184208aLLIZLLL != null && (mapLIZ = c2184208aLLIZLLL.LIZ()) != null && (list = mapLIZ.get(ActionTriggerType.EXPOSE.getType())) != null && list.size() > 0) {
                        this.A.put(viewLIZ, new C2184608aP(c2182908a8));
                    }
                    LinearLayout linearLayout2 = this.x;
                    if (linearLayout2 != null) {
                        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                        C2184208aL c2184208aLLIZLLL2 = C2182508a4.LIZLLL(c2182908a8);
                        if (c2184208aLLIZLLL2 != null && (numLIZJ = c2184208aLLIZLLL2.LIZJ()) != null) {
                            iIntValue = numLIZJ.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        int iLIZIZ = C1906080zal.LIZIZ(Integer.valueOf(iIntValue));
                        C2184208aL c2184208aLLIZLLL3 = C2182508a4.LIZLLL(c2182908a8);
                        if (c2184208aLLIZLLL3 != null && (numLIZIZ = c2184208aLLIZLLL3.LIZIZ()) != null) {
                            iIntValue2 = numLIZIZ.intValue();
                        } else {
                            iIntValue2 = 0;
                        }
                        layoutParams.setMargins(0, iLIZIZ, 0, C1906080zal.LIZIZ(Integer.valueOf(iIntValue2)));
                        linearLayout2.addView(viewLIZ, layoutParams);
                    }
                }
            }
        }
        int i = 8;
        if (!this.w && (model = getModel()) != null && (c2028407qJLIZJ = model.LIZJ()) != null && (listLIZIZ = c2028407qJLIZJ.LIZIZ()) != null && listLIZIZ.size() > 0 && !C966550b9O.LIZ()) {
            JSONObject jSONObject = (JSONObject) getDataCenter().LJJJJZI(1, "dialog_top_event").getValue();
            if (jSONObject != null) {
                this.z = LJJJJIZL(jSONObject);
            }
            LinearLayout linearLayout3 = this.x;
            if (linearLayout3 != null) {
                linearLayout3.setAlpha(this.z);
            }
            LinearLayout linearLayout4 = this.x;
            if (linearLayout4 != null) {
                if (this.z != 0.0f) {
                    i = 0;
                }
                linearLayout4.setVisibility(i);
            }
            FlowLayout flowLayout2 = this.y;
            if (flowLayout2 != null) {
                flowLayout2.setVisibility(0);
            }
            FlowLayout flowLayout3 = this.y;
            if (flowLayout3 != null) {
                flowLayout3.setAlpha(1 - this.z);
            }
            FlowLayout flowLayout4 = this.y;
            if (flowLayout4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(flowLayout4);
            }
            C977600bRD model5 = getModel();
            if (model5 != null && (c2028407qJLIZJ2 = model5.LIZJ()) != null && (listLIZIZ2 = c2028407qJLIZJ2.LIZIZ()) != null) {
                for (C2182908a8 c2182908a82 : listLIZIZ2) {
                    Context context2 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "context");
                    View viewLIZ2 = C2182508a4.LIZ(c2182908a82, context2);
                    if (viewLIZ2 != null && (flowLayout = this.y) != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
                        marginLayoutParams.setMargins(0, 0, C1906080zal.LIZIZ(9), C1906080zal.LIZIZ(4));
                        flowLayout.addView(viewLIZ2, marginLayoutParams);
                    }
                }
                return;
            }
            return;
        }
        LinearLayout linearLayout5 = this.x;
        if (linearLayout5 != null) {
            linearLayout5.setAlpha(1.0f);
        }
        LinearLayout linearLayout6 = this.x;
        if (linearLayout6 != null) {
            linearLayout6.setVisibility(0);
        }
        FlowLayout flowLayout5 = this.y;
        if (flowLayout5 != null) {
            flowLayout5.setVisibility(8);
        }
    }

    public static float LJJJJIZL(JSONObject jSONObject) {
        float fOptInt = jSONObject.optInt("origin_distance_to_top") - jSONObject.optInt("current_distance_to_top");
        if (fOptInt < 0.0f) {
            return 0.0f;
        }
        if (fOptInt < 40.0f) {
            return fOptInt / 40.0f;
        }
        return 1.0f;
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
                CatcherTrace.reportThrowable(e, "c.b.lo.pd.groupondetail.car.GrouponDetailCommonContentDitoView", "com_bytedance_locallife_pdp_groupondetail_card_GrouponDetailCommonContentDitoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void LJJJIL(int i) {
        Map<String, List<C2184708aQ>> mapLIZ;
        List<C2184708aQ> list;
        Map mutableMap;
        String str;
        super.LJJJIL(i);
        for (Map.Entry entry : ((LinkedHashMap) this.A).entrySet()) {
            View view = (View) entry.getKey();
            if (!((C2184608aP) entry.getValue()).LIZIZ) {
                Rect rect = new Rect();
                view.getGlobalVisibleRect(rect);
                if (rect.bottom > 0 && rect.top < C305480BrT.LIZIZ()) {
                    ((C2184608aP) entry.getValue()).LIZIZ = true;
                    C2184208aL c2184208aLLIZLLL = C2182508a4.LIZLLL(((C2184608aP) entry.getValue()).LIZ);
                    if (c2184208aLLIZLLL != null && (mapLIZ = c2184208aLLIZLLL.LIZ()) != null && (list = mapLIZ.get(ActionTriggerType.EXPOSE.getType())) != null) {
                        for (C2184708aQ c2184708aQ : list) {
                            DitoViewModel ditoViewModel = getDitoViewModel();
                            String strLIZIZ = c2184708aQ.LIZIZ();
                            Map<String, Object> mapLIZ2 = c2184708aQ.LIZ();
                            if (mapLIZ2 != null) {
                                mutableMap = MapsKt__MapsKt.toMutableMap(mapLIZ2);
                            } else {
                                mutableMap = null;
                            }
                            DitoActionModel ditoActionModel = new DitoActionModel(strLIZIZ, mutableMap, null);
                            C977600bRD model = getModel();
                            if (model != null) {
                                str = model.LIZIZ.LIZIZ;
                            } else {
                                str = null;
                            }
                            ditoViewModel.LJIJJLI(new C1911960zkF(ditoActionModel, str, getModel(), (Map) null, 24));
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2184408aN(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.w = true;
        this.A = new LinkedHashMap();
        this.B = new AObjectS144S0100000_4(this, 290);
    }
}
