package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.view.ScrollingView;
import com.bytedance.android.livesdk.interactivity.publicscreen.preview.ZoomableControllerImp;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchyBuilder;
import com.facebook.drawee.generic.GenericDraweeHierarchyInflater;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.drawee.view.GenericDraweeView;
import defpackage.v2;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HHq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public class C2359471HHq extends GenericDraweeView implements ScrollingView {
    public final RectF a;
    public final RectF b;
    public ZoomableControllerImp c;
    public GestureDetector d;
    public C2359501HHt e;
    public BaseControllerListener<Object> f;
    public C2359441HHn g;
    public C1HI0 h;
    public final C2359491HHs i;
    public final C2359551HHy j;
    public boolean k;
    public final RectF l;

    /* renamed from: m, reason: collision with root package name */
    public final Set<Function2<View, RectF, Unit>> f4970m;

    public final InterfaceC2359561HHz getCallback() {
        return null;
    }

    public final void setCallback(InterfaceC2359561HHz interfaceC2359561HHz) {
    }

    public final BaseControllerListener<Object> getControllerListener() {
        return this.f;
    }

    public final C1HI0 getScaleFactorRetriever() {
        return this.h;
    }

    public final RectF getAvailableImageBounds() {
        if (this.k) {
            return this.a;
        }
        return null;
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public final int computeHorizontalScrollExtent() {
        ZoomableControllerImp zoomableControllerImp = this.c;
        if (zoomableControllerImp == null) {
            Intrinsics.throwUninitializedPropertyAccessException("zoomableController");
            zoomableControllerImp = null;
        }
        return (int) zoomableControllerImp.LJ.width();
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public final int computeHorizontalScrollOffset() {
        ZoomableControllerImp zoomableControllerImp = this.c;
        if (zoomableControllerImp == null) {
            Intrinsics.throwUninitializedPropertyAccessException("zoomableController");
            zoomableControllerImp = null;
        }
        return (int) (zoomableControllerImp.LJ.left - zoomableControllerImp.LJI.left);
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public final int computeHorizontalScrollRange() {
        ZoomableControllerImp zoomableControllerImp = this.c;
        if (zoomableControllerImp == null) {
            Intrinsics.throwUninitializedPropertyAccessException("zoomableController");
            zoomableControllerImp = null;
        }
        return (int) zoomableControllerImp.LJI.width();
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public final int computeVerticalScrollExtent() {
        ZoomableControllerImp zoomableControllerImp = this.c;
        if (zoomableControllerImp == null) {
            Intrinsics.throwUninitializedPropertyAccessException("zoomableController");
            zoomableControllerImp = null;
        }
        return (int) zoomableControllerImp.LJ.height();
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public final int computeVerticalScrollOffset() {
        ZoomableControllerImp zoomableControllerImp = this.c;
        if (zoomableControllerImp == null) {
            Intrinsics.throwUninitializedPropertyAccessException("zoomableController");
            zoomableControllerImp = null;
        }
        return (int) (zoomableControllerImp.LJ.top - zoomableControllerImp.LJI.top);
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public final int computeVerticalScrollRange() {
        ZoomableControllerImp zoomableControllerImp = this.c;
        if (zoomableControllerImp == null) {
            Intrinsics.throwUninitializedPropertyAccessException("zoomableController");
            zoomableControllerImp = null;
        }
        return (int) zoomableControllerImp.LJI.height();
    }

    @Override // android.view.View
    public final void computeScroll() {
        ZoomableControllerImp zoomableControllerImp = this.c;
        if (zoomableControllerImp == null) {
            Intrinsics.throwUninitializedPropertyAccessException("zoomableController");
            zoomableControllerImp = null;
        }
        if (zoomableControllerImp.LJIJI.computeScrollOffset()) {
            int currX = zoomableControllerImp.LJIJI.getCurrX();
            int currY = zoomableControllerImp.LJIJI.getCurrY();
            zoomableControllerImp.LJIILIIL.set(zoomableControllerImp.LJIILL);
            Matrix matrix = zoomableControllerImp.LJIILIIL;
            matrix.postTranslate(currX, currY);
            zoomableControllerImp.LJFF(matrix);
            Matrix matrix2 = zoomableControllerImp.LJIILIIL;
            if (zoomableControllerImp.LJIILLIIL.isRunning()) {
                zoomableControllerImp.LJIIJ();
            }
            zoomableControllerImp.LJIILJJIL.set(matrix2);
            zoomableControllerImp.LJII.set(matrix2);
            zoomableControllerImp.LIZIZ();
        }
    }

    public final void updateZoomableControllerBounds() {
        getHierarchy().getActualImageBounds(this.a);
        RectF outBounds = this.b;
        Intrinsics.checkNotNullParameter(outBounds, "outBounds");
        outBounds.set(0.0f, 0.0f, getWidth(), getHeight());
        InterfaceC2359561HHz.LIZ.getClass();
        C2359541HHx.LIZIZ.set(this.a);
        ZoomableControllerImp zoomableControllerImp = this.c;
        ZoomableControllerImp zoomableControllerImp2 = null;
        if (zoomableControllerImp == null) {
            Intrinsics.throwUninitializedPropertyAccessException("zoomableController");
            zoomableControllerImp = null;
        }
        RectF rectF = this.a;
        if (rectF == null) {
            zoomableControllerImp.getClass();
        } else if (!rectF.equals(zoomableControllerImp.LJFF)) {
            zoomableControllerImp.LJFF.set(rectF);
            zoomableControllerImp.LIZLLL();
            zoomableControllerImp.LIZIZ();
        }
        ZoomableControllerImp zoomableControllerImp3 = this.c;
        if (zoomableControllerImp3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("zoomableController");
        } else {
            zoomableControllerImp2 = zoomableControllerImp3;
        }
        zoomableControllerImp2.LJ.set(this.b);
        zoomableControllerImp2.LIZLLL();
        if (!Intrinsics.areEqual(this.l, this.a)) {
            this.l.set(this.a);
            if (this.k) {
                Iterator<Function2<View, RectF, Unit>> it = this.f4970m.iterator();
                while (it.hasNext()) {
                    it.next().invoke(this, this.a);
                }
            }
        }
    }

    public final void setControllerListener(BaseControllerListener<Object> baseControllerListener) {
        this.f = baseControllerListener;
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i) {
        return super.canScrollVertically(i);
    }

    public final void setDoubleClickScaleEnabled(boolean z) {
        C2359441HHn c2359441HHn = this.g;
        if (c2359441HHn == null) {
            Intrinsics.throwUninitializedPropertyAccessException("defaultGestureHandler");
            c2359441HHn = null;
        }
        c2359441HHn.d = z;
    }

    public final void setScaleFactorRetriever(C1HI0 c1hi0) {
        this.h = c1hi0;
        C2359441HHn c2359441HHn = this.g;
        if (c2359441HHn != null) {
            c2359441HHn.c = c1hi0;
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        int iSave = canvas.save();
        ZoomableControllerImp zoomableControllerImp = this.c;
        if (zoomableControllerImp == null) {
            Intrinsics.throwUninitializedPropertyAccessException("zoomableController");
            zoomableControllerImp = null;
        }
        canvas.concat(zoomableControllerImp.LJII);
        super.onDraw(canvas);
        canvas.restoreToCount(iSave);
    }

    @Override // com.facebook.drawee.view.DraweeView
    public void setController(DraweeController draweeController) {
        DraweeController controller = getController();
        if (controller instanceof AbstractDraweeController) {
            ((AbstractDraweeController) controller).removeControllerListener(this.i);
        }
        if (draweeController instanceof AbstractDraweeController) {
            ((AbstractDraweeController) draweeController).addControllerListener(this.i);
        }
        super.setController(draweeController);
    }

    public final void setZoomableControllerImp(final ZoomableControllerImp zoomableController) {
        Intrinsics.checkNotNullParameter(zoomableController, "zoomableController");
        this.c = zoomableController;
        zoomableController.LIZIZ = this.j;
        setScaleFactorRetriever(new C1HI0(zoomableController) { // from class: X.1HHw
            public final ZoomableControllerImp LIZ;

            {
                Intrinsics.checkNotNullParameter(zoomableController, "zc");
                this.LIZ = zoomableController;
            }

            @Override // X.C1HI0
            public final float nextFactor(float f) {
                ZoomableControllerImp zoomableControllerImp = this.LIZ;
                float f2 = zoomableControllerImp.LIZLLL;
                zoomableControllerImp.getClass();
                if (f >= (f2 + 1.0f) / 2) {
                    return 1.0f;
                }
                return f2;
            }
        });
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.1HHt] */
    public final void setGestureHandler(C2359441HHn gestureHandler) {
        Intrinsics.checkNotNullParameter(gestureHandler, "gestureHandler");
        this.g = gestureHandler;
        final C2359441HHn c2359441HHn = this.g;
        C2359501HHt c2359501HHt = null;
        if (c2359441HHn == null) {
            Intrinsics.throwUninitializedPropertyAccessException("defaultGestureHandler");
            c2359441HHn = null;
        }
        this.e = new GestureDetector.SimpleOnGestureListener(c2359441HHn) { // from class: X.1HHt
            public final C2359441HHn a;

            {
                Intrinsics.checkNotNullParameter(c2359441HHn, "defaultGestureHandler");
                this.a = c2359441HHn;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public final boolean onDoubleTap(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                return this.a.onDoubleTap(e);
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public final boolean onDoubleTapEvent(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                return this.a.onDoubleTapEvent(e);
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onDown(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                return this.a.onDown(e);
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final void onLongPress(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                this.a.onLongPress(e);
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final void onShowPress(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                this.a.onShowPress(e);
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public final boolean onSingleTapConfirmed(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                return this.a.onSingleTapConfirmed(e);
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onSingleTapUp(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                return this.a.onSingleTapUp(e);
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onFling(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
                Intrinsics.checkNotNullParameter(e2, "e2");
                return this.a.onFling(motionEvent, e2, f, f2);
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onScroll(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
                Intrinsics.checkNotNullParameter(e2, "e2");
                return this.a.onScroll(motionEvent, e2, f, f2);
            }
        };
        Context context = getContext();
        C2359501HHt c2359501HHt2 = this.e;
        if (c2359501HHt2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tapListenerWrapper");
        } else {
            c2359501HHt = c2359501HHt2;
        }
        GestureDetector gestureDetector = new GestureDetector(context, c2359501HHt);
        this.d = gestureDetector;
        gestureDetector.setIsLongpressEnabled(true);
        gestureHandler.c = getScaleFactorRetriever();
    }

    @Override // com.facebook.drawee.view.GenericDraweeView, com.facebook.drawee.view.DraweeView, android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        boolean z;
        Intrinsics.checkNotNullParameter(event, "event");
        super.onTouchEvent(event);
        GestureDetector gestureDetector = this.d;
        ZoomableControllerImp zoomableControllerImp = null;
        if (gestureDetector == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gestureDetector");
            gestureDetector = null;
        }
        gestureDetector.onTouchEvent(event);
        ZoomableControllerImp zoomableControllerImp2 = this.c;
        if (zoomableControllerImp2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("zoomableController");
            zoomableControllerImp2 = null;
        }
        if (zoomableControllerImp2.LJIIIIZZ(event)) {
            z = true;
            getParent().requestDisallowInterceptTouchEvent(true);
        } else {
            getParent().requestDisallowInterceptTouchEvent(false);
            MotionEvent motionEventObtain = MotionEvent.obtain(event);
            motionEventObtain.setAction(3);
            GestureDetector gestureDetector2 = this.d;
            if (gestureDetector2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("gestureDetector");
                gestureDetector2 = null;
            }
            gestureDetector2.onTouchEvent(motionEventObtain);
            ZoomableControllerImp zoomableControllerImp3 = this.c;
            if (zoomableControllerImp3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("zoomableController");
            } else {
                zoomableControllerImp = zoomableControllerImp3;
            }
            zoomableControllerImp.LJIIIIZZ(motionEventObtain);
            motionEventObtain.recycle();
            z = false;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, event, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.pub.pre2.PhotoDraweeView", "com_bytedance_android_livesdk_interactivity_publicscreen_preview_PhotoDraweeView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public C2359471HHq(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // com.facebook.drawee.view.GenericDraweeView
    public final void inflateHierarchy(Context context, AttributeSet attributeSet) {
        Intrinsics.checkNotNullParameter(context, "context");
        GenericDraweeHierarchyBuilder genericDraweeHierarchyBuilder = new GenericDraweeHierarchyBuilder(context.getResources());
        genericDraweeHierarchyBuilder.setActualImageScaleType(ScalingUtils.ScaleType.FIT_CENTER);
        GenericDraweeHierarchyInflater.updateBuilder(genericDraweeHierarchyBuilder, context, attributeSet);
        setAspectRatio(genericDraweeHierarchyBuilder.getDesiredAspectRatio());
        setHierarchy(genericDraweeHierarchyBuilder.build());
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.1HHs] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.1HHy] */
    public C2359471HHq(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = new RectF();
        this.b = new RectF();
        this.i = new BaseControllerListener<Object>() { // from class: X.1HHs
            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onRelease(String id) {
                Intrinsics.checkNotNullParameter(id, "id");
                ZoomableControllerImp zoomableControllerImp = this.LIZ.c;
                if (zoomableControllerImp == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("zoomableController");
                    zoomableControllerImp = null;
                }
                zoomableControllerImp.LIZJ(false);
                BaseControllerListener<Object> controllerListener = this.LIZ.getControllerListener();
                if (controllerListener != null) {
                    controllerListener.onRelease(id);
                }
            }

            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFailure(String str, Throwable th) {
                super.onFailure(str, th);
                BaseControllerListener<Object> controllerListener = this.LIZ.getControllerListener();
                if (controllerListener != null) {
                    controllerListener.onFailure(str, th);
                }
            }

            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onIntermediateImageFailed(String str, Throwable th) {
                super.onIntermediateImageFailed(str, th);
                BaseControllerListener<Object> controllerListener = this.LIZ.getControllerListener();
                if (controllerListener != null) {
                    controllerListener.onIntermediateImageFailed(str, th);
                }
            }

            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onSubmit(String str, Object obj) {
                super.onSubmit(str, obj);
                BaseControllerListener<Object> controllerListener = this.LIZ.getControllerListener();
                if (controllerListener != null) {
                    controllerListener.onSubmit(str, obj);
                }
            }

            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onIntermediateImageSet(String id, Object obj) {
                Intrinsics.checkNotNullParameter(id, "id");
                super.onIntermediateImageSet(id, obj);
                BaseControllerListener<Object> controllerListener = this.LIZ.getControllerListener();
                if (controllerListener != null) {
                    controllerListener.onIntermediateImageSet(id, obj);
                }
            }

            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFinalImageSet(String id, Object obj, Animatable animatable) {
                Intrinsics.checkNotNullParameter(id, "id");
                C2359471HHq c2359471HHq = this.LIZ;
                c2359471HHq.k = true;
                ZoomableControllerImp zoomableControllerImp = c2359471HHq.c;
                ZoomableControllerImp zoomableControllerImp2 = null;
                if (zoomableControllerImp == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("zoomableController");
                    zoomableControllerImp = null;
                }
                if (!zoomableControllerImp.LIZJ) {
                    ZoomableControllerImp zoomableControllerImp3 = c2359471HHq.c;
                    if (zoomableControllerImp3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("zoomableController");
                    } else {
                        zoomableControllerImp2 = zoomableControllerImp3;
                    }
                    zoomableControllerImp2.LIZJ(true);
                    c2359471HHq.updateZoomableControllerBounds();
                }
                BaseControllerListener<Object> controllerListener = this.LIZ.getControllerListener();
                if (controllerListener != null) {
                    controllerListener.onFinalImageSet(id, obj, animatable);
                }
            }
        };
        this.j = new C1HI2() { // from class: X.1HHy
            @Override // X.C1HI2
            public final void LIZ() {
                this.LIZ.invalidate();
            }
        };
        this.l = new RectF();
        this.f4970m = new LinkedHashSet();
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        updateZoomableControllerBounds();
    }
}
