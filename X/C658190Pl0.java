package X;

import O.O;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.TextureView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pl0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C658190Pl0 extends TextureView {
    public Function1<? super Drawable, Unit> a;
    public final TransmitHandler b;
    public final RunnableC658200Pl1 c;

    public final Function1<Drawable, Unit> getBgInfock() {
        return this.a;
    }

    @Override // android.view.TextureView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.b.postDelayed(this.c, 300L);
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        try {
            Bitmap bitmap = getBitmap();
            if (bitmap != null) {
                BitmapDrawable bitmapDrawable = new BitmapDrawable(getContext().getResources(), bitmap);
                QmiHandler.removeCallbacks2(this.b, this.c);
                Function1<? super Drawable, Unit> function1 = this.a;
                if (function1 != null) {
                    function1.invoke(bitmapDrawable);
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.ktv.mv.smo4", "odet2fwi", "java/lang/Throwable", ProfileManager.VERSION);
            ALogger.i("SmoothEnterTextureView", O.C("getBitMap error", th.getMessage()));
        }
        super.onDetachedFromWindow();
    }

    public final void setBgInfock(Function1<? super Drawable, Unit> function1) {
        this.a = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0Pl1] */
    public C658190Pl0(Context context) {
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SmoothEnterTextureView_<init>_mHandler");
        this.b = transmitHandler;
        this.c = new Runnable() { // from class: X.0Pl1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Function1<Drawable, Unit> bgInfock = this.a.getBgInfock();
                if (bgInfock != null) {
                    bgInfock.invoke(null);
                }
            }
        };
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.mv.smo4", "com_bytedance_android_livesdk_ktvimpl_mv_SmoothEnterTextureView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
