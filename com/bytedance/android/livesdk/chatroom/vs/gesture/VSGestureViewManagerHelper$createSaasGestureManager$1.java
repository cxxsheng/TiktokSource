package com.bytedance.android.livesdk.chatroom.vs.gesture;

import X.C18483075q;
import X.C1H19;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import kotlin.jvm.internal.ALambdaS129S1100000_3;
import kotlin.jvm.internal.ALambdaS476S0200000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class VSGestureViewManagerHelper$createSaasGestureManager$1 extends C1H19 {
    @Override // X.C1H19
    public final void LIZ(boolean z) {
        C18483075q c18483075q = VSGestureViewManagerHelper.LIZIZ;
        if (c18483075q != null) {
            c18483075q.LIZIZ(new ALambdaS887S0100000_3(this, 657), z);
        }
    }

    @Override // X.C1H19, com.bytedance.android.livesdk.chatroom.ui.lanscape.gesture.IGestureViewManager
    public final boolean handleOnTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C18483075q c18483075q = VSGestureViewManagerHelper.LIZIZ;
        if (c18483075q != null) {
            return c18483075q.LIZ(event, new ALambdaS476S0200000_3(this, event, 86));
        }
        return false;
    }

    @Override // X.C1H19, com.bytedance.android.livesdk.chatroom.ui.lanscape.gesture.IGestureViewManager
    public final boolean resetPlayerView(String resetType) {
        Intrinsics.checkNotNullParameter(resetType, "resetType");
        C18483075q c18483075q = VSGestureViewManagerHelper.LIZIZ;
        if (c18483075q != null) {
            return c18483075q.LIZJ(resetType, new ALambdaS129S1100000_3(this, resetType, 14));
        }
        return false;
    }

    public VSGestureViewManagerHelper$createSaasGestureManager$1(Context context, ViewGroup viewGroup, View view) {
        super(context, viewGroup, view);
    }
}
