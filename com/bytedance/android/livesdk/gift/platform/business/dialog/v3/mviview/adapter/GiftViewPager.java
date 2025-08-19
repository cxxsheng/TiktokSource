package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.adapter;

import X.C0XNL;
import X.C1646440spz;
import X.C21223317um;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class GiftViewPager extends ViewPager {
    public float a;
    public float b;
    public boolean c;
    public final int d;

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.di.v3.mvi.ada.GiftViewPager", "com_bytedance_android_livesdk_gift_platform_business_dialog_v3_mviview_adapter_GiftViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean zOnInterceptTouchEvent;
        if (motionEvent != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("y ");
            sb.append(motionEvent.getY());
            sb.append(", action: ");
            sb.append(motionEvent.getAction());
            C21223317um.LIZ("yz-debug-SSGridLayoutManager", StringBuilderCache.release(sb));
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action == 2) {
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    if (Math.abs(this.a - x) > this.d && Math.abs(x - this.a) * 0.5f > Math.abs(y - this.b) && !this.c && ((Boolean) C1646440spz.LJJLJ.getValue(null, C1646440spz.LIZ[68])).booleanValue()) {
                        zOnInterceptTouchEvent = true;
                    }
                }
            } else {
                this.a = motionEvent.getX();
                this.b = motionEvent.getY();
            }
            zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        } else {
            zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnInterceptTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.di.v3.mvi.ada.GiftViewPager", "com_bytedance_android_livesdk_gift_platform_business_dialog_v3_mviview_adapter_GiftViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GiftViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = ViewConfiguration.get(context).getScaledTouchSlop();
    }
}
