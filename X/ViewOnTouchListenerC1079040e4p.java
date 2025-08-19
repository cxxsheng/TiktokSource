package X;

import android.app.Activity;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.agilelogger.ALog;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0e4p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class ViewOnTouchListenerC1079040e4p implements View.OnTouchListener, ScaleGestureDetector.OnScaleGestureListener {
    public static long l;

    /* renamed from: m, reason: collision with root package name */
    public static final Keva f2926m = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("c2_pinch_entrance", 0);
    public final Activity a;
    public final int b;
    public final Function0<Unit> c;
    public final ViewGroup d;
    public View e;
    public SimpleDraweeView f;
    public boolean g;
    public boolean h;
    public RunnableC1079050e4q i;
    public final ScaleGestureDetector j;
    public final Lazy k;

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScaleBegin(ScaleGestureDetector detector) {
        Intrinsics.checkNotNullParameter(detector, "detector");
        return true;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public final void onScaleEnd(ScaleGestureDetector detector) {
        Intrinsics.checkNotNullParameter(detector, "detector");
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScale(ScaleGestureDetector detector) {
        Intrinsics.checkNotNullParameter(detector, "detector");
        if (this.b == 0 && detector.getScaleFactor() < 1.0f) {
            LIZ(2);
            this.c.invoke();
            return false;
        }
        if (this.b != 1 || detector.getScaleFactor() <= 1.0f) {
            return false;
        }
        LIZ(2);
        this.c.invoke();
        return false;
    }

    public final void LIZ(int i) {
        View view;
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - l < 500) {
                return;
            }
            l = jCurrentTimeMillis;
            if (!this.g) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("dismiss guide, method: ");
            sb.append(i);
            ALog.i("C2PinchEntranceLog", StringBuilderCache.release(sb));
            if (this.g && (view = this.e) != null) {
                RunnableC1079050e4q runnableC1079050e4q = this.i;
                if (runnableC1079050e4q != null) {
                    TimonTransmit.android_view_View_removeCallbacks(view, runnableC1079050e4q);
                    this.i = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.d, view);
                this.g = false;
                return;
            }
            return;
        }
        throw new IllegalStateException("call in main thread. ");
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        if (motionEvent != null) {
            if (motionEvent.getPointerCount() == 2) {
                this.j.onTouchEvent(motionEvent);
            }
            int actionMasked = motionEvent.getActionMasked();
            if ((actionMasked == 1 || actionMasked == 3) && this.h) {
                LIZ(1);
                return true;
            }
        }
        return true;
    }

    public ViewOnTouchListenerC1079040e4p(FragmentActivity activity, int i, Function0 pinchAction) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(pinchAction, "pinchAction");
        this.a = activity;
        this.b = i;
        this.c = pinchAction;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow());
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "null cannot be cast to non-null type android.view.ViewGroup");
        this.d = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        this.j = new ScaleGestureDetector(activity, this);
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 189));
    }
}
