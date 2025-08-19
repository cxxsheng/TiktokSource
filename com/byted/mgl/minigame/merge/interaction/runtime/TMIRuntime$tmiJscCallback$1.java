package com.byted.mgl.minigame.merge.interaction.runtime;

import android.os.Process;
import com.bytedance.bdp.appbase.base.bdptask.BdpHandler;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.errorcode.ErrorCode;
import com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.unisus.unicorn.BufferPool;
import com.bytedance.unisus.unicorn.ObjectSerializer;
import com.bytedance.unisus.unicorn.V8Serializer;
import com.bytedance.unisus.uniservice.base_bundle.BaseBundleModel;
import com.he.jsbinding.JsEngine;
import com.he.jsbinding.JsObject;
import com.he.jsbinding.JsScopedContext;
import com.tt.miniapp.cpu.JatoController;
import com.tt.miniapp.jsbridge.JsObjectSerializer;
import com.tt.miniapp.jsbridge.JsRuntime;
import com.tt.miniapp.jsbridge.JsThreadCallback;
import java.nio.ByteBuffer;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes4.dex */
public final class TMIRuntime$tmiJscCallback$1 implements JsThreadCallback, JsEngine.Observer {
    public final /* synthetic */ BaseBundleModel $baseBundle;
    public final /* synthetic */ TMIRuntime this$0;

    @Override // com.tt.miniapp.jsbridge.JsThreadCallback
    public void cleanup() {
        this.this$0.logInfo("JsRuntime", "#cleanup");
        TMIRuntime tMIRuntime = this.this$0;
        tMIRuntime.mGameThread = null;
        tMIRuntime.setMJsThreadHandler(null);
        this.this$0.jscQuit();
    }

    @Override // com.tt.miniapp.jsbridge.JsThreadCallback
    public void createJsEngineFailed(Throwable e) throws JSONException {
        Intrinsics.checkNotNullParameter(e, "e");
        this.this$0.logError("JsRuntime", "#createJsEngineFailed", e);
        this.this$0.getMJscLoadValue().setValueIfAbsent(new ErrorCodeEvent(ErrorCode.JSCORE.TMA_JS_ENGINE_ERROR, "createJsEngineFailed", e, null));
        this.this$0.uploadEngineCreateError(e);
    }

    public final void onFatalErrorEvent(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        TMIRuntime tMIRuntime = this.this$0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#onFatalErrorEventv (js engine fatal error) msg=");
        sb.append(msg);
        tMIRuntime.logError("JsRuntime", StringBuilderCache.release(sb));
        this.this$0.getMJscLoadValue().setValueIfAbsent(new ErrorCodeEvent(ErrorCode.JSCORE.TMA_JS_ENGINE_ERROR, msg, null, null));
        this.this$0.setMJsEngine(null);
        this.this$0.jsBridge.release();
        TMIRuntime tMIRuntime2 = this.this$0;
        if (tMIRuntime2.mGameThread != null) {
            tMIRuntime2.mGameThread = null;
        }
        if (tMIRuntime2.getMJsThreadHandler() != null) {
            this.this$0.setMJsThreadHandler(null);
        }
        this.this$0.jscFatal(msg);
    }

    @Override // com.tt.miniapp.jsbridge.JsThreadCallback
    public void setup(JsEngine engine) throws SecurityException, IllegalArgumentException {
        Intrinsics.checkNotNullParameter(engine, "engine");
        this.this$0.getCreateInfo().setJsCoreStartTs(System.currentTimeMillis());
        TMIRuntime tMIRuntime = this.this$0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#setup jsc=");
        sb.append(this.this$0);
        tMIRuntime.logError("JsRuntime", StringBuilderCache.release(sb));
        BdpHandler bdpHandler = new BdpHandler();
        QmiHandler.setName2(bdpHandler, "TMIRuntime$tmiJscCallback$1_setup_handler");
        BdpHandler bdpHandler2 = bdpHandler;
        bdpHandler2.name = "JscHandler";
        this.this$0.setMJsThreadHandler(bdpHandler2);
        this.this$0.setMJsEngine(engine);
        Process.setThreadPriority(-20);
        JatoController.bindBigCore();
        engine.setObserver(this);
        final TMIRuntime tMIRuntime2 = this.this$0;
        final BaseBundleModel baseBundleModel = this.$baseBundle;
        engine.run(new JsEngine.ScopeCallback() { // from class: com.byted.mgl.minigame.merge.interaction.runtime.TMIRuntime$tmiJscCallback$1$setup$1
            @Override // com.he.jsbinding.JsEngine.ScopeCallback
            public final void run(JsScopedContext jsScopedContext) throws SecurityException {
                ErrorCodeEvent errorCodeEvent;
                JsObject jsObjectGlobal = jsScopedContext.global();
                Function1<ObjectSerializer, Unit> initV8Env = tMIRuntime2.getInitV8Env(baseBundleModel);
                try {
                    ByteBuffer byteBufferAlloc = BufferPool.alloc();
                    try {
                        V8Serializer v8Serializer = new V8Serializer(byteBufferAlloc, 1);
                        v8Serializer.value((Function1<? super ObjectSerializer, Unit>) initV8Env);
                        jsScopedContext.pushSerialized(v8Serializer.crop());
                        BufferPool.release(byteBufferAlloc);
                    } catch (Throwable th) {
                        BufferPool.release(byteBufferAlloc);
                        throw th;
                    }
                } catch (Throwable th2) {
                    BdpLogger.e("JsRuntime", th2);
                    new JsObjectSerializer(jsScopedContext).value((Function1<? super ObjectSerializer, Unit>) initV8Env);
                }
                jsObjectGlobal.set("Env");
                JsObject ttJSCore = jsScopedContext.createObject();
                JsRuntime.Companion companion = JsRuntime.Companion;
                Intrinsics.checkNotNullExpressionValue(ttJSCore, "ttJSCore");
                companion.registerFuntions2Js(jsScopedContext, ttJSCore, tMIRuntime2.jsBridge);
                jsObjectGlobal.set("ttJSCore", ttJSCore);
                tMIRuntime2.jscSetUp(jsScopedContext, jsObjectGlobal);
                tMIRuntime2.loadCoreJsStart();
                try {
                    tMIRuntime2.loadCoreJs(jsScopedContext);
                    errorCodeEvent = null;
                } catch (Throwable th3) {
                    errorCodeEvent = new ErrorCodeEvent(ErrorCode.JSCORE.TMA_CORE_EXECUTE_ERROR, "loadCoreJs Failed", th3, null);
                }
                tMIRuntime2.loadCoreJsEnd(jsScopedContext, errorCodeEvent);
                if (errorCodeEvent == null) {
                    tMIRuntime2.logInfo("JsRuntime", "#setup (loadCoreJs success)");
                } else {
                    tMIRuntime2.sendJscRunError(errorCodeEvent.toString(), "unCaughtScriptError", 0, 0);
                    tMIRuntime2.logError("JsRuntime", "##setup (loadCoreJs failed)", errorCodeEvent);
                }
                tMIRuntime2.getCreateInfo().setJsCoreEndTs(System.currentTimeMillis());
                tMIRuntime2.getMJscLoadValue().setValueIfAbsent(errorCodeEvent);
            }
        });
    }

    public TMIRuntime$tmiJscCallback$1(TMIRuntime tMIRuntime, BaseBundleModel baseBundleModel) {
        this.this$0 = tMIRuntime;
        this.$baseBundle = baseBundleModel;
    }

    @Override // com.he.jsbinding.JsEngine.Observer
    public void onEvent(int i, String str) {
        if (i == 1 && this.this$0.getHandleJsMemoryLow()) {
            if (str == null) {
                str = "unknown error";
            }
            onFatalErrorEvent(str);
        }
    }
}
