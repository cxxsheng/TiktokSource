package com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku.send;

import X.C07Q9;
import X.C07QP;
import X.C0XNL;
import X.C1303204wd;
import X.InterfaceC1900307Pq;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku.send.view.StablePrefixGradientEditText;
import com.bytedance.android.livesdk.chatroom.vs_base.util.UtilityKotlinExtentionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public final class VSInputPanelLayout extends FrameLayout implements InterfaceC1900307Pq {
    public PanelType a;
    public PanelType b;
    public int c;
    public final HashMap<PanelType, View> d;
    public final CopyOnWriteArrayList<C07QP> e;

    public final PanelType getCurrentPanelType() {
        return this.a;
    }

    public final int getKeyboardHeight() {
        return this.c;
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.rep2.int13.dan.sen4.VSInputPanelLayout", "com_bytedance_android_livesdk_chatroom_replay_interactionmsg_danmaku_send_VSInputPanelLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VSInputPanelLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        PanelType panelType = PanelType.NONE;
        this.a = panelType;
        this.b = panelType;
        this.d = new HashMap<>();
        this.e = new CopyOnWriteArrayList<>();
        LIZIZ(panelType, null);
    }

    public final void LIZ(PanelType panelType, PanelType panelType2) {
        Iterator<C07QP> it = this.e.iterator();
        while (it.hasNext()) {
            C07QP next = it.next();
            this.d.get(panelType);
            this.d.get(panelType2);
            next.LIZJ(panelType, panelType2);
        }
    }

    @Override // X.InterfaceC1900307Pq
    public final void updateSoftKeyboardState(boolean z, int i) {
        if (z) {
            this.c = this.c;
            PanelType panelType = this.a;
            this.b = PanelType.NONE;
            this.a = PanelType.KEYBOARD;
            Iterator<Map.Entry<PanelType, View>> it = this.d.entrySet().iterator();
            while (it.hasNext()) {
                UtilityKotlinExtentionsKt.LJII(it.next().getValue());
            }
            LIZ(panelType, getCurrentPanelType());
            return;
        }
        PanelType currentPanelType = getCurrentPanelType();
        PanelType panelType2 = PanelType.KEYBOARD;
        if (currentPanelType == panelType2) {
            View view = this.d.get(this.b);
            if (view != null) {
                UtilityKotlinExtentionsKt.LJIIIZ(view);
            }
            this.a = this.b;
            this.b = PanelType.NONE;
            UtilityKotlinExtentionsKt.LJIIIZ(this);
            LIZ(panelType2, getCurrentPanelType());
        }
    }

    public final void LIZIZ(PanelType panelType, StablePrefixGradientEditText stablePrefixGradientEditText) {
        Intrinsics.checkNotNullParameter(panelType, "panelType");
        if (getCurrentPanelType() == panelType) {
            return;
        }
        PanelType currentPanelType = getCurrentPanelType();
        this.b = panelType;
        int i = C07Q9.LIZ[panelType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (getCurrentPanelType() == PanelType.KEYBOARD) {
                    C1303204wd.LIZ(getContext(), stablePrefixGradientEditText);
                    return;
                }
                PanelType currentPanelType2 = getCurrentPanelType();
                PanelType panelType2 = PanelType.NONE;
                if (currentPanelType2 == panelType2) {
                    return;
                }
                View view = this.d.get(getCurrentPanelType());
                if (view != null) {
                    UtilityKotlinExtentionsKt.LJII(view);
                }
                View view2 = this.d.get(this.b);
                if (view2 != null) {
                    UtilityKotlinExtentionsKt.LJIIIZ(view2);
                }
                this.b = panelType2;
                this.a = panelType;
                LIZ(currentPanelType, getCurrentPanelType());
                return;
            }
            C1303204wd.LIZIZ(getContext(), stablePrefixGradientEditText);
            TimonTransmit.android_view_View_postDelayed(this, new Runnable() { // from class: X.07QJ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    UtilityKotlinExtentionsKt.LJII(this.a);
                }
            }, 60L);
            return;
        }
        this.a = PanelType.NONE;
        C1303204wd.LIZ(getContext(), stablePrefixGradientEditText);
        UtilityKotlinExtentionsKt.LJII(this);
    }
}
