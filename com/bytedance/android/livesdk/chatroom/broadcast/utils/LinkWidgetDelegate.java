package com.bytedance.android.livesdk.chatroom.broadcast.utils;

import X.AnonymousClass0610;
import X.AnonymousClass0611;
import X.AnonymousClass0612;
import X.InterfaceC1702306eo;
import X.InterfaceC1702406ep;
import X.InterfaceC1936107bQ;
import X.RunnableC1578205zt;
import X.RunnableC15804060p;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.live.core.tetris.widgets.RecyclableWidgetManager;
import com.bytedance.android.live.revlink.impl.control.LinkRevControlWidget;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class LinkWidgetDelegate {
    public AnonymousClass0610 LIZ;
    public boolean LIZIZ;
    public InterfaceC1936107bQ LIZJ;
    public boolean LIZLLL = true;
    public RecyclableWidgetManager LJ;
    public RunnableC15804060p LJFF;
    public AnonymousClass0611 LJI;
    public RunnableC1578205zt LJII;

    public final void LIZ() {
        AnonymousClass0610 anonymousClass0610;
        LinkRevControlWidget widget;
        if (!this.LIZIZ && this.LIZJ != null && this.LJ != null && (anonymousClass0610 = this.LIZ) != null && (widget = anonymousClass0610.getWidget()) != null) {
            RecyclableWidgetManager recyclableWidgetManager = this.LJ;
            if (recyclableWidgetManager != null) {
                recyclableWidgetManager.load(R.id.l3h, widget, this.LIZLLL);
            }
            this.LIZIZ = true;
            RunnableC1578205zt runnableC1578205zt = this.LJII;
            if (runnableC1578205zt != null) {
                runnableC1578205zt.run();
            }
            this.LJII = null;
            AnonymousClass0611 anonymousClass0611 = this.LJI;
            if (anonymousClass0611 != null) {
                anonymousClass0611.run();
            }
            this.LJI = null;
            RunnableC15804060p runnableC15804060p = this.LJFF;
            if (runnableC15804060p != null) {
                runnableC15804060p.run();
            }
            this.LJFF = null;
        }
    }

    public final void LIZIZ(RoomContext roomContext) {
        InterfaceC1702406ep<InterfaceC1936107bQ> interfaceC1702406ep;
        InterfaceC1702306eo interfaceC1702306eo;
        if (AnonymousClass0612.LIZ.getValue().booleanValue()) {
            if (roomContext != null && (interfaceC1702306eo = (InterfaceC1702306eo) roomContext.i.LIZ(roomContext, MiddlewareRoomContext.z8[0])) != null) {
                interfaceC1702306eo.LIZ(new ALambdaS887S0100000_3(this, 197));
                return;
            }
            return;
        }
        if (roomContext == null || (interfaceC1702406ep = roomContext.to1()) == null) {
            return;
        }
        interfaceC1702406ep.LIZ(new ALambdaS887S0100000_3(this, 198));
    }

    public final void LIZJ(RecyclableWidgetManager recyclableWidgetManager, boolean z) {
        this.LIZLLL = z;
        this.LJ = recyclableWidgetManager;
        LIZ();
    }

    public final void onRoomRootViewTouchEvent(View v, MotionEvent event) {
        AnonymousClass0610 anonymousClass0610;
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.LIZIZ && (anonymousClass0610 = this.LIZ) != null) {
            anonymousClass0610.onRoomRootViewTouchEvent(v, event);
        }
    }
}
