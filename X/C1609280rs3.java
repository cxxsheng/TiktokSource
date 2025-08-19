package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rs3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1609280rs3 extends FrameLayout implements InterfaceC1609140rrp {
    public final ConcurrentLinkedQueue<C1609360rsB> a;
    public final C1609300rs5 b;
    public int c;

    @Override // X.InterfaceC1608730rrA
    public final void load() {
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0030  */
    @Override // X.InterfaceC1608730rrA
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void clear() {
        /*
            r6 = this;
            java.util.concurrent.ConcurrentLinkedQueue<X.0rsB> r0 = r6.a
            java.util.Iterator r2 = r0.iterator()
        L6:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L38
            java.lang.Object r1 = r2.next()
            X.0rsB r1 = (X.C1609360rsB) r1
            java.lang.Boolean r0 = r1.LJ
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L30
            X.0rty r0 = com.bytedance.android.livesdk.utils.ManyAnimator.Companion
            r0.getClass()
            boolean r0 = X.C1610470rty.LIZ()
            if (r0 != 0) goto L30
            android.animation.ValueAnimator r0 = r1.LJFF
            if (r0 == 0) goto L2c
            r0.cancel()
        L2c:
            r2.remove()
            goto L6
        L30:
            com.bytedance.android.livesdk.utils.ManyAnimator$Controller r0 = r1.LJI
            if (r0 == 0) goto L2c
            r0.LIZ()
            goto L2c
        L38:
            X.0rs5 r5 = r6.b
            if (r5 == 0) goto L4d
            android.widget.ImageView[] r0 = r5.LIZIZ
            int r4 = r0.length
            r3 = 0
            r2 = 0
        L41:
            if (r2 >= r4) goto L4b
            android.widget.ImageView[] r1 = r5.LIZIZ
            r0 = 0
            r1[r2] = r0
            int r2 = r2 + 1
            goto L41
        L4b:
            r5.LIZJ = r3
        L4d:
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1609280rs3.clear():void");
    }

    @Override // X.InterfaceC1609140rrp
    public void setBitmapSize(float f) {
        this.c = (int) f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1609280rs3(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new ConcurrentLinkedQueue<>();
        this.b = new C1609300rs5(5);
        this.c = C1621630sBy.LIZJ(42.0f);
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.lik.v.CustomDiggTapView", "com_bytedance_android_livesdk_interactivity_like_view_CustomDiggTapView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC1608730rrA
    public final void LIZ(Bitmap bitmap, PointF startPointOnScreen, PointF endPointOnScreen, int i, float f, C1608700rr7 degradeConfigV2) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(startPointOnScreen, "startPointOnScreen");
        Intrinsics.checkNotNullParameter(endPointOnScreen, "endPointOnScreen");
        Intrinsics.checkNotNullParameter(degradeConfigV2, "degradeConfigV2");
        this.a.add(new C1609360rsB(this, bitmap, startPointOnScreen, i, f));
    }
}
