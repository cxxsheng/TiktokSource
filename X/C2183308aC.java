package X;

import Y.AObjectS144S0100000_4;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.locallife.dito.core.BaseDitoView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08aC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2183308aC extends BaseDitoView<C977590bRC> {
    public int v;
    public boolean w;
    public DuxTextView x;
    public float y;
    public final AObjectS144S0100000_4 z;

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void LJJIL() {
        super.LJJIL();
        LJJJJIZL();
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void LJJIZ() {
        super.LJJIZ();
        LJJJJIZL();
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void LJJJI() {
        C977590bRC model;
        C2183408aD c2183408aDLIZJ;
        super.LJJJI();
        if (!this.w && (model = getModel()) != null && (c2183408aDLIZJ = model.LIZJ()) != null && c2183408aDLIZJ.LIZLLL()) {
            getDataCenter().LJJJJZI(1, "dialog_top_event").removeObserver(this.z);
        }
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void onCreate() {
        super.onCreate();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        DuxTextView duxTextView = new DuxTextView(context, null, 0);
        duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF161823"));
        duxTextView.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(duxTextView.getContext().getResources(), R.color.white));
        C2182508a4.LJFF(duxTextView, 600);
        this.x = duxTextView;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(C1906080zal.LIZIZ(12), 0, C1906080zal.LIZIZ(12), 0);
        addView(duxTextView, layoutParams);
        Object obj = getDitoViewModel().A.get("view_screen_is_full");
        if (!(obj instanceof Boolean)) {
            obj = null;
        }
        this.w = !Intrinsics.areEqual(obj, Boolean.FALSE);
    }

    public final void LJJJJIZL() {
        int iHashCode;
        int iIntValue;
        C2183408aD c2183408aDLIZJ;
        Integer numLIZIZ;
        C2183408aD c2183408aDLIZJ2;
        Integer numLIZJ;
        C977590bRC model;
        C2183408aD c2183408aDLIZJ3;
        String strLJ;
        C2183408aD c2183408aDLIZJ4;
        C2183408aD c2183408aDLIZJ5;
        C2183408aD c2183408aDLIZJ6;
        C977590bRC model2 = getModel();
        int iIntValue2 = 0;
        if (model2 != null && (c2183408aDLIZJ6 = model2.LIZJ()) != null && c2183408aDLIZJ6.hashCode() == this.v) {
            return;
        }
        C977590bRC model3 = getModel();
        if (model3 != null && (c2183408aDLIZJ5 = model3.LIZJ()) != null) {
            iHashCode = c2183408aDLIZJ5.hashCode();
        } else {
            iHashCode = 0;
        }
        this.v = iHashCode;
        DuxTextView duxTextView = this.x;
        if (duxTextView != null) {
            C977590bRC model4 = getModel();
            if (model4 != null && (c2183408aDLIZJ4 = model4.LIZJ()) != null) {
                strLJ = c2183408aDLIZJ4.LJ();
            } else {
                strLJ = null;
            }
            duxTextView.setText(strLJ);
        }
        if (!this.w && (model = getModel()) != null && (c2183408aDLIZJ3 = model.LIZJ()) != null && c2183408aDLIZJ3.LIZLLL()) {
            DuxTextView duxTextView2 = this.x;
            if (duxTextView2 != null) {
                duxTextView2.setPadding(C1906080zal.LIZIZ(12), 0, C1906080zal.LIZIZ(12), C1906080zal.LIZIZ(4));
            }
            DuxTextView duxTextView3 = this.x;
            if (duxTextView3 != null) {
                duxTextView3.setTextSize(2, C2182508a4.LIZIZ() * 14.0f);
            }
            getDataCenter().LJJJJZI(1, "dialog_top_event").observe(this, this.z);
            return;
        }
        DuxTextView duxTextView4 = this.x;
        if (duxTextView4 != null) {
            duxTextView4.setTextSize(2, C2182508a4.LIZIZ() * 16.0f);
        }
        DuxTextView duxTextView5 = this.x;
        if (duxTextView5 == null) {
            return;
        }
        int iLIZIZ = C1906080zal.LIZIZ(12);
        C977590bRC model5 = getModel();
        if (model5 != null && (c2183408aDLIZJ2 = model5.LIZJ()) != null && (numLIZJ = c2183408aDLIZJ2.LIZJ()) != null) {
            iIntValue = numLIZJ.intValue();
        } else {
            iIntValue = 0;
        }
        int iLIZIZ2 = C1906080zal.LIZIZ(Integer.valueOf(iIntValue));
        int iLIZIZ3 = C1906080zal.LIZIZ(12);
        C977590bRC model6 = getModel();
        if (model6 != null && (c2183408aDLIZJ = model6.LIZJ()) != null && (numLIZIZ = c2183408aDLIZJ.LIZIZ()) != null) {
            iIntValue2 = numLIZIZ.intValue();
        }
        duxTextView5.setPadding(iLIZIZ, iLIZIZ2, iLIZIZ3, C1906080zal.LIZIZ(Integer.valueOf(iIntValue2)));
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
                CatcherTrace.reportThrowable(e, "c.b.lo.pd.groupondetail.car.CardTitleDitoView", "com_bytedance_locallife_pdp_groupondetail_card_CardTitleDitoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2183308aC(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.w = true;
        this.z = new AObjectS144S0100000_4(this, 289);
    }
}
