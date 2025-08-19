package com.bytedance.android.ecom.arch.slice.render.elements.blurview;

import X.C0XNL;
import X.C283300Awn;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.os.Build;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import com.GlobalProxyLancet;
import com.bytedance.android.ecom.arch.slice.debug.SlcDebug;
import com.bytedance.android.ecom.arch.slice.render.util.SlcViewExtensionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.imagepipeline.nativecode.NativeBlurFilter;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS347S0000000_49;
import kotlin.jvm.internal.ALambdaS14S0002000_4;
import kotlin.jvm.internal.ALambdaS880S0100000_49;

/* loaded from: classes46.dex */
public final class SlcBackdropBlurElementView extends C283300Awn implements ViewTreeObserver.OnPreDrawListener {
    public float e;
    public int f;
    public Bitmap g;
    public Canvas h;
    public boolean i;
    public View j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public int[] f5349m;
    public int[] n;
    public final RenderNode o;
    public RenderScript p;
    public ScriptIntrinsicBlur q;
    public Allocation r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public int f5350t;
    public int u;
    public int v;

    private final int[] getBlurViewLocations() {
        int[] iArr = this.n;
        if (iArr == null) {
            int[] iArr2 = new int[2];
            this.n = iArr2;
            return iArr2;
        }
        return iArr;
    }

    private final RenderScript getRenderScript() {
        RenderScript renderScript = this.p;
        if (renderScript == null) {
            RenderScript renderScriptCreate = RenderScript.create(getContext());
            this.p = renderScriptCreate;
            return renderScriptCreate;
        }
        return renderScript;
    }

    private final int[] getTargetViewLocations() {
        int[] iArr = this.f5349m;
        if (iArr == null) {
            int[] iArr2 = new int[2];
            this.f5349m = iArr2;
            return iArr2;
        }
        return iArr;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(getViewTreeObserver(), this);
    }

    public final RenderNode getBlurRenderNode() {
        if (this.o == null) {
            SlcDebug.assertNotPossible(null, AFLambdaS347S0000000_49.get$arr$(15));
        }
        return this.o;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        RenderNode renderNode;
        super.onDetachedFromWindow();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(getViewTreeObserver(), this);
        this.i = false;
        this.j = null;
        this.k = true;
        if (Build.VERSION.SDK_INT >= 29 && (renderNode = this.o) != null) {
            renderNode.discardDisplayList();
        }
        Bitmap bitmap = this.g;
        if (bitmap != null) {
            bitmap.recycle();
        }
        this.g = null;
        this.h = null;
        RenderScript renderScript = this.p;
        if (renderScript != null) {
            renderScript.destroy();
        }
        ScriptIntrinsicBlur scriptIntrinsicBlur = this.q;
        if (scriptIntrinsicBlur != null) {
            scriptIntrinsicBlur.destroy();
        }
        Allocation allocation = this.r;
        if (allocation != null) {
            allocation.destroy();
        }
        this.p = null;
        this.q = null;
        this.r = null;
        this.f5350t = 0;
        this.s = 0;
        this.v = 0;
        this.u = 0;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        RenderNode blurRenderNode;
        RenderNode blurRenderNode2;
        Allocation allocationCreateTyped;
        View view;
        View view2;
        if (this.e > 0.0f && getVisibility() == 0 && isAttachedToWindow()) {
            if (this.k || (view = this.j) == null || view.getWidth() != this.u || (view2 = this.j) == null || view2.getHeight() != this.v) {
                this.j = null;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this, getBlurViewLocations());
                int i = getBlurViewLocations()[0];
                int i2 = getBlurViewLocations()[1];
                int width = getWidth() + i;
                int height = getHeight() + i2;
                Object parent = getParent();
                if (!(parent instanceof View)) {
                    parent = null;
                }
                View view3 = (View) parent;
                while (true) {
                    if (view3 == null) {
                        break;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view3, getTargetViewLocations());
                    int i3 = getTargetViewLocations()[0];
                    int i4 = getTargetViewLocations()[1];
                    int width2 = view3.getWidth() + i3;
                    int height2 = view3.getHeight() + i4;
                    if (i3 <= i && i4 <= i2 && width2 >= width && height2 >= height) {
                        this.j = view3;
                        this.u = view3.getWidth();
                        this.v = view3.getHeight();
                        break;
                    }
                    Object parent2 = view3.getParent();
                    if (!(parent2 instanceof View)) {
                        parent2 = null;
                    }
                    view3 = (View) parent2;
                }
                if (this.j == null) {
                    this.j = getRootView();
                    this.u = getWidth();
                    this.v = getHeight();
                }
                int width3 = getWidth();
                int height3 = getHeight();
                if (width3 != 0 && height3 != 0) {
                    float f = width3;
                    int iRound = (int) Math.round(Math.ceil(f / this.f));
                    int i5 = iRound % 64;
                    if (i5 != 0) {
                        iRound = (iRound - i5) + 64;
                    }
                    int iRound2 = (int) Math.round(Math.ceil(height3 / (f / iRound)));
                    if (iRound > 0 && iRound2 > 0) {
                        setWillNotDraw(false);
                        Bitmap bitmap = this.g;
                        if (bitmap == null || bitmap.getHeight() != iRound2 || bitmap.getWidth() != iRound) {
                            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(iRound, iRound2, Bitmap.Config.ARGB_8888);
                            this.g = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
                            this.h = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                            if (Build.VERSION.SDK_INT >= 29 && (blurRenderNode = getBlurRenderNode()) != null) {
                                blurRenderNode.setPosition(0, 0, iRound, iRound2);
                            }
                        }
                    } else {
                        SlcDebug.assertNotPossible(null, new ALambdaS14S0002000_4(iRound, iRound2, 1));
                        setWillNotDraw(true);
                    }
                } else {
                    setWillNotDraw(true);
                }
                this.k = false;
            }
            View view4 = this.j;
            if (view4 != null && view4.isDirty()) {
                if (this.l) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this, getBlurViewLocations());
                }
                Bitmap bitmap2 = this.g;
                Canvas canvas = this.h;
                View view5 = this.j;
                if (bitmap2 != null && canvas != null && view5 != null) {
                    this.i = true;
                    bitmap2.eraseColor(0);
                    int iSave = canvas.save();
                    try {
                        try {
                            int i6 = getBlurViewLocations()[0] - getTargetViewLocations()[0];
                            int i7 = getBlurViewLocations()[1] - getTargetViewLocations()[1];
                            float width4 = getWidth() / bitmap2.getWidth();
                            float f2 = 1 / width4;
                            canvas.translate((-i6) / width4, (-i7) / width4);
                            canvas.scale(f2, f2);
                            view5.draw(canvas);
                        } catch (Throwable th) {
                            canvas.restoreToCount(iSave);
                            this.i = false;
                            throw th;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.eco.arc.sl.ren.ele.blu7.SlcBackdropBlurElementView", "updateBlur", "java/lang/Exception", ProfileManager.VERSION);
                        SlcDebug.ensureNotReachHere(e, null);
                    }
                    canvas.restoreToCount(iSave);
                    this.i = false;
                    if (Build.VERSION.SDK_INT >= 31 && isHardwareAccelerated()) {
                        RenderNode blurRenderNode3 = getBlurRenderNode();
                        if (blurRenderNode3 != null) {
                            float f3 = this.e;
                            blurRenderNode3.setRenderEffect(RenderEffect.createBlurEffect(f3, f3, Shader.TileMode.CLAMP));
                            blurRenderNode3.beginRecording().drawBitmap(bitmap2, 0.0f, 0.0f, (Paint) null);
                            blurRenderNode3.endRecording();
                        }
                    } else {
                        float f4 = this.e;
                        if (f4 > 0 && f4 <= 25) {
                            RenderScript renderScript = getRenderScript();
                            ScriptIntrinsicBlur scriptIntrinsicBlurCreate = this.q;
                            if (scriptIntrinsicBlurCreate == null) {
                                scriptIntrinsicBlurCreate = ScriptIntrinsicBlur.create(renderScript, Element.U8_4(renderScript));
                                this.q = scriptIntrinsicBlurCreate;
                            }
                            Allocation allocationCreateFromBitmap = Allocation.createFromBitmap(renderScript, bitmap2);
                            try {
                                allocationCreateTyped = this.r;
                            } finally {
                                try {
                                } finally {
                                }
                            }
                            if (allocationCreateTyped != null) {
                                if (bitmap2.getHeight() != this.f5350t || bitmap2.getWidth() != this.s) {
                                    allocationCreateTyped.destroy();
                                    allocationCreateTyped = Allocation.createTyped(renderScript, allocationCreateFromBitmap.getType());
                                    this.r = allocationCreateTyped;
                                    this.s = bitmap2.getWidth();
                                    this.f5350t = bitmap2.getHeight();
                                }
                                scriptIntrinsicBlurCreate.setRadius(this.e);
                                scriptIntrinsicBlurCreate.setInput(allocationCreateFromBitmap);
                                scriptIntrinsicBlurCreate.forEach(this.r);
                                allocationCreateTyped.copyTo(bitmap2);
                            } else {
                                allocationCreateTyped = Allocation.createTyped(renderScript, allocationCreateFromBitmap.getType());
                                this.r = allocationCreateTyped;
                                this.s = bitmap2.getWidth();
                                this.f5350t = bitmap2.getHeight();
                                scriptIntrinsicBlurCreate.setRadius(this.e);
                                scriptIntrinsicBlurCreate.setInput(allocationCreateFromBitmap);
                                scriptIntrinsicBlurCreate.forEach(this.r);
                                allocationCreateTyped.copyTo(bitmap2);
                            }
                        } else {
                            NativeBlurFilter.iterativeBoxBlur(bitmap2, 3, (int) f4);
                        }
                        if (Build.VERSION.SDK_INT >= 29 && isHardwareAccelerated() && (blurRenderNode2 = getBlurRenderNode()) != null) {
                            blurRenderNode2.beginRecording().drawBitmap(bitmap2, 0.0f, 0.0f, (Paint) null);
                            blurRenderNode2.endRecording();
                        }
                    }
                } else {
                    SlcDebug.assertNotPossible(null, new ALambdaS880S0100000_49(this, 27));
                }
            }
        } else if (!willNotDraw()) {
            setWillNotDraw(true);
        }
        OnPreDrawLancet.cancelCount = 0;
        return true;
    }

    public final void setInScrollContainer(boolean z) {
        this.l = z;
    }

    public /* synthetic */ SlcBackdropBlurElementView(Context context) {
        this(context, null, 0);
    }

    public final void setBlurRadius(float f) {
        if (this.e != f) {
            this.e = f;
            invalidate();
        }
    }

    public final void setBlurSampling(int i) {
        if (this.f != i) {
            this.f = i;
            this.k = true;
            invalidate();
        }
    }

    @Override // X.C283300Awn, com.bytedance.android.ecom.arch.slice.render.widget.yoga.SlcYogaLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.eco.arc.sl.ren.ele.blu7.SlcBackdropBlurElementView", "com_bytedance_android_ecom_arch_slice_render_elements_blurview_SlcBackdropBlurElementView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void draw(final Canvas canvas) {
        if (!this.i) {
            if (this.e > 0.0f && getVisibility() == 0 && isAttachedToWindow()) {
                boolean z = this.i;
                if (canvas != null) {
                    final Bitmap bitmap = this.g;
                    if (bitmap != null) {
                        final float width = getWidth() / bitmap.getWidth();
                        canvas.save();
                        SlcViewExtensionsKt.LIZIZ(this, canvas, new Function0<Unit>() { // from class: com.bytedance.android.ecom.arch.slice.render.elements.blurview.SlcBackdropBlurElementView$innerDrawBlur$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                canvas.scale(width, width);
                                if (Build.VERSION.SDK_INT >= 29 && canvas.isHardwareAccelerated()) {
                                    RenderNode blurRenderNode = this.this$0.getBlurRenderNode();
                                    if (blurRenderNode != null) {
                                        canvas.drawRenderNode(blurRenderNode);
                                    }
                                } else {
                                    canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                                }
                                return Unit.INSTANCE;
                            }
                        });
                        canvas.restore();
                    } else if (z) {
                        SlcDebug.assertNotPossible(null, AFLambdaS347S0000000_49.get$arr$(16));
                    }
                }
            }
            super.draw(canvas);
        }
    }

    public SlcBackdropBlurElementView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f = 6;
        this.k = true;
        if (Build.VERSION.SDK_INT >= 29) {
            this.o = new RenderNode("SlcBackdropBlurElementView");
        }
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.widget.yoga.SlcYogaLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.k = z;
    }
}
