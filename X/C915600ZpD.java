package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.videoshop.entity.PlayEntity;
import defpackage.v2;

/* renamed from: X.0ZpD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C915600ZpD extends SurfaceView implements InterfaceC2362221HSf {
    public InterfaceC915620ZpF a;

    @Override // X.InterfaceC2362221HSf
    public Bitmap getBitmap() {
        return null;
    }

    @Override // X.InterfaceC2362221HSf
    public final Bitmap getBitmap(int i, int i2) {
        return null;
    }

    @Override // X.InterfaceC2362221HSf
    public final Bitmap getBitmap(Bitmap bitmap) {
        return null;
    }

    @Override // X.InterfaceC2362221HSf
    public View getView() {
        return this;
    }

    @Override // X.InterfaceC2362221HSf
    public void setPlayEntity(PlayEntity playEntity) {
    }

    @Override // X.InterfaceC2362221HSf
    public SurfaceHolder getSurfaceHolder() {
        return getHolder();
    }

    @Override // X.InterfaceC2362221HSf
    public Surface getSurface() {
        return getHolder().getSurface();
    }

    @Override // android.view.SurfaceView, android.view.View
    public final void draw(Canvas canvas) {
        super.draw(canvas);
    }

    @Override // X.InterfaceC2362221HSf
    public void setSurfaceCallback(InterfaceC915620ZpF interfaceC915620ZpF) {
        this.a = interfaceC915620ZpF;
    }

    public C915600ZpD(Context context) {
        super(context);
        SurfaceHolder holder = getHolder();
        SurfaceHolder.Callback callback = new SurfaceHolder.Callback() { // from class: X.0ZpE
            public AsyncContext _async_context;

            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
                InterfaceC915620ZpF interfaceC915620ZpF = this.a.a;
                if (interfaceC915620ZpF != null) {
                    interfaceC915620ZpF.onSurfaceDestroyed();
                }
            }

            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceCreated(SurfaceHolder surfaceHolder) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    InterfaceC915620ZpF interfaceC915620ZpF = this.a.a;
                    if (interfaceC915620ZpF != null) {
                        interfaceC915620ZpF.onSurfaceCreated();
                    }
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
                C915600ZpD c915600ZpD = this.a;
                if (c915600ZpD.a != null) {
                    if (c915600ZpD.getHolder() != null && i2 > 0 && i3 > 0) {
                        this.a.getHolder().setFixedSize(i2, i3);
                        this.a.requestLayout();
                    }
                    this.a.a.onSurfaceChanged();
                }
            }
        };
        CallbackContextCarrier.captureAndSet(callback);
        holder.addCallback(callback);
    }

    @Override // android.view.View
    public void setKeepScreenOn(boolean z) {
        super.setKeepScreenOn(z);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("surface view keep_screen_on:");
        sb.append(Boolean.valueOf(z).toString());
        StringBuilderCache.release(sb);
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
                CatcherTrace.reportThrowable(e, "c.s.a.videoshop.mediaview.SurfaceVideoView", "com_ss_android_videoshop_mediaview_SurfaceVideoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
