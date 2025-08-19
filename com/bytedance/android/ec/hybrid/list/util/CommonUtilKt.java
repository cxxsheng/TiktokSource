package com.bytedance.android.ec.hybrid.list.util;

import X.C404990Fna;
import X.C591900N3h;
import X.C591920N3j;
import X.C591960N3n;
import X.InterfaceC589760Mxv;
import android.content.Context;
import android.graphics.Rect;
import android.net.Uri;
import android.util.TypedValue;
import android.view.Choreographer;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostService;
import com.bytedance.android.ec.hybrid.list.view.ECHybridRecyclerView;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.behavior.Behavior;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class CommonUtilKt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(166));

    /* JADX WARN: Type inference failed for: r0v11, types: [X.0N3j] */
    public static final C591920N3j LIZIZ() {
        InterfaceC589760Mxv iHybridHostAppInfo;
        Context applicationContext;
        Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
        Method method;
        C591900N3h c591900N3h = C591900N3h.LIZ;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (iHybridHostAppInfo = iHybridHostServiceObtainECHostService.getIHybridHostAppInfo()) != null && (applicationContext = iHybridHostAppInfo.getApplicationContext()) != null) {
            AtomicInteger atomicInteger = C591900N3h.LIZJ;
            if (atomicInteger.get() == 0) {
                synchronized (c591900N3h) {
                    if (atomicInteger.get() != 1 && atomicInteger.get() != 2) {
                        if (!C591900N3h.LIZ(applicationContext)) {
                            atomicInteger.set(2);
                            Lazy lazy = ECMallLogUtil.LIZ;
                            ECMallLogUtil.LIZIZ(C591900N3h.LIZIZ, "initAnimaXInstance fail, es version not support");
                        } else {
                            try {
                                Method method2 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.lynx.animax.util.LynxAnimaX").getMethod("inst", new Class[0]);
                                if (method2 != null) {
                                    objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method2, null, new Object[0]);
                                } else {
                                    objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = null;
                                }
                                C591900N3h.LIZLLL = objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
                                if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke == null) {
                                    method = null;
                                } else {
                                    method = objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke.getClass().getMethod("createUI", LynxContext.class);
                                }
                                C591900N3h.LJ = method;
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.e.hy.car.uti.ecl2", "inref9", "java/lang/Exception", ProfileManager.VERSION);
                                Lazy lazy2 = ECMallLogUtil.LIZ;
                                C591960N3n c591960N3n = C591900N3h.LIZIZ;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("initAnimaXInstance fail, e: ");
                                sb.append(e.getMessage());
                                ECMallLogUtil.LIZIZ(c591960N3n, StringBuilderCache.release(sb));
                            }
                            if (C591900N3h.LIZLLL != null && C591900N3h.LJ != null) {
                                C591900N3h.LIZJ.set(1);
                                Lazy lazy3 = ECMallLogUtil.LIZ;
                                ECMallLogUtil.LIZLLL(C591900N3h.LIZIZ, "initAnimaXInstance success");
                            } else {
                                C591900N3h.LIZJ.set(2);
                                Lazy lazy4 = ECMallLogUtil.LIZ;
                                C591960N3n c591960N3n2 = C591900N3h.LIZIZ;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("initAnimaXInstance fail, sAnimaXInstance: ");
                                sb2.append(C591900N3h.LIZLLL);
                                sb2.append(", sCreateUIMethod: ");
                                sb2.append(C591900N3h.LJ);
                                ECMallLogUtil.LIZLLL(c591960N3n2, StringBuilderCache.release(sb2));
                            }
                        }
                    }
                }
            }
            if (C591900N3h.LIZJ.get() == 1) {
                try {
                    return new Behavior() { // from class: X.0N3j
                        @Override // com.lynx.tasm.behavior.Behavior
                        public final LynxUI<?> createUI(LynxContext context) {
                            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke2;
                            Method method3;
                            Intrinsics.checkNotNullParameter(context, "context");
                            LynxUI<?> lynxUI = null;
                            try {
                                Object obj = C591900N3h.LIZLLL;
                                if (obj != null && (method3 = obj.getClass().getMethod("init", new Class[0])) != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method3, C591900N3h.LIZLLL, new Object[0]);
                                }
                                Method method4 = C591900N3h.LJ;
                                if (method4 == null || (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method4, C591900N3h.LIZLLL, new Object[]{context})) == null || !(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke2 instanceof LynxUI) || (lynxUI = (LynxUI) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke2) == null) {
                                    Lazy lazy5 = ECMallLogUtil.LIZ;
                                    ECMallLogUtil.LIZLLL(C591900N3h.LIZIZ, "createAnimaXUI fail. createUI back with null");
                                    return lynxUI;
                                }
                            } catch (Exception e2) {
                                CatcherTrace.reportThrowable(e2, "c.b.a.e.hy.car.uti.ecl2", "cani5xui", "java/lang/Exception", ProfileManager.VERSION);
                                Lazy lazy6 = ECMallLogUtil.LIZ;
                                C591960N3n c591960N3n3 = C591900N3h.LIZIZ;
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("createAnimaXUI fail. e: ");
                                sb3.append(e2.getMessage());
                                ECMallLogUtil.LIZIZ(c591960N3n3, StringBuilderCache.release(sb3));
                            }
                            return lynxUI;
                        }
                    };
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.a.e.hy.car.uti.ecl2", "ani5xbeh", "java/lang/Exception", ProfileManager.VERSION);
                    Lazy lazy5 = ECMallLogUtil.LIZ;
                    ECMallLogUtil.LIZIZ(C591900N3h.LIZIZ, "mapLottieToAnimaX fail. e: " + e2.getMessage());
                    return null;
                }
            }
            Lazy lazy6 = ECMallLogUtil.LIZ;
            ECMallLogUtil.LIZLLL(C591900N3h.LIZIZ, "mapLottieToAnimaX fail, init not success");
        }
        return null;
    }

    public static final void postFrameCallbackCompat(final Function0<Unit> runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        Choreographer.getInstance().postFrameCallback(new Choreographer.FrameCallback() { // from class: X.0N3i
            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j) {
                runnable.invoke();
            }
        });
    }

    public static final C404990Fna LIZJ(View view) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        Intrinsics.checkNotNullParameter(view, "<this>");
        Rect rect = new Rect();
        if (view.getLocalVisibleRect(rect)) {
            double height = view.getHeight();
            double width = view.getWidth();
            double d = rect.left;
            double d2 = rect.top;
            double d3 = rect.right;
            double d4 = rect.bottom;
            double d5 = ((d3 - d) * (d4 - d2)) / (width * height);
            if (d > 0.0d) {
                z = true;
            } else {
                z = false;
            }
            if (d3 < width) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (d2 > 0.0d) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (d4 < height) {
                z4 = true;
            } else {
                z4 = false;
            }
            return new C404990Fna(d5, z, z2, z3, z4);
        }
        return new C404990Fna(0.0d, false, false, false, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0130 A[LOOP:1: B:64:0x012a->B:66:0x0130, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0065 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.List<java.lang.Object> behaviorBySchema(java.lang.String r16) {
        /*
            Method dump skipped, instructions count: 348
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.hybrid.list.util.CommonUtilKt.behaviorBySchema(java.lang.String):java.util.List");
    }

    public static final int dp2Px(Context context, float f) {
        Intrinsics.checkNotNullParameter(context, "context");
        return (int) TypedValue.applyDimension(1, f, context.getResources().getDisplayMetrics());
    }

    public static final boolean LIZ(String str, String str2) {
        try {
            return Intrinsics.areEqual(Uri.parse(str).getQueryParameter(str2), ProfileManager.VERSION);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.hy.lis.uti.com112", "chp", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return false;
        }
    }

    public static final C404990Fna LIZLLL(View view, ECHybridRecyclerView recyclerView) {
        boolean z;
        boolean z2;
        double d;
        double d2;
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        float y = view.getY();
        int measuredHeight = view.getMeasuredHeight();
        int measuredHeight2 = recyclerView.getMeasuredHeight();
        if (y < 0.0f) {
            z = true;
        } else {
            z = false;
        }
        float f = measuredHeight + y;
        float f2 = measuredHeight2;
        if (f > f2) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z) {
            d2 = f;
        } else if (z2) {
            d2 = f2 - y;
        } else {
            d = 1.0d;
            return new C404990Fna(d, false, false, z, z2);
        }
        d = d2 / measuredHeight;
        return new C404990Fna(d, false, false, z, z2);
    }

    public static final void LJFF(final String str, final boolean z) {
        if (((Boolean) LIZ.getValue()).booleanValue()) {
            return;
        }
        ECHybrid.INSTANCE.getClass();
        ECHybrid.LIZIZ().submit(new Runnable() { // from class: X.0MwC
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                C0N50 iHybridHostEventService;
                String schema = str;
                Intrinsics.checkNotNullParameter(schema, "schema");
                String path = null;
                try {
                    Uri uri = Uri.parse(schema);
                    if (uri != null) {
                        String queryParameter = uri.getQueryParameter("surl");
                        if (queryParameter == null) {
                            queryParameter = uri.getQueryParameter("url");
                        }
                        Uri uri2 = Uri.parse(queryParameter);
                        if (uri2 != null) {
                            path = uri2.getPath();
                        }
                    } else {
                        Result.m1866constructorimpl(null);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.e.hy.car.uti.uri3", "getUrlPathFromSchema", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
                if (iHybridHostServiceObtainECHostService != null && (iHybridHostEventService = iHybridHostServiceObtainECHostService.getIHybridHostEventService()) != null) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.putOpt("result", Integer.valueOf(z ? 1 : 0));
                    jSONObject.putOpt("schema", path);
                    iHybridHostEventService.logV3("mall_image_behavior_monitor", jSONObject);
                }
            }
        });
    }

    public static final Object LJ(Object obj, String key, Map map) {
        Object obj2;
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(obj, "default");
        if (map.containsKey(key) && (obj2 = map.get(key)) != null) {
            return obj2;
        }
        return obj;
    }
}
