package X;

import Y.ATListenerS615S0100000_4;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.locallife.dito.core.BaseDitoView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08YX, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08YX extends BaseDitoView<C1909050zfY> {
    public float A;
    public View v;
    public final int w;
    public float x;
    public float y;
    public float z;

    public final float getMotionDownX() {
        return this.x;
    }

    public final float getMotionDownY() {
        return this.y;
    }

    public final float getMotionUpX() {
        return this.z;
    }

    public final float getMotionUpY() {
        return this.A;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0058  */
    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIL() {
        /*
            r3 = this;
            super.LJJIL()
            com.bytedance.locallife.dito.model.BaseDitoModel r0 = r3.getModel()
            if (r0 == 0) goto L58
            java.lang.Object r0 = r0.LIZJ()
            X.08Xs r0 = (X.C2176108Xs) r0
            if (r0 == 0) goto L58
            java.lang.Integer r0 = r0.LIZIZ()
            if (r0 == 0) goto L58
            int r1 = r0.intValue()
            r0 = 3
            if (r1 == r0) goto L41
            r0 = 4
            if (r1 != r0) goto L58
            android.content.Context r0 = r3.getContext()
            int r2 = X.C1918330zuW.LJFF(r0)
        L29:
            int r0 = r3.w
            if (r2 == r0) goto L40
            android.view.View r0 = r3.v
            if (r0 == 0) goto L40
            android.view.ViewGroup$LayoutParams r1 = r0.getLayoutParams()
            if (r1 == 0) goto L40
            r1.height = r2
            android.view.View r0 = r3.v
            if (r0 == 0) goto L40
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r0, r1)
        L40:
            return
        L41:
            android.content.Context r0 = r3.getContext()
            int r0 = com.bytedance.ies.dmt.ui.utils.ScreenUtils.getScreenWidth(r0)
            int r2 = r0 / 2
            android.content.Context r1 = r3.getContext()
            r0 = 1094713344(0x41400000, float:12.0)
            float r0 = com.bytedance.common.utility.UIUtils.dip2Px(r1, r0)
            int r0 = (int) r0
            int r2 = r2 - r0
            goto L29
        L58:
            com.bytedance.locallife.dito.model.BaseDitoModel r0 = r3.getModel()
            if (r0 == 0) goto L7b
            java.lang.Object r0 = r0.LIZJ()
            X.08Xs r0 = (X.C2176108Xs) r0
            if (r0 == 0) goto L7b
            java.lang.Integer r0 = r0.LIZ()
            if (r0 == 0) goto L7b
            int r0 = r0.intValue()
        L70:
            android.content.Context r1 = r3.getContext()
            float r0 = (float) r0
            float r0 = com.bytedance.common.utility.UIUtils.dip2Px(r1, r0)
            int r2 = (int) r0
            goto L29
        L7b:
            r0 = 108(0x6c, float:1.51E-43)
            goto L70
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C08YX.LJJIL():void");
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void onCreate() {
        ViewGroup.LayoutParams layoutParams;
        C1018920cVr c1018920cVr;
        super.onCreate();
        Object obj = getDitoViewModel().A.get("inflater_manager");
        View viewLIZ = null;
        if ((obj instanceof C1018920cVr) && (c1018920cVr = (C1018920cVr) obj) != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            viewLIZ = c1018920cVr.LIZ(context, R.layout.__res_0x7f0d2d1d, this);
        }
        this.v = viewLIZ;
        addView(viewLIZ);
        View view = this.v;
        if (view != null && (layoutParams = view.getLayoutParams()) != null) {
            layoutParams.height = this.w;
            View view2 = this.v;
            if (view2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams);
            }
        }
        View view3 = this.v;
        if (view3 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view3, new ATListenerS615S0100000_4(this, 4));
        }
    }

    public final void setMotionDownX(float f) {
        this.x = f;
    }

    public final void setMotionDownY(float f) {
        this.y = f;
    }

    public final void setMotionUpX(float f) {
        this.z = f;
    }

    public final void setMotionUpY(float f) {
        this.A = f;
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
                CatcherTrace.reportThrowable(e, "c.b.lo.p.dit.p.com3.PoiPlaceholderDitoView", "com_bytedance_locallife_poi_dito_poi_component_PoiPlaceholderDitoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C08YX(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.w = (int) UIUtils.dip2Px(context, 108.0f);
    }
}
