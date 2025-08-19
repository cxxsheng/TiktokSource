package X;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.OrientationEventListener;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.core.view.ViewCompat;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.journeyapps.barcodescanner.camera.CameraSettings;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0wBX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class C1775120wBX extends ViewGroup {
    public C1774960wBH a;
    public WindowManager b;
    public TransmitHandler c;
    public boolean d;
    public SurfaceView e;
    public TextureView f;
    public boolean g;
    public C1775180wBd h;
    public int i;
    public final List<InterfaceC1775190wBe> j;
    public C1775040wBP k;
    public CameraSettings l;

    /* renamed from: m, reason: collision with root package name */
    public C1775060wBR f3740m;
    public C1775060wBR n;
    public Rect o;
    public C1775060wBR p;
    public Rect q;
    public Rect r;
    public C1775060wBR s;

    /* renamed from: t, reason: collision with root package name */
    public double f3741t;
    public AbstractC1775090wBU u;
    public boolean v;
    public final SurfaceHolderCallbackC1775160wBb w;
    public final C1775210wBg x;
    public final C1775150wBa y;

    public void LIZJ() {
    }

    public C1774960wBH getCameraInstance() {
        return this.a;
    }

    public CameraSettings getCameraSettings() {
        return this.l;
    }

    public Rect getFramingRect() {
        return this.q;
    }

    public C1775060wBR getFramingRectSize() {
        return this.s;
    }

    public double getMarginFraction() {
        return this.f3741t;
    }

    public Rect getPreviewFramingRect() {
        return this.r;
    }

    private int getDisplayRotation() {
        return this.b.getDefaultDisplay().getRotation();
    }

    public final void LJ() {
        if (this.a != null && getDisplayRotation() != this.i) {
            LIZIZ();
            LIZLLL();
        }
    }

    public AbstractC1775090wBU getPreviewScalingStrategy() {
        AbstractC1775090wBU abstractC1775090wBU = this.u;
        if (abstractC1775090wBU != null) {
            return abstractC1775090wBU;
        }
        if (this.f != null) {
            return new C1775070wBS();
        }
        return new C1775050wBQ();
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState();
        Bundle bundle = new Bundle();
        bundle.putParcelable("super", parcelableOnSaveInstanceState);
        bundle.putBoolean("torch", this.v);
        return bundle;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.d) {
            TextureView textureView = new TextureView(getContext());
            this.f = textureView;
            textureView.setSurfaceTextureListener(new TextureViewSurfaceTextureListenerC1775170wBc(this));
            addView(this.f);
            return;
        }
        SurfaceView surfaceView = new SurfaceView(getContext());
        this.e = surfaceView;
        SurfaceHolder holder = surfaceView.getHolder();
        SurfaceHolderCallbackC1775160wBb surfaceHolderCallbackC1775160wBb = this.w;
        if (surfaceHolderCallbackC1775160wBb != null) {
            CallbackContextCarrier.captureAndSet(surfaceHolderCallbackC1775160wBb);
        }
        holder.addCallback(surfaceHolderCallbackC1775160wBb);
        addView(this.e);
    }

    public void LIZIZ() {
        TextureView textureView;
        SurfaceView surfaceView;
        C783660Uht.LIZ();
        this.i = -1;
        C1774960wBH c1774960wBH = this.a;
        if (c1774960wBH != null) {
            C783660Uht.LIZ();
            if (c1774960wBH.LJFF) {
                c1774960wBH.LIZ.LIZIZ(c1774960wBH.LJIIJ);
            }
            c1774960wBH.LJFF = false;
            this.a = null;
            this.g = false;
        }
        if (this.p == null && (surfaceView = this.e) != null) {
            surfaceView.getHolder().removeCallback(this.w);
        }
        if (this.p == null && (textureView = this.f) != null) {
            textureView.setSurfaceTextureListener(null);
        }
        this.f3740m = null;
        this.n = null;
        this.r = null;
        C1775180wBd c1775180wBd = this.h;
        C1775140wBZ c1775140wBZ = c1775180wBd.LIZJ;
        if (c1775140wBZ != null) {
            c1775140wBZ.disable();
        }
        c1775180wBd.LIZJ = null;
        c1775180wBd.LIZIZ = null;
        c1775180wBd.LIZLLL = null;
        this.y.LIZLLL();
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [X.0wBZ, android.view.OrientationEventListener] */
    public final void LIZLLL() {
        C783660Uht.LIZ();
        if (this.a == null) {
            C1774960wBH c1774960wBH = new C1774960wBH(getContext());
            CameraSettings cameraSettings = this.l;
            if (!c1774960wBH.LJFF) {
                c1774960wBH.LJI = cameraSettings;
                c1774960wBH.LIZJ.LJI = cameraSettings;
            }
            this.a = c1774960wBH;
            c1774960wBH.LIZLLL = this.c;
            C783660Uht.LIZ();
            c1774960wBH.LJFF = true;
            C1097060eXt c1097060eXt = c1774960wBH.LIZ;
            RunnableC1774950wBG runnableC1774950wBG = c1774960wBH.LJII;
            synchronized (c1097060eXt.LIZLLL) {
                c1097060eXt.LIZJ++;
                c1097060eXt.LIZIZ(runnableC1774950wBG);
            }
            this.i = getDisplayRotation();
        }
        if (this.p != null) {
            LJI();
        } else {
            SurfaceView surfaceView = this.e;
            if (surfaceView != null) {
                SurfaceHolder holder = surfaceView.getHolder();
                SurfaceHolderCallbackC1775160wBb surfaceHolderCallbackC1775160wBb = this.w;
                if (surfaceHolderCallbackC1775160wBb != null) {
                    CallbackContextCarrier.captureAndSet(surfaceHolderCallbackC1775160wBb);
                }
                holder.addCallback(surfaceHolderCallbackC1775160wBb);
            } else {
                TextureView textureView = this.f;
                if (textureView != null) {
                    if (textureView.isAvailable()) {
                        new TextureViewSurfaceTextureListenerC1775170wBc(this).onSurfaceTextureSizeChanged(this.f.getSurfaceTexture(), this.f.getWidth(), this.f.getHeight());
                    } else {
                        this.f.setSurfaceTextureListener(new TextureViewSurfaceTextureListenerC1775170wBc(this));
                    }
                }
            }
        }
        requestLayout();
        final C1775180wBd c1775180wBd = this.h;
        Context context = getContext();
        C1775210wBg c1775210wBg = this.x;
        C1775140wBZ c1775140wBZ = c1775180wBd.LIZJ;
        if (c1775140wBZ != null) {
            c1775140wBZ.disable();
        }
        c1775180wBd.LIZJ = null;
        c1775180wBd.LIZIZ = null;
        c1775180wBd.LIZLLL = null;
        final Context applicationContext = context.getApplicationContext();
        c1775180wBd.LIZLLL = c1775210wBg;
        c1775180wBd.LIZIZ = (WindowManager) applicationContext.getSystemService("window");
        ?? r0 = new OrientationEventListener(applicationContext) { // from class: X.0wBZ
            @Override // android.view.OrientationEventListener
            public final void onOrientationChanged(int i) {
                C1775180wBd c1775180wBd2 = c1775180wBd;
                WindowManager windowManager = c1775180wBd2.LIZIZ;
                InterfaceC1775220wBh interfaceC1775220wBh = c1775180wBd2.LIZLLL;
                if (windowManager != null && interfaceC1775220wBh != null) {
                    int rotation = windowManager.getDefaultDisplay().getRotation();
                    C1775180wBd c1775180wBd3 = c1775180wBd;
                    if (rotation != c1775180wBd3.LIZ) {
                        c1775180wBd3.LIZ = rotation;
                        final C1775210wBg c1775210wBg2 = (C1775210wBg) interfaceC1775220wBh;
                        c1775210wBg2.LIZ.c.postDelayed(new Runnable() { // from class: X.0wBf
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                c1775210wBg2.LIZ.LJ();
                            }
                        }, 250L);
                    }
                }
            }
        };
        c1775180wBd.LIZJ = r0;
        r0.enable();
        c1775180wBd.LIZ = c1775180wBd.LIZIZ.getDefaultDisplay().getRotation();
    }

    public final void LJI() {
        Rect rect;
        float f;
        C1775060wBR c1775060wBR = this.p;
        if (c1775060wBR != null && this.n != null && (rect = this.o) != null) {
            if (this.e != null && c1775060wBR.equals(new C1775060wBR(rect.width(), this.o.height()))) {
                LJFF(new C1775020wBN(this.e.getHolder()));
                return;
            }
            TextureView textureView = this.f;
            if (textureView == null || textureView.getSurfaceTexture() == null) {
                return;
            }
            if (this.n != null) {
                int width = this.f.getWidth();
                int height = this.f.getHeight();
                C1775060wBR c1775060wBR2 = this.n;
                float f2 = width / height;
                float f3 = c1775060wBR2.a / c1775060wBR2.b;
                float f4 = 1.0f;
                if (f2 < f3) {
                    float f5 = f3 / f2;
                    f = 1.0f;
                    f4 = f5;
                } else {
                    f = f2 / f3;
                }
                Matrix matrix = new Matrix();
                matrix.setScale(f4, f);
                float f6 = width;
                float f7 = height;
                matrix.postTranslate((f6 - (f4 * f6)) / 2.0f, (f7 - (f * f7)) / 2.0f);
                this.f.setTransform(matrix);
            }
            LJFF(new C1775020wBN(this.f.getSurfaceTexture()));
        }
    }

    public void setCameraSettings(CameraSettings cameraSettings) {
        this.l = cameraSettings;
    }

    public void setFramingRectSize(C1775060wBR c1775060wBR) {
        this.s = c1775060wBR;
    }

    public void setPreviewScalingStrategy(AbstractC1775090wBU abstractC1775090wBU) {
        this.u = abstractC1775090wBU;
    }

    public void setUseTextureView(boolean z) {
        this.d = z;
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof Bundle)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        Bundle bundle = (Bundle) parcelable;
        super.onRestoreInstanceState(bundle.getParcelable("super"));
        setTorch(bundle.getBoolean("torch"));
    }

    public void setMarginFraction(double d) {
        if (d < 0.5d) {
            this.f3741t = d;
            return;
        }
        throw new IllegalArgumentException("The margin fraction must be less than 0.5");
    }

    public void setTorch(boolean z) {
        this.v = z;
        C1774960wBH c1774960wBH = this.a;
        if (c1774960wBH != null) {
            C783660Uht.LIZ();
            if (c1774960wBH.LJFF) {
                c1774960wBH.LIZ.LIZIZ(new RunnableC1775030wBO(c1774960wBH, z));
            }
        }
    }

    public final void LJFF(C1775020wBN c1775020wBN) {
        C1774960wBH c1774960wBH;
        if (!this.g && (c1774960wBH = this.a) != null) {
            c1774960wBH.LIZIZ = c1775020wBN;
            C783660Uht.LIZ();
            if (c1774960wBH.LJFF) {
                c1774960wBH.LIZ.LIZIZ(c1774960wBH.LJIIIZ);
                this.g = true;
                LIZJ();
                this.y.LIZIZ();
                return;
            }
            throw new IllegalStateException("CameraInstance is not open");
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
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

    public final void LIZ(AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040f8c, R.attr.__res_0x7f040f8d, R.attr.__res_0x7f040f8f, R.attr.__res_0x7f040f92});
        int dimension = (int) typedArrayObtainStyledAttributes.getDimension(1, -1.0f);
        int dimension2 = (int) typedArrayObtainStyledAttributes.getDimension(0, -1.0f);
        if (dimension > 0 && dimension2 > 0) {
            this.s = new C1775060wBR(dimension, dimension2);
        }
        this.d = typedArrayObtainStyledAttributes.getBoolean(3, true);
        int integer = typedArrayObtainStyledAttributes.getInteger(2, -1);
        if (integer == 1) {
            this.u = new C1775070wBS();
        } else if (integer == 2) {
            this.u = new C1775050wBQ();
        } else if (integer == 3) {
            this.u = new AbstractC1775090wBU() { // from class: X.0wBT
                @Override // X.AbstractC1775090wBU
                public final Rect LIZIZ(C1775060wBR c1775060wBR, C1775060wBR c1775060wBR2) {
                    return new Rect(0, 0, c1775060wBR2.a, c1775060wBR2.b);
                }

                @Override // X.AbstractC1775090wBU
                public final float LIZ(C1775060wBR c1775060wBR, C1775060wBR c1775060wBR2) {
                    int i;
                    int i2 = c1775060wBR.a;
                    if (i2 > 0 && (i = c1775060wBR.b) > 0) {
                        int i3 = c1775060wBR2.a;
                        float f = (i2 * 1.0f) / i3;
                        if (f < 1.0f) {
                            f = 1.0f / f;
                        }
                        int i4 = c1775060wBR2.b;
                        float f2 = (i * 1.0f) / i4;
                        if (f2 < 1.0f) {
                            f2 = 1.0f / f2;
                        }
                        float f3 = (1.0f / f) / f2;
                        float f4 = ((i2 * 1.0f) / i) / ((i3 * 1.0f) / i4);
                        if (f4 < 1.0f) {
                            f4 = 1.0f / f4;
                        }
                        return f3 * (((1.0f / f4) / f4) / f4);
                    }
                    return 0.0f;
                }
            };
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0wBb] */
    public C1775120wBX(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.i = -1;
        this.j = new ArrayList();
        this.l = new CameraSettings();
        this.q = null;
        this.r = null;
        this.s = null;
        this.f3741t = 0.1d;
        this.u = null;
        this.v = false;
        this.w = new SurfaceHolder.Callback() { // from class: X.0wBb
            public AsyncContext _async_context;

            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceCreated(SurfaceHolder surfaceHolder) {
                CallbackContextCarrier.restore(CallbackContextCarrier.replay(this._async_context));
            }

            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
                this.a.p = null;
            }

            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
                if (surfaceHolder == null) {
                    return;
                }
                C1775120wBX c1775120wBX = this.a;
                c1775120wBX.p = new C1775060wBR(i2, i3);
                c1775120wBX.LJI();
            }
        };
        Handler.Callback callback = new Handler.Callback() { // from class: X.0wBY
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    return LIZ(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final boolean LIZ(Message message) {
                C1775040wBP c1775040wBP;
                int i = message.what;
                if (i == R.id._5gv_res_0x7f0acc0d) {
                    C1775120wBX c1775120wBX = this.a;
                    C1775060wBR c1775060wBR = (C1775060wBR) message.obj;
                    c1775120wBX.n = c1775060wBR;
                    C1775060wBR c1775060wBR2 = c1775120wBX.f3740m;
                    if (c1775060wBR2 != null) {
                        if (c1775060wBR != null && (c1775040wBP = c1775120wBX.k) != null) {
                            int i2 = c1775060wBR.a;
                            int i3 = c1775060wBR.b;
                            int i4 = c1775060wBR2.a;
                            int i5 = c1775060wBR2.b;
                            c1775120wBX.o = c1775040wBP.LIZJ.LIZIZ(c1775060wBR, c1775040wBP.LIZ);
                            Rect rect = new Rect(0, 0, i4, i5);
                            Rect rect2 = c1775120wBX.o;
                            Rect rect3 = new Rect(rect);
                            rect3.intersect(rect2);
                            if (c1775120wBX.s != null) {
                                rect3.inset(Math.max(0, (rect3.width() - c1775120wBX.s.a) / 2), Math.max(0, (rect3.height() - c1775120wBX.s.b) / 2));
                            } else {
                                int iMin = (int) Math.min(rect3.width() * c1775120wBX.f3741t, rect3.height() * c1775120wBX.f3741t);
                                rect3.inset(iMin, iMin);
                                if (rect3.height() > rect3.width()) {
                                    rect3.inset(0, (rect3.height() - rect3.width()) / 2);
                                }
                            }
                            c1775120wBX.q = rect3;
                            Rect rect4 = new Rect(c1775120wBX.q);
                            Rect rect5 = c1775120wBX.o;
                            rect4.offset(-rect5.left, -rect5.top);
                            Rect rect6 = new Rect((rect4.left * i2) / c1775120wBX.o.width(), (rect4.top * i3) / c1775120wBX.o.height(), (rect4.right * i2) / c1775120wBX.o.width(), (rect4.bottom * i3) / c1775120wBX.o.height());
                            c1775120wBX.r = rect6;
                            if (rect6.width() > 0 && c1775120wBX.r.height() > 0) {
                                c1775120wBX.y.LIZ();
                            } else {
                                c1775120wBX.r = null;
                                c1775120wBX.q = null;
                            }
                            c1775120wBX.requestLayout();
                            c1775120wBX.LJI();
                        } else {
                            c1775120wBX.r = null;
                            c1775120wBX.q = null;
                            c1775120wBX.o = null;
                            throw new IllegalStateException("containerSize or previewSize is not set yet");
                        }
                    }
                    return true;
                }
                if (i == R.id._5gq_res_0x7f0acc08) {
                    Exception exc = (Exception) message.obj;
                    C1775120wBX c1775120wBX2 = this.a;
                    if (c1775120wBX2.a != null) {
                        c1775120wBX2.LIZIZ();
                        this.a.y.LIZJ(exc);
                    }
                }
                return false;
            }
        };
        this.x = new C1775210wBg(this);
        this.y = new C1775150wBa(this);
        if (getBackground() == null) {
            setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        }
        LIZ(attributeSet);
        this.b = (WindowManager) context.getSystemService("window");
        TransmitHandler transmitHandler = new TransmitHandler(callback);
        QmiHandler.setName2(transmitHandler, "CameraPreview_initialize_stateHandler");
        this.c = transmitHandler;
        this.h = new C1775180wBd();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        C1775060wBR c1775060wBR = new C1775060wBR(i3 - i, i4 - i2);
        this.f3740m = c1775060wBR;
        C1774960wBH c1774960wBH = this.a;
        if (c1774960wBH != null && c1774960wBH.LJ == null) {
            C1775040wBP c1775040wBP = new C1775040wBP(getDisplayRotation(), c1775060wBR);
            this.k = c1775040wBP;
            c1775040wBP.LIZJ = getPreviewScalingStrategy();
            C1774960wBH c1774960wBH2 = this.a;
            C1775040wBP c1775040wBP2 = this.k;
            c1774960wBH2.LJ = c1775040wBP2;
            c1774960wBH2.LIZJ.LJII = c1775040wBP2;
            C783660Uht.LIZ();
            if (c1774960wBH2.LJFF) {
                c1774960wBH2.LIZ.LIZIZ(c1774960wBH2.LJIIIIZZ);
                boolean z2 = this.v;
                if (z2) {
                    C1774960wBH c1774960wBH3 = this.a;
                    c1774960wBH3.getClass();
                    C783660Uht.LIZ();
                    if (c1774960wBH3.LJFF) {
                        c1774960wBH3.LIZ.LIZIZ(new RunnableC1775030wBO(c1774960wBH3, z2));
                    }
                }
            } else {
                throw new IllegalStateException("CameraInstance is not open");
            }
        }
        SurfaceView surfaceView = this.e;
        if (surfaceView != null) {
            Rect rect = this.o;
            if (rect == null) {
                surfaceView.layout(0, 0, getWidth(), getHeight());
                return;
            } else {
                surfaceView.layout(rect.left, rect.top, rect.right, rect.bottom);
                return;
            }
        }
        TextureView textureView = this.f;
        if (textureView == null) {
            return;
        }
        textureView.layout(0, 0, getWidth(), getHeight());
    }
}
