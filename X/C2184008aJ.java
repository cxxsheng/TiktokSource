package X;

import Y.ACListenerS42S0100000_4;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.dito.core.BaseDitoView;
import com.bytedance.locallife.pdp.groupondetail.view.GrouponDetailImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08aJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2184008aJ extends BaseDitoView<C977610bRE> {
    public GrouponDetailImageView v;
    public final C2184508aO w;
    public Map<String, String> x;

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void LJJIL() {
        C2184108aK c2184108aKLIZJ;
        int iIntValue;
        super.LJJIL();
        C977610bRE model = getModel();
        if (model != null && (c2184108aKLIZJ = model.LIZJ()) != null) {
            GrouponDetailImageView grouponDetailImageView = this.v;
            if (grouponDetailImageView != null) {
                grouponDetailImageView.setVO(c2184108aKLIZJ);
            }
            GrouponDetailImageView grouponDetailImageView2 = this.v;
            if (grouponDetailImageView2 != null) {
                ViewGroup.LayoutParams layoutParams = grouponDetailImageView2.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                int iLIZIZ = C1906080zal.LIZIZ(12);
                Integer numLIZJ = c2184108aKLIZJ.LIZJ();
                int iIntValue2 = 0;
                if (numLIZJ != null) {
                    iIntValue = numLIZJ.intValue();
                } else {
                    iIntValue = 0;
                }
                int iLIZIZ2 = C1906080zal.LIZIZ(Integer.valueOf(iIntValue));
                int iLIZIZ3 = C1906080zal.LIZIZ(12);
                Integer numLIZIZ = c2184108aKLIZJ.LIZIZ();
                if (numLIZIZ != null) {
                    iIntValue2 = numLIZIZ.intValue();
                }
                marginLayoutParams.setMargins(iLIZIZ, iLIZIZ2, iLIZIZ3, C1906080zal.LIZIZ(Integer.valueOf(iIntValue2)));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(grouponDetailImageView2, marginLayoutParams);
            }
        }
        GrouponDetailImageView grouponDetailImageView3 = this.v;
        if (grouponDetailImageView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(grouponDetailImageView3, new ACListenerS42S0100000_4(this, 613));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0048  */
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
            java.lang.Object r3 = r1.get(r0)
            boolean r0 = r3 instanceof X.C1018880cVn
            r2 = 0
            if (r0 == 0) goto L4e
            X.0cVn r3 = (X.C1018880cVn) r3
            if (r3 == 0) goto L4e
            android.content.Context r1 = r4.getContext()
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r0 = 2131566990(0x7f0d218e, float:1.8759537E38)
            android.view.View r1 = r3.LIZ(r1, r0, r4)
            if (r1 == 0) goto L4f
            r0 = 2131377753(0x7f0a3e59, float:1.837572E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            com.bytedance.locallife.pdp.groupondetail.view.GrouponDetailImageView r0 = (com.bytedance.locallife.pdp.groupondetail.view.GrouponDetailImageView) r0
        L33:
            r4.v = r0
            r4.addView(r1)
            com.bytedance.locallife.dito.core.viewmodel.DitoViewModel r0 = r4.getDitoViewModel()
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Object> r1 = r0.A
            java.lang.String r0 = "goods_detail_schema_params"
            java.lang.Object r1 = r1.get(r0)
            boolean r0 = r1 instanceof java.util.Map
            if (r0 == 0) goto L4b
            r2 = r1
            java.util.Map r2 = (java.util.Map) r2
        L4b:
            r4.x = r2
            return
        L4e:
            r1 = r2
        L4f:
            r0 = r2
            goto L33
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2184008aJ.onCreate():void");
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void LJJJIL(int i) {
        super.LJJJIL(i);
        this.w.LIZ(getDitoViewModel(), getModel());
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
                CatcherTrace.reportThrowable(e, "c.b.lo.pd.groupondetail.car.GrouponDetailImageDitoView", "com_bytedance_locallife_pdp_groupondetail_card_GrouponDetailImageDitoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2184008aJ(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.w = new C2184508aO();
    }
}
