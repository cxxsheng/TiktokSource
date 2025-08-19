package X;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.TextureView;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.reflect.ReflectUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.videoshop.entity.PlayEntity;
import com.ss.android.videoshop.log.VideoTracer;
import com.ss.android.videoshop.log.tracer.LogTracer;
import com.ss.android.videoshop.log.tracer.PathID;
import com.ss.android.videoshop.widget.CropStrategy;
import defpackage.v2;
import java.io.PrintStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: X.1GtH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2350721GtH extends TextureView implements InterfaceC2362221HSf, InterfaceC2350691GtE {
    public TextureView.SurfaceTextureListener a;
    public InterfaceC915620ZpF b;
    public boolean c;
    public boolean d;
    public Surface e;
    public SurfaceTexture f;
    public int g;
    public int h;
    public C2350711GtG i;
    public PlayEntity j;

    public View getGestureView() {
        return this;
    }

    @Override // X.InterfaceC2362221HSf
    public SurfaceHolder getSurfaceHolder() {
        return null;
    }

    @Override // X.InterfaceC2362221HSf
    public View getView() {
        return this;
    }

    public PlayEntity getPlayEntity() {
        return this.j;
    }

    @Override // X.InterfaceC2362221HSf
    public Surface getSurface() {
        return this.e;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    public float getCenterCropScaleFactor() {
        return this.i.LIZ();
    }

    public float getCenterInsideScaleFactor() {
        this.i.getClass();
        return 1.0f;
    }

    public float getLayoutScaleFactor() {
        return this.i.LIZJ();
    }

    public int getVideoHeight() {
        return this.i.LIZJ;
    }

    public int getVideoWidth() {
        return this.i.LIZIZ;
    }

    public float getRealBottom() {
        return getRealTop() + getRealHeight();
    }

    public float getRealHeight() {
        return getHeight() * getScaleY();
    }

    public float getRealRight() {
        return getRealLeft() + getRealWidth();
    }

    public float getRealWidth() {
        return getWidth() * getScaleX();
    }

    @Override // android.view.TextureView, android.view.View
    public final void onAttachedToWindow() {
        C2350711GtG c2350711GtG = this.i;
        c2350711GtG.LIZLLL = 0;
        c2350711GtG.LJ = 0;
        super.onAttachedToWindow();
    }

    public float getRealLeft() {
        return getLeft() + ((getWidth() - getRealWidth()) / 2.0f) + getTranslationX();
    }

    public float getRealTop() {
        return getTop() + ((getHeight() - getRealHeight()) / 2.0f) + getTranslationY();
    }

    public Rect getRealViewRect() {
        return new Rect((int) getRealLeft(), (int) getRealTop(), (int) getRealRight(), (int) getRealBottom());
    }

    public RectF getRealViewRectF() {
        return new RectF(getRealLeft(), getRealTop(), getRealRight(), getRealBottom());
    }

    public RectF getViewRect() {
        C2350711GtG c2350711GtG = this.i;
        c2350711GtG.getClass();
        return new RectF(c2350711GtG.LIZLLL(), c2350711GtG.LJ(), c2350711GtG.LIZLLL() + (c2350711GtG.LIZ.getWidth() * c2350711GtG.LIZ.getScaleX()), c2350711GtG.LJ() + (c2350711GtG.LIZ.getHeight() * c2350711GtG.LIZ.getScaleY()));
    }

    public final void LIZIZ() {
        Surface surface;
        if (this.c && this.f != null && this.d && (surface = this.e) != null && surface.isValid() && this.f != getSurfaceTexture()) {
            boolean zLIZ = LIZ(this.f);
            PrintStream printStream = System.err;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isSurfaceTextureReleased:");
            sb.append(zLIZ);
            printStream.println(StringBuilderCache.release(sb));
            if (!zLIZ) {
                setSurfaceTexture(this.f);
                InterfaceC915620ZpF interfaceC915620ZpF = this.b;
                if (interfaceC915620ZpF != null) {
                    interfaceC915620ZpF.onSurfaceCreated();
                }
                TextureView.SurfaceTextureListener surfaceTextureListener = this.a;
                if (surfaceTextureListener != null) {
                    surfaceTextureListener.onSurfaceTextureAvailable(this.f, 0, 0);
                }
            }
        }
    }

    @Override // X.InterfaceC2362221HSf
    public void setPlayEntity(PlayEntity playEntity) {
        this.j = playEntity;
    }

    public void setReuseSurfaceTexture(boolean z) {
        this.c = z;
    }

    @Override // X.InterfaceC2362221HSf
    public void setSurfaceCallback(InterfaceC915620ZpF interfaceC915620ZpF) {
        this.b = interfaceC915620ZpF;
    }

    @Override // android.view.TextureView
    public void setSurfaceTextureListener(TextureView.SurfaceTextureListener surfaceTextureListener) {
        this.a = surfaceTextureListener;
    }

    public void setOptimizeBlackSide(boolean z) {
        this.i.LJIIL = z;
    }

    public void setOptimizeNormalFillScreen(boolean z) {
        this.i.LJIILIIL = z;
    }

    public void setResizeListener(InterfaceC2350731GtI interfaceC2350731GtI) {
        this.i.getClass();
    }

    public void setRotatable(boolean z) {
        this.i.getClass();
    }

    public void setScalable(boolean z) {
        this.i.getClass();
    }

    public void setTranslatable(boolean z) {
        this.i.getClass();
    }

    public void setZoomingEnabled(boolean z) {
        this.i.LJIILJJIL = z;
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        if (getVisibility() == 0 && i == 0) {
            LIZIZ();
        }
    }

    public void setTextureLayout(int i) {
        C2350711GtG c2350711GtG = this.i;
        if (c2350711GtG.LJIIIZ != i) {
            c2350711GtG.LJIIIZ = i;
            c2350711GtG.LIZ.requestLayout();
        }
    }

    @Override // android.view.TextureView
    public void setTransform(Matrix matrix) {
        super.setTransform(matrix);
        this.i.getClass();
    }

    public C2350721GtH(Context context) {
        super(context, null);
        this.i = new C2350711GtG(this, this);
        super.setSurfaceTextureListener(new TextureView.SurfaceTextureListener() { // from class: X.0ZpG
            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
                TextureView.SurfaceTextureListener surfaceTextureListener = this.a.a;
                if (surfaceTextureListener != null) {
                    surfaceTextureListener.onSurfaceTextureUpdated(surfaceTexture);
                }
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
                Surface surface;
                C2350721GtH c2350721GtH = this.a;
                if (c2350721GtH.c && !c2350721GtH.d && (surface = c2350721GtH.e) != null) {
                    surface.release();
                    C2350721GtH c2350721GtH2 = this.a;
                    c2350721GtH2.e = null;
                    c2350721GtH2.f = null;
                }
                TextureView.SurfaceTextureListener surfaceTextureListener = this.a.a;
                if (surfaceTextureListener != null) {
                    surfaceTextureListener.onSurfaceTextureDestroyed(surfaceTexture);
                }
                InterfaceC915620ZpF interfaceC915620ZpF = this.a.b;
                if (interfaceC915620ZpF != null) {
                    interfaceC915620ZpF.onSurfaceDestroyed();
                }
                C2350721GtH c2350721GtH3 = this.a;
                if (!c2350721GtH3.c) {
                    Surface surface2 = c2350721GtH3.e;
                    if (surface2 != null) {
                        surface2.release();
                        c2350721GtH3.e = null;
                    }
                    c2350721GtH3.d = false;
                    c2350721GtH3.e = null;
                    c2350721GtH3.f = null;
                }
                return !this.a.c;
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onSurfaceTextureSizeChanged width:");
                sb.append(i);
                sb.append(" height:");
                sb.append(i2);
                StringBuilderCache.release(sb);
                InterfaceC915620ZpF interfaceC915620ZpF = this.a.b;
                if (interfaceC915620ZpF != null) {
                    interfaceC915620ZpF.onSurfaceChanged();
                }
                TextureView.SurfaceTextureListener surfaceTextureListener = this.a.a;
                if (surfaceTextureListener != null) {
                    surfaceTextureListener.onSurfaceTextureSizeChanged(surfaceTexture, i, i2);
                }
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
                C2350721GtH c2350721GtH = this.a;
                if (c2350721GtH.c) {
                    Surface surface = c2350721GtH.e;
                    if (surface != null && (!c2350721GtH.d || !surface.isValid())) {
                        this.a.e.release();
                        C2350721GtH c2350721GtH2 = this.a;
                        c2350721GtH2.e = null;
                        c2350721GtH2.f = null;
                    }
                    C2350721GtH c2350721GtH3 = this.a;
                    if (c2350721GtH3.e == null) {
                        c2350721GtH3.e = new Surface(surfaceTexture);
                        this.a.f = surfaceTexture;
                    } else {
                        try {
                            SurfaceTexture surfaceTexture2 = c2350721GtH3.f;
                            if (surfaceTexture2 != null && !C2350721GtH.LIZ(surfaceTexture2)) {
                                C2350721GtH c2350721GtH4 = this.a;
                                if (c2350721GtH4.f != c2350721GtH4.getSurfaceTexture()) {
                                    C2350721GtH c2350721GtH5 = this.a;
                                    c2350721GtH5.setSurfaceTexture(c2350721GtH5.f);
                                }
                            } else {
                                C2350721GtH c2350721GtH6 = this.a;
                                c2350721GtH6.f = surfaceTexture;
                                c2350721GtH6.e = new Surface(surfaceTexture);
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.videoshop.mediaview.TextureVideoView$1", "onSurfaceTextureAvailable", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            e.getMessage();
                            C2350721GtH c2350721GtH7 = this.a;
                            c2350721GtH7.f = surfaceTexture;
                            c2350721GtH7.e = new Surface(surfaceTexture);
                        }
                    }
                    this.a.d = true;
                } else {
                    c2350721GtH.e = new Surface(surfaceTexture);
                    this.a.f = surfaceTexture;
                }
                InterfaceC915620ZpF interfaceC915620ZpF = this.a.b;
                if (interfaceC915620ZpF != null) {
                    interfaceC915620ZpF.onSurfaceCreated();
                }
                C2350721GtH c2350721GtH8 = this.a;
                TextureView.SurfaceTextureListener surfaceTextureListener = c2350721GtH8.a;
                if (surfaceTextureListener != null) {
                    surfaceTextureListener.onSurfaceTextureAvailable(c2350721GtH8.f, i, i2);
                }
            }
        });
    }

    public void setCropStrategy(CropStrategy cropStrategy) {
        C2350711GtG c2350711GtG = this.i;
        if (cropStrategy != c2350711GtG.LJIIJ) {
            c2350711GtG.LJIIJ = cropStrategy;
            c2350711GtG.LJIIJJI = null;
            c2350711GtG.LIZ.requestLayout();
        }
    }

    @Override // android.view.View
    public void setKeepScreenOn(boolean z) {
        super.setKeepScreenOn(z);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("texture view keep_screen_on:");
        sb.append(Boolean.valueOf(z).toString());
        StringBuilderCache.release(sb);
    }

    public void setMaxScaleFactor(float f) {
        C2350711GtG c2350711GtG = this.i;
        c2350711GtG.getClass();
        if (!Float.isNaN(f) && f >= 0.0f && f <= Float.MAX_VALUE) {
            c2350711GtG.LJII = f;
        }
    }

    public void setMinScaleFactor(float f) {
        C2350711GtG c2350711GtG = this.i;
        c2350711GtG.getClass();
        if (!Float.isNaN(f) && f >= 0.0f && f <= Float.MAX_VALUE) {
            c2350711GtG.LJIIIIZZ = f;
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
                CatcherTrace.reportThrowable(e, "c.s.a.videoshop.mediaview.TextureVideoView", "com_ss_android_videoshop_mediaview_TextureVideoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static boolean LIZ(SurfaceTexture surfaceTexture) {
        if (surfaceTexture == null) {
            return true;
        }
        if (Build.VERSION.SDK_INT >= 26) {
            return surfaceTexture.isReleased();
        }
        Method method = ReflectUtils.getMethod(SurfaceTexture.class, "isReleased", null);
        boolean zBooleanValue = false;
        if (method != null) {
            try {
                Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, surfaceTexture, new Object[0]);
                if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke instanceof Boolean) {
                    zBooleanValue = ((Boolean) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke).booleanValue();
                    return zBooleanValue;
                }
            } catch (IllegalAccessException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.videoshop.mediaview.TextureVideoView", "isSurfaceTextureReleased", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return zBooleanValue;
            } catch (InvocationTargetException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.videoshop.mediaview.TextureVideoView", "isSurfaceTextureReleased", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
        }
        return zBooleanValue;
    }

    @Override // android.view.TextureView, android.view.View
    public final void onVisibilityChanged(View view, int i) {
        try {
            super.onVisibilityChanged(view, i);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.videoshop.mediaview.TextureVideoView", "ovis1cha1", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (view == this && i == 0) {
            LIZIZ();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("widthMeasureSpec:");
        sb.append(View.MeasureSpec.toString(i));
        StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("heightMeasureSpec:");
        sb2.append(View.MeasureSpec.toString(i2));
        StringBuilderCache.release(sb2);
        Pair<Integer, Integer> pairLJFF = this.i.LJFF(i, i2, getSuggestedMinimumWidth() + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumHeight() + getPaddingTop() + getPaddingBottom());
        setMeasuredDimension(((Integer) pairLJFF.first).intValue(), ((Integer) pairLJFF.second).intValue());
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int width = getWidth();
        int height = getHeight();
        if (this.g != width || this.h != height) {
            this.g = width;
            this.h = height;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tv_size_layout:");
            sb.append(width);
            sb.append("*");
            sb.append(height);
            sb.append(" parent:");
            sb.append(this.i.LJFF);
            sb.append("*");
            sb.append(this.i.LJI);
            String strRelease = StringBuilderCache.release(sb);
            VideoTracer videoTracer = VideoTracer.INS;
            PlayEntity playEntity = this.j;
            C2350711GtG c2350711GtG = this.i;
            videoTracer.updateTextureSize(playEntity, width, height, c2350711GtG.LJFF, c2350711GtG.LJI, getScaleX(), getContext());
            C2330251G3g c2330251G3gLIZIZ = C2330251G3g.LIZIZ("TVOnLayout", PathID.TEXTURE_SIZE, 6);
            if (c2330251G3gLIZIZ != null) {
                c2330251G3gLIZIZ.LIZ("info", strRelease);
                LogTracer.INS.addTrace(this.j, c2330251G3gLIZIZ);
            }
        }
    }
}
