package com.bytedance.android.gamecp.business.floatwindow.installguide.banner;

import X.C0XNL;
import X.C826900WPd;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes23.dex */
public class DotsView extends LinearLayout {
    public List<ImageView> a;
    public int b;
    public int c;
    public int d;

    public final void LIZ(int i) {
        int i2;
        for (int i3 = 0; i3 < this.b; i3++) {
            if (i3 == i) {
                i2 = this.c;
            } else {
                i2 = this.d;
            }
            this.a.get(i3).setImageDrawable(C826900WPd.LJFF(i2));
        }
    }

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
                CatcherTrace.reportThrowable(e, "c.b.a.g.bu.fl.ins36.ban.DotsView", "com_bytedance_android_gamecp_business_floatwindow_installguide_banner_DotsView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setNumberOfPage(int i) {
        this.b = i;
        this.a = new ArrayList();
        for (int i2 = 0; i2 < this.b; i2++) {
            ImageView imageView = new ImageView(getContext());
            imageView.setImageDrawable(C826900WPd.LJFF(this.d));
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.leftMargin = C826900WPd.LIZIZ(6.0f);
            addView(imageView, layoutParams);
            this.a.add(imageView);
        }
        LIZ(0);
    }

    public DotsView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
