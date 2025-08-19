package com.bytedance.android.ad.sheo.p003native;

import android.content.Context;
import android.os.Handler;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.sheo.ComponentFactory;
import com.bytedance.android.ad.sheo.JSBHandler;
import com.bytedance.android.ad.sheo.JSBResult;
import com.bytedance.android.ad.sheo.SHComponent;
import com.bytedance.android.ad.sheo.SHEngine;
import com.bytedance.android.ad.sheo.SHLogger;
import com.bytedance.android.ad.sheo.SHMonitor;
import com.bytedance.android.ad.sheo.SHRootLayout;
import com.bytedance.android.ad.sheo.components.GradientInfo;
import com.bytedance.android.ad.sheo.p003native.SheoNative;
import com.bytedance.android.ad.sheo.utils.SHUtils;
import com.bytedance.android.ad.sheo.utils.TextMeasureTool;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.RandomKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class SheoNative {
    public final Lazy componentFactory$delegate;
    public final Map<String, SHComponent<?>> componentGlobalMap;
    public final Context context;
    public final SHEngine engine;
    public final Handler handler;
    public final int instanceId;
    public boolean isReleased;
    public JSBHandler jsbHandler;
    public final SHMonitor monitor;
    public final Lazy textMeasureTool$delegate;

    private final native void releaseInstance(int i);

    public final native void applyLayout(int i);

    public final native void clearVideoTimerJobs(int i);

    public final native SHComponent<View> createComponentTree(int i);

    public final native void executeTimeoutJob(int i, int i2);

    public final native void executeVideoTimerJob(int i, int i2);

    public final native void handleKeyPathResult(int i, String str, long j);

    public final native void handleResult(int i, String str, long j);

    public final native void initContainerSize(int i, float f, float f2, int i2, int i3);

    public final native void initNode(int i);

    public final native void initSHEngine(int i, boolean z, boolean z2);

    public final native void loadTemplate(int i, String str);

    public final native void markDirty(int i, String str);

    public final native void sendClickEvent(int i, String str);

    public final native void sendEvent(int i, String str, String str2);

    public final native void sendSwiperEvent(int i, String str, int i2);

    public final native void setData(int i, String str, String str2);

    public final native void setScreenWidth(int i, float f);

    public final native void triggerInitEvent(int i);

    public final native void updateEnv(int i);

    public final native void updateLayout(int i, float f, float f2, int i2, int i3);

    public final Map<String, SHComponent<?>> getComponentGlobalMap() {
        return this.componentGlobalMap;
    }

    public final Context getContext() {
        return this.context;
    }

    public final SHEngine getEngine() {
        return this.engine;
    }

    public final int getId() {
        return this.instanceId;
    }

    public final JSBHandler getJSBHandler() {
        return this.jsbHandler;
    }

    private final ComponentFactory getComponentFactory() {
        return (ComponentFactory) this.componentFactory$delegate.getValue();
    }

    private final TextMeasureTool getTextMeasureTool() {
        return (TextMeasureTool) this.textMeasureTool$delegate.getValue();
    }

    private final void removeRootView() {
        SHRootLayout rootLayout$sheo_core_release = this.engine.getRootLayout$sheo_core_release();
        if (rootLayout$sheo_core_release != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(rootLayout$sheo_core_release);
        }
    }

    public final void release() {
        this.isReleased = true;
        releaseInstance(this.instanceId);
        QmiHandler.removeCallbacksAndMessages2(this.handler, null);
    }

    public final void setJSBHandler(JSBHandler jSBHandler) {
        this.jsbHandler = jSBHandler;
    }

    private final void sendALog(String str) {
        SHLogger.INSTANCE.printConsoleLog(str);
    }

    private final void addRootView(SHComponent<?> sHComponent) {
        SHRootLayout rootLayout$sheo_core_release = this.engine.getRootLayout$sheo_core_release();
        if (rootLayout$sheo_core_release != null) {
            rootLayout$sheo_core_release.addView(sHComponent.getView());
        }
    }

    private final SHComponent<?> findComponentById(String str) {
        return this.componentGlobalMap.get(str);
    }

    private final void monitor(String str, String str2) {
        this.monitor.traceCustomEvent(str, str2);
    }

    private final void setTimeout(long j, final int i) {
        this.handler.postDelayed(new Runnable() { // from class: X.18m5
            @Override // java.lang.Runnable
            public final void run() {
                SheoNative.setTimeout$lambda$1(this.a, i);
            }
        }, j);
    }

    public static final void setTimeout$lambda$1(SheoNative this$0, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.isReleased) {
            return;
        }
        this$0.executeTimeoutJob(this$0.instanceId, i);
    }

    private final void updateComponentProperty(String str, int i, Object obj) {
        SHLogger sHLogger = SHLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateComponentProperty: componentId: ");
        sb.append(str);
        sb.append(" propertyIndex: ");
        sb.append(i);
        sb.append(", value: ");
        sb.append(obj);
        sHLogger.alogI(StringBuilderCache.release(sb));
        SHComponent<?> sHComponent = this.componentGlobalMap.get(str);
        if (sHComponent != null) {
            SHComponent.updateProperty$default(sHComponent, i, obj, false, 4, null);
        }
    }

    public SheoNative(Context context, SHMonitor monitor, SHEngine engine) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(monitor, "monitor");
        Intrinsics.checkNotNullParameter(engine, "engine");
        this.context = context;
        this.monitor = monitor;
        this.engine = engine;
        this.componentGlobalMap = new LinkedHashMap();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SheoNative_<init>_handler");
        this.handler = transmitHandler;
        this.instanceId = RandomKt.Random(10000).nextInt() + hashCode();
        this.componentFactory$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(21));
        this.textMeasureTool$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 6));
    }

    private final void callJSB(final String str, String str2, final long j) {
        JSONObject jSONObject;
        try {
            if (str2.length() == 0) {
                jSONObject = new JSONObject();
            } else {
                jSONObject = new JSONObject(str2);
            }
            JSBHandler jSBHandler = this.jsbHandler;
            if (jSBHandler != null) {
                jSBHandler.handleJSB(str, jSONObject, new JSBResult() { // from class: com.bytedance.android.ad.sheo.native.SheoNative.callJSB.1
                    @Override // com.bytedance.android.ad.sheo.JSBResult
                    public void onResult(JSONObject jSONObject2) {
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                        if (SheoNative.this.isReleased) {
                            return;
                        }
                        SHLogger sHLogger = SHLogger.INSTANCE;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("callJSB,name: ");
                        sb.append(str);
                        sb.append(", result: ");
                        sb.append(jSONObject2);
                        sHLogger.logD(StringBuilderCache.release(sb));
                        SheoNative sheoNative = SheoNative.this;
                        int i = sheoNative.instanceId;
                        if (jSONObject2 == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2)) == null) {
                            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "{}";
                        }
                        sheoNative.handleResult(i, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, j);
                    }
                });
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ad.sheo.nat23.SheoNative", "callJSB", "java/lang/Exception", ProfileManager.VERSION);
            SHLogger sHLogger = SHLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("callJSB error: ");
            sb.append(e.getMessage());
            sHLogger.alogE(StringBuilderCache.release(sb));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    private final void startVideoTimerTask(long j, int i, int[] iArr, int[] iArr2) {
        String str;
        if (i == 0) {
            str = "mannor.getVideoProgressTime";
        } else {
            str = "mannor.getLivePreviewDuration";
        }
        postVideoTimerTask(j, str, ArraysKt___ArraysKt.toMutableList(iArr), ArraysKt___ArraysKt.toMutableList(iArr2));
    }

    private final void postVideoTimerTask(final long j, final String str, final List<Integer> list, final List<Integer> list2) {
        if (!this.isReleased && !list.isEmpty() && !list2.isEmpty()) {
            this.handler.postDelayed(new Runnable() { // from class: X.18m4
                @Override // java.lang.Runnable
                public final void run() {
                    SheoNative.postVideoTimerTask$lambda$0(this.a, str, j, list, list2);
                }
            }, j);
        }
    }

    private final void callJSBWithKeyPath(final String str, String str2, String str3, final long j) throws JSONException {
        JSONObject jSONObject;
        JSONArray jSONArray;
        try {
            if (str2.length() == 0) {
                jSONObject = new JSONObject();
            } else {
                jSONObject = new JSONObject(str2);
            }
            if (str3.length() == 0) {
                jSONArray = new JSONArray();
            } else {
                jSONArray = new JSONArray(str3);
            }
            final Object[] objArr = new Object[0];
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                Object obj = jSONArray.get(i);
                Intrinsics.checkNotNullExpressionValue(obj, "keyPathArray[i]");
                objArr[i] = obj;
            }
            JSBHandler jSBHandler = this.jsbHandler;
            if (jSBHandler != null) {
                jSBHandler.handleJSB(str, jSONObject, new JSBResult() { // from class: com.bytedance.android.ad.sheo.native.SheoNative.callJSBWithKeyPath.1
                    @Override // com.bytedance.android.ad.sheo.JSBResult
                    public void onResult(JSONObject jSONObject2) throws JSONException {
                        if (SheoNative.this.isReleased) {
                            return;
                        }
                        SHLogger sHLogger = SHLogger.INSTANCE;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("callJSBWithKeyPath,name: ");
                        sb.append(str);
                        sb.append(", result: ");
                        sb.append(jSONObject2);
                        sHLogger.logD(StringBuilderCache.release(sb));
                        Object valueByJsonPath = SHUtils.INSTANCE.getValueByJsonPath(jSONObject2, objArr);
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("data", valueByJsonPath);
                        SheoNative sheoNative = SheoNative.this;
                        int i2 = sheoNative.instanceId;
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3);
                        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "wrappedJsonResult.toString()");
                        sheoNative.handleKeyPathResult(i2, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, j);
                    }
                });
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ad.sheo.nat23.SheoNative", "callJSBWithKeyPath", "java/lang/Exception", ProfileManager.VERSION);
            SHLogger sHLogger = SHLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("callJSB error: ");
            sb.append(e.getMessage());
            sHLogger.alogE(StringBuilderCache.release(sb));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static final void postVideoTimerTask$lambda$0(final SheoNative this$0, final String jsbName, long j, final List triggerList, final List taskList) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(jsbName, "$jsbName");
        Intrinsics.checkNotNullParameter(triggerList, "$triggerList");
        Intrinsics.checkNotNullParameter(taskList, "$taskList");
        if (this$0.isReleased) {
            return;
        }
        JSBHandler jSBHandler = this$0.jsbHandler;
        if (jSBHandler != null) {
            jSBHandler.handleJSB(jsbName, null, new JSBResult() { // from class: com.bytedance.android.ad.sheo.native.SheoNative$postVideoTimerTask$1$1
                /* JADX WARN: Removed duplicated region for block: B:14:0x0030  */
                @Override // com.bytedance.android.ad.sheo.JSBResult
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public void onResult(org.json.JSONObject r7) {
                    /*
                        r6 = this;
                        com.bytedance.android.ad.sheo.native.SheoNative r0 = r6.this$0
                        boolean r0 = r0.isReleased
                        if (r0 == 0) goto L7
                        return
                    L7:
                        if (r7 == 0) goto L8d
                        java.lang.String r0 = "code"
                        int r1 = r7.optInt(r0)
                        r0 = 1
                        if (r1 != r0) goto L8d
                        java.lang.String r1 = r2
                        java.lang.String r0 = "mannor.getVideoProgressTime"
                        boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                        java.lang.String r0 = "data"
                        if (r1 == 0) goto L6a
                        org.json.JSONObject r1 = r7.optJSONObject(r0)
                        if (r1 == 0) goto L7b
                        java.lang.String r0 = "progress_time"
                        int r0 = r1.optInt(r0)
                        java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
                    L2e:
                        if (r5 == 0) goto L7b
                        java.util.List<java.lang.Integer> r0 = r3
                        java.util.Iterator r4 = r0.iterator()
                        java.util.List<java.lang.Integer> r0 = r4
                        java.util.Iterator r3 = r0.iterator()
                    L3c:
                        boolean r0 = r4.hasNext()
                        if (r0 == 0) goto L9e
                        java.lang.Object r0 = r4.next()
                        java.lang.Number r0 = (java.lang.Number) r0
                        int r1 = r0.intValue()
                        java.lang.Object r0 = r3.next()
                        java.lang.Number r0 = (java.lang.Number) r0
                        int r2 = r0.intValue()
                        int r0 = r5.intValue()
                        if (r0 < r1) goto L3c
                        com.bytedance.android.ad.sheo.native.SheoNative r1 = r6.this$0
                        int r0 = r1.instanceId
                        r1.executeVideoTimerJob(r0, r2)
                        r4.remove()
                        r3.remove()
                        goto L3c
                    L6a:
                        org.json.JSONObject r1 = r7.optJSONObject(r0)
                        if (r1 == 0) goto L7b
                        java.lang.String r0 = "duration"
                        int r0 = r1.optInt(r0)
                        java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
                        goto L2e
                    L7b:
                        java.util.List<java.lang.Integer> r0 = r3
                        r0.clear()
                        java.util.List<java.lang.Integer> r0 = r4
                        r0.clear()
                        com.bytedance.android.ad.sheo.native.SheoNative r1 = r6.this$0
                        int r0 = r1.instanceId
                        r1.clearVideoTimerJobs(r0)
                        return
                    L8d:
                        java.util.List<java.lang.Integer> r0 = r3
                        r0.clear()
                        java.util.List<java.lang.Integer> r0 = r4
                        r0.clear()
                        com.bytedance.android.ad.sheo.native.SheoNative r1 = r6.this$0
                        int r0 = r1.instanceId
                        r1.clearVideoTimerJobs(r0)
                    L9e:
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ad.sheo.p003native.SheoNative$postVideoTimerTask$1$1.onResult(org.json.JSONObject):void");
                }
            });
        }
        this$0.postVideoTimerTask(j, jsbName, triggerList, taskList);
    }

    private final SHComponent<?> createComponent(int i, int[] iArr, float[] fArr, String[] strArr, boolean[] zArr, GradientInfo gradientInfo) {
        SHComponent<? extends View> sHComponentCreateComponent = getComponentFactory().createComponent(this.context, this.engine, i);
        if (sHComponentCreateComponent != null) {
            sHComponentCreateComponent.setType(i);
            sHComponentCreateComponent.setNodeId(strArr[0]);
            sHComponentCreateComponent.setIntProperties(iArr);
            sHComponentCreateComponent.setFloatProperties(fArr);
            sHComponentCreateComponent.setStringProperties(strArr);
            sHComponentCreateComponent.setBooleanProperties(zArr);
            sHComponentCreateComponent.setGradientInfo(gradientInfo);
            sHComponentCreateComponent.parseLayoutProps();
            sHComponentCreateComponent.init(this);
            sHComponentCreateComponent.render();
            this.componentGlobalMap.put(sHComponentCreateComponent.getNodeId(), sHComponentCreateComponent);
            return sHComponentCreateComponent;
        }
        return null;
    }

    private final void playComponentAnimation(String str, int i, Object obj, int i2, int i3, int i4) {
        SHLogger sHLogger = SHLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("playComponentAnimation: propertyIndex: ");
        sb.append(i);
        sb.append(", value: ");
        sb.append(obj);
        sb.append(", duration: ");
        sb.append(i2);
        sHLogger.alogI(StringBuilderCache.release(sb));
        SHComponent<?> sHComponentFindComponentById = findComponentById(str);
        if (sHComponentFindComponentById != null) {
            sHComponentFindComponentById.playTransitionAnimation(i, i2, obj, i3, i4);
        }
    }

    private final float[] measureText(String str, float f, int i, int i2, float f2, float f3, float f4, int i3, float f5, int i4) {
        return getTextMeasureTool().measureText(str, f, i, i2, f2, f3, f4, i3, f5, i4);
    }
}
