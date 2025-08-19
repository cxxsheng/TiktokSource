package com.bytedance.android.livesdk.interactivity.chatchannel.widget.invite;

import X.C0XNL;
import X.C818160VwR;
import android.content.Context;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public class ChannelDebugFrameLayout extends FrameLayout {
    public final String a;

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        View view;
        Object parent;
        super.onAttachedToWindow();
        Object parent2 = getParent();
        if (parent2 instanceof ViewGroup) {
            View view2 = (View) parent2;
            while (view2 != null) {
                if (Intrinsics.areEqual(view2.getClass().getSimpleName(), "MatchRoomViewPager")) {
                    return;
                }
                Object parent3 = view2.getParent();
                if (!(parent3 instanceof ViewGroup)) {
                    break;
                } else {
                    view2 = (View) parent3;
                }
            }
        }
        ALogger.e(this.a, "not attach to MatchRoomViewPager");
        Object parent4 = getParent();
        if (parent4 instanceof ViewGroup) {
            view = (View) parent4;
        } else {
            view = null;
        }
        int i = 0;
        do {
            ALogger.e(this.a, String.valueOf(view));
            if (view != null) {
                parent = view.getParent();
            } else {
                parent = null;
            }
            if (parent instanceof ViewGroup) {
                view = (View) parent;
            } else {
                view = null;
            }
            i++;
        } while (i < 3);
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.cha71.w.inv.ChannelDebugFrameLayout", "com_bytedance_android_livesdk_interactivity_chatchannel_widget_invite_ChannelDebugFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams != null && layoutParams.height != -1) {
            String str = this.a;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("params.height=");
            sb.append(layoutParams.height);
            ALogger.e(str, StringBuilderCache.release(sb), new RuntimeException());
        }
        if (Looper.getMainLooper() != Looper.myLooper()) {
            synchronized (C818160VwR.g) {
                super.setLayoutParams(layoutParams);
            }
            return;
        }
        super.setLayoutParams(layoutParams);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChannelDebugFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = "ChannelDebugFrameLayout";
    }
}
