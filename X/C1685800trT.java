package X;

import android.view.MotionEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0trT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1685800trT extends C13YX<MotionEvent> {
    public final MotionEvent d;

    @Override // X.InterfaceC788800UqB
    public final String LJJJJZI() {
        return "SetTouchEvent";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1685800trT(MotionEvent touchEvent) {
        super(touchEvent, true);
        Intrinsics.checkNotNullParameter(touchEvent, "touchEvent");
        MotionEvent motionEventObtain = MotionEvent.obtain(touchEvent);
        Intrinsics.checkNotNullExpressionValue(motionEventObtain, "obtain(...)");
        this.d = motionEventObtain;
    }
}
