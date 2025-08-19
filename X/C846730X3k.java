package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import androidx.core.view.ScrollingView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.live.photoviewer.ZoomableControllerImp;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchyBuilder;
import com.facebook.drawee.generic.GenericDraweeHierarchyInflater;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.drawee.view.GenericDraweeView;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0X3k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public class C846730X3k extends GenericDraweeView implements ScrollingView {
    public final RectF a;
    public final RectF b;
    public final ZoomableControllerImp c;
    public final GestureDetector d;
    public final C846760X3n e;
    public BaseControllerListener<Object> f;
    public final C846770X3o g;

    public C846720X3j LJIIL() {
        return new C846720X3j(this.c);
    }

    public ZoomableControllerImp LJI() {
        return new ZoomableControllerImp(new C846740X3l(), getContext());
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public final int computeHorizontalScrollExtent() {
        return (int) this.c.h.width();
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public final int computeHorizontalScrollOffset() {
        ZoomableControllerImp zoomableControllerImp = this.c;
        return (int) (zoomableControllerImp.h.left - zoomableControllerImp.j.left);
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public final int computeHorizontalScrollRange() {
        return (int) this.c.j.width();
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public final int computeVerticalScrollExtent() {
        return (int) this.c.h.height();
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public final int computeVerticalScrollOffset() {
        ZoomableControllerImp zoomableControllerImp = this.c;
        return (int) (zoomableControllerImp.h.top - zoomableControllerImp.j.top);
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public final int computeVerticalScrollRange() {
        return (int) this.c.j.height();
    }

    public final void updateZoomableControllerBounds() {
        getHierarchy().getActualImageBounds(this.a);
        this.b.set(0.0f, 0.0f, getWidth(), getHeight());
        ZoomableControllerImp zoomableControllerImp = this.c;
        RectF rectF = this.a;
        if (!rectF.equals(zoomableControllerImp.i)) {
            zoomableControllerImp.i.set(rectF);
            zoomableControllerImp.LJ();
            zoomableControllerImp.LIZIZ();
        }
        ZoomableControllerImp zoomableControllerImp2 = this.c;
        zoomableControllerImp2.h.set(this.b);
        zoomableControllerImp2.LJ();
    }

    @Override // android.view.View
    public final void computeScroll() {
        ZoomableControllerImp zoomableControllerImp = this.c;
        if (zoomableControllerImp.y.computeScrollOffset()) {
            int currX = zoomableControllerImp.y.getCurrX();
            int currY = zoomableControllerImp.y.getCurrY();
            zoomableControllerImp.q.set(zoomableControllerImp.s);
            Matrix matrix = zoomableControllerImp.q;
            matrix.postTranslate(currX, currY);
            zoomableControllerImp.LJIIIZ(matrix);
            Matrix matrix2 = zoomableControllerImp.q;
            if (zoomableControllerImp.v.isRunning()) {
                zoomableControllerImp.LJIILL();
            }
            zoomableControllerImp.r.set(matrix2);
            zoomableControllerImp.k.set(matrix2);
            zoomableControllerImp.LIZIZ();
        }
    }

    public final void setControllerListener(BaseControllerListener<Object> baseControllerListener) {
        this.f = baseControllerListener;
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i) {
        return super.canScrollVertically(i);
    }

    public final void setAnimationDuration(long j) {
        this.c.w = j;
    }

    public final void setHorizontalNestedScrollEnabled(boolean z) {
        this.c.u = z;
    }

    public final void setScaleFactorRetriever(InterfaceC846860X3x interfaceC846860X3x) {
        this.c.f7893t = interfaceC846860X3x;
    }

    public final void setTapListener(GestureDetector.SimpleOnGestureListener simpleOnGestureListener) {
        this.e.a = simpleOnGestureListener;
    }

    public final void setTranslationEnabled(boolean z) {
        this.c.e = z;
    }

    public final void setZoomingEnabled(boolean z) {
        this.c.d = z;
    }

    public final void setMaxScaleFactor(float f) {
        ZoomableControllerImp zoomableControllerImp = this.c;
        zoomableControllerImp.getClass();
        if (f >= 1.0f) {
            zoomableControllerImp.f = f;
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        int iSave = canvas.save();
        canvas.concat(this.c.k);
        super.onDraw(canvas);
        canvas.restoreToCount(iSave);
    }

    @Override // com.facebook.drawee.view.DraweeView
    public void setController(DraweeController draweeController) {
        DraweeController controller = getController();
        if (controller instanceof AbstractDraweeController) {
            ((AbstractDraweeController) controller).removeControllerListener(this.g);
        }
        if (draweeController instanceof AbstractDraweeController) {
            ((AbstractDraweeController) draweeController).addControllerListener(this.g);
        }
        super.setController(draweeController);
    }

    @Override // com.facebook.drawee.view.GenericDraweeView, com.facebook.drawee.view.DraweeView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        super.onTouchEvent(motionEvent);
        this.d.onTouchEvent(motionEvent);
        if (this.c.LJIILIIL(motionEvent)) {
            z = true;
            getParent().requestDisallowInterceptTouchEvent(true);
        } else {
            z = false;
            getParent().requestDisallowInterceptTouchEvent(false);
            MotionEvent cancelEvent = MotionEvent.obtain(motionEvent);
            Intrinsics.checkExpressionValueIsNotNull(cancelEvent, "cancelEvent");
            cancelEvent.setAction(3);
            this.d.onTouchEvent(cancelEvent);
            this.c.LJIILIIL(cancelEvent);
            cancelEvent.recycle();
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.l.photoviewer.PhotoDraweeView", "com_bytedance_live_photoviewer_PhotoDraweeView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public C846730X3k(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // com.facebook.drawee.view.GenericDraweeView
    public final void inflateHierarchy(Context context, AttributeSet attributeSet) {
        GenericDraweeHierarchyBuilder genericDraweeHierarchyBuilder = new GenericDraweeHierarchyBuilder(context.getResources());
        genericDraweeHierarchyBuilder.setActualImageScaleType(ScalingUtils.ScaleType.FIT_CENTER);
        GenericDraweeHierarchyInflater.updateBuilder(genericDraweeHierarchyBuilder, context, attributeSet);
        setAspectRatio(genericDraweeHierarchyBuilder.getDesiredAspectRatio());
        setHierarchy(genericDraweeHierarchyBuilder.build());
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0X3o] */
    public C846730X3k(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = new RectF();
        this.b = new RectF();
        this.g = new BaseControllerListener<Object>() { // from class: X.0X3o
            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onRelease(String str) {
                this.LIZ.c.LIZLLL(false);
                BaseControllerListener<Object> baseControllerListener = this.LIZ.f;
                if (baseControllerListener != null) {
                    baseControllerListener.onRelease(str);
                }
            }

            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onIntermediateImageSet(String str, Object obj) {
                super.onIntermediateImageSet(str, obj);
                BaseControllerListener<Object> baseControllerListener = this.LIZ.f;
                if (baseControllerListener != null) {
                    baseControllerListener.onIntermediateImageSet(str, obj);
                }
            }

            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
                C846730X3k c846730X3k = this.LIZ;
                ZoomableControllerImp zoomableControllerImp = c846730X3k.c;
                if (!zoomableControllerImp.c) {
                    zoomableControllerImp.LIZLLL(true);
                    c846730X3k.updateZoomableControllerBounds();
                }
                BaseControllerListener<Object> baseControllerListener = this.LIZ.f;
                if (baseControllerListener != null) {
                    baseControllerListener.onFinalImageSet(str, obj, animatable);
                }
            }
        };
        InterfaceC846850X3w interfaceC846850X3w = new InterfaceC846850X3w() { // from class: X.0X3s
            @Override // X.InterfaceC846850X3w
            public final void LIZ() {
                this.LIZ.invalidate();
            }
        };
        ZoomableControllerImp zoomableControllerImpLJI = LJI();
        this.c = zoomableControllerImpLJI;
        zoomableControllerImpLJI.b = interfaceC846850X3w;
        C846760X3n c846760X3n = new C846760X3n(LJIIL());
        this.e = c846760X3n;
        GestureDetector gestureDetector = new GestureDetector(context, c846760X3n);
        this.d = gestureDetector;
        gestureDetector.setIsLongpressEnabled(true);
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        updateZoomableControllerBounds();
    }
}
