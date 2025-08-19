package X;

import android.os.Process;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.InputStreamReader;
import kotlin.Unit;
import kotlin.concurrent.ThreadsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS125S0400000_51;
import kotlin.jvm.internal.ALambdaS535S0200000_10;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* renamed from: X.0H7l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C440100H7l extends C1GRZ {
    public long e;
    public float f;
    public final long d = 360;
    public final String g = "/sys/devices/system/cpu/cpu";
    public final String h = "/cpufreq/stats/time_in_state";

    public final long LIZ() {
        int iMyPid = Process.myPid();
        BufferedReader bufferedReader = null;
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("/proc/");
            sb.append(iMyPid);
            sb.append("/stat");
            BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(new FileInputStream(StringBuilderCache.release(sb))), 1000);
            try {
                String load = bufferedReader2.readLine();
                Intrinsics.checkNotNullExpressionValue(load, "load");
                String[] strArr = (String[]) new Regex(" ").split(load, 0).toArray(new String[0]);
                long j = (Long.parseLong(strArr[13]) + Long.parseLong(strArr[14])) * 10;
                bufferedReader2.close();
                return j;
            } catch (Throwable th) {
                th = th;
                bufferedReader = bufferedReader2;
                try {
                    CatcherTrace.reportThrowable(th, "c.b.sd.xb.cn.sys3.xge2", "gappusemsti", "java/lang/Throwable", ProfileManager.VERSION);
                } finally {
                    if (bufferedReader != null) {
                        bufferedReader.close();
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final long LIZIZ() {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        long j = -1;
        for (int i = 0; i < iAvailableProcessors; i++) {
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.g);
                sb.append(i);
                sb.append(this.h);
                BufferedReader bufferedReader = new BufferedReader(new FileReader(StringBuilderCache.release(sb)), 50);
                while (true) {
                    try {
                        String it = bufferedReader.readLine();
                        Intrinsics.checkNotNullExpressionValue(it, "it");
                        if (it.length() == 0) {
                            break;
                        }
                        String[] strArr = (String[]) new Regex("\\s+").split(it, 0).toArray(new String[0]);
                        if (strArr.length == 2) {
                            j += Long.parseLong(strArr[1]);
                        }
                    } catch (Throwable th) {
                        bufferedReader.close();
                        throw th;
                    }
                }
                try {
                    bufferedReader.close();
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.sd.xb.cn.sys3.xge2", "gdevusemsti", "java/lang/Throwable", ProfileManager.VERSION);
                    return j;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return j / iAvailableProcessors;
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
        InterfaceC2336441GRb params = (InterfaceC2336441GRb) xBaseParamModel;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ALambdaS125S0400000_51 aLambdaS125S0400000_51 = new ALambdaS125S0400000_51(bridgeContext, (IBDXBridgeContext) callback, (CompletionBlock<InterfaceC2336431GRa>) this, (C440100H7l) params, (InterfaceC2336441GRb) 3);
        if (Intrinsics.areEqual(params.getCpu_usage(), Boolean.TRUE)) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.e < this.d) {
                aLambdaS125S0400000_51.invoke(Float.valueOf(this.f));
                return;
            } else {
                this.e = jCurrentTimeMillis;
                ThreadsKt.thread$default(false, false, null, null, 0, new ALambdaS535S0200000_10(this, (C440100H7l) aLambdaS125S0400000_51, (Function1<? super Float, Unit>) 8), 31, null);
                return;
            }
        }
        aLambdaS125S0400000_51.invoke(Float.valueOf(-2.0f));
    }
}
