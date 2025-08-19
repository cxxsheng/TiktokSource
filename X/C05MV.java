package X;

import Y.ACListenerS40S0100000_2;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.gamecp.host_api.im.PlayDebugEntranceGame;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05MV, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05MV extends AppCompatImageView {
    public static WeakReference<C05MV> g;
    public final List<PlayDebugEntranceGame> a;
    public int b;
    public int c;
    public int d;
    public int e;
    public boolean f;

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    public final boolean LJ() {
        if (this.f) {
            return false;
        }
        if (getX() != 0.0f && getX() != this.c - getWidth()) {
            return false;
        }
        return true;
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.view.View
    public final boolean onTouchEvent(MotionEvent event) {
        boolean z;
        Intrinsics.checkNotNullParameter(event, "event");
        int rawX = (int) event.getRawX();
        int rawY = (int) event.getRawY();
        int action = event.getAction() & 255;
        boolean z2 = false;
        if (action != 0) {
            float height = 0.0f;
            if (action != 1) {
                if (action == 2) {
                    if (this.b > 0 && this.c != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    this.f = z;
                    int i = rawX - this.d;
                    int i2 = rawY - this.e;
                    if (((int) Math.sqrt((i * i) + (i2 * i2))) == 0) {
                        this.f = false;
                    } else {
                        float x = getX() + i;
                        float y = getY() + i2;
                        if (x < 0.0f) {
                            x = 0.0f;
                        } else if (x > this.c - getWidth()) {
                            x = this.c - getWidth();
                        }
                        if (getY() >= 0.0f) {
                            float y2 = getY() + getHeight();
                            int i3 = this.b;
                            if (y2 > i3) {
                                height = i3 - getHeight();
                            } else {
                                height = y;
                            }
                        }
                        setX(x);
                        setY(height);
                        this.d = rawX;
                        this.e = rawY;
                    }
                }
            } else if (!LJ()) {
                setPressed(false);
                if (rawX >= this.c / 2) {
                    animate().setInterpolator(new DecelerateInterpolator()).setDuration(500L).xBy((this.c - getWidth()) - getX()).start();
                } else {
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "x", getX(), 0.0f);
                    objectAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
                    objectAnimatorOfFloat.setDuration(500L);
                    objectAnimatorOfFloat.start();
                }
            }
        } else {
            setPressed(true);
            this.f = false;
            getParent().requestDisallowInterceptTouchEvent(true);
            this.d = rawX;
            this.e = rawY;
            if (getParent() != null) {
                Object parent = getParent();
                Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                View view = (View) parent;
                this.b = view.getHeight();
                this.c = view.getWidth();
            }
        }
        if (!LJ() || super.onTouchEvent(event)) {
            z2 = true;
        }
        Boolean boolValueOf = Boolean.valueOf(z2);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, event, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.bu.ins2.v.InstantPlayDebugFloatBall", "com_bytedance_android_gamecp_business_instantplay_view_InstantPlayDebugFloatBall_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final int LIZJ(Context context, int i) {
        return (int) ((i * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C05MV(Context context, List<PlayDebugEntranceGame> gameList) {
        ViewGroup viewGroup;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(gameList, "gameList");
        this.a = gameList;
        UtilityKotlinExtentionsKt.LJIIIIZZ(this);
        setImageDrawable(C826900WPd.LJFF(R.drawable.__res_0x7f082292));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(LIZJ(context, 40), LIZJ(context, 40));
        layoutParams.topMargin = LIZJ(context, CameraPositionSearchWaitTime.DEFAULT);
        layoutParams.rightMargin = LIZJ(context, 10);
        layoutParams.gravity = 8388613;
        Window window = ((Activity) context).getWindow();
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = window != null ? GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window) : null;
        if ((viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView instanceof ViewGroup) && (viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView) != null) {
            viewGroup.addView(this, layoutParams);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS40S0100000_2((Object) this, 111));
    }
}
