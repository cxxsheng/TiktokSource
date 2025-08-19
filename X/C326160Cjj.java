package X;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv4.dto.base.Radius;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cjj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C326160Cjj extends FrameLayout {
    public final LifecycleOwner a;
    public IECLiveHybridComponent b;
    public final C337460D4r c;
    public String d;
    public View e;

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        this.c.LJ(canvas);
        super.draw(canvas);
        this.c.LIZLLL(canvas);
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.ly.AnchorV4LynxNodeView", "com_bytedance_android_shopping_anchorv4_voavhs_lynx_AnchorV4LynxNodeView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C326160Cjj(Context context, LifecycleOwner lifecycleOwner) {
        super(context);
        if (context != null) {
            this.a = lifecycleOwner;
            C337460D4r c337460D4r = new C337460D4r(this);
            this.c = c337460D4r;
            this.d = "";
            c337460D4r.LJFF(new Radius(8, 8, 8, 8));
            return;
        }
        "Required value was null.".toString();
        throw new IllegalStateException("Required value was null.");
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x01a0 A[PHI: r2
      0x01a0: PHI (r2v24 androidx.lifecycle.LifecycleOwner) = (r2v23 androidx.lifecycle.LifecycleOwner), (r2v26 androidx.lifecycle.LifecycleOwner) binds: [B:49:0x0192, B:53:0x019e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(final X.C0CZY r22, com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM r23) {
        /*
            Method dump skipped, instructions count: 675
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C326160Cjj.LIZ(X.0CZY, com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM):void");
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.c.LIZJ(i, i2);
    }
}
