package com.bytedance.android.anniex.container.popup;

import X.C1535030pwI;
import X.C1535710pxO;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Toast;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.android.anniex.container.popup.ActivityFinishedException;
import com.bytedance.android.anniex.container.popup.AnnieXPopUpService;
import com.bytedance.android.anniex.container.popup.PreRenderFailedException;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.base.utils.logger.LoggerContext;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.BulletContextManager;
import com.bytedance.ies.bullet.core.BulletEnv;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.IPreRenderCallback;
import com.bytedance.ies.bullet.service.base.IPreRenderService;
import com.bytedance.ies.bullet.service.base.IPreRenderServiceWithBundle;
import com.bytedance.ies.bullet.service.base.PoolResult;
import com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener;
import com.bytedance.ies.bullet.service.base.api.IBulletUIService;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.ies.bullet.service.base.api.UIShowConfig;
import com.bytedance.ies.bullet.service.base.impl.BaseBulletService;
import com.bytedance.ies.bullet.service.base.standard.StandardServiceManager;
import com.bytedance.ies.bullet.service.popup.PopupFragmentConfig;
import com.bytedance.ies.bullet.service.schema.utils.SchemaUtilsKt;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.UUID;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS504S0200000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class AnnieXPopUpService extends BaseBulletService implements IBulletUIService {
    public static final /* synthetic */ int d = 0;
    public C1535030pwI a;
    public volatile boolean b;
    public volatile UIShowConfig c;

    public final boolean LJJLIIIJLLLLLLLZ(final Context context, Uri uri, UIShowConfig uIShowConfig) {
        Object objCreateFailure;
        LoggerContext loggerContext = new LoggerContext();
        loggerContext.pushStage("session_id", uIShowConfig.getSessionId());
        loggerContext.pushStage("callId", uIShowConfig.getCallId());
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        hybridLogger.i("XPopup", "PopUpService showInner", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("schema", uri.toString())), loggerContext);
        if ((context instanceof FragmentActivity) && context != null) {
            try {
                AnnieX annieX = AnnieX.INSTANCE;
                ALambdaS504S0200000_31 aLambdaS504S0200000_31 = new ALambdaS504S0200000_31(context, this, 5);
                annieX.getClass();
                C1535710pxO c1535710pxOLIZ = AnnieX.LIZ(aLambdaS504S0200000_31);
                String string = uri.toString();
                Intrinsics.checkNotNullExpressionValue(string, "schema.toString()");
                c1535710pxOLIZ.LIZIZ(string);
                c1535710pxOLIZ.LIZLLL("annie_x_dialog");
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.ann1.con.po.ann73", "sinn", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            return Result.m1873isSuccessimpl(objCreateFailure);
        }
        hybridLogger.i("XPopup", "create popup container failed", MapsKt__MapsKt.mapOf(TuplesKt.to(MiPushCommandMessage.KEY_REASON, "fragmentActivity is null"), TuplesKt.to("schema", uri.toString())), loggerContext);
        IBulletUILifecycleListener lifecycleListener = uIShowConfig.getLifecycleListener();
        if (lifecycleListener != null) {
            lifecycleListener.onLoadFailed(null, new NonFragmentActivityException());
        }
        if (BulletEnv.Companion.getInstance().LIZ) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "AnnieXPopUpService_showInner");
            transmitHandler.post(new Runnable() { // from class: X.0WB4
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(context, "popup show with non-act", 0));
                }
            });
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v37, types: [X.0pwI, android.app.Application$ActivityLifecycleCallbacks] */
    @Override // com.bytedance.ies.bullet.service.base.api.IBulletUIService
    public final boolean show(final Context context, Uri uri, final UIShowConfig config) {
        boolean z;
        Application application;
        IPreRenderService iPreRenderService;
        IPreRenderServiceWithBundle iPreRenderServiceWithBundle;
        Activity activity;
        Activity activity2;
        final Uri schemaOrigin = uri;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schemaOrigin, "schemaOrigin");
        Intrinsics.checkNotNullParameter(config, "config");
        BulletContext context2 = BulletContextManager.Companion.getInstance().getContext(config.getSessionId());
        if (context2 != null && Intrinsics.areEqual(new BooleanParam(context2.getSchemaModelUnion().LIZ, "show_on_success", Boolean.FALSE).getValue(), Boolean.TRUE) && SchemaUtilsKt.getQueryParameterSafely(schemaOrigin, "view_cache_key") == null) {
            schemaOrigin = schemaOrigin.buildUpon().appendQueryParameter("view_cache_key", UUID.randomUUID().toString()).build();
            Intrinsics.checkNotNullExpressionValue(schemaOrigin, "schema.buildUpon()\n     …                 .build()");
        }
        final PopupFragmentConfig popupFragmentConfig = new PopupFragmentConfig(getBid(), schemaOrigin, config.getBundle(), context);
        final LoggerContext loggerContext = new LoggerContext();
        loggerContext.pushStage("session_id", config.getSessionId());
        loggerContext.pushStage("callId", config.getCallId());
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        Pair[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to("isScanOpen", Boolean.valueOf(popupFragmentConfig.isScanOpen()));
        pairArr[1] = TuplesKt.to("isDelayOpen", Boolean.valueOf(popupFragmentConfig.isDelayOpen()));
        boolean z2 = context instanceof Activity;
        if (z2 && (activity2 = (Activity) context) != null && activity2.isFinishing()) {
            z = true;
        } else {
            z = false;
        }
        pairArr[2] = TuplesKt.to("isActivityFinish", Boolean.valueOf(z));
        pairArr[3] = TuplesKt.to("isShowOnSuccess", Boolean.valueOf(popupFragmentConfig.showOnSuccess()));
        hybridLogger.i("XPopup", "popup service show", MapsKt__MapsKt.mapOf(pairArr), loggerContext);
        if (popupFragmentConfig.isScanOpen() || popupFragmentConfig.isDelayOpen() || (z2 && (activity = (Activity) context) != null && activity.isFinishing())) {
            BulletLogger bulletLogger = BulletLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("lazy show ");
            sb.append(schemaOrigin);
            bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "XPopup");
            Context applicationContext = context.getApplicationContext();
            if ((applicationContext instanceof Application) && (application = (Application) applicationContext) != 0) {
                this.b = true;
                this.c = config;
                if (this.a == null) {
                    ?? r0 = new Application.ActivityLifecycleCallbacks() { // from class: X.0pwI
                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public final void onActivityCreated(Activity activity3, Bundle bundle) {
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
                                UIShowConfig uIShowConfig = this.a.c;
                                if (uIShowConfig != null) {
                                    this.a.LJJLIIIJLLLLLLLZ(activity3, schemaOrigin, uIShowConfig);
                                }
                                this.a.b = false;
                                this.a.c = null;
                            }
                        }
                    };
                    this.a = r0;
                    application.registerActivityLifecycleCallbacks(r0);
                }
                hybridLogger.i("XRouter", "create popup container successfully", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("schema", schemaOrigin.toString())), loggerContext);
                return true;
            }
            hybridLogger.e("XRouter", "create popup container failed", MapsKt__MapsKt.mapOf(TuplesKt.to(MiPushCommandMessage.KEY_REASON, "application is null"), TuplesKt.to("schema", schemaOrigin.toString())), loggerContext);
            return false;
        }
        if (popupFragmentConfig.showOnSuccess() && (iPreRenderService = (IPreRenderService) StandardServiceManager.INSTANCE.get(getBid(), IPreRenderService.class)) != null) {
            if ((iPreRenderService instanceof IPreRenderServiceWithBundle) && (iPreRenderServiceWithBundle = (IPreRenderServiceWithBundle) iPreRenderService) != null) {
                hybridLogger.i("XRouter", "popup with show_on_success, start preRender", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("schema", schemaOrigin.toString())), loggerContext);
                iPreRenderServiceWithBundle.preRender(schemaOrigin, config.getBundle(), context, new IPreRenderCallback() { // from class: X.0pwN
                    @Override // com.bytedance.ies.bullet.service.base.IPreRenderCallback
                    public final void onSuccess(String sessinId) {
                        Activity activity3;
                        Intrinsics.checkNotNullParameter(sessinId, "sessinId");
                        HybridLogger.INSTANCE.i("XRouter", "popup with show_on_success, preRender success", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("schema", schemaOrigin.toString())), loggerContext);
                        Context context3 = context;
                        if ((context3 instanceof Activity) && (activity3 = (Activity) context3) != null && activity3.isFinishing()) {
                            IBulletUILifecycleListener lifecycleListener = config.getLifecycleListener();
                            if (lifecycleListener != null) {
                                lifecycleListener.onLoadFailed(null, new ActivityFinishedException());
                                return;
                            }
                            return;
                        }
                        final Uri uri2 = schemaOrigin;
                        final LoggerContext loggerContext2 = loggerContext;
                        final PopupFragmentConfig popupFragmentConfig2 = popupFragmentConfig;
                        final AnnieXPopUpService annieXPopUpService = this;
                        final Context context4 = context;
                        final UIShowConfig uIShowConfig = config;
                        EventCenter.registerJsEventSubscriber("pageReady", new JsEventSubscriber() { // from class: X.0pwO
                            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
                            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                                String string;
                                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                                XReadableMap params = jsEvent.getParams();
                                if (params == null || (string = params.getString("code")) == null) {
                                    string = "0";
                                }
                                HybridLogger.INSTANCE.i("XRouter", "popup with show_on_success, receive pageReady event", MapsKt__MapsKt.mapOf(TuplesKt.to("schema", uri2.toString()), TuplesKt.to("code", string)), loggerContext2);
                                if (Intrinsics.areEqual(ProfileManager.VERSION, string)) {
                                    popupFragmentConfig2.getBundle().putString("prerender", ProfileManager.VERSION);
                                    annieXPopUpService.LJJLIIIJLLLLLLLZ(context4, uri2, uIShowConfig);
                                }
                                EventCenter.unregisterJsEventSubscriber("pageReady", this);
                            }
                        }, sessinId);
                    }

                    @Override // com.bytedance.ies.bullet.service.base.IPreRenderCallback
                    public final void onFailed(PoolResult result, String str) {
                        String str2;
                        Intrinsics.checkNotNullParameter(result, "result");
                        HybridLogger hybridLogger2 = HybridLogger.INSTANCE;
                        Pair[] pairArr2 = new Pair[2];
                        if (str == null) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        pairArr2[0] = TuplesKt.to("errorMsg", str2);
                        pairArr2[1] = TuplesKt.to("schema", schemaOrigin.toString());
                        hybridLogger2.i("XRouter", "popup with show_on_success, preRender failed", MapsKt__MapsKt.mapOf(pairArr2), loggerContext);
                        IBulletUILifecycleListener lifecycleListener = config.getLifecycleListener();
                        if (lifecycleListener != null) {
                            lifecycleListener.onLoadFailed(null, new PreRenderFailedException(str));
                        }
                    }
                });
                return true;
            }
            IBulletUILifecycleListener lifecycleListener = config.getLifecycleListener();
            if (lifecycleListener != null) {
                lifecycleListener.onLoadFailed(null, new RuntimeException("invalid IPreRenderServiceWithBundle"));
            }
            return false;
        }
        return LJJLIIIJLLLLLLLZ(context, schemaOrigin, config);
    }
}
