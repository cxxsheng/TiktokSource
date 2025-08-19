package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RenderNode;
import android.os.Build;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RSRuntimeException;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xelement.blur.UIBlurView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.base.TraceEvent;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.behavior.ui.utils.BackgroundDrawable;
import com.lynx.tasm.behavior.ui.view.AndroidView;
import com.lynx.tasm.core.LynxThreadPool;
import com.lynx.tasm.utils.BlurUtils;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import t.TimonTransmit;

/* renamed from: X.1EjV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class ViewTreeObserverOnPreDrawListenerC2293701EjV extends AndroidView implements ViewTreeObserver.OnPreDrawListener {
    public static final String w = ViewTreeObserverOnPreDrawListenerC2293701EjV.class.getSimpleName();
    public RenderNode a;
    public float b;
    public boolean c;
    public boolean d;
    public float e;
    public Bitmap f;
    public C2293871Ejm g;
    public boolean h;
    public int[] i;
    public int[] j;
    public UIBlurView k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f4842m;
    public boolean n;
    public volatile RenderScript o;
    public volatile ScriptIntrinsicBlur p;
    public volatile boolean q;
    public Allocation r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public int f4843t;
    public boolean u;
    public volatile boolean v;

    public final synchronized void LIZIZ() {
        if (this.o != null) {
            this.o.destroy();
            this.o = null;
        }
        if (this.p != null) {
            this.p.destroy();
            this.p = null;
        }
    }

    public void getTargetParent() {
        TraceEvent.beginSection("BlurView.getTargetParent");
        setTargetBlurParent(this.k.getTargetParent());
        TraceEvent.endSection("BlurView.getTargetParent");
    }

    @Override // com.lynx.tasm.behavior.ui.view.AndroidView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.v = false;
        if (this.f4842m) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(getViewTreeObserver(), this);
            this.n = true;
        }
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        TraceEvent.beginSection("BlurView.updateBlur");
        View view = this.l;
        if (view != null && view.isDirty()) {
            updateBlur();
        }
        TraceEvent.endSection("BlurView.updateBlur");
        OnPreDrawLancet.cancelCount = 0;
        return true;
    }

    @Override // com.lynx.tasm.behavior.ui.view.AndroidView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.v = true;
        if (this.c) {
            if (!isHardwareAccelerated()) {
                LLog.e(w, "BlurView can't be used in not hardware-accelerated window!");
            } else {
                if (!this.n) {
                    return;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(getViewTreeObserver(), this);
                this.n = false;
            }
        }
    }

    public final void LIZLLL() {
        if (this.o != null && this.p != null) {
            if (this.f != null && this.b != 0.0f) {
                Allocation allocationCreateFromBitmap = Allocation.createFromBitmap(this.o, this.f);
                try {
                    try {
                        Bitmap bitmap = this.f;
                        if (bitmap.getHeight() != this.f4843t || bitmap.getWidth() != this.s) {
                            Allocation allocation = this.r;
                            if (allocation != null) {
                                allocation.destroy();
                            }
                            this.r = Allocation.createTyped(this.o, allocationCreateFromBitmap.getType());
                            this.s = this.f.getWidth();
                            this.f4843t = this.f.getHeight();
                        }
                        this.p.setRadius(this.b);
                        this.p.setInput(allocationCreateFromBitmap);
                        this.p.forEach(this.r);
                        this.r.copyTo(this.f);
                    } catch (RSRuntimeException e) {
                        CatcherTrace.reportThrowable(e, "c.b.ie.xe.blu2.BlurView", "renderScriptBlur", "android/renderscript/RSRuntimeException", ProfileManager.VERSION);
                        BlurUtils.iterativeBoxBlur(this.f, (int) this.b);
                    }
                    return;
                } finally {
                    allocationCreateFromBitmap.destroy();
                }
            }
            return;
        }
        if (Build.VERSION.SDK_INT < 31) {
            this.u = true;
        }
    }

    public final void updateBlur() {
        int[] iArr;
        if (this.c && this.d) {
            this.f.eraseColor(0);
            save();
            int[] iArr2 = this.i;
            if (iArr2 != null && (iArr = this.j) != null && iArr2.length >= 2 && iArr.length >= 2) {
                int i = iArr[0] - iArr2[0];
                int i2 = iArr[1] - iArr2[1];
                float height = getHeight() / this.f.getHeight();
                float width = getWidth() / this.f.getWidth();
                translate((-i) / width, (-i2) / height);
                scale(1.0f / width, 1.0f / height);
            }
            TraceEvent.beginSection("BlurView.draw");
            View view = this.l;
            if (view != null) {
                view.draw(this.g);
            }
            TraceEvent.endSection("BlurView.draw");
            restore();
            TraceEvent.beginSection("BlurView.blur");
            if (!BlurUtils.createEffect(this.a, this.b)) {
                LIZLLL();
            }
            RenderNode renderNode = this.a;
            if (renderNode != null) {
                renderNode.beginRecording().drawBitmap(this.f, 0.0f, 0.0f, (Paint) null);
                this.a.endRecording();
            }
            TraceEvent.endSection("BlurView.blur");
        }
    }

    public void setBlurViewLocation(int[] iArr) {
        this.j = iArr;
    }

    public void setLynxBaseUI(UIBlurView uIBlurView) {
        this.k = uIBlurView;
    }

    public void setRootLocation(int[] iArr) {
        this.i = iArr;
    }

    @Override // com.lynx.tasm.behavior.ui.view.AndroidView
    public void setBlurSampling(int i) {
        super.setBlurSampling(i);
        this.e = i;
    }

    public void setHasRadiusIfRadiusChanged(boolean z) {
        if (this.h != z) {
            this.h = z;
        }
    }

    public void setEnableBlurAutoUpdate(final boolean z) {
        if (this.c != z) {
            TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.1Ejf
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ViewTreeObserverOnPreDrawListenerC2293701EjV viewTreeObserverOnPreDrawListenerC2293701EjV = this.b;
                    boolean z2 = z;
                    viewTreeObserverOnPreDrawListenerC2293701EjV.c = z2;
                    if (z2) {
                        viewTreeObserverOnPreDrawListenerC2293701EjV.getTargetParent();
                        ViewTreeObserverOnPreDrawListenerC2293701EjV viewTreeObserverOnPreDrawListenerC2293701EjV2 = this.b;
                        viewTreeObserverOnPreDrawListenerC2293701EjV2.LJ(viewTreeObserverOnPreDrawListenerC2293701EjV2.getWidth(), this.b.getHeight());
                    } else {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(viewTreeObserverOnPreDrawListenerC2293701EjV.getViewTreeObserver(), viewTreeObserverOnPreDrawListenerC2293701EjV);
                        viewTreeObserverOnPreDrawListenerC2293701EjV.f4842m = false;
                        viewTreeObserverOnPreDrawListenerC2293701EjV.n = false;
                    }
                    this.b.invalidate();
                }
            });
        }
    }

    public void setBlurRadius(float f) {
        if (f < 0.0f) {
            f = 0.0f;
        }
        if (this.b != f) {
            this.b = f;
            postInvalidate();
        }
    }

    public ViewTreeObserverOnPreDrawListenerC2293701EjV(Context context) {
        super(context);
        this.c = true;
        this.e = 6.0f;
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            this.a = new RenderNode("BlurView");
            if (i >= 31) {
                return;
            }
        }
        LynxThreadPool.getBriefIOExecutor().execute(new Runnable() { // from class: X.1Ejd
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                final ViewTreeObserverOnPreDrawListenerC2293701EjV viewTreeObserverOnPreDrawListenerC2293701EjV = this.a;
                synchronized (viewTreeObserverOnPreDrawListenerC2293701EjV) {
                    TraceEvent.beginSection("BlurView.createRenderScript");
                    viewTreeObserverOnPreDrawListenerC2293701EjV.o = RenderScript.create(viewTreeObserverOnPreDrawListenerC2293701EjV.getContext());
                    viewTreeObserverOnPreDrawListenerC2293701EjV.p = ScriptIntrinsicBlur.create(viewTreeObserverOnPreDrawListenerC2293701EjV.o, Element.U8_4(viewTreeObserverOnPreDrawListenerC2293701EjV.o));
                    TraceEvent.endSection("BlurView.createRenderScript");
                    if (viewTreeObserverOnPreDrawListenerC2293701EjV.q) {
                        viewTreeObserverOnPreDrawListenerC2293701EjV.LIZIZ();
                    } else {
                        if (!viewTreeObserverOnPreDrawListenerC2293701EjV.v) {
                            return;
                        }
                        TimonTransmit.android_view_View_post(viewTreeObserverOnPreDrawListenerC2293701EjV, new Runnable() { // from class: X.1Eje
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                TraceEvent.beginSection("BlurView.reBlur");
                                ViewTreeObserverOnPreDrawListenerC2293701EjV viewTreeObserverOnPreDrawListenerC2293701EjV2 = viewTreeObserverOnPreDrawListenerC2293701EjV;
                                if (viewTreeObserverOnPreDrawListenerC2293701EjV2.u) {
                                    viewTreeObserverOnPreDrawListenerC2293701EjV2.LIZLLL();
                                    RenderNode renderNode = viewTreeObserverOnPreDrawListenerC2293701EjV.a;
                                    if (renderNode != null) {
                                        renderNode.beginRecording().drawBitmap(viewTreeObserverOnPreDrawListenerC2293701EjV.f, 0.0f, 0.0f, (Paint) null);
                                        viewTreeObserverOnPreDrawListenerC2293701EjV.a.endRecording();
                                    }
                                    ViewTreeObserverOnPreDrawListenerC2293701EjV viewTreeObserverOnPreDrawListenerC2293701EjV3 = viewTreeObserverOnPreDrawListenerC2293701EjV;
                                    viewTreeObserverOnPreDrawListenerC2293701EjV3.u = false;
                                    viewTreeObserverOnPreDrawListenerC2293701EjV3.invalidate();
                                }
                                TraceEvent.endSection("BlurView.reBlur");
                            }
                        });
                    }
                }
            }
        });
    }

    private void setTargetBlurParent(LynxBaseUI lynxBaseUI) {
        if (lynxBaseUI == null) {
            return;
        }
        if (lynxBaseUI.isFlatten() && (lynxBaseUI.getDrawParent() instanceof LynxUI)) {
            this.l = ((LynxUI) lynxBaseUI.getDrawParent()).getView();
        } else {
            if (!(lynxBaseUI instanceof LynxUI)) {
                return;
            }
            this.l = ((LynxUI) lynxBaseUI).getView();
        }
    }

    @Override // com.lynx.tasm.behavior.ui.view.AndroidView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.ie.xe.blu2.BlurView", "com_bytedance_ies_xelement_blur_BlurView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.lynx.tasm.behavior.ui.view.AndroidView, android.view.View
    public final void draw(Canvas canvas) {
        UIBlurView uIBlurView;
        BackgroundDrawable drawable;
        Path innerClipPathForBorderRadius;
        if (this.b != 0.0f && this.d && !this.u) {
            if (!(canvas instanceof C2293871Ejm)) {
                float height = getHeight() / this.f.getHeight();
                float width = getWidth() / this.f.getWidth();
                canvas.save();
                if (this.h && (uIBlurView = this.k) != null && uIBlurView.getLynxBackground() != null && (drawable = this.k.getLynxBackground().getDrawable()) != null && (innerClipPathForBorderRadius = drawable.getInnerClipPathForBorderRadius()) != null) {
                    canvas.clipPath(innerClipPathForBorderRadius);
                }
                canvas.scale(width, height);
                if (this.f != null) {
                    TraceEvent.beginSection("BlurView.innerDraw");
                    if (this.a != null && canvas.isHardwareAccelerated()) {
                        canvas.drawRenderNode(this.a);
                    } else {
                        canvas.drawBitmap(this.f, 0.0f, 0.0f, (Paint) null);
                    }
                    TraceEvent.endSection("BlurView.innerDraw");
                }
                canvas.restore();
            } else {
                return;
            }
        }
        super.draw(canvas);
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [X.1Ejm] */
    public final void LJ(int i, int i2) {
        if (!this.f4842m && this.c) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(getViewTreeObserver(), this);
            this.f4842m = true;
        }
        float f = i;
        if (((int) Math.ceil(f / this.e)) != 0) {
            float f2 = i2;
            if (((int) Math.ceil(f2 / this.e)) != 0) {
                int iCeil = (int) Math.ceil(f / this.e);
                int i3 = iCeil % 64;
                if (i3 != 0) {
                    iCeil = (iCeil - i3) + 64;
                }
                int iCeil2 = (int) Math.ceil(f2 / (f / iCeil));
                if (iCeil > 0 && iCeil2 > 0) {
                    Bitmap bitmap = this.f;
                    if (bitmap == null || bitmap.getHeight() != iCeil2 || this.f.getWidth() != iCeil) {
                        TraceEvent.beginSection("BlurView.createBitmap");
                        this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(iCeil, iCeil2, Bitmap.Config.ARGB_8888);
                        TraceEvent.endSection("BlurView.createBitmap");
                        final Bitmap bitmap2 = this.f;
                        this.g = new Canvas(bitmap2) { // from class: X.1Ejm
                        };
                        RenderNode renderNode = this.a;
                        if (renderNode != null) {
                            renderNode.setPosition(0, 0, this.f.getWidth(), this.f.getHeight());
                        }
                    }
                    this.d = true;
                }
            }
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (this.c) {
            if (this.h && getBackground() != null) {
                getBackground().setBounds(0, 0, i, i2);
            }
            LJ(i, i2);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.view.AndroidView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.c) {
            getTargetParent();
        }
    }
}
