package X;

import android.view.MotionEvent;
import androidx.core.math.MathUtils;
import com.bytedance.android.livesdk.chatroom.widget.touchtrans.IMotionEventViewGroupParent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rIR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1587200rIR implements InterfaceC834780Wi9, IMotionEventViewGroupParent.OnDispatchTouchEventListener {
    public final InterfaceC1587210rIS a;
    public boolean b;
    public final C276330AlY c;
    public float d;
    public float e;
    public final double f;
    public boolean g;

    @Override // X.InterfaceC834780Wi9
    public final boolean LJIJJLI() {
        return this.b;
    }

    public static int LIZ() {
        int iIntValue;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtIl1;
        int iLJJI = C1621630sBy.LJJI();
        C1593530rSe.A.getClass();
        C1593530rSe c1593530rSeLIZ = C061G.LIZ();
        if (c1593530rSeLIZ != null && (interfaceC1162204ZtIl1 = c1593530rSeLIZ.il1()) != null) {
            iIntValue = interfaceC1162204ZtIl1.getValue().intValue();
        } else {
            iIntValue = 0;
        }
        return iLJJI - iIntValue;
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.touchtrans.IMotionEventViewGroupParent.OnDispatchTouchEventListener
    public void onDispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent != null && motionEvent.getAction() == 1) {
            this.g = false;
            this.a.LJIJ(true);
        }
    }

    public C1587200rIR(InterfaceC1587210rIS touchDepend) {
        Intrinsics.checkNotNullParameter(touchDepend, "touchDepend");
        this.a = touchDepend;
        C276330AlY value = C274100Ahx.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        this.c = value;
        this.f = Math.tan(Math.toRadians(90.0d - (MathUtils.clamp(r1.LIZLLL(), 0.0d, 180.0d) / 2)));
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0024, code lost:
    
        if (r1 != 3) goto L16;
     */
    @Override // X.InterfaceC834780Wi9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZIZ(android.view.MotionEvent r12) {
        /*
            Method dump skipped, instructions count: 525
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1587200rIR.LIZIZ(android.view.MotionEvent):boolean");
    }
}
