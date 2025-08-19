package X;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0amD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public class ViewOnAttachStateChangeListenerC952180amD extends FrameLayout implements View.OnAttachStateChangeListener {
    public long callTime;
    public long current;
    public long end;
    public boolean isFitFormatLength;
    public long onDetachTime;
    public final Runnable runnable;
    public final TextView tv;

    public boolean com_ss_android_ugc_aweme_live_view_LiveLifeCountDownView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_ss_android_ugc_aweme_live_view_LiveLifeCountDownView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public final long getCallTime() {
        return this.callTime;
    }

    public final long getCurrent() {
        return this.current;
    }

    public final long getEnd() {
        return this.end;
    }

    public final Runnable getRunnable() {
        return this.runnable;
    }

    public final TextView getTv() {
        return this.tv;
    }

    public void setTv() {
        final Ref.LongRef longRef = new Ref.LongRef();
        long jCurrentTimeMillis = this.end - ((System.currentTimeMillis() - this.callTime) + this.current);
        longRef.element = jCurrentTimeMillis;
        if (jCurrentTimeMillis < 0) {
            longRef.element = 0L;
        }
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0amG
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.getTv().setText(this.a.milliSecondsToForceShowHourTime(longRef.element));
            }
        });
        if (longRef.element > 0) {
            ThreadUtils.LIZ(this.runnable);
            ThreadUtils.LIZJ(1000L, this.runnable);
        }
    }

    public final void setCallTime(long j) {
        this.callTime = j;
    }

    public final void setCurrent(long j) {
        this.current = j;
    }

    public final void setEnd(long j) {
        this.end = j;
    }

    public final String milliSecondsToForceShowHourTime(long j) {
        return milliSecondsToTime(j, !this.isFitFormatLength);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        setTv();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ThreadUtils.LIZ(this.runnable);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ViewOnAttachStateChangeListenerC952180amD(Context context) {
        this(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void adjustLayoutParams(boolean z) {
        FrameLayout.LayoutParams layoutParams;
        if (!z) {
            return;
        }
        ViewGroup.LayoutParams layoutParams2 = this.tv.getLayoutParams();
        if (layoutParams2 instanceof FrameLayout.LayoutParams) {
            layoutParams = (FrameLayout.LayoutParams) layoutParams2;
            if (layoutParams != null) {
                layoutParams.gravity = 16;
            }
        } else {
            layoutParams = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.tv, layoutParams);
    }

    public final void setTextColor(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.tv.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ViewOnAttachStateChangeListenerC952180amD(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static boolean com_ss_android_ugc_aweme_live_view_LiveLifeCountDownView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(ViewOnAttachStateChangeListenerC952180amD viewOnAttachStateChangeListenerC952180amD, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(viewOnAttachStateChangeListenerC952180amD.com_ss_android_ugc_aweme_live_view_LiveLifeCountDownView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, viewOnAttachStateChangeListenerC952180amD);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.v.LiveLifeCountDownView", "com_ss_android_ugc_aweme_live_view_LiveLifeCountDownView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final String milliSecondsToTime(long j, boolean z) {
        StringBuilder sb = new StringBuilder();
        long j2 = 3600000;
        long j3 = j / j2;
        long j4 = 60000;
        long j5 = (j / j4) % 60;
        long j6 = ((j % j2) % j4) / 1000;
        if (j3 > 0) {
            if (j3 >= 10) {
                sb.append(j3);
            } else {
                sb.append(0);
                sb.append(j3);
            }
            sb.append(Constants.COLON_SEPARATOR);
        } else if (z) {
            sb.append("00:");
        }
        if (j5 >= 10) {
            sb.append(j5);
        } else if (j5 > 0) {
            sb.append(0);
            sb.append(j5);
        } else {
            sb.append("00");
        }
        sb.append(Constants.COLON_SEPARATOR);
        if (j6 >= 10) {
            sb.append(j6);
        } else if (j6 > 0) {
            sb.append(0);
            sb.append(j6);
        } else {
            sb.append("00");
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final void startCountDown(long j, long j2, boolean z) {
        this.current = j;
        this.end = j2;
        this.isFitFormatLength = z;
        this.callTime = System.currentTimeMillis();
        adjustLayoutParams(z);
        setTv();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewOnAttachStateChangeListenerC952180amD(Context context, AttributeSet attributeSet, int i) {
        FrameLayout.LayoutParams layoutParams;
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        TextView textView = new TextView(context);
        this.tv = textView;
        this.runnable = new Runnable() { // from class: X.0amH
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (!this.a.isAttachedToWindow()) {
                    return;
                }
                this.a.setTv();
            }
        };
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#57161823"));
        textView.setTextSize(1, 10.0f);
        textView.setGravity(17);
        addView(textView, -2, -1);
        ViewGroup.LayoutParams layoutParams2 = textView.getLayoutParams();
        if (layoutParams2 instanceof FrameLayout.LayoutParams) {
            layoutParams = (FrameLayout.LayoutParams) layoutParams2;
            if (layoutParams != null) {
                layoutParams.gravity = 8388629;
            }
        } else {
            layoutParams = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams);
        addOnAttachStateChangeListener(this);
    }
}
