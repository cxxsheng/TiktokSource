package X;

import O.O;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.base.LLog;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import defpackage.v2;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: X.0aSm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C940130aSm extends TextureView {
    public Surface a;
    public SurfaceTexture b;
    public TextureView.SurfaceTextureListener c;
    public boolean d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public boolean l;

    public Surface getSurface() {
        return this.a;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // android.view.TextureView, android.view.View
    public final void onAttachedToWindow() {
        this.j = 0;
        this.k = 0;
        super.onAttachedToWindow();
    }

    public final void LIZIZ() {
        Surface surface;
        if (this.l && this.b != null && this.d && (surface = this.a) != null && surface.isValid() && this.b != getSurfaceTexture()) {
            boolean zLIZ = LIZ(this.b);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isSurfaceTextureReleased:");
            sb.append(zLIZ);
            LLog.e("TextureVideoView", StringBuilderCache.release(sb));
            if (!zLIZ) {
                setSurfaceTexture(this.b);
                TextureView.SurfaceTextureListener surfaceTextureListener = this.c;
                if (surfaceTextureListener != null) {
                    surfaceTextureListener.onSurfaceTextureAvailable(this.b, 0, 0);
                }
            }
        }
    }

    @Override // android.view.TextureView
    public void setSurfaceTextureListener(TextureView.SurfaceTextureListener surfaceTextureListener) {
        this.c = surfaceTextureListener;
    }

    public void setReuseSurfaceTexture(boolean z) {
        this.l = z;
        this.l = true;
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        if (getVisibility() == 0 && i == 0) {
            LIZIZ();
        }
    }

    public void setVideoViewLayout(int i) {
        if (this.i != i) {
            this.i = i;
            requestLayout();
        }
    }

    public C940130aSm(Context context) {
        super(context, null, 0);
        this.i = 2;
        new Matrix();
        this.l = false;
        setReuseSurfaceTexture(true);
        super.setSurfaceTextureListener(new TextureView.SurfaceTextureListener() { // from class: X.0aSl
            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
                TextureView.SurfaceTextureListener surfaceTextureListener = this.a.c;
                if (surfaceTextureListener != null) {
                    surfaceTextureListener.onSurfaceTextureUpdated(surfaceTexture);
                }
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
                Surface surface;
                C940130aSm c940130aSm = this.a;
                if (c940130aSm.l && !c940130aSm.d && (surface = c940130aSm.a) != null) {
                    surface.release();
                    C940130aSm c940130aSm2 = this.a;
                    c940130aSm2.a = null;
                    c940130aSm2.b = null;
                }
                TextureView.SurfaceTextureListener surfaceTextureListener = this.a.c;
                if (surfaceTextureListener != null) {
                    surfaceTextureListener.onSurfaceTextureDestroyed(surfaceTexture);
                }
                C940130aSm c940130aSm3 = this.a;
                if (!c940130aSm3.l) {
                    Surface surface2 = c940130aSm3.a;
                    if (surface2 != null) {
                        surface2.release();
                        c940130aSm3.a = null;
                    }
                    c940130aSm3.d = false;
                    c940130aSm3.a = null;
                    c940130aSm3.b = null;
                }
                return !this.a.l;
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
                TextureView.SurfaceTextureListener surfaceTextureListener = this.a.c;
                if (surfaceTextureListener != null) {
                    surfaceTextureListener.onSurfaceTextureSizeChanged(surfaceTexture, i, i2);
                }
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
                C940130aSm c940130aSm = this.a;
                if (c940130aSm.l) {
                    Surface surface = c940130aSm.a;
                    if (surface != null && (!c940130aSm.d || !surface.isValid())) {
                        this.a.a.release();
                        C940130aSm c940130aSm2 = this.a;
                        c940130aSm2.a = null;
                        c940130aSm2.b = null;
                    }
                    C940130aSm c940130aSm3 = this.a;
                    if (c940130aSm3.a == null) {
                        c940130aSm3.a = new Surface(surfaceTexture);
                        this.a.b = surfaceTexture;
                    } else {
                        try {
                            SurfaceTexture surfaceTexture2 = c940130aSm3.b;
                            if (surfaceTexture2 != null && !C940130aSm.LIZ(surfaceTexture2)) {
                                C940130aSm c940130aSm4 = this.a;
                                if (c940130aSm4.b != c940130aSm4.getSurfaceTexture()) {
                                    C940130aSm c940130aSm5 = this.a;
                                    c940130aSm5.setSurfaceTexture(c940130aSm5.b);
                                }
                            } else {
                                C940130aSm c940130aSm6 = this.a;
                                c940130aSm6.b = surfaceTexture;
                                c940130aSm6.a = new Surface(surfaceTexture);
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.ly.med.v.TextureVideoView$1", "onSurfaceTextureAvailable", "java/lang/Exception", ProfileManager.VERSION);
                            LLog.e("TextureVideoView", O.C("onSurfaceTextureAvailable encounter exception ", e.getMessage()));
                            C940130aSm c940130aSm7 = this.a;
                            c940130aSm7.b = surfaceTexture;
                            c940130aSm7.a = new Surface(surfaceTexture);
                        }
                    }
                    this.a.d = true;
                } else {
                    c940130aSm.a = new Surface(surfaceTexture);
                    this.a.b = surfaceTexture;
                }
                C940130aSm c940130aSm8 = this.a;
                TextureView.SurfaceTextureListener surfaceTextureListener = c940130aSm8.c;
                if (surfaceTextureListener != null) {
                    surfaceTextureListener.onSurfaceTextureAvailable(c940130aSm8.b, i, i2);
                }
            }
        });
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
                CatcherTrace.reportThrowable(e, "c.b.ly.med.v.TextureVideoView", "com_bytedance_lynx_media_view_TextureVideoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.Class[]] */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.lang.reflect.Method] */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.lang.reflect.Method] */
    /* JADX WARN: Type inference failed for: r8v6 */
    public static boolean LIZ(SurfaceTexture surfaceTexture) {
        if (surfaceTexture == null) {
            return true;
        }
        if (Build.VERSION.SDK_INT >= 26) {
            return surfaceTexture.isReleased();
        }
        Method method = null;
        ?? declaredMethod = 0;
        if (!TextUtils.isEmpty("isReleased")) {
            try {
                LLog.d("TextureVideoView", O.C("thread id : ", ThreadMethodProxy.currentThread().getName()));
                declaredMethod = SurfaceTexture.class.getMethod("isReleased", null);
                method = declaredMethod;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ly.med.v.TextureVideoView", "gmet", "java/lang/Throwable", ProfileManager.VERSION);
                LLog.e("TextureVideoView", O.C("exception in getMethod, pkg : ", SurfaceTexture.class.getName(), ", function : isReleased, ", th.toString()));
                try {
                    declaredMethod = SurfaceTexture.class.getDeclaredMethod("isReleased", declaredMethod);
                    method = declaredMethod;
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.ly.med.v.TextureVideoView", "gmet", "java/lang/Throwable", ProfileManager.VERSION);
                    LLog.e("TextureVideoView", O.C("exception in getMethod fallback ", th.getMessage()));
                    method = declaredMethod;
                }
            }
        }
        boolean zBooleanValue = false;
        if (method != null) {
            try {
                Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, surfaceTexture, new Object[0]);
                if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke instanceof Boolean) {
                    zBooleanValue = ((Boolean) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke).booleanValue();
                    return zBooleanValue;
                }
            } catch (IllegalAccessException e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.med.v.TextureVideoView", "isSurfaceTextureReleased", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                LLog.e("TextureVideoView", O.C("isSurfaceTextureReleased encounter exception ", e.getMessage()));
            } catch (InvocationTargetException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.ly.med.v.TextureVideoView", "isSurfaceTextureReleased", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
                LLog.e("TextureVideoView", O.C("isSurfaceTextureReleased encounter exception ", e2.getMessage()));
                return zBooleanValue;
            }
        }
        return zBooleanValue;
    }

    @Override // android.view.TextureView, android.view.View
    public final void onVisibilityChanged(View view, int i) {
        try {
            super.onVisibilityChanged(view, i);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ly.med.v.TextureVideoView", "ovis1cha1", "java/lang/Exception", ProfileManager.VERSION);
            LLog.e("TextureVideoView", O.C("onVisibilityChanged encounter exception ", e.getMessage()));
        }
        if (view == this && i == 0) {
            LIZIZ();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int suggestedMinimumWidth = getSuggestedMinimumWidth() + getPaddingLeft() + getPaddingRight();
        int suggestedMinimumHeight = getSuggestedMinimumHeight() + getPaddingTop() + getPaddingBottom();
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode == 1073741824) {
            suggestedMinimumWidth = size;
        } else if (mode == Integer.MIN_VALUE) {
            suggestedMinimumWidth = Math.min(suggestedMinimumWidth, size);
        }
        if (mode2 == 1073741824) {
            suggestedMinimumHeight = size2;
        } else if (mode2 == Integer.MIN_VALUE) {
            suggestedMinimumHeight = Math.min(suggestedMinimumHeight, size2);
        }
        int i5 = this.i;
        if (i5 != 1 && (i3 = this.e) > 0 && (i4 = this.f) > 0) {
            if (i5 == 2) {
                float f = suggestedMinimumHeight;
                float f2 = suggestedMinimumWidth;
                float f3 = i4;
                float f4 = i3;
                if (f3 / f4 > f / f2) {
                    suggestedMinimumHeight = (int) (f3 * ((f2 * 1.0f) / f4));
                } else {
                    suggestedMinimumWidth = (int) (f4 * ((f * 1.0f) / f3));
                }
                if (this.j != suggestedMinimumWidth || this.k != suggestedMinimumHeight) {
                    this.j = suggestedMinimumWidth;
                    this.k = suggestedMinimumHeight;
                }
                setMeasuredDimension(suggestedMinimumWidth, suggestedMinimumHeight);
                return;
            }
            float f5 = i3;
            float f6 = i4;
            int i6 = (int) (((suggestedMinimumWidth * 1.0f) / f5) * f6);
            if (i6 > suggestedMinimumHeight) {
                suggestedMinimumWidth = (int) (f5 * ((suggestedMinimumHeight * 1.0f) / f6));
            } else {
                suggestedMinimumHeight = i6;
            }
            if (this.j != suggestedMinimumWidth || this.k != suggestedMinimumHeight) {
                this.j = suggestedMinimumWidth;
                this.k = suggestedMinimumHeight;
            }
            setMeasuredDimension(suggestedMinimumWidth, suggestedMinimumHeight);
            return;
        }
        if (this.j != suggestedMinimumWidth || this.k != suggestedMinimumHeight) {
            this.j = suggestedMinimumWidth;
            this.k = suggestedMinimumHeight;
        }
        setMeasuredDimension(suggestedMinimumWidth, suggestedMinimumHeight);
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int width = getWidth();
        int height = getHeight();
        if (this.g != width || this.h != height) {
            this.g = width;
            this.h = height;
        }
    }
}
