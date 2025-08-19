package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rs2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1609270rs2 extends FrameLayout implements InterfaceC1608730rrA {
    public static final int d = C1621630sBy.LIZJ(42.0f);
    public final ConcurrentLinkedQueue<C1609330rs8> a;
    public final C1609300rs5 b;
    public int c;

    @Override // X.InterfaceC1608730rrA
    public final void load() {
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }

    @Override // X.InterfaceC1608730rrA
    public final void clear() {
        Iterator<C1609330rs8> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().clear();
            it.remove();
        }
        C1609300rs5 c1609300rs5 = this.b;
        if (c1609300rs5 != null) {
            int length = c1609300rs5.LIZIZ.length;
            for (int i = 0; i < length; i++) {
                c1609300rs5.LIZIZ[i] = null;
            }
            c1609300rs5.LIZJ = 0;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1609270rs2(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new ConcurrentLinkedQueue<>();
        this.b = new C1609300rs5(5);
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.lik.v.DiggTapOptimizeView", "com_bytedance_android_livesdk_interactivity_like_view_DiggTapOptimizeView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
    }

    @Override // X.InterfaceC1608730rrA
    public final void LIZ(Bitmap bitmap, PointF startPointOnScreen, PointF endPointOnScreen, int i, float f, C1608700rr7 degradeConfigV2) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(startPointOnScreen, "startPointOnScreen");
        Intrinsics.checkNotNullParameter(endPointOnScreen, "endPointOnScreen");
        Intrinsics.checkNotNullParameter(degradeConfigV2, "degradeConfigV2");
        this.a.add(new C1609330rs8(this, bitmap, startPointOnScreen, i, f, degradeConfigV2));
    }
}
