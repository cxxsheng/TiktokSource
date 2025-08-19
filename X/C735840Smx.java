package X;

import Y.AObserverS247S0100000_17;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.TypedValue;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.sticker.boundingbox.BoundingBoxAction;
import com.ss.android.ugc.tools.sticker.boundingbox.BoundingBoxActionPosition;
import com.ss.android.ugc.tools.sticker.boundingbox.BoundingBoxActionTouchEventType;
import com.ss.android.ugc.tools.sticker.boundingbox.BoundingBoxScene;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.android.ugc.tools.sticker.state.BoundingViewState;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0Smx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C735840Smx extends View {
    public static final int A;
    public final InterfaceC733950Sju a;
    public final C734710Sl8 b;
    public final MutableLiveData<BoundingViewState> c;
    public final MutableLiveData<C727440SYp> d;
    public final MutableLiveData<Integer> e;
    public InterfaceC734850SlM f;
    public final Paint g;
    public final Lazy h;
    public final Lazy i;
    public final Rect j;
    public final RectF k;
    public final RectF l;

    /* renamed from: m, reason: collision with root package name */
    public final RectF f2242m;
    public final RectF n;
    public final RectF o;
    public final RectF p;
    public BaseSticker q;
    public BaseSticker r;
    public final TransmitHandler s;

    /* renamed from: t, reason: collision with root package name */
    public final RunnableC735850Smy f2243t;
    public BoundingBoxActionTouchEventType u;
    public float v;
    public float w;
    public float x;
    public float y;
    public final AObserverS247S0100000_17 z;

    public final MutableLiveData<C727440SYp> getBoundingBoxActionEvent() {
        return this.d;
    }

    public final InterfaceC734850SlM getBoundingBoxScene() {
        return this.f;
    }

    public final MutableLiveData<BoundingViewState> getBoundingVisibilityState() {
        return this.c;
    }

    public final C734710Sl8 getCoordinateTransformer() {
        return this.b;
    }

    public final BaseSticker getSelectedSticker() {
        return this.q;
    }

    public final InterfaceC733950Sju getStickerService() {
        return this.a;
    }

    public final MutableLiveData<Integer> getTouchState() {
        return this.e;
    }

    private final Paint getActionPaint() {
        return (Paint) this.i.getValue();
    }

    private final Paint getHintPaint() {
        return (Paint) this.h.getValue();
    }

    static {
        MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        A = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 28, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    public final void setSticker(BaseSticker baseSticker) {
        this.q = baseSticker;
    }

    public final void setBoundingBoxScene(InterfaceC734850SlM scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.f = scene;
    }

    public final void LIZ(BoundingBoxActionPosition boundingBoxActionPosition) {
        C733290Siq c733290Siq;
        Map<InterfaceC734850SlM, ? extends List<? extends InterfaceC735860Smz>> map;
        List<? extends InterfaceC735860Smz> list;
        Object next;
        BaseSticker baseSticker = this.q;
        if (baseSticker != null && (c733290Siq = baseSticker.a) != null && (map = c733290Siq.LJJJI) != null && (list = map.get(this.f)) != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((InterfaceC735860Smz) next).getPosition() == boundingBoxActionPosition) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            InterfaceC735860Smz interfaceC735860Smz = (InterfaceC735860Smz) next;
            if (interfaceC735860Smz != null) {
                MutableLiveData<C727440SYp> mutableLiveData = this.d;
                BaseSticker baseSticker2 = this.q;
                Intrinsics.checkNotNull(baseSticker2);
                mutableLiveData.postValue(new C727440SYp(baseSticker2, interfaceC735860Smz, this.f));
                if (interfaceC735860Smz.LIZJ()) {
                    this.c.postValue(BoundingViewState.HIDE_BUBBLE_AND_BOUNDING_BOX);
                } else {
                    QmiHandler.removeCallbacks2(this.s, this.f2243t);
                    this.c.postValue(BoundingViewState.HIDE_BUBBLE_AND_UPDATE_BOUNDING_BOX);
                    this.s.postDelayed(this.f2243t, PageSessionHandleDelay.DEFAULT);
                }
                this.u = interfaceC735860Smz.LIZIZ();
                if (this.f.getScene() != BoundingBoxScene.ADV) {
                    if (this.f.getScene() == BoundingBoxScene.SET_TIME && interfaceC735860Smz.getAction() == BoundingBoxAction.DELETE) {
                        this.a.LJIIZILJ(this.q);
                        return;
                    }
                    BaseSticker baseSticker3 = this.q;
                    if (baseSticker3 == null) {
                        return;
                    }
                    baseSticker3.LJJLIIIJL(interfaceC735860Smz.getAction(), this.f.getScene());
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x010d  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r21) {
        /*
            Method dump skipped, instructions count: 438
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C735840Smx.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        List<? extends InterfaceC735860Smz> listEmptyList;
        boolean z;
        C733290Siq c733290Siq;
        Map<InterfaceC734850SlM, ? extends List<? extends InterfaceC735860Smz>> map;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        canvas.save();
        BaseSticker baseSticker = this.q;
        if (baseSticker != null) {
            if (!baseSticker.LJJJLL()) {
                canvas.restore();
                return;
            }
            RectF rectFLIZLLL = this.b.LIZLLL(baseSticker);
            float fLJIIZILJ = 0.0f;
            if (rectFLIZLLL.width() > 0.0f && rectFLIZLLL.height() > 0.0f) {
                canvas.translate(rectFLIZLLL.centerX(), rectFLIZLLL.centerY());
                canvas.rotate(baseSticker.LJJJJLL());
                if (baseSticker.LJIJJ()) {
                    fLJIIZILJ = baseSticker.LJIIZILJ() / this.f.getScale();
                }
                float f = 2;
                RectF rectF = new RectF(((-rectFLIZLLL.width()) / f) - fLJIIZILJ, ((-rectFLIZLLL.height()) / f) - fLJIIZILJ, (rectFLIZLLL.width() / f) + fLJIIZILJ, (rectFLIZLLL.height() / f) + fLJIIZILJ);
                canvas.drawRect(rectF, this.g);
                String str = baseSticker.a.LJJIIZI;
                if (str != null && str.length() > 0 && !baseSticker.a.LJJJ) {
                    getHintPaint().getTextBounds(str, 0, str.length(), this.j);
                    canvas.drawText(str, -(this.j.width() / 2.0f), rectF.bottom + this.j.height() + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), getHintPaint());
                    baseSticker.a.LJJJ = true;
                }
                BaseSticker baseSticker2 = this.q;
                if (baseSticker2 == null || (c733290Siq = baseSticker2.a) == null || (map = c733290Siq.LJJJI) == null || (listEmptyList = map.get(this.f)) == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                for (InterfaceC735860Smz interfaceC735860Smz : listEmptyList) {
                    Matrix matrix = canvas.getMatrix();
                    Intrinsics.checkNotNullExpressionValue(matrix, "getMatrix(...)");
                    if (interfaceC735860Smz instanceof C735920Sn5) {
                        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(getContext().getResources(), interfaceC735860Smz.LIZ());
                        double d = (BaseSticker.I / f) * 1.5d;
                        double width = (d / bitmapDecodeResource.getWidth()) * bitmapDecodeResource.getHeight();
                        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new PointF[]{LIZIZ(rectF.left, rectF.bottom, rectF.centerX(), rectF.centerY()), LIZIZ(rectF.left, rectF.top, rectF.centerX(), rectF.centerY()), LIZIZ(rectF.right, rectF.top, rectF.centerX(), rectF.centerY()), LIZIZ(rectF.right, rectF.bottom, rectF.centerX(), rectF.centerY()), LIZIZ(rectF.left, (rectF.height() / f) + rectF.top, rectF.centerX(), rectF.centerY()), LIZIZ(rectF.right, (rectF.height() / f) + rectF.top, rectF.centerX(), rectF.centerY()), LIZIZ((rectF.width() / f) + rectF.left, rectF.bottom, rectF.centerX(), rectF.centerY()), LIZIZ((rectF.width() / f) + rectF.left, rectF.top, rectF.centerX(), rectF.centerY()), LIZIZ((float) (canvas.getClipBounds().left + d), (float) (canvas.getClipBounds().top + width), rectF.centerX(), rectF.centerY())});
                        int i = 0;
                        for (Object obj : listListOf) {
                            int i2 = i + 1;
                            if (i < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            PointF pointF = (PointF) obj;
                            if (i == listListOf.size() - 1) {
                                z = true;
                            } else {
                                z = false;
                            }
                            Intrinsics.checkNotNull(bitmapDecodeResource);
                            RectF rectF2 = new RectF();
                            double d2 = pointF.x;
                            double d3 = pointF.y;
                            rectF2.set((float) (d2 - d), (float) (d3 - width), (float) (d2 + d), (float) (d3 + width));
                            if (!z) {
                                Intrinsics.checkNotNullExpressionValue(canvas.getClipBounds(), "getClipBounds(...)");
                                if (rectF2.left <= r2.left || rectF2.top <= r2.top || rectF2.right >= r2.right || rectF2.bottom >= r2.bottom) {
                                    i = i2;
                                }
                            }
                            canvas.drawBitmap(bitmapDecodeResource, (Rect) null, rectF2, getActionPaint());
                            matrix.mapRect(this.p, rectF2);
                        }
                    } else {
                        Bitmap bitmapDecodeResource2 = BitmapFactory.decodeResource(getResources(), interfaceC735860Smz.LIZ());
                        float scale = A / this.f.getScale();
                        if (interfaceC735860Smz.getPosition() == BoundingBoxActionPosition.TL) {
                            RectF rectF3 = this.k;
                            float f2 = rectF.left;
                            float f3 = scale / f;
                            float f4 = rectF.top;
                            rectF3.set(f2 - f3, f4 - f3, f2 + f3, f4 + f3);
                            matrix.mapRect(this.l, this.k);
                        } else if (interfaceC735860Smz.getPosition() == BoundingBoxActionPosition.TR) {
                            RectF rectF4 = this.k;
                            float f5 = rectF.right;
                            float f6 = scale / f;
                            float f7 = rectF.top;
                            rectF4.set(f5 - f6, f7 - f6, f5 + f6, f7 + f6);
                            matrix.mapRect(this.f2242m, this.k);
                        } else if (interfaceC735860Smz.getPosition() == BoundingBoxActionPosition.BL) {
                            RectF rectF5 = this.k;
                            float f8 = rectF.left;
                            float f9 = scale / f;
                            float f10 = rectF.bottom;
                            rectF5.set(f8 - f9, f10 - f9, f8 + f9, f10 + f9);
                            matrix.mapRect(this.n, this.k);
                        } else {
                            RectF rectF6 = this.k;
                            float f11 = rectF.right;
                            float f12 = scale / f;
                            float f13 = rectF.bottom;
                            rectF6.set(f11 - f12, f13 - f12, f11 + f12, f13 + f12);
                            matrix.mapRect(this.o, this.k);
                        }
                        canvas.drawBitmap(bitmapDecodeResource2, (Rect) null, this.k, getActionPaint());
                    }
                }
            } else {
                canvas.restore();
                return;
            }
        }
        canvas.restore();
    }

    public static PointF LIZIZ(float f, float f2, float f3, float f4) {
        double radians = Math.toRadians(0.0f);
        double dCos = Math.cos(radians);
        double dSin = Math.sin(radians);
        double d = f - f3;
        double d2 = f2 - f4;
        return new PointF((float) (((dCos * d) - (dSin * d2)) + f3), (float) ((dSin * d) + (dCos * d2) + f4));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v32, types: [X.0Smy] */
    public C735840Smx(Context context, InterfaceC733950Sju stickerService, C734710Sl8 coordinateTransformer, MutableLiveData boundingVisibilityState, MutableLiveData boundingBoxActionEvent, MutableLiveData touchState) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(stickerService, "stickerService");
        Intrinsics.checkNotNullParameter(coordinateTransformer, "coordinateTransformer");
        Intrinsics.checkNotNullParameter(boundingVisibilityState, "boundingVisibilityState");
        Intrinsics.checkNotNullParameter(boundingBoxActionEvent, "boundingBoxActionEvent");
        Intrinsics.checkNotNullParameter(touchState, "touchState");
        this.a = stickerService;
        this.b = coordinateTransformer;
        this.c = boundingVisibilityState;
        this.d = boundingBoxActionEvent;
        this.e = touchState;
        this.f = C731450Sfs.LIZ;
        Paint paint = new Paint(1);
        paint.setColor(-1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setAntiAlias(true);
        paint.setStrokeWidth(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 1.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        this.g = paint;
        this.h = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(417));
        this.i = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(416));
        this.j = new Rect();
        this.k = new RectF();
        this.l = new RectF();
        this.f2242m = new RectF();
        this.n = new RectF();
        this.o = new RectF();
        this.p = new RectF();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "BoundingBoxView_<init>_handler");
        this.s = transmitHandler;
        this.f2243t = new Runnable() { // from class: X.0Smy
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.getBoundingVisibilityState().postValue(BoundingViewState.HIDE_BOUNDING_BOX);
            }
        };
        this.u = BoundingBoxActionTouchEventType.NONE;
        this.v = -1.0f;
        this.w = -1.0f;
        this.x = -1.0f;
        this.y = Float.MAX_VALUE;
        AObserverS247S0100000_17 aObserverS247S0100000_17 = new AObserverS247S0100000_17(this, 31);
        this.z = aObserverS247S0100000_17;
        try {
            boundingVisibilityState.observeForever(aObserverS247S0100000_17);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.t.st.boundingbox.BoundingBoxView", "addVisibilityObserver", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }
}
