package com.bytedance.android.gamecp.common.ui;

import X.C0XNL;
import X.C19661211pP;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes35.dex */
public class LoadingStatusView extends FrameLayout {
    public final List<View> a;
    public int b;

    public LoadingStatusView() {
        throw null;
    }

    public final void LIZIZ() {
        setStatus(1);
    }

    public final void LIZJ() {
        setStatus(2);
    }

    public final void LIZLLL() {
        setStatus(0);
    }

    public final void LIZ() {
        int i = this.b;
        if (i == -1) {
            return;
        }
        ((View) ((ArrayList) this.a).get(i)).setVisibility(4);
        this.b = -1;
    }

    private void setStatus(int i) {
        int i2 = this.b;
        if (i2 == i) {
            return;
        }
        if (i2 >= 0) {
            ((View) ((ArrayList) this.a).get(i2)).setVisibility(4);
        }
        if (((ArrayList) this.a).get(i) == null) {
            return;
        }
        ((View) ((ArrayList) this.a).get(i)).setVisibility(0);
        this.b = i;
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
                CatcherTrace.reportThrowable(e, "c.b.a.g.com.ui.LoadingStatusView", "com_bytedance_android_gamecp_common_ui_LoadingStatusView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setBuilder(C19661211pP c19661211pP) {
        if (c19661211pP == null) {
            c19661211pP = C19661211pP.LIZ(getContext());
        }
        ((ArrayList) this.a).clear();
        ((ArrayList) this.a).add(c19661211pP.LIZIZ);
        ((ArrayList) this.a).add(c19661211pP.LIZJ);
        ((ArrayList) this.a).add(c19661211pP.LIZLLL);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        for (int i = 0; i < ((ArrayList) this.a).size(); i++) {
            View view = (View) ((ArrayList) this.a).get(i);
            if (view != null) {
                view.setVisibility(4);
                if (view.getParent() != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) view.getParent(), view);
                }
                addView(view);
            }
        }
    }

    public LoadingStatusView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.a = new ArrayList(3);
        this.b = -1;
        setBuilder(null);
    }
}
