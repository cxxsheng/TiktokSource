package com.bytedance.android.livesdk.interactivity.publicscreen.ui;

import X.C0XNL;
import X.C1578280r43;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.chatroom.widget.LiveMessageRecyclerView;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.PublicScreenABHelper;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* loaded from: classes52.dex */
public class PSLiveMessageRecyclerView extends LiveMessageRecyclerView {
    public final boolean l;

    /* renamed from: m, reason: collision with root package name */
    public float f6658m;
    public final boolean n;

    @Override // com.bytedance.android.livesdk.chatroom.widget.LiveMessageRecyclerView, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent;
        if (this.n) {
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action == 2 && motionEvent.getY() - this.f6658m < 0.0f && !canScrollVertically(1)) {
                    zOnTouchEvent = false;
                }
            } else {
                this.f6658m = motionEvent.getY();
            }
            zOnTouchEvent = super.onTouchEvent(motionEvent);
        } else {
            zOnTouchEvent = super.onTouchEvent(motionEvent);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.pub.ui.psl", "com_bytedance_android_livesdk_interactivity_publicscreen_ui_PSLiveMessageRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean requestFocus(int i, Rect rect) {
        if (this.l) {
            return false;
        }
        return super.requestFocus(i, rect);
    }

    public PSLiveMessageRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.l = PublicScreenABHelper.LJIILL.booleanValue();
        this.n = new SettingKey<Boolean>() { // from class: X.082Y
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue();
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        C1578280r43.LJII = System.nanoTime();
        super.onMeasure(i, i2);
        C1578280r43.LJIIIIZZ += System.nanoTime() - C1578280r43.LJII;
        C1578280r43.LJIIIZ++;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        C1578280r43.LJIIJ = System.nanoTime();
        try {
            super.onLayout(z, i, i2, i3, i4);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.int.pub.ui.psl", "olay", "java/lang/Throwable", ProfileManager.VERSION);
            SafetyGuard.ensureNotReachHere(th, "LiveMessageRecyclerView onLayout Error");
        }
        long jNanoTime = System.nanoTime() - C1578280r43.LJIIJ;
        float f = C1578280r43.LJIIJJI;
        long j = C1578280r43.LJIIL;
        float f2 = (f * j) + jNanoTime;
        long j2 = j + 1;
        C1578280r43.LJIIJJI = f2 / j2;
        C1578280r43.LJIIL = j2;
    }
}
