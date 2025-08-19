package com.bytedance.android.ec.hybrid.list.view;

import X.C0N3Z;
import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.ec.hybrid.list.ECHybridListEngine;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public class ECHybridListContainer extends FrameLayout {
    public final C0N3Z a;
    public final ECHybridRecyclerView b;
    public ECHybridListEngine c;
    public Long d;

    public final C0N3Z getBackgroundImage() {
        return this.a;
    }

    public final ECHybridListEngine getEngine() {
        return this.c;
    }

    public final Long getOpenTime() {
        return this.d;
    }

    public final ECHybridRecyclerView getRecyclerView() {
        return this.b;
    }

    public ECHybridRecyclerView LIZ() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new ECHybridRecyclerView(context);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.d = Long.valueOf(System.currentTimeMillis());
    }

    public final void setEngine(ECHybridListEngine eCHybridListEngine) {
        this.c = eCHybridListEngine;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ECHybridListContainer(Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.hy.lis.v.ECHybridListContainer", "com_bytedance_android_ec_hybrid_list_view_ECHybridListContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECHybridListContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        C0N3Z c0n3z = new C0N3Z(context);
        this.a = c0n3z;
        ECHybridRecyclerView eCHybridRecyclerViewLIZ = LIZ();
        this.b = eCHybridRecyclerViewLIZ;
        setMotionEventSplittingEnabled(false);
        eCHybridRecyclerViewLIZ.setMotionEventSplittingEnabled(false);
        eCHybridRecyclerViewLIZ.setBgImage(c0n3z);
        addView(c0n3z, new FrameLayout.LayoutParams(-1, -2));
        addView(eCHybridRecyclerViewLIZ, new FrameLayout.LayoutParams(-1, -1));
    }
}
