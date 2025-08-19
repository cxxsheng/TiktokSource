package X;

import android.util.Log;
import com.bytedance.android.btm.api.BtmHostDependManager;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.depend.IMonitorDepend;
import com.bytedance.android.btm.api.inner.ALogger;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.ALambdaS571S0200000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONObject;

/* renamed from: X.1Ey9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2302781Ey9 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(final int i, final String str, final int i2, final String str2, final String str3, final JSONObject jSONObject, final JSONObject jSONObject2, final PageFinder pageFinder) {
        final boolean z = false;
        final AFLambdaS348S0000000_50 aFLambdaS348S0000000_50 = AFLambdaS348S0000000_50.get$arr$(222);
        final Throwable th = null;
        BtmSDK.INSTANCE.getThreadExecutor().submitCPUTask(new Runnable(i2, i, jSONObject, jSONObject2, str2, str3, str, aFLambdaS348S0000000_50, th, pageFinder, z) { // from class: com.bytedance.android.ecom.bcm.track.impl.monitor.EcomBcmTrackMonitor$monitorSearchParams$runnable$1
            public CallbackRunnable _d_p;
            public final /* synthetic */ int a;
            public final /* synthetic */ int b;
            public final /* synthetic */ JSONObject c;
            public final /* synthetic */ JSONObject d;
            public final /* synthetic */ String e;
            public final /* synthetic */ String f;
            public final /* synthetic */ String g;
            public final /* synthetic */ Function0 h;
            public final /* synthetic */ Throwable i;
            public final /* synthetic */ boolean j;

            {
                this.j = z;
            }

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    JSONObject jSONObject3 = new JSONObject();
                    try {
                        jSONObject3.put("type", this.a);
                        jSONObject3.put("error_code", this.b);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.eco.bc.tr.im.mon.EcomBcmTrackMonitor$monitorSearchParams$runnable$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                    JSONObject jSONObject4 = new JSONObject();
                    try {
                        jSONObject4.put("origin_search_params", this.c);
                        jSONObject4.put("bcm_search_params", this.d);
                        jSONObject4.put("bcm_chain", this.e);
                        jSONObject4.put("origin_source_page", this.f);
                        jSONObject4.put(MiPushCommandMessage.KEY_REASON, this.g);
                        jSONObject4.put("lazy_msg", String.valueOf(this.h.invoke()));
                        Throwable th3 = this.i;
                        if (th3 != null) {
                            String stackTraceString = Log.getStackTraceString(th3);
                            Intrinsics.checkExpressionValueIsNotNull(stackTraceString, "Log.getStackTraceString(it)");
                            int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(stackTraceString.length(), 1000);
                            if (iCoerceAtMost > 0) {
                                String strSubstring = stackTraceString.substring(0, iCoerceAtMost);
                                Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                                jSONObject4.put("stack_trace", strSubstring);
                            }
                        }
                    } catch (Throwable th4) {
                        CatcherTrace.reportThrowable(th4, "c.b.a.eco.bc.tr.im.mon.EcomBcmTrackMonitor$monitorSearchParams$runnable$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                    IMonitorDepend monitorDepend = BtmHostDependManager.INSTANCE.getMonitorDepend();
                    if (monitorDepend != null) {
                        monitorDepend.monitorEvent("ecom_bcm_tracker_monitor", jSONObject3, null, jSONObject4);
                    }
                    RequestBstMonitor.INSTANCE.getInterruptHandler();
                    ALogger.INSTANCE.btmMonitor(String.valueOf(this.b), this.j, null, new ALambdaS571S0200000_46(jSONObject3, jSONObject4, 14));
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th5) {
                    CatcherTrace.reportThrowable(th5, "c.b.a.eco.bc.tr.im.mon.EcomBcmTrackMonitor$monitorSearchParams$runnable$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th5));
                }
            }
        }, true);
    }
}
