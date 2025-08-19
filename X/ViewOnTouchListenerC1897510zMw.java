package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.widget.HorizontalScrollView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.creative.ChapterBarColorModel;
import com.ss.ugc.aweme.creative.ChapterDetail;
import defpackage.v2;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0zMw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class ViewOnTouchListenerC1897510zMw extends View implements View.OnTouchListener, InterfaceC1897890zNY {
    public RunnableC1897520zMx a;
    public final int b;
    public long c;
    public final Path d;
    public final Paint e;
    public final Paint f;
    public ChapterDetail g;
    public ChapterDetail h;
    public ChapterDetail i;
    public float j;
    public final RectF k;
    public final RectF l;

    /* renamed from: m, reason: collision with root package name */
    public final int f3857m;
    public final int n;
    public float o;
    public float p;
    public long q;
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public Function1<? super ChapterDetail, Unit> f3858t;
    public Function1<? super Integer, Unit> u;
    public Function0<Unit> v;
    public Function0<Unit> w;
    public final int x;

    @Override // X.InterfaceC1897890zNY
    public final void LJJJLL(boolean z) {
    }

    @Override // X.InterfaceC1897890zNY
    public final void LLILII() {
    }

    @Override // X.InterfaceC1897890zNY
    public final void LLILZIL() {
    }

    @Override // X.InterfaceC1897890zNY
    public final void LLLZZIL() {
    }

    private final int getWidthWithoutPadding() {
        return (getMeasuredWidth() - getPaddingRight()) - getPaddingLeft();
    }

    @Override // X.InterfaceC1897890zNY
    public final void LLZL() {
        if (!this.r) {
            setVisibility(8);
        }
    }

    @Override // X.InterfaceC1897890zNY
    public final void LLJJI(List<? extends ChapterDetail> totalChapters) {
        Intrinsics.checkNotNullParameter(totalChapters, "totalChapters");
    }

    public final void setBeginDragCallback(Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.w = callback;
    }

    public final void setDraggedCallback(Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.v = callback;
    }

    public final void setSeekCallback(Function1<? super Integer, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.u = callback;
    }

    public final void setUpdateChapterCallback(Function1<? super ChapterDetail, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.f3858t = callback;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.cha42.v.ChapterDragHandleView", "com_ss_android_ugc_aweme_shortvideo_edit_chapterdetail_view_ChapterDragHandleView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final boolean LIZ(long j) {
        long timestamp;
        long timestamp2;
        ChapterDetail chapterDetail = this.h;
        if (chapterDetail != null) {
            ChapterDetail chapterDetail2 = this.g;
            if (chapterDetail2 != null) {
                timestamp = chapterDetail2.getTimestamp() + this.x;
            } else {
                timestamp = j;
            }
            if (j >= timestamp) {
                ChapterDetail chapterDetail3 = this.i;
                if (chapterDetail3 != null) {
                    timestamp2 = chapterDetail3.getTimestamp() - this.x;
                } else {
                    timestamp2 = j;
                }
                if (j <= timestamp2) {
                    this.s = true;
                    chapterDetail.setTimestamp(RangesKt___RangesKt.coerceIn(j, 0L, this.q));
                    requestLayout();
                    return true;
                }
            }
            if (this.s) {
                this.s = false;
                CreativeStyleToastFactory.LIZJ(getContext(), getContext().getString(R.string.__res_0x7f1111d2));
            }
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewOnTouchListenerC1897510zMw(Context context) {
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = ScreenUtils.getScreenWidth(context);
        this.d = new Path();
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL);
        this.e = paint;
        Paint paint2 = new Paint();
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        paint2.setColor(-1);
        this.f = paint2;
        this.k = new RectF();
        this.l = new RectF();
        this.f3857m = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 9.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.n = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 28.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.s = true;
        this.x = 5000;
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this, this);
        setId(R.id.ddb);
        SceneContextHookUtil.setViewInvokePoint(this, "com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.view.ChapterDragHandleView.<init>()");
        setVisibility(8);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        this.d.reset();
        float f = 8;
        this.d.addRoundRect(this.l, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), Path.Direction.CW);
        canvas.drawPath(this.d, this.f);
        this.d.reset();
        RectF rectF = this.k;
        float f2 = this.o;
        float f3 = this.f3857m / 2;
        rectF.left = f2 - f3;
        rectF.right = f2 + f3;
        float f4 = 2;
        rectF.top = (getMeasuredHeight() / f4) - (this.n / 2);
        this.k.bottom = (getMeasuredHeight() / f4) + (this.n / 2);
        Path path = this.d;
        RectF rectF2 = this.k;
        float f5 = this.f3857m / 2;
        path.addRoundRect(rectF2, f5, f5, Path.Direction.CW);
        this.e.setColor(-1);
        canvas.drawPath(this.d, this.e);
        this.d.reset();
        RectF rectF3 = this.k;
        float f6 = this.o;
        float f7 = this.f3857m / 6;
        rectF3.left = f6 - f7;
        rectF3.right = f6 + f7;
        rectF3.top = (getMeasuredHeight() / f4) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.k.bottom = (getMeasuredHeight() / f4) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        Path path2 = this.d;
        RectF rectF4 = this.k;
        float f8 = this.f3857m / 6;
        path2.addRoundRect(rectF4, f8, f8, Path.Direction.CW);
        this.e.setColor(-7829368);
        canvas.drawPath(this.d, this.e);
    }

    @Override // X.InterfaceC1897890zNY
    public final void LJLJJI(List list, ChapterDetail chapterDetail) {
        C1897530zMy.LIZIZ(chapterDetail, list);
    }

    @Override // X.InterfaceC1897890zNY
    public final void LLLI(List list, ChapterDetail chapterDetail) {
        C1897530zMy.LIZ(chapterDetail, list);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        float widthWithoutPadding;
        Object parent = getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
        View view = (View) parent;
        setMeasuredDimension(Math.max((view.getMeasuredWidth() - view.getPaddingLeft()) - view.getPaddingRight(), 0), View.getDefaultSize(getSuggestedMinimumHeight(), i2));
        if (this.q != 0) {
            this.j = getWidthWithoutPadding() / this.q;
        }
        if (this.h != null) {
            this.o = r0.getTimestamp() * this.j;
            if (this.i != null) {
                widthWithoutPadding = r0.getTimestamp() * this.j;
            } else {
                widthWithoutPadding = getWidthWithoutPadding();
            }
            this.p = widthWithoutPadding;
            RectF rectF = this.l;
            rectF.left = this.o;
            rectF.top = 0.0f;
            rectF.bottom = getMeasuredHeight();
            this.l.right = this.p;
            invalidate();
            return;
        }
        if (this.r) {
            return;
        }
        setVisibility(8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v24, types: [X.0zMx, java.lang.Runnable] */
    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        Function1<? super ChapterDetail, Unit> function1;
        final ChapterDetail chapterDetail;
        float f;
        if (motionEvent == null) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2 && this.r && (chapterDetail = this.h) != null) {
                    float f2 = 50;
                    if (motionEvent.getRawX() <= MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) && motionEvent.getX() > 0.0f) {
                        f = -100.0f;
                    } else if (motionEvent.getRawX() >= ScreenUtils.getScreenWidth(getContext()) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) && motionEvent.getX() <= getWidthWithoutPadding()) {
                        f = 100.0f;
                    } else {
                        LIZ((long) (this.c - (((this.b / 2) - motionEvent.getRawX()) / this.j)));
                        RunnableC1897520zMx runnableC1897520zMx = this.a;
                        if (runnableC1897520zMx != null) {
                            QmiHandler.removeCallbacks2(getHandler(), runnableC1897520zMx);
                        }
                        this.a = null;
                        requestLayout();
                        return true;
                    }
                    final long j = (long) (f / this.j);
                    if (this.a == null) {
                        ?? r1 = new Runnable() { // from class: X.0zMx
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                if (this.LIZ(chapterDetail.getTimestamp() + j)) {
                                    ViewOnTouchListenerC1897510zMw viewOnTouchListenerC1897510zMw = this;
                                    long j2 = viewOnTouchListenerC1897510zMw.c + j;
                                    viewOnTouchListenerC1897510zMw.c = j2;
                                    Function1<? super Integer, Unit> function12 = viewOnTouchListenerC1897510zMw.u;
                                    if (function12 != null) {
                                        function12.invoke(Integer.valueOf(MathKt__MathJVMKt.roundToInt(j2 * viewOnTouchListenerC1897510zMw.j)));
                                    }
                                    ViewOnTouchListenerC1897510zMw viewOnTouchListenerC1897510zMw2 = this;
                                    RunnableC1897520zMx runnableC1897520zMx2 = viewOnTouchListenerC1897510zMw2.a;
                                    if (runnableC1897520zMx2 != null) {
                                        viewOnTouchListenerC1897510zMw2.getHandler().postDelayed(runnableC1897520zMx2, 100L);
                                    }
                                }
                            }
                        };
                        this.a = r1;
                        getHandler().post(r1);
                    }
                    return true;
                }
            } else {
                this.r = false;
                Function0<Unit> function0 = this.v;
                if (function0 != null) {
                    function0.invoke();
                }
                ChapterDetail chapterDetail2 = this.h;
                if (chapterDetail2 != null && (function1 = this.f3858t) != null) {
                    function1.invoke(chapterDetail2);
                }
                ViewParent parent = getParent();
                while (parent != null) {
                    parent = parent.getParent();
                    if (parent instanceof HorizontalScrollView) {
                        ((HorizontalScrollView) parent).requestDisallowInterceptTouchEvent(false);
                    }
                }
                RunnableC1897520zMx runnableC1897520zMx2 = this.a;
                if (runnableC1897520zMx2 != null) {
                    QmiHandler.removeCallbacks2(getHandler(), runnableC1897520zMx2);
                }
                this.a = null;
                ChapterDetail chapterDetail3 = this.h;
                if (chapterDetail3 != null) {
                    long timestamp = chapterDetail3.getTimestamp();
                    Function1<? super Integer, Unit> function12 = this.u;
                    if (function12 != null) {
                        function12.invoke(Integer.valueOf((int) (timestamp * this.j)));
                        return false;
                    }
                }
            }
        } else {
            float f3 = 10;
            float fRoundToInt = this.k.left - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            float fRoundToInt2 = this.k.right + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            float x = motionEvent.getX();
            if (fRoundToInt <= x && x <= fRoundToInt2) {
                Function0<Unit> function02 = this.w;
                if (function02 != null) {
                    function02.invoke();
                }
                this.r = true;
                motionEvent.getRawX();
                ChapterDetail chapterDetail4 = this.h;
                if (chapterDetail4 != null) {
                    chapterDetail4.getTimestamp();
                }
                ViewParent parent2 = getParent();
                while (parent2 != null) {
                    parent2 = parent2.getParent();
                    if (parent2 instanceof HorizontalScrollView) {
                        ((HorizontalScrollView) parent2).requestDisallowInterceptTouchEvent(true);
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // X.InterfaceC1897890zNY
    public final void LLZZZZ(ChapterDetail chapterDetail, int i, List<? extends ChapterDetail> list) {
        C1897530zMy.LIZJ(chapterDetail, list);
    }

    @Override // X.InterfaceC1897890zNY
    public final void v1(int i, ChapterDetail chapter, boolean z) {
        Intrinsics.checkNotNullParameter(chapter, "chapter");
    }

    @Override // X.InterfaceC1897890zNY
    public final void LLLF(ChapterDetail chapterDetail, int i, List<? extends ChapterDetail> list, List<ChapterBarColorModel> list2) {
        C1897530zMy.LJ(this, chapterDetail, i, list, list2);
    }

    @Override // X.InterfaceC1897890zNY
    public final void f1(ChapterDetail chapter, int i, List<? extends ChapterDetail> totalChapters, List<ChapterBarColorModel> localChapterBarColorList) {
        ChapterDetail chapterDetail;
        Intrinsics.checkNotNullParameter(chapter, "chapter");
        Intrinsics.checkNotNullParameter(totalChapters, "totalChapters");
        Intrinsics.checkNotNullParameter(localChapterBarColorList, "localChapterBarColorList");
        C1897530zMy.LIZLLL(chapter, totalChapters, localChapterBarColorList);
        this.h = chapter;
        int i2 = i + 1;
        ChapterDetail chapterDetail2 = null;
        if (i2 < totalChapters.size()) {
            chapterDetail = totalChapters.get(i2);
        } else {
            chapterDetail = null;
        }
        this.i = chapterDetail;
        int i3 = i - 1;
        if (i3 >= 0) {
            chapterDetail2 = totalChapters.get(i3);
        }
        this.g = chapterDetail2;
        setVisibility(0);
        requestLayout();
    }
}
