package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Path;
import android.graphics.PointF;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.livesdk.interactivity.api.like.utils.DiggABHelper;
import com.bytedance.android.livesdk.widget.opt.MeasureOptFrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rrY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1608970rrY extends MeasureOptFrameLayout implements InterfaceC1608730rrA {
    public final List<InterfaceC1608960rrX> a;
    public final boolean b;
    public final C1609300rs5 c;
    public final List<Path> d;
    public int e;
    public boolean f;
    public int g;

    @Override // X.InterfaceC1608730rrA
    public final void load() {
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }

    @Override // X.InterfaceC1608730rrA
    public final void clear() {
        Iterator<InterfaceC1608960rrX> it = this.a.iterator();
        while (it.hasNext()) {
            InterfaceC1608960rrX next = it.next();
            it.remove();
            next.clear();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1608970rrY(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedList();
        this.b = C1364390lV4.LIZ.getValue().LIZIZ;
        this.c = new C1609300rs5(DiggABHelper.LIZ().getFlowLikeViewCacheNum());
        this.d = new ArrayList(0);
        this.g = 75;
    }

    @Override // com.bytedance.android.livesdk.widget.opt.MeasureOptFrameLayout, com.bytedance.common.jato.views.JatoOptFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.lik.v.BottomSelfDiggOptimizeView", "com_bytedance_android_livesdk_interactivity_like_view_BottomSelfDiggOptimizeView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
    }

    public final void LIZIZ(Bitmap iconBitmap, PointF startPointOnScreen, PointF endPointOnScreen, long j) {
        Intrinsics.checkNotNullParameter(iconBitmap, "iconBitmap");
        Intrinsics.checkNotNullParameter(startPointOnScreen, "startPointOnScreen");
        Intrinsics.checkNotNullParameter(endPointOnScreen, "endPointOnScreen");
        ((LinkedList) this.a).add(new C1609340rs9(this, iconBitmap, startPointOnScreen, endPointOnScreen, C1608980rrZ.LIZ(7), j));
    }

    public final void LIZJ(Bitmap selfBitmap, Bitmap iconBitmap, PointF startPointOnScreen, PointF endPointOnScreen, int i) {
        Intrinsics.checkNotNullParameter(selfBitmap, "selfBitmap");
        Intrinsics.checkNotNullParameter(iconBitmap, "iconBitmap");
        Intrinsics.checkNotNullParameter(startPointOnScreen, "startPointOnScreen");
        Intrinsics.checkNotNullParameter(endPointOnScreen, "endPointOnScreen");
        ((LinkedList) this.a).add(new C1609350rsA(this, iconBitmap, startPointOnScreen, endPointOnScreen, C1608980rrZ.LIZ(i), true, selfBitmap, 0L, 64));
    }

    public final void LIZLLL(Bitmap iconBitmap, PointF startPointOnScreen, PointF endPointOnScreen, int i, long j) {
        Intrinsics.checkNotNullParameter(iconBitmap, "iconBitmap");
        Intrinsics.checkNotNullParameter(startPointOnScreen, "startPointOnScreen");
        Intrinsics.checkNotNullParameter(endPointOnScreen, "endPointOnScreen");
        ((LinkedList) this.a).add(new C1609350rsA(this, iconBitmap, startPointOnScreen, endPointOnScreen, C1608980rrZ.LIZ(i), false, null, j, 48));
    }

    @Override // X.InterfaceC1608730rrA
    public final void LIZ(Bitmap bitmap, PointF startPointOnScreen, PointF endPointOnScreen, int i, float f, C1608700rr7 degradeConfigV2) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(startPointOnScreen, "startPointOnScreen");
        Intrinsics.checkNotNullParameter(endPointOnScreen, "endPointOnScreen");
        Intrinsics.checkNotNullParameter(degradeConfigV2, "degradeConfigV2");
    }
}
