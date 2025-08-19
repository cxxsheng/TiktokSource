package com.bytedance.alligator.tools.now.camera.audio;

import X.C0XNL;
import android.animation.ArgbEvaluator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.tools.utils.ColorUtils;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.ALambdaS31S0100001_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class AudioRecordAnimView extends View {
    public final Lazy A;
    public float B;
    public final int C;
    public LinearGradient D;
    public LinearGradient E;
    public LinearGradient F;
    public LinearGradient G;
    public int H;
    public final int I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f5234J;
    public Bitmap K;
    public Canvas L;
    public boolean M;
    public boolean a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final float h;
    public float i;
    public final float j;
    public final float k;
    public float l;

    /* renamed from: m, reason: collision with root package name */
    public float f5235m;
    public float n;
    public int o;
    public final RectF p;
    public final float q;
    public final float r;
    public final float s;

    /* renamed from: t, reason: collision with root package name */
    public final float f5236t;
    public final float u;
    public int v;
    public int w;
    public final float x;
    public final List<Float> y;
    public final List<Float> z;

    private final ArgbEvaluator getArgbEvaluator() {
        return (ArgbEvaluator) this.g.getValue();
    }

    private final Paint getBgPaint() {
        return (Paint) this.b.getValue();
    }

    private final Paint getFillColorPaint() {
        return (Paint) this.c.getValue();
    }

    private final Paint getInitPaint() {
        return (Paint) this.d.getValue();
    }

    private final PorterDuffXfermode getMXfermode() {
        return (PorterDuffXfermode) this.f.getValue();
    }

    private final Paint getWhiteBarPaint() {
        return (Paint) this.e.getValue();
    }

    public final List<Pair<Float, Integer>> getVoiceWaveOnScreenHeightList() {
        return (List) this.A.getValue();
    }

    public final void LIZIZ() {
        float fDip2Px = this.i;
        if (fDip2Px <= 0.0f) {
            fDip2Px = UIUtils.dip2Px(getContext(), 27.0f);
        }
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap((int) this.h, (int) fDip2Px, Bitmap.Config.ARGB_8888);
        this.K = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap != null) {
            this.L = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        }
        Canvas canvas = this.L;
        if (canvas != null) {
            canvas.drawColor(0, PorterDuff.Mode.CLEAR);
            LIZ(canvas);
        }
        setBgColorWhenStart(1.0f);
        this.a = true;
        this.f5234J = false;
        this.M = true;
        getVoiceWaveOnScreenHeightList().clear();
        ((ArrayList) this.z).clear();
        ((ArrayList) this.y).clear();
        postInvalidate();
    }

    public final void LIZJ() {
        float f = this.j;
        this.f5235m = 0.0f + f;
        this.n = 0.0f + (f / 2);
        this.v = 20;
        this.w = 21;
        getBgPaint().setShader(new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f * this.i, new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f0601c5), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.BGReverse), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.BGReverse)}, new float[]{0.0f, 0.7f, 1.0f}, Shader.TileMode.CLAMP));
    }

    public final void setVolumeLevel(float f) {
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS31S0100001_35(this, f, 0));
    }

    private final void setBgColorWhenStart(float f) {
        Object objEvaluate = getArgbEvaluator().evaluate(f, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f0601c5)), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), this.I)));
        Intrinsics.checkNotNull(objEvaluate, "null cannot be cast to non-null type kotlin.Int");
        this.o = ((Integer) objEvaluate).intValue();
        this.l = 0.0f;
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
                CatcherTrace.reportThrowable(e, "c.b.all1.t.now.cam1.au.AudioRecordAnimView", "com_bytedance_alligator_tools_now_camera_audio_AudioRecordAnimView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        LinearGradient linearGradient;
        Bitmap bitmap;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if (!this.f5234J) {
            LIZ(canvas);
            this.f5234J = true;
            return;
        }
        if (this.M && (bitmap = this.K) != null) {
            canvas.drawBitmap(bitmap, this.l, 0.0f, (Paint) null);
        }
        int size = getVoiceWaveOnScreenHeightList().size() - this.v;
        Iterator<Integer> it = CollectionsKt__CollectionsKt.getIndices(getVoiceWaveOnScreenHeightList()).iterator();
        while (it.hasNext()) {
            int iNextInt = ((IntIterator) it).nextInt();
            float f = 2;
            float fFloatValue = ((Number) ((ArrayList) this.z).get(iNextInt)).floatValue() + (this.q / f);
            Pair pair = (Pair) CollectionsKt___CollectionsKt.getOrNull(getVoiceWaveOnScreenHeightList(), iNextInt);
            if (pair != null) {
                float fFloatValue2 = this.n - (((Number) pair.getFirst()).floatValue() / f);
                float fFloatValue3 = this.n + (((Number) pair.getFirst()).floatValue() / f);
                Paint whiteBarPaint = getWhiteBarPaint();
                int i = size - iNextInt;
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                linearGradient = null;
                            } else {
                                linearGradient = this.D;
                            }
                        } else {
                            linearGradient = this.E;
                        }
                    } else {
                        linearGradient = this.F;
                    }
                } else {
                    linearGradient = this.G;
                }
                whiteBarPaint.setShader(linearGradient);
                whiteBarPaint.setAlpha(((Number) pair.getSecond()).intValue());
                canvas.drawLine(fFloatValue, fFloatValue2, fFloatValue, fFloatValue3, whiteBarPaint);
            }
        }
    }

    public final void LIZ(Canvas canvas) {
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, this.h, this.i, null);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (int i = 0; i < 20; i++) {
            arrayList.add(new Pair(Float.valueOf(this.s), 255));
            arrayList2.add(Float.valueOf(this.s));
            arrayList3.add(Float.valueOf(0.0f));
            int size = arrayList.size() - 1;
            if (size == 0) {
                arrayList3.set(0, Float.valueOf(this.k + this.u));
            } else {
                arrayList3.set(size, Float.valueOf(((Number) arrayList3.get(size - 1)).floatValue() + this.x));
            }
        }
        RectF rectF = this.p;
        rectF.left = this.l;
        rectF.top = 0.0f;
        rectF.right = this.h;
        rectF.bottom = this.f5235m;
        float f = this.j;
        float f2 = 2;
        Paint fillColorPaint = getFillColorPaint();
        fillColorPaint.setColor(this.o);
        canvas.drawRoundRect(rectF, f / f2, f / f2, fillColorPaint);
        Iterator<Integer> it = CollectionsKt__CollectionsKt.getIndices(arrayList).iterator();
        while (it.hasNext()) {
            int iNextInt = ((IntIterator) it).nextInt();
            float fFloatValue = ((Number) arrayList3.get(iNextInt)).floatValue() + (this.q / f2);
            float fFloatValue2 = this.n - (((Number) ((Pair) arrayList.get(iNextInt)).getFirst()).floatValue() / f2);
            float fFloatValue3 = this.n + (((Number) ((Pair) arrayList.get(iNextInt)).getFirst()).floatValue() / f2);
            Paint initPaint = getInitPaint();
            initPaint.setAlpha(((Number) ((Pair) arrayList.get(iNextInt)).getSecond()).intValue());
            initPaint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f061503));
            canvas.drawLine(fFloatValue, fFloatValue2, fFloatValue, fFloatValue3, initPaint);
        }
        canvas.restoreToCount(iSaveLayer);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioRecordAnimView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(15));
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(16));
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(17));
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(19));
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(18));
        this.g = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(14));
        float fDip2Px = UIUtils.dip2Px(context, 145.0f);
        this.h = fDip2Px;
        float f = 27;
        this.j = TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        float f2 = 2;
        TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        float fApplyDimension = TypedValue.applyDimension(1, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        this.k = fApplyDimension;
        this.l = fApplyDimension;
        this.p = new RectF();
        float fApplyDimension2 = TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        this.q = fApplyDimension2;
        this.r = TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        this.s = TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        float f3 = 3;
        this.f5236t = TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        float fApplyDimension3 = TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        float f4 = 24;
        this.u = TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        this.x = fApplyDimension3 + fApplyDimension2;
        this.y = new ArrayList();
        this.z = new ArrayList();
        this.A = LazyKt__LazyJVMKt.lazy((AudioRecordAnimView$voiceWaveOnScreenHeightList$2) new Function0<List<Pair<? extends Float, ? extends Integer>>>() { // from class: com.bytedance.alligator.tools.now.camera.audio.AudioRecordAnimView$voiceWaveOnScreenHeightList$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ List<Pair<? extends Float, ? extends Integer>> invoke() {
                return new ArrayList();
            }
        });
        this.C = 3;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0614fc);
        this.I = R.color.white;
        this.M = true;
        Paint bgPaint = getBgPaint();
        bgPaint.setStyle(Paint.Style.FILL);
        bgPaint.setAntiAlias(true);
        Paint fillColorPaint = getFillColorPaint();
        fillColorPaint.setAntiAlias(true);
        fillColorPaint.setStyle(Paint.Style.FILL);
        Paint whiteBarPaint = getWhiteBarPaint();
        whiteBarPaint.setAntiAlias(true);
        whiteBarPaint.setColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        whiteBarPaint.setStyle(Paint.Style.STROKE);
        whiteBarPaint.setStrokeWidth(fApplyDimension2);
        whiteBarPaint.setStrokeCap(Paint.Cap.ROUND);
        whiteBarPaint.setXfermode(getMXfermode());
        Paint initPaint = getInitPaint();
        initPaint.setAntiAlias(true);
        initPaint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f061503));
        initPaint.setStyle(Paint.Style.STROKE);
        initPaint.setStrokeWidth(fApplyDimension2);
        initPaint.setStrokeCap(Paint.Cap.ROUND);
        initPaint.setXfermode(getMXfermode());
        LIZJ();
        float f5 = fDip2Px / 12.0f;
        ColorUtils colorUtils = ColorUtils.INSTANCE;
        this.D = new LinearGradient(0.0f, 0.0f, f5, 0.0f, colorUtils.changeAlpha(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, 10), colorUtils.changeAlpha(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, 30), Shader.TileMode.CLAMP);
        float f6 = fDip2Px / 6.0f;
        this.E = new LinearGradient(f5, 0.0f, f6, 0.0f, colorUtils.changeAlpha(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, 30), colorUtils.changeAlpha(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, 50), Shader.TileMode.CLAMP);
        float f7 = fDip2Px / 4.0f;
        this.F = new LinearGradient(f6, 0.0f, f7, 0.0f, colorUtils.changeAlpha(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, 50), colorUtils.changeAlpha(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, 70), Shader.TileMode.CLAMP);
        this.G = new LinearGradient(f7, 0.0f, fDip2Px / 3.0f, 0.0f, colorUtils.changeAlpha(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, 70), colorUtils.changeAlpha(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, 90), Shader.TileMode.CLAMP);
    }
}
