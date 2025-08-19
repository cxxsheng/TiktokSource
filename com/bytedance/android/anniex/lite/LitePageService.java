package com.bytedance.android.anniex.lite;

import X.AbstractC1535220pwb;
import X.C1170080gRf;
import X.C1525890phY;
import X.C1527120pjX;
import X.C1527960pkt;
import X.C1534810pvw;
import X.C1534920pw7;
import X.C1534960pwB;
import X.C1535100pwP;
import X.C1535110pwQ;
import X.C1535730pxQ;
import Y.ACallableS16S1300000_31;
import Y.ACallableS8S2100000_31;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.util.LruCache;
import android.widget.Toast;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.ability.service.IAnnieXLifecycleConfigService;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.android.anniex.base.service.AnnieXServiceCenter;
import com.bytedance.android.anniex.base.service.IAnnieXService;
import com.bytedance.android.anniex.lite.LitePageService;
import com.bytedance.android.anniex.lite.base.IAnnieXHostActivityService;
import com.bytedance.android.anniex.lite.base.IAnnieXLynxProcess;
import com.bytedance.android.anniex.lite.base.ILitePageService;
import com.bytedance.android.anniex.lite.config.LitePageConfig;
import com.bytedance.android.anniex.monitor.MonitorManager;
import com.bytedance.android.anniex.monitor.salamander.SLMonitorCompat;
import com.bytedance.android.anniex.utils.IAnnieXLatchService;
import com.bytedance.android.anniex.web.model.AnnieXWebModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.BulletSdk;
import com.bytedance.ies.bullet.core.BulletEnv;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import com.bytedance.ies.bullet.service.base.api.UIShowConfig;
import com.bytedance.ies.bullet.service.base.utils.ExtKt;
import com.bytedance.ies.bullet.service.monitor.AbsBulletMonitorCallback;
import com.bytedance.ies.bullet.service.popup.NonFragmentActivityException;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS26S1400000_31;
import kotlin.jvm.internal.ALambdaS3S1410000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;

/* loaded from: classes26.dex */
public final class LitePageService implements ILitePageService {
    public static final List<AnnieXLiteFragment> e = new ArrayList();
    public Application.ActivityLifecycleCallbacks a;
    public volatile boolean b;
    public volatile LitePageConfig c;
    public volatile UIShowConfig d;

    public static boolean LIZ(LitePageConfig litePageConfig) {
        Boolean value = new BooleanParam(((SchemaModelUnion) litePageConfig.LIZ.getValue()).LIZ, "scan_open", null).getValue();
        Boolean bool = Boolean.TRUE;
        if (!Intrinsics.areEqual(value, bool) && !Intrinsics.areEqual(new BooleanParam(((SchemaModelUnion) litePageConfig.LIZ.getValue()).LIZ, "delay_open", null).getValue(), bool) && !Intrinsics.areEqual(new BooleanParam(((SchemaModelUnion) litePageConfig.LIZ.getValue()).LIZ, "is_from_scan", null).getValue(), bool)) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.anniex.lite.base.ILitePageService
    public final boolean LJIILL(Context context, Uri uri, UIShowConfig uIShowConfig, String str) throws JSONException {
        Pair pair;
        Application application;
        Activity activity;
        Activity activity2;
        Application application2;
        Context context2 = context;
        Intrinsics.checkNotNullParameter(context2, "context");
        final String bid = str;
        Intrinsics.checkNotNullParameter(bid, "bid");
        final Uri schema = uri;
        Intrinsics.checkNotNullParameter(schema, "schema");
        UIShowConfig config = uIShowConfig;
        Intrinsics.checkNotNullParameter(config, "config");
        boolean z = false;
        if (LitePageSwitch.INSTANCE.isHDTLitePageDisabled$anniex_release()) {
            return false;
        }
        BulletSdk.INSTANCE.ensureDefaultBidReady(context2);
        Bundle bundle = config.getBundle();
        String sessionId = config.getSessionId();
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = bundle.getLong("open_time");
        if (j > 0) {
            MonitorManager monitorManager = MonitorManager.LIZ;
            Long lValueOf = Long.valueOf(j);
            monitorManager.getClass();
            MonitorManager.LJ(lValueOf, sessionId);
        } else {
            MonitorManager monitorManager2 = MonitorManager.LIZ;
            Long lValueOf2 = Long.valueOf(jCurrentTimeMillis);
            monitorManager2.getClass();
            MonitorManager.LJ(lValueOf2, sessionId);
        }
        SLMonitorCompat sLMonitorCompat = SLMonitorCompat.LIZ;
        String sessionId2 = config.getSessionId();
        String value = SLMonitorCompat.ViewType.Page.getValue();
        sLMonitorCompat.getClass();
        SLMonitorCompat.LJIIIZ(schema, sessionId2, value);
        if (IConditionCallKt.enableLitePageRouterConfig()) {
            Map<String, Object> globalProps = config.getGlobalProps();
            if (globalProps != null) {
                C1527120pjX c1527120pjX = C1527120pjX.LIZ;
                String sessionId3 = config.getSessionId();
                synchronized (c1527120pjX) {
                    Intrinsics.checkNotNullParameter(sessionId3, "sessionId");
                    C1527120pjX.LIZJ.put(sessionId3, globalProps);
                }
            }
            AbstractC1535220pwb absAnnieXLifecycle = config.getAbsAnnieXLifecycle();
            if (absAnnieXLifecycle != null) {
                C1527120pjX.LIZ.LIZIZ(config.getSessionId(), absAnnieXLifecycle);
            }
        }
        String string = config.getBundle().getString("popup_type_opt");
        if (string != null) {
            pair = new Pair(Boolean.TRUE, string);
        } else {
            pair = new Pair(Boolean.FALSE, config.getBundle().getString("page_type_opt"));
        }
        boolean zBooleanValue = ((Boolean) pair.getFirst()).booleanValue();
        String str2 = (String) pair.getSecond();
        if (str2 != null) {
            int iHashCode = str2.hashCode();
            if (iHashCode != -766138496) {
                if (iHashCode == 3146030 && str2.equals("flow")) {
                    if (zBooleanValue) {
                        MonitorManager monitorManager3 = MonitorManager.LIZ;
                        String sessionId4 = config.getSessionId();
                        monitorManager3.getClass();
                        MonitorManager.LJIIIIZZ(bid, sessionId4, "AnnieXFlowPopup");
                    } else {
                        MonitorManager monitorManager4 = MonitorManager.LIZ;
                        String sessionId5 = config.getSessionId();
                        monitorManager4.getClass();
                        MonitorManager.LJIIIIZZ(bid, sessionId5, "AnnieXFlowPage");
                    }
                }
            } else if (str2.equals("lite_page")) {
                MonitorManager monitorManager5 = MonitorManager.LIZ;
                String sessionId6 = config.getSessionId();
                monitorManager5.getClass();
                MonitorManager.LJIIIIZZ(bid, sessionId6, "AnnieXLitePage");
            }
        }
        String sessionId7 = config.getSessionId();
        C1534920pw7 c1534920pw7 = new C1534920pw7();
        c1534920pw7.LIZ = config.getBundle();
        c1534920pw7.LIZIZ = config.getInterceptors();
        SchemaModelUnion schemaModelUnionLIZ = C1534960pwB.LIZ(bid, schema, sessionId7, c1534920pw7);
        if (str2 != null) {
            int iHashCode2 = str2.hashCode();
            if (iHashCode2 != -766138496) {
                if (iHashCode2 == 3146030 && str2.equals("flow")) {
                    if (zBooleanValue) {
                        Uri uri2 = Uri.parse(schemaModelUnionLIZ.LIZ.getQueryItems().get("url"));
                        if (uri2 == null) {
                            uri2 = schema;
                        }
                        int i = C1170080gRf.LIZ[C1534960pwB.LIZIZ(uri2).ordinal()];
                        if (i != 1) {
                            if (i == 2) {
                                AnnieX.INSTANCE.ensureLynxInitialized(context2);
                                AnnieXServiceCenter.LIZ.getClass();
                                IAnnieXLynxProcess iAnnieXLynxProcess = (IAnnieXLynxProcess) AnnieXServiceCenter.LIZLLL(IAnnieXLynxProcess.class, bid);
                                if (iAnnieXLynxProcess != null) {
                                    iAnnieXLynxProcess.LJJII(uri2, null, bid, config.getSessionId());
                                }
                            }
                        } else {
                            C1527960pkt.LIZ(uri2, bid, config.getSessionId());
                        }
                        config.getBundle().putString("bundle_annie_x_bid", bid);
                        config.getBundle().putBoolean("bundle_annie_x_flow", true);
                        LitePageConfig litePageConfig = new LitePageConfig(bid, schema, config);
                        boolean zLIZ = LIZ(litePageConfig);
                        AnnieX.INSTANCE.getClass();
                        IAnnieXHostActivityService iAnnieXHostActivityService = (IAnnieXHostActivityService) AnnieX.LJI(IAnnieXHostActivityService.class, bid);
                        if (iAnnieXHostActivityService != null && !iAnnieXHostActivityService.LJJJZ(context2)) {
                            if (!zLIZ) {
                                MonitorManager monitorManager6 = MonitorManager.LIZ;
                                String sessionId8 = config.getSessionId();
                                AbsBulletMonitorCallback.ErrStage errStage = AbsBulletMonitorCallback.ErrStage.Container;
                                monitorManager6.getClass();
                                MonitorManager.LJIIIZ(bid, sessionId8, errStage, "not_in_top_and_without_delay_open");
                                return z;
                            }
                        } else if (!zLIZ && (!(context2 instanceof Activity) || (activity2 = (Activity) context2) == null || !activity2.isFinishing())) {
                            return LIZJ(true, context2, bid, config, false, schema);
                        }
                        Context applicationContext = context2.getApplicationContext();
                        if ((applicationContext instanceof Application) && (application2 = (Application) applicationContext) != null) {
                            this.b = true;
                            this.c = litePageConfig;
                            this.d = config;
                            if (this.a == null) {
                                Application.ActivityLifecycleCallbacks activityLifecycleCallbacks = new Application.ActivityLifecycleCallbacks() { // from class: X.0pw5
                                    @Override // android.app.Application.ActivityLifecycleCallbacks
                                    public final void onActivityCreated(Activity activity3, Bundle bundle2) {
                                        Intrinsics.checkNotNullParameter(activity3, "activity");
                                    }

                                    @Override // android.app.Application.ActivityLifecycleCallbacks
                                    public final void onActivityDestroyed(Activity activity3) {
                                        Intrinsics.checkNotNullParameter(activity3, "activity");
                                    }

                                    @Override // android.app.Application.ActivityLifecycleCallbacks
                                    public final void onActivityPaused(Activity activity3) {
                                        Intrinsics.checkNotNullParameter(activity3, "activity");
                                    }

                                    @Override // android.app.Application.ActivityLifecycleCallbacks
                                    public final void onActivitySaveInstanceState(Activity activity3, Bundle outState) {
                                        Intrinsics.checkNotNullParameter(activity3, "activity");
                                        Intrinsics.checkNotNullParameter(outState, "outState");
                                    }

                                    @Override // android.app.Application.ActivityLifecycleCallbacks
                                    public final void onActivityStarted(Activity activity3) {
                                        Intrinsics.checkNotNullParameter(activity3, "activity");
                                    }

                                    @Override // android.app.Application.ActivityLifecycleCallbacks
                                    public final void onActivityStopped(Activity activity3) {
                                        Intrinsics.checkNotNullParameter(activity3, "activity");
                                    }

                                    @Override // android.app.Application.ActivityLifecycleCallbacks
                                    public final void onActivityResumed(Activity activity3) {
                                        Intrinsics.checkNotNullParameter(activity3, "activity");
                                        if (this.a.b) {
                                            if (this.a.c != null) {
                                                LitePageService litePageService = this.a;
                                                String str3 = bid;
                                                Uri uri3 = schema;
                                                UIShowConfig uIShowConfig2 = litePageService.d;
                                                if (uIShowConfig2 != null) {
                                                    LitePageService.LIZJ(true, activity3, str3, uIShowConfig2, true, uri3);
                                                }
                                            }
                                            this.a.b = false;
                                            this.a.c = null;
                                            this.a.d = null;
                                        }
                                    }
                                };
                                this.a = activityLifecycleCallbacks;
                                application2.registerActivityLifecycleCallbacks(activityLifecycleCallbacks);
                                return true;
                            }
                            return true;
                        }
                        MonitorManager monitorManager7 = MonitorManager.LIZ;
                        String sessionId9 = config.getSessionId();
                        AbsBulletMonitorCallback.ErrStage errStage2 = AbsBulletMonitorCallback.ErrStage.Container;
                        monitorManager7.getClass();
                        MonitorManager.LJIIIZ(bid, sessionId9, errStage2, "application_is_null");
                        return false;
                    }
                    LIZIZ(context2, bid, schema, schemaModelUnionLIZ, config);
                    return true;
                }
            } else if (str2.equals("lite_page")) {
                LitePageConfig litePageConfig2 = new LitePageConfig(bid, schema, config);
                boolean zLIZ2 = LIZ(litePageConfig2);
                if (Intrinsics.areEqual(new BooleanParam(((SchemaModelUnion) litePageConfig2.LIZ.getValue()).LIZ, "open_schema_with_replace", null).getValue(), Boolean.TRUE)) {
                    MonitorManager monitorManager8 = MonitorManager.LIZ;
                    String sessionId10 = config.getSessionId();
                    AbsBulletMonitorCallback.ErrStage errStage3 = AbsBulletMonitorCallback.ErrStage.Container;
                    monitorManager8.getClass();
                    MonitorManager.LJIIIZ(bid, sessionId10, errStage3, "jsb_open_with_replace");
                } else {
                    AnnieX annieX = AnnieX.INSTANCE;
                    annieX.getClass();
                    IAnnieXHostActivityService iAnnieXHostActivityService2 = (IAnnieXHostActivityService) AnnieX.LJI(IAnnieXHostActivityService.class, bid);
                    if (iAnnieXHostActivityService2 != null && !iAnnieXHostActivityService2.LJJJZ(context2) && !zLIZ2) {
                        MonitorManager monitorManager9 = MonitorManager.LIZ;
                        String sessionId11 = config.getSessionId();
                        AbsBulletMonitorCallback.ErrStage errStage4 = AbsBulletMonitorCallback.ErrStage.Container;
                        monitorManager9.getClass();
                        MonitorManager.LJIIIZ(bid, sessionId11, errStage4, "not_in_top_and_without_delay_open");
                    } else {
                        Uri uri3 = Uri.parse(schemaModelUnionLIZ.LIZ.getQueryItems().get("url"));
                        if (uri3 == null) {
                            uri3 = schema;
                        }
                        int i2 = C1170080gRf.LIZ[C1534960pwB.LIZIZ(uri3).ordinal()];
                        if (i2 != 1) {
                            if (i2 == 2) {
                                annieX.ensureLynxInitialized(context2);
                                String strSafeGetQueryParameter = ExtKt.safeGetQueryParameter(uri3, "ssr_url");
                                if (strSafeGetQueryParameter == null || strSafeGetQueryParameter.length() == 0) {
                                    AnnieXServiceCenter.LIZ.getClass();
                                    IAnnieXLynxProcess iAnnieXLynxProcess2 = (IAnnieXLynxProcess) AnnieXServiceCenter.LIZLLL(IAnnieXLynxProcess.class, bid);
                                    if (iAnnieXLynxProcess2 != null) {
                                        iAnnieXLynxProcess2.LJJJI(uri3, bid, config.getSessionId());
                                    }
                                }
                                IAnnieXLatchService iAnnieXLatchService = (IAnnieXLatchService) AnnieX.LJI(IAnnieXLatchService.class, bid);
                                if (iAnnieXLatchService != null && iAnnieXLatchService.LJJJLZIJ(schema)) {
                                    Task.callInBackground(new ACallableS16S1300000_31(context2, schema, config, bid, 1));
                                }
                            }
                        } else {
                            LruCache<String, AnnieXWebModel> lruCache = C1525890phY.LIZ;
                            String sessionId12 = config.getSessionId();
                            Intrinsics.checkNotNullParameter(sessionId12, "sessionId");
                            if (C1525890phY.LIZ.get(sessionId12) == null) {
                                Task.callInBackground(new ACallableS8S2100000_31(uri3, bid, sessionId12, 2));
                            }
                        }
                        if (zLIZ2 || ((context2 instanceof Activity) && (activity = (Activity) context2) != null && activity.isFinishing())) {
                            Context applicationContext2 = context2.getApplicationContext();
                            if ((applicationContext2 instanceof Application) && (application = (Application) applicationContext2) != null) {
                                this.b = true;
                                this.c = litePageConfig2;
                                this.d = config;
                                if (this.a != null) {
                                    return true;
                                }
                                Application.ActivityLifecycleCallbacks activityLifecycleCallbacks2 = new Application.ActivityLifecycleCallbacks() { // from class: X.0pw6
                                    @Override // android.app.Application.ActivityLifecycleCallbacks
                                    public final void onActivityCreated(Activity activity3, Bundle bundle2) {
                                        Intrinsics.checkNotNullParameter(activity3, "activity");
                                    }

                                    @Override // android.app.Application.ActivityLifecycleCallbacks
                                    public final void onActivityDestroyed(Activity activity3) {
                                        Intrinsics.checkNotNullParameter(activity3, "activity");
                                    }

                                    @Override // android.app.Application.ActivityLifecycleCallbacks
                                    public final void onActivityPaused(Activity activity3) {
                                        Intrinsics.checkNotNullParameter(activity3, "activity");
                                    }

                                    @Override // android.app.Application.ActivityLifecycleCallbacks
                                    public final void onActivitySaveInstanceState(Activity activity3, Bundle outState) {
                                        Intrinsics.checkNotNullParameter(activity3, "activity");
                                        Intrinsics.checkNotNullParameter(outState, "outState");
                                    }

                                    @Override // android.app.Application.ActivityLifecycleCallbacks
                                    public final void onActivityStarted(Activity activity3) {
                                        Intrinsics.checkNotNullParameter(activity3, "activity");
                                    }

                                    @Override // android.app.Application.ActivityLifecycleCallbacks
                                    public final void onActivityStopped(Activity activity3) {
                                        Intrinsics.checkNotNullParameter(activity3, "activity");
                                    }

                                    @Override // android.app.Application.ActivityLifecycleCallbacks
                                    public final void onActivityResumed(Activity activity3) {
                                        Intrinsics.checkNotNullParameter(activity3, "activity");
                                        if (this.a.b) {
                                            if (this.a.c != null) {
                                                LitePageService litePageService = this.a;
                                                String str3 = bid;
                                                Uri uri4 = schema;
                                                UIShowConfig uIShowConfig2 = litePageService.d;
                                                if (uIShowConfig2 != null) {
                                                    LitePageService.LIZJ(false, activity3, str3, uIShowConfig2, true, uri4);
                                                }
                                            }
                                            this.a.b = false;
                                            this.a.c = null;
                                            this.a.d = null;
                                        }
                                    }
                                };
                                this.a = activityLifecycleCallbacks2;
                                application.registerActivityLifecycleCallbacks(activityLifecycleCallbacks2);
                                return true;
                            }
                            MonitorManager monitorManager10 = MonitorManager.LIZ;
                            String sessionId13 = config.getSessionId();
                            AbsBulletMonitorCallback.ErrStage errStage5 = AbsBulletMonitorCallback.ErrStage.Container;
                            monitorManager10.getClass();
                            MonitorManager.LJIIIZ(bid, sessionId13, errStage5, "application_is_null");
                        } else {
                            context2 = context2;
                            bid = bid;
                            config = config;
                            z = false;
                            schema = schema;
                            if (LIZJ(false, context2, bid, config, false, schema)) {
                                return true;
                            }
                        }
                    }
                }
                List<String> list = C1534810pvw.LIZ;
                String cdn = ExtKt.getCDN(schema, "default_bid");
                if (cdn == null) {
                    cdn = schema.toString();
                    Intrinsics.checkNotNullExpressionValue(cdn, "schema.toString()");
                }
                Iterator<T> it = IConditionCallKt.enableAnnieXFlowSwitchWhiteList().iterator();
                while (it.hasNext()) {
                    if (StringsKt__StringsKt.contains$default(cdn, (String) it.next(), z, 2, (Object) null)) {
                        LIZIZ(context2, bid, schema, schemaModelUnionLIZ, config);
                        return true;
                    }
                }
                return z;
            }
        }
        MonitorManager monitorManager11 = MonitorManager.LIZ;
        String sessionId14 = config.getSessionId();
        AbsBulletMonitorCallback.ErrStage errStage6 = AbsBulletMonitorCallback.ErrStage.Container;
        monitorManager11.getClass();
        MonitorManager.LJIIIZ(bid, sessionId14, errStage6, "error_flow_schema_parse");
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0121  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(android.content.Context r11, java.lang.String r12, android.net.Uri r13, com.bytedance.ies.bullet.service.schema.SchemaModelUnion r14, com.bytedance.ies.bullet.service.base.api.UIShowConfig r15) {
        /*
            Method dump skipped, instructions count: 302
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.anniex.lite.LitePageService.LIZIZ(android.content.Context, java.lang.String, android.net.Uri, com.bytedance.ies.bullet.service.schema.SchemaModelUnion, com.bytedance.ies.bullet.service.base.api.UIShowConfig):void");
    }

    public static boolean LIZJ(boolean z, final Context context, String str, UIShowConfig uIShowConfig, boolean z2, Uri uri) {
        AbstractC1535220pwb abstractC1535220pwbLJJJJI;
        AnnieXLiteFragment annieXLiteFragment;
        try {
            String message = null;
            IAnnieXService iAnnieXService = null;
            if ((context instanceof FragmentActivity) && ((FragmentActivity) context) != null) {
                AnnieX.INSTANCE.getClass();
                IAnnieXService iAnnieXServiceLJI = AnnieX.LJI(IAnnieXLifecycleConfigService.class, str);
                if (IConditionCallKt.getEnableLitePageBidOpt()) {
                    iAnnieXService = iAnnieXServiceLJI;
                }
                IAnnieXLifecycleConfigService iAnnieXLifecycleConfigService = (IAnnieXLifecycleConfigService) iAnnieXService;
                if (iAnnieXLifecycleConfigService == null || (abstractC1535220pwbLJJJJI = iAnnieXLifecycleConfigService.LJJJJI(uri)) == null) {
                    C1527120pjX c1527120pjX = C1527120pjX.LIZ;
                    String sessionId = uIShowConfig.getSessionId();
                    synchronized (c1527120pjX) {
                        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
                        LruCache<String, AbstractC1535220pwb> lruCache = C1527120pjX.LIZIZ;
                        abstractC1535220pwbLJJJJI = lruCache.get(sessionId);
                        if (abstractC1535220pwbLJJJJI != null) {
                            lruCache.remove(sessionId);
                        }
                    }
                }
                if (z) {
                    AnnieX.LIZ(new ALambdaS26S1400000_31(str, uIShowConfig, context, abstractC1535220pwbLJJJJI, iAnnieXLifecycleConfigService, 1)).LIZLLL("annie_x_dialog");
                    return true;
                }
                ALambdaS3S1410000_31 aLambdaS3S1410000_31 = new ALambdaS3S1410000_31(str, uIShowConfig, context, abstractC1535220pwbLJJJJI, iAnnieXLifecycleConfigService, z2, 0);
                C1535100pwP c1535100pwP = new C1535100pwP();
                aLambdaS3S1410000_31.invoke(c1535100pwP);
                C1535110pwQ c1535110pwQ = new C1535110pwQ(c1535100pwP);
                List<AnnieXLiteFragment> list = e;
                if (c1535110pwQ.LJ == null) {
                    AnnieXLiteFragment annieXLiteFragment2 = new AnnieXLiteFragment(c1535110pwQ.LIZ);
                    c1535110pwQ.LJ = annieXLiteFragment2;
                    annieXLiteFragment2.setPageContainer$anniex_release(c1535110pwQ.LIZIZ);
                    C1535730pxQ c1535730pxQ = c1535110pwQ.LIZJ;
                    if (c1535730pxQ != null && (annieXLiteFragment = c1535110pwQ.LJ) != null) {
                        annieXLiteFragment.setListener$anniex_release(c1535730pxQ);
                    }
                }
                AnnieXLiteFragment annieXLiteFragment3 = c1535110pwQ.LJ;
                Intrinsics.checkNotNull(annieXLiteFragment3, "null cannot be cast to non-null type com.bytedance.android.anniex.lite.AnnieXLiteFragment");
                Intrinsics.checkNotNull(annieXLiteFragment3, "null cannot be cast to non-null type com.bytedance.android.anniex.lite.AnnieXLiteFragment");
                ((ArrayList) list).add(annieXLiteFragment3);
                c1535110pwQ.LIZJ("AnnieXLitePage");
                return true;
            }
            uIShowConfig.getLifecycleListener().onLoadFailed(null, new NonFragmentActivityException());
            if (BulletEnv.Companion.getInstance().LIZ) {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "LitePageService_showInner");
                transmitHandler.post(new Runnable() { // from class: X.01z4
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(context, "非FragmentActivity，不支持轻量级全页", 0));
                    }
                });
            }
            MonitorManager monitorManager = MonitorManager.LIZ;
            String sessionId2 = uIShowConfig.getSessionId();
            AbsBulletMonitorCallback.ErrStage errStage = AbsBulletMonitorCallback.ErrStage.Container;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("activity_is_not_fragment_activity: ");
            if (context != null) {
                try {
                    message = context.getClass().getSimpleName();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.ann1.lit.lit2", "gcon5na", "java/lang/Throwable", ProfileManager.VERSION);
                    message = th.getMessage();
                }
            }
            sb.append(message);
            String strRelease = StringBuilderCache.release(sb);
            monitorManager.getClass();
            MonitorManager.LJIIIZ(str, sessionId2, errStage, strRelease);
            return false;
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.ann1.lit.lit2", "sinn", "java/lang/Throwable", ProfileManager.VERSION);
            MonitorManager monitorManager2 = MonitorManager.LIZ;
            String sessionId3 = uIShowConfig.getSessionId();
            AbsBulletMonitorCallback.ErrStage errStage2 = AbsBulletMonitorCallback.ErrStage.Container;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("open_dialog_fragment_with_exp :");
            sb2.append(th2.getMessage());
            String strRelease2 = StringBuilderCache.release(sb2);
            monitorManager2.getClass();
            MonitorManager.LJIIIZ(str, sessionId3, errStage2, strRelease2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
            return false;
        }
        CatcherTrace.reportThrowable(th2, "c.b.a.ann1.lit.lit2", "sinn", "java/lang/Throwable", ProfileManager.VERSION);
        MonitorManager monitorManager22 = MonitorManager.LIZ;
        String sessionId32 = uIShowConfig.getSessionId();
        AbsBulletMonitorCallback.ErrStage errStage22 = AbsBulletMonitorCallback.ErrStage.Container;
        StringBuilder sb22 = StringBuilderCache.get();
        sb22.append("open_dialog_fragment_with_exp :");
        sb22.append(th2.getMessage());
        String strRelease22 = StringBuilderCache.release(sb22);
        monitorManager22.getClass();
        MonitorManager.LJIIIZ(str, sessionId32, errStage22, strRelease22);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
        return false;
    }
}
