package com.bytedance.android.livesdk.chatroom.vs_host.impl;

import X.C18483075q;
import X.C1GPB;
import X.C1H13;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import kotlin.jvm.internal.ALambdaS175S1100000_51;
import kotlin.jvm.internal.ALambdaS523S0200000_51;
import kotlin.jvm.internal.ALambdaS935S0100000_51;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class VSPlayerService$createGestureViewManager$manager$1 extends C1H13 {
    public final /* synthetic */ C1GPB LJIILIIL;

    @Override // X.C1H13
    public final void LIZ(boolean z) {
        this.LJIILIIL.LIZIZ(new ALambdaS935S0100000_51(this, 28), z);
    }

    @Override // X.C1H13, com.bytedance.android.livesdk.chatroom.ui.lanscape.gesture.IGestureViewManager
    public final boolean handleOnTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return this.LJIILIIL.LIZ(event, new ALambdaS523S0200000_51(this, event, 3));
    }

    @Override // X.C1H13, com.bytedance.android.livesdk.chatroom.ui.lanscape.gesture.IGestureViewManager
    public final boolean resetPlayerView(String resetType) {
        Intrinsics.checkNotNullParameter(resetType, "resetType");
        return this.LJIILIIL.LIZJ(resetType, new ALambdaS175S1100000_51(this, resetType, 1));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VSPlayerService$createGestureViewManager$manager$1(Context context, View view, ViewGroup viewGroup, C18483075q c18483075q) {
        super(context, view, viewGroup, null, null);
        this.LJIILIIL = c18483075q;
    }
}
