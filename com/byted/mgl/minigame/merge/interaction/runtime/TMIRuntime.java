package com.byted.mgl.minigame.merge.interaction.runtime;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.appbase.base.bdptask.BdpHandler;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.AbsentValue;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Event;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.exit.ExitReason;
import com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.minigame.merge.appbase.i18n.DynamicAppAssetsCompat;
import com.bytedance.unisus.unicorn.ObjectSerializer;
import com.bytedance.unisus.uniservice.base_bundle.BaseBundleModel;
import com.he.jsbinding.JsObject;
import com.he.jsbinding.JsScopedContext;
import com.minigame.merge.miniapp.WebViewManager;
import com.minigame.merge.miniapp.jsbridge.MiniGameV8Env;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.tt.miniapp.IJsRuntimeDebugger;
import com.tt.miniapp.IJsRuntimeProfiler;
import com.tt.miniapp.jsbridge.JsRuntime;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapp.jsbridge.JsThreadCallback;
import com.tt.miniapp.jsbridge.JscType;
import com.tt.miniapp.monitor.thread.ThreadMonitor;
import com.tt.miniapp.report.timeline.TLPoint;
import com.tt.miniapp.report.timeline.TLPointCache;
import com.tt.miniapp.util.JsRuntimeErrorReporter;
import com.tt.miniapp.util.ProcessUtils;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS424S0000000_11;
import kotlin.jvm.internal.ALambdaS187S1100000_11;
import kotlin.jvm.internal.ALambdaS3S2102000_11;
import kotlin.jvm.internal.ALambdaS587S0200000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.ALambdaS998S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class TMIRuntime extends JsRuntime {
    public static final Companion Companion = new Companion();
    public BdpAppContext mAppContext;
    public MiniAppFileDao mBindFileDao;
    public InteractionGameThread mGameThread;
    public final AbsentValue<Handler> mLynxJsHandler;
    public final AbsentValue<Long> mNapiEnvValue;
    public final TLPointCache tlPointCache;
    public final JsThreadCallback tmiJscCallback;

    @JvmStatic
    public static final TMIRuntime create(BdpAppContext bdpAppContext) {
        return Companion.create(bdpAppContext);
    }

    @Override // com.tt.miniapp.jsbridge.JsRuntime
    public IJsRuntimeDebugger getDebugger() {
        return null;
    }

    @Override // com.tt.miniapp.jsbridge.JsRuntime
    public String getJsCoreFileName() {
        return "tmg-core.js";
    }

    @Override // com.tt.miniapp.jsbridge.JsRuntime
    public IJsRuntimeProfiler getProfiler() {
        return null;
    }

    @Override // com.tt.miniapp.jsbridge.JsRuntime
    public BdpAppContext getAppContext() {
        return this.mAppContext;
    }

    public final AbsentValue<Handler> getMLynxJsHandler() {
        return this.mLynxJsHandler;
    }

    public final AbsentValue<Long> getMNapiEnvValue() {
        return this.mNapiEnvValue;
    }

    @Override // com.tt.miniapp.jsbridge.JsRuntime
    public void jscQuit() {
        ThreadMonitor.removeLooper(this.mAppContext, "JSC");
    }

    @Override // com.tt.miniapp.jsbridge.JsRuntime
    public boolean inJsThread() {
        Thread looperThread;
        Looper looper;
        Thread threadCurrentThread = ThreadMethodProxy.currentThread();
        BdpHandler mJsThreadHandler = getMJsThreadHandler();
        if (mJsThreadHandler != null && (looper = mJsThreadHandler.getLooper()) != null) {
            looperThread = ThreadMethodProxy.getLooperThread(looper);
        } else {
            looperThread = null;
        }
        if (threadCurrentThread == looperThread) {
            return true;
        }
        return false;
    }

    public final boolean isBackground() {
        ForeBackgroundService foreBackgroundService;
        BdpAppContext bdpAppContext = this.mAppContext;
        if (bdpAppContext != null && (foreBackgroundService = (ForeBackgroundService) bdpAppContext.getService(ForeBackgroundService.class)) != null) {
            return foreBackgroundService.isBackground();
        }
        return false;
    }

    @Override // com.tt.miniapp.jsbridge.JsRuntime
    public void loadCoreJsStart() {
        TLPointCache tLPointCache = this.tlPointCache;
        TLPoint tLPoint = new TLPoint("load_coreJs_begin");
        tLPoint.extra = new Callable() { // from class: com.byted.mgl.minigame.merge.interaction.runtime.TMIRuntime$loadCoreJsStart$1$1
            @Override // java.util.concurrent.Callable
            public final JSONObject call() {
                return new JSONObject().put("file_path", this.this$0.getJsCoreFileName());
            }
        };
        tLPointCache.addPoint(tLPoint);
    }

    @Override // com.tt.miniapp.jsbridge.JsRuntime
    public Chain<Event> jscReady() {
        if (isReleased().get()) {
            return Chain.Companion.create().map(AFLambdaS424S0000000_11.get$arr$(0));
        }
        return Chain.Companion.create().waitIfAbsent(this.mNapiEnvValue).join(new ALambdaS948S0100000_11(this, 4));
    }

    @Override // com.tt.miniapp.jsbridge.JsRuntime
    public void release() {
        Chain<N> map = jscReady().map(new ALambdaS948S0100000_11(this, 5));
        final ALambdaS948S0100000_11 aLambdaS948S0100000_11 = new ALambdaS948S0100000_11(this, 6);
        map.catchJava(Throwable.class, new ICnCall() { // from class: com.byted.mgl.minigame.merge.interaction.runtime.TMIRuntime$release$$inlined$catch$1
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final R call(Throwable param, Flow flow) {
                Function2 function2 = aLambdaS948S0100000_11;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return (R) function2.invoke(flow, param);
            }
        }).start();
    }

    @Override // com.tt.miniapp.jsbridge.JsRuntime
    public Function1<ObjectSerializer, Unit> getInitV8Env(BaseBundleModel baseBundle) {
        Intrinsics.checkNotNullParameter(baseBundle, "baseBundle");
        return MiniGameV8Env.LIZ(baseBundle, false, false);
    }

    @Override // com.tt.miniapp.jsbridge.JsRuntime
    public JSONObject getRuntimeV8Env(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        return MiniGameV8Env.LIZIZ(appContext);
    }

    @Override // com.tt.miniapp.jsbridge.JsRuntime
    public void jscFatal(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        BdpPool.execute(BdpTask.TaskType.IO, new ALambdaS187S1100000_11(this, msg, 0));
    }

    @Override // com.tt.miniapp.jsbridge.JsRuntime
    public Chain<Event> prepareEnv(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        return super.prepareEnv(appContext).map(new ALambdaS587S0200000_11(appContext, this, 4));
    }

    public static final class Companion {
        @JvmStatic
        public final TMIRuntime create(BdpAppContext appContext) {
            Intrinsics.checkNotNullParameter(appContext, "appContext");
            TLPoint tLPoint = new TLPoint("create_jsEngine_begin");
            TMIRuntime tMIRuntime = new TMIRuntime(appContext, ((JsRuntimeService) appContext.getService(JsRuntimeService.class)).bindBaseBundle());
            TLPoint tLPoint2 = new TLPoint("create_jsEngine_end");
            tMIRuntime.tlPointCache.addNoClearPoint(tLPoint);
            tMIRuntime.tlPointCache.addNoClearPoint(tLPoint2);
            return tMIRuntime;
        }
    }

    public final void bindAppContext(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.mAppContext = appContext;
        logInfo("TMIRuntime", "bindAppContext");
        this.jsBridge.bindAppContext(appContext);
        jscReady().certain(new ALambdaS998S0100000_11(this, 0)).start();
    }

    public final synchronized void bindMiniFileDao(MiniAppFileDao fileDao) {
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        if (Intrinsics.areEqual(this.mBindFileDao, fileDao)) {
            return;
        }
        if (this.mBindFileDao != null && this.mAppContext != null) {
            throw new Event("can not rebound fileDao!");
        }
        this.mBindFileDao = fileDao;
        getJscLoader().bindFileDao(fileDao);
    }

    @Override // com.tt.miniapp.jsbridge.JsRuntime
    public void exeJscRunError(Throwable e) {
        Intrinsics.checkNotNullParameter(e, "e");
        JsRuntimeErrorReporter jsRuntimeErrorReporter = JsRuntimeErrorReporter.getInstance();
        BdpAppContext bdpAppContext = this.mAppContext;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("js context run fail: ");
        sb.append(e);
        jsRuntimeErrorReporter.report(bdpAppContext, StringBuilderCache.release(sb), "unCaughtScriptError");
    }

    public final void finishGame(String str) {
        BdpAppContext bdpAppContext;
        if (ProcessUtils.isMainProcess(this.context) && (bdpAppContext = this.mAppContext) != null) {
            ThreadMonitor.removeLooper(bdpAppContext, "JSC");
            ((LaunchScheduler) bdpAppContext.getService(LaunchScheduler.class)).tryFinishApp(1000, ExitReason.JS_ENGINE_FAILURE, str);
        }
    }

    public final void setupSharedThread(long j) {
        if (j < 0 || this.mGameThread != null) {
            return;
        }
        synchronized (this) {
            if (this.mGameThread != null) {
                return;
            }
            InteractionGameThread interactionGameThread = new InteractionGameThread(j, this.tmiJscCallback);
            interactionGameThread.initJsContextByNapi();
            this.mGameThread = interactionGameThread;
        }
    }

    @Override // com.tt.miniapp.jsbridge.JsRuntime
    public void jscSetUp(JsScopedContext ctx, JsObject global) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(global, "global");
        JsObject jsObjectCreateObject = ctx.createObject();
        jsObjectCreateObject.set("techType", 17);
        global.set("nativeTMAConfig", jsObjectCreateObject);
    }

    public TMIRuntime(BdpAppContext bdpAppContext, BaseBundleModel baseBundleModel) {
        super(bdpAppContext.getApplicationContext(), baseBundleModel, JscType.Tmi.INSTANCE);
        this.mNapiEnvValue = new AbsentValue<>();
        this.mLynxJsHandler = new AbsentValue<>();
        this.tlPointCache = new TLPointCache();
        BdpLogger.i("TMIRuntime", "init TMIRuntime");
        Context context = this.context;
        if (context != null) {
            DynamicAppAssetsCompat.ensureDynamicFeatureAssets(context, context.getAssets());
        }
        this.tmiJscCallback = new TMIRuntime$tmiJscCallback$1(this, baseBundleModel);
    }

    @Override // com.tt.miniapp.jsbridge.JsRuntime
    public void loadCoreJsEnd(JsScopedContext ctx, Throwable th) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        BdpLogger.d("TMIRuntime", "load coreJs end");
        super.loadCoreJsEnd(ctx, th);
        if (th == null) {
            TLPointCache tLPointCache = this.tlPointCache;
            TLPoint tLPoint = new TLPoint("load_coreJs_end");
            tLPoint.extra = new Callable() { // from class: com.byted.mgl.minigame.merge.interaction.runtime.TMIRuntime$loadCoreJsEnd$1$1
                @Override // java.util.concurrent.Callable
                public final JSONObject call() {
                    return new JSONObject().put("file_path", this.this$0.getJsCoreFileName());
                }
            };
            tLPointCache.addPoint(tLPoint);
        }
    }

    @Override // com.tt.miniapp.jsbridge.JsRuntime
    public void publish(final String event, final String str, final int i) {
        String strSubstring;
        Intrinsics.checkNotNullParameter(event, "event");
        BdpLogger.d("TMIRuntime", "invoke publish");
        if (str != null && str.length() > 120) {
            strSubstring = str.substring(0, 120);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        } else {
            strSubstring = str;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("JsBridge.publish(");
        sb.append(event);
        sb.append("),webId:");
        sb.append(i);
        sb.append(",param:");
        sb.append(strSubstring);
        BdpPool.directRun(StringBuilderCache.release(sb), new Callable() { // from class: com.byted.mgl.minigame.merge.interaction.runtime.TMIRuntime.publish.1
            @Override // java.util.concurrent.Callable
            public final Void call() {
                try {
                    BdpAppContext bdpAppContext = TMIRuntime.this.mAppContext;
                    Intrinsics.checkNotNull(bdpAppContext);
                    ((WebViewManager) bdpAppContext.getService(WebViewManager.class)).publish(i, event, str);
                    return null;
                } catch (Exception e) {
                    BdpLogger.printStacktrace(e);
                    return null;
                }
            }
        });
    }

    @Override // com.tt.miniapp.jsbridge.JsRuntime
    public void sendJscRunError(String str, String str2, int i, int i2) {
        BdpPool.execute(BdpTask.TaskType.IO, new ALambdaS3S2102000_11(this, str, str2, i, i2, 0));
    }
}
