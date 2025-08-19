package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QFq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C671550QFq extends FrameLayout {
    public static final Path b;
    public static final Path c;
    public boolean a;

    static {
        Path pathLIZLLL = C2232161CHz.LIZLLL("M0 7.99818C0 3.5799 3.5799 0 7.99818 0C11.0318 0 14.5807 0 18 0C21.4193 0 24.9682 0 28.0018 0C32.4201 0 36 3.5799 36 7.99817C36 11.0318 36 14.5807 36 18C36 21.4193 36 24.9682 36 28.0018C36 32.4201 32.4201 36 28.0018 36C24.9682 36 21.4193 36 18 36C14.5807 36 11.0318 36 7.99818 36C3.5799 36 0 32.4201 0 28.0018C0 24.9682 0 21.4193 0 18C0 14.5807 0 11.0318 0 7.99818Z");
        Matrix matrix = new Matrix();
        float f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().density;
        matrix.setScale(f, f);
        pathLIZLLL.transform(matrix);
        b = pathLIZLLL;
        Path pathLIZLLL2 = C2232161CHz.LIZLLL("M0.125,8.037C0.228,3.456 4.001,-0.157 8.583,-0.132C18.429,-0.078 35.648,0 52,0C68.386,0 85.644,0 95.479,0C100.037,0 103.773,3.6 103.876,8.156C103.944,11.162 104,14.658 104,18.027C104,21.397 103.944,24.892 103.876,27.898C103.773,32.455 100.037,36.055 95.479,36.055C85.644,36.055 68.386,36.055 52,36.055C35.648,36.055 18.429,36.133 8.583,36.187C4.001,36.211 0.228,32.599 0.125,28.017C0.056,24.965 -0,21.418 -0,18.027C-0,14.636 0.056,11.09 0.125,8.037Z");
        Matrix matrix2 = new Matrix();
        float f2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().density;
        matrix2.setScale(f2, f2);
        pathLIZLLL2.transform(matrix2);
        c = pathLIZLLL2;
    }

    public final void setTempShortTouch(boolean z) {
        this.a = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C671550QFq(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.a) {
            canvas.clipPath(c);
        } else {
            canvas.clipPath(b);
        }
        canvas.drawARGB(61, 21, 23, 34);
        super.dispatchDraw(canvas);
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.r.wid.cou.SquircleIconContent", "com_bytedance_android_livesdk_livecommerce_room_widgets_coupon_SquircleIconContent_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
