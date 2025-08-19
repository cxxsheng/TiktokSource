package X;

import android.content.Context;
import android.text.TextUtils;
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

/* renamed from: X.0am7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class ViewOnAttachStateChangeListenerC952120am7 extends FrameLayout implements View.OnAttachStateChangeListener {
    public final TextView a;
    public boolean b;
    public long c;
    public long d;
    public long e;
    public final RunnableC952140am9 f;

    public final long getCallTime() {
        return this.e;
    }

    public final long getCurrent() {
        return this.c;
    }

    public final long getEnd() {
        return this.d;
    }

    public final Runnable getRunnable() {
        return this.f;
    }

    public final TextView getTv() {
        return this.a;
    }

    public final void LIZ() {
        final Ref.LongRef longRef = new Ref.LongRef();
        long jCurrentTimeMillis = this.d - ((System.currentTimeMillis() - this.e) + this.c);
        longRef.element = jCurrentTimeMillis;
        if (jCurrentTimeMillis < 0) {
            longRef.element = 0L;
        }
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0am8
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                TextView tv = this.a.getTv();
                ViewOnAttachStateChangeListenerC952120am7 viewOnAttachStateChangeListenerC952120am7 = this.a;
                long j = longRef.element;
                boolean z = !viewOnAttachStateChangeListenerC952120am7.b;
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
                tv.setText(string);
            }
        });
        if (longRef.element > 0) {
            ThreadUtils.LIZ(this.f);
            ThreadUtils.LIZJ(1000L, this.f);
        }
    }

    public final void setCallTime(long j) {
        this.e = j;
    }

    public final void setCurrent(long j) {
        this.c = j;
    }

    public final void setEnd(long j) {
        this.d = j;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        LIZ();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ThreadUtils.LIZ(this.f);
    }

    public final void setTextColor(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.a.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.ly.api.LiveLifeCountDownView", "com_ss_android_ugc_aweme_live_lynx_api_LiveLifeCountDownView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0am9] */
    public ViewOnAttachStateChangeListenerC952120am7(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        FrameLayout.LayoutParams layoutParams = null;
        TextView textView = new TextView(context);
        this.a = textView;
        this.f = new Runnable() { // from class: X.0am9
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZ();
            }
        };
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#57161823"));
        textView.setTextSize(1, 10.0f);
        textView.setGravity(17);
        addView(textView, -2, -1);
        ViewGroup.LayoutParams layoutParams2 = textView.getLayoutParams();
        if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
            layoutParams.gravity = 8388629;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams);
        addOnAttachStateChangeListener(this);
    }
}
