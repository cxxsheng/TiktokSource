package X;

import Y.ARunnableS380S0100000_44;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.sdk.utils.ExtensionsKt;
import com.bytedance.android.ad.sheo.CustomViewProvider;
import com.bytedance.android.ad.sheo.JSBHandler;
import com.bytedance.android.ad.sheo.JSBResult;
import com.bytedance.android.ad.sheo.SHCreateDSLViewCallback;
import com.bytedance.android.ad.sheo.SHEngineBuilder;
import com.bytedance.android.ad.sheo.SheoSDK;
import com.bytedance.android.ad.sheo.api.ISHEngine;
import com.bytedance.android.ad.sheo.model.ExtraParams;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ad.splash.core.anim.WaveDrawable;
import com.ss.android.ad.splash.utils.SplashAdLogger;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.18bV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21358618bV extends AbstractC21357618bL {
    public PthreadTimer i;
    public boolean j;
    public boolean k;
    public long l;

    private final JSBHandler getBridgeHandler() {
        return new JSBHandler() { // from class: X.18bO
            @Override // com.bytedance.android.ad.sheo.JSBHandler
            public final void handleJSB(String name, JSONObject jSONObject, JSBResult callback) {
                JSONObject jSONObjectOptJSONObject;
                int i;
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (Intrinsics.areEqual(name, "splash.click")) {
                    JSONObject jSONObjectOptJSONObject2 = null;
                    if (jSONObject != null) {
                        jSONObjectOptJSONObject = jSONObject.optJSONObject(MiPushMessage.KEY_EXTRA);
                    } else {
                        jSONObjectOptJSONObject = null;
                    }
                    HashMap<String, Object> extraMap = C21342318Xi.LJI(jSONObjectOptJSONObject);
                    Intrinsics.checkNotNullExpressionValue(extraMap, "extraMap");
                    C21356718bC mCommonRenderArea = this.LIZ.getMCommonRenderArea();
                    if (mCommonRenderArea != null) {
                        i = mCommonRenderArea.LIZ;
                    } else {
                        i = 0;
                    }
                    extraMap.put("compliance_type", Integer.valueOf(i));
                    if (jSONObject != null) {
                        jSONObjectOptJSONObject2 = jSONObject.optJSONObject("ad_extra_data");
                    }
                    AbstractC21360818br abstractC21360818br = this.LIZ.getComplianceStyleProviderWrapper().LIZLLL;
                    if (abstractC21360818br != null) {
                        abstractC21360818br.LJI(null, new PointF(0.0f, 0.0f), extraMap, C21342318Xi.LJI(jSONObjectOptJSONObject2), 0);
                    }
                    callback.onResult(new JSONObject());
                }
            }
        };
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        PthreadTimer pthreadTimer = this.i;
        if (pthreadTimer != null) {
            pthreadTimer.cancel();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILIIL(java.lang.String r5) {
        /*
            r4 = this;
            com.ss.android.ad.splash.utils.SplashAdLogger r3 = com.ss.android.ad.splash.utils.SplashAdLogger.SHOW
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "sheo触发降级,reason: "
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r2 = "AbsCommonRenderView"
            r3.i(r2, r0)
            r0 = 1
            r4.setMIsDowngrade(r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(r4)
            X.18be r0 = r4.getComplianceStyleProviderWrapper()
            X.18Za r1 = r0.LJ
            if (r1 == 0) goto L30
            android.view.View r1 = (android.view.View) r1
            r0 = -1
            r4.addView(r1, r0, r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 != 0) goto L35
        L30:
            java.lang.String r0 = "sheo缺少降级配置"
            r3.w(r2, r0)
        L35:
            X.18bC r3 = r4.getMCommonRenderArea()
            r2 = 0
            long r0 = r4.l
            X.AbstractC21357618bL.LJIIJJI(r3, r2, r0, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21358618bV.LJIILIIL(java.lang.String):void");
    }

    @Override // X.AbstractC21357618bL, X.C21366018ch, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.com.sheo.CommonRenderSheoView", "com_ss_android_ad_splash_common_sheo_CommonRenderSheoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.AbstractC21357618bL
    public final boolean LJIIJ(final C21356718bC commonRenderArea) throws JSONException {
        boolean z;
        int i;
        Intrinsics.checkNotNullParameter(commonRenderArea, "commonRenderArea");
        SplashAdLogger splashAdLogger = SplashAdLogger.SHOW;
        SplashAdLogger.aLogI$default(splashAdLogger, "AbsCommonRenderView", "通用链路开始加载Sheo样式", 0L, 4, null);
        setMCommonRenderArea(commonRenderArea);
        this.l = System.currentTimeMillis();
        String str = commonRenderArea.LIZLLL;
        if (str.length() == 0) {
            LJIIL(commonRenderArea, "renderData为空");
            return false;
        }
        JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("component_data");
        if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.length() != 0) {
            String strOptString = jSONObjectOptJSONObject.optString("url");
            if (strOptString != null && strOptString.length() != 0) {
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("data");
                if (jSONObjectOptJSONObject2 == null) {
                    LJIIL(commonRenderArea, "adData为空");
                    return false;
                }
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "context");
                C21356818bD c21356818bD = new C21356818bD(context, this, this.f);
                this.e = c21356818bD;
                c21356818bD.LIZ(this, getMStyleConfig());
                float fLIZLLL = C2198208cb.LIZLLL(getComplianceStyleProviderWrapper().LIZIZ.LIZ, getContext());
                float fLIZLLL2 = C2198208cb.LIZLLL(getComplianceStyleProviderWrapper().LIZIZ.LIZIZ, getContext());
                if (commonRenderArea.LJFF == 1) {
                    z = true;
                } else {
                    z = false;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("子线程加载gecko资源:");
                sb.append(z);
                SplashAdLogger.aLogI$default(splashAdLogger, "AbsCommonRenderView", StringBuilderCache.release(sb), 0L, 4, null);
                SheoSDK.INSTANCE.ensureInit();
                Context context2 = getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "context");
                SHEngineBuilder sHEngineBuilder = new SHEngineBuilder(context2);
                sHEngineBuilder.jsbHandler(getBridgeHandler());
                sHEngineBuilder.size(fLIZLLL, fLIZLLL2, 1, 1);
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject2);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "adData.toString()");
                sHEngineBuilder.componentData(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                sHEngineBuilder.parseTemplateInIOThread(false);
                sHEngineBuilder.loadGeckoInIOThread(z);
                List<C780050Uc4> list = commonRenderArea.LJII;
                boolean z2 = commonRenderArea.LJIIIIZZ;
                JSONObject jSONObject = new JSONObject();
                float fLIZLLL3 = C2198208cb.LIZLLL(getComplianceStyleProviderWrapper().LIZIZ.LJFF, getContext());
                if (C18WZ.LJIJ == 0) {
                    i = 1;
                } else {
                    i = 0;
                }
                jSONObject.put("is_hot_launch", i);
                jSONObject.put("os", 1);
                jSONObject.put("containerInitTime", this.l);
                jSONObject.put("is_live", z2);
                jSONObject.put("container_width", Float.valueOf(fLIZLLL));
                jSONObject.put("container_height", Float.valueOf(fLIZLLL2));
                jSONObject.put("is_banner", getComplianceStyleProviderWrapper().LIZIZ.LJ ? 1 : 0);
                jSONObject.put("banner_height", Float.valueOf(fLIZLLL3));
                JSONArray jSONArray = new JSONArray();
                if (list != null) {
                    for (C780050Uc4 c780050Uc4 : list) {
                        String strLJIILJJIL = C21342318Xi.LJIILJJIL(c780050Uc4.LIZIZ);
                        if (strLJIILJJIL != null && new File(strLJIILJJIL).exists()) {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("uri", c780050Uc4.LIZIZ);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("file://");
                            sb2.append(strLJIILJJIL);
                            jSONObject2.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, StringBuilderCache.release(sb2));
                            jSONArray.put(jSONObject2);
                        }
                    }
                }
                jSONObject.put("preload_resource", jSONArray);
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "getSheoGlobalProps(\n    …             ).toString()");
                sHEngineBuilder.globalProps(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2);
                sHEngineBuilder.extraConfig(new ExtraParams(true));
                final Context context3 = getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "context");
                sHEngineBuilder.setCustomViewProvider(new CustomViewProvider(context3) { // from class: X.0X79
                    public final Context LIZ;

                    {
                        Intrinsics.checkNotNullParameter(context3, "context");
                        this.LIZ = context3;
                    }

                    @Override // com.bytedance.android.ad.sheo.CustomViewProvider
                    public final View provideView(String viewType, String extra) {
                        Intrinsics.checkNotNullParameter(viewType, "viewType");
                        Intrinsics.checkNotNullParameter(extra, "extra");
                        if (Intrinsics.areEqual(viewType, "splash.breathView")) {
                            try {
                                C0X7A extraData = (C0X7A) new Gson().fromJson(extra, C0X7A.class);
                                Context context4 = this.LIZ;
                                Intrinsics.checkNotNullExpressionValue(extraData, "extraData");
                                return new C0X78(context4, extraData);
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.com.sheo.SplashSheoCustomViewProvider", "provideView", "java/lang/Exception", ProfileManager.VERSION);
                                SplashAdLogger.aLogE$default(SplashAdLogger.DEFAULT, "SplashSheoCustomViewProvider", "extra解析失败", 0L, 4, null);
                                return null;
                            }
                        }
                        return null;
                    }

                    @Override // com.bytedance.android.ad.sheo.CustomViewProvider
                    public final void onViewCreated(View view, String viewType, int i2, int i3) {
                        int iLIZIZ;
                        int iLJ;
                        int iLIZLLL;
                        int iLIZ;
                        Intrinsics.checkNotNullParameter(view, "view");
                        Intrinsics.checkNotNullParameter(viewType, "viewType");
                        if (Intrinsics.areEqual(viewType, "splash.breathView")) {
                            C0X78 c0x78 = (C0X78) view;
                            int iLJ2 = c0x78.a.LJ();
                            for (int i4 = 0; i4 < iLJ2; i4++) {
                                WaveDrawable waveDrawable = new WaveDrawable();
                                String strLIZ = c0x78.a.LIZ();
                                if (strLIZ != null && strLIZ.length() != 0) {
                                    if (strLIZ.length() == 9) {
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append('#');
                                        String strSubstring = strLIZ.substring(7);
                                        Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String).substring(startIndex)");
                                        sb3.append(strSubstring);
                                        String strSubstring2 = strLIZ.substring(1, 7);
                                        Intrinsics.checkNotNullExpressionValue(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                                        sb3.append(strSubstring2);
                                        strLIZ = StringBuilderCache.release(sb3);
                                    }
                                    waveDrawable.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strLIZ));
                                } else {
                                    waveDrawable.LIZ(-1);
                                }
                                C0X7B c0x7bLIZLLL = c0x78.a.LIZLLL();
                                if (c0x7bLIZLLL != null) {
                                    iLIZIZ = c0x7bLIZLLL.LIZIZ();
                                } else {
                                    iLIZIZ = 0;
                                }
                                float fLIZLLL4 = C0X7D.LIZLLL(iLIZIZ, c0x78);
                                C0X7B c0x7bLIZLLL2 = c0x78.a.LIZLLL();
                                if (c0x7bLIZLLL2 != null) {
                                    iLJ = c0x7bLIZLLL2.LJ();
                                } else {
                                    iLJ = 0;
                                }
                                float fLIZLLL5 = C0X7D.LIZLLL(iLJ, c0x78);
                                C0X7B c0x7bLIZLLL3 = c0x78.a.LIZLLL();
                                if (c0x7bLIZLLL3 != null) {
                                    iLIZLLL = c0x7bLIZLLL3.LIZLLL();
                                } else {
                                    iLIZLLL = 0;
                                }
                                float fLIZLLL6 = C0X7D.LIZLLL(iLIZLLL, c0x78);
                                C0X7B c0x7bLIZLLL4 = c0x78.a.LIZLLL();
                                if (c0x7bLIZLLL4 != null) {
                                    iLIZ = c0x7bLIZLLL4.LIZ();
                                } else {
                                    iLIZ = 0;
                                }
                                float f = i2;
                                float f2 = i3;
                                waveDrawable.LIZIZ(new RectF(fLIZLLL4, fLIZLLL5, f - fLIZLLL6, f2 - C0X7D.LIZLLL(iLIZ, c0x78)), new RectF(0.0f, 0.0f, f, f2));
                                waveDrawable.i = c0x78.a.LIZIZ() + (c0x78.a.LJFF() * i4);
                                waveDrawable.k = c0x78.a.LIZJ() / 2000.0f;
                                waveDrawable.setCallback(c0x78);
                                ((ArrayList) c0x78.b).add(waveDrawable);
                            }
                            Iterator it = ((ArrayList) c0x78.b).iterator();
                            while (it.hasNext()) {
                                ((WaveDrawable) it.next()).start();
                            }
                            SplashAdLogger.aLogD$default(SplashAdLogger.SHOW, "SplashSheoCustomViewProvider", "sheo注入波纹View创建成功", 0L, 4, null);
                        }
                    }
                });
                ISHEngine iSHEngineBuild = sHEngineBuilder.build();
                if (iSHEngineBuild == null) {
                    LJIIL(commonRenderArea, "SheoEngine构建失败");
                    return false;
                }
                long j = commonRenderArea.LIZJ;
                if (this.i == null) {
                    this.i = new PthreadTimer("CommonRenderSheoView");
                }
                PthreadTimer pthreadTimer = this.i;
                if (pthreadTimer != null) {
                    pthreadTimer.schedule(new TransmitTimerTask() { // from class: X.18bZ
                        public CallbackRunnable _d_p;

                        @Override // java.util.TimerTask, java.lang.Runnable
                        public final void run() {
                            try {
                                StackCarrier.replay(this);
                                if (!this.b.getMIsFirstScreenSuccess()) {
                                    C21358618bV c21358618bV = this.b;
                                    if (!c21358618bV.k) {
                                        c21358618bV.j = true;
                                        ExtensionsKt.runOnUiThread(new ARunnableS380S0100000_44(c21358618bV, 89));
                                    }
                                }
                            } finally {
                                StackCarrier.restore(this);
                            }
                        }
                    }, j);
                }
                SplashAdLogger.aLogI$default(SplashAdLogger.SHOW, "AbsCommonRenderView", "sheo开始渲染", 0L, 4, null);
                iSHEngineBuild.createDSLViewWithTemplateUrl(strOptString, new SHCreateDSLViewCallback() { // from class: X.18bX
                    @Override // com.bytedance.android.ad.sheo.SHCreateDSLViewCallback
                    public final void onCreateSuccess(View dslView) {
                        Intrinsics.checkNotNullParameter(dslView, "dslView");
                        if (this.LIZ.j) {
                            return;
                        }
                        long jCurrentTimeMillis = System.currentTimeMillis() - this.LIZ.l;
                        SplashAdLogger splashAdLogger2 = SplashAdLogger.SHOW;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("sheo渲染成功，耗时");
                        sb3.append(jCurrentTimeMillis);
                        SplashAdLogger.aLogI$default(splashAdLogger2, "AbsCommonRenderView", StringBuilderCache.release(sb3), 0L, 4, null);
                        this.LIZ.setMIsFirstScreenSuccess(true);
                        PthreadTimer pthreadTimer2 = this.LIZ.i;
                        if (pthreadTimer2 != null) {
                            pthreadTimer2.cancel();
                        }
                        this.LIZ.addView(dslView, -1, -1);
                        AbstractC21357618bL.LJIIJJI(commonRenderArea, true, this.LIZ.l, null);
                    }

                    @Override // com.bytedance.android.ad.sheo.SHCreateDSLViewCallback
                    public final void onFailed(String msg) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        SplashAdLogger splashAdLogger2 = SplashAdLogger.SHOW;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("sheo渲染失败: ");
                        sb3.append(msg);
                        SplashAdLogger.aLogW$default(splashAdLogger2, "AbsCommonRenderView", StringBuilderCache.release(sb3), 0L, 4, null);
                        C21358618bV c21358618bV = this.LIZ;
                        c21358618bV.k = true;
                        if (c21358618bV.j) {
                            return;
                        }
                        PthreadTimer pthreadTimer2 = c21358618bV.i;
                        if (pthreadTimer2 != null) {
                            pthreadTimer2.cancel();
                        }
                        C21358618bV c21358618bV2 = this.LIZ;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("渲染失败: ");
                        sb4.append(msg);
                        c21358618bV2.LJIILIIL(StringBuilderCache.release(sb4));
                    }
                });
                return true;
            }
            LJIIL(commonRenderArea, "templateUrl为空");
            return false;
        }
        LJIIL(commonRenderArea, "componentData为空");
        return false;
    }

    public C21358618bV(Context context, C21359518be complianceStyleProviderWrapper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(complianceStyleProviderWrapper, "complianceStyleProviderWrapper");
        new LinkedHashMap();
        super(context, complianceStyleProviderWrapper);
    }

    public final void LJIIL(C21356718bC c21356718bC, String str) {
        SplashAdLogger.aLogW$default(SplashAdLogger.SHOW, "AbsCommonRenderView", str, 0L, 4, null);
        AbstractC21357618bL.LJIIJJI(c21356718bC, false, this.l, str);
    }
}
