package com.bytedance.android.livesdk.interactivity.medialink.ui;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.common.AnchorPauseTipsView;
import com.bytedance.android.livesdk.interactivity.medialink.ui.window.WindowLayoutType;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class MediaMultiAnchorPauseTipsView extends AnchorPauseTipsView {
    public final TextView e;
    public final TextView f;
    public WindowLayoutType g;

    @Override // com.bytedance.android.livesdk.common.AnchorPauseTipsView
    public int getLayoutResource() {
        return R.layout.__res_0x7f0d3f53;
    }

    public final TextView getContent() {
        return this.f;
    }

    public final TextView getTitle() {
        return this.e;
    }

    @Override // com.bytedance.android.livesdk.common.AnchorPauseTipsView, androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.med2.ui.MediaMultiAnchorPauseTipsView", "com_bytedance_android_livesdk_interactivity_medialink_ui_MediaMultiAnchorPauseTipsView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setWindowLayoutType(WindowLayoutType windowLayoutType) {
        Intrinsics.checkNotNullParameter(windowLayoutType, "windowLayoutType");
        if (this.g == windowLayoutType) {
            return;
        }
        this.g = windowLayoutType;
        if (windowLayoutType == WindowLayoutType.EnlargeSmall) {
            this.e.setTextSize(1, 11.0f);
            this.f.setTextSize(1, 8.0f);
        } else {
            this.e.setTextSize(1, 15.0f);
            this.f.setTextSize(1, 11.0f);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MediaMultiAnchorPauseTipsView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaMultiAnchorPauseTipsView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.vz6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.e = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.d_0_res_0x7f0a2066);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.f = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.g = WindowLayoutType.Normal;
    }
}
