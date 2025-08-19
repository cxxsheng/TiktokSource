package X;

import android.content.Context;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.drawable.DoubleColorBallAnimationView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.C2FeedConfig;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0O8f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C618660O8f extends C618650O8e {
    public final int g;
    public final int h;
    public RefreshState i;
    public boolean j;
    public boolean k;

    public final boolean getCanVibrator() {
        return this.j;
    }

    public final void setCanVibrator(boolean z) {
        this.j = z;
    }

    public final void setUserDragging(boolean z) {
        this.k = z;
    }

    @Override // X.C618650O8e, X.AbstractC2287641EZj, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.c2.co.def3.C2Header", "com_ss_android_ugc_aweme_o_c2feed_core_defaultimpl_C2Header_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C618660O8f(Context context, C2FeedConfig config) {
        super(context, config);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        this.g = InterpolatorC2287511EYw.LIZJ(36.0f);
        this.h = InterpolatorC2287511EYw.LIZJ(5.0f);
        this.i = RefreshState.None;
        DoubleColorBallAnimationView doubleBall = getDoubleBall();
        if (doubleBall != null) {
            doubleBall.setProgress(0.0f);
        }
    }

    @Override // X.C618650O8e, X.AbstractC2287641EZj, X.InterfaceC2287841Ea3
    public final void LJIILLIIL(RefreshLayout refreshLayout, RefreshState oldState, RefreshState newState) {
        DoubleColorBallAnimationView doubleBall;
        Intrinsics.checkNotNullParameter(refreshLayout, "refreshLayout");
        Intrinsics.checkNotNullParameter(oldState, "oldState");
        Intrinsics.checkNotNullParameter(newState, "newState");
        super.LJIILLIIL(refreshLayout, oldState, newState);
        this.i = newState;
        if (newState != RefreshState.Refreshing && newState != RefreshState.RefreshReleased) {
            if (newState == RefreshState.RefreshFinish) {
                DoubleColorBallAnimationView doubleBall2 = getDoubleBall();
                if (doubleBall2 != null) {
                    doubleBall2.stopAnimate();
                }
            } else if (newState == RefreshState.None && (doubleBall = getDoubleBall()) != null) {
                doubleBall.stopAnimate();
            }
        } else {
            DoubleColorBallAnimationView doubleBall3 = getDoubleBall();
            if (doubleBall3 != null) {
                doubleBall3.startAnimate();
            }
        }
        if (this.j && newState == RefreshState.ReleaseToRefresh && this.k) {
            performHapticFeedback(0);
        }
    }

    @Override // X.C618650O8e, X.AbstractC2287641EZj, X.InterfaceC2287771EZw
    public final void LIZ(float f, int i, int i2, boolean z, int i3) {
        Float fValueOf;
        super.LIZ(f, i, i2, z, i3);
        RefreshState refreshState = this.i;
        if (refreshState != RefreshState.Refreshing && refreshState != RefreshState.RefreshReleased) {
            this.k = z;
            if (z) {
                float fMin = 1 - Math.min(Math.max(0.0f, ((100 * f) - ((((i2 - this.g) / 2) - this.h) + 33)) / (100 - r4)), 1.0f);
                DoubleColorBallAnimationView doubleBall = getDoubleBall();
                if (doubleBall != null) {
                    doubleBall.setProgress(fMin);
                }
                DoubleColorBallAnimationView doubleBall2 = getDoubleBall();
                if (doubleBall2 != null) {
                    doubleBall2.invalidate();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onMoving progress =  ");
                sb.append(fMin);
                StringBuilderCache.release(sb);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onMoving ");
            sb2.append(z);
            sb2.append(' ');
            sb2.append(f);
            sb2.append(' ');
            sb2.append(i);
            sb2.append(' ');
            sb2.append(i2);
            sb2.append(' ');
            sb2.append(i3);
            sb2.append(' ');
            DoubleColorBallAnimationView doubleBall3 = getDoubleBall();
            if (doubleBall3 != null) {
                fValueOf = Float.valueOf(doubleBall3.getAlpha());
            } else {
                fValueOf = null;
            }
            sb2.append(fValueOf);
            StringBuilderCache.release(sb2);
        }
    }
}
