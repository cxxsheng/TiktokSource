package com.bytedance.android.livesdk.chatroom;

import X.C0XNL;
import X.C1IH8;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.overscroll.OverScrollBounceEffectDecoratorBase;
import com.bytedance.android.livesdk.overscroll.RecycleVerticalOverScrollBounceEffectDecorator;
import com.bytedance.android.livesdk.overscroll.adapters.RecyclerViewOverScrollDecorAdapter;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class OverScrollRecyclerView extends RecyclerView {
    public OverScrollBounceEffectDecoratorBase a;

    public final OverScrollBounceEffectDecoratorBase getBase() {
        return this.a;
    }

    public final void setUpOverScroll() {
        RecyclerView.LayoutManager layoutManager;
        int orientation;
        OverScrollBounceEffectDecoratorBase c1ih8;
        if (this.a != null || (layoutManager = getLayoutManager()) == null) {
            return;
        }
        if (layoutManager instanceof LinearLayoutManager) {
            orientation = ((LinearLayoutManager) layoutManager).getOrientation();
        } else {
            orientation = -1;
        }
        if (layoutManager instanceof StaggeredGridLayoutManager) {
            orientation = ((StaggeredGridLayoutManager) layoutManager).getOrientation();
        }
        if (orientation != 0) {
            if (orientation != 1) {
                return;
            } else {
                c1ih8 = new RecycleVerticalOverScrollBounceEffectDecorator(new RecyclerViewOverScrollDecorAdapter(this));
            }
        } else {
            c1ih8 = new C1IH8(new RecyclerViewOverScrollDecorAdapter(this));
        }
        this.a = c1ih8;
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this, null);
    }

    public final void setBase(OverScrollBounceEffectDecoratorBase overScrollBounceEffectDecoratorBase) {
        this.a = overScrollBounceEffectDecoratorBase;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        boolean zDispatchTouchEvent = super.dispatchTouchEvent(ev);
        OverScrollBounceEffectDecoratorBase overScrollBounceEffectDecoratorBase = this.a;
        if (overScrollBounceEffectDecoratorBase != null) {
            overScrollBounceEffectDecoratorBase.onTouch(this, ev);
        }
        return zDispatchTouchEvent;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.OverScrollRecyclerView", "com_bytedance_android_livesdk_chatroom_OverScrollRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OverScrollRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OverScrollRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this, null);
    }
}
