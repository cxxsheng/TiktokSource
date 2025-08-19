package com.bytedance.android.livesdk.interactivity.barrage.view;

import X.C1602520rh9;
import X.C1602530rhA;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.live.artist.render.RenderRequest;
import com.bytedance.live.zdanmaku.render.canvas.RenderEngineView;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.ALambdaS306S0300000_32;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class CarnivalRenderEngineView extends RenderEngineView {
    public final String A;
    public final String B;
    public final String C;
    public final String D;
    public final String E;
    public final String F;
    public final String G;
    public final String H;
    public final ArrayList<String> I;

    /* renamed from: J, reason: collision with root package name */
    public final float f6584J;
    public final float K;
    public final float L;
    public final float M;
    public final ArrayList<Float> N;

    /* renamed from: O, reason: collision with root package name */
    public final Lazy f6585O;
    public int P;
    public final C1602520rh9 h;
    public int i;
    public int j;
    public float k;
    public RenderRequest l;

    /* renamed from: m, reason: collision with root package name */
    public final Map<String, C1602530rhA> f6586m;
    public final String n;
    public final long o;
    public boolean p;
    public boolean q;
    public Boolean r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Paint f6587t;
    public final LinearGradient u;
    public final Matrix v;
    public final Lazy w;
    public boolean x;
    public final RectF y;
    public boolean z;

    public final float getAngle() {
        return this.k;
    }

    public final String getColor0() {
        return this.A;
    }

    public final String getColor1() {
        return this.B;
    }

    public final String getColor2() {
        return this.C;
    }

    public final String getColor3() {
        return this.D;
    }

    public final String getColor4() {
        return this.E;
    }

    public final String getColor5() {
        return this.F;
    }

    public final String getColor6() {
        return this.G;
    }

    public final String getColor7() {
        return this.H;
    }

    public final ArrayList<String> getColorArr() {
        return this.I;
    }

    public final Boolean getDebug() {
        return this.r;
    }

    public final int getRealHeight() {
        return this.j;
    }

    public final int getRealWidth() {
        return this.i;
    }

    public final float getWidth0() {
        return this.f6584J;
    }

    public final float getWidth2() {
        return this.K;
    }

    public final float getWidth4() {
        return this.L;
    }

    public final float getWidth6() {
        return this.M;
    }

    public final ArrayList<Float> getWidthArr() {
        return this.N;
    }

    private final Paint getDanmakuLinePaint() {
        return (Paint) this.s.getValue();
    }

    private final Paint getEdgePaint() {
        return (Paint) this.w.getValue();
    }

    private final Paint getMaskEdgePaint() {
        return (Paint) this.f6585O.getValue();
    }

    public final void setAngle(float f) {
        this.k = f;
    }

    public final void setDebug(Boolean bool) {
        this.r = bool;
    }

    public final void setEnableEdgeBlur(boolean z) {
        this.z = z;
    }

    public final void setEnableMask(boolean z) {
        this.p = z;
    }

    public final void setRealHeight(int i) {
        this.j = i;
    }

    public final void setRealWidth(int i) {
        this.i = i;
    }

    public final void setSupportRotate(boolean z) {
        this.q = z;
    }

    public final void setCanDrawDanmakuEdge(boolean z) {
        boolean z2;
        if (z) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.x = z2;
    }

    @Override // com.bytedance.live.zdanmaku.render.canvas.RenderEngineView
    public final void LJ(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        float width = canvas.getWidth();
        float height = canvas.getHeight();
        if (this.q) {
            this.P = canvas.saveLayer(0.0f, 0.0f, this.i, this.j, null, 31);
            canvas.save();
            canvas.translate((-(this.i - width)) * 0.5f, (-(this.j - height)) * 0.5f);
            canvas.rotate(this.k, this.i / 2.0f, this.j / 2.0f);
            return;
        }
        this.P = canvas.saveLayer(0.0f, 0.0f, width, height, null, 31);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0049  */
    @Override // com.bytedance.live.zdanmaku.render.canvas.RenderEngineView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r8) {
        /*
            r7 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            float r1 = r7.k
            r0 = 0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            r6 = 1
            if (r0 != 0) goto L49
            com.bytedance.live.artist.render.RenderRequest r5 = r7.l
            int r0 = r8.getAction()
            if (r0 != 0) goto L49
            if (r5 == 0) goto L49
            float r4 = r8.getX()
            float r3 = r8.getY()
            kotlin.jvm.internal.Ref$ObjectRef r2 = new kotlin.jvm.internal.Ref$ObjectRef
            r2.<init>()
            kotlin.jvm.internal.Ref$BooleanRef r1 = new kotlin.jvm.internal.Ref$BooleanRef
            r1.<init>()
            com.bytedance.android.livesdk.interactivity.barrage.view.CarnivalRenderEngineView$onTouchEvent$1 r0 = new com.bytedance.android.livesdk.interactivity.barrage.view.CarnivalRenderEngineView$onTouchEvent$1
            r0.<init>()
            r5.LIZ(r0)
            T r0 = r2.element
            X.0rge r0 = (X.InterfaceC1602210rge) r0
            if (r0 == 0) goto L3a
            r0.onClick(r7)
        L3a:
            boolean r0 = r1.element
            if (r0 == 0) goto L49
        L3e:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r6)
            if (r0 == 0) goto L6d
            boolean r5 = r0.booleanValue()
            goto L4e
        L49:
            boolean r6 = super.onTouchEvent(r8)
            goto L3e
        L4e:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L60
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L60
            if (r0 == 0) goto L6c
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L60
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L60
            if (r0 == 0) goto L6c
            defpackage.v2.LIZJ(r5, r8, r7)     // Catch: java.lang.Exception -> L60
            return r5
        L60:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.li.int.bar.v.CarnivalRenderEngineView"
            java.lang.String r0 = "com_bytedance_android_livesdk_interactivity_barrage_view_CarnivalRenderEngineView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L6c:
            return r5
        L6d:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.barrage.view.CarnivalRenderEngineView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // com.bytedance.live.zdanmaku.render.canvas.RenderEngineView
    public final void LIZLLL(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        float width = canvas.getWidth();
        float height = canvas.getHeight();
        if (this.q) {
            canvas.restore();
        }
        if (this.p) {
            Iterator it = ((LinkedHashMap) this.f6586m).entrySet().iterator();
            while (it.hasNext()) {
                C1602530rhA c1602530rhA = (C1602530rhA) ((Map.Entry) it.next()).getValue();
                if (System.currentTimeMillis() - c1602530rhA.LIZIZ < this.o) {
                    for (Path path : c1602530rhA.LIZ) {
                        canvas.drawPath(path, this.f6587t);
                        if (this.z) {
                            int size = this.I.size();
                            for (int i = 0; i < size; i++) {
                                getMaskEdgePaint().setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(this.I.get(i)));
                                Paint maskEdgePaint = getMaskEdgePaint();
                                Float f = this.N.get(i);
                                Intrinsics.checkNotNullExpressionValue(f, "get(...)");
                                maskEdgePaint.setStrokeWidth(f.floatValue());
                                canvas.drawPath(path, getMaskEdgePaint());
                            }
                        }
                        if (this.r.booleanValue()) {
                            canvas.drawPath(path, getDanmakuLinePaint());
                        }
                    }
                }
            }
        }
        if (this.x) {
            RectF rectF = this.y;
            rectF.left = 0.0f;
            rectF.top = 0.0f;
            rectF.right = width;
            rectF.bottom = height;
            this.v.reset();
            this.v.setTranslate(0.0f, 0.0f);
            this.v.postScale(height, height, 0.0f, 0.0f);
            float f2 = height * 0.5f;
            this.v.postRotate(90.0f, f2, f2);
            this.u.setLocalMatrix(this.v);
            getEdgePaint().setShader(this.u);
            canvas.drawRect(this.y, getEdgePaint());
        }
        canvas.restoreToCount(this.P);
    }

    @Override // com.bytedance.live.zdanmaku.render.canvas.RenderEngineView
    public final void LJFF(Canvas canvas, RenderRequest request) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(request, "request");
        C1602520rh9 c1602520rh9 = this.h;
        ALambdaS306S0300000_32 aLambdaS306S0300000_32 = new ALambdaS306S0300000_32(request, canvas, this, 21);
        c1602520rh9.LIZ.put("renderAllUnits", Long.valueOf(System.nanoTime()));
        aLambdaS306S0300000_32.invoke();
        long jNanoTime = System.nanoTime();
        Long l = c1602520rh9.LIZ.get("renderAllUnits");
        if (l != null) {
            long jLongValue = (jNanoTime - l.longValue()) / 1000000;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("method: ");
            sb.append("renderAllUnits");
            sb.append(" use time ");
            sb.append(jLongValue);
            sb.append(" ms");
            StringBuilderCache.release(sb);
        }
        this.l = request;
    }

    public final void LJIIIIZZ(String str, List<? extends Path> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (str == null || str.length() == 0) {
            str = this.n;
        }
        if (this.f6586m.containsKey(str)) {
            C1602530rhA c1602530rhA = (C1602530rhA) ((LinkedHashMap) this.f6586m).get(str);
            if (c1602530rhA != null) {
                c1602530rhA.LIZ = list;
            }
            C1602530rhA c1602530rhA2 = (C1602530rhA) ((LinkedHashMap) this.f6586m).get(str);
            if (c1602530rhA2 != null) {
                c1602530rhA2.LIZIZ = System.currentTimeMillis();
                return;
            }
            return;
        }
        this.f6586m.put(str, new C1602530rhA(list, System.currentTimeMillis()));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CarnivalRenderEngineView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.h = new C1602520rh9();
        this.f6586m = new LinkedHashMap();
        this.n = "nullstr";
        this.o = 500L;
        this.p = true;
        this.q = true;
        this.r = new SettingKey<Boolean>() { // from class: X.081U
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue();
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.s = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS299S0000000_3.get$arr$(298));
        PorterDuffXfermode porterDuffXfermode = new PorterDuffXfermode(PorterDuff.Mode.DST_OUT);
        Paint paint = new Paint();
        paint.setColor(-1);
        paint.setAntiAlias(true);
        paint.setDither(true);
        paint.setXfermode(porterDuffXfermode);
        this.f6587t = paint;
        this.u = new LinearGradient(0.0f, 1.0f, 1.0f, 1.0f, new int[]{0, -1, -1, 0}, new float[]{0.0f, 0.05f, 0.95f, 1.0f}, Shader.TileMode.CLAMP);
        this.v = new Matrix();
        this.w = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS297S0000000_1.get$arr$(19));
        this.x = true;
        this.y = new RectF();
        this.A = "#D9FFFFFF";
        this.B = "#B3FFFFFF";
        this.C = "#8CFFFFFF";
        this.D = "#66FFFFFF";
        this.E = "#52FFFFFF";
        this.F = "#40FFFFFF";
        this.G = "#26FFFFFF";
        this.H = "#19FFFFFF";
        this.I = CollectionsKt__CollectionsKt.arrayListOf("#D9FFFFFF", "#B3FFFFFF", "#8CFFFFFF", "#66FFFFFF");
        float fLJIIIZ = (int) UtilityKotlinExtentionsKt.LJIIIZ(6.0f);
        this.f6584J = fLJIIIZ;
        float fLJIIIZ2 = (int) UtilityKotlinExtentionsKt.LJIIIZ(4.0f);
        this.K = fLJIIIZ2;
        float fLJIIIZ3 = (int) UtilityKotlinExtentionsKt.LJIIIZ(2.0f);
        this.L = fLJIIIZ3;
        float fLJIIIZ4 = (int) UtilityKotlinExtentionsKt.LJIIIZ(1.0f);
        this.M = fLJIIIZ4;
        this.N = CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(fLJIIIZ), Float.valueOf(fLJIIIZ2), Float.valueOf(fLJIIIZ3), Float.valueOf(fLJIIIZ4));
        this.f6585O = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS863S0100000_32(this, 226));
    }
}
