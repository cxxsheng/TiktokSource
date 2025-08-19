package com.bytedance.android.live.liveinteract.view;

import X.C0Q6W;
import X.C0Q7B;
import X.C0XNL;
import X.C1621630sBy;
import X.C309360Bxj;
import X.C309430Bxq;
import X.C844403Bn;
import X.InterfaceC309660ByD;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.utils.TimeUtil;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class PaidLinkCountDownView extends AppCompatTextView implements InterfaceC309660ByD {
    public final Context a;
    public final C844403Bn b;
    public int c;

    @Override // X.InterfaceC309660ByD
    public final void LIZJ() {
        String strLIZ;
        int i = this.c - 1;
        this.c = i;
        if (i > 0) {
            strLIZ = TimeUtil.LIZ(i);
        } else {
            strLIZ = "--:--";
        }
        setText(strLIZ);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        boolean zBooleanValue;
        C0Q7B themeManager;
        super.onAttachedToWindow();
        if (C309430Bxq.LJIILL() && (this.a instanceof AppCompatActivity)) {
            Boolean boolIsAnchor = C309360Bxj.LJIIJ().isAnchor();
            if (boolIsAnchor != null) {
                zBooleanValue = boolIsAnchor.booleanValue();
            } else {
                zBooleanValue = false;
            }
            IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
            if (iInteractService != null && (themeManager = iInteractService.getThemeManager(zBooleanValue)) != null) {
                themeManager.LJIILIIL(2, (LifecycleOwner) this.a, this.b);
            }
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        boolean zBooleanValue;
        C0Q7B themeManager;
        super.onDetachedFromWindow();
        if (C309430Bxq.LJIILL() && ((Boolean) C0Q6W.X2.getValue(null, C0Q6W.LIZ[436])).booleanValue() && (this.a instanceof AppCompatActivity)) {
            Boolean boolIsAnchor = C309360Bxj.LJIIJ().isAnchor();
            if (boolIsAnchor != null) {
                zBooleanValue = boolIsAnchor.booleanValue();
            } else {
                zBooleanValue = false;
            }
            IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
            if (iInteractService != null && (themeManager = iInteractService.getThemeManager(zBooleanValue)) != null) {
                themeManager.LJFF(this.b, 2);
            }
        }
    }

    public final void setOriginTime(int i) {
        setText(TimeUtil.LIZ(i));
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.v.PaidLinkCountDownView", "com_bytedance_android_live_liveinteract_view_PaidLinkCountDownView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaidLinkCountDownView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaidLinkCountDownView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.b = C844403Bn.a;
        setPadding(C1621630sBy.LIZJ(2.0f), C1621630sBy.LIZJ(1.0f), C1621630sBy.LIZJ(2.0f), C1621630sBy.LIZJ(1.0f));
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80000000"));
        gradientDrawable.setCornerRadius(UtilityKotlinExtentionsKt.LJIIJ(10));
        setBackground(gradientDrawable);
        setTextSize(9.0f);
    }
}
