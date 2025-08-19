package X;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.localize.debug.history.LocalizeLogDatabaseInfoWindowKt;
import defpackage.v2;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05MY, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05MY extends FrameLayout {
    public float a;
    public float b;
    public float c;
    public float d;
    public boolean e;
    public FragmentManager f;
    public boolean g;

    public final FragmentManager getFm() {
        return this.f;
    }

    public final void setFm(FragmentManager fragmentManager) {
        this.f = fragmentManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C05MY(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.dispatchDraw(canvas);
        LocalizeLogDatabaseInfoWindowKt.LIZJ = new Pair<>(Float.valueOf(getTranslationX()), Float.valueOf(getTranslationY()));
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.localize.deb.hi.LocalizeLogDatabaseInfoWindow", "com_ss_android_ugc_aweme_localize_debug_history_LocalizeLogDatabaseInfoWindow_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent == null) {
            return false;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.p0x), new int[]{0, 0});
        int action = motionEvent.getAction();
        boolean z = true;
        if (action != 0) {
            if (action != 1) {
                if (action == 2 && !this.g) {
                    setTranslationX(this.a + ((int) (motionEvent.getRawX() - this.c)));
                    setTranslationY(this.b + ((int) (motionEvent.getRawY() - this.d)));
                }
            } else {
                if (this.g) {
                    return super.dispatchTouchEvent(motionEvent);
                }
                if (Math.abs(getTranslationX() - this.a) > 10.0f || Math.abs(getTranslationY() - this.b) > 10.0f) {
                    return true;
                }
            }
        } else {
            this.a = getX();
            this.b = getY();
            this.c = motionEvent.getRawX();
            this.d = motionEvent.getRawY();
            if (motionEvent.getRawY() <= r3[1] || GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.qmd).getVisibility() != 0) {
                z = false;
            }
            this.g = z;
            if (z && this.e) {
                return false;
            }
        }
        LocalizeLogDatabaseInfoWindowKt.LIZJ = new Pair<>(Float.valueOf(getTranslationX()), Float.valueOf(getTranslationY()));
        return super.dispatchTouchEvent(motionEvent);
    }
}
