package X;

import Y.ATListenerS641S0100000_35;
import android.content.Context;
import android.content.IntentFilter;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Message;
import android.view.MotionEvent;
import android.view.TextureView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.lynx.canvas.KryptonApp;
import com.lynx.canvas.KryptonLLog;
import com.lynx.canvas.PlatformCanvasView;
import com.lynx.canvas.SurfaceHolder;
import com.lynx.canvas.SurfaceScaleMode;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;

/* renamed from: X.0wHB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class TextureViewSurfaceTextureListenerC1778620wHB extends TextureView implements TextureView.SurfaceTextureListener, InterfaceC1769490w2S {
    public SurfaceHolder a;
    public final long b;
    public C0IOA c;
    public boolean d;
    public float e;
    public boolean f;
    public boolean g;
    public int h;
    public final float i;
    public PlatformCanvasView j;

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    public final void LIZIZ() {
        setNeedAlphaWorkaround(false);
    }

    public final void LIZ() {
        KryptonLLog.i("KryptonCanvasView", "UICanvasView destroy");
        if (this.a != null) {
            KryptonLLog.w("KryptonCanvasView", "Destroy surface during UICanvasView destroyed.");
            SurfaceHolder surfaceHolder = this.a;
            surfaceHolder.getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("dispose surface texture with ");
            sb.append(surfaceHolder.LIZ);
            KryptonLLog.i("KryptonSurfaceHolder", StringBuilderCache.release(sb));
            surfaceHolder.LIZIZ.release();
            surfaceHolder.LIZJ = null;
            this.a = null;
        }
        PlatformCanvasView platformCanvasView = this.j;
        if (platformCanvasView != null) {
            platformCanvasView.LJFF();
            this.j.LIZIZ();
            this.j = null;
        }
    }

    @Override // android.view.TextureView, android.view.View
    public final void onAttachedToWindow() {
        KryptonLLog.i("KryptonCanvasView", "onAttachedToWindow");
        super.onAttachedToWindow();
        if (this.d) {
            KryptonLLog.w("KryptonCanvasView", "initScreenLockWorkaround multiple times.");
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initScreenLockWorkaround ");
        sb.append(this);
        KryptonLLog.i("KryptonCanvasView", StringBuilderCache.release(sb));
        if (this.c == null) {
            this.c = new C0IOA(this);
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(getContext(), this.c, intentFilter);
        } catch (Exception e) {
            KryptonLLog.e("KryptonCanvasView", e.getMessage());
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("register BoardCastReceiver: ");
            sb2.append(this.c);
            KryptonLLog.e("KryptonCanvasView", StringBuilderCache.release(sb2));
        }
        this.d = true;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (!this.d) {
            KryptonLLog.w("KryptonCanvasView", "deInitScreenLockWorkaround multiple times.");
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("deInitScreenLockWorkaround ");
        sb.append(this);
        KryptonLLog.i("KryptonCanvasView", StringBuilderCache.release(sb));
        this.d = false;
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(getContext(), this.c);
        } catch (Exception e) {
            KryptonLLog.e("KryptonCanvasView", e.getMessage());
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("unregister BoardCastReceiver: ");
            sb2.append(this.c);
            KryptonLLog.e("KryptonCanvasView", StringBuilderCache.release(sb2));
        }
    }

    @Override // android.view.TextureView
    public void setSurfaceTexture(SurfaceTexture surfaceTexture) {
        super.setSurfaceTexture(surfaceTexture);
    }

    @Override // android.view.View
    public void setAlpha(float f) {
        this.e = f;
        if (!this.f) {
            super.setAlpha(f);
        }
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        try {
            super.setBackground(drawable);
        } catch (UnsupportedOperationException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setBackground fail, message: ");
            sb.append(e.getMessage());
            KryptonLLog.e("KryptonCanvasView", StringBuilderCache.release(sb));
        }
    }

    @Override // android.view.TextureView, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        try {
            super.setBackgroundDrawable(drawable);
        } catch (UnsupportedOperationException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setBackgroundDrawable fail, message: ");
            sb.append(e.getMessage());
            KryptonLLog.e("KryptonCanvasView", StringBuilderCache.release(sb));
        }
    }

    @Override // android.view.TextureView, android.view.View
    public void setForeground(Drawable drawable) {
        try {
            super.setForeground(drawable);
        } catch (UnsupportedOperationException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setForeground fail, message: ");
            sb.append(e.getMessage());
            KryptonLLog.e("KryptonCanvasView", StringBuilderCache.release(sb));
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        if (this.g) {
            this.h = i;
            if (i == 0) {
                KryptonLLog.i("KryptonCanvasView", "Force visiblity to INVISIBLE due to workaround.");
                i = 4;
            }
        }
        super.setVisibility(i);
    }

    private void setNeedAlphaWorkaround(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setNeedAlphaWorkaround with ");
        sb.append(z);
        sb.append(" enableWorkaroundForBlackFrameInAndroidP ");
        boolean z2 = C1778640wHD.LIZ;
        sb.append(z2);
        KryptonLLog.i("KryptonCanvasView", StringBuilderCache.release(sb));
        int i = Build.VERSION.SDK_INT;
        if (i > 28) {
            return;
        }
        if (i == 28 && !z2) {
            return;
        }
        this.f = z;
        if (z) {
            super.setAlpha(0.0f);
        } else {
            super.setAlpha(this.e);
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
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public TextureViewSurfaceTextureListenerC1778620wHB(Context context) {
        super(context.getApplicationContext());
        this.b = 0L;
        KryptonLLog.i("KryptonCanvasView", "UICanvasView created");
        setSurfaceTextureListener(this);
        this.e = 1.0f;
        setOpaque(false);
        setNeedAlphaWorkaround(true);
        this.i = context.getResources().getDisplayMetrics().density;
        SurfaceHolder surfaceHolder = new SurfaceHolder(this);
        this.a = surfaceHolder;
        surfaceHolder.LIZ(this);
        SurfaceHolder surfaceHolder2 = this.a;
        long j = surfaceHolder2.LJFF;
        surfaceHolder2.LJFF = 0L;
        this.b = j;
        this.j = new PlatformCanvasView();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSurfaceTextureDestroyed ");
        sb.append(surfaceTexture);
        KryptonLLog.i("KryptonCanvasView", StringBuilderCache.release(sb));
        if (C1778640wHD.LIZIZ) {
            KryptonLLog.i("KryptonCanvasView", "needTextureDestroyWorkaround, try to postAtFrontOnUI.");
            this.h = getVisibility();
            this.g = true;
            setVisibility(4);
            Runnable runnable = new Runnable() { // from class: X.0wHC
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    KryptonLLog.i("KryptonCanvasView", "Try to updateSurfaceTexture");
                    TextureViewSurfaceTextureListenerC1778620wHB textureViewSurfaceTextureListenerC1778620wHB = this.a;
                    textureViewSurfaceTextureListenerC1778620wHB.g = false;
                    textureViewSurfaceTextureListenerC1778620wHB.setVisibility(textureViewSurfaceTextureListenerC1778620wHB.h);
                    TextureViewSurfaceTextureListenerC1778620wHB textureViewSurfaceTextureListenerC1778620wHB2 = this.a;
                    SurfaceHolder surfaceHolder = textureViewSurfaceTextureListenerC1778620wHB2.a;
                    if (surfaceHolder != null) {
                        surfaceHolder.LIZ(textureViewSurfaceTextureListenerC1778620wHB2);
                    }
                }
            };
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "UICanvasView_postAtFrontOnUI_mainThreadHandler");
            Message messageObtain = Message.obtain(transmitHandler, runnable);
            messageObtain.setAsynchronous(true);
            AsyncStackHandler.sendMessageAtFrontOfQueue(transmitHandler, messageObtain);
            return false;
        }
        return false;
    }

    public final void LIZJ(String str, KryptonApp kryptonApp) {
        if (this.j != null && this.j.LJI(str, kryptonApp, this.i, getWidth(), getHeight())) {
            if (kryptonApp.LIZ.LJII) {
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this, new ATListenerS641S0100000_35(this, 6));
            }
            this.a.LIZJ(getWidth(), getHeight());
            PlatformCanvasView platformCanvasView = this.j;
            long j = this.b;
            int width = getWidth();
            int height = getHeight();
            platformCanvasView.getClass();
            platformCanvasView.LIZLLL(j, width, height, SurfaceScaleMode.SCALE_TO_FILL);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSurfaceTextureAvailable ");
        sb.append(surfaceTexture);
        sb.append(" wh ");
        sb.append(i);
        sb.append(" / ");
        sb.append(i2);
        KryptonLLog.w("KryptonCanvasView", StringBuilderCache.release(sb));
        SurfaceHolder surfaceHolder = this.a;
        if (surfaceHolder != null) {
            surfaceHolder.LIZ(this);
            this.a.LIZJ(i, i2);
            PlatformCanvasView platformCanvasView = this.j;
            if (platformCanvasView != null) {
                platformCanvasView.LIZLLL(this.b, i, i2, SurfaceScaleMode.SCALE_TO_FILL);
                return;
            }
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onSurfaceTextureAvailable but sh is ");
        sb2.append(this.a);
        KryptonLLog.e("KryptonCanvasView", StringBuilderCache.release(sb2));
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSurfaceTextureSizeChanged ");
        sb.append(surfaceTexture);
        sb.append(" wh ");
        sb.append(i);
        sb.append(" / ");
        sb.append(i2);
        KryptonLLog.i("KryptonCanvasView", StringBuilderCache.release(sb));
        SurfaceHolder surfaceHolder = this.a;
        if (surfaceHolder != null) {
            surfaceHolder.LIZJ(i, i2);
            PlatformCanvasView platformCanvasView = this.j;
            if (platformCanvasView != null) {
                platformCanvasView.LIZLLL(this.b, i, i2, SurfaceScaleMode.SCALE_TO_FILL);
                return;
            }
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onSurfaceTextureSizeChanged but sh is ");
        sb2.append(this.a);
        KryptonLLog.e("KryptonCanvasView", StringBuilderCache.release(sb2));
    }

    @Override // android.view.TextureView, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        try {
            super.onSizeChanged(i, i2, i3, i4);
        } catch (NullPointerException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            KryptonLLog.e("KryptonCanvasView", "onSizeChanged before added to view tree, may produce npe on some devices");
        }
    }
}
