package com.bytedance.android.ecom.bcm.track.impl.monitor;

import X.C2302131Ex6;
import X.C963270b46;
import X.C967440bAp;
import com.bytedance.android.btm.api.BtmHostDependManager;
import com.bytedance.android.btm.api.depend.IMonitorDepend;
import com.bytedance.android.btm.api.inner.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class BstInterceptor$monitor$1 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ BstInterceptor a;
    public final /* synthetic */ C2302131Ex6 b;
    public final /* synthetic */ SsResponse c;

    public BstInterceptor$monitor$1(BstInterceptor bstInterceptor, C2302131Ex6 c2302131Ex6, SsResponse ssResponse) {
        this.a = bstInterceptor;
        this.b = c2302131Ex6;
        this.c = ssResponse;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        try {
            ALogger.INSTANCE.bcm("RequestBstMonitor", false, new ALambdaS881S0100000_50(this, 61));
            BstInterceptor bstInterceptor = this.a;
            C2302131Ex6 c2302131Ex6 = this.b;
            List<C963270b46> list = c2302131Ex6.LJ;
            bstInterceptor.getClass();
            List<C967440bAp> listLIZ = BstInterceptor.LIZ(c2302131Ex6, list);
            BstInterceptor bstInterceptor2 = this.a;
            C2302131Ex6 c2302131Ex62 = this.b;
            bstInterceptor2.getClass();
            BstInterceptor.LIZIZ(c2302131Ex62, listLIZ);
            this.a.LIZJ(this.b.LIZ, listLIZ, this.c);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.eco.bc.tr.im.mon.BstInterceptor$monitor$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
            JSONObject jSONObjectPut = new JSONObject().put(PushMessageHelper.ERROR_MESSAGE, th.getMessage()).put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, this.b.LIZ);
            RequestBstMonitor.INSTANCE.getInterruptHandler();
            final ALambdaS881S0100000_50 aLambdaS881S0100000_50 = new ALambdaS881S0100000_50(jSONObjectPut, 62);
            new Runnable() { // from class: com.bytedance.android.ecom.bcm.track.impl.monitor.MonitorExtKt$monitorEvent$runnable$1
                public CallbackRunnable _d_p;
                public final /* synthetic */ int a = 3010;
                public final /* synthetic */ boolean c = true;

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        final JSONObject jSONObjectPut2 = new JSONObject().put("error_code", this.a);
                        final JSONObject jSONObject = (JSONObject) aLambdaS881S0100000_50.invoke();
                        IMonitorDepend monitorDepend = BtmHostDependManager.INSTANCE.getMonitorDepend();
                        if (monitorDepend != null) {
                            monitorDepend.monitorEvent("ecom_bcm_tracker_monitor", jSONObjectPut2, null, jSONObject);
                        }
                        ALogger.INSTANCE.btmMonitor(String.valueOf(this.a), this.c, null, new Function0<String>() { // from class: com.bytedance.android.ecom.bcm.track.impl.monitor.MonitorExtKt$monitorEvent$runnable$1$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ String invoke() {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("category: ");
                                sb.append(jSONObjectPut2);
                                sb.append(",\n extra: ");
                                sb.append(jSONObject);
                                return StringBuilderCache.release(sb);
                            }
                        });
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.eco.bc.tr.im.mon.MonitorExtKt$monitorEvent$runnable$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th2));
                    }
                }
            }.run();
        }
    }
}
