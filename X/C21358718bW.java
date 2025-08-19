package X;

import Y.ARunnableS380S0100000_44;
import android.content.Context;
import android.graphics.PointF;
import android.view.MotionEvent;
import android.widget.RelativeLayout;
import com.bytedance.android.ad.sdk.api.IAppContextDepend;
import com.bytedance.android.ad.sdk.spi.BaseSdkServiceManager;
import com.bytedance.android.ad.sdk.utils.ExtensionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.adinnovation.loki.AdInnovation;
import com.bytedance.sdk.adinnovation.loki.manager.AdInnovationContainerManager;
import com.ss.android.ad.splash.common.lynx.OfflineResourceConfig;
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
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import m.l.lynx.svs.api.ILynxService;
import m.l.lynx.svs.impl.LynxServiceImpl;
import org.json.JSONObject;

/* renamed from: X.18bW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21358718bW extends AbstractC21357618bL {
    public C21359218bb i;

    private final InterfaceC1095180eUr getSplashLynxEventCallback() {
        return new InterfaceC1095180eUr() { // from class: X.18bP
            @Override // X.InterfaceC1095180eUr
            public final void LIZ() {
                AbstractC21360818br abstractC21360818br = this.LIZ.getComplianceStyleProviderWrapper().LIZLLL;
                if (abstractC21360818br != null) {
                    abstractC21360818br.LJFF(new PointF(0.0f, 0.0f), null, null);
                }
            }

            @Override // X.InterfaceC1095180eUr
            public void onEvent(String event, HashMap<String, Object> map, HashMap<String, Object> map2) {
                Intrinsics.checkNotNullParameter(event, "event");
                AbstractC21360818br abstractC21360818br = this.LIZ.getComplianceStyleProviderWrapper().LIZLLL;
                if (abstractC21360818br != null) {
                    abstractC21360818br.LJ(event, map, map2);
                }
            }
        };
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        PthreadTimer pthreadTimer;
        super.onDetachedFromWindow();
        C21359218bb c21359218bb = this.i;
        if (c21359218bb != null && (pthreadTimer = c21359218bb.LJFF) != null) {
            pthreadTimer.cancel();
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.com.ly.CommonRenderLynxView", "com_ss_android_ad_splash_common_lynx_CommonRenderLynxView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Type inference failed for: r3v6, types: [X.18bN] */
    @Override // X.AbstractC21357618bL
    public final boolean LJIIJ(final C21356718bC commonRenderArea) {
        Intrinsics.checkNotNullParameter(commonRenderArea, "commonRenderArea");
        setMCommonRenderArea(commonRenderArea);
        int i = 0;
        if (C18WZ.LJJIJIL == null) {
            SplashAdLogger.aLogW$default(SplashAdLogger.SHOW, "AbsCommonRenderView", "通用链路LynxCallback为空", 0L, 4, null);
            AbstractC21357618bL.LJIIJJI(commonRenderArea, false, System.currentTimeMillis(), "通用链路LynxCallback为空");
            return false;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        ILynxService iLynxServiceLIZLLL = LynxServiceImpl.LIZLLL();
        if (iLynxServiceLIZLLL == null || !iLynxServiceLIZLLL.LIZ()) {
            SplashAdLogger.aLogW$default(SplashAdLogger.SHOW, "AbsCommonRenderView", "未初始化LynxEnv，执行初始化...", 0L, 4, null);
            C18OO c18oo = C18WZ.LJJIJIL;
            if (c18oo != null) {
                ((C18ON) c18oo).LIZ();
            }
        }
        SplashAdLogger splashAdLogger = SplashAdLogger.SHOW;
        SplashAdLogger.aLogI$default(splashAdLogger, "AbsCommonRenderView", "通用链路开始加载Lynx样式", 0L, 4, null);
        RelativeLayout relativeLayout = new RelativeLayout(getContext());
        IAppContextDepend iAppContextDepend = (IAppContextDepend) BaseSdkServiceManager.getService$default(C1571770qtY.a, IAppContextDepend.class, null, 2, null);
        if (iAppContextDepend == null) {
            return false;
        }
        final C21359218bb c21359218bb = new C21359218bb(iAppContextDepend, getSplashLynxEventCallback(), relativeLayout, new InterfaceC21359618bf() { // from class: X.18bN
            /* JADX WARN: Removed duplicated region for block: B:9:0x0037  */
            @Override // X.InterfaceC21359618bf
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZIZ() {
                /*
                    r10 = this;
                    X.18bW r0 = r10.LIZ
                    boolean r0 = r0.getMIsFirstScreenSuccess()
                    if (r0 == 0) goto L9
                    return
                L9:
                    X.18bW r0 = r10.LIZ
                    com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(r0)
                    com.ss.android.ad.splash.utils.SplashAdLogger r3 = com.ss.android.ad.splash.utils.SplashAdLogger.SHOW
                    java.lang.String r4 = "AbsCommonRenderView"
                    java.lang.String r5 = "通用链路Lynx 渲染超时，触发降级"
                    r6 = 0
                    r8 = 4
                    r9 = 0
                    com.ss.android.ad.splash.utils.SplashAdLogger.aLogW$default(r3, r4, r5, r6, r8, r9)
                    X.18bW r1 = r10.LIZ
                    r0 = 1
                    r1.setMIsDowngrade(r0)
                    X.18bW r0 = r10.LIZ
                    X.18be r0 = r0.getComplianceStyleProviderWrapper()
                    X.18Za r2 = r0.LJ
                    if (r2 == 0) goto L37
                    X.18bW r1 = r10.LIZ
                    android.view.View r2 = (android.view.View) r2
                    r0 = -1
                    r1.addView(r2, r0, r0)
                    kotlin.Unit r0 = kotlin.Unit.INSTANCE
                    if (r0 != 0) goto L3e
                L37:
                    java.lang.String r4 = "AbsCommonRenderView"
                    java.lang.String r5 = "通用链路Lynx 降级View为空"
                    com.ss.android.ad.splash.utils.SplashAdLogger.aLogW$default(r3, r4, r5, r6, r8, r9)
                L3e:
                    X.18bW r6 = r10.LIZ
                    X.18bC r5 = r4
                    long r2 = r2
                    java.lang.StringBuilder r4 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "Lynx渲染超时:"
                    r4.append(r0)
                    X.18bC r0 = r4
                    long r0 = r0.LIZJ
                    r4.append(r0)
                    java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r4)
                    r6.getClass()
                    r0 = 0
                    X.AbstractC21357618bL.LJIIJJI(r5, r0, r2, r1)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C21357818bN.LIZIZ():void");
            }

            @Override // X.InterfaceC21359618bf
            public final void onFirstScreen() {
                PthreadTimer pthreadTimer;
                if (this.LIZ.getMIsDowngrade()) {
                    return;
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                SplashAdLogger splashAdLogger2 = SplashAdLogger.SHOW;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("通用链路Lynx 首屏成功，耗时");
                sb.append(jCurrentTimeMillis2);
                SplashAdLogger.aLogI$default(splashAdLogger2, "AbsCommonRenderView", StringBuilderCache.release(sb), 0L, 4, null);
                this.LIZ.setMIsFirstScreenSuccess(true);
                C21359218bb c21359218bb2 = this.LIZ.i;
                if (c21359218bb2 != null && (pthreadTimer = c21359218bb2.LJFF) != null) {
                    pthreadTimer.cancel();
                }
                C21358718bW c21358718bW = this.LIZ;
                C21356718bC c21356718bC = commonRenderArea;
                long j = jCurrentTimeMillis;
                c21358718bW.getClass();
                AbstractC21357618bL.LJIIJJI(c21356718bC, true, j, null);
            }

            @Override // X.InterfaceC21359618bf
            public final void LIZ(JSONObject jSONObject) {
                JSONObject jSONObjectOptJSONObject;
                int i2;
                C21358718bW c21358718bW = this.LIZ;
                c21358718bW.getClass();
                JSONObject jSONObjectOptJSONObject2 = null;
                if (jSONObject != null) {
                    jSONObjectOptJSONObject = jSONObject.optJSONObject(MiPushMessage.KEY_EXTRA);
                } else {
                    jSONObjectOptJSONObject = null;
                }
                HashMap<String, Object> extraMap = C21342318Xi.LJI(jSONObjectOptJSONObject);
                Intrinsics.checkNotNullExpressionValue(extraMap, "extraMap");
                C21356718bC mCommonRenderArea = c21358718bW.getMCommonRenderArea();
                if (mCommonRenderArea != null) {
                    i2 = mCommonRenderArea.LIZ;
                } else {
                    i2 = 0;
                }
                extraMap.put("compliance_type", Integer.valueOf(i2));
                if (jSONObject != null) {
                    jSONObjectOptJSONObject2 = jSONObject.optJSONObject("ad_extra_data");
                }
                AbstractC21360818br abstractC21360818br = c21358718bW.getComplianceStyleProviderWrapper().LIZLLL;
                if (abstractC21360818br != null) {
                    abstractC21360818br.LJI(null, new PointF(0.0f, 0.0f), extraMap, C21342318Xi.LJI(jSONObjectOptJSONObject2), 0);
                }
            }
        });
        this.i = c21359218bb;
        splashAdLogger.i("CommonAdInnovationManager", "通用链路 AdInnovation init");
        Context applicationContext = c21359218bb.LIZ.getApplicationContext();
        if (applicationContext != null) {
            AdInnovation.LIZ(applicationContext, c21359218bb.LIZ.isDebug(), new InterfaceC1564270qhS() { // from class: X.18bi
                @Override // X.InterfaceC1564270qhS
                public final String getVersionName() {
                    return "";
                }

                @Override // X.InterfaceC1564270qhS
                public final String getAppID() {
                    String appId = c21359218bb.LIZ.getAppId();
                    if (appId == null) {
                        return "";
                    }
                    return appId;
                }

                @Override // X.InterfaceC1564270qhS
                public final String getAppName() {
                    String appName = c21359218bb.LIZ.getAppName();
                    if (appName == null) {
                        return "";
                    }
                    return appName;
                }

                @Override // X.InterfaceC1564270qhS
                public final String getAppVersion() {
                    String versionName = c21359218bb.LIZ.getVersionName();
                    if (versionName == null) {
                        return "";
                    }
                    return versionName;
                }

                @Override // X.InterfaceC1564270qhS
                public final String getDeviceId() {
                    String deviceId = c21359218bb.LIZ.getDeviceId();
                    if (deviceId == null) {
                        return "";
                    }
                    return deviceId;
                }

                @Override // X.InterfaceC1564270qhS
                public final String getNetType() {
                    return String.valueOf(NetworkUtils.getNetworkType(c21359218bb.LIZ.getApplicationContext()).getValue());
                }
            }, new OfflineResourceConfig(applicationContext));
        }
        final C21359218bb c21359218bb2 = this.i;
        if (c21359218bb2 != null) {
            String renderData = commonRenderArea.LIZLLL;
            List<C780050Uc4> list = commonRenderArea.LJII;
            boolean z = commonRenderArea.LJIIIIZZ;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            float fLIZLLL = C2198208cb.LIZLLL(getComplianceStyleProviderWrapper().LIZIZ.LJFF, getContext());
            if (C18WZ.LJIJ == 0) {
                i = 1;
            }
            linkedHashMap.put("is_hot_launch", Integer.valueOf(i));
            linkedHashMap.put("os", 1);
            linkedHashMap.put("containerInitTime", Long.valueOf(jCurrentTimeMillis));
            linkedHashMap.put("is_live", Boolean.valueOf(z));
            ArrayList arrayList = new ArrayList();
            if (list != null) {
                for (C780050Uc4 c780050Uc4 : list) {
                    String strLJIILJJIL = C21342318Xi.LJIILJJIL(c780050Uc4.LIZIZ);
                    if (strLJIILJJIL != null && new File(strLJIILJJIL).exists()) {
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                        linkedHashMap2.put("uri", c780050Uc4.LIZIZ);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("file://");
                        sb.append(strLJIILJJIL);
                        linkedHashMap2.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, StringBuilderCache.release(sb));
                        arrayList.add(linkedHashMap2);
                    }
                }
            }
            linkedHashMap.put("preload_resource", arrayList);
            linkedHashMap.put("is_banner", Integer.valueOf(getComplianceStyleProviderWrapper().LIZIZ.LJ ? 1 : 0));
            linkedHashMap.put("banner_height", Float.valueOf(fLIZLLL));
            long j = commonRenderArea.LIZJ;
            Intrinsics.checkNotNullParameter(renderData, "renderData");
            SplashAdLogger.SHOW.i("CommonAdInnovationManager", "通用链路 AdInnovationContainerManager init");
            C21358918bY c21358918bY = new C21358918bY();
            c21358918bY.LIZ = c21359218bb2.LIZ.getApplicationContext();
            c21358918bY.LIZJ = renderData;
            c21358918bY.LIZIZ = c21359218bb2.LIZ.isDebug();
            RelativeLayout containerView = c21359218bb2.LIZJ;
            Intrinsics.checkNotNullParameter(containerView, "containerView");
            c21358918bY.LJ = containerView;
            c21358918bY.LJFF = new InterfaceC1564270qhS() { // from class: X.18bi
                @Override // X.InterfaceC1564270qhS
                public final String getVersionName() {
                    return "";
                }

                @Override // X.InterfaceC1564270qhS
                public final String getAppID() {
                    String appId = c21359218bb2.LIZ.getAppId();
                    if (appId == null) {
                        return "";
                    }
                    return appId;
                }

                @Override // X.InterfaceC1564270qhS
                public final String getAppName() {
                    String appName = c21359218bb2.LIZ.getAppName();
                    if (appName == null) {
                        return "";
                    }
                    return appName;
                }

                @Override // X.InterfaceC1564270qhS
                public final String getAppVersion() {
                    String versionName = c21359218bb2.LIZ.getVersionName();
                    if (versionName == null) {
                        return "";
                    }
                    return versionName;
                }

                @Override // X.InterfaceC1564270qhS
                public final String getDeviceId() {
                    String deviceId = c21359218bb2.LIZ.getDeviceId();
                    if (deviceId == null) {
                        return "";
                    }
                    return deviceId;
                }

                @Override // X.InterfaceC1564270qhS
                public final String getNetType() {
                    return String.valueOf(NetworkUtils.getNetworkType(c21359218bb2.LIZ.getApplicationContext()).getValue());
                }
            };
            c21358918bY.LJII = new AbstractC21384018fb() { // from class: X.18bd
                @Override // X.InterfaceC21383918fa
                public final void LIZIZ() {
                }

                @Override // X.AbstractC21384018fb, X.InterfaceC21383918fa
                public final void LIZJ() {
                }

                @Override // X.InterfaceC21383918fa
                public final boolean LIZLLL() {
                    return true;
                }

                @Override // X.InterfaceC21383918fa
                public final void LJFF(String name, JSONObject jSONObject) {
                    Intrinsics.checkNotNullParameter(name, "name");
                }

                @Override // X.InterfaceC21383918fa
                public final void LJ(JSONObject jSONObject) {
                    c21359218bb2.LIZLLL.LIZ(jSONObject);
                }

                @Override // X.InterfaceC21383918fa
                public final void LIZ(boolean z2) {
                    if (z2) {
                        AdInnovationContainerManager adInnovationContainerManager = c21359218bb2.LJI;
                        if (adInnovationContainerManager != null) {
                            adInnovationContainerManager.LIZIZ(true);
                        }
                        c21359218bb2.LIZJ.setVisibility(0);
                        C21359218bb c21359218bb3 = c21359218bb2;
                        if (!c21359218bb3.LJ) {
                            c21359218bb3.LIZLLL.onFirstScreen();
                            c21359218bb2.LJ = true;
                            return;
                        }
                        return;
                    }
                    c21359218bb2.LIZJ.setVisibility(8);
                }
            };
            c21358918bY.LJIIIIZZ = new InterfaceC279890ArI() { // from class: X.18bc
                @Override // X.InterfaceC279890ArI
                public final void LIZ(String str, String str2, String refer, Map map) {
                    C21359218bb this$0 = c21359218bb2;
                    Intrinsics.checkNotNullParameter(this$0, "this$0");
                    if (str2 != null && str != null) {
                        HashMap<String, Object> map2 = new HashMap<>();
                        Intrinsics.checkNotNullExpressionValue(refer, "refer");
                        map2.put("refer", refer);
                        InterfaceC1095180eUr interfaceC1095180eUr = this$0.LIZIZ;
                        HashMap<String, Object> map3 = new HashMap<>();
                        map3.putAll(map);
                        interfaceC1095180eUr.onEvent(str, map2, map3);
                    }
                }
            };
            c21358918bY.LIZLLL = linkedHashMap;
            c21358918bY.LJIIIZ = new InterfaceC1147070fqY() { // from class: X.18bg
                @Override // X.InterfaceC1147070fqY
                public final void LIZ() {
                }
            };
            c21358918bY.LJIIJ = true;
            c21359218bb2.LJI = new AdInnovationContainerManager(c21358918bY);
            if (c21359218bb2.LJFF == null) {
                c21359218bb2.LJFF = new PthreadTimer("CommonAdInnovationManager");
            }
            PthreadTimer pthreadTimer = c21359218bb2.LJFF;
            if (pthreadTimer != null) {
                pthreadTimer.schedule(new TransmitTimerTask() { // from class: X.18ba
                    public CallbackRunnable _d_p;

                    @Override // java.util.TimerTask, java.lang.Runnable
                    public final void run() {
                        try {
                            StackCarrier.replay(this);
                            C21359218bb c21359218bb3 = c21359218bb2;
                            if (!c21359218bb3.LJ) {
                                AdInnovationContainerManager adInnovationContainerManager = c21359218bb3.LJI;
                                if (adInnovationContainerManager != null) {
                                    adInnovationContainerManager.onReset();
                                }
                                ExtensionsKt.runOnUiThread(new ARunnableS380S0100000_44(c21359218bb2, 8));
                            }
                        } finally {
                            StackCarrier.restore(this);
                        }
                    }
                }, j);
            }
            AdInnovationContainerManager adInnovationContainerManager = c21359218bb2.LJI;
            if (adInnovationContainerManager != null) {
                adInnovationContainerManager.LJFF();
            }
            AdInnovationContainerManager adInnovationContainerManager2 = c21359218bb2.LJI;
            if (adInnovationContainerManager2 != null) {
                adInnovationContainerManager2.load();
            }
        }
        addView(relativeLayout, -1, -1);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        C21356818bD c21356818bD = new C21356818bD(context, this, this.f);
        this.e = c21356818bD;
        c21356818bD.LIZ(this, getMStyleConfig());
        SplashAdLogger.SHOW.i("AbsCommonRenderView", "通用链路LynxView创建完成");
        return true;
    }

    public C21358718bW(Context context, C21359518be complianceStyleProviderWrapper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(complianceStyleProviderWrapper, "complianceStyleProviderWrapper");
        new LinkedHashMap();
        super(context, complianceStyleProviderWrapper);
    }
}
