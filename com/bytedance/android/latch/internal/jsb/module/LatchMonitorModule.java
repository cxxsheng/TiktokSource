package com.bytedance.android.latch.internal.jsb.module;

import X.C1537050pzY;
import X.C1537080pzb;
import X.C1537200pzn;
import X.C1537400q07;
import X.C1537420q09;
import X.C1537480q0F;
import X.C607202Ih;
import X.InterfaceC1527580pkH;
import android.content.Context;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.android.latch.internal.perf.LatchPerfMetricCollector;
import com.bytedance.ies.security.lancet.lynx.LynxBridgeHook;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.jsbridge.LynxMethod;
import com.lynx.jsbridge.LynxModule;
import com.lynx.react.bridge.ReadableMap;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes26.dex */
public final class LatchMonitorModule extends LynxModule {
    public final C1537050pzY params;

    @LynxMethod
    public final void jsbPromiseResult(ReadableMap rm) throws JSONException {
        LynxBridgeHook lynxBridgeHook = LynxBridgeHook.INSTANCE;
        if (lynxBridgeHook.hookParams(this.mContext, new String[]{"com/bytedance/android/latch/internal/jsb/module/LatchMonitorModule", "jsbPromiseResult", "(Lcom/lynx/react/bridge/ReadableMap;)V"}, rm)) {
            return;
        }
        Intrinsics.checkNotNullParameter(rm, "rm");
        int i = rm.getInt("status_code", -1);
        final String callbackId = rm.getString("callbackId", "");
        final C1537420q09 c1537420q09 = new C1537420q09(i, rm.getLong("start", -1L), rm.getLong("end", -1L), rm.getLong("timeoutValue", PageSessionHandleDelay.DEFAULT));
        final C1537200pzn c1537200pzn = this.params.LIZ;
        Intrinsics.checkNotNullExpressionValue(callbackId, "callbackId");
        c1537200pzn.getClass();
        if (!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            C607202Ih.LIZ.post(new Runnable() { // from class: X.0pzr
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    c1537200pzn.LJFF.LIZIZ(callbackId, c1537420q09);
                    C1537200pzn c1537200pzn2 = c1537200pzn;
                    c1537200pzn2.LJFF.LIZJ(c1537200pzn2.LIZ, callbackId, c1537200pzn2.LJI);
                }
            });
        } else {
            c1537200pzn.LJFF.LIZIZ(callbackId, c1537420q09);
            c1537200pzn.LJFF.LIZJ(c1537200pzn.LIZ, callbackId, c1537200pzn.LJI);
        }
        lynxBridgeHook.hookReturn(null);
    }

    @LynxMethod
    public final void result(ReadableMap rm) {
        Number number;
        Number number2;
        String strInvoke;
        Number number3;
        int iIntValue;
        int iIntValue2;
        LynxBridgeHook lynxBridgeHook = LynxBridgeHook.INSTANCE;
        int iIntValue3 = 0;
        if (lynxBridgeHook.hookParams(this.mContext, new String[]{"com/bytedance/android/latch/internal/jsb/module/LatchMonitorModule", "result", "(Lcom/lynx/react/bridge/ReadableMap;)V"}, rm)) {
            return;
        }
        Intrinsics.checkNotNullParameter(rm, "rm");
        HashMap<String, Object> hashMap = rm.toHashMap();
        Object obj = hashMap.get("status_code");
        if (obj instanceof Number) {
            number = (Number) obj;
        } else {
            number = null;
        }
        Object obj2 = hashMap.get("cached");
        if (obj2 instanceof Number) {
            number2 = (Number) obj2;
        } else {
            number2 = null;
        }
        Object obj3 = hashMap.get("err_msg");
        if (obj3 instanceof String) {
            strInvoke = (String) obj3;
        } else {
            strInvoke = null;
        }
        Object obj4 = hashMap.get("timeout");
        if (obj4 instanceof Number) {
            number3 = (Number) obj4;
        } else {
            number3 = null;
        }
        final C1537200pzn c1537200pzn = this.params.LIZ;
        if (number != null) {
            iIntValue = number.intValue();
        } else {
            iIntValue = 0;
        }
        if (number2 != null) {
            iIntValue2 = number2.intValue();
        } else {
            iIntValue2 = 0;
        }
        if (strInvoke == null) {
            strInvoke = "";
        }
        if (number3 != null) {
            iIntValue3 = number3.intValue();
        }
        c1537200pzn.getClass();
        if (!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            final int i = iIntValue;
            final String str = strInvoke;
            final int i2 = iIntValue2;
            final int i3 = iIntValue3;
            C607202Ih.LIZ.post(new Runnable() { // from class: X.0pzp
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String strInvoke2;
                    if (i == -3) {
                        strInvoke2 = c1537200pzn.LJIIIIZZ.invoke();
                    } else {
                        strInvoke2 = str;
                    }
                    C1537480q0F c1537480q0F = new C1537480q0F(i, i2, c1537200pzn.LJ.LJIILLIIL.getDisplayName(), strInvoke2, i3, c1537200pzn.LIZJ);
                    c1537200pzn.LJII.invoke(c1537480q0F);
                    C1537200pzn c1537200pzn2 = c1537200pzn;
                    C1537400q07 c1537400q07 = c1537200pzn2.LJI;
                    if (c1537400q07 != null) {
                        c1537400q07.LJ(c1537200pzn2.LIZ, c1537480q0F);
                    }
                }
            });
        } else {
            if (iIntValue == -3) {
                strInvoke = c1537200pzn.LJIIIIZZ.invoke();
            }
            C1537480q0F c1537480q0F = new C1537480q0F(iIntValue, iIntValue2, c1537200pzn.LJ.LJIILLIIL.getDisplayName(), strInvoke, iIntValue3, c1537200pzn.LIZJ);
            c1537200pzn.LJII.invoke(c1537480q0F);
            C1537400q07 c1537400q07 = c1537200pzn.LJI;
            if (c1537400q07 != null) {
                c1537400q07.LJ(c1537200pzn.LIZ, c1537480q0F);
            }
        }
        lynxBridgeHook.hookReturn(null);
    }

    @LynxMethod
    public final void perfMetric(ReadableMap rm) throws JSONException {
        Number number;
        Map map;
        Map map2;
        long jLongValue;
        Set setKeySet;
        Set setKeySet2;
        if (LynxBridgeHook.INSTANCE.hookParams(this.mContext, new String[]{"com/bytedance/android/latch/internal/jsb/module/LatchMonitorModule", "perfMetric", "(Lcom/lynx/react/bridge/ReadableMap;)V"}, rm)) {
            return;
        }
        Intrinsics.checkNotNullParameter(rm, "rm");
        HashMap<String, Object> hashMap = rm.toHashMap();
        Object obj = hashMap.get("attachCallbackEndTime");
        if (obj instanceof Number) {
            number = (Number) obj;
        } else {
            number = null;
        }
        Object obj2 = hashMap.get("attachCallbackEnd");
        if (obj2 instanceof Map) {
            map = (Map) obj2;
        } else {
            map = null;
        }
        Object obj3 = hashMap.get("receiveJSEvent");
        if (obj3 instanceof Map) {
            map2 = (Map) obj3;
        } else {
            map2 = null;
        }
        C1537200pzn c1537200pzn = this.params.LIZ;
        if (number != null) {
            jLongValue = number.longValue();
        } else {
            jLongValue = 0;
        }
        LatchPerfMetricCollector.LIZ(c1537200pzn.LJ, LatchPerfMetricCollector.PerfPoints.ATTACH_CALLBACK_END_TIME, null, null, jLongValue, 6);
        if (map != null && (setKeySet2 = map.keySet()) != null) {
            for (Object obj4 : setKeySet2) {
                Object obj5 = map.get(obj4);
                if ((obj4 instanceof String) && (obj5 instanceof Number)) {
                    C1537200pzn c1537200pzn2 = this.params.LIZ;
                    String callbackId = (String) obj4;
                    long jLongValue2 = ((Number) obj5).longValue();
                    c1537200pzn2.getClass();
                    Intrinsics.checkNotNullParameter(callbackId, "callbackId");
                    LatchPerfMetricCollector.LIZ(c1537200pzn2.LJ, LatchPerfMetricCollector.PerfPoints.ATTACH_CALLBACK_END, callbackId, null, jLongValue2, 4);
                }
            }
        }
        if (map2 != null && (setKeySet = map2.keySet()) != null) {
            for (Object obj6 : setKeySet) {
                Object obj7 = map2.get(obj6);
                if ((obj6 instanceof String) && (obj7 instanceof Number)) {
                    C1537200pzn c1537200pzn3 = this.params.LIZ;
                    String callbackId2 = (String) obj6;
                    long jLongValue3 = ((Number) obj7).longValue();
                    c1537200pzn3.getClass();
                    Intrinsics.checkNotNullParameter(callbackId2, "callbackId");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("receiveJsEvent; callbackId: ");
                    sb.append(callbackId2);
                    c1537200pzn3.LJI(new C1537080pzb(StringBuilderCache.release(sb), 0, 6));
                    LatchPerfMetricCollector.LIZ(c1537200pzn3.LJ, LatchPerfMetricCollector.PerfPoints.RECEIVE_JS_EVENT, callbackId2, null, jLongValue3, 4);
                }
            }
        }
        C1537200pzn c1537200pzn4 = this.params.LIZ;
        final LatchPerfMetricCollector latchPerfMetricCollector = c1537200pzn4.LJ;
        final C1537400q07 c1537400q07 = c1537200pzn4.LJI;
        final InterfaceC1527580pkH process = c1537200pzn4.LIZ;
        latchPerfMetricCollector.getClass();
        Intrinsics.checkNotNullParameter(process, "process");
        if (!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            C607202Ih.LIZ.post(new Runnable() { // from class: X.0pzt
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    latchPerfMetricCollector.LIZJ(c1537400q07, process);
                }
            });
        } else {
            latchPerfMetricCollector.LIZJ(c1537400q07, process);
        }
        LynxBridgeHook.INSTANCE.hookReturn(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LatchMonitorModule(Context context, Object p) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(p, "p");
        this.params = (C1537050pzY) p;
    }
}
