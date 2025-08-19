package com.bytedance.android.livesdk.chatroom.viewmodule.record;

import X.C0XNL;
import X.InterfaceC672040QHn;
import X.InterfaceC672060QHp;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.interactivity.api.DragContainer;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class RecordDragParentView extends FrameLayout implements InterfaceC672060QHp {
    public View a;
    public InterfaceC672040QHn b;
    public boolean c;
    public int d;
    public int e;
    public int f;
    public int g;
    public Function0<Boolean> h;
    public boolean i;

    @Override // X.C0Q9S
    public final void LIZLLL(int i, View forbiddenView) {
        Intrinsics.checkNotNullParameter(forbiddenView, "forbiddenView");
    }

    @Override // X.C0Q9S
    public final void LJFF(int i, View deleteView) {
        Intrinsics.checkNotNullParameter(deleteView, "deleteView");
    }

    public int getAreaMarginBottom() {
        return this.g;
    }

    @Override // X.InterfaceC672060QHp
    public int getAreaMarginLeft() {
        return this.d;
    }

    @Override // X.InterfaceC672060QHp
    public int getAreaMarginRight() {
        return this.f;
    }

    public int getAreaMarginTop() {
        return this.e;
    }

    public final Function0<Boolean> getOnOtherAreaTouchListener() {
        return this.h;
    }

    public int getAreaHeight() {
        return getHeight();
    }

    @Override // X.InterfaceC672060QHp
    public int getAreaWidth() {
        return getWidth();
    }

    @Override // X.C0Q9S
    public void setDragCallback(InterfaceC672040QHn interfaceC672040QHn) {
        this.b = interfaceC672040QHn;
    }

    public final void setOnOtherAreaTouchListener(Function0<Boolean> function0) {
        this.h = function0;
    }

    @Override // X.C0Q9S
    public final Pair LJIIIZ(DragContainer dragView) {
        Intrinsics.checkNotNullParameter(dragView, "dragView");
        Float fValueOf = Float.valueOf(0.0f);
        return TuplesKt.to(fValueOf, fValueOf);
    }

    @Override // X.C0Q9S
    public final void LIZ(View dragView) {
        Intrinsics.checkNotNullParameter(dragView, "dragView");
        addView(dragView, new FrameLayout.LayoutParams(-2, -2));
        this.a = dragView;
        dragView.setX(this.d);
        dragView.setY(this.e);
    }

    @Override // X.InterfaceC672030QHm
    public final void LIZIZ(View draggingView) {
        Intrinsics.checkNotNullParameter(draggingView, "draggingView");
        InterfaceC672040QHn interfaceC672040QHn = this.b;
        if (interfaceC672040QHn != null) {
            interfaceC672040QHn.onDragFinish(false);
        }
        this.c = true;
    }

    @Override // X.InterfaceC672030QHm
    public final void LJ(View draggingView) {
        Intrinsics.checkNotNullParameter(draggingView, "draggingView");
        InterfaceC672040QHn interfaceC672040QHn = this.b;
        if (interfaceC672040QHn != null) {
            interfaceC672040QHn.onDragFinish(false);
        }
        this.c = true;
    }

    @Override // X.InterfaceC672030QHm
    public final void LJIIIIZZ(View draggingView) {
        Intrinsics.checkNotNullParameter(draggingView, "draggingView");
        if (this.c) {
            InterfaceC672040QHn interfaceC672040QHn = this.b;
            if (interfaceC672040QHn != null) {
                interfaceC672040QHn.LIZ();
            }
            this.c = false;
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent event) {
        boolean zOnInterceptTouchEvent;
        Intrinsics.checkNotNullParameter(event, "event");
        View view = this.a;
        if (view == null) {
            zOnInterceptTouchEvent = super.onTouchEvent(event);
        } else {
            int action = event.getAction();
            if (action != 0) {
                if (action == 1 || action == 3) {
                    requestDisallowInterceptTouchEvent(false);
                }
            } else {
                float x = event.getX();
                float y = event.getY();
                float x2 = view.getX();
                if (x <= view.getX() + view.getWidth() && x2 <= x) {
                    float y2 = view.getY();
                    if (y <= view.getY() + view.getHeight() && y2 <= y) {
                        requestDisallowInterceptTouchEvent(true);
                    }
                }
            }
            zOnInterceptTouchEvent = super.onInterceptTouchEvent(event);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnInterceptTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, event, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.rec.RecordDragParentView", "com_bytedance_android_livesdk_chatroom_viewmodule_record_RecordDragParentView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0061  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            android.view.View r5 = r6.a
            if (r5 != 0) goto L18
            boolean r0 = super.onTouchEvent(r7)
        Ld:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            if (r0 == 0) goto L91
            boolean r5 = r0.booleanValue()
            goto L72
        L18:
            int r0 = r7.getAction()
            if (r0 != 0) goto L55
            float r4 = r7.getX()
            float r3 = r7.getY()
            float r2 = r5.getX()
            float r1 = r5.getX()
            int r0 = r5.getWidth()
            float r0 = (float) r0
            float r1 = r1 + r0
            int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r0 > 0) goto L61
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 > 0) goto L61
            float r2 = r5.getY()
            float r1 = r5.getY()
            int r0 = r5.getHeight()
            float r0 = (float) r0
            float r1 = r1 + r0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 > 0) goto L61
            int r0 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r0 > 0) goto L61
        L52:
            r0 = 0
        L53:
            r6.i = r0
        L55:
            boolean r0 = r6.i
            if (r0 != 0) goto L70
            boolean r0 = super.onTouchEvent(r7)
            if (r0 != 0) goto L70
            r0 = 0
            goto Ld
        L61:
            kotlin.jvm.functions.Function0<java.lang.Boolean> r0 = r6.h
            if (r0 == 0) goto L52
            java.lang.Object r0 = r0.invoke()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            goto L53
        L70:
            r0 = 1
            goto Ld
        L72:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L84
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L84
            if (r0 == 0) goto L90
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L84
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L84
            if (r0 == 0) goto L90
            defpackage.v2.LIZJ(r5, r7, r6)     // Catch: java.lang.Exception -> L84
            return r5
        L84:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.li.ch.vie2.rec.RecordDragParentView"
            java.lang.String r0 = "com_bytedance_android_livesdk_chatroom_viewmodule_record_RecordDragParentView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L90:
            return r5
        L91:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.viewmodule.record.RecordDragParentView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // X.C0Q9S
    public final boolean LIZJ(float f, float f2) {
        if (f >= this.d && f + f2 <= getWidth() - this.f) {
            return true;
        }
        return false;
    }

    @Override // X.C0Q9S
    public final boolean LJI(float f, float f2) {
        if (f >= this.e && f + f2 <= getHeight() - this.g) {
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecordDragParentView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = true;
        this.d = UtilityKotlinExtentionsKt.LJIIJ(12);
        this.e = UtilityKotlinExtentionsKt.LJIIJ(128);
        this.f = UtilityKotlinExtentionsKt.LJIIJ(12);
        this.g = UtilityKotlinExtentionsKt.LJIIJ(320);
    }

    @Override // X.C0Q9S
    public final void LJII(int i, int i2, int i3) {
        this.d = i;
        this.e = i2;
        this.f = i3;
        this.g = 0;
    }
}
