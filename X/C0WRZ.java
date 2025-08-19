package X;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.random.RandomKt;

/* renamed from: X.0WRZ, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WRZ extends FrameLayout implements Handler.Callback {
    public final TextView a;
    public final TextView b;
    public float c;
    public float d;
    public float e;
    public float f;
    public float g;
    public float h;
    public final TransmitHandler i;
    public final Random j;

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        QmiHandler.removeCallbacksAndMessages2(this.i, null);
        super.onDetachedFromWindow();
    }

    public final void LIZ() {
        final TextView textView;
        TextView textView2;
        if (this.a.getVisibility() == 0) {
            textView = this.a;
            textView2 = this.b;
        } else {
            textView = this.b;
            textView2 = this.a;
        }
        QmiHandler.removeCallbacksAndMessages2(this.i, null);
        textView.animate().setDuration(800L).alpha(0.0f).withEndAction(new Runnable() { // from class: X.0WRb
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ViewExtensionsKt.LJII(textView);
            }
        });
        textView2.setAlpha(0.0f);
        this.g = this.e * this.j.nextFloat();
        this.h = this.f * this.j.nextFloat();
        ViewGroup.LayoutParams layoutParams = textView2.getLayoutParams();
        if (layoutParams != null) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            layoutParams2.topMargin = (int) this.h;
            layoutParams2.leftMargin = (int) this.g;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView2, layoutParams2);
            ViewExtensionsKt.LJIIIIZZ(textView2);
            textView2.animate().setDuration(800L).alpha(1.0f).withEndAction(new Runnable() { // from class: X.0WRa
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    QmiHandler.removeMessages2(this.a.i, -1001);
                    C0WRZ c0wrz = this.a;
                    c0wrz.i.sendMessageDelayed(Message.obtain(c0wrz.getHandler(), -1001), ImSdkSlowDbOpCostLimitSettings.DEFAULT);
                }
            });
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message msg) {
        try {
            StackCarrier.replay(msg);
            Intrinsics.checkNotNullParameter(msg, "msg");
            if (msg.what == -1001) {
                LIZ();
            }
            StackCarrier.restore();
            return true;
        } catch (Throwable th) {
            StackCarrier.restore();
            throw th;
        }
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
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.cla.cou6.vi.cop3.v.CopyRightCoverView", "com_bytedance_ies_ugc_aweme_classroom_course_video_copyright_view_CopyRightCoverView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0WRZ(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        TextView textView = new TextView(context);
        this.a = textView;
        TextView textView2 = new TextView(context);
        this.b = textView2;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(transmitHandler, "CopyRightCoverView_<init>_copyRightHandler");
        this.i = transmitHandler;
        this.j = RandomKt.Random(0);
        textView.setTextSize(15.0f);
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0606f9));
        addViewInLayout(textView, 0, new FrameLayout.LayoutParams(-2, -2));
        ViewExtensionsKt.LJII(textView);
        textView2.setTextSize(15.0f);
        textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0606f9));
        addViewInLayout(textView2, 0, new FrameLayout.LayoutParams(-2, -2));
        ViewExtensionsKt.LJII(textView2);
    }

    public final void LIZIZ(int i, int i2) {
        float f = 16;
        this.e = Math.max(i - this.c, TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.f = Math.max(i2 - this.d, TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        LIZIZ(i, i2);
    }
}
