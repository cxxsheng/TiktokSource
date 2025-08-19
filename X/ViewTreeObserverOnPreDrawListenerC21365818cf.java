package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.opengl.GLES20;
import android.os.Build;
import android.text.TextPaint;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.LynxView;
import com.ss.android.ad.splash.core.event.SplashMonitorEventManager;
import com.ss.android.ad.splash.core.model.AlphaVideoInfo;
import com.ss.android.ad.splash.core.slide.SlideStrategyType;
import com.ss.android.ad.splash.utils.SplashAdLogger;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.live.alphaplayer.model.MaskCustomDrawCallback;
import com.ss.android.ugc.aweme.live.alphaplayer.model.MaskSrc;
import defpackage.v2;
import java.io.File;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.ShortBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.18cf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class ViewTreeObserverOnPreDrawListenerC21365818cf extends C21366018ch implements ViewTreeObserver.OnPreDrawListener, InterfaceC21372218dh {
    public final C21359518be d;
    public boolean e;
    public C21410618jt f;
    public C21353218ad g;
    public AlphaVideoInfo h;
    public C21353318ae i;
    public int j;
    public InterfaceC21363318cG k;
    public InterfaceC21372618dl l;

    /* renamed from: m, reason: collision with root package name */
    public long f4467m;
    public View n;
    public final int o;
    public final int p;
    public boolean q;
    public boolean r;
    public final boolean s;

    @Override // X.C21366018ch, X.C18ZR
    public final boolean LIZIZ() {
        return this.q;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        AlphaVideoInfo alphaVideoInfo;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(getViewTreeObserver(), this);
        C21353218ad c21353218ad = this.g;
        if (c21353218ad != null) {
            int i = this.j;
            InterfaceC21372618dl interfaceC21372618dl = null;
            InterfaceC21363318cG interfaceC21363318cG = null;
            if (i != 0) {
                if (i == 1) {
                    Context context = getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "context");
                    InterfaceC21363318cG interfaceC21363318cGLIZ = C21369618dH.LIZ(context, new C21369718dI(0, false, c21353218ad.LJ, c21353218ad.LJI, c21353218ad.LJFF, CollectionsKt__CollectionsKt.emptyList()));
                    if (interfaceC21363318cGLIZ != null) {
                        interfaceC21363318cGLIZ.LJ(this);
                        interfaceC21363318cG = interfaceC21363318cGLIZ;
                    }
                    this.k = interfaceC21363318cG;
                }
            } else if (c21353218ad.LIZ == 0 && (alphaVideoInfo = this.h) != null) {
                C21353118ac c21353118ac = alphaVideoInfo.LJFF;
                int i2 = alphaVideoInfo.LJ;
                if (c21353118ac != null) {
                    float f = c21353118ac.LIZ;
                    if (f > 0.0f) {
                        float f2 = c21353118ac.LIZIZ;
                        if (f2 > 0.0f) {
                            float f3 = c21353118ac.LIZJ;
                            if (f3 >= 0.0f) {
                                float f4 = c21353118ac.LIZLLL;
                                if (f4 >= 0.0f && f <= 1.0f && f2 <= 1.0f && f3 <= 1.0f && f4 <= 1.0f && f + f3 <= 1.0f && f2 + f4 <= 1.0f) {
                                    float width = getWidth();
                                    float f5 = (alphaVideoInfo.LIZLLL / alphaVideoInfo.LIZJ) * width;
                                    int bottom = getBottom();
                                    float f6 = c21353118ac.LIZJ;
                                    float f7 = bottom;
                                    float f8 = 1;
                                    float f9 = c21353118ac.LIZLLL;
                                    RectF rectF = new RectF(width * f6, f7 - ((f8 - f9) * f5), width * (f6 + c21353118ac.LIZ), f7 - ((f8 - (f9 + c21353118ac.LIZIZ)) * f5));
                                    if (i2 == 0) {
                                        interfaceC21372618dl = new InterfaceC21372618dl() { // from class: X.18dj
                                            @Override // X.InterfaceC21372618dl
                                            public final boolean LIZ(float f10, float f11) {
                                                return false;
                                            }
                                        };
                                    } else if (i2 == 1) {
                                        C21371718dc c21371718dc = new C21371718dc();
                                        c21371718dc.LIZJ = RangesKt___RangesKt.coerceAtMost(rectF.width(), rectF.height()) / 2.0f;
                                        float fCenterX = rectF.centerX();
                                        float fCenterY = rectF.centerY();
                                        c21371718dc.LIZ = fCenterX;
                                        c21371718dc.LIZIZ = fCenterY;
                                        interfaceC21372618dl = c21371718dc;
                                    }
                                    this.l = interfaceC21372618dl;
                                }
                            }
                        }
                    }
                }
            }
        }
        OnPreDrawLancet.cancelCount = 0;
        return true;
    }

    @Override // X.InterfaceC21372218dh
    public final void LIZLLL(C21365118cY slideOverInfo) {
        Intrinsics.checkNotNullParameter(slideOverInfo, "slideOverInfo");
        HashMap<String, Object> map = new HashMap<>();
        map.put("refer", "slide");
        HashMap<String, Object> map2 = new HashMap<>();
        C21342618Xl c21342618XlLIZ = null;
        if (slideOverInfo.LIZ) {
            C21353218ad c21353218ad = this.g;
            if (c21353218ad != null && c21353218ad.LJII != null && this.e) {
                if (c21353218ad.LJIIIZ && !this.r) {
                    this.r = true;
                    AbstractC21360818br mEventCallBack = getMEventCallBack();
                    if (mEventCallBack != null) {
                        mEventCallBack.LIZLLL(new PointF(slideOverInfo.LIZIZ, slideOverInfo.LIZJ));
                    }
                }
                if (!this.q) {
                    this.q = true;
                    C21353218ad c21353218ad2 = this.g;
                    if (c21353218ad2 != null) {
                        int i = this.d.LIZ;
                        C21371218dX c21371218dX = new C21371218dX();
                        AlphaVideoInfo alphaVideoInfo = c21353218ad2.LJII;
                        if (alphaVideoInfo != null) {
                            c21342618XlLIZ = alphaVideoInfo.LIZ();
                        }
                        c21371218dX.LIZJ = c21342618XlLIZ;
                        c21371218dX.LIZLLL = c21353218ad2.LJIIIIZZ;
                        c21371218dX.LJ = !c21353218ad2.LJIIIZ;
                        LJIIIZ(i, c21371218dX, new InterfaceC21372818dn() { // from class: X.18dE
                            @Override // X.InterfaceC21372818dn
                            public final void LIZ() {
                            }

                            @Override // X.InterfaceC21372818dn
                            public final void LIZIZ() {
                                C2354571GzU c2354571GzU;
                                C21410618jt c21410618jt = this.LIZ.f;
                                if (c21410618jt != null && (c2354571GzU = c21410618jt.LIZJ) != null) {
                                    c2354571GzU.release();
                                }
                                View view = this.LIZ.n;
                                if (view != null && view.getParent() != null && (view.getParent() instanceof ViewGroup)) {
                                    ViewParent parent = view.getParent();
                                    Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, view);
                                }
                            }
                        });
                    }
                }
            } else {
                map2.put("trigger_method", "slide_up");
                SlideStrategyType slideStrategyType = slideOverInfo.LJFF;
                if (slideStrategyType == SlideStrategyType.SLIDE_STRATEGY_NORMAL) {
                    map2.put("line_segment_distance", Float.valueOf(slideOverInfo.LJI));
                } else if (slideStrategyType == SlideStrategyType.SLIDE_STRATEGY_TRACK) {
                    map2.put("slide_distance", Float.valueOf(slideOverInfo.LJI));
                }
                map2.put("slide_type", "special");
                AbstractC21360818br mEventCallBack2 = getMEventCallBack();
                if (mEventCallBack2 != null) {
                    mEventCallBack2.LJI(null, new PointF(slideOverInfo.LIZIZ, slideOverInfo.LIZJ), map, map2, 3);
                }
            }
        } else {
            AbstractC21360818br mEventCallBack3 = getMEventCallBack();
            if (mEventCallBack3 != null) {
                mEventCallBack3.LJFF(new PointF(slideOverInfo.LIZIZ, slideOverInfo.LIZJ), null, null);
            }
        }
        Lazy<SplashMonitorEventManager> lazy = SplashMonitorEventManager.LJ;
        SplashMonitorEventManager splashMonitorEventManagerLIZ = C21331618Tf.LIZ();
        int i2 = (int) (slideOverInfo.LIZLLL - slideOverInfo.LIZIZ);
        int i3 = (int) (slideOverInfo.LJ - slideOverInfo.LIZJ);
        boolean z = slideOverInfo.LIZ;
        int i4 = this.d.LIZ;
        splashMonitorEventManagerLIZ.getClass();
        SplashMonitorEventManager.LJFF(i2, i3, i4, z);
    }

    @Override // X.C21366018ch, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        InterfaceC21372618dl interfaceC21372618dl;
        boolean zOnTouchEvent = true;
        if (motionEvent != null) {
            C21353218ad c21353218ad = this.g;
            if (c21353218ad != null && c21353218ad.LIZ == 0 && (interfaceC21372618dl = this.l) != null && motionEvent.getAction() == 1 && interfaceC21372618dl.LIZ(motionEvent.getX(), motionEvent.getY())) {
                HashMap<String, Object> map = new HashMap<>();
                map.put("click_type", "interact_area");
                AbstractC21360818br mEventCallBack = getMEventCallBack();
                if (mEventCallBack != null) {
                    mEventCallBack.LJI(null, new PointF(motionEvent.getRawX(), motionEvent.getRawY()), null, map, 0);
                }
            }
            InterfaceC21363318cG interfaceC21363318cG = this.k;
            if (interfaceC21363318cG != null) {
                zOnTouchEvent = interfaceC21363318cG.onTouchEvent(motionEvent);
            }
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.opt.OptimizeRenderViewContainer", "com_ss_android_ad_splash_optimize_OptimizeRenderViewContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC21372218dh
    public final void LIZ(float f, float f2) {
        AbstractC21360818br mEventCallBack = getMEventCallBack();
        if (mEventCallBack != null) {
            mEventCallBack.LJI(null, new PointF(f, f2), null, null, 0);
        }
    }

    public ViewTreeObserverOnPreDrawListenerC21365818cf(Context context, C21359518be complianceStyleProvider) {
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(complianceStyleProvider, "complianceStyleProvider");
        new LinkedHashMap();
        super(context, complianceStyleProvider);
        this.d = complianceStyleProvider;
        C18ZN c18zn = complianceStyleProvider.LIZIZ;
        this.o = (int) c18zn.LIZ;
        this.p = (int) c18zn.LIZIZ;
        if (complianceStyleProvider.LIZ == 32) {
            z = true;
        } else {
            z = false;
        }
        this.s = z;
    }

    /* JADX WARN: Type inference failed for: r1v12, types: [X.0wQH] */
    public final boolean LJIIJ(C21353218ad optimizeRenderInfoInfo, boolean z) {
        C21342618Xl c21342618XlLIZ;
        String strLIZ;
        View view;
        int iIntValue;
        Typeface typefaceCreate;
        String str;
        Map mapMapOf;
        Intrinsics.checkNotNullParameter(optimizeRenderInfoInfo, "optimizeRenderInfoInfo");
        if (this.o <= 0 || this.p <= 0) {
            return false;
        }
        this.f4467m = System.currentTimeMillis();
        this.e = z;
        this.g = optimizeRenderInfoInfo;
        this.j = optimizeRenderInfoInfo.LIZIZ;
        this.h = optimizeRenderInfoInfo.LIZLLL;
        this.i = optimizeRenderInfoInfo.LIZJ;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(getViewTreeObserver(), this);
        int i = optimizeRenderInfoInfo.LIZ;
        int i2 = 1;
        if (i != 0) {
            if (i != 1) {
                return false;
            }
            SplashAdLogger.SHOW.i("OptimizeRenderViewContainer", "用lynx渲染");
            C21353318ae c21353318ae = this.i;
            if (c21353318ae == null) {
                return false;
            }
            C21380918f6 c21380918f6 = new C21380918f6(c21353318ae);
            C21353218ad c21353218ad = this.g;
            if (c21353218ad != null && (str = c21353218ad.LJIIJ) != null && str.length() > 0 && (mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("live_text", str))) != null) {
                Map<String, Object> map = c21380918f6.LJFF;
                if (map == null) {
                    HashMap map2 = new HashMap();
                    map2.putAll(mapMapOf);
                    c21380918f6.LJFF = map2;
                } else {
                    ((HashMap) map).putAll(mapMapOf);
                }
            }
            RectF rectF = new RectF(0.0f, 0.0f, this.o, this.p);
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            return c21380918f6.LIZ(context, rectF, new InterfaceC21381318fA() { // from class: X.18cn
                @Override // X.InterfaceC21381318fA
                public final void onReceivedError(int i3, String str2) {
                }

                @Override // X.InterfaceC21381318fA
                public final void onLoadSuccess() {
                    Lazy<SplashMonitorEventManager> lazy = SplashMonitorEventManager.LJ;
                    SplashMonitorEventManager splashMonitorEventManagerLIZ = C21331618Tf.LIZ();
                    ViewTreeObserverOnPreDrawListenerC21365818cf viewTreeObserverOnPreDrawListenerC21365818cf = this.LIZ;
                    long j = viewTreeObserverOnPreDrawListenerC21365818cf.f4467m;
                    int i3 = viewTreeObserverOnPreDrawListenerC21365818cf.d.LIZ;
                    splashMonitorEventManagerLIZ.getClass();
                    SplashMonitorEventManager.LJII(0, j, i3, null, true);
                }

                @Override // X.InterfaceC21381318fA
                public final void onFirstScreen() {
                    Lazy<SplashMonitorEventManager> lazy = SplashMonitorEventManager.LJ;
                    SplashMonitorEventManager splashMonitorEventManagerLIZ = C21331618Tf.LIZ();
                    ViewTreeObserverOnPreDrawListenerC21365818cf viewTreeObserverOnPreDrawListenerC21365818cf = this.LIZ;
                    long j = viewTreeObserverOnPreDrawListenerC21365818cf.f4467m;
                    int i3 = viewTreeObserverOnPreDrawListenerC21365818cf.d.LIZ;
                    splashMonitorEventManagerLIZ.getClass();
                    HashMap map3 = new HashMap();
                    map3.put("status", 1);
                    map3.put("render_type", 0);
                    map3.put("compliance_type", Integer.valueOf(i3));
                    map3.put("form_first_frame", 1);
                    if (j != 0) {
                        map3.put("duration", Integer.valueOf((int) (System.currentTimeMillis() - j)));
                    }
                    SplashMonitorEventManager.LIZ("bdas_lynx_page_load_event", map3);
                }

                @Override // X.InterfaceC21381318fA
                public final void LIZIZ(LynxView rootViewModel) {
                    Intrinsics.checkNotNullParameter(rootViewModel, "rootViewModel");
                    this.LIZ.addView(rootViewModel);
                }

                @Override // X.InterfaceC21381318fA
                public final void onFail(String str2) {
                    SplashAdLogger splashAdLogger = SplashAdLogger.SHOW;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("lynx view load fail, ");
                    sb.append(str2);
                    SplashAdLogger.aLogI$default(splashAdLogger, "OptimizeRenderViewContainer", StringBuilderCache.release(sb), 0L, 4, null);
                    Lazy<SplashMonitorEventManager> lazy = SplashMonitorEventManager.LJ;
                    SplashMonitorEventManager splashMonitorEventManagerLIZ = C21331618Tf.LIZ();
                    ViewTreeObserverOnPreDrawListenerC21365818cf viewTreeObserverOnPreDrawListenerC21365818cf = this.LIZ;
                    long j = viewTreeObserverOnPreDrawListenerC21365818cf.f4467m;
                    int i3 = viewTreeObserverOnPreDrawListenerC21365818cf.d.LIZ;
                    splashMonitorEventManagerLIZ.getClass();
                    SplashMonitorEventManager.LJII(0, j, i3, str2, false);
                }

                @Override // X.InterfaceC21381318fA
                public final void LIZ(int i3, int i4) {
                    HashMap<String, Object> map3 = new HashMap<>();
                    map3.put("click_type", "interact_area");
                    AbstractC21360818br mEventCallBack = this.LIZ.getMEventCallBack();
                    if (mEventCallBack != null) {
                        mEventCallBack.LJI(null, new PointF(i3, i4), null, map3, 0);
                    }
                }
            }, new InterfaceC1095180eUr() { // from class: X.18d0
                @Override // X.InterfaceC1095180eUr
                public final void LIZ() {
                    SplashAdLogger.SHOW.i("SplashAdLynxEventCallback", "sendotherClickEvent");
                    AbstractC21360818br abstractC21360818br = this.LIZ.d.LIZLLL;
                    if (abstractC21360818br != null) {
                        abstractC21360818br.LJFF(new PointF(0.0f, 0.0f), null, null);
                    }
                }

                @Override // X.InterfaceC1095180eUr
                public void onEvent(String event, HashMap<String, Object> map3, HashMap<String, Object> map4) {
                    Intrinsics.checkNotNullParameter(event, "event");
                    SplashAdLogger splashAdLogger = SplashAdLogger.SHOW;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("tag: ");
                    sb.append(this.LIZ.getTag());
                    sb.append(", label: ");
                    sb.append(event);
                    splashAdLogger.i("SplashAdLynxEventCallback", StringBuilderCache.release(sb));
                    AbstractC21360818br abstractC21360818br = this.LIZ.d.LIZLLL;
                    if (abstractC21360818br != null) {
                        abstractC21360818br.LJ(event, map3, map4);
                    }
                }
            });
        }
        AlphaVideoInfo alphaVideoInfo = this.h;
        if (alphaVideoInfo == null || (c21342618XlLIZ = alphaVideoInfo.LIZ()) == null || (strLIZ = c21342618XlLIZ.LIZ()) == null || !new File(strLIZ).exists()) {
            return false;
        }
        SplashAdLogger.SHOW.i("OptimizeRenderViewContainer", "用alpha video渲染");
        AlphaVideoInfo alphaVideoInfo2 = this.h;
        if (alphaVideoInfo2 == null) {
            return false;
        }
        C21410618jt c21410618jt = new C21410618jt(this, new InterfaceC21383018fR() { // from class: X.18cy
            @Override // X.InterfaceC21383018fR
            public final void onStop() {
            }

            @Override // X.InterfaceC21383018fR
            public final void LIZ() {
                Lazy<SplashMonitorEventManager> lazy = SplashMonitorEventManager.LJ;
                SplashMonitorEventManager splashMonitorEventManagerLIZ = C21331618Tf.LIZ();
                ViewTreeObserverOnPreDrawListenerC21365818cf viewTreeObserverOnPreDrawListenerC21365818cf = this.LIZ;
                long j = viewTreeObserverOnPreDrawListenerC21365818cf.f4467m;
                int i3 = viewTreeObserverOnPreDrawListenerC21365818cf.d.LIZ;
                splashMonitorEventManagerLIZ.getClass();
                SplashMonitorEventManager.LJII(1, j, i3, null, true);
            }

            @Override // X.InterfaceC21383018fR
            public final void onFail() {
                SplashAdLogger.aLogE$default(SplashAdLogger.SHOW, "OptimizeRenderViewContainer", "onFail", 0L, 4, null);
                Lazy<SplashMonitorEventManager> lazy = SplashMonitorEventManager.LJ;
                SplashMonitorEventManager splashMonitorEventManagerLIZ = C21331618Tf.LIZ();
                ViewTreeObserverOnPreDrawListenerC21365818cf viewTreeObserverOnPreDrawListenerC21365818cf = this.LIZ;
                long j = viewTreeObserverOnPreDrawListenerC21365818cf.f4467m;
                int i3 = viewTreeObserverOnPreDrawListenerC21365818cf.d.LIZ;
                splashMonitorEventManagerLIZ.getClass();
                SplashMonitorEventManager.LJII(1, j, i3, null, false);
            }

            @Override // X.InterfaceC21383018fR
            public final void LIZIZ() {
                Lazy<SplashMonitorEventManager> lazy = SplashMonitorEventManager.LJ;
                SplashMonitorEventManager splashMonitorEventManagerLIZ = C21331618Tf.LIZ();
                ViewTreeObserverOnPreDrawListenerC21365818cf viewTreeObserverOnPreDrawListenerC21365818cf = this.LIZ;
                long j = viewTreeObserverOnPreDrawListenerC21365818cf.f4467m;
                int i3 = viewTreeObserverOnPreDrawListenerC21365818cf.d.LIZ;
                splashMonitorEventManagerLIZ.getClass();
                HashMap map3 = new HashMap();
                map3.put("status", 1);
                map3.put("render_type", 1);
                map3.put("compliance_type", Integer.valueOf(i3));
                map3.put("onWorkThread", 1);
                if (j != 0) {
                    map3.put("duration", Integer.valueOf((int) (System.currentTimeMillis() - j)));
                }
                SplashMonitorEventManager.LIZ("bdas_lynx_page_load_event", map3);
            }
        });
        C21342618Xl c21342618XlLIZ2 = alphaVideoInfo2.LIZ();
        if (c21342618XlLIZ2 != null) {
            int size = alphaVideoInfo2.LJI.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i3 = 0; i3 < size; i3++) {
                final C21353618ah c21353618ah = alphaVideoInfo2.LJI.get(i3);
                final MaskSrc maskSrc = new MaskSrc();
                int i4 = c21353618ah.LIZ;
                if (i4 == 0 || i4 == i2) {
                    String text = c21353618ah.LIZLLL;
                    Context context2 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "context");
                    float fApplyDimension = TypedValue.applyDimension(2, c21353618ah.LJFF, context2.getResources().getDisplayMetrics());
                    int i5 = c21353618ah.LJI;
                    String textColor = c21353618ah.LJ;
                    int iLIZLLL = C0X7D.LIZLLL(c21353618ah.LJII, this);
                    int iLIZLLL2 = C0X7D.LIZLLL(c21353618ah.LJIIIIZZ, this);
                    Function3<Integer, Integer, Float, Shader> function3 = new Function3<Integer, Integer, Float, Shader>() { // from class: com.ss.android.ad.splash.optimize.OptimizeRenderViewContainer$loadAlphaVideo$2$1$result$1$1$bitmap$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Shader invoke(Integer num, Integer num2, Float f) {
                            Object objCreateFailure;
                            int iIntValue2 = num.intValue();
                            int iIntValue3 = num2.intValue();
                            float fFloatValue = f.floatValue();
                            if ((!c21353618ah.LJIIIZ.isEmpty()) && c21353618ah.LJIIIZ.size() == 2) {
                                List<String> list = c21353618ah.LJIIIZ;
                                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                                Iterator<T> it = list.iterator();
                                while (it.hasNext()) {
                                    try {
                                        objCreateFailure = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor((String) it.next()));
                                        Result.m1866constructorimpl(objCreateFailure);
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.s.a.ad.spl.opt.OptimizeRenderViewContainer$loadAlphaVideo$2$1$result$1$1$bitmap$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                                        objCreateFailure = ResultKt.createFailure(th);
                                        Result.m1866constructorimpl(objCreateFailure);
                                    }
                                    if (Result.m1872isFailureimpl(objCreateFailure)) {
                                        objCreateFailure = -1;
                                    }
                                    arrayList2.add(Integer.valueOf(((Number) objCreateFailure).intValue()));
                                }
                                return new LinearGradient(0.0f, 0.0f, iIntValue2, iIntValue3, new int[]{((Number) arrayList2.get(0)).intValue(), -1, ((Number) arrayList2.get(1)).intValue()}, new float[]{fFloatValue, 0.5f, 1.0f - fFloatValue}, Shader.TileMode.CLAMP);
                            }
                            return null;
                        }
                    };
                    Intrinsics.checkNotNullParameter(text, "text");
                    Intrinsics.checkNotNullParameter(textColor, "textColor");
                    Bitmap bitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(iLIZLLL, iLIZLLL2, Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(bitmap);
                    TextPaint textPaint = new TextPaint();
                    Integer numLJIIJ = C0X7D.LJIIJ(textColor);
                    if (numLJIIJ != null) {
                        iIntValue = numLJIIJ.intValue();
                    } else {
                        iIntValue = -1;
                    }
                    textPaint.setColor(iIntValue);
                    textPaint.setTextSize(fApplyDimension);
                    textPaint.setAntiAlias(true);
                    if (1 <= i5 && i5 < 1001) {
                        if (Build.VERSION.SDK_INT >= 28) {
                            typefaceCreate = Typeface.create(Typeface.DEFAULT, i5, false);
                        } else if (i5 > 500) {
                            typefaceCreate = Typeface.DEFAULT_BOLD;
                        } else {
                            typefaceCreate = Typeface.DEFAULT;
                        }
                        textPaint.setTypeface(typefaceCreate);
                    }
                    float fMeasureText = textPaint.measureText(text);
                    float fDescent = textPaint.descent() - textPaint.ascent();
                    float f = iLIZLLL;
                    float f2 = f - fMeasureText;
                    Shader shader = (Shader) function3.invoke(Integer.valueOf(iLIZLLL), Integer.valueOf(iLIZLLL2), Float.valueOf((f2 / f) / 2.0f));
                    if (shader != null) {
                        textPaint.setShader(shader);
                    }
                    float f3 = 2;
                    float fAscent = ((iLIZLLL2 - fDescent) / f3) - textPaint.ascent();
                    canvas.drawColor(0);
                    canvas.drawText(text, f2 / f3, fAscent, textPaint);
                    Intrinsics.checkNotNullExpressionValue(bitmap, "bitmap");
                    maskSrc.setName(c21353618ah.LIZJ);
                    maskSrc.setBitmap(bitmap);
                    i2 = 1;
                    maskSrc.setType(1);
                    if (c21353618ah.LIZIZ == 1) {
                        final ?? r1 = new InterfaceC21372318di() { // from class: X.0wQH
                            public final FloatBuffer LIZ;
                            public final short[] LIZIZ;
                            public final ShortBuffer LIZJ;
                            public final FloatBuffer LIZLLL;
                            public final String LJ;
                            public final String LJFF;
                            public int LJI;
                            public int LJII;
                            public int LJIIIIZZ;
                            public final int[] LJIIIZ;
                            public final int[] LJIIJ;
                            public final int LJIIJJI;
                            public final int LJIIL;

                            @Override // X.InterfaceC21372318di
                            public final void release() {
                                int i6 = this.LJIIJ[0];
                                if (i6 != 0) {
                                    GLES20.glDeleteTextures(1, new int[]{i6}, 0);
                                }
                                int i7 = this.LJIIIZ[0];
                                if (i7 != 0) {
                                    GLES20.glDeleteFramebuffers(1, new int[]{i7}, 0);
                                }
                            }

                            {
                                FloatBuffer floatBufferAsFloatBuffer = ByteBuffer.allocateDirect(48).order(ByteOrder.nativeOrder()).asFloatBuffer();
                                floatBufferAsFloatBuffer.put(new float[]{-1.0f, 1.0f, 0.0f, -1.0f, -1.0f, 0.0f, 1.0f, -1.0f, 0.0f, 1.0f, 1.0f, 0.0f});
                                floatBufferAsFloatBuffer.position(0);
                                this.LIZ = floatBufferAsFloatBuffer;
                                short[] sArr = {0, 1, 2, 0, 2, 3};
                                this.LIZIZ = sArr;
                                ShortBuffer shortBufferAsShortBuffer = ByteBuffer.allocateDirect(12).order(ByteOrder.nativeOrder()).asShortBuffer();
                                shortBufferAsShortBuffer.put(sArr);
                                shortBufferAsShortBuffer.position(0);
                                this.LIZJ = shortBufferAsShortBuffer;
                                FloatBuffer floatBufferAsFloatBuffer2 = ByteBuffer.allocateDirect(32).order(ByteOrder.nativeOrder()).asFloatBuffer();
                                floatBufferAsFloatBuffer2.put(new float[]{-0.0f, 1.0f, -0.0f, -0.0f, 1.0f, -0.0f, 1.0f, 1.0f});
                                floatBufferAsFloatBuffer2.position(0);
                                this.LIZLLL = floatBufferAsFloatBuffer2;
                                this.LJ = "precision mediump float;attribute vec4 inputTextureCoordinate;varying vec2 textureCoordinate;attribute vec4 vPosition;void main() {gl_Position = vPosition;textureCoordinate = inputTextureCoordinate.xy;}";
                                this.LJFF = "precision mediump float;varying vec2 textureCoordinate;uniform sampler2D inputImageTexture;uniform float iFrame;void main() {float percent = 0.0;if(iFrame < 94.0) {if(iFrame < 79.0) {percent = 1.0;} else {percent = 1.0 - (iFrame - 79.0) / 15.0;}vec2 uv = textureCoordinate;float delta = 0.0;float pi = 3.1415926;delta = sin(uv.x * pi * 2.0 + iFrame * 0.1) * 0.2 * percent;uv.y += delta;gl_FragColor = texture2D(inputImageTexture, uv);} else {gl_FragColor = texture2D(inputImageTexture, textureCoordinate);}}";
                                this.LJIIIZ = new int[1];
                                this.LJIIJ = new int[1];
                                this.LJIIJJI = 12;
                                this.LJIIL = 8;
                            }

                            @Override // X.InterfaceC21372318di
                            public final int LIZ(int i6, int i7) {
                                GLES20.glBindFramebuffer(36160, this.LJIIJ[0]);
                                GLES20.glClearColor(1.0f, 1.0f, 1.0f, 1.0f);
                                GLES20.glClear(16640);
                                GLES20.glUseProgram(this.LJI);
                                int iGlGetAttribLocation = GLES20.glGetAttribLocation(this.LJI, "vPosition");
                                GLES20.glEnableVertexAttribArray(iGlGetAttribLocation);
                                GLES20.glUniform1f(GLES20.glGetUniformLocation(this.LJI, "iFrame"), i7);
                                GLES20.glVertexAttribPointer(iGlGetAttribLocation, 3, 5126, false, this.LJIIJJI, (Buffer) this.LIZ);
                                GLES20.glActiveTexture(33984);
                                GLES20.glBindTexture(3553, i6);
                                int iGlGetAttribLocation2 = GLES20.glGetAttribLocation(this.LJI, "inputTextureCoordinate");
                                GLES20.glEnableVertexAttribArray(iGlGetAttribLocation2);
                                GLES20.glVertexAttribPointer(iGlGetAttribLocation2, 2, 5126, false, this.LJIIL, (Buffer) this.LIZLLL);
                                GLES20.glDrawElements(5, this.LIZIZ.length, 5123, this.LIZJ);
                                GLES20.glDisableVertexAttribArray(iGlGetAttribLocation);
                                GLES20.glDisableVertexAttribArray(iGlGetAttribLocation2);
                                GLES20.glBindFramebuffer(36160, 0);
                                return this.LJIIIZ[0];
                            }

                            @Override // X.InterfaceC21372318di
                            public final boolean init(int i6, int i7) {
                                GLES20.glGenTextures(1, this.LJIIIZ, 0);
                                GLES20.glGenFramebuffers(1, this.LJIIJ, 0);
                                GLES20.glBindTexture(3553, this.LJIIIZ[0]);
                                GLES20.glTexImage2D(3553, 0, 6408, i6, i7, 0, 6408, 5121, null);
                                GLES20.glTexParameterf(3553, 10241, 9729.0f);
                                GLES20.glTexParameterf(3553, 10240, 9729.0f);
                                GLES20.glTexParameteri(3553, 10242, 33071);
                                GLES20.glTexParameteri(3553, 10243, 33071);
                                GLES20.glBindFramebuffer(36160, this.LJIIJ[0]);
                                GLES20.glFramebufferTexture2D(36160, 36064, 3553, this.LJIIIZ[0], 0);
                                if (GLES20.glCheckFramebufferStatus(36160) != 36053) {
                                    return false;
                                }
                                GLES20.glBindTexture(3553, 0);
                                GLES20.glBindFramebuffer(36160, 0);
                                this.LJII = C1784250wQG.LIZ(35633, this.LJ);
                                this.LJIIIIZZ = C1784250wQG.LIZ(35632, this.LJFF);
                                int iGlCreateProgram = GLES20.glCreateProgram();
                                GLES20.glAttachShader(iGlCreateProgram, this.LJII);
                                GLES20.glAttachShader(iGlCreateProgram, this.LJIIIIZZ);
                                GLES20.glLinkProgram(iGlCreateProgram);
                                this.LJI = iGlCreateProgram;
                                int[] iArr = new int[1];
                                GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
                                if (iArr[0] == 1) {
                                    return true;
                                }
                                SplashAdLogger.aLogE$default(SplashAdLogger.SHOW, "OptimizeSlideMaskRender", GLES20.glGetProgramInfoLog(this.LJI), 0L, 4, null);
                                GLES20.glDeleteProgram(this.LJI);
                                this.LJI = 0;
                                return false;
                            }
                        };
                        maskSrc.setMaskDrawCallback(new MaskCustomDrawCallback() { // from class: X.18db
                            public boolean LIZ;

                            @Override // com.ss.android.ugc.aweme.live.alphaplayer.model.MaskCustomDrawCallback
                            public final void release() {
                                r1.release();
                            }

                            @Override // com.ss.android.ugc.aweme.live.alphaplayer.model.MaskCustomDrawCallback
                            public final void init() {
                                InterfaceC21372318di interfaceC21372318di = r1;
                                ViewTreeObserverOnPreDrawListenerC21365818cf viewTreeObserverOnPreDrawListenerC21365818cf = this;
                                this.LIZ = interfaceC21372318di.init(viewTreeObserverOnPreDrawListenerC21365818cf.o, viewTreeObserverOnPreDrawListenerC21365818cf.p);
                            }

                            @Override // com.ss.android.ugc.aweme.live.alphaplayer.model.MaskCustomDrawCallback
                            public final int draw(String maskName, int i6, int i7, int i8) {
                                Intrinsics.checkNotNullParameter(maskName, "maskName");
                                if (this.LIZ) {
                                    return r1.LIZ(i6, i7);
                                }
                                return i6;
                            }
                        });
                    }
                }
                arrayList.add(maskSrc);
            }
            if (!c21410618jt.LIZ(c21342618XlLIZ2, arrayList, this.s)) {
                SplashAdLogger.aLogE$default(SplashAdLogger.SHOW, "OptimizeRenderViewContainer", "alpha video attachView fail", 0L, 4, null);
                C2354571GzU c2354571GzU = c21410618jt.LIZJ;
                if (c2354571GzU != null) {
                    c2354571GzU.release();
                    return false;
                }
                return false;
            }
        }
        C2354571GzU c2354571GzU2 = c21410618jt.LIZJ;
        if (c2354571GzU2 != null) {
            view = c2354571GzU2.getView();
        } else {
            view = null;
        }
        this.n = view;
        this.f = c21410618jt;
        return true;
    }
}
