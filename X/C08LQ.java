package X;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08LQ, reason: invalid class name */
/* loaded from: classes45.dex */
public class C08LQ extends FrameLayout {
    public C08LR a;
    public int b;
    public int c;
    public boolean d;
    public long e;

    public final C08LR getDragListener() {
        return this.a;
    }

    public final void setDragListener(C08LR c08lr) {
        this.a = c08lr;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C08LQ(Context context) {
        super(context, null, 0);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.com.v.DraggableView", "com_ss_android_ugc_aweme_o_common_view_DraggableView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005a  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean dispatchTouchEvent(android.view.MotionEvent r11) {
        /*
            r10 = this;
            java.lang.String r0 = "ev"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            boolean r9 = super.dispatchTouchEvent(r11)
            r2 = 1
            r3 = 0
            float r0 = r11.getRawX()
            int r6 = (int) r0
            float r0 = r11.getRawY()
            int r5 = (int) r0
            int r1 = r11.getActionMasked()
            if (r1 == 0) goto L72
            if (r1 == r2) goto L5a
            r0 = 2
            if (r1 == r0) goto L2b
            r0 = 3
            if (r1 == r0) goto L5a
        L23:
            boolean r0 = r10.d
            if (r9 != 0) goto L2a
            if (r0 != 0) goto L2a
            r2 = 0
        L2a:
            return r2
        L2b:
            long r7 = java.lang.System.currentTimeMillis()
            long r0 = r10.e
            long r7 = r7 - r0
            r3 = 16
            int r0 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r0 < 0) goto L23
            float r0 = r11.getRawX()
            int r3 = (int) r0
            int r0 = r10.b
            int r3 = r3 - r0
            float r0 = r11.getRawY()
            int r1 = (int) r0
            int r0 = r10.c
            int r1 = r1 - r0
            if (r3 == 0) goto L23
            if (r1 == 0) goto L23
            r10.d = r2
            r10.b = r6
            r10.c = r5
            X.08LR r0 = r10.a
            if (r0 == 0) goto L23
            r0.LIZ(r3, r1)
            goto L23
        L5a:
            boolean r0 = r10.d
            if (r0 == 0) goto L6a
            X.08LR r0 = r10.a
            if (r0 == 0) goto L65
            r0.LJ()
        L65:
            r0 = 0
            r10.e = r0
            goto L23
        L6a:
            X.08LR r0 = r10.a
            if (r0 == 0) goto L65
            r0.onClick()
            goto L65
        L72:
            r10.d = r3
            r10.b = r6
            r10.c = r5
            long r0 = java.lang.System.currentTimeMillis()
            r10.e = r0
            X.08LR r0 = r10.a
            if (r0 == 0) goto L23
            r0.LIZJ()
            goto L23
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C08LQ.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }
}
