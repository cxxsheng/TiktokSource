package X;

import android.view.MotionEvent;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdkapi.focus.IFocusContext;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.062x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C15864062x {
    public final DataCenter LIZ;
    public float LIZIZ = Float.MIN_VALUE;
    public float LIZJ = Float.MIN_VALUE;

    public C15864062x(DataCenter dataCenter) {
        this.LIZ = dataCenter;
    }

    public final void LIZ(MotionEvent event, AnonymousClass0630 panel) {
        boolean z;
        InterfaceC1702406ep<IFocusContext> interfaceC1702406epGo1;
        IFocusContext value;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(panel, "panel");
        int action = event.getAction();
        if (action != 0) {
            boolean z2 = true;
            if (action == 1 && this.LIZIZ != Float.MIN_VALUE && this.LIZJ != Float.MIN_VALUE) {
                RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.LIZ, 0L, 2);
                if (roomContextLIZLLL != null && (interfaceC1702406epGo1 = roomContextLIZLLL.go1()) != null && (value = interfaceC1702406epGo1.getValue()) != null && value.isFocusWidgetShow()) {
                    return;
                }
                if (event.getY() > this.LIZJ) {
                    z = true;
                } else {
                    z = false;
                }
                if (event.getY() >= this.LIZJ) {
                    z2 = false;
                }
                float fAbs = Math.abs(event.getY() - this.LIZJ);
                Integer value2 = C15866062z.LIZ.getValue();
                Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                int iIntValue = value2.intValue();
                if (z && fAbs > iIntValue) {
                    panel.LJIILJJIL("slide", null);
                    this.LIZIZ = Float.MIN_VALUE;
                    this.LIZJ = Float.MIN_VALUE;
                    return;
                } else {
                    if (!z2 || fAbs <= iIntValue) {
                        return;
                    }
                    panel.closePanel();
                    this.LIZIZ = Float.MIN_VALUE;
                    this.LIZJ = Float.MIN_VALUE;
                    return;
                }
            }
            return;
        }
        this.LIZIZ = event.getX();
        this.LIZJ = event.getY();
    }
}
