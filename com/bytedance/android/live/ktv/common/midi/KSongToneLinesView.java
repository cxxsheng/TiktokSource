package com.bytedance.android.live.ktv.common.midi;

import X.C0XNL;
import X.C1621630sBy;
import X.C653970PeC;
import X.C653980PeD;
import X.C657170PjM;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Shader;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.util.InfraKotlinExtsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class KSongToneLinesView extends View {
    public static final int r = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF4BE8");
    public static final int s = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF386B");

    /* renamed from: t, reason: collision with root package name */
    public static final float f5812t = C1621630sBy.LIZJ(4.0f);
    public final Lazy a;
    public final Lazy b;
    public final Map<Path, Paint> c;
    public int d;
    public final int e;
    public int f;
    public int g;
    public int h;
    public long i;
    public long j;
    public final C657170PjM k;
    public float l;

    /* renamed from: m, reason: collision with root package name */
    public float f5813m;
    public int n;
    public Pair<String, String> o;
    public final int p;
    public final int q;

    private final Paint getLinePaint() {
        return (Paint) this.a.getValue();
    }

    private final Path getLinePath() {
        return (Path) this.b.getValue();
    }

    public final void LIZ() {
        getLinePath().reset();
        LIZIZ();
        setWillNotDraw(false);
        requestLayout();
    }

    public final void LIZIZ() {
        if (!((LinkedHashMap) this.c).keySet().isEmpty()) {
            Iterator it = ((LinkedHashMap) this.c).keySet().iterator();
            while (it.hasNext()) {
                ((Path) it.next()).reset();
            }
            ((LinkedHashMap) this.c).clear();
        }
    }

    public final int LJFF(int i) {
        int i2;
        int i3;
        if (i >= this.h) {
            return this.p;
        }
        int i4 = this.g;
        if (i == i4) {
            i2 = this.p;
            i3 = this.n;
        } else {
            if (i < i4) {
                return this.q;
            }
            i2 = (int) (this.f5813m * (r2 - i));
            i3 = this.p;
        }
        return i2 + i3;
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.kt.com.mid1.KSongToneLinesView", "com_bytedance_android_live_ktv_common_midi_KSongToneLinesView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        canvas.drawPath(getLinePath(), getLinePaint());
        if (!this.c.isEmpty()) {
            for (Map.Entry entry : ((LinkedHashMap) this.c).entrySet()) {
                canvas.drawPath((Path) entry.getKey(), (Paint) entry.getValue());
            }
        }
    }

    public final void LJ(long j, long j2) {
        this.i = j;
        long j3 = j + j2;
        this.j = j3;
        float f = this.d / j3;
        this.l = f;
        this.f = (int) (this.e / f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KSongToneLinesView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = InfraKotlinExtsKt.mainThreadLazy(AFLambdaS312S0000000_15.get$arr$(59));
        this.b = InfraKotlinExtsKt.mainThreadLazy(AFLambdaS312S0000000_15.get$arr$(60));
        this.c = new LinkedHashMap();
        this.d = C1621630sBy.LJJI();
        this.e = C1621630sBy.LIZJ(7.0f);
        this.g = 58;
        this.h = 90;
        this.i = 1180L;
        this.j = 5900L;
        this.k = new C657170PjM();
        this.n = C1621630sBy.LIZJ(40.0f);
        new Pair(Integer.valueOf(r), Integer.valueOf(s));
        this.p = C1621630sBy.LIZJ(5.0f);
        this.q = this.n + C1621630sBy.LIZJ(5.0f);
    }

    public final void LIZJ(C653980PeD c653980PeD, long j) {
        boolean z;
        int iLongValue;
        C657170PjM c657170PjM = this.k;
        int iLongValue2 = 0;
        if (Long.valueOf(c653980PeD.LIZ - j).longValue() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            iLongValue = (int) (r3.longValue() * this.l);
        } else {
            iLongValue = 0;
        }
        c657170PjM.LIZ = iLongValue;
        C657170PjM c657170PjM2 = this.k;
        if (Long.valueOf(c653980PeD.LIZIZ - j).longValue() > 0) {
            iLongValue2 = (int) (r3.longValue() * this.l);
        }
        c657170PjM2.LIZIZ = iLongValue2;
    }

    public final void LIZLLL(long j, List<C653970PeC> list) {
        List<C653980PeD> list2;
        String first;
        String first2;
        String second;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        Intrinsics.checkNotNullParameter(list, "list");
        if (this.j > 0) {
            long j2 = j - this.i;
            getLinePath().reset();
            LIZIZ();
            for (C653970PeC c653970PeC : list) {
                LIZJ(c653970PeC.LIZ, j2);
                int iLJFF = LJFF(c653970PeC.LIZIZ);
                C657170PjM c657170PjM = this.k;
                if (c657170PjM.LIZ < c657170PjM.LIZIZ) {
                    float f = iLJFF;
                    getLinePath().moveTo(this.k.LIZ, f);
                    getLinePath().lineTo(this.k.LIZIZ, f);
                }
                if (c653970PeC.LIZ.LIZ <= j - this.f && (list2 = c653970PeC.LIZJ) != null) {
                    Path path = new Path();
                    Iterator<T> it = list2.iterator();
                    float f2 = 0.0f;
                    float fMax = 0.0f;
                    while (it.hasNext()) {
                        LIZJ((C653980PeD) it.next(), j2);
                        if (f2 == 0.0f) {
                            f2 = this.k.LIZ;
                        }
                        fMax = Math.max(this.k.LIZIZ, fMax);
                        C657170PjM c657170PjM2 = this.k;
                        int i = c657170PjM2.LIZ;
                        if (i < c657170PjM2.LIZIZ) {
                            float f3 = i;
                            float f4 = iLJFF;
                            path.moveTo(f3, f4);
                            path.lineTo(this.k.LIZIZ, f4);
                        }
                    }
                    Map<Path, Paint> map = this.c;
                    float f5 = iLJFF;
                    Paint paint = new Paint(1);
                    paint.setStyle(Paint.Style.STROKE);
                    paint.setStrokeCap(Paint.Cap.ROUND);
                    paint.setStrokeWidth(C1621630sBy.LIZJ(4.0f));
                    Pair<String, String> pair = this.o;
                    String second2 = null;
                    if (pair != null) {
                        first = pair.getFirst();
                    } else {
                        first = null;
                    }
                    if (!TextUtils.isEmpty(first)) {
                        Pair<String, String> pair2 = this.o;
                        if (pair2 != null) {
                            first2 = pair2.getFirst();
                        } else {
                            first2 = null;
                        }
                    } else {
                        first2 = "#FF4BE8";
                    }
                    int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(first2);
                    Pair<String, String> pair3 = this.o;
                    if (pair3 != null) {
                        second = pair3.getSecond();
                    } else {
                        second = null;
                    }
                    if (!TextUtils.isEmpty(second)) {
                        Pair<String, String> pair4 = this.o;
                        if (pair4 != null) {
                            second2 = pair4.getSecond();
                        }
                        iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(second2);
                    } else {
                        iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF386B");
                    }
                    paint.setShader(new LinearGradient(f2, f5, fMax, f5, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, Shader.TileMode.CLAMP));
                    map.put(path, paint);
                }
            }
        }
        postInvalidate();
    }
}
