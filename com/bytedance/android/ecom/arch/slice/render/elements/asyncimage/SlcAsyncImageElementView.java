package com.bytedance.android.ecom.arch.slice.render.elements.asyncimage;

import X.C0XNL;
import X.C1884600z27;
import X.C1884650z2C;
import X.C1884660z2D;
import X.C1884750z2M;
import X.C1884780z2P;
import X.C1895560zJn;
import X.C1895570zJo;
import Y.ARunnableS373S0100000_37;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.widget.ImageView;
import com.bytedance.android.ecom.arch.slice.debug.SlcDebug;
import com.bytedance.android.ecom.arch.slice.render.elements.asyncimage.SlcAsyncImageElementView;
import com.bytedance.android.ecom.arch.slice.render.util.SlcViewExtensionsKt;
import com.bytedance.android.ecom.arch.slice.render.widget.fresco.SlcPipelineDraweeController;
import com.bytedance.android.ecom.arch.slice.render.widget.fresco.SlcPipelineDraweeControllerBuilder;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.common.executors.UiThreadImmediateExecutorService;
import com.facebook.common.internal.Objects;
import com.facebook.common.references.CloseableReference;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.drawable.VisibilityAwareDrawable;
import com.facebook.drawee.drawable.VisibilityCallback;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.GenericDraweeHierarchyInflater;
import com.facebook.imagepipeline.core.ImagePipeline;
import com.facebook.imagepipeline.core.ImagePipelineFactory;
import com.facebook.imagepipeline.image.CloseableImage;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS562S0200000_37;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes32.dex */
public final class SlcAsyncImageElementView extends View implements VisibilityCallback {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ KProperty[] f5347t;
    public static volatile boolean u;
    public static boolean v;
    public static final boolean w;
    public static final C1884650z2C x;
    public boolean a;
    public final C1884600z27<GenericDraweeHierarchy> b;
    public final C1884780z2P c;
    public final ImagePipeline d;
    public CloseableReference<CloseableImage> e;
    public C1884660z2D f;
    public Uri g;
    public Object h;
    public int i;
    public int j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f5348m;
    public boolean n;
    public boolean o;
    public boolean p;
    public float q;
    public ISlcImageLoaderHook r;
    public final Lazy s;

    public final SlcPipelineDraweeControllerBuilder getControllerBuilder() {
        Lazy lazy = this.s;
        KProperty[] kPropertyArr = f5347t;
        return (SlcPipelineDraweeControllerBuilder) lazy.getValue();
    }

    @Override // com.facebook.drawee.drawable.VisibilityCallback
    public final void onDraw() {
    }

    private final C1884660z2D getFetchCancelTag() {
        SlcDebug.assertMainThread();
        return this.f;
    }

    @Override // android.view.View
    public CharSequence getAccessibilityClassName() {
        return ImageView.class.getName();
    }

    public final SlcPipelineDraweeController getController() {
        C1884600z27<GenericDraweeHierarchy> c1884600z27 = this.b;
        if (c1884600z27 != null) {
            return c1884600z27.LIZLLL;
        }
        return null;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        if (getBackground() != null) {
            return true;
        }
        return false;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.n) {
            return;
        }
        this.n = true;
        super.invalidate();
    }

    @Override // android.view.View
    public final void onFinishTemporaryDetach() {
        setAttachFlag(true);
        super.onFinishTemporaryDetach();
        LIZJ(this.g);
    }

    @Override // android.view.View
    public final void onStartTemporaryDetach() {
        setAttachFlag(false);
        super.onStartTemporaryDetach();
        LJ();
    }

    public final Drawable getDrawable() {
        boolean z;
        C1884600z27<GenericDraweeHierarchy> c1884600z27 = this.b;
        if (c1884600z27 == null) {
            return null;
        }
        if (c1884600z27.LIZJ != 0) {
            z = true;
        } else {
            z = false;
        }
        SlcDebug.LIZ(z, null, null);
        GenericDraweeHierarchy genericDraweeHierarchy = (GenericDraweeHierarchy) c1884600z27.LIZJ;
        if (genericDraweeHierarchy == null) {
            return null;
        }
        return genericDraweeHierarchy.getTopLevelDrawable();
    }

    public final GenericDraweeHierarchy getHierarchy$slice_render_release() {
        boolean z;
        C1884600z27<GenericDraweeHierarchy> c1884600z27 = this.b;
        if (c1884600z27 == null) {
            return null;
        }
        if (c1884600z27.LIZJ != 0) {
            z = true;
        } else {
            z = false;
        }
        SlcDebug.LIZ(z, null, null);
        return (GenericDraweeHierarchy) c1884600z27.LIZJ;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        Drawable drawable;
        setAttachFlag(false);
        super.onDetachedFromWindow();
        if (v && (drawable = getDrawable()) != null) {
            drawable.setVisible(false, false);
        }
        LJ();
    }

    @Override // android.view.View
    public final String toString() {
        Objects.ToStringHelper stringHelper = Objects.toStringHelper(this);
        stringHelper.add("holder", String.valueOf(this.b));
        return stringHelper.toString();
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0z2C] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(SlcAsyncImageElementView.class), "controllerBuilder", "getControllerBuilder()Lcom/bytedance/android/ecom/arch/slice/render/widget/fresco/SlcPipelineDraweeControllerBuilder;");
        Reflection.property1(propertyReference1Impl);
        f5347t = new KProperty[]{propertyReference1Impl};
        x = new Object() { // from class: X.0z2C
        };
        w = true;
    }

    public final void LJ() {
        C1884600z27<GenericDraweeHierarchy> c1884600z27 = this.b;
        if (c1884600z27 != null) {
            c1884600z27.LIZIZ = false;
            if (c1884600z27.LIZ) {
                c1884600z27.LIZ = false;
                C1884750z2M.LJ(new ARunnableS373S0100000_37(c1884600z27, 15));
            }
        }
        LIZ(true);
        this.i = -1;
        this.j = -1;
    }

    @Override // android.view.View
    public final boolean isOpaque() {
        Drawable drawable;
        Drawable drawable2 = getDrawable();
        if (!super.isOpaque()) {
            if (drawable2 != null && drawable2.getOpacity() == -1 && (drawable = getDrawable()) != null) {
                Rect bounds = drawable.getBounds();
                if (bounds.left > 0 || bounds.top > 0 || bounds.right < getWidth() || bounds.bottom < getHeight()) {
                    return false;
                }
            } else {
                return false;
            }
        }
        return true;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        Drawable drawable;
        boolean z = true;
        setAttachFlag(true);
        super.onAttachedToWindow();
        if (v && (drawable = getDrawable()) != null) {
            if (getVisibility() != 0) {
                z = false;
            }
            drawable.setVisible(z, false);
        }
        LIZJ(this.g);
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        if (drawable == getDrawable()) {
            invalidate();
        } else {
            super.invalidateDrawable(drawable);
        }
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i) {
        super.onRtlPropertiesChanged(i);
        Drawable drawable = getDrawable();
        if (drawable != null) {
            drawable.setLayoutDirection(i);
        }
    }

    @Override // android.view.View
    public final void onVisibilityAggregated(boolean z) {
        super.onVisibilityAggregated(z);
        UiThreadImmediateExecutorService.getInstance().execute(new Runnable() { // from class: X.0z29
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Drawable drawable;
                if (SlcAsyncImageElementView.w && (drawable = this.a.getDrawable()) != null) {
                    drawable.setVisible(true, false);
                }
            }
        });
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable == getDrawable()) {
            return true;
        }
        return super.verifyDrawable(drawable);
    }

    private final void setAttachFlag(boolean z) {
        if (this.l == z) {
            return;
        }
        this.l = z;
        if (z) {
            C1884600z27<GenericDraweeHierarchy> c1884600z27 = this.b;
            if (c1884600z27 != null) {
                c1884600z27.LIZIZ = true;
                c1884600z27.LIZ = true;
            }
            LJFF(true, false, null);
            return;
        }
        this.n = false;
        LJFF(false, true, null);
    }

    public final void LIZ(boolean z) {
        GenericDraweeHierarchy hierarchy$slice_render_release;
        if (z && (hierarchy$slice_render_release = getHierarchy$slice_render_release()) != null) {
            hierarchy$slice_render_release.reset();
        }
        SlcDebug.assertMainThread();
        CloseableReference<CloseableImage> closeableReference = this.e;
        if (closeableReference != null) {
            CloseableReference.closeSafely(closeableReference);
            this.e = null;
        }
    }

    @Override // android.view.View
    public void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        if (accessibilityEvent == null) {
            return;
        }
        CharSequence contentDescription = getContentDescription();
        if (!TextUtils.isEmpty(contentDescription)) {
            accessibilityEvent.getText().add(contentDescription);
        }
    }

    @Override // com.facebook.drawee.drawable.VisibilityCallback
    public final void onVisibilityChange(boolean z) {
        if (this.f5348m == z) {
            return;
        }
        this.f5348m = z;
        if (z) {
            LJFF(true, false, null);
            LIZJ(this.g);
        } else {
            LJ();
            LJFF(false, false, null);
        }
    }

    public final void setSlcScaleType(String str) {
        GenericDraweeHierarchy hierarchy$slice_render_release = getHierarchy$slice_render_release();
        if (hierarchy$slice_render_release != null) {
            C1884750z2M.LIZ.getClass();
            hierarchy$slice_render_release.setActualImageScaleType(C1884750z2M.LIZIZ(str));
        }
    }

    @Override // android.view.View
    public void setVisibility(final int i) {
        super.setVisibility(i);
        if (v) {
            UiThreadImmediateExecutorService.getInstance().execute(new Runnable() { // from class: X.0z2A
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    boolean z;
                    Drawable drawable = this.a.getDrawable();
                    if (drawable != null) {
                        if (i == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        drawable.setVisible(z, false);
                    }
                }
            });
        }
    }

    public final void LIZIZ(Canvas canvas) {
        this.n = false;
        Drawable drawable = getDrawable();
        if (drawable != null) {
            if (getPaddingTop() == 0 && getPaddingLeft() == 0) {
                drawable.draw(canvas);
                return;
            }
            int saveCount = canvas.getSaveCount();
            canvas.save();
            canvas.translate(getPaddingLeft(), getPaddingTop());
            drawable.draw(canvas);
            canvas.restoreToCount(saveCount);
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
                CatcherTrace.reportThrowable(e, "c.b.a.eco.arc.sl.ren.ele.asyncimage.SlcAsyncImageElementView", "com_bytedance_android_ecom_arch_slice_render_elements_asyncimage_SlcAsyncImageElementView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        C1895560zJn c1895560zJn;
        try {
            if (C1895570zJo.LJIILJJIL) {
                Drawable background = getBackground();
                if (!(background instanceof C1895570zJo)) {
                    background = null;
                }
                C1895570zJo c1895570zJo = (C1895570zJo) background;
                if (c1895570zJo != null && (c1895560zJn = c1895570zJo.LJI) != null && c1895560zJn.LJ) {
                    c1895560zJn.LIZJ(this);
                    Path pathLIZIZ = c1895560zJn.LIZIZ();
                    int iSave = canvas.save();
                    canvas.clipPath(pathLIZIZ);
                    try {
                        LIZIZ(canvas);
                        return;
                    } finally {
                        canvas.restoreToCount(iSave);
                    }
                }
                LIZIZ(canvas);
                return;
            }
            SlcViewExtensionsKt.LIZIZ(this, canvas, new ALambdaS562S0200000_37(this, canvas, 10));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.eco.arc.sl.ren.ele.asyncimage.SlcAsyncImageElementView", "odra", "java/lang/Throwable", ProfileManager.VERSION);
            SlcDebug.assertNotPossible(th, new ALambdaS833S0100000_2(th, 5));
        }
    }

    public final void setDraweeController(SlcPipelineDraweeController slcPipelineDraweeController) {
        ISlcImageLoaderHook iSlcImageLoaderHook;
        if (slcPipelineDraweeController != null && (iSlcImageLoaderHook = this.r) != null) {
            iSlcImageLoaderHook.LIZJ(slcPipelineDraweeController);
        }
        C1884600z27<GenericDraweeHierarchy> c1884600z27 = this.b;
        if (c1884600z27 != null) {
            boolean z = c1884600z27.LIZ;
            if (z && c1884600z27.LIZ) {
                c1884600z27.LIZ = false;
                C1884750z2M.LJ(new ARunnableS373S0100000_37(c1884600z27, 15));
            }
            if (c1884600z27.LIZ()) {
                c1884600z27.LIZLLL.LJI(null);
            }
            c1884600z27.LIZLLL = slcPipelineDraweeController;
            if (slcPipelineDraweeController != null) {
                slcPipelineDraweeController.LJI(c1884600z27.LIZJ);
            }
            if (z && !c1884600z27.LIZ) {
                c1884600z27.LIZ = true;
                C1884750z2M.LJ(new ARunnableS373S0100000_37(c1884600z27, 14));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SlcAsyncImageElementView(Context context) {
        boolean z;
        boolean z2;
        super(context, null, 0);
        this.i = -1;
        this.j = -1;
        this.o = true;
        this.p = true;
        this.q = FloatCompanionObject.INSTANCE.getNaN();
        x.getClass();
        if (!u) {
            if (context.getApplicationInfo().targetSdkVersion < 24) {
                z2 = true;
            } else {
                z2 = false;
            }
            v = z2;
            u = true;
        }
        ImagePipelineFactory imagePipelineFactory = Fresco.getImagePipelineFactory();
        this.d = imagePipelineFactory.getImagePipeline();
        this.c = new C1884780z2P(context.getResources(), imagePipelineFactory.getAnimatedDrawableFactory(context));
        GenericDraweeHierarchy genericDraweeHierarchyBuild = GenericDraweeHierarchyInflater.inflateBuilder(context, null).build();
        this.b = new C1884600z27<>(genericDraweeHierarchyBuild);
        Drawable topLevelDrawable = genericDraweeHierarchyBuild.getTopLevelDrawable();
        topLevelDrawable.setCallback(this);
        if (!v ? !(!isAttachedToWindow() || getWindowVisibility() != 0 || !isShown()) : getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        topLevelDrawable.setVisible(z, true);
        this.f5348m = z;
        if (topLevelDrawable instanceof VisibilityAwareDrawable) {
            ((VisibilityAwareDrawable) topLevelDrawable).setVisibilityCallback(this);
        }
        this.f = new C1884660z2D(0);
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS562S0200000_37(this, context, 9));
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00c6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(android.net.Uri r16) {
        /*
            Method dump skipped, instructions count: 243
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ecom.arch.slice.render.elements.asyncimage.SlcAsyncImageElementView.LIZJ(android.net.Uri):void");
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        UiThreadImmediateExecutorService.getInstance().execute(new Runnable() { // from class: X.0z2B
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.getClass();
            }
        });
    }

    public final void LIZLLL(CloseableReference<CloseableImage> closeableReference, Drawable drawable) {
        GenericDraweeHierarchy hierarchy$slice_render_release;
        if (drawable != null && (hierarchy$slice_render_release = getHierarchy$slice_render_release()) != null) {
            hierarchy$slice_render_release.setImage(drawable, 1.0f, true);
        }
        SlcDebug.assertMainThread();
        CloseableReference<CloseableImage> closeableReference2 = this.e;
        if (closeableReference2 != null) {
            CloseableReference.closeSafely(closeableReference2);
            this.e = null;
        }
        this.e = closeableReference;
        CloseableImage closeableImageLIZLLL = C1884750z2M.LIZLLL(closeableReference);
        if (closeableImageLIZLLL != null) {
            int width = closeableImageLIZLLL.getWidth();
            int height = closeableImageLIZLLL.getHeight();
            int i = this.i;
            int i2 = this.j;
            if (i != width || i2 != height) {
                this.i = width;
                this.j = height;
                if (!this.o || !this.p) {
                    float f = this.q;
                    if (!Float.isNaN(f) && f > 0.0f) {
                        return;
                    }
                    if (!this.o && !this.p) {
                        return;
                    }
                    if (i > 0 && i2 > 0 && height > 0 && width > 0 && i / i2 == width / height) {
                        return;
                    }
                }
                requestLayout();
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z;
        int i3;
        int i4;
        int iMin;
        int iRound;
        int iMin2;
        int iRound2;
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        boolean z2 = false;
        int i5 = 1;
        if (mode != 1073741824) {
            z = true;
        } else {
            z = false;
        }
        if (mode2 != 1073741824) {
            z2 = true;
        }
        if (!z && !z2) {
            setMeasuredDimension(size, size2);
            return;
        }
        int i6 = this.i;
        if (i6 <= 0) {
            i6 = 1;
        }
        int i7 = this.j;
        if (i7 > 0) {
            i5 = i7;
        }
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        float f = this.i / this.j;
        int i8 = i6 + paddingLeft;
        int i9 = i5 + paddingTop;
        if (mode != Integer.MIN_VALUE && mode != 1073741824) {
            i3 = i8;
        } else {
            i3 = size;
        }
        if (mode2 != Integer.MIN_VALUE && mode2 != 1073741824) {
            i4 = i9;
        } else {
            i4 = size2;
        }
        if (f != 0.0f) {
            float f2 = i3 - paddingLeft;
            float f3 = i4 - paddingTop;
            if (Math.abs((f2 / f3) - f) > 1.0E-7d) {
                if (z) {
                    if (!z2) {
                        int iRound3 = Math.round(f3 * f) + paddingLeft;
                        if (iRound3 <= i3) {
                            i3 = iRound3;
                        }
                    } else if (mode == mode2) {
                        if (mode == Integer.MIN_VALUE) {
                            iMin = Math.min(i9, size2);
                            iRound = Math.round((iMin - paddingTop) * f) + paddingLeft;
                            if (iRound > i3) {
                                iMin2 = Math.min(i8, size);
                                iRound2 = Math.round((iMin2 - paddingLeft) / f) + paddingTop;
                                if (iRound2 <= i4) {
                                    i3 = iMin2;
                                    i4 = iRound2;
                                }
                            } else {
                                i4 = iMin;
                                i3 = iRound;
                            }
                        }
                    } else if (mode == Integer.MIN_VALUE) {
                        iMin2 = Math.min(i8, size);
                        iRound2 = Math.round((iMin2 - paddingLeft) / f) + paddingTop;
                        i3 = iMin2;
                        i4 = iRound2;
                    } else {
                        iMin = Math.min(i9, size2);
                        iRound = Math.round((iMin - paddingTop) * f) + paddingLeft;
                        i4 = iMin;
                        i3 = iRound;
                    }
                } else {
                    int iRound4 = Math.round(f2 / f) + paddingTop;
                    if (iRound4 <= i4) {
                        i4 = iRound4;
                    }
                }
            }
        }
        setMeasuredDimension(i3, i4);
    }

    public final void LJFF(boolean z, boolean z2, C1884660z2D c1884660z2D) {
        if (this.k == z) {
            return;
        }
        this.k = z;
        if (!z && z2) {
            C1884660z2D fetchCancelTag = getFetchCancelTag();
            fetchCancelTag.getClass();
            SlcDebug.assertMainThread();
            fetchCancelTag.LIZ = true;
            if (c1884660z2D == null) {
                c1884660z2D = new C1884660z2D(0);
            }
            this.f = c1884660z2D;
        }
    }

    @Override // android.view.View
    public final void layout(int i, int i2, int i3, int i4) {
        super.layout(i, i2, i3, i4);
        Drawable drawable = getDrawable();
        if (drawable != null) {
            int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
            int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
            if (width > 0 && height > 0) {
                drawable.setBounds(0, 0, width, height);
            } else {
                drawable.setBounds(0, 0, 0, 0);
            }
        }
    }
}
